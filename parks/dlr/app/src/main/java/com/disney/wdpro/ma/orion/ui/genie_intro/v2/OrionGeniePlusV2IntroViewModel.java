package com.disney.wdpro.ma.orion.ui.genie_intro.v2;

import androidx.lifecycle.r1;
import androidx.lifecycle.s1;
import com.disney.wdpro.commons.x;
import com.disney.wdpro.ma.orion.cms.dynamicdata.GenieIntroDocument;
import com.disney.wdpro.ma.orion.cms.dynamicdata.genie_intro.OrionGenieIntroScreenContent;
import com.disney.wdpro.ma.orion.cms.dynamicdata.purchase.genie_plus.v2.common_content.OrionCommonScreenContentV2;
import com.disney.wdpro.ma.orion.cms.dynamicdata.v2.genie_intro.OrionGeniePlusIntroScreenContentRepositoryV2;
import com.disney.wdpro.ma.orion.cms.dynamicdata.v2.genie_intro.OrionGeniePlusIntroScreenContentV2;
import com.disney.wdpro.ma.orion.compose.ui.common.warning.usecase.OrionSomethingWentWrongScreenConfig;
import com.disney.wdpro.ma.orion.compose.ui.genieintro.GenieIntroLinkType;
import com.disney.wdpro.ma.orion.compose.ui.genieintro.MAGenieIntroAssetAndParagraph;
import com.disney.wdpro.ma.orion.compose.ui.genieintro.MAGenieIntroDateMenuModel;
import com.disney.wdpro.ma.orion.compose.ui.genieintro.MAGenieIntroDateSelectionSectionModel;
import com.disney.wdpro.ma.orion.compose.ui.genieintro.MAGenieIntroInformationModel;
import com.disney.wdpro.ma.orion.compose.ui.genieintro.MAGenieIntroMenuItemInfoModel;
import com.disney.wdpro.ma.orion.compose.ui.genieintro.MAGenieIntroParagraph;
import com.disney.wdpro.ma.orion.compose.ui.genieintro.MAGenieIntroWarningModel;
import com.disney.wdpro.ma.orion.compose.ui.genieintro.MAGenieIntroWithDateModel;
import com.disney.wdpro.ma.orion.compose.ui.genieintro.MAGenieIntroWithoutDateModel;
import com.disney.wdpro.ma.orion.compose.ui.genieintro.PrimaryCTAStateColors;
import com.disney.wdpro.ma.orion.domain.repositories.genieplus.model.OrionGeniePlusAvailability;
import com.disney.wdpro.ma.orion.domain.repositories.genieplus.model.OrionGeniePlusAvailableDates;
import com.disney.wdpro.ma.orion.domain.usecases.OrionGeniePlusAvailabilityUseCase;
import com.disney.wdpro.ma.orion.domain.usecases.OrionGeniePlusAvailableDatesUseCase;
import com.disney.wdpro.ma.orion.ui.common.analytics.OrionAnalyticsProductType;
import com.disney.wdpro.ma.orion.ui.common.deeplinks.OrionDeepLinkConstants;
import com.disney.wdpro.ma.orion.ui.common.extensions.OrionLocalDateDisplayExtensions;
import com.disney.wdpro.ma.orion.ui.eligible_experiences.navigation.OrionEligibleExperiencesScreenNavigator;
import com.disney.wdpro.ma.orion.ui.experiences.helper.CustomAssetColorHelper;
import com.disney.wdpro.ma.orion.ui.genie_intro.analytics.OrionGenieIntroAnalyticsHelper;
import com.disney.wdpro.ma.orion.ui.genie_intro.v2.navigation.OrionExternalDeepLinkNavigator;
import com.disney.wdpro.ma.orion.ui.genie_intro.v2.navigation.OrionGeniePlusV2IntroNavOutputs;
import com.disney.wdpro.ma.orion.ui.legal.v2.navigation.OrionLegalDetailsScreenV2Navigator;
import com.disney.wdpro.ma.support.assets.MAAssetType;
import com.disney.wdpro.ma.support.core.common.TextWithAccessibility;
import com.disney.wdpro.ma.support.core.configuration.MAParkAppConfiguration;
import com.disney.wdpro.ma.support.core.extensions.TimeExtensionsKt;
import com.disney.wdpro.ma.support.core.result.Result;
import com.disney.wdpro.ma.support.time.DateTimeFormatterPatterns;
import com.disney.wdpro.opp.dine.data.services.order.OppErrorCodes;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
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
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.CallableReference;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.p0;
import kotlinx.coroutines.r0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import zm0.d0;
import zm0.s0;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000æ\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0001\u0018\u00002\u00020\u00012\u00020\u0002:\u0001yBa\b\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\u0006\u0010\u000e\u001a\u00020\r\u0012\u0006\u0010\u0010\u001a\u00020\u000f\u0012\u0006\u0010\u0012\u001a\u00020\u0011\u0012\u0006\u0010\u0014\u001a\u00020\u0013\u0012\u0006\u0010\u0016\u001a\u00020\u0015\u0012\u0006\u0010\u0018\u001a\u00020\u0017¢\u0006\u0004\b\u0019\u0010\u001aJ\u0011\u0010\u001c\u001a\u0004\u0018\u00010\u001bH\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ\u000f\u0010\u001f\u001a\u00020\u001eH\u0002¢\u0006\u0004\b\u001f\u0010 J\u000f\u0010!\u001a\u00020\u001eH\u0002¢\u0006\u0004\b!\u0010 J\u0017\u0010%\u001a\u00020$2\u0006\u0010#\u001a\u00020\"H\u0002¢\u0006\u0004\b%\u0010&J\u0019\u0010(\u001a\u00020\u001e2\b\b\u0002\u0010'\u001a\u00020\"H\u0002¢\u0006\u0004\b(\u0010)J!\u0010-\u001a\u00020,2\u0006\u0010+\u001a\u00020*2\b\b\u0002\u0010'\u001a\u00020\"H\u0002¢\u0006\u0004\b-\u0010.J\u001f\u00102\u001a\u0004\u0018\u0001002\f\u00101\u001a\b\u0012\u0004\u0012\u0002000/H\u0002¢\u0006\u0004\b2\u00103J!\u00105\u001a\u00020\u001e2\u0006\u00104\u001a\u0002002\b\b\u0002\u0010'\u001a\u00020\"H\u0002¢\u0006\u0004\b5\u00106J!\u0010:\u001a\u0004\u0018\u0001092\u0006\u00104\u001a\u0002002\u0006\u00108\u001a\u000207H\u0002¢\u0006\u0004\b:\u0010;J\u0017\u0010?\u001a\u00020>2\u0006\u0010=\u001a\u00020<H\u0002¢\u0006\u0004\b?\u0010@J\u001f\u0010D\u001a\u00020\u001e2\u0006\u0010B\u001a\u00020A2\u0006\u0010C\u001a\u00020>H\u0002¢\u0006\u0004\bD\u0010EJ\u000f\u0010F\u001a\u00020\u001eH\u0002¢\u0006\u0004\bF\u0010 J\u0017\u0010G\u001a\u00020\u001e2\u0006\u0010=\u001a\u00020<H\u0002¢\u0006\u0004\bG\u0010HJ\u0010\u0010I\u001a\u00020\u001eH\u0082@¢\u0006\u0004\bI\u0010JJ\u000f\u0010K\u001a\u00020\u001eH\u0002¢\u0006\u0004\bK\u0010 J\u001f\u0010O\u001a\u00020N2\u0006\u0010M\u001a\u00020L2\u0006\u0010#\u001a\u00020\"H\u0002¢\u0006\u0004\bO\u0010PJ\u0015\u0010S\u001a\u00020\u001e2\u0006\u0010R\u001a\u00020Q¢\u0006\u0004\bS\u0010TJ\r\u0010U\u001a\u00020\u001e¢\u0006\u0004\bU\u0010 J\u0015\u0010W\u001a\u00020\u001e2\u0006\u0010V\u001a\u00020\"¢\u0006\u0004\bW\u0010)R\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010XR\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010YR\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010ZR\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010[R\u0014\u0010\u000e\u001a\u00020\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\\R\u0014\u0010\u0010\u001a\u00020\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010]R\u0014\u0010\u0012\u001a\u00020\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010^R\u0014\u0010\u0014\u001a\u00020\u00138\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010_R\u0014\u0010\u0016\u001a\u00020\u00158\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010`R\u0014\u0010\u0018\u001a\u00020\u00178\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010aR\u001a\u0010d\u001a\b\u0012\u0004\u0012\u00020c0b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bd\u0010eR\u0014\u0010f\u001a\u00020\"8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bf\u0010gR\u0016\u0010h\u001a\u00020\"8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bh\u0010gR\"\u0010R\u001a\u00020Q8\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\bR\u0010i\u001a\u0004\bj\u0010k\"\u0004\bl\u0010TR\u0016\u0010n\u001a\u00020m8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bn\u0010oR\u0016\u0010q\u001a\u00020p8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bq\u0010rR\u0018\u0010s\u001a\u0004\u0018\u00010<8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bs\u0010tR\u0017\u0010x\u001a\b\u0012\u0004\u0012\u00020c0u8F¢\u0006\u0006\u001a\u0004\bv\u0010w¨\u0006z"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/genie_intro/v2/OrionGeniePlusV2IntroViewModel;", "Landroidx/lifecycle/r1;", "Lcom/disney/wdpro/ma/orion/ui/common/extensions/OrionLocalDateDisplayExtensions;", "Lcom/disney/wdpro/commons/x;", "time", "Lcom/disney/wdpro/ma/orion/ui/genie_intro/analytics/OrionGenieIntroAnalyticsHelper;", "analyticsHelper", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/genie_intro/OrionGeniePlusIntroScreenContentRepositoryV2;", "contentRepository", "Lcom/disney/wdpro/ma/orion/ui/genie_intro/v2/navigation/OrionGeniePlusV2IntroNavOutputs;", "introNavOutputs", "Lcom/disney/wdpro/ma/support/core/configuration/MAParkAppConfiguration;", "parkAppConfiguration", "Lcom/disney/wdpro/ma/orion/domain/usecases/OrionGeniePlusAvailableDatesUseCase;", "geniePlusAvailableDatesUseCase", "Lcom/disney/wdpro/ma/orion/domain/usecases/OrionGeniePlusAvailabilityUseCase;", "geniePlusAvailabilityUseCase", "Lcom/disney/wdpro/ma/orion/ui/eligible_experiences/navigation/OrionEligibleExperiencesScreenNavigator;", "eligibleExperiencesScreenNavigator", "Lcom/disney/wdpro/ma/orion/ui/legal/v2/navigation/OrionLegalDetailsScreenV2Navigator;", "legalNavigator", "Lcom/disney/wdpro/ma/orion/ui/experiences/helper/CustomAssetColorHelper;", "peptasiaAssetHelper", "Lcom/disney/wdpro/ma/orion/ui/genie_intro/v2/navigation/OrionExternalDeepLinkNavigator;", "externalDeepLinkNavigator", "<init>", "(Lcom/disney/wdpro/commons/x;Lcom/disney/wdpro/ma/orion/ui/genie_intro/analytics/OrionGenieIntroAnalyticsHelper;Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/genie_intro/OrionGeniePlusIntroScreenContentRepositoryV2;Lcom/disney/wdpro/ma/orion/ui/genie_intro/v2/navigation/OrionGeniePlusV2IntroNavOutputs;Lcom/disney/wdpro/ma/support/core/configuration/MAParkAppConfiguration;Lcom/disney/wdpro/ma/orion/domain/usecases/OrionGeniePlusAvailableDatesUseCase;Lcom/disney/wdpro/ma/orion/domain/usecases/OrionGeniePlusAvailabilityUseCase;Lcom/disney/wdpro/ma/orion/ui/eligible_experiences/navigation/OrionEligibleExperiencesScreenNavigator;Lcom/disney/wdpro/ma/orion/ui/legal/v2/navigation/OrionLegalDetailsScreenV2Navigator;Lcom/disney/wdpro/ma/orion/ui/experiences/helper/CustomAssetColorHelper;Lcom/disney/wdpro/ma/orion/ui/genie_intro/v2/navigation/OrionExternalDeepLinkNavigator;)V", "Lcom/disney/wdpro/ma/orion/compose/ui/common/warning/usecase/OrionSomethingWentWrongScreenConfig;", "getSomethingWentWrongScreenConfig", "()Lcom/disney/wdpro/ma/orion/compose/ui/common/warning/usecase/OrionSomethingWentWrongScreenConfig;", "", "fetchAndDisplayData", "()V", "checkProductAvailability", "", "isMultiProducts", "Lcom/disney/wdpro/ma/orion/ui/genie_intro/v2/OrionGeniePlusV2IntroViewModel$UiState$NonDayPriorState;", "getDisplayItems", "(Z)Lcom/disney/wdpro/ma/orion/ui/genie_intro/v2/OrionGeniePlusV2IntroViewModel$UiState$NonDayPriorState;", "isPullToRefresh", "fetchAvailableDates", "(Z)V", "Lcom/disney/wdpro/ma/orion/domain/repositories/genieplus/model/OrionGeniePlusAvailableDates;", "availableDates", "Lcom/disney/wdpro/ma/orion/ui/genie_intro/v2/OrionGeniePlusV2IntroViewModel$UiState$DayPriorState;", "getDisplayStateWithDates", "(Lcom/disney/wdpro/ma/orion/domain/repositories/genieplus/model/OrionGeniePlusAvailableDates;Z)Lcom/disney/wdpro/ma/orion/ui/genie_intro/v2/OrionGeniePlusV2IntroViewModel$UiState$DayPriorState;", "", "Lcom/disney/wdpro/ma/orion/compose/ui/genieintro/MAGenieIntroMenuItemInfoModel;", "dates", "getDefaultDateMenuItemToSelect", "(Ljava/util/List;)Lcom/disney/wdpro/ma/orion/compose/ui/genieintro/MAGenieIntroMenuItemInfoModel;", "itemToSelect", "onMenuSelectionChanged", "(Lcom/disney/wdpro/ma/orion/compose/ui/genieintro/MAGenieIntroMenuItemInfoModel;Z)V", "Lcom/disney/wdpro/ma/orion/domain/repositories/genieplus/model/OrionGeniePlusAvailability;", "availabilityData", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/genie_intro/OrionGeniePlusIntroScreenContentV2$OrionGeniePlusUnavailableReasonContent;", "getUnavailableReason", "(Lcom/disney/wdpro/ma/orion/compose/ui/genieintro/MAGenieIntroMenuItemInfoModel;Lcom/disney/wdpro/ma/orion/domain/repositories/genieplus/model/OrionGeniePlusAvailability;)Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/genie_intro/OrionGeniePlusIntroScreenContentV2$OrionGeniePlusUnavailableReasonContent;", "Ljava/time/LocalDate;", "date", "", "getDisplayDate", "(Ljava/time/LocalDate;)Ljava/lang/String;", "Lcom/disney/wdpro/ma/orion/compose/ui/genieintro/GenieIntroLinkType;", "linkType", "deeplinkId", "onLinkAction", "(Lcom/disney/wdpro/ma/orion/compose/ui/genieintro/GenieIntroLinkType;Ljava/lang/String;)V", "onContinueCtaClicked", "onDateSelectionConfirmed", "(Ljava/time/LocalDate;)V", "emitLoading", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "trackActionSeeEligibleExp", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/genie_intro/OrionGenieIntroScreenContent$OrionParagraphWithHeaderAndLink;", "cmsParagraph", "Lcom/disney/wdpro/ma/orion/compose/ui/genieintro/MAGenieIntroParagraph;", "cmsParagraphToUiModel", "(Lcom/disney/wdpro/ma/orion/cms/dynamicdata/genie_intro/OrionGenieIntroScreenContent$OrionParagraphWithHeaderAndLink;Z)Lcom/disney/wdpro/ma/orion/compose/ui/genieintro/MAGenieIntroParagraph;", "Lcom/disney/wdpro/ma/orion/ui/genie_intro/v2/OrionGeniePlusV2IntroFragment$GenieIntroV2WithDateSelectionConfig;", "config", "init", "(Lcom/disney/wdpro/ma/orion/ui/genie_intro/v2/OrionGeniePlusV2IntroFragment$GenieIntroV2WithDateSelectionConfig;)V", "refresh", "collapsed", "trackActionLearnAboutGeniePlus", "Lcom/disney/wdpro/commons/x;", "Lcom/disney/wdpro/ma/orion/ui/genie_intro/analytics/OrionGenieIntroAnalyticsHelper;", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/genie_intro/OrionGeniePlusIntroScreenContentRepositoryV2;", "Lcom/disney/wdpro/ma/orion/ui/genie_intro/v2/navigation/OrionGeniePlusV2IntroNavOutputs;", "Lcom/disney/wdpro/ma/orion/domain/usecases/OrionGeniePlusAvailableDatesUseCase;", "Lcom/disney/wdpro/ma/orion/domain/usecases/OrionGeniePlusAvailabilityUseCase;", "Lcom/disney/wdpro/ma/orion/ui/eligible_experiences/navigation/OrionEligibleExperiencesScreenNavigator;", "Lcom/disney/wdpro/ma/orion/ui/legal/v2/navigation/OrionLegalDetailsScreenV2Navigator;", "Lcom/disney/wdpro/ma/orion/ui/experiences/helper/CustomAssetColorHelper;", "Lcom/disney/wdpro/ma/orion/ui/genie_intro/v2/navigation/OrionExternalDeepLinkNavigator;", "Lzm0/d0;", "Lcom/disney/wdpro/ma/orion/ui/genie_intro/v2/OrionGeniePlusV2IntroViewModel$UiState;", "_uiState", "Lzm0/d0;", "isDLR", "Z", "isDayPrior", "Lcom/disney/wdpro/ma/orion/ui/genie_intro/v2/OrionGeniePlusV2IntroFragment$GenieIntroV2WithDateSelectionConfig;", "getConfig", "()Lcom/disney/wdpro/ma/orion/ui/genie_intro/v2/OrionGeniePlusV2IntroFragment$GenieIntroV2WithDateSelectionConfig;", "setConfig", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/genie_intro/OrionGeniePlusIntroScreenContentV2;", "screenContent", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/genie_intro/OrionGeniePlusIntroScreenContentV2;", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "screenTitle", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", OrionDeepLinkConstants.DATE_TO_SELECT_KEY, "Ljava/time/LocalDate;", "Lkotlinx/coroutines/flow/StateFlow;", "getUiStateFlow", "()Lkotlinx/coroutines/flow/StateFlow;", "uiStateFlow", "UiState", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nOrionGeniePlusV2IntroViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OrionGeniePlusV2IntroViewModel.kt\ncom/disney/wdpro/ma/orion/ui/genie_intro/v2/OrionGeniePlusV2IntroViewModel\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,615:1\n1563#2:616\n1634#2,3:617\n1878#2,3:620\n1563#2:623\n1634#2,3:624\n295#2,2:627\n1#3:629\n*S KotlinDebug\n*F\n+ 1 OrionGeniePlusV2IntroViewModel.kt\ncom/disney/wdpro/ma/orion/ui/genie_intro/v2/OrionGeniePlusV2IntroViewModel\n*L\n219#1:616\n219#1:617,3\n302#1:620,3\n342#1:623\n342#1:624,3\n400#1:627,2\n*E\n"})
public final class OrionGeniePlusV2IntroViewModel extends r1 implements OrionLocalDateDisplayExtensions {
    public static final int $stable = 8;

