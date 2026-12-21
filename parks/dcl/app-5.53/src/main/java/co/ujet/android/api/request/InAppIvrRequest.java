package co.ujet.android.api.request;

import co.ujet.android.commons.libs.uson.SerializedName;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010$\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0016¢\u0006\u0004\b\u0002\u0010\u0003R\u0016\u0010\u0005\u001a\u00020\u00048\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006R\u0016\u0010\b\u001a\u00020\u00078\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b\b\u0010\tR\u0018\u0010\n\u001a\u0004\u0018\u00010\u00048\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b\n\u0010\u0006R\u0018\u0010\u000b\u001a\u0004\u0018\u00010\u00048\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b\u000b\u0010\u0006R0\u0010\r\u001a\u001c\u0012\u0004\u0012\u00020\u0004\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00010\f\u0018\u00010\f8\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b\r\u0010\u000e¨\u0006\u000f"}, d2 = {"Lco/ujet/android/api/request/InAppIvrRequest;", "", "<init>", "()V", "", "phoneNumber", "Ljava/lang/String;", "", "menuId", "I", "language", "signedCustomData", "", "unsignedCustomData", "Ljava/util/Map;", "ujet_basicRelease"}, k = 1, mv = {1, 8, 0})
public final class InAppIvrRequest {

    @SerializedName("lang")
    private String language;

    @SerializedName("menu_id")
    private int menuId;

    @SerializedName("phone_number")
    private String phoneNumber;

    @SerializedName("custom_data_signed")
    private String signedCustomData;

    @SerializedName("custom_data_unsigned")
    private Map<String, ? extends Map<String, ? extends Object>> unsignedCustomData;

    public InAppIvrRequest() {
        this.phoneNumber = "";
        this.menuId = 1;
    }

    public InAppIvrRequest(String str, int i, String str2, String str3, Map map) {
        Intrinsics.checkNotNullParameter(str, "phoneNumber");
        this.phoneNumber = str;
        this.menuId = i;
        this.language = str2;
        this.signedCustomData = str3;
        this.unsignedCustomData = map;
    }
}
