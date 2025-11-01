import java.util.ArrayList;
import java.util.Arrays;


public class board {
    int[][] pieces;
    int blackPoints;
    int whitePoints;
    String alphabet = "abcdefghijklmnopqrstuvwxyx";
    String errorMsg = "";
    public board(){
        pieces = new int[9][9];
    }
    public String printBoard(){
        String print = "";
        for (int x=-1;x<=pieces.length-1;x++){
            if(x==-1){
                print+="   A  B  C  D  E  F  G  H  I  J  K  L  M  N  O  P  Q  R  S  T  U  V  W  X  Y  Z".substring(0,pieces.length*3+1);
            }
            else{
                for (int y=-1;y<=pieces.length-1;y++){
                    if (y==-1){
                        print+=x;
                    }
                    else{
                        if (pieces[x][y] == 0){
                            print+="*";
                        }
                        else if (pieces[x][y] == 1){
                            print+="B";
                        }
                        else if (pieces[x][y] == 2){
                            print+="W";
                        }
                    }
                    print+="  ";
                }
            }
            print+= "\n";
        }
        return print;
    }
    public Boolean play(boolean color, String place){
        errorMsg = "";
        if (place.length()!=2){
            errorMsg+="The input must be the letter then number of the coordinates, 2 characters only";
            return false;
        }
        if (!Character.isDigit(place.charAt(1))){
            errorMsg+="The input must be the letter then number of the coordinates, 2 characters only";
            return false;
        }
        int x=Character.getNumericValue(place.charAt(1));
        if (!alphabet.contains(String.valueOf(place.charAt(0)))){
            errorMsg+="The input must be the letter then number of the coordinates, 2 characters only";
            return false;
        }
        int y=alphabet.indexOf(place.charAt(0));
        if (x>pieces.length-1 || y>pieces.length-1){
            errorMsg+="\ncant place outside of board";
            return false;
        }
        if (pieces[x][y]==0){
            pieces[x][y]=3;
            if (!this.capture(this.checkCapture(x, y), x ,y)){
                errorMsg+="\nCan't capture yourself";
                return false;
            }
            if (color){
                pieces[x][y]=1;
            }
            else{
                pieces[x][y]=2;
            }
            return true;
        }
        errorMsg+="\nYou can't play where a piece already exists.";
        return false;
    }
    public Boolean game(){
        for (int x=0;x<=pieces.length-1;x++){
            for (int y=0;y<=pieces.length-1;y++){
                if (pieces[x][y] == 0){
                    return true;
                }
            }
        }
        return false;
    }



    public ArrayList<int[]> checkCapture(int x,int y){
        ArrayList<int[]> opp = new ArrayList<>();
        for (int i=-1;i<=1;i+=2){
            if ((x+i)>=0 && (x+i)<pieces.length && pieces[x][y]!=pieces[x+i][y] && pieces[x+i][y]!=0){
                opp.add(new int[]{x+i, y});
            }
            if ((y+i)>=0 && (y+i)<pieces.length && pieces[x][y]!=pieces[x][y+i] && pieces[x][y+i]!=0){
                opp.add(new int[]{x, y+i});
            }
        }
        return opp;
    }


    public boolean playable(ArrayList<int[]> oppo, int x, int y){
        ArrayList<int[]> oppy = new ArrayList<>();
        oppy.add(new int[]{x,y});
        boolean iny = false;
        for (int i=0;i<oppy.size();i++){
            for (int j=-1;j<=1;j+=2){
                iny = false;
                if ((oppy.get(i)[0]+j)>=0 && (oppy.get(i)[0]+j)<pieces.length && pieces[oppy.get(i)[0]][oppy.get(i)[1]]==pieces[oppy.get(i)[0]+j][oppy.get(i)[1]] && pieces[oppy.get(i)[0]+j][oppy.get(i)[1]]!=0){
                    for (int k=0; k<oppy.size();k++){
                        if ((Arrays.equals(new int[]{oppy.get(k)[0], oppy.get(k)[1]}, new int[]{oppy.get(i)[0]+j, oppy.get(i)[1]}))){
                            iny=true;
                        }
                    }
                    if (!iny){
                        oppy.add(new int[]{oppy.get(i)[0]+j, oppy.get(i)[1]});// throws ConcurrentModificationException
                    }
                }
                iny=false;
                if ((oppy.get(i)[1]+j)>=0 && (oppy.get(i)[1]+j)<pieces.length && pieces[oppy.get(i)[0]][oppy.get(i)[1]]==pieces[oppy.get(i)[0]][oppy.get(i)[1]+j] && pieces[oppy.get(i)[0]][oppy.get(i)[1]+j]!=0){
                    for (int k=0; k<oppy.size();k++){
                        if ((Arrays.equals(new int[]{oppy.get(k)[0], oppy.get(k)[1]}, new int[]{oppy.get(i)[0], oppy.get(i)[1]+j}))){
                            iny=true;
                        }
                    }
                    if (!iny){
                        oppy.add(new int[]{oppy.get(i)[0], oppy.get(i)[1]+j});// throws ConcurrentModificationException
                    }
                }
            }
        }
        boolean captured = true;
        for (int i=0;i<oppy.size();i++){
            for (int j=-1;j<=1;j+=2){
                if(((oppy.get(i)[0]+j)>=0 && (oppy.get(i)[0]+j)<pieces.length && pieces[oppy.get(i)[0]+j][oppy.get(i)[1]] == 0) || ((oppy.get(i)[1]+j)>=0 && (oppy.get(i)[1]+j)<pieces.length && pieces[oppy.get(i)[0]][oppy.get(i)[1]+j] == 0)){
                    captured=false;
                }
            }
        }
        pieces[x][y]=0;
        int count = 0;
        int[] liberty = new int[]{99,99};
        for (int[] thing : oppo){
            for (int j=-1;j<=1;j+=2){
                if ((thing[0]+j)>=0 && (thing[0]+j)<pieces.length && pieces[thing[0]+j][thing[1]]==0){
                    liberty = new int[]{thing[0]+j,thing[1]};
                    count+=1;
                }
                if ((thing[1]+j)>=0 && (thing[1]+j)<pieces.length && pieces[thing[0]][thing[1]+j]==0){
                    liberty = new int[]{thing[0],thing[1]+j};
                    count+=1;
                }
            }
        }
        if (count==1 && x == liberty[0] && y == liberty[0]){
            return true;
        }
        if (captured){
            return false;
        }
        return true;
    }



