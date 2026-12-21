package com.go.disney.disneycruise.athome.model.reservation;

import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.go.disney.disneycruise.common.model.AssemblyButtonModel;
import com.go.disney.disneycruise.common.model.MediaModel;
import java.io.Serializable;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: NotPurchasedCard.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b!\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0087\b\u0018\u00002\u00020\u0001B\u0081\u0001\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0003\u0012\u0014\u0010\f\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u000e\u0018\u00010\r\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010¢\u0006\u0004\b\u0012\u0010\u0013J\u000b\u0010$\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010%\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010&\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u000b\u0010'\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010(\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010)\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010*\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010+\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0017\u0010,\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u000e\u0018\u00010\rHÆ\u0003J\u0010\u0010-\u001a\u0004\u0018\u00010\u0010HÆ\u0003¢\u0006\u0002\u0010!J\u0010\u0010.\u001a\u0004\u0018\u00010\u0010HÆ\u0003¢\u0006\u0002\u0010!J\u009e\u0001\u0010/\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00032\u0016\b\u0002\u0010\f\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u000e\u0018\u00010\r2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00102\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0010HÆ\u0001¢\u0006\u0002\u00100J\u0013\u00101\u001a\u0002022\b\u00103\u001a\u0004\u0018\u000104HÖ\u0003J\t\u00105\u001a\u00020\u0010HÖ\u0001J\t\u00106\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0015R\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0015R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0015R\u0013\u0010\t\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0015R\u0013\u0010\n\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0015R\u0013\u0010\u000b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u0015R\u001f\u0010\f\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u000e\u0018\u00010\r¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001fR\u0015\u0010\u000f\u001a\u0004\u0018\u00010\u0010¢\u0006\n\n\u0002\u0010\"\u001a\u0004\b \u0010!R\u0015\u0010\u0011\u001a\u0004\u0018\u00010\u0010¢\u0006\n\n\u0002\u0010\"\u001a\u0004\b#\u0010!¨\u00067"}, d2 = {"Lcom/go/disney/disneycruise/athome/model/reservation/NotPurchasedCard;", "Ljava/io/Serializable;", "bannerLabel", "", "accessibilityBannerLabel", "headerImage", "Lcom/go/disney/disneycruise/common/model/MediaModel;", "state", "subtitle", "accessibilitySubtitle", "title", "accessibilityTitle", "buttons", "", "Lcom/go/disney/disneycruise/common/model/AssemblyButtonModel;", "daysUntilGuestCanPurchase", "", "daysLeftForGuestToPurchase", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lcom/go/disney/disneycruise/common/model/MediaModel;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;Ljava/lang/Integer;Ljava/lang/Integer;)V", "getBannerLabel", "()Ljava/lang/String;", "getAccessibilityBannerLabel", "getHeaderImage", "()Lcom/go/disney/disneycruise/common/model/MediaModel;", "getState", "getSubtitle", "getAccessibilitySubtitle", "getTitle", "getAccessibilityTitle", "getButtons", "()Ljava/util/Map;", "getDaysUntilGuestCanPurchase", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getDaysLeftForGuestToPurchase", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "copy", "(Ljava/lang/String;Ljava/lang/String;Lcom/go/disney/disneycruise/common/model/MediaModel;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;Ljava/lang/Integer;Ljava/lang/Integer;)Lcom/go/disney/disneycruise/athome/model/reservation/NotPurchasedCard;", "equals", "", "other", "", "hashCode", "toString", "dcl-athome_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
public final /* data */ class NotPurchasedCard implements Serializable {
    public static final int $stable = 8;
    private final String accessibilityBannerLabel;
    private final String accessibilitySubtitle;
    private final String accessibilityTitle;
    private final String bannerLabel;
    private final Map<String, AssemblyButtonModel> buttons;
    private final Integer daysLeftForGuestToPurchase;
    private final Integer daysUntilGuestCanPurchase;
    private final MediaModel headerImage;
    private final String state;
    private final String subtitle;
    private final String title;

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ NotPurchasedCard copy$default(NotPurchasedCard notPurchasedCard, String str, String str2, MediaModel mediaModel, String str3, String str4, String str5, String str6, String str7, Map map, Integer num, Integer num2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = notPurchasedCard.bannerLabel;
        }
        if ((i & 2) != 0) {
            str2 = notPurchasedCard.accessibilityBannerLabel;
        }
        if ((i & 4) != 0) {
            mediaModel = notPurchasedCard.headerImage;
        }
        if ((i & 8) != 0) {
            str3 = notPurchasedCard.state;
        }
        if ((i & 16) != 0) {
            str4 = notPurchasedCard.subtitle;
        }
        if ((i & 32) != 0) {
            str5 = notPurchasedCard.accessibilitySubtitle;
        }
        if ((i & 64) != 0) {
            str6 = notPurchasedCard.title;
        }
        if ((i & 128) != 0) {
            str7 = notPurchasedCard.accessibilityTitle;
        }
        if ((i & 256) != 0) {
            map = notPurchasedCard.buttons;
        }
        if ((i & 512) != 0) {
            num = notPurchasedCard.daysUntilGuestCanPurchase;
        }
        if ((i & 1024) != 0) {
            num2 = notPurchasedCard.daysLeftForGuestToPurchase;
        }
        Integer num3 = num;
        Integer num4 = num2;
        String str8 = str7;
        Map map2 = map;
        String str9 = str5;
        String str10 = str6;
        String str11 = str4;
        MediaModel mediaModel2 = mediaModel;
        return notPurchasedCard.copy(str, str2, mediaModel2, str3, str11, str9, str10, str8, map2, num3, num4);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getBannerLabel() {
        return this.bannerLabel;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final Integer getDaysUntilGuestCanPurchase() {
        return this.daysUntilGuestCanPurchase;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final Integer getDaysLeftForGuestToPurchase() {
        return this.daysLeftForGuestToPurchase;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getAccessibilityBannerLabel() {
        return this.accessibilityBannerLabel;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final MediaModel getHeaderImage() {
        return this.headerImage;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getState() {
        return this.state;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getSubtitle() {
        return this.subtitle;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getAccessibilitySubtitle() {
        return this.accessibilitySubtitle;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getAccessibilityTitle() {
        return this.accessibilityTitle;
    }

    public final Map<String, AssemblyButtonModel> component9() {
        return this.buttons;
    }

    public final NotPurchasedCard copy(String bannerLabel, String accessibilityBannerLabel, MediaModel headerImage, String state, String subtitle, String accessibilitySubtitle, String title, String accessibilityTitle, Map<String, AssemblyButtonModel> buttons, Integer daysUntilGuestCanPurchase, Integer daysLeftForGuestToPurchase) {
        return new NotPurchasedCard(bannerLabel, accessibilityBannerLabel, headerImage, state, subtitle, accessibilitySubtitle, title, accessibilityTitle, buttons, daysUntilGuestCanPurchase, daysLeftForGuestToPurchase);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof NotPurchasedCard)) {
            return false;
        }
        NotPurchasedCard notPurchasedCard = (NotPurchasedCard) other;
        return Intrinsics.areEqual(this.bannerLabel, notPurchasedCard.bannerLabel) && Intrinsics.areEqual(this.accessibilityBannerLabel, notPurchasedCard.accessibilityBannerLabel) && Intrinsics.areEqual(this.headerImage, notPurchasedCard.headerImage) && Intrinsics.areEqual(this.state, notPurchasedCard.state) && Intrinsics.areEqual(this.subtitle, notPurchasedCard.subtitle) && Intrinsics.areEqual(this.accessibilitySubtitle, notPurchasedCard.accessibilitySubtitle) && Intrinsics.areEqual(this.title, notPurchasedCard.title) && Intrinsics.areEqual(this.accessibilityTitle, notPurchasedCard.accessibilityTitle) && Intrinsics.areEqual(this.buttons, notPurchasedCard.buttons) && Intrinsics.areEqual(this.daysUntilGuestCanPurchase, notPurchasedCard.daysUntilGuestCanPurchase) && Intrinsics.areEqual(this.daysLeftForGuestToPurchase, notPurchasedCard.daysLeftForGuestToPurchase);
    }

    public int hashCode() {
        String str = this.bannerLabel;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.accessibilityBannerLabel;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        MediaModel mediaModel = this.headerImage;
        int iHashCode3 = (iHashCode2 + (mediaModel == null ? 0 : mediaModel.hashCode())) * 31;
        String str3 = this.state;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.subtitle;
        int iHashCode5 = (iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.accessibilitySubtitle;
        int iHashCode6 = (iHashCode5 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.title;
        int iHashCode7 = (iHashCode6 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.accessibilityTitle;
        int iHashCode8 = (iHashCode7 + (str7 == null ? 0 : str7.hashCode())) * 31;
        Map<String, AssemblyButtonModel> map = this.buttons;
        int iHashCode9 = (iHashCode8 + (map == null ? 0 : map.hashCode())) * 31;
        Integer num = this.daysUntilGuestCanPurchase;
        int iHashCode10 = (iHashCode9 + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.daysLeftForGuestToPurchase;
        return iHashCode10 + (num2 != null ? num2.hashCode() : 0);
    }

    public String toString() {
        return "NotPurchasedCard(bannerLabel=" + this.bannerLabel + ", accessibilityBannerLabel=" + this.accessibilityBannerLabel + ", headerImage=" + this.headerImage + ", state=" + this.state + ", subtitle=" + this.subtitle + ", accessibilitySubtitle=" + this.accessibilitySubtitle + ", title=" + this.title + ", accessibilityTitle=" + this.accessibilityTitle + ", buttons=" + this.buttons + ", daysUntilGuestCanPurchase=" + this.daysUntilGuestCanPurchase + ", daysLeftForGuestToPurchase=" + this.daysLeftForGuestToPurchase + ")";
    }

    public NotPurchasedCard(String str, String str2, MediaModel mediaModel, String str3, String str4, String str5, String str6, String str7, Map<String, AssemblyButtonModel> map, Integer num, Integer num2) {
        this.bannerLabel = str;
        this.accessibilityBannerLabel = str2;
        this.headerImage = mediaModel;
        this.state = str3;
        this.subtitle = str4;
        this.accessibilitySubtitle = str5;
        this.title = str6;
        this.accessibilityTitle = str7;
        this.buttons = map;
        this.daysUntilGuestCanPurchase = num;
        this.daysLeftForGuestToPurchase = num2;
    }

    public final String getBannerLabel() {
        return this.bannerLabel;
    }

    public final String getAccessibilityBannerLabel() {
        return this.accessibilityBannerLabel;
    }

    public final MediaModel getHeaderImage() {
        return this.headerImage;
    }

    public final String getState() {
        return this.state;
    }

    public final String getSubtitle() {
        return this.subtitle;
    }

    public final String getAccessibilitySubtitle() {
        return this.accessibilitySubtitle;
    }

    public final String getTitle() {
        return this.title;
    }

    public final String getAccessibilityTitle() {
        return this.accessibilityTitle;
    }

    public final Map<String, AssemblyButtonModel> getButtons() {
        return this.buttons;
    }

    public final Integer getDaysUntilGuestCanPurchase() {
        return this.daysUntilGuestCanPurchase;
    }

    public final Integer getDaysLeftForGuestToPurchase() {
        return this.daysLeftForGuestToPurchase;
    }
}
