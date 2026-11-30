package com.disney.wdpro.ma.orion.ui.navigation.flex.booking;

import android.os.Parcel;
import android.os.Parcelable;
import com.disney.wdpro.ma.orion.domain.repositories.model.common.OrionProductType;
import com.disney.wdpro.ma.orion.ui.common.deeplinks.OrionDeepLinkConstants;
import com.disney.wdpro.ma.orion.ui.common.models.OrionFacilityInfo;
import com.disney.wdpro.ma.orion.ui.common.models.OrionGuestModel;
import com.disney.wdpro.ma.support.navigation.ScreenAction;
import com.disney.wdpro.opp.dine.data.services.util.ServicesConstants;
import java.time.LocalDate;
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
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u00012\u00020\u0002:\u0006\u0005\u0006\u0007\b\t\nB\t\b\u0004¢\u0006\u0004\b\u0003\u0010\u0004\u0082\u0001\u0006\u000b\f\r\u000e\u000f\u0010¨\u0006\u0011"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/navigation/flex/booking/OrionFlexBookingNavigationScreenAction;", "Lcom/disney/wdpro/ma/support/navigation/ScreenAction;", "Landroid/os/Parcelable;", "<init>", "()V", "RoutingAction", "PartySelectedAction", "ConflictsEncounteredAction", "OfferBookedAction", "NotOnboardedAction", "GuestReadyToReview", "Lcom/disney/wdpro/ma/orion/ui/navigation/flex/booking/OrionFlexBookingNavigationScreenAction$ConflictsEncounteredAction;", "Lcom/disney/wdpro/ma/orion/ui/navigation/flex/booking/OrionFlexBookingNavigationScreenAction$GuestReadyToReview;", "Lcom/disney/wdpro/ma/orion/ui/navigation/flex/booking/OrionFlexBookingNavigationScreenAction$NotOnboardedAction;", "Lcom/disney/wdpro/ma/orion/ui/navigation/flex/booking/OrionFlexBookingNavigationScreenAction$OfferBookedAction;", "Lcom/disney/wdpro/ma/orion/ui/navigation/flex/booking/OrionFlexBookingNavigationScreenAction$PartySelectedAction;", "Lcom/disney/wdpro/ma/orion/ui/navigation/flex/booking/OrionFlexBookingNavigationScreenAction$RoutingAction;", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public abstract class OrionFlexBookingNavigationScreenAction implements ScreenAction, Parcelable {
    public static final int $stable = 0;

    @Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u001b\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001BY\u0012\u0006\u0010\u0002\u001a\u00020\u0001\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\u0004\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\f\u001a\u00020\u0004\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u000e\u001a\u00020\u000f¢\u0006\u0004\b\u0010\u0010\u0011J\t\u0010 \u001a\u00020\u0001HÆ\u0003J\t\u0010!\u001a\u00020\u0004HÆ\u0003J\t\u0010\"\u001a\u00020\u0006HÆ\u0003J\t\u0010#\u001a\u00020\u0004HÆ\u0003J\u000f\u0010$\u001a\b\u0012\u0004\u0012\u00020\n0\tHÆ\u0003J\u000b\u0010%\u001a\u0004\u0018\u00010\u0004HÆ\u0003J\t\u0010&\u001a\u00020\u0004HÆ\u0003J\u000b\u0010'\u001a\u0004\u0018\u00010\u0004HÆ\u0003J\t\u0010(\u001a\u00020\u000fHÆ\u0003Jm\u0010)\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00012\b\b\u0002\u0010\u0003\u001a\u00020\u00042\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u00042\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00042\b\b\u0002\u0010\f\u001a\u00020\u00042\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00042\b\b\u0002\u0010\u000e\u001a\u00020\u000fHÆ\u0001J\u0006\u0010*\u001a\u00020+J\u0013\u0010,\u001a\u00020-2\b\u0010.\u001a\u0004\u0018\u00010/HÖ\u0003J\t\u00100\u001a\u00020+HÖ\u0001J\t\u00101\u001a\u00020\u0004HÖ\u0001J\u0016\u00102\u001a\u0002032\u0006\u00104\u001a\u0002052\u0006\u00106\u001a\u00020+R\u0011\u0010\u0002\u001a\u00020\u0001¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0011\u0010\u0007\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0015R\u0017\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0013\u0010\u000b\u001a\u0004\u0018\u00010\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0015R\u0011\u0010\f\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0015R\u0013\u0010\r\u001a\u0004\u0018\u00010\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u0015R\u0011\u0010\u000e\u001a\u00020\u000f¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001f¨\u00067"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/navigation/flex/booking/OrionFlexBookingNavigationScreenAction$ConflictsEncounteredAction;", "Lcom/disney/wdpro/ma/orion/ui/navigation/flex/booking/OrionFlexBookingNavigationScreenAction;", "nextAction", "pageDetailName", "", "orionFacilityInfo", "Lcom/disney/wdpro/ma/orion/ui/common/models/OrionFacilityInfo;", "productId", "originalPartyMembers", "", "Lcom/disney/wdpro/ma/orion/ui/common/models/OrionGuestModel;", "parkName", "bookingWindow", OrionDeepLinkConstants.COMPLETION_DEEP_LINK_KEY, ServicesConstants.PRODUCT_TYPE, "Lcom/disney/wdpro/ma/orion/domain/repositories/model/common/OrionProductType;", "<init>", "(Lcom/disney/wdpro/ma/orion/ui/navigation/flex/booking/OrionFlexBookingNavigationScreenAction;Ljava/lang/String;Lcom/disney/wdpro/ma/orion/ui/common/models/OrionFacilityInfo;Ljava/lang/String;Ljava/util/Set;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/ma/orion/domain/repositories/model/common/OrionProductType;)V", "getNextAction", "()Lcom/disney/wdpro/ma/orion/ui/navigation/flex/booking/OrionFlexBookingNavigationScreenAction;", "getPageDetailName", "()Ljava/lang/String;", "getOrionFacilityInfo", "()Lcom/disney/wdpro/ma/orion/ui/common/models/OrionFacilityInfo;", "getProductId", "getOriginalPartyMembers", "()Ljava/util/Set;", "getParkName", "getBookingWindow", "getCompletionDeepLink", "getProductType", "()Lcom/disney/wdpro/ma/orion/domain/repositories/model/common/OrionProductType;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "describeContents", "", "equals", "", "other", "", "hashCode", "toString", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class ConflictsEncounteredAction extends OrionFlexBookingNavigationScreenAction {
        public static final int $stable = 8;

        @NotNull
        public static final Parcelable.Creator<ConflictsEncounteredAction> CREATOR = new Creator();

        @NotNull
        private final String bookingWindow;

        @Nullable
        private final String completionDeepLink;

        @NotNull
        private final OrionFlexBookingNavigationScreenAction nextAction;

        @NotNull
        private final Set<OrionGuestModel> originalPartyMembers;

        @NotNull
        private final OrionFacilityInfo orionFacilityInfo;

        @NotNull
        private final String pageDetailName;

        @Nullable
        private final String parkName;

        @NotNull
        private final String productId;

        @NotNull
        private final OrionProductType productType;

        @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
        public static final class Creator implements Parcelable.Creator<ConflictsEncounteredAction> {
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final ConflictsEncounteredAction createFromParcel(Parcel parcel) {
                Intrinsics.checkNotNullParameter(parcel, "parcel");
                OrionFlexBookingNavigationScreenAction orionFlexBookingNavigationScreenAction = (OrionFlexBookingNavigationScreenAction) parcel.readParcelable(ConflictsEncounteredAction.class.getClassLoader());
                String string = parcel.readString();
                OrionFacilityInfo orionFacilityInfoCreateFromParcel = OrionFacilityInfo.CREATOR.createFromParcel(parcel);
                String string2 = parcel.readString();
                int i = parcel.readInt();
                LinkedHashSet linkedHashSet = new LinkedHashSet(i);
                for (int i2 = 0; i2 != i; i2++) {
                    linkedHashSet.add(OrionGuestModel.CREATOR.createFromParcel(parcel));
                }
                return new ConflictsEncounteredAction(orionFlexBookingNavigationScreenAction, string, orionFacilityInfoCreateFromParcel, string2, linkedHashSet, parcel.readString(), parcel.readString(), parcel.readString(), OrionProductType.valueOf(parcel.readString()));
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final ConflictsEncounteredAction[] newArray(int i) {
                return new ConflictsEncounteredAction[i];
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ConflictsEncounteredAction(@NotNull OrionFlexBookingNavigationScreenAction orionFlexBookingNavigationScreenAction, @NotNull String str, @NotNull OrionFacilityInfo orionFacilityInfo, @NotNull String str2, @NotNull Set<OrionGuestModel> set, @Nullable String str3, @NotNull String str4, @Nullable String str5, @NotNull OrionProductType orionProductType) {
            super(null);
            Intrinsics.checkNotNullParameter(orionFlexBookingNavigationScreenAction, "nextAction");
            Intrinsics.checkNotNullParameter(str, "pageDetailName");
            Intrinsics.checkNotNullParameter(orionFacilityInfo, "orionFacilityInfo");
            Intrinsics.checkNotNullParameter(str2, "productId");
            Intrinsics.checkNotNullParameter(set, "originalPartyMembers");
            Intrinsics.checkNotNullParameter(str4, "bookingWindow");
            Intrinsics.checkNotNullParameter(orionProductType, ServicesConstants.PRODUCT_TYPE);
            this.nextAction = orionFlexBookingNavigationScreenAction;
            this.pageDetailName = str;
            this.orionFacilityInfo = orionFacilityInfo;
            this.productId = str2;
            this.originalPartyMembers = set;
            this.parkName = str3;
            this.bookingWindow = str4;
            this.completionDeepLink = str5;
            this.productType = orionProductType;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ ConflictsEncounteredAction copy$default(ConflictsEncounteredAction conflictsEncounteredAction, OrionFlexBookingNavigationScreenAction orionFlexBookingNavigationScreenAction, String str, OrionFacilityInfo orionFacilityInfo, String str2, Set set, String str3, String str4, String str5, OrionProductType orionProductType, int i, Object obj) {
            if ((i & 1) != 0) {
                orionFlexBookingNavigationScreenAction = conflictsEncounteredAction.nextAction;
            }
            if ((i & 2) != 0) {
                str = conflictsEncounteredAction.pageDetailName;
            }
            if ((i & 4) != 0) {
                orionFacilityInfo = conflictsEncounteredAction.orionFacilityInfo;
            }
            if ((i & 8) != 0) {
                str2 = conflictsEncounteredAction.productId;
            }
            if ((i & 16) != 0) {
                set = conflictsEncounteredAction.originalPartyMembers;
            }
            if ((i & 32) != 0) {
                str3 = conflictsEncounteredAction.parkName;
            }
            if ((i & 64) != 0) {
                str4 = conflictsEncounteredAction.bookingWindow;
            }
            if ((i & 128) != 0) {
                str5 = conflictsEncounteredAction.completionDeepLink;
            }
            if ((i & 256) != 0) {
                orionProductType = conflictsEncounteredAction.productType;
            }
            String str6 = str5;
            OrionProductType orionProductType2 = orionProductType;
            String str7 = str3;
            String str8 = str4;
            Set set2 = set;
            OrionFacilityInfo orionFacilityInfo2 = orionFacilityInfo;
            return conflictsEncounteredAction.copy(orionFlexBookingNavigationScreenAction, str, orionFacilityInfo2, str2, set2, str7, str8, str6, orionProductType2);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final OrionFlexBookingNavigationScreenAction getNextAction() {
            return this.nextAction;
        }

        @NotNull
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getPageDetailName() {
            return this.pageDetailName;
        }

        @NotNull
        /* JADX INFO: renamed from: component3, reason: from getter */
        public final OrionFacilityInfo getOrionFacilityInfo() {
            return this.orionFacilityInfo;
        }

        @NotNull
        /* JADX INFO: renamed from: component4, reason: from getter */
        public final String getProductId() {
            return this.productId;
        }

        @NotNull
        public final Set<OrionGuestModel> component5() {
            return this.originalPartyMembers;
        }

        @Nullable
        /* JADX INFO: renamed from: component6, reason: from getter */
        public final String getParkName() {
            return this.parkName;
        }

        @NotNull
        /* JADX INFO: renamed from: component7, reason: from getter */
        public final String getBookingWindow() {
            return this.bookingWindow;
        }

        @Nullable
        /* JADX INFO: renamed from: component8, reason: from getter */
        public final String getCompletionDeepLink() {
            return this.completionDeepLink;
        }

        @NotNull
        /* JADX INFO: renamed from: component9, reason: from getter */
        public final OrionProductType getProductType() {
            return this.productType;
        }

        @NotNull
        public final ConflictsEncounteredAction copy(@NotNull OrionFlexBookingNavigationScreenAction nextAction, @NotNull String pageDetailName, @NotNull OrionFacilityInfo orionFacilityInfo, @NotNull String productId, @NotNull Set<OrionGuestModel> originalPartyMembers, @Nullable String parkName, @NotNull String bookingWindow, @Nullable String completionDeepLink, @NotNull OrionProductType productType) {
            Intrinsics.checkNotNullParameter(nextAction, "nextAction");
            Intrinsics.checkNotNullParameter(pageDetailName, "pageDetailName");
            Intrinsics.checkNotNullParameter(orionFacilityInfo, "orionFacilityInfo");
            Intrinsics.checkNotNullParameter(productId, "productId");
            Intrinsics.checkNotNullParameter(originalPartyMembers, "originalPartyMembers");
            Intrinsics.checkNotNullParameter(bookingWindow, "bookingWindow");
            Intrinsics.checkNotNullParameter(productType, ServicesConstants.PRODUCT_TYPE);
            return new ConflictsEncounteredAction(nextAction, pageDetailName, orionFacilityInfo, productId, originalPartyMembers, parkName, bookingWindow, completionDeepLink, productType);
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
            return Intrinsics.areEqual(this.nextAction, conflictsEncounteredAction.nextAction) && Intrinsics.areEqual(this.pageDetailName, conflictsEncounteredAction.pageDetailName) && Intrinsics.areEqual(this.orionFacilityInfo, conflictsEncounteredAction.orionFacilityInfo) && Intrinsics.areEqual(this.productId, conflictsEncounteredAction.productId) && Intrinsics.areEqual(this.originalPartyMembers, conflictsEncounteredAction.originalPartyMembers) && Intrinsics.areEqual(this.parkName, conflictsEncounteredAction.parkName) && Intrinsics.areEqual(this.bookingWindow, conflictsEncounteredAction.bookingWindow) && Intrinsics.areEqual(this.completionDeepLink, conflictsEncounteredAction.completionDeepLink) && this.productType == conflictsEncounteredAction.productType;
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
        public final OrionFlexBookingNavigationScreenAction getNextAction() {
            return this.nextAction;
        }

        @NotNull
        public final Set<OrionGuestModel> getOriginalPartyMembers() {
            return this.originalPartyMembers;
        }

        @NotNull
        public final OrionFacilityInfo getOrionFacilityInfo() {
            return this.orionFacilityInfo;
        }

        @NotNull
        public final String getPageDetailName() {
            return this.pageDetailName;
        }

        @Nullable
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
            int iHashCode = ((((((((this.nextAction.hashCode() * 31) + this.pageDetailName.hashCode()) * 31) + this.orionFacilityInfo.hashCode()) * 31) + this.productId.hashCode()) * 31) + this.originalPartyMembers.hashCode()) * 31;
            String str = this.parkName;
            int iHashCode2 = (((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.bookingWindow.hashCode()) * 31;
            String str2 = this.completionDeepLink;
            return ((iHashCode2 + (str2 != null ? str2.hashCode() : 0)) * 31) + this.productType.hashCode();
        }

        @NotNull
        public String toString() {
            return "ConflictsEncounteredAction(nextAction=" + this.nextAction + ", pageDetailName=" + this.pageDetailName + ", orionFacilityInfo=" + this.orionFacilityInfo + ", productId=" + this.productId + ", originalPartyMembers=" + this.originalPartyMembers + ", parkName=" + this.parkName + ", bookingWindow=" + this.bookingWindow + ", completionDeepLink=" + this.completionDeepLink + ", productType=" + this.productType + ")";
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(@NotNull Parcel dest, int flags) {
            Intrinsics.checkNotNullParameter(dest, "dest");
            dest.writeParcelable(this.nextAction, flags);
            dest.writeString(this.pageDetailName);
            this.orionFacilityInfo.writeToParcel(dest, flags);
            dest.writeString(this.productId);
            Set<OrionGuestModel> set = this.originalPartyMembers;
            dest.writeInt(set.size());
            Iterator<OrionGuestModel> it = set.iterator();
            while (it.hasNext()) {
                it.next().writeToParcel(dest, flags);
            }
            dest.writeString(this.parkName);
            dest.writeString(this.bookingWindow);
            dest.writeString(this.completionDeepLink);
            dest.writeString(this.productType.name());
        }
    }

    @Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b!\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0087\u0001\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005\u0012\u000e\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005\u0012\b\u0010\b\u001a\u0004\u0018\u00010\t\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u000b\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u000f\u001a\u00020\u0010\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0013\u001a\u00020\u0014¢\u0006\u0004\b\u0015\u0010\u0016J\u000b\u0010(\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0011\u0010)\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005HÆ\u0003J\u0011\u0010*\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005HÆ\u0003J\u000b\u0010+\u001a\u0004\u0018\u00010\tHÆ\u0003J\u000b\u0010,\u001a\u0004\u0018\u00010\u000bHÆ\u0003J\u000b\u0010-\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010.\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010/\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u00100\u001a\u00020\u0010HÆ\u0003J\u000b\u00101\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00102\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u00103\u001a\u00020\u0014HÆ\u0003J¡\u0001\u00104\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00052\u0010\b\u0002\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00052\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u000f\u001a\u00020\u00102\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0013\u001a\u00020\u0014HÆ\u0001J\u0006\u00105\u001a\u000206J\u0013\u00107\u001a\u00020\u00142\b\u00108\u001a\u0004\u0018\u000109HÖ\u0003J\t\u0010:\u001a\u000206HÖ\u0001J\t\u0010;\u001a\u00020\u0003HÖ\u0001J\u0016\u0010<\u001a\u00020=2\u0006\u0010>\u001a\u00020?2\u0006\u0010@\u001a\u000206R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0019\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0019\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001aR\u0013\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001dR\u0013\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001fR\u0013\u0010\f\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u0018R\u0013\u0010\r\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\u0018R\u0013\u0010\u000e\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010\u0018R\u0011\u0010\u000f\u001a\u00020\u0010¢\u0006\b\n\u0000\u001a\u0004\b#\u0010$R\u0013\u0010\u0011\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b%\u0010\u0018R\u0013\u0010\u0012\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b&\u0010\u0018R\u0011\u0010\u0013\u001a\u00020\u0014¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010'¨\u0006A"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/navigation/flex/booking/OrionFlexBookingNavigationScreenAction$GuestReadyToReview;", "Lcom/disney/wdpro/ma/orion/ui/navigation/flex/booking/OrionFlexBookingNavigationScreenAction;", "activeGuestId", "", "eligibleParty", "", "Lcom/disney/wdpro/ma/orion/ui/common/models/OrionGuestModel;", "ineligibleParty", "facilityInfo", "Lcom/disney/wdpro/ma/orion/ui/common/models/OrionFacilityInfo;", OrionDeepLinkConstants.AVAIL_TIME_KEY, "Ljava/time/LocalTime;", "parkId", "parkName", "attractionName", ServicesConstants.PRODUCT_TYPE, "Lcom/disney/wdpro/ma/orion/domain/repositories/model/common/OrionProductType;", "completionDeeplink", "geniePlusCompletionDeepLink", "isOnboarded", "", "<init>", "(Ljava/lang/String;Ljava/util/Set;Ljava/util/Set;Lcom/disney/wdpro/ma/orion/ui/common/models/OrionFacilityInfo;Ljava/time/LocalTime;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/ma/orion/domain/repositories/model/common/OrionProductType;Ljava/lang/String;Ljava/lang/String;Z)V", "getActiveGuestId", "()Ljava/lang/String;", "getEligibleParty", "()Ljava/util/Set;", "getIneligibleParty", "getFacilityInfo", "()Lcom/disney/wdpro/ma/orion/ui/common/models/OrionFacilityInfo;", "getAvailTime", "()Ljava/time/LocalTime;", "getParkId", "getParkName", "getAttractionName", "getProductType", "()Lcom/disney/wdpro/ma/orion/domain/repositories/model/common/OrionProductType;", "getCompletionDeeplink", "getGeniePlusCompletionDeepLink", "()Z", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "copy", "describeContents", "", "equals", "other", "", "hashCode", "toString", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class GuestReadyToReview extends OrionFlexBookingNavigationScreenAction {
        public static final int $stable = 8;

        @NotNull
        public static final Parcelable.Creator<GuestReadyToReview> CREATOR = new Creator();

        @Nullable
        private final String activeGuestId;

        @Nullable
        private final String attractionName;

        @Nullable
        private final LocalTime availTime;

        @Nullable
        private final String completionDeeplink;

        @Nullable
        private final Set<OrionGuestModel> eligibleParty;

        @Nullable
        private final OrionFacilityInfo facilityInfo;

        @Nullable
        private final String geniePlusCompletionDeepLink;

        @Nullable
        private final Set<OrionGuestModel> ineligibleParty;
        private final boolean isOnboarded;

        @Nullable
        private final String parkId;

        @Nullable
        private final String parkName;

        @NotNull
        private final OrionProductType productType;

        @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
        public static final class Creator implements Parcelable.Creator<GuestReadyToReview> {
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final GuestReadyToReview createFromParcel(Parcel parcel) {
                LinkedHashSet linkedHashSet;
                LinkedHashSet linkedHashSet2;
                Intrinsics.checkNotNullParameter(parcel, "parcel");
                String string = parcel.readString();
                if (parcel.readInt() == 0) {
                    linkedHashSet = null;
                } else {
                    int i = parcel.readInt();
                    linkedHashSet = new LinkedHashSet(i);
                    for (int i2 = 0; i2 != i; i2++) {
                        linkedHashSet.add(OrionGuestModel.CREATOR.createFromParcel(parcel));
                    }
                }
                if (parcel.readInt() == 0) {
                    linkedHashSet2 = null;
                } else {
                    int i3 = parcel.readInt();
                    linkedHashSet2 = new LinkedHashSet(i3);
                    for (int i4 = 0; i4 != i3; i4++) {
                        linkedHashSet2.add(OrionGuestModel.CREATOR.createFromParcel(parcel));
                    }
                }
                return new GuestReadyToReview(string, linkedHashSet, linkedHashSet2, parcel.readInt() != 0 ? OrionFacilityInfo.CREATOR.createFromParcel(parcel) : null, (LocalTime) parcel.readSerializable(), parcel.readString(), parcel.readString(), parcel.readString(), OrionProductType.valueOf(parcel.readString()), parcel.readString(), parcel.readString(), parcel.readInt() != 0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final GuestReadyToReview[] newArray(int i) {
                return new GuestReadyToReview[i];
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public GuestReadyToReview(@Nullable String str, @Nullable Set<OrionGuestModel> set, @Nullable Set<OrionGuestModel> set2, @Nullable OrionFacilityInfo orionFacilityInfo, @Nullable LocalTime localTime, @Nullable String str2, @Nullable String str3, @Nullable String str4, @NotNull OrionProductType orionProductType, @Nullable String str5, @Nullable String str6, boolean z) {
            super(null);
            Intrinsics.checkNotNullParameter(orionProductType, ServicesConstants.PRODUCT_TYPE);
            this.activeGuestId = str;
            this.eligibleParty = set;
            this.ineligibleParty = set2;
            this.facilityInfo = orionFacilityInfo;
            this.availTime = localTime;
            this.parkId = str2;
            this.parkName = str3;
            this.attractionName = str4;
            this.productType = orionProductType;
            this.completionDeeplink = str5;
            this.geniePlusCompletionDeepLink = str6;
            this.isOnboarded = z;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ GuestReadyToReview copy$default(GuestReadyToReview guestReadyToReview, String str, Set set, Set set2, OrionFacilityInfo orionFacilityInfo, LocalTime localTime, String str2, String str3, String str4, OrionProductType orionProductType, String str5, String str6, boolean z, int i, Object obj) {
            if ((i & 1) != 0) {
                str = guestReadyToReview.activeGuestId;
            }
            if ((i & 2) != 0) {
                set = guestReadyToReview.eligibleParty;
            }
            if ((i & 4) != 0) {
                set2 = guestReadyToReview.ineligibleParty;
            }
            if ((i & 8) != 0) {
                orionFacilityInfo = guestReadyToReview.facilityInfo;
            }
            if ((i & 16) != 0) {
                localTime = guestReadyToReview.availTime;
            }
            if ((i & 32) != 0) {
                str2 = guestReadyToReview.parkId;
            }
            if ((i & 64) != 0) {
                str3 = guestReadyToReview.parkName;
            }
            if ((i & 128) != 0) {
                str4 = guestReadyToReview.attractionName;
            }
            if ((i & 256) != 0) {
                orionProductType = guestReadyToReview.productType;
            }
            if ((i & 512) != 0) {
                str5 = guestReadyToReview.completionDeeplink;
            }
            if ((i & 1024) != 0) {
                str6 = guestReadyToReview.geniePlusCompletionDeepLink;
            }
            if ((i & 2048) != 0) {
                z = guestReadyToReview.isOnboarded;
            }
            String str7 = str6;
            boolean z2 = z;
            OrionProductType orionProductType2 = orionProductType;
            String str8 = str5;
            String str9 = str3;
            String str10 = str4;
            LocalTime localTime2 = localTime;
            String str11 = str2;
            return guestReadyToReview.copy(str, set, set2, orionFacilityInfo, localTime2, str11, str9, str10, orionProductType2, str8, str7, z2);
        }

        @Nullable
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getActiveGuestId() {
            return this.activeGuestId;
        }

        @Nullable
        /* JADX INFO: renamed from: component10, reason: from getter */
        public final String getCompletionDeeplink() {
            return this.completionDeeplink;
        }

        @Nullable
        /* JADX INFO: renamed from: component11, reason: from getter */
        public final String getGeniePlusCompletionDeepLink() {
            return this.geniePlusCompletionDeepLink;
        }

        /* JADX INFO: renamed from: component12, reason: from getter */
        public final boolean getIsOnboarded() {
            return this.isOnboarded;
        }

        @Nullable
        public final Set<OrionGuestModel> component2() {
            return this.eligibleParty;
        }

        @Nullable
        public final Set<OrionGuestModel> component3() {
            return this.ineligibleParty;
        }

        @Nullable
        /* JADX INFO: renamed from: component4, reason: from getter */
        public final OrionFacilityInfo getFacilityInfo() {
            return this.facilityInfo;
        }

        @Nullable
        /* JADX INFO: renamed from: component5, reason: from getter */
        public final LocalTime getAvailTime() {
            return this.availTime;
        }

        @Nullable
        /* JADX INFO: renamed from: component6, reason: from getter */
        public final String getParkId() {
            return this.parkId;
        }

        @Nullable
        /* JADX INFO: renamed from: component7, reason: from getter */
        public final String getParkName() {
            return this.parkName;
        }

        @Nullable
        /* JADX INFO: renamed from: component8, reason: from getter */
        public final String getAttractionName() {
            return this.attractionName;
        }

        @NotNull
        /* JADX INFO: renamed from: component9, reason: from getter */
        public final OrionProductType getProductType() {
            return this.productType;
        }

        @NotNull
        public final GuestReadyToReview copy(@Nullable String activeGuestId, @Nullable Set<OrionGuestModel> eligibleParty, @Nullable Set<OrionGuestModel> ineligibleParty, @Nullable OrionFacilityInfo facilityInfo, @Nullable LocalTime availTime, @Nullable String parkId, @Nullable String parkName, @Nullable String attractionName, @NotNull OrionProductType productType, @Nullable String completionDeeplink, @Nullable String geniePlusCompletionDeepLink, boolean isOnboarded) {
            Intrinsics.checkNotNullParameter(productType, ServicesConstants.PRODUCT_TYPE);
            return new GuestReadyToReview(activeGuestId, eligibleParty, ineligibleParty, facilityInfo, availTime, parkId, parkName, attractionName, productType, completionDeeplink, geniePlusCompletionDeepLink, isOnboarded);
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof GuestReadyToReview)) {
                return false;
            }
            GuestReadyToReview guestReadyToReview = (GuestReadyToReview) other;
            return Intrinsics.areEqual(this.activeGuestId, guestReadyToReview.activeGuestId) && Intrinsics.areEqual(this.eligibleParty, guestReadyToReview.eligibleParty) && Intrinsics.areEqual(this.ineligibleParty, guestReadyToReview.ineligibleParty) && Intrinsics.areEqual(this.facilityInfo, guestReadyToReview.facilityInfo) && Intrinsics.areEqual(this.availTime, guestReadyToReview.availTime) && Intrinsics.areEqual(this.parkId, guestReadyToReview.parkId) && Intrinsics.areEqual(this.parkName, guestReadyToReview.parkName) && Intrinsics.areEqual(this.attractionName, guestReadyToReview.attractionName) && this.productType == guestReadyToReview.productType && Intrinsics.areEqual(this.completionDeeplink, guestReadyToReview.completionDeeplink) && Intrinsics.areEqual(this.geniePlusCompletionDeepLink, guestReadyToReview.geniePlusCompletionDeepLink) && this.isOnboarded == guestReadyToReview.isOnboarded;
        }

        @Nullable
        public final String getActiveGuestId() {
            return this.activeGuestId;
        }

        @Nullable
        public final String getAttractionName() {
            return this.attractionName;
        }

        @Nullable
        public final LocalTime getAvailTime() {
            return this.availTime;
        }

        @Nullable
        public final String getCompletionDeeplink() {
            return this.completionDeeplink;
        }

        @Nullable
        public final Set<OrionGuestModel> getEligibleParty() {
            return this.eligibleParty;
        }

        @Nullable
        public final OrionFacilityInfo getFacilityInfo() {
            return this.facilityInfo;
        }

        @Nullable
        public final String getGeniePlusCompletionDeepLink() {
            return this.geniePlusCompletionDeepLink;
        }

        @Nullable
        public final Set<OrionGuestModel> getIneligibleParty() {
            return this.ineligibleParty;
        }

        @Nullable
        public final String getParkId() {
            return this.parkId;
        }

        @Nullable
        public final String getParkName() {
            return this.parkName;
        }

        @NotNull
        public final OrionProductType getProductType() {
            return this.productType;
        }

        public int hashCode() {
            String str = this.activeGuestId;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            Set<OrionGuestModel> set = this.eligibleParty;
            int iHashCode2 = (iHashCode + (set == null ? 0 : set.hashCode())) * 31;
            Set<OrionGuestModel> set2 = this.ineligibleParty;
            int iHashCode3 = (iHashCode2 + (set2 == null ? 0 : set2.hashCode())) * 31;
            OrionFacilityInfo orionFacilityInfo = this.facilityInfo;
            int iHashCode4 = (iHashCode3 + (orionFacilityInfo == null ? 0 : orionFacilityInfo.hashCode())) * 31;
            LocalTime localTime = this.availTime;
            int iHashCode5 = (iHashCode4 + (localTime == null ? 0 : localTime.hashCode())) * 31;
            String str2 = this.parkId;
            int iHashCode6 = (iHashCode5 + (str2 == null ? 0 : str2.hashCode())) * 31;
            String str3 = this.parkName;
            int iHashCode7 = (iHashCode6 + (str3 == null ? 0 : str3.hashCode())) * 31;
            String str4 = this.attractionName;
            int iHashCode8 = (((iHashCode7 + (str4 == null ? 0 : str4.hashCode())) * 31) + this.productType.hashCode()) * 31;
            String str5 = this.completionDeeplink;
            int iHashCode9 = (iHashCode8 + (str5 == null ? 0 : str5.hashCode())) * 31;
            String str6 = this.geniePlusCompletionDeepLink;
            return ((iHashCode9 + (str6 != null ? str6.hashCode() : 0)) * 31) + Boolean.hashCode(this.isOnboarded);
        }

        public final boolean isOnboarded() {
            return this.isOnboarded;
        }

        @NotNull
        public String toString() {
            return "GuestReadyToReview(activeGuestId=" + this.activeGuestId + ", eligibleParty=" + this.eligibleParty + ", ineligibleParty=" + this.ineligibleParty + ", facilityInfo=" + this.facilityInfo + ", availTime=" + this.availTime + ", parkId=" + this.parkId + ", parkName=" + this.parkName + ", attractionName=" + this.attractionName + ", productType=" + this.productType + ", completionDeeplink=" + this.completionDeeplink + ", geniePlusCompletionDeepLink=" + this.geniePlusCompletionDeepLink + ", isOnboarded=" + this.isOnboarded + ")";
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(@NotNull Parcel dest, int flags) {
            Intrinsics.checkNotNullParameter(dest, "dest");
            dest.writeString(this.activeGuestId);
            Set<OrionGuestModel> set = this.eligibleParty;
            if (set == null) {
                dest.writeInt(0);
            } else {
                dest.writeInt(1);
                dest.writeInt(set.size());
                Iterator<OrionGuestModel> it = set.iterator();
                while (it.hasNext()) {
                    it.next().writeToParcel(dest, flags);
                }
            }
            Set<OrionGuestModel> set2 = this.ineligibleParty;
            if (set2 == null) {
                dest.writeInt(0);
            } else {
                dest.writeInt(1);
                dest.writeInt(set2.size());
                Iterator<OrionGuestModel> it2 = set2.iterator();
                while (it2.hasNext()) {
                    it2.next().writeToParcel(dest, flags);
                }
            }
            OrionFacilityInfo orionFacilityInfo = this.facilityInfo;
            if (orionFacilityInfo == null) {
                dest.writeInt(0);
            } else {
                dest.writeInt(1);
                orionFacilityInfo.writeToParcel(dest, flags);
            }
            dest.writeSerializable(this.availTime);
            dest.writeString(this.parkId);
            dest.writeString(this.parkName);
            dest.writeString(this.attractionName);
            dest.writeString(this.productType.name());
            dest.writeString(this.completionDeeplink);
            dest.writeString(this.geniePlusCompletionDeepLink);
            dest.writeInt(this.isOnboarded ? 1 : 0);
        }
    }

    @Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u001a\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001BQ\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\t\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0007\u0012\u0006\u0010\f\u001a\u00020\r\u0012\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000f\u0010\u0010J\u000b\u0010\u001e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u001f\u001a\u00020\u0005HÆ\u0003J\u000b\u0010 \u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u000b\u0010!\u001a\u0004\u0018\u00010\tHÆ\u0003J\u000b\u0010\"\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u000b\u0010#\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\t\u0010$\u001a\u00020\rHÆ\u0003J\t\u0010%\u001a\u00020\rHÆ\u0003Jc\u0010&\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00072\b\b\u0002\u0010\f\u001a\u00020\r2\b\b\u0002\u0010\u000e\u001a\u00020\rHÆ\u0001J\u0006\u0010'\u001a\u00020(J\u0013\u0010)\u001a\u00020\r2\b\u0010*\u001a\u0004\u0018\u00010+HÖ\u0003J\t\u0010,\u001a\u00020(HÖ\u0001J\t\u0010-\u001a\u00020\u0007HÖ\u0001J\u0016\u0010.\u001a\u00020/2\u0006\u00100\u001a\u0002012\u0006\u00102\u001a\u00020(R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0013\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0013\u0010\n\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0016R\u0013\u0010\u000b\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0016R\u0011\u0010\f\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR\u0011\u0010\u000e\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001c¨\u00063"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/navigation/flex/booking/OrionFlexBookingNavigationScreenAction$NotOnboardedAction;", "Lcom/disney/wdpro/ma/orion/ui/navigation/flex/booking/OrionFlexBookingNavigationScreenAction;", "facilityInfo", "Lcom/disney/wdpro/ma/orion/ui/common/models/OrionFacilityInfo;", ServicesConstants.PRODUCT_TYPE, "Lcom/disney/wdpro/ma/orion/domain/repositories/model/common/OrionProductType;", "productId", "", OrionDeepLinkConstants.AVAIL_TIME_KEY, "Ljava/time/LocalTime;", OrionDeepLinkConstants.COMPLETION_DEEP_LINK_KEY, "geniePlusCompletionDeepLink", "showCloseOnGeniePurchaseFlow", "", OrionDeepLinkConstants.HAS_SEEN_INTRO_KEY, "<init>", "(Lcom/disney/wdpro/ma/orion/ui/common/models/OrionFacilityInfo;Lcom/disney/wdpro/ma/orion/domain/repositories/model/common/OrionProductType;Ljava/lang/String;Ljava/time/LocalTime;Ljava/lang/String;Ljava/lang/String;ZZ)V", "getFacilityInfo", "()Lcom/disney/wdpro/ma/orion/ui/common/models/OrionFacilityInfo;", "getProductType", "()Lcom/disney/wdpro/ma/orion/domain/repositories/model/common/OrionProductType;", "getProductId", "()Ljava/lang/String;", "getAvailTime", "()Ljava/time/LocalTime;", "getCompletionDeepLink", "getGeniePlusCompletionDeepLink", "getShowCloseOnGeniePurchaseFlow", "()Z", "getHasSeenIntro", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "describeContents", "", "equals", "other", "", "hashCode", "toString", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class NotOnboardedAction extends OrionFlexBookingNavigationScreenAction {
        public static final int $stable = 8;

        @NotNull
        public static final Parcelable.Creator<NotOnboardedAction> CREATOR = new Creator();

        @Nullable
        private final LocalTime availTime;

        @Nullable
        private final String completionDeepLink;

        @Nullable
        private final OrionFacilityInfo facilityInfo;

        @Nullable
        private final String geniePlusCompletionDeepLink;
        private final boolean hasSeenIntro;

        @Nullable
        private final String productId;

        @NotNull
        private final OrionProductType productType;
        private final boolean showCloseOnGeniePurchaseFlow;

        @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
        public static final class Creator implements Parcelable.Creator<NotOnboardedAction> {
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final NotOnboardedAction createFromParcel(Parcel parcel) {
                Intrinsics.checkNotNullParameter(parcel, "parcel");
                OrionFacilityInfo orionFacilityInfoCreateFromParcel = parcel.readInt() == 0 ? null : OrionFacilityInfo.CREATOR.createFromParcel(parcel);
                OrionProductType orionProductTypeValueOf = OrionProductType.valueOf(parcel.readString());
                String string = parcel.readString();
                LocalTime localTime = (LocalTime) parcel.readSerializable();
                String string2 = parcel.readString();
                String string3 = parcel.readString();
                boolean z = false;
                if (parcel.readInt() != 0) {
                    z = true;
                }
                return new NotOnboardedAction(orionFacilityInfoCreateFromParcel, orionProductTypeValueOf, string, localTime, string2, string3, z, parcel.readInt() != 0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final NotOnboardedAction[] newArray(int i) {
                return new NotOnboardedAction[i];
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public NotOnboardedAction(@Nullable OrionFacilityInfo orionFacilityInfo, @NotNull OrionProductType orionProductType, @Nullable String str, @Nullable LocalTime localTime, @Nullable String str2, @Nullable String str3, boolean z, boolean z2) {
            super(null);
            Intrinsics.checkNotNullParameter(orionProductType, ServicesConstants.PRODUCT_TYPE);
            this.facilityInfo = orionFacilityInfo;
            this.productType = orionProductType;
            this.productId = str;
            this.availTime = localTime;
            this.completionDeepLink = str2;
            this.geniePlusCompletionDeepLink = str3;
            this.showCloseOnGeniePurchaseFlow = z;
            this.hasSeenIntro = z2;
        }

        public static /* synthetic */ NotOnboardedAction copy$default(NotOnboardedAction notOnboardedAction, OrionFacilityInfo orionFacilityInfo, OrionProductType orionProductType, String str, LocalTime localTime, String str2, String str3, boolean z, boolean z2, int i, Object obj) {
            if ((i & 1) != 0) {
                orionFacilityInfo = notOnboardedAction.facilityInfo;
            }
            if ((i & 2) != 0) {
                orionProductType = notOnboardedAction.productType;
            }
            if ((i & 4) != 0) {
                str = notOnboardedAction.productId;
            }
            if ((i & 8) != 0) {
                localTime = notOnboardedAction.availTime;
            }
            if ((i & 16) != 0) {
                str2 = notOnboardedAction.completionDeepLink;
            }
            if ((i & 32) != 0) {
                str3 = notOnboardedAction.geniePlusCompletionDeepLink;
            }
            if ((i & 64) != 0) {
                z = notOnboardedAction.showCloseOnGeniePurchaseFlow;
            }
            if ((i & 128) != 0) {
                z2 = notOnboardedAction.hasSeenIntro;
            }
            boolean z3 = z;
            boolean z4 = z2;
            String str4 = str2;
            String str5 = str3;
            return notOnboardedAction.copy(orionFacilityInfo, orionProductType, str, localTime, str4, str5, z3, z4);
        }

        @Nullable
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final OrionFacilityInfo getFacilityInfo() {
            return this.facilityInfo;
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

        @Nullable
        /* JADX INFO: renamed from: component4, reason: from getter */
        public final LocalTime getAvailTime() {
            return this.availTime;
        }

        @Nullable
        /* JADX INFO: renamed from: component5, reason: from getter */
        public final String getCompletionDeepLink() {
            return this.completionDeepLink;
        }

        @Nullable
        /* JADX INFO: renamed from: component6, reason: from getter */
        public final String getGeniePlusCompletionDeepLink() {
            return this.geniePlusCompletionDeepLink;
        }

        /* JADX INFO: renamed from: component7, reason: from getter */
        public final boolean getShowCloseOnGeniePurchaseFlow() {
            return this.showCloseOnGeniePurchaseFlow;
        }

        /* JADX INFO: renamed from: component8, reason: from getter */
        public final boolean getHasSeenIntro() {
            return this.hasSeenIntro;
        }

        @NotNull
        public final NotOnboardedAction copy(@Nullable OrionFacilityInfo facilityInfo, @NotNull OrionProductType productType, @Nullable String productId, @Nullable LocalTime availTime, @Nullable String completionDeepLink, @Nullable String geniePlusCompletionDeepLink, boolean showCloseOnGeniePurchaseFlow, boolean hasSeenIntro) {
            Intrinsics.checkNotNullParameter(productType, ServicesConstants.PRODUCT_TYPE);
            return new NotOnboardedAction(facilityInfo, productType, productId, availTime, completionDeepLink, geniePlusCompletionDeepLink, showCloseOnGeniePurchaseFlow, hasSeenIntro);
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof NotOnboardedAction)) {
                return false;
            }
            NotOnboardedAction notOnboardedAction = (NotOnboardedAction) other;
            return Intrinsics.areEqual(this.facilityInfo, notOnboardedAction.facilityInfo) && this.productType == notOnboardedAction.productType && Intrinsics.areEqual(this.productId, notOnboardedAction.productId) && Intrinsics.areEqual(this.availTime, notOnboardedAction.availTime) && Intrinsics.areEqual(this.completionDeepLink, notOnboardedAction.completionDeepLink) && Intrinsics.areEqual(this.geniePlusCompletionDeepLink, notOnboardedAction.geniePlusCompletionDeepLink) && this.showCloseOnGeniePurchaseFlow == notOnboardedAction.showCloseOnGeniePurchaseFlow && this.hasSeenIntro == notOnboardedAction.hasSeenIntro;
        }

        @Nullable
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

        @Nullable
        public final String getGeniePlusCompletionDeepLink() {
            return this.geniePlusCompletionDeepLink;
        }

        public final boolean getHasSeenIntro() {
            return this.hasSeenIntro;
        }

        @Nullable
        public final String getProductId() {
            return this.productId;
        }

        @NotNull
        public final OrionProductType getProductType() {
            return this.productType;
        }

        public final boolean getShowCloseOnGeniePurchaseFlow() {
            return this.showCloseOnGeniePurchaseFlow;
        }

        public int hashCode() {
            OrionFacilityInfo orionFacilityInfo = this.facilityInfo;
            int iHashCode = (((orionFacilityInfo == null ? 0 : orionFacilityInfo.hashCode()) * 31) + this.productType.hashCode()) * 31;
            String str = this.productId;
            int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
            LocalTime localTime = this.availTime;
            int iHashCode3 = (iHashCode2 + (localTime == null ? 0 : localTime.hashCode())) * 31;
            String str2 = this.completionDeepLink;
            int iHashCode4 = (iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31;
            String str3 = this.geniePlusCompletionDeepLink;
            return ((((iHashCode4 + (str3 != null ? str3.hashCode() : 0)) * 31) + Boolean.hashCode(this.showCloseOnGeniePurchaseFlow)) * 31) + Boolean.hashCode(this.hasSeenIntro);
        }

        @NotNull
        public String toString() {
            return "NotOnboardedAction(facilityInfo=" + this.facilityInfo + ", productType=" + this.productType + ", productId=" + this.productId + ", availTime=" + this.availTime + ", completionDeepLink=" + this.completionDeepLink + ", geniePlusCompletionDeepLink=" + this.geniePlusCompletionDeepLink + ", showCloseOnGeniePurchaseFlow=" + this.showCloseOnGeniePurchaseFlow + ", hasSeenIntro=" + this.hasSeenIntro + ")";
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
            dest.writeString(this.productType.name());
            dest.writeString(this.productId);
            dest.writeSerializable(this.availTime);
            dest.writeString(this.completionDeepLink);
            dest.writeString(this.geniePlusCompletionDeepLink);
            dest.writeInt(this.showCloseOnGeniePurchaseFlow ? 1 : 0);
            dest.writeInt(this.hasSeenIntro ? 1 : 0);
        }
    }

    @Metadata(d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b(\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0081\u0001\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\t\u001a\u00020\n\u0012\u0006\u0010\u000b\u001a\u00020\u0003\u0012\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r\u0012\u0006\u0010\u000f\u001a\u00020\u0003\u0012\u0006\u0010\u0010\u001a\u00020\u0003\u0012\u0006\u0010\u0011\u001a\u00020\u0012\u0012\u0006\u0010\u0013\u001a\u00020\u0003\u0012\u0006\u0010\u0014\u001a\u00020\u0015\u0012\b\u0010\u0016\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\u0017\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0018\u0010\u0019J\t\u0010.\u001a\u00020\u0003HÆ\u0003J\t\u0010/\u001a\u00020\u0005HÆ\u0003J\t\u00100\u001a\u00020\u0007HÆ\u0003J\t\u00101\u001a\u00020\u0007HÆ\u0003J\t\u00102\u001a\u00020\nHÆ\u0003J\t\u00103\u001a\u00020\u0003HÆ\u0003J\u000f\u00104\u001a\b\u0012\u0004\u0012\u00020\u000e0\rHÆ\u0003J\t\u00105\u001a\u00020\u0003HÆ\u0003J\t\u00106\u001a\u00020\u0003HÆ\u0003J\t\u00107\u001a\u00020\u0012HÆ\u0003J\t\u00108\u001a\u00020\u0003HÆ\u0003J\t\u00109\u001a\u00020\u0015HÆ\u0003J\u000b\u0010:\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u000b\u0010;\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u009f\u0001\u0010<\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\t\u001a\u00020\n2\b\b\u0002\u0010\u000b\u001a\u00020\u00032\u000e\b\u0002\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r2\b\b\u0002\u0010\u000f\u001a\u00020\u00032\b\b\u0002\u0010\u0010\u001a\u00020\u00032\b\b\u0002\u0010\u0011\u001a\u00020\u00122\b\b\u0002\u0010\u0013\u001a\u00020\u00032\b\b\u0002\u0010\u0014\u001a\u00020\u00152\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0006\u0010=\u001a\u00020>J\u0013\u0010?\u001a\u00020\u00152\b\u0010@\u001a\u0004\u0018\u00010AHÖ\u0003J\t\u0010B\u001a\u00020>HÖ\u0001J\t\u0010C\u001a\u00020\u0003HÖ\u0001J\u0016\u0010D\u001a\u00020E2\u0006\u0010F\u001a\u00020G2\u0006\u0010H\u001a\u00020>R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001dR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001fR\u0011\u0010\b\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u001fR\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\"R\u0011\u0010\u000b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b#\u0010\u001bR\u0017\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r¢\u0006\b\n\u0000\u001a\u0004\b$\u0010%R\u0011\u0010\u000f\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b&\u0010\u001bR\u0011\u0010\u0010\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b'\u0010\u001bR\u0011\u0010\u0011\u001a\u00020\u0012¢\u0006\b\n\u0000\u001a\u0004\b(\u0010)R\u0011\u0010\u0013\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b*\u0010\u001bR\u0011\u0010\u0014\u001a\u00020\u0015¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010+R\u0013\u0010\u0016\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b,\u0010\u001fR\u0013\u0010\u0017\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b-\u0010\u001b¨\u0006I"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/navigation/flex/booking/OrionFlexBookingNavigationScreenAction$OfferBookedAction;", "Lcom/disney/wdpro/ma/orion/ui/navigation/flex/booking/OrionFlexBookingNavigationScreenAction;", "activeGuestId", "", "validOn", "Ljava/time/LocalDate;", ServicesConstants.URL_PARAM_MENU_START_TIME, "Ljava/time/LocalTime;", ServicesConstants.URL_PARAM_MENU_END_TIME, ServicesConstants.PRODUCT_TYPE, "Lcom/disney/wdpro/ma/orion/domain/repositories/model/common/OrionProductType;", "attractionName", "eligibleGuests", "", "Lcom/disney/wdpro/ma/orion/ui/common/models/OrionGuestModel;", "parkName", "parkId", "facilityInfo", "Lcom/disney/wdpro/ma/orion/ui/common/models/OrionFacilityInfo;", "confirmationNumber", "isOnboarded", "", OrionDeepLinkConstants.AVAIL_TIME_KEY, OrionDeepLinkConstants.COMPLETION_DEEP_LINK_KEY, "<init>", "(Ljava/lang/String;Ljava/time/LocalDate;Ljava/time/LocalTime;Ljava/time/LocalTime;Lcom/disney/wdpro/ma/orion/domain/repositories/model/common/OrionProductType;Ljava/lang/String;Ljava/util/Set;Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/ma/orion/ui/common/models/OrionFacilityInfo;Ljava/lang/String;ZLjava/time/LocalTime;Ljava/lang/String;)V", "getActiveGuestId", "()Ljava/lang/String;", "getValidOn", "()Ljava/time/LocalDate;", "getStartTime", "()Ljava/time/LocalTime;", "getEndTime", "getProductType", "()Lcom/disney/wdpro/ma/orion/domain/repositories/model/common/OrionProductType;", "getAttractionName", "getEligibleGuests", "()Ljava/util/Set;", "getParkName", "getParkId", "getFacilityInfo", "()Lcom/disney/wdpro/ma/orion/ui/common/models/OrionFacilityInfo;", "getConfirmationNumber", "()Z", "getAvailTime", "getCompletionDeepLink", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "copy", "describeContents", "", "equals", "other", "", "hashCode", "toString", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class OfferBookedAction extends OrionFlexBookingNavigationScreenAction {
        public static final int $stable = 8;

        @NotNull
        public static final Parcelable.Creator<OfferBookedAction> CREATOR = new Creator();

        @NotNull
        private final String activeGuestId;

        @NotNull
        private final String attractionName;

        @Nullable
        private final LocalTime availTime;

        @Nullable
        private final String completionDeepLink;

        @NotNull
        private final String confirmationNumber;

        @NotNull
        private final Set<OrionGuestModel> eligibleGuests;

        @NotNull
        private final LocalTime endTime;

        @NotNull
        private final OrionFacilityInfo facilityInfo;
        private final boolean isOnboarded;

        @NotNull
        private final String parkId;

        @NotNull
        private final String parkName;

        @NotNull
        private final OrionProductType productType;

        @NotNull
        private final LocalTime startTime;

        @NotNull
        private final LocalDate validOn;

        @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
        public static final class Creator implements Parcelable.Creator<OfferBookedAction> {
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final OfferBookedAction createFromParcel(Parcel parcel) {
                Intrinsics.checkNotNullParameter(parcel, "parcel");
                String string = parcel.readString();
                LocalDate localDate = (LocalDate) parcel.readSerializable();
                LocalTime localTime = (LocalTime) parcel.readSerializable();
                LocalTime localTime2 = (LocalTime) parcel.readSerializable();
                OrionProductType orionProductTypeValueOf = OrionProductType.valueOf(parcel.readString());
                String string2 = parcel.readString();
                int i = parcel.readInt();
                LinkedHashSet linkedHashSet = new LinkedHashSet(i);
                for (int i2 = 0; i2 != i; i2++) {
                    linkedHashSet.add(OrionGuestModel.CREATOR.createFromParcel(parcel));
                }
                return new OfferBookedAction(string, localDate, localTime, localTime2, orionProductTypeValueOf, string2, linkedHashSet, parcel.readString(), parcel.readString(), OrionFacilityInfo.CREATOR.createFromParcel(parcel), parcel.readString(), parcel.readInt() != 0, (LocalTime) parcel.readSerializable(), parcel.readString());
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final OfferBookedAction[] newArray(int i) {
                return new OfferBookedAction[i];
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public OfferBookedAction(@NotNull String str, @NotNull LocalDate localDate, @NotNull LocalTime localTime, @NotNull LocalTime localTime2, @NotNull OrionProductType orionProductType, @NotNull String str2, @NotNull Set<OrionGuestModel> set, @NotNull String str3, @NotNull String str4, @NotNull OrionFacilityInfo orionFacilityInfo, @NotNull String str5, boolean z, @Nullable LocalTime localTime3, @Nullable String str6) {
            super(null);
            Intrinsics.checkNotNullParameter(str, "activeGuestId");
            Intrinsics.checkNotNullParameter(localDate, "validOn");
            Intrinsics.checkNotNullParameter(localTime, ServicesConstants.URL_PARAM_MENU_START_TIME);
            Intrinsics.checkNotNullParameter(localTime2, ServicesConstants.URL_PARAM_MENU_END_TIME);
            Intrinsics.checkNotNullParameter(orionProductType, ServicesConstants.PRODUCT_TYPE);
            Intrinsics.checkNotNullParameter(str2, "attractionName");
            Intrinsics.checkNotNullParameter(set, "eligibleGuests");
            Intrinsics.checkNotNullParameter(str3, "parkName");
            Intrinsics.checkNotNullParameter(str4, "parkId");
            Intrinsics.checkNotNullParameter(orionFacilityInfo, "facilityInfo");
            Intrinsics.checkNotNullParameter(str5, "confirmationNumber");
            this.activeGuestId = str;
            this.validOn = localDate;
            this.startTime = localTime;
            this.endTime = localTime2;
            this.productType = orionProductType;
            this.attractionName = str2;
            this.eligibleGuests = set;
            this.parkName = str3;
            this.parkId = str4;
            this.facilityInfo = orionFacilityInfo;
            this.confirmationNumber = str5;
            this.isOnboarded = z;
            this.availTime = localTime3;
            this.completionDeepLink = str6;
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getActiveGuestId() {
            return this.activeGuestId;
        }

        @NotNull
        /* JADX INFO: renamed from: component10, reason: from getter */
        public final OrionFacilityInfo getFacilityInfo() {
            return this.facilityInfo;
        }

        @NotNull
        /* JADX INFO: renamed from: component11, reason: from getter */
        public final String getConfirmationNumber() {
            return this.confirmationNumber;
        }

        /* JADX INFO: renamed from: component12, reason: from getter */
        public final boolean getIsOnboarded() {
            return this.isOnboarded;
        }

        @Nullable
        /* JADX INFO: renamed from: component13, reason: from getter */
        public final LocalTime getAvailTime() {
            return this.availTime;
        }

        @Nullable
        /* JADX INFO: renamed from: component14, reason: from getter */
        public final String getCompletionDeepLink() {
            return this.completionDeepLink;
        }

        @NotNull
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final LocalDate getValidOn() {
            return this.validOn;
        }

        @NotNull
        /* JADX INFO: renamed from: component3, reason: from getter */
        public final LocalTime getStartTime() {
            return this.startTime;
        }

        @NotNull
        /* JADX INFO: renamed from: component4, reason: from getter */
        public final LocalTime getEndTime() {
            return this.endTime;
        }

        @NotNull
        /* JADX INFO: renamed from: component5, reason: from getter */
        public final OrionProductType getProductType() {
            return this.productType;
        }

        @NotNull
        /* JADX INFO: renamed from: component6, reason: from getter */
        public final String getAttractionName() {
            return this.attractionName;
        }

        @NotNull
        public final Set<OrionGuestModel> component7() {
            return this.eligibleGuests;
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
        public final OfferBookedAction copy(@NotNull String activeGuestId, @NotNull LocalDate validOn, @NotNull LocalTime startTime, @NotNull LocalTime endTime, @NotNull OrionProductType productType, @NotNull String attractionName, @NotNull Set<OrionGuestModel> eligibleGuests, @NotNull String parkName, @NotNull String parkId, @NotNull OrionFacilityInfo facilityInfo, @NotNull String confirmationNumber, boolean isOnboarded, @Nullable LocalTime availTime, @Nullable String completionDeepLink) {
            Intrinsics.checkNotNullParameter(activeGuestId, "activeGuestId");
            Intrinsics.checkNotNullParameter(validOn, "validOn");
            Intrinsics.checkNotNullParameter(startTime, ServicesConstants.URL_PARAM_MENU_START_TIME);
            Intrinsics.checkNotNullParameter(endTime, ServicesConstants.URL_PARAM_MENU_END_TIME);
            Intrinsics.checkNotNullParameter(productType, ServicesConstants.PRODUCT_TYPE);
            Intrinsics.checkNotNullParameter(attractionName, "attractionName");
            Intrinsics.checkNotNullParameter(eligibleGuests, "eligibleGuests");
            Intrinsics.checkNotNullParameter(parkName, "parkName");
            Intrinsics.checkNotNullParameter(parkId, "parkId");
            Intrinsics.checkNotNullParameter(facilityInfo, "facilityInfo");
            Intrinsics.checkNotNullParameter(confirmationNumber, "confirmationNumber");
            return new OfferBookedAction(activeGuestId, validOn, startTime, endTime, productType, attractionName, eligibleGuests, parkName, parkId, facilityInfo, confirmationNumber, isOnboarded, availTime, completionDeepLink);
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof OfferBookedAction)) {
                return false;
            }
            OfferBookedAction offerBookedAction = (OfferBookedAction) other;
            return Intrinsics.areEqual(this.activeGuestId, offerBookedAction.activeGuestId) && Intrinsics.areEqual(this.validOn, offerBookedAction.validOn) && Intrinsics.areEqual(this.startTime, offerBookedAction.startTime) && Intrinsics.areEqual(this.endTime, offerBookedAction.endTime) && this.productType == offerBookedAction.productType && Intrinsics.areEqual(this.attractionName, offerBookedAction.attractionName) && Intrinsics.areEqual(this.eligibleGuests, offerBookedAction.eligibleGuests) && Intrinsics.areEqual(this.parkName, offerBookedAction.parkName) && Intrinsics.areEqual(this.parkId, offerBookedAction.parkId) && Intrinsics.areEqual(this.facilityInfo, offerBookedAction.facilityInfo) && Intrinsics.areEqual(this.confirmationNumber, offerBookedAction.confirmationNumber) && this.isOnboarded == offerBookedAction.isOnboarded && Intrinsics.areEqual(this.availTime, offerBookedAction.availTime) && Intrinsics.areEqual(this.completionDeepLink, offerBookedAction.completionDeepLink);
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
        public final String getConfirmationNumber() {
            return this.confirmationNumber;
        }

        @NotNull
        public final Set<OrionGuestModel> getEligibleGuests() {
            return this.eligibleGuests;
        }

        @NotNull
        public final LocalTime getEndTime() {
            return this.endTime;
        }

        @NotNull
        public final OrionFacilityInfo getFacilityInfo() {
            return this.facilityInfo;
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
        public final OrionProductType getProductType() {
            return this.productType;
        }

        @NotNull
        public final LocalTime getStartTime() {
            return this.startTime;
        }

        @NotNull
        public final LocalDate getValidOn() {
            return this.validOn;
        }

        public int hashCode() {
            int iHashCode = ((((((((((((((((((((((this.activeGuestId.hashCode() * 31) + this.validOn.hashCode()) * 31) + this.startTime.hashCode()) * 31) + this.endTime.hashCode()) * 31) + this.productType.hashCode()) * 31) + this.attractionName.hashCode()) * 31) + this.eligibleGuests.hashCode()) * 31) + this.parkName.hashCode()) * 31) + this.parkId.hashCode()) * 31) + this.facilityInfo.hashCode()) * 31) + this.confirmationNumber.hashCode()) * 31) + Boolean.hashCode(this.isOnboarded)) * 31;
            LocalTime localTime = this.availTime;
            int iHashCode2 = (iHashCode + (localTime == null ? 0 : localTime.hashCode())) * 31;
            String str = this.completionDeepLink;
            return iHashCode2 + (str != null ? str.hashCode() : 0);
        }

        public final boolean isOnboarded() {
            return this.isOnboarded;
        }

        @NotNull
        public String toString() {
            return "OfferBookedAction(activeGuestId=" + this.activeGuestId + ", validOn=" + this.validOn + ", startTime=" + this.startTime + ", endTime=" + this.endTime + ", productType=" + this.productType + ", attractionName=" + this.attractionName + ", eligibleGuests=" + this.eligibleGuests + ", parkName=" + this.parkName + ", parkId=" + this.parkId + ", facilityInfo=" + this.facilityInfo + ", confirmationNumber=" + this.confirmationNumber + ", isOnboarded=" + this.isOnboarded + ", availTime=" + this.availTime + ", completionDeepLink=" + this.completionDeepLink + ")";
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(@NotNull Parcel dest, int flags) {
            Intrinsics.checkNotNullParameter(dest, "dest");
            dest.writeString(this.activeGuestId);
            dest.writeSerializable(this.validOn);
            dest.writeSerializable(this.startTime);
            dest.writeSerializable(this.endTime);
            dest.writeString(this.productType.name());
            dest.writeString(this.attractionName);
            Set<OrionGuestModel> set = this.eligibleGuests;
            dest.writeInt(set.size());
            Iterator<OrionGuestModel> it = set.iterator();
            while (it.hasNext()) {
                it.next().writeToParcel(dest, flags);
            }
            dest.writeString(this.parkName);
            dest.writeString(this.parkId);
            this.facilityInfo.writeToParcel(dest, flags);
            dest.writeString(this.confirmationNumber);
            dest.writeInt(this.isOnboarded ? 1 : 0);
            dest.writeSerializable(this.availTime);
            dest.writeString(this.completionDeepLink);
        }
    }

    @Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b!\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001Bw\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\b\u0012\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b\u0012\u0006\u0010\u000b\u001a\u00020\u0003\u0012\u0006\u0010\f\u001a\u00020\u0003\u0012\u0006\u0010\r\u001a\u00020\u000e\u0012\u0006\u0010\u000f\u001a\u00020\u0010\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0013\u001a\u00020\u0014¢\u0006\u0004\b\u0015\u0010\u0016J\t\u0010(\u001a\u00020\u0003HÆ\u0003J\t\u0010)\u001a\u00020\u0005HÆ\u0003J\t\u0010*\u001a\u00020\u0003HÆ\u0003J\u000f\u0010+\u001a\b\u0012\u0004\u0012\u00020\t0\bHÆ\u0003J\u000f\u0010,\u001a\b\u0012\u0004\u0012\u00020\t0\bHÆ\u0003J\t\u0010-\u001a\u00020\u0003HÆ\u0003J\t\u0010.\u001a\u00020\u0003HÆ\u0003J\t\u0010/\u001a\u00020\u000eHÆ\u0003J\t\u00100\u001a\u00020\u0010HÆ\u0003J\u000b\u00101\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00102\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u00103\u001a\u00020\u0014HÆ\u0003J\u0091\u0001\u00104\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00032\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\b2\u000e\b\u0002\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b2\b\b\u0002\u0010\u000b\u001a\u00020\u00032\b\b\u0002\u0010\f\u001a\u00020\u00032\b\b\u0002\u0010\r\u001a\u00020\u000e2\b\b\u0002\u0010\u000f\u001a\u00020\u00102\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0013\u001a\u00020\u0014HÆ\u0001J\u0006\u00105\u001a\u000206J\u0013\u00107\u001a\u00020\u00142\b\u00108\u001a\u0004\u0018\u000109HÖ\u0003J\t\u0010:\u001a\u000206HÖ\u0001J\t\u0010;\u001a\u00020\u0003HÖ\u0001J\u0016\u0010<\u001a\u00020=2\u0006\u0010>\u001a\u00020?2\u0006\u0010@\u001a\u000206R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0018R\u0017\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\b¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001dR\u0017\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001dR\u0011\u0010\u000b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u0018R\u0011\u0010\f\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u0018R\u0011\u0010\r\u001a\u00020\u000e¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\"R\u0011\u0010\u000f\u001a\u00020\u0010¢\u0006\b\n\u0000\u001a\u0004\b#\u0010$R\u0013\u0010\u0011\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b%\u0010\u0018R\u0013\u0010\u0012\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b&\u0010\u0018R\u0011\u0010\u0013\u001a\u00020\u0014¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010'¨\u0006A"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/navigation/flex/booking/OrionFlexBookingNavigationScreenAction$PartySelectedAction;", "Lcom/disney/wdpro/ma/orion/ui/navigation/flex/booking/OrionFlexBookingNavigationScreenAction;", "activeGuestId", "", ServicesConstants.PRODUCT_TYPE, "Lcom/disney/wdpro/ma/orion/domain/repositories/model/common/OrionProductType;", "attractionName", "eligibleGuests", "", "Lcom/disney/wdpro/ma/orion/ui/common/models/OrionGuestModel;", "ineligibleGuests", "parkName", "parkId", "facilityInfo", "Lcom/disney/wdpro/ma/orion/ui/common/models/OrionFacilityInfo;", OrionDeepLinkConstants.AVAIL_TIME_KEY, "Ljava/time/LocalTime;", OrionDeepLinkConstants.COMPLETION_DEEP_LINK_KEY, "geniePlusCompletionDeepLink", "isOnboarded", "", "<init>", "(Ljava/lang/String;Lcom/disney/wdpro/ma/orion/domain/repositories/model/common/OrionProductType;Ljava/lang/String;Ljava/util/Set;Ljava/util/Set;Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/ma/orion/ui/common/models/OrionFacilityInfo;Ljava/time/LocalTime;Ljava/lang/String;Ljava/lang/String;Z)V", "getActiveGuestId", "()Ljava/lang/String;", "getProductType", "()Lcom/disney/wdpro/ma/orion/domain/repositories/model/common/OrionProductType;", "getAttractionName", "getEligibleGuests", "()Ljava/util/Set;", "getIneligibleGuests", "getParkName", "getParkId", "getFacilityInfo", "()Lcom/disney/wdpro/ma/orion/ui/common/models/OrionFacilityInfo;", "getAvailTime", "()Ljava/time/LocalTime;", "getCompletionDeepLink", "getGeniePlusCompletionDeepLink", "()Z", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "copy", "describeContents", "", "equals", "other", "", "hashCode", "toString", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class PartySelectedAction extends OrionFlexBookingNavigationScreenAction {
        public static final int $stable = 8;

        @NotNull
        public static final Parcelable.Creator<PartySelectedAction> CREATOR = new Creator();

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

        @NotNull
        private final OrionFacilityInfo facilityInfo;

        @Nullable
        private final String geniePlusCompletionDeepLink;

        @NotNull
        private final Set<OrionGuestModel> ineligibleGuests;
        private final boolean isOnboarded;

        @NotNull
        private final String parkId;

        @NotNull
        private final String parkName;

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
                return new PartySelectedAction(string, orionProductTypeValueOf, string2, linkedHashSet, linkedHashSet2, parcel.readString(), parcel.readString(), OrionFacilityInfo.CREATOR.createFromParcel(parcel), (LocalTime) parcel.readSerializable(), parcel.readString(), parcel.readString(), parcel.readInt() != 0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final PartySelectedAction[] newArray(int i) {
                return new PartySelectedAction[i];
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public PartySelectedAction(@NotNull String str, @NotNull OrionProductType orionProductType, @NotNull String str2, @NotNull Set<OrionGuestModel> set, @NotNull Set<OrionGuestModel> set2, @NotNull String str3, @NotNull String str4, @NotNull OrionFacilityInfo orionFacilityInfo, @NotNull LocalTime localTime, @Nullable String str5, @Nullable String str6, boolean z) {
            super(null);
            Intrinsics.checkNotNullParameter(str, "activeGuestId");
            Intrinsics.checkNotNullParameter(orionProductType, ServicesConstants.PRODUCT_TYPE);
            Intrinsics.checkNotNullParameter(str2, "attractionName");
            Intrinsics.checkNotNullParameter(set, "eligibleGuests");
            Intrinsics.checkNotNullParameter(set2, "ineligibleGuests");
            Intrinsics.checkNotNullParameter(str3, "parkName");
            Intrinsics.checkNotNullParameter(str4, "parkId");
            Intrinsics.checkNotNullParameter(orionFacilityInfo, "facilityInfo");
            Intrinsics.checkNotNullParameter(localTime, OrionDeepLinkConstants.AVAIL_TIME_KEY);
            this.activeGuestId = str;
            this.productType = orionProductType;
            this.attractionName = str2;
            this.eligibleGuests = set;
            this.ineligibleGuests = set2;
            this.parkName = str3;
            this.parkId = str4;
            this.facilityInfo = orionFacilityInfo;
            this.availTime = localTime;
            this.completionDeepLink = str5;
            this.geniePlusCompletionDeepLink = str6;
            this.isOnboarded = z;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ PartySelectedAction copy$default(PartySelectedAction partySelectedAction, String str, OrionProductType orionProductType, String str2, Set set, Set set2, String str3, String str4, OrionFacilityInfo orionFacilityInfo, LocalTime localTime, String str5, String str6, boolean z, int i, Object obj) {
            if ((i & 1) != 0) {
                str = partySelectedAction.activeGuestId;
            }
            if ((i & 2) != 0) {
                orionProductType = partySelectedAction.productType;
            }
            if ((i & 4) != 0) {
                str2 = partySelectedAction.attractionName;
            }
            if ((i & 8) != 0) {
                set = partySelectedAction.eligibleGuests;
            }
            if ((i & 16) != 0) {
                set2 = partySelectedAction.ineligibleGuests;
            }
            if ((i & 32) != 0) {
                str3 = partySelectedAction.parkName;
            }
            if ((i & 64) != 0) {
                str4 = partySelectedAction.parkId;
            }
            if ((i & 128) != 0) {
                orionFacilityInfo = partySelectedAction.facilityInfo;
            }
            if ((i & 256) != 0) {
                localTime = partySelectedAction.availTime;
            }
            if ((i & 512) != 0) {
                str5 = partySelectedAction.completionDeepLink;
            }
            if ((i & 1024) != 0) {
                str6 = partySelectedAction.geniePlusCompletionDeepLink;
            }
            if ((i & 2048) != 0) {
                z = partySelectedAction.isOnboarded;
            }
            String str7 = str6;
            boolean z2 = z;
            LocalTime localTime2 = localTime;
            String str8 = str5;
            String str9 = str4;
            OrionFacilityInfo orionFacilityInfo2 = orionFacilityInfo;
            Set set3 = set2;
            String str10 = str3;
            return partySelectedAction.copy(str, orionProductType, str2, set, set3, str10, str9, orionFacilityInfo2, localTime2, str8, str7, z2);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getActiveGuestId() {
            return this.activeGuestId;
        }

        @Nullable
        /* JADX INFO: renamed from: component10, reason: from getter */
        public final String getCompletionDeepLink() {
            return this.completionDeepLink;
        }

        @Nullable
        /* JADX INFO: renamed from: component11, reason: from getter */
        public final String getGeniePlusCompletionDeepLink() {
            return this.geniePlusCompletionDeepLink;
        }

        /* JADX INFO: renamed from: component12, reason: from getter */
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
        public final String getAttractionName() {
            return this.attractionName;
        }

        @NotNull
        public final Set<OrionGuestModel> component4() {
            return this.eligibleGuests;
        }

        @NotNull
        public final Set<OrionGuestModel> component5() {
            return this.ineligibleGuests;
        }

        @NotNull
        /* JADX INFO: renamed from: component6, reason: from getter */
        public final String getParkName() {
            return this.parkName;
        }

        @NotNull
        /* JADX INFO: renamed from: component7, reason: from getter */
        public final String getParkId() {
            return this.parkId;
        }

        @NotNull
        /* JADX INFO: renamed from: component8, reason: from getter */
        public final OrionFacilityInfo getFacilityInfo() {
            return this.facilityInfo;
        }

        @NotNull
        /* JADX INFO: renamed from: component9, reason: from getter */
        public final LocalTime getAvailTime() {
            return this.availTime;
        }

        @NotNull
        public final PartySelectedAction copy(@NotNull String activeGuestId, @NotNull OrionProductType productType, @NotNull String attractionName, @NotNull Set<OrionGuestModel> eligibleGuests, @NotNull Set<OrionGuestModel> ineligibleGuests, @NotNull String parkName, @NotNull String parkId, @NotNull OrionFacilityInfo facilityInfo, @NotNull LocalTime availTime, @Nullable String completionDeepLink, @Nullable String geniePlusCompletionDeepLink, boolean isOnboarded) {
            Intrinsics.checkNotNullParameter(activeGuestId, "activeGuestId");
            Intrinsics.checkNotNullParameter(productType, ServicesConstants.PRODUCT_TYPE);
            Intrinsics.checkNotNullParameter(attractionName, "attractionName");
            Intrinsics.checkNotNullParameter(eligibleGuests, "eligibleGuests");
            Intrinsics.checkNotNullParameter(ineligibleGuests, "ineligibleGuests");
            Intrinsics.checkNotNullParameter(parkName, "parkName");
            Intrinsics.checkNotNullParameter(parkId, "parkId");
            Intrinsics.checkNotNullParameter(facilityInfo, "facilityInfo");
            Intrinsics.checkNotNullParameter(availTime, OrionDeepLinkConstants.AVAIL_TIME_KEY);
            return new PartySelectedAction(activeGuestId, productType, attractionName, eligibleGuests, ineligibleGuests, parkName, parkId, facilityInfo, availTime, completionDeepLink, geniePlusCompletionDeepLink, isOnboarded);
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
            return Intrinsics.areEqual(this.activeGuestId, partySelectedAction.activeGuestId) && this.productType == partySelectedAction.productType && Intrinsics.areEqual(this.attractionName, partySelectedAction.attractionName) && Intrinsics.areEqual(this.eligibleGuests, partySelectedAction.eligibleGuests) && Intrinsics.areEqual(this.ineligibleGuests, partySelectedAction.ineligibleGuests) && Intrinsics.areEqual(this.parkName, partySelectedAction.parkName) && Intrinsics.areEqual(this.parkId, partySelectedAction.parkId) && Intrinsics.areEqual(this.facilityInfo, partySelectedAction.facilityInfo) && Intrinsics.areEqual(this.availTime, partySelectedAction.availTime) && Intrinsics.areEqual(this.completionDeepLink, partySelectedAction.completionDeepLink) && Intrinsics.areEqual(this.geniePlusCompletionDeepLink, partySelectedAction.geniePlusCompletionDeepLink) && this.isOnboarded == partySelectedAction.isOnboarded;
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

        @NotNull
        public final OrionFacilityInfo getFacilityInfo() {
            return this.facilityInfo;
        }

        @Nullable
        public final String getGeniePlusCompletionDeepLink() {
            return this.geniePlusCompletionDeepLink;
        }

        @NotNull
        public final Set<OrionGuestModel> getIneligibleGuests() {
            return this.ineligibleGuests;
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
        public final OrionProductType getProductType() {
            return this.productType;
        }

        public int hashCode() {
            int iHashCode = ((((((((((((((((this.activeGuestId.hashCode() * 31) + this.productType.hashCode()) * 31) + this.attractionName.hashCode()) * 31) + this.eligibleGuests.hashCode()) * 31) + this.ineligibleGuests.hashCode()) * 31) + this.parkName.hashCode()) * 31) + this.parkId.hashCode()) * 31) + this.facilityInfo.hashCode()) * 31) + this.availTime.hashCode()) * 31;
            String str = this.completionDeepLink;
            int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
            String str2 = this.geniePlusCompletionDeepLink;
            return ((iHashCode2 + (str2 != null ? str2.hashCode() : 0)) * 31) + Boolean.hashCode(this.isOnboarded);
        }

        public final boolean isOnboarded() {
            return this.isOnboarded;
        }

        @NotNull
        public String toString() {
            return "PartySelectedAction(activeGuestId=" + this.activeGuestId + ", productType=" + this.productType + ", attractionName=" + this.attractionName + ", eligibleGuests=" + this.eligibleGuests + ", ineligibleGuests=" + this.ineligibleGuests + ", parkName=" + this.parkName + ", parkId=" + this.parkId + ", facilityInfo=" + this.facilityInfo + ", availTime=" + this.availTime + ", completionDeepLink=" + this.completionDeepLink + ", geniePlusCompletionDeepLink=" + this.geniePlusCompletionDeepLink + ", isOnboarded=" + this.isOnboarded + ")";
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(@NotNull Parcel dest, int flags) {
            Intrinsics.checkNotNullParameter(dest, "dest");
            dest.writeString(this.activeGuestId);
            dest.writeString(this.productType.name());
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
            dest.writeString(this.parkName);
            dest.writeString(this.parkId);
            this.facilityInfo.writeToParcel(dest, flags);
            dest.writeSerializable(this.availTime);
            dest.writeString(this.completionDeepLink);
            dest.writeString(this.geniePlusCompletionDeepLink);
            dest.writeInt(this.isOnboarded ? 1 : 0);
        }
    }

    @Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u001a\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001BI\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\n\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\r\u001a\u00020\b¢\u0006\u0004\b\u000e\u0010\u000fJ\t\u0010\u001c\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J\t\u0010\u001e\u001a\u00020\bHÆ\u0003J\t\u0010\u001f\u001a\u00020\nHÆ\u0003J\u000b\u0010 \u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u000b\u0010!\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\t\u0010\"\u001a\u00020\bHÆ\u0003JY\u0010#\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\n2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00062\b\b\u0002\u0010\r\u001a\u00020\bHÆ\u0001J\u0006\u0010$\u001a\u00020%J\u0013\u0010&\u001a\u00020\b2\b\u0010'\u001a\u0004\u0018\u00010(HÖ\u0003J\t\u0010)\u001a\u00020%HÖ\u0001J\t\u0010*\u001a\u00020\u0006HÖ\u0001J\u0016\u0010+\u001a\u00020,2\u0006\u0010-\u001a\u00020.2\u0006\u0010/\u001a\u00020%R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0013\u0010\u000b\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0013\u0010\f\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0019R\u0011\u0010\r\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0015¨\u00060"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/navigation/flex/booking/OrionFlexBookingNavigationScreenAction$RoutingAction;", "Lcom/disney/wdpro/ma/orion/ui/navigation/flex/booking/OrionFlexBookingNavigationScreenAction;", "facilityInfo", "Lcom/disney/wdpro/ma/orion/ui/common/models/OrionFacilityInfo;", "onboardedIds", "", "", OrionDeepLinkConstants.HAS_SEEN_INTRO_KEY, "", OrionDeepLinkConstants.AVAIL_TIME_KEY, "Ljava/time/LocalTime;", OrionDeepLinkConstants.COMPLETION_DEEP_LINK_KEY, "geniePlusCompletionDeepLink", "showCloseOnGeniePurchaseFlow", "<init>", "(Lcom/disney/wdpro/ma/orion/ui/common/models/OrionFacilityInfo;Ljava/util/List;ZLjava/time/LocalTime;Ljava/lang/String;Ljava/lang/String;Z)V", "getFacilityInfo", "()Lcom/disney/wdpro/ma/orion/ui/common/models/OrionFacilityInfo;", "getOnboardedIds", "()Ljava/util/List;", "getHasSeenIntro", "()Z", "getAvailTime", "()Ljava/time/LocalTime;", "getCompletionDeepLink", "()Ljava/lang/String;", "getGeniePlusCompletionDeepLink", "getShowCloseOnGeniePurchaseFlow", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "describeContents", "", "equals", "other", "", "hashCode", "toString", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class RoutingAction extends OrionFlexBookingNavigationScreenAction {
        public static final int $stable = 8;

        @NotNull
        public static final Parcelable.Creator<RoutingAction> CREATOR = new Creator();

        @NotNull
        private final LocalTime availTime;

        @Nullable
        private final String completionDeepLink;

        @NotNull
        private final OrionFacilityInfo facilityInfo;

        @Nullable
        private final String geniePlusCompletionDeepLink;
        private final boolean hasSeenIntro;

        @NotNull
        private final List<String> onboardedIds;
        private final boolean showCloseOnGeniePurchaseFlow;

        @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
        public static final class Creator implements Parcelable.Creator<RoutingAction> {
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final RoutingAction createFromParcel(Parcel parcel) {
                Intrinsics.checkNotNullParameter(parcel, "parcel");
                OrionFacilityInfo orionFacilityInfoCreateFromParcel = OrionFacilityInfo.CREATOR.createFromParcel(parcel);
                ArrayList<String> arrayListCreateStringArrayList = parcel.createStringArrayList();
                boolean z = false;
                if (parcel.readInt() != 0) {
                    z = true;
                }
                LocalTime localTime = (LocalTime) parcel.readSerializable();
                String string = parcel.readString();
                boolean z2 = true;
                String string2 = parcel.readString();
                if (parcel.readInt() == 0) {
                    z2 = false;
                }
                return new RoutingAction(orionFacilityInfoCreateFromParcel, arrayListCreateStringArrayList, z, localTime, string, string2, z2);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final RoutingAction[] newArray(int i) {
                return new RoutingAction[i];
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public RoutingAction(@NotNull OrionFacilityInfo orionFacilityInfo, @NotNull List<String> list, boolean z, @NotNull LocalTime localTime, @Nullable String str, @Nullable String str2, boolean z2) {
            super(null);
            Intrinsics.checkNotNullParameter(orionFacilityInfo, "facilityInfo");
            Intrinsics.checkNotNullParameter(list, "onboardedIds");
            Intrinsics.checkNotNullParameter(localTime, OrionDeepLinkConstants.AVAIL_TIME_KEY);
            this.facilityInfo = orionFacilityInfo;
            this.onboardedIds = list;
            this.hasSeenIntro = z;
            this.availTime = localTime;
            this.completionDeepLink = str;
            this.geniePlusCompletionDeepLink = str2;
            this.showCloseOnGeniePurchaseFlow = z2;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ RoutingAction copy$default(RoutingAction routingAction, OrionFacilityInfo orionFacilityInfo, List list, boolean z, LocalTime localTime, String str, String str2, boolean z2, int i, Object obj) {
            if ((i & 1) != 0) {
                orionFacilityInfo = routingAction.facilityInfo;
            }
            if ((i & 2) != 0) {
                list = routingAction.onboardedIds;
            }
            if ((i & 4) != 0) {
                z = routingAction.hasSeenIntro;
            }
            if ((i & 8) != 0) {
                localTime = routingAction.availTime;
            }
            if ((i & 16) != 0) {
                str = routingAction.completionDeepLink;
            }
            if ((i & 32) != 0) {
                str2 = routingAction.geniePlusCompletionDeepLink;
            }
            if ((i & 64) != 0) {
                z2 = routingAction.showCloseOnGeniePurchaseFlow;
            }
            String str3 = str2;
            boolean z3 = z2;
            String str4 = str;
            boolean z4 = z;
            return routingAction.copy(orionFacilityInfo, list, z4, localTime, str4, str3, z3);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final OrionFacilityInfo getFacilityInfo() {
            return this.facilityInfo;
        }

        @NotNull
        public final List<String> component2() {
            return this.onboardedIds;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final boolean getHasSeenIntro() {
            return this.hasSeenIntro;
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

        @Nullable
        /* JADX INFO: renamed from: component6, reason: from getter */
        public final String getGeniePlusCompletionDeepLink() {
            return this.geniePlusCompletionDeepLink;
        }

        /* JADX INFO: renamed from: component7, reason: from getter */
        public final boolean getShowCloseOnGeniePurchaseFlow() {
            return this.showCloseOnGeniePurchaseFlow;
        }

        @NotNull
        public final RoutingAction copy(@NotNull OrionFacilityInfo facilityInfo, @NotNull List<String> onboardedIds, boolean hasSeenIntro, @NotNull LocalTime availTime, @Nullable String completionDeepLink, @Nullable String geniePlusCompletionDeepLink, boolean showCloseOnGeniePurchaseFlow) {
            Intrinsics.checkNotNullParameter(facilityInfo, "facilityInfo");
            Intrinsics.checkNotNullParameter(onboardedIds, "onboardedIds");
            Intrinsics.checkNotNullParameter(availTime, OrionDeepLinkConstants.AVAIL_TIME_KEY);
            return new RoutingAction(facilityInfo, onboardedIds, hasSeenIntro, availTime, completionDeepLink, geniePlusCompletionDeepLink, showCloseOnGeniePurchaseFlow);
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
            return Intrinsics.areEqual(this.facilityInfo, routingAction.facilityInfo) && Intrinsics.areEqual(this.onboardedIds, routingAction.onboardedIds) && this.hasSeenIntro == routingAction.hasSeenIntro && Intrinsics.areEqual(this.availTime, routingAction.availTime) && Intrinsics.areEqual(this.completionDeepLink, routingAction.completionDeepLink) && Intrinsics.areEqual(this.geniePlusCompletionDeepLink, routingAction.geniePlusCompletionDeepLink) && this.showCloseOnGeniePurchaseFlow == routingAction.showCloseOnGeniePurchaseFlow;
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
        public final String getGeniePlusCompletionDeepLink() {
            return this.geniePlusCompletionDeepLink;
        }

        public final boolean getHasSeenIntro() {
            return this.hasSeenIntro;
        }

        @NotNull
        public final List<String> getOnboardedIds() {
            return this.onboardedIds;
        }

        public final boolean getShowCloseOnGeniePurchaseFlow() {
            return this.showCloseOnGeniePurchaseFlow;
        }

        public int hashCode() {
            int iHashCode = ((((((this.facilityInfo.hashCode() * 31) + this.onboardedIds.hashCode()) * 31) + Boolean.hashCode(this.hasSeenIntro)) * 31) + this.availTime.hashCode()) * 31;
            String str = this.completionDeepLink;
            int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
            String str2 = this.geniePlusCompletionDeepLink;
            return ((iHashCode2 + (str2 != null ? str2.hashCode() : 0)) * 31) + Boolean.hashCode(this.showCloseOnGeniePurchaseFlow);
        }

        @NotNull
        public String toString() {
            return "RoutingAction(facilityInfo=" + this.facilityInfo + ", onboardedIds=" + this.onboardedIds + ", hasSeenIntro=" + this.hasSeenIntro + ", availTime=" + this.availTime + ", completionDeepLink=" + this.completionDeepLink + ", geniePlusCompletionDeepLink=" + this.geniePlusCompletionDeepLink + ", showCloseOnGeniePurchaseFlow=" + this.showCloseOnGeniePurchaseFlow + ")";
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(@NotNull Parcel dest, int flags) {
            Intrinsics.checkNotNullParameter(dest, "dest");
            this.facilityInfo.writeToParcel(dest, flags);
            dest.writeStringList(this.onboardedIds);
            dest.writeInt(this.hasSeenIntro ? 1 : 0);
            dest.writeSerializable(this.availTime);
            dest.writeString(this.completionDeepLink);
            dest.writeString(this.geniePlusCompletionDeepLink);
            dest.writeInt(this.showCloseOnGeniePurchaseFlow ? 1 : 0);
        }
    }

    public /* synthetic */ OrionFlexBookingNavigationScreenAction(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    private OrionFlexBookingNavigationScreenAction() {
    }
}
