package p120y2;

import java.io.IOException;
import p125z2.c;

/* JADX INFO: renamed from: y2.i, reason: case insensitive filesystem */
/* JADX INFO: compiled from: FloatParser.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public class C1473i implements J<Float> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final C1473i f21698a = new C1473i();

    private C1473i() {
    }

    @Override // p120y2.J
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public Float a(c cVar, float f5) throws IOException {
        return Float.valueOf(p.g(cVar) * f5);
    }
}
