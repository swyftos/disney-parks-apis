package e7;

import e6.e0;
import java.util.List;

/* JADX INFO: loaded from: classes13.dex */
public final class s extends c {
    private final int i;
    private final Object j;

    public s(e0 e0Var, int i, int i2) {
        this(e0Var, i, i2, 0, null);
    }

    @Override // e7.r
    public void d(long j, long j2, long j3, List<? extends c7.n> list, c7.o[] oVarArr) {
    }

    @Override // e7.r
    public int getSelectedIndex() {
        return 0;
    }

    @Override // e7.r
    public Object getSelectionData() {
        return this.j;
    }

    @Override // e7.r
    public int getSelectionReason() {
        return this.i;
    }

    public s(e0 e0Var, int i, int i2, int i3, Object obj) {
        super(e0Var, new int[]{i}, i2);
        this.i = i3;
        this.j = obj;
    }
}
