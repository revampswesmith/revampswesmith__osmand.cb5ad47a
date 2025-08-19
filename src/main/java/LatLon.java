import java.io.Serializable;

public class LatLon implements Serializable {
    private double longitude;
    private double latitude;

    public LatLon(double latitude, double longitude) {
        this.latitude = latitude;
        this.longitude = longitude;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj)
            return true;
        if (!(obj instanceof LatLon))
            return false;
        LatLon other = (LatLon) obj;
        return this.latitude == other.latitude && this.longitude == other.longitude;
    }

    public double getLatitude() {
        return (double) latitude;
    }

    public double getLongitude() {
        return (double) longitude;
    }

}