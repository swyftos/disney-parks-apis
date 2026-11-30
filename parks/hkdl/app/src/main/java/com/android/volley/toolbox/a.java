package com.android.volley.toolbox;

import com.android.volley.n;
import java.io.IOException;
import java.net.SocketTimeoutException;
import java.util.ArrayList;
import java.util.Map;
import org.apache.http.Header;
import org.apache.http.HttpResponse;
import org.apache.http.conn.ConnectTimeoutException;

/* JADX INFO: loaded from: hkdl-dex\classes12.dex */
class a extends b {
    private final h a;

    a(h hVar) {
        this.a = hVar;
    }

    @Override // com.android.volley.toolbox.b
    public g b(n<?> nVar, Map<String, String> map) throws com.android.volley.a, IOException {
        try {
            HttpResponse httpResponseA = this.a.a(nVar, map);
            int statusCode = httpResponseA.getStatusLine().getStatusCode();
            Header[] allHeaders = httpResponseA.getAllHeaders();
            ArrayList arrayList = new ArrayList(allHeaders.length);
            for (Header header : allHeaders) {
                arrayList.add(new com.android.volley.g(header.getName(), header.getValue()));
            }
            if (httpResponseA.getEntity() == null) {
                return new g(statusCode, arrayList);
            }
            long contentLength = httpResponseA.getEntity().getContentLength();
            if (((int) contentLength) == contentLength) {
                return new g(statusCode, arrayList, (int) httpResponseA.getEntity().getContentLength(), httpResponseA.getEntity().getContent());
            }
            throw new IOException("Response too large: " + contentLength);
        } catch (ConnectTimeoutException e) {
            throw new SocketTimeoutException(e.getMessage());
        }
    }
}
