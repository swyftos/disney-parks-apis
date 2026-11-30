package com.disney.wdpro.ma.orion.compose.ui.review;

import com.disney.wdpro.ma.support.core.common.TextWithAccessibility;
import com.looksery.sdk.touch.Gestures;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u001d\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B]\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\b\b\u0002\u0010\b\u001a\u00020\t\u0012\b\b\u0002\u0010\n\u001a\u00020\u000b\u0012\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r\u0012\u0006\u0010\u000f\u001a\u00020\u0003\u0012\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\u0004\b\u0011\u0010\u0012J\t\u0010 \u001a\u00020\u0003HÆ\u0003J\t\u0010!\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006HÆ\u0003J\t\u0010#\u001a\u00020\tHÆ\u0003J\t\u0010$\u001a\u00020\u000bHÆ\u0003J\u000f\u0010%\u001a\b\u0012\u0004\u0012\u00020\u000e0\rHÆ\u0003J\t\u0010&\u001a\u00020\u0003HÆ\u0003J\u000f\u0010'\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006HÆ\u0003Jk\u0010(\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u000b2\u000e\b\u0002\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r2\b\b\u0002\u0010\u000f\u001a\u00020\u00032\u000e\b\u0002\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006HÆ\u0001J\u0013\u0010)\u001a\u00020\u000b2\b\u0010*\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010+\u001a\u00020,HÖ\u0001J\t\u0010-\u001a\u00020\tHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0014R\u0017\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0017\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001dR\u0011\u0010\u000f\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u0014R\u0017\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u0017¨\u0006."}, d2 = {"Lcom/disney/wdpro/ma/orion/compose/ui/review/YourPartySelectionData;", "", "eligiblePartyHeader", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "changePartyCta", "eligiblePartyMembers", "", "Lcom/disney/wdpro/ma/orion/compose/ui/review/PartyGuestModel;", "guestNameAccessibilityTemplate", "", "usesAdmissionTypeIcons", "", "changePartyCtaListener", "Lkotlin/Function0;", "", "ineligiblePartyHeader", "ineligiblePartyMembers", "<init>", "(Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Ljava/util/List;Ljava/lang/String;ZLkotlin/jvm/functions/Function0;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Ljava/util/List;)V", "getEligiblePartyHeader", "()Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "getChangePartyCta", "getEligiblePartyMembers", "()Ljava/util/List;", "getGuestNameAccessibilityTemplate", "()Ljava/lang/String;", "getUsesAdmissionTypeIcons", "()Z", "getChangePartyCtaListener", "()Lkotlin/jvm/functions/Function0;", "getIneligiblePartyHeader", "getIneligiblePartyMembers", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "equals", "other", "hashCode", "", "toString", "orion-compose-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class YourPartySelectionData {
    public static final int $stable = 8;

    @NotNull
    private final TextWithAccessibility changePartyCta;

    @NotNull
    private final Function0<Unit> changePartyCtaListener;

    @NotNull
    private final TextWithAccessibility eligiblePartyHeader;

    @NotNull
    private final List<PartyGuestModel> eligiblePartyMembers;

    @NotNull
    private final String guestNameAccessibilityTemplate;

    @NotNull
    private final TextWithAccessibility ineligiblePartyHeader;

    @NotNull
    private final List<PartyGuestModel> ineligiblePartyMembers;
    private final boolean usesAdmissionTypeIcons;

    public YourPartySelectionData(@NotNull TextWithAccessibility textWithAccessibility, @NotNull TextWithAccessibility textWithAccessibility2, @NotNull List<PartyGuestModel> list, @NotNull String str, boolean z, @NotNull Function0<Unit> function0, @NotNull TextWithAccessibility textWithAccessibility3, @NotNull List<PartyGuestModel> list2) {
        Intrinsics.checkNotNullParameter(textWithAccessibility, "eligiblePartyHeader");
        Intrinsics.checkNotNullParameter(textWithAccessibility2, "changePartyCta");
        Intrinsics.checkNotNullParameter(list, "eligiblePartyMembers");
        Intrinsics.checkNotNullParameter(str, "guestNameAccessibilityTemplate");
        Intrinsics.checkNotNullParameter(function0, "changePartyCtaListener");
        Intrinsics.checkNotNullParameter(textWithAccessibility3, "ineligiblePartyHeader");
        Intrinsics.checkNotNullParameter(list2, "ineligiblePartyMembers");
        this.eligiblePartyHeader = textWithAccessibility;
        this.changePartyCta = textWithAccessibility2;
        this.eligiblePartyMembers = list;
        this.guestNameAccessibilityTemplate = str;
        this.usesAdmissionTypeIcons = z;
        this.changePartyCtaListener = function0;
        this.ineligiblePartyHeader = textWithAccessibility3;
        this.ineligiblePartyMembers = list2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ YourPartySelectionData copy$default(YourPartySelectionData yourPartySelectionData, TextWithAccessibility textWithAccessibility, TextWithAccessibility textWithAccessibility2, List list, String str, boolean z, Function0 function0, TextWithAccessibility textWithAccessibility3, List list2, int i, Object obj) {
        if ((i & 1) != 0) {
            textWithAccessibility = yourPartySelectionData.eligiblePartyHeader;
        }
        if ((i & 2) != 0) {
            textWithAccessibility2 = yourPartySelectionData.changePartyCta;
        }
        if ((i & 4) != 0) {
            list = yourPartySelectionData.eligiblePartyMembers;
        }
        if ((i & 8) != 0) {
            str = yourPartySelectionData.guestNameAccessibilityTemplate;
        }
        if ((i & 16) != 0) {
            z = yourPartySelectionData.usesAdmissionTypeIcons;
        }
        if ((i & 32) != 0) {
            function0 = yourPartySelectionData.changePartyCtaListener;
        }
        if ((i & 64) != 0) {
            textWithAccessibility3 = yourPartySelectionData.ineligiblePartyHeader;
        }
        if ((i & Gestures.TYPE_LONG_PRESS) != 0) {
            list2 = yourPartySelectionData.ineligiblePartyMembers;
        }
        TextWithAccessibility textWithAccessibility4 = textWithAccessibility3;
        List list3 = list2;
        boolean z2 = z;
        Function0 function1 = function0;
        return yourPartySelectionData.copy(textWithAccessibility, textWithAccessibility2, list, str, z2, function1, textWithAccessibility4, list3);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final TextWithAccessibility getEligiblePartyHeader() {
        return this.eligiblePartyHeader;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final TextWithAccessibility getChangePartyCta() {
        return this.changePartyCta;
    }

    @NotNull
    public final List<PartyGuestModel> component3() {
        return this.eligiblePartyMembers;
    }

    @NotNull
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getGuestNameAccessibilityTemplate() {
        return this.guestNameAccessibilityTemplate;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final boolean getUsesAdmissionTypeIcons() {
        return this.usesAdmissionTypeIcons;
    }

    @NotNull
    public final Function0<Unit> component6() {
        return this.changePartyCtaListener;
    }

    @NotNull
    /* JADX INFO: renamed from: component7, reason: from getter */
    public final TextWithAccessibility getIneligiblePartyHeader() {
        return this.ineligiblePartyHeader;
    }

    @NotNull
    public final List<PartyGuestModel> component8() {
        return this.ineligiblePartyMembers;
    }

    @NotNull
    public final YourPartySelectionData copy(@NotNull TextWithAccessibility eligiblePartyHeader, @NotNull TextWithAccessibility changePartyCta, @NotNull List<PartyGuestModel> eligiblePartyMembers, @NotNull String guestNameAccessibilityTemplate, boolean usesAdmissionTypeIcons, @NotNull Function0<Unit> changePartyCtaListener, @NotNull TextWithAccessibility ineligiblePartyHeader, @NotNull List<PartyGuestModel> ineligiblePartyMembers) {
        Intrinsics.checkNotNullParameter(eligiblePartyHeader, "eligiblePartyHeader");
        Intrinsics.checkNotNullParameter(changePartyCta, "changePartyCta");
        Intrinsics.checkNotNullParameter(eligiblePartyMembers, "eligiblePartyMembers");
        Intrinsics.checkNotNullParameter(guestNameAccessibilityTemplate, "guestNameAccessibilityTemplate");
        Intrinsics.checkNotNullParameter(changePartyCtaListener, "changePartyCtaListener");
        Intrinsics.checkNotNullParameter(ineligiblePartyHeader, "ineligiblePartyHeader");
        Intrinsics.checkNotNullParameter(ineligiblePartyMembers, "ineligiblePartyMembers");
        return new YourPartySelectionData(eligiblePartyHeader, changePartyCta, eligiblePartyMembers, guestNameAccessibilityTemplate, usesAdmissionTypeIcons, changePartyCtaListener, ineligiblePartyHeader, ineligiblePartyMembers);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof YourPartySelectionData)) {
            return false;
        }
        YourPartySelectionData yourPartySelectionData = (YourPartySelectionData) other;
        return Intrinsics.areEqual(this.eligiblePartyHeader, yourPartySelectionData.eligiblePartyHeader) && Intrinsics.areEqual(this.changePartyCta, yourPartySelectionData.changePartyCta) && Intrinsics.areEqual(this.eligiblePartyMembers, yourPartySelectionData.eligiblePartyMembers) && Intrinsics.areEqual(this.guestNameAccessibilityTemplate, yourPartySelectionData.guestNameAccessibilityTemplate) && this.usesAdmissionTypeIcons == yourPartySelectionData.usesAdmissionTypeIcons && Intrinsics.areEqual(this.changePartyCtaListener, yourPartySelectionData.changePartyCtaListener) && Intrinsics.areEqual(this.ineligiblePartyHeader, yourPartySelectionData.ineligiblePartyHeader) && Intrinsics.areEqual(this.ineligiblePartyMembers, yourPartySelectionData.ineligiblePartyMembers);
    }

    @NotNull
    public final TextWithAccessibility getChangePartyCta() {
        return this.changePartyCta;
    }

    @NotNull
    public final Function0<Unit> getChangePartyCtaListener() {
        return this.changePartyCtaListener;
    }

    @NotNull
    public final TextWithAccessibility getEligiblePartyHeader() {
        return this.eligiblePartyHeader;
    }

    @NotNull
    public final List<PartyGuestModel> getEligiblePartyMembers() {
        return this.eligiblePartyMembers;
    }

    @NotNull
    public final String getGuestNameAccessibilityTemplate() {
        return this.guestNameAccessibilityTemplate;
    }

    @NotNull
    public final TextWithAccessibility getIneligiblePartyHeader() {
        return this.ineligiblePartyHeader;
    }

    @NotNull
    public final List<PartyGuestModel> getIneligiblePartyMembers() {
        return this.ineligiblePartyMembers;
    }

    public final boolean getUsesAdmissionTypeIcons() {
        return this.usesAdmissionTypeIcons;
    }

    public int hashCode() {
        return (((((((((((((this.eligiblePartyHeader.hashCode() * 31) + this.changePartyCta.hashCode()) * 31) + this.eligiblePartyMembers.hashCode()) * 31) + this.guestNameAccessibilityTemplate.hashCode()) * 31) + Boolean.hashCode(this.usesAdmissionTypeIcons)) * 31) + this.changePartyCtaListener.hashCode()) * 31) + this.ineligiblePartyHeader.hashCode()) * 31) + this.ineligiblePartyMembers.hashCode();
    }

    @NotNull
    public String toString() {
        return "YourPartySelectionData(eligiblePartyHeader=" + this.eligiblePartyHeader + ", changePartyCta=" + this.changePartyCta + ", eligiblePartyMembers=" + this.eligiblePartyMembers + ", guestNameAccessibilityTemplate=" + this.guestNameAccessibilityTemplate + ", usesAdmissionTypeIcons=" + this.usesAdmissionTypeIcons + ", changePartyCtaListener=" + this.changePartyCtaListener + ", ineligiblePartyHeader=" + this.ineligiblePartyHeader + ", ineligiblePartyMembers=" + this.ineligiblePartyMembers + ")";
    }

    public /* synthetic */ YourPartySelectionData(TextWithAccessibility textWithAccessibility, TextWithAccessibility textWithAccessibility2, List list, String str, boolean z, Function0 function0, TextWithAccessibility textWithAccessibility3, List list2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(textWithAccessibility, textWithAccessibility2, list, (i & 8) != 0 ? "{guestName}, {guestPosition} of {guestCount}" : str, (i & 16) != 0 ? false : z, function0, textWithAccessibility3, list2);
    }
}
