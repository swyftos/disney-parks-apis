package l6;

import android.net.Uri;
import android.text.TextUtils;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public final class g0 implements j0 {
    private final c6.g.a a;
    private final String b;
    private final boolean c;
    private final Map<String, String> d;

    public g0(String str, boolean z, c6.g.a aVar) {
        com.google.common.base.p.d((z && TextUtils.isEmpty(str)) ? false : true);
        this.a = aVar;
        this.b = str;
        this.c = z;
        this.d = new HashMap();
    }

    public void a(String str, String str2) {
        com.google.common.base.p.s(str);
        com.google.common.base.p.s(str2);
        synchronized (this.d) {
            this.d.put(str, str2);
        }
    }

    @Override // l6.j0
    public j0.b executeKeyRequest(UUID uuid, a0.a aVar) throws k0 {
        String str;
        String strB = aVar.b();
        if (this.c || TextUtils.isEmpty(strB)) {
            strB = this.b;
        }
        if (TextUtils.isEmpty(strB)) {
            c6.k.b bVar = new c6.k.b();
            Uri uri = Uri.EMPTY;
            throw new k0(bVar.i(uri).a(), uri, com.google.common.collect.l0.n(), 0L, new IllegalStateException("No license URL"));
        }
        HashMap map = new HashMap();
        UUID uuid2 = x5.f.e;
        if (uuid2.equals(uuid)) {
            str = "text/xml";
        } else {
            str = x5.f.c.equals(uuid) ? "application/json" : "application/octet-stream";
        }
        map.put("Content-Type", str);
        if (uuid2.equals(uuid)) {
            map.put("SOAPAction", "http://schemas.microsoft.com/DRM/2007/03/protocols/AcquireLicense");
        }
        synchronized (this.d) {
            map.putAll(this.d);
        }
        return x.a(this.a.createDataSource(), strB, aVar.a(), map);
    }

    @Override // l6.j0
    public j0.b executeProvisionRequest(UUID uuid, a0.d dVar) throws k0 {
        Charset charset = StandardCharsets.UTF_8;
        byte[] bArrB = com.google.common.primitives.b.b(new byte[][]{"{\"signedRequest\":\"".getBytes(charset), dVar.a(), "\"}".getBytes(charset)});
        return x.a(this.a.createDataSource(), dVar.b(), bArrB, com.google.common.collect.l0.p("Content-Type", mb0.c.D0.toString(), "Content-Length", String.valueOf(bArrB.length)));
    }
}
