package com.disney.wdpro.mmdp.partyselection;

import androidx.lifecycle.m0;
import androidx.lifecycle.r0;
import androidx.lifecycle.r1;
import androidx.lifecycle.s1;
import com.disney.wdpro.aligator.NavigationEntry;
import com.disney.wdpro.httpclient.j0;
import com.disney.wdpro.ma.support.banner.BannerAction;
import com.disney.wdpro.ma.support.connectivity.errors.NoConnectionException;
import com.disney.wdpro.ma.support.core.data.MAConsumeOnceEvent;
import com.disney.wdpro.ma.support.core.mappers.ModelMapper;
import com.disney.wdpro.ma.support.core.result.Result;
import com.disney.wdpro.ma.support.list_ui.adapter.model.MADiffUtilAdapterItem;
import com.disney.wdpro.mmdp.changetheme.easter.MmdpEasterStateMachine;
import com.disney.wdpro.mmdp.common.analytics.error.MmdpUiErrorsAnalyticsTracker;
import com.disney.wdpro.mmdp.common.analytics.model.MmdpAnalyticsPass;
import com.disney.wdpro.mmdp.common.analytics.product.MmdpAnalyticsProductStringFunctionsKt;
import com.disney.wdpro.mmdp.common.model.FlowType;
import com.disney.wdpro.mmdp.common.model.MmdpUiPass;
import com.disney.wdpro.mmdp.common.navigation.MmdpNavigationEventListener;
import com.disney.wdpro.mmdp.common.navigation.ScreenNavigationHelper;
import com.disney.wdpro.mmdp.data.model.content.MmdpAccessibilityText;
import com.disney.wdpro.mmdp.data.model.content.MmdpNfcDisabledDialogContent;
import com.disney.wdpro.mmdp.data.model.guests.MmdpGuest;
import com.disney.wdpro.mmdp.data.repositories.content.configuration.MmdpConfigurationProvider;
import com.disney.wdpro.mmdp.data.repositories.content.partyselection.MmdpPartySelectionContentRepository;
import com.disney.wdpro.mmdp.errors.banner.MmdpUiErrors;
import com.disney.wdpro.mmdp.nfc.model.MmdpNfcDisabledDialogConfig;
import com.disney.wdpro.mmdp.nfc.ui.MmdpNfcDisabledDialogViewModel;
import com.disney.wdpro.mmdp.partyselection.adapter.GuestSelectionRowDA;
import com.disney.wdpro.mmdp.partyselection.analytics.MmdpPartySelectionAnalyticsHelper;
import com.disney.wdpro.mmdp.partyselection.factory.PartySelectionAdapterModelsFactory;
import com.disney.wdpro.mmdp.partyselection.manager.MmdpPassManager;
import java.util.ArrayList;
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
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.f2;
import kotlinx.coroutines.p0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes20.dex */
@Metadata(d1 = {"\u0000¾\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0000\u0018\u00002\u00020\u0001:\u0001\\B{\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0012\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u00120\u0010\u0012\u0006\u0010\u0015\u001a\u00020\u0014\u0012\u0012\u0010\u0018\u001a\u000e\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\u00170\u0010\u0012\b\u0010\u001a\u001a\u0004\u0018\u00010\u0019¢\u0006\u0004\b\u001b\u0010\u001cJ\u000f\u0010\u001e\u001a\u00020\u001dH\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ\u0017\u0010!\u001a\u00020\u001d2\u0006\u0010 \u001a\u00020\u0016H\u0002¢\u0006\u0004\b!\u0010\"J\u0017\u0010&\u001a\u00020%2\u0006\u0010$\u001a\u00020#H\u0002¢\u0006\u0004\b&\u0010'J\u000f\u0010(\u001a\u00020\u001dH\u0002¢\u0006\u0004\b(\u0010\u001fJ\u000f\u0010)\u001a\u00020\u001dH\u0002¢\u0006\u0004\b)\u0010\u001fJ\u000f\u0010*\u001a\u00020\u001dH\u0002¢\u0006\u0004\b*\u0010\u001fJ\u0015\u0010,\u001a\u00020+2\u0006\u0010 \u001a\u00020\u0016¢\u0006\u0004\b,\u0010-J\u0017\u00100\u001a\u00020\u001d2\b\u0010/\u001a\u0004\u0018\u00010.¢\u0006\u0004\b0\u00101J'\u00105\u001a\u00020\u001d2\u0018\u00104\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001203\u0012\u0004\u0012\u00020\u001d02¢\u0006\u0004\b5\u00106J\r\u00107\u001a\u00020+¢\u0006\u0004\b7\u00108J\u0015\u0010;\u001a\u00020\u001d2\u0006\u0010:\u001a\u000209¢\u0006\u0004\b;\u0010<J\u001b\u0010@\u001a\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00020?0>\u0018\u00010=¢\u0006\u0004\b@\u0010AR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010BR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010CR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010DR\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010ER\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010FR\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010GR\u0014\u0010\u000f\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010HR \u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u00120\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010IR\u0014\u0010\u0015\u001a\u00020\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010JR \u0010\u0018\u001a\u000e\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\u00170\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010IR\u0016\u0010\u001a\u001a\u0004\u0018\u00010\u00198\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010KR\u001a\u0010N\u001a\b\u0012\u0004\u0012\u00020M0L8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bN\u0010OR\u0016\u0010P\u001a\u00020#8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bP\u0010QR\u0016\u0010S\u001a\u00020R8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bS\u0010TR\u0016\u0010 \u001a\u00020\u00168\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b \u0010UR \u0010W\u001a\u000e\u0012\u0004\u0012\u00020V\u0012\u0004\u0012\u00020\u001d028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bW\u0010XR \u0010Y\u001a\u000e\u0012\u0004\u0012\u00020V\u0012\u0004\u0012\u00020\u001d028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bY\u0010XR\u0017\u0010[\u001a\b\u0012\u0004\u0012\u00020M0=8F¢\u0006\u0006\u001a\u0004\bZ\u0010A¨\u0006]"}, d2 = {"Lcom/disney/wdpro/mmdp/partyselection/MmdpPartySelectionViewModel;", "Landroidx/lifecycle/r1;", "Lcom/disney/wdpro/mmdp/partyselection/manager/MmdpPassManager;", "passManager", "Lcom/disney/wdpro/mmdp/data/repositories/content/partyselection/MmdpPartySelectionContentRepository;", "partySelectionContentRepository", "Lcom/disney/wdpro/mmdp/partyselection/factory/PartySelectionAdapterModelsFactory;", "partySelectionModelFactory", "Lcom/disney/wdpro/mmdp/partyselection/analytics/MmdpPartySelectionAnalyticsHelper;", "partySelectionAnalyticsHelper", "Lcom/disney/wdpro/mmdp/data/repositories/content/configuration/MmdpConfigurationProvider;", "configurationProvider", "Lcom/disney/wdpro/mmdp/common/navigation/ScreenNavigationHelper;", "screenNavigationHelper", "Lcom/disney/wdpro/mmdp/partyselection/GPayNavigationEntryProvider;", "gpayNavigationEntryProvider", "Lcom/disney/wdpro/ma/support/core/mappers/ModelMapper;", "Lcom/disney/wdpro/mmdp/common/model/MmdpUiPass;", "Lcom/disney/wdpro/mmdp/common/analytics/model/MmdpAnalyticsPass;", "analyticsPassMapper", "Lcom/disney/wdpro/mmdp/changetheme/easter/MmdpEasterStateMachine;", "easterStateMachine", "Lcom/disney/wdpro/mmdp/common/model/FlowType;", "Lcom/disney/wdpro/mmdp/data/repositories/content/partyselection/MmdpPartySelectionContentRepository$ScreenVariation;", "screenVariationMapper", "Lcom/disney/wdpro/mmdp/nfc/ui/MmdpNfcDisabledDialogViewModel;", "nfcDisabledDialogViewModel", "<init>", "(Lcom/disney/wdpro/mmdp/partyselection/manager/MmdpPassManager;Lcom/disney/wdpro/mmdp/data/repositories/content/partyselection/MmdpPartySelectionContentRepository;Lcom/disney/wdpro/mmdp/partyselection/factory/PartySelectionAdapterModelsFactory;Lcom/disney/wdpro/mmdp/partyselection/analytics/MmdpPartySelectionAnalyticsHelper;Lcom/disney/wdpro/mmdp/data/repositories/content/configuration/MmdpConfigurationProvider;Lcom/disney/wdpro/mmdp/common/navigation/ScreenNavigationHelper;Lcom/disney/wdpro/mmdp/partyselection/GPayNavigationEntryProvider;Lcom/disney/wdpro/ma/support/core/mappers/ModelMapper;Lcom/disney/wdpro/mmdp/changetheme/easter/MmdpEasterStateMachine;Lcom/disney/wdpro/ma/support/core/mappers/ModelMapper;Lcom/disney/wdpro/mmdp/nfc/ui/MmdpNfcDisabledDialogViewModel;)V", "", "initNfcDialog", "()V", "flowType", "retrievePassInformation", "(Lcom/disney/wdpro/mmdp/common/model/FlowType;)V", "", "maxPartySelectionReached", "Lcom/disney/wdpro/mmdp/partyselection/MmdpPartySelectionViewModel$PartySelectionStates$PresentPassList;", "updateUi", "(Z)Lcom/disney/wdpro/mmdp/partyselection/MmdpPartySelectionViewModel$PartySelectionStates$PresentPassList;", "retryPassInformationRetrieval", "checkForMaxPartySelection", "retrySave", "Lkotlinx/coroutines/f2;", "initView", "(Lcom/disney/wdpro/mmdp/common/model/FlowType;)Lkotlinx/coroutines/f2;", "", "themeId", "newThemeSelected", "(Ljava/lang/String;)V", "Lkotlin/Function1;", "", "nextStepNavigation", "navigateToNextStepIfNeeded", "(Lkotlin/jvm/functions/Function1;)V", "onSaveCtaClicked", "()Lkotlinx/coroutines/f2;", "Lcom/disney/wdpro/mmdp/common/navigation/MmdpNavigationEventListener$NavigationEvent;", "event", "onBackPressed", "(Lcom/disney/wdpro/mmdp/common/navigation/MmdpNavigationEventListener$NavigationEvent;)V", "Landroidx/lifecycle/m0;", "Lcom/disney/wdpro/ma/support/core/data/MAConsumeOnceEvent;", "Lcom/disney/wdpro/mmdp/nfc/model/MmdpNfcDisabledDialogConfig;", "getNfcDisabledEventLiveData", "()Landroidx/lifecycle/m0;", "Lcom/disney/wdpro/mmdp/partyselection/manager/MmdpPassManager;", "Lcom/disney/wdpro/mmdp/data/repositories/content/partyselection/MmdpPartySelectionContentRepository;", "Lcom/disney/wdpro/mmdp/partyselection/factory/PartySelectionAdapterModelsFactory;", "Lcom/disney/wdpro/mmdp/partyselection/analytics/MmdpPartySelectionAnalyticsHelper;", "Lcom/disney/wdpro/mmdp/data/repositories/content/configuration/MmdpConfigurationProvider;", "Lcom/disney/wdpro/mmdp/common/navigation/ScreenNavigationHelper;", "Lcom/disney/wdpro/mmdp/partyselection/GPayNavigationEntryProvider;", "Lcom/disney/wdpro/ma/support/core/mappers/ModelMapper;", "Lcom/disney/wdpro/mmdp/changetheme/easter/MmdpEasterStateMachine;", "Lcom/disney/wdpro/mmdp/nfc/ui/MmdpNfcDisabledDialogViewModel;", "Landroidx/lifecycle/r0;", "Lcom/disney/wdpro/mmdp/partyselection/MmdpPartySelectionViewModel$PartySelectionStates;", "_partySelectionStateModel", "Landroidx/lifecycle/r0;", "navigatedToGooglePay", "Z", "Lcom/disney/wdpro/mmdp/data/repositories/content/partyselection/MmdpPartySelectionContentRepository$MmdpPartySelectionScreenVariationContent;", "screenContent", "Lcom/disney/wdpro/mmdp/data/repositories/content/partyselection/MmdpPartySelectionContentRepository$MmdpPartySelectionScreenVariationContent;", "Lcom/disney/wdpro/mmdp/common/model/FlowType;", "Lcom/disney/wdpro/mmdp/partyselection/adapter/GuestSelectionRowDA$Model;", "userSelectionListener", "Lkotlin/jvm/functions/Function1;", "changeThemeClickListener", "getPartySelectionStateModel", "partySelectionStateModel", "PartySelectionStates", "mmdp-lib_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nMmdpPartySelectionViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MmdpPartySelectionViewModel.kt\ncom/disney/wdpro/mmdp/partyselection/MmdpPartySelectionViewModel\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,267:1\n1563#2:268\n1634#2,3:269\n*S KotlinDebug\n*F\n+ 1 MmdpPartySelectionViewModel.kt\ncom/disney/wdpro/mmdp/partyselection/MmdpPartySelectionViewModel\n*L\n215#1:268\n215#1:269,3\n*E\n"})
public final class MmdpPartySelectionViewModel extends r1 {

