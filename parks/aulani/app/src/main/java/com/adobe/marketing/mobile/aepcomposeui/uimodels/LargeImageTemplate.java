package com.adobe.marketing.mobile.aepcomposeui.uimodels;

import com.adobe.marketing.mobile.aepcomposeui.AepUIConstants;
import com.adobe.marketing.mobile.messaging.MessagingConstants;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: LargeImageTemplate.kt */
/* JADX INFO: loaded from: aulani-dex\classes4.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0016\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001BW\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\u0010\b\u0002\u0010\n\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000b\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000e¢\u0006\u0002\u0010\u000fJ\t\u0010\u001c\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001d\u001a\u00020\u0005HÆ\u0003J\u000b\u0010\u001e\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u001f\u001a\u0004\u0018\u00010\bHÆ\u0003J\u000b\u0010 \u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0011\u0010!\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000bHÆ\u0003J\u000b\u0010\"\u001a\u0004\u0018\u00010\u000eHÆ\u0003J_\u0010#\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\n\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000b2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000eHÆ\u0001J\u0013\u0010$\u001a\u00020%2\b\u0010&\u001a\u0004\u0018\u00010'HÖ\u0003J\b\u0010(\u001a\u00020)H\u0016J\t\u0010*\u001a\u00020+HÖ\u0001J\t\u0010,\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\t\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0019\u0010\n\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0013\u0010\r\u001a\u0004\u0018\u00010\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0011R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0013¨\u0006-"}, d2 = {"Lcom/adobe/marketing/mobile/aepcomposeui/uimodels/LargeImageTemplate;", "Lcom/adobe/marketing/mobile/aepcomposeui/uimodels/AepUITemplate;", "id", "", "title", "Lcom/adobe/marketing/mobile/aepcomposeui/uimodels/AepText;", "body", "image", "Lcom/adobe/marketing/mobile/aepcomposeui/uimodels/AepImage;", MessagingConstants.ContentCard.UIKeys.ACTION_URL, "buttons", "", "Lcom/adobe/marketing/mobile/aepcomposeui/uimodels/AepButton;", MessagingConstants.ContentCard.UIKeys.DISMISS_BTN, "Lcom/adobe/marketing/mobile/aepcomposeui/uimodels/AepIcon;", "(Ljava/lang/String;Lcom/adobe/marketing/mobile/aepcomposeui/uimodels/AepText;Lcom/adobe/marketing/mobile/aepcomposeui/uimodels/AepText;Lcom/adobe/marketing/mobile/aepcomposeui/uimodels/AepImage;Ljava/lang/String;Ljava/util/List;Lcom/adobe/marketing/mobile/aepcomposeui/uimodels/AepIcon;)V", "getActionUrl", "()Ljava/lang/String;", "getBody", "()Lcom/adobe/marketing/mobile/aepcomposeui/uimodels/AepText;", "getButtons", "()Ljava/util/List;", "getDismissBtn", "()Lcom/adobe/marketing/mobile/aepcomposeui/uimodels/AepIcon;", "getId", "getImage", "()Lcom/adobe/marketing/mobile/aepcomposeui/uimodels/AepImage;", "getTitle", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", "", "other", "", "getType", "Lcom/adobe/marketing/mobile/aepcomposeui/uimodels/AepUITemplateType;", "hashCode", "", "toString", "messaging_phoneRelease"}, k = 1, mv = {1, 5, 1}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
public final /* data */ class LargeImageTemplate implements AepUITemplate {
    public static final int $stable = 8;
    private final String actionUrl;
    private final AepText body;
    private final List<AepButton> buttons;
    private final AepIcon dismissBtn;
    private final String id;
    private final AepImage image;
    private final AepText title;

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ LargeImageTemplate copy$default(LargeImageTemplate largeImageTemplate, String str, AepText aepText, AepText aepText2, AepImage aepImage, String str2, List list, AepIcon aepIcon, int i, Object obj) {
        if ((i & 1) != 0) {
            str = largeImageTemplate.id;
        }
        if ((i & 2) != 0) {
            aepText = largeImageTemplate.title;
        }
        if ((i & 4) != 0) {
            aepText2 = largeImageTemplate.body;
        }
        if ((i & 8) != 0) {
            aepImage = largeImageTemplate.image;
        }
        if ((i & 16) != 0) {
            str2 = largeImageTemplate.actionUrl;
        }
        if ((i & 32) != 0) {
            list = largeImageTemplate.buttons;
        }
        if ((i & 64) != 0) {
            aepIcon = largeImageTemplate.dismissBtn;
        }
        List list2 = list;
        AepIcon aepIcon2 = aepIcon;
        String str3 = str2;
        AepText aepText3 = aepText2;
        return largeImageTemplate.copy(str, aepText, aepText3, aepImage, str3, list2, aepIcon2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final AepText getTitle() {
        return this.title;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final AepText getBody() {
        return this.body;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final AepImage getImage() {
        return this.image;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getActionUrl() {
        return this.actionUrl;
    }

    public final List<AepButton> component6() {
        return this.buttons;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final AepIcon getDismissBtn() {
        return this.dismissBtn;
    }

    public final LargeImageTemplate copy(String id, AepText title, AepText body, AepImage image, String actionUrl, List<AepButton> buttons, AepIcon dismissBtn) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(title, "title");
        return new LargeImageTemplate(id, title, body, image, actionUrl, buttons, dismissBtn);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof LargeImageTemplate)) {
            return false;
        }
        LargeImageTemplate largeImageTemplate = (LargeImageTemplate) other;
        return Intrinsics.areEqual(this.id, largeImageTemplate.id) && Intrinsics.areEqual(this.title, largeImageTemplate.title) && Intrinsics.areEqual(this.body, largeImageTemplate.body) && Intrinsics.areEqual(this.image, largeImageTemplate.image) && Intrinsics.areEqual(this.actionUrl, largeImageTemplate.actionUrl) && Intrinsics.areEqual(this.buttons, largeImageTemplate.buttons) && Intrinsics.areEqual(this.dismissBtn, largeImageTemplate.dismissBtn);
    }

    public int hashCode() {
        int iHashCode = ((this.id.hashCode() * 31) + this.title.hashCode()) * 31;
        AepText aepText = this.body;
        int iHashCode2 = (iHashCode + (aepText == null ? 0 : aepText.hashCode())) * 31;
        AepImage aepImage = this.image;
        int iHashCode3 = (iHashCode2 + (aepImage == null ? 0 : aepImage.hashCode())) * 31;
        String str = this.actionUrl;
        int iHashCode4 = (iHashCode3 + (str == null ? 0 : str.hashCode())) * 31;
        List<AepButton> list = this.buttons;
        int iHashCode5 = (iHashCode4 + (list == null ? 0 : list.hashCode())) * 31;
        AepIcon aepIcon = this.dismissBtn;
        return iHashCode5 + (aepIcon != null ? aepIcon.hashCode() : 0);
    }

    public String toString() {
        return "LargeImageTemplate(id=" + this.id + ", title=" + this.title + ", body=" + this.body + ", image=" + this.image + ", actionUrl=" + this.actionUrl + ", buttons=" + this.buttons + ", dismissBtn=" + this.dismissBtn + ')';
    }

    public LargeImageTemplate(String str, AepText aepText, AepText aepText2, AepImage aepImage, String str2, List<AepButton> list, AepIcon aepIcon) {
        Intrinsics.checkNotNullParameter(str, "id");
        Intrinsics.checkNotNullParameter(aepText, "title");
        this.id = str;
        this.title = aepText;
        this.body = aepText2;
        this.image = aepImage;
        this.actionUrl = str2;
        this.buttons = list;
        this.dismissBtn = aepIcon;
    }

    public /* synthetic */ LargeImageTemplate(String str, AepText aepText, AepText aepText2, AepImage aepImage, String str2, List list, AepIcon aepIcon, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, aepText, (i & 4) != 0 ? null : aepText2, (i & 8) != 0 ? null : aepImage, (i & 16) != 0 ? null : str2, (i & 32) != 0 ? null : list, (i & 64) != 0 ? null : aepIcon);
    }

    @Override // com.adobe.marketing.mobile.aepcomposeui.uimodels.AepUITemplate
    public String getId() {
        return this.id;
    }

    public final AepText getTitle() {
        return this.title;
    }

    public final AepText getBody() {
        return this.body;
    }

    public final AepImage getImage() {
        return this.image;
    }

    public final String getActionUrl() {
        return this.actionUrl;
    }

    public final List<AepButton> getButtons() {
        return this.buttons;
    }

    public final AepIcon getDismissBtn() {
        return this.dismissBtn;
    }

    @Override // com.adobe.marketing.mobile.aepcomposeui.uimodels.AepUITemplate
    public AepUITemplateType getType() {
        return AepUITemplateType.LARGE_IMAGE;
    }
}
