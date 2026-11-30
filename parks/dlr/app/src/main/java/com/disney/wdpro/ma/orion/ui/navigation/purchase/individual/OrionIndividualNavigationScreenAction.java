package com.disney.wdpro.ma.orion.ui.navigation.purchase.individual;

import android.os.Parcel;
import android.os.Parcelable;
import com.disney.wdpro.ma.orion.domain.repositories.guest.model.OrionSegment;
import com.disney.wdpro.ma.orion.domain.repositories.model.common.OrionProductType;
import com.disney.wdpro.ma.orion.domain.repositories.model.common.OrionUserEligibility;
import com.disney.wdpro.ma.orion.ui.common.deeplinks.OrionDeepLinkConstants;
import com.disney.wdpro.ma.orion.ui.common.models.OrionFacilityInfo;
import com.disney.wdpro.ma.orion.ui.common.models.OrionGuestModel;
import com.disney.wdpro.ma.orion.ui.jam.config.OrionJamNavData;
import com.disney.wdpro.ma.support.navigation.ScreenAction;
import com.disney.wdpro.opp.dine.data.services.util.ServicesConstants;
import java.time.LocalTime;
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
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u00012\u00020\u0002:\u000b\u0005\u0006\u0007\b\t\n\u000b\f\r\u000e\u000fB\t\b\u0004¢\u0006\u0004\b\u0003\u0010\u0004\u0082\u0001\u000b\u0010\u0011\u0012\u0013\u0014\u0015\u0016\u0017\u0018\u0019\u001a¨\u0006\u001b"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/navigation/purchase/individual/OrionIndividualNavigationScreenAction;", "Lcom/disney/wdpro/ma/support/navigation/ScreenAction;", "Landroid/os/Parcelable;", "<init>", "()V", "IntroAction", "SkipIntroAction", "IntroSeenAction", "IsEligibleButNotOnboardedAction", "IsEligibleAndOnboardedAction", "PartySelectedAction", "TimerExpiredAction", "EligibleTimeSelectedAction", "UserIsIneligibleAction", "ConflictsEncounteredAction", "EligibilityAction", "Lcom/disney/wdpro/ma/orion/ui/navigation/purchase/individual/OrionIndividualNavigationScreenAction$ConflictsEncounteredAction;", "Lcom/disney/wdpro/ma/orion/ui/navigation/purchase/individual/OrionIndividualNavigationScreenAction$EligibilityAction;", "Lcom/disney/wdpro/ma/orion/ui/navigation/purchase/individual/OrionIndividualNavigationScreenAction$EligibleTimeSelectedAction;", "Lcom/disney/wdpro/ma/orion/ui/navigation/purchase/individual/OrionIndividualNavigationScreenAction$IntroAction;", "Lcom/disney/wdpro/ma/orion/ui/navigation/purchase/individual/OrionIndividualNavigationScreenAction$IntroSeenAction;", "Lcom/disney/wdpro/ma/orion/ui/navigation/purchase/individual/OrionIndividualNavigationScreenAction$IsEligibleAndOnboardedAction;", "Lcom/disney/wdpro/ma/orion/ui/navigation/purchase/individual/OrionIndividualNavigationScreenAction$IsEligibleButNotOnboardedAction;", "Lcom/disney/wdpro/ma/orion/ui/navigation/purchase/individual/OrionIndividualNavigationScreenAction$PartySelectedAction;", "Lcom/disney/wdpro/ma/orion/ui/navigation/purchase/individual/OrionIndividualNavigationScreenAction$SkipIntroAction;", "Lcom/disney/wdpro/ma/orion/ui/navigation/purchase/individual/OrionIndividualNavigationScreenAction$TimerExpiredAction;", "Lcom/disney/wdpro/ma/orion/ui/navigation/purchase/individual/OrionIndividualNavigationScreenAction$UserIsIneligibleAction;", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public abstract class OrionIndividualNavigationScreenAction implements ScreenAction, Parcelable {
    public static final int $stable = 0;

    @Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0012\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B=\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0001\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\b\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u000f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0001HÆ\u0003J\t\u0010\u0019\u001a\u00020\bHÆ\u0003J\u000b\u0010\u001a\u001a\u0004\u0018\u00010\nHÆ\u0003JI\u0010\u001b\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00012\b\b\u0002\u0010\u0007\u001a\u00020\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\nHÆ\u0001J\u0006\u0010\u001c\u001a\u00020\u001dJ\u0013\u0010\u001e\u001a\u00020\u001f2\b\u0010 \u001a\u0004\u0018\u00010!HÖ\u0003J\t\u0010\"\u001a\u00020\u001dHÖ\u0001J\t\u0010#\u001a\u00020\nHÖ\u0001J\u0016\u0010$\u001a\u00020%2\u0006\u0010&\u001a\u00020'2\u0006\u0010(\u001a\u00020\u001dR\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0017\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000eR\u0011\u0010\u0006\u001a\u00020\u0001¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0013\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015¨\u0006)"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/navigation/purchase/individual/OrionIndividualNavigationScreenAction$ConflictsEncounteredAction;", "Lcom/disney/wdpro/ma/orion/ui/navigation/purchase/individual/OrionIndividualNavigationScreenAction;", "eligibleGuests", "", "Lcom/disney/wdpro/ma/orion/ui/common/models/OrionGuestModel;", "ineligibleGuests", "nextAction", "navData", "Lcom/disney/wdpro/ma/orion/ui/jam/config/OrionJamNavData;", OrionDeepLinkConstants.COMPLETION_DEEP_LINK_KEY, "", "<init>", "(Ljava/util/Set;Ljava/util/Set;Lcom/disney/wdpro/ma/orion/ui/navigation/purchase/individual/OrionIndividualNavigationScreenAction;Lcom/disney/wdpro/ma/orion/ui/jam/config/OrionJamNavData;Ljava/lang/String;)V", "getEligibleGuests", "()Ljava/util/Set;", "getIneligibleGuests", "getNextAction", "()Lcom/disney/wdpro/ma/orion/ui/navigation/purchase/individual/OrionIndividualNavigationScreenAction;", "getNavData", "()Lcom/disney/wdpro/ma/orion/ui/jam/config/OrionJamNavData;", "getCompletionDeepLink", "()Ljava/lang/String;", "component1", "component2", "component3", "component4", "component5", "copy", "describeContents", "", "equals", "", "other", "", "hashCode", "toString", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class ConflictsEncounteredAction extends OrionIndividualNavigationScreenAction {
        public static final int $stable = 8;

        @NotNull
        public static final Parcelable.Creator<ConflictsEncounteredAction> CREATOR = new Creator();

        @Nullable
        private final String completionDeepLink;

        @NotNull
        private final Set<OrionGuestModel> eligibleGuests;

        @NotNull
        private final Set<OrionGuestModel> ineligibleGuests;

        @NotNull
        private final OrionJamNavData navData;

        @NotNull
        private final OrionIndividualNavigationScreenAction nextAction;

        @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
        public static final class Creator implements Parcelable.Creator<ConflictsEncounteredAction> {
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final ConflictsEncounteredAction createFromParcel(Parcel parcel) {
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
                return new ConflictsEncounteredAction(linkedHashSet, linkedHashSet2, (OrionIndividualNavigationScreenAction) parcel.readParcelable(ConflictsEncounteredAction.class.getClassLoader()), OrionJamNavData.CREATOR.createFromParcel(parcel), parcel.readString());
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final ConflictsEncounteredAction[] newArray(int i) {
                return new ConflictsEncounteredAction[i];
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ConflictsEncounteredAction(@NotNull Set<OrionGuestModel> set, @NotNull Set<OrionGuestModel> set2, @NotNull OrionIndividualNavigationScreenAction orionIndividualNavigationScreenAction, @NotNull OrionJamNavData orionJamNavData, @Nullable String str) {
            super(null);
            Intrinsics.checkNotNullParameter(set, "eligibleGuests");
            Intrinsics.checkNotNullParameter(set2, "ineligibleGuests");
            Intrinsics.checkNotNullParameter(orionIndividualNavigationScreenAction, "nextAction");
            Intrinsics.checkNotNullParameter(orionJamNavData, "navData");
            this.eligibleGuests = set;
            this.ineligibleGuests = set2;
            this.nextAction = orionIndividualNavigationScreenAction;
            this.navData = orionJamNavData;
            this.completionDeepLink = str;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ ConflictsEncounteredAction copy$default(ConflictsEncounteredAction conflictsEncounteredAction, Set set, Set set2, OrionIndividualNavigationScreenAction orionIndividualNavigationScreenAction, OrionJamNavData orionJamNavData, String str, int i, Object obj) {
            if ((i & 1) != 0) {
                set = conflictsEncounteredAction.eligibleGuests;
            }
            if ((i & 2) != 0) {
                set2 = conflictsEncounteredAction.ineligibleGuests;
            }
            if ((i & 4) != 0) {
                orionIndividualNavigationScreenAction = conflictsEncounteredAction.nextAction;
            }
            if ((i & 8) != 0) {
                orionJamNavData = conflictsEncounteredAction.navData;
            }
            if ((i & 16) != 0) {
                str = conflictsEncounteredAction.completionDeepLink;
            }
            String str2 = str;
            OrionIndividualNavigationScreenAction orionIndividualNavigationScreenAction2 = orionIndividualNavigationScreenAction;
            return conflictsEncounteredAction.copy(set, set2, orionIndividualNavigationScreenAction2, orionJamNavData, str2);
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
        /* JADX INFO: renamed from: component3, reason: from getter */
        public final OrionIndividualNavigationScreenAction getNextAction() {
            return this.nextAction;
        }

        @NotNull
        /* JADX INFO: renamed from: component4, reason: from getter */
        public final OrionJamNavData getNavData() {
            return this.navData;
        }

        @Nullable
        /* JADX INFO: renamed from: component5, reason: from getter */
        public final String getCompletionDeepLink() {
            return this.completionDeepLink;
        }

        @NotNull
        public final ConflictsEncounteredAction copy(@NotNull Set<OrionGuestModel> eligibleGuests, @NotNull Set<OrionGuestModel> ineligibleGuests, @NotNull OrionIndividualNavigationScreenAction nextAction, @NotNull OrionJamNavData navData, @Nullable String completionDeepLink) {
            Intrinsics.checkNotNullParameter(eligibleGuests, "eligibleGuests");
            Intrinsics.checkNotNullParameter(ineligibleGuests, "ineligibleGuests");
            Intrinsics.checkNotNullParameter(nextAction, "nextAction");
            Intrinsics.checkNotNullParameter(navData, "navData");
            return new ConflictsEncounteredAction(eligibleGuests, ineligibleGuests, nextAction, navData, completionDeepLink);
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ConflictsEncounteredAction)) {
                return false;
            }
            ConflictsEncounteredAction conflictsEncounteredAction = (ConflictsEncounteredAction) other;
            return Intrinsics.areEqual(this.eligibleGuests, conflictsEncounteredAction.eligibleGuests) && Intrinsics.areEqual(this.ineligibleGuests, conflictsEncounteredAction.ineligibleGuests) && Intrinsics.areEqual(this.nextAction, conflictsEncounteredAction.nextAction) && Intrinsics.areEqual(this.navData, conflictsEncounteredAction.navData) && Intrinsics.areEqual(this.completionDeepLink, conflictsEncounteredAction.completionDeepLink);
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
        public final OrionJamNavData getNavData() {
            return this.navData;
        }

        @NotNull
        public final OrionIndividualNavigationScreenAction getNextAction() {
            return this.nextAction;
        }

        public int hashCode() {
            int iHashCode = ((((((this.eligibleGuests.hashCode() * 31) + this.ineligibleGuests.hashCode()) * 31) + this.nextAction.hashCode()) * 31) + this.navData.hashCode()) * 31;
            String str = this.completionDeepLink;
            return iHashCode + (str == null ? 0 : str.hashCode());
        }

        @NotNull
        public String toString() {
            return "ConflictsEncounteredAction(eligibleGuests=" + this.eligibleGuests + ", ineligibleGuests=" + this.ineligibleGuests + ", nextAction=" + this.nextAction + ", navData=" + this.navData + ", completionDeepLink=" + this.completionDeepLink + ")";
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
            dest.writeParcelable(this.nextAction, flags);
            this.navData.writeToParcel(dest, flags);
            dest.writeString(this.completionDeepLink);
        }
    }

    @Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0002\b\u001d\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001Bi\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\n\u001a\u00020\u0003\u0012\u0006\u0010\u000b\u001a\u00020\u0003\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u0003\u0012\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e\u0012\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e¢\u0006\u0004\b\u0011\u0010\u0012J\t\u0010!\u001a\u00020\u0003HÆ\u0003J\t\u0010\"\u001a\u00020\u0003HÆ\u0003J\u000b\u0010#\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\t\u0010$\u001a\u00020\bHÆ\u0003J\u000b\u0010%\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010&\u001a\u00020\u0003HÆ\u0003J\t\u0010'\u001a\u00020\u0003HÆ\u0003J\u000b\u0010(\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000f\u0010)\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000eHÆ\u0003J\u000f\u0010*\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000eHÆ\u0003J\u007f\u0010+\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\b\b\u0002\u0010\u0007\u001a\u00020\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\n\u001a\u00020\u00032\b\b\u0002\u0010\u000b\u001a\u00020\u00032\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00032\u000e\b\u0002\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e2\u000e\b\u0002\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000eHÆ\u0001J\u0006\u0010,\u001a\u00020-J\u0013\u0010.\u001a\u00020/2\b\u00100\u001a\u0004\u0018\u000101HÖ\u0003J\t\u00102\u001a\u00020-HÖ\u0001J\t\u00103\u001a\u00020\u0003HÖ\u0001J\u0016\u00104\u001a\u0002052\u0006\u00106\u001a\u0002072\u0006\u00108\u001a\u00020-R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0014R\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0013\u0010\t\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0014R\u0011\u0010\n\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0014R\u0011\u0010\u000b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0014R\u0013\u0010\f\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u0014R\u0017\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001fR\u0017\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u001f¨\u00069"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/navigation/purchase/individual/OrionIndividualNavigationScreenAction$EligibleTimeSelectedAction;", "Lcom/disney/wdpro/ma/orion/ui/navigation/purchase/individual/OrionIndividualNavigationScreenAction;", "activeGuestId", "", "productId", "facilityInfo", "Lcom/disney/wdpro/ma/orion/ui/common/models/OrionFacilityInfo;", OrionDeepLinkConstants.AVAIL_TIME_KEY, "Ljava/time/LocalTime;", OrionDeepLinkConstants.COMPLETION_DEEP_LINK_KEY, "attractionName", "parkName", "parkId", "eligibleGuests", "", "Lcom/disney/wdpro/ma/orion/ui/common/models/OrionGuestModel;", "ineligibleGuests", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/ma/orion/ui/common/models/OrionFacilityInfo;Ljava/time/LocalTime;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/Set;Ljava/util/Set;)V", "getActiveGuestId", "()Ljava/lang/String;", "getProductId", "getFacilityInfo", "()Lcom/disney/wdpro/ma/orion/ui/common/models/OrionFacilityInfo;", "getAvailTime", "()Ljava/time/LocalTime;", "getCompletionDeepLink", "getAttractionName", "getParkName", "getParkId", "getEligibleGuests", "()Ljava/util/Set;", "getIneligibleGuests", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "copy", "describeContents", "", "equals", "", "other", "", "hashCode", "toString", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class EligibleTimeSelectedAction extends OrionIndividualNavigationScreenAction {
        public static final int $stable = 8;

        @NotNull
        public static final Parcelable.Creator<EligibleTimeSelectedAction> CREATOR = new Creator();

        @NotNull
        private final String activeGuestId;

        @NotNull
        private final String attractionName;

        @NotNull
        private final LocalTime availTime;

        @Nullable
        private final String completionDeepLink;

        @NotNull
        private final Set<OrionGuestModel> eligibleGuests;

        @Nullable
        private final OrionFacilityInfo facilityInfo;

        @NotNull
        private final Set<OrionGuestModel> ineligibleGuests;

        @Nullable
        private final String parkId;

        @NotNull
        private final String parkName;

        @NotNull
        private final String productId;

        @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
        public static final class Creator implements Parcelable.Creator<EligibleTimeSelectedAction> {
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final EligibleTimeSelectedAction createFromParcel(Parcel parcel) {
                Intrinsics.checkNotNullParameter(parcel, "parcel");
                String string = parcel.readString();
                String string2 = parcel.readString();
                OrionFacilityInfo orionFacilityInfoCreateFromParcel = parcel.readInt() == 0 ? null : OrionFacilityInfo.CREATOR.createFromParcel(parcel);
                LocalTime localTime = (LocalTime) parcel.readSerializable();
                String string3 = parcel.readString();
                String string4 = parcel.readString();
                String string5 = parcel.readString();
                String string6 = parcel.readString();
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
                return new EligibleTimeSelectedAction(string, string2, orionFacilityInfoCreateFromParcel, localTime, string3, string4, string5, string6, linkedHashSet, linkedHashSet2);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final EligibleTimeSelectedAction[] newArray(int i) {
                return new EligibleTimeSelectedAction[i];
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public EligibleTimeSelectedAction(@NotNull String str, @NotNull String str2, @Nullable OrionFacilityInfo orionFacilityInfo, @NotNull LocalTime localTime, @Nullable String str3, @NotNull String str4, @NotNull String str5, @Nullable String str6, @NotNull Set<OrionGuestModel> set, @NotNull Set<OrionGuestModel> set2) {
            super(null);
            Intrinsics.checkNotNullParameter(str, "activeGuestId");
            Intrinsics.checkNotNullParameter(str2, "productId");
            Intrinsics.checkNotNullParameter(localTime, OrionDeepLinkConstants.AVAIL_TIME_KEY);
            Intrinsics.checkNotNullParameter(str4, "attractionName");
            Intrinsics.checkNotNullParameter(str5, "parkName");
            Intrinsics.checkNotNullParameter(set, "eligibleGuests");
            Intrinsics.checkNotNullParameter(set2, "ineligibleGuests");
            this.activeGuestId = str;
            this.productId = str2;
            this.facilityInfo = orionFacilityInfo;
            this.availTime = localTime;
            this.completionDeepLink = str3;
            this.attractionName = str4;
            this.parkName = str5;
            this.parkId = str6;
            this.eligibleGuests = set;
            this.ineligibleGuests = set2;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ EligibleTimeSelectedAction copy$default(EligibleTimeSelectedAction eligibleTimeSelectedAction, String str, String str2, OrionFacilityInfo orionFacilityInfo, LocalTime localTime, String str3, String str4, String str5, String str6, Set set, Set set2, int i, Object obj) {
            if ((i & 1) != 0) {
                str = eligibleTimeSelectedAction.activeGuestId;
            }
            if ((i & 2) != 0) {
                str2 = eligibleTimeSelectedAction.productId;
            }
            if ((i & 4) != 0) {
                orionFacilityInfo = eligibleTimeSelectedAction.facilityInfo;
            }
            if ((i & 8) != 0) {
                localTime = eligibleTimeSelectedAction.availTime;
            }
            if ((i & 16) != 0) {
                str3 = eligibleTimeSelectedAction.completionDeepLink;
            }
            if ((i & 32) != 0) {
                str4 = eligibleTimeSelectedAction.attractionName;
            }
            if ((i & 64) != 0) {
                str5 = eligibleTimeSelectedAction.parkName;
            }
            if ((i & 128) != 0) {
                str6 = eligibleTimeSelectedAction.parkId;
            }
            if ((i & 256) != 0) {
                set = eligibleTimeSelectedAction.eligibleGuests;
            }
            if ((i & 512) != 0) {
                set2 = eligibleTimeSelectedAction.ineligibleGuests;
            }
            Set set3 = set;
            Set set4 = set2;
            String str7 = str5;
            String str8 = str6;
            String str9 = str3;
            String str10 = str4;
            return eligibleTimeSelectedAction.copy(str, str2, orionFacilityInfo, localTime, str9, str10, str7, str8, set3, set4);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getActiveGuestId() {
            return this.activeGuestId;
        }

        @NotNull
        public final Set<OrionGuestModel> component10() {
            return this.ineligibleGuests;
        }

        @NotNull
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getProductId() {
            return this.productId;
        }

        @Nullable
        /* JADX INFO: renamed from: component3, reason: from getter */
        public final OrionFacilityInfo getFacilityInfo() {
            return this.facilityInfo;
        }

        @NotNull
        /* JADX INFO: renamed from: component4, reason: from getter */
        public final LocalTime getAvailTime() {
            return this.availTime;
        }

        @Nullable
        /* JADX INFO: renamed from: component5, reason: from getter */
        public final String getCompletionDeepLink() {
            return this.completionDeepLink;
        }

        @NotNull
        /* JADX INFO: renamed from: component6, reason: from getter */
        public final String getAttractionName() {
            return this.attractionName;
        }

        @NotNull
        /* JADX INFO: renamed from: component7, reason: from getter */
        public final String getParkName() {
            return this.parkName;
        }

        @Nullable
        /* JADX INFO: renamed from: component8, reason: from getter */
        public final String getParkId() {
            return this.parkId;
        }

        @NotNull
        public final Set<OrionGuestModel> component9() {
            return this.eligibleGuests;
        }

        @NotNull
        public final EligibleTimeSelectedAction copy(@NotNull String activeGuestId, @NotNull String productId, @Nullable OrionFacilityInfo facilityInfo, @NotNull LocalTime availTime, @Nullable String completionDeepLink, @NotNull String attractionName, @NotNull String parkName, @Nullable String parkId, @NotNull Set<OrionGuestModel> eligibleGuests, @NotNull Set<OrionGuestModel> ineligibleGuests) {
            Intrinsics.checkNotNullParameter(activeGuestId, "activeGuestId");
            Intrinsics.checkNotNullParameter(productId, "productId");
            Intrinsics.checkNotNullParameter(availTime, OrionDeepLinkConstants.AVAIL_TIME_KEY);
            Intrinsics.checkNotNullParameter(attractionName, "attractionName");
            Intrinsics.checkNotNullParameter(parkName, "parkName");
            Intrinsics.checkNotNullParameter(eligibleGuests, "eligibleGuests");
            Intrinsics.checkNotNullParameter(ineligibleGuests, "ineligibleGuests");
            return new EligibleTimeSelectedAction(activeGuestId, productId, facilityInfo, availTime, completionDeepLink, attractionName, parkName, parkId, eligibleGuests, ineligibleGuests);
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof EligibleTimeSelectedAction)) {
                return false;
            }
            EligibleTimeSelectedAction eligibleTimeSelectedAction = (EligibleTimeSelectedAction) other;
            return Intrinsics.areEqual(this.activeGuestId, eligibleTimeSelectedAction.activeGuestId) && Intrinsics.areEqual(this.productId, eligibleTimeSelectedAction.productId) && Intrinsics.areEqual(this.facilityInfo, eligibleTimeSelectedAction.facilityInfo) && Intrinsics.areEqual(this.availTime, eligibleTimeSelectedAction.availTime) && Intrinsics.areEqual(this.completionDeepLink, eligibleTimeSelectedAction.completionDeepLink) && Intrinsics.areEqual(this.attractionName, eligibleTimeSelectedAction.attractionName) && Intrinsics.areEqual(this.parkName, eligibleTimeSelectedAction.parkName) && Intrinsics.areEqual(this.parkId, eligibleTimeSelectedAction.parkId) && Intrinsics.areEqual(this.eligibleGuests, eligibleTimeSelectedAction.eligibleGuests) && Intrinsics.areEqual(this.ineligibleGuests, eligibleTimeSelectedAction.ineligibleGuests);
        }

        @NotNull
        public final String getActiveGuestId() {
            return this.activeGuestId;
        }

        @NotNull
        public final String getAttractionName() {
            return this.attractionName;
        }

        @NotNull
        public final LocalTime getAvailTime() {
            return this.availTime;
        }

        @Nullable
        public final String getCompletionDeepLink() {
            return this.completionDeepLink;
        }

        @NotNull
        public final Set<OrionGuestModel> getEligibleGuests() {
            return this.eligibleGuests;
        }

        @Nullable
        public final OrionFacilityInfo getFacilityInfo() {
            return this.facilityInfo;
        }

        @NotNull
        public final Set<OrionGuestModel> getIneligibleGuests() {
            return this.ineligibleGuests;
        }

        @Nullable
        public final String getParkId() {
            return this.parkId;
        }

        @NotNull
        public final String getParkName() {
            return this.parkName;
        }

        @NotNull
        public final String getProductId() {
            return this.productId;
        }

        public int hashCode() {
            int iHashCode = ((this.activeGuestId.hashCode() * 31) + this.productId.hashCode()) * 31;
            OrionFacilityInfo orionFacilityInfo = this.facilityInfo;
            int iHashCode2 = (((iHashCode + (orionFacilityInfo == null ? 0 : orionFacilityInfo.hashCode())) * 31) + this.availTime.hashCode()) * 31;
            String str = this.completionDeepLink;
            int iHashCode3 = (((((iHashCode2 + (str == null ? 0 : str.hashCode())) * 31) + this.attractionName.hashCode()) * 31) + this.parkName.hashCode()) * 31;
            String str2 = this.parkId;
            return ((((iHashCode3 + (str2 != null ? str2.hashCode() : 0)) * 31) + this.eligibleGuests.hashCode()) * 31) + this.ineligibleGuests.hashCode();
        }

        @NotNull
        public String toString() {
            return "EligibleTimeSelectedAction(activeGuestId=" + this.activeGuestId + ", productId=" + this.productId + ", facilityInfo=" + this.facilityInfo + ", availTime=" + this.availTime + ", completionDeepLink=" + this.completionDeepLink + ", attractionName=" + this.attractionName + ", parkName=" + this.parkName + ", parkId=" + this.parkId + ", eligibleGuests=" + this.eligibleGuests + ", ineligibleGuests=" + this.ineligibleGuests + ")";
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(@NotNull Parcel dest, int flags) {
            Intrinsics.checkNotNullParameter(dest, "dest");
            dest.writeString(this.activeGuestId);
            dest.writeString(this.productId);
            OrionFacilityInfo orionFacilityInfo = this.facilityInfo;
            if (orionFacilityInfo == null) {
                dest.writeInt(0);
            } else {
                dest.writeInt(1);
                orionFacilityInfo.writeToParcel(dest, flags);
            }
            dest.writeSerializable(this.availTime);
            dest.writeString(this.completionDeepLink);
            dest.writeString(this.attractionName);
            dest.writeString(this.parkName);
            dest.writeString(this.parkId);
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

    @Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b#\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001Bg\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\u0005\u0012\u0006\u0010\t\u001a\u00020\u0005\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00050\r\u0012\u0006\u0010\u000e\u001a\u00020\u0005\u0012\u0006\u0010\u000f\u001a\u00020\u0007\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\u0011\u001a\u00020\u0005¢\u0006\u0004\b\u0012\u0010\u0013J\t\u0010$\u001a\u00020\u0003HÆ\u0003J\t\u0010%\u001a\u00020\u0005HÆ\u0003J\t\u0010&\u001a\u00020\u0007HÆ\u0003J\t\u0010'\u001a\u00020\u0005HÆ\u0003J\t\u0010(\u001a\u00020\u0005HÆ\u0003J\t\u0010)\u001a\u00020\u000bHÆ\u0003J\u000f\u0010*\u001a\b\u0012\u0004\u0012\u00020\u00050\rHÆ\u0003J\t\u0010+\u001a\u00020\u0005HÆ\u0003J\t\u0010,\u001a\u00020\u0007HÆ\u0003J\u000b\u0010-\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\t\u0010.\u001a\u00020\u0005HÆ\u0003J\u007f\u0010/\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u00052\b\b\u0002\u0010\t\u001a\u00020\u00052\b\b\u0002\u0010\n\u001a\u00020\u000b2\u000e\b\u0002\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00050\r2\b\b\u0002\u0010\u000e\u001a\u00020\u00052\b\b\u0002\u0010\u000f\u001a\u00020\u00072\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u0011\u001a\u00020\u0005HÆ\u0001J\u0006\u00100\u001a\u000201J\u0013\u00102\u001a\u0002032\b\u00104\u001a\u0004\u0018\u000105HÖ\u0003J\t\u00106\u001a\u000201HÖ\u0001J\t\u00107\u001a\u00020\u0005HÖ\u0001J\u0016\u00108\u001a\u0002092\u0006\u0010:\u001a\u00020;2\u0006\u0010<\u001a\u000201R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0011\u0010\b\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0017R\u0011\u0010\t\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0017R\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001dR\u0017\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00050\r¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001fR\u0011\u0010\u000e\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u0017R\u0011\u0010\u000f\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\u0019R\u0013\u0010\u0010\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010\u0017R\u0011\u0010\u0011\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b#\u0010\u0017¨\u0006="}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/navigation/purchase/individual/OrionIndividualNavigationScreenAction$IntroSeenAction;", "Lcom/disney/wdpro/ma/orion/ui/navigation/purchase/individual/OrionIndividualNavigationScreenAction;", "facilityInfo", "Lcom/disney/wdpro/ma/orion/ui/common/models/OrionFacilityInfo;", "attractionName", "", "initialTimeToSelect", "Ljava/time/LocalTime;", "parkName", "parkId", ServicesConstants.PRODUCT_TYPE, "Lcom/disney/wdpro/ma/orion/domain/repositories/model/common/OrionProductType;", "onboardedIds", "", "productId", OrionDeepLinkConstants.AVAIL_TIME_KEY, OrionDeepLinkConstants.COMPLETION_DEEP_LINK_KEY, "bookingWindow", "<init>", "(Lcom/disney/wdpro/ma/orion/ui/common/models/OrionFacilityInfo;Ljava/lang/String;Ljava/time/LocalTime;Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/ma/orion/domain/repositories/model/common/OrionProductType;Ljava/util/List;Ljava/lang/String;Ljava/time/LocalTime;Ljava/lang/String;Ljava/lang/String;)V", "getFacilityInfo", "()Lcom/disney/wdpro/ma/orion/ui/common/models/OrionFacilityInfo;", "getAttractionName", "()Ljava/lang/String;", "getInitialTimeToSelect", "()Ljava/time/LocalTime;", "getParkName", "getParkId", "getProductType", "()Lcom/disney/wdpro/ma/orion/domain/repositories/model/common/OrionProductType;", "getOnboardedIds", "()Ljava/util/List;", "getProductId", "getAvailTime", "getCompletionDeepLink", "getBookingWindow", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "copy", "describeContents", "", "equals", "", "other", "", "hashCode", "toString", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class IntroSeenAction extends OrionIndividualNavigationScreenAction {
        public static final int $stable = 8;

        @NotNull
        public static final Parcelable.Creator<IntroSeenAction> CREATOR = new Creator();

        @NotNull
        private final String attractionName;

        @NotNull
        private final LocalTime availTime;

        @NotNull
        private final String bookingWindow;

        @Nullable
        private final String completionDeepLink;

        @NotNull
        private final OrionFacilityInfo facilityInfo;

        @NotNull
        private final LocalTime initialTimeToSelect;

        @NotNull
        private final List<String> onboardedIds;

        @NotNull
        private final String parkId;

        @NotNull
        private final String parkName;

        @NotNull
        private final String productId;

        @NotNull
        private final OrionProductType productType;

        @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
        public static final class Creator implements Parcelable.Creator<IntroSeenAction> {
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final IntroSeenAction createFromParcel(Parcel parcel) {
                Intrinsics.checkNotNullParameter(parcel, "parcel");
                return new IntroSeenAction(OrionFacilityInfo.CREATOR.createFromParcel(parcel), parcel.readString(), (LocalTime) parcel.readSerializable(), parcel.readString(), parcel.readString(), OrionProductType.valueOf(parcel.readString()), parcel.createStringArrayList(), parcel.readString(), (LocalTime) parcel.readSerializable(), parcel.readString(), parcel.readString());
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final IntroSeenAction[] newArray(int i) {
                return new IntroSeenAction[i];
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public IntroSeenAction(@NotNull OrionFacilityInfo orionFacilityInfo, @NotNull String str, @NotNull LocalTime localTime, @NotNull String str2, @NotNull String str3, @NotNull OrionProductType orionProductType, @NotNull List<String> list, @NotNull String str4, @NotNull LocalTime localTime2, @Nullable String str5, @NotNull String str6) {
            super(null);
            Intrinsics.checkNotNullParameter(orionFacilityInfo, "facilityInfo");
            Intrinsics.checkNotNullParameter(str, "attractionName");
            Intrinsics.checkNotNullParameter(localTime, "initialTimeToSelect");
            Intrinsics.checkNotNullParameter(str2, "parkName");
            Intrinsics.checkNotNullParameter(str3, "parkId");
            Intrinsics.checkNotNullParameter(orionProductType, ServicesConstants.PRODUCT_TYPE);
            Intrinsics.checkNotNullParameter(list, "onboardedIds");
            Intrinsics.checkNotNullParameter(str4, "productId");
            Intrinsics.checkNotNullParameter(localTime2, OrionDeepLinkConstants.AVAIL_TIME_KEY);
            Intrinsics.checkNotNullParameter(str6, "bookingWindow");
            this.facilityInfo = orionFacilityInfo;
            this.attractionName = str;
            this.initialTimeToSelect = localTime;
            this.parkName = str2;
            this.parkId = str3;
            this.productType = orionProductType;
            this.onboardedIds = list;
            this.productId = str4;
            this.availTime = localTime2;
            this.completionDeepLink = str5;
            this.bookingWindow = str6;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ IntroSeenAction copy$default(IntroSeenAction introSeenAction, OrionFacilityInfo orionFacilityInfo, String str, LocalTime localTime, String str2, String str3, OrionProductType orionProductType, List list, String str4, LocalTime localTime2, String str5, String str6, int i, Object obj) {
            if ((i & 1) != 0) {
                orionFacilityInfo = introSeenAction.facilityInfo;
            }
            if ((i & 2) != 0) {
                str = introSeenAction.attractionName;
            }
            if ((i & 4) != 0) {
                localTime = introSeenAction.initialTimeToSelect;
            }
            if ((i & 8) != 0) {
                str2 = introSeenAction.parkName;
            }
            if ((i & 16) != 0) {
                str3 = introSeenAction.parkId;
            }
            if ((i & 32) != 0) {
                orionProductType = introSeenAction.productType;
            }
            if ((i & 64) != 0) {
                list = introSeenAction.onboardedIds;
            }
            if ((i & 128) != 0) {
                str4 = introSeenAction.productId;
            }
            if ((i & 256) != 0) {
                localTime2 = introSeenAction.availTime;
            }
            if ((i & 512) != 0) {
                str5 = introSeenAction.completionDeepLink;
            }
            if ((i & 1024) != 0) {
                str6 = introSeenAction.bookingWindow;
            }
            String str7 = str5;
            String str8 = str6;
            String str9 = str4;
            LocalTime localTime3 = localTime2;
            OrionProductType orionProductType2 = orionProductType;
            List list2 = list;
            String str10 = str3;
            LocalTime localTime4 = localTime;
            return introSeenAction.copy(orionFacilityInfo, str, localTime4, str2, str10, orionProductType2, list2, str9, localTime3, str7, str8);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final OrionFacilityInfo getFacilityInfo() {
            return this.facilityInfo;
        }

        @Nullable
        /* JADX INFO: renamed from: component10, reason: from getter */
        public final String getCompletionDeepLink() {
            return this.completionDeepLink;
        }

        @NotNull
        /* JADX INFO: renamed from: component11, reason: from getter */
        public final String getBookingWindow() {
            return this.bookingWindow;
        }

        @NotNull
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getAttractionName() {
            return this.attractionName;
        }

        @NotNull
        /* JADX INFO: renamed from: component3, reason: from getter */
        public final LocalTime getInitialTimeToSelect() {
            return this.initialTimeToSelect;
        }

        @NotNull
        /* JADX INFO: renamed from: component4, reason: from getter */
        public final String getParkName() {
            return this.parkName;
        }

        @NotNull
        /* JADX INFO: renamed from: component5, reason: from getter */
        public final String getParkId() {
            return this.parkId;
        }

        @NotNull
        /* JADX INFO: renamed from: component6, reason: from getter */
        public final OrionProductType getProductType() {
            return this.productType;
        }

        @NotNull
        public final List<String> component7() {
            return this.onboardedIds;
        }

        @NotNull
        /* JADX INFO: renamed from: component8, reason: from getter */
        public final String getProductId() {
            return this.productId;
        }

        @NotNull
        /* JADX INFO: renamed from: component9, reason: from getter */
        public final LocalTime getAvailTime() {
            return this.availTime;
        }

        @NotNull
        public final IntroSeenAction copy(@NotNull OrionFacilityInfo facilityInfo, @NotNull String attractionName, @NotNull LocalTime initialTimeToSelect, @NotNull String parkName, @NotNull String parkId, @NotNull OrionProductType productType, @NotNull List<String> onboardedIds, @NotNull String productId, @NotNull LocalTime availTime, @Nullable String completionDeepLink, @NotNull String bookingWindow) {
            Intrinsics.checkNotNullParameter(facilityInfo, "facilityInfo");
            Intrinsics.checkNotNullParameter(attractionName, "attractionName");
            Intrinsics.checkNotNullParameter(initialTimeToSelect, "initialTimeToSelect");
            Intrinsics.checkNotNullParameter(parkName, "parkName");
            Intrinsics.checkNotNullParameter(parkId, "parkId");
            Intrinsics.checkNotNullParameter(productType, ServicesConstants.PRODUCT_TYPE);
            Intrinsics.checkNotNullParameter(onboardedIds, "onboardedIds");
            Intrinsics.checkNotNullParameter(productId, "productId");
            Intrinsics.checkNotNullParameter(availTime, OrionDeepLinkConstants.AVAIL_TIME_KEY);
            Intrinsics.checkNotNullParameter(bookingWindow, "bookingWindow");
            return new IntroSeenAction(facilityInfo, attractionName, initialTimeToSelect, parkName, parkId, productType, onboardedIds, productId, availTime, completionDeepLink, bookingWindow);
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof IntroSeenAction)) {
                return false;
            }
            IntroSeenAction introSeenAction = (IntroSeenAction) other;
            return Intrinsics.areEqual(this.facilityInfo, introSeenAction.facilityInfo) && Intrinsics.areEqual(this.attractionName, introSeenAction.attractionName) && Intrinsics.areEqual(this.initialTimeToSelect, introSeenAction.initialTimeToSelect) && Intrinsics.areEqual(this.parkName, introSeenAction.parkName) && Intrinsics.areEqual(this.parkId, introSeenAction.parkId) && this.productType == introSeenAction.productType && Intrinsics.areEqual(this.onboardedIds, introSeenAction.onboardedIds) && Intrinsics.areEqual(this.productId, introSeenAction.productId) && Intrinsics.areEqual(this.availTime, introSeenAction.availTime) && Intrinsics.areEqual(this.completionDeepLink, introSeenAction.completionDeepLink) && Intrinsics.areEqual(this.bookingWindow, introSeenAction.bookingWindow);
        }

        @NotNull
        public final String getAttractionName() {
            return this.attractionName;
        }

        @NotNull
        public final LocalTime getAvailTime() {
            return this.availTime;
        }

        @NotNull
        public final String getBookingWindow() {
            return this.bookingWindow;
        }

        @Nullable
        public final String getCompletionDeepLink() {
            return this.completionDeepLink;
        }

        @NotNull
        public final OrionFacilityInfo getFacilityInfo() {
            return this.facilityInfo;
        }

        @NotNull
        public final LocalTime getInitialTimeToSelect() {
            return this.initialTimeToSelect;
        }

        @NotNull
        public final List<String> getOnboardedIds() {
            return this.onboardedIds;
        }

        @NotNull
        public final String getParkId() {
            return this.parkId;
        }

        @NotNull
        public final String getParkName() {
            return this.parkName;
        }

        @NotNull
        public final String getProductId() {
            return this.productId;
        }

        @NotNull
        public final OrionProductType getProductType() {
            return this.productType;
        }

        public int hashCode() {
            int iHashCode = ((((((((((((((((this.facilityInfo.hashCode() * 31) + this.attractionName.hashCode()) * 31) + this.initialTimeToSelect.hashCode()) * 31) + this.parkName.hashCode()) * 31) + this.parkId.hashCode()) * 31) + this.productType.hashCode()) * 31) + this.onboardedIds.hashCode()) * 31) + this.productId.hashCode()) * 31) + this.availTime.hashCode()) * 31;
            String str = this.completionDeepLink;
            return ((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.bookingWindow.hashCode();
        }

        @NotNull
        public String toString() {
            return "IntroSeenAction(facilityInfo=" + this.facilityInfo + ", attractionName=" + this.attractionName + ", initialTimeToSelect=" + this.initialTimeToSelect + ", parkName=" + this.parkName + ", parkId=" + this.parkId + ", productType=" + this.productType + ", onboardedIds=" + this.onboardedIds + ", productId=" + this.productId + ", availTime=" + this.availTime + ", completionDeepLink=" + this.completionDeepLink + ", bookingWindow=" + this.bookingWindow + ")";
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(@NotNull Parcel dest, int flags) {
            Intrinsics.checkNotNullParameter(dest, "dest");
            this.facilityInfo.writeToParcel(dest, flags);
            dest.writeString(this.attractionName);
            dest.writeSerializable(this.initialTimeToSelect);
            dest.writeString(this.parkName);
            dest.writeString(this.parkId);
            dest.writeString(this.productType.name());
            dest.writeStringList(this.onboardedIds);
            dest.writeString(this.productId);
            dest.writeSerializable(this.availTime);
            dest.writeString(this.completionDeepLink);
            dest.writeString(this.bookingWindow);
        }
    }

    @Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B;\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0005\u0012\u000e\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\n¢\u0006\u0004\b\f\u0010\rJ\u000b\u0010\u0017\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0007HÆ\u0003J\u000b\u0010\u001a\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u0011\u0010\u001b\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\nHÆ\u0003JG\u0010\u001c\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00052\u0010\b\u0002\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\nHÆ\u0001J\u0006\u0010\u001d\u001a\u00020\u001eJ\u0013\u0010\u001f\u001a\u00020 2\b\u0010!\u001a\u0004\u0018\u00010\"HÖ\u0003J\t\u0010#\u001a\u00020\u001eHÖ\u0001J\t\u0010$\u001a\u00020\u0005HÖ\u0001J\u0016\u0010%\u001a\u00020&2\u0006\u0010'\u001a\u00020(2\u0006\u0010)\u001a\u00020\u001eR\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0011R\u0019\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\n¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016¨\u0006*"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/navigation/purchase/individual/OrionIndividualNavigationScreenAction$IsEligibleButNotOnboardedAction;", "Lcom/disney/wdpro/ma/orion/ui/navigation/purchase/individual/OrionIndividualNavigationScreenAction;", "facilityInfo", "Lcom/disney/wdpro/ma/orion/ui/common/models/OrionFacilityInfo;", "productId", "", OrionDeepLinkConstants.AVAIL_TIME_KEY, "Ljava/time/LocalTime;", OrionDeepLinkConstants.COMPLETION_DEEP_LINK_KEY, "segments", "", "Lcom/disney/wdpro/ma/orion/domain/repositories/guest/model/OrionSegment;", "<init>", "(Lcom/disney/wdpro/ma/orion/ui/common/models/OrionFacilityInfo;Ljava/lang/String;Ljava/time/LocalTime;Ljava/lang/String;Ljava/util/List;)V", "getFacilityInfo", "()Lcom/disney/wdpro/ma/orion/ui/common/models/OrionFacilityInfo;", "getProductId", "()Ljava/lang/String;", "getAvailTime", "()Ljava/time/LocalTime;", "getCompletionDeepLink", "getSegments", "()Ljava/util/List;", "component1", "component2", "component3", "component4", "component5", "copy", "describeContents", "", "equals", "", "other", "", "hashCode", "toString", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class IsEligibleButNotOnboardedAction extends OrionIndividualNavigationScreenAction {
        public static final int $stable = 8;

        @NotNull
        public static final Parcelable.Creator<IsEligibleButNotOnboardedAction> CREATOR = new Creator();

        @NotNull
        private final LocalTime availTime;

        @Nullable
        private final String completionDeepLink;

        @Nullable
        private final OrionFacilityInfo facilityInfo;

        @NotNull
        private final String productId;

        @Nullable
        private final List<OrionSegment> segments;

        @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
        public static final class Creator implements Parcelable.Creator<IsEligibleButNotOnboardedAction> {
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final IsEligibleButNotOnboardedAction createFromParcel(Parcel parcel) {
                Intrinsics.checkNotNullParameter(parcel, "parcel");
                ArrayList arrayList = null;
                OrionFacilityInfo orionFacilityInfoCreateFromParcel = parcel.readInt() == 0 ? null : OrionFacilityInfo.CREATOR.createFromParcel(parcel);
                String string = parcel.readString();
                LocalTime localTime = (LocalTime) parcel.readSerializable();
                String string2 = parcel.readString();
                if (parcel.readInt() != 0) {
                    int i = parcel.readInt();
                    arrayList = new ArrayList(i);
                    for (int i2 = 0; i2 != i; i2++) {
                        arrayList.add(parcel.readParcelable(IsEligibleButNotOnboardedAction.class.getClassLoader()));
                    }
                }
                return new IsEligibleButNotOnboardedAction(orionFacilityInfoCreateFromParcel, string, localTime, string2, arrayList);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final IsEligibleButNotOnboardedAction[] newArray(int i) {
                return new IsEligibleButNotOnboardedAction[i];
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public IsEligibleButNotOnboardedAction(@Nullable OrionFacilityInfo orionFacilityInfo, @NotNull String str, @NotNull LocalTime localTime, @Nullable String str2, @Nullable List<OrionSegment> list) {
            super(null);
            Intrinsics.checkNotNullParameter(str, "productId");
            Intrinsics.checkNotNullParameter(localTime, OrionDeepLinkConstants.AVAIL_TIME_KEY);
            this.facilityInfo = orionFacilityInfo;
            this.productId = str;
            this.availTime = localTime;
            this.completionDeepLink = str2;
            this.segments = list;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ IsEligibleButNotOnboardedAction copy$default(IsEligibleButNotOnboardedAction isEligibleButNotOnboardedAction, OrionFacilityInfo orionFacilityInfo, String str, LocalTime localTime, String str2, List list, int i, Object obj) {
            if ((i & 1) != 0) {
                orionFacilityInfo = isEligibleButNotOnboardedAction.facilityInfo;
            }
            if ((i & 2) != 0) {
                str = isEligibleButNotOnboardedAction.productId;
            }
            if ((i & 4) != 0) {
                localTime = isEligibleButNotOnboardedAction.availTime;
            }
            if ((i & 8) != 0) {
                str2 = isEligibleButNotOnboardedAction.completionDeepLink;
            }
            if ((i & 16) != 0) {
                list = isEligibleButNotOnboardedAction.segments;
            }
            List list2 = list;
            LocalTime localTime2 = localTime;
            return isEligibleButNotOnboardedAction.copy(orionFacilityInfo, str, localTime2, str2, list2);
        }

        @Nullable
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final OrionFacilityInfo getFacilityInfo() {
            return this.facilityInfo;
        }

        @NotNull
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getProductId() {
            return this.productId;
        }

        @NotNull
        /* JADX INFO: renamed from: component3, reason: from getter */
        public final LocalTime getAvailTime() {
            return this.availTime;
        }

        @Nullable
        /* JADX INFO: renamed from: component4, reason: from getter */
        public final String getCompletionDeepLink() {
            return this.completionDeepLink;
        }

        @Nullable
        public final List<OrionSegment> component5() {
            return this.segments;
        }

        @NotNull
        public final IsEligibleButNotOnboardedAction copy(@Nullable OrionFacilityInfo facilityInfo, @NotNull String productId, @NotNull LocalTime availTime, @Nullable String completionDeepLink, @Nullable List<OrionSegment> segments) {
            Intrinsics.checkNotNullParameter(productId, "productId");
            Intrinsics.checkNotNullParameter(availTime, OrionDeepLinkConstants.AVAIL_TIME_KEY);
            return new IsEligibleButNotOnboardedAction(facilityInfo, productId, availTime, completionDeepLink, segments);
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof IsEligibleButNotOnboardedAction)) {
                return false;
            }
            IsEligibleButNotOnboardedAction isEligibleButNotOnboardedAction = (IsEligibleButNotOnboardedAction) other;
            return Intrinsics.areEqual(this.facilityInfo, isEligibleButNotOnboardedAction.facilityInfo) && Intrinsics.areEqual(this.productId, isEligibleButNotOnboardedAction.productId) && Intrinsics.areEqual(this.availTime, isEligibleButNotOnboardedAction.availTime) && Intrinsics.areEqual(this.completionDeepLink, isEligibleButNotOnboardedAction.completionDeepLink) && Intrinsics.areEqual(this.segments, isEligibleButNotOnboardedAction.segments);
        }

        @NotNull
        public final LocalTime getAvailTime() {
            return this.availTime;
        }

        @Nullable
        public final String getCompletionDeepLink() {
            return this.completionDeepLink;
        }

        @Nullable
        public final OrionFacilityInfo getFacilityInfo() {
            return this.facilityInfo;
        }

        @NotNull
        public final String getProductId() {
            return this.productId;
        }

        @Nullable
        public final List<OrionSegment> getSegments() {
            return this.segments;
        }

        public int hashCode() {
            OrionFacilityInfo orionFacilityInfo = this.facilityInfo;
            int iHashCode = (((((orionFacilityInfo == null ? 0 : orionFacilityInfo.hashCode()) * 31) + this.productId.hashCode()) * 31) + this.availTime.hashCode()) * 31;
            String str = this.completionDeepLink;
            int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
            List<OrionSegment> list = this.segments;
            return iHashCode2 + (list != null ? list.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "IsEligibleButNotOnboardedAction(facilityInfo=" + this.facilityInfo + ", productId=" + this.productId + ", availTime=" + this.availTime + ", completionDeepLink=" + this.completionDeepLink + ", segments=" + this.segments + ")";
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(@NotNull Parcel dest, int flags) {
            Intrinsics.checkNotNullParameter(dest, "dest");
            OrionFacilityInfo orionFacilityInfo = this.facilityInfo;
            if (orionFacilityInfo == null) {
                dest.writeInt(0);
            } else {
                dest.writeInt(1);
                orionFacilityInfo.writeToParcel(dest, flags);
            }
            dest.writeString(this.productId);
            dest.writeSerializable(this.availTime);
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

    @Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001BA\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\t\u001a\u00020\n\u0012\u000e\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\f¢\u0006\u0004\b\u000e\u0010\u000fJ\t\u0010\u001a\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001b\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001c\u001a\u00020\u0007HÆ\u0003J\u000b\u0010\u001d\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\t\u0010\u001e\u001a\u00020\nHÆ\u0003J\u0011\u0010\u001f\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\fHÆ\u0003JO\u0010 \u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\t\u001a\u00020\n2\u0010\b\u0002\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\fHÆ\u0001J\u0006\u0010!\u001a\u00020\"J\u0013\u0010#\u001a\u00020\n2\b\u0010$\u001a\u0004\u0018\u00010%HÖ\u0003J\t\u0010&\u001a\u00020\"HÖ\u0001J\t\u0010'\u001a\u00020\u0005HÖ\u0001J\u0016\u0010(\u001a\u00020)2\u0006\u0010*\u001a\u00020+2\u0006\u0010,\u001a\u00020\"R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0013R\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\u0017R\u0019\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\f¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019¨\u0006-"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/navigation/purchase/individual/OrionIndividualNavigationScreenAction$SkipIntroAction;", "Lcom/disney/wdpro/ma/orion/ui/navigation/purchase/individual/OrionIndividualNavigationScreenAction;", "facilityInfo", "Lcom/disney/wdpro/ma/orion/ui/common/models/OrionFacilityInfo;", "productId", "", OrionDeepLinkConstants.AVAIL_TIME_KEY, "Ljava/time/LocalTime;", OrionDeepLinkConstants.COMPLETION_DEEP_LINK_KEY, "isOnboarded", "", "segments", "", "Lcom/disney/wdpro/ma/orion/domain/repositories/guest/model/OrionSegment;", "<init>", "(Lcom/disney/wdpro/ma/orion/ui/common/models/OrionFacilityInfo;Ljava/lang/String;Ljava/time/LocalTime;Ljava/lang/String;ZLjava/util/List;)V", "getFacilityInfo", "()Lcom/disney/wdpro/ma/orion/ui/common/models/OrionFacilityInfo;", "getProductId", "()Ljava/lang/String;", "getAvailTime", "()Ljava/time/LocalTime;", "getCompletionDeepLink", "()Z", "getSegments", "()Ljava/util/List;", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "describeContents", "", "equals", "other", "", "hashCode", "toString", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class SkipIntroAction extends OrionIndividualNavigationScreenAction {
        public static final int $stable = 8;

        @NotNull
        public static final Parcelable.Creator<SkipIntroAction> CREATOR = new Creator();

        @NotNull
        private final LocalTime availTime;

        @Nullable
        private final String completionDeepLink;

        @NotNull
        private final OrionFacilityInfo facilityInfo;
        private final boolean isOnboarded;

        @NotNull
        private final String productId;

        @Nullable
        private final List<OrionSegment> segments;

        @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
        public static final class Creator implements Parcelable.Creator<SkipIntroAction> {
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final SkipIntroAction createFromParcel(Parcel parcel) {
                ArrayList arrayList;
                Intrinsics.checkNotNullParameter(parcel, "parcel");
                OrionFacilityInfo orionFacilityInfoCreateFromParcel = OrionFacilityInfo.CREATOR.createFromParcel(parcel);
                String string = parcel.readString();
                LocalTime localTime = (LocalTime) parcel.readSerializable();
                String string2 = parcel.readString();
                boolean z = parcel.readInt() != 0;
                if (parcel.readInt() == 0) {
                    arrayList = null;
                } else {
                    int i = parcel.readInt();
                    arrayList = new ArrayList(i);
                    for (int i2 = 0; i2 != i; i2++) {
                        arrayList.add(parcel.readParcelable(SkipIntroAction.class.getClassLoader()));
                    }
                }
                return new SkipIntroAction(orionFacilityInfoCreateFromParcel, string, localTime, string2, z, arrayList);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final SkipIntroAction[] newArray(int i) {
                return new SkipIntroAction[i];
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public SkipIntroAction(@NotNull OrionFacilityInfo orionFacilityInfo, @NotNull String str, @NotNull LocalTime localTime, @Nullable String str2, boolean z, @Nullable List<OrionSegment> list) {
            super(null);
            Intrinsics.checkNotNullParameter(orionFacilityInfo, "facilityInfo");
            Intrinsics.checkNotNullParameter(str, "productId");
            Intrinsics.checkNotNullParameter(localTime, OrionDeepLinkConstants.AVAIL_TIME_KEY);
            this.facilityInfo = orionFacilityInfo;
            this.productId = str;
            this.availTime = localTime;
            this.completionDeepLink = str2;
            this.isOnboarded = z;
            this.segments = list;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ SkipIntroAction copy$default(SkipIntroAction skipIntroAction, OrionFacilityInfo orionFacilityInfo, String str, LocalTime localTime, String str2, boolean z, List list, int i, Object obj) {
            if ((i & 1) != 0) {
                orionFacilityInfo = skipIntroAction.facilityInfo;
            }
            if ((i & 2) != 0) {
                str = skipIntroAction.productId;
            }
            if ((i & 4) != 0) {
                localTime = skipIntroAction.availTime;
            }
            if ((i & 8) != 0) {
                str2 = skipIntroAction.completionDeepLink;
            }
            if ((i & 16) != 0) {
                z = skipIntroAction.isOnboarded;
            }
            if ((i & 32) != 0) {
                list = skipIntroAction.segments;
            }
            boolean z2 = z;
            List list2 = list;
            return skipIntroAction.copy(orionFacilityInfo, str, localTime, str2, z2, list2);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final OrionFacilityInfo getFacilityInfo() {
            return this.facilityInfo;
        }

        @NotNull
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getProductId() {
            return this.productId;
        }

        @NotNull
        /* JADX INFO: renamed from: component3, reason: from getter */
        public final LocalTime getAvailTime() {
            return this.availTime;
        }

        @Nullable
        /* JADX INFO: renamed from: component4, reason: from getter */
        public final String getCompletionDeepLink() {
            return this.completionDeepLink;
        }

        /* JADX INFO: renamed from: component5, reason: from getter */
        public final boolean getIsOnboarded() {
            return this.isOnboarded;
        }

        @Nullable
        public final List<OrionSegment> component6() {
            return this.segments;
        }

        @NotNull
        public final SkipIntroAction copy(@NotNull OrionFacilityInfo facilityInfo, @NotNull String productId, @NotNull LocalTime availTime, @Nullable String completionDeepLink, boolean isOnboarded, @Nullable List<OrionSegment> segments) {
            Intrinsics.checkNotNullParameter(facilityInfo, "facilityInfo");
            Intrinsics.checkNotNullParameter(productId, "productId");
            Intrinsics.checkNotNullParameter(availTime, OrionDeepLinkConstants.AVAIL_TIME_KEY);
            return new SkipIntroAction(facilityInfo, productId, availTime, completionDeepLink, isOnboarded, segments);
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof SkipIntroAction)) {
                return false;
            }
            SkipIntroAction skipIntroAction = (SkipIntroAction) other;
            return Intrinsics.areEqual(this.facilityInfo, skipIntroAction.facilityInfo) && Intrinsics.areEqual(this.productId, skipIntroAction.productId) && Intrinsics.areEqual(this.availTime, skipIntroAction.availTime) && Intrinsics.areEqual(this.completionDeepLink, skipIntroAction.completionDeepLink) && this.isOnboarded == skipIntroAction.isOnboarded && Intrinsics.areEqual(this.segments, skipIntroAction.segments);
        }

        @NotNull
        public final LocalTime getAvailTime() {
            return this.availTime;
        }

        @Nullable
        public final String getCompletionDeepLink() {
            return this.completionDeepLink;
        }

        @NotNull
        public final OrionFacilityInfo getFacilityInfo() {
            return this.facilityInfo;
        }

        @NotNull
        public final String getProductId() {
            return this.productId;
        }

        @Nullable
        public final List<OrionSegment> getSegments() {
            return this.segments;
        }

        public int hashCode() {
            int iHashCode = ((((this.facilityInfo.hashCode() * 31) + this.productId.hashCode()) * 31) + this.availTime.hashCode()) * 31;
            String str = this.completionDeepLink;
            int iHashCode2 = (((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + Boolean.hashCode(this.isOnboarded)) * 31;
            List<OrionSegment> list = this.segments;
            return iHashCode2 + (list != null ? list.hashCode() : 0);
        }

        public final boolean isOnboarded() {
            return this.isOnboarded;
        }

        @NotNull
        public String toString() {
            return "SkipIntroAction(facilityInfo=" + this.facilityInfo + ", productId=" + this.productId + ", availTime=" + this.availTime + ", completionDeepLink=" + this.completionDeepLink + ", isOnboarded=" + this.isOnboarded + ", segments=" + this.segments + ")";
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(@NotNull Parcel dest, int flags) {
            Intrinsics.checkNotNullParameter(dest, "dest");
            this.facilityInfo.writeToParcel(dest, flags);
            dest.writeString(this.productId);
            dest.writeSerializable(this.availTime);
            dest.writeString(this.completionDeepLink);
            dest.writeInt(this.isOnboarded ? 1 : 0);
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

    @Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0017\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001BM\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\n\u0012\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n\u0012\u0006\u0010\r\u001a\u00020\u000e¢\u0006\u0004\b\u000f\u0010\u0010J\t\u0010\u001d\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001e\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001f\u001a\u00020\u0005HÆ\u0003J\u000b\u0010 \u001a\u0004\u0018\u00010\bHÆ\u0003J\u000f\u0010!\u001a\b\u0012\u0004\u0012\u00020\u000b0\nHÆ\u0003J\u000f\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u000b0\nHÆ\u0003J\t\u0010#\u001a\u00020\u000eHÆ\u0003J]\u0010$\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b2\u000e\b\u0002\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\u000e\b\u0002\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\b\b\u0002\u0010\r\u001a\u00020\u000eHÆ\u0001J\u0006\u0010%\u001a\u00020&J\u0013\u0010'\u001a\u00020(2\b\u0010)\u001a\u0004\u0018\u00010*HÖ\u0003J\t\u0010+\u001a\u00020&HÖ\u0001J\t\u0010,\u001a\u00020\u0005HÖ\u0001J\u0016\u0010-\u001a\u00020.2\u0006\u0010/\u001a\u0002002\u0006\u00101\u001a\u00020&R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0014R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0017\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\n¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0017\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0019R\u0011\u0010\r\u001a\u00020\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001c¨\u00062"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/navigation/purchase/individual/OrionIndividualNavigationScreenAction$UserIsIneligibleAction;", "Lcom/disney/wdpro/ma/orion/ui/navigation/purchase/individual/OrionIndividualNavigationScreenAction;", ServicesConstants.TYPE, "Lcom/disney/wdpro/ma/orion/domain/repositories/model/common/OrionUserEligibility$Type;", "parkName", "", "attractionName", "facilityInfo", "Lcom/disney/wdpro/ma/orion/ui/common/models/OrionFacilityInfo;", "eligibleGuests", "", "Lcom/disney/wdpro/ma/orion/ui/common/models/OrionGuestModel;", "ineligibleGuests", OrionDeepLinkConstants.AVAIL_TIME_KEY, "Ljava/time/LocalTime;", "<init>", "(Lcom/disney/wdpro/ma/orion/domain/repositories/model/common/OrionUserEligibility$Type;Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/ma/orion/ui/common/models/OrionFacilityInfo;Ljava/util/Set;Ljava/util/Set;Ljava/time/LocalTime;)V", "getType", "()Lcom/disney/wdpro/ma/orion/domain/repositories/model/common/OrionUserEligibility$Type;", "getParkName", "()Ljava/lang/String;", "getAttractionName", "getFacilityInfo", "()Lcom/disney/wdpro/ma/orion/ui/common/models/OrionFacilityInfo;", "getEligibleGuests", "()Ljava/util/Set;", "getIneligibleGuests", "getAvailTime", "()Ljava/time/LocalTime;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "describeContents", "", "equals", "", "other", "", "hashCode", "toString", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class UserIsIneligibleAction extends OrionIndividualNavigationScreenAction {
        public static final int $stable = 8;

        @NotNull
        public static final Parcelable.Creator<UserIsIneligibleAction> CREATOR = new Creator();

        @NotNull
        private final String attractionName;

        @NotNull
        private final LocalTime availTime;

        @NotNull
        private final Set<OrionGuestModel> eligibleGuests;

        @Nullable
        private final OrionFacilityInfo facilityInfo;

        @NotNull
        private final Set<OrionGuestModel> ineligibleGuests;

        @NotNull
        private final String parkName;

        @NotNull
        private final OrionUserEligibility.Type type;

        @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
        public static final class Creator implements Parcelable.Creator<UserIsIneligibleAction> {
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final UserIsIneligibleAction createFromParcel(Parcel parcel) {
                Intrinsics.checkNotNullParameter(parcel, "parcel");
                OrionUserEligibility.Type parcelable = parcel.readParcelable(UserIsIneligibleAction.class.getClassLoader());
                String string = parcel.readString();
                String string2 = parcel.readString();
                OrionFacilityInfo orionFacilityInfoCreateFromParcel = parcel.readInt() == 0 ? null : OrionFacilityInfo.CREATOR.createFromParcel(parcel);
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
                return new UserIsIneligibleAction(parcelable, string, string2, orionFacilityInfoCreateFromParcel, linkedHashSet, linkedHashSet2, (LocalTime) parcel.readSerializable());
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final UserIsIneligibleAction[] newArray(int i) {
                return new UserIsIneligibleAction[i];
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public UserIsIneligibleAction(@NotNull OrionUserEligibility.Type type, @NotNull String str, @NotNull String str2, @Nullable OrionFacilityInfo orionFacilityInfo, @NotNull Set<OrionGuestModel> set, @NotNull Set<OrionGuestModel> set2, @NotNull LocalTime localTime) {
            super(null);
            Intrinsics.checkNotNullParameter(type, ServicesConstants.TYPE);
            Intrinsics.checkNotNullParameter(str, "parkName");
            Intrinsics.checkNotNullParameter(str2, "attractionName");
            Intrinsics.checkNotNullParameter(set, "eligibleGuests");
            Intrinsics.checkNotNullParameter(set2, "ineligibleGuests");
            Intrinsics.checkNotNullParameter(localTime, OrionDeepLinkConstants.AVAIL_TIME_KEY);
            this.type = type;
            this.parkName = str;
            this.attractionName = str2;
            this.facilityInfo = orionFacilityInfo;
            this.eligibleGuests = set;
            this.ineligibleGuests = set2;
            this.availTime = localTime;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ UserIsIneligibleAction copy$default(UserIsIneligibleAction userIsIneligibleAction, OrionUserEligibility.Type type, String str, String str2, OrionFacilityInfo orionFacilityInfo, Set set, Set set2, LocalTime localTime, int i, Object obj) {
            if ((i & 1) != 0) {
                type = userIsIneligibleAction.type;
            }
            if ((i & 2) != 0) {
                str = userIsIneligibleAction.parkName;
            }
            if ((i & 4) != 0) {
                str2 = userIsIneligibleAction.attractionName;
            }
            if ((i & 8) != 0) {
                orionFacilityInfo = userIsIneligibleAction.facilityInfo;
            }
            if ((i & 16) != 0) {
                set = userIsIneligibleAction.eligibleGuests;
            }
            if ((i & 32) != 0) {
                set2 = userIsIneligibleAction.ineligibleGuests;
            }
            if ((i & 64) != 0) {
                localTime = userIsIneligibleAction.availTime;
            }
            Set set3 = set2;
            LocalTime localTime2 = localTime;
            Set set4 = set;
            String str3 = str2;
            return userIsIneligibleAction.copy(type, str, str3, orionFacilityInfo, set4, set3, localTime2);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final OrionUserEligibility.Type getType() {
            return this.type;
        }

        @NotNull
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getParkName() {
            return this.parkName;
        }

        @NotNull
        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getAttractionName() {
            return this.attractionName;
        }

        @Nullable
        /* JADX INFO: renamed from: component4, reason: from getter */
        public final OrionFacilityInfo getFacilityInfo() {
            return this.facilityInfo;
        }

        @NotNull
        public final Set<OrionGuestModel> component5() {
            return this.eligibleGuests;
        }

        @NotNull
        public final Set<OrionGuestModel> component6() {
            return this.ineligibleGuests;
        }

        @NotNull
        /* JADX INFO: renamed from: component7, reason: from getter */
        public final LocalTime getAvailTime() {
            return this.availTime;
        }

        @NotNull
        public final UserIsIneligibleAction copy(@NotNull OrionUserEligibility.Type type, @NotNull String parkName, @NotNull String attractionName, @Nullable OrionFacilityInfo facilityInfo, @NotNull Set<OrionGuestModel> eligibleGuests, @NotNull Set<OrionGuestModel> ineligibleGuests, @NotNull LocalTime availTime) {
            Intrinsics.checkNotNullParameter(type, ServicesConstants.TYPE);
            Intrinsics.checkNotNullParameter(parkName, "parkName");
            Intrinsics.checkNotNullParameter(attractionName, "attractionName");
            Intrinsics.checkNotNullParameter(eligibleGuests, "eligibleGuests");
            Intrinsics.checkNotNullParameter(ineligibleGuests, "ineligibleGuests");
            Intrinsics.checkNotNullParameter(availTime, OrionDeepLinkConstants.AVAIL_TIME_KEY);
            return new UserIsIneligibleAction(type, parkName, attractionName, facilityInfo, eligibleGuests, ineligibleGuests, availTime);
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
            return this.type == userIsIneligibleAction.type && Intrinsics.areEqual(this.parkName, userIsIneligibleAction.parkName) && Intrinsics.areEqual(this.attractionName, userIsIneligibleAction.attractionName) && Intrinsics.areEqual(this.facilityInfo, userIsIneligibleAction.facilityInfo) && Intrinsics.areEqual(this.eligibleGuests, userIsIneligibleAction.eligibleGuests) && Intrinsics.areEqual(this.ineligibleGuests, userIsIneligibleAction.ineligibleGuests) && Intrinsics.areEqual(this.availTime, userIsIneligibleAction.availTime);
        }

        @NotNull
        public final String getAttractionName() {
            return this.attractionName;
        }

        @NotNull
        public final LocalTime getAvailTime() {
            return this.availTime;
        }

        @NotNull
        public final Set<OrionGuestModel> getEligibleGuests() {
            return this.eligibleGuests;
        }

        @Nullable
        public final OrionFacilityInfo getFacilityInfo() {
            return this.facilityInfo;
        }

        @NotNull
        public final Set<OrionGuestModel> getIneligibleGuests() {
            return this.ineligibleGuests;
        }

        @NotNull
        public final String getParkName() {
            return this.parkName;
        }

        @NotNull
        public final OrionUserEligibility.Type getType() {
            return this.type;
        }

        public int hashCode() {
            int iHashCode = ((((this.type.hashCode() * 31) + this.parkName.hashCode()) * 31) + this.attractionName.hashCode()) * 31;
            OrionFacilityInfo orionFacilityInfo = this.facilityInfo;
            return ((((((iHashCode + (orionFacilityInfo == null ? 0 : orionFacilityInfo.hashCode())) * 31) + this.eligibleGuests.hashCode()) * 31) + this.ineligibleGuests.hashCode()) * 31) + this.availTime.hashCode();
        }

        @NotNull
        public String toString() {
            return "UserIsIneligibleAction(type=" + this.type + ", parkName=" + this.parkName + ", attractionName=" + this.attractionName + ", facilityInfo=" + this.facilityInfo + ", eligibleGuests=" + this.eligibleGuests + ", ineligibleGuests=" + this.ineligibleGuests + ", availTime=" + this.availTime + ")";
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(@NotNull Parcel dest, int flags) {
            Intrinsics.checkNotNullParameter(dest, "dest");
            dest.writeParcelable(this.type, flags);
            dest.writeString(this.parkName);
            dest.writeString(this.attractionName);
            OrionFacilityInfo orionFacilityInfo = this.facilityInfo;
            if (orionFacilityInfo == null) {
                dest.writeInt(0);
            } else {
                dest.writeInt(1);
                orionFacilityInfo.writeToParcel(dest, flags);
            }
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
            dest.writeSerializable(this.availTime);
        }
    }

    public /* synthetic */ OrionIndividualNavigationScreenAction(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    private OrionIndividualNavigationScreenAction() {
    }

    @Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u001d\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001Bc\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\r\u0012\u0006\u0010\u000e\u001a\u00020\u0006\u0012\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00030\u0010¢\u0006\u0004\b\u0011\u0010\u0012J\t\u0010\"\u001a\u00020\u0003HÆ\u0003J\t\u0010#\u001a\u00020\u0003HÆ\u0003J\u000b\u0010$\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\t\u0010%\u001a\u00020\u0003HÆ\u0003J\t\u0010&\u001a\u00020\u0003HÆ\u0003J\u000b\u0010'\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010(\u001a\u00020\u000bHÆ\u0003J\t\u0010)\u001a\u00020\rHÆ\u0003J\t\u0010*\u001a\u00020\u0006HÆ\u0003J\u000f\u0010+\u001a\b\u0012\u0004\u0012\u00020\u00030\u0010HÆ\u0003Jw\u0010,\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\n\u001a\u00020\u000b2\b\b\u0002\u0010\f\u001a\u00020\r2\b\b\u0002\u0010\u000e\u001a\u00020\u00062\u000e\b\u0002\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00030\u0010HÆ\u0001J\u0006\u0010-\u001a\u00020.J\u0013\u0010/\u001a\u0002002\b\u00101\u001a\u0004\u0018\u000102HÖ\u0003J\t\u00103\u001a\u00020.HÖ\u0001J\t\u00104\u001a\u00020\u0003HÖ\u0001J\u0016\u00105\u001a\u0002062\u0006\u00107\u001a\u0002082\u0006\u00109\u001a\u00020.R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0014R\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0014R\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0014R\u0013\u0010\t\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0014R\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR\u0011\u0010\f\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001eR\u0011\u0010\u000e\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u0017R\u0017\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00030\u0010¢\u0006\b\n\u0000\u001a\u0004\b \u0010!¨\u0006:"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/navigation/purchase/individual/OrionIndividualNavigationScreenAction$EligibilityAction;", "Lcom/disney/wdpro/ma/orion/ui/navigation/purchase/individual/OrionIndividualNavigationScreenAction;", "productId", "", "attractionName", "initialTimeToSelect", "Ljava/time/LocalTime;", "parkName", "parkId", OrionDeepLinkConstants.COMPLETION_DEEP_LINK_KEY, "facilityInfo", "Lcom/disney/wdpro/ma/orion/ui/common/models/OrionFacilityInfo;", ServicesConstants.PRODUCT_TYPE, "Lcom/disney/wdpro/ma/orion/domain/repositories/model/common/OrionProductType;", OrionDeepLinkConstants.AVAIL_TIME_KEY, "onboardedIds", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/time/LocalTime;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/ma/orion/ui/common/models/OrionFacilityInfo;Lcom/disney/wdpro/ma/orion/domain/repositories/model/common/OrionProductType;Ljava/time/LocalTime;Ljava/util/List;)V", "getProductId", "()Ljava/lang/String;", "getAttractionName", "getInitialTimeToSelect", "()Ljava/time/LocalTime;", "getParkName", "getParkId", "getCompletionDeepLink", "getFacilityInfo", "()Lcom/disney/wdpro/ma/orion/ui/common/models/OrionFacilityInfo;", "getProductType", "()Lcom/disney/wdpro/ma/orion/domain/repositories/model/common/OrionProductType;", "getAvailTime", "getOnboardedIds", "()Ljava/util/List;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "copy", "describeContents", "", "equals", "", "other", "", "hashCode", "toString", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class EligibilityAction extends OrionIndividualNavigationScreenAction {
        public static final int $stable = 8;

        @NotNull
        public static final Parcelable.Creator<EligibilityAction> CREATOR = new Creator();

        @NotNull
        private final String attractionName;

        @NotNull
        private final LocalTime availTime;

        @Nullable
        private final String completionDeepLink;

        @NotNull
        private final OrionFacilityInfo facilityInfo;

        @Nullable
        private final LocalTime initialTimeToSelect;

        @NotNull
        private final List<String> onboardedIds;

        @NotNull
        private final String parkId;

        @NotNull
        private final String parkName;

        @NotNull
        private final String productId;

        @NotNull
        private final OrionProductType productType;

        @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
        public static final class Creator implements Parcelable.Creator<EligibilityAction> {
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final EligibilityAction createFromParcel(Parcel parcel) {
                Intrinsics.checkNotNullParameter(parcel, "parcel");
                return new EligibilityAction(parcel.readString(), parcel.readString(), (LocalTime) parcel.readSerializable(), parcel.readString(), parcel.readString(), parcel.readString(), OrionFacilityInfo.CREATOR.createFromParcel(parcel), OrionProductType.valueOf(parcel.readString()), (LocalTime) parcel.readSerializable(), parcel.createStringArrayList());
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final EligibilityAction[] newArray(int i) {
                return new EligibilityAction[i];
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public EligibilityAction(@NotNull String str, @NotNull String str2, @Nullable LocalTime localTime, @NotNull String str3, @NotNull String str4, @Nullable String str5, @NotNull OrionFacilityInfo orionFacilityInfo, @NotNull OrionProductType orionProductType, @NotNull LocalTime localTime2, @NotNull List<String> list) {
            super(null);
            Intrinsics.checkNotNullParameter(str, "productId");
            Intrinsics.checkNotNullParameter(str2, "attractionName");
            Intrinsics.checkNotNullParameter(str3, "parkName");
            Intrinsics.checkNotNullParameter(str4, "parkId");
            Intrinsics.checkNotNullParameter(orionFacilityInfo, "facilityInfo");
            Intrinsics.checkNotNullParameter(orionProductType, ServicesConstants.PRODUCT_TYPE);
            Intrinsics.checkNotNullParameter(localTime2, OrionDeepLinkConstants.AVAIL_TIME_KEY);
            Intrinsics.checkNotNullParameter(list, "onboardedIds");
            this.productId = str;
            this.attractionName = str2;
            this.initialTimeToSelect = localTime;
            this.parkName = str3;
            this.parkId = str4;
            this.completionDeepLink = str5;
            this.facilityInfo = orionFacilityInfo;
            this.productType = orionProductType;
            this.availTime = localTime2;
            this.onboardedIds = list;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ EligibilityAction copy$default(EligibilityAction eligibilityAction, String str, String str2, LocalTime localTime, String str3, String str4, String str5, OrionFacilityInfo orionFacilityInfo, OrionProductType orionProductType, LocalTime localTime2, List list, int i, Object obj) {
            if ((i & 1) != 0) {
                str = eligibilityAction.productId;
            }
            if ((i & 2) != 0) {
                str2 = eligibilityAction.attractionName;
            }
            if ((i & 4) != 0) {
                localTime = eligibilityAction.initialTimeToSelect;
            }
            if ((i & 8) != 0) {
                str3 = eligibilityAction.parkName;
            }
            if ((i & 16) != 0) {
                str4 = eligibilityAction.parkId;
            }
            if ((i & 32) != 0) {
                str5 = eligibilityAction.completionDeepLink;
            }
            if ((i & 64) != 0) {
                orionFacilityInfo = eligibilityAction.facilityInfo;
            }
            if ((i & 128) != 0) {
                orionProductType = eligibilityAction.productType;
            }
            if ((i & 256) != 0) {
                localTime2 = eligibilityAction.availTime;
            }
            if ((i & 512) != 0) {
                list = eligibilityAction.onboardedIds;
            }
            LocalTime localTime3 = localTime2;
            List list2 = list;
            OrionFacilityInfo orionFacilityInfo2 = orionFacilityInfo;
            OrionProductType orionProductType2 = orionProductType;
            String str6 = str4;
            String str7 = str5;
            return eligibilityAction.copy(str, str2, localTime, str3, str6, str7, orionFacilityInfo2, orionProductType2, localTime3, list2);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getProductId() {
            return this.productId;
        }

        @NotNull
        public final List<String> component10() {
            return this.onboardedIds;
        }

        @NotNull
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getAttractionName() {
            return this.attractionName;
        }

        @Nullable
        /* JADX INFO: renamed from: component3, reason: from getter */
        public final LocalTime getInitialTimeToSelect() {
            return this.initialTimeToSelect;
        }

        @NotNull
        /* JADX INFO: renamed from: component4, reason: from getter */
        public final String getParkName() {
            return this.parkName;
        }

        @NotNull
        /* JADX INFO: renamed from: component5, reason: from getter */
        public final String getParkId() {
            return this.parkId;
        }

        @Nullable
        /* JADX INFO: renamed from: component6, reason: from getter */
        public final String getCompletionDeepLink() {
            return this.completionDeepLink;
        }

        @NotNull
        /* JADX INFO: renamed from: component7, reason: from getter */
        public final OrionFacilityInfo getFacilityInfo() {
            return this.facilityInfo;
        }

        @NotNull
        /* JADX INFO: renamed from: component8, reason: from getter */
        public final OrionProductType getProductType() {
            return this.productType;
        }

        @NotNull
        /* JADX INFO: renamed from: component9, reason: from getter */
        public final LocalTime getAvailTime() {
            return this.availTime;
        }

        @NotNull
        public final EligibilityAction copy(@NotNull String productId, @NotNull String attractionName, @Nullable LocalTime initialTimeToSelect, @NotNull String parkName, @NotNull String parkId, @Nullable String completionDeepLink, @NotNull OrionFacilityInfo facilityInfo, @NotNull OrionProductType productType, @NotNull LocalTime availTime, @NotNull List<String> onboardedIds) {
            Intrinsics.checkNotNullParameter(productId, "productId");
            Intrinsics.checkNotNullParameter(attractionName, "attractionName");
            Intrinsics.checkNotNullParameter(parkName, "parkName");
            Intrinsics.checkNotNullParameter(parkId, "parkId");
            Intrinsics.checkNotNullParameter(facilityInfo, "facilityInfo");
            Intrinsics.checkNotNullParameter(productType, ServicesConstants.PRODUCT_TYPE);
            Intrinsics.checkNotNullParameter(availTime, OrionDeepLinkConstants.AVAIL_TIME_KEY);
            Intrinsics.checkNotNullParameter(onboardedIds, "onboardedIds");
            return new EligibilityAction(productId, attractionName, initialTimeToSelect, parkName, parkId, completionDeepLink, facilityInfo, productType, availTime, onboardedIds);
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof EligibilityAction)) {
                return false;
            }
            EligibilityAction eligibilityAction = (EligibilityAction) other;
            return Intrinsics.areEqual(this.productId, eligibilityAction.productId) && Intrinsics.areEqual(this.attractionName, eligibilityAction.attractionName) && Intrinsics.areEqual(this.initialTimeToSelect, eligibilityAction.initialTimeToSelect) && Intrinsics.areEqual(this.parkName, eligibilityAction.parkName) && Intrinsics.areEqual(this.parkId, eligibilityAction.parkId) && Intrinsics.areEqual(this.completionDeepLink, eligibilityAction.completionDeepLink) && Intrinsics.areEqual(this.facilityInfo, eligibilityAction.facilityInfo) && this.productType == eligibilityAction.productType && Intrinsics.areEqual(this.availTime, eligibilityAction.availTime) && Intrinsics.areEqual(this.onboardedIds, eligibilityAction.onboardedIds);
        }

        @NotNull
        public final String getAttractionName() {
            return this.attractionName;
        }

        @NotNull
        public final LocalTime getAvailTime() {
            return this.availTime;
        }

        @Nullable
        public final String getCompletionDeepLink() {
            return this.completionDeepLink;
        }

        @NotNull
        public final OrionFacilityInfo getFacilityInfo() {
            return this.facilityInfo;
        }

        @Nullable
        public final LocalTime getInitialTimeToSelect() {
            return this.initialTimeToSelect;
        }

        @NotNull
        public final List<String> getOnboardedIds() {
            return this.onboardedIds;
        }

        @NotNull
        public final String getParkId() {
            return this.parkId;
        }

        @NotNull
        public final String getParkName() {
            return this.parkName;
        }

        @NotNull
        public final String getProductId() {
            return this.productId;
        }

        @NotNull
        public final OrionProductType getProductType() {
            return this.productType;
        }

        public int hashCode() {
            int iHashCode = ((this.productId.hashCode() * 31) + this.attractionName.hashCode()) * 31;
            LocalTime localTime = this.initialTimeToSelect;
            int iHashCode2 = (((((iHashCode + (localTime == null ? 0 : localTime.hashCode())) * 31) + this.parkName.hashCode()) * 31) + this.parkId.hashCode()) * 31;
            String str = this.completionDeepLink;
            return ((((((((iHashCode2 + (str != null ? str.hashCode() : 0)) * 31) + this.facilityInfo.hashCode()) * 31) + this.productType.hashCode()) * 31) + this.availTime.hashCode()) * 31) + this.onboardedIds.hashCode();
        }

        @NotNull
        public String toString() {
            return "EligibilityAction(productId=" + this.productId + ", attractionName=" + this.attractionName + ", initialTimeToSelect=" + this.initialTimeToSelect + ", parkName=" + this.parkName + ", parkId=" + this.parkId + ", completionDeepLink=" + this.completionDeepLink + ", facilityInfo=" + this.facilityInfo + ", productType=" + this.productType + ", availTime=" + this.availTime + ", onboardedIds=" + this.onboardedIds + ")";
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(@NotNull Parcel dest, int flags) {
            Intrinsics.checkNotNullParameter(dest, "dest");
            dest.writeString(this.productId);
            dest.writeString(this.attractionName);
            dest.writeSerializable(this.initialTimeToSelect);
            dest.writeString(this.parkName);
            dest.writeString(this.parkId);
            dest.writeString(this.completionDeepLink);
            this.facilityInfo.writeToParcel(dest, flags);
            dest.writeString(this.productType.name());
            dest.writeSerializable(this.availTime);
            dest.writeStringList(this.onboardedIds);
        }

        public /* synthetic */ EligibilityAction(String str, String str2, LocalTime localTime, String str3, String str4, String str5, OrionFacilityInfo orionFacilityInfo, OrionProductType orionProductType, LocalTime localTime2, List list, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, str2, (i & 4) != 0 ? null : localTime, str3, str4, str5, orionFacilityInfo, orionProductType, localTime2, list);
        }
    }

    @Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b#\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001Bu\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\u0005\u0012\u0006\u0010\t\u001a\u00020\u0005\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00050\r\u0012\u0006\u0010\u000e\u001a\u00020\u0005\u0012\u0006\u0010\u000f\u001a\u00020\u0007\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0011\u001a\u00020\u0012\u0012\b\b\u0002\u0010\u0013\u001a\u00020\u0005¢\u0006\u0004\b\u0014\u0010\u0015J\t\u0010(\u001a\u00020\u0003HÆ\u0003J\t\u0010)\u001a\u00020\u0005HÆ\u0003J\t\u0010*\u001a\u00020\u0007HÆ\u0003J\t\u0010+\u001a\u00020\u0005HÆ\u0003J\t\u0010,\u001a\u00020\u0005HÆ\u0003J\t\u0010-\u001a\u00020\u000bHÆ\u0003J\u000f\u0010.\u001a\b\u0012\u0004\u0012\u00020\u00050\rHÆ\u0003J\t\u0010/\u001a\u00020\u0005HÆ\u0003J\t\u00100\u001a\u00020\u0007HÆ\u0003J\u000b\u00101\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\t\u00102\u001a\u00020\u0012HÆ\u0003J\t\u00103\u001a\u00020\u0005HÆ\u0003J\u0089\u0001\u00104\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u00052\b\b\u0002\u0010\t\u001a\u00020\u00052\b\b\u0002\u0010\n\u001a\u00020\u000b2\u000e\b\u0002\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00050\r2\b\b\u0002\u0010\u000e\u001a\u00020\u00052\b\b\u0002\u0010\u000f\u001a\u00020\u00072\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u0011\u001a\u00020\u00122\b\b\u0002\u0010\u0013\u001a\u00020\u0005HÆ\u0001J\u0006\u00105\u001a\u000206J\u0013\u00107\u001a\u00020\u00122\b\u00108\u001a\u0004\u0018\u000109HÖ\u0003J\t\u0010:\u001a\u000206HÖ\u0001J\t\u0010;\u001a\u00020\u0005HÖ\u0001J\u0016\u0010<\u001a\u00020=2\u0006\u0010>\u001a\u00020?2\u0006\u0010@\u001a\u000206R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0011\u0010\b\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0019R\u0011\u0010\t\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u0019R\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001fR\u0017\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00050\r¢\u0006\b\n\u0000\u001a\u0004\b \u0010!R\u0011\u0010\u000e\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010\u0019R\u0011\u0010\u000f\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b#\u0010\u001bR\u0013\u0010\u0010\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b$\u0010\u0019R\u0011\u0010\u0011\u001a\u00020\u0012¢\u0006\b\n\u0000\u001a\u0004\b%\u0010&R\u0011\u0010\u0013\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b'\u0010\u0019¨\u0006A"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/navigation/purchase/individual/OrionIndividualNavigationScreenAction$IntroAction;", "Lcom/disney/wdpro/ma/orion/ui/navigation/purchase/individual/OrionIndividualNavigationScreenAction;", "facilityInfo", "Lcom/disney/wdpro/ma/orion/ui/common/models/OrionFacilityInfo;", "attractionName", "", "initialTimeToSelect", "Ljava/time/LocalTime;", "parkName", "parkId", ServicesConstants.PRODUCT_TYPE, "Lcom/disney/wdpro/ma/orion/domain/repositories/model/common/OrionProductType;", "onboardedIds", "", "productId", OrionDeepLinkConstants.AVAIL_TIME_KEY, OrionDeepLinkConstants.COMPLETION_DEEP_LINK_KEY, OrionDeepLinkConstants.SHOW_CLOSE_ICON_KEY, "", "bookingWindow", "<init>", "(Lcom/disney/wdpro/ma/orion/ui/common/models/OrionFacilityInfo;Ljava/lang/String;Ljava/time/LocalTime;Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/ma/orion/domain/repositories/model/common/OrionProductType;Ljava/util/List;Ljava/lang/String;Ljava/time/LocalTime;Ljava/lang/String;ZLjava/lang/String;)V", "getFacilityInfo", "()Lcom/disney/wdpro/ma/orion/ui/common/models/OrionFacilityInfo;", "getAttractionName", "()Ljava/lang/String;", "getInitialTimeToSelect", "()Ljava/time/LocalTime;", "getParkName", "getParkId", "getProductType", "()Lcom/disney/wdpro/ma/orion/domain/repositories/model/common/OrionProductType;", "getOnboardedIds", "()Ljava/util/List;", "getProductId", "getAvailTime", "getCompletionDeepLink", "getShowCloseIcon", "()Z", "getBookingWindow", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "copy", "describeContents", "", "equals", "other", "", "hashCode", "toString", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class IntroAction extends OrionIndividualNavigationScreenAction {
        public static final int $stable = 8;

        @NotNull
        public static final Parcelable.Creator<IntroAction> CREATOR = new Creator();

        @NotNull
        private final String attractionName;

        @NotNull
        private final LocalTime availTime;

        @NotNull
        private final String bookingWindow;

        @Nullable
        private final String completionDeepLink;

        @NotNull
        private final OrionFacilityInfo facilityInfo;

        @NotNull
        private final LocalTime initialTimeToSelect;

        @NotNull
        private final List<String> onboardedIds;

        @NotNull
        private final String parkId;

        @NotNull
        private final String parkName;

        @NotNull
        private final String productId;

        @NotNull
        private final OrionProductType productType;
        private final boolean showCloseIcon;

        @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
        public static final class Creator implements Parcelable.Creator<IntroAction> {
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final IntroAction createFromParcel(Parcel parcel) {
                Intrinsics.checkNotNullParameter(parcel, "parcel");
                return new IntroAction(OrionFacilityInfo.CREATOR.createFromParcel(parcel), parcel.readString(), (LocalTime) parcel.readSerializable(), parcel.readString(), parcel.readString(), OrionProductType.valueOf(parcel.readString()), parcel.createStringArrayList(), parcel.readString(), (LocalTime) parcel.readSerializable(), parcel.readString(), parcel.readInt() != 0, parcel.readString());
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final IntroAction[] newArray(int i) {
                return new IntroAction[i];
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public IntroAction(@NotNull OrionFacilityInfo orionFacilityInfo, @NotNull String str, @NotNull LocalTime localTime, @NotNull String str2, @NotNull String str3, @NotNull OrionProductType orionProductType, @NotNull List<String> list, @NotNull String str4, @NotNull LocalTime localTime2, @Nullable String str5, boolean z, @NotNull String str6) {
            super(null);
            Intrinsics.checkNotNullParameter(orionFacilityInfo, "facilityInfo");
            Intrinsics.checkNotNullParameter(str, "attractionName");
            Intrinsics.checkNotNullParameter(localTime, "initialTimeToSelect");
            Intrinsics.checkNotNullParameter(str2, "parkName");
            Intrinsics.checkNotNullParameter(str3, "parkId");
            Intrinsics.checkNotNullParameter(orionProductType, ServicesConstants.PRODUCT_TYPE);
            Intrinsics.checkNotNullParameter(list, "onboardedIds");
            Intrinsics.checkNotNullParameter(str4, "productId");
            Intrinsics.checkNotNullParameter(localTime2, OrionDeepLinkConstants.AVAIL_TIME_KEY);
            Intrinsics.checkNotNullParameter(str6, "bookingWindow");
            this.facilityInfo = orionFacilityInfo;
            this.attractionName = str;
            this.initialTimeToSelect = localTime;
            this.parkName = str2;
            this.parkId = str3;
            this.productType = orionProductType;
            this.onboardedIds = list;
            this.productId = str4;
            this.availTime = localTime2;
            this.completionDeepLink = str5;
            this.showCloseIcon = z;
            this.bookingWindow = str6;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ IntroAction copy$default(IntroAction introAction, OrionFacilityInfo orionFacilityInfo, String str, LocalTime localTime, String str2, String str3, OrionProductType orionProductType, List list, String str4, LocalTime localTime2, String str5, boolean z, String str6, int i, Object obj) {
            if ((i & 1) != 0) {
                orionFacilityInfo = introAction.facilityInfo;
            }
            if ((i & 2) != 0) {
                str = introAction.attractionName;
            }
            if ((i & 4) != 0) {
                localTime = introAction.initialTimeToSelect;
            }
            if ((i & 8) != 0) {
                str2 = introAction.parkName;
            }
            if ((i & 16) != 0) {
                str3 = introAction.parkId;
            }
            if ((i & 32) != 0) {
                orionProductType = introAction.productType;
            }
            if ((i & 64) != 0) {
                list = introAction.onboardedIds;
            }
            if ((i & 128) != 0) {
                str4 = introAction.productId;
            }
            if ((i & 256) != 0) {
                localTime2 = introAction.availTime;
            }
            if ((i & 512) != 0) {
                str5 = introAction.completionDeepLink;
            }
            if ((i & 1024) != 0) {
                z = introAction.showCloseIcon;
            }
            if ((i & 2048) != 0) {
                str6 = introAction.bookingWindow;
            }
            boolean z2 = z;
            String str7 = str6;
            LocalTime localTime3 = localTime2;
            String str8 = str5;
            List list2 = list;
            String str9 = str4;
            String str10 = str3;
            OrionProductType orionProductType2 = orionProductType;
            return introAction.copy(orionFacilityInfo, str, localTime, str2, str10, orionProductType2, list2, str9, localTime3, str8, z2, str7);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final OrionFacilityInfo getFacilityInfo() {
            return this.facilityInfo;
        }

        @Nullable
        /* JADX INFO: renamed from: component10, reason: from getter */
        public final String getCompletionDeepLink() {
            return this.completionDeepLink;
        }

        /* JADX INFO: renamed from: component11, reason: from getter */
        public final boolean getShowCloseIcon() {
            return this.showCloseIcon;
        }

        @NotNull
        /* JADX INFO: renamed from: component12, reason: from getter */
        public final String getBookingWindow() {
            return this.bookingWindow;
        }

        @NotNull
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getAttractionName() {
            return this.attractionName;
        }

        @NotNull
        /* JADX INFO: renamed from: component3, reason: from getter */
        public final LocalTime getInitialTimeToSelect() {
            return this.initialTimeToSelect;
        }

        @NotNull
        /* JADX INFO: renamed from: component4, reason: from getter */
        public final String getParkName() {
            return this.parkName;
        }

        @NotNull
        /* JADX INFO: renamed from: component5, reason: from getter */
        public final String getParkId() {
            return this.parkId;
        }

        @NotNull
        /* JADX INFO: renamed from: component6, reason: from getter */
        public final OrionProductType getProductType() {
            return this.productType;
        }

        @NotNull
        public final List<String> component7() {
            return this.onboardedIds;
        }

        @NotNull
        /* JADX INFO: renamed from: component8, reason: from getter */
        public final String getProductId() {
            return this.productId;
        }

        @NotNull
        /* JADX INFO: renamed from: component9, reason: from getter */
        public final LocalTime getAvailTime() {
            return this.availTime;
        }

        @NotNull
        public final IntroAction copy(@NotNull OrionFacilityInfo facilityInfo, @NotNull String attractionName, @NotNull LocalTime initialTimeToSelect, @NotNull String parkName, @NotNull String parkId, @NotNull OrionProductType productType, @NotNull List<String> onboardedIds, @NotNull String productId, @NotNull LocalTime availTime, @Nullable String completionDeepLink, boolean showCloseIcon, @NotNull String bookingWindow) {
            Intrinsics.checkNotNullParameter(facilityInfo, "facilityInfo");
            Intrinsics.checkNotNullParameter(attractionName, "attractionName");
            Intrinsics.checkNotNullParameter(initialTimeToSelect, "initialTimeToSelect");
            Intrinsics.checkNotNullParameter(parkName, "parkName");
            Intrinsics.checkNotNullParameter(parkId, "parkId");
            Intrinsics.checkNotNullParameter(productType, ServicesConstants.PRODUCT_TYPE);
            Intrinsics.checkNotNullParameter(onboardedIds, "onboardedIds");
            Intrinsics.checkNotNullParameter(productId, "productId");
            Intrinsics.checkNotNullParameter(availTime, OrionDeepLinkConstants.AVAIL_TIME_KEY);
            Intrinsics.checkNotNullParameter(bookingWindow, "bookingWindow");
            return new IntroAction(facilityInfo, attractionName, initialTimeToSelect, parkName, parkId, productType, onboardedIds, productId, availTime, completionDeepLink, showCloseIcon, bookingWindow);
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof IntroAction)) {
                return false;
            }
            IntroAction introAction = (IntroAction) other;
            return Intrinsics.areEqual(this.facilityInfo, introAction.facilityInfo) && Intrinsics.areEqual(this.attractionName, introAction.attractionName) && Intrinsics.areEqual(this.initialTimeToSelect, introAction.initialTimeToSelect) && Intrinsics.areEqual(this.parkName, introAction.parkName) && Intrinsics.areEqual(this.parkId, introAction.parkId) && this.productType == introAction.productType && Intrinsics.areEqual(this.onboardedIds, introAction.onboardedIds) && Intrinsics.areEqual(this.productId, introAction.productId) && Intrinsics.areEqual(this.availTime, introAction.availTime) && Intrinsics.areEqual(this.completionDeepLink, introAction.completionDeepLink) && this.showCloseIcon == introAction.showCloseIcon && Intrinsics.areEqual(this.bookingWindow, introAction.bookingWindow);
        }

        @NotNull
        public final String getAttractionName() {
            return this.attractionName;
        }

        @NotNull
        public final LocalTime getAvailTime() {
            return this.availTime;
        }

        @NotNull
        public final String getBookingWindow() {
            return this.bookingWindow;
        }

        @Nullable
        public final String getCompletionDeepLink() {
            return this.completionDeepLink;
        }

        @NotNull
        public final OrionFacilityInfo getFacilityInfo() {
            return this.facilityInfo;
        }

        @NotNull
        public final LocalTime getInitialTimeToSelect() {
            return this.initialTimeToSelect;
        }

        @NotNull
        public final List<String> getOnboardedIds() {
            return this.onboardedIds;
        }

        @NotNull
        public final String getParkId() {
            return this.parkId;
        }

        @NotNull
        public final String getParkName() {
            return this.parkName;
        }

        @NotNull
        public final String getProductId() {
            return this.productId;
        }

        @NotNull
        public final OrionProductType getProductType() {
            return this.productType;
        }

        public final boolean getShowCloseIcon() {
            return this.showCloseIcon;
        }

        public int hashCode() {
            int iHashCode = ((((((((((((((((this.facilityInfo.hashCode() * 31) + this.attractionName.hashCode()) * 31) + this.initialTimeToSelect.hashCode()) * 31) + this.parkName.hashCode()) * 31) + this.parkId.hashCode()) * 31) + this.productType.hashCode()) * 31) + this.onboardedIds.hashCode()) * 31) + this.productId.hashCode()) * 31) + this.availTime.hashCode()) * 31;
            String str = this.completionDeepLink;
            return ((((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + Boolean.hashCode(this.showCloseIcon)) * 31) + this.bookingWindow.hashCode();
        }

        @NotNull
        public String toString() {
            return "IntroAction(facilityInfo=" + this.facilityInfo + ", attractionName=" + this.attractionName + ", initialTimeToSelect=" + this.initialTimeToSelect + ", parkName=" + this.parkName + ", parkId=" + this.parkId + ", productType=" + this.productType + ", onboardedIds=" + this.onboardedIds + ", productId=" + this.productId + ", availTime=" + this.availTime + ", completionDeepLink=" + this.completionDeepLink + ", showCloseIcon=" + this.showCloseIcon + ", bookingWindow=" + this.bookingWindow + ")";
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(@NotNull Parcel dest, int flags) {
            Intrinsics.checkNotNullParameter(dest, "dest");
            this.facilityInfo.writeToParcel(dest, flags);
            dest.writeString(this.attractionName);
            dest.writeSerializable(this.initialTimeToSelect);
            dest.writeString(this.parkName);
            dest.writeString(this.parkId);
            dest.writeString(this.productType.name());
            dest.writeStringList(this.onboardedIds);
            dest.writeString(this.productId);
            dest.writeSerializable(this.availTime);
            dest.writeString(this.completionDeepLink);
            dest.writeInt(this.showCloseIcon ? 1 : 0);
            dest.writeString(this.bookingWindow);
        }

        public /* synthetic */ IntroAction(OrionFacilityInfo orionFacilityInfo, String str, LocalTime localTime, String str2, String str3, OrionProductType orionProductType, List list, String str4, LocalTime localTime2, String str5, boolean z, String str6, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(orionFacilityInfo, str, localTime, str2, str3, orionProductType, list, str4, localTime2, (i & 512) != 0 ? null : str5, (i & 1024) != 0 ? false : z, (i & 2048) != 0 ? "0" : str6);
        }
    }

    @Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b&\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0085\u0001\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t\u0012\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\r\u0012\u0006\u0010\u000e\u001a\u00020\u0003\u0012\u0006\u0010\u000f\u001a\u00020\u0003\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011\u0012\u0006\u0010\u0012\u001a\u00020\r\u0012\b\u0010\u0013\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0014\u001a\u00020\u0003¢\u0006\u0004\b\u0015\u0010\u0016J\t\u0010)\u001a\u00020\u0003HÆ\u0003J\t\u0010*\u001a\u00020\u0005HÆ\u0003J\t\u0010+\u001a\u00020\u0003HÆ\u0003J\t\u0010,\u001a\u00020\u0003HÆ\u0003J\u000f\u0010-\u001a\b\u0012\u0004\u0012\u00020\n0\tHÆ\u0003J\u000f\u0010.\u001a\b\u0012\u0004\u0012\u00020\n0\tHÆ\u0003J\u000b\u0010/\u001a\u0004\u0018\u00010\rHÆ\u0003J\t\u00100\u001a\u00020\u0003HÆ\u0003J\t\u00101\u001a\u00020\u0003HÆ\u0003J\u000b\u00102\u001a\u0004\u0018\u00010\u0011HÆ\u0003J\t\u00103\u001a\u00020\rHÆ\u0003J\u000b\u00104\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u00105\u001a\u00020\u0003HÆ\u0003J\u009d\u0001\u00106\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t2\u000e\b\u0002\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\r2\b\b\u0002\u0010\u000e\u001a\u00020\u00032\b\b\u0002\u0010\u000f\u001a\u00020\u00032\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00112\b\b\u0002\u0010\u0012\u001a\u00020\r2\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0014\u001a\u00020\u0003HÆ\u0001J\u0006\u00107\u001a\u000208J\u0013\u00109\u001a\u00020:2\b\u0010;\u001a\u0004\u0018\u00010<HÖ\u0003J\t\u0010=\u001a\u000208HÖ\u0001J\t\u0010>\u001a\u00020\u0003HÖ\u0001J\u0016\u0010?\u001a\u00020@2\u0006\u0010A\u001a\u00020B2\u0006\u0010C\u001a\u000208R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0018R\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0018R\u0017\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001eR\u0017\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u001eR\u0013\u0010\f\u001a\u0004\u0018\u00010\r¢\u0006\b\n\u0000\u001a\u0004\b \u0010!R\u0011\u0010\u000e\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010\u0018R\u0011\u0010\u000f\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b#\u0010\u0018R\u0013\u0010\u0010\u001a\u0004\u0018\u00010\u0011¢\u0006\b\n\u0000\u001a\u0004\b$\u0010%R\u0011\u0010\u0012\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b&\u0010!R\u0013\u0010\u0013\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b'\u0010\u0018R\u0011\u0010\u0014\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b(\u0010\u0018¨\u0006D"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/navigation/purchase/individual/OrionIndividualNavigationScreenAction$IsEligibleAndOnboardedAction;", "Lcom/disney/wdpro/ma/orion/ui/navigation/purchase/individual/OrionIndividualNavigationScreenAction;", "activeGuestId", "", ServicesConstants.PRODUCT_TYPE, "Lcom/disney/wdpro/ma/orion/domain/repositories/model/common/OrionProductType;", "productId", "attractionName", "eligibleGuests", "", "Lcom/disney/wdpro/ma/orion/ui/common/models/OrionGuestModel;", "ineligibleGuests", "initialTimeToSelect", "Ljava/time/LocalTime;", "parkName", "parkId", "facilityInfo", "Lcom/disney/wdpro/ma/orion/ui/common/models/OrionFacilityInfo;", OrionDeepLinkConstants.AVAIL_TIME_KEY, OrionDeepLinkConstants.COMPLETION_DEEP_LINK_KEY, "bookingWindow", "<init>", "(Ljava/lang/String;Lcom/disney/wdpro/ma/orion/domain/repositories/model/common/OrionProductType;Ljava/lang/String;Ljava/lang/String;Ljava/util/Set;Ljava/util/Set;Ljava/time/LocalTime;Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/ma/orion/ui/common/models/OrionFacilityInfo;Ljava/time/LocalTime;Ljava/lang/String;Ljava/lang/String;)V", "getActiveGuestId", "()Ljava/lang/String;", "getProductType", "()Lcom/disney/wdpro/ma/orion/domain/repositories/model/common/OrionProductType;", "getProductId", "getAttractionName", "getEligibleGuests", "()Ljava/util/Set;", "getIneligibleGuests", "getInitialTimeToSelect", "()Ljava/time/LocalTime;", "getParkName", "getParkId", "getFacilityInfo", "()Lcom/disney/wdpro/ma/orion/ui/common/models/OrionFacilityInfo;", "getAvailTime", "getCompletionDeepLink", "getBookingWindow", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "copy", "describeContents", "", "equals", "", "other", "", "hashCode", "toString", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class IsEligibleAndOnboardedAction extends OrionIndividualNavigationScreenAction {
        public static final int $stable = 8;

        @NotNull
        public static final Parcelable.Creator<IsEligibleAndOnboardedAction> CREATOR = new Creator();

        @NotNull
        private final String activeGuestId;

        @NotNull
        private final String attractionName;

        @NotNull
        private final LocalTime availTime;

        @NotNull
        private final String bookingWindow;

        @Nullable
        private final String completionDeepLink;

        @NotNull
        private final Set<OrionGuestModel> eligibleGuests;

        @Nullable
        private final OrionFacilityInfo facilityInfo;

        @NotNull
        private final Set<OrionGuestModel> ineligibleGuests;

        @Nullable
        private final LocalTime initialTimeToSelect;

        @NotNull
        private final String parkId;

        @NotNull
        private final String parkName;

        @NotNull
        private final String productId;

        @NotNull
        private final OrionProductType productType;

        @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
        public static final class Creator implements Parcelable.Creator<IsEligibleAndOnboardedAction> {
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final IsEligibleAndOnboardedAction createFromParcel(Parcel parcel) {
                Intrinsics.checkNotNullParameter(parcel, "parcel");
                String string = parcel.readString();
                OrionProductType orionProductTypeValueOf = OrionProductType.valueOf(parcel.readString());
                String string2 = parcel.readString();
                String string3 = parcel.readString();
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
                return new IsEligibleAndOnboardedAction(string, orionProductTypeValueOf, string2, string3, linkedHashSet, linkedHashSet2, (LocalTime) parcel.readSerializable(), parcel.readString(), parcel.readString(), parcel.readInt() == 0 ? null : OrionFacilityInfo.CREATOR.createFromParcel(parcel), (LocalTime) parcel.readSerializable(), parcel.readString(), parcel.readString());
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final IsEligibleAndOnboardedAction[] newArray(int i) {
                return new IsEligibleAndOnboardedAction[i];
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public IsEligibleAndOnboardedAction(@NotNull String str, @NotNull OrionProductType orionProductType, @NotNull String str2, @NotNull String str3, @NotNull Set<OrionGuestModel> set, @NotNull Set<OrionGuestModel> set2, @Nullable LocalTime localTime, @NotNull String str4, @NotNull String str5, @Nullable OrionFacilityInfo orionFacilityInfo, @NotNull LocalTime localTime2, @Nullable String str6, @NotNull String str7) {
            super(null);
            Intrinsics.checkNotNullParameter(str, "activeGuestId");
            Intrinsics.checkNotNullParameter(orionProductType, ServicesConstants.PRODUCT_TYPE);
            Intrinsics.checkNotNullParameter(str2, "productId");
            Intrinsics.checkNotNullParameter(str3, "attractionName");
            Intrinsics.checkNotNullParameter(set, "eligibleGuests");
            Intrinsics.checkNotNullParameter(set2, "ineligibleGuests");
            Intrinsics.checkNotNullParameter(str4, "parkName");
            Intrinsics.checkNotNullParameter(str5, "parkId");
            Intrinsics.checkNotNullParameter(localTime2, OrionDeepLinkConstants.AVAIL_TIME_KEY);
            Intrinsics.checkNotNullParameter(str7, "bookingWindow");
            this.activeGuestId = str;
            this.productType = orionProductType;
            this.productId = str2;
            this.attractionName = str3;
            this.eligibleGuests = set;
            this.ineligibleGuests = set2;
            this.initialTimeToSelect = localTime;
            this.parkName = str4;
            this.parkId = str5;
            this.facilityInfo = orionFacilityInfo;
            this.availTime = localTime2;
            this.completionDeepLink = str6;
            this.bookingWindow = str7;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ IsEligibleAndOnboardedAction copy$default(IsEligibleAndOnboardedAction isEligibleAndOnboardedAction, String str, OrionProductType orionProductType, String str2, String str3, Set set, Set set2, LocalTime localTime, String str4, String str5, OrionFacilityInfo orionFacilityInfo, LocalTime localTime2, String str6, String str7, int i, Object obj) {
            if ((i & 1) != 0) {
                str = isEligibleAndOnboardedAction.activeGuestId;
            }
            return isEligibleAndOnboardedAction.copy(str, (i & 2) != 0 ? isEligibleAndOnboardedAction.productType : orionProductType, (i & 4) != 0 ? isEligibleAndOnboardedAction.productId : str2, (i & 8) != 0 ? isEligibleAndOnboardedAction.attractionName : str3, (i & 16) != 0 ? isEligibleAndOnboardedAction.eligibleGuests : set, (i & 32) != 0 ? isEligibleAndOnboardedAction.ineligibleGuests : set2, (i & 64) != 0 ? isEligibleAndOnboardedAction.initialTimeToSelect : localTime, (i & 128) != 0 ? isEligibleAndOnboardedAction.parkName : str4, (i & 256) != 0 ? isEligibleAndOnboardedAction.parkId : str5, (i & 512) != 0 ? isEligibleAndOnboardedAction.facilityInfo : orionFacilityInfo, (i & 1024) != 0 ? isEligibleAndOnboardedAction.availTime : localTime2, (i & 2048) != 0 ? isEligibleAndOnboardedAction.completionDeepLink : str6, (i & 4096) != 0 ? isEligibleAndOnboardedAction.bookingWindow : str7);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getActiveGuestId() {
            return this.activeGuestId;
        }

        @Nullable
        /* JADX INFO: renamed from: component10, reason: from getter */
        public final OrionFacilityInfo getFacilityInfo() {
            return this.facilityInfo;
        }

        @NotNull
        /* JADX INFO: renamed from: component11, reason: from getter */
        public final LocalTime getAvailTime() {
            return this.availTime;
        }

        @Nullable
        /* JADX INFO: renamed from: component12, reason: from getter */
        public final String getCompletionDeepLink() {
            return this.completionDeepLink;
        }

        @NotNull
        /* JADX INFO: renamed from: component13, reason: from getter */
        public final String getBookingWindow() {
            return this.bookingWindow;
        }

        @NotNull
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final OrionProductType getProductType() {
            return this.productType;
        }

        @NotNull
        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getProductId() {
            return this.productId;
        }

        @NotNull
        /* JADX INFO: renamed from: component4, reason: from getter */
        public final String getAttractionName() {
            return this.attractionName;
        }

        @NotNull
        public final Set<OrionGuestModel> component5() {
            return this.eligibleGuests;
        }

        @NotNull
        public final Set<OrionGuestModel> component6() {
            return this.ineligibleGuests;
        }

        @Nullable
        /* JADX INFO: renamed from: component7, reason: from getter */
        public final LocalTime getInitialTimeToSelect() {
            return this.initialTimeToSelect;
        }

        @NotNull
        /* JADX INFO: renamed from: component8, reason: from getter */
        public final String getParkName() {
            return this.parkName;
        }

        @NotNull
        /* JADX INFO: renamed from: component9, reason: from getter */
        public final String getParkId() {
            return this.parkId;
        }

        @NotNull
        public final IsEligibleAndOnboardedAction copy(@NotNull String activeGuestId, @NotNull OrionProductType productType, @NotNull String productId, @NotNull String attractionName, @NotNull Set<OrionGuestModel> eligibleGuests, @NotNull Set<OrionGuestModel> ineligibleGuests, @Nullable LocalTime initialTimeToSelect, @NotNull String parkName, @NotNull String parkId, @Nullable OrionFacilityInfo facilityInfo, @NotNull LocalTime availTime, @Nullable String completionDeepLink, @NotNull String bookingWindow) {
            Intrinsics.checkNotNullParameter(activeGuestId, "activeGuestId");
            Intrinsics.checkNotNullParameter(productType, ServicesConstants.PRODUCT_TYPE);
            Intrinsics.checkNotNullParameter(productId, "productId");
            Intrinsics.checkNotNullParameter(attractionName, "attractionName");
            Intrinsics.checkNotNullParameter(eligibleGuests, "eligibleGuests");
            Intrinsics.checkNotNullParameter(ineligibleGuests, "ineligibleGuests");
            Intrinsics.checkNotNullParameter(parkName, "parkName");
            Intrinsics.checkNotNullParameter(parkId, "parkId");
            Intrinsics.checkNotNullParameter(availTime, OrionDeepLinkConstants.AVAIL_TIME_KEY);
            Intrinsics.checkNotNullParameter(bookingWindow, "bookingWindow");
            return new IsEligibleAndOnboardedAction(activeGuestId, productType, productId, attractionName, eligibleGuests, ineligibleGuests, initialTimeToSelect, parkName, parkId, facilityInfo, availTime, completionDeepLink, bookingWindow);
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof IsEligibleAndOnboardedAction)) {
                return false;
            }
            IsEligibleAndOnboardedAction isEligibleAndOnboardedAction = (IsEligibleAndOnboardedAction) other;
            return Intrinsics.areEqual(this.activeGuestId, isEligibleAndOnboardedAction.activeGuestId) && this.productType == isEligibleAndOnboardedAction.productType && Intrinsics.areEqual(this.productId, isEligibleAndOnboardedAction.productId) && Intrinsics.areEqual(this.attractionName, isEligibleAndOnboardedAction.attractionName) && Intrinsics.areEqual(this.eligibleGuests, isEligibleAndOnboardedAction.eligibleGuests) && Intrinsics.areEqual(this.ineligibleGuests, isEligibleAndOnboardedAction.ineligibleGuests) && Intrinsics.areEqual(this.initialTimeToSelect, isEligibleAndOnboardedAction.initialTimeToSelect) && Intrinsics.areEqual(this.parkName, isEligibleAndOnboardedAction.parkName) && Intrinsics.areEqual(this.parkId, isEligibleAndOnboardedAction.parkId) && Intrinsics.areEqual(this.facilityInfo, isEligibleAndOnboardedAction.facilityInfo) && Intrinsics.areEqual(this.availTime, isEligibleAndOnboardedAction.availTime) && Intrinsics.areEqual(this.completionDeepLink, isEligibleAndOnboardedAction.completionDeepLink) && Intrinsics.areEqual(this.bookingWindow, isEligibleAndOnboardedAction.bookingWindow);
        }

        @NotNull
        public final String getActiveGuestId() {
            return this.activeGuestId;
        }

        @NotNull
        public final String getAttractionName() {
            return this.attractionName;
        }

        @NotNull
        public final LocalTime getAvailTime() {
            return this.availTime;
        }

        @NotNull
        public final String getBookingWindow() {
            return this.bookingWindow;
        }

        @Nullable
        public final String getCompletionDeepLink() {
            return this.completionDeepLink;
        }

        @NotNull
        public final Set<OrionGuestModel> getEligibleGuests() {
            return this.eligibleGuests;
        }

        @Nullable
        public final OrionFacilityInfo getFacilityInfo() {
            return this.facilityInfo;
        }

        @NotNull
        public final Set<OrionGuestModel> getIneligibleGuests() {
            return this.ineligibleGuests;
        }

        @Nullable
        public final LocalTime getInitialTimeToSelect() {
            return this.initialTimeToSelect;
        }

        @NotNull
        public final String getParkId() {
            return this.parkId;
        }

        @NotNull
        public final String getParkName() {
            return this.parkName;
        }

        @NotNull
        public final String getProductId() {
            return this.productId;
        }

        @NotNull
        public final OrionProductType getProductType() {
            return this.productType;
        }

        public int hashCode() {
            int iHashCode = ((((((((((this.activeGuestId.hashCode() * 31) + this.productType.hashCode()) * 31) + this.productId.hashCode()) * 31) + this.attractionName.hashCode()) * 31) + this.eligibleGuests.hashCode()) * 31) + this.ineligibleGuests.hashCode()) * 31;
            LocalTime localTime = this.initialTimeToSelect;
            int iHashCode2 = (((((iHashCode + (localTime == null ? 0 : localTime.hashCode())) * 31) + this.parkName.hashCode()) * 31) + this.parkId.hashCode()) * 31;
            OrionFacilityInfo orionFacilityInfo = this.facilityInfo;
            int iHashCode3 = (((iHashCode2 + (orionFacilityInfo == null ? 0 : orionFacilityInfo.hashCode())) * 31) + this.availTime.hashCode()) * 31;
            String str = this.completionDeepLink;
            return ((iHashCode3 + (str != null ? str.hashCode() : 0)) * 31) + this.bookingWindow.hashCode();
        }

        @NotNull
        public String toString() {
            return "IsEligibleAndOnboardedAction(activeGuestId=" + this.activeGuestId + ", productType=" + this.productType + ", productId=" + this.productId + ", attractionName=" + this.attractionName + ", eligibleGuests=" + this.eligibleGuests + ", ineligibleGuests=" + this.ineligibleGuests + ", initialTimeToSelect=" + this.initialTimeToSelect + ", parkName=" + this.parkName + ", parkId=" + this.parkId + ", facilityInfo=" + this.facilityInfo + ", availTime=" + this.availTime + ", completionDeepLink=" + this.completionDeepLink + ", bookingWindow=" + this.bookingWindow + ")";
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(@NotNull Parcel dest, int flags) {
            Intrinsics.checkNotNullParameter(dest, "dest");
            dest.writeString(this.activeGuestId);
            dest.writeString(this.productType.name());
            dest.writeString(this.productId);
            dest.writeString(this.attractionName);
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
            dest.writeSerializable(this.initialTimeToSelect);
            dest.writeString(this.parkName);
            dest.writeString(this.parkId);
            OrionFacilityInfo orionFacilityInfo = this.facilityInfo;
            if (orionFacilityInfo == null) {
                dest.writeInt(0);
            } else {
                dest.writeInt(1);
                orionFacilityInfo.writeToParcel(dest, flags);
            }
            dest.writeSerializable(this.availTime);
            dest.writeString(this.completionDeepLink);
            dest.writeString(this.bookingWindow);
        }

        public /* synthetic */ IsEligibleAndOnboardedAction(String str, OrionProductType orionProductType, String str2, String str3, Set set, Set set2, LocalTime localTime, String str4, String str5, OrionFacilityInfo orionFacilityInfo, LocalTime localTime2, String str6, String str7, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, orionProductType, str2, str3, set, set2, (i & 64) != 0 ? null : localTime, str4, str5, orionFacilityInfo, localTime2, str6, (i & 4096) != 0 ? "0" : str7);
        }
    }

    @Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b#\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0087\u0001\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t\u0012\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\r\u0012\u0006\u0010\u000e\u001a\u00020\u0003\u0012\u0006\u0010\u000f\u001a\u00020\u0003\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\r\u0012\b\u0010\u0013\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0014\u001a\u00020\u0015¢\u0006\u0004\b\u0016\u0010\u0017J\t\u0010*\u001a\u00020\u0003HÆ\u0003J\t\u0010+\u001a\u00020\u0005HÆ\u0003J\u000b\u0010,\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010-\u001a\u00020\u0003HÆ\u0003J\u000f\u0010.\u001a\b\u0012\u0004\u0012\u00020\n0\tHÆ\u0003J\u000f\u0010/\u001a\b\u0012\u0004\u0012\u00020\n0\tHÆ\u0003J\u000b\u00100\u001a\u0004\u0018\u00010\rHÆ\u0003J\t\u00101\u001a\u00020\u0003HÆ\u0003J\t\u00102\u001a\u00020\u0003HÆ\u0003J\u000b\u00103\u001a\u0004\u0018\u00010\u0011HÆ\u0003J\u000b\u00104\u001a\u0004\u0018\u00010\rHÆ\u0003J\u000b\u00105\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u00106\u001a\u00020\u0015HÆ\u0003J¡\u0001\u00107\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t2\u000e\b\u0002\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\r2\b\b\u0002\u0010\u000e\u001a\u00020\u00032\b\b\u0002\u0010\u000f\u001a\u00020\u00032\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00112\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0014\u001a\u00020\u0015HÆ\u0001J\u0006\u00108\u001a\u000209J\u0013\u0010:\u001a\u00020\u00152\b\u0010;\u001a\u0004\u0018\u00010<HÖ\u0003J\t\u0010=\u001a\u000209HÖ\u0001J\t\u0010>\u001a\u00020\u0003HÖ\u0001J\u0016\u0010?\u001a\u00020@2\u0006\u0010A\u001a\u00020B2\u0006\u0010C\u001a\u000209R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0019R\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u0019R\u0017\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001fR\u0017\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u001fR\u0013\u0010\f\u001a\u0004\u0018\u00010\r¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\"R\u0011\u0010\u000e\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b#\u0010\u0019R\u0011\u0010\u000f\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b$\u0010\u0019R\u0013\u0010\u0010\u001a\u0004\u0018\u00010\u0011¢\u0006\b\n\u0000\u001a\u0004\b%\u0010&R\u0013\u0010\u0012\u001a\u0004\u0018\u00010\r¢\u0006\b\n\u0000\u001a\u0004\b'\u0010\"R\u0013\u0010\u0013\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b(\u0010\u0019R\u0011\u0010\u0014\u001a\u00020\u0015¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010)¨\u0006D"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/navigation/purchase/individual/OrionIndividualNavigationScreenAction$PartySelectedAction;", "Lcom/disney/wdpro/ma/orion/ui/navigation/purchase/individual/OrionIndividualNavigationScreenAction;", "activeGuestId", "", ServicesConstants.PRODUCT_TYPE, "Lcom/disney/wdpro/ma/orion/domain/repositories/model/common/OrionProductType;", "productId", "attractionName", "eligibleGuests", "", "Lcom/disney/wdpro/ma/orion/ui/common/models/OrionGuestModel;", "ineligibleGuests", "initialTimeToSelect", "Ljava/time/LocalTime;", "parkName", "parkId", "facilityInfo", "Lcom/disney/wdpro/ma/orion/ui/common/models/OrionFacilityInfo;", OrionDeepLinkConstants.AVAIL_TIME_KEY, OrionDeepLinkConstants.COMPLETION_DEEP_LINK_KEY, "isOnboarded", "", "<init>", "(Ljava/lang/String;Lcom/disney/wdpro/ma/orion/domain/repositories/model/common/OrionProductType;Ljava/lang/String;Ljava/lang/String;Ljava/util/Set;Ljava/util/Set;Ljava/time/LocalTime;Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/ma/orion/ui/common/models/OrionFacilityInfo;Ljava/time/LocalTime;Ljava/lang/String;Z)V", "getActiveGuestId", "()Ljava/lang/String;", "getProductType", "()Lcom/disney/wdpro/ma/orion/domain/repositories/model/common/OrionProductType;", "getProductId", "getAttractionName", "getEligibleGuests", "()Ljava/util/Set;", "getIneligibleGuests", "getInitialTimeToSelect", "()Ljava/time/LocalTime;", "getParkName", "getParkId", "getFacilityInfo", "()Lcom/disney/wdpro/ma/orion/ui/common/models/OrionFacilityInfo;", "getAvailTime", "getCompletionDeepLink", "()Z", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "copy", "describeContents", "", "equals", "other", "", "hashCode", "toString", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class PartySelectedAction extends OrionIndividualNavigationScreenAction {
        public static final int $stable = 8;

        @NotNull
        public static final Parcelable.Creator<PartySelectedAction> CREATOR = new Creator();

        @NotNull
        private final String activeGuestId;

        @NotNull
        private final String attractionName;

        @Nullable
        private final LocalTime availTime;

        @Nullable
        private final String completionDeepLink;

        @NotNull
        private final Set<OrionGuestModel> eligibleGuests;

        @Nullable
        private final OrionFacilityInfo facilityInfo;

        @NotNull
        private final Set<OrionGuestModel> ineligibleGuests;

        @Nullable
        private final LocalTime initialTimeToSelect;
        private final boolean isOnboarded;

        @NotNull
        private final String parkId;

        @NotNull
        private final String parkName;

        @Nullable
        private final String productId;

        @NotNull
        private final OrionProductType productType;

        @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
        public static final class Creator implements Parcelable.Creator<PartySelectedAction> {
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final PartySelectedAction createFromParcel(Parcel parcel) {
                Intrinsics.checkNotNullParameter(parcel, "parcel");
                String string = parcel.readString();
                OrionProductType orionProductTypeValueOf = OrionProductType.valueOf(parcel.readString());
                String string2 = parcel.readString();
                String string3 = parcel.readString();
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
                return new PartySelectedAction(string, orionProductTypeValueOf, string2, string3, linkedHashSet, linkedHashSet2, (LocalTime) parcel.readSerializable(), parcel.readString(), parcel.readString(), parcel.readInt() == 0 ? null : OrionFacilityInfo.CREATOR.createFromParcel(parcel), (LocalTime) parcel.readSerializable(), parcel.readString(), parcel.readInt() != 0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final PartySelectedAction[] newArray(int i) {
                return new PartySelectedAction[i];
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public PartySelectedAction(@NotNull String str, @NotNull OrionProductType orionProductType, @Nullable String str2, @NotNull String str3, @NotNull Set<OrionGuestModel> set, @NotNull Set<OrionGuestModel> set2, @Nullable LocalTime localTime, @NotNull String str4, @NotNull String str5, @Nullable OrionFacilityInfo orionFacilityInfo, @Nullable LocalTime localTime2, @Nullable String str6, boolean z) {
            super(null);
            Intrinsics.checkNotNullParameter(str, "activeGuestId");
            Intrinsics.checkNotNullParameter(orionProductType, ServicesConstants.PRODUCT_TYPE);
            Intrinsics.checkNotNullParameter(str3, "attractionName");
            Intrinsics.checkNotNullParameter(set, "eligibleGuests");
            Intrinsics.checkNotNullParameter(set2, "ineligibleGuests");
            Intrinsics.checkNotNullParameter(str4, "parkName");
            Intrinsics.checkNotNullParameter(str5, "parkId");
            this.activeGuestId = str;
            this.productType = orionProductType;
            this.productId = str2;
            this.attractionName = str3;
            this.eligibleGuests = set;
            this.ineligibleGuests = set2;
            this.initialTimeToSelect = localTime;
            this.parkName = str4;
            this.parkId = str5;
            this.facilityInfo = orionFacilityInfo;
            this.availTime = localTime2;
            this.completionDeepLink = str6;
            this.isOnboarded = z;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ PartySelectedAction copy$default(PartySelectedAction partySelectedAction, String str, OrionProductType orionProductType, String str2, String str3, Set set, Set set2, LocalTime localTime, String str4, String str5, OrionFacilityInfo orionFacilityInfo, LocalTime localTime2, String str6, boolean z, int i, Object obj) {
            if ((i & 1) != 0) {
                str = partySelectedAction.activeGuestId;
            }
            return partySelectedAction.copy(str, (i & 2) != 0 ? partySelectedAction.productType : orionProductType, (i & 4) != 0 ? partySelectedAction.productId : str2, (i & 8) != 0 ? partySelectedAction.attractionName : str3, (i & 16) != 0 ? partySelectedAction.eligibleGuests : set, (i & 32) != 0 ? partySelectedAction.ineligibleGuests : set2, (i & 64) != 0 ? partySelectedAction.initialTimeToSelect : localTime, (i & 128) != 0 ? partySelectedAction.parkName : str4, (i & 256) != 0 ? partySelectedAction.parkId : str5, (i & 512) != 0 ? partySelectedAction.facilityInfo : orionFacilityInfo, (i & 1024) != 0 ? partySelectedAction.availTime : localTime2, (i & 2048) != 0 ? partySelectedAction.completionDeepLink : str6, (i & 4096) != 0 ? partySelectedAction.isOnboarded : z);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getActiveGuestId() {
            return this.activeGuestId;
        }

        @Nullable
        /* JADX INFO: renamed from: component10, reason: from getter */
        public final OrionFacilityInfo getFacilityInfo() {
            return this.facilityInfo;
        }

        @Nullable
        /* JADX INFO: renamed from: component11, reason: from getter */
        public final LocalTime getAvailTime() {
            return this.availTime;
        }

        @Nullable
        /* JADX INFO: renamed from: component12, reason: from getter */
        public final String getCompletionDeepLink() {
            return this.completionDeepLink;
        }

        /* JADX INFO: renamed from: component13, reason: from getter */
        public final boolean getIsOnboarded() {
            return this.isOnboarded;
        }

        @NotNull
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final OrionProductType getProductType() {
            return this.productType;
        }

        @Nullable
        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getProductId() {
            return this.productId;
        }

        @NotNull
        /* JADX INFO: renamed from: component4, reason: from getter */
        public final String getAttractionName() {
            return this.attractionName;
        }

        @NotNull
        public final Set<OrionGuestModel> component5() {
            return this.eligibleGuests;
        }

        @NotNull
        public final Set<OrionGuestModel> component6() {
            return this.ineligibleGuests;
        }

        @Nullable
        /* JADX INFO: renamed from: component7, reason: from getter */
        public final LocalTime getInitialTimeToSelect() {
            return this.initialTimeToSelect;
        }

        @NotNull
        /* JADX INFO: renamed from: component8, reason: from getter */
        public final String getParkName() {
            return this.parkName;
        }

        @NotNull
        /* JADX INFO: renamed from: component9, reason: from getter */
        public final String getParkId() {
            return this.parkId;
        }

        @NotNull
        public final PartySelectedAction copy(@NotNull String activeGuestId, @NotNull OrionProductType productType, @Nullable String productId, @NotNull String attractionName, @NotNull Set<OrionGuestModel> eligibleGuests, @NotNull Set<OrionGuestModel> ineligibleGuests, @Nullable LocalTime initialTimeToSelect, @NotNull String parkName, @NotNull String parkId, @Nullable OrionFacilityInfo facilityInfo, @Nullable LocalTime availTime, @Nullable String completionDeepLink, boolean isOnboarded) {
            Intrinsics.checkNotNullParameter(activeGuestId, "activeGuestId");
            Intrinsics.checkNotNullParameter(productType, ServicesConstants.PRODUCT_TYPE);
            Intrinsics.checkNotNullParameter(attractionName, "attractionName");
            Intrinsics.checkNotNullParameter(eligibleGuests, "eligibleGuests");
            Intrinsics.checkNotNullParameter(ineligibleGuests, "ineligibleGuests");
            Intrinsics.checkNotNullParameter(parkName, "parkName");
            Intrinsics.checkNotNullParameter(parkId, "parkId");
            return new PartySelectedAction(activeGuestId, productType, productId, attractionName, eligibleGuests, ineligibleGuests, initialTimeToSelect, parkName, parkId, facilityInfo, availTime, completionDeepLink, isOnboarded);
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof PartySelectedAction)) {
                return false;
            }
            PartySelectedAction partySelectedAction = (PartySelectedAction) other;
            return Intrinsics.areEqual(this.activeGuestId, partySelectedAction.activeGuestId) && this.productType == partySelectedAction.productType && Intrinsics.areEqual(this.productId, partySelectedAction.productId) && Intrinsics.areEqual(this.attractionName, partySelectedAction.attractionName) && Intrinsics.areEqual(this.eligibleGuests, partySelectedAction.eligibleGuests) && Intrinsics.areEqual(this.ineligibleGuests, partySelectedAction.ineligibleGuests) && Intrinsics.areEqual(this.initialTimeToSelect, partySelectedAction.initialTimeToSelect) && Intrinsics.areEqual(this.parkName, partySelectedAction.parkName) && Intrinsics.areEqual(this.parkId, partySelectedAction.parkId) && Intrinsics.areEqual(this.facilityInfo, partySelectedAction.facilityInfo) && Intrinsics.areEqual(this.availTime, partySelectedAction.availTime) && Intrinsics.areEqual(this.completionDeepLink, partySelectedAction.completionDeepLink) && this.isOnboarded == partySelectedAction.isOnboarded;
        }

        @NotNull
        public final String getActiveGuestId() {
            return this.activeGuestId;
        }

        @NotNull
        public final String getAttractionName() {
            return this.attractionName;
        }

        @Nullable
        public final LocalTime getAvailTime() {
            return this.availTime;
        }

        @Nullable
        public final String getCompletionDeepLink() {
            return this.completionDeepLink;
        }

        @NotNull
        public final Set<OrionGuestModel> getEligibleGuests() {
            return this.eligibleGuests;
        }

        @Nullable
        public final OrionFacilityInfo getFacilityInfo() {
            return this.facilityInfo;
        }

        @NotNull
        public final Set<OrionGuestModel> getIneligibleGuests() {
            return this.ineligibleGuests;
        }

        @Nullable
        public final LocalTime getInitialTimeToSelect() {
            return this.initialTimeToSelect;
        }

        @NotNull
        public final String getParkId() {
            return this.parkId;
        }

        @NotNull
        public final String getParkName() {
            return this.parkName;
        }

        @Nullable
        public final String getProductId() {
            return this.productId;
        }

        @NotNull
        public final OrionProductType getProductType() {
            return this.productType;
        }

        public int hashCode() {
            int iHashCode = ((this.activeGuestId.hashCode() * 31) + this.productType.hashCode()) * 31;
            String str = this.productId;
            int iHashCode2 = (((((((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.attractionName.hashCode()) * 31) + this.eligibleGuests.hashCode()) * 31) + this.ineligibleGuests.hashCode()) * 31;
            LocalTime localTime = this.initialTimeToSelect;
            int iHashCode3 = (((((iHashCode2 + (localTime == null ? 0 : localTime.hashCode())) * 31) + this.parkName.hashCode()) * 31) + this.parkId.hashCode()) * 31;
            OrionFacilityInfo orionFacilityInfo = this.facilityInfo;
            int iHashCode4 = (iHashCode3 + (orionFacilityInfo == null ? 0 : orionFacilityInfo.hashCode())) * 31;
            LocalTime localTime2 = this.availTime;
            int iHashCode5 = (iHashCode4 + (localTime2 == null ? 0 : localTime2.hashCode())) * 31;
            String str2 = this.completionDeepLink;
            return ((iHashCode5 + (str2 != null ? str2.hashCode() : 0)) * 31) + Boolean.hashCode(this.isOnboarded);
        }

        public final boolean isOnboarded() {
            return this.isOnboarded;
        }

        @NotNull
        public String toString() {
            return "PartySelectedAction(activeGuestId=" + this.activeGuestId + ", productType=" + this.productType + ", productId=" + this.productId + ", attractionName=" + this.attractionName + ", eligibleGuests=" + this.eligibleGuests + ", ineligibleGuests=" + this.ineligibleGuests + ", initialTimeToSelect=" + this.initialTimeToSelect + ", parkName=" + this.parkName + ", parkId=" + this.parkId + ", facilityInfo=" + this.facilityInfo + ", availTime=" + this.availTime + ", completionDeepLink=" + this.completionDeepLink + ", isOnboarded=" + this.isOnboarded + ")";
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(@NotNull Parcel dest, int flags) {
            Intrinsics.checkNotNullParameter(dest, "dest");
            dest.writeString(this.activeGuestId);
            dest.writeString(this.productType.name());
            dest.writeString(this.productId);
            dest.writeString(this.attractionName);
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
            dest.writeSerializable(this.initialTimeToSelect);
            dest.writeString(this.parkName);
            dest.writeString(this.parkId);
            OrionFacilityInfo orionFacilityInfo = this.facilityInfo;
            if (orionFacilityInfo == null) {
                dest.writeInt(0);
            } else {
                dest.writeInt(1);
                orionFacilityInfo.writeToParcel(dest, flags);
            }
            dest.writeSerializable(this.availTime);
            dest.writeString(this.completionDeepLink);
            dest.writeInt(this.isOnboarded ? 1 : 0);
        }

        public /* synthetic */ PartySelectedAction(String str, OrionProductType orionProductType, String str2, String str3, Set set, Set set2, LocalTime localTime, String str4, String str5, OrionFacilityInfo orionFacilityInfo, LocalTime localTime2, String str6, boolean z, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, orionProductType, str2, str3, set, set2, (i & 64) != 0 ? null : localTime, str4, str5, orionFacilityInfo, localTime2, str6, z);
        }
    }

    @Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b#\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0085\u0001\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t\u0012\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\r\u0012\u0006\u0010\u000e\u001a\u00020\u0003\u0012\u0006\u0010\u000f\u001a\u00020\u0003\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\r\u0012\b\u0010\u0013\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0014\u001a\u00020\u0015¢\u0006\u0004\b\u0016\u0010\u0017J\t\u0010*\u001a\u00020\u0003HÆ\u0003J\t\u0010+\u001a\u00020\u0005HÆ\u0003J\t\u0010,\u001a\u00020\u0003HÆ\u0003J\t\u0010-\u001a\u00020\u0003HÆ\u0003J\u000f\u0010.\u001a\b\u0012\u0004\u0012\u00020\n0\tHÆ\u0003J\u000f\u0010/\u001a\b\u0012\u0004\u0012\u00020\n0\tHÆ\u0003J\u000b\u00100\u001a\u0004\u0018\u00010\rHÆ\u0003J\t\u00101\u001a\u00020\u0003HÆ\u0003J\t\u00102\u001a\u00020\u0003HÆ\u0003J\u000b\u00103\u001a\u0004\u0018\u00010\u0011HÆ\u0003J\u000b\u00104\u001a\u0004\u0018\u00010\rHÆ\u0003J\u000b\u00105\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u00106\u001a\u00020\u0015HÆ\u0003J\u009f\u0001\u00107\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t2\u000e\b\u0002\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\r2\b\b\u0002\u0010\u000e\u001a\u00020\u00032\b\b\u0002\u0010\u000f\u001a\u00020\u00032\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00112\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0014\u001a\u00020\u0015HÆ\u0001J\u0006\u00108\u001a\u000209J\u0013\u0010:\u001a\u00020\u00152\b\u0010;\u001a\u0004\u0018\u00010<HÖ\u0003J\t\u0010=\u001a\u000209HÖ\u0001J\t\u0010>\u001a\u00020\u0003HÖ\u0001J\u0016\u0010?\u001a\u00020@2\u0006\u0010A\u001a\u00020B2\u0006\u0010C\u001a\u000209R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0019R\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u0019R\u0017\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001fR\u0017\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u001fR\u0013\u0010\f\u001a\u0004\u0018\u00010\r¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\"R\u0011\u0010\u000e\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b#\u0010\u0019R\u0011\u0010\u000f\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b$\u0010\u0019R\u0013\u0010\u0010\u001a\u0004\u0018\u00010\u0011¢\u0006\b\n\u0000\u001a\u0004\b%\u0010&R\u0013\u0010\u0012\u001a\u0004\u0018\u00010\r¢\u0006\b\n\u0000\u001a\u0004\b'\u0010\"R\u0013\u0010\u0013\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b(\u0010\u0019R\u0011\u0010\u0014\u001a\u00020\u0015¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010)¨\u0006D"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/navigation/purchase/individual/OrionIndividualNavigationScreenAction$TimerExpiredAction;", "Lcom/disney/wdpro/ma/orion/ui/navigation/purchase/individual/OrionIndividualNavigationScreenAction;", "activeGuestId", "", ServicesConstants.PRODUCT_TYPE, "Lcom/disney/wdpro/ma/orion/domain/repositories/model/common/OrionProductType;", "productId", "attractionName", "eligibleGuests", "", "Lcom/disney/wdpro/ma/orion/ui/common/models/OrionGuestModel;", "ineligibleGuests", "initialTimeToSelect", "Ljava/time/LocalTime;", "parkName", "parkId", "facilityInfo", "Lcom/disney/wdpro/ma/orion/ui/common/models/OrionFacilityInfo;", OrionDeepLinkConstants.AVAIL_TIME_KEY, OrionDeepLinkConstants.COMPLETION_DEEP_LINK_KEY, "isOnboarded", "", "<init>", "(Ljava/lang/String;Lcom/disney/wdpro/ma/orion/domain/repositories/model/common/OrionProductType;Ljava/lang/String;Ljava/lang/String;Ljava/util/Set;Ljava/util/Set;Ljava/time/LocalTime;Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/ma/orion/ui/common/models/OrionFacilityInfo;Ljava/time/LocalTime;Ljava/lang/String;Z)V", "getActiveGuestId", "()Ljava/lang/String;", "getProductType", "()Lcom/disney/wdpro/ma/orion/domain/repositories/model/common/OrionProductType;", "getProductId", "getAttractionName", "getEligibleGuests", "()Ljava/util/Set;", "getIneligibleGuests", "getInitialTimeToSelect", "()Ljava/time/LocalTime;", "getParkName", "getParkId", "getFacilityInfo", "()Lcom/disney/wdpro/ma/orion/ui/common/models/OrionFacilityInfo;", "getAvailTime", "getCompletionDeepLink", "()Z", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "copy", "describeContents", "", "equals", "other", "", "hashCode", "toString", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class TimerExpiredAction extends OrionIndividualNavigationScreenAction {
        public static final int $stable = 8;

        @NotNull
        public static final Parcelable.Creator<TimerExpiredAction> CREATOR = new Creator();

        @NotNull
        private final String activeGuestId;

        @NotNull
        private final String attractionName;

        @Nullable
        private final LocalTime availTime;

        @Nullable
        private final String completionDeepLink;

        @NotNull
        private final Set<OrionGuestModel> eligibleGuests;

        @Nullable
        private final OrionFacilityInfo facilityInfo;

        @NotNull
        private final Set<OrionGuestModel> ineligibleGuests;

        @Nullable
        private final LocalTime initialTimeToSelect;
        private final boolean isOnboarded;

        @NotNull
        private final String parkId;

        @NotNull
        private final String parkName;

        @NotNull
        private final String productId;

        @NotNull
        private final OrionProductType productType;

        @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
        public static final class Creator implements Parcelable.Creator<TimerExpiredAction> {
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final TimerExpiredAction createFromParcel(Parcel parcel) {
                Intrinsics.checkNotNullParameter(parcel, "parcel");
                String string = parcel.readString();
                OrionProductType orionProductTypeValueOf = OrionProductType.valueOf(parcel.readString());
                String string2 = parcel.readString();
                String string3 = parcel.readString();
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
                return new TimerExpiredAction(string, orionProductTypeValueOf, string2, string3, linkedHashSet, linkedHashSet2, (LocalTime) parcel.readSerializable(), parcel.readString(), parcel.readString(), parcel.readInt() == 0 ? null : OrionFacilityInfo.CREATOR.createFromParcel(parcel), (LocalTime) parcel.readSerializable(), parcel.readString(), parcel.readInt() != 0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final TimerExpiredAction[] newArray(int i) {
                return new TimerExpiredAction[i];
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public TimerExpiredAction(@NotNull String str, @NotNull OrionProductType orionProductType, @NotNull String str2, @NotNull String str3, @NotNull Set<OrionGuestModel> set, @NotNull Set<OrionGuestModel> set2, @Nullable LocalTime localTime, @NotNull String str4, @NotNull String str5, @Nullable OrionFacilityInfo orionFacilityInfo, @Nullable LocalTime localTime2, @Nullable String str6, boolean z) {
            super(null);
            Intrinsics.checkNotNullParameter(str, "activeGuestId");
            Intrinsics.checkNotNullParameter(orionProductType, ServicesConstants.PRODUCT_TYPE);
            Intrinsics.checkNotNullParameter(str2, "productId");
            Intrinsics.checkNotNullParameter(str3, "attractionName");
            Intrinsics.checkNotNullParameter(set, "eligibleGuests");
            Intrinsics.checkNotNullParameter(set2, "ineligibleGuests");
            Intrinsics.checkNotNullParameter(str4, "parkName");
            Intrinsics.checkNotNullParameter(str5, "parkId");
            this.activeGuestId = str;
            this.productType = orionProductType;
            this.productId = str2;
            this.attractionName = str3;
            this.eligibleGuests = set;
            this.ineligibleGuests = set2;
            this.initialTimeToSelect = localTime;
            this.parkName = str4;
            this.parkId = str5;
            this.facilityInfo = orionFacilityInfo;
            this.availTime = localTime2;
            this.completionDeepLink = str6;
            this.isOnboarded = z;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ TimerExpiredAction copy$default(TimerExpiredAction timerExpiredAction, String str, OrionProductType orionProductType, String str2, String str3, Set set, Set set2, LocalTime localTime, String str4, String str5, OrionFacilityInfo orionFacilityInfo, LocalTime localTime2, String str6, boolean z, int i, Object obj) {
            if ((i & 1) != 0) {
                str = timerExpiredAction.activeGuestId;
            }
            return timerExpiredAction.copy(str, (i & 2) != 0 ? timerExpiredAction.productType : orionProductType, (i & 4) != 0 ? timerExpiredAction.productId : str2, (i & 8) != 0 ? timerExpiredAction.attractionName : str3, (i & 16) != 0 ? timerExpiredAction.eligibleGuests : set, (i & 32) != 0 ? timerExpiredAction.ineligibleGuests : set2, (i & 64) != 0 ? timerExpiredAction.initialTimeToSelect : localTime, (i & 128) != 0 ? timerExpiredAction.parkName : str4, (i & 256) != 0 ? timerExpiredAction.parkId : str5, (i & 512) != 0 ? timerExpiredAction.facilityInfo : orionFacilityInfo, (i & 1024) != 0 ? timerExpiredAction.availTime : localTime2, (i & 2048) != 0 ? timerExpiredAction.completionDeepLink : str6, (i & 4096) != 0 ? timerExpiredAction.isOnboarded : z);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getActiveGuestId() {
            return this.activeGuestId;
        }

        @Nullable
        /* JADX INFO: renamed from: component10, reason: from getter */
        public final OrionFacilityInfo getFacilityInfo() {
            return this.facilityInfo;
        }

        @Nullable
        /* JADX INFO: renamed from: component11, reason: from getter */
        public final LocalTime getAvailTime() {
            return this.availTime;
        }

        @Nullable
        /* JADX INFO: renamed from: component12, reason: from getter */
        public final String getCompletionDeepLink() {
            return this.completionDeepLink;
        }

        /* JADX INFO: renamed from: component13, reason: from getter */
        public final boolean getIsOnboarded() {
            return this.isOnboarded;
        }

        @NotNull
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final OrionProductType getProductType() {
            return this.productType;
        }

        @NotNull
        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getProductId() {
            return this.productId;
        }

        @NotNull
        /* JADX INFO: renamed from: component4, reason: from getter */
        public final String getAttractionName() {
            return this.attractionName;
        }

        @NotNull
        public final Set<OrionGuestModel> component5() {
            return this.eligibleGuests;
        }

        @NotNull
        public final Set<OrionGuestModel> component6() {
            return this.ineligibleGuests;
        }

        @Nullable
        /* JADX INFO: renamed from: component7, reason: from getter */
        public final LocalTime getInitialTimeToSelect() {
            return this.initialTimeToSelect;
        }

        @NotNull
        /* JADX INFO: renamed from: component8, reason: from getter */
        public final String getParkName() {
            return this.parkName;
        }

        @NotNull
        /* JADX INFO: renamed from: component9, reason: from getter */
        public final String getParkId() {
            return this.parkId;
        }

        @NotNull
        public final TimerExpiredAction copy(@NotNull String activeGuestId, @NotNull OrionProductType productType, @NotNull String productId, @NotNull String attractionName, @NotNull Set<OrionGuestModel> eligibleGuests, @NotNull Set<OrionGuestModel> ineligibleGuests, @Nullable LocalTime initialTimeToSelect, @NotNull String parkName, @NotNull String parkId, @Nullable OrionFacilityInfo facilityInfo, @Nullable LocalTime availTime, @Nullable String completionDeepLink, boolean isOnboarded) {
            Intrinsics.checkNotNullParameter(activeGuestId, "activeGuestId");
            Intrinsics.checkNotNullParameter(productType, ServicesConstants.PRODUCT_TYPE);
            Intrinsics.checkNotNullParameter(productId, "productId");
            Intrinsics.checkNotNullParameter(attractionName, "attractionName");
            Intrinsics.checkNotNullParameter(eligibleGuests, "eligibleGuests");
            Intrinsics.checkNotNullParameter(ineligibleGuests, "ineligibleGuests");
            Intrinsics.checkNotNullParameter(parkName, "parkName");
            Intrinsics.checkNotNullParameter(parkId, "parkId");
            return new TimerExpiredAction(activeGuestId, productType, productId, attractionName, eligibleGuests, ineligibleGuests, initialTimeToSelect, parkName, parkId, facilityInfo, availTime, completionDeepLink, isOnboarded);
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof TimerExpiredAction)) {
                return false;
            }
            TimerExpiredAction timerExpiredAction = (TimerExpiredAction) other;
            return Intrinsics.areEqual(this.activeGuestId, timerExpiredAction.activeGuestId) && this.productType == timerExpiredAction.productType && Intrinsics.areEqual(this.productId, timerExpiredAction.productId) && Intrinsics.areEqual(this.attractionName, timerExpiredAction.attractionName) && Intrinsics.areEqual(this.eligibleGuests, timerExpiredAction.eligibleGuests) && Intrinsics.areEqual(this.ineligibleGuests, timerExpiredAction.ineligibleGuests) && Intrinsics.areEqual(this.initialTimeToSelect, timerExpiredAction.initialTimeToSelect) && Intrinsics.areEqual(this.parkName, timerExpiredAction.parkName) && Intrinsics.areEqual(this.parkId, timerExpiredAction.parkId) && Intrinsics.areEqual(this.facilityInfo, timerExpiredAction.facilityInfo) && Intrinsics.areEqual(this.availTime, timerExpiredAction.availTime) && Intrinsics.areEqual(this.completionDeepLink, timerExpiredAction.completionDeepLink) && this.isOnboarded == timerExpiredAction.isOnboarded;
        }

        @NotNull
        public final String getActiveGuestId() {
            return this.activeGuestId;
        }

        @NotNull
        public final String getAttractionName() {
            return this.attractionName;
        }

        @Nullable
        public final LocalTime getAvailTime() {
            return this.availTime;
        }

        @Nullable
        public final String getCompletionDeepLink() {
            return this.completionDeepLink;
        }

        @NotNull
        public final Set<OrionGuestModel> getEligibleGuests() {
            return this.eligibleGuests;
        }

        @Nullable
        public final OrionFacilityInfo getFacilityInfo() {
            return this.facilityInfo;
        }

        @NotNull
        public final Set<OrionGuestModel> getIneligibleGuests() {
            return this.ineligibleGuests;
        }

        @Nullable
        public final LocalTime getInitialTimeToSelect() {
            return this.initialTimeToSelect;
        }

        @NotNull
        public final String getParkId() {
            return this.parkId;
        }

        @NotNull
        public final String getParkName() {
            return this.parkName;
        }

        @NotNull
        public final String getProductId() {
            return this.productId;
        }

        @NotNull
        public final OrionProductType getProductType() {
            return this.productType;
        }

        public int hashCode() {
            int iHashCode = ((((((((((this.activeGuestId.hashCode() * 31) + this.productType.hashCode()) * 31) + this.productId.hashCode()) * 31) + this.attractionName.hashCode()) * 31) + this.eligibleGuests.hashCode()) * 31) + this.ineligibleGuests.hashCode()) * 31;
            LocalTime localTime = this.initialTimeToSelect;
            int iHashCode2 = (((((iHashCode + (localTime == null ? 0 : localTime.hashCode())) * 31) + this.parkName.hashCode()) * 31) + this.parkId.hashCode()) * 31;
            OrionFacilityInfo orionFacilityInfo = this.facilityInfo;
            int iHashCode3 = (iHashCode2 + (orionFacilityInfo == null ? 0 : orionFacilityInfo.hashCode())) * 31;
            LocalTime localTime2 = this.availTime;
            int iHashCode4 = (iHashCode3 + (localTime2 == null ? 0 : localTime2.hashCode())) * 31;
            String str = this.completionDeepLink;
            return ((iHashCode4 + (str != null ? str.hashCode() : 0)) * 31) + Boolean.hashCode(this.isOnboarded);
        }

        public final boolean isOnboarded() {
            return this.isOnboarded;
        }

        @NotNull
        public String toString() {
            return "TimerExpiredAction(activeGuestId=" + this.activeGuestId + ", productType=" + this.productType + ", productId=" + this.productId + ", attractionName=" + this.attractionName + ", eligibleGuests=" + this.eligibleGuests + ", ineligibleGuests=" + this.ineligibleGuests + ", initialTimeToSelect=" + this.initialTimeToSelect + ", parkName=" + this.parkName + ", parkId=" + this.parkId + ", facilityInfo=" + this.facilityInfo + ", availTime=" + this.availTime + ", completionDeepLink=" + this.completionDeepLink + ", isOnboarded=" + this.isOnboarded + ")";
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(@NotNull Parcel dest, int flags) {
            Intrinsics.checkNotNullParameter(dest, "dest");
            dest.writeString(this.activeGuestId);
            dest.writeString(this.productType.name());
            dest.writeString(this.productId);
            dest.writeString(this.attractionName);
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
            dest.writeSerializable(this.initialTimeToSelect);
            dest.writeString(this.parkName);
            dest.writeString(this.parkId);
            OrionFacilityInfo orionFacilityInfo = this.facilityInfo;
            if (orionFacilityInfo == null) {
                dest.writeInt(0);
            } else {
                dest.writeInt(1);
                orionFacilityInfo.writeToParcel(dest, flags);
            }
            dest.writeSerializable(this.availTime);
            dest.writeString(this.completionDeepLink);
            dest.writeInt(this.isOnboarded ? 1 : 0);
        }

        public /* synthetic */ TimerExpiredAction(String str, OrionProductType orionProductType, String str2, String str3, Set set, Set set2, LocalTime localTime, String str4, String str5, OrionFacilityInfo orionFacilityInfo, LocalTime localTime2, String str6, boolean z, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, orionProductType, str2, str3, set, set2, (i & 64) != 0 ? null : localTime, str4, str5, orionFacilityInfo, localTime2, str6, z);
        }
    }
}
