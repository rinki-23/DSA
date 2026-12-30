public class ArrayADTImpl implements ArrayADT {
    private int arr[];
    //position
    private int index;
    private int size;

    ArrayADTImpl(int size){
        this.size = size;
        this.arr = new int[size];
        this.index = 0;

    }

    // insert
    public void insert(int value){
        if(index == size){
            System.out.println("Array is full");
            return;
        }
        arr[index] = value;
        index++;
    }

    // delete
    public void delete(int deleteIndex){
        if(deleteIndex<0 || deleteIndex>=index){
            System.out.println("Invalid index");
            return;
        }
        for(int i= deleteIndex; i<index; i++){
            arr[i] = arr[i+1];
        }
        index--;
    }

    // search
    public int search(int value){
        // store the index of searching element
        int indexResult = -1;
        for(int i = 0; i<index; i++){
            if(arr[i] == value){
                indexResult = i;
                break;
            }
        }
        return indexResult;
    }
    // print the array
    public int get(int getIndex){
        if(getIndex<0 || getIndex>index){
            System.out.println("Invalid index");
            return -1;
        }
        return arr[getIndex];
    }

    //traverse
    public void traverse(){
        for(int i = 0; i<index; i++){
            System.out.print(arr[i]+" ");
        }
        System.out.println();
    }

    //update
    public void update(int updateIndex, int value){
        if(updateIndex<0 || updateIndex>=index){
            System.out.println("Invalid index");
            return;
        }
        arr[updateIndex] = value;
    }

    // get the size
    public int getSize(){
        return index;
    }

}
