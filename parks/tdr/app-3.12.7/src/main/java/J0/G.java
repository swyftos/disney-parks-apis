package J0;

import java.util.Collections;
import java.util.List;
import p267u5.AbstractC5173t;

/* JADX INFO: compiled from: TrackSelectionOverride.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public final class G {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final String f3171c = M0.G.y0(0);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final String f3172d = M0.G.y0(1);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final F f3173a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final AbstractC5173t<Integer> f3174b;

    public G(F f10, List<Integer> list) {
        if (!list.isEmpty() && (((Integer) Collections.min(list)).intValue() < 0 || ((Integer) Collections.max(list)).intValue() >= f10.f3166a)) {
            throw new IndexOutOfBoundsException();
        }
        this.f3173a = f10;
        this.f3174b = AbstractC5173t.v(list);
    }

    public int a() {
        return this.f3173a.f3168c;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && G.class == obj.getClass()) {
            G g10 = (G) obj;
            if (this.f3173a.equals(g10.f3173a) && this.f3174b.equals(g10.f3174b)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return this.f3173a.hashCode() + (this.f3174b.hashCode() * 31);
    }
}
