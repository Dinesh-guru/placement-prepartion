public class Main(){
    public static void main(String [] args){
        int [] arr={12,5,6,8,9};
        Node head=convertArrToLL(arr);
        Node temp=head;
        System.out.println(printLL(temp));
        System.out.println(lengthOfLL(temp));
        System.out.println(searchLL(temp,12));

    }
}