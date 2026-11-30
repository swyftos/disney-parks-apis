package com.disney.wdpro.ma.orion.ui.purchased_entitlement_modal;

import android.net.Uri;
import androidx.lifecycle.m0;
import androidx.lifecycle.r0;
import androidx.lifecycle.r1;
import androidx.lifecycle.s1;
import com.disney.wdpro.analytics.o;
import com.disney.wdpro.commons.x;
import com.disney.wdpro.ma.orion.cms.dynamicdata.CommonContent;
import com.disney.wdpro.ma.orion.cms.dynamicdata.OrionCMSDocument;
import com.disney.wdpro.ma.orion.cms.dynamicdata.purchased_entitlement_modal.PamPurchasedEntitlementModalScreenContent;
import com.disney.wdpro.ma.orion.domain.repositories.tipboard.model.OrionParkUiModel;
import com.disney.wdpro.ma.orion.ui.common.deeplinks.OrionDeepLinkConstants;
import com.disney.wdpro.ma.orion.ui.common.deeplinks.OrionInternalDeepLinks;
import com.disney.wdpro.ma.orion.ui.common.deeplinks.OrionPamDeepLinkFactory;
import com.disney.wdpro.ma.orion.ui.experiences.OrionParkForTipBoard;
import com.disney.wdpro.ma.orion.ui.purchased_entitlement_modal.analytics.PamPurchasedEntitlementAnalyticsHelper;
import com.disney.wdpro.ma.orion.ui.purchased_entitlement_modal.config.HalfStackCTARowData;
import com.disney.wdpro.ma.orion.ui.purchased_entitlement_modal.config.LightningLaneBundleData;
import com.disney.wdpro.ma.orion.ui.purchased_entitlement_modal.config.ModifyConfigData;
import com.disney.wdpro.ma.orion.ui.purchased_entitlement_modal.config.ModifyState;
import com.disney.wdpro.ma.orion.ui.purchased_entitlement_modal.config.OrderDetails;
import com.disney.wdpro.ma.orion.ui.purchased_entitlement_modal.config.PamAudioTalesData;
import com.disney.wdpro.ma.orion.ui.purchased_entitlement_modal.config.PamChangeDateParkData;
import com.disney.wdpro.ma.orion.ui.purchased_entitlement_modal.config.PamModifyCTAData;
import com.disney.wdpro.ma.orion.ui.purchased_entitlement_modal.config.PamPhotoPassLensesData;
import com.disney.wdpro.ma.orion.ui.purchased_entitlement_modal.config.PamPhotoPassPhotosData;
import com.disney.wdpro.ma.orion.ui.purchased_entitlement_modal.config.PamPurchaseAnotherCTAData;
import com.disney.wdpro.ma.orion.ui.purchased_entitlement_modal.config.PamPurchasedEntitlementBookingGroupDomain;
import com.disney.wdpro.ma.orion.ui.purchased_entitlement_modal.config.PamPurchasedEntitlementModalNavData;
import com.disney.wdpro.ma.orion.ui.purchased_entitlement_modal.config.PamPurchasedEntitlementType;
import com.disney.wdpro.ma.orion.ui.purchased_entitlement_modal.config.PamRedeemData;
import com.disney.wdpro.ma.orion.ui.purchased_entitlement_modal.config.PamShowExperience;
import com.disney.wdpro.ma.orion.ui.purchased_entitlement_modal.config.PamShowPartyCTAData;
import com.disney.wdpro.ma.orion.ui.purchased_entitlement_modal.config.ShowPartyGuests;
import com.disney.wdpro.ma.orion.ui.purchased_entitlement_modal.mapper.PamPurchasedEntitlementHalfStackCtaContentModelMapper;
import com.disney.wdpro.ma.orion.ui.purchased_entitlement_modal.navigation.PamPurchasedEntitlementModelScreenNavigator;
import com.disney.wdpro.ma.orion.ui.purchased_entitlement_modal.view_factory.PamPurchasedEntitlementModalViewItemsFactory;
import com.disney.wdpro.ma.support.core.common.TextWithAccessibility;
import com.disney.wdpro.ma.support.core.configuration.MAParkAppConfiguration;
import com.disney.wdpro.ma.support.core.extensions.TimeExtensionsKt;
import com.disney.wdpro.ma.support.core.result.Result;
import com.disney.wdpro.ma.support.couchbase.MAScreenContentSuspendRepository;
import com.disney.wdpro.ma.support.couchbase.dynamicdata.MagicAccessDynamicData;
import com.disney.wdpro.ma.support.list_ui.adapter.model.MADiffUtilAdapterItem;
import java.time.LocalDate;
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
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.CallableReference;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.p0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000Ä\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\b\u0001\u0018\u00002\u00020\u0001:\u0002cdBq\b\u0007\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\u0006\u0010\u000e\u001a\u00020\r\u0012\u0006\u0010\u0010\u001a\u00020\u000f\u0012\u0006\u0010\u0012\u001a\u00020\u0011\u0012\u0006\u0010\u0014\u001a\u00020\u0013\u0012\u0006\u0010\u0016\u001a\u00020\u0015\u0012\u0010\u0010\u001a\u001a\f\u0012\u0004\u0012\u00020\u00180\u0017j\u0002`\u0019¢\u0006\u0004\b\u001b\u0010\u001cJ\u0011\u0010\u001e\u001a\u0004\u0018\u00010\u001dH\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ\u000f\u0010!\u001a\u00020 H\u0002¢\u0006\u0004\b!\u0010\"J\u0017\u0010&\u001a\u00020%2\u0006\u0010$\u001a\u00020#H\u0002¢\u0006\u0004\b&\u0010'J\u001f\u0010*\u001a\u00020%2\u0006\u0010$\u001a\u00020#2\u0006\u0010)\u001a\u00020(H\u0002¢\u0006\u0004\b*\u0010+J+\u00101\u001a\u00020.2\b\u0010-\u001a\u0004\u0018\u00010,2\u0006\u0010/\u001a\u00020.2\b\u00100\u001a\u0004\u0018\u00010(H\u0002¢\u0006\u0004\b1\u00102J\u0015\u00105\u001a\u00020%2\u0006\u00104\u001a\u000203¢\u0006\u0004\b5\u00106J\r\u00107\u001a\u00020%¢\u0006\u0004\b7\u00108J\u0015\u0010;\u001a\u00020%2\u0006\u0010:\u001a\u000209¢\u0006\u0004\b;\u0010<J\u0015\u0010>\u001a\u00020%2\u0006\u0010=\u001a\u00020(¢\u0006\u0004\b>\u0010?J-\u0010E\u001a\u00020%2\u0006\u0010@\u001a\u00020(2\u0006\u0010A\u001a\u00020(2\u000e\u0010D\u001a\n\u0012\u0004\u0012\u00020C\u0018\u00010B¢\u0006\u0004\bE\u0010FJ\u0015\u0010H\u001a\u00020%2\u0006\u0010G\u001a\u00020(¢\u0006\u0004\bH\u0010?R\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010IR\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010JR\u0016\u0010\b\u001a\u00020\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\b\u0010KR\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010LR\u0014\u0010\f\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010MR\u0014\u0010\u000e\u001a\u00020\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010NR\u0014\u0010\u0010\u001a\u00020\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010OR\u0014\u0010\u0012\u001a\u00020\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010PR\u0014\u0010\u0014\u001a\u00020\u00138\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010QR\u0014\u0010\u0016\u001a\u00020\u00158\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010RR\u001e\u0010\u001a\u001a\f\u0012\u0004\u0012\u00020\u00180\u0017j\u0002`\u00198\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010SR\u001c\u0010V\u001a\b\u0012\u0004\u0012\u00020U0T8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bV\u0010WR\u001c\u0010Y\u001a\b\u0012\u0004\u0012\u00020X0T8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bY\u0010WR\u0016\u00104\u001a\u0002038\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b4\u0010ZR\u0016\u0010[\u001a\u00020\u00038\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b[\u0010\\R\u0017\u0010`\u001a\b\u0012\u0004\u0012\u00020U0]8F¢\u0006\u0006\u001a\u0004\b^\u0010_R\u0017\u0010b\u001a\b\u0012\u0004\u0012\u00020X0]8F¢\u0006\u0006\u001a\u0004\ba\u0010_¨\u0006e"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/purchased_entitlement_modal/PamPurchasedEntitlementModalViewModel;", "Landroidx/lifecycle/r1;", "Lcom/disney/wdpro/ma/support/couchbase/MAScreenContentSuspendRepository;", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/purchased_entitlement_modal/PamPurchasedEntitlementModalScreenContent;", "contentRepository", "Lcom/disney/wdpro/ma/orion/ui/purchased_entitlement_modal/view_factory/PamPurchasedEntitlementModalViewItemsFactory;", "viewItemsFactory", "Lcom/disney/wdpro/ma/orion/ui/purchased_entitlement_modal/navigation/PamPurchasedEntitlementModelScreenNavigator;", "pamPurchasedEntitlementModelScreenNavigator", "Lcom/disney/wdpro/ma/orion/ui/common/deeplinks/OrionInternalDeepLinks;", "orionInternalDeepLinks", "Lcom/disney/wdpro/analytics/o;", "crashHelper", "Lcom/disney/wdpro/ma/orion/ui/purchased_entitlement_modal/analytics/PamPurchasedEntitlementAnalyticsHelper;", "analyticsHelper", "Lcom/disney/wdpro/ma/orion/ui/purchased_entitlement_modal/mapper/PamPurchasedEntitlementHalfStackCtaContentModelMapper;", "halfStackCtaContentModelMapper", "Lcom/disney/wdpro/ma/support/core/configuration/MAParkAppConfiguration;", "maParkAppConfiguration", "Lcom/disney/wdpro/ma/orion/ui/common/deeplinks/OrionPamDeepLinkFactory;", "orionPamDeepLinkFactory", "Lcom/disney/wdpro/commons/x;", "time", "Lcom/disney/wdpro/ma/support/couchbase/dynamicdata/MagicAccessDynamicData;", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/OrionCMSDocument;", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/OrionCMSDynamicData;", "orionCmsDynamicData", "<init>", "(Lcom/disney/wdpro/ma/support/couchbase/MAScreenContentSuspendRepository;Lcom/disney/wdpro/ma/orion/ui/purchased_entitlement_modal/view_factory/PamPurchasedEntitlementModalViewItemsFactory;Lcom/disney/wdpro/ma/orion/ui/purchased_entitlement_modal/navigation/PamPurchasedEntitlementModelScreenNavigator;Lcom/disney/wdpro/ma/orion/ui/common/deeplinks/OrionInternalDeepLinks;Lcom/disney/wdpro/analytics/o;Lcom/disney/wdpro/ma/orion/ui/purchased_entitlement_modal/analytics/PamPurchasedEntitlementAnalyticsHelper;Lcom/disney/wdpro/ma/orion/ui/purchased_entitlement_modal/mapper/PamPurchasedEntitlementHalfStackCtaContentModelMapper;Lcom/disney/wdpro/ma/support/core/configuration/MAParkAppConfiguration;Lcom/disney/wdpro/ma/orion/ui/common/deeplinks/OrionPamDeepLinkFactory;Lcom/disney/wdpro/commons/x;Lcom/disney/wdpro/ma/support/couchbase/dynamicdata/MagicAccessDynamicData;)V", "Ljava/time/LocalDate;", "getStartDate", "()Ljava/time/LocalDate;", "Lcom/disney/wdpro/ma/orion/ui/purchased_entitlement_modal/view_factory/PamPurchasedEntitlementModalViewItemsFactory$PamPurchasedEntitlementCtaHandlers;", "getCtaHandlers", "()Lcom/disney/wdpro/ma/orion/ui/purchased_entitlement_modal/view_factory/PamPurchasedEntitlementModalViewItemsFactory$PamPurchasedEntitlementCtaHandlers;", "Lcom/disney/wdpro/ma/orion/ui/purchased_entitlement_modal/config/ModifyConfigData;", "config", "", "onChangeDataParkHandlerClicked", "(Lcom/disney/wdpro/ma/orion/ui/purchased_entitlement_modal/config/ModifyConfigData;)V", "", "productId", "onModifyHandlerClicked", "(Lcom/disney/wdpro/ma/orion/ui/purchased_entitlement_modal/config/ModifyConfigData;Ljava/lang/String;)V", "Lcom/disney/wdpro/ma/orion/ui/purchased_entitlement_modal/config/ModifyState;", "modifyState", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "title", "parkName", "getHeadingTextWithAccessibility", "(Lcom/disney/wdpro/ma/orion/ui/purchased_entitlement_modal/config/ModifyState;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Ljava/lang/String;)Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "Lcom/disney/wdpro/ma/orion/ui/purchased_entitlement_modal/config/PamPurchasedEntitlementModalNavData;", "navData", "initialize", "(Lcom/disney/wdpro/ma/orion/ui/purchased_entitlement_modal/config/PamPurchasedEntitlementModalNavData;)V", "onHalfStackDismiss", "()V", "Lcom/disney/wdpro/ma/orion/ui/purchased_entitlement_modal/config/PamModifyCTAData;", "data", "navigateToModifyProductFlow", "(Lcom/disney/wdpro/ma/orion/ui/purchased_entitlement_modal/config/PamModifyCTAData;)V", "deepLink", "navigateWithDeepLink", "(Ljava/lang/String;)V", "titleText", "titleAccessibility", "", "Lcom/disney/wdpro/ma/orion/ui/purchased_entitlement_modal/config/ShowPartyGuests;", "showPartyGuests", "navigateToShowPartyModel", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;)V", "redeemPlanId", "navigateToRedeemFlow", "Lcom/disney/wdpro/ma/support/couchbase/MAScreenContentSuspendRepository;", "Lcom/disney/wdpro/ma/orion/ui/purchased_entitlement_modal/view_factory/PamPurchasedEntitlementModalViewItemsFactory;", "Lcom/disney/wdpro/ma/orion/ui/purchased_entitlement_modal/navigation/PamPurchasedEntitlementModelScreenNavigator;", "Lcom/disney/wdpro/ma/orion/ui/common/deeplinks/OrionInternalDeepLinks;", "Lcom/disney/wdpro/analytics/o;", "Lcom/disney/wdpro/ma/orion/ui/purchased_entitlement_modal/analytics/PamPurchasedEntitlementAnalyticsHelper;", "Lcom/disney/wdpro/ma/orion/ui/purchased_entitlement_modal/mapper/PamPurchasedEntitlementHalfStackCtaContentModelMapper;", "Lcom/disney/wdpro/ma/support/core/configuration/MAParkAppConfiguration;", "Lcom/disney/wdpro/ma/orion/ui/common/deeplinks/OrionPamDeepLinkFactory;", "Lcom/disney/wdpro/commons/x;", "Lcom/disney/wdpro/ma/support/couchbase/dynamicdata/MagicAccessDynamicData;", "Landroidx/lifecycle/r0;", "Lcom/disney/wdpro/ma/orion/ui/purchased_entitlement_modal/PamPurchasedEntitlementModalViewModel$PamPurchasedEntitlementModalScreenState;", "_screenState", "Landroidx/lifecycle/r0;", "Lcom/disney/wdpro/ma/orion/ui/purchased_entitlement_modal/PamPurchasedEntitlementModalViewModel$PamPurchasedEntitlementNavState;", "_navState", "Lcom/disney/wdpro/ma/orion/ui/purchased_entitlement_modal/config/PamPurchasedEntitlementModalNavData;", "screenContent", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/purchased_entitlement_modal/PamPurchasedEntitlementModalScreenContent;", "Landroidx/lifecycle/m0;", "getScreenState", "()Landroidx/lifecycle/m0;", "screenState", "getNavState", "navState", "PamPurchasedEntitlementNavState", "PamPurchasedEntitlementModalScreenState", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nPamPurchasedEntitlementModalViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PamPurchasedEntitlementModalViewModel.kt\ncom/disney/wdpro/ma/orion/ui/purchased_entitlement_modal/PamPurchasedEntitlementModalViewModel\n+ 2 MAResultExtensions.kt\ncom/disney/wdpro/ma/support/core/result/MAResultExtensionsKt\n*L\n1#1,462:1\n27#2,5:463\n27#2,5:468\n27#2,5:473\n*S KotlinDebug\n*F\n+ 1 PamPurchasedEntitlementModalViewModel.kt\ncom/disney/wdpro/ma/orion/ui/purchased_entitlement_modal/PamPurchasedEntitlementModalViewModel\n*L\n322#1:463,5\n352#1:468,5\n403#1:473,5\n*E\n"})
public final class PamPurchasedEntitlementModalViewModel extends r1 {
    public static final int $stable = 8;

    @NotNull
    private r0<PamPurchasedEntitlementNavState> _navState;

    @NotNull
    private r0<PamPurchasedEntitlementModalScreenState> _screenState;

    @NotNull
    private final PamPurchasedEntitlementAnalyticsHelper analyticsHelper;

    @NotNull
    private final MAScreenContentSuspendRepository<PamPurchasedEntitlementModalScreenContent> contentRepository;

    @NotNull
    private final o crashHelper;

    @NotNull
    private final PamPurchasedEntitlementHalfStackCtaContentModelMapper halfStackCtaContentModelMapper;

    @NotNull
    private final MAParkAppConfiguration maParkAppConfiguration;
    private PamPurchasedEntitlementModalNavData navData;

    @NotNull
    private final MagicAccessDynamicData<OrionCMSDocument> orionCmsDynamicData;

    @NotNull
    private final OrionInternalDeepLinks orionInternalDeepLinks;

    @NotNull
    private final OrionPamDeepLinkFactory orionPamDeepLinkFactory;

    @NotNull
    private PamPurchasedEntitlementModelScreenNavigator pamPurchasedEntitlementModelScreenNavigator;
    private PamPurchasedEntitlementModalScreenContent screenContent;

    @NotNull
    private final x time;

    @NotNull
    private final PamPurchasedEntitlementModalViewItemsFactory viewItemsFactory;

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0003\u0004\u0005\u0006B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0003\u0007\b\t¨\u0006\n"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/purchased_entitlement_modal/PamPurchasedEntitlementModalViewModel$PamPurchasedEntitlementModalScreenState;", "", "<init>", "()V", "Loading", "DisplayOptions", "ScreenContentError", "Lcom/disney/wdpro/ma/orion/ui/purchased_entitlement_modal/PamPurchasedEntitlementModalViewModel$PamPurchasedEntitlementModalScreenState$DisplayOptions;", "Lcom/disney/wdpro/ma/orion/ui/purchased_entitlement_modal/PamPurchasedEntitlementModalViewModel$PamPurchasedEntitlementModalScreenState$Loading;", "Lcom/disney/wdpro/ma/orion/ui/purchased_entitlement_modal/PamPurchasedEntitlementModalViewModel$PamPurchasedEntitlementModalScreenState$ScreenContentError;", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static abstract class PamPurchasedEntitlementModalScreenState {
        public static final int $stable = 0;

        @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u0019\u0010\n\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0001J\u0013\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000eHÖ\u0003J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\u0013"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/purchased_entitlement_modal/PamPurchasedEntitlementModalViewModel$PamPurchasedEntitlementModalScreenState$DisplayOptions;", "Lcom/disney/wdpro/ma/orion/ui/purchased_entitlement_modal/PamPurchasedEntitlementModalViewModel$PamPurchasedEntitlementModalScreenState;", "options", "", "Lcom/disney/wdpro/ma/support/list_ui/adapter/model/MADiffUtilAdapterItem;", "<init>", "(Ljava/util/List;)V", "getOptions", "()Ljava/util/List;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class DisplayOptions extends PamPurchasedEntitlementModalScreenState {
            public static final int $stable = 8;

            @NotNull
            private final List<MADiffUtilAdapterItem> options;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public DisplayOptions(@NotNull List<? extends MADiffUtilAdapterItem> list) {
                super(null);
                Intrinsics.checkNotNullParameter(list, "options");
                this.options = list;
            }

            /* JADX WARN: Multi-variable type inference failed */
            public static /* synthetic */ DisplayOptions copy$default(DisplayOptions displayOptions, List list, int i, Object obj) {
                if ((i & 1) != 0) {
                    list = displayOptions.options;
                }
                return displayOptions.copy(list);
            }

            @NotNull
            public final List<MADiffUtilAdapterItem> component1() {
                return this.options;
            }

            @NotNull
            public final DisplayOptions copy(@NotNull List<? extends MADiffUtilAdapterItem> options) {
                Intrinsics.checkNotNullParameter(options, "options");
                return new DisplayOptions(options);
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof DisplayOptions) && Intrinsics.areEqual(this.options, ((DisplayOptions) other).options);
            }

            @NotNull
            public final List<MADiffUtilAdapterItem> getOptions() {
                return this.options;
            }

            public int hashCode() {
                return this.options.hashCode();
            }

            @NotNull
            public String toString() {
                return "DisplayOptions(options=" + this.options + ")";
            }
        }

        @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/purchased_entitlement_modal/PamPurchasedEntitlementModalViewModel$PamPurchasedEntitlementModalScreenState$Loading;", "Lcom/disney/wdpro/ma/orion/ui/purchased_entitlement_modal/PamPurchasedEntitlementModalViewModel$PamPurchasedEntitlementModalScreenState;", "message", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "<init>", "(Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;)V", "getMessage", "()Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class Loading extends PamPurchasedEntitlementModalScreenState {
            public static final int $stable = 8;

            @NotNull
            private final TextWithAccessibility message;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public Loading(@NotNull TextWithAccessibility textWithAccessibility) {
                super(null);
                Intrinsics.checkNotNullParameter(textWithAccessibility, "message");
                this.message = textWithAccessibility;
            }

            public static /* synthetic */ Loading copy$default(Loading loading, TextWithAccessibility textWithAccessibility, int i, Object obj) {
                if ((i & 1) != 0) {
                    textWithAccessibility = loading.message;
                }
                return loading.copy(textWithAccessibility);
            }

            @NotNull
            /* JADX INFO: renamed from: component1, reason: from getter */
            public final TextWithAccessibility getMessage() {
                return this.message;
            }

            @NotNull
            public final Loading copy(@NotNull TextWithAccessibility message) {
                Intrinsics.checkNotNullParameter(message, "message");
                return new Loading(message);
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof Loading) && Intrinsics.areEqual(this.message, ((Loading) other).message);
            }

            @NotNull
            public final TextWithAccessibility getMessage() {
                return this.message;
            }

            public int hashCode() {
                return this.message.hashCode();
            }

            @NotNull
            public String toString() {
                return "Loading(message=" + this.message + ")";
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/purchased_entitlement_modal/PamPurchasedEntitlementModalViewModel$PamPurchasedEntitlementModalScreenState$ScreenContentError;", "Lcom/disney/wdpro/ma/orion/ui/purchased_entitlement_modal/PamPurchasedEntitlementModalViewModel$PamPurchasedEntitlementModalScreenState;", "<init>", "()V", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class ScreenContentError extends PamPurchasedEntitlementModalScreenState {
            public static final int $stable = 0;

            @NotNull
            public static final ScreenContentError INSTANCE = new ScreenContentError();

            private ScreenContentError() {
                super(null);
            }
        }

        public /* synthetic */ PamPurchasedEntitlementModalScreenState(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private PamPurchasedEntitlementModalScreenState() {
        }
    }

    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\t\u0004\u0005\u0006\u0007\b\t\n\u000b\fB\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\t\r\u000e\u000f\u0010\u0011\u0012\u0013\u0014\u0015¨\u0006\u0016"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/purchased_entitlement_modal/PamPurchasedEntitlementModalViewModel$PamPurchasedEntitlementNavState;", "", "<init>", "()V", "NavigateToPurchaseAnotherFlow", "NavigateToModifyFlow", "NavigateToPhotoPassLenses", "NavigateToPhotoPassPhotos", "NavigateToRedeem", "NavigateToAudioTales", "NavigateToExperienceTracker", "NavigateToShowParty", "NavigateToChangeDatePark", "Lcom/disney/wdpro/ma/orion/ui/purchased_entitlement_modal/PamPurchasedEntitlementModalViewModel$PamPurchasedEntitlementNavState$NavigateToAudioTales;", "Lcom/disney/wdpro/ma/orion/ui/purchased_entitlement_modal/PamPurchasedEntitlementModalViewModel$PamPurchasedEntitlementNavState$NavigateToChangeDatePark;", "Lcom/disney/wdpro/ma/orion/ui/purchased_entitlement_modal/PamPurchasedEntitlementModalViewModel$PamPurchasedEntitlementNavState$NavigateToExperienceTracker;", "Lcom/disney/wdpro/ma/orion/ui/purchased_entitlement_modal/PamPurchasedEntitlementModalViewModel$PamPurchasedEntitlementNavState$NavigateToModifyFlow;", "Lcom/disney/wdpro/ma/orion/ui/purchased_entitlement_modal/PamPurchasedEntitlementModalViewModel$PamPurchasedEntitlementNavState$NavigateToPhotoPassLenses;", "Lcom/disney/wdpro/ma/orion/ui/purchased_entitlement_modal/PamPurchasedEntitlementModalViewModel$PamPurchasedEntitlementNavState$NavigateToPhotoPassPhotos;", "Lcom/disney/wdpro/ma/orion/ui/purchased_entitlement_modal/PamPurchasedEntitlementModalViewModel$PamPurchasedEntitlementNavState$NavigateToPurchaseAnotherFlow;", "Lcom/disney/wdpro/ma/orion/ui/purchased_entitlement_modal/PamPurchasedEntitlementModalViewModel$PamPurchasedEntitlementNavState$NavigateToRedeem;", "Lcom/disney/wdpro/ma/orion/ui/purchased_entitlement_modal/PamPurchasedEntitlementModalViewModel$PamPurchasedEntitlementNavState$NavigateToShowParty;", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static abstract class PamPurchasedEntitlementNavState {
        public static final int $stable = 0;

        @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0001\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/purchased_entitlement_modal/PamPurchasedEntitlementModalViewModel$PamPurchasedEntitlementNavState$NavigateToAudioTales;", "Lcom/disney/wdpro/ma/orion/ui/purchased_entitlement_modal/PamPurchasedEntitlementModalViewModel$PamPurchasedEntitlementNavState;", "audioTales", "Lcom/disney/wdpro/ma/orion/ui/purchased_entitlement_modal/config/PamAudioTalesData;", "<init>", "(Lcom/disney/wdpro/ma/orion/ui/purchased_entitlement_modal/config/PamAudioTalesData;)V", "getAudioTales", "()Lcom/disney/wdpro/ma/orion/ui/purchased_entitlement_modal/config/PamAudioTalesData;", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class NavigateToAudioTales extends PamPurchasedEntitlementNavState {
            public static final int $stable = 8;

            @NotNull
            private final PamAudioTalesData audioTales;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public NavigateToAudioTales(@NotNull PamAudioTalesData pamAudioTalesData) {
                super(null);
                Intrinsics.checkNotNullParameter(pamAudioTalesData, "audioTales");
                this.audioTales = pamAudioTalesData;
            }

            @NotNull
            public final PamAudioTalesData getAudioTales() {
                return this.audioTales;
            }
        }

        @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0001\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/purchased_entitlement_modal/PamPurchasedEntitlementModalViewModel$PamPurchasedEntitlementNavState$NavigateToChangeDatePark;", "Lcom/disney/wdpro/ma/orion/ui/purchased_entitlement_modal/PamPurchasedEntitlementModalViewModel$PamPurchasedEntitlementNavState;", "changeDatePark", "Lcom/disney/wdpro/ma/orion/ui/purchased_entitlement_modal/config/PamChangeDateParkData;", "orderDetails", "Lcom/disney/wdpro/ma/orion/ui/purchased_entitlement_modal/config/OrderDetails;", "<init>", "(Lcom/disney/wdpro/ma/orion/ui/purchased_entitlement_modal/config/PamChangeDateParkData;Lcom/disney/wdpro/ma/orion/ui/purchased_entitlement_modal/config/OrderDetails;)V", "getChangeDatePark", "()Lcom/disney/wdpro/ma/orion/ui/purchased_entitlement_modal/config/PamChangeDateParkData;", "getOrderDetails", "()Lcom/disney/wdpro/ma/orion/ui/purchased_entitlement_modal/config/OrderDetails;", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class NavigateToChangeDatePark extends PamPurchasedEntitlementNavState {
            public static final int $stable = 8;

            @NotNull
            private final PamChangeDateParkData changeDatePark;

            @NotNull
            private final OrderDetails orderDetails;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public NavigateToChangeDatePark(@NotNull PamChangeDateParkData pamChangeDateParkData, @NotNull OrderDetails orderDetails) {
                super(null);
                Intrinsics.checkNotNullParameter(pamChangeDateParkData, "changeDatePark");
                Intrinsics.checkNotNullParameter(orderDetails, "orderDetails");
                this.changeDatePark = pamChangeDateParkData;
                this.orderDetails = orderDetails;
            }

            @NotNull
            public final PamChangeDateParkData getChangeDatePark() {
                return this.changeDatePark;
            }

            @NotNull
            public final OrderDetails getOrderDetails() {
                return this.orderDetails;
            }
        }

        @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\b\u0001\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\f¨\u0006\u000e"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/purchased_entitlement_modal/PamPurchasedEntitlementModalViewModel$PamPurchasedEntitlementNavState$NavigateToExperienceTracker;", "Lcom/disney/wdpro/ma/orion/ui/purchased_entitlement_modal/PamPurchasedEntitlementModalViewModel$PamPurchasedEntitlementNavState;", "experience", "Lcom/disney/wdpro/ma/orion/ui/purchased_entitlement_modal/config/PamShowExperience;", OrionDeepLinkConstants.SELECTED_DATE_KEY, "", "productId", "<init>", "(Lcom/disney/wdpro/ma/orion/ui/purchased_entitlement_modal/config/PamShowExperience;Ljava/lang/String;Ljava/lang/String;)V", "getExperience", "()Lcom/disney/wdpro/ma/orion/ui/purchased_entitlement_modal/config/PamShowExperience;", "getSelectedDate", "()Ljava/lang/String;", "getProductId", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class NavigateToExperienceTracker extends PamPurchasedEntitlementNavState {
            public static final int $stable = 8;

            @NotNull
            private final PamShowExperience experience;

            @NotNull
            private final String productId;

            @NotNull
            private final String selectedDate;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public NavigateToExperienceTracker(@NotNull PamShowExperience pamShowExperience, @NotNull String str, @NotNull String str2) {
                super(null);
                Intrinsics.checkNotNullParameter(pamShowExperience, "experience");
                Intrinsics.checkNotNullParameter(str, OrionDeepLinkConstants.SELECTED_DATE_KEY);
                Intrinsics.checkNotNullParameter(str2, "productId");
                this.experience = pamShowExperience;
                this.selectedDate = str;
                this.productId = str2;
            }

            @NotNull
            public final PamShowExperience getExperience() {
                return this.experience;
            }

            @NotNull
            public final String getProductId() {
                return this.productId;
            }

            @NotNull
            public final String getSelectedDate() {
                return this.selectedDate;
            }
        }

        @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0001\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/purchased_entitlement_modal/PamPurchasedEntitlementModalViewModel$PamPurchasedEntitlementNavState$NavigateToModifyFlow;", "Lcom/disney/wdpro/ma/orion/ui/purchased_entitlement_modal/PamPurchasedEntitlementModalViewModel$PamPurchasedEntitlementNavState;", "data", "Lcom/disney/wdpro/ma/orion/ui/purchased_entitlement_modal/config/PamModifyCTAData;", "productId", "", "<init>", "(Lcom/disney/wdpro/ma/orion/ui/purchased_entitlement_modal/config/PamModifyCTAData;Ljava/lang/String;)V", "getData", "()Lcom/disney/wdpro/ma/orion/ui/purchased_entitlement_modal/config/PamModifyCTAData;", "getProductId", "()Ljava/lang/String;", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class NavigateToModifyFlow extends PamPurchasedEntitlementNavState {
            public static final int $stable = 8;

            @NotNull
            private final PamModifyCTAData data;

            @NotNull
            private final String productId;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public NavigateToModifyFlow(@NotNull PamModifyCTAData pamModifyCTAData, @NotNull String str) {
                super(null);
                Intrinsics.checkNotNullParameter(pamModifyCTAData, "data");
                Intrinsics.checkNotNullParameter(str, "productId");
                this.data = pamModifyCTAData;
                this.productId = str;
            }

            @NotNull
            public final PamModifyCTAData getData() {
                return this.data;
            }

            @NotNull
            public final String getProductId() {
                return this.productId;
            }
        }

        @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0001\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/purchased_entitlement_modal/PamPurchasedEntitlementModalViewModel$PamPurchasedEntitlementNavState$NavigateToPhotoPassLenses;", "Lcom/disney/wdpro/ma/orion/ui/purchased_entitlement_modal/PamPurchasedEntitlementModalViewModel$PamPurchasedEntitlementNavState;", "photoPassLenses", "Lcom/disney/wdpro/ma/orion/ui/purchased_entitlement_modal/config/PamPhotoPassLensesData;", "<init>", "(Lcom/disney/wdpro/ma/orion/ui/purchased_entitlement_modal/config/PamPhotoPassLensesData;)V", "getPhotoPassLenses", "()Lcom/disney/wdpro/ma/orion/ui/purchased_entitlement_modal/config/PamPhotoPassLensesData;", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class NavigateToPhotoPassLenses extends PamPurchasedEntitlementNavState {
            public static final int $stable = 8;

            @NotNull
            private final PamPhotoPassLensesData photoPassLenses;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public NavigateToPhotoPassLenses(@NotNull PamPhotoPassLensesData pamPhotoPassLensesData) {
                super(null);
                Intrinsics.checkNotNullParameter(pamPhotoPassLensesData, "photoPassLenses");
                this.photoPassLenses = pamPhotoPassLensesData;
            }

            @NotNull
            public final PamPhotoPassLensesData getPhotoPassLenses() {
                return this.photoPassLenses;
            }
        }

        @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0001\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/purchased_entitlement_modal/PamPurchasedEntitlementModalViewModel$PamPurchasedEntitlementNavState$NavigateToPhotoPassPhotos;", "Lcom/disney/wdpro/ma/orion/ui/purchased_entitlement_modal/PamPurchasedEntitlementModalViewModel$PamPurchasedEntitlementNavState;", "photoPassPhotos", "Lcom/disney/wdpro/ma/orion/ui/purchased_entitlement_modal/config/PamPhotoPassPhotosData;", "<init>", "(Lcom/disney/wdpro/ma/orion/ui/purchased_entitlement_modal/config/PamPhotoPassPhotosData;)V", "getPhotoPassPhotos", "()Lcom/disney/wdpro/ma/orion/ui/purchased_entitlement_modal/config/PamPhotoPassPhotosData;", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class NavigateToPhotoPassPhotos extends PamPurchasedEntitlementNavState {
            public static final int $stable = 8;

            @NotNull
            private final PamPhotoPassPhotosData photoPassPhotos;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public NavigateToPhotoPassPhotos(@NotNull PamPhotoPassPhotosData pamPhotoPassPhotosData) {
                super(null);
                Intrinsics.checkNotNullParameter(pamPhotoPassPhotosData, "photoPassPhotos");
                this.photoPassPhotos = pamPhotoPassPhotosData;
            }

            @NotNull
            public final PamPhotoPassPhotosData getPhotoPassPhotos() {
                return this.photoPassPhotos;
            }
        }

        @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0001\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/purchased_entitlement_modal/PamPurchasedEntitlementModalViewModel$PamPurchasedEntitlementNavState$NavigateToPurchaseAnotherFlow;", "Lcom/disney/wdpro/ma/orion/ui/purchased_entitlement_modal/PamPurchasedEntitlementModalViewModel$PamPurchasedEntitlementNavState;", "purchaseAnother", "Lcom/disney/wdpro/ma/orion/ui/purchased_entitlement_modal/config/PamPurchaseAnotherCTAData;", "<init>", "(Lcom/disney/wdpro/ma/orion/ui/purchased_entitlement_modal/config/PamPurchaseAnotherCTAData;)V", "getPurchaseAnother", "()Lcom/disney/wdpro/ma/orion/ui/purchased_entitlement_modal/config/PamPurchaseAnotherCTAData;", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class NavigateToPurchaseAnotherFlow extends PamPurchasedEntitlementNavState {
            public static final int $stable = 8;

            @NotNull
            private final PamPurchaseAnotherCTAData purchaseAnother;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public NavigateToPurchaseAnotherFlow(@NotNull PamPurchaseAnotherCTAData pamPurchaseAnotherCTAData) {
                super(null);
                Intrinsics.checkNotNullParameter(pamPurchaseAnotherCTAData, "purchaseAnother");
                this.purchaseAnother = pamPurchaseAnotherCTAData;
            }

            @NotNull
            public final PamPurchaseAnotherCTAData getPurchaseAnother() {
                return this.purchaseAnother;
            }
        }

        @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0001\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/purchased_entitlement_modal/PamPurchasedEntitlementModalViewModel$PamPurchasedEntitlementNavState$NavigateToRedeem;", "Lcom/disney/wdpro/ma/orion/ui/purchased_entitlement_modal/PamPurchasedEntitlementModalViewModel$PamPurchasedEntitlementNavState;", "redeem", "Lcom/disney/wdpro/ma/orion/ui/purchased_entitlement_modal/config/PamRedeemData;", "redeemPlanId", "", "<init>", "(Lcom/disney/wdpro/ma/orion/ui/purchased_entitlement_modal/config/PamRedeemData;Ljava/lang/String;)V", "getRedeem", "()Lcom/disney/wdpro/ma/orion/ui/purchased_entitlement_modal/config/PamRedeemData;", "getRedeemPlanId", "()Ljava/lang/String;", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class NavigateToRedeem extends PamPurchasedEntitlementNavState {
            public static final int $stable = 8;

            @NotNull
            private final PamRedeemData redeem;

            @NotNull
            private final String redeemPlanId;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public NavigateToRedeem(@NotNull PamRedeemData pamRedeemData, @NotNull String str) {
                super(null);
                Intrinsics.checkNotNullParameter(pamRedeemData, "redeem");
                Intrinsics.checkNotNullParameter(str, "redeemPlanId");
                this.redeem = pamRedeemData;
                this.redeemPlanId = str;
            }

            @NotNull
            public final PamRedeemData getRedeem() {
                return this.redeem;
            }

            @NotNull
            public final String getRedeemPlanId() {
                return this.redeemPlanId;
            }
        }

        @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0001\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/purchased_entitlement_modal/PamPurchasedEntitlementModalViewModel$PamPurchasedEntitlementNavState$NavigateToShowParty;", "Lcom/disney/wdpro/ma/orion/ui/purchased_entitlement_modal/PamPurchasedEntitlementModalViewModel$PamPurchasedEntitlementNavState;", "showParty", "Lcom/disney/wdpro/ma/orion/ui/purchased_entitlement_modal/config/PamShowPartyCTAData;", "<init>", "(Lcom/disney/wdpro/ma/orion/ui/purchased_entitlement_modal/config/PamShowPartyCTAData;)V", "getShowParty", "()Lcom/disney/wdpro/ma/orion/ui/purchased_entitlement_modal/config/PamShowPartyCTAData;", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class NavigateToShowParty extends PamPurchasedEntitlementNavState {
            public static final int $stable = 8;

            @NotNull
            private final PamShowPartyCTAData showParty;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public NavigateToShowParty(@NotNull PamShowPartyCTAData pamShowPartyCTAData) {
                super(null);
                Intrinsics.checkNotNullParameter(pamShowPartyCTAData, "showParty");
                this.showParty = pamShowPartyCTAData;
            }

            @NotNull
            public final PamShowPartyCTAData getShowParty() {
                return this.showParty;
            }
        }

        public /* synthetic */ PamPurchasedEntitlementNavState(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private PamPurchasedEntitlementNavState() {
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.ma.orion.ui.purchased_entitlement_modal.PamPurchasedEntitlementModalViewModel$getCtaHandlers$1, reason: invalid class name */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    static final /* synthetic */ class AnonymousClass1 extends FunctionReferenceImpl implements Function2<ModifyConfigData, String, Unit> {
        AnonymousClass1(Object obj) {
            super(2, obj, PamPurchasedEntitlementModalViewModel.class, "onModifyHandlerClicked", "onModifyHandlerClicked(Lcom/disney/wdpro/ma/orion/ui/purchased_entitlement_modal/config/ModifyConfigData;Ljava/lang/String;)V", 0);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            invoke((ModifyConfigData) obj, (String) obj2);
            return Unit.INSTANCE;
        }

        public final void invoke(ModifyConfigData modifyConfigData, String str) {
            Intrinsics.checkNotNullParameter(modifyConfigData, "p0");
            Intrinsics.checkNotNullParameter(str, "p1");
            ((PamPurchasedEntitlementModalViewModel) ((CallableReference) this).receiver).onModifyHandlerClicked(modifyConfigData, str);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.ma.orion.ui.purchased_entitlement_modal.PamPurchasedEntitlementModalViewModel$getCtaHandlers$9, reason: invalid class name */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    static final /* synthetic */ class AnonymousClass9 extends FunctionReferenceImpl implements Function1<ModifyConfigData, Unit> {
        AnonymousClass9(Object obj) {
            super(1, obj, PamPurchasedEntitlementModalViewModel.class, "onChangeDataParkHandlerClicked", "onChangeDataParkHandlerClicked(Lcom/disney/wdpro/ma/orion/ui/purchased_entitlement_modal/config/ModifyConfigData;)V", 0);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((ModifyConfigData) obj);
            return Unit.INSTANCE;
        }

        public final void invoke(ModifyConfigData modifyConfigData) {
            Intrinsics.checkNotNullParameter(modifyConfigData, "p0");
            ((PamPurchasedEntitlementModalViewModel) ((CallableReference) this).receiver).onChangeDataParkHandlerClicked(modifyConfigData);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.ma.orion.ui.purchased_entitlement_modal.PamPurchasedEntitlementModalViewModel$initialize$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.ma.orion.ui.purchased_entitlement_modal.PamPurchasedEntitlementModalViewModel$initialize$1", f = "PamPurchasedEntitlementModalViewModel.kt", i = {}, l = {149}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    @SourceDebugExtension({"SMAP\nPamPurchasedEntitlementModalViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PamPurchasedEntitlementModalViewModel.kt\ncom/disney/wdpro/ma/orion/ui/purchased_entitlement_modal/PamPurchasedEntitlementModalViewModel$initialize$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,462:1\n1#2:463\n*E\n"})
    static final class C01551 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        final /* synthetic */ PamPurchasedEntitlementModalNavData $navData;
        Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C01551(PamPurchasedEntitlementModalNavData pamPurchasedEntitlementModalNavData, Continuation<? super C01551> continuation) {
            super(2, continuation);
            this.$navData = pamPurchasedEntitlementModalNavData;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return PamPurchasedEntitlementModalViewModel.this.new C01551(this.$navData, continuation);
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
        public final Object invokeSuspend(Object obj) throws NoWhenBranchMatchedException {
            r0 r0Var;
            Object displayOptions;
            String operationalDateToday;
            CommonContent common;
            String parkId;
            OrionParkForTipBoard parkById;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                PamPurchasedEntitlementModalViewModel.this._screenState.setValue(new PamPurchasedEntitlementModalScreenState.Loading(new TextWithAccessibility("Loading ...", (String) null, 2, (DefaultConstructorMarker) null)));
                r0 r0Var2 = PamPurchasedEntitlementModalViewModel.this._screenState;
                MAScreenContentSuspendRepository mAScreenContentSuspendRepository = PamPurchasedEntitlementModalViewModel.this.contentRepository;
                this.L$0 = r0Var2;
                this.label = 1;
                Object screenContent = mAScreenContentSuspendRepository.getScreenContent(this);
                if (screenContent == coroutine_suspended) {
                    return coroutine_suspended;
                }
                r0Var = r0Var2;
                obj = screenContent;
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                r0Var = (r0) this.L$0;
                ResultKt.throwOnFailure(obj);
            }
            Result.Success success = (Result) obj;
            if (success instanceof Result.Success) {
                PamPurchasedEntitlementType experienceType = this.$navData.getExperienceType();
                if (!(experienceType instanceof PamPurchasedEntitlementType.Bundle)) {
                    throw new NoWhenBranchMatchedException();
                }
                Result.Success success2 = success;
                PamPurchasedEntitlementModalViewModel.this.screenContent = (PamPurchasedEntitlementModalScreenContent) success2.getData();
                PamPurchasedEntitlementType.Bundle bundle = (PamPurchasedEntitlementType.Bundle) experienceType;
                TextWithAccessibility textWithAccessibility = new TextWithAccessibility(bundle.getTitleText(), bundle.getTitleAccessibility());
                OrionParkUiModel selectedPark = bundle.getSelectedPark();
                String strName = (selectedPark == null || (parkId = selectedPark.getParkId()) == null || (parkById = OrionParkForTipBoard.INSTANCE.getParkById(parkId)) == null) ? null : parkById.name();
                PamPurchasedEntitlementModalViewItemsFactory pamPurchasedEntitlementModalViewItemsFactory = PamPurchasedEntitlementModalViewModel.this.viewItemsFactory;
                PamPurchasedEntitlementModalScreenContent pamPurchasedEntitlementModalScreenContent = (PamPurchasedEntitlementModalScreenContent) success2.getData();
                PamPurchasedEntitlementModalViewModel pamPurchasedEntitlementModalViewModel = PamPurchasedEntitlementModalViewModel.this;
                LightningLaneBundleData halfStackBundleData = bundle.getHalfStackBundleData();
                TextWithAccessibility headingTextWithAccessibility = pamPurchasedEntitlementModalViewModel.getHeadingTextWithAccessibility(halfStackBundleData != null ? halfStackBundleData.getModifyState() : null, textWithAccessibility, strName);
                PamPurchasedEntitlementModalViewItemsFactory.PamPurchasedEntitlementCtaHandlers ctaHandlers = PamPurchasedEntitlementModalViewModel.this.getCtaHandlers();
                LocalDate startDate = PamPurchasedEntitlementModalViewModel.this.getStartDate();
                List<PamPurchasedEntitlementBookingGroupDomain> bookedStatusGroups = bundle.getBookedStatusGroups();
                LightningLaneBundleData halfStackBundleData2 = bundle.getHalfStackBundleData();
                OrionCMSDocument orionCMSDocument = (OrionCMSDocument) PamPurchasedEntitlementModalViewModel.this.orionCmsDynamicData.getDocument();
                if (orionCMSDocument == null || (common = orionCMSDocument.getCommon()) == null || (operationalDateToday = common.getOperationalDateToday()) == null) {
                    operationalDateToday = "";
                }
                displayOptions = new PamPurchasedEntitlementModalScreenState.DisplayOptions(pamPurchasedEntitlementModalViewItemsFactory.getViewItems(pamPurchasedEntitlementModalScreenContent, new PamPurchasedEntitlementModalViewItemsFactory.PamPurchasedEntitlementModalData(headingTextWithAccessibility, ctaHandlers, startDate, bookedStatusGroups, halfStackBundleData2, operationalDateToday)));
            } else {
                if (!(success instanceof Result.Failure)) {
                    throw new NoWhenBranchMatchedException();
                }
                displayOptions = PamPurchasedEntitlementModalScreenState.ScreenContentError.INSTANCE;
            }
            r0Var.setValue(displayOptions);
            return Unit.INSTANCE;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Inject
    public PamPurchasedEntitlementModalViewModel(@NotNull MAScreenContentSuspendRepository<PamPurchasedEntitlementModalScreenContent> mAScreenContentSuspendRepository, @NotNull PamPurchasedEntitlementModalViewItemsFactory pamPurchasedEntitlementModalViewItemsFactory, @NotNull PamPurchasedEntitlementModelScreenNavigator pamPurchasedEntitlementModelScreenNavigator, @NotNull OrionInternalDeepLinks orionInternalDeepLinks, @NotNull o oVar, @NotNull PamPurchasedEntitlementAnalyticsHelper pamPurchasedEntitlementAnalyticsHelper, @NotNull PamPurchasedEntitlementHalfStackCtaContentModelMapper pamPurchasedEntitlementHalfStackCtaContentModelMapper, @NotNull MAParkAppConfiguration mAParkAppConfiguration, @NotNull OrionPamDeepLinkFactory orionPamDeepLinkFactory, @NotNull x xVar, @NotNull MagicAccessDynamicData<OrionCMSDocument> magicAccessDynamicData) {
        Intrinsics.checkNotNullParameter(mAScreenContentSuspendRepository, "contentRepository");
        Intrinsics.checkNotNullParameter(pamPurchasedEntitlementModalViewItemsFactory, "viewItemsFactory");
        Intrinsics.checkNotNullParameter(pamPurchasedEntitlementModelScreenNavigator, "pamPurchasedEntitlementModelScreenNavigator");
        Intrinsics.checkNotNullParameter(orionInternalDeepLinks, "orionInternalDeepLinks");
        Intrinsics.checkNotNullParameter(oVar, "crashHelper");
        Intrinsics.checkNotNullParameter(pamPurchasedEntitlementAnalyticsHelper, "analyticsHelper");
        Intrinsics.checkNotNullParameter(pamPurchasedEntitlementHalfStackCtaContentModelMapper, "halfStackCtaContentModelMapper");
        Intrinsics.checkNotNullParameter(mAParkAppConfiguration, "maParkAppConfiguration");
        Intrinsics.checkNotNullParameter(orionPamDeepLinkFactory, "orionPamDeepLinkFactory");
        Intrinsics.checkNotNullParameter(xVar, "time");
        Intrinsics.checkNotNullParameter(magicAccessDynamicData, "orionCmsDynamicData");
        this.contentRepository = mAScreenContentSuspendRepository;
        this.viewItemsFactory = pamPurchasedEntitlementModalViewItemsFactory;
        this.pamPurchasedEntitlementModelScreenNavigator = pamPurchasedEntitlementModelScreenNavigator;
        this.orionInternalDeepLinks = orionInternalDeepLinks;
        this.crashHelper = oVar;
        this.analyticsHelper = pamPurchasedEntitlementAnalyticsHelper;
        this.halfStackCtaContentModelMapper = pamPurchasedEntitlementHalfStackCtaContentModelMapper;
        this.maParkAppConfiguration = mAParkAppConfiguration;
        this.orionPamDeepLinkFactory = orionPamDeepLinkFactory;
        this.time = xVar;
        this.orionCmsDynamicData = magicAccessDynamicData;
        this._screenState = new r0<>();
        this._navState = new r0<>();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final PamPurchasedEntitlementModalViewItemsFactory.PamPurchasedEntitlementCtaHandlers getCtaHandlers() throws NoWhenBranchMatchedException {
        PamPurchasedEntitlementModalNavData pamPurchasedEntitlementModalNavData = this.navData;
        if (pamPurchasedEntitlementModalNavData == null) {
            Intrinsics.throwUninitializedPropertyAccessException("navData");
            pamPurchasedEntitlementModalNavData = null;
        }
        final PamPurchasedEntitlementType experienceType = pamPurchasedEntitlementModalNavData.getExperienceType();
        if (experienceType instanceof PamPurchasedEntitlementType.Bundle) {
            return new PamPurchasedEntitlementModalViewItemsFactory.PamPurchasedEntitlementCtaHandlers.GeniePlusBundleCtaHandlers(new AnonymousClass1(this), new Function0() { // from class: com.disney.wdpro.ma.orion.ui.purchased_entitlement_modal.c
                public final Object invoke() {
                    return PamPurchasedEntitlementModalViewModel.getCtaHandlers$lambda$0(this.a);
                }
            }, new Function0() { // from class: com.disney.wdpro.ma.orion.ui.purchased_entitlement_modal.d
                public final Object invoke() {
                    return PamPurchasedEntitlementModalViewModel.getCtaHandlers$lambda$1(this.a);
                }
            }, new Function0() { // from class: com.disney.wdpro.ma.orion.ui.purchased_entitlement_modal.e
                public final Object invoke() {
                    return PamPurchasedEntitlementModalViewModel.getCtaHandlers$lambda$2(this.a);
                }
            }, new Function0() { // from class: com.disney.wdpro.ma.orion.ui.purchased_entitlement_modal.f
                public final Object invoke() {
                    return PamPurchasedEntitlementModalViewModel.getCtaHandlers$lambda$3(this.a);
                }
            }, new Function0() { // from class: com.disney.wdpro.ma.orion.ui.purchased_entitlement_modal.g
                public final Object invoke() {
                    return PamPurchasedEntitlementModalViewModel.getCtaHandlers$lambda$4(this.a);
                }
            }, new Function0() { // from class: com.disney.wdpro.ma.orion.ui.purchased_entitlement_modal.h
                public final Object invoke() {
                    return PamPurchasedEntitlementModalViewModel.getCtaHandlers$lambda$5(this.a, experienceType);
                }
            }, new Function0() { // from class: com.disney.wdpro.ma.orion.ui.purchased_entitlement_modal.i
                public final Object invoke() {
                    return PamPurchasedEntitlementModalViewModel.getCtaHandlers$lambda$6(this.a, experienceType);
                }
            }, new AnonymousClass9(this));
        }
        throw new NoWhenBranchMatchedException();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit getCtaHandlers$lambda$0(PamPurchasedEntitlementModalViewModel pamPurchasedEntitlementModalViewModel) {
        PamPurchasedEntitlementModalScreenContent pamPurchasedEntitlementModalScreenContent = pamPurchasedEntitlementModalViewModel.screenContent;
        if (pamPurchasedEntitlementModalScreenContent == null) {
            Intrinsics.throwUninitializedPropertyAccessException("screenContent");
            pamPurchasedEntitlementModalScreenContent = null;
        }
        PamPurchaseAnotherCTAData pamPurchaseAnotherCTAData = new PamPurchaseAnotherCTAData(pamPurchasedEntitlementModalViewModel.halfStackCtaContentModelMapper.map(pamPurchasedEntitlementModalScreenContent.getPurchaseAnother()));
        PamPurchasedEntitlementAnalyticsHelper pamPurchasedEntitlementAnalyticsHelper = pamPurchasedEntitlementModalViewModel.analyticsHelper;
        PamPurchasedEntitlementModalNavData pamPurchasedEntitlementModalNavData = pamPurchasedEntitlementModalViewModel.navData;
        if (pamPurchasedEntitlementModalNavData == null) {
            Intrinsics.throwUninitializedPropertyAccessException("navData");
            pamPurchasedEntitlementModalNavData = null;
        }
        LightningLaneBundleData halfStackBundleData = pamPurchasedEntitlementModalNavData.getExperienceType().getHalfStackBundleData();
        pamPurchasedEntitlementAnalyticsHelper.trackActionPurchaseAnotherCTA(pamPurchaseAnotherCTAData, halfStackBundleData != null ? halfStackBundleData.getModifyState() : null, pamPurchasedEntitlementModalViewModel.maParkAppConfiguration.getDestinationCode());
        pamPurchasedEntitlementModalViewModel._navState.setValue(new PamPurchasedEntitlementNavState.NavigateToPurchaseAnotherFlow(pamPurchaseAnotherCTAData));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit getCtaHandlers$lambda$1(PamPurchasedEntitlementModalViewModel pamPurchasedEntitlementModalViewModel) {
        PamPurchasedEntitlementModalScreenContent pamPurchasedEntitlementModalScreenContent = pamPurchasedEntitlementModalViewModel.screenContent;
        if (pamPurchasedEntitlementModalScreenContent == null) {
            Intrinsics.throwUninitializedPropertyAccessException("screenContent");
            pamPurchasedEntitlementModalScreenContent = null;
        }
        PamAudioTalesData pamAudioTalesData = new PamAudioTalesData(pamPurchasedEntitlementModalViewModel.halfStackCtaContentModelMapper.map(pamPurchasedEntitlementModalScreenContent.getAudioTales()));
        PamPurchasedEntitlementAnalyticsHelper pamPurchasedEntitlementAnalyticsHelper = pamPurchasedEntitlementModalViewModel.analyticsHelper;
        PamPurchasedEntitlementModalNavData pamPurchasedEntitlementModalNavData = pamPurchasedEntitlementModalViewModel.navData;
        if (pamPurchasedEntitlementModalNavData == null) {
            Intrinsics.throwUninitializedPropertyAccessException("navData");
            pamPurchasedEntitlementModalNavData = null;
        }
        LightningLaneBundleData halfStackBundleData = pamPurchasedEntitlementModalNavData.getExperienceType().getHalfStackBundleData();
        pamPurchasedEntitlementAnalyticsHelper.trackActionAudioTalesCTA(pamAudioTalesData, halfStackBundleData != null ? halfStackBundleData.getModifyState() : null, pamPurchasedEntitlementModalViewModel.maParkAppConfiguration.getDestinationCode());
        pamPurchasedEntitlementModalViewModel._navState.setValue(new PamPurchasedEntitlementNavState.NavigateToAudioTales(pamAudioTalesData));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit getCtaHandlers$lambda$2(PamPurchasedEntitlementModalViewModel pamPurchasedEntitlementModalViewModel) {
        PamPurchasedEntitlementModalScreenContent pamPurchasedEntitlementModalScreenContent = pamPurchasedEntitlementModalViewModel.screenContent;
        if (pamPurchasedEntitlementModalScreenContent == null) {
            Intrinsics.throwUninitializedPropertyAccessException("screenContent");
            pamPurchasedEntitlementModalScreenContent = null;
        }
        PamPhotoPassLensesData pamPhotoPassLensesData = new PamPhotoPassLensesData(pamPurchasedEntitlementModalViewModel.halfStackCtaContentModelMapper.map(pamPurchasedEntitlementModalScreenContent.getPhotoPassLenses()));
        pamPurchasedEntitlementModalViewModel._navState.setValue(new PamPurchasedEntitlementNavState.NavigateToPhotoPassLenses(pamPhotoPassLensesData));
        PamPurchasedEntitlementAnalyticsHelper pamPurchasedEntitlementAnalyticsHelper = pamPurchasedEntitlementModalViewModel.analyticsHelper;
        PamPurchasedEntitlementModalNavData pamPurchasedEntitlementModalNavData = pamPurchasedEntitlementModalViewModel.navData;
        if (pamPurchasedEntitlementModalNavData == null) {
            Intrinsics.throwUninitializedPropertyAccessException("navData");
            pamPurchasedEntitlementModalNavData = null;
        }
        LightningLaneBundleData halfStackBundleData = pamPurchasedEntitlementModalNavData.getExperienceType().getHalfStackBundleData();
        pamPurchasedEntitlementAnalyticsHelper.trackActionPhotoPassLensesCTA(pamPhotoPassLensesData, halfStackBundleData != null ? halfStackBundleData.getModifyState() : null, pamPurchasedEntitlementModalViewModel.maParkAppConfiguration.getDestinationCode());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit getCtaHandlers$lambda$3(PamPurchasedEntitlementModalViewModel pamPurchasedEntitlementModalViewModel) {
        PamPurchasedEntitlementModalScreenContent pamPurchasedEntitlementModalScreenContent = pamPurchasedEntitlementModalViewModel.screenContent;
        if (pamPurchasedEntitlementModalScreenContent == null) {
            Intrinsics.throwUninitializedPropertyAccessException("screenContent");
            pamPurchasedEntitlementModalScreenContent = null;
        }
        PamPhotoPassPhotosData pamPhotoPassPhotosData = new PamPhotoPassPhotosData(pamPurchasedEntitlementModalViewModel.halfStackCtaContentModelMapper.map(pamPurchasedEntitlementModalScreenContent.getPhotoPassPhotos()));
        PamPurchasedEntitlementAnalyticsHelper pamPurchasedEntitlementAnalyticsHelper = pamPurchasedEntitlementModalViewModel.analyticsHelper;
        PamPurchasedEntitlementModalNavData pamPurchasedEntitlementModalNavData = pamPurchasedEntitlementModalViewModel.navData;
        if (pamPurchasedEntitlementModalNavData == null) {
            Intrinsics.throwUninitializedPropertyAccessException("navData");
            pamPurchasedEntitlementModalNavData = null;
        }
        LightningLaneBundleData halfStackBundleData = pamPurchasedEntitlementModalNavData.getExperienceType().getHalfStackBundleData();
        pamPurchasedEntitlementAnalyticsHelper.trackActionPhotoPassPhotosCTA(pamPhotoPassPhotosData, halfStackBundleData != null ? halfStackBundleData.getModifyState() : null);
        pamPurchasedEntitlementModalViewModel._navState.setValue(new PamPurchasedEntitlementNavState.NavigateToPhotoPassPhotos(pamPhotoPassPhotosData));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit getCtaHandlers$lambda$4(PamPurchasedEntitlementModalViewModel pamPurchasedEntitlementModalViewModel) {
        String redeemPlanId;
        PamPurchasedEntitlementModalScreenContent pamPurchasedEntitlementModalScreenContent = pamPurchasedEntitlementModalViewModel.screenContent;
        PamPurchasedEntitlementModalNavData pamPurchasedEntitlementModalNavData = null;
        if (pamPurchasedEntitlementModalScreenContent == null) {
            Intrinsics.throwUninitializedPropertyAccessException("screenContent");
            pamPurchasedEntitlementModalScreenContent = null;
        }
        PamRedeemData pamRedeemData = new PamRedeemData(pamPurchasedEntitlementModalViewModel.halfStackCtaContentModelMapper.map(pamPurchasedEntitlementModalScreenContent.getRedeem()));
        PamPurchasedEntitlementAnalyticsHelper pamPurchasedEntitlementAnalyticsHelper = pamPurchasedEntitlementModalViewModel.analyticsHelper;
        PamPurchasedEntitlementModalNavData pamPurchasedEntitlementModalNavData2 = pamPurchasedEntitlementModalViewModel.navData;
        if (pamPurchasedEntitlementModalNavData2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("navData");
            pamPurchasedEntitlementModalNavData2 = null;
        }
        LightningLaneBundleData halfStackBundleData = pamPurchasedEntitlementModalNavData2.getExperienceType().getHalfStackBundleData();
        pamPurchasedEntitlementAnalyticsHelper.trackActionRedeemHandlerCTA(pamRedeemData, halfStackBundleData != null ? halfStackBundleData.getModifyState() : null);
        r0<PamPurchasedEntitlementNavState> r0Var = pamPurchasedEntitlementModalViewModel._navState;
        PamPurchasedEntitlementModalNavData pamPurchasedEntitlementModalNavData3 = pamPurchasedEntitlementModalViewModel.navData;
        if (pamPurchasedEntitlementModalNavData3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("navData");
        } else {
            pamPurchasedEntitlementModalNavData = pamPurchasedEntitlementModalNavData3;
        }
        LightningLaneBundleData halfStackBundleData2 = pamPurchasedEntitlementModalNavData.getExperienceType().getHalfStackBundleData();
        if (halfStackBundleData2 == null || (redeemPlanId = halfStackBundleData2.getRedeemPlanId()) == null) {
            redeemPlanId = "";
        }
        r0Var.setValue(new PamPurchasedEntitlementNavState.NavigateToRedeem(pamRedeemData, redeemPlanId));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit getCtaHandlers$lambda$5(PamPurchasedEntitlementModalViewModel pamPurchasedEntitlementModalViewModel, PamPurchasedEntitlementType pamPurchasedEntitlementType) {
        String productId;
        PamPurchasedEntitlementModalScreenContent pamPurchasedEntitlementModalScreenContent = pamPurchasedEntitlementModalViewModel.screenContent;
        if (pamPurchasedEntitlementModalScreenContent == null) {
            Intrinsics.throwUninitializedPropertyAccessException("screenContent");
            pamPurchasedEntitlementModalScreenContent = null;
        }
        PamShowExperience pamShowExperience = new PamShowExperience(pamPurchasedEntitlementModalViewModel.halfStackCtaContentModelMapper.map(pamPurchasedEntitlementModalScreenContent.getShowExperience()));
        PamPurchasedEntitlementAnalyticsHelper pamPurchasedEntitlementAnalyticsHelper = pamPurchasedEntitlementModalViewModel.analyticsHelper;
        PamPurchasedEntitlementModalNavData pamPurchasedEntitlementModalNavData = pamPurchasedEntitlementModalViewModel.navData;
        if (pamPurchasedEntitlementModalNavData == null) {
            Intrinsics.throwUninitializedPropertyAccessException("navData");
            pamPurchasedEntitlementModalNavData = null;
        }
        LightningLaneBundleData halfStackBundleData = pamPurchasedEntitlementModalNavData.getExperienceType().getHalfStackBundleData();
        pamPurchasedEntitlementAnalyticsHelper.trackActionExperienceTalesCTA(pamShowExperience, halfStackBundleData != null ? halfStackBundleData.getModifyState() : null);
        r0<PamPurchasedEntitlementNavState> r0Var = pamPurchasedEntitlementModalViewModel._navState;
        String string = TimeExtensionsKt.toLocalDate(pamPurchasedEntitlementModalViewModel.time).toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        LightningLaneBundleData halfStackBundleData2 = ((PamPurchasedEntitlementType.Bundle) pamPurchasedEntitlementType).getHalfStackBundleData();
        if (halfStackBundleData2 == null || (productId = halfStackBundleData2.getProductId()) == null) {
            productId = "";
        }
        r0Var.setValue(new PamPurchasedEntitlementNavState.NavigateToExperienceTracker(pamShowExperience, string, productId));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit getCtaHandlers$lambda$6(PamPurchasedEntitlementModalViewModel pamPurchasedEntitlementModalViewModel, PamPurchasedEntitlementType pamPurchasedEntitlementType) {
        PamPurchasedEntitlementModalScreenContent pamPurchasedEntitlementModalScreenContent = pamPurchasedEntitlementModalViewModel.screenContent;
        if (pamPurchasedEntitlementModalScreenContent == null) {
            Intrinsics.throwUninitializedPropertyAccessException("screenContent");
            pamPurchasedEntitlementModalScreenContent = null;
        }
        PamPurchasedEntitlementModalScreenContent.PamPurchasedEntitlementModalOption showExperience = pamPurchasedEntitlementModalScreenContent.getShowExperience();
        PamPurchasedEntitlementType.Bundle bundle = (PamPurchasedEntitlementType.Bundle) pamPurchasedEntitlementType;
        TextWithAccessibility textWithAccessibility = new TextWithAccessibility(bundle.getTitleText(), bundle.getTitleAccessibility());
        LightningLaneBundleData halfStackBundleData = bundle.getHalfStackBundleData();
        ModifyState modifyState = halfStackBundleData != null ? halfStackBundleData.getModifyState() : null;
        LightningLaneBundleData halfStackBundleData2 = bundle.getHalfStackBundleData();
        TextWithAccessibility headingTextWithAccessibility = pamPurchasedEntitlementModalViewModel.getHeadingTextWithAccessibility(modifyState, textWithAccessibility, halfStackBundleData2 != null ? halfStackBundleData2.getProductContentId() : null);
        HalfStackCTARowData map = pamPurchasedEntitlementModalViewModel.halfStackCtaContentModelMapper.map(showExperience);
        String text = headingTextWithAccessibility.getText();
        String accessibilityText = headingTextWithAccessibility.getAccessibilityText();
        LightningLaneBundleData halfStackBundleData3 = bundle.getHalfStackBundleData();
        PamShowPartyCTAData pamShowPartyCTAData = new PamShowPartyCTAData(map, text, accessibilityText, halfStackBundleData3 != null ? halfStackBundleData3.getShowPartyGuests() : null);
        PamPurchasedEntitlementAnalyticsHelper pamPurchasedEntitlementAnalyticsHelper = pamPurchasedEntitlementModalViewModel.analyticsHelper;
        PamPurchasedEntitlementModalNavData pamPurchasedEntitlementModalNavData = pamPurchasedEntitlementModalViewModel.navData;
        if (pamPurchasedEntitlementModalNavData == null) {
            Intrinsics.throwUninitializedPropertyAccessException("navData");
            pamPurchasedEntitlementModalNavData = null;
        }
        LightningLaneBundleData halfStackBundleData4 = pamPurchasedEntitlementModalNavData.getExperienceType().getHalfStackBundleData();
        pamPurchasedEntitlementAnalyticsHelper.trackActionPartyTalesCTA(pamShowPartyCTAData, halfStackBundleData4 != null ? halfStackBundleData4.getModifyState() : null);
        pamPurchasedEntitlementModalViewModel._navState.setValue(new PamPurchasedEntitlementNavState.NavigateToShowParty(pamShowPartyCTAData));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:38:0x0083  */
    public final TextWithAccessibility getHeadingTextWithAccessibility(ModifyState modifyState, TextWithAccessibility title, String parkName) {
        TextWithAccessibility premier;
        if (modifyState != ModifyState.PREMIER) {
            return title;
        }
        PamPurchasedEntitlementModalScreenContent pamPurchasedEntitlementModalScreenContent = null;
        if (!this.maParkAppConfiguration.isWDW()) {
            PamPurchasedEntitlementModalScreenContent pamPurchasedEntitlementModalScreenContent2 = this.screenContent;
            if (pamPurchasedEntitlementModalScreenContent2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("screenContent");
                pamPurchasedEntitlementModalScreenContent2 = null;
            }
            premier = pamPurchasedEntitlementModalScreenContent2.getPremierCommonContent().getPremier();
        } else if (parkName != null) {
            switch (parkName) {
                case "ANIMAL_KINGDOM":
                    PamPurchasedEntitlementModalScreenContent pamPurchasedEntitlementModalScreenContent3 = this.screenContent;
                    if (pamPurchasedEntitlementModalScreenContent3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("screenContent");
                        pamPurchasedEntitlementModalScreenContent3 = null;
                    }
                    premier = pamPurchasedEntitlementModalScreenContent3.getPremierCommonContent().getAnimalKingdom();
                    break;
                case "DISNEY_HOLLYWOOD_STUDIOS":
                    PamPurchasedEntitlementModalScreenContent pamPurchasedEntitlementModalScreenContent4 = this.screenContent;
                    if (pamPurchasedEntitlementModalScreenContent4 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("screenContent");
                        pamPurchasedEntitlementModalScreenContent4 = null;
                    }
                    premier = pamPurchasedEntitlementModalScreenContent4.getPremierCommonContent().getHollywoodStudios();
                    break;
                case "MAGIC_KINGDOM":
                    PamPurchasedEntitlementModalScreenContent pamPurchasedEntitlementModalScreenContent5 = this.screenContent;
                    if (pamPurchasedEntitlementModalScreenContent5 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("screenContent");
                        pamPurchasedEntitlementModalScreenContent5 = null;
                    }
                    premier = pamPurchasedEntitlementModalScreenContent5.getPremierCommonContent().getMagicKingdom();
                    break;
                case "EPCOT":
                    PamPurchasedEntitlementModalScreenContent pamPurchasedEntitlementModalScreenContent6 = this.screenContent;
                    if (pamPurchasedEntitlementModalScreenContent6 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("screenContent");
                        pamPurchasedEntitlementModalScreenContent6 = null;
                    }
                    premier = pamPurchasedEntitlementModalScreenContent6.getPremierCommonContent().getEpcot();
                    break;
                default:
                    premier = new TextWithAccessibility("", (String) null, 2, (DefaultConstructorMarker) null);
                    break;
            }
        } else {
            premier = new TextWithAccessibility("", (String) null, 2, (DefaultConstructorMarker) null);
        }
        TextWithAccessibility textWithAccessibility = new TextWithAccessibility(premier.getText(), premier.getAccessibilityText());
        PamPurchasedEntitlementModalScreenContent pamPurchasedEntitlementModalScreenContent7 = this.screenContent;
        if (pamPurchasedEntitlementModalScreenContent7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("screenContent");
        } else {
            pamPurchasedEntitlementModalScreenContent = pamPurchasedEntitlementModalScreenContent7;
        }
        return pamPurchasedEntitlementModalScreenContent.insertProductNameCopyText(textWithAccessibility, title);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final LocalDate getStartDate() throws NoWhenBranchMatchedException {
        PamPurchasedEntitlementModalNavData pamPurchasedEntitlementModalNavData = this.navData;
        if (pamPurchasedEntitlementModalNavData == null) {
            Intrinsics.throwUninitializedPropertyAccessException("navData");
            pamPurchasedEntitlementModalNavData = null;
        }
        PamPurchasedEntitlementType experienceType = pamPurchasedEntitlementModalNavData.getExperienceType();
        if (experienceType instanceof PamPurchasedEntitlementType.Bundle) {
            return ((PamPurchasedEntitlementType.Bundle) experienceType).getStartDate();
        }
        throw new NoWhenBranchMatchedException();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void onChangeDataParkHandlerClicked(ModifyConfigData config) {
        String parkName;
        o oVar = this.crashHelper;
        try {
            PamPurchasedEntitlementModalScreenContent pamPurchasedEntitlementModalScreenContent = this.screenContent;
            List<OrderDetails> list = null;
            if (pamPurchasedEntitlementModalScreenContent == null) {
                Intrinsics.throwUninitializedPropertyAccessException("screenContent");
                pamPurchasedEntitlementModalScreenContent = null;
            }
            PamChangeDateParkData pamChangeDateParkData = new PamChangeDateParkData(this.halfStackCtaContentModelMapper.map(pamPurchasedEntitlementModalScreenContent.getChangeDatePark()));
            PamPurchasedEntitlementModalNavData pamPurchasedEntitlementModalNavData = this.navData;
            if (pamPurchasedEntitlementModalNavData == null) {
                Intrinsics.throwUninitializedPropertyAccessException("navData");
                pamPurchasedEntitlementModalNavData = null;
            }
            LightningLaneBundleData halfStackBundleData = pamPurchasedEntitlementModalNavData.getExperienceType().getHalfStackBundleData();
            if (halfStackBundleData == null || (parkName = halfStackBundleData.getParkName()) == null) {
                parkName = "";
            }
            this.analyticsHelper.trackActionChangeDateParkTalesCTA(parkName);
            List<OrderDetails> modifiableOrder = config.getModifiableOrder();
            if (modifiableOrder != null) {
                if (modifiableOrder.size() > 1) {
                    this.pamPurchasedEntitlementModelScreenNavigator.navigateToJamPurchase(modifiableOrder, config.getModifyState());
                } else {
                    OrderDetails orderDetails = (OrderDetails) CollectionsKt.firstOrNull(modifiableOrder);
                    if (orderDetails != null) {
                        this._navState.setValue(new PamPurchasedEntitlementNavState.NavigateToChangeDatePark(pamChangeDateParkData, orderDetails));
                    }
                }
                list = modifiableOrder;
            }
            new Result.Success(list);
        } catch (Exception e) {
            oVar.recordHandledException(e);
            new Result.Failure(e);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void onModifyHandlerClicked(ModifyConfigData config, String productId) {
        String parkName;
        o oVar = this.crashHelper;
        try {
            PamPurchasedEntitlementModalScreenContent pamPurchasedEntitlementModalScreenContent = this.screenContent;
            PamPurchasedEntitlementModalNavData pamPurchasedEntitlementModalNavData = null;
            if (pamPurchasedEntitlementModalScreenContent == null) {
                Intrinsics.throwUninitializedPropertyAccessException("screenContent");
                pamPurchasedEntitlementModalScreenContent = null;
            }
            PamModifyCTAData pamModifyCTAData = new PamModifyCTAData(this.halfStackCtaContentModelMapper.map(pamPurchasedEntitlementModalScreenContent.getModify()), config);
            PamPurchasedEntitlementAnalyticsHelper pamPurchasedEntitlementAnalyticsHelper = this.analyticsHelper;
            PamPurchasedEntitlementModalNavData pamPurchasedEntitlementModalNavData2 = this.navData;
            if (pamPurchasedEntitlementModalNavData2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("navData");
                pamPurchasedEntitlementModalNavData2 = null;
            }
            LightningLaneBundleData halfStackBundleData = pamPurchasedEntitlementModalNavData2.getExperienceType().getHalfStackBundleData();
            ModifyState modifyState = halfStackBundleData != null ? halfStackBundleData.getModifyState() : null;
            PamPurchasedEntitlementModalNavData pamPurchasedEntitlementModalNavData3 = this.navData;
            if (pamPurchasedEntitlementModalNavData3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("navData");
            } else {
                pamPurchasedEntitlementModalNavData = pamPurchasedEntitlementModalNavData3;
            }
            LightningLaneBundleData halfStackBundleData2 = pamPurchasedEntitlementModalNavData.getExperienceType().getHalfStackBundleData();
            if (halfStackBundleData2 == null || (parkName = halfStackBundleData2.getParkName()) == null) {
                parkName = "";
            }
            pamPurchasedEntitlementAnalyticsHelper.trackActionModifyCTA(pamModifyCTAData, modifyState, parkName, this.maParkAppConfiguration.getDestinationCode());
            this._navState.setValue(new PamPurchasedEntitlementNavState.NavigateToModifyFlow(pamModifyCTAData, productId));
            new Result.Success(Unit.INSTANCE);
        } catch (Exception e) {
            oVar.recordHandledException(e);
            new Result.Failure(e);
        }
    }

    @NotNull
    public final m0<PamPurchasedEntitlementNavState> getNavState() {
        return this._navState;
    }

    @NotNull
    public final m0<PamPurchasedEntitlementModalScreenState> getScreenState() {
        return this._screenState;
    }

    public final void initialize(@NotNull PamPurchasedEntitlementModalNavData navData) {
        Intrinsics.checkNotNullParameter(navData, "navData");
        this.navData = navData;
        kotlinx.coroutines.i.d(s1.a(this), (CoroutineContext) null, (kotlinx.coroutines.r0) null, new C01551(navData, null), 3, (Object) null);
    }

    public final void navigateToModifyProductFlow(@NotNull PamModifyCTAData data) {
        List<OrderDetails> modifiableOrder;
        String orderId;
        String orderItemId;
        Intrinsics.checkNotNullParameter(data, "data");
        ModifyConfigData config = data.getConfig();
        if (config == null || (modifiableOrder = config.getModifiableOrder()) == null) {
            return;
        }
        if (modifiableOrder.size() > 1) {
            this.pamPurchasedEntitlementModelScreenNavigator.navigateToJamPurchase(modifiableOrder, data.getConfig().getModifyState());
            return;
        }
        OrderDetails orderDetails = (OrderDetails) CollectionsKt.firstOrNull(data.getConfig().getModifiableOrder());
        PamPurchasedEntitlementModelScreenNavigator pamPurchasedEntitlementModelScreenNavigator = this.pamPurchasedEntitlementModelScreenNavigator;
        String str = "";
        if (orderDetails == null || (orderId = orderDetails.getOrderId()) == null) {
            orderId = "";
        }
        if (orderDetails != null && (orderItemId = orderDetails.getOrderItemId()) != null) {
            str = orderItemId;
        }
        pamPurchasedEntitlementModelScreenNavigator.navigateToModBundleProductFlow(orderId, str, data.getConfig().getOnboardedGuestIds());
    }

    public final void navigateToRedeemFlow(@NotNull String redeemPlanId) {
        Intrinsics.checkNotNullParameter(redeemPlanId, "redeemPlanId");
        this.pamPurchasedEntitlementModelScreenNavigator.navigateToPremierRedeemFlow(redeemPlanId);
    }

    public final void navigateToShowPartyModel(@NotNull String titleText, @NotNull String titleAccessibility, @Nullable List<ShowPartyGuests> showPartyGuests) {
        Intrinsics.checkNotNullParameter(titleText, "titleText");
        Intrinsics.checkNotNullParameter(titleAccessibility, "titleAccessibility");
        this.pamPurchasedEntitlementModelScreenNavigator.navigateToShowPartyModel(titleText, titleAccessibility, getStartDate(), showPartyGuests);
    }

    public final void navigateWithDeepLink(@NotNull String deepLink) {
        Intrinsics.checkNotNullParameter(deepLink, "deepLink");
        o oVar = this.crashHelper;
        try {
            String string = Uri.parse(deepLink).buildUpon().build().toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            if (string.length() > 0) {
                this.pamPurchasedEntitlementModelScreenNavigator.navigateWithDeepLink(string);
            }
            new Result.Success(Unit.INSTANCE);
        } catch (Exception e) {
            oVar.recordHandledException(e);
            new Result.Failure(e);
        }
    }

    public final void onHalfStackDismiss() {
        this.analyticsHelper.trackHalfStackDismissAction();
    }
}
