package co.ujet.android.api.request;

import co.ujet.android.commons.libs.uson.SerializedName;
import com.adobe.marketing.mobile.assurance.internal.AssuranceConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\u0018\u00002\u00020\u0001R\u0016\u0010\u0003\u001a\u00020\u00028\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lco/ujet/android/api/request/InSessionStatusRequest;", "", "", AssuranceConstants.QuickConnect.DEVICE_API_PATH_STATUS, "Ljava/lang/String;", "ujet_basicRelease"}, k = 1, mv = {1, 8, 0})
public final class InSessionStatusRequest {

    @SerializedName(AssuranceConstants.QuickConnect.DEVICE_API_PATH_STATUS)
    private String status;

    public InSessionStatusRequest(String str) {
        Intrinsics.checkNotNullParameter(str, AssuranceConstants.QuickConnect.DEVICE_API_PATH_STATUS);
        this.status = str;
    }
}
