package co.ujet.android.commons.domain.chat;

import co.ujet.android.commons.libs.uson.SerializedName;
import com.adobe.marketing.mobile.assurance.internal.AssuranceConstants;
import com.adobe.marketing.mobile.messaging.MessagingConstants;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: WebForm.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u001a\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001BM\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\u0002\u0010\nJ\u000b\u0010 \u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010!\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\"\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010#\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010$\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010%\u001a\u0004\u0018\u00010\tHÆ\u0003¢\u0006\u0002\u0010\u0019JV\u0010&\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\tHÆ\u0001¢\u0006\u0002\u0010'J\u0013\u0010(\u001a\u00020\u000f2\b\u0010)\u001a\u0004\u0018\u00010*HÖ\u0003J\t\u0010+\u001a\u00020\tHÖ\u0001J\t\u0010,\u001a\u00020\u0003HÖ\u0001R\u0018\u0010\u0007\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0018\u0010\u0006\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u001a\u0010\u000e\u001a\u00020\u000fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u0010\"\u0004\b\u0011\u0010\u0012R\u0018\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\fR\u001c\u0010\u0014\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\f\"\u0004\b\u0016\u0010\u0017R\u001a\u0010\b\u001a\u0004\u0018\u00010\t8\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u001a\u001a\u0004\b\u0018\u0010\u0019R\u001a\u0010\u001b\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001c\u0010\f\"\u0004\b\u001d\u0010\u0017R\u0018\u0010\u0005\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\fR\u0018\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\f¨\u0006-"}, d2 = {"Lco/ujet/android/commons/domain/chat/WebForm;", "Ljava/io/Serializable;", "name", "", "title", "subtitle", MessagingConstants.ContentCard.UIKeys.IMAGE, "externalFormId", "smartActionId", "", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;)V", "getExternalFormId", "()Ljava/lang/String;", "getImage", "isCompleted", "", "()Z", "setCompleted", "(Z)V", "getName", "signature", "getSignature", "setSignature", "(Ljava/lang/String;)V", "getSmartActionId", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", AssuranceConstants.QuickConnect.DEVICE_API_PATH_STATUS, "getStatus", "setStatus", "getSubtitle", "getTitle", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;)Lco/ujet/android/commons/domain/chat/WebForm;", "equals", "other", "", "hashCode", "toString", "commons_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final /* data */ class WebForm implements Serializable {

    @SerializedName("external_form_id")
    private final String externalFormId;

    @SerializedName(MessagingConstants.ContentCard.UIKeys.IMAGE)
    private final String image;
    private boolean isCompleted;

    @SerializedName("name")
    private final String name;
    private String signature;

    @SerializedName("smart_action_id")
    private final Integer smartActionId;
    private String status;

    @SerializedName("subtitle")
    private final String subtitle;

    @SerializedName("title")
    private final String title;

    public WebForm() {
        this(null, null, null, null, null, null, 63, null);
    }

    public static /* synthetic */ WebForm copy$default(WebForm webForm, String str, String str2, String str3, String str4, String str5, Integer num, int i, Object obj) {
        if ((i & 1) != 0) {
            str = webForm.name;
        }
        if ((i & 2) != 0) {
            str2 = webForm.title;
        }
        if ((i & 4) != 0) {
            str3 = webForm.subtitle;
        }
        if ((i & 8) != 0) {
            str4 = webForm.image;
        }
        if ((i & 16) != 0) {
            str5 = webForm.externalFormId;
        }
        if ((i & 32) != 0) {
            num = webForm.smartActionId;
        }
        String str6 = str5;
        Integer num2 = num;
        return webForm.copy(str, str2, str3, str4, str6, num2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getName() {
        return this.name;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getSubtitle() {
        return this.subtitle;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getImage() {
        return this.image;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getExternalFormId() {
        return this.externalFormId;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final Integer getSmartActionId() {
        return this.smartActionId;
    }

    public final WebForm copy(String name, String title, String subtitle, String image, String externalFormId, Integer smartActionId) {
        return new WebForm(name, title, subtitle, image, externalFormId, smartActionId);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof WebForm)) {
            return false;
        }
        WebForm webForm = (WebForm) other;
        return Intrinsics.areEqual(this.name, webForm.name) && Intrinsics.areEqual(this.title, webForm.title) && Intrinsics.areEqual(this.subtitle, webForm.subtitle) && Intrinsics.areEqual(this.image, webForm.image) && Intrinsics.areEqual(this.externalFormId, webForm.externalFormId) && Intrinsics.areEqual(this.smartActionId, webForm.smartActionId);
    }

    public int hashCode() {
        String str = this.name;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.title;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.subtitle;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.image;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.externalFormId;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        Integer num = this.smartActionId;
        return iHashCode5 + (num != null ? num.hashCode() : 0);
    }

    public String toString() {
        return "WebForm(name=" + this.name + ", title=" + this.title + ", subtitle=" + this.subtitle + ", image=" + this.image + ", externalFormId=" + this.externalFormId + ", smartActionId=" + this.smartActionId + ")";
    }

    public WebForm(String str, String str2, String str3, String str4, String str5, Integer num) {
        this.name = str;
        this.title = str2;
        this.subtitle = str3;
        this.image = str4;
        this.externalFormId = str5;
        this.smartActionId = num;
        this.status = "";
    }

    public /* synthetic */ WebForm(String str, String str2, String str3, String str4, String str5, Integer num, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : str, (i & 2) != 0 ? null : str2, (i & 4) != 0 ? null : str3, (i & 8) != 0 ? null : str4, (i & 16) != 0 ? null : str5, (i & 32) != 0 ? null : num);
    }

    public final String getName() {
        return this.name;
    }

    public final String getTitle() {
        return this.title;
    }

    public final String getSubtitle() {
        return this.subtitle;
    }

    public final String getImage() {
        return this.image;
    }

    public final String getExternalFormId() {
        return this.externalFormId;
    }

    public final Integer getSmartActionId() {
        return this.smartActionId;
    }

    public final String getStatus() {
        return this.status;
    }

    public final void setStatus(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.status = str;
    }

    public final String getSignature() {
        return this.signature;
    }

    public final void setSignature(String str) {
        this.signature = str;
    }

    /* JADX INFO: renamed from: isCompleted, reason: from getter */
    public final boolean getIsCompleted() {
        return this.isCompleted;
    }

    public final void setCompleted(boolean z) {
        this.isCompleted = z;
    }
}
