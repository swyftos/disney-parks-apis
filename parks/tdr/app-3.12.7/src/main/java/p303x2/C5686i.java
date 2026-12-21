package p303x2;

import java.io.IOException;
import p316y2.c;

/* JADX INFO: renamed from: x2.i, reason: case insensitive filesystem */
/* JADX INFO: compiled from: FloatParser.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public class C5686i implements J<Float> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final C5686i f60342a = new C5686i();

    private C5686i() {
    }

    @Override // p303x2.J
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public Float a(c cVar, float f10) throws IOException {
        return Float.valueOf(p.g(cVar) * f10);
    }
}
