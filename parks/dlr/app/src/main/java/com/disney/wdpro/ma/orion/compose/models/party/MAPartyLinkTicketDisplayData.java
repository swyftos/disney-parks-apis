package com.disney.wdpro.ma.orion.compose.models.party;

import com.disney.wdpro.ma.jetpack.compose.common.MAImageConfig;
import com.disney.wdpro.ma.support.core.common.TextWithAccessibility;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0005HÆ\u0003J\u000f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\b0\u0007HÆ\u0003J-\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007HÆ\u0001J\u0013\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001J\t\u0010\u001a\u001a\u00020\u001bHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0017\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u001c"}, d2 = {"Lcom/disney/wdpro/ma/orion/compose/models/party/MAPartyLinkTicketDisplayData;", "", "linkTicketCTA", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "guestImageConfig", "Lcom/disney/wdpro/ma/jetpack/compose/common/MAImageConfig;", "onPartyTicketCTAClicked", "Lkotlin/Function0;", "", "<init>", "(Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/jetpack/compose/common/MAImageConfig;Lkotlin/jvm/functions/Function0;)V", "getLinkTicketCTA", "()Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "getGuestImageConfig", "()Lcom/disney/wdpro/ma/jetpack/compose/common/MAImageConfig;", "getOnPartyTicketCTAClicked", "()Lkotlin/jvm/functions/Function0;", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "", "orion-compose-models_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class MAPartyLinkTicketDisplayData {
    public static final int $stable = 8;

    @NotNull
    private final MAImageConfig guestImageConfig;

    @NotNull
    private final TextWithAccessibility linkTicketCTA;

    @NotNull
    private final Function0<Unit> onPartyTicketCTAClicked;

    public MAPartyLinkTicketDisplayData(@NotNull TextWithAccessibility textWithAccessibility, @NotNull MAImageConfig mAImageConfig, @NotNull Function0<Unit> function0) {
        Intrinsics.checkNotNullParameter(textWithAccessibility, "linkTicketCTA");
        Intrinsics.checkNotNullParameter(mAImageConfig, "guestImageConfig");
        Intrinsics.checkNotNullParameter(function0, "onPartyTicketCTAClicked");
        this.linkTicketCTA = textWithAccessibility;
        this.guestImageConfig = mAImageConfig;
        this.onPartyTicketCTAClicked = function0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ MAPartyLinkTicketDisplayData copy$default(MAPartyLinkTicketDisplayData mAPartyLinkTicketDisplayData, TextWithAccessibility textWithAccessibility, MAImageConfig mAImageConfig, Function0 function0, int i, Object obj) {
        if ((i & 1) != 0) {
            textWithAccessibility = mAPartyLinkTicketDisplayData.linkTicketCTA;
        }
        if ((i & 2) != 0) {
            mAImageConfig = mAPartyLinkTicketDisplayData.guestImageConfig;
        }
        if ((i & 4) != 0) {
            function0 = mAPartyLinkTicketDisplayData.onPartyTicketCTAClicked;
        }
        return mAPartyLinkTicketDisplayData.copy(textWithAccessibility, mAImageConfig, function0);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final TextWithAccessibility getLinkTicketCTA() {
        return this.linkTicketCTA;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final MAImageConfig getGuestImageConfig() {
        return this.guestImageConfig;
    }

    @NotNull
    public final Function0<Unit> component3() {
        return this.onPartyTicketCTAClicked;
    }

    @NotNull
    public final MAPartyLinkTicketDisplayData copy(@NotNull TextWithAccessibility linkTicketCTA, @NotNull MAImageConfig guestImageConfig, @NotNull Function0<Unit> onPartyTicketCTAClicked) {
        Intrinsics.checkNotNullParameter(linkTicketCTA, "linkTicketCTA");
        Intrinsics.checkNotNullParameter(guestImageConfig, "guestImageConfig");
        Intrinsics.checkNotNullParameter(onPartyTicketCTAClicked, "onPartyTicketCTAClicked");
        return new MAPartyLinkTicketDisplayData(linkTicketCTA, guestImageConfig, onPartyTicketCTAClicked);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MAPartyLinkTicketDisplayData)) {
            return false;
        }
        MAPartyLinkTicketDisplayData mAPartyLinkTicketDisplayData = (MAPartyLinkTicketDisplayData) other;
        return Intrinsics.areEqual(this.linkTicketCTA, mAPartyLinkTicketDisplayData.linkTicketCTA) && Intrinsics.areEqual(this.guestImageConfig, mAPartyLinkTicketDisplayData.guestImageConfig) && Intrinsics.areEqual(this.onPartyTicketCTAClicked, mAPartyLinkTicketDisplayData.onPartyTicketCTAClicked);
    }

    @NotNull
    public final MAImageConfig getGuestImageConfig() {
        return this.guestImageConfig;
    }

    @NotNull
    public final TextWithAccessibility getLinkTicketCTA() {
        return this.linkTicketCTA;
    }

    @NotNull
    public final Function0<Unit> getOnPartyTicketCTAClicked() {
        return this.onPartyTicketCTAClicked;
    }

    public int hashCode() {
        return (((this.linkTicketCTA.hashCode() * 31) + this.guestImageConfig.hashCode()) * 31) + this.onPartyTicketCTAClicked.hashCode();
    }

    @NotNull
    public String toString() {
        return "MAPartyLinkTicketDisplayData(linkTicketCTA=" + this.linkTicketCTA + ", guestImageConfig=" + this.guestImageConfig + ", onPartyTicketCTAClicked=" + this.onPartyTicketCTAClicked + ")";
    }
}
