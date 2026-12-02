package kitchen.model;
 
public class ItemUnavailableException extends Exception 
{
    public ItemUnavailableException(String item) 
    {
        super(item + " not on the menu.");
    }
}

