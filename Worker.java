public class Worker {
    public double calculateFee(Parcel parcel) {
        return parcel.getWeight() * 10;
    }

    public void processParcel(Parcel parcel) {
        parcel.setProcessed(true);
        parcel.setReadyForCollection(true);
        Log.getInstance().logEvent("Parcel " + parcel.getParcelId() + " processed and ready for collection.");
    }

}