    @NotNull
    private final r0<PartySelectionStates> _partySelectionStateModel;

    @NotNull
    private final ModelMapper<MmdpUiPass, MmdpAnalyticsPass> analyticsPassMapper;

    @NotNull
    private final Function1<GuestSelectionRowDA.Model, Unit> changeThemeClickListener;

    @NotNull
    private final MmdpConfigurationProvider configurationProvider;

    @NotNull
    private final MmdpEasterStateMachine easterStateMachine;
    private FlowType flowType;

    @NotNull
    private final GPayNavigationEntryProvider gpayNavigationEntryProvider;
    private boolean navigatedToGooglePay;

    @Nullable
    private final MmdpNfcDisabledDialogViewModel nfcDisabledDialogViewModel;

    @NotNull
    private final MmdpPartySelectionAnalyticsHelper partySelectionAnalyticsHelper;

    @NotNull
    private final MmdpPartySelectionContentRepository partySelectionContentRepository;

    @NotNull
    private final PartySelectionAdapterModelsFactory partySelectionModelFactory;

    @NotNull
    private final MmdpPassManager passManager;
    private MmdpPartySelectionContentRepository.MmdpPartySelectionScreenVariationContent screenContent;

    @NotNull
    private final ScreenNavigationHelper screenNavigationHelper;

