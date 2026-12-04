package F3;

import android.content.Context;
import java.security.MessageDigest;
import p116x3.l;

/* JADX INFO: compiled from: UnitTransformation.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class c<T> implements l<T> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final l<?> f939b = new c();

    private c() {
    }

    public static <T> c<T> c() {
        return (c) f939b;
    }

    @Override // p116x3.e
    public void b(MessageDigest messageDigest) {
    }

    @Override // p116x3.l
    public p126z3.c<T> a(Context context, p126z3.c<T> cVar, int i5, int i6) {
        return cVar;
    }
}
