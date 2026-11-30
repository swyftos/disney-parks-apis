package com.disney.wdpro.ma.das.ui.booking;

import androidx.lifecycle.m0;
import androidx.lifecycle.r0;
import androidx.lifecycle.r1;
import androidx.lifecycle.s1;
import com.disney.wdpro.ma.das.domain.cache.primary.DasSelectedPartyCache;
import com.disney.wdpro.ma.das.domain.model.DasParties;
import com.disney.wdpro.ma.das.domain.model.DasPrimaryParty;
import com.disney.wdpro.ma.das.domain.model.FdsUserEligibilityResponse;
import com.disney.wdpro.ma.das.domain.repositories.eligibility.DasUserEligibilityRepository;
import com.disney.wdpro.ma.das.domain.repositories.eligibility.cache.FdsUserEligibilityCache;
import com.disney.wdpro.ma.das.domain.repositories.party.DasPartyRepository;
import com.disney.wdpro.ma.das.ui.errors.DasErrors;
import com.disney.wdpro.ma.support.banner.MABannerAction;
import com.disney.wdpro.ma.support.core.result.Result;
import java.util.Iterator;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.f2;
import kotlinx.coroutines.i;
import kotlinx.coroutines.p0;
import okhttp3.internal.url._UrlKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001:\u0002 !B)\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\r\u0010\u0012\u001a\u00020\u0011¢\u0006\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0014R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0015R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u0016R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0017R\u001a\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00190\u00188\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR\u0017\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u00190\u001c8F¢\u0006\u0006\u001a\u0004\b\u001d\u0010\u001e¨\u0006\""}, d2 = {"Lcom/disney/wdpro/ma/das/ui/booking/DasBookingFlowViewModel;", "Landroidx/lifecycle/r1;", "Lcom/disney/wdpro/ma/das/domain/repositories/party/DasPartyRepository;", "partyRepository", "Lcom/disney/wdpro/ma/das/domain/cache/primary/DasSelectedPartyCache;", "selectedPartyCache", "Lcom/disney/wdpro/ma/das/domain/repositories/eligibility/DasUserEligibilityRepository;", "userEligibilityRepository", "Lcom/disney/wdpro/ma/das/domain/repositories/eligibility/cache/FdsUserEligibilityCache;", "userEligibilityCache", "<init>", "(Lcom/disney/wdpro/ma/das/domain/repositories/party/DasPartyRepository;Lcom/disney/wdpro/ma/das/domain/cache/primary/DasSelectedPartyCache;Lcom/disney/wdpro/ma/das/domain/repositories/eligibility/DasUserEligibilityRepository;Lcom/disney/wdpro/ma/das/domain/repositories/eligibility/cache/FdsUserEligibilityCache;)V", "Lcom/disney/wdpro/ma/support/banner/MABannerAction;", "action", _UrlKt.FRAGMENT_ENCODE_SET, "retryPartyRetrieval", "(Lcom/disney/wdpro/ma/support/banner/MABannerAction;)V", "Lkotlinx/coroutines/f2;", "initFlow", "()Lkotlinx/coroutines/f2;", "Lcom/disney/wdpro/ma/das/domain/repositories/party/DasPartyRepository;", "Lcom/disney/wdpro/ma/das/domain/cache/primary/DasSelectedPartyCache;", "Lcom/disney/wdpro/ma/das/domain/repositories/eligibility/DasUserEligibilityRepository;", "Lcom/disney/wdpro/ma/das/domain/repositories/eligibility/cache/FdsUserEligibilityCache;", "Landroidx/lifecycle/r0;", "Lcom/disney/wdpro/ma/das/ui/booking/DasBookingFlowViewModel$UiState;", "_state", "Landroidx/lifecycle/r0;", "Landroidx/lifecycle/m0;", "getState", "()Landroidx/lifecycle/m0;", "state", "UiState", "DasPrimaryStates", "ma-das-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class DasBookingFlowViewModel extends r1 {
    public static final int $stable = 8;

    @NotNull
    private final r0<UiState> _state;

    @NotNull
    private final DasPartyRepository partyRepository;

    @NotNull
    private final DasSelectedPartyCache selectedPartyCache;

    @NotNull
    private final FdsUserEligibilityCache userEligibilityCache;

    @NotNull
    private final DasUserEligibilityRepository userEligibilityRepository;

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0003\u0004\u0005\u0006B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0003\u0007\b\t¨\u0006\n"}, d2 = {"Lcom/disney/wdpro/ma/das/ui/booking/DasBookingFlowViewModel$DasPrimaryStates;", _UrlKt.FRAGMENT_ENCODE_SET, "<init>", "()V", "SinglePrimary", "MultiplePrimary", "Unknown", "Lcom/disney/wdpro/ma/das/ui/booking/DasBookingFlowViewModel$DasPrimaryStates$MultiplePrimary;", "Lcom/disney/wdpro/ma/das/ui/booking/DasBookingFlowViewModel$DasPrimaryStates$SinglePrimary;", "Lcom/disney/wdpro/ma/das/ui/booking/DasBookingFlowViewModel$DasPrimaryStates$Unknown;", "ma-das-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static abstract class DasPrimaryStates {
        public static final int $stable = 0;

        @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B'\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\u0004\b\b\u0010\tJ\u000b\u0010\u000f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006HÆ\u0003J/\u0010\u0012\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006HÆ\u0001J\u0013\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0016HÖ\u0003J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001J\t\u0010\u0019\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0017\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000e¨\u0006\u001a"}, d2 = {"Lcom/disney/wdpro/ma/das/ui/booking/DasBookingFlowViewModel$DasPrimaryStates$MultiplePrimary;", "Lcom/disney/wdpro/ma/das/ui/booking/DasBookingFlowViewModel$DasPrimaryStates;", "selectedGuestId", _UrlKt.FRAGMENT_ENCODE_SET, "bookingGuestId", "dasParties", _UrlKt.FRAGMENT_ENCODE_SET, "Lcom/disney/wdpro/ma/das/domain/model/DasPrimaryParty;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;)V", "getSelectedGuestId", "()Ljava/lang/String;", "getBookingGuestId", "getDasParties", "()Ljava/util/List;", "component1", "component2", "component3", "copy", "equals", _UrlKt.FRAGMENT_ENCODE_SET, "other", _UrlKt.FRAGMENT_ENCODE_SET, "hashCode", _UrlKt.FRAGMENT_ENCODE_SET, "toString", "ma-das-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class MultiplePrimary extends DasPrimaryStates {
            public static final int $stable = 8;

            @NotNull
            private final String bookingGuestId;

            @NotNull
            private final List<DasPrimaryParty> dasParties;

            @Nullable
            private final String selectedGuestId;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public MultiplePrimary(@Nullable String str, @NotNull String str2, @NotNull List<DasPrimaryParty> list) {
                super(null);
                Intrinsics.checkNotNullParameter(str2, "bookingGuestId");
                Intrinsics.checkNotNullParameter(list, "dasParties");
                this.selectedGuestId = str;
                this.bookingGuestId = str2;
                this.dasParties = list;
            }

            /* JADX WARN: Multi-variable type inference failed */
            public static /* synthetic */ MultiplePrimary copy$default(MultiplePrimary multiplePrimary, String str, String str2, List list, int i, Object obj) {
                if ((i & 1) != 0) {
                    str = multiplePrimary.selectedGuestId;
                }
                if ((i & 2) != 0) {
                    str2 = multiplePrimary.bookingGuestId;
                }
                if ((i & 4) != 0) {
                    list = multiplePrimary.dasParties;
                }
                return multiplePrimary.copy(str, str2, list);
            }

            @Nullable
            /* JADX INFO: renamed from: component1, reason: from getter */
            public final String getSelectedGuestId() {
                return this.selectedGuestId;
            }

            @NotNull
            /* JADX INFO: renamed from: component2, reason: from getter */
            public final String getBookingGuestId() {
                return this.bookingGuestId;
            }

            @NotNull
            public final List<DasPrimaryParty> component3() {
                return this.dasParties;
            }

            @NotNull
            public final MultiplePrimary copy(@Nullable String selectedGuestId, @NotNull String bookingGuestId, @NotNull List<DasPrimaryParty> dasParties) {
                Intrinsics.checkNotNullParameter(bookingGuestId, "bookingGuestId");
                Intrinsics.checkNotNullParameter(dasParties, "dasParties");
                return new MultiplePrimary(selectedGuestId, bookingGuestId, dasParties);
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof MultiplePrimary)) {
                    return false;
                }
                MultiplePrimary multiplePrimary = (MultiplePrimary) other;
                return Intrinsics.areEqual(this.selectedGuestId, multiplePrimary.selectedGuestId) && Intrinsics.areEqual(this.bookingGuestId, multiplePrimary.bookingGuestId) && Intrinsics.areEqual(this.dasParties, multiplePrimary.dasParties);
            }

            @NotNull
            public final String getBookingGuestId() {
                return this.bookingGuestId;
            }

            @NotNull
            public final List<DasPrimaryParty> getDasParties() {
                return this.dasParties;
            }

            @Nullable
            public final String getSelectedGuestId() {
                return this.selectedGuestId;
            }

            public int hashCode() {
                String str = this.selectedGuestId;
                return ((((str == null ? 0 : str.hashCode()) * 31) + this.bookingGuestId.hashCode()) * 31) + this.dasParties.hashCode();
            }

            @NotNull
            public String toString() {
                return "MultiplePrimary(selectedGuestId=" + this.selectedGuestId + ", bookingGuestId=" + this.bookingGuestId + ", dasParties=" + this.dasParties + ")";
            }
        }

        @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\r\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0007¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0005HÆ\u0003J\u000f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00050\u0007HÆ\u0003J-\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0007HÆ\u0001J\u0013\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017HÖ\u0003J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001J\t\u0010\u001a\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0017\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001b"}, d2 = {"Lcom/disney/wdpro/ma/das/ui/booking/DasBookingFlowViewModel$DasPrimaryStates$SinglePrimary;", "Lcom/disney/wdpro/ma/das/ui/booking/DasBookingFlowViewModel$DasPrimaryStates;", "bookingGuestId", _UrlKt.FRAGMENT_ENCODE_SET, "primaryParty", "Lcom/disney/wdpro/ma/das/domain/model/DasPrimaryParty;", "primaries", _UrlKt.FRAGMENT_ENCODE_SET, "<init>", "(Ljava/lang/String;Lcom/disney/wdpro/ma/das/domain/model/DasPrimaryParty;Ljava/util/List;)V", "getBookingGuestId", "()Ljava/lang/String;", "getPrimaryParty", "()Lcom/disney/wdpro/ma/das/domain/model/DasPrimaryParty;", "getPrimaries", "()Ljava/util/List;", "component1", "component2", "component3", "copy", "equals", _UrlKt.FRAGMENT_ENCODE_SET, "other", _UrlKt.FRAGMENT_ENCODE_SET, "hashCode", _UrlKt.FRAGMENT_ENCODE_SET, "toString", "ma-das-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class SinglePrimary extends DasPrimaryStates {
            public static final int $stable = 8;

            @NotNull
            private final String bookingGuestId;

            @NotNull
            private final List<DasPrimaryParty> primaries;

            @NotNull
            private final DasPrimaryParty primaryParty;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public SinglePrimary(@NotNull String str, @NotNull DasPrimaryParty dasPrimaryParty, @NotNull List<DasPrimaryParty> list) {
                super(null);
                Intrinsics.checkNotNullParameter(str, "bookingGuestId");
                Intrinsics.checkNotNullParameter(dasPrimaryParty, "primaryParty");
                Intrinsics.checkNotNullParameter(list, "primaries");
                this.bookingGuestId = str;
                this.primaryParty = dasPrimaryParty;
                this.primaries = list;
            }

            /* JADX WARN: Multi-variable type inference failed */
            public static /* synthetic */ SinglePrimary copy$default(SinglePrimary singlePrimary, String str, DasPrimaryParty dasPrimaryParty, List list, int i, Object obj) {
                if ((i & 1) != 0) {
                    str = singlePrimary.bookingGuestId;
                }
                if ((i & 2) != 0) {
                    dasPrimaryParty = singlePrimary.primaryParty;
                }
                if ((i & 4) != 0) {
                    list = singlePrimary.primaries;
                }
                return singlePrimary.copy(str, dasPrimaryParty, list);
            }

            @NotNull
            /* JADX INFO: renamed from: component1, reason: from getter */
            public final String getBookingGuestId() {
                return this.bookingGuestId;
            }

            @NotNull
            /* JADX INFO: renamed from: component2, reason: from getter */
            public final DasPrimaryParty getPrimaryParty() {
                return this.primaryParty;
            }

            @NotNull
            public final List<DasPrimaryParty> component3() {
                return this.primaries;
            }

            @NotNull
            public final SinglePrimary copy(@NotNull String bookingGuestId, @NotNull DasPrimaryParty primaryParty, @NotNull List<DasPrimaryParty> primaries) {
                Intrinsics.checkNotNullParameter(bookingGuestId, "bookingGuestId");
                Intrinsics.checkNotNullParameter(primaryParty, "primaryParty");
                Intrinsics.checkNotNullParameter(primaries, "primaries");
                return new SinglePrimary(bookingGuestId, primaryParty, primaries);
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof SinglePrimary)) {
                    return false;
                }
                SinglePrimary singlePrimary = (SinglePrimary) other;
                return Intrinsics.areEqual(this.bookingGuestId, singlePrimary.bookingGuestId) && Intrinsics.areEqual(this.primaryParty, singlePrimary.primaryParty) && Intrinsics.areEqual(this.primaries, singlePrimary.primaries);
            }

            @NotNull
            public final String getBookingGuestId() {
                return this.bookingGuestId;
            }

            @NotNull
            public final List<DasPrimaryParty> getPrimaries() {
                return this.primaries;
            }

            @NotNull
            public final DasPrimaryParty getPrimaryParty() {
                return this.primaryParty;
            }

            public int hashCode() {
                return (((this.bookingGuestId.hashCode() * 31) + this.primaryParty.hashCode()) * 31) + this.primaries.hashCode();
            }

            @NotNull
            public String toString() {
                return "SinglePrimary(bookingGuestId=" + this.bookingGuestId + ", primaryParty=" + this.primaryParty + ", primaries=" + this.primaries + ")";
            }
        }

        @Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0016\b\u0002\u0010\u0004\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0005¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\u0017\u0010\u000f\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0005HÆ\u0003J+\u0010\u0010\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u0016\b\u0002\u0010\u0004\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u001f\u0010\u0004\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u0019"}, d2 = {"Lcom/disney/wdpro/ma/das/ui/booking/DasBookingFlowViewModel$DasPrimaryStates$Unknown;", "Lcom/disney/wdpro/ma/das/ui/booking/DasBookingFlowViewModel$DasPrimaryStates;", "errorType", "Lcom/disney/wdpro/ma/das/ui/errors/DasErrors;", "bannerActionListener", "Lkotlin/Function1;", "Lcom/disney/wdpro/ma/support/banner/MABannerAction;", _UrlKt.FRAGMENT_ENCODE_SET, "<init>", "(Lcom/disney/wdpro/ma/das/ui/errors/DasErrors;Lkotlin/jvm/functions/Function1;)V", "getErrorType", "()Lcom/disney/wdpro/ma/das/ui/errors/DasErrors;", "getBannerActionListener", "()Lkotlin/jvm/functions/Function1;", "component1", "component2", "copy", "equals", _UrlKt.FRAGMENT_ENCODE_SET, "other", _UrlKt.FRAGMENT_ENCODE_SET, "hashCode", _UrlKt.FRAGMENT_ENCODE_SET, "toString", _UrlKt.FRAGMENT_ENCODE_SET, "ma-das-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class Unknown extends DasPrimaryStates {
            public static final int $stable = 8;

            @Nullable
            private final Function1<MABannerAction, Unit> bannerActionListener;

            @NotNull
            private final DasErrors errorType;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public Unknown(@NotNull DasErrors dasErrors, @Nullable Function1<? super MABannerAction, Unit> function1) {
                super(null);
                Intrinsics.checkNotNullParameter(dasErrors, "errorType");
                this.errorType = dasErrors;
                this.bannerActionListener = function1;
            }

            /* JADX WARN: Multi-variable type inference failed */
            public static /* synthetic */ Unknown copy$default(Unknown unknown, DasErrors dasErrors, Function1 function1, int i, Object obj) {
                if ((i & 1) != 0) {
                    dasErrors = unknown.errorType;
                }
                if ((i & 2) != 0) {
                    function1 = unknown.bannerActionListener;
                }
                return unknown.copy(dasErrors, function1);
            }

            @NotNull
            /* JADX INFO: renamed from: component1, reason: from getter */
            public final DasErrors getErrorType() {
                return this.errorType;
            }

            @Nullable
            public final Function1<MABannerAction, Unit> component2() {
                return this.bannerActionListener;
            }

            @NotNull
            public final Unknown copy(@NotNull DasErrors errorType, @Nullable Function1<? super MABannerAction, Unit> bannerActionListener) {
                Intrinsics.checkNotNullParameter(errorType, "errorType");
                return new Unknown(errorType, bannerActionListener);
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof Unknown)) {
                    return false;
                }
                Unknown unknown = (Unknown) other;
                return Intrinsics.areEqual(this.errorType, unknown.errorType) && Intrinsics.areEqual(this.bannerActionListener, unknown.bannerActionListener);
            }

            @Nullable
            public final Function1<MABannerAction, Unit> getBannerActionListener() {
                return this.bannerActionListener;
            }

            @NotNull
            public final DasErrors getErrorType() {
                return this.errorType;
            }

            public int hashCode() {
                int iHashCode = this.errorType.hashCode() * 31;
                Function1<MABannerAction, Unit> function1 = this.bannerActionListener;
                return iHashCode + (function1 == null ? 0 : function1.hashCode());
            }

            @NotNull
            public String toString() {
                return "Unknown(errorType=" + this.errorType + ", bannerActionListener=" + this.bannerActionListener + ")";
            }

            public /* synthetic */ Unknown(DasErrors dasErrors, Function1 function1, int i, DefaultConstructorMarker defaultConstructorMarker) {
                this(dasErrors, (i & 2) != 0 ? null : function1);
            }
        }

        public /* synthetic */ DasPrimaryStates(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private DasPrimaryStates() {
        }
    }

    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0004\u0004\u0005\u0006\u0007B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0004\b\t\n\u000b¨\u0006\f"}, d2 = {"Lcom/disney/wdpro/ma/das/ui/booking/DasBookingFlowViewModel$UiState;", _UrlKt.FRAGMENT_ENCODE_SET, "<init>", "()V", "Loading", "Dismiss", "PrimariesRetrieved", "Error", "Lcom/disney/wdpro/ma/das/ui/booking/DasBookingFlowViewModel$UiState$Dismiss;", "Lcom/disney/wdpro/ma/das/ui/booking/DasBookingFlowViewModel$UiState$Error;", "Lcom/disney/wdpro/ma/das/ui/booking/DasBookingFlowViewModel$UiState$Loading;", "Lcom/disney/wdpro/ma/das/ui/booking/DasBookingFlowViewModel$UiState$PrimariesRetrieved;", "ma-das-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static abstract class UiState {
        public static final int $stable = 0;

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/wdpro/ma/das/ui/booking/DasBookingFlowViewModel$UiState$Dismiss;", "Lcom/disney/wdpro/ma/das/ui/booking/DasBookingFlowViewModel$UiState;", "<init>", "()V", "ma-das-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class Dismiss extends UiState {
            public static final int $stable = 0;

            @NotNull
            public static final Dismiss INSTANCE = new Dismiss();

            private Dismiss() {
                super(null);
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/wdpro/ma/das/ui/booking/DasBookingFlowViewModel$UiState$Loading;", "Lcom/disney/wdpro/ma/das/ui/booking/DasBookingFlowViewModel$UiState;", "<init>", "()V", "ma-das-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class Loading extends UiState {
            public static final int $stable = 0;

            @NotNull
            public static final Loading INSTANCE = new Loading();

            private Loading() {
                super(null);
            }
        }

        @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/disney/wdpro/ma/das/ui/booking/DasBookingFlowViewModel$UiState$PrimariesRetrieved;", "Lcom/disney/wdpro/ma/das/ui/booking/DasBookingFlowViewModel$UiState;", "primaryStates", "Lcom/disney/wdpro/ma/das/ui/booking/DasBookingFlowViewModel$DasPrimaryStates;", "<init>", "(Lcom/disney/wdpro/ma/das/ui/booking/DasBookingFlowViewModel$DasPrimaryStates;)V", "getPrimaryStates", "()Lcom/disney/wdpro/ma/das/ui/booking/DasBookingFlowViewModel$DasPrimaryStates;", "component1", "copy", "equals", _UrlKt.FRAGMENT_ENCODE_SET, "other", _UrlKt.FRAGMENT_ENCODE_SET, "hashCode", _UrlKt.FRAGMENT_ENCODE_SET, "toString", _UrlKt.FRAGMENT_ENCODE_SET, "ma-das-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class PrimariesRetrieved extends UiState {
            public static final int $stable = 0;

            @NotNull
            private final DasPrimaryStates primaryStates;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public PrimariesRetrieved(@NotNull DasPrimaryStates dasPrimaryStates) {
                super(null);
                Intrinsics.checkNotNullParameter(dasPrimaryStates, "primaryStates");
                this.primaryStates = dasPrimaryStates;
            }

            public static /* synthetic */ PrimariesRetrieved copy$default(PrimariesRetrieved primariesRetrieved, DasPrimaryStates dasPrimaryStates, int i, Object obj) {
                if ((i & 1) != 0) {
                    dasPrimaryStates = primariesRetrieved.primaryStates;
                }
                return primariesRetrieved.copy(dasPrimaryStates);
            }

            @NotNull
            /* JADX INFO: renamed from: component1, reason: from getter */
            public final DasPrimaryStates getPrimaryStates() {
                return this.primaryStates;
            }

            @NotNull
            public final PrimariesRetrieved copy(@NotNull DasPrimaryStates primaryStates) {
                Intrinsics.checkNotNullParameter(primaryStates, "primaryStates");
                return new PrimariesRetrieved(primaryStates);
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof PrimariesRetrieved) && Intrinsics.areEqual(this.primaryStates, ((PrimariesRetrieved) other).primaryStates);
            }

            @NotNull
            public final DasPrimaryStates getPrimaryStates() {
                return this.primaryStates;
            }

            public int hashCode() {
                return this.primaryStates.hashCode();
            }

            @NotNull
            public String toString() {
                return "PrimariesRetrieved(primaryStates=" + this.primaryStates + ")";
            }
        }

        public /* synthetic */ UiState(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private UiState() {
        }

        @Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0016\b\u0002\u0010\u0004\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0005¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\u0017\u0010\u000f\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0005HÆ\u0003J+\u0010\u0010\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u0016\b\u0002\u0010\u0004\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u001f\u0010\u0004\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u0019"}, d2 = {"Lcom/disney/wdpro/ma/das/ui/booking/DasBookingFlowViewModel$UiState$Error;", "Lcom/disney/wdpro/ma/das/ui/booking/DasBookingFlowViewModel$UiState;", "errorType", "Lcom/disney/wdpro/ma/das/ui/errors/DasErrors;", "bannerActionListener", "Lkotlin/Function1;", "Lcom/disney/wdpro/ma/support/banner/MABannerAction;", _UrlKt.FRAGMENT_ENCODE_SET, "<init>", "(Lcom/disney/wdpro/ma/das/ui/errors/DasErrors;Lkotlin/jvm/functions/Function1;)V", "getErrorType", "()Lcom/disney/wdpro/ma/das/ui/errors/DasErrors;", "getBannerActionListener", "()Lkotlin/jvm/functions/Function1;", "component1", "component2", "copy", "equals", _UrlKt.FRAGMENT_ENCODE_SET, "other", _UrlKt.FRAGMENT_ENCODE_SET, "hashCode", _UrlKt.FRAGMENT_ENCODE_SET, "toString", _UrlKt.FRAGMENT_ENCODE_SET, "ma-das-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class Error extends UiState {
            public static final int $stable = 8;

            @Nullable
            private final Function1<MABannerAction, Unit> bannerActionListener;

            @NotNull
            private final DasErrors errorType;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public Error(@NotNull DasErrors dasErrors, @Nullable Function1<? super MABannerAction, Unit> function1) {
                super(null);
                Intrinsics.checkNotNullParameter(dasErrors, "errorType");
                this.errorType = dasErrors;
                this.bannerActionListener = function1;
            }

            /* JADX WARN: Multi-variable type inference failed */
            public static /* synthetic */ Error copy$default(Error error, DasErrors dasErrors, Function1 function1, int i, Object obj) {
                if ((i & 1) != 0) {
                    dasErrors = error.errorType;
                }
                if ((i & 2) != 0) {
                    function1 = error.bannerActionListener;
                }
                return error.copy(dasErrors, function1);
            }

            @NotNull
            /* JADX INFO: renamed from: component1, reason: from getter */
            public final DasErrors getErrorType() {
                return this.errorType;
            }

            @Nullable
            public final Function1<MABannerAction, Unit> component2() {
                return this.bannerActionListener;
            }

            @NotNull
            public final Error copy(@NotNull DasErrors errorType, @Nullable Function1<? super MABannerAction, Unit> bannerActionListener) {
                Intrinsics.checkNotNullParameter(errorType, "errorType");
                return new Error(errorType, bannerActionListener);
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof Error)) {
                    return false;
                }
                Error error = (Error) other;
                return Intrinsics.areEqual(this.errorType, error.errorType) && Intrinsics.areEqual(this.bannerActionListener, error.bannerActionListener);
            }

            @Nullable
            public final Function1<MABannerAction, Unit> getBannerActionListener() {
                return this.bannerActionListener;
            }

            @NotNull
            public final DasErrors getErrorType() {
                return this.errorType;
            }

            public int hashCode() {
                int iHashCode = this.errorType.hashCode() * 31;
                Function1<MABannerAction, Unit> function1 = this.bannerActionListener;
                return iHashCode + (function1 == null ? 0 : function1.hashCode());
            }

            @NotNull
            public String toString() {
                return "Error(errorType=" + this.errorType + ", bannerActionListener=" + this.bannerActionListener + ")";
            }

            public /* synthetic */ Error(DasErrors dasErrors, Function1 function1, int i, DefaultConstructorMarker defaultConstructorMarker) {
                this(dasErrors, (i & 2) != 0 ? null : function1);
            }
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.ma.das.ui.booking.DasBookingFlowViewModel$initFlow$1, reason: invalid class name */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", _UrlKt.FRAGMENT_ENCODE_SET, "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.ma.das.ui.booking.DasBookingFlowViewModel$initFlow$1", f = "DasBookingFlowViewModel.kt", i = {}, l = {75, 82, 83}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    @SourceDebugExtension({"SMAP\nDasBookingFlowViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DasBookingFlowViewModel.kt\ncom/disney/wdpro/ma/das/ui/booking/DasBookingFlowViewModel$initFlow$1\n+ 2 Result.kt\ncom/disney/wdpro/ma/support/core/result/ResultKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,113:1\n62#2,2:114\n105#2,6:116\n62#2,2:124\n71#2,2:126\n295#3,2:122\n*S KotlinDebug\n*F\n+ 1 DasBookingFlowViewModel.kt\ncom/disney/wdpro/ma/das/ui/booking/DasBookingFlowViewModel$initFlow$1\n*L\n75#1:114,2\n83#1:116,6\n100#1:124,2\n102#1:126,2\n85#1:122,2\n*E\n"})
    static final class AnonymousClass1 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        Object L$0;
        int label;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return DasBookingFlowViewModel.this.new AnonymousClass1(continuation);
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
        /* JADX WARN: Code duplicated, block: B:27:0x0094  */
        /* JADX WARN: Code duplicated, block: B:30:0x009e  */
        /* JADX WARN: Code duplicated, block: B:31:0x00ab  */
        /* JADX WARN: Code duplicated, block: B:33:0x00af  */
        /* JADX WARN: Code duplicated, block: B:35:0x00b3  */
        /* JADX WARN: Code duplicated, block: B:37:0x00c1  */
        /* JADX WARN: Code duplicated, block: B:39:0x00c5  */
        /* JADX WARN: Code duplicated, block: B:42:0x00e6  */
        /* JADX WARN: Code duplicated, block: B:48:0x0101  */
        /* JADX WARN: Code duplicated, block: B:49:0x010f  */
        /* JADX WARN: Code duplicated, block: B:51:0x0115  */
        /* JADX WARN: Code duplicated, block: B:52:0x0125  */
        /* JADX WARN: Code duplicated, block: B:54:0x012b  */
        /* JADX WARN: Code duplicated, block: B:55:0x0136  */
        /* JADX WARN: Code duplicated, block: B:59:0x0159  */
        /* JADX WARN: Code duplicated, block: B:62:0x0174  */
        /* JADX WARN: Code duplicated, block: B:65:0x0193  */
        /* JADX WARN: Code duplicated, block: B:67:0x0199  */
        /* JADX WARN: Code duplicated, block: B:69:0x00fc A[SYNTHETIC] */
        public final Object invokeSuspend(Object obj) throws NoWhenBranchMatchedException {
            Result result;
            Object selectedPrimaryId;
            Result result2;
            Result.Failure failure;
            DasBookingFlowViewModel dasBookingFlowViewModel;
            String str;
            DasParties dasParties;
            List parties;
            Iterator it;
            Object next;
            DasPrimaryParty dasPrimaryParty;
            Object unknown;
            Result.Failure success;
            Result.Failure failure2;
            DasBookingFlowViewModel dasBookingFlowViewModel2;
            DasBookingFlowViewModel dasBookingFlowViewModel3;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                DasBookingFlowViewModel.this._state.setValue(UiState.Loading.INSTANCE);
                DasBookingFlowViewModel.this.userEligibilityCache.invalidate();
                DasUserEligibilityRepository dasUserEligibilityRepository = DasBookingFlowViewModel.this.userEligibilityRepository;
                this.label = 1;
                obj = dasUserEligibilityRepository.getUserEligibility(this);
                if (obj != coroutine_suspended) {
                }
                return coroutine_suspended;
            }
            if (i == 1) {
                ResultKt.throwOnFailure(obj);
            } else {
                if (i == 2) {
                    ResultKt.throwOnFailure(obj);
                    result = (Result) obj;
                    DasSelectedPartyCache dasSelectedPartyCache = DasBookingFlowViewModel.this.selectedPartyCache;
                    this.L$0 = result;
                    this.label = 3;
                    selectedPrimaryId = dasSelectedPartyCache.getSelectedPrimaryId(this);
                    if (selectedPrimaryId != coroutine_suspended) {
                        result2 = result;
                        obj = selectedPrimaryId;
                    }
                    return coroutine_suspended;
                }
                if (i != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                result2 = (Result) this.L$0;
                ResultKt.throwOnFailure(obj);
            }
            failure = (Result) obj;
            dasBookingFlowViewModel = DasBookingFlowViewModel.this;
            if (result2 instanceof Result.Failure) {
                failure2 = new Result.Failure(((Result.Failure) result2).getException());
            } else {
                if (result2 instanceof Result.Success) {
                    throw new NoWhenBranchMatchedException();
                }
                if (failure instanceof Result.Failure) {
                    success = new Result.Failure(failure.getException());
                } else {
                    if (failure instanceof Result.Success) {
                        throw new NoWhenBranchMatchedException();
                    }
                    Object data = ((Result.Success) result2).getData();
                    str = (String) ((Result.Success) failure).getData();
                    dasParties = (DasParties) data;
                    parties = dasParties.getParties();
                    it = parties.iterator();
                    do {
                        if (it.hasNext()) {
                            next = null;
                            break;
                        }
                        next = it.next();
                    } while (!Intrinsics.areEqual(((DasPrimaryParty) next).getPrimaryGuest().getGuestId(), str));
                    dasPrimaryParty = (DasPrimaryParty) next;
                    if (dasPrimaryParty != null) {
                        unknown = new DasPrimaryStates.SinglePrimary(dasParties.getBookingGuestId(), dasPrimaryParty, dasParties.getParties());
                    } else if (parties.size() == 1) {
                        unknown = new DasPrimaryStates.SinglePrimary(dasParties.getBookingGuestId(), (DasPrimaryParty) CollectionsKt.first(parties), parties);
                    } else if (parties.size() > 1) {
                        unknown = new DasPrimaryStates.MultiplePrimary(str, dasParties.getBookingGuestId(), parties);
                    } else {
                        unknown = new DasPrimaryStates.Unknown(new DasErrors.PartyRetrievalFailure(new Throwable("No parties found")), new DasBookingFlowViewModel$initFlow$1$partiesResult$1$1(dasBookingFlowViewModel));
                    }
                    success = new Result.Success(unknown);
                }
                failure2 = success;
            }
            dasBookingFlowViewModel2 = DasBookingFlowViewModel.this;
            if (failure2 instanceof Result.Success) {
                dasBookingFlowViewModel2._state.setValue(new UiState.PrimariesRetrieved((DasPrimaryStates) ((Result.Success) failure2).getData()));
            }
            dasBookingFlowViewModel3 = DasBookingFlowViewModel.this;
            if (failure2 instanceof Result.Failure) {
                dasBookingFlowViewModel3._state.setValue(new UiState.Error(new DasErrors.PartyRetrievalFailure(failure2.getException()), new DasBookingFlowViewModel$initFlow$1$3$1(dasBookingFlowViewModel3)));
            }
            return Unit.INSTANCE;
            Result.Success success2 = (Result) obj;
            DasBookingFlowViewModel dasBookingFlowViewModel4 = DasBookingFlowViewModel.this;
            if ((success2 instanceof Result.Success) && !((FdsUserEligibilityResponse) success2.getData()).getEligible()) {
                dasBookingFlowViewModel4._state.setValue(UiState.Dismiss.INSTANCE);
                return Unit.INSTANCE;
            }
            DasPartyRepository dasPartyRepository = DasBookingFlowViewModel.this.partyRepository;
            this.label = 2;
            obj = dasPartyRepository.getParties(this);
            if (obj != coroutine_suspended) {
                result = (Result) obj;
                DasSelectedPartyCache dasSelectedPartyCache2 = DasBookingFlowViewModel.this.selectedPartyCache;
                this.L$0 = result;
                this.label = 3;
                selectedPrimaryId = dasSelectedPartyCache2.getSelectedPrimaryId(this);
                if (selectedPrimaryId != coroutine_suspended) {
                    result2 = result;
                    obj = selectedPrimaryId;
                    failure = (Result) obj;
                    dasBookingFlowViewModel = DasBookingFlowViewModel.this;
                    if (result2 instanceof Result.Failure) {
                        failure2 = new Result.Failure(((Result.Failure) result2).getException());
                    } else {
                        if (result2 instanceof Result.Success) {
                            throw new NoWhenBranchMatchedException();
                        }
                        if (failure instanceof Result.Failure) {
                            success = new Result.Failure(failure.getException());
                        } else {
                            if (failure instanceof Result.Success) {
                                throw new NoWhenBranchMatchedException();
                            }
                            Object data2 = ((Result.Success) result2).getData();
                            str = (String) ((Result.Success) failure).getData();
                            dasParties = (DasParties) data2;
                            parties = dasParties.getParties();
                            it = parties.iterator();
                            do {
                                if (it.hasNext()) {
                                    next = null;
                                    break;
                                }
                                next = it.next();
                            } while (!Intrinsics.areEqual(((DasPrimaryParty) next).getPrimaryGuest().getGuestId(), str));
                            dasPrimaryParty = (DasPrimaryParty) next;
                            if (dasPrimaryParty != null) {
                                unknown = new DasPrimaryStates.SinglePrimary(dasParties.getBookingGuestId(), dasPrimaryParty, dasParties.getParties());
                            } else if (parties.size() == 1) {
                                unknown = new DasPrimaryStates.SinglePrimary(dasParties.getBookingGuestId(), (DasPrimaryParty) CollectionsKt.first(parties), parties);
                            } else if (parties.size() > 1) {
                                unknown = new DasPrimaryStates.MultiplePrimary(str, dasParties.getBookingGuestId(), parties);
                            } else {
                                unknown = new DasPrimaryStates.Unknown(new DasErrors.PartyRetrievalFailure(new Throwable("No parties found")), new DasBookingFlowViewModel$initFlow$1$partiesResult$1$1(dasBookingFlowViewModel));
                            }
                            success = new Result.Success(unknown);
                        }
                        failure2 = success;
                    }
                    dasBookingFlowViewModel2 = DasBookingFlowViewModel.this;
                    if (failure2 instanceof Result.Success) {
                        dasBookingFlowViewModel2._state.setValue(new UiState.PrimariesRetrieved((DasPrimaryStates) ((Result.Success) failure2).getData()));
                    }
                    dasBookingFlowViewModel3 = DasBookingFlowViewModel.this;
                    if (failure2 instanceof Result.Failure) {
                        dasBookingFlowViewModel3._state.setValue(new UiState.Error(new DasErrors.PartyRetrievalFailure(failure2.getException()), new DasBookingFlowViewModel$initFlow$1$3$1(dasBookingFlowViewModel3)));
                    }
                    return Unit.INSTANCE;
                }
            }
            return coroutine_suspended;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Inject
    public DasBookingFlowViewModel(@NotNull DasPartyRepository dasPartyRepository, @NotNull DasSelectedPartyCache dasSelectedPartyCache, @NotNull DasUserEligibilityRepository dasUserEligibilityRepository, @NotNull FdsUserEligibilityCache fdsUserEligibilityCache) {
        Intrinsics.checkNotNullParameter(dasPartyRepository, "partyRepository");
        Intrinsics.checkNotNullParameter(dasSelectedPartyCache, "selectedPartyCache");
        Intrinsics.checkNotNullParameter(dasUserEligibilityRepository, "userEligibilityRepository");
        Intrinsics.checkNotNullParameter(fdsUserEligibilityCache, "userEligibilityCache");
        this.partyRepository = dasPartyRepository;
        this.selectedPartyCache = dasSelectedPartyCache;
        this.userEligibilityRepository = dasUserEligibilityRepository;
        this.userEligibilityCache = fdsUserEligibilityCache;
        this._state = new r0<>();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void retryPartyRetrieval(MABannerAction action) {
        if (action instanceof MABannerAction.Retry) {
            initFlow();
        }
    }

    @NotNull
    public final m0<UiState> getState() {
        return this._state;
    }

    @NotNull
    public final f2 initFlow() {
        return i.d(s1.a(this), (CoroutineContext) null, (kotlinx.coroutines.r0) null, new AnonymousClass1(null), 3, (Object) null);
    }
}
