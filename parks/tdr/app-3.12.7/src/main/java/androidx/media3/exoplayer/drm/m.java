package androidx.media3.exoplayer.drm;

import R0.u1;
import android.media.DeniedByServerException;
import android.media.MediaCryptoException;
import android.media.MediaDrmException;
import android.media.NotProvisionedException;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;

/* JADX INFO: compiled from: ExoMediaDrm.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public interface m {

    /* JADX INFO: compiled from: ExoMediaDrm.java */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final byte[] f20018a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final String f20019b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final int f20020c;

        public a(byte[] bArr, String str, int i10) {
            this.f20018a = bArr;
            this.f20019b = str;
            this.f20020c = i10;
        }

        public byte[] a() {
            return this.f20018a;
        }

        public String b() {
            return this.f20019b;
        }
    }

    /* JADX INFO: compiled from: ExoMediaDrm.java */
    public interface b {
        void a(m mVar, byte[] bArr, int i10, int i11, byte[] bArr2);
    }

    /* JADX INFO: compiled from: ExoMediaDrm.java */
    public interface c {
        m a(UUID uuid);
    }

    /* JADX INFO: compiled from: ExoMediaDrm.java */
    public static final class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final byte[] f20021a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final String f20022b;

        public d(byte[] bArr, String str) {
            this.f20021a = bArr;
            this.f20022b = str;
        }

        public byte[] a() {
            return this.f20021a;
        }

        public String b() {
            return this.f20022b;
        }
    }

    void a();

    Map<String, String> b(byte[] bArr);

    d c();

    byte[] d() throws MediaDrmException;

    void e(byte[] bArr, byte[] bArr2);

    void f(byte[] bArr) throws DeniedByServerException;

    int g();

    P0.b i(byte[] bArr) throws MediaCryptoException;

    boolean j(byte[] bArr, String str);

    void k(byte[] bArr);

    byte[] l(byte[] bArr, byte[] bArr2) throws DeniedByServerException, NotProvisionedException;

    void m(b bVar);

    a n(byte[] bArr, List<J0.m.b> list, int i10, HashMap<String, String> map) throws NotProvisionedException;

    default void h(byte[] bArr, u1 u1Var) {
    }
}
