package dto;

public class DrawResult {
    private String item;
    private int level;
    public DrawResult(String item, int level) {
        this.item = item;
        this.level = level;
    }
    public String getItem() { return item; }
    public int getLevel() { return level; }
}
