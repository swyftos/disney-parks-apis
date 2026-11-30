package androidx.media3.exoplayer.trackselection;

import java.util.List;
import x5.e0;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public final class s extends c {
    private final int a;
    private final Object b;

    public s(e0 e0Var, int i, int i2) {
        this(e0Var, i, i2, 0, null);
    }

    @Override // androidx.media3.exoplayer.trackselection.r
    public int getSelectedIndex() {
        return 0;
    }

    @Override // androidx.media3.exoplayer.trackselection.r
    public Object getSelectionData() {
        return this.b;
    }

    @Override // androidx.media3.exoplayer.trackselection.r
    public int getSelectionReason() {
        return this.a;
    }

    @Override // androidx.media3.exoplayer.trackselection.r
    public void updateSelectedTrack(long j, long j2, long j3, List<? extends a7.n> list, a7.o[] oVarArr) {
    }

    public s(e0 e0Var, int i, int i2, int i3, Object obj) {
        super(e0Var, new int[]{i}, i2);
        this.a = i3;
        this.b = obj;
    }
}
