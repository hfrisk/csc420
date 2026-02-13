package session2;

public record Band(String name, Float time) {
    @Override
    public String toString() {
        return this.name + " has a set time of " + this.time;
    }
}
