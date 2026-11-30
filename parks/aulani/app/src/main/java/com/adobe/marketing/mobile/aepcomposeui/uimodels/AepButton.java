package com.adobe.marketing.mobile.aepcomposeui.uimodels;

import com.adobe.marketing.mobile.aepcomposeui.AepUIConstants;
import com.adobe.marketing.mobile.messaging.MessagingConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: AepButton.kt */
/* JADX INFO: loaded from: aulani-dex\classes4.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0002\u0010\u0007J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0006HÆ\u0003J'\u0010\u0010\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0006HÆ\u0001J\u0013\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001J\t\u0010\u0016\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0017"}, d2 = {"Lcom/adobe/marketing/mobile/aepcomposeui/uimodels/AepButton;", "", "id", "", MessagingConstants.ContentCard.UIKeys.ACTION_URL, MessagingConstants.ContentCard.UIKeys.TEXT, "Lcom/adobe/marketing/mobile/aepcomposeui/uimodels/AepText;", "(Ljava/lang/String;Ljava/lang/String;Lcom/adobe/marketing/mobile/aepcomposeui/uimodels/AepText;)V", "getActionUrl", "()Ljava/lang/String;", "getId", "getText", "()Lcom/adobe/marketing/mobile/aepcomposeui/uimodels/AepText;", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "messaging_phoneRelease"}, k = 1, mv = {1, 5, 1}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
public final /* data */ class AepButton {
    public static final int $stable = 0;
    private final String actionUrl;
    private final String id;
    private final AepText text;

    public static /* synthetic */ AepButton copy$default(AepButton aepButton, String str, String str2, AepText aepText, int i, Object obj) {
        if ((i & 1) != 0) {
            str = aepButton.id;
        }
        if ((i & 2) != 0) {
            str2 = aepButton.actionUrl;
        }
        if ((i & 4) != 0) {
            aepText = aepButton.text;
        }
        return aepButton.copy(str, str2, aepText);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getActionUrl() {
        return this.actionUrl;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final AepText getText() {
        return this.text;
    }

    public final AepButton copy(String id, String actionUrl, AepText text) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(actionUrl, MessagingConstants.ContentCard.UIKeys.ACTION_URL);
        Intrinsics.checkNotNullParameter(text, MessagingConstants.ContentCard.UIKeys.TEXT);
        return new AepButton(id, actionUrl, text);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AepButton)) {
            return false;
        }
        AepButton aepButton = (AepButton) other;
        return Intrinsics.areEqual(this.id, aepButton.id) && Intrinsics.areEqual(this.actionUrl, aepButton.actionUrl) && Intrinsics.areEqual(this.text, aepButton.text);
    }

    public int hashCode() {
        return (((this.id.hashCode() * 31) + this.actionUrl.hashCode()) * 31) + this.text.hashCode();
    }

    public String toString() {
        return "AepButton(id=" + this.id + ", actionUrl=" + this.actionUrl + ", text=" + this.text + ')';
    }

    public AepButton(String str, String str2, AepText aepText) {
        Intrinsics.checkNotNullParameter(str, "id");
        Intrinsics.checkNotNullParameter(str2, MessagingConstants.ContentCard.UIKeys.ACTION_URL);
        Intrinsics.checkNotNullParameter(aepText, MessagingConstants.ContentCard.UIKeys.TEXT);
        this.id = str;
        this.actionUrl = str2;
        this.text = aepText;
    }

    public final String getId() {
        return this.id;
    }

    public final String getActionUrl() {
        return this.actionUrl;
    }

    public final AepText getText() {
        return this.text;
    }
}
