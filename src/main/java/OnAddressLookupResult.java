public class OnAddressLookupResult {
    boolean shouldSucceed;
    boolean ran;

    public OnAddressLookupResult(boolean shouldSucceed) {
        // this is technically a callback interfaces
        // which return void so we have no way of modeling
        // their effects. So we use booleans to say whether they execute successfully
        this.shouldSucceed = shouldSucceed;
    }

    public boolean geocodingDone(String address) {
        this.ran = true;
        boolean res = shouldSucceed && true;
        return res;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof OnAddressLookupResult)) return false;
        OnAddressLookupResult that = (OnAddressLookupResult) o;
        return that.shouldSucceed == shouldSucceed && that.ran == ran;
    }
}