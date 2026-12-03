package androidx.media3.exoplayer.drm;

import K0.C0400g;
import N0.C0574a;
import N0.G;
import N0.v;
import S0.u1;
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
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class n implements m {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final m.c f10671d = new m.c() { // from class: U0.m
        @Override // androidx.media3.exoplayer.drm.m.c
        public final androidx.media3.exoplayer.drm.m a(UUID uuid) {
            return androidx.media3.exoplayer.drm.n.o(uuid);
        }
    };

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final UUID f10672a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final MediaDrm f10673b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f10674c;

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
            U0.p.a(C0574a.e(mediaDrm.getPlaybackComponent(bArr))).setLogSessionId(logSessionIdA);
        }
    }

    private n(UUID uuid) throws UnsupportedSchemeException {
        C0574a.e(uuid);
        C0574a.b(!C0400g.f1798b.equals(uuid), "Use C.CLEARKEY_UUID instead");
        this.f10672a = uuid;
        MediaDrm mediaDrm = new MediaDrm(v(uuid));
        this.f10673b = mediaDrm;
        this.f10674c = 1;
        if (C0400g.f1800d.equals(uuid) && A()) {
            x(mediaDrm);
        }
    }

    private static boolean A() {
        return "ASUS_Z00AD".equals(G.f3055d);
    }

    public static n B(UUID uuid) throws UnsupportedDrmException {
        try {
            return new n(uuid);
        } catch (UnsupportedSchemeException e5) {
            throw new UnsupportedDrmException(1, e5);
        } catch (Exception e6) {
            throw new UnsupportedDrmException(2, e6);
        }
    }

    private boolean C() {
        return G.f3052a < 21 && C0400g.f1800d.equals(this.f10672a) && "L3".equals(y("securityLevel"));
    }

    public static /* synthetic */ m o(UUID uuid) {
        try {
            return B(uuid);
        } catch (UnsupportedDrmException unused) {
            N0.m.c("FrameworkMediaDrm", "Failed to instantiate a FrameworkMediaDrm for uuid: " + uuid + ".");
            return new k();
        }
    }

    public static /* synthetic */ void p(n nVar, m.b bVar, MediaDrm mediaDrm, byte[] bArr, int i5, int i6, byte[] bArr2) {
        nVar.getClass();
        bVar.a(nVar, bArr, i5, i6, bArr2);
    }

    private static byte[] q(byte[] bArr) {
        v vVar = new v(bArr);
        int iU = vVar.u();
        short sW = vVar.w();
        short sW2 = vVar.w();
        if (sW != 1 || sW2 != 1) {
            N0.m.f("FrameworkMediaDrm", "Unexpected record count or type. Skipping LA_URL workaround.");
            return bArr;
        }
        short sW3 = vVar.w();
        Charset charset = u5.d.e;
        String strF = vVar.F(sW3, charset);
        if (strF.contains("<LA_URL>")) {
            return bArr;
        }
        int iIndexOf = strF.indexOf("</DATA>");
        if (iIndexOf == -1) {
            N0.m.h("FrameworkMediaDrm", "Could not find the </DATA> tag. Skipping LA_URL workaround.");
        }
        String str = strF.substring(0, iIndexOf) + "<LA_URL>https://x</LA_URL>" + strF.substring(iIndexOf);
        int i5 = iU + 52;
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(i5);
        byteBufferAllocate.order(ByteOrder.LITTLE_ENDIAN);
        byteBufferAllocate.putInt(i5);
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
        if (G.f3052a >= 33 && "https://default.url".equals(str)) {
            String strY = y("version");
            if (Objects.equals(strY, "1.2") || Objects.equals(strY, "aidl-1")) {
                return "";
            }
        }
        return str;
    }

    private static byte[] s(UUID uuid, byte[] bArr) {
        return C0400g.f1799c.equals(uuid) ? androidx.media3.exoplayer.drm.a.a(bArr) : bArr;
    }

    /* JADX WARN: Code duplicated, block: B:25:0x0058  */
    /* JADX WARN: Code duplicated, block: B:27:0x005e A[RETURN] */
    private static byte[] t(UUID uuid, byte[] bArr) {
        byte[] bArrE;
        UUID uuid2 = C0400g.f1801e;
        if (uuid2.equals(uuid)) {
            byte[] bArrE2 = p119y1.o.e(bArr, uuid);
            if (bArrE2 != null) {
                bArr = bArrE2;
            }
            bArr = p119y1.o.a(uuid2, q(bArr));
        }
        if (G.f3052a < 23 && C0400g.f1800d.equals(uuid)) {
            bArrE = p119y1.o.e(bArr, uuid);
            if (bArrE != null) {
                return bArrE;
            }
        } else if (uuid2.equals(uuid) && "Amazon".equals(G.f3054c)) {
            String str = G.f3055d;
            if ("AFTB".equals(str) || "AFTS".equals(str) || "AFTM".equals(str) || "AFTT".equals(str)) {
                bArrE = p119y1.o.e(bArr, uuid);
                if (bArrE != null) {
                    return bArrE;
                }
            }
        }
        return bArr;
    }

    private static String u(UUID uuid, String str) {
        return (G.f3052a < 26 && C0400g.f1799c.equals(uuid) && ("video/mp4".equals(str) || "audio/mp4".equals(str))) ? "cenc" : str;
    }

    private static UUID v(UUID uuid) {
        return (G.f3052a >= 27 || !C0400g.f1799c.equals(uuid)) ? uuid : C0400g.f1798b;
    }

    private static void x(MediaDrm mediaDrm) {
        mediaDrm.setPropertyString("securityLevel", "L3");
    }

    private static K0.m.b z(UUID uuid, List<K0.m.b> list) {
        if (!C0400g.f1800d.equals(uuid)) {
            return list.get(0);
        }
        if (G.f3052a >= 28 && list.size() > 1) {
            K0.m.b bVar = list.get(0);
            int i5 = 0;
            int length = 0;
            while (true) {
                if (i5 >= list.size()) {
                    byte[] bArr = new byte[length];
                    int i6 = 0;
                    for (int i7 = 0; i7 < list.size(); i7++) {
                        byte[] bArr2 = (byte[]) C0574a.e(list.get(i7).f1845e);
                        int length2 = bArr2.length;
                        System.arraycopy(bArr2, 0, bArr, i6, length2);
                        i6 += length2;
                    }
                    return bVar.a(bArr);
                }
                K0.m.b bVar2 = list.get(i5);
                byte[] bArr3 = (byte[]) C0574a.e(bVar2.f1845e);
                if (!G.c(bVar2.f1844d, bVar.f1844d) || !G.c(bVar2.f1843c, bVar.f1843c) || !p119y1.o.c(bArr3)) {
                    break;
                }
                length += bArr3.length;
                i5++;
            }
        }
        for (int i8 = 0; i8 < list.size(); i8++) {
            K0.m.b bVar3 = list.get(i8);
            int iG = p119y1.o.g((byte[]) C0574a.e(bVar3.f1845e));
            int i9 = G.f3052a;
            if ((i9 < 23 && iG == 0) || (i9 >= 23 && iG == 1)) {
                return bVar3;
            }
        }
        return list.get(0);
    }

    @Override // androidx.media3.exoplayer.drm.m
    public synchronized void a() {
        int i5 = this.f10674c - 1;
        this.f10674c = i5;
        if (i5 == 0) {
            this.f10673b.release();
        }
    }

    @Override // androidx.media3.exoplayer.drm.m
    public Map<String, String> b(byte[] bArr) {
        return this.f10673b.queryKeyStatus(bArr);
    }

    @Override // androidx.media3.exoplayer.drm.m
    public void c(byte[] bArr, u1 u1Var) {
        if (G.f3052a >= 31) {
            try {
                a.b(this.f10673b, bArr, u1Var);
            } catch (UnsupportedOperationException unused) {
                N0.m.h("FrameworkMediaDrm", "setLogSessionId failed.");
            }
        }
    }

    @Override // androidx.media3.exoplayer.drm.m
    public m.d d() {
        MediaDrm.ProvisionRequest provisionRequest = this.f10673b.getProvisionRequest();
        return new m.d(provisionRequest.getData(), provisionRequest.getDefaultUrl());
    }

    @Override // androidx.media3.exoplayer.drm.m
    public byte[] e() throws MediaDrmException {
        return this.f10673b.openSession();
    }

    @Override // androidx.media3.exoplayer.drm.m
    public void f(byte[] bArr, byte[] bArr2) {
        this.f10673b.restoreKeys(bArr, bArr2);
    }

    @Override // androidx.media3.exoplayer.drm.m
    public void g(byte[] bArr) throws DeniedByServerException {
        this.f10673b.provideProvisionResponse(bArr);
    }

    @Override // androidx.media3.exoplayer.drm.m
    public int h() {
        return 2;
    }

    @Override // androidx.media3.exoplayer.drm.m
    public boolean j(byte[] bArr, String str) throws Throwable {
        boolean zRequiresSecureDecoderComponent;
        if (G.f3052a >= 31) {
            zRequiresSecureDecoderComponent = a.a(this.f10673b, str);
        } else {
            MediaCrypto mediaCrypto = null;
            try {
                MediaCrypto mediaCrypto2 = new MediaCrypto(this.f10672a, bArr);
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
        this.f10673b.closeSession(bArr);
    }

    @Override // androidx.media3.exoplayer.drm.m
    public byte[] l(byte[] bArr, byte[] bArr2) throws DeniedByServerException, NotProvisionedException {
        if (C0400g.f1799c.equals(this.f10672a)) {
            bArr2 = androidx.media3.exoplayer.drm.a.b(bArr2);
        }
        return this.f10673b.provideKeyResponse(bArr, bArr2);
    }

    @Override // androidx.media3.exoplayer.drm.m
    public void m(final m.b bVar) {
        this.f10673b.setOnEventListener(bVar == null ? null : new MediaDrm.OnEventListener() { // from class: U0.n
            @Override // android.media.MediaDrm.OnEventListener
            public final void onEvent(MediaDrm mediaDrm, byte[] bArr, int i5, int i6, byte[] bArr2) {
                androidx.media3.exoplayer.drm.n.p(this.f4465a, bVar, mediaDrm, bArr, i5, i6, bArr2);
            }
        });
    }

    @Override // androidx.media3.exoplayer.drm.m
    @SuppressLint({"WrongConstant"})
    public m.a n(byte[] bArr, List<K0.m.b> list, int i5, HashMap<String, String> map) throws NotProvisionedException {
        K0.m.b bVarZ;
        byte[] bArrT;
        String strU;
        if (list != null) {
            bVarZ = z(this.f10672a, list);
            bArrT = t(this.f10672a, (byte[]) C0574a.e(bVarZ.f1845e));
            strU = u(this.f10672a, bVarZ.f1844d);
        } else {
            bVarZ = null;
            bArrT = null;
            strU = null;
        }
        MediaDrm.KeyRequest keyRequest = this.f10673b.getKeyRequest(bArr, bArrT, strU, i5, map);
        byte[] bArrS = s(this.f10672a, keyRequest.getData());
        String strR = r(keyRequest.getDefaultUrl());
        if (TextUtils.isEmpty(strR) && bVarZ != null && !TextUtils.isEmpty(bVarZ.f1843c)) {
            strR = bVarZ.f1843c;
        }
        return new m.a(bArrS, strR, G.f3052a >= 23 ? keyRequest.getRequestType() : Integer.MIN_VALUE);
    }

    @Override // androidx.media3.exoplayer.drm.m
    /* JADX INFO: renamed from: w, reason: merged with bridge method [inline-methods] */
    public U0.l i(byte[] bArr) throws MediaCryptoException {
        return new U0.l(v(this.f10672a), bArr, C());
    }

    public String y(String str) {
        return this.f10673b.getPropertyString(str);
    }
}
