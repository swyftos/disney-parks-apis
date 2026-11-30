package com.adobe.marketing.mobile.aepcomposeui.uimodels;

import com.adobe.marketing.mobile.aepcomposeui.AepUIConstants;
import com.adobe.marketing.mobile.messaging.MessagingConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ImageOnlyTemplate.kt */
/* JADX INFO: loaded from: aulani-dex\classes4.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B-\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\u0002\u0010\tJ\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0005HÆ\u0003J\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0014\u001a\u0004\u0018\u00010\bHÆ\u0003J5\u0010\u0015\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\bHÆ\u0001J\u0013\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0019HÖ\u0003J\b\u0010\u001a\u001a\u00020\u001bH\u0016J\t\u0010\u001c\u001a\u00020\u001dHÖ\u0001J\t\u0010\u001e\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u001f"}, d2 = {"Lcom/adobe/marketing/mobile/aepcomposeui/uimodels/ImageOnlyTemplate;", "Lcom/adobe/marketing/mobile/aepcomposeui/uimodels/AepUITemplate;", "id", "", "image", "Lcom/adobe/marketing/mobile/aepcomposeui/uimodels/AepImage;", MessagingConstants.ContentCard.UIKeys.ACTION_URL, MessagingConstants.ContentCard.UIKeys.DISMISS_BTN, "Lcom/adobe/marketing/mobile/aepcomposeui/uimodels/AepIcon;", "(Ljava/lang/String;Lcom/adobe/marketing/mobile/aepcomposeui/uimodels/AepImage;Ljava/lang/String;Lcom/adobe/marketing/mobile/aepcomposeui/uimodels/AepIcon;)V", "getActionUrl", "()Ljava/lang/String;", "getDismissBtn", "()Lcom/adobe/marketing/mobile/aepcomposeui/uimodels/AepIcon;", "getId", "getImage", "()Lcom/adobe/marketing/mobile/aepcomposeui/uimodels/AepImage;", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "", "getType", "Lcom/adobe/marketing/mobile/aepcomposeui/uimodels/AepUITemplateType;", "hashCode", "", "toString", "messaging_phoneRelease"}, k = 1, mv = {1, 5, 1}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
public final /* data */ class ImageOnlyTemplate implements AepUITemplate {
    public static final int $stable = 0;
    private final String actionUrl;
    private final AepIcon dismissBtn;
    private final String id;
    private final AepImage image;

    public static /* synthetic */ ImageOnlyTemplate copy$default(ImageOnlyTemplate imageOnlyTemplate, String str, AepImage aepImage, String str2, AepIcon aepIcon, int i, Object obj) {
        if ((i & 1) != 0) {
            str = imageOnlyTemplate.id;
        }
        if ((i & 2) != 0) {
            aepImage = imageOnlyTemplate.image;
        }
        if ((i & 4) != 0) {
            str2 = imageOnlyTemplate.actionUrl;
        }
        if ((i & 8) != 0) {
            aepIcon = imageOnlyTemplate.dismissBtn;
        }
        return imageOnlyTemplate.copy(str, aepImage, str2, aepIcon);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final AepImage getImage() {
        return this.image;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getActionUrl() {
        return this.actionUrl;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final AepIcon getDismissBtn() {
        return this.dismissBtn;
    }

    public final ImageOnlyTemplate copy(String id, AepImage image, String actionUrl, AepIcon dismissBtn) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(image, "image");
        return new ImageOnlyTemplate(id, image, actionUrl, dismissBtn);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ImageOnlyTemplate)) {
            return false;
        }
        ImageOnlyTemplate imageOnlyTemplate = (ImageOnlyTemplate) other;
        return Intrinsics.areEqual(this.id, imageOnlyTemplate.id) && Intrinsics.areEqual(this.image, imageOnlyTemplate.image) && Intrinsics.areEqual(this.actionUrl, imageOnlyTemplate.actionUrl) && Intrinsics.areEqual(this.dismissBtn, imageOnlyTemplate.dismissBtn);
    }

    public int hashCode() {
        int iHashCode = ((this.id.hashCode() * 31) + this.image.hashCode()) * 31;
        String str = this.actionUrl;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        AepIcon aepIcon = this.dismissBtn;
        return iHashCode2 + (aepIcon != null ? aepIcon.hashCode() : 0);
    }

    public String toString() {
        return "ImageOnlyTemplate(id=" + this.id + ", image=" + this.image + ", actionUrl=" + this.actionUrl + ", dismissBtn=" + this.dismissBtn + ')';
    }

    public ImageOnlyTemplate(String str, AepImage aepImage, String str2, AepIcon aepIcon) {
        Intrinsics.checkNotNullParameter(str, "id");
        Intrinsics.checkNotNullParameter(aepImage, "image");
        this.id = str;
        this.image = aepImage;
        this.actionUrl = str2;
        this.dismissBtn = aepIcon;
    }

    public /* synthetic */ ImageOnlyTemplate(String str, AepImage aepImage, String str2, AepIcon aepIcon, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, aepImage, (i & 4) != 0 ? null : str2, (i & 8) != 0 ? null : aepIcon);
    }

    @Override // com.adobe.marketing.mobile.aepcomposeui.uimodels.AepUITemplate
    public String getId() {
        return this.id;
    }

    public final AepImage getImage() {
        return this.image;
    }

    public final String getActionUrl() {
        return this.actionUrl;
    }

    public final AepIcon getDismissBtn() {
        return this.dismissBtn;
    }

    @Override // com.adobe.marketing.mobile.aepcomposeui.uimodels.AepUITemplate
    public AepUITemplateType getType() {
        return AepUITemplateType.IMAGE_ONLY;
    }
}
