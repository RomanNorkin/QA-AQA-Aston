public class Main {
    public static void main(String[] args) {
        String[][] arr = new String[][]{
                {"5", "9", "6", "4"},
                {"1", "9", "1", "3"},
                {"1", "6", "7", "2"},
                {"8", "6", "3", "10",},
//                {"8", "6", "3", "1",}
        };

        try {
            int result = method(arr);
            System.out.println(result);
        } catch (MyArraySizeException e) {
            System.out.println("Превышен размер массива.");
        } catch (MyArrayDataException e) {
            System.out.println("Неправильное значение массива.\nОшибка в ячейке: [" + e.i + "][" + e.j + "]: '" + arr[e.i][e.j] + "'");
        }

    }

    public static int method(String[][] arr) throws MyArraySizeException, MyArrayDataException, ArrayIndexOutOfBoundsException {
        int count = 0;
        if (arr.length != 4) {
            String e = "do";
            throw new MyArraySizeException(e);
        }
        for (int i = 0; i < arr.length; i++) {
            if (arr[i].length != 4) {
                String e = "do";
                throw new MyArraySizeException(e);
            }
            for (int j = 0; j < arr[i].length; j++) {
                try {
                    count = count + Integer.parseInt(arr[i][j]);
                } catch (NumberFormatException e) {
                    throw new MyArrayDataException(i, j);
                }
            }

        }
        try {
            System.out.println(arr[10][10]);
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("\nЗапрашиваемый индекс выходит за границы допустимого диапазона: "+e.getMessage());
        }

        System.out.println("\nСумма всех элеменьов массива:");
        return count;
    }
}

