package ke;

import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: dlr-dex\classes24.dex */
public class q implements c {
    private final String a;
    private final List<c> b;
    private final boolean c;

    public q(String str, List<c> list, boolean z) {
        this.a = str;
        this.b = list;
        this.c = z;
    }

    @Override // ke.c
    public de.c a(com.airbnb.lottie.p pVar, be.j jVar, le.b bVar) {
        return new de.d(pVar, bVar, this, jVar);
    }

    public List<c> b() {
        return this.b;
    }

    public String c() {
        return this.a;
    }

    public boolean d() {
        return this.c;
    }

    public String toString() {
        return "ShapeGroup{name='" + this.a + "' Shapes: " + Arrays.toString(this.b.toArray()) + '}';
    }
}
