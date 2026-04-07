import java.util.Arrays;
import java.util.Random;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Random random = new Random();
        Scanner sc = new Scanner(System.in);

        int min = 1;
        int max = 10;
        Torre torre1 = new Torre(4);
        Torre torre2 = new Torre(4);
        Torre torre3 = new Torre(4);

        int[] allNumbers = populateTowers(torre1, torre2, random, max, min);

        Arrays.sort(allNumbers);
        int mid = allNumbers.length / 2;
        int[] nLowestNumbers = Arrays.copyOfRange(allNumbers, 0, mid);
        int[] nHighestNumbers = Arrays.copyOfRange(allNumbers, mid, allNumbers.length);

        Torre[] torres = new Torre[]{torre1, torre2, torre3};

        System.out.println("===============");
        System.out.println("TORRES DE HANOI");
        System.out.println("===============");
        System.out.println();
        System.out.println("==== REGRAS DO JOGO ====");
        System.out.println("1. Ao final do jogo, a metade dos números menores deverá ficar na Torre 01");
        System.out.println("2. A metade dos números maiores deverá ficar na na Torre 02");
        System.out.println("3. A Torre 03 será utilizada para as manobras.");
        System.out.println("========================");
        System.out.println();

        while (true) {
            System.out.println("==== OPÇÕES ====");
            System.out.println("0 - ENCERRAR O JOGO");
            System.out.println("1 - MOVER PEÇAS");
            System.out.println("2 - VER PEÇAS");
            System.out.print("SUA OPÇÃO: ");
            int option = sc.nextInt();
            if (option == 0) {
                System.out.println("JOGO ENCERRADO");
                break;
            } else if (option == 1) {
                System.out.print("SELECIONE A TORRE PARA REMOVER A PEÇA: ");
                int torreToPop = sc.nextInt();
                if (torreToPop < 1 || torreToPop > 3) {
                    System.out.println("SELECIONE UMA TORRE VÁLIDA");
                    continue;
                }
                System.out.print("SELECIONE A TORRE PARA INSERIR A PEÇA: ");
                int torreToPush = sc.nextInt();
                if (torreToPush == torreToPop) {
                    System.out.println("A TORRE DE INSERÇÃO NÃO PODE SER A MESMA DE INSERÇÃO");
                    continue;
                } else if (torreToPush < 1 || torreToPush > 3) {
                    System.out.println("SELECIONE UMA TORRE VÁLIDA");
                    continue;
                }
                if (torres[torreToPop - 1].isEmpty() || torres[torreToPush - 1].isFull()) {
                    System.out.println("JOGADA INVÁLIDA");
                } else {
                    torres[torreToPop - 1].pop();
                    torres[torreToPush - 1].push(torres[torreToPop - 1].getElement());
                    int[] sortedTorre1Elements = torre1.getElements();
                    Arrays.sort(sortedTorre1Elements);
                    int[] sortedTorre2Elements = torre2.getElements();
                    Arrays.sort(sortedTorre2Elements);
                    if (Arrays.equals(sortedTorre1Elements, nLowestNumbers) && Arrays.equals(sortedTorre2Elements, nHighestNumbers) && torre3.isEmpty()) {
                        System.out.println("JOGO ENCERRADO, VOCÊ GANHOU!!");
                        break;
                    }
                }
            } else if (option == 2) {
                System.out.println("Torre 01: \n" + torre1.toString());
                System.out.println("Torre 02: \n" + torre2.toString());
                System.out.println("Torre 03: \n" + torre3.toString());
            } else {
                System.out.println("OPÇÃO INVÁLIDA");
            }
        }

        sc.close();
    }

    private static int[] populateTowers(Torre torre1, Torre torre2, Random random, int max, int min) {
        int[] allNumbers = new int[torre1.getSize() + torre2.getSize()];

        int index = 0;
        for (int i = 0; i < torre1.getSize(); i++) {
            int number = random.nextInt((max - min) + 1) + min;
            torre1.push(number);
            allNumbers[index++] = number;

            int number2 = random.nextInt((max - min) + 1) + min;
            torre2.push(number2);
            allNumbers[index++] = number2;
        }

        return allNumbers;
    }
}