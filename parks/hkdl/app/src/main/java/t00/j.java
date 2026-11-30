package t00;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
public class j implements Comparable<j> {
    private int count;
    private boolean isRefunded;
    private final int itemType;

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public int compareTo(j jVar) {
        return this.itemType - jVar.d();
    }

    public int c() {
        return this.count;
    }

    public int d() {
        return this.itemType;
    }

    public boolean e() {
        return this.isRefunded;
    }
}
