import java.util.ArrayList;

public class ParcelBox<T extends Parcel> {
    private ArrayList<T> parcels = new ArrayList<>();
    private final int maxBoxWeight;

    public ParcelBox(int sizeOfParcelBox) {
        this.maxBoxWeight = sizeOfParcelBox;
    }

    public void addParcels(T newParcel) {
        if (getCurrentBoxWeight() + newParcel.getWeight() > maxBoxWeight) {
            System.out.println("Превышен максимальный вес");
        } else  {
            parcels.add(newParcel);
            System.out.println("Посылка добавлена");
        }
    }
    public ArrayList<T> getAllParcels() {
        return parcels;
    }


    public int getMaxBoxWeight() {
        return maxBoxWeight;
    }

    public int getCurrentBoxWeight() {
        int currentBoxWeight = 0;
        for(T parcel : parcels) {
            currentBoxWeight += parcel.getWeight();
        }
        return currentBoxWeight;
    }
}
