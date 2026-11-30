package com.snap.camerakit.internal;

import com.looksery.sdk.domain.RemoteAssetType;
import com.looksery.sdk.listener.RemoteAssetsListener;
import com.venuenext.vncoredata.utils.Utils;
import com.wdpr.ee.ra.rahybrid.util.Constants;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class c70 implements de3, RemoteAssetsListener {
    public final gb2 a;
    public final bb b;
    public final ab c;
    public final a75 d;
    public final ConcurrentHashMap e;
    public final lj1 f;
    public final lj1 g;

    public c70(gb2 gb2Var, bb bbVar, ab abVar) {
        vc0.j(gb2Var, "lensCore");
        vc0.j(bbVar, "coreResourceManager");
        vc0.j(abVar, "assetUploadManager");
        this.a = gb2Var;
        this.b = bbVar;
        this.c = abVar;
        this.d = new a75();
        this.e = new ConcurrentHashMap();
        gb2Var.d.a(gb2Var.b(new lv5(this)));
        gb2Var.d.a(gc0.i(new jz4() { // from class: com.snap.camerakit.internal.a70
            @Override // com.snap.camerakit.internal.jz4
            public final void run() {
                c70.a(this.a);
            }
        }));
        this.f = new in3().y0();
        this.g = l15.a();
    }

    public static final void a(c70 c70Var) {
        vc0.j(c70Var, "this$0");
        c70Var.d.a(zw4.b);
        c70Var.e.clear();
    }

    @Override // com.snap.camerakit.internal.sr
    public final mo2 b() {
        return new mo2() { // from class: com.snap.camerakit.internal.b70
            @Override // com.snap.camerakit.internal.mo2
            public final void accept(Object obj) {
                this.a.b((qz1) obj);
            }
        };
    }

    @Override // com.snap.camerakit.internal.sr
    public final bd4 e() {
        return this.f;
    }

    public final String requestEncryptAndUploadAsset(String str, String str2, String str3, byte[] bArr, byte[] bArr2, boolean z, RemoteAssetType remoteAssetType) {
        vc0.j(str, Constants.resourcePathKey);
        vc0.j(str2, "effectId");
        vc0.j(str3, "assetBatchId");
        vc0.j(bArr, "encryptionKey");
        vc0.j(bArr2, "encryptionIv");
        vc0.j(remoteAssetType, "assetType");
        if (remoteAssetType != RemoteAssetType.USER_GENERATED_V2 && remoteAssetType != RemoteAssetType.REMOTE_MEDIA_BY_URL) {
            fu0.a.f("DefaultRemoteAssetsProcessor", "requestUploadAsset: Uploading of asset type " + remoteAssetType + " is not supported.", new Object[0]);
            return Utils.Str.EMPTY_STRING;
        }
        try {
            if (!rn.r(str, "file".concat(":"), true)) {
                throw new IllegalArgumentException("Cannot create Uri.Local.File from [" + str + "] without a file protocol");
            }
            String string = c10.a().toString();
            vc0.i(string, "UUIDGenerator.nonCryptoRandomUUID().toString()");
            fu0.a.a("DefaultRemoteAssetsProcessor", "requestEncryptAndUploadAsset with path = " + str + " and effectId = " + str2 + ", assetId = " + string, new Object[0]);
            ab abVar = this.c;
            if (rn.l(string)) {
                throw new IllegalStateException("Check failed.");
            }
            if (rn.l(str3)) {
                throw new IllegalStateException("Check failed.");
            }
            int i = xg0.a[remoteAssetType.ordinal()];
            if (i != 3 && i != 4) {
                throw new IllegalArgumentException("Uploading asset type " + remoteAssetType + " is not supported.");
            }
            vc0.j(ml.Bolt, "assetType");
            abVar.getClass();
            this.d.b(str2, wj3.m(new bw()).g(new dm(string, this), new sw(string, this)));
            return string;
        } catch (Exception e) {
            fu0.a.d("DefaultRemoteAssetsProcessor", e, t74.a("Failed to convert path ", str, " to a local file URI."), new Object[0]);
            return Utils.Str.EMPTY_STRING;
        }
    }

    /* JADX WARN: Code duplicated, block: B:31:0x0097  */
    /* JADX WARN: Code duplicated, block: B:33:0x009c  */
    /* JADX WARN: Code duplicated, block: B:35:0x00c3  */
    /* JADX WARN: Instruction removed from duplicated block: B:33:0x009c, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:35:0x00c3, please report this as an issue */
    public final void requestRemoteAsset(String str, RemoteAssetType remoteAssetType, String str2, String str3, String str4, byte[] bArr, byte[] bArr2, String str5) {
        tb0 tb0Var;
        kw0 kw0Var;
        tg4 tg4Var;
        gr grVar;
        byte[] bArr3 = bArr;
        byte[] bArr4 = bArr2;
        vc0.j(str, "assetId");
        vc0.j(remoteAssetType, "type");
        vc0.j(str2, "avatarId");
        vc0.j(str3, "effectId");
        vc0.j(str4, "assetUrl");
        vc0.j(bArr3, "encryptionKey");
        vc0.j(bArr4, "encryptionIv");
        String str6 = str5;
        vc0.j(str6, "checksum");
        gr grVarB = gp3.b(str4);
        if (grVarB == null) {
            grVarB = ea4.a;
        }
        if (bArr3.length == 0) {
            bArr3 = null;
        }
        if (bArr4.length == 0) {
            bArr4 = null;
        }
        if (str6.length() <= 0) {
            str6 = null;
        }
        tb0 tb0Var2 = new tb0(str);
        String string = str2.toString();
        kw0 tb0Var3 = rn.l(string) ? sl0.a : new tb0(string);
        try {
            gl0 gl0VarA = kr0.a(remoteAssetType, grVarB, str6);
            if (gl0VarA.equals(c6.a)) {
                String string2 = str3.toString();
                if (rn.l(string2)) {
                    kw0Var = sl0.a;
                } else {
                    tb0Var = new tb0(string2);
                }
                tg4Var = new tg4(tb0Var2, gl0VarA, tb0Var3);
                Object obj = this.e.get(tg4Var);
                grVar = obj instanceof gr ? (gr) obj : null;
                if (grVar != null) {
                    fu0.a.a("DefaultRemoteAssetsProcessor", "found cached resource for " + tg4Var, new Object[0]);
                    b().accept(new qz1(gl0VarA, tb0Var2, tb0Var3, kw0Var, grVar));
                    return;
                }
                t92 t92Var = new t92(gl0VarA, tb0Var2, tb0Var3, kw0Var, bArr3, bArr4);
                this.f.a(t92Var);
                fu0.a.a("DefaultRemoteAssetsProcessor", "requesting asset with " + t92Var, new Object[0]);
            }
            tb0Var = new tb0(str3);
            kw0Var = tb0Var;
            tg4Var = new tg4(tb0Var2, gl0VarA, tb0Var3);
            Object obj2 = this.e.get(tg4Var);
            if (obj2 instanceof gr) {
            }
            if (grVar != null) {
                fu0.a.a("DefaultRemoteAssetsProcessor", "found cached resource for " + tg4Var, new Object[0]);
                b().accept(new qz1(gl0VarA, tb0Var2, tb0Var3, kw0Var, grVar));
                return;
            }
            t92 t92Var2 = new t92(gl0VarA, tb0Var2, tb0Var3, kw0Var, bArr3, bArr4);
            this.f.a(t92Var2);
            fu0.a.a("DefaultRemoteAssetsProcessor", "requesting asset with " + t92Var2, new Object[0]);
        } catch (IllegalArgumentException e) {
            fu0.a.d("DefaultRemoteAssetsProcessor", e, "Invalid source for asset type " + remoteAssetType + ": uri: " + grVarB, new Object[0]);
        }
    }

    public final String requestUploadAsset(String str, String str2, String str3, boolean z) {
        vc0.j(str, "p0");
        vc0.j(str2, "p1");
        vc0.j(str3, "p2");
        fu0.a.f("DefaultRemoteAssetsProcessor", "requestUploadAsset: Uploading of unencrypted assets is not supported.", new Object[0]);
        return Utils.Str.EMPTY_STRING;
    }

    public final void b(qz1 qz1Var) {
        tg4 tg4Var = new tg4(qz1Var.b, qz1Var.a, qz1Var.c);
        gr grVar = qz1Var.e;
        u92 u92Var = null;
        i06 i06Var = grVar instanceof i06 ? (i06) grVar : null;
        if (i06Var != null) {
            this.e.put(tg4Var, i06Var);
        }
        fu0.a.a("DefaultRemoteAssetsProcessor", "processing " + qz1Var, new Object[0]);
        gr grVar2 = qz1Var.e;
        bq5 bq5Var = grVar2 instanceof bq5 ? (bq5) grVar2 : null;
        if (bq5Var != null) {
            String strA = b61.a(qz1Var.d);
            if (strA == null) {
                strA = qz1Var.b.a;
            }
            this.d.b(strA, this.b.b(bq5Var).g(new sb(this, strA, qz1Var), oi4.e));
            u92Var = u92.a;
        }
        if (u92Var == null) {
            gb2 gb2Var = this.a;
            h56 h56Var = new h56(qz1Var, this);
            gb2Var.getClass();
            gb2Var.d.a(gb2Var.b(h56Var));
        }
    }
}
