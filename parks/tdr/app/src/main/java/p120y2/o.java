package p120y2;

import java.io.IOException;
import p125z2.c;

/* JADX INFO: compiled from: IntegerParser.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public class o implements J<Integer> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final o f21708a = new o();

    private o() {
    }

    @Override // p120y2.J
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public Integer a(c cVar, float f5) throws IOException {
        return Integer.valueOf(Math.round(p.g(cVar) * f5));
    }
}
