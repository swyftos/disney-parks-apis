package androidx.media3.exoplayer.drm;

import J0.C0888g;
import M0.C1466a;
import M0.G;
import android.net.Uri;
import android.text.TextUtils;
import androidx.media3.datasource.HttpDataSource$InvalidResponseCodeException;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import p267u5.AbstractC5174u;

/* JADX INFO: compiled from: HttpMediaDrmCallback.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public final class o implements p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final O0.d.a f20027a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f20028b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final boolean f20029c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Map<String, String> f20030d;

    public o(String str, boolean z10, O0.d.a aVar) {
        C1466a.a((z10 && TextUtils.isEmpty(str)) ? false : true);
        this.f20027a = aVar;
        this.f20028b = str;
        this.f20029c = z10;
        this.f20030d = new HashMap();
    }

    private static byte[] c(O0.d.a aVar, String str, byte[] bArr, Map<String, String> map) throws MediaDrmCallbackException {
        O0.n nVar = new O0.n(aVar.a());
        O0.g gVarA = new O0.g.b().i(str).e(map).d(2).c(bArr).b(1).a();
        int i10 = 0;
        O0.g gVarA2 = gVarA;
        while (true) {
            try {
                O0.e eVar = new O0.e(nVar, gVarA2);
                try {
                    byte[] bArrB = p280v5.a.b(eVar);
                    G.l(eVar);
                    return bArrB;
                } catch (HttpDataSource$InvalidResponseCodeException e10) {
                    try {
                        String strD = d(e10, i10);
                        if (strD == null) {
                            throw e10;
                        }
                        i10++;
                        gVarA2 = gVarA2.a().i(strD).a();
                        G.l(eVar);
                    } catch (Throwable th) {
                        G.l(eVar);
                        throw th;
                    }
                }
            } catch (Exception e11) {
                throw new MediaDrmCallbackException(gVarA, (Uri) C1466a.e(nVar.q()), nVar.e(), nVar.p(), e11);
            }
        }
    }

    private static String d(HttpDataSource$InvalidResponseCodeException httpDataSource$InvalidResponseCodeException, int i10) {
        Map<String, List<String>> map;
        List<String> list;
        int i11 = httpDataSource$InvalidResponseCodeException.f19297d;
        if ((i11 != 307 && i11 != 308) || i10 >= 5 || (map = httpDataSource$InvalidResponseCodeException.f19299f) == null || (list = map.get("Location")) == null || list.isEmpty()) {
            return null;
        }
        return list.get(0);
    }

    @Override // androidx.media3.exoplayer.drm.p
    public byte[] a(UUID uuid, m.a aVar) throws MediaDrmCallbackException {
        String str;
        String strB = aVar.b();
        if (this.f20029c || TextUtils.isEmpty(strB)) {
            strB = this.f20028b;
        }
        if (TextUtils.isEmpty(strB)) {
            O0.g.b bVar = new O0.g.b();
            Uri uri = Uri.EMPTY;
            throw new MediaDrmCallbackException(bVar.h(uri).a(), uri, AbstractC5174u.k(), 0L, new IllegalStateException("No license URL"));
        }
        HashMap map = new HashMap();
        UUID uuid2 = C0888g.f3356e;
        if (uuid2.equals(uuid)) {
            str = "text/xml";
        } else {
            str = C0888g.f3354c.equals(uuid) ? "application/json" : "application/octet-stream";
        }
        map.put("Content-Type", str);
        if (uuid2.equals(uuid)) {
            map.put("SOAPAction", "http://schemas.microsoft.com/DRM/2007/03/protocols/AcquireLicense");
        }
        synchronized (this.f20030d) {
            map.putAll(this.f20030d);
        }
        return c(this.f20027a, strB, aVar.a(), map);
    }

    @Override // androidx.media3.exoplayer.drm.p
    public byte[] b(UUID uuid, m.d dVar) throws MediaDrmCallbackException {
        return c(this.f20027a, dVar.b() + "&signedRequest=" + G.G(dVar.a()), null, Collections.EMPTY_MAP);
    }

    public void e(String str, String str2) {
        C1466a.e(str);
        C1466a.e(str2);
        synchronized (this.f20030d) {
            this.f20030d.put(str, str2);
        }
    }
}
