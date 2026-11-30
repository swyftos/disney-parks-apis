package com.disney.wdpro.ma.orion.ui.jam;

import androidx.lifecycle.m0;
import androidx.lifecycle.r0;
import androidx.lifecycle.r1;
import androidx.lifecycle.s1;
import com.disney.wdpro.analytics.o;
import com.disney.wdpro.commons.adapter.g;
import com.disney.wdpro.ma.orion.cms.dynamicdata.jam.OrionJamContent;
import com.disney.wdpro.ma.orion.domain.repositories.model.common.OrionProductType;
import com.disney.wdpro.ma.orion.ui.common.models.OrionFacilityInfo;
import com.disney.wdpro.ma.orion.ui.common.models.OrionGuestModel;
import com.disney.wdpro.ma.orion.ui.jam.analytics.OrionJamAnalyticsHelper;
import com.disney.wdpro.ma.orion.ui.jam.commons.enums.OrionConflictType;
import com.disney.wdpro.ma.orion.ui.jam.config.OrionJamNavData;
import com.disney.wdpro.ma.orion.ui.jam.config.OrionJamScreenConfig;
import com.disney.wdpro.ma.orion.ui.jam.navigation.OrionJamNavOutputs;
import com.disney.wdpro.ma.support.core.common.MAStackTraceAtCurrentLocation;
import com.disney.wdpro.ma.support.core.common.TextWithAccessibility;
import com.disney.wdpro.ma.support.core.common.ViewMargins;
import com.disney.wdpro.ma.support.core.extensions.ListExtensionsKt;
import com.disney.wdpro.ma.support.core.result.Result;
import com.disney.wdpro.ma.support.couchbase.MAScreenContentSuspendRepository;
import com.disney.wdpro.ma.support.jam.MAJamSectionsManager;
import com.disney.wdpro.ma.support.jam.models.MAJamConflictResolution;
import com.disney.wdpro.ma.support.jam.models.MAJamSection;
import com.disney.wdpro.ma.support.list_ui.adapter.delegates.MAHorzLineDelegateAdapter;
import com.disney.wdpro.ma.view_commons.dimension.MADimensionSpec;
import com.disney.wdpro.opp.dine.data.services.order.OppErrorCodes;
import java.util.List;
import java.util.Set;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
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
@Metadata(d1 = {"\u0000\u008a\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\"\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001:\u0001CBO\b\u0007\u0012\u001e\u0010\u0007\u001a\u001a\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0002\u0012\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00040\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0012H\u0082@¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0016\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0018\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u0013\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00120\u001a¢\u0006\u0004\b\u001b\u0010\u001cJ\u001d\u0010!\u001a\u00020 2\u0006\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u001f\u001a\u00020\u0005¢\u0006\u0004\b!\u0010\"J'\u0010(\u001a\u00020 2\u0010\u0010%\u001a\f\u0012\u0004\u0012\u00020\u00030#j\u0002`$2\u0006\u0010'\u001a\u00020&¢\u0006\u0004\b(\u0010)J\u001f\u0010*\u001a\u00020 2\u0010\u0010%\u001a\f\u0012\u0004\u0012\u00020\u00030#j\u0002`$¢\u0006\u0004\b*\u0010+J\r\u0010,\u001a\u00020 ¢\u0006\u0004\b,\u0010-R,\u0010\u0007\u001a\u001a\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010.R\u001a\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00040\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010/R\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u00100R\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u00101R\u0014\u0010\u000f\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u00102R\u001c\u00104\u001a\b\u0012\u0004\u0012\u00020\u0003038\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b4\u00105R\u001c\u00107\u001a\b\u0012\u0004\u0012\u00020\u0003068\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b7\u00108R\u001c\u00109\u001a\b\u0012\u0004\u0012\u00020\u0003068\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b9\u00108R\u0016\u0010\u001f\u001a\u00020\u00058\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u001f\u0010:R\u0016\u0010\u001e\u001a\u00020\u001d8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u001e\u0010;R\u0016\u0010=\u001a\u00020<8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b=\u0010>R\u0016\u0010\u0015\u001a\u00020\u00048\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0015\u0010?R\u001a\u0010A\u001a\b\u0012\u0004\u0012\u00020\u00120@8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bA\u0010B¨\u0006D"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/jam/OrionJamViewModel;", "Landroidx/lifecycle/r1;", "Lcom/disney/wdpro/ma/support/jam/MAJamSectionsManager$Factory;", "Lcom/disney/wdpro/ma/orion/ui/common/models/OrionGuestModel;", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/jam/OrionJamContent;", "Lcom/disney/wdpro/ma/orion/ui/jam/config/OrionJamScreenConfig;", "Lcom/disney/wdpro/ma/orion/domain/repositories/model/common/OrionProductType;", "sectionsManagerFactory", "Lcom/disney/wdpro/ma/support/couchbase/MAScreenContentSuspendRepository;", "contentRepository", "Lcom/disney/wdpro/ma/orion/ui/jam/analytics/OrionJamAnalyticsHelper;", "analyticsHelper", "Lcom/disney/wdpro/ma/orion/ui/jam/navigation/OrionJamNavOutputs;", "navOutputs", "Lcom/disney/wdpro/analytics/o;", "crashHelper", "<init>", "(Lcom/disney/wdpro/ma/support/jam/MAJamSectionsManager$Factory;Lcom/disney/wdpro/ma/support/couchbase/MAScreenContentSuspendRepository;Lcom/disney/wdpro/ma/orion/ui/jam/analytics/OrionJamAnalyticsHelper;Lcom/disney/wdpro/ma/orion/ui/jam/navigation/OrionJamNavOutputs;Lcom/disney/wdpro/analytics/o;)V", "Lcom/disney/wdpro/ma/orion/ui/jam/OrionJamViewModel$UIState;", "getDisplayItems", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "content", "getDisplayItemsSuccess", "(Lcom/disney/wdpro/ma/orion/cms/dynamicdata/jam/OrionJamContent;)Lcom/disney/wdpro/ma/orion/ui/jam/OrionJamViewModel$UIState;", "getDisplayItemsFailure", "()Lcom/disney/wdpro/ma/orion/ui/jam/OrionJamViewModel$UIState;", "Landroidx/lifecycle/m0;", "getStateChanges", "()Landroidx/lifecycle/m0;", "Lcom/disney/wdpro/ma/orion/ui/jam/OrionJAMFragment$OrionJamConfig;", "config", "screenConfig", "", "initFlow", "(Lcom/disney/wdpro/ma/orion/ui/jam/OrionJAMFragment$OrionJamConfig;Lcom/disney/wdpro/ma/orion/ui/jam/config/OrionJamScreenConfig;)V", "Lcom/disney/wdpro/ma/support/jam/models/MAJamSection;", "Lcom/disney/wdpro/ma/orion/ui/jam/OrionJamSection;", "section", "Lcom/disney/wdpro/ma/support/jam/models/MAJamConflictResolution;", "resolution", "onResolveButtonClicked", "(Lcom/disney/wdpro/ma/support/jam/models/MAJamSection;Lcom/disney/wdpro/ma/support/jam/models/MAJamConflictResolution;)V", "onSectionRemoved", "(Lcom/disney/wdpro/ma/support/jam/models/MAJamSection;)V", "onContinueButtonPressed", "()V", "Lcom/disney/wdpro/ma/support/jam/MAJamSectionsManager$Factory;", "Lcom/disney/wdpro/ma/support/couchbase/MAScreenContentSuspendRepository;", "Lcom/disney/wdpro/ma/orion/ui/jam/analytics/OrionJamAnalyticsHelper;", "Lcom/disney/wdpro/ma/orion/ui/jam/navigation/OrionJamNavOutputs;", "Lcom/disney/wdpro/analytics/o;", "Lcom/disney/wdpro/ma/support/jam/MAJamSectionsManager;", "sectionsManager", "Lcom/disney/wdpro/ma/support/jam/MAJamSectionsManager;", "", "originalPartyMembers", "Ljava/util/Set;", "remainingPartyMembers", "Lcom/disney/wdpro/ma/orion/ui/jam/config/OrionJamScreenConfig;", "Lcom/disney/wdpro/ma/orion/ui/jam/OrionJAMFragment$OrionJamConfig;", "Lcom/disney/wdpro/ma/orion/ui/jam/config/OrionJamNavData;", "initData", "Lcom/disney/wdpro/ma/orion/ui/jam/config/OrionJamNavData;", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/jam/OrionJamContent;", "Landroidx/lifecycle/r0;", "stateLiveData", "Landroidx/lifecycle/r0;", "UIState", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nOrionJamViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OrionJamViewModel.kt\ncom/disney/wdpro/ma/orion/ui/jam/OrionJamViewModel\n+ 2 MAResultExtensions.kt\ncom/disney/wdpro/ma/support/core/result/MAResultExtensionsKt\n*L\n1#1,186:1\n27#2,5:187\n*S KotlinDebug\n*F\n+ 1 OrionJamViewModel.kt\ncom/disney/wdpro/ma/orion/ui/jam/OrionJamViewModel\n*L\n114#1:187,5\n*E\n"})
public final class OrionJamViewModel extends r1 {
    public static final int $stable = 8;

