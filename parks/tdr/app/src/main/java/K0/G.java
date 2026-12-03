package K0;

import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: TrackSelectionOverride.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class G {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final String f1616c = N0.G.y0(0);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final String f1617d = N0.G.y0(1);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final F f1618a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final v5.t<Integer> f1619b;

    public G(F f5, List<Integer> list) {
        if (!list.isEmpty() && (((Integer) Collections.min(list)).intValue() < 0 || ((Integer) Collections.max(list)).intValue() >= f5.f1611a)) {
            throw new IndexOutOfBoundsException();
        }
        this.f1618a = f5;
        this.f1619b = v5.t.v(list);
    }

    public int a() {
        return this.f1618a.f1613c;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && G.class == obj.getClass()) {
            G g5 = (G) obj;
            if (this.f1618a.equals(g5.f1618a) && this.f1619b.equals(g5.f1619b)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return this.f1618a.hashCode() + (this.f1619b.hashCode() * 31);
    }
}
