package AdvancedJavaClass.doubleLinkedList;

//import AdvancedJavaClass.airport.Node;

class DoubleLinkedList {
    static Node head;
    static Node tail;
    public static void main(String[] args) {
   
        DoubleLinkedList dll=new DoubleLinkedList();
        dll.insertAtEnd(1);
        dll.insertAtEnd(2);
        dll.insertAtEnd(3);
        dll.insertAtEnd(4);

        System.out.println("Double linked list : \nList : ");
        dll.print();
        System.out.println("Reverse List : ");
        dll.printReverse();
        
        dll.insertAtBeginning(12);
        System.out.println("After add 12 at beginning \nList : ");
        dll.print();
        System.out.println("Reverse List : ");
        dll.printReverse();
        
        System.out.println("After add 5 after 2\nList : ");
        dll.insertAtMiddle(2, 5);
        dll.print();
        
        
        dll.deleteElement(3);
        dll.print();
    }
    static void insertAtEnd(int data){
        Node newNode=new Node(data);
        if(head ==null){
            head=newNode;
        }
        else{
            Node temp=head;
            Node temp2=head;
            while(temp.nextNode !=null){
            
                temp=temp.nextNode;
                temp.prevNode=temp2;
                temp2=temp2.nextNode;

            }
            temp.nextNode=newNode;
            newNode.prevNode=temp;
            tail=newNode;


        }
    }
    static void insertAtBeginning(int data){
        Node newNode=new Node(data);
        if(head ==null){
            head=newNode;
        }
        else{
        	head.prevNode=newNode;
        	newNode.nextNode=head;
        	head=newNode;
        }
    }
    static void insertAtMiddle(int index,int data) {
    	Node newNode=new Node(data);
    	Node addressOfNext=null;
    	Node addressOfPrev=null;
    	Node temp=head;
    	while(temp.data != index) {
    		temp=temp.nextNode;
    	}
    	Node cur=temp;
    	Node currNext=temp.nextNode;
    	cur.nextNode=newNode;
    	currNext.prevNode=newNode;
    	
    	newNode.prevNode=cur;
    	newNode.nextNode=currNext;
    	
    }
    static void deleteElement(int index) {
    	Node temp=head;
    	while(temp.data != index) {
    		temp=temp.nextNode;
    		
    	}
    	Node prevCurr=temp.prevNode;
    	Node nextCurr=temp.nextNode;
    	prevCurr.nextNode=nextCurr;
    	nextCurr.prevNode=prevCurr;
    }
    
    
    
    static void print(){
        Node curr=head;
        while(curr !=null){
            System.out.println(curr.data);
            curr=curr.nextNode;
        }
    }
    static void printReverse(){
        Node curr=tail;
        while(curr !=null){
            System.out.println(curr.data);
            curr=curr.prevNode;
        }
    }
}
class Node{
    int data;
    Node prevNode;
    Node nextNode;
    
    Node(int data ){
        this.data=data;
    }
}