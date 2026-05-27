public class BinaryTreeArrayMain09 {
    public static void main(String[] args) {

        BinaryTreeArray09 bta = new BinaryTreeArray09();
        //Modifikasi Tugas Praktikum No 4
        bta.add(new Mahasiswa09("244160121", "Ali", "A", 3.57));
        bta.add(new Mahasiswa09("244160185", "Candra", "C", 3.41));
        bta.add(new Mahasiswa09("244160221", "Badar", "B", 3.75));
        bta.add(new Mahasiswa09("244160220", "Dewi", "B", 3.35));
        bta.add(new Mahasiswa09("244160131", "Devi", "A", 3.48));
        bta.add(new Mahasiswa09("244160205", "Ehsan", "D", 3.61));
        bta.add(new Mahasiswa09("244160170", "Fizi", "B", 3.86));

        System.out.println("\nInOrder Traversal Mahasiswa:");
        bta.traverseInOrder(0);

        System.out.println("\nPreOrder Traversal Mahasiswa:");
        bta.traversePreOrder(0);
    }
}