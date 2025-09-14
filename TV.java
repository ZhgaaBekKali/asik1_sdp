package Asik1_sdp;

public class TV {
    private final String model;
    private final String brand;
    private final int price;
    private final int screenSize;
    private final boolean isSmart;

    private TV(Builder builder) {
        this.model = builder.model;
        this.brand = builder.brand;
        this.price = builder.price;
        this.screenSize = builder.screenSize;
        this.isSmart = builder.isSmart;
    }

    public String getModel() { return model; }
    public String getBrand() { return brand; }
    public int getPrice() { return price; }
    public int getScreenSize() { return screenSize; }
    public boolean isSmart() { return isSmart; }

    @Override
    public String toString() {
        return String.format(
                "TV Specification:\n" +
                        "   • Model      : %s\n" +
                        "   • Brand      : %s\n" +
                        "   • Price      : $%d\n" +
                        "   • ScreenSize : %d\"\n" +
                        "   • Smart TV   : %s\n",
                model, brand, price, screenSize, isSmart ? "Yes" : "No"
        );
    }

    public static class Builder {
        private String model;
        private String brand;
        private int price;
        private int screenSize;
        private boolean isSmart;

        public Builder setModel(String model) {
            this.model = model;
            return this;
        }

        public Builder setBrand(String brand) {
            this.brand = brand;
            return this;
        }

        public Builder setPrice(int price) {
            this.price = price;
            return this;
        }

        public Builder setScreenSize(int screenSize) {
            this.screenSize = screenSize;
            return this;
        }

        public Builder setIsSmart(boolean isSmart) {
            this.isSmart = isSmart;
            return this;
        }

        public TV build() {
            return new TV(this);
        }
    }
}
