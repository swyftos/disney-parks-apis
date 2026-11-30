package co.ujet.android.clean.entity.email;

import co.ujet.android.commons.libs.uson.SerializedName;

/* JADX INFO: loaded from: classes2.dex */
public class EmailResponse {

    @SerializedName("attachment_count")
    public String attachmentCount;

    @SerializedName("fail_reason")
    public String failReason;

    @SerializedName("id")
    public int id;

    @SerializedName("status")
    public String status;

    @SerializedName("type")
    public String type;
}
