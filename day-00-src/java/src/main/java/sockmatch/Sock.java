package sockmatch;

public record Sock(int size, String color, String material, String pattern, int warmth) {
    public boolean hasSamePattern(Sock other) {
        return pattern.equals(other.pattern);
    }

    public boolean hasSameColor(Sock other) {
        return color.equals(other.color);
    }

    public boolean hasSameMaterial(Sock other) {
        return material.equals(other.material);
    }

    public boolean hasSameSize(Sock other) {
        return size == other.size;
    }

    public boolean hasSameWarmth(Sock other) {
        return warmth == other.warmth;
    }

    public boolean seemsIdentical(Sock other) {
        return this.hasSamePattern(other) && this.hasSameColor(other) && this.hasSameMaterial(other) && this.hasSameSize(other) && this.hasSameWarmth(other);
    }
}
