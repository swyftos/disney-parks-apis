package com.disney.wdpro.support.dashboard;

import com.disney.wdpro.secommerce.couchbase.CBSpecialEventsConstants;
import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonProperty;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes26.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\"\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0091\u0001\b\u0007\u0012\b\b\u0003\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0003\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0003\u0010\u0006\u001a\u00020\u0003\u0012\n\b\u0001\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\n\b\u0001\u0010\t\u001a\u0004\u0018\u00010\b\u0012\n\b\u0003\u0010\n\u001a\u0004\u0018\u00010\b\u0012\n\b\u0003\u0010\u000b\u001a\u0004\u0018\u00010\b\u0012\n\b\u0003\u0010\f\u001a\u0004\u0018\u00010\r\u0012\n\b\u0003\u0010\u000e\u001a\u0004\u0018\u00010\r\u0012\n\b\u0003\u0010\u000f\u001a\u0004\u0018\u00010\r\u0012\n\b\u0003\u0010\u0010\u001a\u0004\u0018\u00010\r¢\u0006\u0004\b\u0011\u0010\u0012J\t\u0010\"\u001a\u00020\u0003HÆ\u0003J\t\u0010#\u001a\u00020\u0003HÆ\u0003J\t\u0010$\u001a\u00020\u0003HÆ\u0003J\t\u0010%\u001a\u00020\u0003HÆ\u0003J\u000b\u0010&\u001a\u0004\u0018\u00010\bHÆ\u0003J\u000b\u0010'\u001a\u0004\u0018\u00010\bHÆ\u0003J\u000b\u0010(\u001a\u0004\u0018\u00010\bHÆ\u0003J\u000b\u0010)\u001a\u0004\u0018\u00010\bHÆ\u0003J\u000b\u0010*\u001a\u0004\u0018\u00010\rHÆ\u0003J\u000b\u0010+\u001a\u0004\u0018\u00010\rHÆ\u0003J\u000b\u0010,\u001a\u0004\u0018\u00010\rHÆ\u0003J\u000b\u0010-\u001a\u0004\u0018\u00010\rHÆ\u0003J\u0091\u0001\u0010.\u001a\u00020\u00002\b\b\u0003\u0010\u0002\u001a\u00020\u00032\b\b\u0003\u0010\u0004\u001a\u00020\u00032\b\b\u0003\u0010\u0005\u001a\u00020\u00032\b\b\u0003\u0010\u0006\u001a\u00020\u00032\n\b\u0003\u0010\u0007\u001a\u0004\u0018\u00010\b2\n\b\u0003\u0010\t\u001a\u0004\u0018\u00010\b2\n\b\u0003\u0010\n\u001a\u0004\u0018\u00010\b2\n\b\u0003\u0010\u000b\u001a\u0004\u0018\u00010\b2\n\b\u0003\u0010\f\u001a\u0004\u0018\u00010\r2\n\b\u0003\u0010\u000e\u001a\u0004\u0018\u00010\r2\n\b\u0003\u0010\u000f\u001a\u0004\u0018\u00010\r2\n\b\u0003\u0010\u0010\u001a\u0004\u0018\u00010\rHÆ\u0001J\u0013\u0010/\u001a\u0002002\b\u00101\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u00102\u001a\u00020\u0003HÖ\u0001J\t\u00103\u001a\u000204HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0014R\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0014R\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0014R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0013\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0019R\u0013\u0010\n\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0019R\u0013\u0010\u000b\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0019R\u0013\u0010\f\u001a\u0004\u0018\u00010\r¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001eR\u0013\u0010\u000e\u001a\u0004\u0018\u00010\r¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u001eR\u0013\u0010\u000f\u001a\u0004\u0018\u00010\r¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u001eR\u0013\u0010\u0010\u001a\u0004\u0018\u00010\r¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\u001e¨\u00065"}, d2 = {"Lcom/disney/wdpro/support/dashboard/TodaysInfoItem;", "", "selectedIcon", "", "unselectedIcon", CBSpecialEventsConstants.ICON, "color", "primaryTitle", "Lcom/disney/wdpro/support/dashboard/Text;", "primaryHours", "secondaryTitle", "secondaryHours", "moduleCta", "Lcom/disney/wdpro/support/dashboard/CTA;", "primaryCta", "secondaryCta", "actionIcon", "<init>", "(IIIILcom/disney/wdpro/support/dashboard/Text;Lcom/disney/wdpro/support/dashboard/Text;Lcom/disney/wdpro/support/dashboard/Text;Lcom/disney/wdpro/support/dashboard/Text;Lcom/disney/wdpro/support/dashboard/CTA;Lcom/disney/wdpro/support/dashboard/CTA;Lcom/disney/wdpro/support/dashboard/CTA;Lcom/disney/wdpro/support/dashboard/CTA;)V", "getSelectedIcon", "()I", "getUnselectedIcon", "getIcon", "getColor", "getPrimaryTitle", "()Lcom/disney/wdpro/support/dashboard/Text;", "getPrimaryHours", "getSecondaryTitle", "getSecondaryHours", "getModuleCta", "()Lcom/disney/wdpro/support/dashboard/CTA;", "getPrimaryCta", "getSecondaryCta", "getActionIcon", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "copy", "equals", "", "other", "hashCode", "toString", "", "disney-support-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class TodaysInfoItem {
    public static final int $stable = 8;

    @Nullable
    private final CTA actionIcon;
    private final int color;
    private final int icon;

    @Nullable
    private final CTA moduleCta;

    @Nullable
    private final CTA primaryCta;

    @Nullable
    private final Text primaryHours;

    @Nullable
    private final Text primaryTitle;

    @Nullable
    private final CTA secondaryCta;

    @Nullable
    private final Text secondaryHours;

    @Nullable
    private final Text secondaryTitle;
    private final int selectedIcon;
    private final int unselectedIcon;

    @JsonCreator
    public TodaysInfoItem(@JsonProperty("selectedIcon") int i, @JsonProperty("unselectedIcon") int i2, @JsonProperty(CBSpecialEventsConstants.ICON) int i3, @JsonProperty("color") int i4, @JsonProperty("primaryTitle") @Nullable Text text, @JsonProperty("primaryHours") @Nullable Text text2, @JsonProperty("secondaryTitle") @Nullable Text text3, @JsonProperty("secondaryHours") @Nullable Text text4, @JsonProperty("moduleCta") @Nullable CTA cta, @JsonProperty("primaryCta") @Nullable CTA cta2, @JsonProperty("secondaryCta") @Nullable CTA cta3, @JsonProperty("actionIcon") @Nullable CTA cta4) {
        this.selectedIcon = i;
        this.unselectedIcon = i2;
        this.icon = i3;
        this.color = i4;
        this.primaryTitle = text;
        this.primaryHours = text2;
        this.secondaryTitle = text3;
        this.secondaryHours = text4;
        this.moduleCta = cta;
        this.primaryCta = cta2;
        this.secondaryCta = cta3;
        this.actionIcon = cta4;
    }

    public static /* synthetic */ TodaysInfoItem copy$default(TodaysInfoItem todaysInfoItem, int i, int i2, int i3, int i4, Text text, Text text2, Text text3, Text text4, CTA cta, CTA cta2, CTA cta3, CTA cta4, int i5, Object obj) {
        if ((i5 & 1) != 0) {
            i = todaysInfoItem.selectedIcon;
        }
        if ((i5 & 2) != 0) {
            i2 = todaysInfoItem.unselectedIcon;
        }
        if ((i5 & 4) != 0) {
            i3 = todaysInfoItem.icon;
        }
        if ((i5 & 8) != 0) {
            i4 = todaysInfoItem.color;
        }
        if ((i5 & 16) != 0) {
            text = todaysInfoItem.primaryTitle;
        }
        if ((i5 & 32) != 0) {
            text2 = todaysInfoItem.primaryHours;
        }
        if ((i5 & 64) != 0) {
            text3 = todaysInfoItem.secondaryTitle;
        }
        if ((i5 & 128) != 0) {
            text4 = todaysInfoItem.secondaryHours;
        }
        if ((i5 & 256) != 0) {
            cta = todaysInfoItem.moduleCta;
        }
        if ((i5 & 512) != 0) {
            cta2 = todaysInfoItem.primaryCta;
        }
        if ((i5 & 1024) != 0) {
            cta3 = todaysInfoItem.secondaryCta;
        }
        if ((i5 & 2048) != 0) {
            cta4 = todaysInfoItem.actionIcon;
        }
        CTA cta5 = cta3;
        CTA cta6 = cta4;
        CTA cta7 = cta;
        CTA cta8 = cta2;
        Text text5 = text3;
        Text text6 = text4;
        Text text7 = text;
        Text text8 = text2;
        return todaysInfoItem.copy(i, i2, i3, i4, text7, text8, text5, text6, cta7, cta8, cta5, cta6);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getSelectedIcon() {
        return this.selectedIcon;
    }

    @Nullable
    /* JADX INFO: renamed from: component10, reason: from getter */
    public final CTA getPrimaryCta() {
        return this.primaryCta;
    }

    @Nullable
    /* JADX INFO: renamed from: component11, reason: from getter */
    public final CTA getSecondaryCta() {
        return this.secondaryCta;
    }

    @Nullable
    /* JADX INFO: renamed from: component12, reason: from getter */
    public final CTA getActionIcon() {
        return this.actionIcon;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getUnselectedIcon() {
        return this.unselectedIcon;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final int getIcon() {
        return this.icon;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final int getColor() {
        return this.color;
    }

    @Nullable
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final Text getPrimaryTitle() {
        return this.primaryTitle;
    }

    @Nullable
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final Text getPrimaryHours() {
        return this.primaryHours;
    }

    @Nullable
    /* JADX INFO: renamed from: component7, reason: from getter */
    public final Text getSecondaryTitle() {
        return this.secondaryTitle;
    }

    @Nullable
    /* JADX INFO: renamed from: component8, reason: from getter */
    public final Text getSecondaryHours() {
        return this.secondaryHours;
    }

    @Nullable
    /* JADX INFO: renamed from: component9, reason: from getter */
    public final CTA getModuleCta() {
        return this.moduleCta;
    }

    @NotNull
    public final TodaysInfoItem copy(@JsonProperty("selectedIcon") int selectedIcon, @JsonProperty("unselectedIcon") int unselectedIcon, @JsonProperty(CBSpecialEventsConstants.ICON) int icon, @JsonProperty("color") int color, @JsonProperty("primaryTitle") @Nullable Text primaryTitle, @JsonProperty("primaryHours") @Nullable Text primaryHours, @JsonProperty("secondaryTitle") @Nullable Text secondaryTitle, @JsonProperty("secondaryHours") @Nullable Text secondaryHours, @JsonProperty("moduleCta") @Nullable CTA moduleCta, @JsonProperty("primaryCta") @Nullable CTA primaryCta, @JsonProperty("secondaryCta") @Nullable CTA secondaryCta, @JsonProperty("actionIcon") @Nullable CTA actionIcon) {
        return new TodaysInfoItem(selectedIcon, unselectedIcon, icon, color, primaryTitle, primaryHours, secondaryTitle, secondaryHours, moduleCta, primaryCta, secondaryCta, actionIcon);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TodaysInfoItem)) {
            return false;
        }
        TodaysInfoItem todaysInfoItem = (TodaysInfoItem) other;
        return this.selectedIcon == todaysInfoItem.selectedIcon && this.unselectedIcon == todaysInfoItem.unselectedIcon && this.icon == todaysInfoItem.icon && this.color == todaysInfoItem.color && Intrinsics.areEqual(this.primaryTitle, todaysInfoItem.primaryTitle) && Intrinsics.areEqual(this.primaryHours, todaysInfoItem.primaryHours) && Intrinsics.areEqual(this.secondaryTitle, todaysInfoItem.secondaryTitle) && Intrinsics.areEqual(this.secondaryHours, todaysInfoItem.secondaryHours) && Intrinsics.areEqual(this.moduleCta, todaysInfoItem.moduleCta) && Intrinsics.areEqual(this.primaryCta, todaysInfoItem.primaryCta) && Intrinsics.areEqual(this.secondaryCta, todaysInfoItem.secondaryCta) && Intrinsics.areEqual(this.actionIcon, todaysInfoItem.actionIcon);
    }

    @Nullable
    public final CTA getActionIcon() {
        return this.actionIcon;
    }

    public final int getColor() {
        return this.color;
    }

    public final int getIcon() {
        return this.icon;
    }

    @Nullable
    public final CTA getModuleCta() {
        return this.moduleCta;
    }

    @Nullable
    public final CTA getPrimaryCta() {
        return this.primaryCta;
    }

    @Nullable
    public final Text getPrimaryHours() {
        return this.primaryHours;
    }

    @Nullable
    public final Text getPrimaryTitle() {
        return this.primaryTitle;
    }

    @Nullable
    public final CTA getSecondaryCta() {
        return this.secondaryCta;
    }

    @Nullable
    public final Text getSecondaryHours() {
        return this.secondaryHours;
    }

    @Nullable
    public final Text getSecondaryTitle() {
        return this.secondaryTitle;
    }

    public final int getSelectedIcon() {
        return this.selectedIcon;
    }

    public final int getUnselectedIcon() {
        return this.unselectedIcon;
    }

    public int hashCode() {
        int iHashCode = ((((((Integer.hashCode(this.selectedIcon) * 31) + Integer.hashCode(this.unselectedIcon)) * 31) + Integer.hashCode(this.icon)) * 31) + Integer.hashCode(this.color)) * 31;
        Text text = this.primaryTitle;
        int iHashCode2 = (iHashCode + (text == null ? 0 : text.hashCode())) * 31;
        Text text2 = this.primaryHours;
        int iHashCode3 = (iHashCode2 + (text2 == null ? 0 : text2.hashCode())) * 31;
        Text text3 = this.secondaryTitle;
        int iHashCode4 = (iHashCode3 + (text3 == null ? 0 : text3.hashCode())) * 31;
        Text text4 = this.secondaryHours;
        int iHashCode5 = (iHashCode4 + (text4 == null ? 0 : text4.hashCode())) * 31;
        CTA cta = this.moduleCta;
        int iHashCode6 = (iHashCode5 + (cta == null ? 0 : cta.hashCode())) * 31;
        CTA cta2 = this.primaryCta;
        int iHashCode7 = (iHashCode6 + (cta2 == null ? 0 : cta2.hashCode())) * 31;
        CTA cta3 = this.secondaryCta;
        int iHashCode8 = (iHashCode7 + (cta3 == null ? 0 : cta3.hashCode())) * 31;
        CTA cta4 = this.actionIcon;
        return iHashCode8 + (cta4 != null ? cta4.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "TodaysInfoItem(selectedIcon=" + this.selectedIcon + ", unselectedIcon=" + this.unselectedIcon + ", icon=" + this.icon + ", color=" + this.color + ", primaryTitle=" + this.primaryTitle + ", primaryHours=" + this.primaryHours + ", secondaryTitle=" + this.secondaryTitle + ", secondaryHours=" + this.secondaryHours + ", moduleCta=" + this.moduleCta + ", primaryCta=" + this.primaryCta + ", secondaryCta=" + this.secondaryCta + ", actionIcon=" + this.actionIcon + ")";
    }

    public /* synthetic */ TodaysInfoItem(int i, int i2, int i3, int i4, Text text, Text text2, Text text3, Text text4, CTA cta, CTA cta2, CTA cta3, CTA cta4, int i5, DefaultConstructorMarker defaultConstructorMarker) {
        this((i5 & 1) != 0 ? -1 : i, (i5 & 2) != 0 ? -1 : i2, i3, (i5 & 8) != 0 ? -1 : i4, text, text2, (i5 & 64) != 0 ? null : text3, (i5 & 128) != 0 ? null : text4, (i5 & 256) != 0 ? null : cta, (i5 & 512) != 0 ? null : cta2, (i5 & 1024) != 0 ? null : cta3, (i5 & 2048) != 0 ? null : cta4);
    }
}
