package Asik1_sdp;

public class BuilderTV {

    public TV buildSmartTV() {
        return new TV.Builder()
                .setModel("QLED Q90T")
                .setBrand("Samsung")
                .setPrice(2000)
                .setScreenSize(65)
                .setIsSmart(true)
                .build();
    }

    public TV buildBudgetTV() {
        return new TV.Builder()
                .setModel("HD Basic")
                .setBrand("LG")
                .setPrice(500)
                .setScreenSize(32)
                .setIsSmart(false)
                .build();
    }
}
