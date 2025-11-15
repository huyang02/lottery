package dto;

public class Prize {
    private String item;
    private int weight;
    private int level;
    public Prize(String item, int weight, int level) {
        this.item = item;
        this.weight = weight;
        this.level = level;
    }
    public String getItem() { return item; }
    public int getWeight() { return weight; }
    public int getLevel() { return level; }
}
