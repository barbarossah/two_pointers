public class Main {
    public static void main(String[] args) {
        int[] arr = new int[] {1,1,1,1,2,2,3,3,3,3};
        int[] arr2;
        int count = 0;
        int amount=1;
        for(int i = count; i < arr.length; i=count){
            for(int j = count; j < arr.length; j++){
                if(arr[i] == arr[j]){
                    count++;

                } else {
                    arr[amount] = arr[count];
                    amount++;
                    break;
                }
            }
        }
        arr2 = new int[amount];
        for(int i = 0; i < arr2.length; i++){
            arr2[i] = arr[i];
        }
        for(int integer:arr2){
            System.out.println(integer);
        }
    }
}
