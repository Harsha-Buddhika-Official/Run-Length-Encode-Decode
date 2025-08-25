public class Run {
    public static String Compression(String input){
        StringBuilder str = new StringBuilder();
        int count = 1;
        char currentChar = input.charAt(0);
        for(int i=1; i<input.length(); i++){
            if(input.charAt(i) == currentChar){
                count++;
            } else {
                str.append(count).append(currentChar);
                currentChar = input.charAt(i);
                count = 1;
            }
        }
        str.append(count).append(currentChar);
        return str.toString();
    }
    public static String Decompression(String input){
        StringBuilder str = new StringBuilder();
        for(int i=0; i<input.length(); i=i+2){
            int count = input.charAt(i) - '0';
            char currentChar = input.charAt(i+1);
            for(int j=0; j<count; j++)
                str.append(currentChar);
        }
        return str.toString();

    }
    public static void main(String[] args) {
        String input = "AAABBBCCCDD";
        String compress = Compression(input);
        System.out.println(compress);
        String decompress = Decompression(compress);
        System.out.println(decompress);
    }
}
