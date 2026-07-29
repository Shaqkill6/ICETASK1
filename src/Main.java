//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
void main(){
        int[][] sales = {{100, 150, 70}, {88, 92, 103}, {75, 45, 90}, {65, 95, 175}};

        String[] quarters = {"Q1", "Q2", "Q3", "Q4"};
        String[] brands = {"NIKE", "ADIDAS", "REEBOK"};

        int[] totals = new int[3];
        double[] averages = new double[3];
        int[] minimums = new int[3];
        int[] maximums = new int[3];

        for (int brand = 0; brand < 3; brand++) {
            minimums[brand] = sales[0][brand];
            maximums[brand] = sales[0][brand];
        }

        for (int quarter = 0; quarter < 4; quarter++) {
            for (int brand = 0; brand < 3; brand++) {
                int tempValue = sales[quarter][brand];

                totals[brand] += tempValue;

                if (tempValue < minimums[brand]) {
                    minimums[brand] = tempValue;
                }

                if (tempValue > maximums[brand]) {
                    maximums[brand] = tempValue;
                }
            }
        }

        for (int brand = 0; brand < 3; brand++) {
            averages[brand] = (double) totals[brand] / 4;
        }

        // Display the report
        System.out.println("ULTIMATE SHOE SALES");
        System.out.println("-----------------------------------------------------------------------------------");

        System.out.printf("%-15s", "QUARTER");
        for (String brand : brands) {
            System.out.printf("%-15s", brand);
        }
        System.out.println();
        System.out.println("-----------------------------------------------------------------------------------");


        for (int quarter = 0; quarter < 4; quarter++) {
            System.out.printf("%-15s", quarters[quarter]);
            for (int brand = 0; brand < 3; brand++) {
                System.out.printf("%-15d", sales[quarter][brand]);
            }
            System.out.println();
        }

        System.out.println("-----------------------------------------------------------------------------------");


        System.out.printf("%-15s", "TOTAL:");
        for (int brand = 0; brand < 3; brand++) {
            System.out.printf("%-15d", totals[brand]);
        }
        System.out.println();

        System.out.printf("%-15s", "AVERAGE:");
        for (int brand = 0; brand < 3; brand++) {
            System.out.printf("%-15.1f", averages[brand]);
        }
        System.out.println();

        System.out.printf("%-15s", "MIN:");
        for (int brand = 0; brand < 3; brand++) {
            System.out.printf("%-15d", minimums[brand]);
        }
        System.out.println();

        System.out.printf("%-15s", "MAX:");
        for (int brand = 0; brand < 3; brand++) {
            System.out.printf("%-15d", maximums[brand]);
        }
        System.out.println();

        System.out.println("-----------------------------------------------------------------------------------");
    }
