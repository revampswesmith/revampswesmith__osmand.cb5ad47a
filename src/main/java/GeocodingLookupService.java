public class GeocodingLookupService {
    public Queue<AddressLookupRequest> lookupRequests;
    public LatLon currentRequestedLocation;
    private boolean searchDone;
    private String lastFoundAddress;

    public GeocodingLookupService() {
        this.lookupRequests = new Queue<>();
    }

    public void lookupAddress(AddressLookupRequest request) {
        for (AddressLookupRequest r : lookupRequests) {
            LatLon latLon = r.latLon;
            if (MapUtils.areLatLonEqual(latLon, request.latLon)) {
                request.latLon = latLon;
                break;
            }
        }
        lookupRequests.add(request);
    }

    private Location geocode(final LatLon latLon) {
        Location loc = new Location("");
        loc.setLatitude(latLon.getLatitude());
        loc.setLongitude(latLon.getLongitude());
        return loc;
    }

    private void toAddBackSize(int size) {}
    private void res2done(boolean res) {}
    private void res2notdone(boolean res) {}

    public void doInBackground() {
        List<AddressLookupRequest> toAddBack = new List<>();
        while (lookupRequests.size() > 0) {
            AddressLookupRequest r = lookupRequests.remove();
            if (r.geoCodingDone) {
                boolean res = r.uiResultCallback.geocodingDone("");
                if (!res) {
                    res2done(res);
                    toAddBack.add(r);
                }
                continue;
            } else {
                res2notdone(true);
                toAddBack.add(r);
            }
        }
        toAddBackSize(toAddBack.size());
        for (AddressLookupRequest request : toAddBack) {
            lookupRequests.add(request);
        }
    }

}