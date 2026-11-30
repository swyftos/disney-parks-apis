package com.android.volley.toolbox;

import com.android.volley.n;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Map;
import org.apache.http.Header;
import org.apache.http.HttpResponse;
import org.apache.http.ProtocolVersion;
import org.apache.http.entity.BasicHttpEntity;
import org.apache.http.message.BasicHeader;
import org.apache.http.message.BasicHttpResponse;
import org.apache.http.message.BasicStatusLine;

/* JADX INFO: loaded from: hkdl-dex\classes12.dex */
public abstract class b implements h {
    @Override // com.android.volley.toolbox.h
    @Deprecated
    public final HttpResponse a(n<?> nVar, Map<String, String> map) throws com.android.volley.a, IOException {
        g gVarB = b(nVar, map);
        BasicHttpResponse basicHttpResponse = new BasicHttpResponse(new BasicStatusLine(new ProtocolVersion("HTTP", 1, 1), gVarB.d(), ""));
        ArrayList arrayList = new ArrayList();
        for (com.android.volley.g gVar : gVarB.c()) {
            arrayList.add(new BasicHeader(gVar.a(), gVar.b()));
        }
        basicHttpResponse.setHeaders((Header[]) arrayList.toArray(new Header[arrayList.size()]));
        InputStream inputStreamA = gVarB.a();
        if (inputStreamA != null) {
            BasicHttpEntity basicHttpEntity = new BasicHttpEntity();
            basicHttpEntity.setContent(inputStreamA);
            basicHttpEntity.setContentLength(gVarB.b());
            basicHttpResponse.setEntity(basicHttpEntity);
        }
        return basicHttpResponse;
    }

    public abstract g b(n<?> nVar, Map<String, String> map) throws com.android.volley.a, IOException;
}
