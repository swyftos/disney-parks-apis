package rh;

import java.security.MessageDigest;
import xg.f;

/* JADX INFO: loaded from: dlr-dex\classes13.dex */
public final class c implements f {
    private static final c b = new c();

    private c() {
    }

    public static c c() {
        return b;
    }

    @Override // xg.f
    public void a(MessageDigest messageDigest) {
    }

    public String toString() {
        return "EmptySignature";
    }
}
