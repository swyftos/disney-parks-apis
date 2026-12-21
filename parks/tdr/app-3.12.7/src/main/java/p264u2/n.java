package p264u2;

import com.airbnb.lottie.a;
import java.util.Arrays;
import java.util.List;
import p199p2.c;
import p199p2.d;

/* JADX INFO: compiled from: ShapeGroup.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public class n implements b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f54930a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final List<b> f54931b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final boolean f54932c;

    public n(String str, List<b> list, boolean z10) {
        this.f54930a = str;
        this.f54931b = list;
        this.f54932c = z10;
    }

    @Override // p264u2.b
    public c a(a aVar, p277v2.a aVar2) {
        return new d(aVar, aVar2, this);
    }

    public List<b> b() {
        return this.f54931b;
    }

    public String c() {
        return this.f54930a;
    }

    public boolean d() {
        return this.f54932c;
    }

    public String toString() {
        return "ShapeGroup{name='" + this.f54930a + "' Shapes: " + Arrays.toString(this.f54931b.toArray()) + '}';
    }
}
