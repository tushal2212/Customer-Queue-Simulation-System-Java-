import java.util.HashMap;
import java.util.Map;

public class ParcelMap {
    private Map<String, Parcel> parcelMap;

    public ParcelMap() {
        parcelMap = new HashMap<>();
    }

    public void addParcel(Parcel parcel) {
        parcelMap.put(parcel.getParcelId(), parcel);
    }

    public Map<String, Parcel> getAllParcels() {
        return parcelMap;
    }

    public Parcel getParcel(String parcelId) {
        return parcelMap.get(parcelId);
    }
}
