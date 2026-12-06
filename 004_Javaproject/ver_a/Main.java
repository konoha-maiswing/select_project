
import javax.swing.*; // Swingライブラリ ウィンドウなど画面部品
import java.awt.*;  // AWTライブラリ レイアウト設定に

public class Main extends JFrame {

    // 画面を切り替えるためのレイアウト
    CardLayout cardLayout; // 複数の画面を扱う型
    JPanel mainPanel; // タイトルとゲーム画面を管理するパネル(型)

    public Main() {

        // ウィンドウの設定
        setTitle("ゲーム"); // タイトル
        setSize(600, 400); // 画面サイズ
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE); // ウィンドウ閉じるボタン押した時の動作
        setLocationRelativeTo(null); // ウィンドウを画面中央に

        // 画面切り替えの設定
        // CardLayoutのインスタンスを作成する
        // このレイアウトを使うことで画面を切り替えられる
        cardLayout = new CardLayout();
        mainPanel = new JPanel(cardLayout);

        // タイトル画面
        JPanel titlePanel = new JPanel(); // 画面パネル作成
        titlePanel.setLayout(new GridBagLayout()); // レイアウト設定

        JButton startButton = new JButton("スタート");

        titlePanel.add(startButton);

        // ゲーム画面
        JPanel gamePanel = new JPanel();
        gamePanel.setLayout(new GridBagLayout());

        JButton backButton = new JButton("タイトルへ戻る");

        gamePanel.add(backButton);

        // 画面を登録
        mainPanel.add(titlePanel, "TITLE");
        mainPanel.add(gamePanel, "GAME");

        // スタートボタンを押したとき
        startButton.addActionListener(e -> {
            cardLayout.show(mainPanel, "GAME");
        });

        // タイトルへ戻るボタンを押したとき
        backButton.addActionListener(e -> {
            cardLayout.show(mainPanel, "TITLE");
        });

        // ウィンドウに画面を追加
        add(mainPanel);

        // 最初はタイトル画面を表示
        cardLayout.show(mainPanel, "TITLE");

        setVisible(true);
    }

    public static void main(String[] args) {
        new Main();
    }
}
