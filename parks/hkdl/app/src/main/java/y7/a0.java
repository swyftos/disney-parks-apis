package y7;

import e7.r0;
import java.util.ArrayList;
import z5.t0;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public final class a0 implements r0 {
    public final int a;
    public final com.google.common.primitives.f b;

    public a0(int i, int[] iArr) {
        this.a = i;
        this.b = iArr != null ? com.google.common.primitives.f.a(iArr) : com.google.common.primitives.f.f();
    }

    public String toString() {
        ArrayList arrayList = new ArrayList(this.b.e());
        for (int i = 0; i < this.b.e(); i++) {
            arrayList.add(t0.A1(this.b.b(i)));
        }
        return "UnsupportedBrands{major=" + t0.A1(this.a) + ", compatible=" + arrayList + "}";
    }
}
