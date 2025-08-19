public class OnAddressLookupProgress {
    boolean shouldSucceed;
    boolean ran;

    public OnAddressLookupProgress(boolean shouldSucceed) {
        // this is technically a callback interfaces
        // which return void so we have no way of modeling
        // their effects. So we use booleans to say whether they execute successfully
        this.shouldSucceed = shouldSucceed;
    }

    public boolean geocodingInProgress() {
        ran = true;
        return shouldSucceed && true;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof OnAddressLookupProgress)) return false;
        OnAddressLookupProgress that = (OnAddressLookupProgress) o;
        return shouldSucceed == that.shouldSucceed && ran == that.ran;
    }
}