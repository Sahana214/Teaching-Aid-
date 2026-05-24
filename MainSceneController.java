import javafx.animation.KeyFrame;
import javafx.animation.Timeline;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.layout.AnchorPane;
import javafx.scene.paint.Color;
import javafx.scene.shape.Rectangle;
import javafx.util.Duration;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import javafx.stage.FileChooser;
import javafx.scene.Node;
import java.util.concurrent.atomic.AtomicInteger;
public class MainSceneController 
{
    
    @FXML
    private AnchorPane root2pane;
    @FXML
    private AnchorPane inputPane;
    @FXML
    private ScrollPane scroll;
    @FXML
    private ScrollPane scroll1;
    @FXML
    private AnchorPane computation;
    @FXML
    private AnchorPane code;
    @FXML
    private Label messageLabel;
    private Button printButton;
    private Button printButton2;
    private Button refreshButton;
    private Button exitButton;
    private int numberOfElements;
    private List<TextField> elementFields = new ArrayList<>();
    private String currentAlgorithm;
    private int[] arr;
    private Rectangle[] bars;
    private Button pauseButton;
    private Button playButton;
    private Timeline timeline;


    @FXML
    private AnchorPane initialpane;
    
    @FXML
    private AnchorPane maininterface;

    @FXML
    private Button dsabutton;

    @FXML
    private Button sortbutton;

    @FXML
    private Button searchbutton;

    @FXML
    private Button backtomain;


    public void initialize() {
        maininterface.setVisible(true);
        scroll.setVisible(false);
        scroll1.setVisible(false);
    }
    
    // @FXML
    // void OnDsaButtonClick(ActionEvent event) {
    //     maininterface.setVisible(false);
    //     root1pane.setVisible(true);
    // }
    
    @FXML
    void OnSortButtonClick(ActionEvent event) {
        maininterface.setVisible(false);
        root2pane.setVisible(true);
    }
    @FXML
    void backtomain(ActionEvent event) {
        maininterface.setVisible(true);
        root2pane.setVisible(false);
    }
    
    // @FXML
    // void OnSearchButtonClick(ActionEvent event) {
    //     maininterface.setVisible(false);
    //     root3pane.setVisible(true);
    // }

