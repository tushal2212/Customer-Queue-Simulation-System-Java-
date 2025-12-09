public class Parcel {
    private String parcelId;
    private double weight;
    private String destination;
    private boolean isProcessed;
    private boolean isReadyForCollection;

    public Parcel(String parcelId, double weight, String destination) {
        this.parcelId = parcelId;
        this.weight = weight;
        this.destination = destination;
        this.isProcessed = false;
        this.isReadyForCollection = false; // Initially not ready for collection
    }

    public String getParcelId() {
        return parcelId;
    }

    public double getWeight() {
        return weight;
    }

    public String getDestination() {
        return destination;
    }

    public boolean isProcessed() {
        return isProcessed;
    }

    public void setProcessed(boolean isProcessed) {
        this.isProcessed = isProcessed;
    }

    public boolean isReadyForCollection() {
        return isReadyForCollection;
    }

    public void setReadyForCollection(boolean isReadyForCollection) {
        this.isReadyForCollection = isReadyForCollection;
    }



    @Override
    public String toString() {
        return "Parcel[ID=" + parcelId + ", Weight=" + weight + ", Destination=" + destination + "]";
    }
}
