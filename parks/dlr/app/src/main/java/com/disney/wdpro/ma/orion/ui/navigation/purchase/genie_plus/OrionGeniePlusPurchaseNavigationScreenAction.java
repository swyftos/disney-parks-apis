package com.disney.wdpro.ma.orion.ui.navigation.purchase.genie_plus;

import android.os.Parcel;
import android.os.Parcelable;
import com.disney.wdpro.ma.orion.domain.repositories.guest.model.OrionSegment;
import com.disney.wdpro.ma.orion.domain.repositories.model.common.OrionProductType;
import com.disney.wdpro.ma.orion.domain.repositories.model.common.OrionUserEligibility;
import com.disney.wdpro.ma.orion.ui.booking.flex.OrionFlexBookingFlowConfig;
import com.disney.wdpro.ma.orion.ui.common.deeplinks.OrionDeepLinkConstants;
import com.disney.wdpro.ma.orion.ui.common.models.OrionGuestModel;
import com.disney.wdpro.ma.orion.ui.pricing_segments.adapter.delegates.models.MAPricingSegmentsSectionData;
import com.disney.wdpro.ma.support.navigation.ScreenAction;
import com.disney.wdpro.opp.dine.data.services.util.ServicesConstants;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u00012\u00020\u0002:\u000b\u0005\u0006\u0007\b\t\n\u000b\f\r\u000e\u000fB\t\b\u0004¢\u0006\u0004\b\u0003\u0010\u0004\u0082\u0001\u000b\u0010\u0011\u0012\u0013\u0014\u0015\u0016\u0017\u0018\u0019\u001a¨\u0006\u001b"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/navigation/purchase/genie_plus/OrionGeniePlusPurchaseNavigationScreenAction;", "Lcom/disney/wdpro/ma/support/navigation/ScreenAction;", "Landroid/os/Parcelable;", "<init>", "()V", "RoutingAction", "HasNotSeenUpsell", "ViewedIntroAction", "UserIsEligibleButNotOnboardedAction", "UserIsIneligibleAction", "UserIsEligibleOnboardedNoGeniePlusAction", "UserIsEligibleOnboardedSomeGeniePlusAction", "PartySelectedWithoutGeniePlusAction", "PartySelectedWithGeniePlusAction", "PartySelectedWithMultiplePricingSegments", "PricingSegmentSelectedAction", "Lcom/disney/wdpro/ma/orion/ui/navigation/purchase/genie_plus/OrionGeniePlusPurchaseNavigationScreenAction$HasNotSeenUpsell;", "Lcom/disney/wdpro/ma/orion/ui/navigation/purchase/genie_plus/OrionGeniePlusPurchaseNavigationScreenAction$PartySelectedWithGeniePlusAction;", "Lcom/disney/wdpro/ma/orion/ui/navigation/purchase/genie_plus/OrionGeniePlusPurchaseNavigationScreenAction$PartySelectedWithMultiplePricingSegments;", "Lcom/disney/wdpro/ma/orion/ui/navigation/purchase/genie_plus/OrionGeniePlusPurchaseNavigationScreenAction$PartySelectedWithoutGeniePlusAction;", "Lcom/disney/wdpro/ma/orion/ui/navigation/purchase/genie_plus/OrionGeniePlusPurchaseNavigationScreenAction$PricingSegmentSelectedAction;", "Lcom/disney/wdpro/ma/orion/ui/navigation/purchase/genie_plus/OrionGeniePlusPurchaseNavigationScreenAction$RoutingAction;", "Lcom/disney/wdpro/ma/orion/ui/navigation/purchase/genie_plus/OrionGeniePlusPurchaseNavigationScreenAction$UserIsEligibleButNotOnboardedAction;", "Lcom/disney/wdpro/ma/orion/ui/navigation/purchase/genie_plus/OrionGeniePlusPurchaseNavigationScreenAction$UserIsEligibleOnboardedNoGeniePlusAction;", "Lcom/disney/wdpro/ma/orion/ui/navigation/purchase/genie_plus/OrionGeniePlusPurchaseNavigationScreenAction$UserIsEligibleOnboardedSomeGeniePlusAction;", "Lcom/disney/wdpro/ma/orion/ui/navigation/purchase/genie_plus/OrionGeniePlusPurchaseNavigationScreenAction$UserIsIneligibleAction;", "Lcom/disney/wdpro/ma/orion/ui/navigation/purchase/genie_plus/OrionGeniePlusPurchaseNavigationScreenAction$ViewedIntroAction;", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public abstract class OrionGeniePlusPurchaseNavigationScreenAction implements ScreenAction, Parcelable {
    public static final int $stable = 0;

    @Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001BG\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\t\u001a\u00020\u0007\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u000f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0007HÆ\u0003J\u000b\u0010\u001b\u001a\u0004\u0018\u00010\u0004HÆ\u0003J\t\u0010\u001c\u001a\u00020\u0007HÆ\u0003J\u000b\u0010\u001d\u001a\u0004\u0018\u00010\u000bHÆ\u0003JU\u0010\u001e\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00042\b\b\u0002\u0010\t\u001a\u00020\u00072\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000bHÆ\u0001J\u0006\u0010\u001f\u001a\u00020 J\u0013\u0010!\u001a\u00020\u00072\b\u0010\"\u001a\u0004\u0018\u00010#HÖ\u0003J\t\u0010$\u001a\u00020 HÖ\u0001J\t\u0010%\u001a\u00020\u0004HÖ\u0001J\u0016\u0010&\u001a\u00020'2\u0006\u0010(\u001a\u00020)2\u0006\u0010*\u001a\u00020 R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000fR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\t\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0012R\u0013\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017¨\u0006+"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/navigation/purchase/genie_plus/OrionGeniePlusPurchaseNavigationScreenAction$HasNotSeenUpsell;", "Lcom/disney/wdpro/ma/orion/ui/navigation/purchase/genie_plus/OrionGeniePlusPurchaseNavigationScreenAction;", "onboardedIds", "", "", "needsGeniePlusIds", OrionDeepLinkConstants.HAS_SEEN_INTRO_KEY, "", OrionDeepLinkConstants.COMPLETION_DEEP_LINK_KEY, OrionDeepLinkConstants.SHOW_CLOSE_ICON_KEY, "flexBookingFlowConfig", "Lcom/disney/wdpro/ma/orion/ui/booking/flex/OrionFlexBookingFlowConfig;", "<init>", "(Ljava/util/List;Ljava/util/List;ZLjava/lang/String;ZLcom/disney/wdpro/ma/orion/ui/booking/flex/OrionFlexBookingFlowConfig;)V", "getOnboardedIds", "()Ljava/util/List;", "getNeedsGeniePlusIds", "getHasSeenIntro", "()Z", "getCompletionDeepLink", "()Ljava/lang/String;", "getShowCloseIcon", "getFlexBookingFlowConfig", "()Lcom/disney/wdpro/ma/orion/ui/booking/flex/OrionFlexBookingFlowConfig;", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "describeContents", "", "equals", "other", "", "hashCode", "toString", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class HasNotSeenUpsell extends OrionGeniePlusPurchaseNavigationScreenAction {
        public static final int $stable = 8;

        @NotNull
        public static final Parcelable.Creator<HasNotSeenUpsell> CREATOR = new Creator();

        @Nullable
        private final String completionDeepLink;

        @Nullable
        private final OrionFlexBookingFlowConfig flexBookingFlowConfig;
        private final boolean hasSeenIntro;

        @NotNull
        private final List<String> needsGeniePlusIds;

        @NotNull
        private final List<String> onboardedIds;
        private final boolean showCloseIcon;

        @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
        public static final class Creator implements Parcelable.Creator<HasNotSeenUpsell> {
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final HasNotSeenUpsell createFromParcel(Parcel parcel) {
                boolean z;
                Intrinsics.checkNotNullParameter(parcel, "parcel");
                ArrayList<String> arrayListCreateStringArrayList = parcel.createStringArrayList();
                ArrayList<String> arrayListCreateStringArrayList2 = parcel.createStringArrayList();
                boolean z2 = false;
                if (parcel.readInt() != 0) {
                    z2 = true;
                    z = true;
                } else {
                    z = true;
                }
                String string = parcel.readString();
                if (parcel.readInt() == 0) {
                    z = false;
                }
                return new HasNotSeenUpsell(arrayListCreateStringArrayList, arrayListCreateStringArrayList2, z2, string, z, parcel.readInt() == 0 ? null : OrionFlexBookingFlowConfig.CREATOR.createFromParcel(parcel));
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final HasNotSeenUpsell[] newArray(int i) {
                return new HasNotSeenUpsell[i];
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public HasNotSeenUpsell(@NotNull List<String> list, @NotNull List<String> list2, boolean z, @Nullable String str, boolean z2, @Nullable OrionFlexBookingFlowConfig orionFlexBookingFlowConfig) {
            super(null);
            Intrinsics.checkNotNullParameter(list, "onboardedIds");
            Intrinsics.checkNotNullParameter(list2, "needsGeniePlusIds");
            this.onboardedIds = list;
            this.needsGeniePlusIds = list2;
            this.hasSeenIntro = z;
            this.completionDeepLink = str;
            this.showCloseIcon = z2;
            this.flexBookingFlowConfig = orionFlexBookingFlowConfig;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ HasNotSeenUpsell copy$default(HasNotSeenUpsell hasNotSeenUpsell, List list, List list2, boolean z, String str, boolean z2, OrionFlexBookingFlowConfig orionFlexBookingFlowConfig, int i, Object obj) {
            if ((i & 1) != 0) {
                list = hasNotSeenUpsell.onboardedIds;
            }
            if ((i & 2) != 0) {
                list2 = hasNotSeenUpsell.needsGeniePlusIds;
            }
            if ((i & 4) != 0) {
                z = hasNotSeenUpsell.hasSeenIntro;
            }
            if ((i & 8) != 0) {
                str = hasNotSeenUpsell.completionDeepLink;
            }
            if ((i & 16) != 0) {
                z2 = hasNotSeenUpsell.showCloseIcon;
            }
            if ((i & 32) != 0) {
                orionFlexBookingFlowConfig = hasNotSeenUpsell.flexBookingFlowConfig;
            }
            boolean z3 = z2;
            OrionFlexBookingFlowConfig orionFlexBookingFlowConfig2 = orionFlexBookingFlowConfig;
            return hasNotSeenUpsell.copy(list, list2, z, str, z3, orionFlexBookingFlowConfig2);
        }

        @NotNull
        public final List<String> component1() {
            return this.onboardedIds;
        }

        @NotNull
        public final List<String> component2() {
            return this.needsGeniePlusIds;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final boolean getHasSeenIntro() {
            return this.hasSeenIntro;
        }

        @Nullable
        /* JADX INFO: renamed from: component4, reason: from getter */
        public final String getCompletionDeepLink() {
            return this.completionDeepLink;
        }

        /* JADX INFO: renamed from: component5, reason: from getter */
        public final boolean getShowCloseIcon() {
            return this.showCloseIcon;
        }

        @Nullable
        /* JADX INFO: renamed from: component6, reason: from getter */
        public final OrionFlexBookingFlowConfig getFlexBookingFlowConfig() {
            return this.flexBookingFlowConfig;
        }

        @NotNull
        public final HasNotSeenUpsell copy(@NotNull List<String> onboardedIds, @NotNull List<String> needsGeniePlusIds, boolean hasSeenIntro, @Nullable String completionDeepLink, boolean showCloseIcon, @Nullable OrionFlexBookingFlowConfig flexBookingFlowConfig) {
            Intrinsics.checkNotNullParameter(onboardedIds, "onboardedIds");
            Intrinsics.checkNotNullParameter(needsGeniePlusIds, "needsGeniePlusIds");
            return new HasNotSeenUpsell(onboardedIds, needsGeniePlusIds, hasSeenIntro, completionDeepLink, showCloseIcon, flexBookingFlowConfig);
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof HasNotSeenUpsell)) {
                return false;
            }
            HasNotSeenUpsell hasNotSeenUpsell = (HasNotSeenUpsell) other;
            return Intrinsics.areEqual(this.onboardedIds, hasNotSeenUpsell.onboardedIds) && Intrinsics.areEqual(this.needsGeniePlusIds, hasNotSeenUpsell.needsGeniePlusIds) && this.hasSeenIntro == hasNotSeenUpsell.hasSeenIntro && Intrinsics.areEqual(this.completionDeepLink, hasNotSeenUpsell.completionDeepLink) && this.showCloseIcon == hasNotSeenUpsell.showCloseIcon && Intrinsics.areEqual(this.flexBookingFlowConfig, hasNotSeenUpsell.flexBookingFlowConfig);
        }

        @Nullable
        public final String getCompletionDeepLink() {
            return this.completionDeepLink;
        }

        @Nullable
        public final OrionFlexBookingFlowConfig getFlexBookingFlowConfig() {
            return this.flexBookingFlowConfig;
        }

        public final boolean getHasSeenIntro() {
            return this.hasSeenIntro;
        }

        @NotNull
        public final List<String> getNeedsGeniePlusIds() {
            return this.needsGeniePlusIds;
        }

        @NotNull
        public final List<String> getOnboardedIds() {
            return this.onboardedIds;
        }

        public final boolean getShowCloseIcon() {
            return this.showCloseIcon;
        }

        public int hashCode() {
            int iHashCode = ((((this.onboardedIds.hashCode() * 31) + this.needsGeniePlusIds.hashCode()) * 31) + Boolean.hashCode(this.hasSeenIntro)) * 31;
            String str = this.completionDeepLink;
            int iHashCode2 = (((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + Boolean.hashCode(this.showCloseIcon)) * 31;
            OrionFlexBookingFlowConfig orionFlexBookingFlowConfig = this.flexBookingFlowConfig;
            return iHashCode2 + (orionFlexBookingFlowConfig != null ? orionFlexBookingFlowConfig.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "HasNotSeenUpsell(onboardedIds=" + this.onboardedIds + ", needsGeniePlusIds=" + this.needsGeniePlusIds + ", hasSeenIntro=" + this.hasSeenIntro + ", completionDeepLink=" + this.completionDeepLink + ", showCloseIcon=" + this.showCloseIcon + ", flexBookingFlowConfig=" + this.flexBookingFlowConfig + ")";
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(@NotNull Parcel dest, int flags) {
            Intrinsics.checkNotNullParameter(dest, "dest");
            dest.writeStringList(this.onboardedIds);
            dest.writeStringList(this.needsGeniePlusIds);
            dest.writeInt(this.hasSeenIntro ? 1 : 0);
            dest.writeString(this.completionDeepLink);
            dest.writeInt(this.showCloseIcon ? 1 : 0);
            OrionFlexBookingFlowConfig orionFlexBookingFlowConfig = this.flexBookingFlowConfig;
            if (orionFlexBookingFlowConfig == null) {
                dest.writeInt(0);
            } else {
                dest.writeInt(1);
                orionFlexBookingFlowConfig.writeToParcel(dest, flags);
            }
        }
    }

    @Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000f\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\u0006\u0010\t\u001a\u00020\n¢\u0006\u0004\b\u000b\u0010\fJ\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J\u000b\u0010\u0016\u001a\u0004\u0018\u00010\bHÆ\u0003J\t\u0010\u0017\u001a\u00020\nHÆ\u0003J9\u0010\u0018\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b2\b\b\u0002\u0010\t\u001a\u00020\nHÆ\u0001J\u0006\u0010\u0019\u001a\u00020\u001aJ\u0013\u0010\u001b\u001a\u00020\n2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001dHÖ\u0003J\t\u0010\u001e\u001a\u00020\u001aHÖ\u0001J\t\u0010\u001f\u001a\u00020\bHÖ\u0001J\u0016\u0010 \u001a\u00020!2\u0006\u0010\"\u001a\u00020#2\u0006\u0010$\u001a\u00020\u001aR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\u0013¨\u0006%"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/navigation/purchase/genie_plus/OrionGeniePlusPurchaseNavigationScreenAction$PartySelectedWithGeniePlusAction;", "Lcom/disney/wdpro/ma/orion/ui/navigation/purchase/genie_plus/OrionGeniePlusPurchaseNavigationScreenAction;", ServicesConstants.PRODUCT_TYPE, "Lcom/disney/wdpro/ma/orion/domain/repositories/model/common/OrionProductType;", "eligibleGuests", "", "Lcom/disney/wdpro/ma/orion/ui/common/models/OrionGuestModel;", OrionDeepLinkConstants.COMPLETION_DEEP_LINK_KEY, "", "isOnboarded", "", "<init>", "(Lcom/disney/wdpro/ma/orion/domain/repositories/model/common/OrionProductType;Ljava/util/Set;Ljava/lang/String;Z)V", "getProductType", "()Lcom/disney/wdpro/ma/orion/domain/repositories/model/common/OrionProductType;", "getEligibleGuests", "()Ljava/util/Set;", "getCompletionDeepLink", "()Ljava/lang/String;", "()Z", "component1", "component2", "component3", "component4", "copy", "describeContents", "", "equals", "other", "", "hashCode", "toString", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class PartySelectedWithGeniePlusAction extends OrionGeniePlusPurchaseNavigationScreenAction {
        public static final int $stable = 8;

        @NotNull
        public static final Parcelable.Creator<PartySelectedWithGeniePlusAction> CREATOR = new Creator();

        @Nullable
        private final String completionDeepLink;

        @NotNull
        private final Set<OrionGuestModel> eligibleGuests;
        private final boolean isOnboarded;

        @NotNull
        private final OrionProductType productType;

        @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
        public static final class Creator implements Parcelable.Creator<PartySelectedWithGeniePlusAction> {
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final PartySelectedWithGeniePlusAction createFromParcel(Parcel parcel) {
                Intrinsics.checkNotNullParameter(parcel, "parcel");
                OrionProductType orionProductTypeValueOf = OrionProductType.valueOf(parcel.readString());
                int i = parcel.readInt();
                LinkedHashSet linkedHashSet = new LinkedHashSet(i);
                for (int i2 = 0; i2 != i; i2++) {
                    linkedHashSet.add(OrionGuestModel.CREATOR.createFromParcel(parcel));
                }
                return new PartySelectedWithGeniePlusAction(orionProductTypeValueOf, linkedHashSet, parcel.readString(), parcel.readInt() != 0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final PartySelectedWithGeniePlusAction[] newArray(int i) {
                return new PartySelectedWithGeniePlusAction[i];
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public PartySelectedWithGeniePlusAction(@NotNull OrionProductType orionProductType, @NotNull Set<OrionGuestModel> set, @Nullable String str, boolean z) {
            super(null);
            Intrinsics.checkNotNullParameter(orionProductType, ServicesConstants.PRODUCT_TYPE);
            Intrinsics.checkNotNullParameter(set, "eligibleGuests");
            this.productType = orionProductType;
            this.eligibleGuests = set;
            this.completionDeepLink = str;
            this.isOnboarded = z;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ PartySelectedWithGeniePlusAction copy$default(PartySelectedWithGeniePlusAction partySelectedWithGeniePlusAction, OrionProductType orionProductType, Set set, String str, boolean z, int i, Object obj) {
            if ((i & 1) != 0) {
                orionProductType = partySelectedWithGeniePlusAction.productType;
            }
            if ((i & 2) != 0) {
                set = partySelectedWithGeniePlusAction.eligibleGuests;
            }
            if ((i & 4) != 0) {
                str = partySelectedWithGeniePlusAction.completionDeepLink;
            }
            if ((i & 8) != 0) {
                z = partySelectedWithGeniePlusAction.isOnboarded;
            }
            return partySelectedWithGeniePlusAction.copy(orionProductType, set, str, z);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final OrionProductType getProductType() {
            return this.productType;
        }

        @NotNull
        public final Set<OrionGuestModel> component2() {
            return this.eligibleGuests;
        }

        @Nullable
        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getCompletionDeepLink() {
            return this.completionDeepLink;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final boolean getIsOnboarded() {
            return this.isOnboarded;
        }

        @NotNull
        public final PartySelectedWithGeniePlusAction copy(@NotNull OrionProductType productType, @NotNull Set<OrionGuestModel> eligibleGuests, @Nullable String completionDeepLink, boolean isOnboarded) {
            Intrinsics.checkNotNullParameter(productType, ServicesConstants.PRODUCT_TYPE);
            Intrinsics.checkNotNullParameter(eligibleGuests, "eligibleGuests");
            return new PartySelectedWithGeniePlusAction(productType, eligibleGuests, completionDeepLink, isOnboarded);
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof PartySelectedWithGeniePlusAction)) {
                return false;
            }
            PartySelectedWithGeniePlusAction partySelectedWithGeniePlusAction = (PartySelectedWithGeniePlusAction) other;
            return this.productType == partySelectedWithGeniePlusAction.productType && Intrinsics.areEqual(this.eligibleGuests, partySelectedWithGeniePlusAction.eligibleGuests) && Intrinsics.areEqual(this.completionDeepLink, partySelectedWithGeniePlusAction.completionDeepLink) && this.isOnboarded == partySelectedWithGeniePlusAction.isOnboarded;
        }

        @Nullable
        public final String getCompletionDeepLink() {
            return this.completionDeepLink;
        }

        @NotNull
        public final Set<OrionGuestModel> getEligibleGuests() {
            return this.eligibleGuests;
        }

        @NotNull
        public final OrionProductType getProductType() {
            return this.productType;
        }

        public int hashCode() {
            int iHashCode = ((this.productType.hashCode() * 31) + this.eligibleGuests.hashCode()) * 31;
            String str = this.completionDeepLink;
            return ((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + Boolean.hashCode(this.isOnboarded);
        }

        public final boolean isOnboarded() {
            return this.isOnboarded;
        }

        @NotNull
        public String toString() {
            return "PartySelectedWithGeniePlusAction(productType=" + this.productType + ", eligibleGuests=" + this.eligibleGuests + ", completionDeepLink=" + this.completionDeepLink + ", isOnboarded=" + this.isOnboarded + ")";
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(@NotNull Parcel dest, int flags) {
            Intrinsics.checkNotNullParameter(dest, "dest");
            dest.writeString(this.productType.name());
            Set<OrionGuestModel> set = this.eligibleGuests;
            dest.writeInt(set.size());
            Iterator<OrionGuestModel> it = set.iterator();
            while (it.hasNext()) {
                it.next().writeToParcel(dest, flags);
            }
            dest.writeString(this.completionDeepLink);
            dest.writeInt(this.isOnboarded ? 1 : 0);
        }
    }

    @Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000f\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B5\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\b\u0012\u0006\u0010\n\u001a\u00020\u000b¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u000b\u0010\u0016\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u000f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\t0\bHÆ\u0003J\t\u0010\u0018\u001a\u00020\u000bHÆ\u0003J?\u0010\u0019\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\b2\b\b\u0002\u0010\n\u001a\u00020\u000bHÆ\u0001J\u0006\u0010\u001a\u001a\u00020\u001bJ\u0013\u0010\u001c\u001a\u00020\u000b2\b\u0010\u001d\u001a\u0004\u0018\u00010\u001eHÖ\u0003J\t\u0010\u001f\u001a\u00020\u001bHÖ\u0001J\t\u0010 \u001a\u00020\u0006HÖ\u0001J\u0016\u0010!\u001a\u00020\"2\u0006\u0010#\u001a\u00020$2\u0006\u0010%\u001a\u00020\u001bR\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\b¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u0014¨\u0006&"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/navigation/purchase/genie_plus/OrionGeniePlusPurchaseNavigationScreenAction$PartySelectedWithMultiplePricingSegments;", "Lcom/disney/wdpro/ma/orion/ui/navigation/purchase/genie_plus/OrionGeniePlusPurchaseNavigationScreenAction;", "segments", "", "Lcom/disney/wdpro/ma/orion/domain/repositories/guest/model/OrionSegment;", OrionDeepLinkConstants.COMPLETION_DEEP_LINK_KEY, "", "ineligibleGuests", "", "Lcom/disney/wdpro/ma/orion/ui/common/models/OrionGuestModel;", "isOnboarded", "", "<init>", "(Ljava/util/List;Ljava/lang/String;Ljava/util/Set;Z)V", "getSegments", "()Ljava/util/List;", "getCompletionDeepLink", "()Ljava/lang/String;", "getIneligibleGuests", "()Ljava/util/Set;", "()Z", "component1", "component2", "component3", "component4", "copy", "describeContents", "", "equals", "other", "", "hashCode", "toString", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class PartySelectedWithMultiplePricingSegments extends OrionGeniePlusPurchaseNavigationScreenAction {
        public static final int $stable = 8;

        @NotNull
        public static final Parcelable.Creator<PartySelectedWithMultiplePricingSegments> CREATOR = new Creator();

        @Nullable
        private final String completionDeepLink;

        @NotNull
        private final Set<OrionGuestModel> ineligibleGuests;
        private final boolean isOnboarded;

        @NotNull
        private final List<OrionSegment> segments;

        @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
        public static final class Creator implements Parcelable.Creator<PartySelectedWithMultiplePricingSegments> {
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final PartySelectedWithMultiplePricingSegments createFromParcel(Parcel parcel) {
                Intrinsics.checkNotNullParameter(parcel, "parcel");
                int i = parcel.readInt();
                ArrayList arrayList = new ArrayList(i);
                for (int i2 = 0; i2 != i; i2++) {
                    arrayList.add(parcel.readParcelable(PartySelectedWithMultiplePricingSegments.class.getClassLoader()));
                }
                String string = parcel.readString();
                int i3 = parcel.readInt();
                LinkedHashSet linkedHashSet = new LinkedHashSet(i3);
                for (int i4 = 0; i4 != i3; i4++) {
                    linkedHashSet.add(OrionGuestModel.CREATOR.createFromParcel(parcel));
                }
                return new PartySelectedWithMultiplePricingSegments(arrayList, string, linkedHashSet, parcel.readInt() != 0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final PartySelectedWithMultiplePricingSegments[] newArray(int i) {
                return new PartySelectedWithMultiplePricingSegments[i];
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public PartySelectedWithMultiplePricingSegments(@NotNull List<OrionSegment> list, @Nullable String str, @NotNull Set<OrionGuestModel> set, boolean z) {
            super(null);
            Intrinsics.checkNotNullParameter(list, "segments");
            Intrinsics.checkNotNullParameter(set, "ineligibleGuests");
            this.segments = list;
            this.completionDeepLink = str;
            this.ineligibleGuests = set;
            this.isOnboarded = z;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ PartySelectedWithMultiplePricingSegments copy$default(PartySelectedWithMultiplePricingSegments partySelectedWithMultiplePricingSegments, List list, String str, Set set, boolean z, int i, Object obj) {
            if ((i & 1) != 0) {
                list = partySelectedWithMultiplePricingSegments.segments;
            }
            if ((i & 2) != 0) {
                str = partySelectedWithMultiplePricingSegments.completionDeepLink;
            }
            if ((i & 4) != 0) {
                set = partySelectedWithMultiplePricingSegments.ineligibleGuests;
            }
            if ((i & 8) != 0) {
                z = partySelectedWithMultiplePricingSegments.isOnboarded;
            }
            return partySelectedWithMultiplePricingSegments.copy(list, str, set, z);
        }

        @NotNull
        public final List<OrionSegment> component1() {
            return this.segments;
        }

        @Nullable
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getCompletionDeepLink() {
            return this.completionDeepLink;
        }

        @NotNull
        public final Set<OrionGuestModel> component3() {
            return this.ineligibleGuests;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final boolean getIsOnboarded() {
            return this.isOnboarded;
        }

        @NotNull
        public final PartySelectedWithMultiplePricingSegments copy(@NotNull List<OrionSegment> segments, @Nullable String completionDeepLink, @NotNull Set<OrionGuestModel> ineligibleGuests, boolean isOnboarded) {
            Intrinsics.checkNotNullParameter(segments, "segments");
            Intrinsics.checkNotNullParameter(ineligibleGuests, "ineligibleGuests");
            return new PartySelectedWithMultiplePricingSegments(segments, completionDeepLink, ineligibleGuests, isOnboarded);
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof PartySelectedWithMultiplePricingSegments)) {
                return false;
            }
            PartySelectedWithMultiplePricingSegments partySelectedWithMultiplePricingSegments = (PartySelectedWithMultiplePricingSegments) other;
            return Intrinsics.areEqual(this.segments, partySelectedWithMultiplePricingSegments.segments) && Intrinsics.areEqual(this.completionDeepLink, partySelectedWithMultiplePricingSegments.completionDeepLink) && Intrinsics.areEqual(this.ineligibleGuests, partySelectedWithMultiplePricingSegments.ineligibleGuests) && this.isOnboarded == partySelectedWithMultiplePricingSegments.isOnboarded;
        }

        @Nullable
        public final String getCompletionDeepLink() {
            return this.completionDeepLink;
        }

        @NotNull
        public final Set<OrionGuestModel> getIneligibleGuests() {
            return this.ineligibleGuests;
        }

        @NotNull
        public final List<OrionSegment> getSegments() {
            return this.segments;
        }

        public int hashCode() {
            int iHashCode = this.segments.hashCode() * 31;
            String str = this.completionDeepLink;
            return ((((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.ineligibleGuests.hashCode()) * 31) + Boolean.hashCode(this.isOnboarded);
        }

        public final boolean isOnboarded() {
            return this.isOnboarded;
        }

        @NotNull
        public String toString() {
            return "PartySelectedWithMultiplePricingSegments(segments=" + this.segments + ", completionDeepLink=" + this.completionDeepLink + ", ineligibleGuests=" + this.ineligibleGuests + ", isOnboarded=" + this.isOnboarded + ")";
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(@NotNull Parcel dest, int flags) {
            Intrinsics.checkNotNullParameter(dest, "dest");
            List<OrionSegment> list = this.segments;
            dest.writeInt(list.size());
            Iterator<OrionSegment> it = list.iterator();
            while (it.hasNext()) {
                dest.writeParcelable((Parcelable) it.next(), flags);
            }
            dest.writeString(this.completionDeepLink);
            Set<OrionGuestModel> set = this.ineligibleGuests;
            dest.writeInt(set.size());
            Iterator<OrionGuestModel> it2 = set.iterator();
            while (it2.hasNext()) {
                it2.next().writeToParcel(dest, flags);
            }
            dest.writeInt(this.isOnboarded ? 1 : 0);
        }
    }

    @Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000f\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\u0006\u0010\t\u001a\u00020\n¢\u0006\u0004\b\u000b\u0010\fJ\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J\u000b\u0010\u0016\u001a\u0004\u0018\u00010\bHÆ\u0003J\t\u0010\u0017\u001a\u00020\nHÆ\u0003J9\u0010\u0018\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b2\b\b\u0002\u0010\t\u001a\u00020\nHÆ\u0001J\u0006\u0010\u0019\u001a\u00020\u001aJ\u0013\u0010\u001b\u001a\u00020\n2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001dHÖ\u0003J\t\u0010\u001e\u001a\u00020\u001aHÖ\u0001J\t\u0010\u001f\u001a\u00020\bHÖ\u0001J\u0016\u0010 \u001a\u00020!2\u0006\u0010\"\u001a\u00020#2\u0006\u0010$\u001a\u00020\u001aR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\u0013¨\u0006%"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/navigation/purchase/genie_plus/OrionGeniePlusPurchaseNavigationScreenAction$PartySelectedWithoutGeniePlusAction;", "Lcom/disney/wdpro/ma/orion/ui/navigation/purchase/genie_plus/OrionGeniePlusPurchaseNavigationScreenAction;", ServicesConstants.PRODUCT_TYPE, "Lcom/disney/wdpro/ma/orion/domain/repositories/model/common/OrionProductType;", "eligibleGuests", "", "Lcom/disney/wdpro/ma/orion/ui/common/models/OrionGuestModel;", OrionDeepLinkConstants.COMPLETION_DEEP_LINK_KEY, "", "isOnboarded", "", "<init>", "(Lcom/disney/wdpro/ma/orion/domain/repositories/model/common/OrionProductType;Ljava/util/Set;Ljava/lang/String;Z)V", "getProductType", "()Lcom/disney/wdpro/ma/orion/domain/repositories/model/common/OrionProductType;", "getEligibleGuests", "()Ljava/util/Set;", "getCompletionDeepLink", "()Ljava/lang/String;", "()Z", "component1", "component2", "component3", "component4", "copy", "describeContents", "", "equals", "other", "", "hashCode", "toString", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class PartySelectedWithoutGeniePlusAction extends OrionGeniePlusPurchaseNavigationScreenAction {
        public static final int $stable = 8;

        @NotNull
        public static final Parcelable.Creator<PartySelectedWithoutGeniePlusAction> CREATOR = new Creator();

        @Nullable
        private final String completionDeepLink;

        @NotNull
        private final Set<OrionGuestModel> eligibleGuests;
        private final boolean isOnboarded;

        @NotNull
        private final OrionProductType productType;

        @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
        public static final class Creator implements Parcelable.Creator<PartySelectedWithoutGeniePlusAction> {
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final PartySelectedWithoutGeniePlusAction createFromParcel(Parcel parcel) {
                Intrinsics.checkNotNullParameter(parcel, "parcel");
                OrionProductType orionProductTypeValueOf = OrionProductType.valueOf(parcel.readString());
                int i = parcel.readInt();
                LinkedHashSet linkedHashSet = new LinkedHashSet(i);
                for (int i2 = 0; i2 != i; i2++) {
                    linkedHashSet.add(OrionGuestModel.CREATOR.createFromParcel(parcel));
                }
                return new PartySelectedWithoutGeniePlusAction(orionProductTypeValueOf, linkedHashSet, parcel.readString(), parcel.readInt() != 0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final PartySelectedWithoutGeniePlusAction[] newArray(int i) {
                return new PartySelectedWithoutGeniePlusAction[i];
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public PartySelectedWithoutGeniePlusAction(@NotNull OrionProductType orionProductType, @NotNull Set<OrionGuestModel> set, @Nullable String str, boolean z) {
            super(null);
            Intrinsics.checkNotNullParameter(orionProductType, ServicesConstants.PRODUCT_TYPE);
            Intrinsics.checkNotNullParameter(set, "eligibleGuests");
            this.productType = orionProductType;
            this.eligibleGuests = set;
            this.completionDeepLink = str;
            this.isOnboarded = z;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ PartySelectedWithoutGeniePlusAction copy$default(PartySelectedWithoutGeniePlusAction partySelectedWithoutGeniePlusAction, OrionProductType orionProductType, Set set, String str, boolean z, int i, Object obj) {
            if ((i & 1) != 0) {
                orionProductType = partySelectedWithoutGeniePlusAction.productType;
            }
            if ((i & 2) != 0) {
                set = partySelectedWithoutGeniePlusAction.eligibleGuests;
            }
            if ((i & 4) != 0) {
                str = partySelectedWithoutGeniePlusAction.completionDeepLink;
            }
            if ((i & 8) != 0) {
                z = partySelectedWithoutGeniePlusAction.isOnboarded;
            }
            return partySelectedWithoutGeniePlusAction.copy(orionProductType, set, str, z);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final OrionProductType getProductType() {
            return this.productType;
        }

        @NotNull
        public final Set<OrionGuestModel> component2() {
            return this.eligibleGuests;
        }

        @Nullable
        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getCompletionDeepLink() {
            return this.completionDeepLink;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final boolean getIsOnboarded() {
            return this.isOnboarded;
        }

        @NotNull
        public final PartySelectedWithoutGeniePlusAction copy(@NotNull OrionProductType productType, @NotNull Set<OrionGuestModel> eligibleGuests, @Nullable String completionDeepLink, boolean isOnboarded) {
            Intrinsics.checkNotNullParameter(productType, ServicesConstants.PRODUCT_TYPE);
            Intrinsics.checkNotNullParameter(eligibleGuests, "eligibleGuests");
            return new PartySelectedWithoutGeniePlusAction(productType, eligibleGuests, completionDeepLink, isOnboarded);
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof PartySelectedWithoutGeniePlusAction)) {
                return false;
            }
            PartySelectedWithoutGeniePlusAction partySelectedWithoutGeniePlusAction = (PartySelectedWithoutGeniePlusAction) other;
            return this.productType == partySelectedWithoutGeniePlusAction.productType && Intrinsics.areEqual(this.eligibleGuests, partySelectedWithoutGeniePlusAction.eligibleGuests) && Intrinsics.areEqual(this.completionDeepLink, partySelectedWithoutGeniePlusAction.completionDeepLink) && this.isOnboarded == partySelectedWithoutGeniePlusAction.isOnboarded;
        }

        @Nullable
        public final String getCompletionDeepLink() {
            return this.completionDeepLink;
        }

        @NotNull
        public final Set<OrionGuestModel> getEligibleGuests() {
            return this.eligibleGuests;
        }

        @NotNull
        public final OrionProductType getProductType() {
            return this.productType;
        }

        public int hashCode() {
            int iHashCode = ((this.productType.hashCode() * 31) + this.eligibleGuests.hashCode()) * 31;
            String str = this.completionDeepLink;
            return ((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + Boolean.hashCode(this.isOnboarded);
        }

        public final boolean isOnboarded() {
            return this.isOnboarded;
        }

        @NotNull
        public String toString() {
            return "PartySelectedWithoutGeniePlusAction(productType=" + this.productType + ", eligibleGuests=" + this.eligibleGuests + ", completionDeepLink=" + this.completionDeepLink + ", isOnboarded=" + this.isOnboarded + ")";
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(@NotNull Parcel dest, int flags) {
            Intrinsics.checkNotNullParameter(dest, "dest");
            dest.writeString(this.productType.name());
            Set<OrionGuestModel> set = this.eligibleGuests;
            dest.writeInt(set.size());
            Iterator<OrionGuestModel> it = set.iterator();
            while (it.hasNext()) {
                it.next().writeToParcel(dest, flags);
            }
            dest.writeString(this.completionDeepLink);
            dest.writeInt(this.isOnboarded ? 1 : 0);
        }
    }

    @Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001BG\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\t\u001a\u00020\u0007\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u000f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0007HÆ\u0003J\u000b\u0010\u001b\u001a\u0004\u0018\u00010\u0004HÆ\u0003J\t\u0010\u001c\u001a\u00020\u0007HÆ\u0003J\u000b\u0010\u001d\u001a\u0004\u0018\u00010\u000bHÆ\u0003JU\u0010\u001e\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00042\b\b\u0002\u0010\t\u001a\u00020\u00072\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000bHÆ\u0001J\u0006\u0010\u001f\u001a\u00020 J\u0013\u0010!\u001a\u00020\u00072\b\u0010\"\u001a\u0004\u0018\u00010#HÖ\u0003J\t\u0010$\u001a\u00020 HÖ\u0001J\t\u0010%\u001a\u00020\u0004HÖ\u0001J\u0016\u0010&\u001a\u00020'2\u0006\u0010(\u001a\u00020)2\u0006\u0010*\u001a\u00020 R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000fR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\t\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0012R\u0013\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017¨\u0006+"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/navigation/purchase/genie_plus/OrionGeniePlusPurchaseNavigationScreenAction$RoutingAction;", "Lcom/disney/wdpro/ma/orion/ui/navigation/purchase/genie_plus/OrionGeniePlusPurchaseNavigationScreenAction;", "onboardedIds", "", "", "needsGeniePlusIds", OrionDeepLinkConstants.HAS_SEEN_INTRO_KEY, "", OrionDeepLinkConstants.COMPLETION_DEEP_LINK_KEY, OrionDeepLinkConstants.SHOW_CLOSE_ICON_KEY, "flexBookingFlowConfig", "Lcom/disney/wdpro/ma/orion/ui/booking/flex/OrionFlexBookingFlowConfig;", "<init>", "(Ljava/util/List;Ljava/util/List;ZLjava/lang/String;ZLcom/disney/wdpro/ma/orion/ui/booking/flex/OrionFlexBookingFlowConfig;)V", "getOnboardedIds", "()Ljava/util/List;", "getNeedsGeniePlusIds", "getHasSeenIntro", "()Z", "getCompletionDeepLink", "()Ljava/lang/String;", "getShowCloseIcon", "getFlexBookingFlowConfig", "()Lcom/disney/wdpro/ma/orion/ui/booking/flex/OrionFlexBookingFlowConfig;", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "describeContents", "", "equals", "other", "", "hashCode", "toString", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class RoutingAction extends OrionGeniePlusPurchaseNavigationScreenAction {
        public static final int $stable = 8;

        @NotNull
        public static final Parcelable.Creator<RoutingAction> CREATOR = new Creator();

        @Nullable
        private final String completionDeepLink;

        @Nullable
        private final OrionFlexBookingFlowConfig flexBookingFlowConfig;
        private final boolean hasSeenIntro;

        @NotNull
        private final List<String> needsGeniePlusIds;

        @NotNull
        private final List<String> onboardedIds;
        private final boolean showCloseIcon;

        @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
        public static final class Creator implements Parcelable.Creator<RoutingAction> {
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final RoutingAction createFromParcel(Parcel parcel) {
                boolean z;
                Intrinsics.checkNotNullParameter(parcel, "parcel");
                ArrayList<String> arrayListCreateStringArrayList = parcel.createStringArrayList();
                ArrayList<String> arrayListCreateStringArrayList2 = parcel.createStringArrayList();
                boolean z2 = false;
                if (parcel.readInt() != 0) {
                    z2 = true;
                    z = true;
                } else {
                    z = true;
                }
                String string = parcel.readString();
                if (parcel.readInt() == 0) {
                    z = false;
                }
                return new RoutingAction(arrayListCreateStringArrayList, arrayListCreateStringArrayList2, z2, string, z, parcel.readInt() == 0 ? null : OrionFlexBookingFlowConfig.CREATOR.createFromParcel(parcel));
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final RoutingAction[] newArray(int i) {
                return new RoutingAction[i];
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public RoutingAction(@NotNull List<String> list, @NotNull List<String> list2, boolean z, @Nullable String str, boolean z2, @Nullable OrionFlexBookingFlowConfig orionFlexBookingFlowConfig) {
            super(null);
            Intrinsics.checkNotNullParameter(list, "onboardedIds");
            Intrinsics.checkNotNullParameter(list2, "needsGeniePlusIds");
            this.onboardedIds = list;
            this.needsGeniePlusIds = list2;
            this.hasSeenIntro = z;
            this.completionDeepLink = str;
            this.showCloseIcon = z2;
            this.flexBookingFlowConfig = orionFlexBookingFlowConfig;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ RoutingAction copy$default(RoutingAction routingAction, List list, List list2, boolean z, String str, boolean z2, OrionFlexBookingFlowConfig orionFlexBookingFlowConfig, int i, Object obj) {
            if ((i & 1) != 0) {
                list = routingAction.onboardedIds;
            }
            if ((i & 2) != 0) {
                list2 = routingAction.needsGeniePlusIds;
            }
            if ((i & 4) != 0) {
                z = routingAction.hasSeenIntro;
            }
            if ((i & 8) != 0) {
                str = routingAction.completionDeepLink;
            }
            if ((i & 16) != 0) {
                z2 = routingAction.showCloseIcon;
            }
            if ((i & 32) != 0) {
                orionFlexBookingFlowConfig = routingAction.flexBookingFlowConfig;
            }
            boolean z3 = z2;
            OrionFlexBookingFlowConfig orionFlexBookingFlowConfig2 = orionFlexBookingFlowConfig;
            return routingAction.copy(list, list2, z, str, z3, orionFlexBookingFlowConfig2);
        }

        @NotNull
        public final List<String> component1() {
            return this.onboardedIds;
        }

        @NotNull
        public final List<String> component2() {
            return this.needsGeniePlusIds;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final boolean getHasSeenIntro() {
            return this.hasSeenIntro;
        }

        @Nullable
        /* JADX INFO: renamed from: component4, reason: from getter */
        public final String getCompletionDeepLink() {
            return this.completionDeepLink;
        }

        /* JADX INFO: renamed from: component5, reason: from getter */
        public final boolean getShowCloseIcon() {
            return this.showCloseIcon;
        }

        @Nullable
        /* JADX INFO: renamed from: component6, reason: from getter */
        public final OrionFlexBookingFlowConfig getFlexBookingFlowConfig() {
            return this.flexBookingFlowConfig;
        }

        @NotNull
        public final RoutingAction copy(@NotNull List<String> onboardedIds, @NotNull List<String> needsGeniePlusIds, boolean hasSeenIntro, @Nullable String completionDeepLink, boolean showCloseIcon, @Nullable OrionFlexBookingFlowConfig flexBookingFlowConfig) {
            Intrinsics.checkNotNullParameter(onboardedIds, "onboardedIds");
            Intrinsics.checkNotNullParameter(needsGeniePlusIds, "needsGeniePlusIds");
            return new RoutingAction(onboardedIds, needsGeniePlusIds, hasSeenIntro, completionDeepLink, showCloseIcon, flexBookingFlowConfig);
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof RoutingAction)) {
                return false;
            }
            RoutingAction routingAction = (RoutingAction) other;
            return Intrinsics.areEqual(this.onboardedIds, routingAction.onboardedIds) && Intrinsics.areEqual(this.needsGeniePlusIds, routingAction.needsGeniePlusIds) && this.hasSeenIntro == routingAction.hasSeenIntro && Intrinsics.areEqual(this.completionDeepLink, routingAction.completionDeepLink) && this.showCloseIcon == routingAction.showCloseIcon && Intrinsics.areEqual(this.flexBookingFlowConfig, routingAction.flexBookingFlowConfig);
        }

        @Nullable
        public final String getCompletionDeepLink() {
            return this.completionDeepLink;
        }

        @Nullable
        public final OrionFlexBookingFlowConfig getFlexBookingFlowConfig() {
            return this.flexBookingFlowConfig;
        }

        public final boolean getHasSeenIntro() {
            return this.hasSeenIntro;
        }

        @NotNull
        public final List<String> getNeedsGeniePlusIds() {
            return this.needsGeniePlusIds;
        }

        @NotNull
        public final List<String> getOnboardedIds() {
            return this.onboardedIds;
        }

        public final boolean getShowCloseIcon() {
            return this.showCloseIcon;
        }

        public int hashCode() {
            int iHashCode = ((((this.onboardedIds.hashCode() * 31) + this.needsGeniePlusIds.hashCode()) * 31) + Boolean.hashCode(this.hasSeenIntro)) * 31;
            String str = this.completionDeepLink;
            int iHashCode2 = (((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + Boolean.hashCode(this.showCloseIcon)) * 31;
            OrionFlexBookingFlowConfig orionFlexBookingFlowConfig = this.flexBookingFlowConfig;
            return iHashCode2 + (orionFlexBookingFlowConfig != null ? orionFlexBookingFlowConfig.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "RoutingAction(onboardedIds=" + this.onboardedIds + ", needsGeniePlusIds=" + this.needsGeniePlusIds + ", hasSeenIntro=" + this.hasSeenIntro + ", completionDeepLink=" + this.completionDeepLink + ", showCloseIcon=" + this.showCloseIcon + ", flexBookingFlowConfig=" + this.flexBookingFlowConfig + ")";
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(@NotNull Parcel dest, int flags) {
            Intrinsics.checkNotNullParameter(dest, "dest");
            dest.writeStringList(this.onboardedIds);
            dest.writeStringList(this.needsGeniePlusIds);
            dest.writeInt(this.hasSeenIntro ? 1 : 0);
            dest.writeString(this.completionDeepLink);
            dest.writeInt(this.showCloseIcon ? 1 : 0);
            OrionFlexBookingFlowConfig orionFlexBookingFlowConfig = this.flexBookingFlowConfig;
            if (orionFlexBookingFlowConfig == null) {
                dest.writeInt(0);
            } else {
                dest.writeInt(1);
                orionFlexBookingFlowConfig.writeToParcel(dest, flags);
            }
        }
    }

    @Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B!\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u000b\u0010\r\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0011\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005HÆ\u0003J'\u0010\u000f\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005HÆ\u0001J\u0006\u0010\u0010\u001a\u00020\u0011J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0011HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0003HÖ\u0001J\u0016\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u0011R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0019\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u001d"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/navigation/purchase/genie_plus/OrionGeniePlusPurchaseNavigationScreenAction$UserIsEligibleButNotOnboardedAction;", "Lcom/disney/wdpro/ma/orion/ui/navigation/purchase/genie_plus/OrionGeniePlusPurchaseNavigationScreenAction;", OrionDeepLinkConstants.COMPLETION_DEEP_LINK_KEY, "", "segments", "", "Lcom/disney/wdpro/ma/orion/domain/repositories/guest/model/OrionSegment;", "<init>", "(Ljava/lang/String;Ljava/util/List;)V", "getCompletionDeepLink", "()Ljava/lang/String;", "getSegments", "()Ljava/util/List;", "component1", "component2", "copy", "describeContents", "", "equals", "", "other", "", "hashCode", "toString", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class UserIsEligibleButNotOnboardedAction extends OrionGeniePlusPurchaseNavigationScreenAction {
        public static final int $stable = 8;

        @NotNull
        public static final Parcelable.Creator<UserIsEligibleButNotOnboardedAction> CREATOR = new Creator();

        @Nullable
        private final String completionDeepLink;

        @Nullable
        private final List<OrionSegment> segments;

        @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
        public static final class Creator implements Parcelable.Creator<UserIsEligibleButNotOnboardedAction> {
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final UserIsEligibleButNotOnboardedAction createFromParcel(Parcel parcel) {
                ArrayList arrayList;
                Intrinsics.checkNotNullParameter(parcel, "parcel");
                String string = parcel.readString();
                if (parcel.readInt() == 0) {
                    arrayList = null;
                } else {
                    int i = parcel.readInt();
                    ArrayList arrayList2 = new ArrayList(i);
                    for (int i2 = 0; i2 != i; i2++) {
                        arrayList2.add(parcel.readParcelable(UserIsEligibleButNotOnboardedAction.class.getClassLoader()));
                    }
                    arrayList = arrayList2;
                }
                return new UserIsEligibleButNotOnboardedAction(string, arrayList);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final UserIsEligibleButNotOnboardedAction[] newArray(int i) {
                return new UserIsEligibleButNotOnboardedAction[i];
            }
        }

        public UserIsEligibleButNotOnboardedAction(@Nullable String str, @Nullable List<OrionSegment> list) {
            super(null);
            this.completionDeepLink = str;
            this.segments = list;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ UserIsEligibleButNotOnboardedAction copy$default(UserIsEligibleButNotOnboardedAction userIsEligibleButNotOnboardedAction, String str, List list, int i, Object obj) {
            if ((i & 1) != 0) {
                str = userIsEligibleButNotOnboardedAction.completionDeepLink;
            }
            if ((i & 2) != 0) {
                list = userIsEligibleButNotOnboardedAction.segments;
            }
            return userIsEligibleButNotOnboardedAction.copy(str, list);
        }

        @Nullable
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getCompletionDeepLink() {
            return this.completionDeepLink;
        }

        @Nullable
        public final List<OrionSegment> component2() {
            return this.segments;
        }

        @NotNull
        public final UserIsEligibleButNotOnboardedAction copy(@Nullable String completionDeepLink, @Nullable List<OrionSegment> segments) {
            return new UserIsEligibleButNotOnboardedAction(completionDeepLink, segments);
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof UserIsEligibleButNotOnboardedAction)) {
                return false;
            }
            UserIsEligibleButNotOnboardedAction userIsEligibleButNotOnboardedAction = (UserIsEligibleButNotOnboardedAction) other;
            return Intrinsics.areEqual(this.completionDeepLink, userIsEligibleButNotOnboardedAction.completionDeepLink) && Intrinsics.areEqual(this.segments, userIsEligibleButNotOnboardedAction.segments);
        }

        @Nullable
        public final String getCompletionDeepLink() {
            return this.completionDeepLink;
        }

        @Nullable
        public final List<OrionSegment> getSegments() {
            return this.segments;
        }

        public int hashCode() {
            String str = this.completionDeepLink;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            List<OrionSegment> list = this.segments;
            return iHashCode + (list != null ? list.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "UserIsEligibleButNotOnboardedAction(completionDeepLink=" + this.completionDeepLink + ", segments=" + this.segments + ")";
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(@NotNull Parcel dest, int flags) {
            Intrinsics.checkNotNullParameter(dest, "dest");
            dest.writeString(this.completionDeepLink);
            List<OrionSegment> list = this.segments;
            if (list == null) {
                dest.writeInt(0);
                return;
            }
            dest.writeInt(1);
            dest.writeInt(list.size());
            Iterator<OrionSegment> it = list.iterator();
            while (it.hasNext()) {
                dest.writeParcelable((Parcelable) it.next(), flags);
            }
        }
    }

    @Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B-\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u000f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0007HÆ\u0003J5\u0010\u0012\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÆ\u0001J\u0006\u0010\u0013\u001a\u00020\u0014J\u0013\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0018HÖ\u0003J\t\u0010\u0019\u001a\u00020\u0014HÖ\u0001J\t\u0010\u001a\u001a\u00020\u0007HÖ\u0001J\u0016\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020\u0014R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0017\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000e¨\u0006 "}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/navigation/purchase/genie_plus/OrionGeniePlusPurchaseNavigationScreenAction$UserIsEligibleOnboardedNoGeniePlusAction;", "Lcom/disney/wdpro/ma/orion/ui/navigation/purchase/genie_plus/OrionGeniePlusPurchaseNavigationScreenAction;", "eligibleGuests", "", "Lcom/disney/wdpro/ma/orion/ui/common/models/OrionGuestModel;", "ineligibleGuests", OrionDeepLinkConstants.COMPLETION_DEEP_LINK_KEY, "", "<init>", "(Ljava/util/Set;Ljava/util/Set;Ljava/lang/String;)V", "getEligibleGuests", "()Ljava/util/Set;", "getIneligibleGuests", "getCompletionDeepLink", "()Ljava/lang/String;", "component1", "component2", "component3", "copy", "describeContents", "", "equals", "", "other", "", "hashCode", "toString", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class UserIsEligibleOnboardedNoGeniePlusAction extends OrionGeniePlusPurchaseNavigationScreenAction {
        public static final int $stable = 8;

        @NotNull
        public static final Parcelable.Creator<UserIsEligibleOnboardedNoGeniePlusAction> CREATOR = new Creator();

        @Nullable
        private final String completionDeepLink;

        @NotNull
        private final Set<OrionGuestModel> eligibleGuests;

        @NotNull
        private final Set<OrionGuestModel> ineligibleGuests;

        @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
        public static final class Creator implements Parcelable.Creator<UserIsEligibleOnboardedNoGeniePlusAction> {
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final UserIsEligibleOnboardedNoGeniePlusAction createFromParcel(Parcel parcel) {
                Intrinsics.checkNotNullParameter(parcel, "parcel");
                int i = parcel.readInt();
                LinkedHashSet linkedHashSet = new LinkedHashSet(i);
                for (int i2 = 0; i2 != i; i2++) {
                    linkedHashSet.add(OrionGuestModel.CREATOR.createFromParcel(parcel));
                }
                int i3 = parcel.readInt();
                LinkedHashSet linkedHashSet2 = new LinkedHashSet(i3);
                for (int i4 = 0; i4 != i3; i4++) {
                    linkedHashSet2.add(OrionGuestModel.CREATOR.createFromParcel(parcel));
                }
                return new UserIsEligibleOnboardedNoGeniePlusAction(linkedHashSet, linkedHashSet2, parcel.readString());
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final UserIsEligibleOnboardedNoGeniePlusAction[] newArray(int i) {
                return new UserIsEligibleOnboardedNoGeniePlusAction[i];
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public UserIsEligibleOnboardedNoGeniePlusAction(@NotNull Set<OrionGuestModel> set, @NotNull Set<OrionGuestModel> set2, @Nullable String str) {
            super(null);
            Intrinsics.checkNotNullParameter(set, "eligibleGuests");
            Intrinsics.checkNotNullParameter(set2, "ineligibleGuests");
            this.eligibleGuests = set;
            this.ineligibleGuests = set2;
            this.completionDeepLink = str;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ UserIsEligibleOnboardedNoGeniePlusAction copy$default(UserIsEligibleOnboardedNoGeniePlusAction userIsEligibleOnboardedNoGeniePlusAction, Set set, Set set2, String str, int i, Object obj) {
            if ((i & 1) != 0) {
                set = userIsEligibleOnboardedNoGeniePlusAction.eligibleGuests;
            }
            if ((i & 2) != 0) {
                set2 = userIsEligibleOnboardedNoGeniePlusAction.ineligibleGuests;
            }
            if ((i & 4) != 0) {
                str = userIsEligibleOnboardedNoGeniePlusAction.completionDeepLink;
            }
            return userIsEligibleOnboardedNoGeniePlusAction.copy(set, set2, str);
        }

        @NotNull
        public final Set<OrionGuestModel> component1() {
            return this.eligibleGuests;
        }

        @NotNull
        public final Set<OrionGuestModel> component2() {
            return this.ineligibleGuests;
        }

        @Nullable
        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getCompletionDeepLink() {
            return this.completionDeepLink;
        }

        @NotNull
        public final UserIsEligibleOnboardedNoGeniePlusAction copy(@NotNull Set<OrionGuestModel> eligibleGuests, @NotNull Set<OrionGuestModel> ineligibleGuests, @Nullable String completionDeepLink) {
            Intrinsics.checkNotNullParameter(eligibleGuests, "eligibleGuests");
            Intrinsics.checkNotNullParameter(ineligibleGuests, "ineligibleGuests");
            return new UserIsEligibleOnboardedNoGeniePlusAction(eligibleGuests, ineligibleGuests, completionDeepLink);
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof UserIsEligibleOnboardedNoGeniePlusAction)) {
                return false;
            }
            UserIsEligibleOnboardedNoGeniePlusAction userIsEligibleOnboardedNoGeniePlusAction = (UserIsEligibleOnboardedNoGeniePlusAction) other;
            return Intrinsics.areEqual(this.eligibleGuests, userIsEligibleOnboardedNoGeniePlusAction.eligibleGuests) && Intrinsics.areEqual(this.ineligibleGuests, userIsEligibleOnboardedNoGeniePlusAction.ineligibleGuests) && Intrinsics.areEqual(this.completionDeepLink, userIsEligibleOnboardedNoGeniePlusAction.completionDeepLink);
        }

        @Nullable
        public final String getCompletionDeepLink() {
            return this.completionDeepLink;
        }

        @NotNull
        public final Set<OrionGuestModel> getEligibleGuests() {
            return this.eligibleGuests;
        }

        @NotNull
        public final Set<OrionGuestModel> getIneligibleGuests() {
            return this.ineligibleGuests;
        }

        public int hashCode() {
            int iHashCode = ((this.eligibleGuests.hashCode() * 31) + this.ineligibleGuests.hashCode()) * 31;
            String str = this.completionDeepLink;
            return iHashCode + (str == null ? 0 : str.hashCode());
        }

        @NotNull
        public String toString() {
            return "UserIsEligibleOnboardedNoGeniePlusAction(eligibleGuests=" + this.eligibleGuests + ", ineligibleGuests=" + this.ineligibleGuests + ", completionDeepLink=" + this.completionDeepLink + ")";
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(@NotNull Parcel dest, int flags) {
            Intrinsics.checkNotNullParameter(dest, "dest");
            Set<OrionGuestModel> set = this.eligibleGuests;
            dest.writeInt(set.size());
            Iterator<OrionGuestModel> it = set.iterator();
            while (it.hasNext()) {
                it.next().writeToParcel(dest, flags);
            }
            Set<OrionGuestModel> set2 = this.ineligibleGuests;
            dest.writeInt(set2.size());
            Iterator<OrionGuestModel> it2 = set2.iterator();
            while (it2.hasNext()) {
                it2.next().writeToParcel(dest, flags);
            }
            dest.writeString(this.completionDeepLink);
        }
    }

    @Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0010\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B;\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u000f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u000f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\b0\u0007HÆ\u0003J\u000b\u0010\u0016\u001a\u0004\u0018\u00010\bHÆ\u0003JE\u0010\u0017\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\bHÆ\u0001J\u0006\u0010\u0018\u001a\u00020\u0019J\u0013\u0010\u001a\u001a\u00020\u001b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001dHÖ\u0003J\t\u0010\u001e\u001a\u00020\u0019HÖ\u0001J\t\u0010\u001f\u001a\u00020\bHÖ\u0001J\u0016\u0010 \u001a\u00020!2\u0006\u0010\"\u001a\u00020#2\u0006\u0010$\u001a\u00020\u0019R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0017\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR\u0017\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0013\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012¨\u0006%"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/navigation/purchase/genie_plus/OrionGeniePlusPurchaseNavigationScreenAction$UserIsEligibleOnboardedSomeGeniePlusAction;", "Lcom/disney/wdpro/ma/orion/ui/navigation/purchase/genie_plus/OrionGeniePlusPurchaseNavigationScreenAction;", "eligibleGuests", "", "Lcom/disney/wdpro/ma/orion/ui/common/models/OrionGuestModel;", "ineligibleGuests", "needsGeniePlusIds", "", "", OrionDeepLinkConstants.COMPLETION_DEEP_LINK_KEY, "<init>", "(Ljava/util/Set;Ljava/util/Set;Ljava/util/List;Ljava/lang/String;)V", "getEligibleGuests", "()Ljava/util/Set;", "getIneligibleGuests", "getNeedsGeniePlusIds", "()Ljava/util/List;", "getCompletionDeepLink", "()Ljava/lang/String;", "component1", "component2", "component3", "component4", "copy", "describeContents", "", "equals", "", "other", "", "hashCode", "toString", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class UserIsEligibleOnboardedSomeGeniePlusAction extends OrionGeniePlusPurchaseNavigationScreenAction {
        public static final int $stable = 8;

        @NotNull
        public static final Parcelable.Creator<UserIsEligibleOnboardedSomeGeniePlusAction> CREATOR = new Creator();

        @Nullable
        private final String completionDeepLink;

        @NotNull
        private final Set<OrionGuestModel> eligibleGuests;

        @NotNull
        private final Set<OrionGuestModel> ineligibleGuests;

        @NotNull
        private final List<String> needsGeniePlusIds;

        @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
        public static final class Creator implements Parcelable.Creator<UserIsEligibleOnboardedSomeGeniePlusAction> {
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final UserIsEligibleOnboardedSomeGeniePlusAction createFromParcel(Parcel parcel) {
                Intrinsics.checkNotNullParameter(parcel, "parcel");
                int i = parcel.readInt();
                LinkedHashSet linkedHashSet = new LinkedHashSet(i);
                for (int i2 = 0; i2 != i; i2++) {
                    linkedHashSet.add(OrionGuestModel.CREATOR.createFromParcel(parcel));
                }
                int i3 = parcel.readInt();
                LinkedHashSet linkedHashSet2 = new LinkedHashSet(i3);
                for (int i4 = 0; i4 != i3; i4++) {
                    linkedHashSet2.add(OrionGuestModel.CREATOR.createFromParcel(parcel));
                }
                return new UserIsEligibleOnboardedSomeGeniePlusAction(linkedHashSet, linkedHashSet2, parcel.createStringArrayList(), parcel.readString());
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final UserIsEligibleOnboardedSomeGeniePlusAction[] newArray(int i) {
                return new UserIsEligibleOnboardedSomeGeniePlusAction[i];
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public UserIsEligibleOnboardedSomeGeniePlusAction(@NotNull Set<OrionGuestModel> set, @NotNull Set<OrionGuestModel> set2, @NotNull List<String> list, @Nullable String str) {
            super(null);
            Intrinsics.checkNotNullParameter(set, "eligibleGuests");
            Intrinsics.checkNotNullParameter(set2, "ineligibleGuests");
            Intrinsics.checkNotNullParameter(list, "needsGeniePlusIds");
            this.eligibleGuests = set;
            this.ineligibleGuests = set2;
            this.needsGeniePlusIds = list;
            this.completionDeepLink = str;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ UserIsEligibleOnboardedSomeGeniePlusAction copy$default(UserIsEligibleOnboardedSomeGeniePlusAction userIsEligibleOnboardedSomeGeniePlusAction, Set set, Set set2, List list, String str, int i, Object obj) {
            if ((i & 1) != 0) {
                set = userIsEligibleOnboardedSomeGeniePlusAction.eligibleGuests;
            }
            if ((i & 2) != 0) {
                set2 = userIsEligibleOnboardedSomeGeniePlusAction.ineligibleGuests;
            }
            if ((i & 4) != 0) {
                list = userIsEligibleOnboardedSomeGeniePlusAction.needsGeniePlusIds;
            }
            if ((i & 8) != 0) {
                str = userIsEligibleOnboardedSomeGeniePlusAction.completionDeepLink;
            }
            return userIsEligibleOnboardedSomeGeniePlusAction.copy(set, set2, list, str);
        }

        @NotNull
        public final Set<OrionGuestModel> component1() {
            return this.eligibleGuests;
        }

        @NotNull
        public final Set<OrionGuestModel> component2() {
            return this.ineligibleGuests;
        }

        @NotNull
        public final List<String> component3() {
            return this.needsGeniePlusIds;
        }

        @Nullable
        /* JADX INFO: renamed from: component4, reason: from getter */
        public final String getCompletionDeepLink() {
            return this.completionDeepLink;
        }

        @NotNull
        public final UserIsEligibleOnboardedSomeGeniePlusAction copy(@NotNull Set<OrionGuestModel> eligibleGuests, @NotNull Set<OrionGuestModel> ineligibleGuests, @NotNull List<String> needsGeniePlusIds, @Nullable String completionDeepLink) {
            Intrinsics.checkNotNullParameter(eligibleGuests, "eligibleGuests");
            Intrinsics.checkNotNullParameter(ineligibleGuests, "ineligibleGuests");
            Intrinsics.checkNotNullParameter(needsGeniePlusIds, "needsGeniePlusIds");
            return new UserIsEligibleOnboardedSomeGeniePlusAction(eligibleGuests, ineligibleGuests, needsGeniePlusIds, completionDeepLink);
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof UserIsEligibleOnboardedSomeGeniePlusAction)) {
                return false;
            }
            UserIsEligibleOnboardedSomeGeniePlusAction userIsEligibleOnboardedSomeGeniePlusAction = (UserIsEligibleOnboardedSomeGeniePlusAction) other;
            return Intrinsics.areEqual(this.eligibleGuests, userIsEligibleOnboardedSomeGeniePlusAction.eligibleGuests) && Intrinsics.areEqual(this.ineligibleGuests, userIsEligibleOnboardedSomeGeniePlusAction.ineligibleGuests) && Intrinsics.areEqual(this.needsGeniePlusIds, userIsEligibleOnboardedSomeGeniePlusAction.needsGeniePlusIds) && Intrinsics.areEqual(this.completionDeepLink, userIsEligibleOnboardedSomeGeniePlusAction.completionDeepLink);
        }

        @Nullable
        public final String getCompletionDeepLink() {
            return this.completionDeepLink;
        }

        @NotNull
        public final Set<OrionGuestModel> getEligibleGuests() {
            return this.eligibleGuests;
        }

        @NotNull
        public final Set<OrionGuestModel> getIneligibleGuests() {
            return this.ineligibleGuests;
        }

        @NotNull
        public final List<String> getNeedsGeniePlusIds() {
            return this.needsGeniePlusIds;
        }

        public int hashCode() {
            int iHashCode = ((((this.eligibleGuests.hashCode() * 31) + this.ineligibleGuests.hashCode()) * 31) + this.needsGeniePlusIds.hashCode()) * 31;
            String str = this.completionDeepLink;
            return iHashCode + (str == null ? 0 : str.hashCode());
        }

        @NotNull
        public String toString() {
            return "UserIsEligibleOnboardedSomeGeniePlusAction(eligibleGuests=" + this.eligibleGuests + ", ineligibleGuests=" + this.ineligibleGuests + ", needsGeniePlusIds=" + this.needsGeniePlusIds + ", completionDeepLink=" + this.completionDeepLink + ")";
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(@NotNull Parcel dest, int flags) {
            Intrinsics.checkNotNullParameter(dest, "dest");
            Set<OrionGuestModel> set = this.eligibleGuests;
            dest.writeInt(set.size());
            Iterator<OrionGuestModel> it = set.iterator();
            while (it.hasNext()) {
                it.next().writeToParcel(dest, flags);
            }
            Set<OrionGuestModel> set2 = this.ineligibleGuests;
            dest.writeInt(set2.size());
            Iterator<OrionGuestModel> it2 = set2.iterator();
            while (it2.hasNext()) {
                it2.next().writeToParcel(dest, flags);
            }
            dest.writeStringList(this.needsGeniePlusIds);
            dest.writeString(this.completionDeepLink);
        }
    }

    @Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B+\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J\u000f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J3\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0001J\u0006\u0010\u0013\u001a\u00020\u0014J\u0013\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0018HÖ\u0003J\t\u0010\u0019\u001a\u00020\u0014HÖ\u0001J\t\u0010\u001a\u001a\u00020\u001bHÖ\u0001J\u0016\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020\u0014R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0017\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\r¨\u0006!"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/navigation/purchase/genie_plus/OrionGeniePlusPurchaseNavigationScreenAction$UserIsIneligibleAction;", "Lcom/disney/wdpro/ma/orion/ui/navigation/purchase/genie_plus/OrionGeniePlusPurchaseNavigationScreenAction;", ServicesConstants.TYPE, "Lcom/disney/wdpro/ma/orion/domain/repositories/model/common/OrionUserEligibility$Type;", "eligibleGuests", "", "Lcom/disney/wdpro/ma/orion/ui/common/models/OrionGuestModel;", "ineligibleGuests", "<init>", "(Lcom/disney/wdpro/ma/orion/domain/repositories/model/common/OrionUserEligibility$Type;Ljava/util/Set;Ljava/util/Set;)V", "getType", "()Lcom/disney/wdpro/ma/orion/domain/repositories/model/common/OrionUserEligibility$Type;", "getEligibleGuests", "()Ljava/util/Set;", "getIneligibleGuests", "component1", "component2", "component3", "copy", "describeContents", "", "equals", "", "other", "", "hashCode", "toString", "", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class UserIsIneligibleAction extends OrionGeniePlusPurchaseNavigationScreenAction {
        public static final int $stable = 8;

        @NotNull
        public static final Parcelable.Creator<UserIsIneligibleAction> CREATOR = new Creator();

        @NotNull
        private final Set<OrionGuestModel> eligibleGuests;

        @NotNull
        private final Set<OrionGuestModel> ineligibleGuests;

        @NotNull
        private final OrionUserEligibility.Type type;

        @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
        public static final class Creator implements Parcelable.Creator<UserIsIneligibleAction> {
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final UserIsIneligibleAction createFromParcel(Parcel parcel) {
                Intrinsics.checkNotNullParameter(parcel, "parcel");
                OrionUserEligibility.Type parcelable = parcel.readParcelable(UserIsIneligibleAction.class.getClassLoader());
                int i = parcel.readInt();
                LinkedHashSet linkedHashSet = new LinkedHashSet(i);
                for (int i2 = 0; i2 != i; i2++) {
                    linkedHashSet.add(OrionGuestModel.CREATOR.createFromParcel(parcel));
                }
                int i3 = parcel.readInt();
                LinkedHashSet linkedHashSet2 = new LinkedHashSet(i3);
                for (int i4 = 0; i4 != i3; i4++) {
                    linkedHashSet2.add(OrionGuestModel.CREATOR.createFromParcel(parcel));
                }
                return new UserIsIneligibleAction(parcelable, linkedHashSet, linkedHashSet2);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final UserIsIneligibleAction[] newArray(int i) {
                return new UserIsIneligibleAction[i];
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public UserIsIneligibleAction(@NotNull OrionUserEligibility.Type type, @NotNull Set<OrionGuestModel> set, @NotNull Set<OrionGuestModel> set2) {
            super(null);
            Intrinsics.checkNotNullParameter(type, ServicesConstants.TYPE);
            Intrinsics.checkNotNullParameter(set, "eligibleGuests");
            Intrinsics.checkNotNullParameter(set2, "ineligibleGuests");
            this.type = type;
            this.eligibleGuests = set;
            this.ineligibleGuests = set2;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ UserIsIneligibleAction copy$default(UserIsIneligibleAction userIsIneligibleAction, OrionUserEligibility.Type type, Set set, Set set2, int i, Object obj) {
            if ((i & 1) != 0) {
                type = userIsIneligibleAction.type;
            }
            if ((i & 2) != 0) {
                set = userIsIneligibleAction.eligibleGuests;
            }
            if ((i & 4) != 0) {
                set2 = userIsIneligibleAction.ineligibleGuests;
            }
            return userIsIneligibleAction.copy(type, set, set2);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final OrionUserEligibility.Type getType() {
            return this.type;
        }

        @NotNull
        public final Set<OrionGuestModel> component2() {
            return this.eligibleGuests;
        }

        @NotNull
        public final Set<OrionGuestModel> component3() {
            return this.ineligibleGuests;
        }

        @NotNull
        public final UserIsIneligibleAction copy(@NotNull OrionUserEligibility.Type type, @NotNull Set<OrionGuestModel> eligibleGuests, @NotNull Set<OrionGuestModel> ineligibleGuests) {
            Intrinsics.checkNotNullParameter(type, ServicesConstants.TYPE);
            Intrinsics.checkNotNullParameter(eligibleGuests, "eligibleGuests");
            Intrinsics.checkNotNullParameter(ineligibleGuests, "ineligibleGuests");
            return new UserIsIneligibleAction(type, eligibleGuests, ineligibleGuests);
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof UserIsIneligibleAction)) {
                return false;
            }
            UserIsIneligibleAction userIsIneligibleAction = (UserIsIneligibleAction) other;
            return this.type == userIsIneligibleAction.type && Intrinsics.areEqual(this.eligibleGuests, userIsIneligibleAction.eligibleGuests) && Intrinsics.areEqual(this.ineligibleGuests, userIsIneligibleAction.ineligibleGuests);
        }

        @NotNull
        public final Set<OrionGuestModel> getEligibleGuests() {
            return this.eligibleGuests;
        }

        @NotNull
        public final Set<OrionGuestModel> getIneligibleGuests() {
            return this.ineligibleGuests;
        }

        @NotNull
        public final OrionUserEligibility.Type getType() {
            return this.type;
        }

        public int hashCode() {
            return (((this.type.hashCode() * 31) + this.eligibleGuests.hashCode()) * 31) + this.ineligibleGuests.hashCode();
        }

        @NotNull
        public String toString() {
            return "UserIsIneligibleAction(type=" + this.type + ", eligibleGuests=" + this.eligibleGuests + ", ineligibleGuests=" + this.ineligibleGuests + ")";
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(@NotNull Parcel dest, int flags) {
            Intrinsics.checkNotNullParameter(dest, "dest");
            dest.writeParcelable(this.type, flags);
            Set<OrionGuestModel> set = this.eligibleGuests;
            dest.writeInt(set.size());
            Iterator<OrionGuestModel> it = set.iterator();
            while (it.hasNext()) {
                it.next().writeToParcel(dest, flags);
            }
            Set<OrionGuestModel> set2 = this.ineligibleGuests;
            dest.writeInt(set2.size());
            Iterator<OrionGuestModel> it2 = set2.iterator();
            while (it2.hasNext()) {
                it2.next().writeToParcel(dest, flags);
            }
        }
    }

    @Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u000e\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B-\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u000f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0004HÆ\u0003J5\u0010\u0011\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0004HÆ\u0001J\u0006\u0010\u0012\u001a\u00020\u0013J\u0013\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017HÖ\u0003J\t\u0010\u0018\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0019\u001a\u00020\u0004HÖ\u0001J\u0016\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u0013R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0017\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u001f"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/navigation/purchase/genie_plus/OrionGeniePlusPurchaseNavigationScreenAction$ViewedIntroAction;", "Lcom/disney/wdpro/ma/orion/ui/navigation/purchase/genie_plus/OrionGeniePlusPurchaseNavigationScreenAction;", "onboardedIds", "", "", "needsGeniePlusIds", OrionDeepLinkConstants.COMPLETION_DEEP_LINK_KEY, "<init>", "(Ljava/util/List;Ljava/util/List;Ljava/lang/String;)V", "getOnboardedIds", "()Ljava/util/List;", "getNeedsGeniePlusIds", "getCompletionDeepLink", "()Ljava/lang/String;", "component1", "component2", "component3", "copy", "describeContents", "", "equals", "", "other", "", "hashCode", "toString", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class ViewedIntroAction extends OrionGeniePlusPurchaseNavigationScreenAction {
        public static final int $stable = 8;

        @NotNull
        public static final Parcelable.Creator<ViewedIntroAction> CREATOR = new Creator();

        @Nullable
        private final String completionDeepLink;

        @NotNull
        private final List<String> needsGeniePlusIds;

        @NotNull
        private final List<String> onboardedIds;

        @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
        public static final class Creator implements Parcelable.Creator<ViewedIntroAction> {
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final ViewedIntroAction createFromParcel(Parcel parcel) {
                Intrinsics.checkNotNullParameter(parcel, "parcel");
                return new ViewedIntroAction(parcel.createStringArrayList(), parcel.createStringArrayList(), parcel.readString());
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final ViewedIntroAction[] newArray(int i) {
                return new ViewedIntroAction[i];
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ViewedIntroAction(@NotNull List<String> list, @NotNull List<String> list2, @Nullable String str) {
            super(null);
            Intrinsics.checkNotNullParameter(list, "onboardedIds");
            Intrinsics.checkNotNullParameter(list2, "needsGeniePlusIds");
            this.onboardedIds = list;
            this.needsGeniePlusIds = list2;
            this.completionDeepLink = str;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ ViewedIntroAction copy$default(ViewedIntroAction viewedIntroAction, List list, List list2, String str, int i, Object obj) {
            if ((i & 1) != 0) {
                list = viewedIntroAction.onboardedIds;
            }
            if ((i & 2) != 0) {
                list2 = viewedIntroAction.needsGeniePlusIds;
            }
            if ((i & 4) != 0) {
                str = viewedIntroAction.completionDeepLink;
            }
            return viewedIntroAction.copy(list, list2, str);
        }

        @NotNull
        public final List<String> component1() {
            return this.onboardedIds;
        }

        @NotNull
        public final List<String> component2() {
            return this.needsGeniePlusIds;
        }

        @Nullable
        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getCompletionDeepLink() {
            return this.completionDeepLink;
        }

        @NotNull
        public final ViewedIntroAction copy(@NotNull List<String> onboardedIds, @NotNull List<String> needsGeniePlusIds, @Nullable String completionDeepLink) {
            Intrinsics.checkNotNullParameter(onboardedIds, "onboardedIds");
            Intrinsics.checkNotNullParameter(needsGeniePlusIds, "needsGeniePlusIds");
            return new ViewedIntroAction(onboardedIds, needsGeniePlusIds, completionDeepLink);
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ViewedIntroAction)) {
                return false;
            }
            ViewedIntroAction viewedIntroAction = (ViewedIntroAction) other;
            return Intrinsics.areEqual(this.onboardedIds, viewedIntroAction.onboardedIds) && Intrinsics.areEqual(this.needsGeniePlusIds, viewedIntroAction.needsGeniePlusIds) && Intrinsics.areEqual(this.completionDeepLink, viewedIntroAction.completionDeepLink);
        }

        @Nullable
        public final String getCompletionDeepLink() {
            return this.completionDeepLink;
        }

        @NotNull
        public final List<String> getNeedsGeniePlusIds() {
            return this.needsGeniePlusIds;
        }

        @NotNull
        public final List<String> getOnboardedIds() {
            return this.onboardedIds;
        }

        public int hashCode() {
            int iHashCode = ((this.onboardedIds.hashCode() * 31) + this.needsGeniePlusIds.hashCode()) * 31;
            String str = this.completionDeepLink;
            return iHashCode + (str == null ? 0 : str.hashCode());
        }

        @NotNull
        public String toString() {
            return "ViewedIntroAction(onboardedIds=" + this.onboardedIds + ", needsGeniePlusIds=" + this.needsGeniePlusIds + ", completionDeepLink=" + this.completionDeepLink + ")";
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(@NotNull Parcel dest, int flags) {
            Intrinsics.checkNotNullParameter(dest, "dest");
            dest.writeStringList(this.onboardedIds);
            dest.writeStringList(this.needsGeniePlusIds);
            dest.writeString(this.completionDeepLink);
        }
    }

    public /* synthetic */ OrionGeniePlusPurchaseNavigationScreenAction(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    private OrionGeniePlusPurchaseNavigationScreenAction() {
    }

    @Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B)\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\b0\u0007HÆ\u0003J/\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007HÆ\u0001J\u0006\u0010\u0015\u001a\u00020\u0016J\u0013\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u001aHÖ\u0003J\t\u0010\u001b\u001a\u00020\u0016HÖ\u0001J\t\u0010\u001c\u001a\u00020\u0005HÖ\u0001J\u0016\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020 2\u0006\u0010!\u001a\u00020\u0016R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0017\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010¨\u0006\""}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/navigation/purchase/genie_plus/OrionGeniePlusPurchaseNavigationScreenAction$PricingSegmentSelectedAction;", "Lcom/disney/wdpro/ma/orion/ui/navigation/purchase/genie_plus/OrionGeniePlusPurchaseNavigationScreenAction;", "data", "Lcom/disney/wdpro/ma/orion/ui/pricing_segments/adapter/delegates/models/MAPricingSegmentsSectionData;", OrionDeepLinkConstants.COMPLETION_DEEP_LINK_KEY, "", "ineligibleGuests", "", "Lcom/disney/wdpro/ma/orion/ui/common/models/OrionGuestModel;", "<init>", "(Lcom/disney/wdpro/ma/orion/ui/pricing_segments/adapter/delegates/models/MAPricingSegmentsSectionData;Ljava/lang/String;Ljava/util/Set;)V", "getData", "()Lcom/disney/wdpro/ma/orion/ui/pricing_segments/adapter/delegates/models/MAPricingSegmentsSectionData;", "getCompletionDeepLink", "()Ljava/lang/String;", "getIneligibleGuests", "()Ljava/util/Set;", "component1", "component2", "component3", "copy", "describeContents", "", "equals", "", "other", "", "hashCode", "toString", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class PricingSegmentSelectedAction extends OrionGeniePlusPurchaseNavigationScreenAction {
        public static final int $stable = 8;

        @NotNull
        public static final Parcelable.Creator<PricingSegmentSelectedAction> CREATOR = new Creator();

        @Nullable
        private final String completionDeepLink;

        @NotNull
        private final MAPricingSegmentsSectionData data;

        @NotNull
        private final Set<OrionGuestModel> ineligibleGuests;

        @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
        public static final class Creator implements Parcelable.Creator<PricingSegmentSelectedAction> {
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final PricingSegmentSelectedAction createFromParcel(Parcel parcel) {
                Intrinsics.checkNotNullParameter(parcel, "parcel");
                MAPricingSegmentsSectionData mAPricingSegmentsSectionDataCreateFromParcel = MAPricingSegmentsSectionData.CREATOR.createFromParcel(parcel);
                String string = parcel.readString();
                int i = parcel.readInt();
                LinkedHashSet linkedHashSet = new LinkedHashSet(i);
                for (int i2 = 0; i2 != i; i2++) {
                    linkedHashSet.add(OrionGuestModel.CREATOR.createFromParcel(parcel));
                }
                return new PricingSegmentSelectedAction(mAPricingSegmentsSectionDataCreateFromParcel, string, linkedHashSet);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final PricingSegmentSelectedAction[] newArray(int i) {
                return new PricingSegmentSelectedAction[i];
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public PricingSegmentSelectedAction(@NotNull MAPricingSegmentsSectionData mAPricingSegmentsSectionData, @Nullable String str, @NotNull Set<OrionGuestModel> set) {
            super(null);
            Intrinsics.checkNotNullParameter(mAPricingSegmentsSectionData, "data");
            Intrinsics.checkNotNullParameter(set, "ineligibleGuests");
            this.data = mAPricingSegmentsSectionData;
            this.completionDeepLink = str;
            this.ineligibleGuests = set;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ PricingSegmentSelectedAction copy$default(PricingSegmentSelectedAction pricingSegmentSelectedAction, MAPricingSegmentsSectionData mAPricingSegmentsSectionData, String str, Set set, int i, Object obj) {
            if ((i & 1) != 0) {
                mAPricingSegmentsSectionData = pricingSegmentSelectedAction.data;
            }
            if ((i & 2) != 0) {
                str = pricingSegmentSelectedAction.completionDeepLink;
            }
            if ((i & 4) != 0) {
                set = pricingSegmentSelectedAction.ineligibleGuests;
            }
            return pricingSegmentSelectedAction.copy(mAPricingSegmentsSectionData, str, set);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final MAPricingSegmentsSectionData getData() {
            return this.data;
        }

        @Nullable
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getCompletionDeepLink() {
            return this.completionDeepLink;
        }

        @NotNull
        public final Set<OrionGuestModel> component3() {
            return this.ineligibleGuests;
        }

        @NotNull
        public final PricingSegmentSelectedAction copy(@NotNull MAPricingSegmentsSectionData data, @Nullable String completionDeepLink, @NotNull Set<OrionGuestModel> ineligibleGuests) {
            Intrinsics.checkNotNullParameter(data, "data");
            Intrinsics.checkNotNullParameter(ineligibleGuests, "ineligibleGuests");
            return new PricingSegmentSelectedAction(data, completionDeepLink, ineligibleGuests);
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof PricingSegmentSelectedAction)) {
                return false;
            }
            PricingSegmentSelectedAction pricingSegmentSelectedAction = (PricingSegmentSelectedAction) other;
            return Intrinsics.areEqual(this.data, pricingSegmentSelectedAction.data) && Intrinsics.areEqual(this.completionDeepLink, pricingSegmentSelectedAction.completionDeepLink) && Intrinsics.areEqual(this.ineligibleGuests, pricingSegmentSelectedAction.ineligibleGuests);
        }

        @Nullable
        public final String getCompletionDeepLink() {
            return this.completionDeepLink;
        }

        @NotNull
        public final MAPricingSegmentsSectionData getData() {
            return this.data;
        }

        @NotNull
        public final Set<OrionGuestModel> getIneligibleGuests() {
            return this.ineligibleGuests;
        }

        public int hashCode() {
            int iHashCode = this.data.hashCode() * 31;
            String str = this.completionDeepLink;
            return ((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.ineligibleGuests.hashCode();
        }

        @NotNull
        public String toString() {
            return "PricingSegmentSelectedAction(data=" + this.data + ", completionDeepLink=" + this.completionDeepLink + ", ineligibleGuests=" + this.ineligibleGuests + ")";
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(@NotNull Parcel dest, int flags) {
            Intrinsics.checkNotNullParameter(dest, "dest");
            this.data.writeToParcel(dest, flags);
            dest.writeString(this.completionDeepLink);
            Set<OrionGuestModel> set = this.ineligibleGuests;
            dest.writeInt(set.size());
            Iterator<OrionGuestModel> it = set.iterator();
            while (it.hasNext()) {
                it.next().writeToParcel(dest, flags);
            }
        }

        public /* synthetic */ PricingSegmentSelectedAction(MAPricingSegmentsSectionData mAPricingSegmentsSectionData, String str, Set set, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(mAPricingSegmentsSectionData, (i & 2) != 0 ? null : str, set);
        }
    }
}