    @NotNull
    private final d0<UiState> _uiState;

    @NotNull
    private final OrionGenieIntroAnalyticsHelper analyticsHelper;
    public OrionGeniePlusV2IntroFragment.GenieIntroV2WithDateSelectionConfig config;

    @NotNull
    private final OrionGeniePlusIntroScreenContentRepositoryV2 contentRepository;

    @Nullable
    private LocalDate dateToSelect;

    @NotNull
    private final OrionEligibleExperiencesScreenNavigator eligibleExperiencesScreenNavigator;

    @NotNull
    private final OrionExternalDeepLinkNavigator externalDeepLinkNavigator;

    @NotNull
    private final OrionGeniePlusAvailabilityUseCase geniePlusAvailabilityUseCase;

    @NotNull
    private final OrionGeniePlusAvailableDatesUseCase geniePlusAvailableDatesUseCase;

    @NotNull
    private final OrionGeniePlusV2IntroNavOutputs introNavOutputs;
    private final boolean isDLR;
    private boolean isDayPrior;

    @NotNull
    private final OrionLegalDetailsScreenV2Navigator legalNavigator;

    @NotNull
    private final CustomAssetColorHelper peptasiaAssetHelper;
    private OrionGeniePlusIntroScreenContentV2 screenContent;

    @NotNull
    private TextWithAccessibility screenTitle;

