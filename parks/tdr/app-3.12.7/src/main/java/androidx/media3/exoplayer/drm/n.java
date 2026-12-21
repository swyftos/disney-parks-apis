package androidx.media3.exoplayer.drm;

import J0.C0888g;
import M0.C1466a;
import M0.G;
import M0.v;
import R0.u1;
import android.annotation.SuppressLint;
import android.media.DeniedByServerException;
import android.media.MediaCrypto;
import android.media.MediaCryptoException;
import android.media.MediaDrm;
import android.media.MediaDrmException;
import android.media.NotProvisionedException;
import android.media.UnsupportedSchemeException;
import android.media.metrics.LogSessionId;
import android.text.TextUtils;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.charset.Charset;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.UUID;

/* JADX INFO: compiled from: FrameworkMediaDrm.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public final class n implements m {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final m.c f20023d = new m.c() { // from class: T0.m
        @Override // androidx.media3.exoplayer.drm.m.c
        public final androidx.media3.exoplayer.drm.m a(UUID uuid) {
            return androidx.media3.exoplayer.drm.n.o(uuid);
        }
    };

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final UUID f20024a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final MediaDrm f20025b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f20026c;

    /* JADX INFO: compiled from: FrameworkMediaDrm.java */
    private static class a {
        public static boolean a(MediaDrm mediaDrm, String str) {
            return mediaDrm.requiresSecureDecoder(str);
        }

        public static void b(MediaDrm mediaDrm, byte[] bArr, u1 u1Var) {
            LogSessionId logSessionIdA = u1Var.a();
            if (logSessionIdA.equals(LogSessionId.LOG_SESSION_ID_NONE)) {
                return;
            }
            T0.p.a(C1466a.e(mediaDrm.getPlaybackComponent(bArr))).setLogSessionId(logSessionIdA);
        }
    }

    private n(UUID uuid) throws UnsupportedSchemeException {
        C1466a.e(uuid);
        C1466a.b(!C0888g.f3353b.equals(uuid), "Use C.CLEARKEY_UUID instead");
        this.f20024a = uuid;
        MediaDrm mediaDrm = new MediaDrm(v(uuid));
        this.f20025b = mediaDrm;
        this.f20026c = 1;
        if (C0888g.f3355d.equals(uuid) && A()) {
            x(mediaDrm);
        }
    }

    private static boolean A() {
        return "ASUS_Z00AD".equals(G.f7402d);
    }

    public static n B(UUID uuid) throws UnsupportedDrmException {
        try {
            return new n(uuid);
        } catch (UnsupportedSchemeException e10) {
            throw new UnsupportedDrmException(1, e10);
        } catch (Exception e11) {
            throw new UnsupportedDrmException(2, e11);
        }
    }

    private boolean C() {
        return G.f7399a < 21 && C0888g.f3355d.equals(this.f20024a) && "L3".equals(y("securityLevel"));
    }

    public static /* synthetic */ m o(UUID uuid) {
        try {
            return B(uuid);
        } catch (UnsupportedDrmException unused) {
            M0.m.c("FrameworkMediaDrm", "Failed to instantiate a FrameworkMediaDrm for uuid: " + uuid + ".");
            return new k();
        }
    }

    public static /* synthetic */ void p(n nVar, m.b bVar, MediaDrm mediaDrm, byte[] bArr, int i10, int i11, byte[] bArr2) {
        nVar.getClass();
        bVar.a(nVar, bArr, i10, i11, bArr2);
    }

    private static byte[] q(byte[] bArr) {
        v vVar = new v(bArr);
        int iU = vVar.u();
        short sW = vVar.w();
        short sW2 = vVar.w();
        if (sW != 1 || sW2 != 1) {
            M0.m.f("FrameworkMediaDrm", "Unexpected record count or type. Skipping LA_URL workaround.");
            return bArr;
        }
        short sW3 = vVar.w();
        Charset charset = p254t5.d.f51849e;
        String strF = vVar.F(sW3, charset);
        if (strF.contains("<LA_URL>")) {
            return bArr;
        }
        int iIndexOf = strF.indexOf("</DATA>");
        if (iIndexOf == -1) {
            M0.m.h("FrameworkMediaDrm", "Could not find the </DATA> tag. Skipping LA_URL workaround.");
        }
        String str = strF.substring(0, iIndexOf) + "<LA_URL>https://x</LA_URL>" + strF.substring(iIndexOf);
        int i10 = iU + 52;
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(i10);
        byteBufferAllocate.order(ByteOrder.LITTLE_ENDIAN);
        byteBufferAllocate.putInt(i10);
        byteBufferAllocate.putShort(sW);
        byteBufferAllocate.putShort(sW2);
        byteBufferAllocate.putShort((short) (str.length() * 2));
        byteBufferAllocate.put(str.getBytes(charset));
        return byteBufferAllocate.array();
    }

    private String r(String str) {
        if ("<LA_URL>https://x</LA_URL>".equals(str)) {
            return "";
        }
        if (G.f7399a >= 33 && "https://default.url".equals(str)) {
            String strY = y("version");
            if (Objects.equals(strY, "1.2") || Objects.equals(strY, "aidl-1")) {
                return "";
            }
        }
        return str;
    }

    private static byte[] s(UUID uuid, byte[] bArr) {
        return C0888g.f3354c.equals(uuid) ? androidx.media3.exoplayer.drm.a.a(bArr) : bArr;
    }

    /* JADX WARN: Code duplicated, block: B:25:0x0058  */
    /* JADX WARN: Code duplicated, block: B:27:0x005e A[RETURN] */
    private static byte[] t(UUID uuid, byte[] bArr) {
        byte[] bArrE;
        UUID uuid2 = C0888g.f3356e;
        if (uuid2.equals(uuid)) {
            byte[] bArrE2 = p302x1.o.e(bArr, uuid);
            if (bArrE2 != null) {
                bArr = bArrE2;
            }
            bArr = p302x1.o.a(uuid2, q(bArr));
        }
        if (G.f7399a < 23 && C0888g.f3355d.equals(uuid)) {
            bArrE = p302x1.o.e(bArr, uuid);
            if (bArrE != null) {
                return bArrE;
            }
        } else if (uuid2.equals(uuid) && "Amazon".equals(G.f7401c)) {
            String str = G.f7402d;
            if ("AFTB".equals(str) || "AFTS".equals(str) || "AFTM".equals(str) || "AFTT".equals(str)) {
                bArrE = p302x1.o.e(bArr, uuid);
                if (bArrE != null) {
                    return bArrE;
                }
            }
        }
        return bArr;
    }

    private static String u(UUID uuid, String str) {
        return (G.f7399a < 26 && C0888g.f3354c.equals(uuid) && ("video/mp4".equals(str) || "audio/mp4".equals(str))) ? "cenc" : str;
    }

    private static UUID v(UUID uuid) {
        return (G.f7399a >= 27 || !C0888g.f3354c.equals(uuid)) ? uuid : C0888g.f3353b;
    }

    private static void x(MediaDrm mediaDrm) {
        mediaDrm.setPropertyString("securityLevel", "L3");
    }

    private static J0.m.b z(UUID uuid, List<J0.m.b> list) {
        if (!C0888g.f3355d.equals(uuid)) {
            return list.get(0);
        }
        if (G.f7399a >= 28 && list.size() > 1) {
            J0.m.b bVar = list.get(0);
            int i10 = 0;
            int length = 0;
            while (true) {
                if (i10 >= list.size()) {
                    byte[] bArr = new byte[length];
                    int i11 = 0;
                    for (int i12 = 0; i12 < list.size(); i12++) {
                        byte[] bArr2 = (byte[]) C1466a.e(list.get(i12).f3400e);
                        int length2 = bArr2.length;
                        System.arraycopy(bArr2, 0, bArr, i11, length2);
                        i11 += length2;
                    }
                    return bVar.a(bArr);
                }
                J0.m.b bVar2 = list.get(i10);
                byte[] bArr3 = (byte[]) C1466a.e(bVar2.f3400e);
                if (!G.c(bVar2.f3399d, bVar.f3399d) || !G.c(bVar2.f3398c, bVar.f3398c) || !p302x1.o.c(bArr3)) {
                    break;
                }
                length += bArr3.length;
                i10++;
            }
        }
        for (int i13 = 0; i13 < list.size(); i13++) {
            J0.m.b bVar3 = list.get(i13);
            int iG = p302x1.o.g((byte[]) C1466a.e(bVar3.f3400e));
            int i14 = G.f7399a;
            if ((i14 < 23 && iG == 0) || (i14 >= 23 && iG == 1)) {
                return bVar3;
            }
        }
        return list.get(0);
    }

    @Override // androidx.media3.exoplayer.drm.m
    public synchronized void a() {
        int i10 = this.f20026c - 1;
        this.f20026c = i10;
        if (i10 == 0) {
            this.f20025b.release();
        }
    }

    @Override // androidx.media3.exoplayer.drm.m
    public Map<String, String> b(byte[] bArr) {
        return this.f20025b.queryKeyStatus(bArr);
    }

    @Override // androidx.media3.exoplayer.drm.m
    public m.d c() {
        MediaDrm.ProvisionRequest provisionRequest = this.f20025b.getProvisionRequest();
        return new m.d(provisionRequest.getData(), provisionRequest.getDefaultUrl());
    }

    @Override // androidx.media3.exoplayer.drm.m
    public byte[] d() throws MediaDrmException {
        return this.f20025b.openSession();
    }

    @Override // androidx.media3.exoplayer.drm.m
    public void e(byte[] bArr, byte[] bArr2) {
        this.f20025b.restoreKeys(bArr, bArr2);
    }

    @Override // androidx.media3.exoplayer.drm.m
    public void f(byte[] bArr) throws DeniedByServerException {
        this.f20025b.provideProvisionResponse(bArr);
    }

    @Override // androidx.media3.exoplayer.drm.m
    public int g() {
        return 2;
    }

    @Override // androidx.media3.exoplayer.drm.m
    public void h(byte[] bArr, u1 u1Var) {
        if (G.f7399a >= 31) {
            try {
                a.b(this.f20025b, bArr, u1Var);
            } catch (UnsupportedOperationException unused) {
                M0.m.h("FrameworkMediaDrm", "setLogSessionId failed.");
            }
        }
    }

    @Override // androidx.media3.exoplayer.drm.m
    public boolean j(byte[] bArr, String str) throws Throwable {
        boolean zRequiresSecureDecoderComponent;
        if (G.f7399a >= 31) {
            zRequiresSecureDecoderComponent = a.a(this.f20025b, str);
        } else {
            MediaCrypto mediaCrypto = null;
            try {
                MediaCrypto mediaCrypto2 = new MediaCrypto(this.f20024a, bArr);
                try {
                    zRequiresSecureDecoderComponent = mediaCrypto2.requiresSecureDecoderComponent(str);
                    mediaCrypto2.release();
                } catch (MediaCryptoException unused) {
                    mediaCrypto = mediaCrypto2;
                    if (mediaCrypto != null) {
                        mediaCrypto.release();
                    }
                    zRequiresSecureDecoderComponent = true;
                } catch (Throwable th) {
                    th = th;
                    mediaCrypto = mediaCrypto2;
                    if (mediaCrypto != null) {
                        mediaCrypto.release();
                    }
                    throw th;
                }
            } catch (MediaCryptoException unused2) {
            } catch (Throwable th2) {
                th = th2;
            }
        }
        return zRequiresSecureDecoderComponent && !C();
    }

    @Override // androidx.media3.exoplayer.drm.m
    public void k(byte[] bArr) {
        this.f20025b.closeSession(bArr);
    }

    @Override // androidx.media3.exoplayer.drm.m
    public byte[] l(byte[] bArr, byte[] bArr2) throws DeniedByServerException, NotProvisionedException {
        if (C0888g.f3354c.equals(this.f20024a)) {
            bArr2 = androidx.media3.exoplayer.drm.a.b(bArr2);
        }
        return this.f20025b.provideKeyResponse(bArr, bArr2);
    }

    @Override // androidx.media3.exoplayer.drm.m
    public void m(final m.b bVar) {
        this.f20025b.setOnEventListener(bVar == null ? null : new MediaDrm.OnEventListener() { // from class: T0.n
            @Override // android.media.MediaDrm.OnEventListener
            public final void onEvent(MediaDrm mediaDrm, byte[] bArr, int i10, int i11, byte[] bArr2) {
                androidx.media3.exoplayer.drm.n.p(this.f11259a, bVar, mediaDrm, bArr, i10, i11, bArr2);
            }
        });
    }

    @Override // androidx.media3.exoplayer.drm.m
    @SuppressLint({"WrongConstant"})
    public m.a n(byte[] bArr, List<J0.m.b> list, int i10, HashMap<String, String> map) throws NotProvisionedException {
        J0.m.b bVarZ;
        byte[] bArrT;
        String strU;
        if (list != null) {
            bVarZ = z(this.f20024a, list);
            bArrT = t(this.f20024a, (byte[]) C1466a.e(bVarZ.f3400e));
            strU = u(this.f20024a, bVarZ.f3399d);
        } else {
            bVarZ = null;
            bArrT = null;
            strU = null;
        }
        MediaDrm.KeyRequest keyRequest = this.f20025b.getKeyRequest(bArr, bArrT, strU, i10, map);
        byte[] bArrS = s(this.f20024a, keyRequest.getData());
        String strR = r(keyRequest.getDefaultUrl());
        if (TextUtils.isEmpty(strR) && bVarZ != null && !TextUtils.isEmpty(bVarZ.f3398c)) {
            strR = bVarZ.f3398c;
        }
        return new m.a(bArrS, strR, G.f7399a >= 23 ? keyRequest.getRequestType() : Integer.MIN_VALUE);
    }

    @Override // androidx.media3.exoplayer.drm.m
    /* JADX INFO: renamed from: w, reason: merged with bridge method [inline-methods] */
    public T0.l i(byte[] bArr) throws MediaCryptoException {
        return new T0.l(v(this.f20024a), bArr, C());
    }

    public String y(String str) {
        return this.f20025b.getPropertyString(str);
    }
}
