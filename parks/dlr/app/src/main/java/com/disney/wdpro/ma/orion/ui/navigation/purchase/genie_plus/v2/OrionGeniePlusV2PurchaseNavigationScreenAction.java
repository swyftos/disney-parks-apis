package com.disney.wdpro.ma.orion.ui.navigation.purchase.genie_plus.v2;

import android.os.Parcel;
import android.os.Parcelable;
import com.disney.wdpro.ma.orion.domain.repositories.genieplus.model.OrionGeniePlusAvailability;
import com.disney.wdpro.ma.orion.domain.repositories.model.common.OrionUserEligibility;
import com.disney.wdpro.ma.orion.ui.booking.flex.OrionFlexBookingFlowConfig;
import com.disney.wdpro.ma.orion.ui.common.deeplinks.OrionDeepLinkConstants;
import com.disney.wdpro.ma.orion.ui.common.models.OrionGuestModel;
import com.disney.wdpro.ma.orion.ui.party.confirm.v2.navigation.ProductHeaderDataRaw;
import com.disney.wdpro.ma.support.navigation.ScreenAction;
import com.disney.wdpro.opp.dine.data.services.util.ServicesConstants;
import java.time.LocalDate;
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
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u00012\u00020\u0002:\t\u0005\u0006\u0007\b\t\n\u000b\f\rB\t\b\u0004¢\u0006\u0004\b\u0003\u0010\u0004\u0082\u0001\t\u000e\u000f\u0010\u0011\u0012\u0013\u0014\u0015\u0016¨\u0006\u0017"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/navigation/purchase/genie_plus/v2/OrionGeniePlusV2PurchaseNavigationScreenAction;", "Lcom/disney/wdpro/ma/support/navigation/ScreenAction;", "Landroid/os/Parcelable;", "<init>", "()V", "GeniePlusV2Intro", "ViewedIntroAction", "AddAnotherNonDayPriorAction", "UserIsIneligibleAction", "ContinueWithMultiProductEnabledAction", "ContinueWithMultiProductNotEnabledAction", "GeniePlusProductSelectedAction", "PartyConfirmedAction", "StartOverAction", "Lcom/disney/wdpro/ma/orion/ui/navigation/purchase/genie_plus/v2/OrionGeniePlusV2PurchaseNavigationScreenAction$AddAnotherNonDayPriorAction;", "Lcom/disney/wdpro/ma/orion/ui/navigation/purchase/genie_plus/v2/OrionGeniePlusV2PurchaseNavigationScreenAction$ContinueWithMultiProductEnabledAction;", "Lcom/disney/wdpro/ma/orion/ui/navigation/purchase/genie_plus/v2/OrionGeniePlusV2PurchaseNavigationScreenAction$ContinueWithMultiProductNotEnabledAction;", "Lcom/disney/wdpro/ma/orion/ui/navigation/purchase/genie_plus/v2/OrionGeniePlusV2PurchaseNavigationScreenAction$GeniePlusProductSelectedAction;", "Lcom/disney/wdpro/ma/orion/ui/navigation/purchase/genie_plus/v2/OrionGeniePlusV2PurchaseNavigationScreenAction$GeniePlusV2Intro;", "Lcom/disney/wdpro/ma/orion/ui/navigation/purchase/genie_plus/v2/OrionGeniePlusV2PurchaseNavigationScreenAction$PartyConfirmedAction;", "Lcom/disney/wdpro/ma/orion/ui/navigation/purchase/genie_plus/v2/OrionGeniePlusV2PurchaseNavigationScreenAction$StartOverAction;", "Lcom/disney/wdpro/ma/orion/ui/navigation/purchase/genie_plus/v2/OrionGeniePlusV2PurchaseNavigationScreenAction$UserIsIneligibleAction;", "Lcom/disney/wdpro/ma/orion/ui/navigation/purchase/genie_plus/v2/OrionGeniePlusV2PurchaseNavigationScreenAction$ViewedIntroAction;", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public abstract class OrionGeniePlusV2PurchaseNavigationScreenAction implements ScreenAction, Parcelable {
    public static final int $stable = 0;

    @Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0012\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B;\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00030\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\t\u001a\u00020\n¢\u0006\u0004\b\u000b\u0010\fJ\u000b\u0010\u0016\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0017\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00030\u0007HÆ\u0003J\u000b\u0010\u0019\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u001a\u001a\u00020\nHÆ\u0003JG\u0010\u001b\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00030\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\t\u001a\u00020\nHÆ\u0001J\u0006\u0010\u001c\u001a\u00020\u001dJ\u0013\u0010\u001e\u001a\u00020\n2\b\u0010\u001f\u001a\u0004\u0018\u00010 HÖ\u0003J\t\u0010!\u001a\u00020\u001dHÖ\u0001J\t\u0010\"\u001a\u00020\u0003HÖ\u0001J\u0016\u0010#\u001a\u00020$2\u0006\u0010%\u001a\u00020&2\u0006\u0010'\u001a\u00020\u001dR\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00030\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u000eR\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015¨\u0006("}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/navigation/purchase/genie_plus/v2/OrionGeniePlusV2PurchaseNavigationScreenAction$AddAnotherNonDayPriorAction;", "Lcom/disney/wdpro/ma/orion/ui/navigation/purchase/genie_plus/v2/OrionGeniePlusV2PurchaseNavigationScreenAction;", OrionDeepLinkConstants.ORDER_ID_KEY, "", "date", "Ljava/time/LocalDate;", "onboardedIds", "", OrionDeepLinkConstants.COMPLETION_DEEP_LINK_KEY, "cameFromIntroScreen", "", "<init>", "(Ljava/lang/String;Ljava/time/LocalDate;Ljava/util/List;Ljava/lang/String;Z)V", "getOrderId", "()Ljava/lang/String;", "getDate", "()Ljava/time/LocalDate;", "getOnboardedIds", "()Ljava/util/List;", "getCompletionDeepLink", "getCameFromIntroScreen", "()Z", "component1", "component2", "component3", "component4", "component5", "copy", "describeContents", "", "equals", "other", "", "hashCode", "toString", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class AddAnotherNonDayPriorAction extends OrionGeniePlusV2PurchaseNavigationScreenAction {
        public static final int $stable = 8;

        @NotNull
        public static final Parcelable.Creator<AddAnotherNonDayPriorAction> CREATOR = new Creator();
        private final boolean cameFromIntroScreen;

        @Nullable
        private final String completionDeepLink;

        @Nullable
        private final LocalDate date;

        @NotNull
        private final List<String> onboardedIds;

        @Nullable
        private final String orderId;

        @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
        public static final class Creator implements Parcelable.Creator<AddAnotherNonDayPriorAction> {
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final AddAnotherNonDayPriorAction createFromParcel(Parcel parcel) {
                Intrinsics.checkNotNullParameter(parcel, "parcel");
                return new AddAnotherNonDayPriorAction(parcel.readString(), (LocalDate) parcel.readSerializable(), parcel.createStringArrayList(), parcel.readString(), parcel.readInt() != 0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final AddAnotherNonDayPriorAction[] newArray(int i) {
                return new AddAnotherNonDayPriorAction[i];
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AddAnotherNonDayPriorAction(@Nullable String str, @Nullable LocalDate localDate, @NotNull List<String> list, @Nullable String str2, boolean z) {
            super(null);
            Intrinsics.checkNotNullParameter(list, "onboardedIds");
            this.orderId = str;
            this.date = localDate;
            this.onboardedIds = list;
            this.completionDeepLink = str2;
            this.cameFromIntroScreen = z;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ AddAnotherNonDayPriorAction copy$default(AddAnotherNonDayPriorAction addAnotherNonDayPriorAction, String str, LocalDate localDate, List list, String str2, boolean z, int i, Object obj) {
            if ((i & 1) != 0) {
                str = addAnotherNonDayPriorAction.orderId;
            }
            if ((i & 2) != 0) {
                localDate = addAnotherNonDayPriorAction.date;
            }
            if ((i & 4) != 0) {
                list = addAnotherNonDayPriorAction.onboardedIds;
            }
            if ((i & 8) != 0) {
                str2 = addAnotherNonDayPriorAction.completionDeepLink;
            }
            if ((i & 16) != 0) {
                z = addAnotherNonDayPriorAction.cameFromIntroScreen;
            }
            boolean z2 = z;
            List list2 = list;
            return addAnotherNonDayPriorAction.copy(str, localDate, list2, str2, z2);
        }

        @Nullable
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getOrderId() {
            return this.orderId;
        }

        @Nullable
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final LocalDate getDate() {
            return this.date;
        }

        @NotNull
        public final List<String> component3() {
            return this.onboardedIds;
        }

        @Nullable
        /* JADX INFO: renamed from: component4, reason: from getter */
        public final String getCompletionDeepLink() {
            return this.completionDeepLink;
        }

        /* JADX INFO: renamed from: component5, reason: from getter */
        public final boolean getCameFromIntroScreen() {
            return this.cameFromIntroScreen;
        }

        @NotNull
        public final AddAnotherNonDayPriorAction copy(@Nullable String orderId, @Nullable LocalDate date, @NotNull List<String> onboardedIds, @Nullable String completionDeepLink, boolean cameFromIntroScreen) {
            Intrinsics.checkNotNullParameter(onboardedIds, "onboardedIds");
            return new AddAnotherNonDayPriorAction(orderId, date, onboardedIds, completionDeepLink, cameFromIntroScreen);
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof AddAnotherNonDayPriorAction)) {
                return false;
            }
            AddAnotherNonDayPriorAction addAnotherNonDayPriorAction = (AddAnotherNonDayPriorAction) other;
            return Intrinsics.areEqual(this.orderId, addAnotherNonDayPriorAction.orderId) && Intrinsics.areEqual(this.date, addAnotherNonDayPriorAction.date) && Intrinsics.areEqual(this.onboardedIds, addAnotherNonDayPriorAction.onboardedIds) && Intrinsics.areEqual(this.completionDeepLink, addAnotherNonDayPriorAction.completionDeepLink) && this.cameFromIntroScreen == addAnotherNonDayPriorAction.cameFromIntroScreen;
        }

        public final boolean getCameFromIntroScreen() {
            return this.cameFromIntroScreen;
        }

        @Nullable
        public final String getCompletionDeepLink() {
            return this.completionDeepLink;
        }

        @Nullable
        public final LocalDate getDate() {
            return this.date;
        }

        @NotNull
        public final List<String> getOnboardedIds() {
            return this.onboardedIds;
        }

        @Nullable
        public final String getOrderId() {
            return this.orderId;
        }

        public int hashCode() {
            String str = this.orderId;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            LocalDate localDate = this.date;
            int iHashCode2 = (((iHashCode + (localDate == null ? 0 : localDate.hashCode())) * 31) + this.onboardedIds.hashCode()) * 31;
            String str2 = this.completionDeepLink;
            return ((iHashCode2 + (str2 != null ? str2.hashCode() : 0)) * 31) + Boolean.hashCode(this.cameFromIntroScreen);
        }

        @NotNull
        public String toString() {
            return "AddAnotherNonDayPriorAction(orderId=" + this.orderId + ", date=" + this.date + ", onboardedIds=" + this.onboardedIds + ", completionDeepLink=" + this.completionDeepLink + ", cameFromIntroScreen=" + this.cameFromIntroScreen + ")";
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(@NotNull Parcel dest, int flags) {
            Intrinsics.checkNotNullParameter(dest, "dest");
            dest.writeString(this.orderId);
            dest.writeSerializable(this.date);
            dest.writeStringList(this.onboardedIds);
            dest.writeString(this.completionDeepLink);
            dest.writeInt(this.cameFromIntroScreen ? 1 : 0);
        }
    }

    @Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\"\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0012\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B9\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\t\u001a\u00020\n¢\u0006\u0004\b\u000b\u0010\fJ\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0017\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00050\u0007HÆ\u0003J\u000b\u0010\u0019\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\t\u0010\u001a\u001a\u00020\nHÆ\u0003JE\u0010\u001b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\t\u001a\u00020\nHÆ\u0001J\u0006\u0010\u001c\u001a\u00020\u001dJ\u0013\u0010\u001e\u001a\u00020\n2\b\u0010\u001f\u001a\u0004\u0018\u00010 HÖ\u0003J\t\u0010!\u001a\u00020\u001dHÖ\u0001J\t\u0010\"\u001a\u00020\u0005HÖ\u0001J\u0016\u0010#\u001a\u00020$2\u0006\u0010%\u001a\u00020&2\u0006\u0010'\u001a\u00020\u001dR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0010R\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015¨\u0006("}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/navigation/purchase/genie_plus/v2/OrionGeniePlusV2PurchaseNavigationScreenAction$ContinueWithMultiProductEnabledAction;", "Lcom/disney/wdpro/ma/orion/ui/navigation/purchase/genie_plus/v2/OrionGeniePlusV2PurchaseNavigationScreenAction;", "geniePlusAvailability", "Lcom/disney/wdpro/ma/orion/domain/repositories/genieplus/model/OrionGeniePlusAvailability;", OrionDeepLinkConstants.ORDER_ID_KEY, "", "onboardedIds", "", OrionDeepLinkConstants.COMPLETION_DEEP_LINK_KEY, "cameFromIntroScreen", "", "<init>", "(Lcom/disney/wdpro/ma/orion/domain/repositories/genieplus/model/OrionGeniePlusAvailability;Ljava/lang/String;Ljava/util/Set;Ljava/lang/String;Z)V", "getGeniePlusAvailability", "()Lcom/disney/wdpro/ma/orion/domain/repositories/genieplus/model/OrionGeniePlusAvailability;", "getOrderId", "()Ljava/lang/String;", "getOnboardedIds", "()Ljava/util/Set;", "getCompletionDeepLink", "getCameFromIntroScreen", "()Z", "component1", "component2", "component3", "component4", "component5", "copy", "describeContents", "", "equals", "other", "", "hashCode", "toString", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class ContinueWithMultiProductEnabledAction extends OrionGeniePlusV2PurchaseNavigationScreenAction {
        public static final int $stable = 8;

        @NotNull
        public static final Parcelable.Creator<ContinueWithMultiProductEnabledAction> CREATOR = new Creator();
        private final boolean cameFromIntroScreen;

        @Nullable
        private final String completionDeepLink;

        @NotNull
        private final OrionGeniePlusAvailability geniePlusAvailability;

        @NotNull
        private final Set<String> onboardedIds;

        @Nullable
        private final String orderId;

        @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
        public static final class Creator implements Parcelable.Creator<ContinueWithMultiProductEnabledAction> {
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final ContinueWithMultiProductEnabledAction createFromParcel(Parcel parcel) {
                Intrinsics.checkNotNullParameter(parcel, "parcel");
                OrionGeniePlusAvailability parcelable = parcel.readParcelable(ContinueWithMultiProductEnabledAction.class.getClassLoader());
                String string = parcel.readString();
                int i = parcel.readInt();
                LinkedHashSet linkedHashSet = new LinkedHashSet(i);
                for (int i2 = 0; i2 != i; i2++) {
                    linkedHashSet.add(parcel.readString());
                }
                return new ContinueWithMultiProductEnabledAction(parcelable, string, linkedHashSet, parcel.readString(), parcel.readInt() != 0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final ContinueWithMultiProductEnabledAction[] newArray(int i) {
                return new ContinueWithMultiProductEnabledAction[i];
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ContinueWithMultiProductEnabledAction(@NotNull OrionGeniePlusAvailability orionGeniePlusAvailability, @Nullable String str, @NotNull Set<String> set, @Nullable String str2, boolean z) {
            super(null);
            Intrinsics.checkNotNullParameter(orionGeniePlusAvailability, "geniePlusAvailability");
            Intrinsics.checkNotNullParameter(set, "onboardedIds");
            this.geniePlusAvailability = orionGeniePlusAvailability;
            this.orderId = str;
            this.onboardedIds = set;
            this.completionDeepLink = str2;
            this.cameFromIntroScreen = z;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ ContinueWithMultiProductEnabledAction copy$default(ContinueWithMultiProductEnabledAction continueWithMultiProductEnabledAction, OrionGeniePlusAvailability orionGeniePlusAvailability, String str, Set set, String str2, boolean z, int i, Object obj) {
            if ((i & 1) != 0) {
                orionGeniePlusAvailability = continueWithMultiProductEnabledAction.geniePlusAvailability;
            }
            if ((i & 2) != 0) {
                str = continueWithMultiProductEnabledAction.orderId;
            }
            if ((i & 4) != 0) {
                set = continueWithMultiProductEnabledAction.onboardedIds;
            }
            if ((i & 8) != 0) {
                str2 = continueWithMultiProductEnabledAction.completionDeepLink;
            }
            if ((i & 16) != 0) {
                z = continueWithMultiProductEnabledAction.cameFromIntroScreen;
            }
            boolean z2 = z;
            Set set2 = set;
            return continueWithMultiProductEnabledAction.copy(orionGeniePlusAvailability, str, set2, str2, z2);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final OrionGeniePlusAvailability getGeniePlusAvailability() {
            return this.geniePlusAvailability;
        }

        @Nullable
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getOrderId() {
            return this.orderId;
        }

        @NotNull
        public final Set<String> component3() {
            return this.onboardedIds;
        }

        @Nullable
        /* JADX INFO: renamed from: component4, reason: from getter */
        public final String getCompletionDeepLink() {
            return this.completionDeepLink;
        }

        /* JADX INFO: renamed from: component5, reason: from getter */
        public final boolean getCameFromIntroScreen() {
            return this.cameFromIntroScreen;
        }

        @NotNull
        public final ContinueWithMultiProductEnabledAction copy(@NotNull OrionGeniePlusAvailability geniePlusAvailability, @Nullable String orderId, @NotNull Set<String> onboardedIds, @Nullable String completionDeepLink, boolean cameFromIntroScreen) {
            Intrinsics.checkNotNullParameter(geniePlusAvailability, "geniePlusAvailability");
            Intrinsics.checkNotNullParameter(onboardedIds, "onboardedIds");
            return new ContinueWithMultiProductEnabledAction(geniePlusAvailability, orderId, onboardedIds, completionDeepLink, cameFromIntroScreen);
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ContinueWithMultiProductEnabledAction)) {
                return false;
            }
            ContinueWithMultiProductEnabledAction continueWithMultiProductEnabledAction = (ContinueWithMultiProductEnabledAction) other;
            return Intrinsics.areEqual(this.geniePlusAvailability, continueWithMultiProductEnabledAction.geniePlusAvailability) && Intrinsics.areEqual(this.orderId, continueWithMultiProductEnabledAction.orderId) && Intrinsics.areEqual(this.onboardedIds, continueWithMultiProductEnabledAction.onboardedIds) && Intrinsics.areEqual(this.completionDeepLink, continueWithMultiProductEnabledAction.completionDeepLink) && this.cameFromIntroScreen == continueWithMultiProductEnabledAction.cameFromIntroScreen;
        }

        public final boolean getCameFromIntroScreen() {
            return this.cameFromIntroScreen;
        }

        @Nullable
        public final String getCompletionDeepLink() {
            return this.completionDeepLink;
        }

        @NotNull
        public final OrionGeniePlusAvailability getGeniePlusAvailability() {
            return this.geniePlusAvailability;
        }

        @NotNull
        public final Set<String> getOnboardedIds() {
            return this.onboardedIds;
        }

        @Nullable
        public final String getOrderId() {
            return this.orderId;
        }

        public int hashCode() {
            int iHashCode = this.geniePlusAvailability.hashCode() * 31;
            String str = this.orderId;
            int iHashCode2 = (((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.onboardedIds.hashCode()) * 31;
            String str2 = this.completionDeepLink;
            return ((iHashCode2 + (str2 != null ? str2.hashCode() : 0)) * 31) + Boolean.hashCode(this.cameFromIntroScreen);
        }

        @NotNull
        public String toString() {
            return "ContinueWithMultiProductEnabledAction(geniePlusAvailability=" + this.geniePlusAvailability + ", orderId=" + this.orderId + ", onboardedIds=" + this.onboardedIds + ", completionDeepLink=" + this.completionDeepLink + ", cameFromIntroScreen=" + this.cameFromIntroScreen + ")";
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(@NotNull Parcel dest, int flags) {
            Intrinsics.checkNotNullParameter(dest, "dest");
            dest.writeParcelable(this.geniePlusAvailability, flags);
            dest.writeString(this.orderId);
            Set<String> set = this.onboardedIds;
            dest.writeInt(set.size());
            Iterator<String> it = set.iterator();
            while (it.hasNext()) {
                dest.writeString(it.next());
            }
            dest.writeString(this.completionDeepLink);
            dest.writeInt(this.cameFromIntroScreen ? 1 : 0);
        }
    }

    @Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\"\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0017\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001BI\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00030\u0006\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\u0003¢\u0006\u0004\b\r\u0010\u000eJ\t\u0010\u001a\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u001b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00030\u0006HÆ\u0003J\u000b\u0010\u001d\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u001e\u001a\u00020\tHÆ\u0003J\t\u0010\u001f\u001a\u00020\u000bHÆ\u0003J\t\u0010 \u001a\u00020\u0003HÆ\u0003JY\u0010!\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00030\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u000b2\b\b\u0002\u0010\f\u001a\u00020\u0003HÆ\u0001J\u0006\u0010\"\u001a\u00020#J\u0013\u0010$\u001a\u00020\u000b2\b\u0010%\u001a\u0004\u0018\u00010&HÖ\u0003J\t\u0010'\u001a\u00020#HÖ\u0001J\t\u0010(\u001a\u00020\u0003HÖ\u0001J\u0016\u0010)\u001a\u00020*2\u0006\u0010+\u001a\u00020,2\u0006\u0010-\u001a\u00020#R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0010R\u0017\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00030\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0010R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0011\u0010\f\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0010¨\u0006."}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/navigation/purchase/genie_plus/v2/OrionGeniePlusV2PurchaseNavigationScreenAction$GeniePlusProductSelectedAction;", "Lcom/disney/wdpro/ma/orion/ui/navigation/purchase/genie_plus/v2/OrionGeniePlusV2PurchaseNavigationScreenAction;", "productId", "", OrionDeepLinkConstants.ORDER_ID_KEY, "onboardedIds", "", OrionDeepLinkConstants.COMPLETION_DEEP_LINK_KEY, "productHeaderDataRaw", "Lcom/disney/wdpro/ma/orion/ui/party/confirm/v2/navigation/ProductHeaderDataRaw;", "cameFromIntroScreen", "", "parkGuestPerPrice", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/Set;Ljava/lang/String;Lcom/disney/wdpro/ma/orion/ui/party/confirm/v2/navigation/ProductHeaderDataRaw;ZLjava/lang/String;)V", "getProductId", "()Ljava/lang/String;", "getOrderId", "getOnboardedIds", "()Ljava/util/Set;", "getCompletionDeepLink", "getProductHeaderDataRaw", "()Lcom/disney/wdpro/ma/orion/ui/party/confirm/v2/navigation/ProductHeaderDataRaw;", "getCameFromIntroScreen", "()Z", "getParkGuestPerPrice", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "describeContents", "", "equals", "other", "", "hashCode", "toString", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class GeniePlusProductSelectedAction extends OrionGeniePlusV2PurchaseNavigationScreenAction {
        public static final int $stable = 8;

        @NotNull
        public static final Parcelable.Creator<GeniePlusProductSelectedAction> CREATOR = new Creator();
        private final boolean cameFromIntroScreen;

        @Nullable
        private final String completionDeepLink;

        @NotNull
        private final Set<String> onboardedIds;

        @Nullable
        private final String orderId;

        @NotNull
        private final String parkGuestPerPrice;

        @NotNull
        private final ProductHeaderDataRaw productHeaderDataRaw;

        @NotNull
        private final String productId;

        @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
        public static final class Creator implements Parcelable.Creator<GeniePlusProductSelectedAction> {
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final GeniePlusProductSelectedAction createFromParcel(Parcel parcel) {
                Intrinsics.checkNotNullParameter(parcel, "parcel");
                String string = parcel.readString();
                String string2 = parcel.readString();
                int i = parcel.readInt();
                LinkedHashSet linkedHashSet = new LinkedHashSet(i);
                for (int i2 = 0; i2 != i; i2++) {
                    linkedHashSet.add(parcel.readString());
                }
                return new GeniePlusProductSelectedAction(string, string2, linkedHashSet, parcel.readString(), ProductHeaderDataRaw.CREATOR.createFromParcel(parcel), parcel.readInt() != 0, parcel.readString());
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final GeniePlusProductSelectedAction[] newArray(int i) {
                return new GeniePlusProductSelectedAction[i];
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public GeniePlusProductSelectedAction(@NotNull String str, @Nullable String str2, @NotNull Set<String> set, @Nullable String str3, @NotNull ProductHeaderDataRaw productHeaderDataRaw, boolean z, @NotNull String str4) {
            super(null);
            Intrinsics.checkNotNullParameter(str, "productId");
            Intrinsics.checkNotNullParameter(set, "onboardedIds");
            Intrinsics.checkNotNullParameter(productHeaderDataRaw, "productHeaderDataRaw");
            Intrinsics.checkNotNullParameter(str4, "parkGuestPerPrice");
            this.productId = str;
            this.orderId = str2;
            this.onboardedIds = set;
            this.completionDeepLink = str3;
            this.productHeaderDataRaw = productHeaderDataRaw;
            this.cameFromIntroScreen = z;
            this.parkGuestPerPrice = str4;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ GeniePlusProductSelectedAction copy$default(GeniePlusProductSelectedAction geniePlusProductSelectedAction, String str, String str2, Set set, String str3, ProductHeaderDataRaw productHeaderDataRaw, boolean z, String str4, int i, Object obj) {
            if ((i & 1) != 0) {
                str = geniePlusProductSelectedAction.productId;
            }
            if ((i & 2) != 0) {
                str2 = geniePlusProductSelectedAction.orderId;
            }
            if ((i & 4) != 0) {
                set = geniePlusProductSelectedAction.onboardedIds;
            }
            if ((i & 8) != 0) {
                str3 = geniePlusProductSelectedAction.completionDeepLink;
            }
            if ((i & 16) != 0) {
                productHeaderDataRaw = geniePlusProductSelectedAction.productHeaderDataRaw;
            }
            if ((i & 32) != 0) {
                z = geniePlusProductSelectedAction.cameFromIntroScreen;
            }
            if ((i & 64) != 0) {
                str4 = geniePlusProductSelectedAction.parkGuestPerPrice;
            }
            boolean z2 = z;
            String str5 = str4;
            ProductHeaderDataRaw productHeaderDataRaw2 = productHeaderDataRaw;
            Set set2 = set;
            return geniePlusProductSelectedAction.copy(str, str2, set2, str3, productHeaderDataRaw2, z2, str5);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getProductId() {
            return this.productId;
        }

        @Nullable
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getOrderId() {
            return this.orderId;
        }

        @NotNull
        public final Set<String> component3() {
            return this.onboardedIds;
        }

        @Nullable
        /* JADX INFO: renamed from: component4, reason: from getter */
        public final String getCompletionDeepLink() {
            return this.completionDeepLink;
        }

        @NotNull
        /* JADX INFO: renamed from: component5, reason: from getter */
        public final ProductHeaderDataRaw getProductHeaderDataRaw() {
            return this.productHeaderDataRaw;
        }

        /* JADX INFO: renamed from: component6, reason: from getter */
        public final boolean getCameFromIntroScreen() {
            return this.cameFromIntroScreen;
        }

        @NotNull
        /* JADX INFO: renamed from: component7, reason: from getter */
        public final String getParkGuestPerPrice() {
            return this.parkGuestPerPrice;
        }

        @NotNull
        public final GeniePlusProductSelectedAction copy(@NotNull String productId, @Nullable String orderId, @NotNull Set<String> onboardedIds, @Nullable String completionDeepLink, @NotNull ProductHeaderDataRaw productHeaderDataRaw, boolean cameFromIntroScreen, @NotNull String parkGuestPerPrice) {
            Intrinsics.checkNotNullParameter(productId, "productId");
            Intrinsics.checkNotNullParameter(onboardedIds, "onboardedIds");
            Intrinsics.checkNotNullParameter(productHeaderDataRaw, "productHeaderDataRaw");
            Intrinsics.checkNotNullParameter(parkGuestPerPrice, "parkGuestPerPrice");
            return new GeniePlusProductSelectedAction(productId, orderId, onboardedIds, completionDeepLink, productHeaderDataRaw, cameFromIntroScreen, parkGuestPerPrice);
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof GeniePlusProductSelectedAction)) {
                return false;
            }
            GeniePlusProductSelectedAction geniePlusProductSelectedAction = (GeniePlusProductSelectedAction) other;
            return Intrinsics.areEqual(this.productId, geniePlusProductSelectedAction.productId) && Intrinsics.areEqual(this.orderId, geniePlusProductSelectedAction.orderId) && Intrinsics.areEqual(this.onboardedIds, geniePlusProductSelectedAction.onboardedIds) && Intrinsics.areEqual(this.completionDeepLink, geniePlusProductSelectedAction.completionDeepLink) && Intrinsics.areEqual(this.productHeaderDataRaw, geniePlusProductSelectedAction.productHeaderDataRaw) && this.cameFromIntroScreen == geniePlusProductSelectedAction.cameFromIntroScreen && Intrinsics.areEqual(this.parkGuestPerPrice, geniePlusProductSelectedAction.parkGuestPerPrice);
        }

        public final boolean getCameFromIntroScreen() {
            return this.cameFromIntroScreen;
        }

        @Nullable
        public final String getCompletionDeepLink() {
            return this.completionDeepLink;
        }

        @NotNull
        public final Set<String> getOnboardedIds() {
            return this.onboardedIds;
        }

        @Nullable
        public final String getOrderId() {
            return this.orderId;
        }

        @NotNull
        public final String getParkGuestPerPrice() {
            return this.parkGuestPerPrice;
        }

        @NotNull
        public final ProductHeaderDataRaw getProductHeaderDataRaw() {
            return this.productHeaderDataRaw;
        }

        @NotNull
        public final String getProductId() {
            return this.productId;
        }

        public int hashCode() {
            int iHashCode = this.productId.hashCode() * 31;
            String str = this.orderId;
            int iHashCode2 = (((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.onboardedIds.hashCode()) * 31;
            String str2 = this.completionDeepLink;
            return ((((((iHashCode2 + (str2 != null ? str2.hashCode() : 0)) * 31) + this.productHeaderDataRaw.hashCode()) * 31) + Boolean.hashCode(this.cameFromIntroScreen)) * 31) + this.parkGuestPerPrice.hashCode();
        }

        @NotNull
        public String toString() {
            return "GeniePlusProductSelectedAction(productId=" + this.productId + ", orderId=" + this.orderId + ", onboardedIds=" + this.onboardedIds + ", completionDeepLink=" + this.completionDeepLink + ", productHeaderDataRaw=" + this.productHeaderDataRaw + ", cameFromIntroScreen=" + this.cameFromIntroScreen + ", parkGuestPerPrice=" + this.parkGuestPerPrice + ")";
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(@NotNull Parcel dest, int flags) {
            Intrinsics.checkNotNullParameter(dest, "dest");
            dest.writeString(this.productId);
            dest.writeString(this.orderId);
            Set<String> set = this.onboardedIds;
            dest.writeInt(set.size());
            Iterator<String> it = set.iterator();
            while (it.hasNext()) {
                dest.writeString(it.next());
            }
            dest.writeString(this.completionDeepLink);
            this.productHeaderDataRaw.writeToParcel(dest, flags);
            dest.writeInt(this.cameFromIntroScreen ? 1 : 0);
            dest.writeString(this.parkGuestPerPrice);
        }
    }

    @Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0017\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001BM\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00030\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\t\u001a\u00020\n\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\b\u0010\f\u001a\u0004\u0018\u00010\r¢\u0006\u0004\b\u000e\u0010\u000fJ\u000b\u0010\u001c\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001d\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00030\u0007HÆ\u0003J\u000b\u0010\u001f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010 \u001a\u00020\nHÆ\u0003J\t\u0010!\u001a\u00020\nHÆ\u0003J\u000b\u0010\"\u001a\u0004\u0018\u00010\rHÆ\u0003J]\u0010#\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00030\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\t\u001a\u00020\n2\b\b\u0002\u0010\u000b\u001a\u00020\n2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\rHÆ\u0001J\u0006\u0010$\u001a\u00020%J\u0013\u0010&\u001a\u00020\n2\b\u0010'\u001a\u0004\u0018\u00010(HÖ\u0003J\t\u0010)\u001a\u00020%HÖ\u0001J\t\u0010*\u001a\u00020\u0003HÖ\u0001J\u0016\u0010+\u001a\u00020,2\u0006\u0010-\u001a\u00020.2\u0006\u0010/\u001a\u00020%R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00030\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0011R\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0011\u0010\u000b\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0018R\u0013\u0010\f\u001a\u0004\u0018\u00010\r¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001b¨\u00060"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/navigation/purchase/genie_plus/v2/OrionGeniePlusV2PurchaseNavigationScreenAction$GeniePlusV2Intro;", "Lcom/disney/wdpro/ma/orion/ui/navigation/purchase/genie_plus/v2/OrionGeniePlusV2PurchaseNavigationScreenAction;", OrionDeepLinkConstants.ORDER_ID_KEY, "", "date", "Ljava/time/LocalDate;", "onboardedIds", "", OrionDeepLinkConstants.COMPLETION_DEEP_LINK_KEY, OrionDeepLinkConstants.SHOW_CLOSE_ICON_KEY, "", OrionDeepLinkConstants.COLLAPSE_INFO_SECTION_KEY, "flexBookingFlowConfig", "Lcom/disney/wdpro/ma/orion/ui/booking/flex/OrionFlexBookingFlowConfig;", "<init>", "(Ljava/lang/String;Ljava/time/LocalDate;Ljava/util/List;Ljava/lang/String;ZZLcom/disney/wdpro/ma/orion/ui/booking/flex/OrionFlexBookingFlowConfig;)V", "getOrderId", "()Ljava/lang/String;", "getDate", "()Ljava/time/LocalDate;", "getOnboardedIds", "()Ljava/util/List;", "getCompletionDeepLink", "getShowCloseIcon", "()Z", "getCollapseInfoSection", "getFlexBookingFlowConfig", "()Lcom/disney/wdpro/ma/orion/ui/booking/flex/OrionFlexBookingFlowConfig;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "describeContents", "", "equals", "other", "", "hashCode", "toString", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class GeniePlusV2Intro extends OrionGeniePlusV2PurchaseNavigationScreenAction {
        public static final int $stable = 8;

        @NotNull
        public static final Parcelable.Creator<GeniePlusV2Intro> CREATOR = new Creator();
        private final boolean collapseInfoSection;

        @Nullable
        private final String completionDeepLink;

        @Nullable
        private final LocalDate date;

        @Nullable
        private final OrionFlexBookingFlowConfig flexBookingFlowConfig;

        @NotNull
        private final List<String> onboardedIds;

        @Nullable
        private final String orderId;
        private final boolean showCloseIcon;

        @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
        public static final class Creator implements Parcelable.Creator<GeniePlusV2Intro> {
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final GeniePlusV2Intro createFromParcel(Parcel parcel) {
                Intrinsics.checkNotNullParameter(parcel, "parcel");
                String string = parcel.readString();
                LocalDate localDate = (LocalDate) parcel.readSerializable();
                ArrayList<String> arrayListCreateStringArrayList = parcel.createStringArrayList();
                String string2 = parcel.readString();
                boolean z = false;
                if (parcel.readInt() != 0) {
                    z = true;
                }
                return new GeniePlusV2Intro(string, localDate, arrayListCreateStringArrayList, string2, z, parcel.readInt() != 0, parcel.readInt() == 0 ? null : OrionFlexBookingFlowConfig.CREATOR.createFromParcel(parcel));
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final GeniePlusV2Intro[] newArray(int i) {
                return new GeniePlusV2Intro[i];
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public GeniePlusV2Intro(@Nullable String str, @Nullable LocalDate localDate, @NotNull List<String> list, @Nullable String str2, boolean z, boolean z2, @Nullable OrionFlexBookingFlowConfig orionFlexBookingFlowConfig) {
            super(null);
            Intrinsics.checkNotNullParameter(list, "onboardedIds");
            this.orderId = str;
            this.date = localDate;
            this.onboardedIds = list;
            this.completionDeepLink = str2;
            this.showCloseIcon = z;
            this.collapseInfoSection = z2;
            this.flexBookingFlowConfig = orionFlexBookingFlowConfig;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ GeniePlusV2Intro copy$default(GeniePlusV2Intro geniePlusV2Intro, String str, LocalDate localDate, List list, String str2, boolean z, boolean z2, OrionFlexBookingFlowConfig orionFlexBookingFlowConfig, int i, Object obj) {
            if ((i & 1) != 0) {
                str = geniePlusV2Intro.orderId;
            }
            if ((i & 2) != 0) {
                localDate = geniePlusV2Intro.date;
            }
            if ((i & 4) != 0) {
                list = geniePlusV2Intro.onboardedIds;
            }
            if ((i & 8) != 0) {
                str2 = geniePlusV2Intro.completionDeepLink;
            }
            if ((i & 16) != 0) {
                z = geniePlusV2Intro.showCloseIcon;
            }
            if ((i & 32) != 0) {
                z2 = geniePlusV2Intro.collapseInfoSection;
            }
            if ((i & 64) != 0) {
                orionFlexBookingFlowConfig = geniePlusV2Intro.flexBookingFlowConfig;
            }
            boolean z3 = z2;
            OrionFlexBookingFlowConfig orionFlexBookingFlowConfig2 = orionFlexBookingFlowConfig;
            boolean z4 = z;
            List list2 = list;
            return geniePlusV2Intro.copy(str, localDate, list2, str2, z4, z3, orionFlexBookingFlowConfig2);
        }

        @Nullable
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getOrderId() {
            return this.orderId;
        }

        @Nullable
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final LocalDate getDate() {
            return this.date;
        }

        @NotNull
        public final List<String> component3() {
            return this.onboardedIds;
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

        /* JADX INFO: renamed from: component6, reason: from getter */
        public final boolean getCollapseInfoSection() {
            return this.collapseInfoSection;
        }

        @Nullable
        /* JADX INFO: renamed from: component7, reason: from getter */
        public final OrionFlexBookingFlowConfig getFlexBookingFlowConfig() {
            return this.flexBookingFlowConfig;
        }

        @NotNull
        public final GeniePlusV2Intro copy(@Nullable String orderId, @Nullable LocalDate date, @NotNull List<String> onboardedIds, @Nullable String completionDeepLink, boolean showCloseIcon, boolean collapseInfoSection, @Nullable OrionFlexBookingFlowConfig flexBookingFlowConfig) {
            Intrinsics.checkNotNullParameter(onboardedIds, "onboardedIds");
            return new GeniePlusV2Intro(orderId, date, onboardedIds, completionDeepLink, showCloseIcon, collapseInfoSection, flexBookingFlowConfig);
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof GeniePlusV2Intro)) {
                return false;
            }
            GeniePlusV2Intro geniePlusV2Intro = (GeniePlusV2Intro) other;
            return Intrinsics.areEqual(this.orderId, geniePlusV2Intro.orderId) && Intrinsics.areEqual(this.date, geniePlusV2Intro.date) && Intrinsics.areEqual(this.onboardedIds, geniePlusV2Intro.onboardedIds) && Intrinsics.areEqual(this.completionDeepLink, geniePlusV2Intro.completionDeepLink) && this.showCloseIcon == geniePlusV2Intro.showCloseIcon && this.collapseInfoSection == geniePlusV2Intro.collapseInfoSection && Intrinsics.areEqual(this.flexBookingFlowConfig, geniePlusV2Intro.flexBookingFlowConfig);
        }

        public final boolean getCollapseInfoSection() {
            return this.collapseInfoSection;
        }

        @Nullable
        public final String getCompletionDeepLink() {
            return this.completionDeepLink;
        }

        @Nullable
        public final LocalDate getDate() {
            return this.date;
        }

        @Nullable
        public final OrionFlexBookingFlowConfig getFlexBookingFlowConfig() {
            return this.flexBookingFlowConfig;
        }

        @NotNull
        public final List<String> getOnboardedIds() {
            return this.onboardedIds;
        }

        @Nullable
        public final String getOrderId() {
            return this.orderId;
        }

        public final boolean getShowCloseIcon() {
            return this.showCloseIcon;
        }

        public int hashCode() {
            String str = this.orderId;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            LocalDate localDate = this.date;
            int iHashCode2 = (((iHashCode + (localDate == null ? 0 : localDate.hashCode())) * 31) + this.onboardedIds.hashCode()) * 31;
            String str2 = this.completionDeepLink;
            int iHashCode3 = (((((iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31) + Boolean.hashCode(this.showCloseIcon)) * 31) + Boolean.hashCode(this.collapseInfoSection)) * 31;
            OrionFlexBookingFlowConfig orionFlexBookingFlowConfig = this.flexBookingFlowConfig;
            return iHashCode3 + (orionFlexBookingFlowConfig != null ? orionFlexBookingFlowConfig.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "GeniePlusV2Intro(orderId=" + this.orderId + ", date=" + this.date + ", onboardedIds=" + this.onboardedIds + ", completionDeepLink=" + this.completionDeepLink + ", showCloseIcon=" + this.showCloseIcon + ", collapseInfoSection=" + this.collapseInfoSection + ", flexBookingFlowConfig=" + this.flexBookingFlowConfig + ")";
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(@NotNull Parcel dest, int flags) {
            Intrinsics.checkNotNullParameter(dest, "dest");
            dest.writeString(this.orderId);
            dest.writeSerializable(this.date);
            dest.writeStringList(this.onboardedIds);
            dest.writeString(this.completionDeepLink);
            dest.writeInt(this.showCloseIcon ? 1 : 0);
            dest.writeInt(this.collapseInfoSection ? 1 : 0);
            OrionFlexBookingFlowConfig orionFlexBookingFlowConfig = this.flexBookingFlowConfig;
            if (orionFlexBookingFlowConfig == null) {
                dest.writeInt(0);
            } else {
                dest.writeInt(1);
                orionFlexBookingFlowConfig.writeToParcel(dest, flags);
            }
        }
    }

    @Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\"\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B'\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0007HÆ\u0003J/\u0010\u0013\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0007HÆ\u0001J\u0006\u0010\u0014\u001a\u00020\u0015J\u0013\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0019HÖ\u0003J\t\u0010\u001a\u001a\u00020\u0015HÖ\u0001J\t\u0010\u001b\u001a\u00020\u0003HÖ\u0001J\u0016\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020\u0015R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006!"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/navigation/purchase/genie_plus/v2/OrionGeniePlusV2PurchaseNavigationScreenAction$StartOverAction;", "Lcom/disney/wdpro/ma/orion/ui/navigation/purchase/genie_plus/v2/OrionGeniePlusV2PurchaseNavigationScreenAction;", OrionDeepLinkConstants.COMPLETION_DEEP_LINK_KEY, "", "onboardedIds", "", OrionDeepLinkConstants.DATE_TO_SELECT_KEY, "Ljava/time/LocalDate;", "<init>", "(Ljava/lang/String;Ljava/util/Set;Ljava/time/LocalDate;)V", "getCompletionDeepLink", "()Ljava/lang/String;", "getOnboardedIds", "()Ljava/util/Set;", "getDateToSelect", "()Ljava/time/LocalDate;", "component1", "component2", "component3", "copy", "describeContents", "", "equals", "", "other", "", "hashCode", "toString", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class StartOverAction extends OrionGeniePlusV2PurchaseNavigationScreenAction {
        public static final int $stable = 8;

        @NotNull
        public static final Parcelable.Creator<StartOverAction> CREATOR = new Creator();

        @Nullable
        private final String completionDeepLink;

        @NotNull
        private final LocalDate dateToSelect;

        @NotNull
        private final Set<String> onboardedIds;

        @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
        public static final class Creator implements Parcelable.Creator<StartOverAction> {
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final StartOverAction createFromParcel(Parcel parcel) {
                Intrinsics.checkNotNullParameter(parcel, "parcel");
                String string = parcel.readString();
                int i = parcel.readInt();
                LinkedHashSet linkedHashSet = new LinkedHashSet(i);
                for (int i2 = 0; i2 != i; i2++) {
                    linkedHashSet.add(parcel.readString());
                }
                return new StartOverAction(string, linkedHashSet, (LocalDate) parcel.readSerializable());
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final StartOverAction[] newArray(int i) {
                return new StartOverAction[i];
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public StartOverAction(@Nullable String str, @NotNull Set<String> set, @NotNull LocalDate localDate) {
            super(null);
            Intrinsics.checkNotNullParameter(set, "onboardedIds");
            Intrinsics.checkNotNullParameter(localDate, OrionDeepLinkConstants.DATE_TO_SELECT_KEY);
            this.completionDeepLink = str;
            this.onboardedIds = set;
            this.dateToSelect = localDate;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ StartOverAction copy$default(StartOverAction startOverAction, String str, Set set, LocalDate localDate, int i, Object obj) {
            if ((i & 1) != 0) {
                str = startOverAction.completionDeepLink;
            }
            if ((i & 2) != 0) {
                set = startOverAction.onboardedIds;
            }
            if ((i & 4) != 0) {
                localDate = startOverAction.dateToSelect;
            }
            return startOverAction.copy(str, set, localDate);
        }

        @Nullable
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getCompletionDeepLink() {
            return this.completionDeepLink;
        }

        @NotNull
        public final Set<String> component2() {
            return this.onboardedIds;
        }

        @NotNull
        /* JADX INFO: renamed from: component3, reason: from getter */
        public final LocalDate getDateToSelect() {
            return this.dateToSelect;
        }

        @NotNull
        public final StartOverAction copy(@Nullable String completionDeepLink, @NotNull Set<String> onboardedIds, @NotNull LocalDate dateToSelect) {
            Intrinsics.checkNotNullParameter(onboardedIds, "onboardedIds");
            Intrinsics.checkNotNullParameter(dateToSelect, OrionDeepLinkConstants.DATE_TO_SELECT_KEY);
            return new StartOverAction(completionDeepLink, onboardedIds, dateToSelect);
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof StartOverAction)) {
                return false;
            }
            StartOverAction startOverAction = (StartOverAction) other;
            return Intrinsics.areEqual(this.completionDeepLink, startOverAction.completionDeepLink) && Intrinsics.areEqual(this.onboardedIds, startOverAction.onboardedIds) && Intrinsics.areEqual(this.dateToSelect, startOverAction.dateToSelect);
        }

        @Nullable
        public final String getCompletionDeepLink() {
            return this.completionDeepLink;
        }

        @NotNull
        public final LocalDate getDateToSelect() {
            return this.dateToSelect;
        }

        @NotNull
        public final Set<String> getOnboardedIds() {
            return this.onboardedIds;
        }

        public int hashCode() {
            String str = this.completionDeepLink;
            return ((((str == null ? 0 : str.hashCode()) * 31) + this.onboardedIds.hashCode()) * 31) + this.dateToSelect.hashCode();
        }

        @NotNull
        public String toString() {
            return "StartOverAction(completionDeepLink=" + this.completionDeepLink + ", onboardedIds=" + this.onboardedIds + ", dateToSelect=" + this.dateToSelect + ")";
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(@NotNull Parcel dest, int flags) {
            Intrinsics.checkNotNullParameter(dest, "dest");
            dest.writeString(this.completionDeepLink);
            Set<String> set = this.onboardedIds;
            dest.writeInt(set.size());
            Iterator<String> it = set.iterator();
            while (it.hasNext()) {
                dest.writeString(it.next());
            }
            dest.writeSerializable(this.dateToSelect);
        }
    }

    @Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B+\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J\u000f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J3\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0001J\u0006\u0010\u0013\u001a\u00020\u0014J\u0013\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0018HÖ\u0003J\t\u0010\u0019\u001a\u00020\u0014HÖ\u0001J\t\u0010\u001a\u001a\u00020\u001bHÖ\u0001J\u0016\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020\u0014R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0017\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\r¨\u0006!"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/navigation/purchase/genie_plus/v2/OrionGeniePlusV2PurchaseNavigationScreenAction$UserIsIneligibleAction;", "Lcom/disney/wdpro/ma/orion/ui/navigation/purchase/genie_plus/v2/OrionGeniePlusV2PurchaseNavigationScreenAction;", ServicesConstants.TYPE, "Lcom/disney/wdpro/ma/orion/domain/repositories/model/common/OrionUserEligibility$Type;", "eligibleGuests", "", "Lcom/disney/wdpro/ma/orion/ui/common/models/OrionGuestModel;", "ineligibleGuests", "<init>", "(Lcom/disney/wdpro/ma/orion/domain/repositories/model/common/OrionUserEligibility$Type;Ljava/util/Set;Ljava/util/Set;)V", "getType", "()Lcom/disney/wdpro/ma/orion/domain/repositories/model/common/OrionUserEligibility$Type;", "getEligibleGuests", "()Ljava/util/Set;", "getIneligibleGuests", "component1", "component2", "component3", "copy", "describeContents", "", "equals", "", "other", "", "hashCode", "toString", "", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class UserIsIneligibleAction extends OrionGeniePlusV2PurchaseNavigationScreenAction {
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

    @Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0012\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B;\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00030\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\t\u001a\u00020\n¢\u0006\u0004\b\u000b\u0010\fJ\u000b\u0010\u0016\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0017\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00030\u0007HÆ\u0003J\u000b\u0010\u0019\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u001a\u001a\u00020\nHÆ\u0003JG\u0010\u001b\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00030\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\t\u001a\u00020\nHÆ\u0001J\u0006\u0010\u001c\u001a\u00020\u001dJ\u0013\u0010\u001e\u001a\u00020\n2\b\u0010\u001f\u001a\u0004\u0018\u00010 HÖ\u0003J\t\u0010!\u001a\u00020\u001dHÖ\u0001J\t\u0010\"\u001a\u00020\u0003HÖ\u0001J\u0016\u0010#\u001a\u00020$2\u0006\u0010%\u001a\u00020&2\u0006\u0010'\u001a\u00020\u001dR\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00030\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u000eR\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015¨\u0006("}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/navigation/purchase/genie_plus/v2/OrionGeniePlusV2PurchaseNavigationScreenAction$ViewedIntroAction;", "Lcom/disney/wdpro/ma/orion/ui/navigation/purchase/genie_plus/v2/OrionGeniePlusV2PurchaseNavigationScreenAction;", OrionDeepLinkConstants.ORDER_ID_KEY, "", "date", "Ljava/time/LocalDate;", "onboardedIds", "", OrionDeepLinkConstants.COMPLETION_DEEP_LINK_KEY, "fromIntroScreen", "", "<init>", "(Ljava/lang/String;Ljava/time/LocalDate;Ljava/util/List;Ljava/lang/String;Z)V", "getOrderId", "()Ljava/lang/String;", "getDate", "()Ljava/time/LocalDate;", "getOnboardedIds", "()Ljava/util/List;", "getCompletionDeepLink", "getFromIntroScreen", "()Z", "component1", "component2", "component3", "component4", "component5", "copy", "describeContents", "", "equals", "other", "", "hashCode", "toString", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class ViewedIntroAction extends OrionGeniePlusV2PurchaseNavigationScreenAction {
        public static final int $stable = 8;

        @NotNull
        public static final Parcelable.Creator<ViewedIntroAction> CREATOR = new Creator();

        @Nullable
        private final String completionDeepLink;

        @Nullable
        private final LocalDate date;
        private final boolean fromIntroScreen;

        @NotNull
        private final List<String> onboardedIds;

        @Nullable
        private final String orderId;

        @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
        public static final class Creator implements Parcelable.Creator<ViewedIntroAction> {
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final ViewedIntroAction createFromParcel(Parcel parcel) {
                Intrinsics.checkNotNullParameter(parcel, "parcel");
                return new ViewedIntroAction(parcel.readString(), (LocalDate) parcel.readSerializable(), parcel.createStringArrayList(), parcel.readString(), parcel.readInt() != 0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final ViewedIntroAction[] newArray(int i) {
                return new ViewedIntroAction[i];
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ViewedIntroAction(@Nullable String str, @Nullable LocalDate localDate, @NotNull List<String> list, @Nullable String str2, boolean z) {
            super(null);
            Intrinsics.checkNotNullParameter(list, "onboardedIds");
            this.orderId = str;
            this.date = localDate;
            this.onboardedIds = list;
            this.completionDeepLink = str2;
            this.fromIntroScreen = z;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ ViewedIntroAction copy$default(ViewedIntroAction viewedIntroAction, String str, LocalDate localDate, List list, String str2, boolean z, int i, Object obj) {
            if ((i & 1) != 0) {
                str = viewedIntroAction.orderId;
            }
            if ((i & 2) != 0) {
                localDate = viewedIntroAction.date;
            }
            if ((i & 4) != 0) {
                list = viewedIntroAction.onboardedIds;
            }
            if ((i & 8) != 0) {
                str2 = viewedIntroAction.completionDeepLink;
            }
            if ((i & 16) != 0) {
                z = viewedIntroAction.fromIntroScreen;
            }
            boolean z2 = z;
            List list2 = list;
            return viewedIntroAction.copy(str, localDate, list2, str2, z2);
        }

        @Nullable
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getOrderId() {
            return this.orderId;
        }

        @Nullable
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final LocalDate getDate() {
            return this.date;
        }

        @NotNull
        public final List<String> component3() {
            return this.onboardedIds;
        }

        @Nullable
        /* JADX INFO: renamed from: component4, reason: from getter */
        public final String getCompletionDeepLink() {
            return this.completionDeepLink;
        }

        /* JADX INFO: renamed from: component5, reason: from getter */
        public final boolean getFromIntroScreen() {
            return this.fromIntroScreen;
        }

        @NotNull
        public final ViewedIntroAction copy(@Nullable String orderId, @Nullable LocalDate date, @NotNull List<String> onboardedIds, @Nullable String completionDeepLink, boolean fromIntroScreen) {
            Intrinsics.checkNotNullParameter(onboardedIds, "onboardedIds");
            return new ViewedIntroAction(orderId, date, onboardedIds, completionDeepLink, fromIntroScreen);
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
            return Intrinsics.areEqual(this.orderId, viewedIntroAction.orderId) && Intrinsics.areEqual(this.date, viewedIntroAction.date) && Intrinsics.areEqual(this.onboardedIds, viewedIntroAction.onboardedIds) && Intrinsics.areEqual(this.completionDeepLink, viewedIntroAction.completionDeepLink) && this.fromIntroScreen == viewedIntroAction.fromIntroScreen;
        }

        @Nullable
        public final String getCompletionDeepLink() {
            return this.completionDeepLink;
        }

        @Nullable
        public final LocalDate getDate() {
            return this.date;
        }

        public final boolean getFromIntroScreen() {
            return this.fromIntroScreen;
        }

        @NotNull
        public final List<String> getOnboardedIds() {
            return this.onboardedIds;
        }

        @Nullable
        public final String getOrderId() {
            return this.orderId;
        }

        public int hashCode() {
            String str = this.orderId;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            LocalDate localDate = this.date;
            int iHashCode2 = (((iHashCode + (localDate == null ? 0 : localDate.hashCode())) * 31) + this.onboardedIds.hashCode()) * 31;
            String str2 = this.completionDeepLink;
            return ((iHashCode2 + (str2 != null ? str2.hashCode() : 0)) * 31) + Boolean.hashCode(this.fromIntroScreen);
        }

        @NotNull
        public String toString() {
            return "ViewedIntroAction(orderId=" + this.orderId + ", date=" + this.date + ", onboardedIds=" + this.onboardedIds + ", completionDeepLink=" + this.completionDeepLink + ", fromIntroScreen=" + this.fromIntroScreen + ")";
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(@NotNull Parcel dest, int flags) {
            Intrinsics.checkNotNullParameter(dest, "dest");
            dest.writeString(this.orderId);
            dest.writeSerializable(this.date);
            dest.writeStringList(this.onboardedIds);
            dest.writeString(this.completionDeepLink);
            dest.writeInt(this.fromIntroScreen ? 1 : 0);
        }
    }

    public /* synthetic */ OrionGeniePlusV2PurchaseNavigationScreenAction(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    private OrionGeniePlusV2PurchaseNavigationScreenAction() {
    }

    @Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\"\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0017\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001BK\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00030\u0006\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\b\b\u0002\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\t\u0010\u001a\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u001b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00030\u0006HÆ\u0003J\u000b\u0010\u001d\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u001e\u001a\u00020\tHÆ\u0003J\t\u0010\u001f\u001a\u00020\u000bHÆ\u0003J\t\u0010 \u001a\u00020\u000bHÆ\u0003JY\u0010!\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00030\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u000b2\b\b\u0002\u0010\f\u001a\u00020\u000bHÆ\u0001J\u0006\u0010\"\u001a\u00020#J\u0013\u0010$\u001a\u00020\u000b2\b\u0010%\u001a\u0004\u0018\u00010&HÖ\u0003J\t\u0010'\u001a\u00020#HÖ\u0001J\t\u0010(\u001a\u00020\u0003HÖ\u0001J\u0016\u0010)\u001a\u00020*2\u0006\u0010+\u001a\u00020,2\u0006\u0010-\u001a\u00020#R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0010R\u0017\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00030\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0010R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0011\u0010\f\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0018¨\u0006."}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/navigation/purchase/genie_plus/v2/OrionGeniePlusV2PurchaseNavigationScreenAction$ContinueWithMultiProductNotEnabledAction;", "Lcom/disney/wdpro/ma/orion/ui/navigation/purchase/genie_plus/v2/OrionGeniePlusV2PurchaseNavigationScreenAction;", "productId", "", OrionDeepLinkConstants.ORDER_ID_KEY, "onboardedIds", "", OrionDeepLinkConstants.COMPLETION_DEEP_LINK_KEY, "productHeaderDataRaw", "Lcom/disney/wdpro/ma/orion/ui/party/confirm/v2/navigation/ProductHeaderDataRaw;", "cameFromIntroScreen", "", "cameFromMultiProductScreen", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/Set;Ljava/lang/String;Lcom/disney/wdpro/ma/orion/ui/party/confirm/v2/navigation/ProductHeaderDataRaw;ZZ)V", "getProductId", "()Ljava/lang/String;", "getOrderId", "getOnboardedIds", "()Ljava/util/Set;", "getCompletionDeepLink", "getProductHeaderDataRaw", "()Lcom/disney/wdpro/ma/orion/ui/party/confirm/v2/navigation/ProductHeaderDataRaw;", "getCameFromIntroScreen", "()Z", "getCameFromMultiProductScreen", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "describeContents", "", "equals", "other", "", "hashCode", "toString", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class ContinueWithMultiProductNotEnabledAction extends OrionGeniePlusV2PurchaseNavigationScreenAction {
        public static final int $stable = 8;

        @NotNull
        public static final Parcelable.Creator<ContinueWithMultiProductNotEnabledAction> CREATOR = new Creator();
        private final boolean cameFromIntroScreen;
        private final boolean cameFromMultiProductScreen;

        @Nullable
        private final String completionDeepLink;

        @NotNull
        private final Set<String> onboardedIds;

        @Nullable
        private final String orderId;

        @NotNull
        private final ProductHeaderDataRaw productHeaderDataRaw;

        @NotNull
        private final String productId;

        @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
        public static final class Creator implements Parcelable.Creator<ContinueWithMultiProductNotEnabledAction> {
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final ContinueWithMultiProductNotEnabledAction createFromParcel(Parcel parcel) {
                Intrinsics.checkNotNullParameter(parcel, "parcel");
                String string = parcel.readString();
                String string2 = parcel.readString();
                int i = parcel.readInt();
                LinkedHashSet linkedHashSet = new LinkedHashSet(i);
                for (int i2 = 0; i2 != i; i2++) {
                    linkedHashSet.add(parcel.readString());
                }
                String string3 = parcel.readString();
                ProductHeaderDataRaw productHeaderDataRawCreateFromParcel = ProductHeaderDataRaw.CREATOR.createFromParcel(parcel);
                boolean z = true;
                if (parcel.readInt() == 0) {
                    z = false;
                }
                return new ContinueWithMultiProductNotEnabledAction(string, string2, linkedHashSet, string3, productHeaderDataRawCreateFromParcel, z, parcel.readInt() != 0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final ContinueWithMultiProductNotEnabledAction[] newArray(int i) {
                return new ContinueWithMultiProductNotEnabledAction[i];
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ContinueWithMultiProductNotEnabledAction(@NotNull String str, @Nullable String str2, @NotNull Set<String> set, @Nullable String str3, @NotNull ProductHeaderDataRaw productHeaderDataRaw, boolean z, boolean z2) {
            super(null);
            Intrinsics.checkNotNullParameter(str, "productId");
            Intrinsics.checkNotNullParameter(set, "onboardedIds");
            Intrinsics.checkNotNullParameter(productHeaderDataRaw, "productHeaderDataRaw");
            this.productId = str;
            this.orderId = str2;
            this.onboardedIds = set;
            this.completionDeepLink = str3;
            this.productHeaderDataRaw = productHeaderDataRaw;
            this.cameFromIntroScreen = z;
            this.cameFromMultiProductScreen = z2;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ ContinueWithMultiProductNotEnabledAction copy$default(ContinueWithMultiProductNotEnabledAction continueWithMultiProductNotEnabledAction, String str, String str2, Set set, String str3, ProductHeaderDataRaw productHeaderDataRaw, boolean z, boolean z2, int i, Object obj) {
            if ((i & 1) != 0) {
                str = continueWithMultiProductNotEnabledAction.productId;
            }
            if ((i & 2) != 0) {
                str2 = continueWithMultiProductNotEnabledAction.orderId;
            }
            if ((i & 4) != 0) {
                set = continueWithMultiProductNotEnabledAction.onboardedIds;
            }
            if ((i & 8) != 0) {
                str3 = continueWithMultiProductNotEnabledAction.completionDeepLink;
            }
            if ((i & 16) != 0) {
                productHeaderDataRaw = continueWithMultiProductNotEnabledAction.productHeaderDataRaw;
            }
            if ((i & 32) != 0) {
                z = continueWithMultiProductNotEnabledAction.cameFromIntroScreen;
            }
            if ((i & 64) != 0) {
                z2 = continueWithMultiProductNotEnabledAction.cameFromMultiProductScreen;
            }
            boolean z3 = z;
            boolean z4 = z2;
            ProductHeaderDataRaw productHeaderDataRaw2 = productHeaderDataRaw;
            Set set2 = set;
            return continueWithMultiProductNotEnabledAction.copy(str, str2, set2, str3, productHeaderDataRaw2, z3, z4);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getProductId() {
            return this.productId;
        }

        @Nullable
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getOrderId() {
            return this.orderId;
        }

        @NotNull
        public final Set<String> component3() {
            return this.onboardedIds;
        }

        @Nullable
        /* JADX INFO: renamed from: component4, reason: from getter */
        public final String getCompletionDeepLink() {
            return this.completionDeepLink;
        }

        @NotNull
        /* JADX INFO: renamed from: component5, reason: from getter */
        public final ProductHeaderDataRaw getProductHeaderDataRaw() {
            return this.productHeaderDataRaw;
        }

        /* JADX INFO: renamed from: component6, reason: from getter */
        public final boolean getCameFromIntroScreen() {
            return this.cameFromIntroScreen;
        }

        /* JADX INFO: renamed from: component7, reason: from getter */
        public final boolean getCameFromMultiProductScreen() {
            return this.cameFromMultiProductScreen;
        }

        @NotNull
        public final ContinueWithMultiProductNotEnabledAction copy(@NotNull String productId, @Nullable String orderId, @NotNull Set<String> onboardedIds, @Nullable String completionDeepLink, @NotNull ProductHeaderDataRaw productHeaderDataRaw, boolean cameFromIntroScreen, boolean cameFromMultiProductScreen) {
            Intrinsics.checkNotNullParameter(productId, "productId");
            Intrinsics.checkNotNullParameter(onboardedIds, "onboardedIds");
            Intrinsics.checkNotNullParameter(productHeaderDataRaw, "productHeaderDataRaw");
            return new ContinueWithMultiProductNotEnabledAction(productId, orderId, onboardedIds, completionDeepLink, productHeaderDataRaw, cameFromIntroScreen, cameFromMultiProductScreen);
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ContinueWithMultiProductNotEnabledAction)) {
                return false;
            }
            ContinueWithMultiProductNotEnabledAction continueWithMultiProductNotEnabledAction = (ContinueWithMultiProductNotEnabledAction) other;
            return Intrinsics.areEqual(this.productId, continueWithMultiProductNotEnabledAction.productId) && Intrinsics.areEqual(this.orderId, continueWithMultiProductNotEnabledAction.orderId) && Intrinsics.areEqual(this.onboardedIds, continueWithMultiProductNotEnabledAction.onboardedIds) && Intrinsics.areEqual(this.completionDeepLink, continueWithMultiProductNotEnabledAction.completionDeepLink) && Intrinsics.areEqual(this.productHeaderDataRaw, continueWithMultiProductNotEnabledAction.productHeaderDataRaw) && this.cameFromIntroScreen == continueWithMultiProductNotEnabledAction.cameFromIntroScreen && this.cameFromMultiProductScreen == continueWithMultiProductNotEnabledAction.cameFromMultiProductScreen;
        }

        public final boolean getCameFromIntroScreen() {
            return this.cameFromIntroScreen;
        }

        public final boolean getCameFromMultiProductScreen() {
            return this.cameFromMultiProductScreen;
        }

        @Nullable
        public final String getCompletionDeepLink() {
            return this.completionDeepLink;
        }

        @NotNull
        public final Set<String> getOnboardedIds() {
            return this.onboardedIds;
        }

        @Nullable
        public final String getOrderId() {
            return this.orderId;
        }

        @NotNull
        public final ProductHeaderDataRaw getProductHeaderDataRaw() {
            return this.productHeaderDataRaw;
        }

        @NotNull
        public final String getProductId() {
            return this.productId;
        }

        public int hashCode() {
            int iHashCode = this.productId.hashCode() * 31;
            String str = this.orderId;
            int iHashCode2 = (((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.onboardedIds.hashCode()) * 31;
            String str2 = this.completionDeepLink;
            return ((((((iHashCode2 + (str2 != null ? str2.hashCode() : 0)) * 31) + this.productHeaderDataRaw.hashCode()) * 31) + Boolean.hashCode(this.cameFromIntroScreen)) * 31) + Boolean.hashCode(this.cameFromMultiProductScreen);
        }

        @NotNull
        public String toString() {
            return "ContinueWithMultiProductNotEnabledAction(productId=" + this.productId + ", orderId=" + this.orderId + ", onboardedIds=" + this.onboardedIds + ", completionDeepLink=" + this.completionDeepLink + ", productHeaderDataRaw=" + this.productHeaderDataRaw + ", cameFromIntroScreen=" + this.cameFromIntroScreen + ", cameFromMultiProductScreen=" + this.cameFromMultiProductScreen + ")";
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(@NotNull Parcel dest, int flags) {
            Intrinsics.checkNotNullParameter(dest, "dest");
            dest.writeString(this.productId);
            dest.writeString(this.orderId);
            Set<String> set = this.onboardedIds;
            dest.writeInt(set.size());
            Iterator<String> it = set.iterator();
            while (it.hasNext()) {
                dest.writeString(it.next());
            }
            dest.writeString(this.completionDeepLink);
            this.productHeaderDataRaw.writeToParcel(dest, flags);
            dest.writeInt(this.cameFromIntroScreen ? 1 : 0);
            dest.writeInt(this.cameFromMultiProductScreen ? 1 : 0);
        }

        public /* synthetic */ ContinueWithMultiProductNotEnabledAction(String str, String str2, Set set, String str3, ProductHeaderDataRaw productHeaderDataRaw, boolean z, boolean z2, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, str2, set, str3, productHeaderDataRaw, z, (i & 64) != 0 ? false : z2);
        }
    }

    @Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\"\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0017\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001BO\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00030\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00030\u0006\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\b\b\u0002\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\t\u0010\u001a\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u001b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00030\u0006HÆ\u0003J\t\u0010\u001d\u001a\u00020\bHÆ\u0003J\u000f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00030\u0006HÆ\u0003J\t\u0010\u001f\u001a\u00020\u000bHÆ\u0003J\t\u0010 \u001a\u00020\u000bHÆ\u0003J]\u0010!\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00030\u00062\b\b\u0002\u0010\u0007\u001a\u00020\b2\u000e\b\u0002\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00030\u00062\b\b\u0002\u0010\n\u001a\u00020\u000b2\b\b\u0002\u0010\f\u001a\u00020\u000bHÆ\u0001J\u0006\u0010\"\u001a\u00020#J\u0013\u0010$\u001a\u00020\u000b2\b\u0010%\u001a\u0004\u0018\u00010&HÖ\u0003J\t\u0010'\u001a\u00020#HÖ\u0001J\t\u0010(\u001a\u00020\u0003HÖ\u0001J\u0016\u0010)\u001a\u00020*2\u0006\u0010+\u001a\u00020,2\u0006\u0010-\u001a\u00020#R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0010R\u0017\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00030\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0017\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00030\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0013R\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0011\u0010\f\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0018¨\u0006."}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/navigation/purchase/genie_plus/v2/OrionGeniePlusV2PurchaseNavigationScreenAction$PartyConfirmedAction;", "Lcom/disney/wdpro/ma/orion/ui/navigation/purchase/genie_plus/v2/OrionGeniePlusV2PurchaseNavigationScreenAction;", OrionDeepLinkConstants.ORDER_ID_KEY, "", OrionDeepLinkConstants.COMPLETION_DEEP_LINK_KEY, "selectedGuests", "", "productDate", "Ljava/time/LocalDate;", "onboardedIds", "cameFromIntroScreen", "", "cameFromMultiProductScreen", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/Set;Ljava/time/LocalDate;Ljava/util/Set;ZZ)V", "getOrderId", "()Ljava/lang/String;", "getCompletionDeepLink", "getSelectedGuests", "()Ljava/util/Set;", "getProductDate", "()Ljava/time/LocalDate;", "getOnboardedIds", "getCameFromIntroScreen", "()Z", "getCameFromMultiProductScreen", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "describeContents", "", "equals", "other", "", "hashCode", "toString", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class PartyConfirmedAction extends OrionGeniePlusV2PurchaseNavigationScreenAction {
        public static final int $stable = 8;

        @NotNull
        public static final Parcelable.Creator<PartyConfirmedAction> CREATOR = new Creator();
        private final boolean cameFromIntroScreen;
        private final boolean cameFromMultiProductScreen;

        @Nullable
        private final String completionDeepLink;

        @NotNull
        private final Set<String> onboardedIds;

        @NotNull
        private final String orderId;

        @NotNull
        private final LocalDate productDate;

        @NotNull
        private final Set<String> selectedGuests;

        @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
        public static final class Creator implements Parcelable.Creator<PartyConfirmedAction> {
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final PartyConfirmedAction createFromParcel(Parcel parcel) {
                Intrinsics.checkNotNullParameter(parcel, "parcel");
                String string = parcel.readString();
                String string2 = parcel.readString();
                int i = parcel.readInt();
                LinkedHashSet linkedHashSet = new LinkedHashSet(i);
                for (int i2 = 0; i2 != i; i2++) {
                    linkedHashSet.add(parcel.readString());
                }
                LocalDate localDate = (LocalDate) parcel.readSerializable();
                int i3 = parcel.readInt();
                LinkedHashSet linkedHashSet2 = new LinkedHashSet(i3);
                for (int i4 = 0; i4 != i3; i4++) {
                    linkedHashSet2.add(parcel.readString());
                }
                boolean z = true;
                if (parcel.readInt() == 0) {
                    z = false;
                }
                return new PartyConfirmedAction(string, string2, linkedHashSet, localDate, linkedHashSet2, z, parcel.readInt() != 0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final PartyConfirmedAction[] newArray(int i) {
                return new PartyConfirmedAction[i];
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public PartyConfirmedAction(@NotNull String str, @Nullable String str2, @NotNull Set<String> set, @NotNull LocalDate localDate, @NotNull Set<String> set2, boolean z, boolean z2) {
            super(null);
            Intrinsics.checkNotNullParameter(str, OrionDeepLinkConstants.ORDER_ID_KEY);
            Intrinsics.checkNotNullParameter(set, "selectedGuests");
            Intrinsics.checkNotNullParameter(localDate, "productDate");
            Intrinsics.checkNotNullParameter(set2, "onboardedIds");
            this.orderId = str;
            this.completionDeepLink = str2;
            this.selectedGuests = set;
            this.productDate = localDate;
            this.onboardedIds = set2;
            this.cameFromIntroScreen = z;
            this.cameFromMultiProductScreen = z2;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ PartyConfirmedAction copy$default(PartyConfirmedAction partyConfirmedAction, String str, String str2, Set set, LocalDate localDate, Set set2, boolean z, boolean z2, int i, Object obj) {
            if ((i & 1) != 0) {
                str = partyConfirmedAction.orderId;
            }
            if ((i & 2) != 0) {
                str2 = partyConfirmedAction.completionDeepLink;
            }
            if ((i & 4) != 0) {
                set = partyConfirmedAction.selectedGuests;
            }
            if ((i & 8) != 0) {
                localDate = partyConfirmedAction.productDate;
            }
            if ((i & 16) != 0) {
                set2 = partyConfirmedAction.onboardedIds;
            }
            if ((i & 32) != 0) {
                z = partyConfirmedAction.cameFromIntroScreen;
            }
            if ((i & 64) != 0) {
                z2 = partyConfirmedAction.cameFromMultiProductScreen;
            }
            boolean z3 = z;
            boolean z4 = z2;
            Set set3 = set2;
            Set set4 = set;
            return partyConfirmedAction.copy(str, str2, set4, localDate, set3, z3, z4);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getOrderId() {
            return this.orderId;
        }

        @Nullable
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getCompletionDeepLink() {
            return this.completionDeepLink;
        }

        @NotNull
        public final Set<String> component3() {
            return this.selectedGuests;
        }

        @NotNull
        /* JADX INFO: renamed from: component4, reason: from getter */
        public final LocalDate getProductDate() {
            return this.productDate;
        }

        @NotNull
        public final Set<String> component5() {
            return this.onboardedIds;
        }

        /* JADX INFO: renamed from: component6, reason: from getter */
        public final boolean getCameFromIntroScreen() {
            return this.cameFromIntroScreen;
        }

        /* JADX INFO: renamed from: component7, reason: from getter */
        public final boolean getCameFromMultiProductScreen() {
            return this.cameFromMultiProductScreen;
        }

        @NotNull
        public final PartyConfirmedAction copy(@NotNull String orderId, @Nullable String completionDeepLink, @NotNull Set<String> selectedGuests, @NotNull LocalDate productDate, @NotNull Set<String> onboardedIds, boolean cameFromIntroScreen, boolean cameFromMultiProductScreen) {
            Intrinsics.checkNotNullParameter(orderId, OrionDeepLinkConstants.ORDER_ID_KEY);
            Intrinsics.checkNotNullParameter(selectedGuests, "selectedGuests");
            Intrinsics.checkNotNullParameter(productDate, "productDate");
            Intrinsics.checkNotNullParameter(onboardedIds, "onboardedIds");
            return new PartyConfirmedAction(orderId, completionDeepLink, selectedGuests, productDate, onboardedIds, cameFromIntroScreen, cameFromMultiProductScreen);
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof PartyConfirmedAction)) {
                return false;
            }
            PartyConfirmedAction partyConfirmedAction = (PartyConfirmedAction) other;
            return Intrinsics.areEqual(this.orderId, partyConfirmedAction.orderId) && Intrinsics.areEqual(this.completionDeepLink, partyConfirmedAction.completionDeepLink) && Intrinsics.areEqual(this.selectedGuests, partyConfirmedAction.selectedGuests) && Intrinsics.areEqual(this.productDate, partyConfirmedAction.productDate) && Intrinsics.areEqual(this.onboardedIds, partyConfirmedAction.onboardedIds) && this.cameFromIntroScreen == partyConfirmedAction.cameFromIntroScreen && this.cameFromMultiProductScreen == partyConfirmedAction.cameFromMultiProductScreen;
        }

        public final boolean getCameFromIntroScreen() {
            return this.cameFromIntroScreen;
        }

        public final boolean getCameFromMultiProductScreen() {
            return this.cameFromMultiProductScreen;
        }

        @Nullable
        public final String getCompletionDeepLink() {
            return this.completionDeepLink;
        }

        @NotNull
        public final Set<String> getOnboardedIds() {
            return this.onboardedIds;
        }

        @NotNull
        public final String getOrderId() {
            return this.orderId;
        }

        @NotNull
        public final LocalDate getProductDate() {
            return this.productDate;
        }

        @NotNull
        public final Set<String> getSelectedGuests() {
            return this.selectedGuests;
        }

        public int hashCode() {
            int iHashCode = this.orderId.hashCode() * 31;
            String str = this.completionDeepLink;
            return ((((((((((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.selectedGuests.hashCode()) * 31) + this.productDate.hashCode()) * 31) + this.onboardedIds.hashCode()) * 31) + Boolean.hashCode(this.cameFromIntroScreen)) * 31) + Boolean.hashCode(this.cameFromMultiProductScreen);
        }

        @NotNull
        public String toString() {
            return "PartyConfirmedAction(orderId=" + this.orderId + ", completionDeepLink=" + this.completionDeepLink + ", selectedGuests=" + this.selectedGuests + ", productDate=" + this.productDate + ", onboardedIds=" + this.onboardedIds + ", cameFromIntroScreen=" + this.cameFromIntroScreen + ", cameFromMultiProductScreen=" + this.cameFromMultiProductScreen + ")";
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(@NotNull Parcel dest, int flags) {
            Intrinsics.checkNotNullParameter(dest, "dest");
            dest.writeString(this.orderId);
            dest.writeString(this.completionDeepLink);
            Set<String> set = this.selectedGuests;
            dest.writeInt(set.size());
            Iterator<String> it = set.iterator();
            while (it.hasNext()) {
                dest.writeString(it.next());
            }
            dest.writeSerializable(this.productDate);
            Set<String> set2 = this.onboardedIds;
            dest.writeInt(set2.size());
            Iterator<String> it2 = set2.iterator();
            while (it2.hasNext()) {
                dest.writeString(it2.next());
            }
            dest.writeInt(this.cameFromIntroScreen ? 1 : 0);
            dest.writeInt(this.cameFromMultiProductScreen ? 1 : 0);
        }

        public /* synthetic */ PartyConfirmedAction(String str, String str2, Set set, LocalDate localDate, Set set2, boolean z, boolean z2, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, str2, set, localDate, set2, z, (i & 64) != 0 ? false : z2);
        }
    }
}
