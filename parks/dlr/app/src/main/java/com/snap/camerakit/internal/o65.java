package com.snap.camerakit.internal;

import com.looksery.sdk.domain.UriRequest;
import com.venuenext.vncoredata.utils.Utils;
import com.venuenext.vnlocationservice.Analytics;
import java.net.URI;
import java.net.URISyntaxException;
import java.util.Map;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class o65 implements pq2 {
    public final /* synthetic */ kq5 a;

    public o65(kq5 kq5Var) {
        this.a = kq5Var;
    }

    @Override // com.snap.camerakit.internal.pq2
    public final Object a(Object obj) {
        kw0 tb0Var;
        wb0 wb0Var;
        kw0 tb0Var2;
        sl0 sl0Var;
        UriRequest uriRequest = (UriRequest) obj;
        vc0.j(uriRequest, "uriRequest");
        String id = uriRequest.getId();
        if (id == null) {
            tb0Var = sl0.a;
        } else {
            String string = id.toString();
            tb0Var = rn.l(string) ? sl0.a : new tb0(string);
        }
        Object obj2 = null;
        tb0 tb0Var3 = tb0Var instanceof tb0 ? (tb0) tb0Var : null;
        if (tb0Var3 != null) {
            String lensId = uriRequest.getLensId();
            if (lensId == null) {
                sl0Var = sl0.a;
            } else {
                String string2 = lensId.toString();
                if (rn.l(string2)) {
                    sl0Var = sl0.a;
                } else {
                    tb0Var2 = new tb0(string2);
                }
                String uri = uriRequest.getUri();
                vc0.i(uri, "uri");
                byte[] data = uriRequest.getData();
                vc0.i(data, Analytics.DataStore.COLUMN);
                String method = uriRequest.getMethod();
                vc0.i(method, "method");
                String contentType = uriRequest.getContentType();
                vc0.i(contentType, "contentType");
                Map metadata = uriRequest.getMetadata();
                vc0.i(metadata, "metadata");
                wb0Var = new wb0(tb0Var3, tb0Var2, uri, data, method, contentType, metadata, uriRequest.isUnary(), false);
            }
            tb0Var2 = sl0Var;
            String uri2 = uriRequest.getUri();
            vc0.i(uri2, "uri");
            byte[] data2 = uriRequest.getData();
            vc0.i(data2, Analytics.DataStore.COLUMN);
            String method2 = uriRequest.getMethod();
            vc0.i(method2, "method");
            String contentType2 = uriRequest.getContentType();
            vc0.i(contentType2, "contentType");
            Map metadata2 = uriRequest.getMetadata();
            vc0.i(metadata2, "metadata");
            wb0Var = new wb0(tb0Var3, tb0Var2, uri2, data2, method2, contentType2, metadata2, uriRequest.isUnary(), false);
        } else {
            wb0Var = null;
        }
        if (wb0Var == null) {
            return lt5.a;
        }
        try {
            URI uri3 = new URI(wb0Var.c);
            if (uri3.getHost() == null) {
                return bd4.j0(new nw0(wb0Var, "URI has malformed hostname: " + uri3.getRawPath(), ru2.a, bi.a, Utils.Str.EMPTY_STRING));
            }
            for (Object obj3 : this.a.b) {
                if (((ik2) obj3).e(wb0Var)) {
                    obj2 = obj3;
                    break;
                }
            }
            ik2 ik2Var = (ik2) obj2;
            if (ik2Var == null) {
                return bd4.j0(new e61(wb0Var));
            }
            vk1 vk1VarE0 = bd4.x(ik2Var.e(), ik2Var.e().q(new np3(ik2Var, wb0Var)).v0(ep2.a)).e(new uz3(wb0Var)).e0(this.a.d.e(new la4(wb0Var)).O(new sm4(ik2Var, wb0Var)));
            vk1VarE0.getClass();
            xo2 xo2Var = new xo2(vk1VarE0);
            return wb0Var.h ? new rq0(xo2Var) : xo2Var;
        } catch (URISyntaxException unused) {
            return bd4.j0(new nw0(wb0Var, vd5.a(new StringBuilder("Exception occurred while constructing URI from "), wb0Var.c, '\"'), ru2.a, bi.a, Utils.Str.EMPTY_STRING));
        }
    }
}
