import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;

class Post {
    private String postText;
    private String imagePath;

    public Post(String postText, String imagePath) {
        this.postText = postText;
        this.imagePath = imagePath;
    }

    public String getPostText() {
        return postText;
    }

    public String getImagePath() {
        return imagePath;
    }

    @Override
    public String toString() {
        return "Post: " + postText + (imagePath != null ? ", Image: " + imagePath : "");
    }
}

class User {
    private String username;
    private ArrayList<Post> posts;

    public User(String username) {
        this.username = username;
        this.posts = new ArrayList<>();
    }

    public String getUsername() {
        return username;
    }

    public ArrayList<Post> getPosts() {
        return posts;
    }

    public void addPost(Post post) {
        posts.add(post);
    }

    public void updatePost(int index, Post post) {
        if (index >= 0 && index < posts.size()) {
            posts.set(index, post);
        }
    }

    public void removePost(int index) {
        if (index >= 0 && index < posts.size()) {
            posts.remove(index);
        }
    }

    public boolean hasPosts() {
        return !posts.isEmpty();
    }

    @Override
    public String toString() {
        return username;
    }
}

public class MainFrame extends JFrame {
    final private Font mainFont = new Font("Segoe print", Font.BOLD, 18);
    JTextField tfUsername, tfPostText, tfImagePath;
    JLabel lbWelcome, lbImageDisplay;
    ArrayList<User> users; // Dynamic array to hold users

    public void initialize() {
        users = new ArrayList<>(); // Initialize the ArrayList

        /** FORM PANEL */
        JLabel lbUsername = new JLabel("Username");
        lbUsername.setFont(mainFont);

        tfUsername = new JTextField();
        tfUsername.setFont(mainFont);

        JLabel lbPostText = new JLabel("Post Text");
        lbPostText.setFont(mainFont);

        tfPostText = new JTextField();
        tfPostText.setFont(mainFont);

        JLabel lbImage = new JLabel("Image Path");
        lbImage.setFont(mainFont);

        tfImagePath = new JTextField();
        tfImagePath.setFont(mainFont);
        tfImagePath.setEditable(false); // Make it non-editable

        JPanel formPanel = new JPanel();
        formPanel.setLayout(new GridLayout(5, 1, 5, 5));
        formPanel.add(lbUsername);
        formPanel.add(tfUsername);
        formPanel.add(lbPostText);
        formPanel.add(tfPostText);
        formPanel.add(lbImage);
        formPanel.add(tfImagePath);

        /** WELCOME PANEL */
        lbWelcome = new JLabel();
        lbWelcome.setFont(mainFont);

        /** IMAGE DISPLAY PANEL */
        lbImageDisplay = new JLabel();
        lbImageDisplay.setHorizontalAlignment(JLabel.CENTER);

        /** BUTTONS PANEL */
        JButton btnCreateUser  = new JButton("Create User");
        btnCreateUser .setFont(mainFont);
        btnCreateUser .addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String username = tfUsername.getText();
                if (!username.isEmpty()) {
                    users.add(new User(username));
                    lbWelcome.setText("User  " + username + " created.");
                }
            }
        });

        JButton btnAddPost = new JButton("Add Post");
        btnAddPost.setFont(mainFont);
        btnAddPost.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String username = tfUsername.getText();
                String postText = tfPostText.getText();
                String imagePath = tfImagePath.getText();

                User user = findUser (username);
                if (user != null) {
                    Post newPost = new Post(postText, imagePath);
                    user.addPost(newPost);
                    lbWelcome.setText("Post added for " + username);
                }
            }
        });

        JButton btnUpdatePost = new JButton("Update Post");
        btnUpdatePost.setFont(mainFont);
        btnUpdatePost.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String username = tfUsername.getText();
                String postText = tfPostText.getText();
                String imagePath = tfImagePath.getText();

                User user = findUser (username);
                if (user != null && !user.getPosts().isEmpty()) {
                    Post updatedPost = new Post(postText, imagePath);
                    user.updatePost(0, updatedPost); lbWelcome.setText("Post updated for " + username);
                }
            }
        });

        JButton btnDeleteUser  = new JButton("Delete User");
        btnDeleteUser .setFont(mainFont);
        btnDeleteUser .addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String username = tfUsername.getText();
                User user = findUser (username);
                if (user != null) {
                    if (!user.hasPosts()) {
                        users.remove(user);
                        lbWelcome.setText("User  " + username + " deleted.");
                    } else {
                        lbWelcome.setText("Cannot delete user " + username + " with existing posts.");
                    }
                }
            }
        });

        JButton btnDisplayUsers = new JButton("Display Users");
        btnDisplayUsers.setFont(mainFont);
        btnDisplayUsers.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                StringBuilder userList = new StringBuilder("Users:\n");
                for (User  user : users) {
                    userList.append(user.toString()).append("\n");
                }
                lbWelcome.setText(userList.toString());
            }
        });

        JButton btnDisplayPosts = new JButton("Display Posts");
        btnDisplayPosts.setFont(mainFont);
        btnDisplayPosts.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String username = tfUsername.getText();
                User user = findUser (username);
                if (user != null) {
                    StringBuilder postList = new StringBuilder("Posts for " + username + ":\n");
                    for (Post post : user.getPosts()) {
                        postList.append(post.toString()).append("\n");
                    }
                    lbWelcome.setText(postList.toString());
                } else {
                    lbWelcome.setText("User  " + username + " not found.");
                }
            }
        });

        JPanel buttonsPanel = new JPanel();
        buttonsPanel.setLayout(new GridLayout(1, 5, 2, 5));
        buttonsPanel.add(btnCreateUser );
        buttonsPanel.add(btnAddPost);
        buttonsPanel.add(btnUpdatePost);
        buttonsPanel.add(btnDeleteUser );
        buttonsPanel.add(btnDisplayUsers);
        buttonsPanel.add(btnDisplayPosts);

        JPanel mainPanel = new JPanel();
        mainPanel.setLayout(new BorderLayout());
        mainPanel.setBackground(new Color(128, 128, 255));
        mainPanel.add(formPanel, BorderLayout.NORTH);
        mainPanel.add(lbWelcome, BorderLayout.CENTER);
        mainPanel.add(buttonsPanel, BorderLayout.SOUTH);
        mainPanel.add(lbImageDisplay, BorderLayout.EAST); // Add image display to the main panel

        add(mainPanel);

        setTitle("User  and Post Management");
        setSize(600, 600);
        setMinimumSize(new Dimension(300, 400));
        setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);
        setVisible(true);
    }

    private User findUser (String username) {
        for (User  user : users) {
            if (user.getUsername().equals(username)) {
                return user;
            }
        }
        return null;
    }

    public static void main(String[] args) {
        MainFrame myFrame = new MainFrame();
        myFrame.initialize();
    }
}