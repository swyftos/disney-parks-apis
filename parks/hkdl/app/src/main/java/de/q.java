package de;

import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: hkdl-dex\classes12.dex */
public class q implements c {
    private final String a;
    private final List<c> b;
    private final boolean c;

    public q(String str, List<c> list, boolean z) {
        this.a = str;
        this.b = list;
        this.c = z;
    }

    @Override // de.c
    public wd.c a(com.airbnb.lottie.p pVar, ud.j jVar, ee.b bVar) {
        return new wd.d(pVar, bVar, this, jVar);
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
