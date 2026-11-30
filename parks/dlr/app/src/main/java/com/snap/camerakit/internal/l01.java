package com.snap.camerakit.internal;

import android.content.ContentResolver;
import android.content.res.AssetFileDescriptor;
import android.net.Uri;
import io.jsonwebtoken.JwtParser;
import java.io.IOException;
import java.io.InputStream;
import java.util.List;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class l01 implements gh {
    public final ContentResolver a;
    public final Uri b;
    public final et4 c;
    public final nj1 d;
    public final int e;

    public l01(ContentResolver contentResolver, Uri uri) {
        vc0.j(uri, "contentUri");
        this.a = contentResolver;
        this.b = uri;
        this.c = new et4(new nq0(this));
        this.d = new nj1();
        this.e = 1;
    }

    @Override // com.snap.camerakit.internal.gh
    public final List a(String str) {
        return y7.a;
    }

    @Override // com.snap.camerakit.internal.gh
    public final InputStream b(String str) throws IOException {
        vc0.j(str, "uri");
        InputStream inputStreamOpenInputStream = this.a.openInputStream(this.b);
        if (inputStreamOpenInputStream != null) {
            j95 j95VarB = ki1.b(inputStreamOpenInputStream);
            nj1 nj1Var = this.d;
            vc0.k(nj1Var, "compositeDisposable");
            nj1Var.a(j95VarB);
        } else {
            inputStreamOpenInputStream = null;
        }
        if (inputStreamOpenInputStream != null) {
            return inputStreamOpenInputStream;
        }
        throw new IOException("Can't open inputStream for " + str + JwtParser.SEPARATOR_CHAR);
    }

    @Override // com.snap.camerakit.internal.gh
    public final g7 c(String str) {
        vc0.j(str, "uri");
        return (g7) this.c.getValue();
    }

    @Override // com.snap.camerakit.internal.gh
    public final boolean d(String str) {
        vc0.j(str, "uri");
        return h(str);
    }

    @Override // com.snap.camerakit.internal.gh
    public final u06 e(String str) {
        return u06.REGULAR;
    }

    @Override // com.snap.camerakit.internal.gh
    public final String f(String str) {
        vc0.j(str, "uri");
        String string = this.b.toString();
        vc0.i(string, "contentUri.toString()");
        return string;
    }

    @Override // com.snap.camerakit.internal.gh
    public final AssetFileDescriptor g(String str) throws IOException {
        AssetFileDescriptor assetFileDescriptorOpenAssetFileDescriptor = this.a.openAssetFileDescriptor(this.b, "r");
        if (assetFileDescriptorOpenAssetFileDescriptor != null) {
            j95 j95VarB = ki1.b(assetFileDescriptorOpenAssetFileDescriptor);
            nj1 nj1Var = this.d;
            vc0.k(nj1Var, "compositeDisposable");
            nj1Var.a(j95VarB);
        } else {
            assetFileDescriptorOpenAssetFileDescriptor = null;
        }
        if (assetFileDescriptorOpenAssetFileDescriptor != null) {
            return assetFileDescriptorOpenAssetFileDescriptor;
        }
        throw new IOException("Can't open AssetFileDescriptor for " + str + JwtParser.SEPARATOR_CHAR);
    }

    @Override // com.snap.camerakit.internal.gh
    public final boolean h(String str) {
        vc0.j(str, "uri");
        if (!this.d.b) {
            String string = this.b.toString();
            vc0.i(string, "contentUri.toString()");
            if (rn.r(str, string, false)) {
                return true;
            }
        }
        return false;
    }

    @Override // com.snap.camerakit.internal.gh
    public final int j() {
        return this.e;
    }

    @Override // com.snap.camerakit.internal.gc0
    public final boolean o() {
        return this.d.b;
    }

    @Override // com.snap.camerakit.internal.gc0
    public final void c() {
        this.d.c();
    }
}
