package co.ujet.android.api.constant;

import com.adobe.marketing.mobile.assurance.internal.AssuranceConstants;
import kotlin.Metadata;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001¨\u0006\u0002"}, d2 = {"Lco/ujet/android/api/constant/HttpMethod;", "", "ujet_basicRelease"}, k = 1, mv = {1, 8, 0})
public enum HttpMethod {
    Get("GET"),
    Post(AssuranceConstants.BlobKeys.UPLOAD_HTTP_METHOD),
    Put("PUT"),
    Patch(AssuranceConstants.BlobKeys.UPLOAD_HTTP_METHOD),
    /* JADX INFO: Fake field, exist only in values array */
    Delete("DELETE");

    public final String a;

    HttpMethod(String str) {
        this.a = str;
    }
}
