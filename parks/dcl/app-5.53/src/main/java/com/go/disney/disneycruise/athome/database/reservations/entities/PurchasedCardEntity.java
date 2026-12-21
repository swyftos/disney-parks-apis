package com.go.disney.disneycruise.athome.database.reservations.entities;

import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.go.disney.disneycruise.common.model.AssemblyButtonModel;
import com.go.disney.disneycruise.common.model.MediaModel;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PurchasedCardEntity.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001BY\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0006\u0012\u0014\u0010\n\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\f\u0018\u00010\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u000b\u0010\u0019\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001a\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001b\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u000b\u0010\u001c\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u000b\u0010\u001d\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u000b\u0010\u001e\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u0017\u0010\u001f\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\f\u0018\u00010\u000bHÆ\u0003Ji\u0010 \u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00062\u0016\b\u0002\u0010\n\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\f\u0018\u00010\u000bHÆ\u0001J\u0013\u0010!\u001a\u00020\"2\b\u0010#\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010$\u001a\u00020%HÖ\u0001J\t\u0010&\u001a\u00020\u0006HÖ\u0001R\u0018\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0018\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0010R\u0018\u0010\u0005\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0018\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0013R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0013R\u0018\u0010\t\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0013R\u001f\u0010\n\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\f\u0018\u00010\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018¨\u0006'"}, d2 = {"Lcom/go/disney/disneycruise/athome/database/reservations/entities/PurchasedCardEntity;", "", "headerImage", "Lcom/go/disney/disneycruise/common/model/MediaModel;", "sideImage", "linkText", "", "linkTextAccessibility", "title", "accessibilityTitle", "buttons", "", "Lcom/go/disney/disneycruise/common/model/AssemblyButtonModel;", "<init>", "(Lcom/go/disney/disneycruise/common/model/MediaModel;Lcom/go/disney/disneycruise/common/model/MediaModel;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;)V", "getHeaderImage", "()Lcom/go/disney/disneycruise/common/model/MediaModel;", "getSideImage", "getLinkText", "()Ljava/lang/String;", "getLinkTextAccessibility", "getTitle", "getAccessibilityTitle", "getButtons", "()Ljava/util/Map;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", "", "other", "hashCode", "", "toString", "dcl-athome_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
public final /* data */ class PurchasedCardEntity {
    public static final int $stable = 8;
    private final String accessibilityTitle;
    private final Map<String, AssemblyButtonModel> buttons;
    private final MediaModel headerImage;
    private final String linkText;
    private final String linkTextAccessibility;
    private final MediaModel sideImage;
    private final String title;

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ PurchasedCardEntity copy$default(PurchasedCardEntity purchasedCardEntity, MediaModel mediaModel, MediaModel mediaModel2, String str, String str2, String str3, String str4, Map map, int i, Object obj) {
        if ((i & 1) != 0) {
            mediaModel = purchasedCardEntity.headerImage;
        }
        if ((i & 2) != 0) {
            mediaModel2 = purchasedCardEntity.sideImage;
        }
        if ((i & 4) != 0) {
            str = purchasedCardEntity.linkText;
        }
        if ((i & 8) != 0) {
            str2 = purchasedCardEntity.linkTextAccessibility;
        }
        if ((i & 16) != 0) {
            str3 = purchasedCardEntity.title;
        }
        if ((i & 32) != 0) {
            str4 = purchasedCardEntity.accessibilityTitle;
        }
        if ((i & 64) != 0) {
            map = purchasedCardEntity.buttons;
        }
        String str5 = str4;
        Map map2 = map;
        String str6 = str3;
        String str7 = str;
        return purchasedCardEntity.copy(mediaModel, mediaModel2, str7, str2, str6, str5, map2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final MediaModel getHeaderImage() {
        return this.headerImage;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final MediaModel getSideImage() {
        return this.sideImage;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getLinkText() {
        return this.linkText;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getLinkTextAccessibility() {
        return this.linkTextAccessibility;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getAccessibilityTitle() {
        return this.accessibilityTitle;
    }

    public final Map<String, AssemblyButtonModel> component7() {
        return this.buttons;
    }

    public final PurchasedCardEntity copy(MediaModel headerImage, MediaModel sideImage, String linkText, String linkTextAccessibility, String title, String accessibilityTitle, Map<String, AssemblyButtonModel> buttons) {
        return new PurchasedCardEntity(headerImage, sideImage, linkText, linkTextAccessibility, title, accessibilityTitle, buttons);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PurchasedCardEntity)) {
            return false;
        }
        PurchasedCardEntity purchasedCardEntity = (PurchasedCardEntity) other;
        return Intrinsics.areEqual(this.headerImage, purchasedCardEntity.headerImage) && Intrinsics.areEqual(this.sideImage, purchasedCardEntity.sideImage) && Intrinsics.areEqual(this.linkText, purchasedCardEntity.linkText) && Intrinsics.areEqual(this.linkTextAccessibility, purchasedCardEntity.linkTextAccessibility) && Intrinsics.areEqual(this.title, purchasedCardEntity.title) && Intrinsics.areEqual(this.accessibilityTitle, purchasedCardEntity.accessibilityTitle) && Intrinsics.areEqual(this.buttons, purchasedCardEntity.buttons);
    }

    public int hashCode() {
        MediaModel mediaModel = this.headerImage;
        int iHashCode = (mediaModel == null ? 0 : mediaModel.hashCode()) * 31;
        MediaModel mediaModel2 = this.sideImage;
        int iHashCode2 = (iHashCode + (mediaModel2 == null ? 0 : mediaModel2.hashCode())) * 31;
        String str = this.linkText;
        int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.linkTextAccessibility;
        int iHashCode4 = (iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.title;
        int iHashCode5 = (iHashCode4 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.accessibilityTitle;
        int iHashCode6 = (iHashCode5 + (str4 == null ? 0 : str4.hashCode())) * 31;
        Map<String, AssemblyButtonModel> map = this.buttons;
        return iHashCode6 + (map != null ? map.hashCode() : 0);
    }

    public String toString() {
        return "PurchasedCardEntity(headerImage=" + this.headerImage + ", sideImage=" + this.sideImage + ", linkText=" + this.linkText + ", linkTextAccessibility=" + this.linkTextAccessibility + ", title=" + this.title + ", accessibilityTitle=" + this.accessibilityTitle + ", buttons=" + this.buttons + ")";
    }

    public PurchasedCardEntity(MediaModel mediaModel, MediaModel mediaModel2, String str, String str2, String str3, String str4, Map<String, AssemblyButtonModel> map) {
        this.headerImage = mediaModel;
        this.sideImage = mediaModel2;
        this.linkText = str;
        this.linkTextAccessibility = str2;
        this.title = str3;
        this.accessibilityTitle = str4;
        this.buttons = map;
    }

    public final MediaModel getHeaderImage() {
        return this.headerImage;
    }

    public final MediaModel getSideImage() {
        return this.sideImage;
    }

    public final String getLinkText() {
        return this.linkText;
    }

    public final String getLinkTextAccessibility() {
        return this.linkTextAccessibility;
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
}
