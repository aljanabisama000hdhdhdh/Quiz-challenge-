public abstract class Question implements Timed {
    private int id;
    private String text;
    private String category;
    private String difficulty;
    private int basePoints;

    public Question(int id, String text, String category, String difficulty, int basePoints) {
        if (id <= 0) {
            throw new IllegalArgumentException("ID must be positive.");
        }
        this.id = id;
        setText(text);
        setCategory(category);
        setDifficulty(difficulty);
        setBasePoints(basePoints);
    }

    public int getId() {
        return id;
    }

    public String getText() {
        return text;
    }

    public String getCategory() {
        return category;
    }

    public String getDifficulty() {
        return difficulty;
    }

    public int getBasePoints() {
        return basePoints;
    }

    public void setText(String text) {
        if (text == null || text.isBlank()) {
            throw new IllegalArgumentException("Question text cannot be empty.");
        }
        this.text = text.trim();
    }

    public void setCategory(String category) {
        if (category == null || category.isBlank()) {
            throw new IllegalArgumentException("Category cannot be empty.");
        }
        this.category = category.trim();
    }

    public void setDifficulty(String difficulty) {
        if (difficulty == null || difficulty.isBlank()) {
            throw new IllegalArgumentException("Difficulty cannot be empty.");
        }
        this.difficulty = difficulty.trim().toUpperCase();
    }

    public void setBasePoints(int basePoints) {
        if (basePoints <= 0) {
            throw new IllegalArgumentException("Points must be greater than 0.");
        }
        this.basePoints = basePoints;
    }

    public abstract boolean isCorrect(String answer);

    public abstract int points();

    public abstract String getType();

    @Override
    public int bonusFor(int secondsUsed) {
        if (secondsUsed < 0) {
            return 0;
        }
        int limit = timeLimitSeconds();
        if (secondsUsed >= limit) {
            return 0;
        }
        return (limit - secondsUsed) / 5;
    }

    @Override
    public String toString() {
        return "[" + getType() + "] #" + id + " (" + category + " | " + difficulty + "): " + text;
    }
}