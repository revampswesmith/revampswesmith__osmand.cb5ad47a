public class MapUtils {
    public static double DEFAULT_LATLON_PRECISION = 2;
    public static boolean areLatLonEqual(LatLon l1, LatLon l2) {
        return areLatLonEqual(l1, l2, DEFAULT_LATLON_PRECISION);
    }

    public static double abs(double a) {
        return (a <= 0.0d) ? 0.0d - a : a;
    }

    public static boolean areLatLonEqual(LatLon l1, LatLon l2, double precision) {
        return l1 == null && l2 == null || l1 != null && l2 != null
                && areLatLonEqual(l1.getLatitude(), l1.getLongitude(), l2.getLatitude(), l2.getLongitude(), precision);
    }

    public static boolean areLatLonEqual(double lat1, double lon1, double lat2, double lon2, double precision) {
        return abs(lat1 - lat2) < precision && abs(lon1 - lon2) < precision;
    }
}