    @FXML
    void OnBubSortClick(ActionEvent event) {
        currentAlgorithm = "Bubble Sort";
        initializeInputFields("Enter number of elements for Bubble Sort: ");
    }
    @FXML
    void OnSelSortClick(ActionEvent event) {
        currentAlgorithm = "Selection Sort";
        initializeInputFields("Enter number of elements for Selection Sort: ");
    }
    @FXML
    void OnInsSortClick(ActionEvent event) {
        currentAlgorithm = "Insertion Sort";
        initializeInputFields("Enter number of elements for Insertion Sort: ");
    }
    @FXML
    void OnMerSortClick(ActionEvent event) {
        currentAlgorithm = "Merge Sort";
        initializeInputFields("Enter number of elements for Merge Sort: ");
    }
    @FXML
    void OnQuiSortClick(ActionEvent event) {
        currentAlgorithm = "Quick Sort";
        initializeInputFields("Enter number of elements for Quick Sort: ");
    }
    private void initializeInputFields(String message) {
        inputPane.getChildren().clear();
        computation.getChildren().clear();
        scroll.setVisible(false);
        scroll1.setVisible(false);
        Label label = new Label(message);
        label.setLayoutX(30);
        label.setLayoutY(30);
        label.setId("msg1");
        TextField numElementsField = new TextField();
        numElementsField.setLayoutX(30);
        numElementsField.setLayoutY(60);
        Button submitButton = new Button("Submit");
        submitButton.setLayoutX(220);
        submitButton.setLayoutY(60);
        submitButton.setOnAction(e -> handleNumberOfElements(numElementsField));
        inputPane.getChildren().addAll(label, numElementsField, submitButton);
    }
    private void handleNumberOfElements(TextField numElementsField) {
        Label errorLabel = new Label();
        errorLabel.setLayoutX(30);
        errorLabel.setLayoutY(90);
        errorLabel.setStyle("-fx-text-fill: red;");
        inputPane.getChildren().add(errorLabel);
            String input = numElementsField.getText();
            try {
                numberOfElements = Integer.parseInt(input);
                errorLabel.setText("");
                errorLabel.setVisible(false);
                messageLabel = new Label("Enter " + numberOfElements + " elements:");
                messageLabel.setLayoutX(30);
                messageLabel.setLayoutY(110);
                messageLabel.setId("msg2");
                inputPane.getChildren().add(messageLabel);
                elementFields.clear();
                for (int i = 0; i < numberOfElements; i++) {
                    TextField elementField = new TextField();
                    elementField.setLayoutX(30 + (i * 50));
                    elementField.setLayoutY(150);
                    elementField.setPrefWidth(40);
                    elementFields.add(elementField);
                    inputPane.getChildren().add(elementField);
                }
                Button sortButton = new Button("Done");
                sortButton.setLayoutX(30);
                sortButton.setLayoutY(200);
                sortButton.setOnAction(e2 -> {
                    performOpn();
                });
                inputPane.getChildren().add(sortButton);
                computation.getChildren().clear();
                scroll.setVisible(false);
                scroll1.setVisible(false);
            } catch (NumberFormatException ex) {
                errorLabel.setText("Please enter a valid number!");
                errorLabel.setVisible(true);
                Timeline fadeOutTimeline= new Timeline(
            new KeyFrame(Duration.seconds(2), event -> inputPane.getChildren().remove(errorLabel))
        );
        fadeOutTimeline.play();
            }
    }
    private void performOpn() {
        //inputPane.getChildren().removeIf(node -> node instanceof Rectangle || node instanceof Label);
        inputPane.getChildren().removeIf(node -> { if (node instanceof Label) {
            String id = node.getId();
            return !("msg1".equals(id) || "msg2".equals(id));
        }
        return node instanceof Rectangle;
        });
        computation.getChildren().clear();
        scroll.setVisible(true);
        scroll.setContent(computation);
        computation.setPrefHeight(AnchorPane.USE_COMPUTED_SIZE);
        computation.setPrefWidth(AnchorPane.USE_COMPUTED_SIZE);
        scroll.setFitToWidth(true);
        code.getChildren().clear();
        scroll1.setVisible(true);
        scroll1.setContent(code);
        code.setPrefHeight(AnchorPane.USE_COMPUTED_SIZE);
        code.setPrefWidth(AnchorPane.USE_COMPUTED_SIZE);
        scroll1.setFitToWidth(false);
        switch (currentAlgorithm) {
            case "Bubble Sort":
                displaySortingCode("bubblesort.txt");
                performBubbleSort();
                break;
            case "Selection Sort":
                displaySortingCode("selectionsort.txt");
                performSelectionSort();
                break;
            case "Insertion Sort":
                displaySortingCode("insertionsort.txt");
                performInsertionSort();
                break;
            case "Merge Sort":
                displaySortingCode("mergesort.txt");
                performMergeSort();
                break;
            case "Quick Sort":
                displaySortingCode("quicksort.txt");
                performQuickSort();
                break;
        }
    }
    private void performBubbleSort() {
        rect();
        displayInitialArray();
        createBarGraph();
        animateBubbleSort();
        addButtons();
    }
    private void performSelectionSort(){
        rect();
        displayInitialArray();
        createBarGraph();
        animateSelectionSort();
        addButtons();
    }
    private void performInsertionSort() {
        rect();
        displayInitialArray();
        createBarGraph();
        animateInsertionSort();
        addButtons();
    }
    private void performMergeSort(){
        rect();
        displayInitialArray();
        createBarGraphM();
        animateMergeSort();
        addButtons();
    }
    private void performQuickSort() {
        rect();
        displayInitialArray();
        createBarGraph();
        animateQuickSort();
        addButtons();
    }
    private void rect(){
        arr = new int[numberOfElements];
            bars = new Rectangle[numberOfElements];
            for (int i = 0; i < numberOfElements; i++) {
                arr[i] = Integer.parseInt(elementFields.get(i).getText());
            }
        }       
    private void displaySortingCode(String filename) {
        try {
            File file = new File(filename);
            //System.out.println("File path:"+file.getAbsolutePath());
            if (!file.exists()) {
                System.out.println("File not found: " + filename);
                return;
            }
            BufferedReader reader = new BufferedReader(new FileReader(file));
            StringBuilder fileContent = new StringBuilder();
            String line;
            while ((line = reader.readLine()) != null) {
                fileContent.append(line).append("\n");
            }
            reader.close();
            String content = fileContent.toString();
            //System.out.println("File content read successfully:\n" + content);
            Label codeLabel = new Label(content);
            codeLabel.setWrapText(true);
            codeLabel.setMaxWidth(600); 
            code.getChildren().add(codeLabel);
            //System.out.println("Label added to the code AnchorPane successfully.");
            AnchorPane.setTopAnchor(codeLabel, 20.0);
            AnchorPane.setLeftAnchor(codeLabel, 20.0);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
    private void displayInitialArray() {
        addComputationStep("Original Array:\t\t" + arrayToString(arr), 20);
        addComputationStep("", computation.getChildren().size() * 20 + 20);        
    }
    private void createBarGraph() {
        double barStartY = 450;
        for (int i = 0; i < numberOfElements; i++) {
            Rectangle bar = new Rectangle(50 + i * 60, barStartY - arr[i] * 20, 40, arr[i] * 20);
            bar.setFill(Color.CORNFLOWERBLUE);
            bars[i] = bar;
            inputPane.getChildren().add(bar);
            Label barLabel = new Label(String.valueOf(arr[i]));
            barLabel.setLayoutX(50 + i * 60 + 10);
            barLabel.setLayoutY(barStartY + 5);
            barLabel.setStyle("-fx-font-weight: bold;");
            barLabel.setUserData(bar);
            inputPane.getChildren().add(barLabel);
        }
    }
    private void animateBubbleSort() {
        timeline = new Timeline();
        int totalSteps = 0;
        for (int pass = 0; pass < numberOfElements - 1; pass++) {
            for (int i = 0; i < numberOfElements - pass - 1; i++) {
                int finalPass = pass;
                int finalI = i;
                timeline.getKeyFrames().add(new KeyFrame(Duration.seconds(totalSteps++),
                    e -> {
                        addComputationStep("Pass " + (finalPass + 1) + ": i = " + finalI, computation.getChildren().size() * 20 + 20);
                        addComputationStep("Comparing " + arr[finalI] + " and " + arr[finalI + 1], computation.getChildren().size() * 20 + 20);
                        
                        if (arr[finalI] > arr[finalI + 1]) {
                            swapBars(finalI, finalI + 1);
                            addComputationStep("Swapped: " + arr[finalI] + " and " + arr[finalI + 1], computation.getChildren().size() * 20 + 20);
                        } else {
                            addComputationStep("No swap", computation.getChildren().size() * 20 + 20);
                        }
                        addComputationStep("Array: " + arrayToString(arr), computation.getChildren().size() * 20 + 20);
                        addComputationStep("", computation.getChildren().size() * 20 + 20);
                    }
                ));
            }
        }
        timeline.getKeyFrames().add(new KeyFrame(Duration.seconds(totalSteps),
            e -> addComputationStep("Sorted Array: " + arrayToString(arr), computation.getChildren().size() * 20 + 20)
        ));

        timeline.pause();
    }

    // private void displaySortedArray() {
    //     addComputationStep("Sorted Array:\t\t" + arrayToString(arr), 20);
    //     addComputationStep("", computation.getChildren().size() * 20 + 20);        
    // }

    private void animateSelectionSort() {
        timeline = new Timeline();
        int totalSteps = 0;
        for (int i = 0; i < numberOfElements - 1; i++) {
            int finalI = i;
            timeline.getKeyFrames().add(new KeyFrame(Duration.seconds(totalSteps++),
                e -> {
                    addComputationStep("Pass " + (finalI + 1), computation.getChildren().size() * 20 + 20);
                    addComputationStep("Finding minimum from index " + finalI, computation.getChildren().size() * 20 + 20);
                    int minIndex = finalI;
                    for (int j = finalI + 1; j < numberOfElements; j++) {
                        addComputationStep("Comparing " + arr[minIndex] + " and " + arr[j], computation.getChildren().size() * 20 + 20);
                        if (arr[j] < arr[minIndex]) {
                            minIndex = j;
                        }
                    }
                    if (minIndex != finalI) {
                        swapBars(finalI, minIndex);
                        addComputationStep("Swapped: " + arr[finalI] + " and " + arr[minIndex], computation.getChildren().size() * 20 + 20);
                    } else {
                        addComputationStep("No swap", computation.getChildren().size() * 20 + 20);
                    }
                    addComputationStep("Array: " + arrayToString(arr), computation.getChildren().size() * 20 + 20);
                    addComputationStep("", computation.getChildren().size() * 20 + 20);
                }
            ));
        }
        timeline.getKeyFrames().add(new KeyFrame(Duration.seconds(totalSteps),
            e -> addComputationStep("Sorted Array: " + arrayToString(arr), computation.getChildren().size() * 20 + 20)
        ));
        timeline.pause();
    }
    private void animateInsertionSort() {
        timeline = new Timeline();
        int totalSteps = 0;
        for (int i = 1; i < numberOfElements; i++) {
            int key = arr[i];
            AtomicInteger iAtomic = new AtomicInteger(i);
            AtomicInteger jAtomic = new AtomicInteger(i - 1);
            timeline.getKeyFrames().add(new KeyFrame(Duration.seconds(totalSteps++),
                e -> {
                    int iLocal = iAtomic.get(); 
                    int jLocal = jAtomic.get();
                    addComputationStep("Pass " + (iLocal) + ": Insert element " + key, computation.getChildren().size() * 20 + 20);
                    addComputationStep("Comparing " + key + " with " + arr[jLocal], computation.getChildren().size() * 20 + 20);
                    while (jLocal >= 0 && arr[jLocal] > key) {
                        swapBars(jLocal, jLocal + 1);
                        addComputationStep("Shifting " + arr[jLocal] + " to the right", computation.getChildren().size() * 20 + 20);
                        addComputationStep("Array: " + arrayToString(arr), computation.getChildren().size() * 20 + 20);
                        jAtomic.set(jAtomic.get() - 1);
                        jLocal = jAtomic.get();
                    }
                    arr[jLocal + 1] = key;
                    addComputationStep("Inserted " + key + " at position " + (jLocal + 1), computation.getChildren().size() * 20 + 20);
                    addComputationStep("Array: " + arrayToString(arr), computation.getChildren().size() * 20 + 20);
                    addComputationStep("", computation.getChildren().size() * 20 + 20);
                }
            ));
        }
        timeline.getKeyFrames().add(new KeyFrame(Duration.seconds(totalSteps),
            e -> addComputationStep("Sorted Array: " + arrayToString(arr), computation.getChildren().size() * 20 + 20)
        ));
        timeline.pause();
    }
    
    private Label[] barLabels;
    double barStartY = 450;

private void createBarGraphM() {
    barLabels = new Label[numberOfElements];
    for (int i = 0; i < numberOfElements; i++) {
        Rectangle bar = new Rectangle(50 + i * 60, barStartY - arr[i] * 20, 40, arr[i] * 20);
        bar.setFill(Color.CORNFLOWERBLUE);
        bars[i] = bar;

        // Create labels for each bar
        Label barLabel = new Label(String.valueOf(arr[i]));
        barLabel.setLayoutX(50 + i * 60 + 10);
        barLabel.setLayoutY(barStartY + 5);
        barLabel.setStyle("-fx-font-weight: bold;");
        barLabels[i] = barLabel;
        inputPane.getChildren().addAll(bar, barLabel);
    }
}
    private void animateMergeSort() {
        timeline = new Timeline();
        int totalSteps=0;
        mergeSortAnimation(0, numberOfElements - 1,totalSteps);
        timeline.setOnFinished(e -> {
            addComputationStep("", computation.getChildren().size() * 20 + 20);
            addComputationStep("Sorted Array: " + arrayToString(arr), computation.getChildren().size() * 20 + 20); // Display the sorted array in the computation pane
        });
        timeline.setCycleCount(1);
        timeline.pause();
        
    }   
    private void mergeSortAnimation(int left, int right,int totalSteps) {
        if (left < right) {
            int mid = (left + right) / 2;
            timeline.getKeyFrames().add(new KeyFrame(Duration.seconds(totalSteps++),
                e -> {
                    addComputationStep("Divide: Sorting left half of array [" + left + " to " + mid + "]", 
                                        computation.getChildren().size() * 20 + 20);
                }
            ));
            mergeSortAnimation(left, mid,totalSteps);
            timeline.getKeyFrames().add(new KeyFrame(Duration.seconds(totalSteps++),
                e -> {
                    addComputationStep("Divide: Sorting right half of array [" + (mid + 1) + " to " + right + "]", 
                                        computation.getChildren().size() * 20 + 20);
                }
            ));
            mergeSortAnimation(mid + 1, right,totalSteps);
            KeyFrame mergeFrame = new KeyFrame(Duration.seconds(timeline.getKeyFrames().size() + 1), e -> {
                merge(left, mid, right);
            });
            timeline.getKeyFrames().add(mergeFrame);
        }
    }
    private void merge(int left, int mid, int right) {
        int n1 = mid - left + 1;
        int n2 = right - mid;
        int[] L = new int[n1];
        int[] R = new int[n2];
        for (int i = 0; i < n1; i++) L[i] = arr[left + i];
        for (int j = 0; j < n2; j++) R[j] = arr[mid + 1 + j];
        int i = 0, j = 0, k = left;
        while (i < n1 && j < n2) {
            if (L[i] <= R[j]) {
                updateBar(k, L[i]);
                arr[k] = L[i++];
            } else {
                updateBar(k, R[j]);
                arr[k] = R[j++];
            }
          addComputationStep("Insert " + arr[k] + " at position " +k,
                                         computation.getChildren().size() * 20 + 20);
          k++;           
        }
        while (i < n1) {
            updateBar(k, L[i]);
            arr[k] = L[i++];
            addComputationStep("Insert remaining " + arr[k] + " from leftArray at position " + k,
                                         computation.getChildren().size() * 20 + 20);
            k++;
        }
        while (j < n2) {
            updateBar(k, R[j]);
            arr[k] = R[j++];
            addComputationStep("Insert remaining " + arr[k] + " from rightArray at position " + k,
                                         computation.getChildren().size() * 20 + 20);
            k++;
        }
        addComputationStep("Merged Array: " + arrayToString(arr),
                                     computation.getChildren().size() * 20 + 20);
    }
    private void updateBar(int index, int value) {
        bars[index].setHeight(value * 20);
        bars[index].setY(450 - value * 20);
    
        // Update the text of the label at the same index
        barLabels[index].setText(String.valueOf(value));
        barLabels[index].setLayoutY(barStartY + 5);
        //bars[index].setFill(Color.DARKORANGE);
        Timeline colorReset = new Timeline(
            new KeyFrame(Duration.millis(500), e -> bars[index].setFill(Color.CORNFLOWERBLUE))
        );
        colorReset.play();
    }

    private void animateQuickSort() {
        timeline = new Timeline();
        AtomicInteger totalSteps = new AtomicInteger(0);
        quickSortHelper(0, numberOfElements - 1, totalSteps, Arrays.copyOf(arr, arr.length));
        timeline.getKeyFrames().add(new KeyFrame(Duration.seconds(totalSteps.getAndIncrement()),
            e -> {
                addComputationStep("", computation.getChildren().size() * 20 + 20);
                addComputationStep("Sorted Array: " + arrayToString(arr), computation.getChildren().size() * 20 + 20);
            }
        ));
        timeline.pause();
    }
    
    private void quickSortHelper(int low, int high, AtomicInteger totalSteps, int[] snapshotArray) {
        if (low < high) {
            int[] currentSnapshot = Arrays.copyOf(snapshotArray, snapshotArray.length);
            int pivotIndex = partition(low, high, totalSteps, currentSnapshot);
            timeline.getKeyFrames().add(new KeyFrame(Duration.seconds(totalSteps.getAndIncrement()),
                e -> addComputationStep("Sorting left subarray [" + low + " to " + (pivotIndex - 1) + "]", computation.getChildren().size() * 20 + 20)
            ));
            quickSortHelper(low, pivotIndex - 1, totalSteps, Arrays.copyOf(currentSnapshot, currentSnapshot.length));
            timeline.getKeyFrames().add(new KeyFrame(Duration.seconds(totalSteps.getAndIncrement()),
                e -> addComputationStep("Sorting right subarray [" + (pivotIndex + 1) + " to " + high + "]", computation.getChildren().size() * 20 + 20)
            ));
            quickSortHelper(pivotIndex + 1, high, totalSteps, Arrays.copyOf(currentSnapshot, currentSnapshot.length));
        }
    }
    
    private int partition(int low, int high, AtomicInteger totalSteps, int[] snapshotArray) {
        int pivot = snapshotArray[high];
        int i = low - 1;
        timeline.getKeyFrames().add(new KeyFrame(Duration.seconds(totalSteps.getAndIncrement()),
            e -> addComputationStep("Pivot chosen: " + pivot, computation.getChildren().size() * 20 + 20)
        ));
        for (int j = low; j <= high - 1; j++) {
            final int currentJ = j;
            int currentElement = snapshotArray[currentJ];
            timeline.getKeyFrames().add(new KeyFrame(Duration.seconds(totalSteps.getAndIncrement()),
                e -> addComputationStep("Comparing " + currentElement + " with pivot " + pivot, computation.getChildren().size() * 20 + 20)
            ));
    
            if (currentElement < pivot) {
                i++;
                final int finali=i;
                //final int fcurrentJ=currentJ;
                 // Update UI
                timeline.getKeyFrames().add(new KeyFrame(Duration.seconds(totalSteps.getAndIncrement()),
                    e ->{addComputationStep("Swapped: " + snapshotArray[finali] + " with " + currentElement, computation.getChildren().size() * 20 + 20);
                    swapBars(finali, currentJ);
                    }
                    ));
    
                // Update snapshot after swapping
                int temp = snapshotArray[i];
                snapshotArray[i] = snapshotArray[currentJ];
                snapshotArray[currentJ] = temp;
            }
        }
    
        // Place pivot in correct position
        
        final int finali=i;
        timeline.getKeyFrames().add(new KeyFrame(Duration.seconds(totalSteps.getAndIncrement()),
            e -> {addComputationStep("Placed pivot " + pivot + " at position " + (finali + 1), computation.getChildren().size() * 20 + 20);
            swapBars(finali + 1, high);
            }
        ));
    
        // Update snapshot after placing pivot
        int temp = snapshotArray[i + 1];
        snapshotArray[i + 1] = snapshotArray[high];
        snapshotArray[high] = temp;
    
        return i + 1;
    }
    
    
    private void addComputationStep(String message, int yPosition) {
        Label stepLabel = new Label(message);
        stepLabel.setLayoutX(10);
        stepLabel.setLayoutY(yPosition);
        if (message.startsWith("Original Array") || message.startsWith("Sorted Array") || message.startsWith("Pivot chosen:")) {
            stepLabel.setStyle("-fx-font-weight: bold;");
        }
        computation.getChildren().add(stepLabel);
        scroll.setVvalue(1.0);
    }

    private void swapBars(int i, int j) {
        int temp = arr[i];
        arr[i] = arr[j];
        arr[j] = temp;
        double tempX = bars[i].getX();
        bars[i].setX(bars[j].getX());
        bars[j].setX(tempX);
        Rectangle tempBar = bars[i];
        bars[i] = bars[j];
        bars[j] = tempBar;
        for (Node node : inputPane.getChildren()) {
            if (node instanceof Label) {
                Label label = (Label) node;
                if (label.getUserData() == bars[i]) {
                    label.setLayoutX(bars[i].getX() + 10); 
                } else if (label.getUserData() == bars[j]) {
                    label.setLayoutX(bars[j].getX() + 10);
                }
            }
        }
    }
    private void addButtons() {
        printButton = new Button("Save Steps");
        printButton.setLayoutX(1050);
        printButton.setLayoutY(600);
        printButton.setOnAction(e -> handlePrintOperation("computation"));
        inputPane.getChildren().add(printButton);
        refreshButton = new Button("Refresh");
        refreshButton.setLayoutX(600);
        refreshButton.setLayoutY(680);
        refreshButton.setOnAction(e -> handleRefreshOperation());
        inputPane.getChildren().add(refreshButton);
        exitButton = new Button("Exit");
        exitButton.setLayoutX(800);
        exitButton.setLayoutY(680);
        exitButton.setOnAction(e -> handleExitOperation());
        inputPane.getChildren().add(exitButton);
        printButton2 = new Button("Save Code");
        printButton2.setLayoutX(1600);
        printButton2.setLayoutY(600);
        printButton2.setOnAction(e -> handlePrintOperation("code"));
        inputPane.getChildren().add(printButton2);
        pauseButton = new Button("Pause");
        pauseButton.setLayoutX(300);
        pauseButton.setLayoutY(520);
        pauseButton.setOnAction(e -> timeline.pause());
        playButton = new Button("Play");
        playButton.setLayoutX(400);
        playButton.setLayoutY(520);
        playButton.setOnAction(e -> {
            if (isSortedArrayDisplayed()) {
                showWarningMessage();
            } else {
                timeline.play();
            }
        });
        inputPane.getChildren().addAll(pauseButton, playButton);
        Slider speedSlider = new Slider(0.1, 5.0, 1.0); 
        speedSlider.setLayoutX(500);
        speedSlider.setLayoutY(100);
        speedSlider.setShowTickLabels(true);
        speedSlider.setShowTickMarks(true);
        speedSlider.setMajorTickUnit(1);
        speedSlider.setMinorTickCount(4);
        speedSlider.setBlockIncrement(0.1);
        speedSlider.setPrefWidth(200);
        speedSlider.setTooltip(new Tooltip("Adjust Speed"));
        timeline.rateProperty().bind(speedSlider.valueProperty());
        inputPane.getChildren().add(speedSlider);
        printButton.setStyle("-fx-font-weight: bold; -fx-text-fill: blue;");
    printButton2.setStyle("-fx-font-weight: bold; -fx-text-fill: blue;");
    refreshButton.setStyle("-fx-font-weight: bold; -fx-text-fill: black;");
    exitButton.setStyle("-fx-font-weight: bold; -fx-text-fill: red;");
    playButton.setStyle("-fx-background-color: green; -fx-text-fill: white;");
    pauseButton.setStyle("-fx-background-color: orange; -fx-text-fill: white;");
    Label computationLabel = new Label("Computation");
    computationLabel.setStyle("-fx-font-weight: bold; -fx-font-size: 20;");
    computationLabel.setLayoutX(1000);
    computationLabel.setLayoutY(60);
    inputPane.getChildren().add(computationLabel);
    Label sortingcodeLabel = new Label("Sorting Code");
    sortingcodeLabel.setStyle("-fx-font-weight: bold; -fx-font-size: 20;");
    sortingcodeLabel.setLayoutX(1550);
    sortingcodeLabel.setLayoutY(60);
    inputPane.getChildren().add(sortingcodeLabel);
}
    private boolean isSortedArrayDisplayed() {
        for (Node node : computation.getChildren()) {
            if (node instanceof Label && ((Label) node).getText().startsWith("Sorted Array:")) {
                return true;
            }
        }
        return false;
    }
    private void showWarningMessage() {
        Label warningLabel = new Label("Array is already sorted!");
        warningLabel.setStyle("-fx-text-fill: red; -fx-font-size: 12px; -fx-font-weight: bold;");
        warningLabel.setLayoutX(playButton.getLayoutX()); 
        warningLabel.setLayoutY(playButton.getLayoutY() + 40); 
        inputPane.getChildren().add(warningLabel);
        Timeline fadeOutTimeline = new Timeline(
            new KeyFrame(Duration.seconds(2), event -> inputPane.getChildren().remove(warningLabel))
        );
        fadeOutTimeline.play();
    }
    private void handlePrintOperation(String contentType) {
        String outputContent = getOutputContent(contentType);
        if (outputContent != null && !outputContent.isEmpty()) {
            FileChooser fileChooser = new FileChooser();
            fileChooser.setTitle("Save Output");
            fileChooser.getExtensionFilters().add(new FileChooser.ExtensionFilter("Text Files", "*.txt"));
            File file = fileChooser.showSaveDialog(inputPane.getScene().getWindow());
            if (file != null) {
                try (PrintWriter writer = new PrintWriter(new FileWriter(file))) {
                    writer.println(outputContent);
                    showConfirmationDialog("Save File", "File saved successfully!");
                } catch (IOException e) {
                    showErrorDialog("Save Error", "An error occurred while saving the file.");
                    e.printStackTrace();
                }
            }
        } else {
            showErrorDialog("Output Error", "Output content is empty. Nothing to save.");
        }
    }
    private String getOutputContent(String contentType) {
        StringBuilder sb = new StringBuilder();
        AnchorPane anchorPaneToPrint = (contentType.equals("computation")) ? computation : code;
        for (Node node : anchorPaneToPrint.getChildren()) {
            if (node instanceof Label) {
                sb.append(((Label) node).getText()).append("\n");
            }
        }    
        return sb.toString();
    }   
    private void showConfirmationDialog(String title, String message) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle(title);
        alert.setContentText(message);
        alert.showAndWait();
    }   
    private void showErrorDialog(String title, String message) {
        Alert alert = new Alert(Alert.AlertType.ERROR);
        alert.setTitle(title);
        alert.setContentText(message);
        alert.showAndWait();
    }
    private void handleRefreshOperation() {
        inputPane.getChildren().clear();
        computation.getChildren().clear();
        scroll.setVisible(false);
        scroll1.setVisible(false);
        numberOfElements = 0;
        elementFields.clear();        
    }
    private void handleExitOperation() {
        Alert alert = new Alert(Alert.AlertType.CONFIRMATION);
        alert.setTitle("Exit");
        alert.setHeaderText("Are you sure you want to exit?");
        alert.setContentText("All your current Progress will be lost.");
        alert.showAndWait().ifPresent(response -> {
            if (response == ButtonType.OK) {
                System.exit(0);
            }
    });
    }       
    private String arrayToString(int[] arr) {
        StringBuilder sb = new StringBuilder();
        for (int num : arr) {
            sb.append(num).append("\t");
        }
        return sb.toString().trim();
    }
}