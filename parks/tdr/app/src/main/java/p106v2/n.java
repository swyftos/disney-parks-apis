package p106v2;

import com.airbnb.lottie.a;
import java.util.Arrays;
import java.util.List;
import p082q2.c;
import p082q2.d;

/* JADX INFO: compiled from: ShapeGroup.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public class n implements b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f20352a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final List<b> f20353b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final boolean f20354c;

    public n(String str, List<b> list, boolean z4) {
        this.f20352a = str;
        this.f20353b = list;
        this.f20354c = z4;
    }

    @Override // p106v2.b
    public c a(a aVar, p110w2.a aVar2) {
        return new d(aVar, aVar2, this);
    }

    public List<b> b() {
        return this.f20353b;
    }

    public String c() {
        return this.f20352a;
    }

    public boolean d() {
        return this.f20354c;
    }

    public String toString() {
        return "ShapeGroup{name='" + this.f20352a + "' Shapes: " + Arrays.toString(this.f20353b.toArray()) + '}';
    }
}
