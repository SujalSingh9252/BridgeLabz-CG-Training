// # Annual Personal Income Tax Progressive Slab Calculator
// # Scenario
// # At Summit Advisory, tax consultant Priya prepares quick annual tax estimates for salaried clients. Under a four-band progressive schedule, income up to Rs 300000 is tax-free (0%), income between Rs 300001 and Rs 700000 pays 5%, income between Rs 700001 and Rs 1200000 pays 10%, and every Rupee above Rs 1200000 pays 15%. A 4% health-and-education cess applies on top of the calculated base tax.
// # Compute the exact base tax, 4% cess, total annual tax, and net take-home income for a client earning Rs 1400000.00.
// # Progressive Bands: 0-3L @ 0%, 3L-7L @ 5%, 7L-12L @ 10%, >12L @ 15%.
// # Cess: Add 4% cess on the computed base tax.
// # Report: Print base tax, cess, total tax, and net take-home income.
// # Problem Requirement
// # Calculate progressive income tax across four slabs, add 4% cess, and report net annual take-home pay.
// # Sample Input
// # Annual Taxable Income: Rs 1400000.00
// # Sample Output
// # Base Tax       : Rs 100000.00 Cess (4%)      : Rs 4000.00 Total Tax      : Rs 104000.00 Net Take-Home  : Rs 1296000.00

import java.util.Scanner;

public class Q1 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Annual Income: ");
        double inc = sc.nextDouble();

        double bTax;

        if (inc <= 300000) {
            bTax = 0;
        }
        else if (inc <= 700000) {
            bTax = (inc- 300000) * 0.05;
        }
        else if (inc <= 1200000) {
            bTax = 20000 + (inc - 700000) * 0.10;
        }
        else {
            bTax = 70000 + (inc - 1200000) * 0.15;
        }

        double cess = bTax * 0.04;

        double tTax = bTax + cess;

        double netInc = inc - tTax;

        System.out.println("Base Tax: Rs " + bTax);
        System.out.println("Cess (4%): Rs " + cess);
        System.out.println("Total Tax: Rs " + tTax);
        System.out.println("Net Take-Home Income: Rs " + netInc);

        sc.close();
    }
}
