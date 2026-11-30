package ro;

/* JADX INFO: loaded from: dlr-dex\classes35.dex */
public interface z extends a0 {
    int getIconResourceId();

    default int getSelectedTodaysInfoIcon() {
        return -1;
    }

    default int getTodaysInfoTabIndicatorColor() {
        return -1;
    }

    default int getUnselectedTodaysInfoIcon() {
        return -1;
    }
}