    @NotNull
    private final x time;

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0006\u0004\u0005\u0006\u0007\b\tB\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0006\n\u000b\f\r\u000e\u000f¨\u0006\u0010"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/genie_intro/v2/OrionGeniePlusV2IntroViewModel$UiState;", "", "<init>", "()V", "Loading", "ScreenContentReceived", "DayPriorState", "NonDayPriorState", "Failure", "NoContentRetrieved", "Lcom/disney/wdpro/ma/orion/ui/genie_intro/v2/OrionGeniePlusV2IntroViewModel$UiState$DayPriorState;", "Lcom/disney/wdpro/ma/orion/ui/genie_intro/v2/OrionGeniePlusV2IntroViewModel$UiState$Failure;", "Lcom/disney/wdpro/ma/orion/ui/genie_intro/v2/OrionGeniePlusV2IntroViewModel$UiState$Loading;", "Lcom/disney/wdpro/ma/orion/ui/genie_intro/v2/OrionGeniePlusV2IntroViewModel$UiState$NoContentRetrieved;", "Lcom/disney/wdpro/ma/orion/ui/genie_intro/v2/OrionGeniePlusV2IntroViewModel$UiState$NonDayPriorState;", "Lcom/disney/wdpro/ma/orion/ui/genie_intro/v2/OrionGeniePlusV2IntroViewModel$UiState$ScreenContentReceived;", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static abstract class UiState {
        public static final int $stable = 0;

        @Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t¢\u0006\u0004\b\u000b\u0010\fJ\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0016\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0007HÆ\u0003J\u000f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\n0\tHÆ\u0003J9\u0010\u0019\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\tHÆ\u0001J\u0013\u0010\u001a\u001a\u00020\u001b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001dHÖ\u0003J\t\u0010\u001e\u001a\u00020\u001fHÖ\u0001J\t\u0010 \u001a\u00020!HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0017\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014¨\u0006\""}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/genie_intro/v2/OrionGeniePlusV2IntroViewModel$UiState$Failure;", "Lcom/disney/wdpro/ma/orion/ui/genie_intro/v2/OrionGeniePlusV2IntroViewModel$UiState;", "screenTitle", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "config", "Lcom/disney/wdpro/ma/orion/compose/ui/common/warning/usecase/OrionSomethingWentWrongScreenConfig;", "throwable", "", "retryHandler", "Lkotlin/Function0;", "", "<init>", "(Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/orion/compose/ui/common/warning/usecase/OrionSomethingWentWrongScreenConfig;Ljava/lang/Throwable;Lkotlin/jvm/functions/Function0;)V", "getScreenTitle", "()Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "getConfig", "()Lcom/disney/wdpro/ma/orion/compose/ui/common/warning/usecase/OrionSomethingWentWrongScreenConfig;", "getThrowable", "()Ljava/lang/Throwable;", "getRetryHandler", "()Lkotlin/jvm/functions/Function0;", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class Failure extends UiState {
            public static final int $stable = 8;

            @Nullable
            private final OrionSomethingWentWrongScreenConfig config;

            @NotNull
            private final Function0<Unit> retryHandler;

            @NotNull
            private final TextWithAccessibility screenTitle;

            @NotNull
            private final Throwable throwable;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public Failure(@NotNull TextWithAccessibility textWithAccessibility, @Nullable OrionSomethingWentWrongScreenConfig orionSomethingWentWrongScreenConfig, @NotNull Throwable th, @NotNull Function0<Unit> function0) {
                super(null);
                Intrinsics.checkNotNullParameter(textWithAccessibility, "screenTitle");
                Intrinsics.checkNotNullParameter(th, "throwable");
                Intrinsics.checkNotNullParameter(function0, "retryHandler");
                this.screenTitle = textWithAccessibility;
                this.config = orionSomethingWentWrongScreenConfig;
                this.throwable = th;
                this.retryHandler = function0;
            }

            /* JADX WARN: Multi-variable type inference failed */
            public static /* synthetic */ Failure copy$default(Failure failure, TextWithAccessibility textWithAccessibility, OrionSomethingWentWrongScreenConfig orionSomethingWentWrongScreenConfig, Throwable th, Function0 function0, int i, Object obj) {
                if ((i & 1) != 0) {
                    textWithAccessibility = failure.screenTitle;
                }
                if ((i & 2) != 0) {
                    orionSomethingWentWrongScreenConfig = failure.config;
                }
                if ((i & 4) != 0) {
                    th = failure.throwable;
                }
                if ((i & 8) != 0) {
                    function0 = failure.retryHandler;
                }
                return failure.copy(textWithAccessibility, orionSomethingWentWrongScreenConfig, th, function0);
            }

            @NotNull
            /* JADX INFO: renamed from: component1, reason: from getter */
            public final TextWithAccessibility getScreenTitle() {
                return this.screenTitle;
            }

            @Nullable
            /* JADX INFO: renamed from: component2, reason: from getter */
            public final OrionSomethingWentWrongScreenConfig getConfig() {
                return this.config;
            }

            @NotNull
            /* JADX INFO: renamed from: component3, reason: from getter */
            public final Throwable getThrowable() {
                return this.throwable;
            }

            @NotNull
            public final Function0<Unit> component4() {
                return this.retryHandler;
            }

            @NotNull
            public final Failure copy(@NotNull TextWithAccessibility screenTitle, @Nullable OrionSomethingWentWrongScreenConfig config, @NotNull Throwable throwable, @NotNull Function0<Unit> retryHandler) {
                Intrinsics.checkNotNullParameter(screenTitle, "screenTitle");
                Intrinsics.checkNotNullParameter(throwable, "throwable");
                Intrinsics.checkNotNullParameter(retryHandler, "retryHandler");
                return new Failure(screenTitle, config, throwable, retryHandler);
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof Failure)) {
                    return false;
                }
                Failure failure = (Failure) other;
                return Intrinsics.areEqual(this.screenTitle, failure.screenTitle) && Intrinsics.areEqual(this.config, failure.config) && Intrinsics.areEqual(this.throwable, failure.throwable) && Intrinsics.areEqual(this.retryHandler, failure.retryHandler);
            }

            @Nullable
            public final OrionSomethingWentWrongScreenConfig getConfig() {
                return this.config;
            }

            @NotNull
            public final Function0<Unit> getRetryHandler() {
                return this.retryHandler;
            }

            @NotNull
            public final TextWithAccessibility getScreenTitle() {
                return this.screenTitle;
            }

            @NotNull
            public final Throwable getThrowable() {
                return this.throwable;
            }

            public int hashCode() {
                int iHashCode = this.screenTitle.hashCode() * 31;
                OrionSomethingWentWrongScreenConfig orionSomethingWentWrongScreenConfig = this.config;
                return ((((iHashCode + (orionSomethingWentWrongScreenConfig == null ? 0 : orionSomethingWentWrongScreenConfig.hashCode())) * 31) + this.throwable.hashCode()) * 31) + this.retryHandler.hashCode();
            }

            @NotNull
            public String toString() {
                return "Failure(screenTitle=" + this.screenTitle + ", config=" + this.config + ", throwable=" + this.throwable + ", retryHandler=" + this.retryHandler + ")";
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/genie_intro/v2/OrionGeniePlusV2IntroViewModel$UiState$NoContentRetrieved;", "Lcom/disney/wdpro/ma/orion/ui/genie_intro/v2/OrionGeniePlusV2IntroViewModel$UiState;", "<init>", "()V", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class NoContentRetrieved extends UiState {
            public static final int $stable = 0;

            @NotNull
            public static final NoContentRetrieved INSTANCE = new NoContentRetrieved();

            private NoContentRetrieved() {
                super(null);
            }
        }

        @Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0005HÆ\u0003J\u000f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\b0\u0007HÆ\u0003J-\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007HÆ\u0001J\u0013\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0018HÖ\u0003J\t\u0010\u0019\u001a\u00020\u001aHÖ\u0001J\t\u0010\u001b\u001a\u00020\u001cHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0017\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u001d"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/genie_intro/v2/OrionGeniePlusV2IntroViewModel$UiState$NonDayPriorState;", "Lcom/disney/wdpro/ma/orion/ui/genie_intro/v2/OrionGeniePlusV2IntroViewModel$UiState;", "screenTitle", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "model", "Lcom/disney/wdpro/ma/orion/compose/ui/genieintro/MAGenieIntroWithoutDateModel;", "ctaClickListener", "Lkotlin/Function0;", "", "<init>", "(Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/orion/compose/ui/genieintro/MAGenieIntroWithoutDateModel;Lkotlin/jvm/functions/Function0;)V", "getScreenTitle", "()Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "getModel", "()Lcom/disney/wdpro/ma/orion/compose/ui/genieintro/MAGenieIntroWithoutDateModel;", "getCtaClickListener", "()Lkotlin/jvm/functions/Function0;", "component1", "component2", "component3", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class NonDayPriorState extends UiState {
            public static final int $stable = 8;

            @NotNull
            private final Function0<Unit> ctaClickListener;

            @NotNull
            private final MAGenieIntroWithoutDateModel model;

            @NotNull
            private final TextWithAccessibility screenTitle;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public NonDayPriorState(@NotNull TextWithAccessibility textWithAccessibility, @NotNull MAGenieIntroWithoutDateModel mAGenieIntroWithoutDateModel, @NotNull Function0<Unit> function0) {
                super(null);
                Intrinsics.checkNotNullParameter(textWithAccessibility, "screenTitle");
                Intrinsics.checkNotNullParameter(mAGenieIntroWithoutDateModel, "model");
                Intrinsics.checkNotNullParameter(function0, "ctaClickListener");
                this.screenTitle = textWithAccessibility;
                this.model = mAGenieIntroWithoutDateModel;
                this.ctaClickListener = function0;
            }

            /* JADX WARN: Multi-variable type inference failed */
            public static /* synthetic */ NonDayPriorState copy$default(NonDayPriorState nonDayPriorState, TextWithAccessibility textWithAccessibility, MAGenieIntroWithoutDateModel mAGenieIntroWithoutDateModel, Function0 function0, int i, Object obj) {
                if ((i & 1) != 0) {
                    textWithAccessibility = nonDayPriorState.screenTitle;
                }
                if ((i & 2) != 0) {
                    mAGenieIntroWithoutDateModel = nonDayPriorState.model;
                }
                if ((i & 4) != 0) {
                    function0 = nonDayPriorState.ctaClickListener;
                }
                return nonDayPriorState.copy(textWithAccessibility, mAGenieIntroWithoutDateModel, function0);
            }

            @NotNull
            /* JADX INFO: renamed from: component1, reason: from getter */
            public final TextWithAccessibility getScreenTitle() {
                return this.screenTitle;
            }

            @NotNull
            /* JADX INFO: renamed from: component2, reason: from getter */
            public final MAGenieIntroWithoutDateModel getModel() {
                return this.model;
            }

            @NotNull
            public final Function0<Unit> component3() {
                return this.ctaClickListener;
            }

            @NotNull
            public final NonDayPriorState copy(@NotNull TextWithAccessibility screenTitle, @NotNull MAGenieIntroWithoutDateModel model, @NotNull Function0<Unit> ctaClickListener) {
                Intrinsics.checkNotNullParameter(screenTitle, "screenTitle");
                Intrinsics.checkNotNullParameter(model, "model");
                Intrinsics.checkNotNullParameter(ctaClickListener, "ctaClickListener");
                return new NonDayPriorState(screenTitle, model, ctaClickListener);
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof NonDayPriorState)) {
                    return false;
                }
                NonDayPriorState nonDayPriorState = (NonDayPriorState) other;
                return Intrinsics.areEqual(this.screenTitle, nonDayPriorState.screenTitle) && Intrinsics.areEqual(this.model, nonDayPriorState.model) && Intrinsics.areEqual(this.ctaClickListener, nonDayPriorState.ctaClickListener);
            }

            @NotNull
            public final Function0<Unit> getCtaClickListener() {
                return this.ctaClickListener;
            }

            @NotNull
            public final MAGenieIntroWithoutDateModel getModel() {
                return this.model;
            }

            @NotNull
            public final TextWithAccessibility getScreenTitle() {
                return this.screenTitle;
            }

            public int hashCode() {
                return (((this.screenTitle.hashCode() * 31) + this.model.hashCode()) * 31) + this.ctaClickListener.hashCode();
            }

            @NotNull
            public String toString() {
                return "NonDayPriorState(screenTitle=" + this.screenTitle + ", model=" + this.model + ", ctaClickListener=" + this.ctaClickListener + ")";
            }
        }

        @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/genie_intro/v2/OrionGeniePlusV2IntroViewModel$UiState$ScreenContentReceived;", "Lcom/disney/wdpro/ma/orion/ui/genie_intro/v2/OrionGeniePlusV2IntroViewModel$UiState;", "screenTitle", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "<init>", "(Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;)V", "getScreenTitle", "()Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class ScreenContentReceived extends UiState {
            public static final int $stable = 8;

            @NotNull
            private final TextWithAccessibility screenTitle;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public ScreenContentReceived(@NotNull TextWithAccessibility textWithAccessibility) {
                super(null);
                Intrinsics.checkNotNullParameter(textWithAccessibility, "screenTitle");
                this.screenTitle = textWithAccessibility;
            }

            public static /* synthetic */ ScreenContentReceived copy$default(ScreenContentReceived screenContentReceived, TextWithAccessibility textWithAccessibility, int i, Object obj) {
                if ((i & 1) != 0) {
                    textWithAccessibility = screenContentReceived.screenTitle;
                }
                return screenContentReceived.copy(textWithAccessibility);
            }

            @NotNull
            /* JADX INFO: renamed from: component1, reason: from getter */
            public final TextWithAccessibility getScreenTitle() {
                return this.screenTitle;
            }

            @NotNull
            public final ScreenContentReceived copy(@NotNull TextWithAccessibility screenTitle) {
                Intrinsics.checkNotNullParameter(screenTitle, "screenTitle");
                return new ScreenContentReceived(screenTitle);
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof ScreenContentReceived) && Intrinsics.areEqual(this.screenTitle, ((ScreenContentReceived) other).screenTitle);
            }

            @NotNull
            public final TextWithAccessibility getScreenTitle() {
                return this.screenTitle;
            }

            public int hashCode() {
                return this.screenTitle.hashCode();
            }

            @NotNull
            public String toString() {
                return "ScreenContentReceived(screenTitle=" + this.screenTitle + ")";
            }
        }

        public /* synthetic */ UiState(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private UiState() {
        }

        @Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0010\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B5\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00030\u0005\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\b\b\u0002\u0010\t\u001a\u00020\n¢\u0006\u0004\b\u000b\u0010\fJ\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\u0015\u0010\u0015\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00030\u0005HÆ\u0003J\t\u0010\u0016\u001a\u00020\bHÆ\u0003J\t\u0010\u0017\u001a\u00020\nHÆ\u0003J=\u0010\u0018\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u0014\b\u0002\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00030\u00052\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\nHÆ\u0001J\u0013\u0010\u0019\u001a\u00020\n2\b\u0010\u001a\u001a\u0004\u0018\u00010\u001bHÖ\u0003J\t\u0010\u001c\u001a\u00020\u001dHÖ\u0001J\t\u0010\u001e\u001a\u00020\u0006HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u001d\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00030\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\u0013¨\u0006\u001f"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/genie_intro/v2/OrionGeniePlusV2IntroViewModel$UiState$DayPriorState;", "Lcom/disney/wdpro/ma/orion/ui/genie_intro/v2/OrionGeniePlusV2IntroViewModel$UiState;", "screenTitle", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "ptrStates", "", "", "model", "Lcom/disney/wdpro/ma/orion/compose/ui/genieintro/MAGenieIntroWithDateModel;", "isRefreshing", "", "<init>", "(Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Ljava/util/Map;Lcom/disney/wdpro/ma/orion/compose/ui/genieintro/MAGenieIntroWithDateModel;Z)V", "getScreenTitle", "()Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "getPtrStates", "()Ljava/util/Map;", "getModel", "()Lcom/disney/wdpro/ma/orion/compose/ui/genieintro/MAGenieIntroWithDateModel;", "()Z", "component1", "component2", "component3", "component4", "copy", "equals", "other", "", "hashCode", "", "toString", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class DayPriorState extends UiState {
            public static final int $stable = 8;
            private final boolean isRefreshing;

            @NotNull
            private final MAGenieIntroWithDateModel model;

            @NotNull
            private final Map<String, TextWithAccessibility> ptrStates;

            @NotNull
            private final TextWithAccessibility screenTitle;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public DayPriorState(@NotNull TextWithAccessibility textWithAccessibility, @NotNull Map<String, TextWithAccessibility> map, @NotNull MAGenieIntroWithDateModel mAGenieIntroWithDateModel, boolean z) {
                super(null);
                Intrinsics.checkNotNullParameter(textWithAccessibility, "screenTitle");
                Intrinsics.checkNotNullParameter(map, "ptrStates");
                Intrinsics.checkNotNullParameter(mAGenieIntroWithDateModel, "model");
                this.screenTitle = textWithAccessibility;
                this.ptrStates = map;
                this.model = mAGenieIntroWithDateModel;
                this.isRefreshing = z;
            }

            /* JADX WARN: Multi-variable type inference failed */
            public static /* synthetic */ DayPriorState copy$default(DayPriorState dayPriorState, TextWithAccessibility textWithAccessibility, Map map, MAGenieIntroWithDateModel mAGenieIntroWithDateModel, boolean z, int i, Object obj) {
                if ((i & 1) != 0) {
                    textWithAccessibility = dayPriorState.screenTitle;
                }
                if ((i & 2) != 0) {
                    map = dayPriorState.ptrStates;
                }
                if ((i & 4) != 0) {
                    mAGenieIntroWithDateModel = dayPriorState.model;
                }
                if ((i & 8) != 0) {
                    z = dayPriorState.isRefreshing;
                }
                return dayPriorState.copy(textWithAccessibility, map, mAGenieIntroWithDateModel, z);
            }

            @NotNull
            /* JADX INFO: renamed from: component1, reason: from getter */
            public final TextWithAccessibility getScreenTitle() {
                return this.screenTitle;
            }

            @NotNull
            public final Map<String, TextWithAccessibility> component2() {
                return this.ptrStates;
            }

            @NotNull
            /* JADX INFO: renamed from: component3, reason: from getter */
            public final MAGenieIntroWithDateModel getModel() {
                return this.model;
            }

            /* JADX INFO: renamed from: component4, reason: from getter */
            public final boolean getIsRefreshing() {
                return this.isRefreshing;
            }

            @NotNull
            public final DayPriorState copy(@NotNull TextWithAccessibility screenTitle, @NotNull Map<String, TextWithAccessibility> ptrStates, @NotNull MAGenieIntroWithDateModel model, boolean isRefreshing) {
                Intrinsics.checkNotNullParameter(screenTitle, "screenTitle");
                Intrinsics.checkNotNullParameter(ptrStates, "ptrStates");
                Intrinsics.checkNotNullParameter(model, "model");
                return new DayPriorState(screenTitle, ptrStates, model, isRefreshing);
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof DayPriorState)) {
                    return false;
                }
                DayPriorState dayPriorState = (DayPriorState) other;
                return Intrinsics.areEqual(this.screenTitle, dayPriorState.screenTitle) && Intrinsics.areEqual(this.ptrStates, dayPriorState.ptrStates) && Intrinsics.areEqual(this.model, dayPriorState.model) && this.isRefreshing == dayPriorState.isRefreshing;
            }

            @NotNull
            public final MAGenieIntroWithDateModel getModel() {
                return this.model;
            }

            @NotNull
            public final Map<String, TextWithAccessibility> getPtrStates() {
                return this.ptrStates;
            }

            @NotNull
            public final TextWithAccessibility getScreenTitle() {
                return this.screenTitle;
            }

            public int hashCode() {
                return (((((this.screenTitle.hashCode() * 31) + this.ptrStates.hashCode()) * 31) + this.model.hashCode()) * 31) + Boolean.hashCode(this.isRefreshing);
            }

            public final boolean isRefreshing() {
                return this.isRefreshing;
            }

            @NotNull
            public String toString() {
                return "DayPriorState(screenTitle=" + this.screenTitle + ", ptrStates=" + this.ptrStates + ", model=" + this.model + ", isRefreshing=" + this.isRefreshing + ")";
            }

            public /* synthetic */ DayPriorState(TextWithAccessibility textWithAccessibility, Map map, MAGenieIntroWithDateModel mAGenieIntroWithDateModel, boolean z, int i, DefaultConstructorMarker defaultConstructorMarker) {
                this(textWithAccessibility, map, mAGenieIntroWithDateModel, (i & 8) != 0 ? false : z);
            }
        }

        @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010\u0014\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0002\u0010\u000fJ:\u0010\u0015\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÆ\u0001¢\u0006\u0002\u0010\u0016J\u0013\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u001aHÖ\u0003J\t\u0010\u001b\u001a\u00020\u001cHÖ\u0001J\t\u0010\u001d\u001a\u00020\u001eHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000bR\u0015\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\n\n\u0002\u0010\u0010\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001f"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/genie_intro/v2/OrionGeniePlusV2IntroViewModel$UiState$Loading;", "Lcom/disney/wdpro/ma/orion/ui/genie_intro/v2/OrionGeniePlusV2IntroViewModel$UiState;", "screenTitle", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "loaderText", "elapsedLoaderText", "elapsedThresholdSeconds", "", "<init>", "(Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Ljava/lang/Long;)V", "getScreenTitle", "()Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "getLoaderText", "getElapsedLoaderText", "getElapsedThresholdSeconds", "()Ljava/lang/Long;", "Ljava/lang/Long;", "component1", "component2", "component3", "component4", "copy", "(Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Ljava/lang/Long;)Lcom/disney/wdpro/ma/orion/ui/genie_intro/v2/OrionGeniePlusV2IntroViewModel$UiState$Loading;", "equals", "", "other", "", "hashCode", "", "toString", "", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class Loading extends UiState {
            public static final int $stable = 8;

            @Nullable
            private final TextWithAccessibility elapsedLoaderText;

            @Nullable
            private final Long elapsedThresholdSeconds;

            @NotNull
            private final TextWithAccessibility loaderText;

            @NotNull
            private final TextWithAccessibility screenTitle;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public Loading(@NotNull TextWithAccessibility textWithAccessibility, @NotNull TextWithAccessibility textWithAccessibility2, @Nullable TextWithAccessibility textWithAccessibility3, @Nullable Long l) {
                super(null);
                Intrinsics.checkNotNullParameter(textWithAccessibility, "screenTitle");
                Intrinsics.checkNotNullParameter(textWithAccessibility2, "loaderText");
                this.screenTitle = textWithAccessibility;
                this.loaderText = textWithAccessibility2;
                this.elapsedLoaderText = textWithAccessibility3;
                this.elapsedThresholdSeconds = l;
            }

            public static /* synthetic */ Loading copy$default(Loading loading, TextWithAccessibility textWithAccessibility, TextWithAccessibility textWithAccessibility2, TextWithAccessibility textWithAccessibility3, Long l, int i, Object obj) {
                if ((i & 1) != 0) {
                    textWithAccessibility = loading.screenTitle;
                }
                if ((i & 2) != 0) {
                    textWithAccessibility2 = loading.loaderText;
                }
                if ((i & 4) != 0) {
                    textWithAccessibility3 = loading.elapsedLoaderText;
                }
                if ((i & 8) != 0) {
                    l = loading.elapsedThresholdSeconds;
                }
                return loading.copy(textWithAccessibility, textWithAccessibility2, textWithAccessibility3, l);
            }

            @NotNull
            /* JADX INFO: renamed from: component1, reason: from getter */
            public final TextWithAccessibility getScreenTitle() {
                return this.screenTitle;
            }

            @NotNull
            /* JADX INFO: renamed from: component2, reason: from getter */
            public final TextWithAccessibility getLoaderText() {
                return this.loaderText;
            }

            @Nullable
            /* JADX INFO: renamed from: component3, reason: from getter */
            public final TextWithAccessibility getElapsedLoaderText() {
                return this.elapsedLoaderText;
            }

            @Nullable
            /* JADX INFO: renamed from: component4, reason: from getter */
            public final Long getElapsedThresholdSeconds() {
                return this.elapsedThresholdSeconds;
            }

            @NotNull
            public final Loading copy(@NotNull TextWithAccessibility screenTitle, @NotNull TextWithAccessibility loaderText, @Nullable TextWithAccessibility elapsedLoaderText, @Nullable Long elapsedThresholdSeconds) {
                Intrinsics.checkNotNullParameter(screenTitle, "screenTitle");
                Intrinsics.checkNotNullParameter(loaderText, "loaderText");
                return new Loading(screenTitle, loaderText, elapsedLoaderText, elapsedThresholdSeconds);
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof Loading)) {
                    return false;
                }
                Loading loading = (Loading) other;
                return Intrinsics.areEqual(this.screenTitle, loading.screenTitle) && Intrinsics.areEqual(this.loaderText, loading.loaderText) && Intrinsics.areEqual(this.elapsedLoaderText, loading.elapsedLoaderText) && Intrinsics.areEqual(this.elapsedThresholdSeconds, loading.elapsedThresholdSeconds);
            }

            @Nullable
            public final TextWithAccessibility getElapsedLoaderText() {
                return this.elapsedLoaderText;
            }

            @Nullable
            public final Long getElapsedThresholdSeconds() {
                return this.elapsedThresholdSeconds;
            }

            @NotNull
            public final TextWithAccessibility getLoaderText() {
                return this.loaderText;
            }

            @NotNull
            public final TextWithAccessibility getScreenTitle() {
                return this.screenTitle;
            }

            public int hashCode() {
                int iHashCode = ((this.screenTitle.hashCode() * 31) + this.loaderText.hashCode()) * 31;
                TextWithAccessibility textWithAccessibility = this.elapsedLoaderText;
                int iHashCode2 = (iHashCode + (textWithAccessibility == null ? 0 : textWithAccessibility.hashCode())) * 31;
                Long l = this.elapsedThresholdSeconds;
                return iHashCode2 + (l != null ? l.hashCode() : 0);
            }

            @NotNull
            public String toString() {
                return "Loading(screenTitle=" + this.screenTitle + ", loaderText=" + this.loaderText + ", elapsedLoaderText=" + this.elapsedLoaderText + ", elapsedThresholdSeconds=" + this.elapsedThresholdSeconds + ")";
            }

            public /* synthetic */ Loading(TextWithAccessibility textWithAccessibility, TextWithAccessibility textWithAccessibility2, TextWithAccessibility textWithAccessibility3, Long l, int i, DefaultConstructorMarker defaultConstructorMarker) {
                this(textWithAccessibility, textWithAccessibility2, (i & 4) != 0 ? null : textWithAccessibility3, (i & 8) != 0 ? null : l);
            }
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.ma.orion.ui.genie_intro.v2.OrionGeniePlusV2IntroViewModel$checkProductAvailability$1, reason: invalid class name */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.ma.orion.ui.genie_intro.v2.OrionGeniePlusV2IntroViewModel$checkProductAvailability$1", f = "OrionGeniePlusV2IntroViewModel.kt", i = {1}, l = {192, OppErrorCodes.DISNEY_ERR_CODE_REQUEST_FAILED}, m = "invokeSuspend", n = {"uiState"}, s = {"L$0"}, v = 1)
    static final class AnonymousClass1 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        Object L$0;
        int label;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return OrionGeniePlusV2IntroViewModel.this.new AnonymousClass1(continuation);
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
        /* JADX WARN: Code restructure failed: missing block: B:24:0x0091, code lost:
        
            if (r1.emit(r7, r6) == r0) goto L25;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) throws NoWhenBranchMatchedException {
            Object failure;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            OrionGeniePlusIntroScreenContentV2 orionGeniePlusIntroScreenContentV2 = null;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                OrionGeniePlusAvailabilityUseCase orionGeniePlusAvailabilityUseCase = OrionGeniePlusV2IntroViewModel.this.geniePlusAvailabilityUseCase;
                this.label = 1;
                obj = orionGeniePlusAvailabilityUseCase.invoke((LocalDate) null, (String) null, this);
                if (obj != coroutine_suspended) {
                }
                return coroutine_suspended;
            }
            if (i == 1) {
                ResultKt.throwOnFailure(obj);
            } else {
                if (i != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
            Result.Success success = (Result) obj;
            if (success instanceof Result.Success) {
                failure = OrionGeniePlusV2IntroViewModel.this.getDisplayItems(((OrionGeniePlusAvailability) success.getData()).isMultiProducts());
            } else {
                if (!(success instanceof Result.Failure)) {
                    throw new NoWhenBranchMatchedException();
                }
                OrionGeniePlusIntroScreenContentV2 orionGeniePlusIntroScreenContentV3 = OrionGeniePlusV2IntroViewModel.this.screenContent;
                if (orionGeniePlusIntroScreenContentV3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("screenContent");
                } else {
                    orionGeniePlusIntroScreenContentV2 = orionGeniePlusIntroScreenContentV3;
                }
                failure = new UiState.Failure(orionGeniePlusIntroScreenContentV2.getScreenTitle(), OrionGeniePlusV2IntroViewModel.this.getSomethingWentWrongScreenConfig(), ((Result.Failure) success).getException(), new OrionGeniePlusV2IntroViewModel$checkProductAvailability$1$uiState$1(OrionGeniePlusV2IntroViewModel.this));
            }
            d0 d0Var = OrionGeniePlusV2IntroViewModel.this._uiState;
            this.L$0 = SpillingKt.nullOutSpilledVariable(failure);
            this.label = 2;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.ma.orion.ui.genie_intro.v2.OrionGeniePlusV2IntroViewModel$fetchAndDisplayData$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.ma.orion.ui.genie_intro.v2.OrionGeniePlusV2IntroViewModel$fetchAndDisplayData$1", f = "OrionGeniePlusV2IntroViewModel.kt", i = {}, l = {179}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class C01111 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        int label;

        C01111(Continuation<? super C01111> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return OrionGeniePlusV2IntroViewModel.this.new C01111(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                OrionGeniePlusV2IntroViewModel orionGeniePlusV2IntroViewModel = OrionGeniePlusV2IntroViewModel.this;
                this.label = 1;
                if (orionGeniePlusV2IntroViewModel.emitLoading(this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            if (OrionGeniePlusV2IntroViewModel.this.isDLR) {
                OrionGeniePlusV2IntroViewModel.this.checkProductAvailability();
            } else {
                OrionGeniePlusV2IntroViewModel.fetchAvailableDates$default(OrionGeniePlusV2IntroViewModel.this, false, 1, null);
            }
            return Unit.INSTANCE;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.ma.orion.ui.genie_intro.v2.OrionGeniePlusV2IntroViewModel$fetchAvailableDates$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.ma.orion.ui.genie_intro.v2.OrionGeniePlusV2IntroViewModel$fetchAvailableDates$1", f = "OrionGeniePlusV2IntroViewModel.kt", i = {1, 1, 2}, l = {268, 277, 284}, m = "invokeSuspend", n = {"result", "availableDates", "result"}, s = {"L$0", "L$1", "L$0"}, v = 1)
    static final class C01121 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        final /* synthetic */ boolean $isPullToRefresh;
        Object L$0;
        Object L$1;
        int label;

        /* JADX INFO: renamed from: com.disney.wdpro.ma.orion.ui.genie_intro.v2.OrionGeniePlusV2IntroViewModel$fetchAvailableDates$1$1, reason: invalid class name and collision with other inner class name */
        @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
        static final /* synthetic */ class C00011 extends FunctionReferenceImpl implements Function0<Unit> {
            C00011(Object obj) {
                super(0, obj, OrionGeniePlusV2IntroViewModel.class, "fetchAndDisplayData", "fetchAndDisplayData()V", 0);
            }

            public /* bridge */ /* synthetic */ Object invoke() {
                m418invoke();
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m418invoke() {
                ((OrionGeniePlusV2IntroViewModel) ((CallableReference) this).receiver).fetchAndDisplayData();
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C01121(boolean z, Continuation<? super C01121> continuation) {
            super(2, continuation);
            this.$isPullToRefresh = z;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return OrionGeniePlusV2IntroViewModel.this.new C01121(this.$isPullToRefresh, continuation);
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
        /* JADX WARN: Code restructure failed: missing block: B:25:0x0094, code lost:
        
            if (r2.emit(r4, r8) == r0) goto L35;
         */
        /* JADX WARN: Code restructure failed: missing block: B:34:0x00de, code lost:
        
            if (r1.emit(r7, r8) == r0) goto L35;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) throws NoWhenBranchMatchedException {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                OrionGeniePlusAvailableDatesUseCase orionGeniePlusAvailableDatesUseCase = OrionGeniePlusV2IntroViewModel.this.geniePlusAvailableDatesUseCase;
                LocalDate localDate = OrionGeniePlusV2IntroViewModel.this.dateToSelect;
                String orderId = OrionGeniePlusV2IntroViewModel.this.getConfig().getOrderId();
                this.label = 1;
                obj = orionGeniePlusAvailableDatesUseCase.invoke(localDate, orderId, this);
                if (obj != coroutine_suspended) {
                }
                return coroutine_suspended;
            }
            if (i != 1) {
                if (i == 2) {
                } else if (i != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            } else {
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
            Result.Success success = (Result) obj;
            if (success instanceof Result.Success) {
                OrionGeniePlusAvailableDates orionGeniePlusAvailableDates = (OrionGeniePlusAvailableDates) success.getData();
                OrionGeniePlusV2IntroViewModel.this.isDayPrior = orionGeniePlusAvailableDates.getMode() == OrionGeniePlusAvailableDates.OrionGeniePlusDayPriorMode.DAY_PRIOR;
                if (OrionGeniePlusV2IntroViewModel.this.isDayPrior) {
                    d0 d0Var = OrionGeniePlusV2IntroViewModel.this._uiState;
                    UiState.DayPriorState displayStateWithDates = OrionGeniePlusV2IntroViewModel.this.getDisplayStateWithDates(orionGeniePlusAvailableDates, this.$isPullToRefresh);
                    this.L$0 = SpillingKt.nullOutSpilledVariable(success);
                    this.L$1 = SpillingKt.nullOutSpilledVariable(orionGeniePlusAvailableDates);
                    this.label = 2;
                } else {
                    OrionGeniePlusV2IntroViewModel.this.checkProductAvailability();
                }
                return Unit.INSTANCE;
            }
            if (!(success instanceof Result.Failure)) {
                throw new NoWhenBranchMatchedException();
            }
            d0 d0Var2 = OrionGeniePlusV2IntroViewModel.this._uiState;
            OrionGeniePlusIntroScreenContentV2 orionGeniePlusIntroScreenContentV2 = OrionGeniePlusV2IntroViewModel.this.screenContent;
            if (orionGeniePlusIntroScreenContentV2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("screenContent");
                orionGeniePlusIntroScreenContentV2 = null;
            }
            UiState.Failure failure = new UiState.Failure(orionGeniePlusIntroScreenContentV2.getScreenTitle(), OrionGeniePlusV2IntroViewModel.this.getSomethingWentWrongScreenConfig(), ((Result.Failure) success).getException(), new C00011(OrionGeniePlusV2IntroViewModel.this));
            this.L$0 = SpillingKt.nullOutSpilledVariable(success);
            this.label = 3;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.ma.orion.ui.genie_intro.v2.OrionGeniePlusV2IntroViewModel$getDisplayItems$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    static final /* synthetic */ class C01131 extends FunctionReferenceImpl implements Function2<GenieIntroLinkType, String, Unit> {
        C01131(Object obj) {
            super(2, obj, OrionGeniePlusV2IntroViewModel.class, "onLinkAction", "onLinkAction(Lcom/disney/wdpro/ma/orion/compose/ui/genieintro/GenieIntroLinkType;Ljava/lang/String;)V", 0);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            invoke((GenieIntroLinkType) obj, (String) obj2);
            return Unit.INSTANCE;
        }

        public final void invoke(GenieIntroLinkType genieIntroLinkType, String str) {
            Intrinsics.checkNotNullParameter(genieIntroLinkType, "p0");
            Intrinsics.checkNotNullParameter(str, "p1");
            ((OrionGeniePlusV2IntroViewModel) ((CallableReference) this).receiver).onLinkAction(genieIntroLinkType, str);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.ma.orion.ui.genie_intro.v2.OrionGeniePlusV2IntroViewModel$getDisplayItems$2, reason: invalid class name */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    static final /* synthetic */ class AnonymousClass2 extends FunctionReferenceImpl implements Function0<Unit> {
        AnonymousClass2(Object obj) {
            super(0, obj, OrionGeniePlusV2IntroViewModel.class, "onContinueCtaClicked", "onContinueCtaClicked()V", 0);
        }

        public /* bridge */ /* synthetic */ Object invoke() {
            m419invoke();
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
        public final void m419invoke() {
            ((OrionGeniePlusV2IntroViewModel) ((CallableReference) this).receiver).onContinueCtaClicked();
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.ma.orion.ui.genie_intro.v2.OrionGeniePlusV2IntroViewModel$init$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.ma.orion.ui.genie_intro.v2.OrionGeniePlusV2IntroViewModel$init$1", f = "OrionGeniePlusV2IntroViewModel.kt", i = {0, 0, 0, 0, 1, 1, 1, 1}, l = {143, 151}, m = "invokeSuspend", n = {"$this$onSuccess$iv", "it", "$i$f$onSuccess", "$i$a$-onSuccess-OrionGeniePlusV2IntroViewModel$init$1$1", "$this$onFailure$iv", "it", "$i$f$onFailure", "$i$a$-onFailure-OrionGeniePlusV2IntroViewModel$init$1$2"}, s = {"L$0", "L$2", "I$0", "I$1", "L$0", "L$1", "I$0", "I$1"}, v = 1)
    @SourceDebugExtension({"SMAP\nOrionGeniePlusV2IntroViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OrionGeniePlusV2IntroViewModel.kt\ncom/disney/wdpro/ma/orion/ui/genie_intro/v2/OrionGeniePlusV2IntroViewModel$init$1\n+ 2 Result.kt\ncom/disney/wdpro/ma/support/core/result/ResultKt\n*L\n1#1,615:1\n62#2,2:616\n71#2,2:618\n*S KotlinDebug\n*F\n+ 1 OrionGeniePlusV2IntroViewModel.kt\ncom/disney/wdpro/ma/orion/ui/genie_intro/v2/OrionGeniePlusV2IntroViewModel$init$1\n*L\n140#1:616,2\n150#1:618,2\n*E\n"})
    static final class C01141 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        final /* synthetic */ OrionGeniePlusV2IntroFragment.GenieIntroV2WithDateSelectionConfig $config;
        int I$0;
        int I$1;
        Object L$0;
        Object L$1;
        Object L$2;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C01141(OrionGeniePlusV2IntroFragment.GenieIntroV2WithDateSelectionConfig genieIntroV2WithDateSelectionConfig, Continuation<? super C01141> continuation) {
            super(2, continuation);
            this.$config = genieIntroV2WithDateSelectionConfig;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invokeSuspend$lambda$1$0(OrionGeniePlusV2IntroViewModel orionGeniePlusV2IntroViewModel, OrionGeniePlusV2IntroFragment.GenieIntroV2WithDateSelectionConfig genieIntroV2WithDateSelectionConfig) {
            orionGeniePlusV2IntroViewModel.init(genieIntroV2WithDateSelectionConfig);
            return Unit.INSTANCE;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return OrionGeniePlusV2IntroViewModel.this.new C01141(this.$config, continuation);
        }

        /* JADX WARN: Code duplicated, block: B:19:0x008b  */
        /* JADX WARN: Code restructure failed: missing block: B:20:0x00bd, code lost:
        
            if (r6.emit(r8, r10) == r0) goto L21;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) {
            Result screenContent;
            OrionGeniePlusV2IntroViewModel orionGeniePlusV2IntroViewModel;
            Result result;
            final OrionGeniePlusV2IntroViewModel orionGeniePlusV2IntroViewModel2;
            final OrionGeniePlusV2IntroFragment.GenieIntroV2WithDateSelectionConfig genieIntroV2WithDateSelectionConfig;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i != 0) {
                if (i == 1) {
                    orionGeniePlusV2IntroViewModel = (OrionGeniePlusV2IntroViewModel) this.L$1;
                    result = (Result) this.L$0;
                    ResultKt.throwOnFailure(obj);
                } else {
                    if (i != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                return Unit.INSTANCE;
            }
            ResultKt.throwOnFailure(obj);
            screenContent = OrionGeniePlusV2IntroViewModel.this.contentRepository.getScreenContent();
            orionGeniePlusV2IntroViewModel = OrionGeniePlusV2IntroViewModel.this;
            if (!(screenContent instanceof Result.Success)) {
                orionGeniePlusV2IntroViewModel2 = OrionGeniePlusV2IntroViewModel.this;
                genieIntroV2WithDateSelectionConfig = this.$config;
                if (screenContent instanceof Result.Failure) {
                    Exception exception = ((Result.Failure) screenContent).getException();
                    d0 d0Var = orionGeniePlusV2IntroViewModel2._uiState;
                    UiState.Failure failure = new UiState.Failure(TextWithAccessibility.Companion.toAccessibilityText("", ""), null, exception, new Function0() { // from class: com.disney.wdpro.ma.orion.ui.genie_intro.v2.k
                        public final Object invoke() {
                            return OrionGeniePlusV2IntroViewModel.C01141.invokeSuspend$lambda$1$0(orionGeniePlusV2IntroViewModel2, genieIntroV2WithDateSelectionConfig);
                        }
                    });
                    this.L$0 = screenContent;
                    this.L$1 = SpillingKt.nullOutSpilledVariable(exception);
                    this.L$2 = null;
                    this.I$0 = 0;
                    this.I$1 = 0;
                    this.label = 2;
                }
                return Unit.INSTANCE;
            }
            OrionGeniePlusIntroScreenContentV2 orionGeniePlusIntroScreenContentV2 = (OrionGeniePlusIntroScreenContentV2) ((Result.Success) screenContent).getData();
            orionGeniePlusV2IntroViewModel.screenContent = orionGeniePlusIntroScreenContentV2;
            orionGeniePlusV2IntroViewModel.screenTitle = orionGeniePlusIntroScreenContentV2.getScreenTitle();
            d0 d0Var2 = orionGeniePlusV2IntroViewModel._uiState;
            UiState.ScreenContentReceived screenContentReceived = new UiState.ScreenContentReceived(orionGeniePlusIntroScreenContentV2.getScreenTitle());
            this.L$0 = screenContent;
            this.L$1 = orionGeniePlusV2IntroViewModel;
            this.L$2 = SpillingKt.nullOutSpilledVariable(orionGeniePlusIntroScreenContentV2);
            this.I$0 = 0;
            this.I$1 = 0;
            this.label = 1;
            if (d0Var2.emit(screenContentReceived, this) != coroutine_suspended) {
                result = screenContent;
            }
            return coroutine_suspended;
            orionGeniePlusV2IntroViewModel.fetchAndDisplayData();
            screenContent = result;
            orionGeniePlusV2IntroViewModel2 = OrionGeniePlusV2IntroViewModel.this;
            genieIntroV2WithDateSelectionConfig = this.$config;
            if (screenContent instanceof Result.Failure) {
                Exception exception2 = ((Result.Failure) screenContent).getException();
                d0 d0Var3 = orionGeniePlusV2IntroViewModel2._uiState;
                UiState.Failure failure2 = new UiState.Failure(TextWithAccessibility.Companion.toAccessibilityText("", ""), null, exception2, new Function0() { // from class: com.disney.wdpro.ma.orion.ui.genie_intro.v2.k
                    public final Object invoke() {
                        return OrionGeniePlusV2IntroViewModel.C01141.invokeSuspend$lambda$1$0(orionGeniePlusV2IntroViewModel2, genieIntroV2WithDateSelectionConfig);
                    }
                });
                this.L$0 = screenContent;
                this.L$1 = SpillingKt.nullOutSpilledVariable(exception2);
                this.L$2 = null;
                this.I$0 = 0;
                this.I$1 = 0;
                this.label = 2;
            }
            return Unit.INSTANCE;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.ma.orion.ui.genie_intro.v2.OrionGeniePlusV2IntroViewModel$onLinkAction$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.ma.orion.ui.genie_intro.v2.OrionGeniePlusV2IntroViewModel$onLinkAction$1", f = "OrionGeniePlusV2IntroViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class C01151 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $deeplinkId;
        final /* synthetic */ GenieIntroLinkType $linkType;
        int label;
        final /* synthetic */ OrionGeniePlusV2IntroViewModel this$0;

        /* JADX INFO: renamed from: com.disney.wdpro.ma.orion.ui.genie_intro.v2.OrionGeniePlusV2IntroViewModel$onLinkAction$1$WhenMappings */
        @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
        public static final /* synthetic */ class WhenMappings {
            public static final /* synthetic */ int[] $EnumSwitchMapping$0;

            static {
                int[] iArr = new int[GenieIntroLinkType.values().length];
                try {
                    iArr[GenieIntroLinkType.SEE_ELIGIBLE_EXPERIENCES.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[GenieIntroLinkType.TERMS_AND_CONDITIONS.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[GenieIntroLinkType.DEEP_LINK.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                try {
                    iArr[GenieIntroLinkType.NONE.ordinal()] = 4;
                } catch (NoSuchFieldError unused4) {
                }
                $EnumSwitchMapping$0 = iArr;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C01151(GenieIntroLinkType genieIntroLinkType, OrionGeniePlusV2IntroViewModel orionGeniePlusV2IntroViewModel, String str, Continuation<? super C01151> continuation) {
            super(2, continuation);
            this.$linkType = genieIntroLinkType;
            this.this$0 = orionGeniePlusV2IntroViewModel;
            this.$deeplinkId = str;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C01151(this.$linkType, this.this$0, this.$deeplinkId, continuation);
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
        public final Object invokeSuspend(Object obj) throws NoWhenBranchMatchedException {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            int i = WhenMappings.$EnumSwitchMapping$0[this.$linkType.ordinal()];
            if (i == 1) {
                this.this$0.eligibleExperiencesScreenNavigator.navigateToEligibleExperiences();
                this.this$0.trackActionSeeEligibleExp();
            } else if (i == 2) {
                this.this$0.legalNavigator.navigateToLegalDetails(null, "GENIE_PLUS_OVERVIEW", OrionAnalyticsProductType.GENIE_PLUS, null);
                this.this$0.analyticsHelper.trackActionTermsAndConditions();
            } else if (i == 3) {
                this.this$0.externalDeepLinkNavigator.navigateToDeeplink(this.$deeplinkId);
            } else if (i != 4) {
                throw new NoWhenBranchMatchedException();
            }
            return Unit.INSTANCE;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.ma.orion.ui.genie_intro.v2.OrionGeniePlusV2IntroViewModel$onMenuSelectionChanged$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.ma.orion.ui.genie_intro.v2.OrionGeniePlusV2IntroViewModel$onMenuSelectionChanged$1", f = "OrionGeniePlusV2IntroViewModel.kt", i = {0, 0, 0, 0, 2, 2, 2, 2, 2, 2, 2, 2, 3}, l = {415, 425, 461, 474}, m = "invokeSuspend", n = {"state", "dateModel", "updatedDateSectionModel", "$i$a$-let-OrionGeniePlusV2IntroViewModel$onMenuSelectionChanged$1$1", "result", "state", "dateModel", "updatedDateSectionModel", "learnMore", "updatedLearnMore", "$i$a$-let-OrionGeniePlusV2IntroViewModel$onMenuSelectionChanged$1$2", "isMultiProducts", "result"}, s = {"L$0", "L$1", "L$2", "I$0", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "I$0", "Z$0", "L$0"}, v = 1)
    @SourceDebugExtension({"SMAP\nOrionGeniePlusV2IntroViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OrionGeniePlusV2IntroViewModel.kt\ncom/disney/wdpro/ma/orion/ui/genie_intro/v2/OrionGeniePlusV2IntroViewModel$onMenuSelectionChanged$1\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,615:1\n1563#2:616\n1634#2,3:617\n*S KotlinDebug\n*F\n+ 1 OrionGeniePlusV2IntroViewModel.kt\ncom/disney/wdpro/ma/orion/ui/genie_intro/v2/OrionGeniePlusV2IntroViewModel$onMenuSelectionChanged$1\n*L\n455#1:616\n455#1:617,3\n*E\n"})
    static final class C01161 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        final /* synthetic */ boolean $isPullToRefresh;
        final /* synthetic */ MAGenieIntroMenuItemInfoModel $itemToSelect;
        int I$0;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        boolean Z$0;
        int label;

        /* JADX INFO: renamed from: com.disney.wdpro.ma.orion.ui.genie_intro.v2.OrionGeniePlusV2IntroViewModel$onMenuSelectionChanged$1$3, reason: invalid class name */
        @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
        static final /* synthetic */ class AnonymousClass3 extends FunctionReferenceImpl implements Function0<Unit> {
            AnonymousClass3(Object obj) {
                super(0, obj, OrionGeniePlusV2IntroViewModel.class, "fetchAndDisplayData", "fetchAndDisplayData()V", 0);
            }

            public /* bridge */ /* synthetic */ Object invoke() {
                m420invoke();
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m420invoke() {
                ((OrionGeniePlusV2IntroViewModel) ((CallableReference) this).receiver).fetchAndDisplayData();
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C01161(MAGenieIntroMenuItemInfoModel mAGenieIntroMenuItemInfoModel, boolean z, Continuation<? super C01161> continuation) {
            super(2, continuation);
            this.$itemToSelect = mAGenieIntroMenuItemInfoModel;
            this.$isPullToRefresh = z;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return OrionGeniePlusV2IntroViewModel.this.new C01161(this.$itemToSelect, this.$isPullToRefresh, continuation);
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
        /* JADX WARN: Code duplicated, block: B:28:0x0127  */
        /* JADX WARN: Code duplicated, block: B:30:0x0135  */
        /* JADX WARN: Code duplicated, block: B:31:0x0139  */
        /* JADX WARN: Code duplicated, block: B:33:0x013c  */
        /* JADX WARN: Code duplicated, block: B:35:0x0161  */
        /* JADX WARN: Code duplicated, block: B:38:0x0191  */
        /* JADX WARN: Code duplicated, block: B:39:0x01a1  */
        /* JADX WARN: Code duplicated, block: B:42:0x01cc  */
        /* JADX WARN: Code duplicated, block: B:43:0x01d2  */
        /* JADX WARN: Code duplicated, block: B:47:0x01ef A[LOOP:0: B:45:0x01e9->B:47:0x01ef, LOOP_END] */
        /* JADX WARN: Code duplicated, block: B:51:0x027d  */
        /* JADX WARN: Code duplicated, block: B:53:0x0281  */
        /* JADX WARN: Code duplicated, block: B:55:0x028f  */
        /* JADX WARN: Code duplicated, block: B:56:0x0294  */
        /* JADX WARN: Code duplicated, block: B:62:0x02c4  */
        /* JADX WARN: Code restructure failed: missing block: B:49:0x027a, code lost:
        
            if (r4.emit(r10, r39) == r1) goto L59;
         */
        /* JADX WARN: Code restructure failed: missing block: B:58:0x02be, code lost:
        
            if (r3.emit(r9, r39) == r1) goto L59;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) throws NoWhenBranchMatchedException {
            Object objInvoke;
            Result.Success success;
            OrionGeniePlusIntroScreenContentV2 orionGeniePlusIntroScreenContentV2;
            OrionGeniePlusIntroScreenContentV2 orionGeniePlusIntroScreenContentV3;
            Object value;
            UiState.DayPriorState dayPriorState;
            MAGenieIntroMenuItemInfoModel mAGenieIntroMenuItemInfoModel;
            OrionGeniePlusV2IntroViewModel orionGeniePlusV2IntroViewModel;
            boolean zIsMultiProducts;
            String unavailableReason;
            OrionGeniePlusIntroScreenContentV2.OrionGeniePlusUnavailableReasonContent unavailableReason2;
            MAGenieIntroWarningModel mAGenieIntroWarningModel;
            OrionGeniePlusIntroScreenContentV2 orionGeniePlusIntroScreenContentV4;
            OrionGeniePlusIntroScreenContentV2 orionGeniePlusIntroScreenContentV5;
            ArrayList arrayList;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                Object value2 = OrionGeniePlusV2IntroViewModel.this._uiState.getValue();
                UiState.DayPriorState dayPriorState2 = value2 instanceof UiState.DayPriorState ? (UiState.DayPriorState) value2 : null;
                if (dayPriorState2 != null) {
                    OrionGeniePlusV2IntroViewModel orionGeniePlusV2IntroViewModel2 = OrionGeniePlusV2IntroViewModel.this;
                    MAGenieIntroMenuItemInfoModel mAGenieIntroMenuItemInfoModel2 = this.$itemToSelect;
                    boolean z = this.$isPullToRefresh;
                    orionGeniePlusV2IntroViewModel2.dateToSelect = mAGenieIntroMenuItemInfoModel2.getDate();
                    MAGenieIntroDateSelectionSectionModel dateSectionModel = dayPriorState2.getModel().getDateSectionModel();
                    MAGenieIntroDateSelectionSectionModel mAGenieIntroDateSelectionSectionModelCopy$default = MAGenieIntroDateSelectionSectionModel.copy$default(dateSectionModel, (TextWithAccessibility) null, MAGenieIntroDateMenuModel.copy$default(dateSectionModel.getMenuModel(), (List) null, (String) null, (MAAssetType) null, mAGenieIntroMenuItemInfoModel2, 7, (Object) null), (Function1) null, (TextWithAccessibility) null, (Function1) null, (MAGenieIntroWarningModel) null, (TextWithAccessibility) null, 93, (Object) null);
                    d0 d0Var = orionGeniePlusV2IntroViewModel2._uiState;
                    UiState.DayPriorState dayPriorStateCopy$default = UiState.DayPriorState.copy$default(dayPriorState2, null, null, MAGenieIntroWithDateModel.copy$default(dayPriorState2.getModel(), (MAAssetType) null, (String) null, (String) null, (String) null, mAGenieIntroDateSelectionSectionModelCopy$default, (MAGenieIntroWithDateModel.MAGenieIntroLearnMoreModel) null, (TextWithAccessibility) null, (TextWithAccessibility) null, (TextWithAccessibility) null, (Long) null, OppErrorCodes.MOO_MAX_BOOKINGS_ARRIVAL_WINDOW_ERROR, (Object) null), !z, 3, null);
                    this.L$0 = SpillingKt.nullOutSpilledVariable(dayPriorState2);
                    this.L$1 = SpillingKt.nullOutSpilledVariable(dateSectionModel);
                    this.L$2 = SpillingKt.nullOutSpilledVariable(mAGenieIntroDateSelectionSectionModelCopy$default);
                    this.I$0 = 0;
                    this.label = 1;
                    if (d0Var.emit(dayPriorStateCopy$default, this) != coroutine_suspended) {
                    }
                }
                return coroutine_suspended;
            }
            if (i == 1) {
                ResultKt.throwOnFailure(obj);
            } else if (i != 2) {
                if (i == 3) {
                } else if (i != 4) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            } else {
                ResultKt.throwOnFailure(obj);
                objInvoke = obj;
                success = (Result) objInvoke;
                if (success instanceof Result.Success) {
                    value = OrionGeniePlusV2IntroViewModel.this._uiState.getValue();
                    if (value instanceof UiState.DayPriorState) {
                        dayPriorState = (UiState.DayPriorState) value;
                    } else {
                        dayPriorState = null;
                    }
                    if (dayPriorState != null) {
                        mAGenieIntroMenuItemInfoModel = this.$itemToSelect;
                        orionGeniePlusV2IntroViewModel = OrionGeniePlusV2IntroViewModel.this;
                        Result.Success success2 = success;
                        zIsMultiProducts = ((OrionGeniePlusAvailability) success2.getData()).isMultiProducts();
                        MAGenieIntroDateSelectionSectionModel dateSectionModel2 = dayPriorState.getModel().getDateSectionModel();
                        unavailableReason = ((OrionGeniePlusAvailability) success2.getData()).getUnavailableReason();
                        if (unavailableReason != null) {
                            orionGeniePlusV2IntroViewModel.analyticsHelper.trackActionPurchaseGeniePlusIntroAlert(mAGenieIntroMenuItemInfoModel.getDate(), unavailableReason, orionGeniePlusV2IntroViewModel.dateToSelect);
                        }
                        MAGenieIntroDateMenuModel mAGenieIntroDateMenuModelCopy$default = MAGenieIntroDateMenuModel.copy$default(dateSectionModel2.getMenuModel(), (List) null, (String) null, (MAAssetType) null, mAGenieIntroMenuItemInfoModel, 7, (Object) null);
                        unavailableReason2 = orionGeniePlusV2IntroViewModel.getUnavailableReason(mAGenieIntroMenuItemInfoModel, (OrionGeniePlusAvailability) success2.getData());
                        if (unavailableReason2 != null) {
                            mAGenieIntroWarningModel = new MAGenieIntroWarningModel(unavailableReason2.getAsset(), unavailableReason2.getTextWithAccessibility());
                        } else {
                            mAGenieIntroWarningModel = null;
                        }
                        MAGenieIntroDateSelectionSectionModel mAGenieIntroDateSelectionSectionModelCopy$default2 = MAGenieIntroDateSelectionSectionModel.copy$default(dateSectionModel2, (TextWithAccessibility) null, mAGenieIntroDateMenuModelCopy$default, (Function1) null, (TextWithAccessibility) null, (Function1) null, mAGenieIntroWarningModel, (TextWithAccessibility) null, 93, (Object) null);
                        MAGenieIntroWithDateModel.MAGenieIntroLearnMoreModel learnMore = dayPriorState.getModel().getLearnMore();
                        MAGenieIntroInformationModel informationModel = learnMore.getInformationModel();
                        orionGeniePlusIntroScreenContentV4 = orionGeniePlusV2IntroViewModel.screenContent;
                        if (orionGeniePlusIntroScreenContentV4 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("screenContent");
                            orionGeniePlusIntroScreenContentV5 = null;
                        } else {
                            orionGeniePlusIntroScreenContentV5 = orionGeniePlusIntroScreenContentV4;
                        }
                        List<OrionGenieIntroScreenContent.OrionAssetAndParagraph> bulletList = orionGeniePlusIntroScreenContentV5.getBulletList();
                        arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(bulletList, 10));
                        for (OrionGenieIntroScreenContent.OrionAssetAndParagraph orionAssetAndParagraph : bulletList) {
                            arrayList.add(new MAGenieIntroAssetAndParagraph(orionAssetAndParagraph.getAsset(), orionGeniePlusV2IntroViewModel.cmsParagraphToUiModel(orionAssetAndParagraph.getParagraph(), zIsMultiProducts)));
                        }
                        MAGenieIntroWithDateModel.MAGenieIntroLearnMoreModel mAGenieIntroLearnMoreModelCopy$default = MAGenieIntroWithDateModel.MAGenieIntroLearnMoreModel.copy$default(learnMore, (TextWithAccessibility) null, (MAGenieIntroWithDateModel.MAGenieIntroLearnMoreState) null, (MAGenieIntroWithDateModel.MAGenieIntroLearnMoreState) null, false, MAGenieIntroInformationModel.copy$default(informationModel, (MAGenieIntroParagraph) null, (MAGenieIntroParagraph) null, arrayList, false, 11, (Object) null), (Function2) null, 47, (Object) null);
                        d0 d0Var2 = orionGeniePlusV2IntroViewModel._uiState;
                        UiState.DayPriorState dayPriorStateCopy$default2 = UiState.DayPriorState.copy$default(dayPriorState, null, null, MAGenieIntroWithDateModel.copy$default(dayPriorState.getModel(), (MAAssetType) null, (String) null, (String) null, (String) null, mAGenieIntroDateSelectionSectionModelCopy$default2, mAGenieIntroLearnMoreModelCopy$default, (TextWithAccessibility) null, (TextWithAccessibility) null, (TextWithAccessibility) null, (Long) null, 975, (Object) null), false, 3, null);
                        this.L$0 = SpillingKt.nullOutSpilledVariable(success);
                        this.L$1 = SpillingKt.nullOutSpilledVariable(dayPriorState);
                        this.L$2 = SpillingKt.nullOutSpilledVariable(dateSectionModel2);
                        this.L$3 = SpillingKt.nullOutSpilledVariable(mAGenieIntroDateSelectionSectionModelCopy$default2);
                        this.L$4 = SpillingKt.nullOutSpilledVariable(learnMore);
                        this.L$5 = SpillingKt.nullOutSpilledVariable(mAGenieIntroLearnMoreModelCopy$default);
                        this.I$0 = 0;
                        this.Z$0 = zIsMultiProducts;
                        this.label = 3;
                    }
                } else {
                    if (success instanceof Result.Failure) {
                        throw new NoWhenBranchMatchedException();
                    }
                    d0 d0Var3 = OrionGeniePlusV2IntroViewModel.this._uiState;
                    orionGeniePlusIntroScreenContentV2 = OrionGeniePlusV2IntroViewModel.this.screenContent;
                    if (orionGeniePlusIntroScreenContentV2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("screenContent");
                        orionGeniePlusIntroScreenContentV3 = null;
                    } else {
                        orionGeniePlusIntroScreenContentV3 = orionGeniePlusIntroScreenContentV2;
                    }
                    UiState.Failure failure = new UiState.Failure(orionGeniePlusIntroScreenContentV3.getScreenTitle(), OrionGeniePlusV2IntroViewModel.this.getSomethingWentWrongScreenConfig(), ((Result.Failure) success).getException(), new AnonymousClass3(OrionGeniePlusV2IntroViewModel.this));
                    this.L$0 = SpillingKt.nullOutSpilledVariable(success);
                    this.label = 4;
                }
            }
            return Unit.INSTANCE;
            OrionGeniePlusAvailabilityUseCase orionGeniePlusAvailabilityUseCase = OrionGeniePlusV2IntroViewModel.this.geniePlusAvailabilityUseCase;
            LocalDate date = this.$itemToSelect.getDate();
            String orderId = OrionGeniePlusV2IntroViewModel.this.getConfig().getOrderId();
            this.L$0 = null;
            this.L$1 = null;
            this.L$2 = null;
            this.label = 2;
            objInvoke = orionGeniePlusAvailabilityUseCase.invoke(date, orderId, this);
            if (objInvoke != coroutine_suspended) {
                success = (Result) objInvoke;
                if (success instanceof Result.Success) {
                    value = OrionGeniePlusV2IntroViewModel.this._uiState.getValue();
                    if (value instanceof UiState.DayPriorState) {
                        dayPriorState = (UiState.DayPriorState) value;
                    } else {
                        dayPriorState = null;
                    }
                    if (dayPriorState != null) {
                        mAGenieIntroMenuItemInfoModel = this.$itemToSelect;
                        orionGeniePlusV2IntroViewModel = OrionGeniePlusV2IntroViewModel.this;
                        Result.Success success3 = success;
                        zIsMultiProducts = ((OrionGeniePlusAvailability) success3.getData()).isMultiProducts();
                        MAGenieIntroDateSelectionSectionModel dateSectionModel3 = dayPriorState.getModel().getDateSectionModel();
                        unavailableReason = ((OrionGeniePlusAvailability) success3.getData()).getUnavailableReason();
                        if (unavailableReason != null) {
                            orionGeniePlusV2IntroViewModel.analyticsHelper.trackActionPurchaseGeniePlusIntroAlert(mAGenieIntroMenuItemInfoModel.getDate(), unavailableReason, orionGeniePlusV2IntroViewModel.dateToSelect);
                        }
                        MAGenieIntroDateMenuModel mAGenieIntroDateMenuModelCopy$default2 = MAGenieIntroDateMenuModel.copy$default(dateSectionModel3.getMenuModel(), (List) null, (String) null, (MAAssetType) null, mAGenieIntroMenuItemInfoModel, 7, (Object) null);
                        unavailableReason2 = orionGeniePlusV2IntroViewModel.getUnavailableReason(mAGenieIntroMenuItemInfoModel, (OrionGeniePlusAvailability) success3.getData());
                        if (unavailableReason2 != null) {
                            mAGenieIntroWarningModel = new MAGenieIntroWarningModel(unavailableReason2.getAsset(), unavailableReason2.getTextWithAccessibility());
                        } else {
                            mAGenieIntroWarningModel = null;
                        }
                        MAGenieIntroDateSelectionSectionModel mAGenieIntroDateSelectionSectionModelCopy$default3 = MAGenieIntroDateSelectionSectionModel.copy$default(dateSectionModel3, (TextWithAccessibility) null, mAGenieIntroDateMenuModelCopy$default2, (Function1) null, (TextWithAccessibility) null, (Function1) null, mAGenieIntroWarningModel, (TextWithAccessibility) null, 93, (Object) null);
                        MAGenieIntroWithDateModel.MAGenieIntroLearnMoreModel learnMore2 = dayPriorState.getModel().getLearnMore();
                        MAGenieIntroInformationModel informationModel2 = learnMore2.getInformationModel();
                        orionGeniePlusIntroScreenContentV4 = orionGeniePlusV2IntroViewModel.screenContent;
                        if (orionGeniePlusIntroScreenContentV4 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("screenContent");
                            orionGeniePlusIntroScreenContentV5 = null;
                        } else {
                            orionGeniePlusIntroScreenContentV5 = orionGeniePlusIntroScreenContentV4;
                        }
                        List<OrionGenieIntroScreenContent.OrionAssetAndParagraph> bulletList2 = orionGeniePlusIntroScreenContentV5.getBulletList();
                        arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(bulletList2, 10));
                        while (r7.hasNext()) {
                            arrayList.add(new MAGenieIntroAssetAndParagraph(orionAssetAndParagraph.getAsset(), orionGeniePlusV2IntroViewModel.cmsParagraphToUiModel(orionAssetAndParagraph.getParagraph(), zIsMultiProducts)));
                        }
                        MAGenieIntroWithDateModel.MAGenieIntroLearnMoreModel mAGenieIntroLearnMoreModelCopy$default2 = MAGenieIntroWithDateModel.MAGenieIntroLearnMoreModel.copy$default(learnMore2, (TextWithAccessibility) null, (MAGenieIntroWithDateModel.MAGenieIntroLearnMoreState) null, (MAGenieIntroWithDateModel.MAGenieIntroLearnMoreState) null, false, MAGenieIntroInformationModel.copy$default(informationModel2, (MAGenieIntroParagraph) null, (MAGenieIntroParagraph) null, arrayList, false, 11, (Object) null), (Function2) null, 47, (Object) null);
                        d0 d0Var4 = orionGeniePlusV2IntroViewModel._uiState;
                        UiState.DayPriorState dayPriorStateCopy$default3 = UiState.DayPriorState.copy$default(dayPriorState, null, null, MAGenieIntroWithDateModel.copy$default(dayPriorState.getModel(), (MAAssetType) null, (String) null, (String) null, (String) null, mAGenieIntroDateSelectionSectionModelCopy$default3, mAGenieIntroLearnMoreModelCopy$default2, (TextWithAccessibility) null, (TextWithAccessibility) null, (TextWithAccessibility) null, (Long) null, 975, (Object) null), false, 3, null);
                        this.L$0 = SpillingKt.nullOutSpilledVariable(success);
                        this.L$1 = SpillingKt.nullOutSpilledVariable(dayPriorState);
                        this.L$2 = SpillingKt.nullOutSpilledVariable(dateSectionModel3);
                        this.L$3 = SpillingKt.nullOutSpilledVariable(mAGenieIntroDateSelectionSectionModelCopy$default3);
                        this.L$4 = SpillingKt.nullOutSpilledVariable(learnMore2);
                        this.L$5 = SpillingKt.nullOutSpilledVariable(mAGenieIntroLearnMoreModelCopy$default2);
                        this.I$0 = 0;
                        this.Z$0 = zIsMultiProducts;
                        this.label = 3;
                    }
                    return Unit.INSTANCE;
                }
                if (success instanceof Result.Failure) {
                    throw new NoWhenBranchMatchedException();
                }
                d0 d0Var5 = OrionGeniePlusV2IntroViewModel.this._uiState;
                orionGeniePlusIntroScreenContentV2 = OrionGeniePlusV2IntroViewModel.this.screenContent;
                if (orionGeniePlusIntroScreenContentV2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("screenContent");
                    orionGeniePlusIntroScreenContentV3 = null;
                } else {
                    orionGeniePlusIntroScreenContentV3 = orionGeniePlusIntroScreenContentV2;
                }
                UiState.Failure failure2 = new UiState.Failure(orionGeniePlusIntroScreenContentV3.getScreenTitle(), OrionGeniePlusV2IntroViewModel.this.getSomethingWentWrongScreenConfig(), ((Result.Failure) success).getException(), new AnonymousClass3(OrionGeniePlusV2IntroViewModel.this));
                this.L$0 = SpillingKt.nullOutSpilledVariable(success);
                this.label = 4;
            }
            return coroutine_suspended;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Inject
    public OrionGeniePlusV2IntroViewModel(@NotNull x xVar, @NotNull OrionGenieIntroAnalyticsHelper orionGenieIntroAnalyticsHelper, @NotNull OrionGeniePlusIntroScreenContentRepositoryV2 orionGeniePlusIntroScreenContentRepositoryV2, @NotNull OrionGeniePlusV2IntroNavOutputs orionGeniePlusV2IntroNavOutputs, @NotNull MAParkAppConfiguration mAParkAppConfiguration, @NotNull OrionGeniePlusAvailableDatesUseCase orionGeniePlusAvailableDatesUseCase, @NotNull OrionGeniePlusAvailabilityUseCase orionGeniePlusAvailabilityUseCase, @NotNull OrionEligibleExperiencesScreenNavigator orionEligibleExperiencesScreenNavigator, @NotNull OrionLegalDetailsScreenV2Navigator orionLegalDetailsScreenV2Navigator, @NotNull CustomAssetColorHelper customAssetColorHelper, @NotNull OrionExternalDeepLinkNavigator orionExternalDeepLinkNavigator) {
        Intrinsics.checkNotNullParameter(xVar, "time");
        Intrinsics.checkNotNullParameter(orionGenieIntroAnalyticsHelper, "analyticsHelper");
        Intrinsics.checkNotNullParameter(orionGeniePlusIntroScreenContentRepositoryV2, "contentRepository");
        Intrinsics.checkNotNullParameter(orionGeniePlusV2IntroNavOutputs, "introNavOutputs");
        Intrinsics.checkNotNullParameter(mAParkAppConfiguration, "parkAppConfiguration");
        Intrinsics.checkNotNullParameter(orionGeniePlusAvailableDatesUseCase, "geniePlusAvailableDatesUseCase");
        Intrinsics.checkNotNullParameter(orionGeniePlusAvailabilityUseCase, "geniePlusAvailabilityUseCase");
        Intrinsics.checkNotNullParameter(orionEligibleExperiencesScreenNavigator, "eligibleExperiencesScreenNavigator");
        Intrinsics.checkNotNullParameter(orionLegalDetailsScreenV2Navigator, "legalNavigator");
        Intrinsics.checkNotNullParameter(customAssetColorHelper, "peptasiaAssetHelper");
        Intrinsics.checkNotNullParameter(orionExternalDeepLinkNavigator, "externalDeepLinkNavigator");
        this.time = xVar;
        this.analyticsHelper = orionGenieIntroAnalyticsHelper;
        this.contentRepository = orionGeniePlusIntroScreenContentRepositoryV2;
        this.introNavOutputs = orionGeniePlusV2IntroNavOutputs;
        this.geniePlusAvailableDatesUseCase = orionGeniePlusAvailableDatesUseCase;
        this.geniePlusAvailabilityUseCase = orionGeniePlusAvailabilityUseCase;
        this.eligibleExperiencesScreenNavigator = orionEligibleExperiencesScreenNavigator;
        this.legalNavigator = orionLegalDetailsScreenV2Navigator;
        this.peptasiaAssetHelper = customAssetColorHelper;
        this.externalDeepLinkNavigator = orionExternalDeepLinkNavigator;
        this._uiState = s0.a(UiState.NoContentRetrieved.INSTANCE);
        this.isDLR = mAParkAppConfiguration.isDLR();
        this.screenTitle = TextWithAccessibility.Companion.empty();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void checkProductAvailability() {
        kotlinx.coroutines.i.d(s1.a(this), (CoroutineContext) null, (r0) null, new AnonymousClass1(null), 3, (Object) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final MAGenieIntroParagraph cmsParagraphToUiModel(OrionGenieIntroScreenContent.OrionParagraphWithHeaderAndLink cmsParagraph, boolean isMultiProducts) {
        boolean z = cmsParagraph.getLinkTypeId() == GenieIntroDocument.GenieIntroLinkTypeDocument.SEE_ELIGIBLE_EXPERIENCES && isMultiProducts;
        TextWithAccessibility header = cmsParagraph.getHeader();
        TextWithAccessibility body = cmsParagraph.getBody();
        TextWithAccessibility link = cmsParagraph.getLink();
        if (z) {
            link = null;
        }
        return new MAGenieIntroParagraph(header, body, link, GenieIntroLinkType.valueOf(cmsParagraph.getLinkTypeId().getKey()), cmsParagraph.getDeeplinkId());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object emitLoading(Continuation<? super Unit> continuation) {
        OrionGeniePlusIntroScreenContentV2 orionGeniePlusIntroScreenContentV2 = this.screenContent;
        if (orionGeniePlusIntroScreenContentV2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("screenContent");
            orionGeniePlusIntroScreenContentV2 = null;
        }
        OrionCommonScreenContentV2.OrionLoaderContentV2 loader = orionGeniePlusIntroScreenContentV2.getLoader();
        Object objEmit = this._uiState.emit(new UiState.Loading(this.screenTitle, loader.getTextWithAccessibility(), loader.getElapsedLoadingMessage(), loader.getElapsedLoadingMessageThresholdInSeconds()), continuation);
        return objEmit == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objEmit : Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void fetchAndDisplayData() {
        kotlinx.coroutines.i.d(s1.a(this), (CoroutineContext) null, (r0) null, new C01111(null), 3, (Object) null);
    }

    private final void fetchAvailableDates(boolean isPullToRefresh) {
        kotlinx.coroutines.i.d(s1.a(this), (CoroutineContext) null, (r0) null, new C01121(isPullToRefresh, null), 3, (Object) null);
    }

    static /* synthetic */ void fetchAvailableDates$default(OrionGeniePlusV2IntroViewModel orionGeniePlusV2IntroViewModel, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            z = false;
        }
        orionGeniePlusV2IntroViewModel.fetchAvailableDates(z);
    }

    private final MAGenieIntroMenuItemInfoModel getDefaultDateMenuItemToSelect(List<MAGenieIntroMenuItemInfoModel> dates) {
        Object next;
        Iterator<T> it = dates.iterator();
        while (it.hasNext()) {
            next = it.next();
            if (((MAGenieIntroMenuItemInfoModel) next).isSelected()) {
                return (MAGenieIntroMenuItemInfoModel) next;
            }
        }
        next = null;
        return (MAGenieIntroMenuItemInfoModel) next;
    }

    private final String getDisplayDate(LocalDate date) {
        x xVar = this.time;
        OrionGeniePlusIntroScreenContentV2 orionGeniePlusIntroScreenContentV2 = this.screenContent;
        OrionGeniePlusIntroScreenContentV2 orionGeniePlusIntroScreenContentV3 = null;
        if (orionGeniePlusIntroScreenContentV2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("screenContent");
            orionGeniePlusIntroScreenContentV2 = null;
        }
        String today = orionGeniePlusIntroScreenContentV2.getDayPrior().getToday();
        OrionGeniePlusIntroScreenContentV2 orionGeniePlusIntroScreenContentV4 = this.screenContent;
        if (orionGeniePlusIntroScreenContentV4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("screenContent");
        } else {
            orionGeniePlusIntroScreenContentV3 = orionGeniePlusIntroScreenContentV4;
        }
        String tomorrow = orionGeniePlusIntroScreenContentV3.getDayPrior().getTomorrow();
        DateTimeFormatter monthDayPattern = DateTimeFormatterPatterns.INSTANCE.getMonthDayPattern();
        Intrinsics.checkNotNullExpressionValue(monthDayPattern, "<get-monthDayPattern>(...)");
        return toDisplayDateTodayOrTomorrow(date, xVar, today, tomorrow, monthDayPattern);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final UiState.NonDayPriorState getDisplayItems(boolean isMultiProducts) {
        OrionGeniePlusIntroScreenContentV2 orionGeniePlusIntroScreenContentV2 = this.screenContent;
        OrionGeniePlusIntroScreenContentV2 orionGeniePlusIntroScreenContentV3 = null;
        if (orionGeniePlusIntroScreenContentV2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("screenContent");
            orionGeniePlusIntroScreenContentV2 = null;
        }
        MAGenieIntroParagraph mAGenieIntroParagraphCmsParagraphToUiModel = cmsParagraphToUiModel(orionGeniePlusIntroScreenContentV2.getTopParagraph(), isMultiProducts);
        OrionGeniePlusIntroScreenContentV2 orionGeniePlusIntroScreenContentV4 = this.screenContent;
        if (orionGeniePlusIntroScreenContentV4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("screenContent");
            orionGeniePlusIntroScreenContentV4 = null;
        }
        MAGenieIntroParagraph mAGenieIntroParagraphCmsParagraphToUiModel2 = cmsParagraphToUiModel(orionGeniePlusIntroScreenContentV4.getBottomParagraph(), isMultiProducts);
        OrionGeniePlusIntroScreenContentV2 orionGeniePlusIntroScreenContentV5 = this.screenContent;
        if (orionGeniePlusIntroScreenContentV5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("screenContent");
            orionGeniePlusIntroScreenContentV5 = null;
        }
        List<OrionGenieIntroScreenContent.OrionAssetAndParagraph> bulletList = orionGeniePlusIntroScreenContentV5.getBulletList();
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(bulletList, 10));
        for (OrionGenieIntroScreenContent.OrionAssetAndParagraph orionAssetAndParagraph : bulletList) {
            arrayList.add(new MAGenieIntroAssetAndParagraph(orionAssetAndParagraph.getAsset(), cmsParagraphToUiModel(orionAssetAndParagraph.getParagraph(), isMultiProducts)));
        }
        MAGenieIntroInformationModel mAGenieIntroInformationModel = new MAGenieIntroInformationModel(mAGenieIntroParagraphCmsParagraphToUiModel, mAGenieIntroParagraphCmsParagraphToUiModel2, arrayList, isMultiProducts);
        OrionGeniePlusIntroScreenContentV2 orionGeniePlusIntroScreenContentV6 = this.screenContent;
        if (orionGeniePlusIntroScreenContentV6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("screenContent");
            orionGeniePlusIntroScreenContentV6 = null;
        }
        String foreground = orionGeniePlusIntroScreenContentV6.getPrimaryCTAStateColors().getNormal().getForeground();
        OrionGeniePlusIntroScreenContentV2 orionGeniePlusIntroScreenContentV7 = this.screenContent;
        if (orionGeniePlusIntroScreenContentV7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("screenContent");
            orionGeniePlusIntroScreenContentV7 = null;
        }
        String gradientColorStart = orionGeniePlusIntroScreenContentV7.getPrimaryCTAStateColors().getNormal().getBackground().getGradientColorStart();
        OrionGeniePlusIntroScreenContentV2 orionGeniePlusIntroScreenContentV8 = this.screenContent;
        if (orionGeniePlusIntroScreenContentV8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("screenContent");
            orionGeniePlusIntroScreenContentV8 = null;
        }
        PrimaryCTAStateColors.Color color = new PrimaryCTAStateColors.Color(foreground, new PrimaryCTAStateColors.Color.GradientColor(gradientColorStart, orionGeniePlusIntroScreenContentV8.getPrimaryCTAStateColors().getNormal().getBackground().getGradientColorEnd()));
        OrionGeniePlusIntroScreenContentV2 orionGeniePlusIntroScreenContentV9 = this.screenContent;
        if (orionGeniePlusIntroScreenContentV9 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("screenContent");
            orionGeniePlusIntroScreenContentV9 = null;
        }
        String foreground2 = orionGeniePlusIntroScreenContentV9.getPrimaryCTAStateColors().getPressed().getForeground();
        OrionGeniePlusIntroScreenContentV2 orionGeniePlusIntroScreenContentV10 = this.screenContent;
        if (orionGeniePlusIntroScreenContentV10 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("screenContent");
            orionGeniePlusIntroScreenContentV10 = null;
        }
        String gradientColorStart2 = orionGeniePlusIntroScreenContentV10.getPrimaryCTAStateColors().getPressed().getBackground().getGradientColorStart();
        OrionGeniePlusIntroScreenContentV2 orionGeniePlusIntroScreenContentV11 = this.screenContent;
        if (orionGeniePlusIntroScreenContentV11 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("screenContent");
            orionGeniePlusIntroScreenContentV11 = null;
        }
        PrimaryCTAStateColors primaryCTAStateColors = new PrimaryCTAStateColors(color, new PrimaryCTAStateColors.Color(foreground2, new PrimaryCTAStateColors.Color.GradientColor(gradientColorStart2, orionGeniePlusIntroScreenContentV11.getPrimaryCTAStateColors().getPressed().getBackground().getGradientColorEnd())));
        OrionGeniePlusIntroScreenContentV2 orionGeniePlusIntroScreenContentV12 = this.screenContent;
        if (orionGeniePlusIntroScreenContentV12 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("screenContent");
            orionGeniePlusIntroScreenContentV12 = null;
        }
        TextWithAccessibility screenTitle = orionGeniePlusIntroScreenContentV12.getScreenTitle();
        OrionGeniePlusIntroScreenContentV2 orionGeniePlusIntroScreenContentV13 = this.screenContent;
        if (orionGeniePlusIntroScreenContentV13 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("screenContent");
            orionGeniePlusIntroScreenContentV13 = null;
        }
        MAAssetType asset = orionGeniePlusIntroScreenContentV13.getHeroAsset().getAsset();
        OrionGeniePlusIntroScreenContentV2 orionGeniePlusIntroScreenContentV14 = this.screenContent;
        if (orionGeniePlusIntroScreenContentV14 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("screenContent");
            orionGeniePlusIntroScreenContentV14 = null;
        }
        String accessibility = orionGeniePlusIntroScreenContentV14.getHeroAsset().getAccessibility();
        C01131 c01131 = new C01131(this);
        OrionGeniePlusIntroScreenContentV2 orionGeniePlusIntroScreenContentV15 = this.screenContent;
        if (orionGeniePlusIntroScreenContentV15 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("screenContent");
        } else {
            orionGeniePlusIntroScreenContentV3 = orionGeniePlusIntroScreenContentV15;
        }
        UiState.NonDayPriorState nonDayPriorState = new UiState.NonDayPriorState(screenTitle, new MAGenieIntroWithoutDateModel(asset, accessibility, "\uf8fe", mAGenieIntroInformationModel, c01131, orionGeniePlusIntroScreenContentV3.getPrimaryCTA(), primaryCTAStateColors), new AnonymousClass2(this));
        this.analyticsHelper.trackStateIntroScreenLoad(getConfig().getOnboardedIds(), CollectionsKt.emptyList(), "0.00", TimeExtensionsKt.toLocalDate(this.time));
        return nonDayPriorState;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final UiState.DayPriorState getDisplayStateWithDates(OrionGeniePlusAvailableDates availableDates, boolean isPullToRefresh) {
        OrionGeniePlusIntroScreenContentV2 orionGeniePlusIntroScreenContentV2;
        Float fValueOf = Float.valueOf(18.0f);
        OrionGeniePlusIntroScreenContentV2 orionGeniePlusIntroScreenContentV3 = this.screenContent;
        if (orionGeniePlusIntroScreenContentV3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("screenContent");
            orionGeniePlusIntroScreenContentV3 = null;
        }
        OrionGeniePlusIntroScreenContentV2.OrionGeniePlusIntroDateSectionContent dateSection = orionGeniePlusIntroScreenContentV3.getDayPrior().getDateSection();
        List listCreateListBuilder = CollectionsKt.createListBuilder();
        int size = availableDates.getDates().size();
        int i = 0;
        for (Object obj : availableDates.getDates()) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            OrionGeniePlusAvailableDates.OrionGeniePlusAvailableDate orionGeniePlusAvailableDate = (OrionGeniePlusAvailableDates.OrionGeniePlusAvailableDate) obj;
            String displayDate = getDisplayDate(orionGeniePlusAvailableDate.getDate());
            OrionGeniePlusIntroScreenContentV2 orionGeniePlusIntroScreenContentV4 = this.screenContent;
            if (orionGeniePlusIntroScreenContentV4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("screenContent");
                orionGeniePlusIntroScreenContentV4 = null;
            }
            TextWithAccessibility accessibilityText = TextWithAccessibility.Companion.toAccessibilityText(displayDate, orionGeniePlusIntroScreenContentV4.getMenuItemAccessibility(displayDate, i2, size));
            LocalDate date = orionGeniePlusAvailableDate.getDate();
            LocalDate localDate = this.dateToSelect;
            listCreateListBuilder.add(new MAGenieIntroMenuItemInfoModel(accessibilityText, date, localDate != null ? localDate.equals(orionGeniePlusAvailableDate.getDate()) : orionGeniePlusAvailableDate.isSelected()));
            i = i2;
        }
        List<MAGenieIntroMenuItemInfoModel> listBuild = CollectionsKt.build(listCreateListBuilder);
        MAGenieIntroMenuItemInfoModel defaultDateMenuItemToSelect = getDefaultDateMenuItemToSelect(listBuild);
        MAGenieIntroDateSelectionSectionModel mAGenieIntroDateSelectionSectionModel = new MAGenieIntroDateSelectionSectionModel(dateSection.getHeader(), new MAGenieIntroDateMenuModel(listBuild, dateSection.getLabel().getText(), dateSection.getTrailingIconAsset(), defaultDateMenuItemToSelect), new Function1() { // from class: com.disney.wdpro.ma.orion.ui.genie_intro.v2.i
            public final Object invoke(Object obj2) {
                return OrionGeniePlusV2IntroViewModel.getDisplayStateWithDates$lambda$1(this.a, (MAGenieIntroMenuItemInfoModel) obj2);
            }
        }, dateSection.getCta(), new Function1() { // from class: com.disney.wdpro.ma.orion.ui.genie_intro.v2.j
            public final Object invoke(Object obj2) {
                return OrionGeniePlusV2IntroViewModel.getDisplayStateWithDates$lambda$2(this.a, (LocalDate) obj2);
            }
        }, (MAGenieIntroWarningModel) null, dateSection.getPriceDisclaimer(), 32, (DefaultConstructorMarker) null);
        OrionGeniePlusIntroScreenContentV2 orionGeniePlusIntroScreenContentV5 = this.screenContent;
        if (orionGeniePlusIntroScreenContentV5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("screenContent");
            orionGeniePlusIntroScreenContentV5 = null;
        }
        MAGenieIntroParagraph mAGenieIntroParagraphCmsParagraphToUiModel = cmsParagraphToUiModel(orionGeniePlusIntroScreenContentV5.getTopParagraph(), true);
        MAGenieIntroParagraph mAGenieIntroParagraphCmsParagraphToUiModel2 = cmsParagraphToUiModel(orionGeniePlusIntroScreenContentV5.getBottomParagraph(), true);
        List<OrionGenieIntroScreenContent.OrionAssetAndParagraph> bulletList = orionGeniePlusIntroScreenContentV5.getBulletList();
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(bulletList, 10));
        for (OrionGenieIntroScreenContent.OrionAssetAndParagraph orionAssetAndParagraph : bulletList) {
            arrayList.add(new MAGenieIntroAssetAndParagraph(orionAssetAndParagraph.getAsset(), cmsParagraphToUiModel(orionAssetAndParagraph.getParagraph(), true)));
        }
        MAGenieIntroInformationModel mAGenieIntroInformationModel = new MAGenieIntroInformationModel(mAGenieIntroParagraphCmsParagraphToUiModel, mAGenieIntroParagraphCmsParagraphToUiModel2, arrayList, true);
        OrionGeniePlusIntroScreenContentV2 orionGeniePlusIntroScreenContentV6 = this.screenContent;
        if (orionGeniePlusIntroScreenContentV6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("screenContent");
            orionGeniePlusIntroScreenContentV6 = null;
        }
        OrionGeniePlusIntroScreenContentV2.OrionGeniePlusIntroLearnMoreContent learnMoreGeniePlus = orionGeniePlusIntroScreenContentV6.getDayPrior().getLearnMoreGeniePlus();
        OrionGeniePlusIntroScreenContentV2 orionGeniePlusIntroScreenContentV7 = this.screenContent;
        if (orionGeniePlusIntroScreenContentV7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("screenContent");
            orionGeniePlusIntroScreenContentV7 = null;
        }
        TextWithAccessibility screenTitle = orionGeniePlusIntroScreenContentV7.getScreenTitle();
        OrionGeniePlusIntroScreenContentV2 orionGeniePlusIntroScreenContentV8 = this.screenContent;
        if (orionGeniePlusIntroScreenContentV8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("screenContent");
            orionGeniePlusIntroScreenContentV8 = null;
        }
        Map states = orionGeniePlusIntroScreenContentV8.getDayPrior().getPullToRefresh().getStates();
        MAAssetType asset = orionGeniePlusIntroScreenContentV5.getHeroAsset().getAsset();
        String accessibility = orionGeniePlusIntroScreenContentV5.getHeroAsset().getAccessibility();
        OrionGeniePlusIntroScreenContentV2 orionGeniePlusIntroScreenContentV9 = this.screenContent;
        if (orionGeniePlusIntroScreenContentV9 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("screenContent");
            orionGeniePlusIntroScreenContentV9 = null;
        }
        String accessibility2 = orionGeniePlusIntroScreenContentV9.getDayPrior().getPullToRefresh().getAccessibility();
        MAGenieIntroWithDateModel.MAGenieIntroLearnMoreModel mAGenieIntroLearnMoreModel = new MAGenieIntroWithDateModel.MAGenieIntroLearnMoreModel(learnMoreGeniePlus.getText(), new MAGenieIntroWithDateModel.MAGenieIntroLearnMoreState(this.peptasiaAssetHelper.getPeptasiaIconWithColorAndSize(learnMoreGeniePlus.getCollapsed().getAsset(), null, fValueOf), learnMoreGeniePlus.getCollapsed().getStateDescription()), new MAGenieIntroWithDateModel.MAGenieIntroLearnMoreState(this.peptasiaAssetHelper.getPeptasiaIconWithColorAndSize(learnMoreGeniePlus.getExpanded().getAsset(), null, fValueOf), learnMoreGeniePlus.getExpanded().getStateDescription()), getConfig().getShouldCollapseInfoSection(), mAGenieIntroInformationModel, new OrionGeniePlusV2IntroViewModel$getDisplayStateWithDates$1$1(this));
        TextWithAccessibility primaryCTA = orionGeniePlusIntroScreenContentV5.getPrimaryCTA();
        OrionGeniePlusIntroScreenContentV2 orionGeniePlusIntroScreenContentV10 = this.screenContent;
        if (orionGeniePlusIntroScreenContentV10 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("screenContent");
            orionGeniePlusIntroScreenContentV10 = null;
        }
        TextWithAccessibility textWithAccessibility = orionGeniePlusIntroScreenContentV10.getLoader().getTextWithAccessibility();
        OrionGeniePlusIntroScreenContentV2 orionGeniePlusIntroScreenContentV11 = this.screenContent;
        if (orionGeniePlusIntroScreenContentV11 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("screenContent");
            orionGeniePlusIntroScreenContentV11 = null;
        }
        TextWithAccessibility elapsedLoadingMessage = orionGeniePlusIntroScreenContentV11.getLoader().getElapsedLoadingMessage();
        OrionGeniePlusIntroScreenContentV2 orionGeniePlusIntroScreenContentV12 = this.screenContent;
        if (orionGeniePlusIntroScreenContentV12 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("screenContent");
            orionGeniePlusIntroScreenContentV2 = null;
        } else {
            orionGeniePlusIntroScreenContentV2 = orionGeniePlusIntroScreenContentV12;
        }
        UiState.DayPriorState dayPriorState = new UiState.DayPriorState(screenTitle, states, new MAGenieIntroWithDateModel(asset, accessibility, "\uf8fe", accessibility2, mAGenieIntroDateSelectionSectionModel, mAGenieIntroLearnMoreModel, primaryCTA, textWithAccessibility, elapsedLoadingMessage, orionGeniePlusIntroScreenContentV2.getLoader().getElapsedLoadingMessageThresholdInSeconds()), (isPullToRefresh || defaultDateMenuItemToSelect == null) ? false : true);
        this.analyticsHelper.trackStateIntroScreenLoad(getConfig().getOnboardedIds(), CollectionsKt.emptyList(), "0.00", TimeExtensionsKt.toLocalDate(this.time));
        if (defaultDateMenuItemToSelect != null) {
            onMenuSelectionChanged(defaultDateMenuItemToSelect, isPullToRefresh);
        }
        return dayPriorState;
    }

    static /* synthetic */ UiState.DayPriorState getDisplayStateWithDates$default(OrionGeniePlusV2IntroViewModel orionGeniePlusV2IntroViewModel, OrionGeniePlusAvailableDates orionGeniePlusAvailableDates, boolean z, int i, Object obj) {
        if ((i & 2) != 0) {
            z = false;
        }
        return orionGeniePlusV2IntroViewModel.getDisplayStateWithDates(orionGeniePlusAvailableDates, z);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit getDisplayStateWithDates$lambda$1(OrionGeniePlusV2IntroViewModel orionGeniePlusV2IntroViewModel, MAGenieIntroMenuItemInfoModel mAGenieIntroMenuItemInfoModel) {
        Intrinsics.checkNotNullParameter(mAGenieIntroMenuItemInfoModel, "it");
        onMenuSelectionChanged$default(orionGeniePlusV2IntroViewModel, mAGenieIntroMenuItemInfoModel, false, 2, null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit getDisplayStateWithDates$lambda$2(OrionGeniePlusV2IntroViewModel orionGeniePlusV2IntroViewModel, LocalDate localDate) {
        Intrinsics.checkNotNullParameter(localDate, "it");
        orionGeniePlusV2IntroViewModel.onDateSelectionConfirmed(localDate);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final OrionSomethingWentWrongScreenConfig getSomethingWentWrongScreenConfig() {
        OrionGeniePlusIntroScreenContentV2 orionGeniePlusIntroScreenContentV2 = this.screenContent;
        if (orionGeniePlusIntroScreenContentV2 == null) {
            return null;
        }
        if (orionGeniePlusIntroScreenContentV2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("screenContent");
            orionGeniePlusIntroScreenContentV2 = null;
        }
        OrionCommonScreenContentV2.OrionLoadingFailedError loadingFailedError = orionGeniePlusIntroScreenContentV2.getLoadingFailedError();
        if (loadingFailedError != null) {
            return new OrionSomethingWentWrongScreenConfig(loadingFailedError.getTitle(), loadingFailedError.getDescription(), loadingFailedError.getRetryLinkText(), loadingFailedError.getAssetType());
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final OrionGeniePlusIntroScreenContentV2.OrionGeniePlusUnavailableReasonContent getUnavailableReason(MAGenieIntroMenuItemInfoModel itemToSelect, OrionGeniePlusAvailability availabilityData) {
        OrionGeniePlusAvailability.GenieProductSalesStartDateTimeValue salesStartDateTime;
        LocalDateTime startDateTime;
        OrionGeniePlusAvailability.GenieProductDynamicData dynamicData = availabilityData.getDynamicData();
        LocalTime localTime = (dynamicData == null || (salesStartDateTime = dynamicData.getSalesStartDateTime()) == null || (startDateTime = salesStartDateTime.getStartDateTime()) == null) ? null : startDateTime.toLocalTime();
        String unavailableReason = availabilityData.getUnavailableReason();
        if (unavailableReason == null) {
            return null;
        }
        OrionGeniePlusIntroScreenContentV2 orionGeniePlusIntroScreenContentV2 = this.screenContent;
        if (orionGeniePlusIntroScreenContentV2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("screenContent");
            orionGeniePlusIntroScreenContentV2 = null;
        }
        return orionGeniePlusIntroScreenContentV2.getUnavailableReason(unavailableReason, localTime != null ? LocalDateTime.of(itemToSelect.getDate(), localTime) : null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void onContinueCtaClicked() {
        this.introNavOutputs.navigateToRouting(getConfig(), null);
        Unit unit = Unit.INSTANCE;
        this.analyticsHelper.trackActionPurchaseGeniePlus(getConfig().getOnboardedIds(), "0.00");
    }

    private final void onDateSelectionConfirmed(LocalDate date) {
        this.introNavOutputs.navigateToRouting(getConfig(), date);
        Unit unit = Unit.INSTANCE;
        this.analyticsHelper.trackActionPurchaseGeniePlus(getConfig().getOnboardedIds(), "0.00");
        this.analyticsHelper.trackActionConfirmDate(TimeExtensionsKt.toLocalDate(this.time), this.dateToSelect);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void onLinkAction(GenieIntroLinkType linkType, String deeplinkId) {
        kotlinx.coroutines.i.d(s1.a(this), (CoroutineContext) null, (r0) null, new C01151(linkType, this, deeplinkId, null), 3, (Object) null);
    }

    private final void onMenuSelectionChanged(MAGenieIntroMenuItemInfoModel itemToSelect, boolean isPullToRefresh) {
        kotlinx.coroutines.i.d(s1.a(this), (CoroutineContext) null, (r0) null, new C01161(itemToSelect, isPullToRefresh, null), 3, (Object) null);
    }

    static /* synthetic */ void onMenuSelectionChanged$default(OrionGeniePlusV2IntroViewModel orionGeniePlusV2IntroViewModel, MAGenieIntroMenuItemInfoModel mAGenieIntroMenuItemInfoModel, boolean z, int i, Object obj) {
        if ((i & 2) != 0) {
            z = false;
        }
        orionGeniePlusV2IntroViewModel.onMenuSelectionChanged(mAGenieIntroMenuItemInfoModel, z);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void trackActionSeeEligibleExp() {
        this.analyticsHelper.trackActionSeeEligibleExp(TimeExtensionsKt.toLocalDate(this.time));
        this.analyticsHelper.trackActionIntroSeeExperiences();
    }

    @NotNull
    public final OrionGeniePlusV2IntroFragment.GenieIntroV2WithDateSelectionConfig getConfig() {
        OrionGeniePlusV2IntroFragment.GenieIntroV2WithDateSelectionConfig genieIntroV2WithDateSelectionConfig = this.config;
        if (genieIntroV2WithDateSelectionConfig != null) {
            return genieIntroV2WithDateSelectionConfig;
        }
        Intrinsics.throwUninitializedPropertyAccessException("config");
        return null;
    }

    @NotNull
    public final StateFlow<UiState> getUiStateFlow() {
        return zm0.k.c(this._uiState);
    }

    public final void init(@NotNull OrionGeniePlusV2IntroFragment.GenieIntroV2WithDateSelectionConfig config) {
        Intrinsics.checkNotNullParameter(config, "config");
        setConfig(config);
        if (this.dateToSelect == null) {
            this.dateToSelect = config.getDate();
        }
        kotlinx.coroutines.i.d(s1.a(this), (CoroutineContext) null, (r0) null, new C01141(config, null), 3, (Object) null);
    }

    public final void refresh() {
        fetchAvailableDates(true);
    }

    public final void setConfig(@NotNull OrionGeniePlusV2IntroFragment.GenieIntroV2WithDateSelectionConfig genieIntroV2WithDateSelectionConfig) {
        Intrinsics.checkNotNullParameter(genieIntroV2WithDateSelectionConfig, "<set-?>");
        this.config = genieIntroV2WithDateSelectionConfig;
    }

    @Override // com.disney.wdpro.ma.orion.ui.common.extensions.OrionLocalDateDisplayExtensions
    @NotNull
    public /* bridge */ String toDisplayDateTodayOrTomorrow(@NotNull LocalDate localDate, @NotNull x xVar, @NotNull String str, @NotNull String str2, @NotNull DateTimeFormatter dateTimeFormatter) {
        return super.toDisplayDateTodayOrTomorrow(localDate, xVar, str, str2, dateTimeFormatter);
    }

    public final void trackActionLearnAboutGeniePlus(boolean collapsed) {
        this.analyticsHelper.trackActionLearnAboutGeniePlus(collapsed);
    }
}