    @NotNull
    private final OrionJamAnalyticsHelper analyticsHelper;
    private OrionJAMFragment.OrionJamConfig config;
    private OrionJamContent content;

    @NotNull
    private final MAScreenContentSuspendRepository<OrionJamContent> contentRepository;

    @NotNull
    private final o crashHelper;
    private OrionJamNavData initData;

    @NotNull
    private final OrionJamNavOutputs navOutputs;
    private Set<OrionGuestModel> originalPartyMembers;
    private Set<OrionGuestModel> remainingPartyMembers;
    private OrionJamScreenConfig screenConfig;
    private MAJamSectionsManager<OrionGuestModel> sectionsManager;

    @NotNull
    private final MAJamSectionsManager.Factory<OrionGuestModel, OrionJamContent, OrionJamScreenConfig, OrionProductType> sectionsManagerFactory;

    @NotNull
    private final r0<UIState> stateLiveData;

    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0007\u0004\u0005\u0006\u0007\b\t\nB\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0007\u000b\f\r\u000e\u000f\u0010\u0011¨\u0006\u0012"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/jam/OrionJamViewModel$UIState;", "", "<init>", "()V", "InitialConflictSections", "InitialConflictSectionsWithDeadEnd", "UpdateSections", "NoRemainingGuestToContinue", "AllSetState", "ResolveButtonClicked", "Failure", "Lcom/disney/wdpro/ma/orion/ui/jam/OrionJamViewModel$UIState$AllSetState;", "Lcom/disney/wdpro/ma/orion/ui/jam/OrionJamViewModel$UIState$Failure;", "Lcom/disney/wdpro/ma/orion/ui/jam/OrionJamViewModel$UIState$InitialConflictSections;", "Lcom/disney/wdpro/ma/orion/ui/jam/OrionJamViewModel$UIState$InitialConflictSectionsWithDeadEnd;", "Lcom/disney/wdpro/ma/orion/ui/jam/OrionJamViewModel$UIState$NoRemainingGuestToContinue;", "Lcom/disney/wdpro/ma/orion/ui/jam/OrionJamViewModel$UIState$ResolveButtonClicked;", "Lcom/disney/wdpro/ma/orion/ui/jam/OrionJamViewModel$UIState$UpdateSections;", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static abstract class UIState {
        public static final int $stable = 0;

        @Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\"\n\u0002\b\r\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0010\u0010\u0004\u001a\f\u0012\u0004\u0012\u00020\u00060\u0005j\u0002`\u0007\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00060\t¢\u0006\u0004\b\n\u0010\u000bJ\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\u0013\u001a\f\u0012\u0004\u0012\u00020\u00060\u0005j\u0002`\u0007HÆ\u0003J\u000f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00060\tHÆ\u0003J7\u0010\u0015\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u0012\b\u0002\u0010\u0004\u001a\f\u0012\u0004\u0012\u00020\u00060\u0005j\u0002`\u00072\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00060\tHÆ\u0001J\u0013\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0019HÖ\u0003J\t\u0010\u001a\u001a\u00020\u001bHÖ\u0001J\t\u0010\u001c\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u001b\u0010\u0004\u001a\f\u0012\u0004\u0012\u00020\u00060\u0005j\u0002`\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0017\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00060\t¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u001d"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/jam/OrionJamViewModel$UIState$AllSetState;", "Lcom/disney/wdpro/ma/orion/ui/jam/OrionJamViewModel$UIState;", "screenTitle", "", "allSetSection", "Lcom/disney/wdpro/ma/support/jam/models/MAJamSection;", "Lcom/disney/wdpro/ma/orion/ui/common/models/OrionGuestModel;", "Lcom/disney/wdpro/ma/orion/ui/jam/OrionJamSection;", "ineligiblePartyMembers", "", "<init>", "(Ljava/lang/String;Lcom/disney/wdpro/ma/support/jam/models/MAJamSection;Ljava/util/Set;)V", "getScreenTitle", "()Ljava/lang/String;", "getAllSetSection", "()Lcom/disney/wdpro/ma/support/jam/models/MAJamSection;", "getIneligiblePartyMembers", "()Ljava/util/Set;", "component1", "component2", "component3", "copy", "equals", "", "other", "", "hashCode", "", "toString", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class AllSetState extends UIState {
            public static final int $stable = 8;

            @NotNull
            private final MAJamSection<OrionGuestModel> allSetSection;

            @NotNull
            private final Set<OrionGuestModel> ineligiblePartyMembers;

            @NotNull
            private final String screenTitle;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AllSetState(@NotNull String str, @NotNull MAJamSection<OrionGuestModel> mAJamSection, @NotNull Set<OrionGuestModel> set) {
                super(null);
                Intrinsics.checkNotNullParameter(str, "screenTitle");
                Intrinsics.checkNotNullParameter(mAJamSection, "allSetSection");
                Intrinsics.checkNotNullParameter(set, "ineligiblePartyMembers");
                this.screenTitle = str;
                this.allSetSection = mAJamSection;
                this.ineligiblePartyMembers = set;
            }

            /* JADX WARN: Multi-variable type inference failed */
            public static /* synthetic */ AllSetState copy$default(AllSetState allSetState, String str, MAJamSection mAJamSection, Set set, int i, Object obj) {
                if ((i & 1) != 0) {
                    str = allSetState.screenTitle;
                }
                if ((i & 2) != 0) {
                    mAJamSection = allSetState.allSetSection;
                }
                if ((i & 4) != 0) {
                    set = allSetState.ineligiblePartyMembers;
                }
                return allSetState.copy(str, mAJamSection, set);
            }

            @NotNull
            /* JADX INFO: renamed from: component1, reason: from getter */
            public final String getScreenTitle() {
                return this.screenTitle;
            }

            @NotNull
            public final MAJamSection<OrionGuestModel> component2() {
                return this.allSetSection;
            }

            @NotNull
            public final Set<OrionGuestModel> component3() {
                return this.ineligiblePartyMembers;
            }

            @NotNull
            public final AllSetState copy(@NotNull String screenTitle, @NotNull MAJamSection<OrionGuestModel> allSetSection, @NotNull Set<OrionGuestModel> ineligiblePartyMembers) {
                Intrinsics.checkNotNullParameter(screenTitle, "screenTitle");
                Intrinsics.checkNotNullParameter(allSetSection, "allSetSection");
                Intrinsics.checkNotNullParameter(ineligiblePartyMembers, "ineligiblePartyMembers");
                return new AllSetState(screenTitle, allSetSection, ineligiblePartyMembers);
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof AllSetState)) {
                    return false;
                }
                AllSetState allSetState = (AllSetState) other;
                return Intrinsics.areEqual(this.screenTitle, allSetState.screenTitle) && Intrinsics.areEqual(this.allSetSection, allSetState.allSetSection) && Intrinsics.areEqual(this.ineligiblePartyMembers, allSetState.ineligiblePartyMembers);
            }

            @NotNull
            public final MAJamSection<OrionGuestModel> getAllSetSection() {
                return this.allSetSection;
            }

            @NotNull
            public final Set<OrionGuestModel> getIneligiblePartyMembers() {
                return this.ineligiblePartyMembers;
            }

            @NotNull
            public final String getScreenTitle() {
                return this.screenTitle;
            }

            public int hashCode() {
                return (((this.screenTitle.hashCode() * 31) + this.allSetSection.hashCode()) * 31) + this.ineligiblePartyMembers.hashCode();
            }

            @NotNull
            public String toString() {
                return "AllSetState(screenTitle=" + this.screenTitle + ", allSetSection=" + this.allSetSection + ", ineligiblePartyMembers=" + this.ineligiblePartyMembers + ")";
            }
        }

        @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/jam/OrionJamViewModel$UIState$Failure;", "Lcom/disney/wdpro/ma/orion/ui/jam/OrionJamViewModel$UIState;", "throwable", "", "<init>", "(Ljava/lang/Throwable;)V", "getThrowable", "()Ljava/lang/Throwable;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class Failure extends UIState {
            public static final int $stable = 8;

            @NotNull
            private final Throwable throwable;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public Failure(@NotNull Throwable th) {
                super(null);
                Intrinsics.checkNotNullParameter(th, "throwable");
                this.throwable = th;
            }

            public static /* synthetic */ Failure copy$default(Failure failure, Throwable th, int i, Object obj) {
                if ((i & 1) != 0) {
                    th = failure.throwable;
                }
                return failure.copy(th);
            }

            @NotNull
            /* JADX INFO: renamed from: component1, reason: from getter */
            public final Throwable getThrowable() {
                return this.throwable;
            }

            @NotNull
            public final Failure copy(@NotNull Throwable throwable) {
                Intrinsics.checkNotNullParameter(throwable, "throwable");
                return new Failure(throwable);
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof Failure) && Intrinsics.areEqual(this.throwable, ((Failure) other).throwable);
            }

            @NotNull
            public final Throwable getThrowable() {
                return this.throwable;
            }

            public int hashCode() {
                return this.throwable.hashCode();
            }

            @NotNull
            public String toString() {
                return "Failure(throwable=" + this.throwable + ")";
            }
        }

        @Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\t\b\u0087\b\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\r\u0010\u000eJ\u0016\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006HÆ\u0003¢\u0006\u0004\b\u000f\u0010\u0010J4\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006HÆ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0013\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0013\u0010\fJ\u0010\u0010\u0015\u001a\u00020\u0014HÖ\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u001a\u0010\u001a\u001a\u00020\u00192\b\u0010\u0018\u001a\u0004\u0018\u00010\u0017HÖ\u0003¢\u0006\u0004\b\u001a\u0010\u001bR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u001c\u001a\u0004\b\u001d\u0010\fR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u001e\u001a\u0004\b\u001f\u0010\u000eR\u001d\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00068\u0006¢\u0006\f\n\u0004\b\b\u0010 \u001a\u0004\b!\u0010\u0010¨\u0006\""}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/jam/OrionJamViewModel$UIState$InitialConflictSections;", "Lcom/disney/wdpro/ma/orion/ui/jam/OrionJamViewModel$UIState;", "", "title", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "continueCTA", "", "Lcom/disney/wdpro/commons/adapter/g;", "sections", "<init>", "(Ljava/lang/String;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Ljava/util/List;)V", "component1", "()Ljava/lang/String;", "component2", "()Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "component3", "()Ljava/util/List;", "copy", "(Ljava/lang/String;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Ljava/util/List;)Lcom/disney/wdpro/ma/orion/ui/jam/OrionJamViewModel$UIState$InitialConflictSections;", "toString", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getTitle", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "getContinueCTA", "Ljava/util/List;", "getSections", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class InitialConflictSections extends UIState {
            public static final int $stable = 8;

            @NotNull
            private final TextWithAccessibility continueCTA;

            @NotNull
            private final List<g> sections;

            @NotNull
            private final String title;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public InitialConflictSections(@NotNull String str, @NotNull TextWithAccessibility textWithAccessibility, @NotNull List<? extends g> list) {
                super(null);
                Intrinsics.checkNotNullParameter(str, "title");
                Intrinsics.checkNotNullParameter(textWithAccessibility, "continueCTA");
                Intrinsics.checkNotNullParameter(list, "sections");
                this.title = str;
                this.continueCTA = textWithAccessibility;
                this.sections = list;
            }

            /* JADX WARN: Multi-variable type inference failed */
            public static /* synthetic */ InitialConflictSections copy$default(InitialConflictSections initialConflictSections, String str, TextWithAccessibility textWithAccessibility, List list, int i, Object obj) {
                if ((i & 1) != 0) {
                    str = initialConflictSections.title;
                }
                if ((i & 2) != 0) {
                    textWithAccessibility = initialConflictSections.continueCTA;
                }
                if ((i & 4) != 0) {
                    list = initialConflictSections.sections;
                }
                return initialConflictSections.copy(str, textWithAccessibility, list);
            }

            @NotNull
            /* JADX INFO: renamed from: component1, reason: from getter */
            public final String getTitle() {
                return this.title;
            }

            @NotNull
            /* JADX INFO: renamed from: component2, reason: from getter */
            public final TextWithAccessibility getContinueCTA() {
                return this.continueCTA;
            }

            @NotNull
            public final List<g> component3() {
                return this.sections;
            }

            @NotNull
            public final InitialConflictSections copy(@NotNull String title, @NotNull TextWithAccessibility continueCTA, @NotNull List<? extends g> sections) {
                Intrinsics.checkNotNullParameter(title, "title");
                Intrinsics.checkNotNullParameter(continueCTA, "continueCTA");
                Intrinsics.checkNotNullParameter(sections, "sections");
                return new InitialConflictSections(title, continueCTA, sections);
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof InitialConflictSections)) {
                    return false;
                }
                InitialConflictSections initialConflictSections = (InitialConflictSections) other;
                return Intrinsics.areEqual(this.title, initialConflictSections.title) && Intrinsics.areEqual(this.continueCTA, initialConflictSections.continueCTA) && Intrinsics.areEqual(this.sections, initialConflictSections.sections);
            }

            @NotNull
            public final TextWithAccessibility getContinueCTA() {
                return this.continueCTA;
            }

            @NotNull
            public final List<g> getSections() {
                return this.sections;
            }

            @NotNull
            public final String getTitle() {
                return this.title;
            }

            public int hashCode() {
                return (((this.title.hashCode() * 31) + this.continueCTA.hashCode()) * 31) + this.sections.hashCode();
            }

            @NotNull
            public String toString() {
                return "InitialConflictSections(title=" + this.title + ", continueCTA=" + this.continueCTA + ", sections=" + this.sections + ")";
            }
        }

        @Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\t\b\u0087\b\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\r\u0010\u000eJ\u0016\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006HÆ\u0003¢\u0006\u0004\b\u000f\u0010\u0010J4\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006HÆ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0013\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0013\u0010\fJ\u0010\u0010\u0015\u001a\u00020\u0014HÖ\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u001a\u0010\u001a\u001a\u00020\u00192\b\u0010\u0018\u001a\u0004\u0018\u00010\u0017HÖ\u0003¢\u0006\u0004\b\u001a\u0010\u001bR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u001c\u001a\u0004\b\u001d\u0010\fR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u001e\u001a\u0004\b\u001f\u0010\u000eR\u001d\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00068\u0006¢\u0006\f\n\u0004\b\b\u0010 \u001a\u0004\b!\u0010\u0010¨\u0006\""}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/jam/OrionJamViewModel$UIState$InitialConflictSectionsWithDeadEnd;", "Lcom/disney/wdpro/ma/orion/ui/jam/OrionJamViewModel$UIState;", "", "title", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "deadEndCTA", "", "Lcom/disney/wdpro/commons/adapter/g;", "sections", "<init>", "(Ljava/lang/String;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Ljava/util/List;)V", "component1", "()Ljava/lang/String;", "component2", "()Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "component3", "()Ljava/util/List;", "copy", "(Ljava/lang/String;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Ljava/util/List;)Lcom/disney/wdpro/ma/orion/ui/jam/OrionJamViewModel$UIState$InitialConflictSectionsWithDeadEnd;", "toString", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getTitle", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "getDeadEndCTA", "Ljava/util/List;", "getSections", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class InitialConflictSectionsWithDeadEnd extends UIState {
            public static final int $stable = 8;

            @NotNull
            private final TextWithAccessibility deadEndCTA;

            @NotNull
            private final List<g> sections;

            @NotNull
            private final String title;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public InitialConflictSectionsWithDeadEnd(@NotNull String str, @NotNull TextWithAccessibility textWithAccessibility, @NotNull List<? extends g> list) {
                super(null);
                Intrinsics.checkNotNullParameter(str, "title");
                Intrinsics.checkNotNullParameter(textWithAccessibility, "deadEndCTA");
                Intrinsics.checkNotNullParameter(list, "sections");
                this.title = str;
                this.deadEndCTA = textWithAccessibility;
                this.sections = list;
            }

            /* JADX WARN: Multi-variable type inference failed */
            public static /* synthetic */ InitialConflictSectionsWithDeadEnd copy$default(InitialConflictSectionsWithDeadEnd initialConflictSectionsWithDeadEnd, String str, TextWithAccessibility textWithAccessibility, List list, int i, Object obj) {
                if ((i & 1) != 0) {
                    str = initialConflictSectionsWithDeadEnd.title;
                }
                if ((i & 2) != 0) {
                    textWithAccessibility = initialConflictSectionsWithDeadEnd.deadEndCTA;
                }
                if ((i & 4) != 0) {
                    list = initialConflictSectionsWithDeadEnd.sections;
                }
                return initialConflictSectionsWithDeadEnd.copy(str, textWithAccessibility, list);
            }

            @NotNull
            /* JADX INFO: renamed from: component1, reason: from getter */
            public final String getTitle() {
                return this.title;
            }

            @NotNull
            /* JADX INFO: renamed from: component2, reason: from getter */
            public final TextWithAccessibility getDeadEndCTA() {
                return this.deadEndCTA;
            }

            @NotNull
            public final List<g> component3() {
                return this.sections;
            }

            @NotNull
            public final InitialConflictSectionsWithDeadEnd copy(@NotNull String title, @NotNull TextWithAccessibility deadEndCTA, @NotNull List<? extends g> sections) {
                Intrinsics.checkNotNullParameter(title, "title");
                Intrinsics.checkNotNullParameter(deadEndCTA, "deadEndCTA");
                Intrinsics.checkNotNullParameter(sections, "sections");
                return new InitialConflictSectionsWithDeadEnd(title, deadEndCTA, sections);
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof InitialConflictSectionsWithDeadEnd)) {
                    return false;
                }
                InitialConflictSectionsWithDeadEnd initialConflictSectionsWithDeadEnd = (InitialConflictSectionsWithDeadEnd) other;
                return Intrinsics.areEqual(this.title, initialConflictSectionsWithDeadEnd.title) && Intrinsics.areEqual(this.deadEndCTA, initialConflictSectionsWithDeadEnd.deadEndCTA) && Intrinsics.areEqual(this.sections, initialConflictSectionsWithDeadEnd.sections);
            }

            @NotNull
            public final TextWithAccessibility getDeadEndCTA() {
                return this.deadEndCTA;
            }

            @NotNull
            public final List<g> getSections() {
                return this.sections;
            }

            @NotNull
            public final String getTitle() {
                return this.title;
            }

            public int hashCode() {
                return (((this.title.hashCode() * 31) + this.deadEndCTA.hashCode()) * 31) + this.sections.hashCode();
            }

            @NotNull
            public String toString() {
                return "InitialConflictSectionsWithDeadEnd(title=" + this.title + ", deadEndCTA=" + this.deadEndCTA + ", sections=" + this.sections + ")";
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/jam/OrionJamViewModel$UIState$NoRemainingGuestToContinue;", "Lcom/disney/wdpro/ma/orion/ui/jam/OrionJamViewModel$UIState;", "<init>", "()V", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class NoRemainingGuestToContinue extends UIState {
            public static final int $stable = 0;

            @NotNull
            public static final NoRemainingGuestToContinue INSTANCE = new NoRemainingGuestToContinue();

            private NoRemainingGuestToContinue() {
                super(null);
            }
        }

        @Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B!\u0012\u0010\u0010\u0002\u001a\f\u0012\u0004\u0012\u00020\u00040\u0003j\u0002`\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u0013\u0010\u000e\u001a\f\u0012\u0004\u0012\u00020\u00040\u0003j\u0002`\u0005HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0007HÆ\u0003J'\u0010\u0010\u001a\u00020\u00002\u0012\b\u0002\u0010\u0002\u001a\f\u0012\u0004\u0012\u00020\u00040\u0003j\u0002`\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0007HÆ\u0001J\u0013\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001R\u001b\u0010\u0002\u001a\f\u0012\u0004\u0012\u00020\u00040\u0003j\u0002`\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u0019"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/jam/OrionJamViewModel$UIState$ResolveButtonClicked;", "Lcom/disney/wdpro/ma/orion/ui/jam/OrionJamViewModel$UIState;", "section", "Lcom/disney/wdpro/ma/support/jam/models/MAJamSection;", "Lcom/disney/wdpro/ma/orion/ui/common/models/OrionGuestModel;", "Lcom/disney/wdpro/ma/orion/ui/jam/OrionJamSection;", "resolution", "Lcom/disney/wdpro/ma/support/jam/models/MAJamConflictResolution;", "<init>", "(Lcom/disney/wdpro/ma/support/jam/models/MAJamSection;Lcom/disney/wdpro/ma/support/jam/models/MAJamConflictResolution;)V", "getSection", "()Lcom/disney/wdpro/ma/support/jam/models/MAJamSection;", "getResolution", "()Lcom/disney/wdpro/ma/support/jam/models/MAJamConflictResolution;", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class ResolveButtonClicked extends UIState {
            public static final int $stable = 8;

            @NotNull
            private final MAJamConflictResolution resolution;

            @NotNull
            private final MAJamSection<OrionGuestModel> section;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public ResolveButtonClicked(@NotNull MAJamSection<OrionGuestModel> mAJamSection, @NotNull MAJamConflictResolution mAJamConflictResolution) {
                super(null);
                Intrinsics.checkNotNullParameter(mAJamSection, "section");
                Intrinsics.checkNotNullParameter(mAJamConflictResolution, "resolution");
                this.section = mAJamSection;
                this.resolution = mAJamConflictResolution;
            }

            /* JADX WARN: Multi-variable type inference failed */
            public static /* synthetic */ ResolveButtonClicked copy$default(ResolveButtonClicked resolveButtonClicked, MAJamSection mAJamSection, MAJamConflictResolution mAJamConflictResolution, int i, Object obj) {
                if ((i & 1) != 0) {
                    mAJamSection = resolveButtonClicked.section;
                }
                if ((i & 2) != 0) {
                    mAJamConflictResolution = resolveButtonClicked.resolution;
                }
                return resolveButtonClicked.copy(mAJamSection, mAJamConflictResolution);
            }

            @NotNull
            public final MAJamSection<OrionGuestModel> component1() {
                return this.section;
            }

            @NotNull
            /* JADX INFO: renamed from: component2, reason: from getter */
            public final MAJamConflictResolution getResolution() {
                return this.resolution;
            }

            @NotNull
            public final ResolveButtonClicked copy(@NotNull MAJamSection<OrionGuestModel> section, @NotNull MAJamConflictResolution resolution) {
                Intrinsics.checkNotNullParameter(section, "section");
                Intrinsics.checkNotNullParameter(resolution, "resolution");
                return new ResolveButtonClicked(section, resolution);
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof ResolveButtonClicked)) {
                    return false;
                }
                ResolveButtonClicked resolveButtonClicked = (ResolveButtonClicked) other;
                return Intrinsics.areEqual(this.section, resolveButtonClicked.section) && Intrinsics.areEqual(this.resolution, resolveButtonClicked.resolution);
            }

            @NotNull
            public final MAJamConflictResolution getResolution() {
                return this.resolution;
            }

            @NotNull
            public final MAJamSection<OrionGuestModel> getSection() {
                return this.section;
            }

            public int hashCode() {
                return (this.section.hashCode() * 31) + this.resolution.hashCode();
            }

            @NotNull
            public String toString() {
                return "ResolveButtonClicked(section=" + this.section + ", resolution=" + this.resolution + ")";
            }
        }

        @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0087\b\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0016\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002HÆ\u0003¢\u0006\u0004\b\u0007\u0010\bJ \u0010\t\u001a\u00020\u00002\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002HÆ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0014\u001a\u00020\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015R\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0016\u001a\u0004\b\u0017\u0010\b¨\u0006\u0018"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/jam/OrionJamViewModel$UIState$UpdateSections;", "Lcom/disney/wdpro/ma/orion/ui/jam/OrionJamViewModel$UIState;", "", "Lcom/disney/wdpro/commons/adapter/g;", "sections", "<init>", "(Ljava/util/List;)V", "component1", "()Ljava/util/List;", "copy", "(Ljava/util/List;)Lcom/disney/wdpro/ma/orion/ui/jam/OrionJamViewModel$UIState$UpdateSections;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/util/List;", "getSections", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class UpdateSections extends UIState {
            public static final int $stable = 8;

            @NotNull
            private final List<g> sections;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public UpdateSections(@NotNull List<? extends g> list) {
                super(null);
                Intrinsics.checkNotNullParameter(list, "sections");
                this.sections = list;
            }

            /* JADX WARN: Multi-variable type inference failed */
            public static /* synthetic */ UpdateSections copy$default(UpdateSections updateSections, List list, int i, Object obj) {
                if ((i & 1) != 0) {
                    list = updateSections.sections;
                }
                return updateSections.copy(list);
            }

            @NotNull
            public final List<g> component1() {
                return this.sections;
            }

            @NotNull
            public final UpdateSections copy(@NotNull List<? extends g> sections) {
                Intrinsics.checkNotNullParameter(sections, "sections");
                return new UpdateSections(sections);
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof UpdateSections) && Intrinsics.areEqual(this.sections, ((UpdateSections) other).sections);
            }

            @NotNull
            public final List<g> getSections() {
                return this.sections;
            }

            public int hashCode() {
                return this.sections.hashCode();
            }

            @NotNull
            public String toString() {
                return "UpdateSections(sections=" + this.sections + ")";
            }
        }

        public /* synthetic */ UIState(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private UIState() {
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.ma.orion.ui.jam.OrionJamViewModel$getDisplayItems$1, reason: invalid class name */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.ma.orion.ui.jam.OrionJamViewModel", f = "OrionJamViewModel.kt", i = {}, l = {OppErrorCodes.INVALID_PARAMETERS}, m = "getDisplayItems", n = {}, s = {}, v = 1)
    static final class AnonymousClass1 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return OrionJamViewModel.this.getDisplayItems(this);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.ma.orion.ui.jam.OrionJamViewModel$initFlow$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.ma.orion.ui.jam.OrionJamViewModel$initFlow$1", f = "OrionJamViewModel.kt", i = {}, l = {99}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class C01171 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        Object L$0;
        int label;

        C01171(Continuation<? super C01171> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return OrionJamViewModel.this.new C01171(continuation);
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
        public final Object invokeSuspend(Object obj) throws NoWhenBranchMatchedException {
            r0 r0Var;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                r0 r0Var2 = OrionJamViewModel.this.stateLiveData;
                OrionJamViewModel orionJamViewModel = OrionJamViewModel.this;
                this.L$0 = r0Var2;
                this.label = 1;
                Object displayItems = orionJamViewModel.getDisplayItems(this);
                if (displayItems == coroutine_suspended) {
                    return coroutine_suspended;
                }
                obj = displayItems;
                r0Var = r0Var2;
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                r0Var = (r0) this.L$0;
                ResultKt.throwOnFailure(obj);
            }
            r0Var.setValue(obj);
            return Unit.INSTANCE;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.ma.orion.ui.jam.OrionJamViewModel$onSectionRemoved$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.ma.orion.ui.jam.OrionJamViewModel$onSectionRemoved$1", f = "OrionJamViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class C01181 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        final /* synthetic */ MAJamSection<OrionGuestModel> $section;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C01181(MAJamSection<OrionGuestModel> mAJamSection, Continuation<? super C01181> continuation) {
            super(2, continuation);
            this.$section = mAJamSection;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return OrionJamViewModel.this.new C01181(this.$section, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object updateSections;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            OrionJamAnalyticsHelper orionJamAnalyticsHelper = OrionJamViewModel.this.analyticsHelper;
            OrionJamNavData orionJamNavData = OrionJamViewModel.this.initData;
            OrionJamContent orionJamContent = null;
            if (orionJamNavData == null) {
                Intrinsics.throwUninitializedPropertyAccessException("initData");
                orionJamNavData = null;
            }
            String pageDetailName = orionJamNavData.getPageDetailName();
            OrionJamNavData orionJamNavData2 = OrionJamViewModel.this.initData;
            if (orionJamNavData2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("initData");
                orionJamNavData2 = null;
            }
            String productId = orionJamNavData2.getProductId();
            OrionJamNavData orionJamNavData3 = OrionJamViewModel.this.initData;
            if (orionJamNavData3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("initData");
                orionJamNavData3 = null;
            }
            orionJamAnalyticsHelper.trackActionRemoveGuest(pageDetailName, productId, orionJamNavData3.getOrionFacilityInfo(), this.$section.getTitle().getText() + ":" + this.$section.getPartyMembers().size(), this.$section.getTitle().getText(), this.$section.getDescription().getText(), CollectionsKt.toSet(this.$section.getPartyMembers()));
            MAJamSectionsManager mAJamSectionsManager = OrionJamViewModel.this.sectionsManager;
            if (mAJamSectionsManager == null) {
                Intrinsics.throwUninitializedPropertyAccessException("sectionsManager");
                mAJamSectionsManager = null;
            }
            mAJamSectionsManager.removeConflictSection(this.$section);
            r0 r0Var = OrionJamViewModel.this.stateLiveData;
            MAJamSectionsManager mAJamSectionsManager2 = OrionJamViewModel.this.sectionsManager;
            if (mAJamSectionsManager2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("sectionsManager");
                mAJamSectionsManager2 = null;
            }
            if (mAJamSectionsManager2.areAllConflictsResolved()) {
                MAJamSectionsManager mAJamSectionsManager3 = OrionJamViewModel.this.sectionsManager;
                if (mAJamSectionsManager3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("sectionsManager");
                    mAJamSectionsManager3 = null;
                }
                MAJamSection allSetSection = mAJamSectionsManager3.getAllSetSection();
                if (allSetSection == null) {
                    updateSections = UIState.NoRemainingGuestToContinue.INSTANCE;
                } else {
                    OrionJamViewModel.this.remainingPartyMembers = CollectionsKt.toSet(allSetSection.getPartyMembers());
                    Set set = OrionJamViewModel.this.originalPartyMembers;
                    if (set == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("originalPartyMembers");
                        set = null;
                    }
                    Set set2 = OrionJamViewModel.this.remainingPartyMembers;
                    if (set2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("remainingPartyMembers");
                        set2 = null;
                    }
                    Set setMinus = SetsKt.minus(set, set2);
                    OrionJamContent orionJamContent2 = OrionJamViewModel.this.content;
                    if (orionJamContent2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("content");
                    } else {
                        orionJamContent = orionJamContent2;
                    }
                    updateSections = new UIState.AllSetState(orionJamContent.getConflictsResolvedState().getScreenTitle().getText(), allSetSection, setMinus);
                }
            } else {
                OrionJamContent orionJamContent3 = OrionJamViewModel.this.sectionsManager;
                if (orionJamContent3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("sectionsManager");
                } else {
                    orionJamContent = orionJamContent3;
                }
                updateSections = new UIState.UpdateSections(ListExtensionsKt.intersperse(orionJamContent.getSectionsToDisplay(), new MAHorzLineDelegateAdapter.MAHorzLineViewType(MAHorzLineDelegateAdapter.DividerType.THICK_DIVIDER, (ViewMargins) null, (Integer) null, (MADimensionSpec) null, 14, (DefaultConstructorMarker) null)));
            }
            r0Var.setValue(updateSections);
            return Unit.INSTANCE;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Inject
    public OrionJamViewModel(@NotNull MAJamSectionsManager.Factory<OrionGuestModel, OrionJamContent, OrionJamScreenConfig, OrionProductType> factory, @NotNull MAScreenContentSuspendRepository<OrionJamContent> mAScreenContentSuspendRepository, @NotNull OrionJamAnalyticsHelper orionJamAnalyticsHelper, @NotNull OrionJamNavOutputs orionJamNavOutputs, @NotNull o oVar) {
        Intrinsics.checkNotNullParameter(factory, "sectionsManagerFactory");
        Intrinsics.checkNotNullParameter(mAScreenContentSuspendRepository, "contentRepository");
        Intrinsics.checkNotNullParameter(orionJamAnalyticsHelper, "analyticsHelper");
        Intrinsics.checkNotNullParameter(orionJamNavOutputs, "navOutputs");
        Intrinsics.checkNotNullParameter(oVar, "crashHelper");
        this.sectionsManagerFactory = factory;
        this.contentRepository = mAScreenContentSuspendRepository;
        this.analyticsHelper = orionJamAnalyticsHelper;
        this.navOutputs = orionJamNavOutputs;
        this.crashHelper = oVar;
        this.stateLiveData = new r0<>();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object getDisplayItems(Continuation<? super UIState> continuation) throws NoWhenBranchMatchedException {
        AnonymousClass1 anonymousClass1;
        if (continuation instanceof AnonymousClass1) {
            anonymousClass1 = (AnonymousClass1) continuation;
            int i = anonymousClass1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                anonymousClass1.label = i - Integer.MIN_VALUE;
            } else {
                anonymousClass1 = new AnonymousClass1(continuation);
            }
        } else {
            anonymousClass1 = new AnonymousClass1(continuation);
        }
        Object screenContent = anonymousClass1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = anonymousClass1.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(screenContent);
            MAScreenContentSuspendRepository<OrionJamContent> mAScreenContentSuspendRepository = this.contentRepository;
            anonymousClass1.label = 1;
            screenContent = mAScreenContentSuspendRepository.getScreenContent(anonymousClass1);
            if (screenContent == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(screenContent);
        }
        Result.Success success = (Result) screenContent;
        if (!(success instanceof Result.Success)) {
            if (success instanceof Result.Failure) {
                return getDisplayItemsFailure();
            }
            throw new NoWhenBranchMatchedException();
        }
        OrionJamContent orionJamContent = (OrionJamContent) success.getData();
        this.content = orionJamContent;
        if (orionJamContent == null) {
            Intrinsics.throwUninitializedPropertyAccessException("content");
            orionJamContent = null;
        }
        return getDisplayItemsSuccess(orionJamContent);
    }

    private final UIState getDisplayItemsFailure() {
        return new UIState.Failure(MAStackTraceAtCurrentLocation.Companion.getThrowable());
    }

    private final UIState getDisplayItemsSuccess(OrionJamContent content) {
        Result.Success failure;
        OrionJamScreenConfig orionJamScreenConfig;
        o oVar = this.crashHelper;
        try {
            OrionJamNavData orionJamNavData = this.initData;
            OrionJamNavData orionJamNavData2 = null;
            if (orionJamNavData == null) {
                Intrinsics.throwUninitializedPropertyAccessException("initData");
                orionJamNavData = null;
            }
            this.originalPartyMembers = orionJamNavData.getOriginalPartyMembers();
            MAJamSectionsManager.Factory<OrionGuestModel, OrionJamContent, OrionJamScreenConfig, OrionProductType> factory = this.sectionsManagerFactory;
            OrionJamNavData orionJamNavData3 = this.initData;
            if (orionJamNavData3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("initData");
                orionJamNavData3 = null;
            }
            Set<OrionGuestModel> originalPartyMembers = orionJamNavData3.getOriginalPartyMembers();
            OrionConflictType eligible = OrionConflictType.INSTANCE.getELIGIBLE();
            OrionJamScreenConfig orionJamScreenConfig2 = this.screenConfig;
            if (orionJamScreenConfig2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("screenConfig");
                orionJamScreenConfig = null;
            } else {
                orionJamScreenConfig = orionJamScreenConfig2;
            }
            OrionJamNavData orionJamNavData4 = this.initData;
            if (orionJamNavData4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("initData");
                orionJamNavData4 = null;
            }
            MAJamSectionsManager<OrionGuestModel> mAJamSectionsManagerCreateSectionsManager = factory.createSectionsManager(originalPartyMembers, content, eligible, orionJamScreenConfig, orionJamNavData4.getProductType());
            this.sectionsManager = mAJamSectionsManagerCreateSectionsManager;
            if (mAJamSectionsManagerCreateSectionsManager == null) {
                Intrinsics.throwUninitializedPropertyAccessException("sectionsManager");
                mAJamSectionsManagerCreateSectionsManager = null;
            }
            List sectionsToDisplay = mAJamSectionsManagerCreateSectionsManager.getSectionsToDisplay();
            OrionJamAnalyticsHelper orionJamAnalyticsHelper = this.analyticsHelper;
            OrionJamNavData orionJamNavData5 = this.initData;
            if (orionJamNavData5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("initData");
            } else {
                orionJamNavData2 = orionJamNavData5;
            }
            orionJamAnalyticsHelper.trackStateJAMScreenLoad(orionJamNavData2);
            failure = new Result.Success(new UIState.InitialConflictSections(content.getPageTitle().getText(), content.getConflictsResolvedState().getContinueCta(), ListExtensionsKt.intersperse(sectionsToDisplay, new MAHorzLineDelegateAdapter.MAHorzLineViewType(MAHorzLineDelegateAdapter.DividerType.THICK_DIVIDER, (ViewMargins) null, (Integer) null, (MADimensionSpec) null, 14, (DefaultConstructorMarker) null))));
        } catch (Exception e) {
            oVar.recordHandledException(e);
            failure = new Result.Failure(e);
        }
        return (UIState) com.disney.wdpro.ma.support.core.result.ResultKt.successOr(failure, new UIState.Failure(MAStackTraceAtCurrentLocation.Companion.getThrowable()));
    }

    @NotNull
    public final m0<UIState> getStateChanges() {
        return this.stateLiveData;
    }

    public final void initFlow(@NotNull OrionJAMFragment.OrionJamConfig config, @NotNull OrionJamScreenConfig screenConfig) {
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(screenConfig, "screenConfig");
        this.screenConfig = screenConfig;
        this.config = config;
        this.initData = config.getInitData();
        i.d(s1.a(this), (CoroutineContext) null, (kotlinx.coroutines.r0) null, new C01171(null), 3, (Object) null);
    }

    public final void onContinueButtonPressed() {
        OrionJamAnalyticsHelper orionJamAnalyticsHelper = this.analyticsHelper;
        Set<OrionGuestModel> set = this.remainingPartyMembers;
        OrionJAMFragment.OrionJamConfig orionJamConfig = null;
        if (set == null) {
            Intrinsics.throwUninitializedPropertyAccessException("remainingPartyMembers");
            set = null;
        }
        OrionJamNavData orionJamNavData = this.initData;
        if (orionJamNavData == null) {
            Intrinsics.throwUninitializedPropertyAccessException("initData");
            orionJamNavData = null;
        }
        String pageDetailName = orionJamNavData.getPageDetailName();
        OrionJamNavData orionJamNavData2 = this.initData;
        if (orionJamNavData2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("initData");
            orionJamNavData2 = null;
        }
        OrionFacilityInfo orionFacilityInfo = orionJamNavData2.getOrionFacilityInfo();
        OrionJamNavData orionJamNavData3 = this.initData;
        if (orionJamNavData3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("initData");
            orionJamNavData3 = null;
        }
        orionJamAnalyticsHelper.trackActionContinue(set, pageDetailName, orionFacilityInfo, orionJamNavData3.getProductId());
        OrionJamNavOutputs orionJamNavOutputs = this.navOutputs;
        OrionJAMFragment.OrionJamConfig orionJamConfig2 = this.config;
        if (orionJamConfig2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("config");
        } else {
            orionJamConfig = orionJamConfig2;
        }
        orionJamNavOutputs.onConflictsResolved(orionJamConfig);
    }

    public final void onResolveButtonClicked(@NotNull MAJamSection<OrionGuestModel> section, @NotNull MAJamConflictResolution resolution) {
        Intrinsics.checkNotNullParameter(section, "section");
        Intrinsics.checkNotNullParameter(resolution, "resolution");
        OrionJamNavOutputs orionJamNavOutputs = this.navOutputs;
        OrionJAMFragment.OrionJamConfig orionJamConfig = this.config;
        if (orionJamConfig == null) {
            Intrinsics.throwUninitializedPropertyAccessException("config");
            orionJamConfig = null;
        }
        orionJamNavOutputs.onResolutionClicked(orionJamConfig, section, resolution);
    }

    public final void onSectionRemoved(@NotNull MAJamSection<OrionGuestModel> section) {
        Intrinsics.checkNotNullParameter(section, "section");
        i.d(s1.a(this), (CoroutineContext) null, (kotlinx.coroutines.r0) null, new C01181(section, null), 3, (Object) null);
    }
}
