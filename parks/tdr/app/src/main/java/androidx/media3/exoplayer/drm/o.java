package androidx.media3.exoplayer.drm;

import K0.C0400g;
import N0.C0574a;
import N0.G;
import android.net.Uri;
import android.text.TextUtils;
import androidx.media3.datasource.HttpDataSource$InvalidResponseCodeException;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import v5.u;

/* JADX INFO: compiled from: HttpMediaDrmCallback.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class o implements p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final P0.d.a f10675a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f10676b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final boolean f10677c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Map<String, String> f10678d;

    public o(String str, boolean z4, P0.d.a aVar) {
        C0574a.a((z4 && TextUtils.isEmpty(str)) ? false : true);
        this.f10675a = aVar;
        this.f10676b = str;
        this.f10677c = z4;
        this.f10678d = new HashMap();
    }

    private static byte[] c(P0.d.a aVar, String str, byte[] bArr, Map<String, String> map) throws MediaDrmCallbackException {
        P0.n nVar = new P0.n(aVar.a());
        P0.g gVarA = new P0.g.b().i(str).e(map).d(2).c(bArr).b(1).a();
        int i5 = 0;
        P0.g gVarA2 = gVarA;
        while (true) {
            try {
                P0.e eVar = new P0.e(nVar, gVarA2);
                try {
                    byte[] bArrB = w5.a.b(eVar);
                    G.l(eVar);
                    return bArrB;
                } catch (HttpDataSource$InvalidResponseCodeException e5) {
                    try {
                        String strD = d(e5, i5);
                        if (strD == null) {
                            throw e5;
                        }
                        i5++;
                        gVarA2 = gVarA2.a().i(strD).a();
                        G.l(eVar);
                    } catch (Throwable th) {
                        G.l(eVar);
                        throw th;
                    }
                }
            } catch (Exception e6) {
                throw new MediaDrmCallbackException(gVarA, (Uri) C0574a.e(nVar.q()), nVar.f(), nVar.p(), e6);
            }
        }
    }

    private static String d(HttpDataSource$InvalidResponseCodeException httpDataSource$InvalidResponseCodeException, int i5) {
        Map<String, List<String>> map;
        List<String> list;
        int i6 = httpDataSource$InvalidResponseCodeException.f9945d;
        if ((i6 != 307 && i6 != 308) || i5 >= 5 || (map = httpDataSource$InvalidResponseCodeException.f9947f) == null || (list = map.get("Location")) == null || list.isEmpty()) {
            return null;
        }
        return list.get(0);
    }

    @Override // androidx.media3.exoplayer.drm.p
    public byte[] a(UUID uuid, m.a aVar) throws MediaDrmCallbackException {
        String str;
        String strB = aVar.b();
        if (this.f10677c || TextUtils.isEmpty(strB)) {
            strB = this.f10676b;
        }
        if (TextUtils.isEmpty(strB)) {
            P0.g.b bVar = new P0.g.b();
            Uri uri = Uri.EMPTY;
            throw new MediaDrmCallbackException(bVar.h(uri).a(), uri, u.l(), 0L, new IllegalStateException("No license URL"));
        }
        HashMap map = new HashMap();
        UUID uuid2 = C0400g.f1801e;
        if (uuid2.equals(uuid)) {
            str = "text/xml";
        } else {
            str = C0400g.f1799c.equals(uuid) ? "application/json" : "application/octet-stream";
        }
        map.put("Content-Type", str);
        if (uuid2.equals(uuid)) {
            map.put("SOAPAction", "http://schemas.microsoft.com/DRM/2007/03/protocols/AcquireLicense");
        }
        synchronized (this.f10678d) {
            map.putAll(this.f10678d);
        }
        return c(this.f10675a, strB, aVar.a(), map);
    }

    @Override // androidx.media3.exoplayer.drm.p
    public byte[] b(UUID uuid, m.d dVar) throws MediaDrmCallbackException {
        return c(this.f10675a, dVar.b() + "&signedRequest=" + G.G(dVar.a()), null, Collections.EMPTY_MAP);
    }

    public void e(String str, String str2) {
        C0574a.e(str);
        C0574a.e(str2);
        synchronized (this.f10678d) {
            this.f10678d.put(str, str2);
        }
    }
}
