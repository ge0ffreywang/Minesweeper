import java.util.Scanner;

public class Mindsweeper
{
    static int[][] minefield;
    static boolean[][] revealed;

    final static int bomb = -1;
    final static int ROWS = 10;
    final static int COLS = 10;

    public static void main(String[] args)
    {
        minefield = new int[ROWS][COLS];
        revealed = new boolean[ROWS][COLS];

        pickmine();
        makeBoard();
        intiateRevealed();
        drawBoard();
        play();
    }

    public static void intiateRevealed()
    {
        for (int r = 0; r < ROWS; r++)
        {
            for (int c = 0; c < COLS; c++)
            {
                revealed[r][c] = false;
            }
        }
    }

    public static void pickmine()
    {
        for (int i = 0; i < 10; i++)
        {
            int x = (int)(Math.random() * 10);
            int y = (int)(Math.random() * 10);

            if (minefield[x][y] == bomb)
            {
                i--;
            }
            else
            {
                minefield[x][y] = bomb;
            }
        }
    }

    public static boolean inbounds(int x, int y, int[][] n)
    {
        return x >= 0 && x < n.length && y >= 0 && y < n[0].length;
    }

    public static void makeBoard()
    {
        for (int r = 0; r < minefield.length; r++)
        {
            for (int c = 0; c < minefield[0].length; c++)
            {
                if (minefield[r][c] == bomb) continue;

                int count = 0;
                for (int nr = r - 1; nr <= r + 1; nr++)
                {
                    for (int nc = c - 1; nc <= c + 1; nc++)
                    {
                        if (inbounds(nr, nc, minefield))
                        {
                            if (minefield[nr][nc] == bomb) count++;
                        }
                    }
                }
                minefield[r][c] = count;
            }
        }
    }

    public static void drawBoard()
    {
        for (int r = 0; r < ROWS; r++)
        {
            for (int c = 0; c < COLS; c++)
            {
                if (revealed[r][c] == false)
                {
                    System.out.print("? ");
                }
                else
                {
                    if (minefield[r][c] != bomb)
                        System.out.print(minefield[r][c] + " ");
                    else
                        System.out.print("b ");
                }
            }
            System.out.println("");
        }
    }

    public static void play()
    {
        Scanner in = new Scanner(System.in);

        while (true)
        {
            System.out.print("choose space (row,col): ");
            String s = in.nextLine();

            int r = Integer.parseInt(s.substring(0, 1));
            int c = Integer.parseInt(s.substring(2, 3));

            if (r < 0 || r >= ROWS || c < 0 || c >= COLS)
            {
                System.out.println("out of bounds");
                continue;
            }

            if (revealed[r][c])
            {
                System.out.println("already revealed");
                continue;
            }

            if (minefield[r][c] == bomb)
            {
                revealed[r][c] = true;
                drawBoard();
                System.out.println("you hit a bomb. you lose.");
                break;
            }

            reveal(r, c);
            drawBoard();

            if (win())
            {
                System.out.println("you win!");
                break;
            }
        }

        in.close();
    }

    public static void reveal(int r, int c)
    {
        if (!inbounds(r, c, minefield)) return;
        if (revealed[r][c]) return;
        if (minefield[r][c] == bomb) return;

        revealed[r][c] = true;

        if (minefield[r][c] == 0)
        {
            reveal(r - 1, c);
            reveal(r + 1, c);
            reveal(r, c - 1);
            reveal(r, c + 1);
            reveal(r - 1, c - 1);
            reveal(r - 1, c + 1);
            reveal(r + 1, c - 1);
            reveal(r + 1, c + 1);
        }
    }

    public static boolean win()
    {
        for (int r = 0; r < ROWS; r++)
        {
            for (int c = 0; c < COLS; c++)
            {
                if (minefield[r][c] != bomb && revealed[r][c] == false)
                {
                    return false;
                }
            }
        }
        return true;
    }
}