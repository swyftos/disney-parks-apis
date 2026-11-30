package q6;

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
import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.UUID;
import m6.k2;

/* JADX INFO: loaded from: classes13.dex */
public final class f0 implements a0 {
    public static final a0.c d = new a0.c() { // from class: q6.c0
        @Override // q6.a0.c
        public final a0 acquireExoMediaDrm(UUID uuid) {
            return f0.c(uuid);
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
            e0.a(com.google.common.base.s.s(mediaDrm.getPlaybackComponent(bArr))).setLogSessionId(logSessionIdA);
        }
    }

    private f0(UUID uuid) throws UnsupportedSchemeException {
        com.google.common.base.s.s(uuid);
        com.google.common.base.s.e(!e6.f.b.equals(uuid), "Use C.CLEARKEY_UUID instead");
        this.a = uuid;
        MediaDrm mediaDrm = new MediaDrm(j(uuid));
        this.b = mediaDrm;
        this.c = 1;
        if (e6.f.d.equals(uuid) && q()) {
            m(mediaDrm);
        }
    }

    public static /* synthetic */ a0 c(UUID uuid) {
        try {
            return r(uuid);
        } catch (l0 unused) {
            h6.t.c("FrameworkMediaDrm", "Failed to instantiate a FrameworkMediaDrm for uuid: " + uuid + ".");
            return new y();
        }
    }

    public static /* synthetic */ void d(f0 f0Var, a0.b bVar, MediaDrm mediaDrm, byte[] bArr, int i, int i2, byte[] bArr2) {
        f0Var.getClass();
        bVar.a(f0Var, bArr, i, i2, bArr2);
    }