    @NotNull
    private final ModelMapper<FlowType, MmdpPartySelectionContentRepository.ScreenVariation> screenVariationMapper;

    @NotNull
    private final Function1<GuestSelectionRowDA.Model, Unit> userSelectionListener;

    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b0\u0018\u00002\u00020\u0001:\b\u0004\u0005\u0006\u0007\b\t\n\u000bB\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\b\f\r\u000e\u000f\u0010\u0011\u0012\u0013¨\u0006\u0014"}, d2 = {"Lcom/disney/wdpro/mmdp/partyselection/MmdpPartySelectionViewModel$PartySelectionStates;", "", "<init>", "()V", "ScreenContentRetrieved", "PresentPassList", "SomePassesWithErrorsState", "PresentEaster", "WaitForThemeChangeState", "ReadyForGoogleState", "ErrorState", "LoadingState", "Lcom/disney/wdpro/mmdp/partyselection/MmdpPartySelectionViewModel$PartySelectionStates$ErrorState;", "Lcom/disney/wdpro/mmdp/partyselection/MmdpPartySelectionViewModel$PartySelectionStates$LoadingState;", "Lcom/disney/wdpro/mmdp/partyselection/MmdpPartySelectionViewModel$PartySelectionStates$PresentEaster;", "Lcom/disney/wdpro/mmdp/partyselection/MmdpPartySelectionViewModel$PartySelectionStates$PresentPassList;", "Lcom/disney/wdpro/mmdp/partyselection/MmdpPartySelectionViewModel$PartySelectionStates$ReadyForGoogleState;", "Lcom/disney/wdpro/mmdp/partyselection/MmdpPartySelectionViewModel$PartySelectionStates$ScreenContentRetrieved;", "Lcom/disney/wdpro/mmdp/partyselection/MmdpPartySelectionViewModel$PartySelectionStates$SomePassesWithErrorsState;", "Lcom/disney/wdpro/mmdp/partyselection/MmdpPartySelectionViewModel$PartySelectionStates$WaitForThemeChangeState;", "mmdp-lib_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
    public static abstract class PartySelectionStates {

        @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0016\b\u0002\u0010\u0004\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0005¢\u0006\u0004\b\b\u0010\tR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u001f\u0010\u0004\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"Lcom/disney/wdpro/mmdp/partyselection/MmdpPartySelectionViewModel$PartySelectionStates$ErrorState;", "Lcom/disney/wdpro/mmdp/partyselection/MmdpPartySelectionViewModel$PartySelectionStates;", "errorType", "Lcom/disney/wdpro/mmdp/errors/banner/MmdpUiErrors;", "bannerActionListener", "Lkotlin/Function1;", "Lcom/disney/wdpro/ma/support/banner/BannerAction;", "", "<init>", "(Lcom/disney/wdpro/mmdp/errors/banner/MmdpUiErrors;Lkotlin/jvm/functions/Function1;)V", "getErrorType", "()Lcom/disney/wdpro/mmdp/errors/banner/MmdpUiErrors;", "getBannerActionListener", "()Lkotlin/jvm/functions/Function1;", "mmdp-lib_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
        public static final class ErrorState extends PartySelectionStates {

            @Nullable
            private final Function1<BannerAction, Unit> bannerActionListener;

            @NotNull
            private final MmdpUiErrors errorType;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public ErrorState(@NotNull MmdpUiErrors mmdpUiErrors, @Nullable Function1<? super BannerAction, Unit> function1) {
                super(null);
                Intrinsics.checkNotNullParameter(mmdpUiErrors, "errorType");
                this.errorType = mmdpUiErrors;
                this.bannerActionListener = function1;
            }

            @Nullable
            public final Function1<BannerAction, Unit> getBannerActionListener() {
                return this.bannerActionListener;
            }

            @NotNull
            public final MmdpUiErrors getErrorType() {
                return this.errorType;
            }

