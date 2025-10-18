import java.util.ArrayList;

public class ToDoList {
    ArrayList<Item> items;

    public ToDoList(){
        items = new ArrayList<>();
    }

    public void addItem(String message, String description){
        if (!description.isEmpty()){
            items.add(new Item(message, description));
        }else {
            items.add(new Item(message));
        }
        System.out.println("Item added!");
    }

    public void removeItem(int index){
        if (index >= 1 && index <= this.items.size()){
            this.items.remove(index-1);
            System.out.println("Item deleted!");
        }else {
            System.out.println("Index provided doesn't exist!");
        }
    }

    public void editItem(int index, String message, String description){
        if (index >= 1 && index <= this.items.size()){
            this.items.get(index-1).setMessage(message);
            this.items.get(index-1).setDescription(description);
        }else {
            System.out.println("Index provided doesn't exist!");
        }
    }

    public void listItems(){
        if (!this.items.isEmpty()){
            int count = 1;
            for (Item i : items){
                System.out.println(count + " - " + i);
                count++;
            }
        }else {
            System.out.println("The list is empty.\nEnter an item.");
        }
    }
}
