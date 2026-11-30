package q6;

import android.net.Uri;
import android.text.TextUtils;
import com.google.common.collect.x0;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

/* JADX INFO: loaded from: dlr-dex\classes13.dex */
public final class g0 implements j0 {
    private final j6.f.a a;
    private final String b;
    private final boolean c;
    private final Map<String, String> d;

    public g0(String str, boolean z, j6.f.a aVar) {
        com.google.common.base.s.d((z && TextUtils.isEmpty(str)) ? false : true);
        this.a = aVar;
        this.b = str;
        this.c = z;
        this.d = new HashMap();
    }

    @Override // q6.j0
    public j0.b a(UUID uuid, a0.a aVar) throws k0 {
        String str;
        String strB = aVar.b();
        if (this.c || TextUtils.isEmpty(strB)) {
            strB = this.b;
        }
        if (TextUtils.isEmpty(strB)) {
            j6.j.b bVar = new j6.j.b();
            Uri uri = Uri.EMPTY;
            throw new k0(bVar.i(uri).a(), uri, x0.p(), 0L, new IllegalStateException("No license URL"));
        }
        HashMap map = new HashMap();
        UUID uuid2 = e6.f.e;
        if (uuid2.equals(uuid)) {
            str = "text/xml";
        } else {
            str = e6.f.c.equals(uuid) ? "application/json" : "application/octet-stream";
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

    @Override // q6.j0
    public j0.b b(UUID uuid, a0.d dVar) throws k0 {
        Charset charset = StandardCharsets.UTF_8;
        byte[] bArrB = com.google.common.primitives.b.b(new byte[][]{"{\"signedRequest\":\"".getBytes(charset), dVar.a(), "\"}".getBytes(charset)});
        return x.a(this.a.createDataSource(), dVar.b(), bArrB, x0.r("Content-Type", la0.c.D0.toString(), "Content-Length", String.valueOf(bArrB.length)));
    }

    public void c(String str, String str2) {
        com.google.common.base.s.s(str);
        com.google.common.base.s.s(str2);
        synchronized (this.d) {
            this.d.put(str, str2);
        }
    }
}
