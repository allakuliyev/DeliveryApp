public class FragileParcel extends Parcel {

    public FragileParcel(int weight, String description, String deliveryAddress, int sendDay) {
        super(weight, description, deliveryAddress, sendDay, 4);
    }

    @Override
    public void packageItem() {
        System.out.println("Посылка " + description + " обёрнута в защитную плёнку.");
        super.packageItem();
    }


}
