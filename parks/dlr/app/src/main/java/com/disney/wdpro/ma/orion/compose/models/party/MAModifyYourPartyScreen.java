package com.disney.wdpro.ma.orion.compose.models.party;

import com.coroutines.MMEConstants;
import com.disney.wdpro.ma.support.assets.MAAssetType;
import com.disney.wdpro.ma.support.core.common.TextWithAccessibility;
import com.looksery.sdk.touch.Gestures;
import com.newrelic.agent.android.api.v1.Defaults;
import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0007\u0006\u0007\b\t\n\u000b\fR\u0012\u0010\u0002\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005\u0082\u0001\u0007\r\u000e\u000f\u0010\u0011\u0012\u0013¨\u0006\u0014À\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/ma/orion/compose/models/party/MAModifyYourPartyScreen;", "", "screenTitle", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "getScreenTitle", "()Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "ContentNotYetRetrievedScreen", "LoadingScreen", "AllNotEligibleScreen", "PartySelectionScreen", "EmptyPartyScreen", "GuestRetrievalFailedScreen", "NoTicketAndPassesScreen", "Lcom/disney/wdpro/ma/orion/compose/models/party/MAModifyYourPartyScreen$AllNotEligibleScreen;", "Lcom/disney/wdpro/ma/orion/compose/models/party/MAModifyYourPartyScreen$ContentNotYetRetrievedScreen;", "Lcom/disney/wdpro/ma/orion/compose/models/party/MAModifyYourPartyScreen$EmptyPartyScreen;", "Lcom/disney/wdpro/ma/orion/compose/models/party/MAModifyYourPartyScreen$GuestRetrievalFailedScreen;", "Lcom/disney/wdpro/ma/orion/compose/models/party/MAModifyYourPartyScreen$LoadingScreen;", "Lcom/disney/wdpro/ma/orion/compose/models/party/MAModifyYourPartyScreen$NoTicketAndPassesScreen;", "Lcom/disney/wdpro/ma/orion/compose/models/party/MAModifyYourPartyScreen$PartySelectionScreen;", "orion-compose-models_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface MAModifyYourPartyScreen {

    @Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B?\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b\r\u0010\u000eJ\t\u0010\u0019\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001b\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001c\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\n0\tHÆ\u0003J\u000b\u0010\u001e\u001a\u0004\u0018\u00010\fHÆ\u0003JM\u0010\u001f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\fHÆ\u0001J\u0013\u0010 \u001a\u00020!2\b\u0010\"\u001a\u0004\u0018\u00010#HÖ\u0003J\t\u0010$\u001a\u00020%HÖ\u0001J\t\u0010&\u001a\u00020'HÖ\u0001R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0010R\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0010R\u0017\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0013\u0010\u000b\u001a\u0004\u0018\u00010\f¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018¨\u0006("}, d2 = {"Lcom/disney/wdpro/ma/orion/compose/models/party/MAModifyYourPartyScreen$AllNotEligibleScreen;", "Lcom/disney/wdpro/ma/orion/compose/models/party/MAModifyYourPartyScreen;", "screenTitle", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "productHeaderData", "Lcom/disney/wdpro/ma/orion/compose/models/party/ProductHeaderData;", "partyHeader", "ctaText", "partyMembers", "", "Lcom/disney/wdpro/ma/orion/compose/models/party/MANotEligibleGuestData;", "linkTicketCTA", "Lcom/disney/wdpro/ma/orion/compose/models/party/MAPartyLinkTicketDisplayData;", "<init>", "(Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/orion/compose/models/party/ProductHeaderData;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Ljava/util/List;Lcom/disney/wdpro/ma/orion/compose/models/party/MAPartyLinkTicketDisplayData;)V", "getScreenTitle", "()Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "getProductHeaderData", "()Lcom/disney/wdpro/ma/orion/compose/models/party/ProductHeaderData;", "getPartyHeader", "getCtaText", "getPartyMembers", "()Ljava/util/List;", "getLinkTicketCTA", "()Lcom/disney/wdpro/ma/orion/compose/models/party/MAPartyLinkTicketDisplayData;", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "orion-compose-models_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class AllNotEligibleScreen implements MAModifyYourPartyScreen {
        public static final int $stable = 8;

        @NotNull
        private final TextWithAccessibility ctaText;

        @Nullable
        private final MAPartyLinkTicketDisplayData linkTicketCTA;

        @NotNull
        private final TextWithAccessibility partyHeader;

        @NotNull
        private final List<MANotEligibleGuestData> partyMembers;

        @NotNull
        private final ProductHeaderData productHeaderData;

        @NotNull
        private final TextWithAccessibility screenTitle;

        public AllNotEligibleScreen(@NotNull TextWithAccessibility textWithAccessibility, @NotNull ProductHeaderData productHeaderData, @NotNull TextWithAccessibility textWithAccessibility2, @NotNull TextWithAccessibility textWithAccessibility3, @NotNull List<MANotEligibleGuestData> list, @Nullable MAPartyLinkTicketDisplayData mAPartyLinkTicketDisplayData) {
            Intrinsics.checkNotNullParameter(textWithAccessibility, "screenTitle");
            Intrinsics.checkNotNullParameter(productHeaderData, "productHeaderData");
            Intrinsics.checkNotNullParameter(textWithAccessibility2, "partyHeader");
            Intrinsics.checkNotNullParameter(textWithAccessibility3, "ctaText");
            Intrinsics.checkNotNullParameter(list, "partyMembers");
            this.screenTitle = textWithAccessibility;
            this.productHeaderData = productHeaderData;
            this.partyHeader = textWithAccessibility2;
            this.ctaText = textWithAccessibility3;
            this.partyMembers = list;
            this.linkTicketCTA = mAPartyLinkTicketDisplayData;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ AllNotEligibleScreen copy$default(AllNotEligibleScreen allNotEligibleScreen, TextWithAccessibility textWithAccessibility, ProductHeaderData productHeaderData, TextWithAccessibility textWithAccessibility2, TextWithAccessibility textWithAccessibility3, List list, MAPartyLinkTicketDisplayData mAPartyLinkTicketDisplayData, int i, Object obj) {
            if ((i & 1) != 0) {
                textWithAccessibility = allNotEligibleScreen.screenTitle;
            }
            if ((i & 2) != 0) {
                productHeaderData = allNotEligibleScreen.productHeaderData;
            }
            if ((i & 4) != 0) {
                textWithAccessibility2 = allNotEligibleScreen.partyHeader;
            }
            if ((i & 8) != 0) {
                textWithAccessibility3 = allNotEligibleScreen.ctaText;
            }
            if ((i & 16) != 0) {
                list = allNotEligibleScreen.partyMembers;
            }
            if ((i & 32) != 0) {
                mAPartyLinkTicketDisplayData = allNotEligibleScreen.linkTicketCTA;
            }
            List list2 = list;
            MAPartyLinkTicketDisplayData mAPartyLinkTicketDisplayData2 = mAPartyLinkTicketDisplayData;
            return allNotEligibleScreen.copy(textWithAccessibility, productHeaderData, textWithAccessibility2, textWithAccessibility3, list2, mAPartyLinkTicketDisplayData2);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final TextWithAccessibility getScreenTitle() {
            return this.screenTitle;
        }

        @NotNull
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final ProductHeaderData getProductHeaderData() {
            return this.productHeaderData;
        }

        @NotNull
        /* JADX INFO: renamed from: component3, reason: from getter */
        public final TextWithAccessibility getPartyHeader() {
            return this.partyHeader;
        }

        @NotNull
        /* JADX INFO: renamed from: component4, reason: from getter */
        public final TextWithAccessibility getCtaText() {
            return this.ctaText;
        }

        @NotNull
        public final List<MANotEligibleGuestData> component5() {
            return this.partyMembers;
        }

        @Nullable
        /* JADX INFO: renamed from: component6, reason: from getter */
        public final MAPartyLinkTicketDisplayData getLinkTicketCTA() {
            return this.linkTicketCTA;
        }

        @NotNull
        public final AllNotEligibleScreen copy(@NotNull TextWithAccessibility screenTitle, @NotNull ProductHeaderData productHeaderData, @NotNull TextWithAccessibility partyHeader, @NotNull TextWithAccessibility ctaText, @NotNull List<MANotEligibleGuestData> partyMembers, @Nullable MAPartyLinkTicketDisplayData linkTicketCTA) {
            Intrinsics.checkNotNullParameter(screenTitle, "screenTitle");
            Intrinsics.checkNotNullParameter(productHeaderData, "productHeaderData");
            Intrinsics.checkNotNullParameter(partyHeader, "partyHeader");
            Intrinsics.checkNotNullParameter(ctaText, "ctaText");
            Intrinsics.checkNotNullParameter(partyMembers, "partyMembers");
            return new AllNotEligibleScreen(screenTitle, productHeaderData, partyHeader, ctaText, partyMembers, linkTicketCTA);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof AllNotEligibleScreen)) {
                return false;
            }
            AllNotEligibleScreen allNotEligibleScreen = (AllNotEligibleScreen) other;
            return Intrinsics.areEqual(this.screenTitle, allNotEligibleScreen.screenTitle) && Intrinsics.areEqual(this.productHeaderData, allNotEligibleScreen.productHeaderData) && Intrinsics.areEqual(this.partyHeader, allNotEligibleScreen.partyHeader) && Intrinsics.areEqual(this.ctaText, allNotEligibleScreen.ctaText) && Intrinsics.areEqual(this.partyMembers, allNotEligibleScreen.partyMembers) && Intrinsics.areEqual(this.linkTicketCTA, allNotEligibleScreen.linkTicketCTA);
        }

        @NotNull
        public final TextWithAccessibility getCtaText() {
            return this.ctaText;
        }

        @Nullable
        public final MAPartyLinkTicketDisplayData getLinkTicketCTA() {
            return this.linkTicketCTA;
        }

        @NotNull
        public final TextWithAccessibility getPartyHeader() {
            return this.partyHeader;
        }

        @NotNull
        public final List<MANotEligibleGuestData> getPartyMembers() {
            return this.partyMembers;
        }

        @NotNull
        public final ProductHeaderData getProductHeaderData() {
            return this.productHeaderData;
        }

        @Override // com.disney.wdpro.ma.orion.compose.models.party.MAModifyYourPartyScreen
        @NotNull
        public TextWithAccessibility getScreenTitle() {
            return this.screenTitle;
        }

        public int hashCode() {
            int iHashCode = ((((((((this.screenTitle.hashCode() * 31) + this.productHeaderData.hashCode()) * 31) + this.partyHeader.hashCode()) * 31) + this.ctaText.hashCode()) * 31) + this.partyMembers.hashCode()) * 31;
            MAPartyLinkTicketDisplayData mAPartyLinkTicketDisplayData = this.linkTicketCTA;
            return iHashCode + (mAPartyLinkTicketDisplayData == null ? 0 : mAPartyLinkTicketDisplayData.hashCode());
        }

        @NotNull
        public String toString() {
            return "AllNotEligibleScreen(screenTitle=" + this.screenTitle + ", productHeaderData=" + this.productHeaderData + ", partyHeader=" + this.partyHeader + ", ctaText=" + this.ctaText + ", partyMembers=" + this.partyMembers + ", linkTicketCTA=" + this.linkTicketCTA + ")";
        }
    }

    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/disney/wdpro/ma/orion/compose/models/party/MAModifyYourPartyScreen$ContentNotYetRetrievedScreen;", "Lcom/disney/wdpro/ma/orion/compose/models/party/MAModifyYourPartyScreen;", "screenTitle", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "<init>", "(Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;)V", "getScreenTitle", "()Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "orion-compose-models_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class ContentNotYetRetrievedScreen implements MAModifyYourPartyScreen {
        public static final int $stable = 8;

        @NotNull
        private final TextWithAccessibility screenTitle;

        /* JADX WARN: Illegal instructions before constructor call */
        public ContentNotYetRetrievedScreen() {
            TextWithAccessibility textWithAccessibility = null;
            this(textWithAccessibility, 1, textWithAccessibility);
        }

        public static /* synthetic */ ContentNotYetRetrievedScreen copy$default(ContentNotYetRetrievedScreen contentNotYetRetrievedScreen, TextWithAccessibility textWithAccessibility, int i, Object obj) {
            if ((i & 1) != 0) {
                textWithAccessibility = contentNotYetRetrievedScreen.screenTitle;
            }
            return contentNotYetRetrievedScreen.copy(textWithAccessibility);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final TextWithAccessibility getScreenTitle() {
            return this.screenTitle;
        }

        @NotNull
        public final ContentNotYetRetrievedScreen copy(@NotNull TextWithAccessibility screenTitle) {
            Intrinsics.checkNotNullParameter(screenTitle, "screenTitle");
            return new ContentNotYetRetrievedScreen(screenTitle);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof ContentNotYetRetrievedScreen) && Intrinsics.areEqual(this.screenTitle, ((ContentNotYetRetrievedScreen) other).screenTitle);
        }

        @Override // com.disney.wdpro.ma.orion.compose.models.party.MAModifyYourPartyScreen
        @NotNull
        public TextWithAccessibility getScreenTitle() {
            return this.screenTitle;
        }

        public int hashCode() {
            return this.screenTitle.hashCode();
        }

        @NotNull
        public String toString() {
            return "ContentNotYetRetrievedScreen(screenTitle=" + this.screenTitle + ")";
        }

        public ContentNotYetRetrievedScreen(@NotNull TextWithAccessibility textWithAccessibility) {
            Intrinsics.checkNotNullParameter(textWithAccessibility, "screenTitle");
            this.screenTitle = textWithAccessibility;
        }

        public /* synthetic */ ContentNotYetRetrievedScreen(TextWithAccessibility textWithAccessibility, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this((i & 1) != 0 ? new TextWithAccessibility("", (String) null, 2, (DefaultConstructorMarker) null) : textWithAccessibility);
        }
    }

    @Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\r\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00030\u0007¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0005HÆ\u0003J\u000f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00030\u0007HÆ\u0003J-\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00030\u0007HÆ\u0001J\u0013\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017HÖ\u0003J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001J\t\u0010\u001a\u001a\u00020\u001bHÖ\u0001R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0017\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00030\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001c"}, d2 = {"Lcom/disney/wdpro/ma/orion/compose/models/party/MAModifyYourPartyScreen$EmptyPartyScreen;", "Lcom/disney/wdpro/ma/orion/compose/models/party/MAModifyYourPartyScreen;", "screenTitle", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "icon", "Lcom/disney/wdpro/ma/support/assets/MAAssetType;", MMEConstants.INAUTHENTICATE_MESSAGES, "", "<init>", "(Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/support/assets/MAAssetType;Ljava/util/List;)V", "getScreenTitle", "()Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "getIcon", "()Lcom/disney/wdpro/ma/support/assets/MAAssetType;", "getMessages", "()Ljava/util/List;", "component1", "component2", "component3", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "orion-compose-models_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class EmptyPartyScreen implements MAModifyYourPartyScreen {
        public static final int $stable = 8;

        @NotNull
        private final MAAssetType icon;

        @NotNull
        private final List<TextWithAccessibility> messages;

        @NotNull
        private final TextWithAccessibility screenTitle;

        public EmptyPartyScreen(@NotNull TextWithAccessibility textWithAccessibility, @NotNull MAAssetType mAAssetType, @NotNull List<TextWithAccessibility> list) {
            Intrinsics.checkNotNullParameter(textWithAccessibility, "screenTitle");
            Intrinsics.checkNotNullParameter(mAAssetType, "icon");
            Intrinsics.checkNotNullParameter(list, MMEConstants.INAUTHENTICATE_MESSAGES);
            this.screenTitle = textWithAccessibility;
            this.icon = mAAssetType;
            this.messages = list;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ EmptyPartyScreen copy$default(EmptyPartyScreen emptyPartyScreen, TextWithAccessibility textWithAccessibility, MAAssetType mAAssetType, List list, int i, Object obj) {
            if ((i & 1) != 0) {
                textWithAccessibility = emptyPartyScreen.screenTitle;
            }
            if ((i & 2) != 0) {
                mAAssetType = emptyPartyScreen.icon;
            }
            if ((i & 4) != 0) {
                list = emptyPartyScreen.messages;
            }
            return emptyPartyScreen.copy(textWithAccessibility, mAAssetType, list);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final TextWithAccessibility getScreenTitle() {
            return this.screenTitle;
        }

        @NotNull
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final MAAssetType getIcon() {
            return this.icon;
        }

        @NotNull
        public final List<TextWithAccessibility> component3() {
            return this.messages;
        }

        @NotNull
        public final EmptyPartyScreen copy(@NotNull TextWithAccessibility screenTitle, @NotNull MAAssetType icon, @NotNull List<TextWithAccessibility> messages) {
            Intrinsics.checkNotNullParameter(screenTitle, "screenTitle");
            Intrinsics.checkNotNullParameter(icon, "icon");
            Intrinsics.checkNotNullParameter(messages, MMEConstants.INAUTHENTICATE_MESSAGES);
            return new EmptyPartyScreen(screenTitle, icon, messages);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof EmptyPartyScreen)) {
                return false;
            }
            EmptyPartyScreen emptyPartyScreen = (EmptyPartyScreen) other;
            return Intrinsics.areEqual(this.screenTitle, emptyPartyScreen.screenTitle) && Intrinsics.areEqual(this.icon, emptyPartyScreen.icon) && Intrinsics.areEqual(this.messages, emptyPartyScreen.messages);
        }

        @NotNull
        public final MAAssetType getIcon() {
            return this.icon;
        }

        @NotNull
        public final List<TextWithAccessibility> getMessages() {
            return this.messages;
        }

        @Override // com.disney.wdpro.ma.orion.compose.models.party.MAModifyYourPartyScreen
        @NotNull
        public TextWithAccessibility getScreenTitle() {
            return this.screenTitle;
        }

        public int hashCode() {
            return (((this.screenTitle.hashCode() * 31) + this.icon.hashCode()) * 31) + this.messages.hashCode();
        }

        @NotNull
        public String toString() {
            return "EmptyPartyScreen(screenTitle=" + this.screenTitle + ", icon=" + this.icon + ", messages=" + this.messages + ")";
        }
    }

    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/disney/wdpro/ma/orion/compose/models/party/MAModifyYourPartyScreen$GuestRetrievalFailedScreen;", "Lcom/disney/wdpro/ma/orion/compose/models/party/MAModifyYourPartyScreen;", "screenTitle", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "<init>", "(Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;)V", "getScreenTitle", "()Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "orion-compose-models_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class GuestRetrievalFailedScreen implements MAModifyYourPartyScreen {
        public static final int $stable = 8;

        @NotNull
        private final TextWithAccessibility screenTitle;

        /* JADX WARN: Illegal instructions before constructor call */
        public GuestRetrievalFailedScreen() {
            TextWithAccessibility textWithAccessibility = null;
            this(textWithAccessibility, 1, textWithAccessibility);
        }

        public static /* synthetic */ GuestRetrievalFailedScreen copy$default(GuestRetrievalFailedScreen guestRetrievalFailedScreen, TextWithAccessibility textWithAccessibility, int i, Object obj) {
            if ((i & 1) != 0) {
                textWithAccessibility = guestRetrievalFailedScreen.screenTitle;
            }
            return guestRetrievalFailedScreen.copy(textWithAccessibility);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final TextWithAccessibility getScreenTitle() {
            return this.screenTitle;
        }

        @NotNull
        public final GuestRetrievalFailedScreen copy(@NotNull TextWithAccessibility screenTitle) {
            Intrinsics.checkNotNullParameter(screenTitle, "screenTitle");
            return new GuestRetrievalFailedScreen(screenTitle);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof GuestRetrievalFailedScreen) && Intrinsics.areEqual(this.screenTitle, ((GuestRetrievalFailedScreen) other).screenTitle);
        }

        @Override // com.disney.wdpro.ma.orion.compose.models.party.MAModifyYourPartyScreen
        @NotNull
        public TextWithAccessibility getScreenTitle() {
            return this.screenTitle;
        }

        public int hashCode() {
            return this.screenTitle.hashCode();
        }

        @NotNull
        public String toString() {
            return "GuestRetrievalFailedScreen(screenTitle=" + this.screenTitle + ")";
        }

        public GuestRetrievalFailedScreen(@NotNull TextWithAccessibility textWithAccessibility) {
            Intrinsics.checkNotNullParameter(textWithAccessibility, "screenTitle");
            this.screenTitle = textWithAccessibility;
        }

        public /* synthetic */ GuestRetrievalFailedScreen(TextWithAccessibility textWithAccessibility, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this((i & 1) != 0 ? new TextWithAccessibility("", (String) null, 2, (DefaultConstructorMarker) null) : textWithAccessibility);
        }
    }

    @Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B?\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00030\b\u0012\b\u0010\t\u001a\u0004\u0018\u00010\n\u0012\u0006\u0010\u000b\u001a\u00020\u0003¢\u0006\u0004\b\f\u0010\rJ\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00030\bHÆ\u0003J\u000b\u0010\u001c\u001a\u0004\u0018\u00010\nHÆ\u0003J\t\u0010\u001d\u001a\u00020\u0003HÆ\u0003JM\u0010\u001e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00032\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00030\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n2\b\b\u0002\u0010\u000b\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u001f\u001a\u00020 2\b\u0010!\u001a\u0004\u0018\u00010\"HÖ\u0003J\t\u0010#\u001a\u00020$HÖ\u0001J\t\u0010%\u001a\u00020&HÖ\u0001R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u000fR\u0017\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00030\b¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0013\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0011\u0010\u000b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u000f¨\u0006'"}, d2 = {"Lcom/disney/wdpro/ma/orion/compose/models/party/MAModifyYourPartyScreen$NoTicketAndPassesScreen;", "Lcom/disney/wdpro/ma/orion/compose/models/party/MAModifyYourPartyScreen;", "screenTitle", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "productHeaderData", "Lcom/disney/wdpro/ma/orion/compose/models/party/ProductHeaderData;", "noPartyHeader", MMEConstants.INAUTHENTICATE_MESSAGES, "", "linkTicketCTA", "Lcom/disney/wdpro/ma/orion/compose/models/party/MAPartyLinkTicketDisplayData;", "ctaText", "<init>", "(Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/orion/compose/models/party/ProductHeaderData;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Ljava/util/List;Lcom/disney/wdpro/ma/orion/compose/models/party/MAPartyLinkTicketDisplayData;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;)V", "getScreenTitle", "()Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "getProductHeaderData", "()Lcom/disney/wdpro/ma/orion/compose/models/party/ProductHeaderData;", "getNoPartyHeader", "getMessages", "()Ljava/util/List;", "getLinkTicketCTA", "()Lcom/disney/wdpro/ma/orion/compose/models/party/MAPartyLinkTicketDisplayData;", "getCtaText", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "orion-compose-models_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class NoTicketAndPassesScreen implements MAModifyYourPartyScreen {
        public static final int $stable = 8;

        @NotNull
        private final TextWithAccessibility ctaText;

        @Nullable
        private final MAPartyLinkTicketDisplayData linkTicketCTA;

        @NotNull
        private final List<TextWithAccessibility> messages;

        @NotNull
        private final TextWithAccessibility noPartyHeader;

        @NotNull
        private final ProductHeaderData productHeaderData;

        @NotNull
        private final TextWithAccessibility screenTitle;

        public NoTicketAndPassesScreen(@NotNull TextWithAccessibility textWithAccessibility, @NotNull ProductHeaderData productHeaderData, @NotNull TextWithAccessibility textWithAccessibility2, @NotNull List<TextWithAccessibility> list, @Nullable MAPartyLinkTicketDisplayData mAPartyLinkTicketDisplayData, @NotNull TextWithAccessibility textWithAccessibility3) {
            Intrinsics.checkNotNullParameter(textWithAccessibility, "screenTitle");
            Intrinsics.checkNotNullParameter(productHeaderData, "productHeaderData");
            Intrinsics.checkNotNullParameter(textWithAccessibility2, "noPartyHeader");
            Intrinsics.checkNotNullParameter(list, MMEConstants.INAUTHENTICATE_MESSAGES);
            Intrinsics.checkNotNullParameter(textWithAccessibility3, "ctaText");
            this.screenTitle = textWithAccessibility;
            this.productHeaderData = productHeaderData;
            this.noPartyHeader = textWithAccessibility2;
            this.messages = list;
            this.linkTicketCTA = mAPartyLinkTicketDisplayData;
            this.ctaText = textWithAccessibility3;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ NoTicketAndPassesScreen copy$default(NoTicketAndPassesScreen noTicketAndPassesScreen, TextWithAccessibility textWithAccessibility, ProductHeaderData productHeaderData, TextWithAccessibility textWithAccessibility2, List list, MAPartyLinkTicketDisplayData mAPartyLinkTicketDisplayData, TextWithAccessibility textWithAccessibility3, int i, Object obj) {
            if ((i & 1) != 0) {
                textWithAccessibility = noTicketAndPassesScreen.screenTitle;
            }
            if ((i & 2) != 0) {
                productHeaderData = noTicketAndPassesScreen.productHeaderData;
            }
            if ((i & 4) != 0) {
                textWithAccessibility2 = noTicketAndPassesScreen.noPartyHeader;
            }
            if ((i & 8) != 0) {
                list = noTicketAndPassesScreen.messages;
            }
            if ((i & 16) != 0) {
                mAPartyLinkTicketDisplayData = noTicketAndPassesScreen.linkTicketCTA;
            }
            if ((i & 32) != 0) {
                textWithAccessibility3 = noTicketAndPassesScreen.ctaText;
            }
            MAPartyLinkTicketDisplayData mAPartyLinkTicketDisplayData2 = mAPartyLinkTicketDisplayData;
            TextWithAccessibility textWithAccessibility4 = textWithAccessibility3;
            return noTicketAndPassesScreen.copy(textWithAccessibility, productHeaderData, textWithAccessibility2, list, mAPartyLinkTicketDisplayData2, textWithAccessibility4);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final TextWithAccessibility getScreenTitle() {
            return this.screenTitle;
        }

        @NotNull
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final ProductHeaderData getProductHeaderData() {
            return this.productHeaderData;
        }

        @NotNull
        /* JADX INFO: renamed from: component3, reason: from getter */
        public final TextWithAccessibility getNoPartyHeader() {
            return this.noPartyHeader;
        }

        @NotNull
        public final List<TextWithAccessibility> component4() {
            return this.messages;
        }

        @Nullable
        /* JADX INFO: renamed from: component5, reason: from getter */
        public final MAPartyLinkTicketDisplayData getLinkTicketCTA() {
            return this.linkTicketCTA;
        }

        @NotNull
        /* JADX INFO: renamed from: component6, reason: from getter */
        public final TextWithAccessibility getCtaText() {
            return this.ctaText;
        }

        @NotNull
        public final NoTicketAndPassesScreen copy(@NotNull TextWithAccessibility screenTitle, @NotNull ProductHeaderData productHeaderData, @NotNull TextWithAccessibility noPartyHeader, @NotNull List<TextWithAccessibility> messages, @Nullable MAPartyLinkTicketDisplayData linkTicketCTA, @NotNull TextWithAccessibility ctaText) {
            Intrinsics.checkNotNullParameter(screenTitle, "screenTitle");
            Intrinsics.checkNotNullParameter(productHeaderData, "productHeaderData");
            Intrinsics.checkNotNullParameter(noPartyHeader, "noPartyHeader");
            Intrinsics.checkNotNullParameter(messages, MMEConstants.INAUTHENTICATE_MESSAGES);
            Intrinsics.checkNotNullParameter(ctaText, "ctaText");
            return new NoTicketAndPassesScreen(screenTitle, productHeaderData, noPartyHeader, messages, linkTicketCTA, ctaText);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof NoTicketAndPassesScreen)) {
                return false;
            }
            NoTicketAndPassesScreen noTicketAndPassesScreen = (NoTicketAndPassesScreen) other;
            return Intrinsics.areEqual(this.screenTitle, noTicketAndPassesScreen.screenTitle) && Intrinsics.areEqual(this.productHeaderData, noTicketAndPassesScreen.productHeaderData) && Intrinsics.areEqual(this.noPartyHeader, noTicketAndPassesScreen.noPartyHeader) && Intrinsics.areEqual(this.messages, noTicketAndPassesScreen.messages) && Intrinsics.areEqual(this.linkTicketCTA, noTicketAndPassesScreen.linkTicketCTA) && Intrinsics.areEqual(this.ctaText, noTicketAndPassesScreen.ctaText);
        }

        @NotNull
        public final TextWithAccessibility getCtaText() {
            return this.ctaText;
        }

        @Nullable
        public final MAPartyLinkTicketDisplayData getLinkTicketCTA() {
            return this.linkTicketCTA;
        }

        @NotNull
        public final List<TextWithAccessibility> getMessages() {
            return this.messages;
        }

        @NotNull
        public final TextWithAccessibility getNoPartyHeader() {
            return this.noPartyHeader;
        }

        @NotNull
        public final ProductHeaderData getProductHeaderData() {
            return this.productHeaderData;
        }

        @Override // com.disney.wdpro.ma.orion.compose.models.party.MAModifyYourPartyScreen
        @NotNull
        public TextWithAccessibility getScreenTitle() {
            return this.screenTitle;
        }

        public int hashCode() {
            int iHashCode = ((((((this.screenTitle.hashCode() * 31) + this.productHeaderData.hashCode()) * 31) + this.noPartyHeader.hashCode()) * 31) + this.messages.hashCode()) * 31;
            MAPartyLinkTicketDisplayData mAPartyLinkTicketDisplayData = this.linkTicketCTA;
            return ((iHashCode + (mAPartyLinkTicketDisplayData == null ? 0 : mAPartyLinkTicketDisplayData.hashCode())) * 31) + this.ctaText.hashCode();
        }

        @NotNull
        public String toString() {
            return "NoTicketAndPassesScreen(screenTitle=" + this.screenTitle + ", productHeaderData=" + this.productHeaderData + ", noPartyHeader=" + this.noPartyHeader + ", messages=" + this.messages + ", linkTicketCTA=" + this.linkTicketCTA + ", ctaText=" + this.ctaText + ")";
        }
    }

    @Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b#\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B{\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u0003\u0012\u0006\u0010\u000b\u001a\u00020\f\u0012\u0006\u0010\r\u001a\u00020\u000e\u0012\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00110\u0010\u0012\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\u0010\u0012\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00140\u0010\u0012\b\u0010\u0015\u001a\u0004\u0018\u00010\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\t\u0010,\u001a\u00020\u0003HÆ\u0003J\t\u0010-\u001a\u00020\u0005HÆ\u0003J\t\u0010.\u001a\u00020\u0003HÆ\u0003J\t\u0010/\u001a\u00020\u0003HÆ\u0003J\t\u00100\u001a\u00020\tHÆ\u0003J\t\u00101\u001a\u00020\u0003HÆ\u0003J\t\u00102\u001a\u00020\fHÆ\u0003J\t\u00103\u001a\u00020\u000eHÆ\u0003J\u000f\u00104\u001a\b\u0012\u0004\u0012\u00020\u00110\u0010HÆ\u0003J\u000f\u00105\u001a\b\u0012\u0004\u0012\u00020\u00110\u0010HÆ\u0003J\u000f\u00106\u001a\b\u0012\u0004\u0012\u00020\u00140\u0010HÆ\u0003J\u000b\u00107\u001a\u0004\u0018\u00010\u0016HÆ\u0003J\u0095\u0001\u00108\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u00032\b\b\u0002\u0010\u000b\u001a\u00020\f2\b\b\u0002\u0010\r\u001a\u00020\u000e2\u000e\b\u0002\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00110\u00102\u000e\b\u0002\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\u00102\u000e\b\u0002\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00140\u00102\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u0016HÆ\u0001J\u0013\u00109\u001a\u00020:2\b\u0010;\u001a\u0004\u0018\u00010<HÖ\u0003J\t\u0010=\u001a\u00020>HÖ\u0001J\t\u0010?\u001a\u00020@HÖ\u0001R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001aR\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001aR\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010 R\u0011\u0010\n\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\u001aR\u0011\u0010\u000b\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010#R\u0011\u0010\r\u001a\u00020\u000e¢\u0006\b\n\u0000\u001a\u0004\b$\u0010%R\u0017\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00110\u0010¢\u0006\b\n\u0000\u001a\u0004\b&\u0010'R\u0017\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\u0010¢\u0006\b\n\u0000\u001a\u0004\b(\u0010'R\u0017\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00140\u0010¢\u0006\b\n\u0000\u001a\u0004\b)\u0010'R\u0013\u0010\u0015\u001a\u0004\u0018\u00010\u0016¢\u0006\b\n\u0000\u001a\u0004\b*\u0010+¨\u0006A"}, d2 = {"Lcom/disney/wdpro/ma/orion/compose/models/party/MAModifyYourPartyScreen$PartySelectionScreen;", "Lcom/disney/wdpro/ma/orion/compose/models/party/MAModifyYourPartyScreen;", "screenTitle", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "productHeaderData", "Lcom/disney/wdpro/ma/orion/compose/models/party/ProductHeaderData;", "selectedHeader", "notSelectedHeader", "notSelectedHeaderAnimationSpec", "Lcom/disney/wdpro/ma/orion/compose/models/party/MAHeaderAnimationSpec;", "notEligibleHeader", "selectAllData", "Lcom/disney/wdpro/ma/orion/compose/models/party/MACheckboxWithLabelData;", "ctaData", "Lcom/disney/wdpro/ma/orion/compose/models/party/MAPartyCTAData;", "selectedPartyMembers", "", "Lcom/disney/wdpro/ma/orion/compose/models/party/MAEligibleGuestData;", "notSelectedPartyMembers", "notEligiblePartyMembers", "Lcom/disney/wdpro/ma/orion/compose/models/party/MANotEligibleGuestData;", "linkTicketCTA", "Lcom/disney/wdpro/ma/orion/compose/models/party/MAPartyLinkTicketDisplayData;", "<init>", "(Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/orion/compose/models/party/ProductHeaderData;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/orion/compose/models/party/MAHeaderAnimationSpec;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/orion/compose/models/party/MACheckboxWithLabelData;Lcom/disney/wdpro/ma/orion/compose/models/party/MAPartyCTAData;Ljava/util/List;Ljava/util/List;Ljava/util/List;Lcom/disney/wdpro/ma/orion/compose/models/party/MAPartyLinkTicketDisplayData;)V", "getScreenTitle", "()Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "getProductHeaderData", "()Lcom/disney/wdpro/ma/orion/compose/models/party/ProductHeaderData;", "getSelectedHeader", "getNotSelectedHeader", "getNotSelectedHeaderAnimationSpec", "()Lcom/disney/wdpro/ma/orion/compose/models/party/MAHeaderAnimationSpec;", "getNotEligibleHeader", "getSelectAllData", "()Lcom/disney/wdpro/ma/orion/compose/models/party/MACheckboxWithLabelData;", "getCtaData", "()Lcom/disney/wdpro/ma/orion/compose/models/party/MAPartyCTAData;", "getSelectedPartyMembers", "()Ljava/util/List;", "getNotSelectedPartyMembers", "getNotEligiblePartyMembers", "getLinkTicketCTA", "()Lcom/disney/wdpro/ma/orion/compose/models/party/MAPartyLinkTicketDisplayData;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "orion-compose-models_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class PartySelectionScreen implements MAModifyYourPartyScreen {
        public static final int $stable = 8;

        @NotNull
        private final MAPartyCTAData ctaData;

        @Nullable
        private final MAPartyLinkTicketDisplayData linkTicketCTA;

        @NotNull
        private final TextWithAccessibility notEligibleHeader;

        @NotNull
        private final List<MANotEligibleGuestData> notEligiblePartyMembers;

        @NotNull
        private final TextWithAccessibility notSelectedHeader;

        @NotNull
        private final MAHeaderAnimationSpec notSelectedHeaderAnimationSpec;

        @NotNull
        private final List<MAEligibleGuestData> notSelectedPartyMembers;

        @NotNull
        private final ProductHeaderData productHeaderData;

        @NotNull
        private final TextWithAccessibility screenTitle;

        @NotNull
        private final MACheckboxWithLabelData selectAllData;

        @NotNull
        private final TextWithAccessibility selectedHeader;

        @NotNull
        private final List<MAEligibleGuestData> selectedPartyMembers;

        public PartySelectionScreen(@NotNull TextWithAccessibility textWithAccessibility, @NotNull ProductHeaderData productHeaderData, @NotNull TextWithAccessibility textWithAccessibility2, @NotNull TextWithAccessibility textWithAccessibility3, @NotNull MAHeaderAnimationSpec mAHeaderAnimationSpec, @NotNull TextWithAccessibility textWithAccessibility4, @NotNull MACheckboxWithLabelData mACheckboxWithLabelData, @NotNull MAPartyCTAData mAPartyCTAData, @NotNull List<MAEligibleGuestData> list, @NotNull List<MAEligibleGuestData> list2, @NotNull List<MANotEligibleGuestData> list3, @Nullable MAPartyLinkTicketDisplayData mAPartyLinkTicketDisplayData) {
            Intrinsics.checkNotNullParameter(textWithAccessibility, "screenTitle");
            Intrinsics.checkNotNullParameter(productHeaderData, "productHeaderData");
            Intrinsics.checkNotNullParameter(textWithAccessibility2, "selectedHeader");
            Intrinsics.checkNotNullParameter(textWithAccessibility3, "notSelectedHeader");
            Intrinsics.checkNotNullParameter(mAHeaderAnimationSpec, "notSelectedHeaderAnimationSpec");
            Intrinsics.checkNotNullParameter(textWithAccessibility4, "notEligibleHeader");
            Intrinsics.checkNotNullParameter(mACheckboxWithLabelData, "selectAllData");
            Intrinsics.checkNotNullParameter(mAPartyCTAData, "ctaData");
            Intrinsics.checkNotNullParameter(list, "selectedPartyMembers");
            Intrinsics.checkNotNullParameter(list2, "notSelectedPartyMembers");
            Intrinsics.checkNotNullParameter(list3, "notEligiblePartyMembers");
            this.screenTitle = textWithAccessibility;
            this.productHeaderData = productHeaderData;
            this.selectedHeader = textWithAccessibility2;
            this.notSelectedHeader = textWithAccessibility3;
            this.notSelectedHeaderAnimationSpec = mAHeaderAnimationSpec;
            this.notEligibleHeader = textWithAccessibility4;
            this.selectAllData = mACheckboxWithLabelData;
            this.ctaData = mAPartyCTAData;
            this.selectedPartyMembers = list;
            this.notSelectedPartyMembers = list2;
            this.notEligiblePartyMembers = list3;
            this.linkTicketCTA = mAPartyLinkTicketDisplayData;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ PartySelectionScreen copy$default(PartySelectionScreen partySelectionScreen, TextWithAccessibility textWithAccessibility, ProductHeaderData productHeaderData, TextWithAccessibility textWithAccessibility2, TextWithAccessibility textWithAccessibility3, MAHeaderAnimationSpec mAHeaderAnimationSpec, TextWithAccessibility textWithAccessibility4, MACheckboxWithLabelData mACheckboxWithLabelData, MAPartyCTAData mAPartyCTAData, List list, List list2, List list3, MAPartyLinkTicketDisplayData mAPartyLinkTicketDisplayData, int i, Object obj) {
            if ((i & 1) != 0) {
                textWithAccessibility = partySelectionScreen.screenTitle;
            }
            if ((i & 2) != 0) {
                productHeaderData = partySelectionScreen.productHeaderData;
            }
            if ((i & 4) != 0) {
                textWithAccessibility2 = partySelectionScreen.selectedHeader;
            }
            if ((i & 8) != 0) {
                textWithAccessibility3 = partySelectionScreen.notSelectedHeader;
            }
            if ((i & 16) != 0) {
                mAHeaderAnimationSpec = partySelectionScreen.notSelectedHeaderAnimationSpec;
            }
            if ((i & 32) != 0) {
                textWithAccessibility4 = partySelectionScreen.notEligibleHeader;
            }
            if ((i & 64) != 0) {
                mACheckboxWithLabelData = partySelectionScreen.selectAllData;
            }
            if ((i & Gestures.TYPE_LONG_PRESS) != 0) {
                mAPartyCTAData = partySelectionScreen.ctaData;
            }
            if ((i & 256) != 0) {
                list = partySelectionScreen.selectedPartyMembers;
            }
            if ((i & 512) != 0) {
                list2 = partySelectionScreen.notSelectedPartyMembers;
            }
            if ((i & Defaults.RESPONSE_BODY_LIMIT) != 0) {
                list3 = partySelectionScreen.notEligiblePartyMembers;
            }
            if ((i & 2048) != 0) {
                mAPartyLinkTicketDisplayData = partySelectionScreen.linkTicketCTA;
            }
            List list4 = list3;
            MAPartyLinkTicketDisplayData mAPartyLinkTicketDisplayData2 = mAPartyLinkTicketDisplayData;
            List list5 = list;
            List list6 = list2;
            MACheckboxWithLabelData mACheckboxWithLabelData2 = mACheckboxWithLabelData;
            MAPartyCTAData mAPartyCTAData2 = mAPartyCTAData;
            MAHeaderAnimationSpec mAHeaderAnimationSpec2 = mAHeaderAnimationSpec;
            TextWithAccessibility textWithAccessibility5 = textWithAccessibility4;
            return partySelectionScreen.copy(textWithAccessibility, productHeaderData, textWithAccessibility2, textWithAccessibility3, mAHeaderAnimationSpec2, textWithAccessibility5, mACheckboxWithLabelData2, mAPartyCTAData2, list5, list6, list4, mAPartyLinkTicketDisplayData2);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final TextWithAccessibility getScreenTitle() {
            return this.screenTitle;
        }

        @NotNull
        public final List<MAEligibleGuestData> component10() {
            return this.notSelectedPartyMembers;
        }

        @NotNull
        public final List<MANotEligibleGuestData> component11() {
            return this.notEligiblePartyMembers;
        }

        @Nullable
        /* JADX INFO: renamed from: component12, reason: from getter */
        public final MAPartyLinkTicketDisplayData getLinkTicketCTA() {
            return this.linkTicketCTA;
        }

        @NotNull
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final ProductHeaderData getProductHeaderData() {
            return this.productHeaderData;
        }

        @NotNull
        /* JADX INFO: renamed from: component3, reason: from getter */
        public final TextWithAccessibility getSelectedHeader() {
            return this.selectedHeader;
        }

        @NotNull
        /* JADX INFO: renamed from: component4, reason: from getter */
        public final TextWithAccessibility getNotSelectedHeader() {
            return this.notSelectedHeader;
        }

        @NotNull
        /* JADX INFO: renamed from: component5, reason: from getter */
        public final MAHeaderAnimationSpec getNotSelectedHeaderAnimationSpec() {
            return this.notSelectedHeaderAnimationSpec;
        }

        @NotNull
        /* JADX INFO: renamed from: component6, reason: from getter */
        public final TextWithAccessibility getNotEligibleHeader() {
            return this.notEligibleHeader;
        }

        @NotNull
        /* JADX INFO: renamed from: component7, reason: from getter */
        public final MACheckboxWithLabelData getSelectAllData() {
            return this.selectAllData;
        }

        @NotNull
        /* JADX INFO: renamed from: component8, reason: from getter */
        public final MAPartyCTAData getCtaData() {
            return this.ctaData;
        }

        @NotNull
        public final List<MAEligibleGuestData> component9() {
            return this.selectedPartyMembers;
        }

        @NotNull
        public final PartySelectionScreen copy(@NotNull TextWithAccessibility screenTitle, @NotNull ProductHeaderData productHeaderData, @NotNull TextWithAccessibility selectedHeader, @NotNull TextWithAccessibility notSelectedHeader, @NotNull MAHeaderAnimationSpec notSelectedHeaderAnimationSpec, @NotNull TextWithAccessibility notEligibleHeader, @NotNull MACheckboxWithLabelData selectAllData, @NotNull MAPartyCTAData ctaData, @NotNull List<MAEligibleGuestData> selectedPartyMembers, @NotNull List<MAEligibleGuestData> notSelectedPartyMembers, @NotNull List<MANotEligibleGuestData> notEligiblePartyMembers, @Nullable MAPartyLinkTicketDisplayData linkTicketCTA) {
            Intrinsics.checkNotNullParameter(screenTitle, "screenTitle");
            Intrinsics.checkNotNullParameter(productHeaderData, "productHeaderData");
            Intrinsics.checkNotNullParameter(selectedHeader, "selectedHeader");
            Intrinsics.checkNotNullParameter(notSelectedHeader, "notSelectedHeader");
            Intrinsics.checkNotNullParameter(notSelectedHeaderAnimationSpec, "notSelectedHeaderAnimationSpec");
            Intrinsics.checkNotNullParameter(notEligibleHeader, "notEligibleHeader");
            Intrinsics.checkNotNullParameter(selectAllData, "selectAllData");
            Intrinsics.checkNotNullParameter(ctaData, "ctaData");
            Intrinsics.checkNotNullParameter(selectedPartyMembers, "selectedPartyMembers");
            Intrinsics.checkNotNullParameter(notSelectedPartyMembers, "notSelectedPartyMembers");
            Intrinsics.checkNotNullParameter(notEligiblePartyMembers, "notEligiblePartyMembers");
            return new PartySelectionScreen(screenTitle, productHeaderData, selectedHeader, notSelectedHeader, notSelectedHeaderAnimationSpec, notEligibleHeader, selectAllData, ctaData, selectedPartyMembers, notSelectedPartyMembers, notEligiblePartyMembers, linkTicketCTA);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof PartySelectionScreen)) {
                return false;
            }
            PartySelectionScreen partySelectionScreen = (PartySelectionScreen) other;
            return Intrinsics.areEqual(this.screenTitle, partySelectionScreen.screenTitle) && Intrinsics.areEqual(this.productHeaderData, partySelectionScreen.productHeaderData) && Intrinsics.areEqual(this.selectedHeader, partySelectionScreen.selectedHeader) && Intrinsics.areEqual(this.notSelectedHeader, partySelectionScreen.notSelectedHeader) && Intrinsics.areEqual(this.notSelectedHeaderAnimationSpec, partySelectionScreen.notSelectedHeaderAnimationSpec) && Intrinsics.areEqual(this.notEligibleHeader, partySelectionScreen.notEligibleHeader) && Intrinsics.areEqual(this.selectAllData, partySelectionScreen.selectAllData) && Intrinsics.areEqual(this.ctaData, partySelectionScreen.ctaData) && Intrinsics.areEqual(this.selectedPartyMembers, partySelectionScreen.selectedPartyMembers) && Intrinsics.areEqual(this.notSelectedPartyMembers, partySelectionScreen.notSelectedPartyMembers) && Intrinsics.areEqual(this.notEligiblePartyMembers, partySelectionScreen.notEligiblePartyMembers) && Intrinsics.areEqual(this.linkTicketCTA, partySelectionScreen.linkTicketCTA);
        }

        @NotNull
        public final MAPartyCTAData getCtaData() {
            return this.ctaData;
        }

        @Nullable
        public final MAPartyLinkTicketDisplayData getLinkTicketCTA() {
            return this.linkTicketCTA;
        }

        @NotNull
        public final TextWithAccessibility getNotEligibleHeader() {
            return this.notEligibleHeader;
        }

        @NotNull
        public final List<MANotEligibleGuestData> getNotEligiblePartyMembers() {
            return this.notEligiblePartyMembers;
        }

        @NotNull
        public final TextWithAccessibility getNotSelectedHeader() {
            return this.notSelectedHeader;
        }

        @NotNull
        public final MAHeaderAnimationSpec getNotSelectedHeaderAnimationSpec() {
            return this.notSelectedHeaderAnimationSpec;
        }

        @NotNull
        public final List<MAEligibleGuestData> getNotSelectedPartyMembers() {
            return this.notSelectedPartyMembers;
        }

        @NotNull
        public final ProductHeaderData getProductHeaderData() {
            return this.productHeaderData;
        }

        @Override // com.disney.wdpro.ma.orion.compose.models.party.MAModifyYourPartyScreen
        @NotNull
        public TextWithAccessibility getScreenTitle() {
            return this.screenTitle;
        }

        @NotNull
        public final MACheckboxWithLabelData getSelectAllData() {
            return this.selectAllData;
        }

        @NotNull
        public final TextWithAccessibility getSelectedHeader() {
            return this.selectedHeader;
        }

        @NotNull
        public final List<MAEligibleGuestData> getSelectedPartyMembers() {
            return this.selectedPartyMembers;
        }

        public int hashCode() {
            int iHashCode = ((((((((((((((((((((this.screenTitle.hashCode() * 31) + this.productHeaderData.hashCode()) * 31) + this.selectedHeader.hashCode()) * 31) + this.notSelectedHeader.hashCode()) * 31) + this.notSelectedHeaderAnimationSpec.hashCode()) * 31) + this.notEligibleHeader.hashCode()) * 31) + this.selectAllData.hashCode()) * 31) + this.ctaData.hashCode()) * 31) + this.selectedPartyMembers.hashCode()) * 31) + this.notSelectedPartyMembers.hashCode()) * 31) + this.notEligiblePartyMembers.hashCode()) * 31;
            MAPartyLinkTicketDisplayData mAPartyLinkTicketDisplayData = this.linkTicketCTA;
            return iHashCode + (mAPartyLinkTicketDisplayData == null ? 0 : mAPartyLinkTicketDisplayData.hashCode());
        }

        @NotNull
        public String toString() {
            return "PartySelectionScreen(screenTitle=" + this.screenTitle + ", productHeaderData=" + this.productHeaderData + ", selectedHeader=" + this.selectedHeader + ", notSelectedHeader=" + this.notSelectedHeader + ", notSelectedHeaderAnimationSpec=" + this.notSelectedHeaderAnimationSpec + ", notEligibleHeader=" + this.notEligibleHeader + ", selectAllData=" + this.selectAllData + ", ctaData=" + this.ctaData + ", selectedPartyMembers=" + this.selectedPartyMembers + ", notSelectedPartyMembers=" + this.notSelectedPartyMembers + ", notEligiblePartyMembers=" + this.notEligiblePartyMembers + ", linkTicketCTA=" + this.linkTicketCTA + ")";
        }
    }

    @NotNull
    TextWithAccessibility getScreenTitle();

    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B!\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0003¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J'\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\n¨\u0006\u001a"}, d2 = {"Lcom/disney/wdpro/ma/orion/compose/models/party/MAModifyYourPartyScreen$LoadingScreen;", "Lcom/disney/wdpro/ma/orion/compose/models/party/MAModifyYourPartyScreen;", "screenTitle", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "assetType", "Lcom/disney/wdpro/ma/support/assets/MAAssetType;", ComposeSessionReplayConstants.HtmlElements.INPUT_TYPE_TEXT, "<init>", "(Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/support/assets/MAAssetType;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;)V", "getScreenTitle", "()Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "getAssetType", "()Lcom/disney/wdpro/ma/support/assets/MAAssetType;", "getText", "component1", "component2", "component3", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "orion-compose-models_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class LoadingScreen implements MAModifyYourPartyScreen {
        public static final int $stable = 8;

        @NotNull
        private final MAAssetType assetType;

        @NotNull
        private final TextWithAccessibility screenTitle;

        @NotNull
        private final TextWithAccessibility text;

        public LoadingScreen(@NotNull TextWithAccessibility textWithAccessibility, @NotNull MAAssetType mAAssetType, @NotNull TextWithAccessibility textWithAccessibility2) {
            Intrinsics.checkNotNullParameter(textWithAccessibility, "screenTitle");
            Intrinsics.checkNotNullParameter(mAAssetType, "assetType");
            Intrinsics.checkNotNullParameter(textWithAccessibility2, ComposeSessionReplayConstants.HtmlElements.INPUT_TYPE_TEXT);
            this.screenTitle = textWithAccessibility;
            this.assetType = mAAssetType;
            this.text = textWithAccessibility2;
        }

        public static /* synthetic */ LoadingScreen copy$default(LoadingScreen loadingScreen, TextWithAccessibility textWithAccessibility, MAAssetType mAAssetType, TextWithAccessibility textWithAccessibility2, int i, Object obj) {
            if ((i & 1) != 0) {
                textWithAccessibility = loadingScreen.screenTitle;
            }
            if ((i & 2) != 0) {
                mAAssetType = loadingScreen.assetType;
            }
            if ((i & 4) != 0) {
                textWithAccessibility2 = loadingScreen.text;
            }
            return loadingScreen.copy(textWithAccessibility, mAAssetType, textWithAccessibility2);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final TextWithAccessibility getScreenTitle() {
            return this.screenTitle;
        }

        @NotNull
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final MAAssetType getAssetType() {
            return this.assetType;
        }

        @NotNull
        /* JADX INFO: renamed from: component3, reason: from getter */
        public final TextWithAccessibility getText() {
            return this.text;
        }

        @NotNull
        public final LoadingScreen copy(@NotNull TextWithAccessibility screenTitle, @NotNull MAAssetType assetType, @NotNull TextWithAccessibility text) {
            Intrinsics.checkNotNullParameter(screenTitle, "screenTitle");
            Intrinsics.checkNotNullParameter(assetType, "assetType");
            Intrinsics.checkNotNullParameter(text, ComposeSessionReplayConstants.HtmlElements.INPUT_TYPE_TEXT);
            return new LoadingScreen(screenTitle, assetType, text);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof LoadingScreen)) {
                return false;
            }
            LoadingScreen loadingScreen = (LoadingScreen) other;
            return Intrinsics.areEqual(this.screenTitle, loadingScreen.screenTitle) && Intrinsics.areEqual(this.assetType, loadingScreen.assetType) && Intrinsics.areEqual(this.text, loadingScreen.text);
        }

        @NotNull
        public final MAAssetType getAssetType() {
            return this.assetType;
        }

        @Override // com.disney.wdpro.ma.orion.compose.models.party.MAModifyYourPartyScreen
        @NotNull
        public TextWithAccessibility getScreenTitle() {
            return this.screenTitle;
        }

        @NotNull
        public final TextWithAccessibility getText() {
            return this.text;
        }

        public int hashCode() {
            return (((this.screenTitle.hashCode() * 31) + this.assetType.hashCode()) * 31) + this.text.hashCode();
        }

        @NotNull
        public String toString() {
            return "LoadingScreen(screenTitle=" + this.screenTitle + ", assetType=" + this.assetType + ", text=" + this.text + ")";
        }

        public /* synthetic */ LoadingScreen(TextWithAccessibility textWithAccessibility, MAAssetType mAAssetType, TextWithAccessibility textWithAccessibility2, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this((i & 1) != 0 ? new TextWithAccessibility("", (String) null, 2, (DefaultConstructorMarker) null) : textWithAccessibility, mAAssetType, textWithAccessibility2);
        }
    }
}
