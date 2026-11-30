package com.disney.wdpro.ma.orion.ui.party.common;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0015\b\u0087\b\u0018\u00002\u00020\u0001B9\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007\u0012\b\b\u0002\u0010\b\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0007HÆ\u0003J\t\u0010\u0018\u001a\u00020\tHÆ\u0003J;\u0010\u0019\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\tHÆ\u0001J\u0013\u0010\u001a\u001a\u00020\u00032\b\u0010\u001b\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001c\u001a\u00020\u0007HÖ\u0001J\t\u0010\u001d\u001a\u00020\tHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u001e"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/party/common/OrionPartyScreenConfig;", "", "showEmptyPassesScreen", "", "showLinkGuestCTA", "usesAdmissionTypeIcons", "linkingGuestActivityRequestCode", "", "linkingGuestSuccessKey", "", "<init>", "(ZZZILjava/lang/String;)V", "getShowEmptyPassesScreen", "()Z", "getShowLinkGuestCTA", "getUsesAdmissionTypeIcons", "getLinkingGuestActivityRequestCode", "()I", "getLinkingGuestSuccessKey", "()Ljava/lang/String;", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "other", "hashCode", "toString", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class OrionPartyScreenConfig {
    public static final int $stable = 0;
    private final int linkingGuestActivityRequestCode;

    @NotNull
    private final String linkingGuestSuccessKey;
    private final boolean showEmptyPassesScreen;
    private final boolean showLinkGuestCTA;
    private final boolean usesAdmissionTypeIcons;

    public OrionPartyScreenConfig() {
        this(false, false, false, 0, null, 31, null);
    }

    public static /* synthetic */ OrionPartyScreenConfig copy$default(OrionPartyScreenConfig orionPartyScreenConfig, boolean z, boolean z2, boolean z3, int i, String str, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            z = orionPartyScreenConfig.showEmptyPassesScreen;
        }
        if ((i2 & 2) != 0) {
            z2 = orionPartyScreenConfig.showLinkGuestCTA;
        }
        if ((i2 & 4) != 0) {
            z3 = orionPartyScreenConfig.usesAdmissionTypeIcons;
        }
        if ((i2 & 8) != 0) {
            i = orionPartyScreenConfig.linkingGuestActivityRequestCode;
        }
        if ((i2 & 16) != 0) {
            str = orionPartyScreenConfig.linkingGuestSuccessKey;
        }
        String str2 = str;
        boolean z4 = z3;
        return orionPartyScreenConfig.copy(z, z2, z4, i, str2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final boolean getShowEmptyPassesScreen() {
        return this.showEmptyPassesScreen;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final boolean getShowLinkGuestCTA() {
        return this.showLinkGuestCTA;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final boolean getUsesAdmissionTypeIcons() {
        return this.usesAdmissionTypeIcons;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final int getLinkingGuestActivityRequestCode() {
        return this.linkingGuestActivityRequestCode;
    }

    @NotNull
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getLinkingGuestSuccessKey() {
        return this.linkingGuestSuccessKey;
    }

    @NotNull
    public final OrionPartyScreenConfig copy(boolean showEmptyPassesScreen, boolean showLinkGuestCTA, boolean usesAdmissionTypeIcons, int linkingGuestActivityRequestCode, @NotNull String linkingGuestSuccessKey) {
        Intrinsics.checkNotNullParameter(linkingGuestSuccessKey, "linkingGuestSuccessKey");
        return new OrionPartyScreenConfig(showEmptyPassesScreen, showLinkGuestCTA, usesAdmissionTypeIcons, linkingGuestActivityRequestCode, linkingGuestSuccessKey);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof OrionPartyScreenConfig)) {
            return false;
        }
        OrionPartyScreenConfig orionPartyScreenConfig = (OrionPartyScreenConfig) other;
        return this.showEmptyPassesScreen == orionPartyScreenConfig.showEmptyPassesScreen && this.showLinkGuestCTA == orionPartyScreenConfig.showLinkGuestCTA && this.usesAdmissionTypeIcons == orionPartyScreenConfig.usesAdmissionTypeIcons && this.linkingGuestActivityRequestCode == orionPartyScreenConfig.linkingGuestActivityRequestCode && Intrinsics.areEqual(this.linkingGuestSuccessKey, orionPartyScreenConfig.linkingGuestSuccessKey);
    }

    public final int getLinkingGuestActivityRequestCode() {
        return this.linkingGuestActivityRequestCode;
    }

    @NotNull
    public final String getLinkingGuestSuccessKey() {
        return this.linkingGuestSuccessKey;
    }

    public final boolean getShowEmptyPassesScreen() {
        return this.showEmptyPassesScreen;
    }

    public final boolean getShowLinkGuestCTA() {
        return this.showLinkGuestCTA;
    }

    public final boolean getUsesAdmissionTypeIcons() {
        return this.usesAdmissionTypeIcons;
    }

    public int hashCode() {
        return (((((((Boolean.hashCode(this.showEmptyPassesScreen) * 31) + Boolean.hashCode(this.showLinkGuestCTA)) * 31) + Boolean.hashCode(this.usesAdmissionTypeIcons)) * 31) + Integer.hashCode(this.linkingGuestActivityRequestCode)) * 31) + this.linkingGuestSuccessKey.hashCode();
    }

    @NotNull
    public String toString() {
        return "OrionPartyScreenConfig(showEmptyPassesScreen=" + this.showEmptyPassesScreen + ", showLinkGuestCTA=" + this.showLinkGuestCTA + ", usesAdmissionTypeIcons=" + this.usesAdmissionTypeIcons + ", linkingGuestActivityRequestCode=" + this.linkingGuestActivityRequestCode + ", linkingGuestSuccessKey=" + this.linkingGuestSuccessKey + ")";
    }

    public OrionPartyScreenConfig(boolean z, boolean z2, boolean z3, int i, @NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "linkingGuestSuccessKey");
        this.showEmptyPassesScreen = z;
        this.showLinkGuestCTA = z2;
        this.usesAdmissionTypeIcons = z3;
        this.linkingGuestActivityRequestCode = i;
        this.linkingGuestSuccessKey = str;
    }

    public /* synthetic */ OrionPartyScreenConfig(boolean z, boolean z2, boolean z3, int i, String str, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? false : z, (i2 & 2) != 0 ? false : z2, (i2 & 4) != 0 ? false : z3, (i2 & 8) != 0 ? 1 : i, (i2 & 16) != 0 ? "success" : str);
    }
}
