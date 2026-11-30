package ch;

import android.content.Context;
import java.security.MessageDigest;
import ug.m;
import wg.v;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public final class c<T> implements m<T> {
    private static final m<?> b = new c();

    private c() {
    }

    public static <T> c<T> c() {
        return (c) b;
    }

    @Override // ug.f
    public void a(MessageDigest messageDigest) {
    }

    @Override // ug.m
    public v<T> b(Context context, v<T> vVar, int i, int i2) {
        return vVar;
    }
}
