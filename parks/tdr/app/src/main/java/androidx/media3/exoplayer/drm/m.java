package androidx.media3.exoplayer.drm;

import S0.u1;
import android.media.DeniedByServerException;
import android.media.MediaCryptoException;
import android.media.MediaDrmException;
import android.media.NotProvisionedException;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;

/* JADX INFO: compiled from: ExoMediaDrm.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public interface m {

    /* JADX INFO: compiled from: ExoMediaDrm.java */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final byte[] f10666a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final String f10667b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final int f10668c;

        public a(byte[] bArr, String str, int i5) {
            this.f10666a = bArr;
            this.f10667b = str;
            this.f10668c = i5;
        }

        public byte[] a() {
            return this.f10666a;
        }

        public String b() {
            return this.f10667b;
        }
    }

    /* JADX INFO: compiled from: ExoMediaDrm.java */
    public interface b {
        void a(m mVar, byte[] bArr, int i5, int i6, byte[] bArr2);
    }

    /* JADX INFO: compiled from: ExoMediaDrm.java */
    public interface c {
        m a(UUID uuid);
    }

    /* JADX INFO: compiled from: ExoMediaDrm.java */
    public static final class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final byte[] f10669a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final String f10670b;

        public d(byte[] bArr, String str) {
            this.f10669a = bArr;
            this.f10670b = str;
        }

        public byte[] a() {
            return this.f10669a;
        }

        public String b() {
            return this.f10670b;
        }
    }

    void a();

    Map<String, String> b(byte[] bArr);

    d d();

    byte[] e() throws MediaDrmException;

    void f(byte[] bArr, byte[] bArr2);

    void g(byte[] bArr) throws DeniedByServerException;

    int h();

    Q0.b i(byte[] bArr) throws MediaCryptoException;

    boolean j(byte[] bArr, String str);

    void k(byte[] bArr);

    byte[] l(byte[] bArr, byte[] bArr2) throws DeniedByServerException, NotProvisionedException;

    void m(b bVar);

    a n(byte[] bArr, List<K0.m.b> list, int i5, HashMap<String, String> map) throws NotProvisionedException;

    default void c(byte[] bArr, u1 u1Var) {
    }
}
