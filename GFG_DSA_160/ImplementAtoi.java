// Online Java Compiler (Editor)
// Write and run Java online using this editor.

class Main {
    public static int atios(String s){
        int res=0;
        int idx=0;
        int sign=1;
        while(idx<s.length() && s.charAt(idx)==' '){
            idx++;
        }
        if(idx<s.length() && (s.charAt(idx)=='-' || s.charAt(idx)=='+')){
            if(s.charAt(idx)=='-'){
                sign=-1;
            }
            idx++;
        }
        while(idx<s.length() && s.charAt(idx)>='0' && s.charAt(idx)<='9'){
            int digit=s.charAt(idx)-'0';
             if(res>Integer.MAX_VALUE/10 || (res==Integer.MAX_VALUE/10 && s.charAt(idx)-'0'>7)){
                return sign==1?Integer.MAX_VALUE:Integer.MIN_VALUE;
                    }
            res=res*10 + (s.charAt(idx++)-'0');
            
        }
        return res*sign;
    }
    public static void main(String[] args) {
         String s=" -00102ggh1102";
        System.out.print(atios(s));
    }
}
