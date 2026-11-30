package com.disney.wdpro.ma.orion.ui.routing.flex.booking;

import androidx.lifecycle.m0;
import androidx.lifecycle.r0;
import androidx.lifecycle.r1;
import androidx.lifecycle.s1;
import com.disney.wdpro.analytics.o;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.disney.wdpro.ma.orion.cms.dynamicdata.CommonContent;
import com.disney.wdpro.ma.orion.cms.dynamicdata.OrionCMSDocument;
import com.disney.wdpro.ma.orion.cms.dynamicdata.common.OrionCommonContentRepository;
import com.disney.wdpro.ma.orion.cms.dynamicdata.common.OrionCommonScreenContent;
import com.disney.wdpro.ma.orion.domain.repositories.guest.model.OrionGuestModel;
import com.disney.wdpro.ma.orion.domain.repositories.guest.usecase.OrionGetGuestsWithGeniePlusStatus;
import com.disney.wdpro.ma.orion.domain.repositories.model.common.OrionProductType;
import com.disney.wdpro.ma.orion.ui.R;
import com.disney.wdpro.ma.orion.ui.before_we_get_started.OrionPamBWGSRouterViewModel;
import com.disney.wdpro.ma.orion.ui.common.deeplinks.OrionDeepLinkConstants;
import com.disney.wdpro.ma.orion.ui.common.enums.OrionAdmissionType;
import com.disney.wdpro.ma.orion.ui.common.extensions.AdmissionTypeExtensionsKt;
import com.disney.wdpro.ma.orion.ui.common.models.OrionFacilityInfo;
import com.disney.wdpro.ma.orion.ui.common.models.OrionFullScreenLoaderConfig;
import com.disney.wdpro.ma.orion.ui.jam.commons.enums.OrionConflictType;
import com.disney.wdpro.ma.orion.ui.navigation.flex.booking.OrionFlexBookingNavigationScreenAction;
import com.disney.wdpro.ma.orion.ui.routing.flex.booking.navigation.OrionFlexBookingRoutingNavOutputs;
import com.disney.wdpro.ma.support.assets.MAAssetType;
import com.disney.wdpro.ma.support.core.result.Result;
import com.disney.wdpro.ma.support.couchbase.dynamicdata.MagicAccessDynamicData;
import com.disney.wdpro.ma.support.facility.MAFacilityRepository;
import com.disney.wdpro.ma.support.facility.model.MAFacility;
import com.disney.wdpro.ma.support.facility.model.MAParkExperience;
import com.disney.wdpro.opp.dine.data.services.util.ServicesConstants;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.Iterator;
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

