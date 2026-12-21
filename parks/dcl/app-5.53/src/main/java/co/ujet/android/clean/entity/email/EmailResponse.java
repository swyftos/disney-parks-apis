package co.ujet.android.clean.entity.email;

import co.ujet.android.commons.libs.uson.SerializedName;
import com.adobe.marketing.mobile.assurance.internal.AssuranceConstants;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
public class EmailResponse {

    @SerializedName("attachment_count")
    public String attachmentCount;

    @SerializedName("fail_reason")
    public String failReason;

    @SerializedName("id")
    public int id;

    @SerializedName(AssuranceConstants.QuickConnect.DEVICE_API_PATH_STATUS)
    public String status;

    @SerializedName("type")
    public String type;
}
