package gp;

/* JADX INFO: loaded from: classes3.dex */
public interface a0 extends b0 {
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
