package q16;

public class HashTable {
  int[] table;
  int size;

  HashTable(int s) {
    size = s;
    table = new int[size];
  }

  void insert(int key) {
    int index = key % size;
    while (table[index] != 0)
      index = (index + 1) % size;
    table[index] = key;
  }

  void display() {
    for (int i = 0; i < size; i++)
      System.out.println(i + " -> " + table[i]);
  }

  public static void main(String[] args) {
    HashTable ht = new HashTable(7);
    ht.insert(10);
    ht.insert(17);
    ht.insert(24);
    ht.display();
  }
}