            public /* synthetic */ ErrorState(MmdpUiErrors mmdpUiErrors, Function1 function1, int i, DefaultConstructorMarker defaultConstructorMarker) {
                this(mmdpUiErrors, (i & 2) != 0 ? null : function1);
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/wdpro/mmdp/partyselection/MmdpPartySelectionViewModel$PartySelectionStates$LoadingState;", "Lcom/disney/wdpro/mmdp/partyselection/MmdpPartySelectionViewModel$PartySelectionStates;", "<init>", "()V", "mmdp-lib_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
        public static final class LoadingState extends PartySelectionStates {

            @NotNull
            public static final LoadingState INSTANCE = new LoadingState();

            private LoadingState() {
                super(null);
            }
        }

        @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u001d\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bR\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"Lcom/disney/wdpro/mmdp/partyselection/MmdpPartySelectionViewModel$PartySelectionStates$PresentEaster;", "Lcom/disney/wdpro/mmdp/partyselection/MmdpPartySelectionViewModel$PartySelectionStates;", "guestList", "", "Lcom/disney/wdpro/ma/support/list_ui/adapter/model/MADiffUtilAdapterItem;", "easterEggLottieUrl", "", "<init>", "(Ljava/util/List;Ljava/lang/String;)V", "getGuestList", "()Ljava/util/List;", "getEasterEggLottieUrl", "()Ljava/lang/String;", "mmdp-lib_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
        public static final class PresentEaster extends PartySelectionStates {

            @NotNull
            private final String easterEggLottieUrl;

            @NotNull
            private final List<MADiffUtilAdapterItem> guestList;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public PresentEaster(@NotNull List<? extends MADiffUtilAdapterItem> list, @NotNull String str) {
                super(null);
                Intrinsics.checkNotNullParameter(list, "guestList");
                Intrinsics.checkNotNullParameter(str, "easterEggLottieUrl");
                this.guestList = list;
                this.easterEggLottieUrl = str;
            }

            @NotNull
            public final String getEasterEggLottieUrl() {
                return this.easterEggLottieUrl;
            }

            @NotNull
            public final List<MADiffUtilAdapterItem> getGuestList() {
                return this.guestList;
            }
        }

        @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0005\u0010\u0006R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/disney/wdpro/mmdp/partyselection/MmdpPartySelectionViewModel$PartySelectionStates$PresentPassList;", "Lcom/disney/wdpro/mmdp/partyselection/MmdpPartySelectionViewModel$PartySelectionStates;", "viewList", "", "Lcom/disney/wdpro/ma/support/list_ui/adapter/model/MADiffUtilAdapterItem;", "<init>", "(Ljava/util/List;)V", "getViewList", "()Ljava/util/List;", "mmdp-lib_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
        public static final class PresentPassList extends PartySelectionStates {

            @NotNull
            private final List<MADiffUtilAdapterItem> viewList;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public PresentPassList(@NotNull List<? extends MADiffUtilAdapterItem> list) {
                super(null);
                Intrinsics.checkNotNullParameter(list, "viewList");
                this.viewList = list;
            }

            @NotNull
            public final List<MADiffUtilAdapterItem> getViewList() {
                return this.viewList;
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/wdpro/mmdp/partyselection/MmdpPartySelectionViewModel$PartySelectionStates$ReadyForGoogleState;", "Lcom/disney/wdpro/mmdp/partyselection/MmdpPartySelectionViewModel$PartySelectionStates;", "<init>", "()V", "mmdp-lib_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
        public static final class ReadyForGoogleState extends PartySelectionStates {

            @NotNull
            public static final ReadyForGoogleState INSTANCE = new ReadyForGoogleState();

            private ReadyForGoogleState() {
                super(null);
            }
        }

        @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\n"}, d2 = {"Lcom/disney/wdpro/mmdp/partyselection/MmdpPartySelectionViewModel$PartySelectionStates$ScreenContentRetrieved;", "Lcom/disney/wdpro/mmdp/partyselection/MmdpPartySelectionViewModel$PartySelectionStates;", "headerTitle", "", "headerTitleAccessibility", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getHeaderTitle", "()Ljava/lang/String;", "getHeaderTitleAccessibility", "mmdp-lib_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
        public static final class ScreenContentRetrieved extends PartySelectionStates {

            @NotNull
            private final String headerTitle;

            @NotNull
            private final String headerTitleAccessibility;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public ScreenContentRetrieved(@NotNull String str, @NotNull String str2) {
                super(null);
                Intrinsics.checkNotNullParameter(str, "headerTitle");
                Intrinsics.checkNotNullParameter(str2, "headerTitleAccessibility");
                this.headerTitle = str;
                this.headerTitleAccessibility = str2;
            }

            @NotNull
            public final String getHeaderTitle() {
                return this.headerTitle;
            }

            @NotNull
            public final String getHeaderTitleAccessibility() {
                return this.headerTitleAccessibility;
            }
        }

        @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u001d\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bR\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"Lcom/disney/wdpro/mmdp/partyselection/MmdpPartySelectionViewModel$PartySelectionStates$SomePassesWithErrorsState;", "Lcom/disney/wdpro/mmdp/partyselection/MmdpPartySelectionViewModel$PartySelectionStates;", "viewList", "", "Lcom/disney/wdpro/ma/support/list_ui/adapter/model/MADiffUtilAdapterItem;", "errorType", "Lcom/disney/wdpro/mmdp/errors/banner/MmdpUiErrors;", "<init>", "(Ljava/util/List;Lcom/disney/wdpro/mmdp/errors/banner/MmdpUiErrors;)V", "getViewList", "()Ljava/util/List;", "getErrorType", "()Lcom/disney/wdpro/mmdp/errors/banner/MmdpUiErrors;", "mmdp-lib_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
        public static final class SomePassesWithErrorsState extends PartySelectionStates {

            @NotNull
            private final MmdpUiErrors errorType;

            @NotNull
            private final List<MADiffUtilAdapterItem> viewList;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public SomePassesWithErrorsState(@NotNull List<? extends MADiffUtilAdapterItem> list, @NotNull MmdpUiErrors mmdpUiErrors) {
                super(null);
                Intrinsics.checkNotNullParameter(list, "viewList");
                Intrinsics.checkNotNullParameter(mmdpUiErrors, "errorType");
                this.viewList = list;
                this.errorType = mmdpUiErrors;
            }

            @NotNull
            public final MmdpUiErrors getErrorType() {
                return this.errorType;
            }

            @NotNull
            public final List<MADiffUtilAdapterItem> getViewList() {
                return this.viewList;
            }
        }

        @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lcom/disney/wdpro/mmdp/partyselection/MmdpPartySelectionViewModel$PartySelectionStates$WaitForThemeChangeState;", "Lcom/disney/wdpro/mmdp/partyselection/MmdpPartySelectionViewModel$PartySelectionStates;", "currentDesignId", "", "currentGuest", "Lcom/disney/wdpro/mmdp/data/model/guests/MmdpGuest;", "<init>", "(Ljava/lang/String;Lcom/disney/wdpro/mmdp/data/model/guests/MmdpGuest;)V", "getCurrentDesignId", "()Ljava/lang/String;", "getCurrentGuest", "()Lcom/disney/wdpro/mmdp/data/model/guests/MmdpGuest;", "mmdp-lib_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
        public static final class WaitForThemeChangeState extends PartySelectionStates {

            @NotNull
            private final String currentDesignId;

            @NotNull
            private final MmdpGuest currentGuest;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public WaitForThemeChangeState(@NotNull String str, @NotNull MmdpGuest mmdpGuest) {
                super(null);
                Intrinsics.checkNotNullParameter(str, "currentDesignId");
                Intrinsics.checkNotNullParameter(mmdpGuest, "currentGuest");
                this.currentDesignId = str;
                this.currentGuest = mmdpGuest;
            }

            @NotNull
            public final String getCurrentDesignId() {
                return this.currentDesignId;
            }

            @NotNull
            public final MmdpGuest getCurrentGuest() {
                return this.currentGuest;
            }
        }

        public /* synthetic */ PartySelectionStates(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private PartySelectionStates() {
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.mmdp.partyselection.MmdpPartySelectionViewModel$initView$1, reason: invalid class name */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.mmdp.partyselection.MmdpPartySelectionViewModel$initView$1", f = "MmdpPartySelectionViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE)
    static final class AnonymousClass1 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        final /* synthetic */ FlowType $flowType;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(FlowType flowType, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$flowType = flowType;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invokeSuspend$lambda$0(MmdpPartySelectionViewModel mmdpPartySelectionViewModel, BannerAction bannerAction) {
            if (bannerAction instanceof BannerAction.Dismiss) {
                mmdpPartySelectionViewModel.screenNavigationHelper.navigateOneStepBack();
            }
            return Unit.INSTANCE;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return MmdpPartySelectionViewModel.this.new AnonymousClass1(this.$flowType, continuation);
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
        public final Object invokeSuspend(Object obj) throws NoWhenBranchMatchedException {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            MmdpPartySelectionViewModel.this.flowType = this.$flowType;
            Result.Success partySelectionContent = MmdpPartySelectionViewModel.this.partySelectionContentRepository.getPartySelectionContent((MmdpPartySelectionContentRepository.ScreenVariation) MmdpPartySelectionViewModel.this.screenVariationMapper.map(this.$flowType));
            MmdpPartySelectionContentRepository.MmdpPartySelectionScreenVariationContent mmdpPartySelectionScreenVariationContent = null;
            if (partySelectionContent instanceof Result.Success) {
                MmdpPartySelectionViewModel.this.screenContent = (MmdpPartySelectionContentRepository.MmdpPartySelectionScreenVariationContent) partySelectionContent.getData();
                MmdpPartySelectionContentRepository.MmdpPartySelectionScreenVariationContent mmdpPartySelectionScreenVariationContent2 = MmdpPartySelectionViewModel.this.screenContent;
                if (mmdpPartySelectionScreenVariationContent2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("screenContent");
                } else {
                    mmdpPartySelectionScreenVariationContent = mmdpPartySelectionScreenVariationContent2;
                }
                MmdpAccessibilityText screenTitle = mmdpPartySelectionScreenVariationContent.getCommonContent().getScreenTitle();
                MmdpPartySelectionViewModel.this._partySelectionStateModel.setValue(new PartySelectionStates.ScreenContentRetrieved(screenTitle.getText(), screenTitle.getAccessibilityText()));
                MmdpPartySelectionViewModel.this.initNfcDialog();
                MmdpPartySelectionViewModel.this.retrievePassInformation(this.$flowType);
            } else {
                if (!(partySelectionContent instanceof Result.Failure)) {
                    throw new NoWhenBranchMatchedException();
                }
                r0 r0Var = MmdpPartySelectionViewModel.this._partySelectionStateModel;
                MmdpUiErrors.General general = new MmdpUiErrors.General(false, 1, null);
                final MmdpPartySelectionViewModel mmdpPartySelectionViewModel = MmdpPartySelectionViewModel.this;
                r0Var.setValue(new PartySelectionStates.ErrorState(general, new Function1() { // from class: com.disney.wdpro.mmdp.partyselection.g
                    public final Object invoke(Object obj2) {
                        return MmdpPartySelectionViewModel.AnonymousClass1.invokeSuspend$lambda$0(mmdpPartySelectionViewModel, (BannerAction) obj2);
                    }
                }));
            }
            return Unit.INSTANCE;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.mmdp.partyselection.MmdpPartySelectionViewModel$onSaveCtaClicked$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.mmdp.partyselection.MmdpPartySelectionViewModel$onSaveCtaClicked$1", f = "MmdpPartySelectionViewModel.kt", i = {0}, l = {231}, m = "invokeSuspend", n = {"selectedPasses"}, s = {"L$0"}, v = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE)
    @SourceDebugExtension({"SMAP\nMmdpPartySelectionViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MmdpPartySelectionViewModel.kt\ncom/disney/wdpro/mmdp/partyselection/MmdpPartySelectionViewModel$onSaveCtaClicked$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,267:1\n1#2:268\n*E\n"})
    static final class C00111 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        Object L$0;
        Object L$1;
        int label;

        C00111(Continuation<? super C00111> continuation) {
            super(2, continuation);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invokeSuspend$lambda$2(MmdpPartySelectionViewModel mmdpPartySelectionViewModel, BannerAction bannerAction) {
            if (bannerAction instanceof BannerAction.Retry) {
                mmdpPartySelectionViewModel.retrySave();
            }
            return Unit.INSTANCE;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return MmdpPartySelectionViewModel.this.new C00111(continuation);
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
        public final Object invokeSuspend(Object obj) throws NoWhenBranchMatchedException {
            r0 r0Var;
            Object errorState;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            int i2 = 2;
            Integer num = null;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                List<MmdpUiPass> selectedPasses = MmdpPartySelectionViewModel.this.passManager.getSelectedPasses();
                if (selectedPasses.isEmpty()) {
                    r0 r0Var2 = MmdpPartySelectionViewModel.this._partySelectionStateModel;
                    PartySelectionStates.ErrorState errorState2 = new PartySelectionStates.ErrorState(MmdpUiErrors.NoGuestSelected.INSTANCE, num, i2, num);
                    MmdpUiErrorsAnalyticsTracker.trackError$default(MmdpPartySelectionViewModel.this.partySelectionAnalyticsHelper, errorState2.getErrorType(), null, 2, null);
                    r0Var2.setValue(errorState2);
                } else {
                    MmdpPartySelectionViewModel.this._partySelectionStateModel.setValue(PartySelectionStates.LoadingState.INSTANCE);
                    r0 r0Var3 = MmdpPartySelectionViewModel.this._partySelectionStateModel;
                    MmdpPassManager mmdpPassManager = MmdpPartySelectionViewModel.this.passManager;
                    this.L$0 = SpillingKt.nullOutSpilledVariable(selectedPasses);
                    this.L$1 = r0Var3;
                    this.label = 1;
                    obj = mmdpPassManager.saveAllPasses(this);
                    if (obj == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    r0Var = r0Var3;
                }
                MmdpPartySelectionViewModel.this.partySelectionAnalyticsHelper.trackGooglePayClickAction(MmdpPartySelectionViewModel.this.passManager.getCompletePassList());
                return Unit.INSTANCE;
            }
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            r0Var = (r0) this.L$1;
            ResultKt.throwOnFailure(obj);
            Result.Success success = (Result) obj;
            if (success instanceof Result.Success) {
                NavigationEntry<?> gPayNavigationEntry = MmdpPartySelectionViewModel.this.gpayNavigationEntryProvider.getGPayNavigationEntry((String) success.getData());
                if (gPayNavigationEntry != null) {
                    com.disney.wdpro.aligator.c navigator = MmdpPartySelectionViewModel.this.screenNavigationHelper.getNavigator();
                    if (navigator != null) {
                        navigator.o(gPayNavigationEntry);
                    }
                    MmdpPartySelectionViewModel.this.navigatedToGooglePay = true;
                    errorState = PartySelectionStates.ReadyForGoogleState.INSTANCE;
                } else {
                    errorState = new PartySelectionStates.ErrorState(new MmdpUiErrors.General(false, 1, null), num, i2, num);
                }
            } else {
                if (!(success instanceof Result.Failure)) {
                    throw new NoWhenBranchMatchedException();
                }
                j0 exception = ((Result.Failure) success).getException();
                if (exception instanceof NoConnectionException) {
                    PartySelectionStates.ErrorState errorState3 = new PartySelectionStates.ErrorState(MmdpUiErrors.ConnectionError.INSTANCE, num, i2, num);
                    MmdpUiErrorsAnalyticsTracker.trackError$default(MmdpPartySelectionViewModel.this.partySelectionAnalyticsHelper, errorState3.getErrorType(), null, 2, null);
                    errorState = errorState3;
                } else {
                    MmdpUiErrors.FailToAddToWallet failToAddToWallet = MmdpUiErrors.FailToAddToWallet.INSTANCE;
                    final MmdpPartySelectionViewModel mmdpPartySelectionViewModel = MmdpPartySelectionViewModel.this;
                    PartySelectionStates.ErrorState errorState4 = new PartySelectionStates.ErrorState(failToAddToWallet, new Function1() { // from class: com.disney.wdpro.mmdp.partyselection.h
                        public final Object invoke(Object obj2) {
                            return MmdpPartySelectionViewModel.C00111.invokeSuspend$lambda$2(mmdpPartySelectionViewModel, (BannerAction) obj2);
                        }
                    });
                    MmdpPartySelectionViewModel mmdpPartySelectionViewModel2 = MmdpPartySelectionViewModel.this;
                    j0 j0Var = exception instanceof j0 ? exception : null;
                    mmdpPartySelectionViewModel2.partySelectionAnalyticsHelper.trackError(errorState4.getErrorType(), j0Var != null ? Boxing.boxInt(j0Var.getStatusCode()) : null);
                    errorState = errorState4;
                }
            }
            r0Var.setValue(errorState);
            MmdpPartySelectionViewModel.this.partySelectionAnalyticsHelper.trackGooglePayClickAction(MmdpPartySelectionViewModel.this.passManager.getCompletePassList());
            return Unit.INSTANCE;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.mmdp.partyselection.MmdpPartySelectionViewModel$retrievePassInformation$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.mmdp.partyselection.MmdpPartySelectionViewModel$retrievePassInformation$1", f = "MmdpPartySelectionViewModel.kt", i = {}, l = {134}, m = "invokeSuspend", n = {}, s = {}, v = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE)
    static final class C00121 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        final /* synthetic */ FlowType $flowType;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C00121(FlowType flowType, Continuation<? super C00121> continuation) {
            super(2, continuation);
            this.$flowType = flowType;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invokeSuspend$lambda$0(MmdpPartySelectionViewModel mmdpPartySelectionViewModel, BannerAction bannerAction) {
            if (bannerAction instanceof BannerAction.Retry) {
                mmdpPartySelectionViewModel.retryPassInformationRetrieval();
            }
            return Unit.INSTANCE;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return MmdpPartySelectionViewModel.this.new C00121(this.$flowType, continuation);
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
        public final Object invokeSuspend(Object obj) throws NoWhenBranchMatchedException {
            PartySelectionStates.ErrorState errorState;
            Object somePassesWithErrorsState;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                MmdpPassManager mmdpPassManager = MmdpPartySelectionViewModel.this.passManager;
                FlowType flowType = this.$flowType;
                this.label = 1;
                obj = mmdpPassManager.init(flowType, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            Result.Success success = (Result) obj;
            if (success instanceof Result.Success) {
                MmdpPartySelectionViewModel.this.partySelectionAnalyticsHelper.trackState(MmdpPartySelectionViewModel.this.passManager.getCompletePassList());
                PartySelectionStates.PresentPassList presentPassListUpdateUi = MmdpPartySelectionViewModel.this.updateUi(false);
                r0 r0Var = MmdpPartySelectionViewModel.this._partySelectionStateModel;
                if (success.getData() instanceof MmdpPassManager.InitializationResult.SuccessfulWithWarnings) {
                    somePassesWithErrorsState = presentPassListUpdateUi;
                    somePassesWithErrorsState = new PartySelectionStates.SomePassesWithErrorsState(presentPassListUpdateUi.getViewList(), MmdpUiErrors.SomePassesHaveErrors.INSTANCE);
                }
                somePassesWithErrorsState = presentPassListUpdateUi;
                r0Var.setValue(somePassesWithErrorsState);
            } else {
                if (!(success instanceof Result.Failure)) {
                    throw new NoWhenBranchMatchedException();
                }
                r0 r0Var2 = MmdpPartySelectionViewModel.this._partySelectionStateModel;
                j0 exception = ((Result.Failure) success).getException();
                Integer num = null;
                if (exception instanceof NoConnectionException) {
                    errorState = new PartySelectionStates.ErrorState(MmdpUiErrors.ConnectionError.INSTANCE, num, 2, num);
                } else {
                    MmdpUiErrors.General general = new MmdpUiErrors.General(true);
                    final MmdpPartySelectionViewModel mmdpPartySelectionViewModel = MmdpPartySelectionViewModel.this;
                    PartySelectionStates.ErrorState errorState2 = new PartySelectionStates.ErrorState(general, new Function1() { // from class: com.disney.wdpro.mmdp.partyselection.i
                        public final Object invoke(Object obj2) {
                            return MmdpPartySelectionViewModel.C00121.invokeSuspend$lambda$0(mmdpPartySelectionViewModel, (BannerAction) obj2);
                        }
                    });
                    MmdpPartySelectionViewModel mmdpPartySelectionViewModel2 = MmdpPartySelectionViewModel.this;
                    j0 j0Var = exception instanceof j0 ? exception : null;
                    mmdpPartySelectionViewModel2.partySelectionAnalyticsHelper.trackError(errorState2.getErrorType(), j0Var != null ? Boxing.boxInt(j0Var.getStatusCode()) : null);
                    errorState = errorState2;
                }
                r0Var2.setValue(errorState);
            }
            return Unit.INSTANCE;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Inject
    public MmdpPartySelectionViewModel(@NotNull MmdpPassManager mmdpPassManager, @NotNull MmdpPartySelectionContentRepository mmdpPartySelectionContentRepository, @NotNull PartySelectionAdapterModelsFactory partySelectionAdapterModelsFactory, @NotNull MmdpPartySelectionAnalyticsHelper mmdpPartySelectionAnalyticsHelper, @NotNull MmdpConfigurationProvider mmdpConfigurationProvider, @NotNull ScreenNavigationHelper screenNavigationHelper, @NotNull GPayNavigationEntryProvider gPayNavigationEntryProvider, @NotNull ModelMapper<MmdpUiPass, MmdpAnalyticsPass> modelMapper, @NotNull MmdpEasterStateMachine mmdpEasterStateMachine, @NotNull ModelMapper<FlowType, MmdpPartySelectionContentRepository.ScreenVariation> modelMapper2, @Nullable MmdpNfcDisabledDialogViewModel mmdpNfcDisabledDialogViewModel) {
        Intrinsics.checkNotNullParameter(mmdpPassManager, "passManager");
        Intrinsics.checkNotNullParameter(mmdpPartySelectionContentRepository, "partySelectionContentRepository");
        Intrinsics.checkNotNullParameter(partySelectionAdapterModelsFactory, "partySelectionModelFactory");
        Intrinsics.checkNotNullParameter(mmdpPartySelectionAnalyticsHelper, "partySelectionAnalyticsHelper");
        Intrinsics.checkNotNullParameter(mmdpConfigurationProvider, "configurationProvider");
        Intrinsics.checkNotNullParameter(screenNavigationHelper, "screenNavigationHelper");
        Intrinsics.checkNotNullParameter(gPayNavigationEntryProvider, "gpayNavigationEntryProvider");
        Intrinsics.checkNotNullParameter(modelMapper, "analyticsPassMapper");
        Intrinsics.checkNotNullParameter(mmdpEasterStateMachine, "easterStateMachine");
        Intrinsics.checkNotNullParameter(modelMapper2, "screenVariationMapper");
        this.passManager = mmdpPassManager;
        this.partySelectionContentRepository = mmdpPartySelectionContentRepository;
        this.partySelectionModelFactory = partySelectionAdapterModelsFactory;
        this.partySelectionAnalyticsHelper = mmdpPartySelectionAnalyticsHelper;
        this.configurationProvider = mmdpConfigurationProvider;
        this.screenNavigationHelper = screenNavigationHelper;
        this.gpayNavigationEntryProvider = gPayNavigationEntryProvider;
        this.analyticsPassMapper = modelMapper;
        this.easterStateMachine = mmdpEasterStateMachine;
        this.screenVariationMapper = modelMapper2;
        this.nfcDisabledDialogViewModel = mmdpNfcDisabledDialogViewModel;
        this._partySelectionStateModel = new r0<>();
        this.userSelectionListener = new Function1() { // from class: com.disney.wdpro.mmdp.partyselection.e
            public final Object invoke(Object obj) {
                return MmdpPartySelectionViewModel.userSelectionListener$lambda$0(this.a, (GuestSelectionRowDA.Model) obj);
            }
        };
        this.changeThemeClickListener = new Function1() { // from class: com.disney.wdpro.mmdp.partyselection.f
            public final Object invoke(Object obj) {
                return MmdpPartySelectionViewModel.changeThemeClickListener$lambda$0(this.a, (GuestSelectionRowDA.Model) obj);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit changeThemeClickListener$lambda$0(MmdpPartySelectionViewModel mmdpPartySelectionViewModel, GuestSelectionRowDA.Model model) {
        Intrinsics.checkNotNullParameter(model, "passView");
        mmdpPartySelectionViewModel.passManager.onPassEvent(new MmdpPassManager.PassEvent.PassSelectedForThemeChange(model.getPass().getId()));
        mmdpPartySelectionViewModel._partySelectionStateModel.setValue(new PartySelectionStates.WaitForThemeChangeState(model.getPass().getTheme().getThemeId(), model.getPass().getOwner()));
        mmdpPartySelectionViewModel.partySelectionAnalyticsHelper.trackChangeThemeAction();
        return Unit.INSTANCE;
    }

    private final void checkForMaxPartySelection() {
        int maxPartySizeForSelection = this.configurationProvider.getMaxPartySizeForSelection();
        this._partySelectionStateModel.setValue(updateUi(this.passManager.getSelectedPasses().size() >= maxPartySizeForSelection));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void initNfcDialog() {
        MmdpNfcDisabledDialogContent nfcDisabledDialog;
        MmdpNfcDisabledDialogViewModel mmdpNfcDisabledDialogViewModel = this.nfcDisabledDialogViewModel;
        if (mmdpNfcDisabledDialogViewModel != null) {
            MmdpPartySelectionContentRepository.MmdpPartySelectionScreenVariationContent mmdpPartySelectionScreenVariationContent = this.screenContent;
            if (mmdpPartySelectionScreenVariationContent == null) {
                Intrinsics.throwUninitializedPropertyAccessException("screenContent");
                mmdpPartySelectionScreenVariationContent = null;
            }
            MmdpPartySelectionContentRepository.MmdpPartySelectionScreenVariationContent.MmdpEnrollmentScreenVariationContent mmdpEnrollmentScreenVariationContent = mmdpPartySelectionScreenVariationContent instanceof MmdpPartySelectionContentRepository.MmdpPartySelectionScreenVariationContent.MmdpEnrollmentScreenVariationContent ? (MmdpPartySelectionContentRepository.MmdpPartySelectionScreenVariationContent.MmdpEnrollmentScreenVariationContent) mmdpPartySelectionScreenVariationContent : null;
            if (mmdpEnrollmentScreenVariationContent == null || (nfcDisabledDialog = mmdpEnrollmentScreenVariationContent.getNfcDisabledDialog()) == null) {
                return;
            }
            mmdpNfcDisabledDialogViewModel.init(nfcDisabledDialog);
            mmdpNfcDisabledDialogViewModel.checkNfcState();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void retrievePassInformation(FlowType flowType) {
        kotlinx.coroutines.i.d(s1.a(this), (CoroutineContext) null, (kotlinx.coroutines.r0) null, new C00121(flowType, null), 3, (Object) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void retryPassInformationRetrieval() {
        FlowType flowType = this.flowType;
        if (flowType == null) {
            Intrinsics.throwUninitializedPropertyAccessException("flowType");
            flowType = null;
        }
        retrievePassInformation(flowType);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void retrySave() {
        onSaveCtaClicked();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final PartySelectionStates.PresentPassList updateUi(boolean maxPartySelectionReached) {
        PartySelectionAdapterModelsFactory partySelectionAdapterModelsFactory = this.partySelectionModelFactory;
        MmdpPartySelectionContentRepository.MmdpPartySelectionScreenVariationContent mmdpPartySelectionScreenVariationContent = this.screenContent;
        if (mmdpPartySelectionScreenVariationContent == null) {
            Intrinsics.throwUninitializedPropertyAccessException("screenContent");
            mmdpPartySelectionScreenVariationContent = null;
        }
        return new PartySelectionStates.PresentPassList(partySelectionAdapterModelsFactory.createViews(mmdpPartySelectionScreenVariationContent, this.userSelectionListener, this.changeThemeClickListener, this.passManager.getCompletePassList(), maxPartySelectionReached));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit userSelectionListener$lambda$0(MmdpPartySelectionViewModel mmdpPartySelectionViewModel, GuestSelectionRowDA.Model model) {
        MmdpPassManager.PassEvent passUnselected;
        Intrinsics.checkNotNullParameter(model, "passView");
        if (model.getSelectedForProvision()) {
            mmdpPartySelectionViewModel.partySelectionAnalyticsHelper.trackGuestSelectionAction();
            passUnselected = new MmdpPassManager.PassEvent.PassSelected(model.getPass().getId());
        } else {
            passUnselected = new MmdpPassManager.PassEvent.PassUnselected(model.getPass().getId());
        }
        mmdpPartySelectionViewModel.passManager.onPassEvent(passUnselected);
        mmdpPartySelectionViewModel.checkForMaxPartySelection();
        return Unit.INSTANCE;
    }

    @Nullable
    public final m0<MAConsumeOnceEvent<MmdpNfcDisabledDialogConfig>> getNfcDisabledEventLiveData() {
        MmdpNfcDisabledDialogViewModel mmdpNfcDisabledDialogViewModel = this.nfcDisabledDialogViewModel;
        if (mmdpNfcDisabledDialogViewModel != null) {
            return mmdpNfcDisabledDialogViewModel.getShowNfcOffDialogLiveData();
        }
        return null;
    }

    @NotNull
    public final m0<PartySelectionStates> getPartySelectionStateModel() {
        return this._partySelectionStateModel;
    }

    @NotNull
    public final f2 initView(@NotNull FlowType flowType) {
        Intrinsics.checkNotNullParameter(flowType, "flowType");
        return kotlinx.coroutines.i.d(s1.a(this), (CoroutineContext) null, (kotlinx.coroutines.r0) null, new AnonymousClass1(flowType, null), 3, (Object) null);
    }

    public final void navigateToNextStepIfNeeded(@NotNull Function1<? super List<MmdpAnalyticsPass>, Unit> nextStepNavigation) {
        Intrinsics.checkNotNullParameter(nextStepNavigation, "nextStepNavigation");
        if (this.navigatedToGooglePay) {
            this.navigatedToGooglePay = false;
            List<MmdpUiPass> selectedPasses = this.passManager.getSelectedPasses();
            ModelMapper<MmdpUiPass, MmdpAnalyticsPass> modelMapper = this.analyticsPassMapper;
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(selectedPasses, 10));
            Iterator<T> it = selectedPasses.iterator();
            while (it.hasNext()) {
                arrayList.add((MmdpAnalyticsPass) modelMapper.map((MmdpUiPass) it.next()));
            }
            nextStepNavigation.invoke(arrayList);
        }
    }

    public final void newThemeSelected(@Nullable String themeId) {
        if (themeId != null) {
            this.passManager.onPassEvent(new MmdpPassManager.PassEvent.PassThemeChanged(themeId));
            if (!this.easterStateMachine.shouldPlay$mmdp_lib_release()) {
                checkForMaxPartySelection();
                return;
            }
            int maxPartySizeForSelection = this.configurationProvider.getMaxPartySizeForSelection();
            int size = this.passManager.getSelectedPasses().size();
            PartySelectionAdapterModelsFactory partySelectionAdapterModelsFactory = this.partySelectionModelFactory;
            MmdpPartySelectionContentRepository.MmdpPartySelectionScreenVariationContent mmdpPartySelectionScreenVariationContent = this.screenContent;
            MmdpPartySelectionContentRepository.MmdpPartySelectionScreenVariationContent mmdpPartySelectionScreenVariationContent2 = null;
            if (mmdpPartySelectionScreenVariationContent == null) {
                Intrinsics.throwUninitializedPropertyAccessException("screenContent");
                mmdpPartySelectionScreenVariationContent = null;
            }
            List<MADiffUtilAdapterItem> listCreateViews = partySelectionAdapterModelsFactory.createViews(mmdpPartySelectionScreenVariationContent, this.userSelectionListener, this.changeThemeClickListener, this.passManager.getCompletePassList(), size >= maxPartySizeForSelection);
            MmdpPartySelectionContentRepository.MmdpPartySelectionScreenVariationContent mmdpPartySelectionScreenVariationContent3 = this.screenContent;
            if (mmdpPartySelectionScreenVariationContent3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("screenContent");
            } else {
                mmdpPartySelectionScreenVariationContent2 = mmdpPartySelectionScreenVariationContent3;
            }
            Intrinsics.checkNotNull(mmdpPartySelectionScreenVariationContent2, "null cannot be cast to non-null type com.disney.wdpro.mmdp.data.repositories.content.partyselection.MmdpPartySelectionContentRepository.MmdpPartySelectionScreenVariationContent.MmdpEnrollmentScreenVariationContent.MmdpEnrollmentWithEasterEgg");
            this._partySelectionStateModel.setValue(new PartySelectionStates.PresentEaster(listCreateViews, ((MmdpPartySelectionContentRepository.MmdpPartySelectionScreenVariationContent.MmdpEnrollmentScreenVariationContent.MmdpEnrollmentWithEasterEgg) mmdpPartySelectionScreenVariationContent2).getEasterEggLottieJsonUrl()));
        }
    }

    public final void onBackPressed(@NotNull MmdpNavigationEventListener.NavigationEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        this.partySelectionAnalyticsHelper.trackBackAction(event);
    }

    @NotNull
    public final f2 onSaveCtaClicked() {
        return kotlinx.coroutines.i.d(s1.a(this), (CoroutineContext) null, (kotlinx.coroutines.r0) null, new C00111(null), 3, (Object) null);
    }
}
