package co.ujet.android.ui.domain;

import co.ujet.android.commons.libs.uson.SerializedName;
import com.adobe.marketing.mobile.messaging.MessagingConstants;
import com.adobe.marketing.mobile.notificationbuilder.PushTemplateConstants;
import com.braze.models.inappmessage.InAppMessageBase;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SendButtonStyle.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0015\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B)\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\u0007J\u0010\u0010\u0013\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u000fJ\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u0015\u001a\u0004\u0018\u00010\u0005HÆ\u0003J2\u0010\u0016\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005HÆ\u0001¢\u0006\u0002\u0010\u0017J\u0013\u0010\u0018\u001a\u00020\u00032\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001a\u001a\u00020\u001bHÖ\u0001J\t\u0010\u001c\u001a\u00020\u0005HÖ\u0001R \u0010\u0004\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR \u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\t\"\u0004\b\r\u0010\u000bR\"\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u0010\n\u0002\u0010\u0012\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011¨\u0006\u001d"}, d2 = {"Lco/ujet/android/ui/domain/SendButtonStyle;", "", "visible", "", MessagingConstants.ContentCard.UIKeys.IMAGE, "", OTUXParamsKeys.OT_UX_TEXT_COLOR, "(Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;)V", "getImage", "()Ljava/lang/String;", "setImage", "(Ljava/lang/String;)V", "getTextColor", PushTemplateConstants.MethodNames.SET_TEXT_COLOR, "getVisible", "()Ljava/lang/Boolean;", "setVisible", "(Ljava/lang/Boolean;)V", "Ljava/lang/Boolean;", "component1", "component2", "component3", "copy", "(Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;)Lco/ujet/android/ui/domain/SendButtonStyle;", "equals", "other", "hashCode", "", "toString", "ui_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final /* data */ class SendButtonStyle {

    @SerializedName("image_reference")
    private String image;

    @SerializedName(InAppMessageBase.MESSAGE_TEXT_COLOR)
    private String textColor;

    @SerializedName("visible")
    private Boolean visible;

    public SendButtonStyle() {
        this(null, null, null, 7, null);
    }

    public static /* synthetic */ SendButtonStyle copy$default(SendButtonStyle sendButtonStyle, Boolean bool, String str, String str2, int i, Object obj) {
        if ((i & 1) != 0) {
            bool = sendButtonStyle.visible;
        }
        if ((i & 2) != 0) {
            str = sendButtonStyle.image;
        }
        if ((i & 4) != 0) {
            str2 = sendButtonStyle.textColor;
        }
        return sendButtonStyle.copy(bool, str, str2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Boolean getVisible() {
        return this.visible;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getImage() {
        return this.image;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getTextColor() {
        return this.textColor;
    }

    public final SendButtonStyle copy(Boolean visible, String image, String textColor) {
        return new SendButtonStyle(visible, image, textColor);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SendButtonStyle)) {
            return false;
        }
        SendButtonStyle sendButtonStyle = (SendButtonStyle) other;
        return Intrinsics.areEqual(this.visible, sendButtonStyle.visible) && Intrinsics.areEqual(this.image, sendButtonStyle.image) && Intrinsics.areEqual(this.textColor, sendButtonStyle.textColor);
    }

    public int hashCode() {
        Boolean bool = this.visible;
        int iHashCode = (bool == null ? 0 : bool.hashCode()) * 31;
        String str = this.image;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.textColor;
        return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
    }

    public String toString() {
        return "SendButtonStyle(visible=" + this.visible + ", image=" + this.image + ", textColor=" + this.textColor + ")";
    }

    public SendButtonStyle(Boolean bool, String str, String str2) {
        this.visible = bool;
        this.image = str;
        this.textColor = str2;
    }

    public /* synthetic */ SendButtonStyle(Boolean bool, String str, String str2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? Boolean.TRUE : bool, (i & 2) != 0 ? null : str, (i & 4) != 0 ? null : str2);
    }

    public final Boolean getVisible() {
        return this.visible;
    }

    public final void setVisible(Boolean bool) {
        this.visible = bool;
    }

    public final String getImage() {
        return this.image;
    }

    public final void setImage(String str) {
        this.image = str;
    }

    public final String getTextColor() {
        return this.textColor;
    }

    public final void setTextColor(String str) {
        this.textColor = str;
    }
}
