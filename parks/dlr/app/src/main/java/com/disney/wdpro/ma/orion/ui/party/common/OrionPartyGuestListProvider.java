package com.disney.wdpro.ma.orion.ui.party.common;

import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0002\u0004\u0005B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0002\u0006\u0007¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/party/common/OrionPartyGuestListProvider;", "", "<init>", "()V", "DefaultPartyGuestListProvider", "CancelPartyGuestListProvider", "Lcom/disney/wdpro/ma/orion/ui/party/common/OrionPartyGuestListProvider$CancelPartyGuestListProvider;", "Lcom/disney/wdpro/ma/orion/ui/party/common/OrionPartyGuestListProvider$DefaultPartyGuestListProvider;", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public abstract class OrionPartyGuestListProvider {
    public static final int $stable = 0;

    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B#\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u000f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J)\u0010\r\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0001J\u0013\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0017\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\t¨\u0006\u0016"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/party/common/OrionPartyGuestListProvider$CancelPartyGuestListProvider;", "Lcom/disney/wdpro/ma/orion/ui/party/common/OrionPartyGuestListProvider;", "selectedGuests", "", "Lcom/disney/wdpro/ma/orion/ui/party/common/OrionPartyUIModel;", "unSelectedGuests", "<init>", "(Ljava/util/Set;Ljava/util/Set;)V", "getSelectedGuests", "()Ljava/util/Set;", "getUnSelectedGuests", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class CancelPartyGuestListProvider extends OrionPartyGuestListProvider {
        public static final int $stable = 8;

        @NotNull
        private final Set<OrionPartyUIModel> selectedGuests;

        @NotNull
        private final Set<OrionPartyUIModel> unSelectedGuests;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public CancelPartyGuestListProvider(@NotNull Set<? extends OrionPartyUIModel> set, @NotNull Set<? extends OrionPartyUIModel> set2) {
            super(null);
            Intrinsics.checkNotNullParameter(set, "selectedGuests");
            Intrinsics.checkNotNullParameter(set2, "unSelectedGuests");
            this.selectedGuests = set;
            this.unSelectedGuests = set2;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ CancelPartyGuestListProvider copy$default(CancelPartyGuestListProvider cancelPartyGuestListProvider, Set set, Set set2, int i, Object obj) {
            if ((i & 1) != 0) {
                set = cancelPartyGuestListProvider.selectedGuests;
            }
            if ((i & 2) != 0) {
                set2 = cancelPartyGuestListProvider.unSelectedGuests;
            }
            return cancelPartyGuestListProvider.copy(set, set2);
        }

        @NotNull
        public final Set<OrionPartyUIModel> component1() {
            return this.selectedGuests;
        }

        @NotNull
        public final Set<OrionPartyUIModel> component2() {
            return this.unSelectedGuests;
        }

        @NotNull
        public final CancelPartyGuestListProvider copy(@NotNull Set<? extends OrionPartyUIModel> selectedGuests, @NotNull Set<? extends OrionPartyUIModel> unSelectedGuests) {
            Intrinsics.checkNotNullParameter(selectedGuests, "selectedGuests");
            Intrinsics.checkNotNullParameter(unSelectedGuests, "unSelectedGuests");
            return new CancelPartyGuestListProvider(selectedGuests, unSelectedGuests);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof CancelPartyGuestListProvider)) {
                return false;
            }
            CancelPartyGuestListProvider cancelPartyGuestListProvider = (CancelPartyGuestListProvider) other;
            return Intrinsics.areEqual(this.selectedGuests, cancelPartyGuestListProvider.selectedGuests) && Intrinsics.areEqual(this.unSelectedGuests, cancelPartyGuestListProvider.unSelectedGuests);
        }

        @NotNull
        public final Set<OrionPartyUIModel> getSelectedGuests() {
            return this.selectedGuests;
        }

        @NotNull
        public final Set<OrionPartyUIModel> getUnSelectedGuests() {
            return this.unSelectedGuests;
        }

        public int hashCode() {
            return (this.selectedGuests.hashCode() * 31) + this.unSelectedGuests.hashCode();
        }

        @NotNull
        public String toString() {
            return "CancelPartyGuestListProvider(selectedGuests=" + this.selectedGuests + ", unSelectedGuests=" + this.unSelectedGuests + ")";
        }
    }

    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B1\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u000f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u000f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J9\u0010\u0010\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0001J\u0013\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0017\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0017\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\n¨\u0006\u0019"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/party/common/OrionPartyGuestListProvider$DefaultPartyGuestListProvider;", "Lcom/disney/wdpro/ma/orion/ui/party/common/OrionPartyGuestListProvider;", "selectedGuests", "", "Lcom/disney/wdpro/ma/orion/ui/party/common/OrionPartyUIModel;", "unSelectedGuests", "notEligibleGuests", "<init>", "(Ljava/util/Set;Ljava/util/Set;Ljava/util/Set;)V", "getSelectedGuests", "()Ljava/util/Set;", "getUnSelectedGuests", "getNotEligibleGuests", "component1", "component2", "component3", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class DefaultPartyGuestListProvider extends OrionPartyGuestListProvider {
        public static final int $stable = 8;

        @NotNull
        private final Set<OrionPartyUIModel> notEligibleGuests;

        @NotNull
        private final Set<OrionPartyUIModel> selectedGuests;

        @NotNull
        private final Set<OrionPartyUIModel> unSelectedGuests;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public DefaultPartyGuestListProvider(@NotNull Set<? extends OrionPartyUIModel> set, @NotNull Set<? extends OrionPartyUIModel> set2, @NotNull Set<? extends OrionPartyUIModel> set3) {
            super(null);
            Intrinsics.checkNotNullParameter(set, "selectedGuests");
            Intrinsics.checkNotNullParameter(set2, "unSelectedGuests");
            Intrinsics.checkNotNullParameter(set3, "notEligibleGuests");
            this.selectedGuests = set;
            this.unSelectedGuests = set2;
            this.notEligibleGuests = set3;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ DefaultPartyGuestListProvider copy$default(DefaultPartyGuestListProvider defaultPartyGuestListProvider, Set set, Set set2, Set set3, int i, Object obj) {
            if ((i & 1) != 0) {
                set = defaultPartyGuestListProvider.selectedGuests;
            }
            if ((i & 2) != 0) {
                set2 = defaultPartyGuestListProvider.unSelectedGuests;
            }
            if ((i & 4) != 0) {
                set3 = defaultPartyGuestListProvider.notEligibleGuests;
            }
            return defaultPartyGuestListProvider.copy(set, set2, set3);
        }

        @NotNull
        public final Set<OrionPartyUIModel> component1() {
            return this.selectedGuests;
        }

        @NotNull
        public final Set<OrionPartyUIModel> component2() {
            return this.unSelectedGuests;
        }

        @NotNull
        public final Set<OrionPartyUIModel> component3() {
            return this.notEligibleGuests;
        }

        @NotNull
        public final DefaultPartyGuestListProvider copy(@NotNull Set<? extends OrionPartyUIModel> selectedGuests, @NotNull Set<? extends OrionPartyUIModel> unSelectedGuests, @NotNull Set<? extends OrionPartyUIModel> notEligibleGuests) {
            Intrinsics.checkNotNullParameter(selectedGuests, "selectedGuests");
            Intrinsics.checkNotNullParameter(unSelectedGuests, "unSelectedGuests");
            Intrinsics.checkNotNullParameter(notEligibleGuests, "notEligibleGuests");
            return new DefaultPartyGuestListProvider(selectedGuests, unSelectedGuests, notEligibleGuests);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof DefaultPartyGuestListProvider)) {
                return false;
            }
            DefaultPartyGuestListProvider defaultPartyGuestListProvider = (DefaultPartyGuestListProvider) other;
            return Intrinsics.areEqual(this.selectedGuests, defaultPartyGuestListProvider.selectedGuests) && Intrinsics.areEqual(this.unSelectedGuests, defaultPartyGuestListProvider.unSelectedGuests) && Intrinsics.areEqual(this.notEligibleGuests, defaultPartyGuestListProvider.notEligibleGuests);
        }

        @NotNull
        public final Set<OrionPartyUIModel> getNotEligibleGuests() {
            return this.notEligibleGuests;
        }

        @NotNull
        public final Set<OrionPartyUIModel> getSelectedGuests() {
            return this.selectedGuests;
        }

        @NotNull
        public final Set<OrionPartyUIModel> getUnSelectedGuests() {
            return this.unSelectedGuests;
        }

        public int hashCode() {
            return (((this.selectedGuests.hashCode() * 31) + this.unSelectedGuests.hashCode()) * 31) + this.notEligibleGuests.hashCode();
        }

        @NotNull
        public String toString() {
            return "DefaultPartyGuestListProvider(selectedGuests=" + this.selectedGuests + ", unSelectedGuests=" + this.unSelectedGuests + ", notEligibleGuests=" + this.notEligibleGuests + ")";
        }
    }

    public /* synthetic */ OrionPartyGuestListProvider(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    private OrionPartyGuestListProvider() {
    }
}