    public boolean capture(ArrayList<int[]> opp,int x, int y){
        boolean in = false;
        for (int i=0;i<opp.size();i++){
            //System.out.println("i="+i);
            //System.out.println(opp.size());
            for (int j=-1;j<=1;j+=2){
                //System.out.println("j="+j);
                in = false;
                if ((opp.get(i)[0]+j)>=0 && (opp.get(i)[0]+j)<pieces.length && pieces[opp.get(i)[0]][opp.get(i)[1]]==pieces[opp.get(i)[0]+j][opp.get(i)[1]] && pieces[opp.get(i)[0]+j][opp.get(i)[1]]!=0){
                    for (int k=0; k<opp.size();k++){
                       // System.out.println("kx="+k);
                        //if (Arrays.equals(new int[]{opp.get(k)[0], opp.get(k)[1]}, new int[]{opp.get(i)[0]+j, opp.get(i)[1]})){
                        if ((Arrays.equals(new int[]{opp.get(k)[0], opp.get(k)[1]}, new int[]{opp.get(i)[0]+j, opp.get(i)[1]}))){
                            //System.out.println(new int[]{opp.get(k)[0], opp.get(k)[1]} == new int[]{opp.get(i)[0]+j, opp.get(i)[1]});
                            //System.out.println(new int[]{opp.get(k)[0], opp.get(k)[1]});
                            //System.out.println(new int[]{opp.get(i)[0]+j, opp.get(i)[1]});
                            in=true;
                        }
                    }
                    if (!in){
                        opp.add(new int[]{opp.get(i)[0]+j, opp.get(i)[1]});// throws ConcurrentModificationException
                        //System.out.println("added "+new int[]{opp.get(i)[0]+j, opp.get(i)[1]});
                    }
                }
                in=false;
                if ((opp.get(i)[1]+j)>=0 && (opp.get(i)[1]+j)<pieces.length && pieces[opp.get(i)[0]][opp.get(i)[1]]==pieces[opp.get(i)[0]][opp.get(i)[1]+j] && pieces[opp.get(i)[0]][opp.get(i)[1]+j]!=0){
                    for (int k=0; k<opp.size();k++){
                        //System.out.println("ky="+k);
                        //if (Arrays.equals(new int[]{opp.get(k)[0], opp.get(k)[1]}, new int[]{opp.get(i)[0], opp.get(i)[1]+j})){
                        if ((Arrays.equals(new int[]{opp.get(k)[0], opp.get(k)[1]}, new int[]{opp.get(i)[0], opp.get(i)[1]+j}))){
                            //System.out.println(new int[]{opp.get(k)[0], opp.get(k)[1]} == new int[]{opp.get(i)[0]+j, opp.get(i)[1]});
                            //System.out.println(new int[]{opp.get(k)[0], opp.get(k)[1]});
                            //System.out.println(new int[]{opp.get(i)[0]+j, opp.get(i)[1]});
                            in=true;
                        }
                    }
                    if (!in){
                        opp.add(new int[]{opp.get(i)[0], opp.get(i)[1]+j});// throws ConcurrentModificationException
                    }
                }
            }
        }
        /*System.out.println(
            opp.stream()
        .map(Arrays::toString)
        .toList()
        );*/
        if (opp.size()>0){
            boolean captured = true;
            for (int i=0;i<opp.size();i++){
                for (int j=-1;j<=1;j+=2){
                    if(((opp.get(i)[0]+j)>=0 && (opp.get(i)[0]+j)<pieces.length && pieces[opp.get(i)[0]+j][opp.get(i)[1]] == 0) || ((opp.get(i)[1]+j)>=0 && (opp.get(i)[1]+j)<pieces.length && pieces[opp.get(i)[0]][opp.get(i)[1]+j] == 0)){
                        captured=false;
                    }
                }
            }
            if (captured){
                if (!this.playable(opp, x, y)){
                    return false; 
                }
                for (int i=0;i<opp.size();i++){
                    if (pieces[opp.get(i)[0]][opp.get(i)[1]]==2){
                        blackPoints+=1;
                    }
                    else{
                        whitePoints+=1;
                    }
                    pieces[opp.get(i)[0]][opp.get(i)[1]]=0;
                }
            }
        }
        return true;
    }
}

