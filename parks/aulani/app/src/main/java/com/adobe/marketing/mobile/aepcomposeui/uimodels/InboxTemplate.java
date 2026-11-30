package com.adobe.marketing.mobile.aepcomposeui.uimodels;

import androidx.compose.ui.Alignment;
import com.adobe.marketing.mobile.aepcomposeui.AepUIConstants;
import com.adobe.marketing.mobile.messaging.MessagingConstants;
import com.disney.id.android.tracker.CircularEventTrackingQueue;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: InboxTemplate.kt */
/* JADX INFO: loaded from: aulani-dex\classes4.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\"\b\u0087\b\u0018\u00002\u00020\u0001Bk\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\f\u0012\b\b\u0002\u0010\r\u001a\u00020\u000e\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0010\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\f\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0013¢\u0006\u0002\u0010\u0014J\t\u0010&\u001a\u00020\u0003HÆ\u0003J\u000b\u0010'\u001a\u0004\u0018\u00010\u0013HÆ\u0003J\t\u0010(\u001a\u00020\u0005HÆ\u0003J\t\u0010)\u001a\u00020\u0007HÆ\u0003J\t\u0010*\u001a\u00020\tHÆ\u0003J\u000b\u0010+\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010,\u001a\u0004\u0018\u00010\fHÆ\u0003J\t\u0010-\u001a\u00020\u000eHÆ\u0003J\u000b\u0010.\u001a\u0004\u0018\u00010\u0010HÆ\u0003J\u000b\u0010/\u001a\u0004\u0018\u00010\fHÆ\u0003Jw\u00100\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\f2\b\b\u0002\u0010\r\u001a\u00020\u000e2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00102\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\f2\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0013HÆ\u0001J\u0013\u00101\u001a\u00020\u000e2\b\u00102\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u00103\u001a\u00020\tHÖ\u0001J\t\u00104\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0013\u0010\u000b\u001a\u0004\u0018\u00010\f¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0013\u0010\n\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001aR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001dR\u0011\u0010\r\u001a\u00020\u000e¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u001eR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010 R\u0013\u0010\u000f\u001a\u0004\u0018\u00010\u0010¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\"R\u0013\u0010\u0011\u001a\u0004\u0018\u00010\f¢\u0006\b\n\u0000\u001a\u0004\b#\u0010\u0018R\u0013\u0010\u0012\u001a\u0004\u0018\u00010\u0013¢\u0006\b\n\u0000\u001a\u0004\b$\u0010%¨\u00065"}, d2 = {"Lcom/adobe/marketing/mobile/aepcomposeui/uimodels/InboxTemplate;", "", "id", "", MessagingConstants.Inbox.UIKeys.HEADING, "Lcom/adobe/marketing/mobile/aepcomposeui/uimodels/AepText;", MessagingConstants.Inbox.UIKeys.LAYOUT, "Lcom/adobe/marketing/mobile/aepcomposeui/uimodels/AepInboxLayout;", MessagingConstants.Inbox.UIKeys.CAPACITY, "", "emptyMessage", "emptyImage", "Lcom/adobe/marketing/mobile/aepcomposeui/uimodels/AepImage;", MessagingConstants.Inbox.UIKeys.IS_UNREAD_ENABLED, "", "unreadBgColor", "Lcom/adobe/marketing/mobile/aepcomposeui/uimodels/AepColor;", "unreadIcon", "unreadIconAlignment", "Landroidx/compose/ui/Alignment;", "(Ljava/lang/String;Lcom/adobe/marketing/mobile/aepcomposeui/uimodels/AepText;Lcom/adobe/marketing/mobile/aepcomposeui/uimodels/AepInboxLayout;ILcom/adobe/marketing/mobile/aepcomposeui/uimodels/AepText;Lcom/adobe/marketing/mobile/aepcomposeui/uimodels/AepImage;ZLcom/adobe/marketing/mobile/aepcomposeui/uimodels/AepColor;Lcom/adobe/marketing/mobile/aepcomposeui/uimodels/AepImage;Landroidx/compose/ui/Alignment;)V", "getCapacity", "()I", "getEmptyImage", "()Lcom/adobe/marketing/mobile/aepcomposeui/uimodels/AepImage;", "getEmptyMessage", "()Lcom/adobe/marketing/mobile/aepcomposeui/uimodels/AepText;", "getHeading", "getId", "()Ljava/lang/String;", "()Z", "getLayout", "()Lcom/adobe/marketing/mobile/aepcomposeui/uimodels/AepInboxLayout;", "getUnreadBgColor", "()Lcom/adobe/marketing/mobile/aepcomposeui/uimodels/AepColor;", "getUnreadIcon", "getUnreadIconAlignment", "()Landroidx/compose/ui/Alignment;", "component1", "component10", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "equals", "other", "hashCode", "toString", "messaging_phoneRelease"}, k = 1, mv = {1, 5, 1}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
public final /* data */ class InboxTemplate {
    public static final int $stable = 0;
    private final int capacity;
    private final AepImage emptyImage;
    private final AepText emptyMessage;
    private final AepText heading;
    private final String id;
    private final boolean isUnreadEnabled;
    private final AepInboxLayout layout;
    private final AepColor unreadBgColor;
    private final AepImage unreadIcon;
    private final Alignment unreadIconAlignment;

    public static /* synthetic */ InboxTemplate copy$default(InboxTemplate inboxTemplate, String str, AepText aepText, AepInboxLayout aepInboxLayout, int i, AepText aepText2, AepImage aepImage, boolean z, AepColor aepColor, AepImage aepImage2, Alignment alignment, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = inboxTemplate.id;
        }
        if ((i2 & 2) != 0) {
            aepText = inboxTemplate.heading;
        }
        if ((i2 & 4) != 0) {
            aepInboxLayout = inboxTemplate.layout;
        }
        if ((i2 & 8) != 0) {
            i = inboxTemplate.capacity;
        }
        if ((i2 & 16) != 0) {
            aepText2 = inboxTemplate.emptyMessage;
        }
        if ((i2 & 32) != 0) {
            aepImage = inboxTemplate.emptyImage;
        }
        if ((i2 & 64) != 0) {
            z = inboxTemplate.isUnreadEnabled;
        }
        if ((i2 & 128) != 0) {
            aepColor = inboxTemplate.unreadBgColor;
        }
        if ((i2 & CircularEventTrackingQueue.MAXIMUM_NUMBER_OF_REQUESTS) != 0) {
            aepImage2 = inboxTemplate.unreadIcon;
        }
        if ((i2 & 512) != 0) {
            alignment = inboxTemplate.unreadIconAlignment;
        }
        AepImage aepImage3 = aepImage2;
        Alignment alignment2 = alignment;
        boolean z2 = z;
        AepColor aepColor2 = aepColor;
        AepText aepText3 = aepText2;
        AepImage aepImage4 = aepImage;
        return inboxTemplate.copy(str, aepText, aepInboxLayout, i, aepText3, aepImage4, z2, aepColor2, aepImage3, alignment2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final Alignment getUnreadIconAlignment() {
        return this.unreadIconAlignment;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final AepText getHeading() {
        return this.heading;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final AepInboxLayout getLayout() {
        return this.layout;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final int getCapacity() {
        return this.capacity;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final AepText getEmptyMessage() {
        return this.emptyMessage;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final AepImage getEmptyImage() {
        return this.emptyImage;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final boolean getIsUnreadEnabled() {
        return this.isUnreadEnabled;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final AepColor getUnreadBgColor() {
        return this.unreadBgColor;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final AepImage getUnreadIcon() {
        return this.unreadIcon;
    }

    public final InboxTemplate copy(String id, AepText heading, AepInboxLayout layout, int capacity, AepText emptyMessage, AepImage emptyImage, boolean isUnreadEnabled, AepColor unreadBgColor, AepImage unreadIcon, Alignment unreadIconAlignment) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(heading, MessagingConstants.Inbox.UIKeys.HEADING);
        Intrinsics.checkNotNullParameter(layout, MessagingConstants.Inbox.UIKeys.LAYOUT);
        return new InboxTemplate(id, heading, layout, capacity, emptyMessage, emptyImage, isUnreadEnabled, unreadBgColor, unreadIcon, unreadIconAlignment);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof InboxTemplate)) {
            return false;
        }
        InboxTemplate inboxTemplate = (InboxTemplate) other;
        return Intrinsics.areEqual(this.id, inboxTemplate.id) && Intrinsics.areEqual(this.heading, inboxTemplate.heading) && this.layout == inboxTemplate.layout && this.capacity == inboxTemplate.capacity && Intrinsics.areEqual(this.emptyMessage, inboxTemplate.emptyMessage) && Intrinsics.areEqual(this.emptyImage, inboxTemplate.emptyImage) && this.isUnreadEnabled == inboxTemplate.isUnreadEnabled && Intrinsics.areEqual(this.unreadBgColor, inboxTemplate.unreadBgColor) && Intrinsics.areEqual(this.unreadIcon, inboxTemplate.unreadIcon) && Intrinsics.areEqual(this.unreadIconAlignment, inboxTemplate.unreadIconAlignment);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v13, types: [int] */
    /* JADX WARN: Type inference failed for: r1v13, types: [int] */
    /* JADX WARN: Type inference failed for: r1v22 */
    /* JADX WARN: Type inference failed for: r1v25 */
    public int hashCode() {
        int iHashCode = ((((((this.id.hashCode() * 31) + this.heading.hashCode()) * 31) + this.layout.hashCode()) * 31) + Integer.hashCode(this.capacity)) * 31;
        AepText aepText = this.emptyMessage;
        int iHashCode2 = (iHashCode + (aepText == null ? 0 : aepText.hashCode())) * 31;
        AepImage aepImage = this.emptyImage;
        int iHashCode3 = (iHashCode2 + (aepImage == null ? 0 : aepImage.hashCode())) * 31;
        boolean z = this.isUnreadEnabled;
        ?? r1 = z;
        if (z) {
            r1 = 1;
        }
        int i = (iHashCode3 + r1) * 31;
        AepColor aepColor = this.unreadBgColor;
        int iHashCode4 = (i + (aepColor == null ? 0 : aepColor.hashCode())) * 31;
        AepImage aepImage2 = this.unreadIcon;
        int iHashCode5 = (iHashCode4 + (aepImage2 == null ? 0 : aepImage2.hashCode())) * 31;
        Alignment alignment = this.unreadIconAlignment;
        return iHashCode5 + (alignment != null ? alignment.hashCode() : 0);
    }

    public String toString() {
        return "InboxTemplate(id=" + this.id + ", heading=" + this.heading + ", layout=" + this.layout + ", capacity=" + this.capacity + ", emptyMessage=" + this.emptyMessage + ", emptyImage=" + this.emptyImage + ", isUnreadEnabled=" + this.isUnreadEnabled + ", unreadBgColor=" + this.unreadBgColor + ", unreadIcon=" + this.unreadIcon + ", unreadIconAlignment=" + this.unreadIconAlignment + ')';
    }

    public InboxTemplate(String str, AepText aepText, AepInboxLayout aepInboxLayout, int i, AepText aepText2, AepImage aepImage, boolean z, AepColor aepColor, AepImage aepImage2, Alignment alignment) {
        Intrinsics.checkNotNullParameter(str, "id");
        Intrinsics.checkNotNullParameter(aepText, MessagingConstants.Inbox.UIKeys.HEADING);
        Intrinsics.checkNotNullParameter(aepInboxLayout, MessagingConstants.Inbox.UIKeys.LAYOUT);
        this.id = str;
        this.heading = aepText;
        this.layout = aepInboxLayout;
        this.capacity = i;
        this.emptyMessage = aepText2;
        this.emptyImage = aepImage;
        this.isUnreadEnabled = z;
        this.unreadBgColor = aepColor;
        this.unreadIcon = aepImage2;
        this.unreadIconAlignment = alignment;
    }

    public /* synthetic */ InboxTemplate(String str, AepText aepText, AepInboxLayout aepInboxLayout, int i, AepText aepText2, AepImage aepImage, boolean z, AepColor aepColor, AepImage aepImage2, Alignment alignment, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, aepText, aepInboxLayout, i, (i2 & 16) != 0 ? null : aepText2, (i2 & 32) != 0 ? null : aepImage, (i2 & 64) != 0 ? false : z, (i2 & 128) != 0 ? null : aepColor, (i2 & CircularEventTrackingQueue.MAXIMUM_NUMBER_OF_REQUESTS) != 0 ? null : aepImage2, (i2 & 512) != 0 ? null : alignment);
    }

    public final String getId() {
        return this.id;
    }

    public final AepText getHeading() {
        return this.heading;
    }

    public final AepInboxLayout getLayout() {
        return this.layout;
    }

    public final int getCapacity() {
        return this.capacity;
    }

    public final AepText getEmptyMessage() {
        return this.emptyMessage;
    }

    public final AepImage getEmptyImage() {
        return this.emptyImage;
    }

    public final boolean isUnreadEnabled() {
        return this.isUnreadEnabled;
    }

    public final AepColor getUnreadBgColor() {
        return this.unreadBgColor;
    }

    public final AepImage getUnreadIcon() {
        return this.unreadIcon;
    }

    public final Alignment getUnreadIconAlignment() {
        return this.unreadIconAlignment;
    }
}