/* JADX INFO: loaded from: classes14.dex */
@Metadata(d1 = {"\u0000¤\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001:\u0001YBK\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0010\u0010\r\u001a\f\u0012\u0004\u0012\u00020\u000b0\nj\u0002`\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0012\u0010\u0013JC\u0010\u001f\u001a\u00020\u001e2\u0006\u0010\u0015\u001a\u00020\u00142\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00170\u00162\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00170\u00162\u0006\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u001d\u001a\u00020\u001cH\u0002¢\u0006\u0004\b\u001f\u0010 J\u008d\u0001\u00100\u001a\u00020\u001e2\b\u0010!\u001a\u0004\u0018\u00010\u001c2\u000e\u0010\"\u001a\n\u0012\u0004\u0012\u00020\u0017\u0018\u00010\u00162\u000e\u0010#\u001a\n\u0012\u0004\u0012\u00020\u0017\u0018\u00010\u00162\u0006\u0010%\u001a\u00020$2\b\u0010'\u001a\u0004\u0018\u00010&2\b\u0010\u001d\u001a\u0004\u0018\u00010\u001c2\b\u0010(\u001a\u0004\u0018\u00010\u001c2\b\u0010)\u001a\u0004\u0018\u00010\u001c2\u0006\u0010+\u001a\u00020*2\b\u0010,\u001a\u0004\u0018\u00010\u001c2\b\u0010-\u001a\u0004\u0018\u00010\u001c2\u0006\u0010/\u001a\u00020.H\u0002¢\u0006\u0004\b0\u00101J\u0017\u00104\u001a\u00020\u00172\u0006\u00103\u001a\u000202H\u0002¢\u0006\u0004\b4\u00105J\u0015\u00106\u001a\u00020\u001e2\u0006\u0010\u001b\u001a\u00020\u001a¢\u0006\u0004\b6\u00107J_\u0010@\u001a\u00020\u001e2\u0006\u00109\u001a\u0002082\u0006\u0010:\u001a\u00020\u001c2\u0006\u0010;\u001a\u00020$2\u0006\u0010<\u001a\u00020\u001c2\f\u0010=\u001a\b\u0012\u0004\u0012\u00020\u00170\u00162\b\u0010(\u001a\u0004\u0018\u00010\u001c2\u0006\u0010>\u001a\u00020\u001c2\b\u0010,\u001a\u0004\u0018\u00010\u001c2\u0006\u0010?\u001a\u00020*¢\u0006\u0004\b@\u0010AJU\u0010D\u001a\u00020\u001e2\u0006\u0010%\u001a\u00020$2\u0006\u0010+\u001a\u00020*2\b\u0010<\u001a\u0004\u0018\u00010\u001c2\b\u0010'\u001a\u0004\u0018\u00010&2\b\u0010,\u001a\u0004\u0018\u00010\u001c2\b\u0010-\u001a\u0004\u0018\u00010\u001c2\u0006\u0010B\u001a\u00020.2\u0006\u0010C\u001a\u00020.¢\u0006\u0004\bD\u0010ER\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010FR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010GR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010HR\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010IR\u001e\u0010\r\u001a\f\u0012\u0004\u0012\u00020\u000b0\nj\u0002`\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010JR\u0014\u0010\u000f\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010KR\u0014\u0010\u0011\u001a\u00020\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010LR\u0016\u0010\u001b\u001a\u00020\u001a8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u001b\u0010MR\u001a\u0010P\u001a\b\u0012\u0004\u0012\u00020O0N8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bP\u0010QR\u0014\u0010T\u001a\u00020\u001c8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bR\u0010SR\u0017\u0010X\u001a\b\u0012\u0004\u0012\u00020O0U8F¢\u0006\u0006\u001a\u0004\bV\u0010W¨\u0006Z"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/routing/flex/booking/OrionFlexBookingRoutingViewModel;", "Landroidx/lifecycle/r1;", "Lcom/disney/wdpro/analytics/o;", "crashHelper", "Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;", "authenticationManager", "Lcom/disney/wdpro/ma/support/facility/MAFacilityRepository;", "facilityRepository", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/common/OrionCommonContentRepository;", "orionCommonContentRepository", "Lcom/disney/wdpro/ma/support/couchbase/dynamicdata/MagicAccessDynamicData;", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/OrionCMSDocument;", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/OrionCMSDynamicData;", "cmsDynamicData", "Lcom/disney/wdpro/ma/orion/ui/routing/flex/booking/navigation/OrionFlexBookingRoutingNavOutputs;", "orionFlexBookingNavOutputs", "Lcom/disney/wdpro/ma/orion/domain/repositories/guest/usecase/OrionGetGuestsWithGeniePlusStatus;", "orionGetGuestsWithGeniePlusStatus", "<init>", "(Lcom/disney/wdpro/analytics/o;Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;Lcom/disney/wdpro/ma/support/facility/MAFacilityRepository;Lcom/disney/wdpro/ma/orion/cms/dynamicdata/common/OrionCommonContentRepository;Lcom/disney/wdpro/ma/support/couchbase/dynamicdata/MagicAccessDynamicData;Lcom/disney/wdpro/ma/orion/ui/routing/flex/booking/navigation/OrionFlexBookingRoutingNavOutputs;Lcom/disney/wdpro/ma/orion/domain/repositories/guest/usecase/OrionGetGuestsWithGeniePlusStatus;)V", "Lcom/disney/wdpro/ma/orion/domain/repositories/guest/usecase/OrionGetGuestsWithGeniePlusStatus$GuestsWithGenieStatus;", "geniePlusStatus", "", "Lcom/disney/wdpro/ma/orion/ui/common/models/OrionGuestModel;", "onboardedGuests", "ineligibleGuests", "Lcom/disney/wdpro/ma/orion/ui/routing/flex/booking/OrionFlexBookingRoutingFragment$Companion$OrionFlexBookingRoutingFragmentNavData;", "navData", "", "parkId", "", "navigateToNextPage", "(Lcom/disney/wdpro/ma/orion/domain/repositories/guest/usecase/OrionGetGuestsWithGeniePlusStatus$GuestsWithGenieStatus;Ljava/util/Set;Ljava/util/Set;Lcom/disney/wdpro/ma/orion/ui/routing/flex/booking/OrionFlexBookingRoutingFragment$Companion$OrionFlexBookingRoutingFragmentNavData;Ljava/lang/String;)V", "activeGuestId", "eligibleParty", "ineligibleParty", "Lcom/disney/wdpro/ma/orion/ui/common/models/OrionFacilityInfo;", "facilityInfo", "Ljava/time/LocalTime;", OrionDeepLinkConstants.AVAIL_TIME_KEY, "parkName", "attractionName", "Lcom/disney/wdpro/ma/orion/domain/repositories/model/common/OrionProductType;", ServicesConstants.PRODUCT_TYPE, OrionDeepLinkConstants.COMPLETION_DEEP_LINK_KEY, "geniePlusCompletionDeepLink", "", "isOnboarded", "handleGoToReviewFlexBooking", "(Ljava/lang/String;Ljava/util/Set;Ljava/util/Set;Lcom/disney/wdpro/ma/orion/ui/common/models/OrionFacilityInfo;Ljava/time/LocalTime;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/ma/orion/domain/repositories/model/common/OrionProductType;Ljava/lang/String;Ljava/lang/String;Z)V", "Lcom/disney/wdpro/ma/orion/domain/repositories/guest/model/OrionGuestModel;", "domainModel", "mapDomainOrionGuestModelToUiModel", "(Lcom/disney/wdpro/ma/orion/domain/repositories/guest/model/OrionGuestModel;)Lcom/disney/wdpro/ma/orion/ui/common/models/OrionGuestModel;", "initFlow", "(Lcom/disney/wdpro/ma/orion/ui/routing/flex/booking/OrionFlexBookingRoutingFragment$Companion$OrionFlexBookingRoutingFragmentNavData;)V", "Lcom/disney/wdpro/ma/orion/ui/navigation/flex/booking/OrionFlexBookingNavigationScreenAction;", "nextAction", "pageDetailName", "orionFacilityInfo", "productId", "originalPartyMembers", "bookingWindow", "orionProductType", "handleConflictsFound", "(Lcom/disney/wdpro/ma/orion/ui/navigation/flex/booking/OrionFlexBookingNavigationScreenAction;Ljava/lang/String;Lcom/disney/wdpro/ma/orion/ui/common/models/OrionFacilityInfo;Ljava/lang/String;Ljava/util/Set;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/ma/orion/domain/repositories/model/common/OrionProductType;)V", "showCloseOnGeniePurchaseFlow", OrionDeepLinkConstants.HAS_SEEN_INTRO_KEY, "navigateToChooseParty", "(Lcom/disney/wdpro/ma/orion/ui/common/models/OrionFacilityInfo;Lcom/disney/wdpro/ma/orion/domain/repositories/model/common/OrionProductType;Ljava/lang/String;Ljava/time/LocalTime;Ljava/lang/String;Ljava/lang/String;ZZ)V", "Lcom/disney/wdpro/analytics/o;", "Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;", "Lcom/disney/wdpro/ma/support/facility/MAFacilityRepository;", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/common/OrionCommonContentRepository;", "Lcom/disney/wdpro/ma/support/couchbase/dynamicdata/MagicAccessDynamicData;", "Lcom/disney/wdpro/ma/orion/ui/routing/flex/booking/navigation/OrionFlexBookingRoutingNavOutputs;", "Lcom/disney/wdpro/ma/orion/domain/repositories/guest/usecase/OrionGetGuestsWithGeniePlusStatus;", "Lcom/disney/wdpro/ma/orion/ui/routing/flex/booking/OrionFlexBookingRoutingFragment$Companion$OrionFlexBookingRoutingFragmentNavData;", "Landroidx/lifecycle/r0;", "Lcom/disney/wdpro/ma/orion/ui/routing/flex/booking/OrionFlexBookingRoutingViewModel$UIState;", "_state", "Landroidx/lifecycle/r0;", "getCmsErrorTitle", "()Ljava/lang/String;", "cmsErrorTitle", "Landroidx/lifecycle/m0;", "getState", "()Landroidx/lifecycle/m0;", "state", "UIState", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class OrionFlexBookingRoutingViewModel extends r1 {
    public static final int $stable = 8;

    @NotNull
    private final r0<UIState> _state;

    @NotNull
    private final AuthenticationManager authenticationManager;

    @NotNull
    private final MagicAccessDynamicData<OrionCMSDocument> cmsDynamicData;

    @NotNull
    private final o crashHelper;

    @NotNull
    private final MAFacilityRepository facilityRepository;
    private OrionFlexBookingRoutingFragment.Companion.OrionFlexBookingRoutingFragmentNavData navData;

    @NotNull
    private final OrionCommonContentRepository orionCommonContentRepository;

    @NotNull
    private final OrionFlexBookingRoutingNavOutputs orionFlexBookingNavOutputs;

    @NotNull
    private final OrionGetGuestsWithGeniePlusStatus orionGetGuestsWithGeniePlusStatus;

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0003\u0004\u0005\u0006B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0003\u0007\b\t¨\u0006\n"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/routing/flex/booking/OrionFlexBookingRoutingViewModel$UIState;", "", "<init>", "()V", "Loading", "DismissLoader", "Failure", "Lcom/disney/wdpro/ma/orion/ui/routing/flex/booking/OrionFlexBookingRoutingViewModel$UIState$DismissLoader;", "Lcom/disney/wdpro/ma/orion/ui/routing/flex/booking/OrionFlexBookingRoutingViewModel$UIState$Failure;", "Lcom/disney/wdpro/ma/orion/ui/routing/flex/booking/OrionFlexBookingRoutingViewModel$UIState$Loading;", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static abstract class UIState {
        public static final int $stable = 0;

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/routing/flex/booking/OrionFlexBookingRoutingViewModel$UIState$DismissLoader;", "Lcom/disney/wdpro/ma/orion/ui/routing/flex/booking/OrionFlexBookingRoutingViewModel$UIState;", "<init>", "()V", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class DismissLoader extends UIState {
            public static final int $stable = 0;

            @NotNull
            public static final DismissLoader INSTANCE = new DismissLoader();

            private DismissLoader() {
                super(null);
            }
        }

        @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0003\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0016"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/routing/flex/booking/OrionFlexBookingRoutingViewModel$UIState$Failure;", "Lcom/disney/wdpro/ma/orion/ui/routing/flex/booking/OrionFlexBookingRoutingViewModel$UIState;", "msg", "", "throwable", "", "<init>", "(Ljava/lang/String;Ljava/lang/Throwable;)V", "getMsg", "()Ljava/lang/String;", "getThrowable", "()Ljava/lang/Throwable;", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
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

        @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/routing/flex/booking/OrionFlexBookingRoutingViewModel$UIState$Loading;", "Lcom/disney/wdpro/ma/orion/ui/routing/flex/booking/OrionFlexBookingRoutingViewModel$UIState;", "loaderConfig", "Lcom/disney/wdpro/ma/orion/ui/common/models/OrionFullScreenLoaderConfig;", "<init>", "(Lcom/disney/wdpro/ma/orion/ui/common/models/OrionFullScreenLoaderConfig;)V", "getLoaderConfig", "()Lcom/disney/wdpro/ma/orion/ui/common/models/OrionFullScreenLoaderConfig;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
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

    /* JADX INFO: renamed from: com.disney.wdpro.ma.orion.ui.routing.flex.booking.OrionFlexBookingRoutingViewModel$initFlow$1, reason: invalid class name */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.ma.orion.ui.routing.flex.booking.OrionFlexBookingRoutingViewModel$initFlow$1", f = "OrionFlexBookingRoutingViewModel.kt", i = {0, 0, 0, 1, 1, 1, 1, 1, 1, 1, 1, 1}, l = {81, 96}, m = "invokeSuspend", n = {"crashHelper$iv", "$i$f$runCatchingWith", "$i$a$-runCatchingWith-OrionFlexBookingRoutingViewModel$initFlow$1$1", "crashHelper$iv", "$this$onSuccess$iv", "commonModel", OrionDeepLinkConstants.EXPERIENCE_ID_KEY, "parkId", "$i$f$runCatchingWith", "$i$a$-runCatchingWith-OrionFlexBookingRoutingViewModel$initFlow$1$1", "$i$f$onSuccess", "$i$a$-onSuccess-OrionFlexBookingRoutingViewModel$initFlow$1$1$1"}, s = {"L$0", "I$0", "I$1", "L$0", "L$3", "L$4", "L$5", "L$6", "I$0", "I$1", "I$2", "I$3"}, v = 1)
    @SourceDebugExtension({"SMAP\nOrionFlexBookingRoutingViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OrionFlexBookingRoutingViewModel.kt\ncom/disney/wdpro/ma/orion/ui/routing/flex/booking/OrionFlexBookingRoutingViewModel$initFlow$1\n+ 2 MAResultExtensions.kt\ncom/disney/wdpro/ma/support/core/result/MAResultExtensionsKt\n+ 3 Result.kt\ncom/disney/wdpro/ma/support/core/result/ResultKt\n+ 4 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,264:1\n27#2,2:265\n29#2,3:279\n62#3:267\n63#3:276\n71#3,2:277\n71#3,2:282\n1563#4:268\n1634#4,3:269\n1563#4:272\n1634#4,3:273\n*S KotlinDebug\n*F\n+ 1 OrionFlexBookingRoutingViewModel.kt\ncom/disney/wdpro/ma/orion/ui/routing/flex/booking/OrionFlexBookingRoutingViewModel$initFlow$1\n*L\n80#1:265,2\n80#1:279,3\n82#1:267\n82#1:276\n117#1:277,2\n120#1:282,2\n104#1:268\n104#1:269,3\n107#1:272\n107#1:273,3\n*E\n"})
    static final class AnonymousClass1 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        final /* synthetic */ OrionFlexBookingRoutingFragment.Companion.OrionFlexBookingRoutingFragmentNavData $navData;
        int I$0;
        int I$1;
        int I$2;
        int I$3;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        Object L$6;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(OrionFlexBookingRoutingFragment.Companion.OrionFlexBookingRoutingFragmentNavData orionFlexBookingRoutingFragmentNavData, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$navData = orionFlexBookingRoutingFragmentNavData;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return OrionFlexBookingRoutingViewModel.this.new AnonymousClass1(this.$navData, continuation);
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
        /* JADX WARN: Code duplicated, block: B:25:0x0091 A[Catch: Exception -> 0x00ec, TryCatch #1 {Exception -> 0x00ec, blocks: (B:43:0x0142, B:45:0x0148, B:46:0x016d, B:48:0x0173, B:49:0x0181, B:50:0x0198, B:52:0x019e, B:53:0x01ac, B:54:0x01b4, B:56:0x01b8, B:59:0x01d2, B:60:0x01d7, B:23:0x008b, B:25:0x0091, B:27:0x00e9, B:32:0x00f3, B:37:0x00fd, B:39:0x0107, B:61:0x01d8, B:62:0x01dd, B:63:0x01de, B:64:0x01e3), top: B:80:0x008b }] */
        /* JADX WARN: Code duplicated, block: B:27:0x00e9 A[Catch: Exception -> 0x00ec, TryCatch #1 {Exception -> 0x00ec, blocks: (B:43:0x0142, B:45:0x0148, B:46:0x016d, B:48:0x0173, B:49:0x0181, B:50:0x0198, B:52:0x019e, B:53:0x01ac, B:54:0x01b4, B:56:0x01b8, B:59:0x01d2, B:60:0x01d7, B:23:0x008b, B:25:0x0091, B:27:0x00e9, B:32:0x00f3, B:37:0x00fd, B:39:0x0107, B:61:0x01d8, B:62:0x01dd, B:63:0x01de, B:64:0x01e3), top: B:80:0x008b }] */
        /* JADX WARN: Code duplicated, block: B:30:0x00f0  */
        /* JADX WARN: Code duplicated, block: B:32:0x00f3 A[Catch: Exception -> 0x00ec, TRY_LEAVE, TryCatch #1 {Exception -> 0x00ec, blocks: (B:43:0x0142, B:45:0x0148, B:46:0x016d, B:48:0x0173, B:49:0x0181, B:50:0x0198, B:52:0x019e, B:53:0x01ac, B:54:0x01b4, B:56:0x01b8, B:59:0x01d2, B:60:0x01d7, B:23:0x008b, B:25:0x0091, B:27:0x00e9, B:32:0x00f3, B:37:0x00fd, B:39:0x0107, B:61:0x01d8, B:62:0x01dd, B:63:0x01de, B:64:0x01e3), top: B:80:0x008b }] */
        /* JADX WARN: Code duplicated, block: B:34:0x00f8  */
        /* JADX WARN: Code duplicated, block: B:37:0x00fd A[Catch: Exception -> 0x00ec, TRY_ENTER, TryCatch #1 {Exception -> 0x00ec, blocks: (B:43:0x0142, B:45:0x0148, B:46:0x016d, B:48:0x0173, B:49:0x0181, B:50:0x0198, B:52:0x019e, B:53:0x01ac, B:54:0x01b4, B:56:0x01b8, B:59:0x01d2, B:60:0x01d7, B:23:0x008b, B:25:0x0091, B:27:0x00e9, B:32:0x00f3, B:37:0x00fd, B:39:0x0107, B:61:0x01d8, B:62:0x01dd, B:63:0x01de, B:64:0x01e3), top: B:80:0x008b }] */
        /* JADX WARN: Code duplicated, block: B:39:0x0107 A[Catch: Exception -> 0x00ec, TryCatch #1 {Exception -> 0x00ec, blocks: (B:43:0x0142, B:45:0x0148, B:46:0x016d, B:48:0x0173, B:49:0x0181, B:50:0x0198, B:52:0x019e, B:53:0x01ac, B:54:0x01b4, B:56:0x01b8, B:59:0x01d2, B:60:0x01d7, B:23:0x008b, B:25:0x0091, B:27:0x00e9, B:32:0x00f3, B:37:0x00fd, B:39:0x0107, B:61:0x01d8, B:62:0x01dd, B:63:0x01de, B:64:0x01e3), top: B:80:0x008b }] */
        /* JADX WARN: Code duplicated, block: B:42:0x013e  */
        /* JADX WARN: Code duplicated, block: B:45:0x0148 A[Catch: Exception -> 0x00ec, TryCatch #1 {Exception -> 0x00ec, blocks: (B:43:0x0142, B:45:0x0148, B:46:0x016d, B:48:0x0173, B:49:0x0181, B:50:0x0198, B:52:0x019e, B:53:0x01ac, B:54:0x01b4, B:56:0x01b8, B:59:0x01d2, B:60:0x01d7, B:23:0x008b, B:25:0x0091, B:27:0x00e9, B:32:0x00f3, B:37:0x00fd, B:39:0x0107, B:61:0x01d8, B:62:0x01dd, B:63:0x01de, B:64:0x01e3), top: B:80:0x008b }] */
        /* JADX WARN: Code duplicated, block: B:48:0x0173 A[Catch: Exception -> 0x00ec, LOOP:0: B:46:0x016d->B:48:0x0173, LOOP_END, TryCatch #1 {Exception -> 0x00ec, blocks: (B:43:0x0142, B:45:0x0148, B:46:0x016d, B:48:0x0173, B:49:0x0181, B:50:0x0198, B:52:0x019e, B:53:0x01ac, B:54:0x01b4, B:56:0x01b8, B:59:0x01d2, B:60:0x01d7, B:23:0x008b, B:25:0x0091, B:27:0x00e9, B:32:0x00f3, B:37:0x00fd, B:39:0x0107, B:61:0x01d8, B:62:0x01dd, B:63:0x01de, B:64:0x01e3), top: B:80:0x008b }] */
        /* JADX WARN: Code duplicated, block: B:52:0x019e A[Catch: Exception -> 0x00ec, LOOP:1: B:50:0x0198->B:52:0x019e, LOOP_END, TryCatch #1 {Exception -> 0x00ec, blocks: (B:43:0x0142, B:45:0x0148, B:46:0x016d, B:48:0x0173, B:49:0x0181, B:50:0x0198, B:52:0x019e, B:53:0x01ac, B:54:0x01b4, B:56:0x01b8, B:59:0x01d2, B:60:0x01d7, B:23:0x008b, B:25:0x0091, B:27:0x00e9, B:32:0x00f3, B:37:0x00fd, B:39:0x0107, B:61:0x01d8, B:62:0x01dd, B:63:0x01de, B:64:0x01e3), top: B:80:0x008b }] */
        /* JADX WARN: Code duplicated, block: B:54:0x01b4 A[Catch: Exception -> 0x00ec, TryCatch #1 {Exception -> 0x00ec, blocks: (B:43:0x0142, B:45:0x0148, B:46:0x016d, B:48:0x0173, B:49:0x0181, B:50:0x0198, B:52:0x019e, B:53:0x01ac, B:54:0x01b4, B:56:0x01b8, B:59:0x01d2, B:60:0x01d7, B:23:0x008b, B:25:0x0091, B:27:0x00e9, B:32:0x00f3, B:37:0x00fd, B:39:0x0107, B:61:0x01d8, B:62:0x01dd, B:63:0x01de, B:64:0x01e3), top: B:80:0x008b }] */
        /* JADX WARN: Code duplicated, block: B:56:0x01b8 A[Catch: Exception -> 0x00ec, TryCatch #1 {Exception -> 0x00ec, blocks: (B:43:0x0142, B:45:0x0148, B:46:0x016d, B:48:0x0173, B:49:0x0181, B:50:0x0198, B:52:0x019e, B:53:0x01ac, B:54:0x01b4, B:56:0x01b8, B:59:0x01d2, B:60:0x01d7, B:23:0x008b, B:25:0x0091, B:27:0x00e9, B:32:0x00f3, B:37:0x00fd, B:39:0x0107, B:61:0x01d8, B:62:0x01dd, B:63:0x01de, B:64:0x01e3), top: B:80:0x008b }] */
        /* JADX WARN: Code duplicated, block: B:59:0x01d2 A[Catch: Exception -> 0x00ec, TryCatch #1 {Exception -> 0x00ec, blocks: (B:43:0x0142, B:45:0x0148, B:46:0x016d, B:48:0x0173, B:49:0x0181, B:50:0x0198, B:52:0x019e, B:53:0x01ac, B:54:0x01b4, B:56:0x01b8, B:59:0x01d2, B:60:0x01d7, B:23:0x008b, B:25:0x0091, B:27:0x00e9, B:32:0x00f3, B:37:0x00fd, B:39:0x0107, B:61:0x01d8, B:62:0x01dd, B:63:0x01de, B:64:0x01e3), top: B:80:0x008b }] */
        /* JADX WARN: Code duplicated, block: B:61:0x01d8 A[Catch: Exception -> 0x00ec, TryCatch #1 {Exception -> 0x00ec, blocks: (B:43:0x0142, B:45:0x0148, B:46:0x016d, B:48:0x0173, B:49:0x0181, B:50:0x0198, B:52:0x019e, B:53:0x01ac, B:54:0x01b4, B:56:0x01b8, B:59:0x01d2, B:60:0x01d7, B:23:0x008b, B:25:0x0091, B:27:0x00e9, B:32:0x00f3, B:37:0x00fd, B:39:0x0107, B:61:0x01d8, B:62:0x01dd, B:63:0x01de, B:64:0x01e3), top: B:80:0x008b }] */
        /* JADX WARN: Code duplicated, block: B:63:0x01de A[Catch: Exception -> 0x00ec, TryCatch #1 {Exception -> 0x00ec, blocks: (B:43:0x0142, B:45:0x0148, B:46:0x016d, B:48:0x0173, B:49:0x0181, B:50:0x0198, B:52:0x019e, B:53:0x01ac, B:54:0x01b4, B:56:0x01b8, B:59:0x01d2, B:60:0x01d7, B:23:0x008b, B:25:0x0091, B:27:0x00e9, B:32:0x00f3, B:37:0x00fd, B:39:0x0107, B:61:0x01d8, B:62:0x01dd, B:63:0x01de, B:64:0x01e3), top: B:80:0x008b }] */
        /* JADX WARN: Code duplicated, block: B:67:0x01e8 A[Catch: Exception -> 0x0039, TryCatch #2 {Exception -> 0x0039, blocks: (B:7:0x002d, B:65:0x01e4, B:67:0x01e8, B:68:0x01ff), top: B:81:0x002d }] */
        /* JADX WARN: Code duplicated, block: B:75:0x0216  */
        public final Object invokeSuspend(Object obj) throws NoWhenBranchMatchedException {
            o oVar;
            Object content;
            OrionFlexBookingRoutingViewModel orionFlexBookingRoutingViewModel;
            OrionFlexBookingRoutingFragment.Companion.OrionFlexBookingRoutingFragmentNavData orionFlexBookingRoutingFragmentNavData;
            o oVar2;
            int i;
            int i2;
            Result result;
            OrionCommonScreenContent orionCommonScreenContent;
            Object data;
            MAParkExperience mAParkExperience;
            String parkId;
            String id;
            Object guestsAndGeniePlusStatus;
            Result result2;
            OrionFlexBookingRoutingViewModel orionFlexBookingRoutingViewModel2;
            String str;
            OrionFlexBookingRoutingFragment.Companion.OrionFlexBookingRoutingFragmentNavData orionFlexBookingRoutingFragmentNavData2;
            Result.Success failure;
            OrionFlexBookingRoutingViewModel orionFlexBookingRoutingViewModel3;
            Result.Success success;
            ArrayList arrayList;
            Iterator it;
            ArrayList arrayList2;
            Iterator it2;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i3 = this.label;
            if (i3 == 0) {
                ResultKt.throwOnFailure(obj);
                o oVar3 = OrionFlexBookingRoutingViewModel.this.crashHelper;
                OrionFlexBookingRoutingViewModel orionFlexBookingRoutingViewModel4 = OrionFlexBookingRoutingViewModel.this;
                OrionFlexBookingRoutingFragment.Companion.OrionFlexBookingRoutingFragmentNavData orionFlexBookingRoutingFragmentNavData3 = this.$navData;
                try {
                    OrionCommonContentRepository orionCommonContentRepository = orionFlexBookingRoutingViewModel4.orionCommonContentRepository;
                    this.L$0 = oVar3;
                    this.L$1 = orionFlexBookingRoutingViewModel4;
                    this.L$2 = orionFlexBookingRoutingFragmentNavData3;
                    this.I$0 = 0;
                    this.I$1 = 0;
                    this.label = 1;
                    content = orionCommonContentRepository.getContent(this);
                    if (content != coroutine_suspended) {
                        orionFlexBookingRoutingViewModel = orionFlexBookingRoutingViewModel4;
                        orionFlexBookingRoutingFragmentNavData = orionFlexBookingRoutingFragmentNavData3;
                        oVar2 = oVar3;
                        i = 0;
                        i2 = 0;
                        result = (Result) content;
                        if (result instanceof Result.Success) {
                            orionCommonScreenContent = (OrionCommonScreenContent) ((Result.Success) result).getData();
                            orionFlexBookingRoutingViewModel._state.setValue(new UIState.Loading(new OrionFullScreenLoaderConfig(false, orionCommonScreenContent.getLoader().getLoaderText().getText(), R.style.DefaultFadeinAndOutAnimation, orionCommonScreenContent.getLoader().getElapsedLoadingMessage(), orionCommonScreenContent.getLoader().getElapsedLoadingMessageThresholdInSeconds(), null, 32, null)));
                            data = com.disney.wdpro.ma.support.core.result.ResultKt.getData(orionFlexBookingRoutingViewModel.facilityRepository.findWithId(orionFlexBookingRoutingFragmentNavData.getFacilityInfo().getDbId()));
                            if (data instanceof MAParkExperience) {
                                mAParkExperience = (MAParkExperience) data;
                            } else {
                                mAParkExperience = null;
                            }
                            if (mAParkExperience != null) {
                                parkId = mAParkExperience.getParkId();
                            } else {
                                parkId = null;
                            }
                            if (parkId != null) {
                                throw new IllegalStateException("Required value was null.");
                            }
                            id = orionFlexBookingRoutingFragmentNavData.getFacilityInfo().getId();
                            if (id != null) {
                                throw new IllegalStateException("Required value was null.");
                            }
                            OrionGetGuestsWithGeniePlusStatus orionGetGuestsWithGeniePlusStatus = orionFlexBookingRoutingViewModel.orionGetGuestsWithGeniePlusStatus;
                            OrionGetGuestsWithGeniePlusStatus.Request.FlexRequest flexRequest = new OrionGetGuestsWithGeniePlusStatus.Request.FlexRequest(orionFlexBookingRoutingFragmentNavData.getOnboardedIds(), OrionProductType.FLEX, id, parkId);
                            this.L$0 = oVar2;
                            this.L$1 = orionFlexBookingRoutingViewModel;
                            this.L$2 = orionFlexBookingRoutingFragmentNavData;
                            this.L$3 = result;
                            this.L$4 = SpillingKt.nullOutSpilledVariable(orionCommonScreenContent);
                            this.L$5 = SpillingKt.nullOutSpilledVariable(id);
                            this.L$6 = parkId;
                            this.I$0 = i2;
                            this.I$1 = i;
                            this.I$2 = 0;
                            this.I$3 = 0;
                            this.label = 2;
                            guestsAndGeniePlusStatus = orionGetGuestsWithGeniePlusStatus.getGuestsAndGeniePlusStatus(flexRequest, this);
                            if (guestsAndGeniePlusStatus != coroutine_suspended) {
                                result2 = result;
                                orionFlexBookingRoutingViewModel2 = orionFlexBookingRoutingViewModel;
                                str = parkId;
                                orionFlexBookingRoutingFragmentNavData2 = orionFlexBookingRoutingFragmentNavData;
                                success = (Result) guestsAndGeniePlusStatus;
                                if (success instanceof Result.Success) {
                                    orionFlexBookingRoutingViewModel2.authenticationManager.getUserSwid();
                                    OrionGetGuestsWithGeniePlusStatus.GuestsWithGenieStatus guestsWithGenieStatus = (OrionGetGuestsWithGeniePlusStatus.GuestsWithGenieStatus) success.getData();
                                    Set onboardedEligibleGuests = guestsWithGenieStatus.getOnboardedEligibleGuests();
                                    arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(onboardedEligibleGuests, 10));
                                    it = onboardedEligibleGuests.iterator();
                                    while (it.hasNext()) {
                                        arrayList.add(orionFlexBookingRoutingViewModel2.mapDomainOrionGuestModelToUiModel((OrionGuestModel) it.next()));
                                    }
                                    Set set = CollectionsKt.toSet(arrayList);
                                    Set onboardedIneligibleGuests = guestsWithGenieStatus.getOnboardedIneligibleGuests();
                                    arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(onboardedIneligibleGuests, 10));
                                    it2 = onboardedIneligibleGuests.iterator();
                                    while (it2.hasNext()) {
                                        arrayList2.add(orionFlexBookingRoutingViewModel2.mapDomainOrionGuestModelToUiModel((OrionGuestModel) it2.next()));
                                    }
                                    orionFlexBookingRoutingViewModel2.navigateToNextPage(guestsWithGenieStatus, set, CollectionsKt.toSet(arrayList2), orionFlexBookingRoutingFragmentNavData2, str);
                                } else {
                                    if (!(success instanceof Result.Failure)) {
                                        throw new NoWhenBranchMatchedException();
                                    }
                                    orionFlexBookingRoutingViewModel2._state.setValue(new UIState.Failure(orionFlexBookingRoutingViewModel2.getCmsErrorTitle(), ((Result.Failure) success).getException()));
                                }
                                result = result2;
                                orionFlexBookingRoutingViewModel = orionFlexBookingRoutingViewModel2;
                            }
                        }
                        oVar = oVar2;
                        if (result instanceof Result.Failure) {
                            orionFlexBookingRoutingViewModel._state.setValue(new UIState.Failure(orionFlexBookingRoutingViewModel.getCmsErrorTitle(), ((Result.Failure) result).getException()));
                        }
                        failure = new Result.Success(result);
                    }
                    return coroutine_suspended;
                } catch (Exception e) {
                    e = e;
                    oVar = oVar3;
                    oVar.recordHandledException(e);
                    failure = new Result.Failure(e);
                    orionFlexBookingRoutingViewModel3 = OrionFlexBookingRoutingViewModel.this;
                    if (failure instanceof Result.Failure) {
                        orionFlexBookingRoutingViewModel3._state.setValue(new UIState.Failure(orionFlexBookingRoutingViewModel3.getCmsErrorTitle(), ((Result.Failure) failure).getException()));
                    }
                    return Unit.INSTANCE;
                }
            }
            if (i3 == 1) {
                i = this.I$1;
                int i4 = this.I$0;
                orionFlexBookingRoutingFragmentNavData = (OrionFlexBookingRoutingFragment.Companion.OrionFlexBookingRoutingFragmentNavData) this.L$2;
                orionFlexBookingRoutingViewModel = (OrionFlexBookingRoutingViewModel) this.L$1;
                o oVar4 = (o) this.L$0;
                try {
                    ResultKt.throwOnFailure(obj);
                    oVar2 = oVar4;
                    i2 = i4;
                    content = obj;
                    try {
                        result = (Result) content;
                        if (result instanceof Result.Success) {
                            orionCommonScreenContent = (OrionCommonScreenContent) ((Result.Success) result).getData();
                            orionFlexBookingRoutingViewModel._state.setValue(new UIState.Loading(new OrionFullScreenLoaderConfig(false, orionCommonScreenContent.getLoader().getLoaderText().getText(), R.style.DefaultFadeinAndOutAnimation, orionCommonScreenContent.getLoader().getElapsedLoadingMessage(), orionCommonScreenContent.getLoader().getElapsedLoadingMessageThresholdInSeconds(), null, 32, null)));
                            data = com.disney.wdpro.ma.support.core.result.ResultKt.getData(orionFlexBookingRoutingViewModel.facilityRepository.findWithId(orionFlexBookingRoutingFragmentNavData.getFacilityInfo().getDbId()));
                            if (data instanceof MAParkExperience) {
                                mAParkExperience = (MAParkExperience) data;
                            } else {
                                mAParkExperience = null;
                            }
                            if (mAParkExperience != null) {
                                parkId = mAParkExperience.getParkId();
                            } else {
                                parkId = null;
                            }
                            if (parkId != null) {
                                throw new IllegalStateException("Required value was null.");
                            }
                            id = orionFlexBookingRoutingFragmentNavData.getFacilityInfo().getId();
                            if (id != null) {
                                throw new IllegalStateException("Required value was null.");
                            }
                            OrionGetGuestsWithGeniePlusStatus orionGetGuestsWithGeniePlusStatus2 = orionFlexBookingRoutingViewModel.orionGetGuestsWithGeniePlusStatus;
                            OrionGetGuestsWithGeniePlusStatus.Request.FlexRequest flexRequest2 = new OrionGetGuestsWithGeniePlusStatus.Request.FlexRequest(orionFlexBookingRoutingFragmentNavData.getOnboardedIds(), OrionProductType.FLEX, id, parkId);
                            this.L$0 = oVar2;
                            this.L$1 = orionFlexBookingRoutingViewModel;
                            this.L$2 = orionFlexBookingRoutingFragmentNavData;
                            this.L$3 = result;
                            this.L$4 = SpillingKt.nullOutSpilledVariable(orionCommonScreenContent);
                            this.L$5 = SpillingKt.nullOutSpilledVariable(id);
                            this.L$6 = parkId;
                            this.I$0 = i2;
                            this.I$1 = i;
                            this.I$2 = 0;
                            this.I$3 = 0;
                            this.label = 2;
                            guestsAndGeniePlusStatus = orionGetGuestsWithGeniePlusStatus2.getGuestsAndGeniePlusStatus(flexRequest2, this);
                            if (guestsAndGeniePlusStatus != coroutine_suspended) {
                                result2 = result;
                                orionFlexBookingRoutingViewModel2 = orionFlexBookingRoutingViewModel;
                                str = parkId;
                                orionFlexBookingRoutingFragmentNavData2 = orionFlexBookingRoutingFragmentNavData;
                                success = (Result) guestsAndGeniePlusStatus;
                                if (success instanceof Result.Success) {
                                    orionFlexBookingRoutingViewModel2.authenticationManager.getUserSwid();
                                    OrionGetGuestsWithGeniePlusStatus.GuestsWithGenieStatus guestsWithGenieStatus2 = (OrionGetGuestsWithGeniePlusStatus.GuestsWithGenieStatus) success.getData();
                                    Set onboardedEligibleGuests2 = guestsWithGenieStatus2.getOnboardedEligibleGuests();
                                    arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(onboardedEligibleGuests2, 10));
                                    it = onboardedEligibleGuests2.iterator();
                                    while (it.hasNext()) {
                                        arrayList.add(orionFlexBookingRoutingViewModel2.mapDomainOrionGuestModelToUiModel((OrionGuestModel) it.next()));
                                    }
                                    Set set2 = CollectionsKt.toSet(arrayList);
                                    Set onboardedIneligibleGuests2 = guestsWithGenieStatus2.getOnboardedIneligibleGuests();
                                    arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(onboardedIneligibleGuests2, 10));
                                    it2 = onboardedIneligibleGuests2.iterator();
                                    while (it2.hasNext()) {
                                        arrayList2.add(orionFlexBookingRoutingViewModel2.mapDomainOrionGuestModelToUiModel((OrionGuestModel) it2.next()));
                                    }
                                    orionFlexBookingRoutingViewModel2.navigateToNextPage(guestsWithGenieStatus2, set2, CollectionsKt.toSet(arrayList2), orionFlexBookingRoutingFragmentNavData2, str);
                                } else {
                                    if (!(success instanceof Result.Failure)) {
                                        throw new NoWhenBranchMatchedException();
                                    }
                                    orionFlexBookingRoutingViewModel2._state.setValue(new UIState.Failure(orionFlexBookingRoutingViewModel2.getCmsErrorTitle(), ((Result.Failure) success).getException()));
                                }
                                result = result2;
                                orionFlexBookingRoutingViewModel = orionFlexBookingRoutingViewModel2;
                            }
                            return coroutine_suspended;
                        }
                        oVar = oVar2;
                        if (result instanceof Result.Failure) {
                            orionFlexBookingRoutingViewModel._state.setValue(new UIState.Failure(orionFlexBookingRoutingViewModel.getCmsErrorTitle(), ((Result.Failure) result).getException()));
                        }
                        failure = new Result.Success(result);
                    } catch (Exception e2) {
                        e = e2;
                        oVar = oVar2;
                        oVar.recordHandledException(e);
                        failure = new Result.Failure(e);
                    }
                } catch (Exception e3) {
                    e = e3;
                    oVar = oVar4;
                    oVar.recordHandledException(e);
                    failure = new Result.Failure(e);
                    orionFlexBookingRoutingViewModel3 = OrionFlexBookingRoutingViewModel.this;
                    if (failure instanceof Result.Failure) {
                        orionFlexBookingRoutingViewModel3._state.setValue(new UIState.Failure(orionFlexBookingRoutingViewModel3.getCmsErrorTitle(), ((Result.Failure) failure).getException()));
                    }
                    return Unit.INSTANCE;
                }
            } else {
                if (i3 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                String str2 = (String) this.L$6;
                Result result3 = (Result) this.L$3;
                OrionFlexBookingRoutingFragment.Companion.OrionFlexBookingRoutingFragmentNavData orionFlexBookingRoutingFragmentNavData4 = (OrionFlexBookingRoutingFragment.Companion.OrionFlexBookingRoutingFragmentNavData) this.L$2;
                OrionFlexBookingRoutingViewModel orionFlexBookingRoutingViewModel5 = (OrionFlexBookingRoutingViewModel) this.L$1;
                oVar = (o) this.L$0;
                try {
                    ResultKt.throwOnFailure(obj);
                    str = str2;
                    result2 = result3;
                    orionFlexBookingRoutingFragmentNavData2 = orionFlexBookingRoutingFragmentNavData4;
                    orionFlexBookingRoutingViewModel2 = orionFlexBookingRoutingViewModel5;
                    oVar2 = oVar;
                    guestsAndGeniePlusStatus = obj;
                    success = (Result) guestsAndGeniePlusStatus;
                    if (success instanceof Result.Success) {
                        orionFlexBookingRoutingViewModel2.authenticationManager.getUserSwid();
                        OrionGetGuestsWithGeniePlusStatus.GuestsWithGenieStatus guestsWithGenieStatus3 = (OrionGetGuestsWithGeniePlusStatus.GuestsWithGenieStatus) success.getData();
                        Set onboardedEligibleGuests3 = guestsWithGenieStatus3.getOnboardedEligibleGuests();
                        arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(onboardedEligibleGuests3, 10));
                        it = onboardedEligibleGuests3.iterator();
                        while (it.hasNext()) {
                            arrayList.add(orionFlexBookingRoutingViewModel2.mapDomainOrionGuestModelToUiModel((OrionGuestModel) it.next()));
                        }
                        Set set3 = CollectionsKt.toSet(arrayList);
                        Set onboardedIneligibleGuests3 = guestsWithGenieStatus3.getOnboardedIneligibleGuests();
                        arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(onboardedIneligibleGuests3, 10));
                        it2 = onboardedIneligibleGuests3.iterator();
                        while (it2.hasNext()) {
                            arrayList2.add(orionFlexBookingRoutingViewModel2.mapDomainOrionGuestModelToUiModel((OrionGuestModel) it2.next()));
                        }
                        orionFlexBookingRoutingViewModel2.navigateToNextPage(guestsWithGenieStatus3, set3, CollectionsKt.toSet(arrayList2), orionFlexBookingRoutingFragmentNavData2, str);
                    } else {
                        if (!(success instanceof Result.Failure)) {
                            throw new NoWhenBranchMatchedException();
                        }
                        orionFlexBookingRoutingViewModel2._state.setValue(new UIState.Failure(orionFlexBookingRoutingViewModel2.getCmsErrorTitle(), ((Result.Failure) success).getException()));
                    }
                    result = result2;
                    orionFlexBookingRoutingViewModel = orionFlexBookingRoutingViewModel2;
                    oVar = oVar2;
                    if (result instanceof Result.Failure) {
                        orionFlexBookingRoutingViewModel._state.setValue(new UIState.Failure(orionFlexBookingRoutingViewModel.getCmsErrorTitle(), ((Result.Failure) result).getException()));
                    }
                    failure = new Result.Success(result);
                } catch (Exception e4) {
                    e = e4;
                    oVar.recordHandledException(e);
                    failure = new Result.Failure(e);
                }
            }
            orionFlexBookingRoutingViewModel3 = OrionFlexBookingRoutingViewModel.this;
            if (failure instanceof Result.Failure) {
                orionFlexBookingRoutingViewModel3._state.setValue(new UIState.Failure(orionFlexBookingRoutingViewModel3.getCmsErrorTitle(), ((Result.Failure) failure).getException()));
            }
            return Unit.INSTANCE;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Inject
    public OrionFlexBookingRoutingViewModel(@NotNull o oVar, @NotNull AuthenticationManager authenticationManager, @NotNull MAFacilityRepository mAFacilityRepository, @NotNull OrionCommonContentRepository orionCommonContentRepository, @NotNull MagicAccessDynamicData<OrionCMSDocument> magicAccessDynamicData, @NotNull OrionFlexBookingRoutingNavOutputs orionFlexBookingRoutingNavOutputs, @NotNull OrionGetGuestsWithGeniePlusStatus orionGetGuestsWithGeniePlusStatus) {
        Intrinsics.checkNotNullParameter(oVar, "crashHelper");
        Intrinsics.checkNotNullParameter(authenticationManager, "authenticationManager");
        Intrinsics.checkNotNullParameter(mAFacilityRepository, "facilityRepository");
        Intrinsics.checkNotNullParameter(orionCommonContentRepository, "orionCommonContentRepository");
        Intrinsics.checkNotNullParameter(magicAccessDynamicData, "cmsDynamicData");
        Intrinsics.checkNotNullParameter(orionFlexBookingRoutingNavOutputs, "orionFlexBookingNavOutputs");
        Intrinsics.checkNotNullParameter(orionGetGuestsWithGeniePlusStatus, "orionGetGuestsWithGeniePlusStatus");
        this.crashHelper = oVar;
        this.authenticationManager = authenticationManager;
        this.facilityRepository = mAFacilityRepository;
        this.orionCommonContentRepository = orionCommonContentRepository;
        this.cmsDynamicData = magicAccessDynamicData;
        this.orionFlexBookingNavOutputs = orionFlexBookingRoutingNavOutputs;
        this.orionGetGuestsWithGeniePlusStatus = orionGetGuestsWithGeniePlusStatus;
        this._state = new r0<>();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String getCmsErrorTitle() {
        CommonContent common;
        CommonContent.CommonErrorBanners errorBanners;
        String loadingScreenErrorTitle;
        OrionCMSDocument orionCMSDocument = (OrionCMSDocument) this.cmsDynamicData.getDocument();
        return (orionCMSDocument == null || (common = orionCMSDocument.getCommon()) == null || (errorBanners = common.getErrorBanners()) == null || (loadingScreenErrorTitle = errorBanners.getLoadingScreenErrorTitle()) == null) ? OrionPamBWGSRouterViewModel.FALLBACK_ERROR_MESSAGE : loadingScreenErrorTitle;
    }

    private final void handleGoToReviewFlexBooking(String activeGuestId, Set<com.disney.wdpro.ma.orion.ui.common.models.OrionGuestModel> eligibleParty, Set<com.disney.wdpro.ma.orion.ui.common.models.OrionGuestModel> ineligibleParty, OrionFacilityInfo facilityInfo, LocalTime availTime, String parkId, String parkName, String attractionName, OrionProductType productType, String completionDeepLink, String geniePlusCompletionDeepLink, boolean isOnboarded) {
        this.orionFlexBookingNavOutputs.navigateToFlexReviewBooking(activeGuestId, eligibleParty, ineligibleParty, facilityInfo, availTime, parkId, parkName, attractionName, productType, completionDeepLink, geniePlusCompletionDeepLink, isOnboarded);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final com.disney.wdpro.ma.orion.ui.common.models.OrionGuestModel mapDomainOrionGuestModelToUiModel(OrionGuestModel domainModel) throws NoWhenBranchMatchedException {
        OrionConflictType orionConflictType;
        OrionAdmissionType orionAdmissionType;
        com.disney.wdpro.ma.orion.ui.common.models.OrionGuestModel.PartyIneligibleReasonInfo partyIneligibleReasonInfo;
        OrionGuestModel.GuestEligibilityState.NotEligible eligibilityState = domainModel.getEligibilityState();
        if (Intrinsics.areEqual(eligibilityState, OrionGuestModel.GuestEligibilityState.Eligible.INSTANCE)) {
            orionConflictType = OrionConflictType.INSTANCE.getELIGIBLE();
        } else {
            if (!(eligibilityState instanceof OrionGuestModel.GuestEligibilityState.NotEligible)) {
                throw new NoWhenBranchMatchedException();
            }
            orionConflictType = new OrionConflictType(eligibilityState.getReason());
        }
        OrionGuestModel.GuestEligibilityState.NotEligible eligibilityState2 = domainModel.getEligibilityState();
        OrionGuestModel.GuestEligibilityState.NotEligible notEligible = eligibilityState2 instanceof OrionGuestModel.GuestEligibilityState.NotEligible ? eligibilityState2 : null;
        if (notEligible != null) {
            partyIneligibleReasonInfo = new com.disney.wdpro.ma.orion.ui.common.models.OrionGuestModel.PartyIneligibleReasonInfo(notEligible.getReason(), notEligible.getAdditionalReasonInfo());
            orionAdmissionType = null;
        } else {
            orionAdmissionType = null;
            partyIneligibleReasonInfo = null;
        }
        boolean zIsAccountHolder = domainModel.isAccountHolder();
        String guestId = domainModel.getGuestId();
        MAAssetType guestAssetType = domainModel.getGuestAssetType();
        String displayedText = domainModel.getDisplayedText();
        boolean zIsCastIssuedPass = domainModel.isCastIssuedPass();
        OrionGuestModel.AdmissionType admissionType = domainModel.getAdmissionType();
        if (admissionType != null) {
            orionAdmissionType = AdmissionTypeExtensionsKt.toOrionAdmissionType(admissionType);
        }
        return new com.disney.wdpro.ma.orion.ui.common.models.OrionGuestModel(zIsAccountHolder, guestId, guestAssetType, displayedText, zIsCastIssuedPass, orionConflictType, orionAdmissionType, partyIneligibleReasonInfo);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void navigateToNextPage(OrionGetGuestsWithGeniePlusStatus.GuestsWithGenieStatus geniePlusStatus, Set<com.disney.wdpro.ma.orion.ui.common.models.OrionGuestModel> onboardedGuests, Set<com.disney.wdpro.ma.orion.ui.common.models.OrionGuestModel> ineligibleGuests, OrionFlexBookingRoutingFragment.Companion.OrionFlexBookingRoutingFragmentNavData navData, String parkId) {
        String parkName;
        String name;
        if (!geniePlusStatus.isOnboarded()) {
            this._state.setValue(UIState.DismissLoader.INSTANCE);
            navigateToChooseParty(navData.getFacilityInfo(), navData.getProductType(), null, navData.getAvailTime(), navData.getCompletionDeepLink(), navData.getGeniePlusCompletionDeepLink(), navData.getShowCloseOnGeniePurchaseFlow(), navData.getHasSeenIntro());
            return;
        }
        this._state.setValue(UIState.DismissLoader.INSTANCE);
        MAParkExperience mAParkExperience = (MAFacility) com.disney.wdpro.ma.support.core.result.ResultKt.getData(this.facilityRepository.findWithId(navData.getFacilityInfo().getDbId()));
        String str = (mAParkExperience == null || (name = mAParkExperience.getName()) == null) ? "" : name;
        MAParkExperience mAParkExperience2 = mAParkExperience instanceof MAParkExperience ? mAParkExperience : null;
        handleGoToReviewFlexBooking(geniePlusStatus.getPrimaryGuestId(), onboardedGuests, ineligibleGuests, navData.getFacilityInfo(), navData.getAvailTime(), parkId, (mAParkExperience2 == null || (parkName = mAParkExperience2.getParkName()) == null) ? "" : parkName, str, OrionProductType.FLEX, navData.getCompletionDeepLink(), navData.getGeniePlusCompletionDeepLink(), !navData.getOnboardedIds().isEmpty());
    }

    @NotNull
    public final m0<UIState> getState() {
        return this._state;
    }

    public final void handleConflictsFound(@NotNull OrionFlexBookingNavigationScreenAction nextAction, @NotNull String pageDetailName, @NotNull OrionFacilityInfo orionFacilityInfo, @NotNull String productId, @NotNull Set<com.disney.wdpro.ma.orion.ui.common.models.OrionGuestModel> originalPartyMembers, @Nullable String parkName, @NotNull String bookingWindow, @Nullable String completionDeepLink, @NotNull OrionProductType orionProductType) {
        Intrinsics.checkNotNullParameter(nextAction, "nextAction");
        Intrinsics.checkNotNullParameter(pageDetailName, "pageDetailName");
        Intrinsics.checkNotNullParameter(orionFacilityInfo, "orionFacilityInfo");
        Intrinsics.checkNotNullParameter(productId, "productId");
        Intrinsics.checkNotNullParameter(originalPartyMembers, "originalPartyMembers");
        Intrinsics.checkNotNullParameter(bookingWindow, "bookingWindow");
        Intrinsics.checkNotNullParameter(orionProductType, "orionProductType");
        this.orionFlexBookingNavOutputs.navigateToJam(nextAction, pageDetailName, orionFacilityInfo, productId, originalPartyMembers, parkName, bookingWindow, completionDeepLink, orionProductType);
    }

    public final void initFlow(@NotNull OrionFlexBookingRoutingFragment.Companion.OrionFlexBookingRoutingFragmentNavData navData) {
        Intrinsics.checkNotNullParameter(navData, "navData");
        this.navData = navData;
        i.d(s1.a(this), (CoroutineContext) null, (kotlinx.coroutines.r0) null, new AnonymousClass1(navData, null), 3, (Object) null);
    }

    public final void navigateToChooseParty(@NotNull OrionFacilityInfo facilityInfo, @NotNull OrionProductType productType, @Nullable String productId, @Nullable LocalTime availTime, @Nullable String completionDeepLink, @Nullable String geniePlusCompletionDeepLink, boolean showCloseOnGeniePurchaseFlow, boolean hasSeenIntro) {
        Intrinsics.checkNotNullParameter(facilityInfo, "facilityInfo");
        Intrinsics.checkNotNullParameter(productType, ServicesConstants.PRODUCT_TYPE);
        this.orionFlexBookingNavOutputs.navigateNotOnboarded(facilityInfo, productType, productId, availTime, completionDeepLink, geniePlusCompletionDeepLink, showCloseOnGeniePurchaseFlow, hasSeenIntro);
    }
}