    private static byte[] e(byte[] bArr) {
        h6.c0 c0Var = new h6.c0(bArr);
        int iD = c0Var.D();
        short sF = c0Var.F();
        short sF2 = c0Var.F();
        if (sF != 1 || sF2 != 1) {
            h6.t.f("FrameworkMediaDrm", "Unexpected record count or type. Skipping LA_URL workaround.");
            return bArr;
        }
        short sF3 = c0Var.F();
        Charset charset = StandardCharsets.UTF_16LE;
        String strO = c0Var.O(sF3, charset);
        if (strO.contains("<LA_URL>")) {
            return bArr;
        }
        int iIndexOf = strO.indexOf("</DATA>");
        if (iIndexOf == -1) {
            h6.t.h("FrameworkMediaDrm", "Could not find the </DATA> tag. Skipping LA_URL workaround.");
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

    private String f(String str) {
        if ("<LA_URL>https://x</LA_URL>".equals(str)) {
            return ResidentOffersDataFactory.EMPTY_STRING;
        }
        if (Build.VERSION.SDK_INT >= 33 && "https://default.url".equals(str)) {
            String strN = n("version");
            if (Objects.equals(strN, "1.2") || Objects.equals(strN, "aidl-1")) {
                return ResidentOffersDataFactory.EMPTY_STRING;
            }
        }
        return str;
    }

    private static byte[] g(UUID uuid, byte[] bArr) {
        return e6.f.c.equals(uuid) ? q6.a.a(bArr) : bArr;
    }

    private static byte[] h(UUID uuid, byte[] bArr) {
        byte[] bArrE;
        d8.s.a aVarD;
        UUID uuid2 = e6.f.e;
        if (uuid2.equals(uuid)) {
            byte[] bArrE2 = d8.s.e(bArr, uuid);
            if (bArrE2 != null) {
                bArr = bArrE2;
            }
            bArr = d8.s.a(uuid2, e(bArr));
        }
        if (k(uuid) && (aVarD = d8.s.d(bArr)) != null) {
            bArr = d8.s.b(e6.f.b, aVarD.d, aVarD.c);
        }
        if (uuid2.equals(uuid) && "Amazon".equals(Build.MANUFACTURER)) {
            String str = Build.MODEL;
            if (("AFTB".equals(str) || "AFTS".equals(str) || "AFTM".equals(str) || "AFTT".equals(str)) && (bArrE = d8.s.e(bArr, uuid)) != null) {
                return bArrE;
            }
        }
        return bArr;
    }

    private static String i(UUID uuid, String str) {
        return str;
    }

    private static UUID j(UUID uuid) {
        return k(uuid) ? e6.f.b : uuid;
    }

    private static boolean k(UUID uuid) {
        return false;
    }

    private static void m(MediaDrm mediaDrm) {
        mediaDrm.setPropertyString("securityLevel", "L3");
    }

    private static DrmInitData.SchemeData o(UUID uuid, List<DrmInitData.SchemeData> list) {
        if (!e6.f.d.equals(uuid)) {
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
                        byte[] bArr2 = (byte[]) com.google.common.base.s.s(list.get(i3).e);
                        int length2 = bArr2.length;
                        System.arraycopy(bArr2, 0, bArr, i2, length2);
                        i2 += length2;
                    }
                    return schemeData.b(bArr);
                }
                DrmInitData.SchemeData schemeData2 = list.get(i);
                byte[] bArr3 = (byte[]) com.google.common.base.s.s(schemeData2.e);
                if (!Objects.equals(schemeData2.d, schemeData.d) || !Objects.equals(schemeData2.c, schemeData.c) || !d8.s.c(bArr3)) {
                    break;
                }
                length += bArr3.length;
                i++;
            }
        }
        for (int i4 = 0; i4 < list.size(); i4++) {
            DrmInitData.SchemeData schemeData3 = list.get(i4);
            if (d8.s.g((byte[]) com.google.common.base.s.s(schemeData3.e)) == 1) {
                return schemeData3;
            }
        }
        return list.get(0);
    }

    private boolean p() {
        if (!this.a.equals(e6.f.d)) {
            return this.a.equals(e6.f.c);
        }
        String strN = n("version");
        return (strN.startsWith("v5.") || strN.startsWith("14.") || strN.startsWith("15.") || strN.startsWith("16.0")) ? false : true;
    }

    private static boolean q() {
        return "ASUS_Z00AD".equals(Build.MODEL);
    }

    public static f0 r(UUID uuid) throws l0 {
        try {
            return new f0(uuid);
        } catch (UnsupportedSchemeException e) {
            throw new l0(1, e);
        } catch (Exception e2) {
            throw new l0(2, e2);
        }
    }

    @Override // q6.a0
    public void a(byte[] bArr, k2 k2Var) {
        if (Build.VERSION.SDK_INT >= 31) {
            try {
                a.b(this.b, bArr, k2Var);
            } catch (UnsupportedOperationException unused) {
                h6.t.h("FrameworkMediaDrm", "setLogSessionId failed.");
            }
        }
    }

    @Override // q6.a0
    public void b(final a0.b bVar) {
        this.b.setOnEventListener(bVar == null ? null : new MediaDrm.OnEventListener() { // from class: q6.d0
            @Override // android.media.MediaDrm.OnEventListener
            public final void onEvent(MediaDrm mediaDrm, byte[] bArr, int i, int i2, byte[] bArr2) {
                f0.d(this.a, bVar, mediaDrm, bArr, i, i2, bArr2);
            }
        });
    }

    @Override // q6.a0
    public void closeSession(byte[] bArr) {
        this.b.closeSession(bArr);
    }

    @Override // q6.a0
    public int getCryptoType() {
        return 2;
    }

    @Override // q6.a0
    @SuppressLint({"WrongConstant"})
    public a0.a getKeyRequest(byte[] bArr, List<DrmInitData.SchemeData> list, int i, HashMap<String, String> map) throws NotProvisionedException {
        DrmInitData.SchemeData schemeDataO;
        byte[] bArrH;
        String strI;
        if (list != null) {
            schemeDataO = o(this.a, list);
            bArrH = h(this.a, (byte[]) com.google.common.base.s.s(schemeDataO.e));
            strI = i(this.a, schemeDataO.d);
        } else {
            schemeDataO = null;
            bArrH = null;
            strI = null;
        }
        MediaDrm.KeyRequest keyRequest = this.b.getKeyRequest(bArr, bArrH, strI, i, map);
        byte[] bArrG = g(this.a, keyRequest.getData());
        String strF = f(keyRequest.getDefaultUrl());
        if (TextUtils.isEmpty(strF) && schemeDataO != null && !TextUtils.isEmpty(schemeDataO.c)) {
            strF = schemeDataO.c;
        }
        return new a0.a(bArrG, strF, keyRequest.getRequestType());
    }

    @Override // q6.a0
    public a0.d getProvisionRequest() {
        MediaDrm.ProvisionRequest provisionRequest = this.b.getProvisionRequest();
        return new a0.d(provisionRequest.getData(), provisionRequest.getDefaultUrl());
    }

    @Override // q6.a0
    /* JADX INFO: renamed from: l, reason: merged with bridge method [inline-methods] */
    public b0 createCryptoConfig(byte[] bArr) throws MediaCryptoException {
        return new b0(j(this.a), bArr);
    }

    public String n(String str) {
        return this.b.getPropertyString(str);
    }

    @Override // q6.a0
    public byte[] openSession() throws MediaDrmException {
        return this.b.openSession();
    }

    @Override // q6.a0
    public byte[] provideKeyResponse(byte[] bArr, byte[] bArr2) throws DeniedByServerException, NotProvisionedException {
        if (e6.f.c.equals(this.a)) {
            bArr2 = q6.a.b(bArr2);
        }
        return this.b.provideKeyResponse(bArr, bArr2);
    }

    @Override // q6.a0
    public void provideProvisionResponse(byte[] bArr) throws DeniedByServerException {
        this.b.provideProvisionResponse(bArr);
    }

    @Override // q6.a0
    public Map<String, String> queryKeyStatus(byte[] bArr) {
        return this.b.queryKeyStatus(bArr);
    }

    @Override // q6.a0
    public synchronized void release() {
        int i = this.c - 1;
        this.c = i;
        if (i == 0) {
            this.b.release();
        }
    }

    @Override // q6.a0
    public boolean requiresSecureDecoder(byte[] bArr, String str) throws Throwable {
        if (Build.VERSION.SDK_INT >= 31 && p()) {
            MediaDrm mediaDrm = this.b;
            return a.a(mediaDrm, str, mediaDrm.getSecurityLevel(bArr));
        }
        MediaCrypto mediaCrypto = null;
        try {
            try {
                MediaCrypto mediaCrypto2 = new MediaCrypto(j(this.a), bArr);
                try {
                    boolean zRequiresSecureDecoderComponent = mediaCrypto2.requiresSecureDecoderComponent(str);
                    mediaCrypto2.release();
                    return zRequiresSecureDecoderComponent;
                } catch (MediaCryptoException unused) {
                    mediaCrypto = mediaCrypto2;
                    boolean z = !this.a.equals(e6.f.c);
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

    @Override // q6.a0
    public void restoreKeys(byte[] bArr, byte[] bArr2) {
        this.b.restoreKeys(bArr, bArr2);
    }
}
