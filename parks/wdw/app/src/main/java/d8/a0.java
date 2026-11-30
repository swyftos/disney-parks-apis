package d8;

import h6.q0;
import j7.r0;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes13.dex */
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
            arrayList.add(q0.w1(this.b.b(i)));
        }
        return "UnsupportedBrands{major=" + q0.w1(this.a) + ", compatible=" + arrayList + "}";
    }
}
