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
    public void capture(int x,int y){
        
    }
}

