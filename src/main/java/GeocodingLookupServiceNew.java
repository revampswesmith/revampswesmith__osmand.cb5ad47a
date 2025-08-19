public class GeocodingLookupServiceNew {
    public Queue<LatLon> lookupLocations;
    public Map<LatLon, List<AddressLookupRequest>> addressLookupRequestsMap;
    public LatLon currentRequestedLocation;

    public GeocodingLookupServiceNew() {
        lookupLocations = new Queue<>();
        addressLookupRequestsMap = new Map<>();
        currentRequestedLocation = null;
    }
    public GeocodingLookupServiceNew(Queue<LatLon> v1, Map<LatLon, List<AddressLookupRequest>> v2, LatLon v3) {
        this.lookupLocations = v1;
        this.addressLookupRequestsMap = v2;
        this.currentRequestedLocation = v3;
    }

    public void lookupAddress(AddressLookupRequest request) {
        LatLon existingLocation = null;

        for (LatLon latLon : lookupLocations) {
            if (MapUtils.areLatLonEqual(latLon, request.latLon)) {
                existingLocation = latLon;
                request.latLon = latLon;
                break;
            }
        }

        if (existingLocation == null) {
            lookupLocations.add(request.latLon);
            addressLookupRequestsMap.put(request.latLon, new List<>());
        }
        addressLookupRequestsMap.get(request.latLon).add(request);

        if (currentRequestedLocation == null && !lookupLocations.isEmpty())
            currentRequestedLocation = lookupLocations.peek();

    }

    private void toAddBackSize(List<AddressLookupRequest> toAddBack) {}
    private void res2donenew(boolean res) {}
    private void res2notdonenew(boolean res) {}


    public void doInBackground() {
        List<AddressLookupRequest> toAddBack = new List<>();
        while (lookupLocations.size() > 0) {
            LatLon location = lookupLocations.poll();
            List<AddressLookupRequest> requests = addressLookupRequestsMap.get(location);
            for (AddressLookupRequest request : requests) {
                if (request.geoCodingDone) {
                    boolean res = request.uiResultCallback.geocodingDone("");
                    if (!res) {
                        res2donenew(res);
                        toAddBack.add(request);
                    }
                    continue;
                } else {
                    res2notdonenew(true);
                    toAddBack.add(request);
                }
            }
            addressLookupRequestsMap.remove(location);
        }
        toAddBackSize(toAddBack);
        for (AddressLookupRequest request : toAddBack) {
            if (!lookupLocations.contains(request.latLon))
                lookupLocations.add(request.latLon);
            if (!addressLookupRequestsMap.containsKey(request.latLon)) {
                addressLookupRequestsMap.put(request.latLon, new List<>());
            }
            addressLookupRequestsMap.get(request.latLon).add(request);
        }
        currentRequestedLocation = lookupLocations.peek();
    }

}