import org.sosy_lab.sv_benchmarks.Verifier;

import java.util.Random;

public class Main {

    public static void main(String[] args) {
        testConstructor0();
        testDoInBackground();
        testLookupAddress();
    }

    public static void testLookupAddress() {
        AddressLookupRequest v0 = nondetAddressLookupRequest(1);
        AddressLookupRequest v1 = nondetAddressLookupRequest(1);
        Verifier.assume(v0.equals(v1));
        GeocodingLookupService o = nondetGeocodingLookupService(1);
        GeocodingLookupServiceNew n = nondetGeocodingLookupServiceNew(1);
        Verifier.assume(check(o, n));
        o.lookupAddress(v0);
        Verifier.assume(cex_harness(o));
        n.lookupAddress(v1);
        assert(check(o, n));
    }

    public static void testDoInBackground() {
        GeocodingLookupService o = nondetGeocodingLookupService(1);
        GeocodingLookupServiceNew n = nondetGeocodingLookupServiceNew(1);
        Verifier.assume(check(o, n));
        o.doInBackground();
        Verifier.assume(cex_harness(o));
        n.doInBackground();
        assert(check(o, n));
    }
    public static void testConstructor0() {
        GeocodingLookupService o = new GeocodingLookupService();
        Verifier.assume(cex_harness(o));
        GeocodingLookupServiceNew n = new GeocodingLookupServiceNew();
        assert(check(o, n));
    }
    public static GeocodingLookupService nondetGeocodingLookupService(int depth) {
        GeocodingLookupService r = new GeocodingLookupService();
        int i = 0;
        while(i < depth) {
            if (Verifier.nondetBoolean()) {
                AddressLookupRequest v0 = nondetAddressLookupRequest(depth);
                r.lookupAddress(v0);
            }
            i++;
        }
        return r;
    }

    public static GeocodingLookupServiceNew nondetGeocodingLookupServiceNew(int depth) {
        Queue<LatLon> v0 = nondetQueue_LatLon(depth);
        Map<LatLon, List<AddressLookupRequest>> v1 = nondetMap_LatLon_List_AddressLookupRequest(depth);
        LatLon v2 = Verifier.nondetBoolean() ? null : nondetLatLon(depth);
        GeocodingLookupServiceNew r = new GeocodingLookupServiceNew(v0, v1, v2);
        return r;
    }

    public static LatLon nondetLatLon(int depth) {
        double v0 = nondetDouble();
        double v1 = nondetDouble();
        LatLon r = new LatLon(v0, v1);
        return r;
    }

    public static double nondetDouble() {
        if (Verifier.nondetBoolean()) {
            return 0.0;
        } else if (Verifier.nondetBoolean()) {
            return 1.0;
        } else if (Verifier.nondetBoolean()) {
            return 2.0;
        } else if (Verifier.nondetBoolean()) {
            return 3.0;
        } else if (Verifier.nondetBoolean()) {
            return 4.0;
        } else if (Verifier.nondetBoolean()) {
            return 5.0;
        } else {
            return 6.0;
        }
    }
    public static Queue<LatLon> nondetQueue_LatLon(int depth) {
        Queue<LatLon> r = new Queue<>();
        int i = 0;
        while(i < depth) {
            if (Verifier.nondetBoolean()) {
                LatLon v0 = nondetLatLon(depth);
                r.add(v0);
            }
            i++;
        }
        return r;
    }
    public static List<AddressLookupRequest> nondetList_AddressLookupRequest(int depth) {
        List<AddressLookupRequest> r = new List<>();
        int i = 0;
        while(i < depth) {
            if (Verifier.nondetBoolean()) {
                AddressLookupRequest v0 = nondetAddressLookupRequest(depth);
                r.add(v0);
            }
            i++;
        }
        return r;
    }
    public static Map<LatLon, List<AddressLookupRequest>> nondetMap_LatLon_List_AddressLookupRequest(int depth) {
        Map<LatLon, List<AddressLookupRequest>> r = new Map<>();
        int i = 0;
        while(i < depth) {
            if (Verifier.nondetBoolean()) {
                LatLon v0 = nondetLatLon(depth);
                List<AddressLookupRequest> v1 = nondetList_AddressLookupRequest(depth);
                r.put(v0, v1);
            }
            i++;
        }
        return r;
    }
    public static AddressLookupRequest nondetAddressLookupRequest(int depth) {
        LatLon v0 = nondetLatLon(depth);
        OnAddressLookupResult v1 = nondetOnAddressLookupResult(depth);
        OnAddressLookupProgress v2 = nondetOnAddressLookupProgress(depth);
        AddressLookupRequest r = new AddressLookupRequest(v0, v1, v2, Verifier.nondetBoolean(), Verifier.nondetBoolean());
        return r;
    }
    public static OnAddressLookupResult nondetOnAddressLookupResult(int depth) {
        OnAddressLookupResult r = new OnAddressLookupResult(Verifier.nondetBoolean());
        return r;
    }
    public static OnAddressLookupProgress nondetOnAddressLookupProgress(int depth) {
        OnAddressLookupProgress r = new OnAddressLookupProgress(Verifier.nondetBoolean());
        return r;
    }
    public static boolean obj_equals(Object o1, Object o2) {
        if (o1 == null) return o2 == null;
        if (o2 == null) return o1 == null;
        if (o1 == o2) return true;
        return o1.equals(o2);
    }
    public static String nondetString(int i) {
        if (i == 0) return "a";
        if (i == 1) return "b";
        if (i == 2) return "c";
        if (i == 3) return "d";
        if (i == 4) return "A";
        if (i == 5) return "B";
        if (i == 6) return "C";
        return "D";
    }
    public static boolean cex_harness(GeocodingLookupService o) {
        GeocodingLookupServiceNew n = nondetGeocodingLookupServiceNew(2);
        return check(o, n);
    }

    public static boolean check(GeocodingLookupService o, GeocodingLookupServiceNew n) {
        if (n.lookupLocations == null || n.addressLookupRequestsMap == null || o.lookupRequests == null || n.addressLookupRequestsMap.size() != n.lookupLocations.size()) return false;
        for (AddressLookupRequest r : o.lookupRequests) {
            if (!n.addressLookupRequestsMap.containsKey(r.latLon)) return false;
            List<AddressLookupRequest> nrs = n.addressLookupRequestsMap.get(r.latLon);
            if (!nrs.contains(r)) return false;
        }
        for (LatLon l : n.addressLookupRequestsMap) {
            List<AddressLookupRequest> requests = n.addressLookupRequestsMap.get(l);
            if (!n.lookupLocations.contains(l) || requests.size() == 0) return false;
            for (AddressLookupRequest nr : n.addressLookupRequestsMap.get(l)) {
                if (!o.lookupRequests.contains(nr)) return false;
            }
        }
        return obj_equals(n.lookupLocations.peek(), n.currentRequestedLocation);
    }
}