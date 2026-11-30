package com.disney.wdpro.mmdp.data.model.content;

import com.disney.wdpro.mmdp.common.analytics.product.MmdpAnalyticsProductStringFunctionsKt;
import com.disney.wdpro.mmdp.data.dynamic_data.cms.MmdpCMSDynamicDataKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes20.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J1\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\nR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\n¨\u0006\u001a"}, d2 = {"Lcom/disney/wdpro/mmdp/data/model/content/MmdpPartySelectionCommonContent;", "", "screenTitle", "Lcom/disney/wdpro/mmdp/data/model/content/MmdpAccessibilityText;", "changeTheme", "importantInformationDisclaimer", "maxPartySelectedGuestMessage", "<init>", "(Lcom/disney/wdpro/mmdp/data/model/content/MmdpAccessibilityText;Lcom/disney/wdpro/mmdp/data/model/content/MmdpAccessibilityText;Lcom/disney/wdpro/mmdp/data/model/content/MmdpAccessibilityText;Lcom/disney/wdpro/mmdp/data/model/content/MmdpAccessibilityText;)V", "getScreenTitle", "()Lcom/disney/wdpro/mmdp/data/model/content/MmdpAccessibilityText;", "getChangeTheme", "getImportantInformationDisclaimer", "getMaxPartySelectedGuestMessage", "component1", "component2", "component3", "component4", MmdpCMSDynamicDataKt.COPY_FIELD_NAME, "equals", "", "other", "hashCode", "", "toString", "", "mmdp-data_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
public final /* data */ class MmdpPartySelectionCommonContent {

    @NotNull
    private final MmdpAccessibilityText changeTheme;

    @NotNull
    private final MmdpAccessibilityText importantInformationDisclaimer;

    @NotNull
    private final MmdpAccessibilityText maxPartySelectedGuestMessage;

    @NotNull
    private final MmdpAccessibilityText screenTitle;

    public MmdpPartySelectionCommonContent(@NotNull MmdpAccessibilityText mmdpAccessibilityText, @NotNull MmdpAccessibilityText mmdpAccessibilityText2, @NotNull MmdpAccessibilityText mmdpAccessibilityText3, @NotNull MmdpAccessibilityText mmdpAccessibilityText4) {
        Intrinsics.checkNotNullParameter(mmdpAccessibilityText, "screenTitle");
        Intrinsics.checkNotNullParameter(mmdpAccessibilityText2, "changeTheme");
        Intrinsics.checkNotNullParameter(mmdpAccessibilityText3, "importantInformationDisclaimer");
        Intrinsics.checkNotNullParameter(mmdpAccessibilityText4, "maxPartySelectedGuestMessage");
        this.screenTitle = mmdpAccessibilityText;
        this.changeTheme = mmdpAccessibilityText2;
        this.importantInformationDisclaimer = mmdpAccessibilityText3;
        this.maxPartySelectedGuestMessage = mmdpAccessibilityText4;
    }

    public static /* synthetic */ MmdpPartySelectionCommonContent copy$default(MmdpPartySelectionCommonContent mmdpPartySelectionCommonContent, MmdpAccessibilityText mmdpAccessibilityText, MmdpAccessibilityText mmdpAccessibilityText2, MmdpAccessibilityText mmdpAccessibilityText3, MmdpAccessibilityText mmdpAccessibilityText4, int i, Object obj) {
        if ((i & 1) != 0) {
            mmdpAccessibilityText = mmdpPartySelectionCommonContent.screenTitle;
        }
        if ((i & 2) != 0) {
            mmdpAccessibilityText2 = mmdpPartySelectionCommonContent.changeTheme;
        }
        if ((i & 4) != 0) {
            mmdpAccessibilityText3 = mmdpPartySelectionCommonContent.importantInformationDisclaimer;
        }
        if ((i & 8) != 0) {
            mmdpAccessibilityText4 = mmdpPartySelectionCommonContent.maxPartySelectedGuestMessage;
        }
        return mmdpPartySelectionCommonContent.copy(mmdpAccessibilityText, mmdpAccessibilityText2, mmdpAccessibilityText3, mmdpAccessibilityText4);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final MmdpAccessibilityText getScreenTitle() {
        return this.screenTitle;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final MmdpAccessibilityText getChangeTheme() {
        return this.changeTheme;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final MmdpAccessibilityText getImportantInformationDisclaimer() {
        return this.importantInformationDisclaimer;
    }

    @NotNull
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final MmdpAccessibilityText getMaxPartySelectedGuestMessage() {
        return this.maxPartySelectedGuestMessage;
    }

    @NotNull
    public final MmdpPartySelectionCommonContent copy(@NotNull MmdpAccessibilityText screenTitle, @NotNull MmdpAccessibilityText changeTheme, @NotNull MmdpAccessibilityText importantInformationDisclaimer, @NotNull MmdpAccessibilityText maxPartySelectedGuestMessage) {
        Intrinsics.checkNotNullParameter(screenTitle, "screenTitle");
        Intrinsics.checkNotNullParameter(changeTheme, "changeTheme");
        Intrinsics.checkNotNullParameter(importantInformationDisclaimer, "importantInformationDisclaimer");
        Intrinsics.checkNotNullParameter(maxPartySelectedGuestMessage, "maxPartySelectedGuestMessage");
        return new MmdpPartySelectionCommonContent(screenTitle, changeTheme, importantInformationDisclaimer, maxPartySelectedGuestMessage);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MmdpPartySelectionCommonContent)) {
            return false;
        }
        MmdpPartySelectionCommonContent mmdpPartySelectionCommonContent = (MmdpPartySelectionCommonContent) other;
        return Intrinsics.areEqual(this.screenTitle, mmdpPartySelectionCommonContent.screenTitle) && Intrinsics.areEqual(this.changeTheme, mmdpPartySelectionCommonContent.changeTheme) && Intrinsics.areEqual(this.importantInformationDisclaimer, mmdpPartySelectionCommonContent.importantInformationDisclaimer) && Intrinsics.areEqual(this.maxPartySelectedGuestMessage, mmdpPartySelectionCommonContent.maxPartySelectedGuestMessage);
    }

    @NotNull
    public final MmdpAccessibilityText getChangeTheme() {
        return this.changeTheme;
    }

    @NotNull
    public final MmdpAccessibilityText getImportantInformationDisclaimer() {
        return this.importantInformationDisclaimer;
    }

    @NotNull
    public final MmdpAccessibilityText getMaxPartySelectedGuestMessage() {
        return this.maxPartySelectedGuestMessage;
    }

    @NotNull
    public final MmdpAccessibilityText getScreenTitle() {
        return this.screenTitle;
    }

    public int hashCode() {
        return (((((this.screenTitle.hashCode() * 31) + this.changeTheme.hashCode()) * 31) + this.importantInformationDisclaimer.hashCode()) * 31) + this.maxPartySelectedGuestMessage.hashCode();
    }

    @NotNull
    public String toString() {
        return "MmdpPartySelectionCommonContent(screenTitle=" + this.screenTitle + ", changeTheme=" + this.changeTheme + ", importantInformationDisclaimer=" + this.importantInformationDisclaimer + ", maxPartySelectedGuestMessage=" + this.maxPartySelectedGuestMessage + ")";
    }
}
