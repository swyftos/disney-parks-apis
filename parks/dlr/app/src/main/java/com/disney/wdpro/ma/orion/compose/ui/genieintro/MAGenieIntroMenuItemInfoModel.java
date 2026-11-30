package com.disney.wdpro.ma.orion.compose.ui.genieintro;

import com.disney.wdpro.ma.support.core.common.TextWithAccessibility;
import java.time.LocalDate;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000e\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0007HÆ\u0003J'\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0007HÆ\u0001J\u0013\u0010\u0013\u001a\u00020\u00072\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u000e¨\u0006\u0019"}, d2 = {"Lcom/disney/wdpro/ma/orion/compose/ui/genieintro/MAGenieIntroMenuItemInfoModel;", "", "displayTextWithAccessibility", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "date", "Ljava/time/LocalDate;", "isSelected", "", "<init>", "(Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Ljava/time/LocalDate;Z)V", "getDisplayTextWithAccessibility", "()Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "getDate", "()Ljava/time/LocalDate;", "()Z", "component1", "component2", "component3", "copy", "equals", "other", "hashCode", "", "toString", "", "orion-compose-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class MAGenieIntroMenuItemInfoModel {
    public static final int $stable = 8;

    @NotNull
    private final LocalDate date;

    @NotNull
    private final TextWithAccessibility displayTextWithAccessibility;
    private final boolean isSelected;

    public MAGenieIntroMenuItemInfoModel(@NotNull TextWithAccessibility textWithAccessibility, @NotNull LocalDate localDate, boolean z) {
        Intrinsics.checkNotNullParameter(textWithAccessibility, "displayTextWithAccessibility");
        Intrinsics.checkNotNullParameter(localDate, "date");
        this.displayTextWithAccessibility = textWithAccessibility;
        this.date = localDate;
        this.isSelected = z;
    }

    public static /* synthetic */ MAGenieIntroMenuItemInfoModel copy$default(MAGenieIntroMenuItemInfoModel mAGenieIntroMenuItemInfoModel, TextWithAccessibility textWithAccessibility, LocalDate localDate, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            textWithAccessibility = mAGenieIntroMenuItemInfoModel.displayTextWithAccessibility;
        }
        if ((i & 2) != 0) {
            localDate = mAGenieIntroMenuItemInfoModel.date;
        }
        if ((i & 4) != 0) {
            z = mAGenieIntroMenuItemInfoModel.isSelected;
        }
        return mAGenieIntroMenuItemInfoModel.copy(textWithAccessibility, localDate, z);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final TextWithAccessibility getDisplayTextWithAccessibility() {
        return this.displayTextWithAccessibility;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final LocalDate getDate() {
        return this.date;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final boolean getIsSelected() {
        return this.isSelected;
    }

    @NotNull
    public final MAGenieIntroMenuItemInfoModel copy(@NotNull TextWithAccessibility displayTextWithAccessibility, @NotNull LocalDate date, boolean isSelected) {
        Intrinsics.checkNotNullParameter(displayTextWithAccessibility, "displayTextWithAccessibility");
        Intrinsics.checkNotNullParameter(date, "date");
        return new MAGenieIntroMenuItemInfoModel(displayTextWithAccessibility, date, isSelected);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MAGenieIntroMenuItemInfoModel)) {
            return false;
        }
        MAGenieIntroMenuItemInfoModel mAGenieIntroMenuItemInfoModel = (MAGenieIntroMenuItemInfoModel) other;
        return Intrinsics.areEqual(this.displayTextWithAccessibility, mAGenieIntroMenuItemInfoModel.displayTextWithAccessibility) && Intrinsics.areEqual(this.date, mAGenieIntroMenuItemInfoModel.date) && this.isSelected == mAGenieIntroMenuItemInfoModel.isSelected;
    }

    @NotNull
    public final LocalDate getDate() {
        return this.date;
    }

    @NotNull
    public final TextWithAccessibility getDisplayTextWithAccessibility() {
        return this.displayTextWithAccessibility;
    }

    public int hashCode() {
        return (((this.displayTextWithAccessibility.hashCode() * 31) + this.date.hashCode()) * 31) + Boolean.hashCode(this.isSelected);
    }

    public final boolean isSelected() {
        return this.isSelected;
    }

    @NotNull
    public String toString() {
        return "MAGenieIntroMenuItemInfoModel(displayTextWithAccessibility=" + this.displayTextWithAccessibility + ", date=" + this.date + ", isSelected=" + this.isSelected + ")";
    }
}
