package co.ujet.android.api.request;

import co.ujet.android.commons.libs.uson.SerializedName;
import com.adobe.marketing.mobile.assurance.internal.AssuranceConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001:\u0002\u0007\bB\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u001c\u0010\u0005\u001a\b\u0018\u00010\u0004R\u00020\u00008\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006¨\u0006\t"}, d2 = {"Lco/ujet/android/api/request/PreSessionStatusRequest;", "", "<init>", "()V", "Lco/ujet/android/api/request/PreSessionStatusRequest$Data;", "preSessionData", "Lco/ujet/android/api/request/PreSessionStatusRequest$Data;", "Companion", "Data", "ujet_basicRelease"}, k = 1, mv = {1, 8, 0})
public final class PreSessionStatusRequest {

    @SerializedName("smart_action")
    private Data preSessionData;

    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lco/ujet/android/api/request/PreSessionStatusRequest$Companion;", "", "ujet_basicRelease"}, k = 1, mv = {1, 8, 0})
    public static final class Companion {
    }

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\b\u0086\u0004\u0018\u00002\u00020\u0001R\u0016\u0010\u0003\u001a\u00020\u00028\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004R\u0016\u0010\u0005\u001a\u00020\u00028\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b\u0005\u0010\u0004R\u0018\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b\u0006\u0010\u0004R\u0016\u0010\b\u001a\u00020\u00078\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b\b\u0010\tR\u0016\u0010\u000b\u001a\u00020\n8\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b\u000b\u0010\fR\u0016\u0010\r\u001a\u00020\u00028\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b\r\u0010\u0004¨\u0006\u000e"}, d2 = {"Lco/ujet/android/api/request/PreSessionStatusRequest$Data;", "", "", "type", "Ljava/lang/String;", "notifiedAt", "endedAt", "", "mandatory", "Z", "", "photosCount", "I", AssuranceConstants.QuickConnect.DEVICE_API_PATH_STATUS, "ujet_basicRelease"}, k = 1, mv = {1, 8, 0})
    public final class Data {

        @SerializedName("ended_at")
        private String endedAt;

        @SerializedName("mandatory")
        private boolean mandatory;

        @SerializedName("notified_at")
        private String notifiedAt;

        @SerializedName("number_of_photos")
        private int photosCount;

        @SerializedName(AssuranceConstants.QuickConnect.DEVICE_API_PATH_STATUS)
        private String status;

        @SerializedName("type")
        private String type;

        public Data(String str, String str2, String str3, boolean z, int i, String str4) {
            Intrinsics.checkNotNullParameter(str, "type");
            Intrinsics.checkNotNullParameter(str2, "notifiedAt");
            Intrinsics.checkNotNullParameter(str4, AssuranceConstants.QuickConnect.DEVICE_API_PATH_STATUS);
            this.type = str;
            this.notifiedAt = str2;
            this.endedAt = str3;
            this.mandatory = z;
            this.photosCount = i;
            this.status = str4;
        }
    }
}
