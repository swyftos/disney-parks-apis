package h0;

import kotlin.Metadata;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\n\b\u0001\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006R\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\t\u0010\nR\u001a\u0010\u0004\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u000b\u0010\b\u001a\u0004\b\u0007\u0010\n¨\u0006\f"}, d2 = {"Lh0/n0;", "Lh0/m0;", "", "index", "mainAxisSize", "<init>", "(II)V", "a", "I", "getIndex", "()I", "b", "foundation_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class n0 implements m0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final int index;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final int mainAxisSize;

    public n0(int i6, int i7) {
        this.index = i6;
        this.mainAxisSize = i7;
    }

    @Override // h0.m0
    /* JADX INFO: renamed from: a, reason: from getter */
    public int getMainAxisSize() {
        return this.mainAxisSize;
    }

    @Override // h0.m0
    public int getIndex() {
        return this.index;
    }
}
