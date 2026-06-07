public class Operators {
    public static void main (String[] args) {
      int a = 10;
      int b = 5;

      int sum = a + b;
      int difference = a - b;

      System.out.println(sum);
      System.out.println(difference);


      int price = 100;
      int quantity = 5;

      int total = price * quantity;

      System.out.println(total);


      int money = 400;
      int people = 4;

      int share = money / people;

      System.out.println(share);


      int result = 10 % 3;
      System.out.println(result);


      /* Assignment 1 */
      int laptopPrice = 50000;
      int laptopQuantity = 3;

      int totalCost = laptopPrice * laptopQuantity;

      System.out.println(totalCost);


      /* Assignment 2 */
      int usage = 82;
      int totalCapacity = 100;

      int remainingCapacity = totalCapacity - usage;

      System.out.println(remainingCapacity);


      /* Assignment 3 */
      double machineAccuracy = 92.5;
      double errorRate = 100 - machineAccuracy;

      System.out.println(errorRate);
    }
}
