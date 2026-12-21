package O0;

import M0.C1466a;
import M0.G;
import android.net.Uri;
import android.util.Base64;
import androidx.media3.common.ParserException;
import androidx.media3.datasource.DataSourceException;
import com.disney.id.android.Guest;
import java.io.IOException;
import java.net.URLDecoder;

/* JADX INFO: compiled from: DataSchemeDataSource.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public final class c extends a {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private g f9366e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private byte[] f9367f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f9368g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f9369h;

    public c() {
        super(false);
    }

    @Override // J0.InterfaceC0890i
    public int c(byte[] bArr, int i10, int i11) {
        if (i11 == 0) {
            return 0;
        }
        int i12 = this.f9369h;
        if (i12 == 0) {
            return -1;
        }
        int iMin = Math.min(i11, i12);
        System.arraycopy(G.h(this.f9367f), this.f9368g, bArr, i10, iMin);
        this.f9368g += iMin;
        this.f9369h -= iMin;
        p(iMin);
        return iMin;
    }

    @Override // O0.d
    public void close() {
        if (this.f9367f != null) {
            this.f9367f = null;
            q();
        }
        this.f9366e = null;
    }

    @Override // O0.d
    public Uri getUri() {
        g gVar = this.f9366e;
        if (gVar != null) {
            return gVar.f9376a;
        }
        return null;
    }

    @Override // O0.d
    public long i(g gVar) throws IOException {
        r(gVar);
        this.f9366e = gVar;
        Uri uriNormalizeScheme = gVar.f9376a.normalizeScheme();
        String scheme = uriNormalizeScheme.getScheme();
        C1466a.b(Guest.DATA.equals(scheme), "Unsupported scheme: " + scheme);
        String[] strArrA1 = G.a1(uriNormalizeScheme.getSchemeSpecificPart(), ",");
        if (strArrA1.length != 2) {
            throw ParserException.b("Unexpected URI format: " + uriNormalizeScheme, null);
        }
        String str = strArrA1[1];
        if (strArrA1[0].contains(";base64")) {
            try {
                this.f9367f = Base64.decode(str, 0);
            } catch (IllegalArgumentException e10) {
                throw ParserException.b("Error while parsing Base64 encoded string: " + str, e10);
            }
        } else {
            this.f9367f = G.q0(URLDecoder.decode(str, p254t5.d.f51845a.name()));
        }
        long j10 = gVar.f9382g;
        byte[] bArr = this.f9367f;
        if (j10 > bArr.length) {
            this.f9367f = null;
            throw new DataSourceException(2008);
        }
        int i10 = (int) j10;
        this.f9368g = i10;
        int length = bArr.length - i10;
        this.f9369h = length;
        long j11 = gVar.f9383h;
        if (j11 != -1) {
            this.f9369h = (int) Math.min(length, j11);
        }
        s(gVar);
        long j12 = gVar.f9383h;
        return j12 != -1 ? j12 : this.f9369h;
    }
}
