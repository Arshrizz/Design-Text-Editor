class TextEditor 
{
  private class Node 
  {
    char val;
    Node prev;
    Node next;
    Node(char val) 
    {
      this.val = val;
    }
  }

  private Node cursor;
  private Node head;
  private Node tail;

  public TextEditor() 
  {
    head = new Node('!'); 
    tail = new Node('!'); 
    head.next = tail;
    tail.prev = head;
    cursor = tail;
  }

  public void addText(String text) {
    Node prevNode = cursor.prev;
    for (char c : text.toCharArray()) 
    {
      Node newNode = new Node(c);
      prevNode.next = newNode;
      newNode.prev = prevNode;
      newNode.next = cursor;
      cursor.prev = newNode;          
      prevNode = newNode;
    }
  }

  public int deleteText(int k) 
  {
    int deletedCount = 0;
    Node prevNode = cursor.prev;    
    for (int i = 0; i < k && prevNode != head; i++) 
    {
      Node nodeToDelete = prevNode;
      prevNode = nodeToDelete.prev;
      prevNode.next = cursor;
      cursor.prev = prevNode;          
      deletedCount++;
    }
    return deletedCount;
  }

  public String cursorLeft(int k) 
  {
    for (int i = 0; i < k && cursor.prev != head; i++) 
      cursor = cursor.prev;  
    return getLeftSubstring();
  }

  public String cursorRight(int k) 
  {
    for (int i = 0; i < k && cursor != tail; i++) 
      cursor = cursor.next;
    return getLeftSubstring();
  }

  private String getLeftSubstring() 
  {
    StringBuilder sb = new StringBuilder();
    Node current = cursor.prev;
    for (int i = 0; i < 10 && current != head; i++) 
    {
      sb.append(current.val);
      current = current.prev;
    }
    return sb.reverse().toString();
  }
}