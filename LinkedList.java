

public class LinkedList(){

    public node convertArrToLL(int arr[]){
        Node head= new Node(arr[0]);
        Node mover=head;

        for(int i=1;i<arr.length;i++){
            Node node=new Node(arr[i]);
            mover.next=node;
            mover=node;
        }
        return head;
    }

    public int lengthOfLL(Node head){
        int cnt=0;
        Node temp=head;
        while(temp !=null){
            cnt++;
            temp=temp.next;
        }
        return cnt;
    }

    public int printLL(Node head){
        
        Node temp=head;
        while(temp !=null){
            System.out.print(temp.data+" ");
            temp=temp.next;
        }
        return cnt;
    }

    public boolean searchLL(Node head,int value){
        
        Node temp=head;
        while(temp !=null){
            if(temp.data==value) return true;
            temp=temp.next;
        }
        return false;
    }

    public Node removeHead(Node head){
        if(head==null) return head;

        Node temp=head;
        head=temp.next;

        return head;
    }
    
    

}


