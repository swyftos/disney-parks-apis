package com.disney.wdpro.ma.orion.ui.routing.purchase.individual;

import androidx.lifecycle.m0;
import androidx.lifecycle.r0;
import androidx.lifecycle.r1;
import androidx.lifecycle.s1;
import com.disney.wdpro.analytics.o;
import com.disney.wdpro.ma.orion.cms.dynamicdata.common.OrionCommonContentRepository;
import com.disney.wdpro.ma.orion.cms.dynamicdata.common.OrionCommonScreenContent;
import com.disney.wdpro.ma.orion.domain.repositories.guest.OrionGuestsRepository;
import com.disney.wdpro.ma.orion.domain.repositories.guest.model.OrionGuests;
import com.disney.wdpro.ma.orion.domain.repositories.model.common.OrionProductType;
import com.disney.wdpro.ma.orion.domain.repositories.model.common.OrionUserEligibility;
import com.disney.wdpro.ma.orion.domain.usecases.OrionGetUserEligibilityUseCase;
import com.disney.wdpro.ma.orion.ui.R;
import com.disney.wdpro.ma.orion.ui.common.enums.OrionAdmissionType;
import com.disney.wdpro.ma.orion.ui.common.extensions.AdmissionTypeExtensionsKt;
import com.disney.wdpro.ma.orion.ui.common.models.OrionFacilityInfo;
import com.disney.wdpro.ma.orion.ui.common.models.OrionFullScreenLoaderConfig;
import com.disney.wdpro.ma.orion.ui.common.models.OrionGuestModel;
import com.disney.wdpro.ma.orion.ui.common.models.OrionGuestModelKt;
import com.disney.wdpro.ma.orion.ui.jam.commons.enums.OrionConflictType;
import com.disney.wdpro.ma.orion.ui.routing.purchase.individual.navigation.OrionIndividualRoutingFragmentNavData;
import com.disney.wdpro.ma.orion.ui.routing.purchase.individual.navigation.OrionIndividualRoutingNavOutputs;
import com.disney.wdpro.ma.support.assets.MAAssetType;
import com.disney.wdpro.ma.support.core.result.Result;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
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
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.i;
import kotlinx.coroutines.p0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001:\u0001+B1\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ\u001b\u0010\u0012\u001a\u00020\u00112\n\u0010\u0010\u001a\u00060\u000ej\u0002`\u000fH\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u0015\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0015\u001a\u00020\u0014¢\u0006\u0004\b\u0017\u0010\u0018J\u0015\u0010\u001b\u001a\u00020\u00162\u0006\u0010\u001a\u001a\u00020\u0019¢\u0006\u0004\b\u001b\u0010\u001cR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u001dR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u001eR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u001fR\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010 R\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010!R\u0016\u0010\u0015\u001a\u00020\u00148\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0015\u0010\"R\u001a\u0010%\u001a\b\u0012\u0004\u0012\u00020$0#8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b%\u0010&R\u0017\u0010*\u001a\b\u0012\u0004\u0012\u00020$0'8F¢\u0006\u0006\u001a\u0004\b(\u0010)¨\u0006,"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/routing/purchase/individual/OrionIndividualRoutingViewModel;", "Landroidx/lifecycle/r1;", "Lcom/disney/wdpro/analytics/o;", "crashHelper", "Lcom/disney/wdpro/ma/orion/domain/repositories/guest/OrionGuestsRepository;", "guestRepository", "Lcom/disney/wdpro/ma/orion/domain/usecases/OrionGetUserEligibilityUseCase;", "getUserEligibilityUseCase", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/common/OrionCommonContentRepository;", "orionCommonContentRepository", "Lcom/disney/wdpro/ma/orion/ui/routing/purchase/individual/navigation/OrionIndividualRoutingNavOutputs;", "orionEligibilityNavOutputs", "<init>", "(Lcom/disney/wdpro/analytics/o;Lcom/disney/wdpro/ma/orion/domain/repositories/guest/OrionGuestsRepository;Lcom/disney/wdpro/ma/orion/domain/usecases/OrionGetUserEligibilityUseCase;Lcom/disney/wdpro/ma/orion/cms/dynamicdata/common/OrionCommonContentRepository;Lcom/disney/wdpro/ma/orion/ui/routing/purchase/individual/navigation/OrionIndividualRoutingNavOutputs;)V", "Lcom/disney/wdpro/ma/orion/domain/repositories/guest/model/OrionGuestModel;", "Lcom/disney/wdpro/ma/orion/ui/routing/purchase/individual/OrionGuestDomainModel;", "it", "Lcom/disney/wdpro/ma/orion/ui/common/models/OrionGuestModel;", "mapToOrionGuestModel", "(Lcom/disney/wdpro/ma/orion/domain/repositories/guest/model/OrionGuestModel;)Lcom/disney/wdpro/ma/orion/ui/common/models/OrionGuestModel;", "Lcom/disney/wdpro/ma/orion/ui/routing/purchase/individual/navigation/OrionIndividualRoutingFragmentNavData;", "navData", "", "initFlow", "(Lcom/disney/wdpro/ma/orion/ui/routing/purchase/individual/navigation/OrionIndividualRoutingFragmentNavData;)V", "Lcom/disney/wdpro/ma/orion/ui/routing/purchase/individual/OrionIndividualRoutingViewModel$UIState$EligibilityReceived;", "data", "handleEligibilityData", "(Lcom/disney/wdpro/ma/orion/ui/routing/purchase/individual/OrionIndividualRoutingViewModel$UIState$EligibilityReceived;)V", "Lcom/disney/wdpro/analytics/o;", "Lcom/disney/wdpro/ma/orion/domain/repositories/guest/OrionGuestsRepository;", "Lcom/disney/wdpro/ma/orion/domain/usecases/OrionGetUserEligibilityUseCase;", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/common/OrionCommonContentRepository;", "Lcom/disney/wdpro/ma/orion/ui/routing/purchase/individual/navigation/OrionIndividualRoutingNavOutputs;", "Lcom/disney/wdpro/ma/orion/ui/routing/purchase/individual/navigation/OrionIndividualRoutingFragmentNavData;", "Landroidx/lifecycle/r0;", "Lcom/disney/wdpro/ma/orion/ui/routing/purchase/individual/OrionIndividualRoutingViewModel$UIState;", "_state", "Landroidx/lifecycle/r0;", "Landroidx/lifecycle/m0;", "getState", "()Landroidx/lifecycle/m0;", "state", "UIState", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nOrionIndividualRoutingViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OrionIndividualRoutingViewModel.kt\ncom/disney/wdpro/ma/orion/ui/routing/purchase/individual/OrionIndividualRoutingViewModel\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,158:1\n774#2:159\n865#2,2:160\n*S KotlinDebug\n*F\n+ 1 OrionIndividualRoutingViewModel.kt\ncom/disney/wdpro/ma/orion/ui/routing/purchase/individual/OrionIndividualRoutingViewModel\n*L\n126#1:159\n126#1:160,2\n*E\n"})
public final class OrionIndividualRoutingViewModel extends r1 {
    public static final int $stable = 8;

    @NotNull
    private final r0<UIState> _state;

    @NotNull
    private final o crashHelper;

    @NotNull
    private final OrionGetUserEligibilityUseCase getUserEligibilityUseCase;

    @NotNull
    private final OrionGuestsRepository guestRepository;
    private OrionIndividualRoutingFragmentNavData navData;

    @NotNull
    private final OrionCommonContentRepository orionCommonContentRepository;

    @NotNull
    private final OrionIndividualRoutingNavOutputs orionEligibilityNavOutputs;

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0003\u0004\u0005\u0006B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0003\u0007\b\t¨\u0006\n"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/routing/purchase/individual/OrionIndividualRoutingViewModel$UIState;", "", "<init>", "()V", "Loading", "EligibilityReceived", "Failure", "Lcom/disney/wdpro/ma/orion/ui/routing/purchase/individual/OrionIndividualRoutingViewModel$UIState$EligibilityReceived;", "Lcom/disney/wdpro/ma/orion/ui/routing/purchase/individual/OrionIndividualRoutingViewModel$UIState$Failure;", "Lcom/disney/wdpro/ma/orion/ui/routing/purchase/individual/OrionIndividualRoutingViewModel$UIState$Loading;", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static abstract class UIState {
        public static final int $stable = 0;

        @Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B3\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007\u0012\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\u0004\b\n\u0010\u000bJ\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0005HÆ\u0003J\u000f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\b0\u0007HÆ\u0003J\u000f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\b0\u0007HÆ\u0003J=\u0010\u0017\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\u000e\b\u0002\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0007HÆ\u0001J\u0013\u0010\u0018\u001a\u00020\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u001bHÖ\u0003J\t\u0010\u001c\u001a\u00020\u001dHÖ\u0001J\t\u0010\u001e\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0017\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0011¨\u0006\u001f"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/routing/purchase/individual/OrionIndividualRoutingViewModel$UIState$EligibilityReceived;", "Lcom/disney/wdpro/ma/orion/ui/routing/purchase/individual/OrionIndividualRoutingViewModel$UIState;", "eligibility", "Lcom/disney/wdpro/ma/orion/domain/repositories/model/common/OrionUserEligibility;", "primaryGuestId", "", "eligibleGuests", "", "Lcom/disney/wdpro/ma/orion/ui/common/models/OrionGuestModel;", "ineligibleGuests", "<init>", "(Lcom/disney/wdpro/ma/orion/domain/repositories/model/common/OrionUserEligibility;Ljava/lang/String;Ljava/util/List;Ljava/util/List;)V", "getEligibility", "()Lcom/disney/wdpro/ma/orion/domain/repositories/model/common/OrionUserEligibility;", "getPrimaryGuestId", "()Ljava/lang/String;", "getEligibleGuests", "()Ljava/util/List;", "getIneligibleGuests", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "", "hashCode", "", "toString", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class EligibilityReceived extends UIState {
            public static final int $stable = 8;

            @NotNull
            private final OrionUserEligibility eligibility;

            @NotNull
            private final List<OrionGuestModel> eligibleGuests;

            @NotNull
            private final List<OrionGuestModel> ineligibleGuests;

            @NotNull
            private final String primaryGuestId;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public EligibilityReceived(@NotNull OrionUserEligibility orionUserEligibility, @NotNull String str, @NotNull List<OrionGuestModel> list, @NotNull List<OrionGuestModel> list2) {
                super(null);
                Intrinsics.checkNotNullParameter(orionUserEligibility, "eligibility");
                Intrinsics.checkNotNullParameter(str, "primaryGuestId");
                Intrinsics.checkNotNullParameter(list, "eligibleGuests");
                Intrinsics.checkNotNullParameter(list2, "ineligibleGuests");
                this.eligibility = orionUserEligibility;
                this.primaryGuestId = str;
                this.eligibleGuests = list;
                this.ineligibleGuests = list2;
            }

            /* JADX WARN: Multi-variable type inference failed */
            public static /* synthetic */ EligibilityReceived copy$default(EligibilityReceived eligibilityReceived, OrionUserEligibility orionUserEligibility, String str, List list, List list2, int i, Object obj) {
                if ((i & 1) != 0) {
                    orionUserEligibility = eligibilityReceived.eligibility;
                }
                if ((i & 2) != 0) {
                    str = eligibilityReceived.primaryGuestId;
                }
                if ((i & 4) != 0) {
                    list = eligibilityReceived.eligibleGuests;
                }
                if ((i & 8) != 0) {
                    list2 = eligibilityReceived.ineligibleGuests;
                }
                return eligibilityReceived.copy(orionUserEligibility, str, list, list2);
            }

            @NotNull
            /* JADX INFO: renamed from: component1, reason: from getter */
            public final OrionUserEligibility getEligibility() {
                return this.eligibility;
            }

            @NotNull
            /* JADX INFO: renamed from: component2, reason: from getter */
            public final String getPrimaryGuestId() {
                return this.primaryGuestId;
            }

            @NotNull
            public final List<OrionGuestModel> component3() {
                return this.eligibleGuests;
            }

            @NotNull
            public final List<OrionGuestModel> component4() {
                return this.ineligibleGuests;
            }

            @NotNull
            public final EligibilityReceived copy(@NotNull OrionUserEligibility eligibility, @NotNull String primaryGuestId, @NotNull List<OrionGuestModel> eligibleGuests, @NotNull List<OrionGuestModel> ineligibleGuests) {
                Intrinsics.checkNotNullParameter(eligibility, "eligibility");
                Intrinsics.checkNotNullParameter(primaryGuestId, "primaryGuestId");
                Intrinsics.checkNotNullParameter(eligibleGuests, "eligibleGuests");
                Intrinsics.checkNotNullParameter(ineligibleGuests, "ineligibleGuests");
                return new EligibilityReceived(eligibility, primaryGuestId, eligibleGuests, ineligibleGuests);
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof EligibilityReceived)) {
                    return false;
                }
                EligibilityReceived eligibilityReceived = (EligibilityReceived) other;
                return Intrinsics.areEqual(this.eligibility, eligibilityReceived.eligibility) && Intrinsics.areEqual(this.primaryGuestId, eligibilityReceived.primaryGuestId) && Intrinsics.areEqual(this.eligibleGuests, eligibilityReceived.eligibleGuests) && Intrinsics.areEqual(this.ineligibleGuests, eligibilityReceived.ineligibleGuests);
            }

            @NotNull
            public final OrionUserEligibility getEligibility() {
                return this.eligibility;
            }

            @NotNull
            public final List<OrionGuestModel> getEligibleGuests() {
                return this.eligibleGuests;
            }

            @NotNull
            public final List<OrionGuestModel> getIneligibleGuests() {
                return this.ineligibleGuests;
            }

            @NotNull
            public final String getPrimaryGuestId() {
                return this.primaryGuestId;
            }

            public int hashCode() {
                return (((((this.eligibility.hashCode() * 31) + this.primaryGuestId.hashCode()) * 31) + this.eligibleGuests.hashCode()) * 31) + this.ineligibleGuests.hashCode();
            }

            @NotNull
            public String toString() {
                return "EligibilityReceived(eligibility=" + this.eligibility + ", primaryGuestId=" + this.primaryGuestId + ", eligibleGuests=" + this.eligibleGuests + ", ineligibleGuests=" + this.ineligibleGuests + ")";
            }
        }

        @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0003\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0016"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/routing/purchase/individual/OrionIndividualRoutingViewModel$UIState$Failure;", "Lcom/disney/wdpro/ma/orion/ui/routing/purchase/individual/OrionIndividualRoutingViewModel$UIState;", "msg", "", "throwable", "", "<init>", "(Ljava/lang/String;Ljava/lang/Throwable;)V", "getMsg", "()Ljava/lang/String;", "getThrowable", "()Ljava/lang/Throwable;", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class Failure extends UIState {
            public static final int $stable = 8;

            @NotNull
            private final String msg;

            @NotNull
            private final Throwable throwable;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public Failure(@NotNull String str, @NotNull Throwable th) {
                super(null);
                Intrinsics.checkNotNullParameter(str, "msg");
                Intrinsics.checkNotNullParameter(th, "throwable");
                this.msg = str;
                this.throwable = th;
            }

            public static /* synthetic */ Failure copy$default(Failure failure, String str, Throwable th, int i, Object obj) {
                if ((i & 1) != 0) {
                    str = failure.msg;
                }
                if ((i & 2) != 0) {
                    th = failure.throwable;
                }
                return failure.copy(str, th);
            }

            @NotNull
            /* JADX INFO: renamed from: component1, reason: from getter */
            public final String getMsg() {
                return this.msg;
            }

            @NotNull
            /* JADX INFO: renamed from: component2, reason: from getter */
            public final Throwable getThrowable() {
                return this.throwable;
            }

            @NotNull
            public final Failure copy(@NotNull String msg, @NotNull Throwable throwable) {
                Intrinsics.checkNotNullParameter(msg, "msg");
                Intrinsics.checkNotNullParameter(throwable, "throwable");
                return new Failure(msg, throwable);
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof Failure)) {
                    return false;
                }
                Failure failure = (Failure) other;
                return Intrinsics.areEqual(this.msg, failure.msg) && Intrinsics.areEqual(this.throwable, failure.throwable);
            }

            @NotNull
            public final String getMsg() {
                return this.msg;
            }

            @NotNull
            public final Throwable getThrowable() {
                return this.throwable;
            }

            public int hashCode() {
                return (this.msg.hashCode() * 31) + this.throwable.hashCode();
            }

            @NotNull
            public String toString() {
                return "Failure(msg=" + this.msg + ", throwable=" + this.throwable + ")";
            }
        }

        @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/routing/purchase/individual/OrionIndividualRoutingViewModel$UIState$Loading;", "Lcom/disney/wdpro/ma/orion/ui/routing/purchase/individual/OrionIndividualRoutingViewModel$UIState;", "loaderConfig", "Lcom/disney/wdpro/ma/orion/ui/common/models/OrionFullScreenLoaderConfig;", "<init>", "(Lcom/disney/wdpro/ma/orion/ui/common/models/OrionFullScreenLoaderConfig;)V", "getLoaderConfig", "()Lcom/disney/wdpro/ma/orion/ui/common/models/OrionFullScreenLoaderConfig;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class Loading extends UIState {
            public static final int $stable = 8;

            @NotNull
            private final OrionFullScreenLoaderConfig loaderConfig;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public Loading(@NotNull OrionFullScreenLoaderConfig orionFullScreenLoaderConfig) {
                super(null);
                Intrinsics.checkNotNullParameter(orionFullScreenLoaderConfig, "loaderConfig");
                this.loaderConfig = orionFullScreenLoaderConfig;
            }

            public static /* synthetic */ Loading copy$default(Loading loading, OrionFullScreenLoaderConfig orionFullScreenLoaderConfig, int i, Object obj) {
                if ((i & 1) != 0) {
                    orionFullScreenLoaderConfig = loading.loaderConfig;
                }
                return loading.copy(orionFullScreenLoaderConfig);
            }

            @NotNull
            /* JADX INFO: renamed from: component1, reason: from getter */
            public final OrionFullScreenLoaderConfig getLoaderConfig() {
                return this.loaderConfig;
            }

            @NotNull
            public final Loading copy(@NotNull OrionFullScreenLoaderConfig loaderConfig) {
                Intrinsics.checkNotNullParameter(loaderConfig, "loaderConfig");
                return new Loading(loaderConfig);
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof Loading) && Intrinsics.areEqual(this.loaderConfig, ((Loading) other).loaderConfig);
            }

            @NotNull
            public final OrionFullScreenLoaderConfig getLoaderConfig() {
                return this.loaderConfig;
            }

            public int hashCode() {
                return this.loaderConfig.hashCode();
            }

            @NotNull
            public String toString() {
                return "Loading(loaderConfig=" + this.loaderConfig + ")";
            }
        }

        public /* synthetic */ UIState(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private UIState() {
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.ma.orion.ui.routing.purchase.individual.OrionIndividualRoutingViewModel$initFlow$1, reason: invalid class name */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.ma.orion.ui.routing.purchase.individual.OrionIndividualRoutingViewModel$initFlow$1", f = "OrionIndividualRoutingViewModel.kt", i = {0, 0, 0, 1, 1, 1, 1, 1, 1, 1, 2, 2, 2, 2, 2, 2, 2, 2}, l = {71, 82, 84}, m = "invokeSuspend", n = {"crashHelper$iv", "$i$f$runCatchingWith", "$i$a$-runCatchingWith-OrionIndividualRoutingViewModel$initFlow$1$1", "crashHelper$iv", "$this$onSuccess$iv", "commonModel", "$i$f$runCatchingWith", "$i$a$-runCatchingWith-OrionIndividualRoutingViewModel$initFlow$1$1", "$i$f$onSuccess", "$i$a$-onSuccess-OrionIndividualRoutingViewModel$initFlow$1$1$1", "crashHelper$iv", "$this$onSuccess$iv", "commonModel", "userEligibilityResult", "$i$f$runCatchingWith", "$i$a$-runCatchingWith-OrionIndividualRoutingViewModel$initFlow$1$1", "$i$f$onSuccess", "$i$a$-onSuccess-OrionIndividualRoutingViewModel$initFlow$1$1$1"}, s = {"L$0", "I$0", "I$1", "L$0", "L$3", "L$4", "I$0", "I$1", "I$2", "I$3", "L$0", "L$2", "L$3", "L$4", "I$0", "I$1", "I$2", "I$3"}, v = 1)
    @SourceDebugExtension({"SMAP\nOrionIndividualRoutingViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OrionIndividualRoutingViewModel.kt\ncom/disney/wdpro/ma/orion/ui/routing/purchase/individual/OrionIndividualRoutingViewModel$initFlow$1\n+ 2 MAResultExtensions.kt\ncom/disney/wdpro/ma/support/core/result/MAResultExtensionsKt\n+ 3 Result.kt\ncom/disney/wdpro/ma/support/core/result/ResultKt\n+ 4 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,158:1\n27#2,2:159\n29#2,3:183\n62#3:161\n105#3,6:162\n62#3,2:176\n71#3,2:178\n63#3:180\n71#3,2:181\n1563#4:168\n1634#4,3:169\n1563#4:172\n1634#4,3:173\n*S KotlinDebug\n*F\n+ 1 OrionIndividualRoutingViewModel.kt\ncom/disney/wdpro/ma/orion/ui/routing/purchase/individual/OrionIndividualRoutingViewModel$initFlow$1\n*L\n70#1:159,2\n70#1:183,3\n72#1:161\n85#1:162,6\n93#1:176,2\n95#1:178,2\n72#1:180\n99#1:181,2\n86#1:168\n86#1:169,3\n89#1:172\n89#1:173,3\n*E\n"})
    static final class AnonymousClass1 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        final /* synthetic */ OrionIndividualRoutingFragmentNavData $navData;
        int I$0;
        int I$1;
        int I$2;
        int I$3;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(OrionIndividualRoutingFragmentNavData orionIndividualRoutingFragmentNavData, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$navData = orionIndividualRoutingFragmentNavData;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return OrionIndividualRoutingViewModel.this.new AnonymousClass1(this.$navData, continuation);
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
        /* JADX WARN: Code duplicated, block: B:38:0x016b  */
        /* JADX WARN: Code duplicated, block: B:41:0x0175 A[Catch: Exception -> 0x0033, TryCatch #4 {Exception -> 0x0033, blocks: (B:8:0x002a, B:39:0x016f, B:41:0x0175, B:58:0x0209, B:60:0x020d, B:61:0x021d, B:63:0x0221, B:42:0x0182, B:44:0x0186, B:46:0x018a, B:47:0x0197, B:49:0x019b, B:50:0x01c0, B:52:0x01c6, B:53:0x01d4, B:54:0x01e7, B:56:0x01ed, B:57:0x01fb, B:65:0x0237, B:66:0x023c, B:67:0x023d, B:68:0x0242), top: B:89:0x002a }] */
        /* JADX WARN: Code duplicated, block: B:42:0x0182 A[Catch: Exception -> 0x0033, TryCatch #4 {Exception -> 0x0033, blocks: (B:8:0x002a, B:39:0x016f, B:41:0x0175, B:58:0x0209, B:60:0x020d, B:61:0x021d, B:63:0x0221, B:42:0x0182, B:44:0x0186, B:46:0x018a, B:47:0x0197, B:49:0x019b, B:50:0x01c0, B:52:0x01c6, B:53:0x01d4, B:54:0x01e7, B:56:0x01ed, B:57:0x01fb, B:65:0x0237, B:66:0x023c, B:67:0x023d, B:68:0x0242), top: B:89:0x002a }] */
        /* JADX WARN: Code duplicated, block: B:44:0x0186 A[Catch: Exception -> 0x0033, TryCatch #4 {Exception -> 0x0033, blocks: (B:8:0x002a, B:39:0x016f, B:41:0x0175, B:58:0x0209, B:60:0x020d, B:61:0x021d, B:63:0x0221, B:42:0x0182, B:44:0x0186, B:46:0x018a, B:47:0x0197, B:49:0x019b, B:50:0x01c0, B:52:0x01c6, B:53:0x01d4, B:54:0x01e7, B:56:0x01ed, B:57:0x01fb, B:65:0x0237, B:66:0x023c, B:67:0x023d, B:68:0x0242), top: B:89:0x002a }] */
        /* JADX WARN: Code duplicated, block: B:46:0x018a A[Catch: Exception -> 0x0033, TryCatch #4 {Exception -> 0x0033, blocks: (B:8:0x002a, B:39:0x016f, B:41:0x0175, B:58:0x0209, B:60:0x020d, B:61:0x021d, B:63:0x0221, B:42:0x0182, B:44:0x0186, B:46:0x018a, B:47:0x0197, B:49:0x019b, B:50:0x01c0, B:52:0x01c6, B:53:0x01d4, B:54:0x01e7, B:56:0x01ed, B:57:0x01fb, B:65:0x0237, B:66:0x023c, B:67:0x023d, B:68:0x0242), top: B:89:0x002a }] */
        /* JADX WARN: Code duplicated, block: B:47:0x0197 A[Catch: Exception -> 0x0033, TryCatch #4 {Exception -> 0x0033, blocks: (B:8:0x002a, B:39:0x016f, B:41:0x0175, B:58:0x0209, B:60:0x020d, B:61:0x021d, B:63:0x0221, B:42:0x0182, B:44:0x0186, B:46:0x018a, B:47:0x0197, B:49:0x019b, B:50:0x01c0, B:52:0x01c6, B:53:0x01d4, B:54:0x01e7, B:56:0x01ed, B:57:0x01fb, B:65:0x0237, B:66:0x023c, B:67:0x023d, B:68:0x0242), top: B:89:0x002a }] */
        /* JADX WARN: Code duplicated, block: B:49:0x019b A[Catch: Exception -> 0x0033, TryCatch #4 {Exception -> 0x0033, blocks: (B:8:0x002a, B:39:0x016f, B:41:0x0175, B:58:0x0209, B:60:0x020d, B:61:0x021d, B:63:0x0221, B:42:0x0182, B:44:0x0186, B:46:0x018a, B:47:0x0197, B:49:0x019b, B:50:0x01c0, B:52:0x01c6, B:53:0x01d4, B:54:0x01e7, B:56:0x01ed, B:57:0x01fb, B:65:0x0237, B:66:0x023c, B:67:0x023d, B:68:0x0242), top: B:89:0x002a }] */
        /* JADX WARN: Code duplicated, block: B:52:0x01c6 A[Catch: Exception -> 0x0033, LOOP:0: B:50:0x01c0->B:52:0x01c6, LOOP_END, TryCatch #4 {Exception -> 0x0033, blocks: (B:8:0x002a, B:39:0x016f, B:41:0x0175, B:58:0x0209, B:60:0x020d, B:61:0x021d, B:63:0x0221, B:42:0x0182, B:44:0x0186, B:46:0x018a, B:47:0x0197, B:49:0x019b, B:50:0x01c0, B:52:0x01c6, B:53:0x01d4, B:54:0x01e7, B:56:0x01ed, B:57:0x01fb, B:65:0x0237, B:66:0x023c, B:67:0x023d, B:68:0x0242), top: B:89:0x002a }] */
        /* JADX WARN: Code duplicated, block: B:56:0x01ed A[Catch: Exception -> 0x0033, LOOP:1: B:54:0x01e7->B:56:0x01ed, LOOP_END, TryCatch #4 {Exception -> 0x0033, blocks: (B:8:0x002a, B:39:0x016f, B:41:0x0175, B:58:0x0209, B:60:0x020d, B:61:0x021d, B:63:0x0221, B:42:0x0182, B:44:0x0186, B:46:0x018a, B:47:0x0197, B:49:0x019b, B:50:0x01c0, B:52:0x01c6, B:53:0x01d4, B:54:0x01e7, B:56:0x01ed, B:57:0x01fb, B:65:0x0237, B:66:0x023c, B:67:0x023d, B:68:0x0242), top: B:89:0x002a }] */
        /* JADX WARN: Code duplicated, block: B:60:0x020d A[Catch: Exception -> 0x0033, TryCatch #4 {Exception -> 0x0033, blocks: (B:8:0x002a, B:39:0x016f, B:41:0x0175, B:58:0x0209, B:60:0x020d, B:61:0x021d, B:63:0x0221, B:42:0x0182, B:44:0x0186, B:46:0x018a, B:47:0x0197, B:49:0x019b, B:50:0x01c0, B:52:0x01c6, B:53:0x01d4, B:54:0x01e7, B:56:0x01ed, B:57:0x01fb, B:65:0x0237, B:66:0x023c, B:67:0x023d, B:68:0x0242), top: B:89:0x002a }] */
        /* JADX WARN: Code duplicated, block: B:63:0x0221 A[Catch: Exception -> 0x0033, TryCatch #4 {Exception -> 0x0033, blocks: (B:8:0x002a, B:39:0x016f, B:41:0x0175, B:58:0x0209, B:60:0x020d, B:61:0x021d, B:63:0x0221, B:42:0x0182, B:44:0x0186, B:46:0x018a, B:47:0x0197, B:49:0x019b, B:50:0x01c0, B:52:0x01c6, B:53:0x01d4, B:54:0x01e7, B:56:0x01ed, B:57:0x01fb, B:65:0x0237, B:66:0x023c, B:67:0x023d, B:68:0x0242), top: B:89:0x002a }] */
        /* JADX WARN: Code duplicated, block: B:65:0x0237 A[Catch: Exception -> 0x0033, TryCatch #4 {Exception -> 0x0033, blocks: (B:8:0x002a, B:39:0x016f, B:41:0x0175, B:58:0x0209, B:60:0x020d, B:61:0x021d, B:63:0x0221, B:42:0x0182, B:44:0x0186, B:46:0x018a, B:47:0x0197, B:49:0x019b, B:50:0x01c0, B:52:0x01c6, B:53:0x01d4, B:54:0x01e7, B:56:0x01ed, B:57:0x01fb, B:65:0x0237, B:66:0x023c, B:67:0x023d, B:68:0x0242), top: B:89:0x002a }] */
        /* JADX WARN: Code duplicated, block: B:67:0x023d A[Catch: Exception -> 0x0033, TryCatch #4 {Exception -> 0x0033, blocks: (B:8:0x002a, B:39:0x016f, B:41:0x0175, B:58:0x0209, B:60:0x020d, B:61:0x021d, B:63:0x0221, B:42:0x0182, B:44:0x0186, B:46:0x018a, B:47:0x0197, B:49:0x019b, B:50:0x01c0, B:52:0x01c6, B:53:0x01d4, B:54:0x01e7, B:56:0x01ed, B:57:0x01fb, B:65:0x0237, B:66:0x023c, B:67:0x023d, B:68:0x0242), top: B:89:0x002a }] */
        /* JADX WARN: Code duplicated, block: B:75:0x024d A[Catch: Exception -> 0x0246, TryCatch #2 {Exception -> 0x0246, blocks: (B:73:0x0249, B:75:0x024d, B:76:0x0260, B:29:0x00b3, B:31:0x00b9, B:25:0x0097), top: B:85:0x0097 }] */
        public final Object invokeSuspend(Object obj) throws NoWhenBranchMatchedException {
            o oVar;
            Object content;
            OrionIndividualRoutingFragmentNavData orionIndividualRoutingFragmentNavData;
            int i;
            OrionIndividualRoutingViewModel orionIndividualRoutingViewModel;
            int i2;
            Result result;
            OrionCommonScreenContent orionCommonScreenContent;
            Object objInvoke;
            Result result2;
            o oVar2;
            int i3;
            OrionIndividualRoutingViewModel orionIndividualRoutingViewModel2;
            OrionIndividualRoutingFragmentNavData orionIndividualRoutingFragmentNavData2;
            int i4;
            o oVar3;
            Result result3;
            Object guests$default;
            OrionIndividualRoutingViewModel orionIndividualRoutingViewModel3;
            Result result4;
            Result.Failure failure;
            ArrayList arrayList;
            Iterator it;
            ArrayList arrayList2;
            Iterator it2;
            Result.Failure success;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i5 = this.label;
            int i6 = 0;
            if (i5 != 0) {
                if (i5 == 1) {
                    i = this.I$1;
                    int i7 = this.I$0;
                    OrionIndividualRoutingFragmentNavData orionIndividualRoutingFragmentNavData3 = (OrionIndividualRoutingFragmentNavData) this.L$2;
                    OrionIndividualRoutingViewModel orionIndividualRoutingViewModel4 = (OrionIndividualRoutingViewModel) this.L$1;
                    o oVar4 = (o) this.L$0;
                    try {
                        ResultKt.throwOnFailure(obj);
                        orionIndividualRoutingFragmentNavData = orionIndividualRoutingFragmentNavData3;
                        oVar = oVar4;
                        orionIndividualRoutingViewModel = orionIndividualRoutingViewModel4;
                        i2 = i7;
                        content = obj;
                    } catch (Exception e) {
                        e = e;
                        oVar3 = oVar4;
                    }
                } else {
                    if (i5 != 2) {
                        if (i5 != 3) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        Result result5 = (Result) this.L$4;
                        Result result6 = (Result) this.L$2;
                        orionIndividualRoutingViewModel3 = (OrionIndividualRoutingViewModel) this.L$1;
                        oVar3 = (o) this.L$0;
                        try {
                            ResultKt.throwOnFailure(obj);
                            result2 = result6;
                            result4 = result5;
                            guests$default = obj;
                            failure = (Result) guests$default;
                            if (result4 instanceof Result.Failure) {
                                success = new Result.Failure(((Result.Failure) result4).getException());
                            } else {
                                if (!(result4 instanceof Result.Success)) {
                                    throw new NoWhenBranchMatchedException();
                                }
                                if (failure instanceof Result.Failure) {
                                    success = new Result.Failure(failure.getException());
                                } else {
                                    if (!(failure instanceof Result.Success)) {
                                        throw new NoWhenBranchMatchedException();
                                    }
                                    Object data = ((Result.Success) result4).getData();
                                    OrionGuests orionGuests = (OrionGuests) ((Result.Success) failure).getData();
                                    OrionUserEligibility orionUserEligibility = (OrionUserEligibility) data;
                                    List eligibleGuests = orionGuests.getEligibleGuests();
                                    arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(eligibleGuests, 10));
                                    it = eligibleGuests.iterator();
                                    while (it.hasNext()) {
                                        arrayList.add(orionIndividualRoutingViewModel3.mapToOrionGuestModel((com.disney.wdpro.ma.orion.domain.repositories.guest.model.OrionGuestModel) it.next()));
                                    }
                                    List ineligibleGuests = orionGuests.getIneligibleGuests();
                                    arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(ineligibleGuests, 10));
                                    it2 = ineligibleGuests.iterator();
                                    while (it2.hasNext()) {
                                        arrayList2.add(orionIndividualRoutingViewModel3.mapToOrionGuestModel((com.disney.wdpro.ma.orion.domain.repositories.guest.model.OrionGuestModel) it2.next()));
                                    }
                                    success = new Result.Success(new UIState.EligibilityReceived(orionUserEligibility, orionGuests.getPrimaryGuestId(), arrayList, arrayList2));
                                }
                            }
                            if (success instanceof Result.Success) {
                                orionIndividualRoutingViewModel3._state.setValue((UIState.EligibilityReceived) ((Result.Success) success).getData());
                            }
                            if (success instanceof Result.Failure) {
                                orionIndividualRoutingViewModel3._state.setValue(new UIState.Failure("Failed getting user eligibility", success.getException()));
                            }
                            orionIndividualRoutingViewModel = orionIndividualRoutingViewModel3;
                            oVar = oVar3;
                            result = result2;
                            if (result instanceof Result.Failure) {
                                orionIndividualRoutingViewModel._state.setValue(new UIState.Failure("Failed getting user eligibility", ((Result.Failure) result).getException()));
                            }
                            new Result.Success(result);
                        } catch (Exception e2) {
                            e = e2;
                            oVar3.recordHandledException(e);
                            new Result.Failure(e);
                        }
                        return Unit.INSTANCE;
                    }
                    int i8 = this.I$3;
                    int i9 = this.I$2;
                    int i11 = this.I$1;
                    i3 = this.I$0;
                    OrionCommonScreenContent orionCommonScreenContent2 = (OrionCommonScreenContent) this.L$4;
                    Result result7 = (Result) this.L$3;
                    orionIndividualRoutingFragmentNavData2 = (OrionIndividualRoutingFragmentNavData) this.L$2;
                    OrionIndividualRoutingViewModel orionIndividualRoutingViewModel5 = (OrionIndividualRoutingViewModel) this.L$1;
                    o oVar5 = (o) this.L$0;
                    try {
                        ResultKt.throwOnFailure(obj);
                        result2 = result7;
                        orionIndividualRoutingViewModel2 = orionIndividualRoutingViewModel5;
                        oVar2 = oVar5;
                        orionCommonScreenContent = orionCommonScreenContent2;
                        i4 = i8;
                        i6 = i9;
                        i = i11;
                        objInvoke = obj;
                        try {
                            result3 = (Result) objInvoke;
                            OrionGuestsRepository orionGuestsRepository = orionIndividualRoutingViewModel2.guestRepository;
                            String parkId = orionIndividualRoutingFragmentNavData2.getParkId();
                            String productId = orionIndividualRoutingFragmentNavData2.getProductId();
                            OrionProductType productType = orionIndividualRoutingFragmentNavData2.getProductType();
                            String id = orionIndividualRoutingFragmentNavData2.getFacilityInfo().getId();
                            this.L$0 = oVar2;
                            this.L$1 = orionIndividualRoutingViewModel2;
                            this.L$2 = result2;
                            this.L$3 = SpillingKt.nullOutSpilledVariable(orionCommonScreenContent);
                            this.L$4 = result3;
                            this.I$0 = i3;
                            this.I$1 = i;
                            this.I$2 = i6;
                            this.I$3 = i4;
                            this.label = 3;
                            guests$default = OrionGuestsRepository.getGuests$default(orionGuestsRepository, parkId, productId, productType, id, false, false, (String) null, this, 112, (Object) null);
                            if (guests$default != coroutine_suspended) {
                                orionIndividualRoutingViewModel3 = orionIndividualRoutingViewModel2;
                                oVar3 = oVar2;
                                result4 = result3;
                                failure = (Result) guests$default;
                                if (result4 instanceof Result.Failure) {
                                    success = new Result.Failure(((Result.Failure) result4).getException());
                                } else {
                                    if (!(result4 instanceof Result.Success)) {
                                        throw new NoWhenBranchMatchedException();
                                    }
                                    if (failure instanceof Result.Failure) {
                                        success = new Result.Failure(failure.getException());
                                    } else {
                                        if (!(failure instanceof Result.Success)) {
                                            throw new NoWhenBranchMatchedException();
                                        }
                                        Object data2 = ((Result.Success) result4).getData();
                                        OrionGuests orionGuests2 = (OrionGuests) ((Result.Success) failure).getData();
                                        OrionUserEligibility orionUserEligibility2 = (OrionUserEligibility) data2;
                                        List eligibleGuests2 = orionGuests2.getEligibleGuests();
                                        arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(eligibleGuests2, 10));
                                        it = eligibleGuests2.iterator();
                                        while (it.hasNext()) {
                                            arrayList.add(orionIndividualRoutingViewModel3.mapToOrionGuestModel((com.disney.wdpro.ma.orion.domain.repositories.guest.model.OrionGuestModel) it.next()));
                                        }
                                        List ineligibleGuests2 = orionGuests2.getIneligibleGuests();
                                        arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(ineligibleGuests2, 10));
                                        it2 = ineligibleGuests2.iterator();
                                        while (it2.hasNext()) {
                                            arrayList2.add(orionIndividualRoutingViewModel3.mapToOrionGuestModel((com.disney.wdpro.ma.orion.domain.repositories.guest.model.OrionGuestModel) it2.next()));
                                        }
                                        success = new Result.Success(new UIState.EligibilityReceived(orionUserEligibility2, orionGuests2.getPrimaryGuestId(), arrayList, arrayList2));
                                    }
                                }
                                if (success instanceof Result.Success) {
                                    orionIndividualRoutingViewModel3._state.setValue((UIState.EligibilityReceived) ((Result.Success) success).getData());
                                }
                                if (success instanceof Result.Failure) {
                                    orionIndividualRoutingViewModel3._state.setValue(new UIState.Failure("Failed getting user eligibility", success.getException()));
                                }
                                orionIndividualRoutingViewModel = orionIndividualRoutingViewModel3;
                                oVar = oVar3;
                                result = result2;
                                if (result instanceof Result.Failure) {
                                    orionIndividualRoutingViewModel._state.setValue(new UIState.Failure("Failed getting user eligibility", ((Result.Failure) result).getException()));
                                }
                                new Result.Success(result);
                                return Unit.INSTANCE;
                            }
                            return coroutine_suspended;
                        } catch (Exception e3) {
                            e = e3;
                            oVar3 = oVar2;
                            oVar3.recordHandledException(e);
                            new Result.Failure(e);
                        }
                    } catch (Exception e4) {
                        e = e4;
                        oVar3 = oVar5;
                    }
                }
                oVar3.recordHandledException(e);
                new Result.Failure(e);
                return Unit.INSTANCE;
            }
            ResultKt.throwOnFailure(obj);
            oVar = OrionIndividualRoutingViewModel.this.crashHelper;
            OrionIndividualRoutingViewModel orionIndividualRoutingViewModel6 = OrionIndividualRoutingViewModel.this;
            OrionIndividualRoutingFragmentNavData orionIndividualRoutingFragmentNavData4 = this.$navData;
            try {
                OrionCommonContentRepository orionCommonContentRepository = orionIndividualRoutingViewModel6.orionCommonContentRepository;
                this.L$0 = oVar;
                this.L$1 = orionIndividualRoutingViewModel6;
                this.L$2 = orionIndividualRoutingFragmentNavData4;
                this.I$0 = 0;
                this.I$1 = 0;
                this.label = 1;
                content = orionCommonContentRepository.getContent(this);
                if (content != coroutine_suspended) {
                    orionIndividualRoutingFragmentNavData = orionIndividualRoutingFragmentNavData4;
                    i = 0;
                    orionIndividualRoutingViewModel = orionIndividualRoutingViewModel6;
                    i2 = 0;
                }
                return coroutine_suspended;
            } catch (Exception e5) {
                e = e5;
                oVar3 = oVar;
            }
            result = (Result) content;
            if (result instanceof Result.Success) {
                orionCommonScreenContent = (OrionCommonScreenContent) ((Result.Success) result).getData();
                orionIndividualRoutingViewModel._state.setValue(new UIState.Loading(new OrionFullScreenLoaderConfig(false, orionCommonScreenContent.getLoader().getLoaderText().getText(), R.style.DefaultFadeinAndOutAnimation, orionCommonScreenContent.getLoader().getElapsedLoadingMessage(), orionCommonScreenContent.getLoader().getElapsedLoadingMessageThresholdInSeconds(), null, 32, null)));
                OrionGetUserEligibilityUseCase orionGetUserEligibilityUseCase = orionIndividualRoutingViewModel.getUserEligibilityUseCase;
                this.L$0 = oVar;
                this.L$1 = orionIndividualRoutingViewModel;
                this.L$2 = orionIndividualRoutingFragmentNavData;
                this.L$3 = result;
                this.L$4 = SpillingKt.nullOutSpilledVariable(orionCommonScreenContent);
                this.I$0 = i2;
                this.I$1 = i;
                this.I$2 = 0;
                this.I$3 = 0;
                this.label = 2;
                objInvoke = orionGetUserEligibilityUseCase.invoke(this);
                if (objInvoke != coroutine_suspended) {
                    result2 = result;
                    oVar2 = oVar;
                    i3 = i2;
                    orionIndividualRoutingViewModel2 = orionIndividualRoutingViewModel;
                    orionIndividualRoutingFragmentNavData2 = orionIndividualRoutingFragmentNavData;
                    i4 = 0;
                    result3 = (Result) objInvoke;
                    OrionGuestsRepository orionGuestsRepository2 = orionIndividualRoutingViewModel2.guestRepository;
                    String parkId2 = orionIndividualRoutingFragmentNavData2.getParkId();
                    String productId2 = orionIndividualRoutingFragmentNavData2.getProductId();
                    OrionProductType productType2 = orionIndividualRoutingFragmentNavData2.getProductType();
                    String id2 = orionIndividualRoutingFragmentNavData2.getFacilityInfo().getId();
                    this.L$0 = oVar2;
                    this.L$1 = orionIndividualRoutingViewModel2;
                    this.L$2 = result2;
                    this.L$3 = SpillingKt.nullOutSpilledVariable(orionCommonScreenContent);
                    this.L$4 = result3;
                    this.I$0 = i3;
                    this.I$1 = i;
                    this.I$2 = i6;
                    this.I$3 = i4;
                    this.label = 3;
                    guests$default = OrionGuestsRepository.getGuests$default(orionGuestsRepository2, parkId2, productId2, productType2, id2, false, false, (String) null, this, 112, (Object) null);
                    if (guests$default != coroutine_suspended) {
                        orionIndividualRoutingViewModel3 = orionIndividualRoutingViewModel2;
                        oVar3 = oVar2;
                        result4 = result3;
                        failure = (Result) guests$default;
                        if (result4 instanceof Result.Failure) {
                            success = new Result.Failure(((Result.Failure) result4).getException());
                        } else {
                            if (!(result4 instanceof Result.Success)) {
                                throw new NoWhenBranchMatchedException();
                            }
                            if (failure instanceof Result.Failure) {
                                success = new Result.Failure(failure.getException());
                            } else {
                                if (!(failure instanceof Result.Success)) {
                                    throw new NoWhenBranchMatchedException();
                                }
                                Object data3 = ((Result.Success) result4).getData();
                                OrionGuests orionGuests3 = (OrionGuests) ((Result.Success) failure).getData();
                                OrionUserEligibility orionUserEligibility3 = (OrionUserEligibility) data3;
                                List eligibleGuests3 = orionGuests3.getEligibleGuests();
                                arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(eligibleGuests3, 10));
                                it = eligibleGuests3.iterator();
                                while (it.hasNext()) {
                                    arrayList.add(orionIndividualRoutingViewModel3.mapToOrionGuestModel((com.disney.wdpro.ma.orion.domain.repositories.guest.model.OrionGuestModel) it.next()));
                                }
                                List ineligibleGuests3 = orionGuests3.getIneligibleGuests();
                                arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(ineligibleGuests3, 10));
                                it2 = ineligibleGuests3.iterator();
                                while (it2.hasNext()) {
                                    arrayList2.add(orionIndividualRoutingViewModel3.mapToOrionGuestModel((com.disney.wdpro.ma.orion.domain.repositories.guest.model.OrionGuestModel) it2.next()));
                                }
                                success = new Result.Success(new UIState.EligibilityReceived(orionUserEligibility3, orionGuests3.getPrimaryGuestId(), arrayList, arrayList2));
                            }
                        }
                        if (success instanceof Result.Success) {
                            orionIndividualRoutingViewModel3._state.setValue((UIState.EligibilityReceived) ((Result.Success) success).getData());
                        }
                        if (success instanceof Result.Failure) {
                            orionIndividualRoutingViewModel3._state.setValue(new UIState.Failure("Failed getting user eligibility", success.getException()));
                        }
                        orionIndividualRoutingViewModel = orionIndividualRoutingViewModel3;
                        oVar = oVar3;
                        result = result2;
                    }
                }
                return coroutine_suspended;
            }
            if (result instanceof Result.Failure) {
                orionIndividualRoutingViewModel._state.setValue(new UIState.Failure("Failed getting user eligibility", ((Result.Failure) result).getException()));
            }
            new Result.Success(result);
            return Unit.INSTANCE;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Inject
    public OrionIndividualRoutingViewModel(@NotNull o oVar, @NotNull OrionGuestsRepository orionGuestsRepository, @NotNull OrionGetUserEligibilityUseCase orionGetUserEligibilityUseCase, @NotNull OrionCommonContentRepository orionCommonContentRepository, @NotNull OrionIndividualRoutingNavOutputs orionIndividualRoutingNavOutputs) {
        Intrinsics.checkNotNullParameter(oVar, "crashHelper");
        Intrinsics.checkNotNullParameter(orionGuestsRepository, "guestRepository");
        Intrinsics.checkNotNullParameter(orionGetUserEligibilityUseCase, "getUserEligibilityUseCase");
        Intrinsics.checkNotNullParameter(orionCommonContentRepository, "orionCommonContentRepository");
        Intrinsics.checkNotNullParameter(orionIndividualRoutingNavOutputs, "orionEligibilityNavOutputs");
        this.crashHelper = oVar;
        this.guestRepository = orionGuestsRepository;
        this.getUserEligibilityUseCase = orionGetUserEligibilityUseCase;
        this.orionCommonContentRepository = orionCommonContentRepository;
        this.orionEligibilityNavOutputs = orionIndividualRoutingNavOutputs;
        this._state = new r0<>();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final OrionGuestModel mapToOrionGuestModel(com.disney.wdpro.ma.orion.domain.repositories.guest.model.OrionGuestModel it) throws NoWhenBranchMatchedException {
        boolean zIsAccountHolder = it.isAccountHolder();
        String guestId = it.getGuestId();
        MAAssetType guestAssetType = it.getGuestAssetType();
        String displayedText = it.getDisplayedText();
        boolean zIsCastIssuedPass = it.isCastIssuedPass();
        OrionConflictType conflictType = OrionGuestModelKt.getConflictType(it.getEligibilityState());
        com.disney.wdpro.ma.orion.domain.repositories.guest.model.OrionGuestModel.AdmissionType admissionType = it.getAdmissionType();
        OrionAdmissionType orionAdmissionType = admissionType != null ? AdmissionTypeExtensionsKt.toOrionAdmissionType(admissionType) : null;
        com.disney.wdpro.ma.orion.domain.repositories.guest.model.OrionGuestModel.GuestEligibilityState.NotEligible eligibilityState = it.getEligibilityState();
        com.disney.wdpro.ma.orion.domain.repositories.guest.model.OrionGuestModel.GuestEligibilityState.NotEligible notEligible = eligibilityState instanceof com.disney.wdpro.ma.orion.domain.repositories.guest.model.OrionGuestModel.GuestEligibilityState.NotEligible ? eligibilityState : null;
        return new OrionGuestModel(zIsAccountHolder, guestId, guestAssetType, displayedText, zIsCastIssuedPass, conflictType, orionAdmissionType, notEligible != null ? new OrionGuestModel.PartyIneligibleReasonInfo(notEligible.getReason(), notEligible.getAdditionalReasonInfo()) : null);
    }

    @NotNull
    public final m0<UIState> getState() {
        return this._state;
    }

    public final void handleEligibilityData(@NotNull UIState.EligibilityReceived data) {
        Intrinsics.checkNotNullParameter(data, "data");
        OrionIndividualRoutingFragmentNavData orionIndividualRoutingFragmentNavData = null;
        if (data.getEligibility().getType() != OrionUserEligibility.Type.ELIGIBLE) {
            OrionIndividualRoutingNavOutputs orionIndividualRoutingNavOutputs = this.orionEligibilityNavOutputs;
            OrionUserEligibility.Type type = data.getEligibility().getType();
            OrionIndividualRoutingFragmentNavData orionIndividualRoutingFragmentNavData2 = this.navData;
            if (orionIndividualRoutingFragmentNavData2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("navData");
                orionIndividualRoutingFragmentNavData2 = null;
            }
            String parkName = orionIndividualRoutingFragmentNavData2.getParkName();
            OrionIndividualRoutingFragmentNavData orionIndividualRoutingFragmentNavData3 = this.navData;
            if (orionIndividualRoutingFragmentNavData3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("navData");
                orionIndividualRoutingFragmentNavData3 = null;
            }
            String attractionName = orionIndividualRoutingFragmentNavData3.getAttractionName();
            OrionIndividualRoutingFragmentNavData orionIndividualRoutingFragmentNavData4 = this.navData;
            if (orionIndividualRoutingFragmentNavData4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("navData");
                orionIndividualRoutingFragmentNavData4 = null;
            }
            OrionFacilityInfo facilityInfo = orionIndividualRoutingFragmentNavData4.getFacilityInfo();
            Set<OrionGuestModel> set = CollectionsKt.toSet(data.getEligibleGuests());
            Set<OrionGuestModel> set2 = CollectionsKt.toSet(data.getIneligibleGuests());
            OrionIndividualRoutingFragmentNavData orionIndividualRoutingFragmentNavData5 = this.navData;
            if (orionIndividualRoutingFragmentNavData5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("navData");
            } else {
                orionIndividualRoutingFragmentNavData = orionIndividualRoutingFragmentNavData5;
            }
            orionIndividualRoutingNavOutputs.navigateNotEligible(type, parkName, attractionName, facilityInfo, set, set2, orionIndividualRoutingFragmentNavData.getAvailTime());
            return;
        }
        OrionIndividualRoutingFragmentNavData orionIndividualRoutingFragmentNavData6 = this.navData;
        if (orionIndividualRoutingFragmentNavData6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("navData");
            orionIndividualRoutingFragmentNavData6 = null;
        }
        if (orionIndividualRoutingFragmentNavData6.getOnboardedIds().isEmpty()) {
            OrionIndividualRoutingNavOutputs orionIndividualRoutingNavOutputs2 = this.orionEligibilityNavOutputs;
            OrionIndividualRoutingFragmentNavData orionIndividualRoutingFragmentNavData7 = this.navData;
            if (orionIndividualRoutingFragmentNavData7 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("navData");
                orionIndividualRoutingFragmentNavData7 = null;
            }
            OrionFacilityInfo facilityInfo2 = orionIndividualRoutingFragmentNavData7.getFacilityInfo();
            OrionIndividualRoutingFragmentNavData orionIndividualRoutingFragmentNavData8 = this.navData;
            if (orionIndividualRoutingFragmentNavData8 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("navData");
                orionIndividualRoutingFragmentNavData8 = null;
            }
            String productId = orionIndividualRoutingFragmentNavData8.getProductId();
            OrionIndividualRoutingFragmentNavData orionIndividualRoutingFragmentNavData9 = this.navData;
            if (orionIndividualRoutingFragmentNavData9 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("navData");
                orionIndividualRoutingFragmentNavData9 = null;
            }
            LocalTime availTime = orionIndividualRoutingFragmentNavData9.getAvailTime();
            OrionIndividualRoutingFragmentNavData orionIndividualRoutingFragmentNavData10 = this.navData;
            if (orionIndividualRoutingFragmentNavData10 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("navData");
            } else {
                orionIndividualRoutingFragmentNavData = orionIndividualRoutingFragmentNavData10;
            }
            orionIndividualRoutingNavOutputs2.navigateEligibleNotOnboarded(facilityInfo2, productId, availTime, orionIndividualRoutingFragmentNavData.getCompletionDeepLink());
            return;
        }
        OrionIndividualRoutingNavOutputs orionIndividualRoutingNavOutputs3 = this.orionEligibilityNavOutputs;
        String primaryGuestId = data.getPrimaryGuestId();
        OrionIndividualRoutingFragmentNavData orionIndividualRoutingFragmentNavData11 = this.navData;
        if (orionIndividualRoutingFragmentNavData11 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("navData");
            orionIndividualRoutingFragmentNavData11 = null;
        }
        String productId2 = orionIndividualRoutingFragmentNavData11.getProductId();
        OrionIndividualRoutingFragmentNavData orionIndividualRoutingFragmentNavData12 = this.navData;
        if (orionIndividualRoutingFragmentNavData12 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("navData");
            orionIndividualRoutingFragmentNavData12 = null;
        }
        String attractionName2 = orionIndividualRoutingFragmentNavData12.getAttractionName();
        List<OrionGuestModel> eligibleGuests = data.getEligibleGuests();
        ArrayList arrayList = new ArrayList();
        for (Object obj : eligibleGuests) {
            OrionGuestModel orionGuestModel = (OrionGuestModel) obj;
            OrionIndividualRoutingFragmentNavData orionIndividualRoutingFragmentNavData13 = this.navData;
            if (orionIndividualRoutingFragmentNavData13 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("navData");
                orionIndividualRoutingFragmentNavData13 = null;
            }
            if (orionIndividualRoutingFragmentNavData13.getOnboardedIds().contains(orionGuestModel.getGuestId())) {
                arrayList.add(obj);
            }
        }
        Set<OrionGuestModel> set3 = CollectionsKt.toSet(arrayList);
        Set<OrionGuestModel> set4 = CollectionsKt.toSet(data.getIneligibleGuests());
        OrionIndividualRoutingFragmentNavData orionIndividualRoutingFragmentNavData14 = this.navData;
        if (orionIndividualRoutingFragmentNavData14 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("navData");
            orionIndividualRoutingFragmentNavData14 = null;
        }
        LocalTime initialTimeToSelect = orionIndividualRoutingFragmentNavData14.getInitialTimeToSelect();
        OrionIndividualRoutingFragmentNavData orionIndividualRoutingFragmentNavData15 = this.navData;
        if (orionIndividualRoutingFragmentNavData15 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("navData");
            orionIndividualRoutingFragmentNavData15 = null;
        }
        String parkName2 = orionIndividualRoutingFragmentNavData15.getParkName();
        OrionIndividualRoutingFragmentNavData orionIndividualRoutingFragmentNavData16 = this.navData;
        if (orionIndividualRoutingFragmentNavData16 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("navData");
            orionIndividualRoutingFragmentNavData16 = null;
        }
        String parkId = orionIndividualRoutingFragmentNavData16.getParkId();
        OrionIndividualRoutingFragmentNavData orionIndividualRoutingFragmentNavData17 = this.navData;
        if (orionIndividualRoutingFragmentNavData17 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("navData");
            orionIndividualRoutingFragmentNavData17 = null;
        }
        String completionDeepLink = orionIndividualRoutingFragmentNavData17.getCompletionDeepLink();
        OrionIndividualRoutingFragmentNavData orionIndividualRoutingFragmentNavData18 = this.navData;
        if (orionIndividualRoutingFragmentNavData18 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("navData");
            orionIndividualRoutingFragmentNavData18 = null;
        }
        OrionFacilityInfo facilityInfo3 = orionIndividualRoutingFragmentNavData18.getFacilityInfo();
        OrionIndividualRoutingFragmentNavData orionIndividualRoutingFragmentNavData19 = this.navData;
        if (orionIndividualRoutingFragmentNavData19 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("navData");
            orionIndividualRoutingFragmentNavData19 = null;
        }
        LocalTime availTime2 = orionIndividualRoutingFragmentNavData19.getAvailTime();
        OrionIndividualRoutingFragmentNavData orionIndividualRoutingFragmentNavData20 = this.navData;
        if (orionIndividualRoutingFragmentNavData20 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("navData");
        } else {
            orionIndividualRoutingFragmentNavData = orionIndividualRoutingFragmentNavData20;
        }
        orionIndividualRoutingNavOutputs3.navigateEligibleAndOnboarded(primaryGuestId, productId2, attractionName2, set3, set4, initialTimeToSelect, parkName2, parkId, completionDeepLink, facilityInfo3, availTime2, orionIndividualRoutingFragmentNavData.getBookingWindow());
    }

    public final void initFlow(@NotNull OrionIndividualRoutingFragmentNavData navData) {
        Intrinsics.checkNotNullParameter(navData, "navData");
        this.navData = navData;
        i.d(s1.a(this), (CoroutineContext) null, (kotlinx.coroutines.r0) null, new AnonymousClass1(navData, null), 3, (Object) null);
    }
}
