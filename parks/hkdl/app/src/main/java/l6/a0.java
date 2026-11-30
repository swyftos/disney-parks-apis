package l6;

import android.media.DeniedByServerException;
import android.media.MediaCryptoException;
import android.media.MediaDrmException;
import android.media.NotProvisionedException;
import androidx.media3.common.DrmInitData;
import g6.k2;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public interface a0 {

    public static final class a {
        private final byte[] a;
        private final String b;
        private final int c;

        public a(byte[] bArr, String str, int i) {
            this.a = bArr;
            this.b = str;
            this.c = i;
        }

        public byte[] a() {
            return this.a;
        }

        public String b() {
            return this.b;
        }
    }

    public interface b {
        void a(a0 a0Var, byte[] bArr, int i, int i2, byte[] bArr2);
    }

    public interface c {
        a0 a(UUID uuid);
    }

    public static final class d {
        private final byte[] a;
        private final String b;

        public d(byte[] bArr, String str) {
            this.a = bArr;
            this.b = str;
        }

        public byte[] a() {
            return this.a;
        }

        public String b() {
            return this.b;
        }
    }

    Map<String, String> a(byte[] bArr);

    d b();

    void c(b bVar);

    byte[] d() throws MediaDrmException;

    void e(byte[] bArr, byte[] bArr2);

    default void f(byte[] bArr, k2 k2Var) {
    }

    byte[] g(byte[] bArr, byte[] bArr2) throws DeniedByServerException, NotProvisionedException;

    void h(byte[] bArr) throws DeniedByServerException;

    int i();

    e6.b j(byte[] bArr) throws MediaCryptoException;

    boolean k(byte[] bArr, String str);

    void l(byte[] bArr);

    a m(byte[] bArr, List<DrmInitData.SchemeData> list, int i, HashMap<String, String> map) throws NotProvisionedException;

    void release();
}
