package P0;

import N0.C0574a;
import N0.G;
import android.net.Uri;
import android.util.Base64;
import androidx.media3.common.ParserException;
import androidx.media3.datasource.DataSourceException;
import com.disney.id.android.Guest;
import java.io.IOException;
import java.net.URLDecoder;

/* JADX INFO: compiled from: DataSchemeDataSource.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class c extends a {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private g f3625e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private byte[] f3626f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f3627g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f3628h;

    public c() {
        super(false);
    }

    @Override // K0.InterfaceC0402i
    public int c(byte[] bArr, int i5, int i6) {
        if (i6 == 0) {
            return 0;
        }
        int i7 = this.f3628h;
        if (i7 == 0) {
            return -1;
        }
        int iMin = Math.min(i6, i7);
        System.arraycopy(G.h(this.f3626f), this.f3627g, bArr, i5, iMin);
        this.f3627g += iMin;
        this.f3628h -= iMin;
        p(iMin);
        return iMin;
    }

    @Override // P0.d
    public void close() {
        if (this.f3626f != null) {
            this.f3626f = null;
            q();
        }
        this.f3625e = null;
    }

    @Override // P0.d
    public Uri getUri() {
        g gVar = this.f3625e;
        if (gVar != null) {
            return gVar.f3635a;
        }
        return null;
    }

    @Override // P0.d
    public long h(g gVar) throws IOException {
        r(gVar);
        this.f3625e = gVar;
        Uri uriNormalizeScheme = gVar.f3635a.normalizeScheme();
        String scheme = uriNormalizeScheme.getScheme();
        C0574a.b(Guest.DATA.equals(scheme), "Unsupported scheme: " + scheme);
        String[] strArrA1 = G.a1(uriNormalizeScheme.getSchemeSpecificPart(), ",");
        if (strArrA1.length != 2) {
            throw ParserException.b("Unexpected URI format: " + uriNormalizeScheme, null);
        }
        String str = strArrA1[1];
        if (strArrA1[0].contains(";base64")) {
            try {
                this.f3626f = Base64.decode(str, 0);
            } catch (IllegalArgumentException e5) {
                throw ParserException.b("Error while parsing Base64 encoded string: " + str, e5);
            }
        } else {
            this.f3626f = G.q0(URLDecoder.decode(str, u5.d.a.name()));
        }
        long j5 = gVar.f3641g;
        byte[] bArr = this.f3626f;
        if (j5 > bArr.length) {
            this.f3626f = null;
            throw new DataSourceException(2008);
        }
        int i5 = (int) j5;
        this.f3627g = i5;
        int length = bArr.length - i5;
        this.f3628h = length;
        long j6 = gVar.f3642h;
        if (j6 != -1) {
            this.f3628h = (int) Math.min(length, j6);
        }
        s(gVar);
        long j7 = gVar.f3642h;
        return j7 != -1 ? j7 : this.f3628h;
    }
}
