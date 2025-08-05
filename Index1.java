class Index1{
    public static void main(String[] args) {
        String str = "djna*tjdn*dn*";

        char[] arr = str.toCharArray();

        char[] crr = new char[arr.length];
        for(int i = 0;i<arr.length;i++){
            if(arr[i]=='*'){
                arr[i]=''
                for(int j=i-1;j>=0;j--){
                    for(int k=j;k>=0;k--){
                        if(arr[j]>=arr[k]){
                            crr[k]=arr[k];
                        }
                    }
                }
            }
        }
        for(char a:crr){
            System.out.println(a);
        }
    }
}