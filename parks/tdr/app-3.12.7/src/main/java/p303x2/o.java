package p303x2;

import java.io.IOException;
import p316y2.c;

/* JADX INFO: compiled from: IntegerParser.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public class o implements J<Integer> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final o f60352a = new o();

    private o() {
    }

    @Override // p303x2.J
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public Integer a(c cVar, float f10) throws IOException {
        return Integer.valueOf(Math.round(p.g(cVar) * f10));
    }
}
