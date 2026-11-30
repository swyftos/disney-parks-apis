package co.ujet.android.api.constant;

import com.wdpr.ee.ra.rahybrid.server.HybridContentServer;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001¨\u0006\u0002"}, d2 = {"Lco/ujet/android/api/constant/HttpMethod;", "", "ujet_basicRelease"}, k = 1, mv = {1, 8, 0})
public enum HttpMethod {
    Get(HybridContentServer.WebRequestMethodType.GET),
    Post("POST"),
    Put(HybridContentServer.WebRequestMethodType.PUT),
    Patch("POST"),
    /* JADX INFO: Fake field, exist only in values array */
    Delete("DELETE");

    public final String a;

    HttpMethod(String str) {
        this.a = str;
    }
}
