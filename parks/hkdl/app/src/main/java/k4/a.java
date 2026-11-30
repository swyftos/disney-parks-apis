package k4;

import android.content.Context;
import android.os.Handler;
import java.security.Signature;
import javax.crypto.Cipher;
import javax.crypto.Mac;
import p4.f;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
@Deprecated
public class a {

    /* JADX INFO: renamed from: k4.a$a, reason: collision with other inner class name */
    public static abstract class AbstractC0238a {
    }

    private a() {
    }

    public static a b(Context context) {
        return new a();
    }

    @Deprecated
    public void a(b bVar, int i6, f fVar, AbstractC0238a abstractC0238a, Handler handler) {
    }

    public boolean c() {
        return false;
    }

    public boolean d() {
        return false;
    }

    public static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Signature f19428a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Cipher f19429b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final Mac f19430c;

        public b(Signature signature) {
            this.f19428a = signature;
            this.f19429b = null;
            this.f19430c = null;
        }

        public b(Cipher cipher) {
            this.f19429b = cipher;
            this.f19428a = null;
            this.f19430c = null;
        }

        public b(Mac mac) {
            this.f19430c = mac;
            this.f19429b = null;
            this.f19428a = null;
        }
    }
}
