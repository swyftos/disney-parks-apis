package o4;

import android.content.Context;
import android.os.Handler;
import java.security.Signature;
import javax.crypto.Cipher;
import javax.crypto.Mac;
import t4.f;

/* JADX INFO: loaded from: classes.dex */
@Deprecated
public class a {

    /* JADX INFO: renamed from: o4.a$a, reason: collision with other inner class name */
    public static abstract class AbstractC0240a {
    }

    private a() {
    }

    public static a b(Context context) {
        return new a();
    }

    @Deprecated
    public void a(b bVar, int i6, f fVar, AbstractC0240a abstractC0240a, Handler handler) {
    }

    public boolean c() {
        return false;
    }

    public boolean d() {
        return false;
    }

    public static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Signature f19726a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Cipher f19727b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final Mac f19728c;

        public b(Signature signature) {
            this.f19726a = signature;
            this.f19727b = null;
            this.f19728c = null;
        }

        public b(Cipher cipher) {
            this.f19727b = cipher;
            this.f19726a = null;
            this.f19728c = null;
        }

        public b(Mac mac) {
            this.f19728c = mac;
            this.f19727b = null;
            this.f19726a = null;
        }
    }
}
