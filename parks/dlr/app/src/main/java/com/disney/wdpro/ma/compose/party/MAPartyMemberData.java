package com.disney.wdpro.ma.compose.party;

import com.disney.wdpro.ma.compose.party.preview.PartyMemberDataProvider;
import com.disney.wdpro.ma.jetpack.compose.common.MAImageConfig;
import com.disney.wdpro.ma.jetpack.compose.common.MAPadding;
import com.disney.wdpro.ma.jetpack.compose.common.MATextStyleConfig;
import com.google.ar.core.ImageMetadata;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes5.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\t\u0010\u0015\u001a\u00020\bHÆ\u0003J5\u0010\u0016\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\b\b\u0002\u0010\u0007\u001a\u00020\bHÆ\u0001J\u0013\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001a\u001a\u00020\u001bHÖ\u0001J\t\u0010\u001c\u001a\u00020\u001dHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u001e"}, d2 = {"Lcom/disney/wdpro/ma/compose/party/MAPartyMemberData;", "", "displayedTextConfig", "Lcom/disney/wdpro/ma/jetpack/compose/common/MATextStyleConfig;", "messageTextConfig", "containerConfig", "Lcom/disney/wdpro/ma/compose/party/preview/PartyMemberDataProvider$MAPartyMemberContainer;", "avatarImageConfig", "Lcom/disney/wdpro/ma/jetpack/compose/common/MAImageConfig;", "<init>", "(Lcom/disney/wdpro/ma/jetpack/compose/common/MATextStyleConfig;Lcom/disney/wdpro/ma/jetpack/compose/common/MATextStyleConfig;Lcom/disney/wdpro/ma/compose/party/preview/PartyMemberDataProvider$MAPartyMemberContainer;Lcom/disney/wdpro/ma/jetpack/compose/common/MAImageConfig;)V", "getDisplayedTextConfig", "()Lcom/disney/wdpro/ma/jetpack/compose/common/MATextStyleConfig;", "getMessageTextConfig", "getContainerConfig", "()Lcom/disney/wdpro/ma/compose/party/preview/PartyMemberDataProvider$MAPartyMemberContainer;", "getAvatarImageConfig", "()Lcom/disney/wdpro/ma/jetpack/compose/common/MAImageConfig;", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "", "ma-compose-party_release"}, k = ImageMetadata.COLOR_CORRECTION_TRANSFORM, mv = {ImageMetadata.COLOR_CORRECTION_GAINS, ImageMetadata.COLOR_CORRECTION_GAINS, ImageMetadata.COLOR_CORRECTION_MODE}, xi = 48)
public final /* data */ class MAPartyMemberData {
    public static final int $stable;

    @NotNull
    private final MAImageConfig avatarImageConfig;

    @Nullable
    private final PartyMemberDataProvider.MAPartyMemberContainer containerConfig;

    @NotNull
    private final MATextStyleConfig displayedTextConfig;

    @Nullable
    private final MATextStyleConfig messageTextConfig;

    static {
        int i = MAImageConfig.$stable | MAPadding.$stable;
        int i2 = MATextStyleConfig.$stable;
        $stable = i | i2 | i2;
    }

    public MAPartyMemberData(@NotNull MATextStyleConfig mATextStyleConfig, @Nullable MATextStyleConfig mATextStyleConfig2, @Nullable PartyMemberDataProvider.MAPartyMemberContainer mAPartyMemberContainer, @NotNull MAImageConfig mAImageConfig) {
        Intrinsics.checkNotNullParameter(mATextStyleConfig, "displayedTextConfig");
        Intrinsics.checkNotNullParameter(mAImageConfig, "avatarImageConfig");
        this.displayedTextConfig = mATextStyleConfig;
        this.messageTextConfig = mATextStyleConfig2;
        this.containerConfig = mAPartyMemberContainer;
        this.avatarImageConfig = mAImageConfig;
    }

    public static /* synthetic */ MAPartyMemberData copy$default(MAPartyMemberData mAPartyMemberData, MATextStyleConfig mATextStyleConfig, MATextStyleConfig mATextStyleConfig2, PartyMemberDataProvider.MAPartyMemberContainer mAPartyMemberContainer, MAImageConfig mAImageConfig, int i, Object obj) {
        if ((i & 1) != 0) {
            mATextStyleConfig = mAPartyMemberData.displayedTextConfig;
        }
        if ((i & 2) != 0) {
            mATextStyleConfig2 = mAPartyMemberData.messageTextConfig;
        }
        if ((i & 4) != 0) {
            mAPartyMemberContainer = mAPartyMemberData.containerConfig;
        }
        if ((i & 8) != 0) {
            mAImageConfig = mAPartyMemberData.avatarImageConfig;
        }
        return mAPartyMemberData.copy(mATextStyleConfig, mATextStyleConfig2, mAPartyMemberContainer, mAImageConfig);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final MATextStyleConfig getDisplayedTextConfig() {
        return this.displayedTextConfig;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final MATextStyleConfig getMessageTextConfig() {
        return this.messageTextConfig;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final PartyMemberDataProvider.MAPartyMemberContainer getContainerConfig() {
        return this.containerConfig;
    }

    @NotNull
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final MAImageConfig getAvatarImageConfig() {
        return this.avatarImageConfig;
    }

    @NotNull
    public final MAPartyMemberData copy(@NotNull MATextStyleConfig displayedTextConfig, @Nullable MATextStyleConfig messageTextConfig, @Nullable PartyMemberDataProvider.MAPartyMemberContainer containerConfig, @NotNull MAImageConfig avatarImageConfig) {
        Intrinsics.checkNotNullParameter(displayedTextConfig, "displayedTextConfig");
        Intrinsics.checkNotNullParameter(avatarImageConfig, "avatarImageConfig");
        return new MAPartyMemberData(displayedTextConfig, messageTextConfig, containerConfig, avatarImageConfig);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MAPartyMemberData)) {
            return false;
        }
        MAPartyMemberData mAPartyMemberData = (MAPartyMemberData) other;
        return Intrinsics.areEqual(this.displayedTextConfig, mAPartyMemberData.displayedTextConfig) && Intrinsics.areEqual(this.messageTextConfig, mAPartyMemberData.messageTextConfig) && Intrinsics.areEqual(this.containerConfig, mAPartyMemberData.containerConfig) && Intrinsics.areEqual(this.avatarImageConfig, mAPartyMemberData.avatarImageConfig);
    }

    @NotNull
    public final MAImageConfig getAvatarImageConfig() {
        return this.avatarImageConfig;
    }

    @Nullable
    public final PartyMemberDataProvider.MAPartyMemberContainer getContainerConfig() {
        return this.containerConfig;
    }

    @NotNull
    public final MATextStyleConfig getDisplayedTextConfig() {
        return this.displayedTextConfig;
    }

    @Nullable
    public final MATextStyleConfig getMessageTextConfig() {
        return this.messageTextConfig;
    }

    public int hashCode() {
        int iHashCode = this.displayedTextConfig.hashCode() * 31;
        MATextStyleConfig mATextStyleConfig = this.messageTextConfig;
        int iHashCode2 = (iHashCode + (mATextStyleConfig == null ? 0 : mATextStyleConfig.hashCode())) * 31;
        PartyMemberDataProvider.MAPartyMemberContainer mAPartyMemberContainer = this.containerConfig;
        return ((iHashCode2 + (mAPartyMemberContainer != null ? mAPartyMemberContainer.hashCode() : 0)) * 31) + this.avatarImageConfig.hashCode();
    }

    @NotNull
    public String toString() {
        return "MAPartyMemberData(displayedTextConfig=" + this.displayedTextConfig + ", messageTextConfig=" + this.messageTextConfig + ", containerConfig=" + this.containerConfig + ", avatarImageConfig=" + this.avatarImageConfig + ")";
    }

    public /* synthetic */ MAPartyMemberData(MATextStyleConfig mATextStyleConfig, MATextStyleConfig mATextStyleConfig2, PartyMemberDataProvider.MAPartyMemberContainer mAPartyMemberContainer, MAImageConfig mAImageConfig, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(mATextStyleConfig, (i & 2) != 0 ? null : mATextStyleConfig2, (i & 4) != 0 ? null : mAPartyMemberContainer, mAImageConfig);
    }
}
