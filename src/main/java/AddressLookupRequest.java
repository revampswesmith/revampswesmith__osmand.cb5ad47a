public class AddressLookupRequest {

    public LatLon latLon;
    public OnAddressLookupResult uiResultCallback;
    public OnAddressLookupProgress uiProgressCallback;
    // adding these for call backs
    public boolean geoCodingDone;
    public boolean geocodingInProgress;

    public AddressLookupRequest(LatLon latLon, OnAddressLookupResult uiResultCallback,
                                OnAddressLookupProgress uiProgressCallback,
                                boolean geoCodingDone, boolean geocodingInProgress) {
        this.latLon = latLon;
        this.uiResultCallback = uiResultCallback;
        this.uiProgressCallback = uiProgressCallback;
        this.geoCodingDone = geoCodingDone;
        this.geocodingInProgress = geocodingInProgress;
    }

    public static boolean obj_equals(Object o1, Object o2) {
        if (o1 == null) return o2 == null;
        if (o2 == null) return o1 == null;
        if (o1 == o2) return true;
        return o1.equals(o2);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof AddressLookupRequest)) return false;
        AddressLookupRequest oa = (AddressLookupRequest) o;
        return obj_equals(oa.latLon, latLon)
                && obj_equals(oa.uiResultCallback, uiResultCallback)
                && obj_equals(oa.uiProgressCallback, uiProgressCallback)
                && oa.geoCodingDone == geoCodingDone
                && oa.geocodingInProgress == geocodingInProgress;
    }

    public LatLon getLatLon() {
        return latLon;
    }
}