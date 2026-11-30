package l6;

import android.annotation.SuppressLint;
import android.media.DeniedByServerException;
import android.media.MediaCrypto;
import android.media.MediaCryptoException;
import android.media.MediaDrm;
import android.media.MediaDrmException;
import android.media.NotProvisionedException;
import android.media.UnsupportedSchemeException;
import android.media.metrics.LogSessionId;
import android.os.Build;
import android.text.TextUtils;
import androidx.media3.common.DrmInitData;
import g6.k2;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.UUID;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public final class f0 implements a0 {
    public static final a0.c d = new a0.c() { // from class: l6.c0
        @Override // l6.a0.c
        public final a0 a(UUID uuid) {
            return f0.n(uuid);
        }
    };
    private final UUID a;
    private final MediaDrm b;
    private int c;

    private static class a {
        public static boolean a(MediaDrm mediaDrm, String str, int i) {
            return mediaDrm.requiresSecureDecoder(str, i);
        }

        public static void b(MediaDrm mediaDrm, byte[] bArr, k2 k2Var) {
            LogSessionId logSessionIdA = k2Var.a();
            if (logSessionIdA.equals(LogSessionId.LOG_SESSION_ID_NONE)) {
                return;
            }
            e0.a(com.google.common.base.p.s(mediaDrm.getPlaybackComponent(bArr))).setLogSessionId(logSessionIdA);
        }
    }

    private f0(UUID uuid) throws UnsupportedSchemeException {
        com.google.common.base.p.s(uuid);
        com.google.common.base.p.e(!x5.f.b.equals(uuid), "Use C.CLEARKEY_UUID instead");
        this.a = uuid;
        MediaDrm mediaDrm = new MediaDrm(u(uuid));
        this.b = mediaDrm;
        this.c = 1;
        if (x5.f.d.equals(uuid) && B()) {
            x(mediaDrm);
        }
    }

    private boolean A() {
        if (!this.a.equals(x5.f.d)) {
            return this.a.equals(x5.f.c);
        }
        String strY = y("version");
        return (strY.startsWith("v5.") || strY.startsWith("14.") || strY.startsWith("15.") || strY.startsWith("16.0")) ? false : true;
    }

    private static boolean B() {
        return "ASUS_Z00AD".equals(Build.MODEL);
    }

    public static f0 C(UUID uuid) throws l0 {
        try {
            return new f0(uuid);
        } catch (UnsupportedSchemeException e) {
            throw new l0(1, e);
        } catch (Exception e2) {
            throw new l0(2, e2);
        }
    }

    public static /* synthetic */ a0 n(UUID uuid) {
        try {
            return C(uuid);
        } catch (l0 unused) {
            z5.v.c("FrameworkMediaDrm", "Failed to instantiate a FrameworkMediaDrm for uuid: " + uuid + ".");
            return new y();
        }
    }

    public static /* synthetic */ void o(f0 f0Var, a0.b bVar, MediaDrm mediaDrm, byte[] bArr, int i, int i2, byte[] bArr2) {
        f0Var.getClass();
        bVar.a(f0Var, bArr, i, i2, bArr2);
    }

    private static byte[] p(byte[] bArr) {
        z5.e0 e0Var = new z5.e0(bArr);
        int iD = e0Var.D();
        short sF = e0Var.F();
        short sF2 = e0Var.F();
        if (sF != 1 || sF2 != 1) {
            z5.v.f("FrameworkMediaDrm", "Unexpected record count or type. Skipping LA_URL workaround.");
            return bArr;
        }
        short sF3 = e0Var.F();
        Charset charset = StandardCharsets.UTF_16LE;
        String strO = e0Var.O(sF3, charset);
        if (strO.contains("<LA_URL>")) {
            return bArr;
        }
        int iIndexOf = strO.indexOf("</DATA>");
        if (iIndexOf == -1) {
            z5.v.h("FrameworkMediaDrm", "Could not find the </DATA> tag. Skipping LA_URL workaround.");
        }
        String str = strO.substring(0, iIndexOf) + "<LA_URL>https://x</LA_URL>" + strO.substring(iIndexOf);
        int i = iD + 52;
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(i);
        byteBufferAllocate.order(ByteOrder.LITTLE_ENDIAN);
        byteBufferAllocate.putInt(i);
        byteBufferAllocate.putShort(sF);
        byteBufferAllocate.putShort(sF2);
        byteBufferAllocate.putShort((short) (str.length() * 2));
        byteBufferAllocate.put(str.getBytes(charset));
        return byteBufferAllocate.array();
    }

    private String q(String str) {
        if ("<LA_URL>https://x</LA_URL>".equals(str)) {
            return "";
        }
        if (Build.VERSION.SDK_INT >= 33 && "https://default.url".equals(str)) {
            String strY = y("version");
            if (Objects.equals(strY, "1.2") || Objects.equals(strY, "aidl-1")) {
                return "";
            }
        }
        return str;
    }

    private static byte[] r(UUID uuid, byte[] bArr) {
        return x5.f.c.equals(uuid) ? l6.a.a(bArr) : bArr;
    }

    private static byte[] s(UUID uuid, byte[] bArr) {
        byte[] bArrE;
        y7.s.a aVarD;
        UUID uuid2 = x5.f.e;
        if (uuid2.equals(uuid)) {
            byte[] bArrE2 = y7.s.e(bArr, uuid);
            if (bArrE2 != null) {
                bArr = bArrE2;
            }
            bArr = y7.s.a(uuid2, p(bArr));
        }
        if (v(uuid) && (aVarD = y7.s.d(bArr)) != null) {
            bArr = y7.s.b(x5.f.b, aVarD.d, aVarD.c);
        }
        if (uuid2.equals(uuid) && "Amazon".equals(Build.MANUFACTURER)) {
            String str = Build.MODEL;
            if (("AFTB".equals(str) || "AFTS".equals(str) || "AFTM".equals(str) || "AFTT".equals(str)) && (bArrE = y7.s.e(bArr, uuid)) != null) {
                return bArrE;
            }
        }
        return bArr;
    }

    private static String t(UUID uuid, String str) {
        return str;
    }

    private static UUID u(UUID uuid) {
        return v(uuid) ? x5.f.b : uuid;
    }

    private static boolean v(UUID uuid) {
        return false;
    }

    private static void x(MediaDrm mediaDrm) {
        mediaDrm.setPropertyString("securityLevel", "L3");
    }

    private static DrmInitData.SchemeData z(UUID uuid, List<DrmInitData.SchemeData> list) {
        if (!x5.f.d.equals(uuid)) {
            return list.get(0);
        }
        if (list.size() > 1) {
            DrmInitData.SchemeData schemeData = list.get(0);
            int i = 0;
            int length = 0;
            while (true) {
                if (i >= list.size()) {
                    byte[] bArr = new byte[length];
                    int i2 = 0;
                    for (int i3 = 0; i3 < list.size(); i3++) {
                        byte[] bArr2 = (byte[]) com.google.common.base.p.s(list.get(i3).e);
                        int length2 = bArr2.length;
                        System.arraycopy(bArr2, 0, bArr, i2, length2);
                        i2 += length2;
                    }
                    return schemeData.b(bArr);
                }
                DrmInitData.SchemeData schemeData2 = list.get(i);
                byte[] bArr3 = (byte[]) com.google.common.base.p.s(schemeData2.e);
                if (!Objects.equals(schemeData2.d, schemeData.d) || !Objects.equals(schemeData2.c, schemeData.c) || !y7.s.c(bArr3)) {
                    break;
                }
                length += bArr3.length;
                i++;
            }
        }
        for (int i4 = 0; i4 < list.size(); i4++) {
            DrmInitData.SchemeData schemeData3 = list.get(i4);
            if (y7.s.g((byte[]) com.google.common.base.p.s(schemeData3.e)) == 1) {
                return schemeData3;
            }
        }
        return list.get(0);
    }

    @Override // l6.a0
    public Map<String, String> a(byte[] bArr) {
        return this.b.queryKeyStatus(bArr);
    }

    @Override // l6.a0
    public a0.d b() {
        MediaDrm.ProvisionRequest provisionRequest = this.b.getProvisionRequest();
        return new a0.d(provisionRequest.getData(), provisionRequest.getDefaultUrl());
    }

    @Override // l6.a0
    public void c(final a0.b bVar) {
        this.b.setOnEventListener(bVar == null ? null : new MediaDrm.OnEventListener() { // from class: l6.d0
            @Override // android.media.MediaDrm.OnEventListener
            public final void onEvent(MediaDrm mediaDrm, byte[] bArr, int i, int i2, byte[] bArr2) {
                f0.o(this.a, bVar, mediaDrm, bArr, i, i2, bArr2);
            }
        });
    }

    @Override // l6.a0
    public byte[] d() throws MediaDrmException {
        return this.b.openSession();
    }

    @Override // l6.a0
    public void e(byte[] bArr, byte[] bArr2) {
        this.b.restoreKeys(bArr, bArr2);
    }

    @Override // l6.a0
    public void f(byte[] bArr, k2 k2Var) {
        if (Build.VERSION.SDK_INT >= 31) {
            try {
                a.b(this.b, bArr, k2Var);
            } catch (UnsupportedOperationException unused) {
                z5.v.h("FrameworkMediaDrm", "setLogSessionId failed.");
            }
        }
    }

    @Override // l6.a0
    public byte[] g(byte[] bArr, byte[] bArr2) throws DeniedByServerException, NotProvisionedException {
        if (x5.f.c.equals(this.a)) {
            bArr2 = l6.a.b(bArr2);
        }
        return this.b.provideKeyResponse(bArr, bArr2);
    }

    @Override // l6.a0
    public void h(byte[] bArr) throws DeniedByServerException {
        this.b.provideProvisionResponse(bArr);
    }

    @Override // l6.a0
    public int i() {
        return 2;
    }

    @Override // l6.a0
    public boolean k(byte[] bArr, String str) throws Throwable {
        if (Build.VERSION.SDK_INT >= 31 && A()) {
            MediaDrm mediaDrm = this.b;
            return a.a(mediaDrm, str, mediaDrm.getSecurityLevel(bArr));
        }
        MediaCrypto mediaCrypto = null;
        try {
            try {
                MediaCrypto mediaCrypto2 = new MediaCrypto(u(this.a), bArr);
                try {
                    boolean zRequiresSecureDecoderComponent = mediaCrypto2.requiresSecureDecoderComponent(str);
                    mediaCrypto2.release();
                    return zRequiresSecureDecoderComponent;
                } catch (MediaCryptoException unused) {
                    mediaCrypto = mediaCrypto2;
                    boolean z = !this.a.equals(x5.f.c);
                    if (mediaCrypto != null) {
                        mediaCrypto.release();
                    }
                    return z;
                } catch (Throwable th2) {
                    th = th2;
                    mediaCrypto = mediaCrypto2;
                    if (mediaCrypto != null) {
                        mediaCrypto.release();
                    }
                    throw th;
                }
            } catch (Throwable th3) {
                th = th3;
            }
        } catch (MediaCryptoException unused2) {
        }
    }

    @Override // l6.a0
    public void l(byte[] bArr) {
        this.b.closeSession(bArr);
    }

    @Override // l6.a0
    @SuppressLint({"WrongConstant"})
    public a0.a m(byte[] bArr, List<DrmInitData.SchemeData> list, int i, HashMap<String, String> map) throws NotProvisionedException {
        DrmInitData.SchemeData schemeDataZ;
        byte[] bArrS;
        String strT;
        if (list != null) {
            schemeDataZ = z(this.a, list);
            bArrS = s(this.a, (byte[]) com.google.common.base.p.s(schemeDataZ.e));
            strT = t(this.a, schemeDataZ.d);
        } else {
            schemeDataZ = null;
            bArrS = null;
            strT = null;
        }
        MediaDrm.KeyRequest keyRequest = this.b.getKeyRequest(bArr, bArrS, strT, i, map);
        byte[] bArrR = r(this.a, keyRequest.getData());
        String strQ = q(keyRequest.getDefaultUrl());
        if (TextUtils.isEmpty(strQ) && schemeDataZ != null && !TextUtils.isEmpty(schemeDataZ.c)) {
            strQ = schemeDataZ.c;
        }
        return new a0.a(bArrR, strQ, keyRequest.getRequestType());
    }

    @Override // l6.a0
    public synchronized void release() {
        int i = this.c - 1;
        this.c = i;
        if (i == 0) {
            this.b.release();
        }
    }

    @Override // l6.a0
    /* JADX INFO: renamed from: w, reason: merged with bridge method [inline-methods] */
    public b0 j(byte[] bArr) throws MediaCryptoException {
        return new b0(u(this.a), bArr);
    }

    public String y(String str) {
        return this.b.getPropertyString(str);
    }
}
