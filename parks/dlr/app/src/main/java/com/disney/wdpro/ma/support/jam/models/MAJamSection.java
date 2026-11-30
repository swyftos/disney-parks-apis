package com.disney.wdpro.ma.support.jam.models;

import com.disney.wdpro.commons.adapter.g;
import com.disney.wdpro.ma.support.assets.MAAssetType;
import com.disney.wdpro.ma.support.core.common.TextWithAccessibility;
import com.disney.wdpro.ma.support.hyperion.button.MAHyperionButton;
import com.disney.wdpro.ma.support.jam.MAJamAdapterViewTypeConstants;
import com.disney.wdpro.ma.support.jam.MAJamConflictType;
import com.disney.wdpro.ma.support.jam.config.MAJamRemoveGuestsButtonLayoutState;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes17.dex */
@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0013\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0012\b\u0086\b\u0018\u0000*\u0006\b\u0000\u0010\u0001 \u00012\u00020\u0002B]\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00000\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\t\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\u0007\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\u0006\u0010\u000e\u001a\u00020\r\u0012\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u0005\u0012\b\b\u0002\u0010\u0012\u001a\u00020\u0011¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0016\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u0018\u001a\u00020\u0003HÆ\u0003¢\u0006\u0004\b\u0018\u0010\u0019J\u0016\u0010\u001a\u001a\b\u0012\u0004\u0012\u00028\u00000\u0005HÆ\u0003¢\u0006\u0004\b\u001a\u0010\u001bJ\u0010\u0010\u001c\u001a\u00020\u0007HÆ\u0003¢\u0006\u0004\b\u001c\u0010\u001dJ\u0010\u0010\u001e\u001a\u00020\u0007HÆ\u0003¢\u0006\u0004\b\u001e\u0010\u001dJ\u0010\u0010\u001f\u001a\u00020\u0007HÆ\u0003¢\u0006\u0004\b\u001f\u0010\u001dJ\u0010\u0010 \u001a\u00020\u000bHÆ\u0003¢\u0006\u0004\b \u0010!J\u0010\u0010\"\u001a\u00020\rHÆ\u0003¢\u0006\u0004\b\"\u0010#J\u0016\u0010$\u001a\b\u0012\u0004\u0012\u00020\u000f0\u0005HÆ\u0003¢\u0006\u0004\b$\u0010\u001bJ\u0010\u0010%\u001a\u00020\u0011HÆ\u0003¢\u0006\u0004\b%\u0010&J|\u0010'\u001a\b\u0012\u0004\u0012\u00028\u00000\u00002\b\b\u0002\u0010\u0004\u001a\u00020\u00032\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00000\u00052\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\t\u001a\u00020\u00072\b\b\u0002\u0010\n\u001a\u00020\u00072\b\b\u0002\u0010\f\u001a\u00020\u000b2\b\b\u0002\u0010\u000e\u001a\u00020\r2\u000e\b\u0002\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u00052\b\b\u0002\u0010\u0012\u001a\u00020\u0011HÆ\u0001¢\u0006\u0004\b'\u0010(J\u0010\u0010*\u001a\u00020)HÖ\u0001¢\u0006\u0004\b*\u0010+J\u0010\u0010,\u001a\u00020\u0015HÖ\u0001¢\u0006\u0004\b,\u0010\u0017J\u001a\u00100\u001a\u00020/2\b\u0010.\u001a\u0004\u0018\u00010-HÖ\u0003¢\u0006\u0004\b0\u00101R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u0004\u00102\u001a\u0004\b3\u0010\u0019R\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00000\u00058\u0006¢\u0006\f\n\u0004\b\u0006\u00104\u001a\u0004\b5\u0010\u001bR\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\b\u00106\u001a\u0004\b7\u0010\u001dR\u0017\u0010\t\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\t\u00106\u001a\u0004\b8\u0010\u001dR\u0017\u0010\n\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\n\u00106\u001a\u0004\b9\u0010\u001dR\u0017\u0010\f\u001a\u00020\u000b8\u0006¢\u0006\f\n\u0004\b\f\u0010:\u001a\u0004\b;\u0010!R\u0017\u0010\u000e\u001a\u00020\r8\u0006¢\u0006\f\n\u0004\b\u000e\u0010<\u001a\u0004\b=\u0010#R\u001d\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u00058\u0006¢\u0006\f\n\u0004\b\u0010\u00104\u001a\u0004\b>\u0010\u001bR\u0017\u0010\u0012\u001a\u00020\u00118\u0006¢\u0006\f\n\u0004\b\u0012\u0010?\u001a\u0004\b@\u0010&¨\u0006A"}, d2 = {"Lcom/disney/wdpro/ma/support/jam/models/MAJamSection;", "GuestModelType", "Lcom/disney/wdpro/commons/adapter/g;", "Lcom/disney/wdpro/ma/support/jam/MAJamConflictType;", "conflictType", "", "partyMembers", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "title", "description", "ctaText", "Lcom/disney/wdpro/ma/support/hyperion/button/MAHyperionButton$Style;", "removeCtaStyle", "Lcom/disney/wdpro/ma/support/assets/MAAssetType;", "checkMarkAssetType", "Lcom/disney/wdpro/ma/support/jam/models/MAJamConflictResolution;", "resolutions", "Lcom/disney/wdpro/ma/support/jam/config/MAJamRemoveGuestsButtonLayoutState;", "removeGuestsButtonLayoutPosition", "<init>", "(Lcom/disney/wdpro/ma/support/jam/MAJamConflictType;Ljava/util/List;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/support/hyperion/button/MAHyperionButton$Style;Lcom/disney/wdpro/ma/support/assets/MAAssetType;Ljava/util/List;Lcom/disney/wdpro/ma/support/jam/config/MAJamRemoveGuestsButtonLayoutState;)V", "", "getViewType", "()I", "component1", "()Lcom/disney/wdpro/ma/support/jam/MAJamConflictType;", "component2", "()Ljava/util/List;", "component3", "()Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "component4", "component5", "component6", "()Lcom/disney/wdpro/ma/support/hyperion/button/MAHyperionButton$Style;", "component7", "()Lcom/disney/wdpro/ma/support/assets/MAAssetType;", "component8", "component9", "()Lcom/disney/wdpro/ma/support/jam/config/MAJamRemoveGuestsButtonLayoutState;", "copy", "(Lcom/disney/wdpro/ma/support/jam/MAJamConflictType;Ljava/util/List;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/support/hyperion/button/MAHyperionButton$Style;Lcom/disney/wdpro/ma/support/assets/MAAssetType;Ljava/util/List;Lcom/disney/wdpro/ma/support/jam/config/MAJamRemoveGuestsButtonLayoutState;)Lcom/disney/wdpro/ma/support/jam/models/MAJamSection;", "", "toString", "()Ljava/lang/String;", "hashCode", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lcom/disney/wdpro/ma/support/jam/MAJamConflictType;", "getConflictType", "Ljava/util/List;", "getPartyMembers", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "getTitle", "getDescription", "getCtaText", "Lcom/disney/wdpro/ma/support/hyperion/button/MAHyperionButton$Style;", "getRemoveCtaStyle", "Lcom/disney/wdpro/ma/support/assets/MAAssetType;", "getCheckMarkAssetType", "getResolutions", "Lcom/disney/wdpro/ma/support/jam/config/MAJamRemoveGuestsButtonLayoutState;", "getRemoveGuestsButtonLayoutPosition", "ma-jam_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class MAJamSection<GuestModelType> implements g {

    @NotNull
    private final MAAssetType checkMarkAssetType;

    @NotNull
    private final MAJamConflictType conflictType;

    @NotNull
    private final TextWithAccessibility ctaText;

    @NotNull
    private final TextWithAccessibility description;

    @NotNull
    private final List<GuestModelType> partyMembers;

    @NotNull
    private final MAHyperionButton.Style removeCtaStyle;

    @NotNull
    private final MAJamRemoveGuestsButtonLayoutState removeGuestsButtonLayoutPosition;

    @NotNull
    private final List<MAJamConflictResolution> resolutions;

    @NotNull
    private final TextWithAccessibility title;

    /* JADX WARN: Multi-variable type inference failed */
    public MAJamSection(@NotNull MAJamConflictType mAJamConflictType, @NotNull List<? extends GuestModelType> list, @NotNull TextWithAccessibility textWithAccessibility, @NotNull TextWithAccessibility textWithAccessibility2, @NotNull TextWithAccessibility textWithAccessibility3, @NotNull MAHyperionButton.Style style, @NotNull MAAssetType mAAssetType, @NotNull List<MAJamConflictResolution> list2, @NotNull MAJamRemoveGuestsButtonLayoutState mAJamRemoveGuestsButtonLayoutState) {
        Intrinsics.checkNotNullParameter(mAJamConflictType, "conflictType");
        Intrinsics.checkNotNullParameter(list, "partyMembers");
        Intrinsics.checkNotNullParameter(textWithAccessibility, "title");
        Intrinsics.checkNotNullParameter(textWithAccessibility2, "description");
        Intrinsics.checkNotNullParameter(textWithAccessibility3, "ctaText");
        Intrinsics.checkNotNullParameter(style, "removeCtaStyle");
        Intrinsics.checkNotNullParameter(mAAssetType, "checkMarkAssetType");
        Intrinsics.checkNotNullParameter(list2, "resolutions");
        Intrinsics.checkNotNullParameter(mAJamRemoveGuestsButtonLayoutState, "removeGuestsButtonLayoutPosition");
        this.conflictType = mAJamConflictType;
        this.partyMembers = list;
        this.title = textWithAccessibility;
        this.description = textWithAccessibility2;
        this.ctaText = textWithAccessibility3;
        this.removeCtaStyle = style;
        this.checkMarkAssetType = mAAssetType;
        this.resolutions = list2;
        this.removeGuestsButtonLayoutPosition = mAJamRemoveGuestsButtonLayoutState;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ MAJamSection copy$default(MAJamSection mAJamSection, MAJamConflictType mAJamConflictType, List list, TextWithAccessibility textWithAccessibility, TextWithAccessibility textWithAccessibility2, TextWithAccessibility textWithAccessibility3, MAHyperionButton.Style style, MAAssetType mAAssetType, List list2, MAJamRemoveGuestsButtonLayoutState mAJamRemoveGuestsButtonLayoutState, int i, Object obj) {
        if ((i & 1) != 0) {
            mAJamConflictType = mAJamSection.conflictType;
        }
        if ((i & 2) != 0) {
            list = mAJamSection.partyMembers;
        }
        if ((i & 4) != 0) {
            textWithAccessibility = mAJamSection.title;
        }
        if ((i & 8) != 0) {
            textWithAccessibility2 = mAJamSection.description;
        }
        if ((i & 16) != 0) {
            textWithAccessibility3 = mAJamSection.ctaText;
        }
        if ((i & 32) != 0) {
            style = mAJamSection.removeCtaStyle;
        }
        if ((i & 64) != 0) {
            mAAssetType = mAJamSection.checkMarkAssetType;
        }
        if ((i & 128) != 0) {
            list2 = mAJamSection.resolutions;
        }
        if ((i & 256) != 0) {
            mAJamRemoveGuestsButtonLayoutState = mAJamSection.removeGuestsButtonLayoutPosition;
        }
        List list3 = list2;
        MAJamRemoveGuestsButtonLayoutState mAJamRemoveGuestsButtonLayoutState2 = mAJamRemoveGuestsButtonLayoutState;
        MAHyperionButton.Style style2 = style;
        MAAssetType mAAssetType2 = mAAssetType;
        TextWithAccessibility textWithAccessibility4 = textWithAccessibility3;
        TextWithAccessibility textWithAccessibility5 = textWithAccessibility;
        return mAJamSection.copy(mAJamConflictType, list, textWithAccessibility5, textWithAccessibility2, textWithAccessibility4, style2, mAAssetType2, list3, mAJamRemoveGuestsButtonLayoutState2);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final MAJamConflictType getConflictType() {
        return this.conflictType;
    }

    @NotNull
    public final List<GuestModelType> component2() {
        return this.partyMembers;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final TextWithAccessibility getTitle() {
        return this.title;
    }

    @NotNull
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final TextWithAccessibility getDescription() {
        return this.description;
    }

    @NotNull
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final TextWithAccessibility getCtaText() {
        return this.ctaText;
    }

    @NotNull
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final MAHyperionButton.Style getRemoveCtaStyle() {
        return this.removeCtaStyle;
    }

    @NotNull
    /* JADX INFO: renamed from: component7, reason: from getter */
    public final MAAssetType getCheckMarkAssetType() {
        return this.checkMarkAssetType;
    }

    @NotNull
    public final List<MAJamConflictResolution> component8() {
        return this.resolutions;
    }

    @NotNull
    /* JADX INFO: renamed from: component9, reason: from getter */
    public final MAJamRemoveGuestsButtonLayoutState getRemoveGuestsButtonLayoutPosition() {
        return this.removeGuestsButtonLayoutPosition;
    }

    @NotNull
    public final MAJamSection<GuestModelType> copy(@NotNull MAJamConflictType conflictType, @NotNull List<? extends GuestModelType> partyMembers, @NotNull TextWithAccessibility title, @NotNull TextWithAccessibility description, @NotNull TextWithAccessibility ctaText, @NotNull MAHyperionButton.Style removeCtaStyle, @NotNull MAAssetType checkMarkAssetType, @NotNull List<MAJamConflictResolution> resolutions, @NotNull MAJamRemoveGuestsButtonLayoutState removeGuestsButtonLayoutPosition) {
        Intrinsics.checkNotNullParameter(conflictType, "conflictType");
        Intrinsics.checkNotNullParameter(partyMembers, "partyMembers");
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(description, "description");
        Intrinsics.checkNotNullParameter(ctaText, "ctaText");
        Intrinsics.checkNotNullParameter(removeCtaStyle, "removeCtaStyle");
        Intrinsics.checkNotNullParameter(checkMarkAssetType, "checkMarkAssetType");
        Intrinsics.checkNotNullParameter(resolutions, "resolutions");
        Intrinsics.checkNotNullParameter(removeGuestsButtonLayoutPosition, "removeGuestsButtonLayoutPosition");
        return new MAJamSection<>(conflictType, partyMembers, title, description, ctaText, removeCtaStyle, checkMarkAssetType, resolutions, removeGuestsButtonLayoutPosition);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MAJamSection)) {
            return false;
        }
        MAJamSection mAJamSection = (MAJamSection) other;
        return Intrinsics.areEqual(this.conflictType, mAJamSection.conflictType) && Intrinsics.areEqual(this.partyMembers, mAJamSection.partyMembers) && Intrinsics.areEqual(this.title, mAJamSection.title) && Intrinsics.areEqual(this.description, mAJamSection.description) && Intrinsics.areEqual(this.ctaText, mAJamSection.ctaText) && this.removeCtaStyle == mAJamSection.removeCtaStyle && Intrinsics.areEqual(this.checkMarkAssetType, mAJamSection.checkMarkAssetType) && Intrinsics.areEqual(this.resolutions, mAJamSection.resolutions) && this.removeGuestsButtonLayoutPosition == mAJamSection.removeGuestsButtonLayoutPosition;
    }

    @NotNull
    public final MAAssetType getCheckMarkAssetType() {
        return this.checkMarkAssetType;
    }

    @NotNull
    public final MAJamConflictType getConflictType() {
        return this.conflictType;
    }

    @NotNull
    public final TextWithAccessibility getCtaText() {
        return this.ctaText;
    }

    @NotNull
    public final TextWithAccessibility getDescription() {
        return this.description;
    }

    @NotNull
    public final List<GuestModelType> getPartyMembers() {
        return this.partyMembers;
    }

    @NotNull
    public final MAHyperionButton.Style getRemoveCtaStyle() {
        return this.removeCtaStyle;
    }

    @NotNull
    public final MAJamRemoveGuestsButtonLayoutState getRemoveGuestsButtonLayoutPosition() {
        return this.removeGuestsButtonLayoutPosition;
    }

    @NotNull
    public final List<MAJamConflictResolution> getResolutions() {
        return this.resolutions;
    }

    @NotNull
    public final TextWithAccessibility getTitle() {
        return this.title;
    }

    public int getViewType() {
        return MAJamAdapterViewTypeConstants.JAM_SECTION_VIEW_TYPE;
    }

    public int hashCode() {
        return (((((((((((((((this.conflictType.hashCode() * 31) + this.partyMembers.hashCode()) * 31) + this.title.hashCode()) * 31) + this.description.hashCode()) * 31) + this.ctaText.hashCode()) * 31) + this.removeCtaStyle.hashCode()) * 31) + this.checkMarkAssetType.hashCode()) * 31) + this.resolutions.hashCode()) * 31) + this.removeGuestsButtonLayoutPosition.hashCode();
    }

    @NotNull
    public String toString() {
        return "MAJamSection(conflictType=" + this.conflictType + ", partyMembers=" + this.partyMembers + ", title=" + this.title + ", description=" + this.description + ", ctaText=" + this.ctaText + ", removeCtaStyle=" + this.removeCtaStyle + ", checkMarkAssetType=" + this.checkMarkAssetType + ", resolutions=" + this.resolutions + ", removeGuestsButtonLayoutPosition=" + this.removeGuestsButtonLayoutPosition + ")";
    }

    public /* synthetic */ MAJamSection(MAJamConflictType mAJamConflictType, List list, TextWithAccessibility textWithAccessibility, TextWithAccessibility textWithAccessibility2, TextWithAccessibility textWithAccessibility3, MAHyperionButton.Style style, MAAssetType mAAssetType, List list2, MAJamRemoveGuestsButtonLayoutState mAJamRemoveGuestsButtonLayoutState, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(mAJamConflictType, list, textWithAccessibility, textWithAccessibility2, textWithAccessibility3, style, mAAssetType, list2, (i & 256) != 0 ? MAJamRemoveGuestsButtonLayoutState.TOP_OF_RESOLUTIONS : mAJamRemoveGuestsButtonLayoutState);
    }
}
