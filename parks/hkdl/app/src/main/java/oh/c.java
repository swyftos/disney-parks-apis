package oh;

import java.security.MessageDigest;
import ug.f;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public final class c implements f {
    private static final c b = new c();

    private c() {
    }

    public static c c() {
        return b;
    }

    @Override // ug.f
    public void a(MessageDigest messageDigest) {
    }

    public String toString() {
        return "EmptySignature";
    }
}
