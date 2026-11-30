package com.disney.wdpro.family_and_friends_ui.flutter;

import com.disney.wdpro.family_and_friends_ui.di.DeepLinkFamilyAndFriends;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes35.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\f\b\u0086\b\u0018\u0000 )2\u00020\u0001:\u0001)B[\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\f\u0010\rJ\u000e\u0010\u0019\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u001aJ\u0013\u0010\u001b\u001a\u00020\u00062\b\u0010\u001c\u001a\u0004\u0018\u00010\u0001H\u0096\u0002J\b\u0010\u001d\u001a\u00020\u001eH\u0016J\u000b\u0010\u001f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010 \u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010!\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0002\u0010\u0012J\u000b\u0010\"\u001a\u0004\u0018\u00010\bHÆ\u0003J\u000b\u0010#\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010$\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010%\u001a\u0004\u0018\u00010\u0003HÆ\u0003Jb\u0010&\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0003HÆ\u0001¢\u0006\u0002\u0010'J\t\u0010(\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000fR\u0015\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\n\n\u0002\u0010\u0013\u001a\u0004\b\u0011\u0010\u0012R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0013\u0010\t\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u000fR\u0013\u0010\n\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u000fR\u0013\u0010\u000b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u000f¨\u0006*"}, d2 = {"Lcom/disney/wdpro/family_and_friends_ui/flutter/PartyFlowResultPayload;", "", DeepLinkFamilyAndFriends.TRIP_ID, "", DeepLinkFamilyAndFriends.LINK_ID, "openFnfListFirst", "", "bannerKind", "Lcom/disney/wdpro/family_and_friends_ui/flutter/ProfileEmbedBannerKind;", "guestName", "shareUrl", "shareTitle", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Lcom/disney/wdpro/family_and_friends_ui/flutter/ProfileEmbedBannerKind;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getTripId", "()Ljava/lang/String;", "getLinkId", "getOpenFnfListFirst", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "getBannerKind", "()Lcom/disney/wdpro/family_and_friends_ui/flutter/ProfileEmbedBannerKind;", "getGuestName", "getShareUrl", "getShareTitle", "toList", "", "equals", "other", "hashCode", "", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Lcom/disney/wdpro/family_and_friends_ui/flutter/ProfileEmbedBannerKind;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lcom/disney/wdpro/family_and_friends_ui/flutter/PartyFlowResultPayload;", "toString", "Companion", "family-and-friends-flutter_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class PartyFlowResultPayload {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @Nullable
    private final ProfileEmbedBannerKind bannerKind;

    @Nullable
    private final String guestName;

    @Nullable
    private final String linkId;

    @Nullable
    private final Boolean openFnfListFirst;

    @Nullable
    private final String shareTitle;

    @Nullable
    private final String shareUrl;

    @Nullable
    private final String tripId;

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\u0004\u001a\u00020\u00052\u000e\u0010\u0006\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0007¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/family_and_friends_ui/flutter/PartyFlowResultPayload$Companion;", "", "<init>", "()V", "fromList", "Lcom/disney/wdpro/family_and_friends_ui/flutter/PartyFlowResultPayload;", "pigeonVar_list", "", "family-and-friends-flutter_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final PartyFlowResultPayload fromList(@NotNull List<? extends Object> pigeonVar_list) {
            Intrinsics.checkNotNullParameter(pigeonVar_list, "pigeonVar_list");
            return new PartyFlowResultPayload((String) pigeonVar_list.get(0), (String) pigeonVar_list.get(1), (Boolean) pigeonVar_list.get(2), (ProfileEmbedBannerKind) pigeonVar_list.get(3), (String) pigeonVar_list.get(4), (String) pigeonVar_list.get(5), (String) pigeonVar_list.get(6));
        }

        private Companion() {
        }
    }

    public PartyFlowResultPayload() {
        this(null, null, null, null, null, null, null, 127, null);
    }

    public static /* synthetic */ PartyFlowResultPayload copy$default(PartyFlowResultPayload partyFlowResultPayload, String str, String str2, Boolean bool, ProfileEmbedBannerKind profileEmbedBannerKind, String str3, String str4, String str5, int i, Object obj) {
        if ((i & 1) != 0) {
            str = partyFlowResultPayload.tripId;
        }
        if ((i & 2) != 0) {
            str2 = partyFlowResultPayload.linkId;
        }
        if ((i & 4) != 0) {
            bool = partyFlowResultPayload.openFnfListFirst;
        }
        if ((i & 8) != 0) {
            profileEmbedBannerKind = partyFlowResultPayload.bannerKind;
        }
        if ((i & 16) != 0) {
            str3 = partyFlowResultPayload.guestName;
        }
        if ((i & 32) != 0) {
            str4 = partyFlowResultPayload.shareUrl;
        }
        if ((i & 64) != 0) {
            str5 = partyFlowResultPayload.shareTitle;
        }
        String str6 = str4;
        String str7 = str5;
        String str8 = str3;
        Boolean bool2 = bool;
        return partyFlowResultPayload.copy(str, str2, bool2, profileEmbedBannerKind, str8, str6, str7);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getTripId() {
        return this.tripId;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getLinkId() {
        return this.linkId;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Boolean getOpenFnfListFirst() {
        return this.openFnfListFirst;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final ProfileEmbedBannerKind getBannerKind() {
        return this.bannerKind;
    }

    @Nullable
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getGuestName() {
        return this.guestName;
    }

    @Nullable
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getShareUrl() {
        return this.shareUrl;
    }

    @Nullable
    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getShareTitle() {
        return this.shareTitle;
    }

    @NotNull
    public final PartyFlowResultPayload copy(@Nullable String tripId, @Nullable String linkId, @Nullable Boolean openFnfListFirst, @Nullable ProfileEmbedBannerKind bannerKind, @Nullable String guestName, @Nullable String shareUrl, @Nullable String shareTitle) {
        return new PartyFlowResultPayload(tripId, linkId, openFnfListFirst, bannerKind, guestName, shareUrl, shareTitle);
    }

    public boolean equals(@Nullable Object other) {
        if (!(other instanceof PartyFlowResultPayload)) {
            return false;
        }
        if (this == other) {
            return true;
        }
        return ProfileEmbedApiPigeonUtils.INSTANCE.deepEquals(toList(), ((PartyFlowResultPayload) other).toList());
    }

    @Nullable
    public final ProfileEmbedBannerKind getBannerKind() {
        return this.bannerKind;
    }

    @Nullable
    public final String getGuestName() {
        return this.guestName;
    }

    @Nullable
    public final String getLinkId() {
        return this.linkId;
    }

    @Nullable
    public final Boolean getOpenFnfListFirst() {
        return this.openFnfListFirst;
    }

    @Nullable
    public final String getShareTitle() {
        return this.shareTitle;
    }

    @Nullable
    public final String getShareUrl() {
        return this.shareUrl;
    }

    @Nullable
    public final String getTripId() {
        return this.tripId;
    }

    public int hashCode() {
        return toList().hashCode();
    }

    @NotNull
    public final List<Object> toList() {
        return CollectionsKt.listOf(new Object[]{this.tripId, this.linkId, this.openFnfListFirst, this.bannerKind, this.guestName, this.shareUrl, this.shareTitle});
    }

    @NotNull
    public String toString() {
        return "PartyFlowResultPayload(tripId=" + this.tripId + ", linkId=" + this.linkId + ", openFnfListFirst=" + this.openFnfListFirst + ", bannerKind=" + this.bannerKind + ", guestName=" + this.guestName + ", shareUrl=" + this.shareUrl + ", shareTitle=" + this.shareTitle + ")";
    }

    public PartyFlowResultPayload(@Nullable String str, @Nullable String str2, @Nullable Boolean bool, @Nullable ProfileEmbedBannerKind profileEmbedBannerKind, @Nullable String str3, @Nullable String str4, @Nullable String str5) {
        this.tripId = str;
        this.linkId = str2;
        this.openFnfListFirst = bool;
        this.bannerKind = profileEmbedBannerKind;
        this.guestName = str3;
        this.shareUrl = str4;
        this.shareTitle = str5;
    }

    public /* synthetic */ PartyFlowResultPayload(String str, String str2, Boolean bool, ProfileEmbedBannerKind profileEmbedBannerKind, String str3, String str4, String str5, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : str, (i & 2) != 0 ? null : str2, (i & 4) != 0 ? null : bool, (i & 8) != 0 ? null : profileEmbedBannerKind, (i & 16) != 0 ? null : str3, (i & 32) != 0 ? null : str4, (i & 64) != 0 ? null : str5);
    }
}
