package com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.ui;

import android.annotation.SuppressLint;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelKt;
import com.disney.wdpro.analytics.CrashHelper;
import com.disney.wdpro.dlog.DLog;
import com.disney.wdpro.hawkeye.headless.agt.model.HawkeyePeripheralBatteryStatus;
import com.disney.wdpro.hawkeye.headless.agt.model.HawkeyePeripheralBleTokenStatus;
import com.disney.wdpro.hawkeye.headless.agt.model.HawkeyePeripheralDeviceStatus;
import com.disney.wdpro.hawkeye.headless.api.HawkeyeHeadless;
import com.disney.wdpro.hawkeye.headless.api.HawkeyeReadyToQueryStatus;
import com.disney.wdpro.hawkeye.headless.api.hub.MagicBandPlusHub;
import com.disney.wdpro.hawkeye.headless.api.model.HawkeyeDevice;
import com.disney.wdpro.hawkeye.headless.result.HawkeyeResult;
import com.disney.wdpro.hawkeye.headless.result.HawkeyeResultKt;
import com.disney.wdpro.ma.support.assets.MAAssetType;
import com.disney.wdpro.ma.support.core.common.TextWithAccessibility;
import com.disney.wdpro.ma.support.core.extensions.CollectionsExtensionsKt;
import com.disney.wdpro.ma.support.core.result.Result;
import com.disney.wdpro.ma.support.images.MAImageAssetType;
import com.disney.wdpro.ma.support.images.MAImageCropStrategy;
import com.disney.wdpro.ma.support.images.drawable.spec.factory.MADrawableSpec;
import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.go.disney.disneycruise.cache.GuestData;
import com.go.disney.disneycruise.dcl_magicband_plus.R$drawable;
import com.go.disney.disneycruise.dcl_magicband_plus.R$string;
import com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.analytics.DisneyBandPlusMagicBLETracker;
import com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.cms.HawkeyeManageMagicBandPlusContentRepository;
import com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.cms.common.EmptyCrashHelper;
import com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.cms.manage.magicbandplus.update.HawkeyeMbpUpdateContentRepository;
import com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.common.ResourceProvider;
import com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.common.SingleCoroutineJobManager;
import com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.common.reporting.eventmodule.HawkeyeReporterProvider;
import com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.domain.guest_products.model.HawkeyeMagicBandPlusDetails;
import com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.domain.media.mbp.usecase.HawkeyeGetMagicBandPlusDetailsUseCase;
import com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.domain.media.mbp.usecase.HawkeyeGetMbpWithBondedDevicesUseCase;
import com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.domain.model.HawkeyeMBPlusUpdateStatus;
import com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.domain.model.HawkeyeMagicBandPlusBatteryInformation;
import com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.domain.model.HawkeyeMagicBandPlusUiModel;
import com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.domain.model.HawkeyeMbpBaseInfoWithPhysicalDevice;
import com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.domain.model.HawkeyeMediaType;
import com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.domain.model.guestselector.HawkeyeAccountType;
import com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.domain.model.guestselector.HawkeyeHubGuest;
import com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.domain.model.guestselector.HawkeyeSimpleGuest;
import com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.domain.result.ResultExtKt;
import com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.domain.usecase.HawkeyeFindDeviceForVidUseCase;
import com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.domain.usecase.HawkeyeMBPlusConnectionUseCase;
import com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.ui.commons.HawkeyeThrottledExecutor;
import com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.ui.management_options.model.HawkeyeMBPDetailsInfoResult;
import com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.ui.management_options.model.HawkeyeMbpInfoWithDetails;
import com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.ui.management_options.settings.HawkeyeSettingsModalActivity;
import com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.ui.mbp_update.HawkeyeUpdateScreenParams;
import com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.ui.mbp_update.HawkeyeUpdateType;
import com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.ui.pairing.HawkeyePairingFlowActivity;
import com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.ui.perission.PairingPermissionsPreferences;
import com.go.disney.disneycruise.network.UnauthorizedHelper;
import com.go.disney.disneycruise.onboard.data.assemblyservice.AssemblyServiceApiClient;
import com.go.disney.disneycruise.onboard.data.magicband.model.Assets;
import com.go.disney.disneycruise.onboard.data.magicband.model.DetailsScreen;
import com.go.disney.disneycruise.onboard.data.magicband.model.Guests;
import com.go.disney.disneycruise.onboard.data.magicband.model.MagicBandConfiguration;
import com.go.disney.disneycruise.onboard.data.magicband.model.MagicBandDetails;
import com.go.disney.disneycruise.onboard.data.magicband.model.MagicBandManageBandContent;
import com.go.disney.disneycruise.onboard.data.magicband.model.Products;
import com.go.disney.disneycruise.onboard.data.magicband.update.MagicBandFirmware;
import com.go.disney.disneycruise.onboard.data.magicband.update.StaticImdm;
import com.go.disney.disneycruise.onboard.model.MagicBandFirmwareUpdateResponse;
import com.go.disney.disneycruise.onboard.model.MagicBandLandingPageResponse;
import com.go.disney.disneycruise.onboard.model.MagicBandUpdateMediaInformationResponse;
import com.go.disney.disneycruise.util.SingleLiveEvent;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.concurrent.CancellationException;
import java.util.concurrent.TimeUnit;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.channels.BufferOverflow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableSharedFlow;
import kotlinx.coroutines.flow.SharedFlowKt;
import kotlinx.coroutines.sync.Mutex;
import kotlinx.coroutines.sync.MutexKt;

/* JADX INFO: compiled from: MagicBandLandingViewModel.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000ê\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010!\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u0000 º\u00012\u00020\u0001:\u0002º\u0001B\u0089\u0001\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\r\u0012\u0006\u0010\u000e\u001a\u00020\u000f\u0012\u0006\u0010\u0010\u001a\u00020\u0011\u0012\u0006\u0010\u0012\u001a\u00020\u0013\u0012\u0006\u0010\u0014\u001a\u00020\u0015\u0012\u0006\u0010\u0016\u001a\u00020\u0017\u0012\u0006\u0010\u0018\u001a\u00020\u0019\u0012\u0006\u0010\u001a\u001a\u00020\u001b\u0012\u0006\u0010\u001c\u001a\u00020\u001d\u0012\u0006\u0010\u001e\u001a\u00020\u001f\u0012\u0006\u0010 \u001a\u00020!¢\u0006\u0004\b\"\u0010#J\u0006\u0010V\u001a\u00020WJ\u000e\u0010X\u001a\u00020WH\u0082@¢\u0006\u0002\u0010YJ\b\u0010Z\u001a\u00020WH\u0002J\u001a\u0010[\u001a\u00020W2\b\u0010\\\u001a\u0004\u0018\u00010I2\u0006\u0010&\u001a\u00020'H\u0002J\u001c\u0010]\u001a\u00020<2\f\u0010?\u001a\b\u0012\u0004\u0012\u00020^03H\u0082@¢\u0006\u0002\u0010_J\f\u0010`\u001a\u00020a*\u00020:H\u0002J\u0010\u0010g\u001a\u00020a2\u0006\u0010h\u001a\u00020:H\u0002J\u0010\u0010i\u001a\u00020a2\u0006\u0010h\u001a\u00020:H\u0002J\u0010\u0010j\u001a\u00020a2\u0006\u0010h\u001a\u00020:H\u0002J\u0010\u0010k\u001a\u00020a2\u0006\u0010h\u001a\u00020:H\u0002J\b\u0010l\u001a\u00020aH\u0002J>\u0010m\u001a\u00020:2\u0006\u0010n\u001a\u00020o2\b\u0010p\u001a\u0004\u0018\u00010q2\"\u0010r\u001a\u001e\u0012\u0004\u0012\u00020C\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020)0tj\b\u0012\u0004\u0012\u00020)`u0sH\u0002J\u000e\u0010v\u001a\u00020W2\u0006\u0010w\u001a\u00020AJ\b\u0010x\u001a\u00020WH\u0002J\b\u0010y\u001a\u00020WH\u0002J\b\u0010z\u001a\u00020WH\u0002J\u000e\u00106\u001a\b\u0012\u0004\u0012\u00020'0{H\u0002J\u0018\u0010|\u001a\u00020}2\u0006\u0010~\u001a\u00020A2\u0006\u0010\u007f\u001a\u00020AH\u0002J\u000f\u0010\u0080\u0001\u001a\u00020W2\u0006\u0010&\u001a\u00020'J\t\u0010\u0081\u0001\u001a\u00020WH\u0002J\u0012\u0010\u0082\u0001\u001a\u00020W2\u0007\u0010\u0083\u0001\u001a\u00020:H\u0002J\u001e\u0010\u0084\u0001\u001a\u00030\u0085\u00012\f\b\u0002\u0010\u0086\u0001\u001a\u0005\u0018\u00010\u0087\u0001H\u0000¢\u0006\u0003\b\u0088\u0001J,\u0010\u0089\u0001\u001a\u00020W2\u0007\u0010\u0083\u0001\u001a\u00020:2\u0007\u0010\u008a\u0001\u001a\u00020E2\b\u0010\u008b\u0001\u001a\u00030\u008c\u0001H\u0082@¢\u0006\u0003\u0010\u008d\u0001J$\u0010\u008e\u0001\u001a\u00030\u008c\u00012\b\u0010\u008f\u0001\u001a\u00030\u008c\u00012\u0007\u0010\u008a\u0001\u001a\u00020EH\u0082@¢\u0006\u0003\u0010\u0090\u0001J\u0012\u0010\u0091\u0001\u001a\u00020c2\u0007\u0010\u0083\u0001\u001a\u00020:H\u0002J\u0012\u0010\u0092\u0001\u001a\u00020W2\u0007\u0010\u0093\u0001\u001a\u00020:H\u0002J\t\u0010\u0094\u0001\u001a\u00020WH\u0002J\u001b\u0010\u0095\u0001\u001a\u00020W2\b\u0010\\\u001a\u0004\u0018\u00010I2\u0006\u0010&\u001a\u00020'H\u0002J\b\u0010\u0096\u0001\u001a\u00030\u0097\u0001J\t\u0010\u0098\u0001\u001a\u0004\u0018\u00010QJ\u0015\u0010\u0099\u0001\u001a\u00030\u009a\u00012\t\u0010\\\u001a\u0005\u0018\u00010\u009b\u0001H\u0002J\u0010\u0010\u009c\u0001\u001a\u00020W2\u0007\u0010\u009d\u0001\u001a\u00020AJ\u0010\u0010\u009e\u0001\u001a\u00020W2\u0007\u0010\u009d\u0001\u001a\u00020AJ\u0007\u0010\u009f\u0001\u001a\u00020WJ\u0012\u0010 \u0001\u001a\u00020W2\u0007\u0010\u0093\u0001\u001a\u00020:H\u0002J\u0019\u0010¡\u0001\u001a\u00020:2\u0007\u0010¢\u0001\u001a\u00020:H\u0082@¢\u0006\u0003\u0010£\u0001J\u0012\u0010¤\u0001\u001a\u00020W2\u0007\u0010\u0083\u0001\u001a\u00020:H\u0002J\u001d\u0010¥\u0001\u001a\u00020W2\t\b\u0002\u0010¦\u0001\u001a\u00020,2\t\b\u0002\u0010§\u0001\u001a\u00020,J\u0007\u0010¨\u0001\u001a\u00020WJ\n\u0010©\u0001\u001a\u00030ª\u0001H\u0002J\t\u0010«\u0001\u001a\u0004\u0018\u00010IJ\n\u0010¬\u0001\u001a\u0005\u0018\u00010\u00ad\u0001J+\u0010®\u0001\u001a\u00020W2\u0007\u0010\u0083\u0001\u001a\u00020:2\u0007\u0010¦\u0001\u001a\u00020,2\u0007\u0010§\u0001\u001a\u00020,H\u0082@¢\u0006\u0003\u0010¯\u0001J\u0012\u0010°\u0001\u001a\u00020W2\u0007\u0010\u0083\u0001\u001a\u00020:H\u0002J\u0010\u0010±\u0001\u001a\u00020W2\u0007\u0010²\u0001\u001a\u00020,J\u0010\u0010³\u0001\u001a\u00020W2\u0007\u0010²\u0001\u001a\u00020,J\u0006\u0010*\u001a\u00020WJ\u0006\u0010/\u001a\u00020WJ\u0010\u0010´\u0001\u001a\u00020W2\u0007\u0010µ\u0001\u001a\u00020,J\u0007\u0010¶\u0001\u001a\u00020WJ\u0007\u0010·\u0001\u001a\u00020WJ\n\u0010¸\u0001\u001a\u0005\u0018\u00010¹\u0001R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0011X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0013X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0015X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0017X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u0019X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001c\u001a\u00020\u001dX\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\u001e\u001a\u00020\u001f¢\u0006\b\n\u0000\u001a\u0004\b$\u0010%R\u000e\u0010 \u001a\u00020!X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010&\u001a\u00020'X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010(\u001a\u00020)X\u0082.¢\u0006\u0002\n\u0000R\u0017\u0010*\u001a\b\u0012\u0004\u0012\u00020,0+¢\u0006\b\n\u0000\u001a\u0004\b-\u0010.R\u0017\u0010/\u001a\b\u0012\u0004\u0012\u00020,0+¢\u0006\b\n\u0000\u001a\u0004\b0\u0010.R\u001a\u00101\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020'0302X\u0082\u0004¢\u0006\u0002\n\u0000R\u001d\u00104\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020'0305¢\u0006\b\n\u0000\u001a\u0004\b6\u00107R\u0014\u00108\u001a\b\u0012\u0004\u0012\u00020:09X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010;\u001a\b\u0012\u0004\u0012\u00020<02X\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010=\u001a\b\u0012\u0004\u0012\u00020<05¢\u0006\b\n\u0000\u001a\u0004\b>\u00107R\u0014\u0010?\u001a\b\u0012\u0004\u0012\u00020:03X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010@\u001a\u00020AX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010B\u001a\u0004\u0018\u00010CX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010D\u001a\u0004\u0018\u00010EX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010F\u001a\u00020GX\u0082\u0004¢\u0006\u0002\n\u0000R\u001c\u0010H\u001a\u0004\u0018\u00010IX\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bJ\u0010K\"\u0004\bL\u0010MR\u000e\u0010N\u001a\u00020OX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010P\u001a\u0004\u0018\u00010QX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010R\u001a\u0004\u0018\u00010SX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010T\u001a\u0004\u0018\u00010UX\u0082\u000e¢\u0006\u0002\n\u0000R\u0018\u0010b\u001a\u00020,*\u00020c8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bb\u0010dR\u0018\u0010e\u001a\u00020,*\u00020c8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bf\u0010d¨\u0006»\u0001"}, d2 = {"Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/ui/MagicBandLandingViewModel;", "Landroidx/lifecycle/ViewModel;", "hawkeyeHeadless", "Lcom/disney/wdpro/hawkeye/headless/api/HawkeyeHeadless;", "findDeviceForVidUseCase", "Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/domain/usecase/HawkeyeFindDeviceForVidUseCase;", "connectionUseCase", "Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/domain/usecase/HawkeyeMBPlusConnectionUseCase;", "crashHelper", "Lcom/disney/wdpro/analytics/CrashHelper;", "singleJobManager", "Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/common/SingleCoroutineJobManager;", "hawkeyeGetMbpWithBondedDevicesUseCase", "Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/domain/media/mbp/usecase/HawkeyeGetMbpWithBondedDevicesUseCase;", "getMbpDetailsUseCase", "Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/domain/media/mbp/usecase/HawkeyeGetMagicBandPlusDetailsUseCase;", "mResourceProvider", "Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/common/ResourceProvider;", "throttledExecutor", "Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/ui/commons/HawkeyeThrottledExecutor;", "pairingPermissionsPreferences", "Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/ui/perission/PairingPermissionsPreferences;", "unauthorizedHelper", "Lcom/go/disney/disneycruise/network/UnauthorizedHelper;", "hawkeyeMbpUpdateContentRepository", "Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/cms/manage/magicbandplus/update/HawkeyeMbpUpdateContentRepository;", "assemblyServiceApiClient", "Lcom/go/disney/disneycruise/onboard/data/assemblyservice/AssemblyServiceApiClient;", "hawkeyeReporterProvider", "Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/common/reporting/eventmodule/HawkeyeReporterProvider;", "guestData", "Lcom/go/disney/disneycruise/cache/GuestData;", "magicBLETracker", "Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/analytics/DisneyBandPlusMagicBLETracker;", "<init>", "(Lcom/disney/wdpro/hawkeye/headless/api/HawkeyeHeadless;Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/domain/usecase/HawkeyeFindDeviceForVidUseCase;Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/domain/usecase/HawkeyeMBPlusConnectionUseCase;Lcom/disney/wdpro/analytics/CrashHelper;Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/common/SingleCoroutineJobManager;Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/domain/media/mbp/usecase/HawkeyeGetMbpWithBondedDevicesUseCase;Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/domain/media/mbp/usecase/HawkeyeGetMagicBandPlusDetailsUseCase;Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/common/ResourceProvider;Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/ui/commons/HawkeyeThrottledExecutor;Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/ui/perission/PairingPermissionsPreferences;Lcom/go/disney/disneycruise/network/UnauthorizedHelper;Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/cms/manage/magicbandplus/update/HawkeyeMbpUpdateContentRepository;Lcom/go/disney/disneycruise/onboard/data/assemblyservice/AssemblyServiceApiClient;Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/common/reporting/eventmodule/HawkeyeReporterProvider;Lcom/go/disney/disneycruise/cache/GuestData;Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/analytics/DisneyBandPlusMagicBLETracker;)V", "getGuestData", "()Lcom/go/disney/disneycruise/cache/GuestData;", "guest", "Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/domain/model/guestselector/HawkeyeHubGuest;", "currentFullMbpData", "Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/domain/guest_products/model/HawkeyeMagicBandPlusDetails;", "navigateToLocationSettingScreen", "Lcom/go/disney/disneycruise/util/SingleLiveEvent;", "", "getNavigateToLocationSettingScreen", "()Lcom/go/disney/disneycruise/util/SingleLiveEvent;", "navigateToBluetoothSettingScreen", "getNavigateToBluetoothSettingScreen", "_guestList", "Landroidx/lifecycle/MutableLiveData;", "", "guestList", "Landroidx/lifecycle/LiveData;", "getGuestList", "()Landroidx/lifecycle/LiveData;", "mbpConnectionRequestsFlow", "Lkotlinx/coroutines/flow/MutableSharedFlow;", "Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/ui/management_options/model/HawkeyeMbpInfoWithDetails;", "_viewStateLiveData", "Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/ui/MagicBandsPlusViewState;", "viewStateLiveData", "getViewStateLiveData", "magicBandPlusDevices", "selectedMagicBandPlusPosition", "", "selectedMagicBandPlusVid", "", "magicBandPlusHub", "Lcom/disney/wdpro/hawkeye/headless/api/hub/MagicBandPlusHub;", "viewContentRepository", "Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/cms/HawkeyeManageMagicBandPlusContentRepository;", "viewContent", "Lcom/go/disney/disneycruise/onboard/model/MagicBandLandingPageResponse;", "getViewContent$dcl_magicband_plus_release", "()Lcom/go/disney/disneycruise/onboard/model/MagicBandLandingPageResponse;", "setViewContent$dcl_magicband_plus_release", "(Lcom/go/disney/disneycruise/onboard/model/MagicBandLandingPageResponse;)V", "hubMutex", "Lkotlinx/coroutines/sync/Mutex;", "firmwareUpdateData", "Lcom/go/disney/disneycruise/onboard/model/MagicBandUpdateMediaInformationResponse;", "updateType", "Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/ui/mbp_update/HawkeyeUpdateType;", "connectionJob", "Lkotlinx/coroutines/Job;", "fetchNetworkData", "", "fetchFirmwareUpdateInfo", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "fetchAndPresentGuestData", "loadMagicBandDetails", "content", "loadInitialMagicBandPlusDetails", "Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/domain/model/HawkeyeMbpBaseInfoWithPhysicalDevice;", "(Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "toUiModel", "Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/domain/model/HawkeyeMagicBandPlusUiModel;", "isPaired", "Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/ui/management_options/model/HawkeyeMBPDetailsInfoResult;", "(Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/ui/management_options/model/HawkeyeMBPDetailsInfoResult;)Z", "needsUpdate", "getNeedsUpdate", "toActivatedModel", "magicBandPlus", "toNotActiveOnBoardModel", "toLostModel", "toInActivatedModel", "toEmptyModel", "getMbpDataWithUpdatedDetails", "baseInfo", "Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/domain/model/HawkeyeMbpBaseInfoWithPhysicalDevice$HawkeyeMagicBandPlusBaseInfo;", "physicalDevice", "Lcom/disney/wdpro/hawkeye/headless/api/model/HawkeyeDevice;", "detailsMap", "", "Lcom/disney/wdpro/ma/support/core/result/Result;", "Lcom/disney/wdpro/ma/support/core/result/MAResult;", "onNewMagicBandSelected", "position", "fetchSelectedMagicBand", "setBatteryStatusToNotConnected", "fetchAndPresentBatteryInformation", "", "getBandPositionText", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "currentPosition", "totalBands", "initialize", "clearPreviousGuestState", "connectToMbpDevice", "mbpDevice", "handleBatteryIndicator", "Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/domain/model/HawkeyeMagicBandPlusBatteryInformation;", "batteryState", "Lcom/disney/wdpro/hawkeye/headless/agt/model/HawkeyePeripheralBatteryStatus;", "handleBatteryIndicator$dcl_magicband_plus_release", "updateMagicBandPlusInformation", "mbpHub", "deviceStatus", "Lcom/disney/wdpro/hawkeye/headless/agt/model/HawkeyePeripheralDeviceStatus;", "(Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/ui/management_options/model/HawkeyeMbpInfoWithDetails;Lcom/disney/wdpro/hawkeye/headless/api/hub/MagicBandPlusHub;Lcom/disney/wdpro/hawkeye/headless/agt/model/HawkeyePeripheralDeviceStatus;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "sanitizeBatteryStatus", "obtainedStatus", "(Lcom/disney/wdpro/hawkeye/headless/agt/model/HawkeyePeripheralDeviceStatus;Lcom/disney/wdpro/hawkeye/headless/api/hub/MagicBandPlusHub;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "updateDetailsInfoForCurrentMbp", "updateUIToConnectingState", "device", "updateUIToNotConnectedState", "loadData", "getMagicBandFromService", "Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/ui/pairing/HawkeyePairingFlowActivity$HawkeyePairingData;", "getMagicBandVersion", "noMagicBandsState", "Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/ui/MagicBandsPlusViewState$NoMagicBands;", "Lcom/go/disney/disneycruise/onboard/data/magicband/model/MagicBandManageBandContent;", "onUpdateResult", "result", "onPairingFlowResult", "onReconnectMagicBand", "handleSelectedMBPlusDetailsDisplay", "getUpdatedMbpPhysicalDeviceForVid", "mbpData", "(Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/ui/management_options/model/HawkeyeMbpInfoWithDetails;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "handlePermissionsDisplayAndConnect", "checkShouldDisplayPermissions", "isFromSettingsModal", "isFromResult", "startFirmwareUpdate", "getUpdateScreenParams", "Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/ui/mbp_update/HawkeyeUpdateScreenParams;", "getViewContent", "getMagicBandPlusActivate", "Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/domain/model/HawkeyeMediaType$HawkeyeMediaTypeStatus;", "checkPermissionsAndConnect", "(Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/ui/management_options/model/HawkeyeMbpInfoWithDetails;ZZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "checkAndReportBandUpdate", "updatePairingLocationPermissions", "canShowDialogAgain", "updatePairingBluetoothPermissions", "refreshPairingPermissions", "allPermissionsGranted", "logBTPermissionAccepted", "logBTPermissionRejected", "createSettingData", "Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/ui/management_options/settings/HawkeyeSettingsModalActivity$HawkeyeSettingsData;", "Companion", "dcl-magicband-plus_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
@SuppressLint({"StaticFieldLeak"})
@Instrumented
@SourceDebugExtension({"SMAP\nMagicBandLandingViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MagicBandLandingViewModel.kt\ncom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/ui/MagicBandLandingViewModel\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 HawkeyeResult.kt\ncom/disney/wdpro/hawkeye/headless/result/HawkeyeResultKt\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,1047:1\n1557#2:1048\n1628#2,3:1049\n1557#2:1052\n1628#2,3:1053\n1863#2,2:1056\n230#2,2:1058\n230#2,2:1060\n230#2,2:1062\n230#2,2:1064\n230#2,2:1066\n230#2,2:1068\n230#2,2:1073\n230#2,2:1075\n38#3,2:1070\n1#4:1072\n*S KotlinDebug\n*F\n+ 1 MagicBandLandingViewModel.kt\ncom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/ui/MagicBandLandingViewModel\n*L\n233#1:1048\n233#1:1049,3\n252#1:1052\n252#1:1053,3\n488#1:1056,2\n611#1:1058,2\n630#1:1060,2\n649#1:1062,2\n667#1:1064,2\n685#1:1066,2\n703#1:1068,2\n801#1:1073,2\n829#1:1075,2\n756#1:1070,2\n*E\n"})
public final class MagicBandLandingViewModel extends ViewModel {
    private final MutableLiveData<List<HawkeyeHubGuest>> _guestList;
    private final MutableLiveData<MagicBandsPlusViewState> _viewStateLiveData;
    private Job connectionJob;
    private final HawkeyeMBPlusConnectionUseCase connectionUseCase;
    private final CrashHelper crashHelper;
    private HawkeyeMagicBandPlusDetails currentFullMbpData;
    private final HawkeyeFindDeviceForVidUseCase findDeviceForVidUseCase;
    private MagicBandUpdateMediaInformationResponse firmwareUpdateData;
    private final HawkeyeGetMagicBandPlusDetailsUseCase getMbpDetailsUseCase;
    private HawkeyeHubGuest guest;
    private final GuestData guestData;
    private final LiveData<List<HawkeyeHubGuest>> guestList;
    private final HawkeyeGetMbpWithBondedDevicesUseCase hawkeyeGetMbpWithBondedDevicesUseCase;
    private final HawkeyeHeadless hawkeyeHeadless;
    private final HawkeyeMbpUpdateContentRepository hawkeyeMbpUpdateContentRepository;
    private final HawkeyeReporterProvider hawkeyeReporterProvider;
    private final Mutex hubMutex;
    private final ResourceProvider mResourceProvider;
    private final DisneyBandPlusMagicBLETracker magicBLETracker;
    private List<HawkeyeMbpInfoWithDetails> magicBandPlusDevices;
    private MagicBandPlusHub magicBandPlusHub;
    private MutableSharedFlow<HawkeyeMbpInfoWithDetails> mbpConnectionRequestsFlow;
    private final SingleLiveEvent<Boolean> navigateToBluetoothSettingScreen;
    private final SingleLiveEvent<Boolean> navigateToLocationSettingScreen;
    private final PairingPermissionsPreferences pairingPermissionsPreferences;
    private int selectedMagicBandPlusPosition;
    private String selectedMagicBandPlusVid;
    private final SingleCoroutineJobManager singleJobManager;
    private final HawkeyeThrottledExecutor throttledExecutor;
    private final UnauthorizedHelper unauthorizedHelper;
    private HawkeyeUpdateType updateType;
    private MagicBandLandingPageResponse viewContent;
    private final HawkeyeManageMagicBandPlusContentRepository viewContentRepository;
    private final LiveData<MagicBandsPlusViewState> viewStateLiveData;
    private static long CONNECTION_TIMEOUT_IN_MILLIS = TimeUnit.SECONDS.toMillis(75);

    /* JADX INFO: compiled from: MagicBandLandingViewModel.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[HawkeyeMediaType.HawkeyeMediaTypeStatus.values().length];
            try {
                iArr[HawkeyeMediaType.HawkeyeMediaTypeStatus.ACTIVATED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[HawkeyeMediaType.HawkeyeMediaTypeStatus.NOT_ACTIVE_ONBOARD.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[HawkeyeMediaType.HawkeyeMediaTypeStatus.DEACTIVATED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[HawkeyeMediaType.HawkeyeMediaTypeStatus.LOST.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[HawkeyeMediaType.HawkeyeMediaTypeStatus.UNKNOWN.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX INFO: renamed from: com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.ui.MagicBandLandingViewModel$fetchFirmwareUpdateInfo$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: MagicBandLandingViewModel.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    @DebugMetadata(c = "com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.ui.MagicBandLandingViewModel", f = "MagicBandLandingViewModel.kt", i = {0, 1}, l = {168, 178}, m = "fetchFirmwareUpdateInfo", n = {"this", "this"}, s = {"L$0", "L$0"})
    static final class C05451 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        C05451(Continuation<? super C05451> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return MagicBandLandingViewModel.this.fetchFirmwareUpdateInfo(this);
        }
    }

    /* JADX INFO: renamed from: com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.ui.MagicBandLandingViewModel$getUpdatedMbpPhysicalDeviceForVid$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: MagicBandLandingViewModel.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    @DebugMetadata(c = "com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.ui.MagicBandLandingViewModel", f = "MagicBandLandingViewModel.kt", i = {0, 0}, l = {875}, m = "getUpdatedMbpPhysicalDeviceForVid", n = {"this", "mbpData"}, s = {"L$0", "L$1"})
    static final class C05481 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        C05481(Continuation<? super C05481> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return MagicBandLandingViewModel.this.getUpdatedMbpPhysicalDeviceForVid(null, this);
        }
    }

    /* JADX INFO: renamed from: com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.ui.MagicBandLandingViewModel$loadInitialMagicBandPlusDetails$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: MagicBandLandingViewModel.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    @DebugMetadata(c = "com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.ui.MagicBandLandingViewModel", f = "MagicBandLandingViewModel.kt", i = {0, 0}, l = {228}, m = "loadInitialMagicBandPlusDetails", n = {"this", "magicBandPlusDevices"}, s = {"L$0", "L$1"})
    static final class C05521 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        C05521(Continuation<? super C05521> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return MagicBandLandingViewModel.this.loadInitialMagicBandPlusDetails(null, this);
        }
    }

    /* JADX INFO: renamed from: com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.ui.MagicBandLandingViewModel$sanitizeBatteryStatus$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: MagicBandLandingViewModel.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    @DebugMetadata(c = "com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.ui.MagicBandLandingViewModel", f = "MagicBandLandingViewModel.kt", i = {0}, l = {755}, m = "sanitizeBatteryStatus", n = {"obtainedStatus"}, s = {"L$0"})
    static final class C05551 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        C05551(Continuation<? super C05551> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return MagicBandLandingViewModel.this.sanitizeBatteryStatus(null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.ui.MagicBandLandingViewModel$updateMagicBandPlusInformation$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: MagicBandLandingViewModel.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    @DebugMetadata(c = "com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.ui.MagicBandLandingViewModel", f = "MagicBandLandingViewModel.kt", i = {0, 0}, l = {737}, m = "updateMagicBandPlusInformation", n = {"this", "mbpDevice"}, s = {"L$0", "L$1"})
    static final class C05561 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        C05561(Continuation<? super C05561> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return MagicBandLandingViewModel.this.updateMagicBandPlusInformation(null, null, null, this);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final HawkeyeMbpInfoWithDetails getUpdatedMbpPhysicalDeviceForVid$lambda$24$lambda$23(HawkeyeMbpInfoWithDetails hawkeyeMbpInfoWithDetails, HawkeyeMbpInfoWithDetails hawkeyeMbpInfoWithDetails2) {
        Intrinsics.checkNotNullParameter(hawkeyeMbpInfoWithDetails2, "it");
        return hawkeyeMbpInfoWithDetails;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final HawkeyeMbpInfoWithDetails updateMagicBandPlusInformation$lambda$15(HawkeyeMbpInfoWithDetails hawkeyeMbpInfoWithDetails, HawkeyeMbpInfoWithDetails hawkeyeMbpInfoWithDetails2) {
        Intrinsics.checkNotNullParameter(hawkeyeMbpInfoWithDetails2, "it");
        return hawkeyeMbpInfoWithDetails;
    }

    public final GuestData getGuestData() {
        return this.guestData;
    }

    @Inject
    public MagicBandLandingViewModel(HawkeyeHeadless hawkeyeHeadless, HawkeyeFindDeviceForVidUseCase hawkeyeFindDeviceForVidUseCase, HawkeyeMBPlusConnectionUseCase hawkeyeMBPlusConnectionUseCase, CrashHelper crashHelper, SingleCoroutineJobManager singleCoroutineJobManager, HawkeyeGetMbpWithBondedDevicesUseCase hawkeyeGetMbpWithBondedDevicesUseCase, HawkeyeGetMagicBandPlusDetailsUseCase hawkeyeGetMagicBandPlusDetailsUseCase, ResourceProvider resourceProvider, HawkeyeThrottledExecutor hawkeyeThrottledExecutor, PairingPermissionsPreferences pairingPermissionsPreferences, UnauthorizedHelper unauthorizedHelper, HawkeyeMbpUpdateContentRepository hawkeyeMbpUpdateContentRepository, AssemblyServiceApiClient assemblyServiceApiClient, HawkeyeReporterProvider hawkeyeReporterProvider, GuestData guestData, DisneyBandPlusMagicBLETracker disneyBandPlusMagicBLETracker) {
        Intrinsics.checkNotNullParameter(hawkeyeHeadless, "hawkeyeHeadless");
        Intrinsics.checkNotNullParameter(hawkeyeFindDeviceForVidUseCase, "findDeviceForVidUseCase");
        Intrinsics.checkNotNullParameter(hawkeyeMBPlusConnectionUseCase, "connectionUseCase");
        Intrinsics.checkNotNullParameter(crashHelper, "crashHelper");
        Intrinsics.checkNotNullParameter(singleCoroutineJobManager, "singleJobManager");
        Intrinsics.checkNotNullParameter(hawkeyeGetMbpWithBondedDevicesUseCase, "hawkeyeGetMbpWithBondedDevicesUseCase");
        Intrinsics.checkNotNullParameter(hawkeyeGetMagicBandPlusDetailsUseCase, "getMbpDetailsUseCase");
        Intrinsics.checkNotNullParameter(resourceProvider, "mResourceProvider");
        Intrinsics.checkNotNullParameter(hawkeyeThrottledExecutor, "throttledExecutor");
        Intrinsics.checkNotNullParameter(pairingPermissionsPreferences, "pairingPermissionsPreferences");
        Intrinsics.checkNotNullParameter(unauthorizedHelper, "unauthorizedHelper");
        Intrinsics.checkNotNullParameter(hawkeyeMbpUpdateContentRepository, "hawkeyeMbpUpdateContentRepository");
        Intrinsics.checkNotNullParameter(assemblyServiceApiClient, "assemblyServiceApiClient");
        Intrinsics.checkNotNullParameter(hawkeyeReporterProvider, "hawkeyeReporterProvider");
        Intrinsics.checkNotNullParameter(guestData, "guestData");
        Intrinsics.checkNotNullParameter(disneyBandPlusMagicBLETracker, "magicBLETracker");
        this.hawkeyeHeadless = hawkeyeHeadless;
        this.findDeviceForVidUseCase = hawkeyeFindDeviceForVidUseCase;
        this.connectionUseCase = hawkeyeMBPlusConnectionUseCase;
        this.crashHelper = crashHelper;
        this.singleJobManager = singleCoroutineJobManager;
        this.hawkeyeGetMbpWithBondedDevicesUseCase = hawkeyeGetMbpWithBondedDevicesUseCase;
        this.getMbpDetailsUseCase = hawkeyeGetMagicBandPlusDetailsUseCase;
        this.mResourceProvider = resourceProvider;
        this.throttledExecutor = hawkeyeThrottledExecutor;
        this.pairingPermissionsPreferences = pairingPermissionsPreferences;
        this.unauthorizedHelper = unauthorizedHelper;
        this.hawkeyeMbpUpdateContentRepository = hawkeyeMbpUpdateContentRepository;
        this.hawkeyeReporterProvider = hawkeyeReporterProvider;
        this.guestData = guestData;
        this.magicBLETracker = disneyBandPlusMagicBLETracker;
        this.navigateToLocationSettingScreen = new SingleLiveEvent<>();
        this.navigateToBluetoothSettingScreen = new SingleLiveEvent<>();
        MutableLiveData<List<HawkeyeHubGuest>> mutableLiveData = new MutableLiveData<>();
        this._guestList = mutableLiveData;
        this.guestList = mutableLiveData;
        this.mbpConnectionRequestsFlow = SharedFlowKt.MutableSharedFlow$default(0, 0, (BufferOverflow) null, 7, (Object) null);
        MutableLiveData<MagicBandsPlusViewState> mutableLiveData2 = new MutableLiveData<>();
        this._viewStateLiveData = mutableLiveData2;
        this.viewStateLiveData = mutableLiveData2;
        this.magicBandPlusDevices = CollectionsKt.emptyList();
        this.viewContentRepository = new HawkeyeManageMagicBandPlusContentRepository(assemblyServiceApiClient);
        this.hubMutex = MutexKt.Mutex$default(false, 1, (Object) null);
        fetchNetworkData();
    }

    public final SingleLiveEvent<Boolean> getNavigateToLocationSettingScreen() {
        return this.navigateToLocationSettingScreen;
    }

    public final SingleLiveEvent<Boolean> getNavigateToBluetoothSettingScreen() {
        return this.navigateToBluetoothSettingScreen;
    }

    /* JADX INFO: renamed from: getGuestList, reason: collision with other method in class */
    public final LiveData<List<HawkeyeHubGuest>> m1009getGuestList() {
        return this.guestList;
    }

    public final LiveData<MagicBandsPlusViewState> getViewStateLiveData() {
        return this.viewStateLiveData;
    }

    public final MagicBandLandingPageResponse getViewContent$dcl_magicband_plus_release() {
        return this.viewContent;
    }

    public final void setViewContent$dcl_magicband_plus_release(MagicBandLandingPageResponse magicBandLandingPageResponse) {
        this.viewContent = magicBandLandingPageResponse;
    }

    public final void fetchNetworkData() {
        this.hawkeyeReporterProvider.reportFetchProductsBegin(String.valueOf(this.guestData.getGuestId()));
        this._viewStateLiveData.postValue(MagicBandsPlusViewState.InitialNetworkLoadingCall.INSTANCE);
        BuildersKt.launch$default(CoroutineScopeKt.CoroutineScope(Dispatchers.getIO()), (CoroutineContext) null, (CoroutineStart) null, new C05461(null), 3, (Object) null);
        this.singleJobManager.initialize(ViewModelKt.getViewModelScope(this), 500L);
    }

    /* JADX INFO: renamed from: com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.ui.MagicBandLandingViewModel$fetchNetworkData$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: MagicBandLandingViewModel.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    @DebugMetadata(c = "com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.ui.MagicBandLandingViewModel$fetchNetworkData$1", f = "MagicBandLandingViewModel.kt", i = {}, l = {140, 160}, m = "invokeSuspend", n = {}, s = {})
    static final class C05461 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        C05461(Continuation<? super C05461> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return MagicBandLandingViewModel.this.new C05461(continuation);
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
        /* JADX WARN: Code restructure failed: missing block: B:25:0x00bc, code lost:
        
            if (r7.fetchFirmwareUpdateInfo(r6) == r0) goto L26;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) throws NoWhenBranchMatchedException {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                HawkeyeManageMagicBandPlusContentRepository hawkeyeManageMagicBandPlusContentRepository = MagicBandLandingViewModel.this.viewContentRepository;
                this.label = 1;
                obj = hawkeyeManageMagicBandPlusContentRepository.getMagicBandLandingPageContent(this);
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
            Result.Failure failure = (Result) obj;
            if (failure instanceof Result.Success) {
                MagicBandLandingViewModel.this.hawkeyeReporterProvider.reportFetchProductsSuccess(String.valueOf(MagicBandLandingViewModel.this.getGuestData().getGuestId()));
                MagicBandLandingViewModel.this.setViewContent$dcl_magicband_plus_release((MagicBandLandingPageResponse) com.disney.wdpro.ma.support.core.result.ResultKt.getDataOrReportCrashAndNull(failure, new EmptyCrashHelper()));
            } else {
                if (!(failure instanceof Result.Failure)) {
                    throw new NoWhenBranchMatchedException();
                }
                Result.Failure failure2 = failure;
                MagicBandLandingViewModel.this.hawkeyeReporterProvider.reportFetchProductsFail(String.valueOf(MagicBandLandingViewModel.this.getGuestData().getGuestId()), failure2.getException().getMessage());
                if (StringsKt.equals$default(failure2.getException().getMessage(), "401", false, 2, (Object) null)) {
                    MagicBandLandingViewModel.this.unauthorizedHelper.forceClean();
                }
            }
            if (MagicBandLandingViewModel.this.getViewContent$dcl_magicband_plus_release() == null) {
                MagicBandLandingViewModel.this._viewStateLiveData.postValue(MagicBandsPlusViewState.GeneralError.INSTANCE);
            } else {
                MagicBandLandingViewModel magicBandLandingViewModel = MagicBandLandingViewModel.this;
                this.label = 2;
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x00a0, code lost:
    
        if (r8 == r1) goto L32;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object fetchFirmwareUpdateInfo(Continuation<? super Unit> continuation) throws NoWhenBranchMatchedException {
        C05451 c05451;
        MagicBandFirmware magicBandFirmware;
        StaticImdm staticImdm;
        if (continuation instanceof C05451) {
            c05451 = (C05451) continuation;
            int i = c05451.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c05451.label = i - Integer.MIN_VALUE;
            } else {
                c05451 = new C05451(continuation);
            }
        } else {
            c05451 = new C05451(continuation);
        }
        Object firmwareUpdate = c05451.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c05451.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(firmwareUpdate);
            this.hawkeyeReporterProvider.reportFirmwareUpdateBegin(String.valueOf(this.guestData.getGuestId()));
            HawkeyeMbpUpdateContentRepository hawkeyeMbpUpdateContentRepository = this.hawkeyeMbpUpdateContentRepository;
            c05451.L$0 = this;
            c05451.label = 1;
            firmwareUpdate = hawkeyeMbpUpdateContentRepository.getFirmwareUpdate(c05451);
            if (firmwareUpdate != coroutine_suspended) {
            }
            return coroutine_suspended;
        }
        if (i2 == 1) {
            this = (MagicBandLandingViewModel) c05451.L$0;
            ResultKt.throwOnFailure(firmwareUpdate);
        } else {
            if (i2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            this = (MagicBandLandingViewModel) c05451.L$0;
            ResultKt.throwOnFailure(firmwareUpdate);
        }
        this.firmwareUpdateData = (MagicBandUpdateMediaInformationResponse) com.disney.wdpro.ma.support.core.result.ResultKt.getData((Result) firmwareUpdate);
        this.fetchAndPresentGuestData();
        return Unit.INSTANCE;
        Result.Failure failure = (Result) firmwareUpdate;
        if (failure instanceof Result.Success) {
            this.hawkeyeReporterProvider.reportFirmwareUpdateSuccess(String.valueOf(this.guestData.getGuestId()));
            MagicBandFirmwareUpdateResponse magicBandFirmwareUpdateResponse = (MagicBandFirmwareUpdateResponse) com.disney.wdpro.ma.support.core.result.ResultKt.getDataOrReportCrashAndNull(failure, new EmptyCrashHelper());
            String url = (magicBandFirmwareUpdateResponse == null || (magicBandFirmware = magicBandFirmwareUpdateResponse.getMagicBandFirmware()) == null || (staticImdm = magicBandFirmware.getStaticImdm()) == null) ? null : staticImdm.getUrl();
            if (url != null) {
                HawkeyeMbpUpdateContentRepository hawkeyeMbpUpdateContentRepository2 = this.hawkeyeMbpUpdateContentRepository;
                c05451.L$0 = this;
                c05451.label = 2;
                firmwareUpdate = hawkeyeMbpUpdateContentRepository2.getFirmwareUpdateDetails(url, c05451);
            }
            this.fetchAndPresentGuestData();
        } else {
            if (!(failure instanceof Result.Failure)) {
                throw new NoWhenBranchMatchedException();
            }
            this.hawkeyeReporterProvider.reportFirmwareUpdateFail(String.valueOf(this.guestData.getGuestId()), String.valueOf(failure.getException().getMessage()));
            this.fetchAndPresentGuestData();
        }
        return Unit.INSTANCE;
    }

    private final void fetchAndPresentGuestData() {
        this._guestList.postValue(getGuestList());
    }

    /* JADX INFO: renamed from: com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.ui.MagicBandLandingViewModel$loadMagicBandDetails$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: MagicBandLandingViewModel.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    @DebugMetadata(c = "com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.ui.MagicBandLandingViewModel$loadMagicBandDetails$1", f = "MagicBandLandingViewModel.kt", i = {}, l = {205, 213}, m = "invokeSuspend", n = {}, s = {})
    static final class C05531 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ MagicBandLandingPageResponse $content;
        final /* synthetic */ HawkeyeHubGuest $guest;
        Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C05531(HawkeyeHubGuest hawkeyeHubGuest, MagicBandLandingPageResponse magicBandLandingPageResponse, Continuation<? super C05531> continuation) {
            super(2, continuation);
            this.$guest = hawkeyeHubGuest;
            this.$content = magicBandLandingPageResponse;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return MagicBandLandingViewModel.this.new C05531(this.$guest, this.$content, continuation);
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
        public final Object invokeSuspend(Object obj) throws NoWhenBranchMatchedException {
            MutableLiveData mutableLiveData;
            ArrayList<Guests> arrayList;
            Object objInvoke;
            MagicBandDetails magicBandDetails;
            MagicBandsPlusViewState magicBandsPlusViewStateNoMagicBandsState;
            MutableLiveData mutableLiveData2;
            MagicBandDetails magicBandDetails2;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                mutableLiveData = MagicBandLandingViewModel.this._viewStateLiveData;
                HawkeyeGetMbpWithBondedDevicesUseCase hawkeyeGetMbpWithBondedDevicesUseCase = MagicBandLandingViewModel.this.hawkeyeGetMbpWithBondedDevicesUseCase;
                String id = this.$guest.getSimpleGuest().getId();
                MagicBandLandingPageResponse viewContent$dcl_magicband_plus_release = MagicBandLandingViewModel.this.getViewContent$dcl_magicband_plus_release();
                if (viewContent$dcl_magicband_plus_release == null || (magicBandDetails = viewContent$dcl_magicband_plus_release.getMagicBandDetails()) == null || (arrayList = magicBandDetails.getGuests()) == null) {
                    arrayList = new ArrayList<>();
                }
                this.L$0 = mutableLiveData;
                this.label = 1;
                objInvoke = hawkeyeGetMbpWithBondedDevicesUseCase.invoke(id, arrayList, this);
                if (objInvoke != coroutine_suspended) {
                }
                return coroutine_suspended;
            }
            if (i == 1) {
                MutableLiveData mutableLiveData3 = (MutableLiveData) this.L$0;
                ResultKt.throwOnFailure(obj);
                objInvoke = obj;
                mutableLiveData = mutableLiveData3;
            } else {
                if (i != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                mutableLiveData2 = (MutableLiveData) this.L$0;
                ResultKt.throwOnFailure(obj);
            }
            MagicBandsPlusViewState magicBandsPlusViewState = (MagicBandsPlusViewState) obj;
            mutableLiveData = mutableLiveData2;
            magicBandsPlusViewStateNoMagicBandsState = magicBandsPlusViewState;
            mutableLiveData.setValue(magicBandsPlusViewStateNoMagicBandsState);
            return Unit.INSTANCE;
            Result.Success success = (Result) objInvoke;
            if (success instanceof Result.Success) {
                Result.Success success2 = success;
                if (((List) success2.getData()).isEmpty()) {
                    MagicBandLandingViewModel magicBandLandingViewModel = MagicBandLandingViewModel.this;
                    MagicBandLandingPageResponse magicBandLandingPageResponse = this.$content;
                    magicBandsPlusViewStateNoMagicBandsState = magicBandLandingViewModel.noMagicBandsState((magicBandLandingPageResponse == null || (magicBandDetails2 = magicBandLandingPageResponse.getMagicBandDetails()) == null) ? null : magicBandDetails2.getMagicBandManageBandContent());
                } else {
                    MagicBandLandingViewModel magicBandLandingViewModel2 = MagicBandLandingViewModel.this;
                    List list = (List) success2.getData();
                    this.L$0 = mutableLiveData;
                    this.label = 2;
                    Object objLoadInitialMagicBandPlusDetails = magicBandLandingViewModel2.loadInitialMagicBandPlusDetails(list, this);
                    if (objLoadInitialMagicBandPlusDetails != coroutine_suspended) {
                        MutableLiveData mutableLiveData4 = mutableLiveData;
                        obj = objLoadInitialMagicBandPlusDetails;
                        mutableLiveData2 = mutableLiveData4;
                        MagicBandsPlusViewState magicBandsPlusViewState2 = (MagicBandsPlusViewState) obj;
                        mutableLiveData = mutableLiveData2;
                        magicBandsPlusViewStateNoMagicBandsState = magicBandsPlusViewState2;
                    }
                    return coroutine_suspended;
                }
            } else {
                if (!(success instanceof Result.Failure)) {
                    throw new NoWhenBranchMatchedException();
                }
                magicBandsPlusViewStateNoMagicBandsState = MagicBandsPlusViewState.ViewContentError.INSTANCE;
            }
            mutableLiveData.setValue(magicBandsPlusViewStateNoMagicBandsState);
            return Unit.INSTANCE;
        }
    }

    private final void loadMagicBandDetails(MagicBandLandingPageResponse content, HawkeyeHubGuest guest) throws SingleCoroutineJobManager.HawkeyeNoCoroutineScopeFound {
        this._viewStateLiveData.postValue(MagicBandsPlusViewState.LoadingBandDetails.INSTANCE);
        SingleCoroutineJobManager.launchWithId$default(this.singleJobManager, "magicbandplus_initialization_tag", null, new C05531(guest, content, null), 2, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object loadInitialMagicBandPlusDetails(List<HawkeyeMbpBaseInfoWithPhysicalDevice> list, Continuation<? super MagicBandsPlusViewState> continuation) throws NoWhenBranchMatchedException {
        C05521 c05521;
        if (continuation instanceof C05521) {
            c05521 = (C05521) continuation;
            int i = c05521.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c05521.label = i - Integer.MIN_VALUE;
            } else {
                c05521 = new C05521(continuation);
            }
        } else {
            c05521 = new C05521(continuation);
        }
        Object objInvoke = c05521.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c05521.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objInvoke);
            HawkeyeGetMagicBandPlusDetailsUseCase hawkeyeGetMagicBandPlusDetailsUseCase = this.getMbpDetailsUseCase;
            MagicBandUpdateMediaInformationResponse magicBandUpdateMediaInformationResponse = this.firmwareUpdateData;
            c05521.L$0 = this;
            c05521.L$1 = list;
            c05521.label = 1;
            objInvoke = hawkeyeGetMagicBandPlusDetailsUseCase.invoke(list, magicBandUpdateMediaInformationResponse, c05521);
            if (objInvoke == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            list = (List) c05521.L$1;
            this = (MagicBandLandingViewModel) c05521.L$0;
            ResultKt.throwOnFailure(objInvoke);
        }
        Result.Success success = (Result) objInvoke;
        if (!(success instanceof Result.Success)) {
            if (success instanceof Result.Failure) {
                return MagicBandsPlusViewState.GeneralError.INSTANCE;
            }
            throw new NoWhenBranchMatchedException();
        }
        List<HawkeyeMbpBaseInfoWithPhysicalDevice> list2 = list;
        final ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
        for (HawkeyeMbpBaseInfoWithPhysicalDevice hawkeyeMbpBaseInfoWithPhysicalDevice : list2) {
            arrayList.add(this.getMbpDataWithUpdatedDetails(hawkeyeMbpBaseInfoWithPhysicalDevice.getBaseInfo(), hawkeyeMbpBaseInfoWithPhysicalDevice.getPhysicalDevice(), (Map) success.getData()));
        }
        this.magicBandPlusDevices = arrayList;
        HawkeyeMbpInfoWithDetails hawkeyeMbpInfoWithDetails = (HawkeyeMbpInfoWithDetails) arrayList.get(this.selectedMagicBandPlusPosition);
        this.selectedMagicBandPlusVid = hawkeyeMbpInfoWithDetails.getBaseInfo().getVid();
        this.fetchAndPresentBatteryInformation();
        Function1 function1 = new Function1() { // from class: com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.ui.MagicBandLandingViewModel$$ExternalSyntheticLambda0
            public final Object invoke(Object obj) {
                return MagicBandLandingViewModel.loadInitialMagicBandPlusDetails$lambda$1(this.f$0, arrayList, ((Integer) obj).intValue());
            }
        };
        ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList, 10));
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            arrayList2.add(this.toUiModel((HawkeyeMbpInfoWithDetails) it.next()));
        }
        MagicBandsPlusViewState.HasMagicBandsState hasMagicBandsState = new MagicBandsPlusViewState.HasMagicBandsState(function1, arrayList2, this.toUiModel(hawkeyeMbpInfoWithDetails));
        if (hawkeyeMbpInfoWithDetails.getDetailsInfo() instanceof HawkeyeMBPDetailsInfoResult.HawkeyeMbpDetailsInfoSuccess) {
            this.handlePermissionsDisplayAndConnect(hawkeyeMbpInfoWithDetails);
        }
        return hasMagicBandsState;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final TextWithAccessibility loadInitialMagicBandPlusDetails$lambda$1(MagicBandLandingViewModel magicBandLandingViewModel, List list, int i) {
        return magicBandLandingViewModel.getBandPositionText(i, list.size());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final HawkeyeMagicBandPlusUiModel toUiModel(HawkeyeMbpInfoWithDetails hawkeyeMbpInfoWithDetails) throws NoWhenBranchMatchedException {
        HawkeyeMediaType.HawkeyeMediaTypeStatus activationStatus = hawkeyeMbpInfoWithDetails.getBaseInfo().getActivationStatus();
        int i = activationStatus == null ? -1 : WhenMappings.$EnumSwitchMapping$0[activationStatus.ordinal()];
        if (i == -1) {
            return toEmptyModel();
        }
        if (i == 1) {
            return toActivatedModel(hawkeyeMbpInfoWithDetails);
        }
        if (i == 2) {
            return toNotActiveOnBoardModel(hawkeyeMbpInfoWithDetails);
        }
        if (i == 3) {
            return toInActivatedModel(hawkeyeMbpInfoWithDetails);
        }
        if (i == 4) {
            return toLostModel(hawkeyeMbpInfoWithDetails);
        }
        if (i != 5) {
            throw new NoWhenBranchMatchedException();
        }
        return toEmptyModel();
    }

    private final boolean isPaired(HawkeyeMBPDetailsInfoResult hawkeyeMBPDetailsInfoResult) {
        return (hawkeyeMBPDetailsInfoResult instanceof HawkeyeMBPDetailsInfoResult.HawkeyeMbpDetailsInfoSuccess) && ((HawkeyeMBPDetailsInfoResult.HawkeyeMbpDetailsInfoSuccess) hawkeyeMBPDetailsInfoResult).getDetails().getPaired();
    }

    private final boolean getNeedsUpdate(HawkeyeMBPDetailsInfoResult hawkeyeMBPDetailsInfoResult) {
        return (hawkeyeMBPDetailsInfoResult instanceof HawkeyeMBPDetailsInfoResult.HawkeyeMbpDetailsInfoSuccess) && ((HawkeyeMBPDetailsInfoResult.HawkeyeMbpDetailsInfoSuccess) hawkeyeMBPDetailsInfoResult).getDetails().getUpdateDetail().getQuickUpdateStatus() == HawkeyeMBPlusUpdateStatus.UPDATE_NEEDED;
    }

    private final HawkeyeMagicBandPlusUiModel toActivatedModel(HawkeyeMbpInfoWithDetails magicBandPlus) {
        return new HawkeyeMagicBandPlusUiModel(new TextWithAccessibility(magicBandPlus.getBaseInfo().getDisplayVid(), this.mResourceProvider.getString(R$string.accessibility_management_band_id, magicBandPlus.getBaseInfo().getVid())), magicBandPlus.getBaseInfo().getAsset(), new TextWithAccessibility(magicBandPlus.getBaseInfo().getName(), this.mResourceProvider.getString(R$string.accessibility_management_band_name, magicBandPlus.getBaseInfo().getName())), false, magicBandPlus.getPhysicalDevice() != null, isPaired(magicBandPlus.getDetailsInfo()), getNeedsUpdate(magicBandPlus.getDetailsInfo()));
    }

    private final HawkeyeMagicBandPlusUiModel toNotActiveOnBoardModel(HawkeyeMbpInfoWithDetails magicBandPlus) {
        return new HawkeyeMagicBandPlusUiModel(new TextWithAccessibility(magicBandPlus.getBaseInfo().getDisplayVid(), this.mResourceProvider.getString(R$string.accessibility_management_band_id, magicBandPlus.getBaseInfo().getVid())), magicBandPlus.getBaseInfo().getAsset(), new TextWithAccessibility(magicBandPlus.getBaseInfo().getName(), this.mResourceProvider.getString(R$string.accessibility_management_band_name, magicBandPlus.getBaseInfo().getName())), false, magicBandPlus.getPhysicalDevice() != null, isPaired(magicBandPlus.getDetailsInfo()), getNeedsUpdate(magicBandPlus.getDetailsInfo()), 8, null);
    }

    private final HawkeyeMagicBandPlusUiModel toLostModel(HawkeyeMbpInfoWithDetails magicBandPlus) {
        return new HawkeyeMagicBandPlusUiModel(new TextWithAccessibility(magicBandPlus.getBaseInfo().getDisplayVid(), this.mResourceProvider.getString(R$string.accessibility_management_band_id, magicBandPlus.getBaseInfo().getVid())), magicBandPlus.getBaseInfo().getAsset(), new TextWithAccessibility(magicBandPlus.getBaseInfo().getName(), this.mResourceProvider.getString(R$string.accessibility_management_band_name, magicBandPlus.getBaseInfo().getName())), false, magicBandPlus.getPhysicalDevice() != null, isPaired(magicBandPlus.getDetailsInfo()), getNeedsUpdate(magicBandPlus.getDetailsInfo()), 8, null);
    }

    private final HawkeyeMagicBandPlusUiModel toInActivatedModel(HawkeyeMbpInfoWithDetails magicBandPlus) {
        return new HawkeyeMagicBandPlusUiModel(new TextWithAccessibility(magicBandPlus.getBaseInfo().getDisplayVid(), this.mResourceProvider.getString(R$string.accessibility_management_band_id, magicBandPlus.getBaseInfo().getVid())), magicBandPlus.getBaseInfo().getAsset(), new TextWithAccessibility(magicBandPlus.getBaseInfo().getName(), this.mResourceProvider.getString(R$string.accessibility_management_band_name, magicBandPlus.getBaseInfo().getName())), false, magicBandPlus.getPhysicalDevice() != null, isPaired(magicBandPlus.getDetailsInfo()), getNeedsUpdate(magicBandPlus.getDetailsInfo()), 8, null);
    }

    private final HawkeyeMagicBandPlusUiModel toEmptyModel() {
        return new HawkeyeMagicBandPlusUiModel(new TextWithAccessibility("", ""), null, new TextWithAccessibility("", ""), false, false, false, false, 8, null);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private final HawkeyeMbpInfoWithDetails getMbpDataWithUpdatedDetails(HawkeyeMbpBaseInfoWithPhysicalDevice.HawkeyeMagicBandPlusBaseInfo baseInfo, HawkeyeDevice physicalDevice, Map<String, ? extends Result<HawkeyeMagicBandPlusDetails>> detailsMap) throws NoWhenBranchMatchedException {
        String vid = baseInfo.getVid();
        HawkeyeMBPDetailsInfoResult hawkeyeMbpDetailsInfoSuccess = HawkeyeMBPDetailsInfoResult.HawkeyeMBPDetailsInfoNotFetched.INSTANCE;
        if (detailsMap.containsKey(vid)) {
            Result.Success success = (Result) detailsMap.get(vid);
            if (success instanceof Result.Success) {
                HawkeyeMagicBandPlusDetails hawkeyeMagicBandPlusDetails = (HawkeyeMagicBandPlusDetails) success.getData();
                this.currentFullMbpData = hawkeyeMagicBandPlusDetails;
                hawkeyeMbpDetailsInfoSuccess = new HawkeyeMBPDetailsInfoResult.HawkeyeMbpDetailsInfoSuccess(new HawkeyeMbpBaseInfoWithPhysicalDevice.HawkeyeMBPDetailsInfo(hawkeyeMagicBandPlusDetails.getPublicId(), physicalDevice != null, new HawkeyeMbpBaseInfoWithPhysicalDevice.HawkeyeMBPDetailsInfo.HawkeyeUpdateDetail(HawkeyeMBPlusUpdateStatus.INSTANCE.getUpdatedStatus(hawkeyeMagicBandPlusDetails.getUpdate(), physicalDevice != null ? physicalDevice.getVersions() : null), hawkeyeMagicBandPlusDetails.getUpdate()), hawkeyeMagicBandPlusDetails.getXbandId()));
            } else {
                if (!(success instanceof Result.Failure) && success != null) {
                    throw new NoWhenBranchMatchedException();
                }
                hawkeyeMbpDetailsInfoSuccess = HawkeyeMBPDetailsInfoResult.HawkeyeMBPDetailsInfoFail.INSTANCE;
            }
        }
        return new HawkeyeMbpInfoWithDetails(baseInfo, hawkeyeMbpDetailsInfoSuccess, physicalDevice, null, 8, null);
    }

    public final void onNewMagicBandSelected(int position) {
        if (this.selectedMagicBandPlusPosition == position) {
            return;
        }
        this._viewStateLiveData.setValue(new MagicBandsPlusViewState.SelectedMagicBandChanged(toUiModel(this.magicBandPlusDevices.get(position))));
        this.magicBandPlusHub = null;
        this.selectedMagicBandPlusPosition = position;
        fetchSelectedMagicBand();
    }

    /* JADX INFO: renamed from: com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.ui.MagicBandLandingViewModel$fetchSelectedMagicBand$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: MagicBandLandingViewModel.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    @DebugMetadata(c = "com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.ui.MagicBandLandingViewModel$fetchSelectedMagicBand$1", f = "MagicBandLandingViewModel.kt", i = {}, l = {455, 463}, m = "invokeSuspend", n = {}, s = {})
    static final class C05471 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        C05471(Continuation<? super C05471> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return MagicBandLandingViewModel.this.new C05471(continuation);
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
        /* JADX WARN: Code restructure failed: missing block: B:34:0x0099, code lost:
        
            if (r7 == r0) goto L35;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) throws NoWhenBranchMatchedException {
            ArrayList<Guests> arrayList;
            MagicBandDetails magicBandDetails;
            MagicBandDetails magicBandDetails2;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            MagicBandManageBandContent magicBandManageBandContent = null;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                HawkeyeGetMbpWithBondedDevicesUseCase hawkeyeGetMbpWithBondedDevicesUseCase = MagicBandLandingViewModel.this.hawkeyeGetMbpWithBondedDevicesUseCase;
                HawkeyeHubGuest hawkeyeHubGuest = MagicBandLandingViewModel.this.guest;
                if (hawkeyeHubGuest == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("guest");
                    hawkeyeHubGuest = null;
                }
                String id = hawkeyeHubGuest.getSimpleGuest().getId();
                MagicBandLandingPageResponse viewContent$dcl_magicband_plus_release = MagicBandLandingViewModel.this.getViewContent$dcl_magicband_plus_release();
                if (viewContent$dcl_magicband_plus_release == null || (magicBandDetails = viewContent$dcl_magicband_plus_release.getMagicBandDetails()) == null || (arrayList = magicBandDetails.getGuests()) == null) {
                    arrayList = new ArrayList<>();
                }
                this.label = 1;
                obj = hawkeyeGetMbpWithBondedDevicesUseCase.invoke(id, arrayList, this);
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
                Result.Success success2 = success;
                if (((List) success2.getData()).isEmpty()) {
                    MagicBandLandingViewModel magicBandLandingViewModel = MagicBandLandingViewModel.this;
                    MagicBandLandingPageResponse viewContent$dcl_magicband_plus_release2 = magicBandLandingViewModel.getViewContent$dcl_magicband_plus_release();
                    if (viewContent$dcl_magicband_plus_release2 != null && (magicBandDetails2 = viewContent$dcl_magicband_plus_release2.getMagicBandDetails()) != null) {
                        magicBandManageBandContent = magicBandDetails2.getMagicBandManageBandContent();
                    }
                    magicBandLandingViewModel.noMagicBandsState(magicBandManageBandContent);
                } else {
                    MagicBandLandingViewModel magicBandLandingViewModel2 = MagicBandLandingViewModel.this;
                    List list = (List) success2.getData();
                    this.label = 2;
                    obj = magicBandLandingViewModel2.loadInitialMagicBandPlusDetails(list, this);
                }
            } else {
                if (!(success instanceof Result.Failure)) {
                    throw new NoWhenBranchMatchedException();
                }
                MagicBandsPlusViewState.ViewContentError viewContentError = MagicBandsPlusViewState.ViewContentError.INSTANCE;
            }
            return Unit.INSTANCE;
        }
    }

    private final void fetchSelectedMagicBand() throws SingleCoroutineJobManager.HawkeyeNoCoroutineScopeFound {
        this._viewStateLiveData.setValue(MagicBandsPlusViewState.Connecting.INSTANCE);
        SingleCoroutineJobManager.launchWithId$default(this.singleJobManager, "magicbandplus_update_tag", null, new C05471(null), 2, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setBatteryStatusToNotConnected() {
        this._viewStateLiveData.setValue(new MagicBandsPlusViewState.UpdateBatteryStatus(handleBatteryIndicator$dcl_magicband_plus_release$default(this, null, 1, null)));
    }

    private final void fetchAndPresentBatteryInformation() {
        HawkeyePeripheralDeviceStatus physicalDeviceStatus;
        HawkeyeMbpInfoWithDetails hawkeyeMbpInfoWithDetails = (HawkeyeMbpInfoWithDetails) CollectionsKt.getOrNull(this.magicBandPlusDevices, this.selectedMagicBandPlusPosition);
        this._viewStateLiveData.setValue(new MagicBandsPlusViewState.UpdateBatteryStatus(handleBatteryIndicator$dcl_magicband_plus_release((hawkeyeMbpInfoWithDetails == null || (physicalDeviceStatus = hawkeyeMbpInfoWithDetails.getPhysicalDeviceStatus()) == null) ? null : physicalDeviceStatus.getBatteryStatus())));
    }

    private final List<HawkeyeHubGuest> getGuestList() {
        MagicBandDetails magicBandDetails;
        ArrayList<Guests> guests;
        ArrayList arrayList = new ArrayList();
        MagicBandLandingPageResponse magicBandLandingPageResponse = this.viewContent;
        if (magicBandLandingPageResponse != null && (magicBandDetails = magicBandLandingPageResponse.getMagicBandDetails()) != null && (guests = magicBandDetails.getGuests()) != null) {
            for (Guests guests2 : guests) {
                String personId = guests2.getPersonId();
                String str = "";
                if (personId == null) {
                    personId = "";
                }
                String guestName = guests2.getGuestName();
                if (guestName != null) {
                    str = guestName;
                }
                arrayList.add(new HawkeyeHubGuest(new HawkeyeSimpleGuest(personId, str, HawkeyeAccountType.PRIMARY), HawkeyeHubGuest.HawkeyeMediaLinkStatus.VIEW_MAGIC_BAND, ArraysKt.toList(HawkeyeHubGuest.HawkeyeAvailableProductType.values())));
            }
        }
        return arrayList;
    }

    private final TextWithAccessibility getBandPositionText(int currentPosition, int totalBands) {
        return new TextWithAccessibility(StringsKt.replace$default(StringsKt.replace$default("{currentBandPosition} of {total}", "{currentBandPosition}", String.valueOf(currentPosition), false, 4, (Object) null), "{total}", String.valueOf(totalBands), false, 4, (Object) null), (String) null, 2, (DefaultConstructorMarker) null);
    }

    /* JADX INFO: renamed from: com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.ui.MagicBandLandingViewModel$initialize$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: MagicBandLandingViewModel.kt */
    @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "it", "Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/ui/management_options/model/HawkeyeMbpInfoWithDetails;"}, k = 3, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    @DebugMetadata(c = "com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.ui.MagicBandLandingViewModel$initialize$1", f = "MagicBandLandingViewModel.kt", i = {}, l = {521}, m = "invokeSuspend", n = {}, s = {})
    static final class C05511 extends SuspendLambda implements Function2<HawkeyeMbpInfoWithDetails, Continuation<? super Unit>, Object> {
        /* synthetic */ Object L$0;
        int label;

        C05511(Continuation<? super C05511> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C05511 c05511 = MagicBandLandingViewModel.this.new C05511(continuation);
            c05511.L$0 = obj;
            return c05511;
        }

        public final Object invoke(HawkeyeMbpInfoWithDetails hawkeyeMbpInfoWithDetails, Continuation<? super Unit> continuation) {
            return create(hawkeyeMbpInfoWithDetails, continuation).invokeSuspend(Unit.INSTANCE);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                final HawkeyeMbpInfoWithDetails hawkeyeMbpInfoWithDetails = (HawkeyeMbpInfoWithDetails) this.L$0;
                HawkeyeThrottledExecutor hawkeyeThrottledExecutor = MagicBandLandingViewModel.this.throttledExecutor;
                CoroutineScope viewModelScope = ViewModelKt.getViewModelScope(MagicBandLandingViewModel.this);
                final MagicBandLandingViewModel magicBandLandingViewModel = MagicBandLandingViewModel.this;
                Function0<Unit> function0 = new Function0() { // from class: com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.ui.MagicBandLandingViewModel$initialize$1$$ExternalSyntheticLambda0
                    public final Object invoke() {
                        return MagicBandLandingViewModel.C05511.invokeSuspend$lambda$0(magicBandLandingViewModel, hawkeyeMbpInfoWithDetails);
                    }
                };
                final MagicBandLandingViewModel magicBandLandingViewModel2 = MagicBandLandingViewModel.this;
                Function0<Unit> function1 = new Function0() { // from class: com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.ui.MagicBandLandingViewModel$initialize$1$$ExternalSyntheticLambda1
                    public final Object invoke() {
                        return MagicBandLandingViewModel.C05511.invokeSuspend$lambda$1(magicBandLandingViewModel2);
                    }
                };
                this.label = 1;
                if (hawkeyeThrottledExecutor.execute(viewModelScope, function0, function1, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invokeSuspend$lambda$0(MagicBandLandingViewModel magicBandLandingViewModel, HawkeyeMbpInfoWithDetails hawkeyeMbpInfoWithDetails) {
            magicBandLandingViewModel.connectToMbpDevice(hawkeyeMbpInfoWithDetails);
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invokeSuspend$lambda$1(MagicBandLandingViewModel magicBandLandingViewModel) {
            magicBandLandingViewModel.updateUIToNotConnectedState();
            return Unit.INSTANCE;
        }
    }

    public final void initialize(HawkeyeHubGuest guest) {
        Intrinsics.checkNotNullParameter(guest, "guest");
        clearPreviousGuestState();
        FlowKt.launchIn(FlowKt.onEach(this.mbpConnectionRequestsFlow, new C05511(null)), ViewModelKt.getViewModelScope(this));
        this.selectedMagicBandPlusPosition = 0;
        this.guest = guest;
        loadData(this.viewContent, guest);
    }

    private final void clearPreviousGuestState() {
        this.magicBandPlusDevices = CollectionsKt.emptyList();
        this.magicBandPlusHub = null;
        this.selectedMagicBandPlusPosition = 0;
        this.mbpConnectionRequestsFlow = SharedFlowKt.MutableSharedFlow$default(0, 0, (BufferOverflow) null, 7, (Object) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void connectToMbpDevice(HawkeyeMbpInfoWithDetails mbpDevice) {
        HawkeyeDevice physicalDevice;
        if (!Intrinsics.areEqual(mbpDevice.getBaseInfo().getVid(), this.selectedMagicBandPlusVid) || (physicalDevice = mbpDevice.getPhysicalDevice()) == null) {
            return;
        }
        DLog.d("Connecting to device with id " + mbpDevice.getBaseInfo().getVid() + " and name: " + mbpDevice.getBaseInfo().getName(), new Object[0]);
        Job job = this.connectionJob;
        if (job != null) {
            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
        updateUIToConnectingState(mbpDevice);
        this.connectionJob = BuildersKt.launch$default(ViewModelKt.getViewModelScope(this), (CoroutineContext) null, (CoroutineStart) null, new MagicBandLandingViewModel$connectToMbpDevice$1$1(this, mbpDevice.getBaseInfo().getVid(), mbpDevice, physicalDevice, null), 3, (Object) null);
    }

    public static /* synthetic */ HawkeyeMagicBandPlusBatteryInformation handleBatteryIndicator$dcl_magicband_plus_release$default(MagicBandLandingViewModel magicBandLandingViewModel, HawkeyePeripheralBatteryStatus hawkeyePeripheralBatteryStatus, int i, Object obj) {
        if ((i & 1) != 0) {
            hawkeyePeripheralBatteryStatus = null;
        }
        return magicBandLandingViewModel.handleBatteryIndicator$dcl_magicband_plus_release(hawkeyePeripheralBatteryStatus);
    }

    public final HawkeyeMagicBandPlusBatteryInformation handleBatteryIndicator$dcl_magicband_plus_release(HawkeyePeripheralBatteryStatus batteryState) {
        DetailsScreen detailsScreen;
        DetailsScreen detailsScreen2;
        DetailsScreen detailsScreen3;
        DetailsScreen detailsScreen4;
        DetailsScreen detailsScreen5;
        DetailsScreen detailsScreen6;
        MagicBandDetails magicBandDetails;
        MagicBandManageBandContent magicBandManageBandContent;
        Assets assets;
        if (batteryState == null) {
            return new HawkeyeMagicBandPlusBatteryInformation(new MAAssetType.MAImageAsset(new MAImageAssetType.MAResourceImage(R$drawable.battery_not_connected_hdpi, (Float) null, 2, (DefaultConstructorMarker) null), (MAImageCropStrategy) null, 2, (DefaultConstructorMarker) null), new TextWithAccessibility("", ""));
        }
        MagicBandLandingPageResponse magicBandLandingPageResponse = this.viewContent;
        ArrayList<DetailsScreen> detailsScreen7 = (magicBandLandingPageResponse == null || (magicBandDetails = magicBandLandingPageResponse.getMagicBandDetails()) == null || (magicBandManageBandContent = magicBandDetails.getMagicBandManageBandContent()) == null || (assets = magicBandManageBandContent.getAssets()) == null) ? null : assets.getDetailsScreen();
        if (batteryState.isCharging()) {
            if (detailsScreen7 != null) {
                Iterator<T> it = detailsScreen7.iterator();
                do {
                    if (!it.hasNext()) {
                        throw new NoSuchElementException("Collection contains no element matching the predicate.");
                    }
                    detailsScreen6 = (DetailsScreen) it.next();
                } while (!Intrinsics.areEqual(detailsScreen6.getId(), "batteryCharging"));
            } else {
                detailsScreen6 = null;
            }
            MAAssetType.MAImageAsset mAImageAsset = new MAAssetType.MAImageAsset(new MAImageAssetType.MAImageUrl(String.valueOf(detailsScreen6 != null ? detailsScreen6.getUrl() : null), Integer.valueOf(R$drawable.battery_charging_hdpi), (Float) null, (MADrawableSpec) null, 12, (DefaultConstructorMarker) null), (MAImageCropStrategy) null, 2, (DefaultConstructorMarker) null);
            String string = this.mResourceProvider.getString(R$string.magicband_battery_charging, new Object[0]);
            ResourceProvider resourceProvider = this.mResourceProvider;
            return new HawkeyeMagicBandPlusBatteryInformation(mAImageAsset, new TextWithAccessibility(string, resourceProvider.getString(R$string.accessibility_management_battery_status, resourceProvider.getString(R$string.magicband_battery_charging, new Object[0]))));
        }
        int chargePercentage = batteryState.getChargePercentage();
        if (1 <= chargePercentage && chargePercentage < 25) {
            if (detailsScreen7 != null) {
                Iterator<T> it2 = detailsScreen7.iterator();
                do {
                    if (!it2.hasNext()) {
                        throw new NoSuchElementException("Collection contains no element matching the predicate.");
                    }
                    detailsScreen5 = (DetailsScreen) it2.next();
                } while (!Intrinsics.areEqual(detailsScreen5.getId(), "batteryChargeSoon"));
            } else {
                detailsScreen5 = null;
            }
            MAAssetType.MAImageAsset mAImageAsset2 = new MAAssetType.MAImageAsset(new MAImageAssetType.MAImageUrl(String.valueOf(detailsScreen5 != null ? detailsScreen5.getUrl() : null), Integer.valueOf(R$drawable.battery_charge_soon_hdpi), (Float) null, (MADrawableSpec) null, 12, (DefaultConstructorMarker) null), (MAImageCropStrategy) null, 2, (DefaultConstructorMarker) null);
            String string2 = this.mResourceProvider.getString(R$string.magicband_battery_charge_soon, new Object[0]);
            ResourceProvider resourceProvider2 = this.mResourceProvider;
            return new HawkeyeMagicBandPlusBatteryInformation(mAImageAsset2, new TextWithAccessibility(string2, resourceProvider2.getString(R$string.accessibility_management_battery_status, resourceProvider2.getString(R$string.magicband_battery_charge_soon, new Object[0]))));
        }
        if (25 <= chargePercentage && chargePercentage < 55) {
            if (detailsScreen7 != null) {
                Iterator<T> it3 = detailsScreen7.iterator();
                do {
                    if (!it3.hasNext()) {
                        throw new NoSuchElementException("Collection contains no element matching the predicate.");
                    }
                    detailsScreen4 = (DetailsScreen) it3.next();
                } while (!Intrinsics.areEqual(detailsScreen4.getId(), "batteryLow"));
            } else {
                detailsScreen4 = null;
            }
            MAAssetType.MAImageAsset mAImageAsset3 = new MAAssetType.MAImageAsset(new MAImageAssetType.MAImageUrl(String.valueOf(detailsScreen4 != null ? detailsScreen4.getUrl() : null), Integer.valueOf(R$drawable.battery_low_hdpi), (Float) null, (MADrawableSpec) null, 12, (DefaultConstructorMarker) null), (MAImageCropStrategy) null, 2, (DefaultConstructorMarker) null);
            String string3 = this.mResourceProvider.getString(R$string.magicband_battery_low, new Object[0]);
            ResourceProvider resourceProvider3 = this.mResourceProvider;
            return new HawkeyeMagicBandPlusBatteryInformation(mAImageAsset3, new TextWithAccessibility(string3, resourceProvider3.getString(R$string.accessibility_management_battery_status, resourceProvider3.getString(R$string.magicband_battery_low, new Object[0]))));
        }
        if (55 <= chargePercentage && chargePercentage < 75) {
            if (detailsScreen7 != null) {
                Iterator<T> it4 = detailsScreen7.iterator();
                do {
                    if (!it4.hasNext()) {
                        throw new NoSuchElementException("Collection contains no element matching the predicate.");
                    }
                    detailsScreen3 = (DetailsScreen) it4.next();
                } while (!Intrinsics.areEqual(detailsScreen3.getId(), "batteryPartial"));
            } else {
                detailsScreen3 = null;
            }
            MAAssetType.MAImageAsset mAImageAsset4 = new MAAssetType.MAImageAsset(new MAImageAssetType.MAImageUrl(String.valueOf(detailsScreen3 != null ? detailsScreen3.getUrl() : null), Integer.valueOf(R$drawable.battery_partial_hdpi), (Float) null, (MADrawableSpec) null, 12, (DefaultConstructorMarker) null), (MAImageCropStrategy) null, 2, (DefaultConstructorMarker) null);
            String string4 = this.mResourceProvider.getString(R$string.magicband_battery_partial, new Object[0]);
            ResourceProvider resourceProvider4 = this.mResourceProvider;
            return new HawkeyeMagicBandPlusBatteryInformation(mAImageAsset4, new TextWithAccessibility(string4, resourceProvider4.getString(R$string.accessibility_management_battery_status, resourceProvider4.getString(R$string.magicband_battery_partial, new Object[0]))));
        }
        if (75 > chargePercentage || chargePercentage >= 100) {
            if (detailsScreen7 != null) {
                Iterator<T> it5 = detailsScreen7.iterator();
                do {
                    if (!it5.hasNext()) {
                        throw new NoSuchElementException("Collection contains no element matching the predicate.");
                    }
                    detailsScreen = (DetailsScreen) it5.next();
                } while (!Intrinsics.areEqual(detailsScreen.getId(), "batteryNotConnected"));
            } else {
                detailsScreen = null;
            }
            return new HawkeyeMagicBandPlusBatteryInformation(new MAAssetType.MAImageAsset(new MAImageAssetType.MAImageUrl(String.valueOf(detailsScreen != null ? detailsScreen.getUrl() : null), Integer.valueOf(R$drawable.battery_not_connected_hdpi), (Float) null, (MADrawableSpec) null, 12, (DefaultConstructorMarker) null), (MAImageCropStrategy) null, 2, (DefaultConstructorMarker) null), new TextWithAccessibility("", ""));
        }
        if (detailsScreen7 != null) {
            Iterator<T> it6 = detailsScreen7.iterator();
            do {
                if (!it6.hasNext()) {
                    throw new NoSuchElementException("Collection contains no element matching the predicate.");
                }
                detailsScreen2 = (DetailsScreen) it6.next();
            } while (!Intrinsics.areEqual(detailsScreen2.getId(), "batteryFull"));
        } else {
            detailsScreen2 = null;
        }
        MAAssetType.MAImageAsset mAImageAsset5 = new MAAssetType.MAImageAsset(new MAImageAssetType.MAImageUrl(String.valueOf(detailsScreen2 != null ? detailsScreen2.getUrl() : null), Integer.valueOf(R$drawable.battery_full_hdpi), (Float) null, (MADrawableSpec) null, 12, (DefaultConstructorMarker) null), (MAImageCropStrategy) null, 2, (DefaultConstructorMarker) null);
        String string5 = this.mResourceProvider.getString(R$string.magicband_battery_full, new Object[0]);
        ResourceProvider resourceProvider5 = this.mResourceProvider;
        return new HawkeyeMagicBandPlusBatteryInformation(mAImageAsset5, new TextWithAccessibility(string5, resourceProvider5.getString(R$string.accessibility_management_battery_status, resourceProvider5.getString(R$string.magicband_battery_full, new Object[0]))));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    public final Object updateMagicBandPlusInformation(HawkeyeMbpInfoWithDetails hawkeyeMbpInfoWithDetails, MagicBandPlusHub magicBandPlusHub, HawkeyePeripheralDeviceStatus hawkeyePeripheralDeviceStatus, Continuation<? super Unit> continuation) {
        C05561 c05561;
        HawkeyeMbpInfoWithDetails hawkeyeMbpInfoWithDetails2;
        Object objSanitizeBatteryStatus;
        MagicBandLandingViewModel magicBandLandingViewModel = this;
        if (continuation instanceof C05561) {
            c05561 = (C05561) continuation;
            int i = c05561.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c05561.label = i - Integer.MIN_VALUE;
            } else {
                c05561 = magicBandLandingViewModel.new C05561(continuation);
            }
        } else {
            c05561 = magicBandLandingViewModel.new C05561(continuation);
        }
        Object obj = c05561.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c05561.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            c05561.L$0 = magicBandLandingViewModel;
            hawkeyeMbpInfoWithDetails2 = hawkeyeMbpInfoWithDetails;
            c05561.L$1 = hawkeyeMbpInfoWithDetails2;
            c05561.label = 1;
            objSanitizeBatteryStatus = magicBandLandingViewModel.sanitizeBatteryStatus(hawkeyePeripheralDeviceStatus, magicBandPlusHub, c05561);
            if (objSanitizeBatteryStatus == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            HawkeyeMbpInfoWithDetails hawkeyeMbpInfoWithDetails3 = (HawkeyeMbpInfoWithDetails) c05561.L$1;
            MagicBandLandingViewModel magicBandLandingViewModel2 = (MagicBandLandingViewModel) c05561.L$0;
            ResultKt.throwOnFailure(obj);
            hawkeyeMbpInfoWithDetails2 = hawkeyeMbpInfoWithDetails3;
            magicBandLandingViewModel = magicBandLandingViewModel2;
            objSanitizeBatteryStatus = obj;
        }
        HawkeyePeripheralDeviceStatus hawkeyePeripheralDeviceStatus2 = (HawkeyePeripheralDeviceStatus) objSanitizeBatteryStatus;
        LogInstrumentation.d("MagicBandLandingViewModel", "Device status returned success " + hawkeyePeripheralDeviceStatus2);
        final HawkeyeMbpInfoWithDetails hawkeyeMbpInfoWithDetailsCopy$default = HawkeyeMbpInfoWithDetails.copy$default(hawkeyeMbpInfoWithDetails2, null, null, null, hawkeyePeripheralDeviceStatus2, 7, null);
        final HawkeyeMbpInfoWithDetails hawkeyeMbpInfoWithDetailsCopy$default2 = HawkeyeMbpInfoWithDetails.copy$default(hawkeyeMbpInfoWithDetailsCopy$default, null, magicBandLandingViewModel.updateDetailsInfoForCurrentMbp(hawkeyeMbpInfoWithDetailsCopy$default), null, null, 13, null);
        magicBandLandingViewModel.magicBandPlusDevices = CollectionsExtensionsKt.update(magicBandLandingViewModel.magicBandPlusDevices, new Function1() { // from class: com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.ui.MagicBandLandingViewModel$$ExternalSyntheticLambda1
            public final Object invoke(Object obj2) {
                return Boolean.valueOf(MagicBandLandingViewModel.updateMagicBandPlusInformation$lambda$14(hawkeyeMbpInfoWithDetailsCopy$default, (HawkeyeMbpInfoWithDetails) obj2));
            }
        }, new Function1() { // from class: com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.ui.MagicBandLandingViewModel$$ExternalSyntheticLambda2
            public final Object invoke(Object obj2) {
                return MagicBandLandingViewModel.updateMagicBandPlusInformation$lambda$15(hawkeyeMbpInfoWithDetailsCopy$default2, (HawkeyeMbpInfoWithDetails) obj2);
            }
        });
        magicBandLandingViewModel.fetchAndPresentBatteryInformation();
        magicBandLandingViewModel._viewStateLiveData.setValue(new MagicBandsPlusViewState.ShowBandDetails(magicBandLandingViewModel.toUiModel(hawkeyeMbpInfoWithDetailsCopy$default2)));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean updateMagicBandPlusInformation$lambda$14(HawkeyeMbpInfoWithDetails hawkeyeMbpInfoWithDetails, HawkeyeMbpInfoWithDetails hawkeyeMbpInfoWithDetails2) {
        Intrinsics.checkNotNullParameter(hawkeyeMbpInfoWithDetails2, "oldDevice");
        return Intrinsics.areEqual(hawkeyeMbpInfoWithDetails2.getBaseInfo().getVid(), hawkeyeMbpInfoWithDetails.getBaseInfo().getVid());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object sanitizeBatteryStatus(HawkeyePeripheralDeviceStatus hawkeyePeripheralDeviceStatus, MagicBandPlusHub magicBandPlusHub, Continuation<? super HawkeyePeripheralDeviceStatus> continuation) {
        C05551 c05551;
        if (continuation instanceof C05551) {
            c05551 = (C05551) continuation;
            int i = c05551.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c05551.label = i - Integer.MIN_VALUE;
            } else {
                c05551 = new C05551(continuation);
            }
        } else {
            c05551 = new C05551(continuation);
        }
        Object deviceBatteryStatus = c05551.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c05551.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(deviceBatteryStatus);
            if (hawkeyePeripheralDeviceStatus.getBatteryStatus().getChargePercentage() != 0) {
                return hawkeyePeripheralDeviceStatus;
            }
            HawkeyeHeadless hawkeyeHeadless = this.hawkeyeHeadless;
            c05551.L$0 = hawkeyePeripheralDeviceStatus;
            c05551.label = 1;
            deviceBatteryStatus = hawkeyeHeadless.getDeviceBatteryStatus(magicBandPlusHub, c05551);
            if (deviceBatteryStatus == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            hawkeyePeripheralDeviceStatus = (HawkeyePeripheralDeviceStatus) c05551.L$0;
            ResultKt.throwOnFailure(deviceBatteryStatus);
        }
        HawkeyePeripheralDeviceStatus hawkeyePeripheralDeviceStatus2 = hawkeyePeripheralDeviceStatus;
        HawkeyeResult.Failure failure = (HawkeyeResult) deviceBatteryStatus;
        if (failure instanceof HawkeyeResult.Failure) {
            LogInstrumentation.d("MagicBandLandingViewModel", "error getting battery status: " + failure.getException());
        }
        HawkeyePeripheralBatteryStatus hawkeyePeripheralBatteryStatus = (HawkeyePeripheralBatteryStatus) HawkeyeResultKt.getData(failure);
        if (hawkeyePeripheralBatteryStatus != null) {
            if (hawkeyePeripheralBatteryStatus.getChargePercentage() == 0) {
                hawkeyePeripheralBatteryStatus = null;
            }
            HawkeyePeripheralBatteryStatus hawkeyePeripheralBatteryStatus2 = hawkeyePeripheralBatteryStatus;
            if (hawkeyePeripheralBatteryStatus2 != null) {
                LogInstrumentation.d("MagicBandLandingViewModel", "Got batteryStatus: " + hawkeyePeripheralBatteryStatus2);
                HawkeyePeripheralDeviceStatus hawkeyePeripheralDeviceStatusCopy$default = HawkeyePeripheralDeviceStatus.copy$default(hawkeyePeripheralDeviceStatus2, (String) null, hawkeyePeripheralBatteryStatus2, (HawkeyePeripheralDeviceStatus.DeviceVersions) null, (HawkeyePeripheralBleTokenStatus) null, (HawkeyePeripheralDeviceStatus.DeviceTogglesStatus) null, 29, (Object) null);
                if (hawkeyePeripheralDeviceStatusCopy$default != null) {
                    return hawkeyePeripheralDeviceStatusCopy$default;
                }
            }
        }
        return hawkeyePeripheralDeviceStatus2;
    }

    private final HawkeyeMBPDetailsInfoResult updateDetailsInfoForCurrentMbp(HawkeyeMbpInfoWithDetails mbpDevice) {
        HawkeyePeripheralDeviceStatus.DeviceVersions versions;
        HawkeyePeripheralDeviceStatus.DeviceVersions versions2;
        HawkeyeMBPlusUpdateStatus.Companion companion = HawkeyeMBPlusUpdateStatus.INSTANCE;
        HawkeyeMagicBandPlusDetails hawkeyeMagicBandPlusDetails = this.currentFullMbpData;
        HawkeyeMagicBandPlusDetails hawkeyeMagicBandPlusDetails2 = null;
        if (hawkeyeMagicBandPlusDetails == null) {
            Intrinsics.throwUninitializedPropertyAccessException("currentFullMbpData");
            hawkeyeMagicBandPlusDetails = null;
        }
        HawkeyeMagicBandPlusDetails.HawkeyeMbpSoftwareInfo update = hawkeyeMagicBandPlusDetails.getUpdate();
        HawkeyePeripheralDeviceStatus physicalDeviceStatus = mbpDevice.getPhysicalDeviceStatus();
        String firmwareVersion = (physicalDeviceStatus == null || (versions2 = physicalDeviceStatus.getVersions()) == null) ? null : versions2.getFirmwareVersion();
        HawkeyePeripheralDeviceStatus physicalDeviceStatus2 = mbpDevice.getPhysicalDeviceStatus();
        HawkeyeMBPlusUpdateStatus updatedStatus = companion.getUpdatedStatus(update, new HawkeyeDevice.Versions(firmwareVersion, (physicalDeviceStatus2 == null || (versions = physicalDeviceStatus2.getVersions()) == null) ? null : versions.getAssetVersion()));
        HawkeyeMagicBandPlusDetails hawkeyeMagicBandPlusDetails3 = this.currentFullMbpData;
        if (hawkeyeMagicBandPlusDetails3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("currentFullMbpData");
            hawkeyeMagicBandPlusDetails3 = null;
        }
        HawkeyeMbpBaseInfoWithPhysicalDevice.HawkeyeMBPDetailsInfo.HawkeyeUpdateDetail hawkeyeUpdateDetail = new HawkeyeMbpBaseInfoWithPhysicalDevice.HawkeyeMBPDetailsInfo.HawkeyeUpdateDetail(updatedStatus, hawkeyeMagicBandPlusDetails3.getUpdate());
        HawkeyeMagicBandPlusDetails hawkeyeMagicBandPlusDetails4 = this.currentFullMbpData;
        if (hawkeyeMagicBandPlusDetails4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("currentFullMbpData");
            hawkeyeMagicBandPlusDetails4 = null;
        }
        String publicId = hawkeyeMagicBandPlusDetails4.getPublicId();
        boolean z = mbpDevice.getPhysicalDevice() != null;
        HawkeyeMagicBandPlusDetails hawkeyeMagicBandPlusDetails5 = this.currentFullMbpData;
        if (hawkeyeMagicBandPlusDetails5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("currentFullMbpData");
        } else {
            hawkeyeMagicBandPlusDetails2 = hawkeyeMagicBandPlusDetails5;
        }
        return new HawkeyeMBPDetailsInfoResult.HawkeyeMbpDetailsInfoSuccess(new HawkeyeMbpBaseInfoWithPhysicalDevice.HawkeyeMBPDetailsInfo(publicId, z, hawkeyeUpdateDetail, hawkeyeMagicBandPlusDetails2.getXbandId()));
    }

    private final void updateUIToConnectingState(HawkeyeMbpInfoWithDetails device) {
        this._viewStateLiveData.setValue(new MagicBandsPlusViewState.ShowBandDetails(toUiModel(device)));
        this._viewStateLiveData.setValue(MagicBandsPlusViewState.Connecting.INSTANCE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void updateUIToNotConnectedState() {
        this._viewStateLiveData.setValue(MagicBandsPlusViewState.NotConnected.INSTANCE);
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0040  */
    private final void loadData(MagicBandLandingPageResponse content, HawkeyeHubGuest guest) throws SingleCoroutineJobManager.HawkeyeNoCoroutineScopeFound {
        ArrayList<Products> products;
        MagicBandDetails magicBandDetails;
        MagicBandDetails magicBandDetails2;
        ArrayList<Guests> guests;
        Guests guests2;
        MagicBandManageBandContent magicBandManageBandContent = null;
        if (content == null || (magicBandDetails2 = content.getMagicBandDetails()) == null || (guests = magicBandDetails2.getGuests()) == null) {
            products = null;
        } else {
            Iterator<T> it = guests.iterator();
            do {
                if (!it.hasNext()) {
                    throw new NoSuchElementException("Collection contains no element matching the predicate.");
                }
                guests2 = (Guests) it.next();
            } while (!Intrinsics.areEqual(guests2.getPersonId(), guest.getSimpleGuest().getId()));
            if (guests2 != null) {
                products = guests2.getProducts();
            } else {
                products = null;
            }
        }
        if (products == null || products.isEmpty()) {
            MutableLiveData<MagicBandsPlusViewState> mutableLiveData = this._viewStateLiveData;
            if (content != null && (magicBandDetails = content.getMagicBandDetails()) != null) {
                magicBandManageBandContent = magicBandDetails.getMagicBandManageBandContent();
            }
            mutableLiveData.setValue(noMagicBandsState(magicBandManageBandContent));
            return;
        }
        loadMagicBandDetails(content, guest);
    }

    public final HawkeyePairingFlowActivity.HawkeyePairingData getMagicBandFromService() {
        HawkeyeMbpInfoWithDetails hawkeyeMbpInfoWithDetails = this.magicBandPlusDevices.get(this.selectedMagicBandPlusPosition);
        HawkeyeHubGuest hawkeyeHubGuest = this.guest;
        if (hawkeyeHubGuest == null) {
            Intrinsics.throwUninitializedPropertyAccessException("guest");
            hawkeyeHubGuest = null;
        }
        String id = hawkeyeHubGuest.getSimpleGuest().getId();
        String vid = hawkeyeMbpInfoWithDetails.getBaseInfo().getVid();
        String vid2 = hawkeyeMbpInfoWithDetails.getBaseInfo().getVid();
        HawkeyeMBPDetailsInfoResult detailsInfo = hawkeyeMbpInfoWithDetails.getDetailsInfo();
        Intrinsics.checkNotNull(detailsInfo, "null cannot be cast to non-null type com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.ui.management_options.model.HawkeyeMBPDetailsInfoResult.HawkeyeMbpDetailsInfoSuccess");
        return new HawkeyePairingFlowActivity.HawkeyePairingData(id, vid, vid2, ((HawkeyeMBPDetailsInfoResult.HawkeyeMbpDetailsInfoSuccess) detailsInfo).getDetails().getUpdateDetail().getDetailedUpdateInformation(), false, 16, null);
    }

    /* JADX INFO: renamed from: getMagicBandVersion, reason: from getter */
    public final MagicBandUpdateMediaInformationResponse getFirmwareUpdateData() {
        return this.firmwareUpdateData;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final MagicBandsPlusViewState.NoMagicBands noMagicBandsState(MagicBandManageBandContent content) {
        Assets assets;
        ArrayList<DetailsScreen> detailsScreen;
        String url = null;
        TextWithAccessibility textWithAccessibility = new TextWithAccessibility(String.valueOf(content != null ? content.getEmptyState() : null), String.valueOf(content != null ? content.getEmptyStateAccessibility() : null));
        if (content != null && (assets = content.getAssets()) != null && (detailsScreen = assets.getDetailsScreen()) != null) {
            for (DetailsScreen detailsScreen2 : detailsScreen) {
                if (Intrinsics.areEqual(detailsScreen2.getId(), "emptyMagicBandPlus")) {
                    if (detailsScreen2 != null) {
                        url = detailsScreen2.getUrl();
                    }
                }
            }
            throw new NoSuchElementException("Collection contains no element matching the predicate.");
        }
        return new MagicBandsPlusViewState.NoMagicBands(textWithAccessibility, String.valueOf(url));
    }

    public final void onUpdateResult(int result) {
        if (result == -1 && CollectionsKt.getOrNull(this.magicBandPlusDevices, this.selectedMagicBandPlusPosition) != null) {
            this._viewStateLiveData.setValue(new MagicBandsPlusViewState.FirmwareUpdateSucceeded(toUiModel(this.magicBandPlusDevices.get(this.selectedMagicBandPlusPosition))));
            BuildersKt.launch$default(ViewModelKt.getViewModelScope(this), (CoroutineContext) null, (CoroutineStart) null, new C05541(null), 3, (Object) null);
        } else {
            this._viewStateLiveData.setValue(new MagicBandsPlusViewState.FirmwareUpdateFailed(toUiModel(this.magicBandPlusDevices.get(this.selectedMagicBandPlusPosition))));
        }
    }

    /* JADX INFO: renamed from: com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.ui.MagicBandLandingViewModel$onUpdateResult$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: MagicBandLandingViewModel.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    @DebugMetadata(c = "com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.ui.MagicBandLandingViewModel$onUpdateResult$1", f = "MagicBandLandingViewModel.kt", i = {}, l = {840}, m = "invokeSuspend", n = {}, s = {})
    static final class C05541 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        C05541(Continuation<? super C05541> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return MagicBandLandingViewModel.this.new C05541(continuation);
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                MutableSharedFlow mutableSharedFlow = MagicBandLandingViewModel.this.mbpConnectionRequestsFlow;
                Object obj2 = MagicBandLandingViewModel.this.magicBandPlusDevices.get(MagicBandLandingViewModel.this.selectedMagicBandPlusPosition);
                this.label = 1;
                if (mutableSharedFlow.emit(obj2, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }
    }

    public final void onPairingFlowResult(int result) {
        if (result == -1) {
            fetchSelectedMagicBand();
        } else {
            this._viewStateLiveData.setValue(MagicBandsPlusViewState.PairingFailed.INSTANCE);
        }
    }

    public final void onReconnectMagicBand() {
        HawkeyeMbpInfoWithDetails hawkeyeMbpInfoWithDetails = (HawkeyeMbpInfoWithDetails) CollectionsKt.getOrNull(this.magicBandPlusDevices, this.selectedMagicBandPlusPosition);
        if (hawkeyeMbpInfoWithDetails != null) {
            this._viewStateLiveData.setValue(MagicBandsPlusViewState.Connecting.INSTANCE);
            handleSelectedMBPlusDetailsDisplay(hawkeyeMbpInfoWithDetails);
        }
    }

    /* JADX INFO: renamed from: com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.ui.MagicBandLandingViewModel$handleSelectedMBPlusDetailsDisplay$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: MagicBandLandingViewModel.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    @DebugMetadata(c = "com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.ui.MagicBandLandingViewModel$handleSelectedMBPlusDetailsDisplay$1", f = "MagicBandLandingViewModel.kt", i = {}, l = {867}, m = "invokeSuspend", n = {}, s = {})
    static final class C05501 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ HawkeyeMbpInfoWithDetails $device;
        int label;
        final /* synthetic */ MagicBandLandingViewModel this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C05501(HawkeyeMbpInfoWithDetails hawkeyeMbpInfoWithDetails, MagicBandLandingViewModel magicBandLandingViewModel, Continuation<? super C05501> continuation) {
            super(2, continuation);
            this.$device = hawkeyeMbpInfoWithDetails;
            this.this$0 = magicBandLandingViewModel;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C05501(this.$device, this.this$0, continuation);
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
        public final Object invokeSuspend(Object obj) throws NoWhenBranchMatchedException {
            HawkeyeMbpInfoWithDetails hawkeyeMbpInfoWithDetails;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                if (this.$device.getPhysicalDevice() == null) {
                    MagicBandLandingViewModel magicBandLandingViewModel = this.this$0;
                    HawkeyeMbpInfoWithDetails hawkeyeMbpInfoWithDetails2 = this.$device;
                    this.label = 1;
                    obj = magicBandLandingViewModel.getUpdatedMbpPhysicalDeviceForVid(hawkeyeMbpInfoWithDetails2, this);
                    if (obj == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    hawkeyeMbpInfoWithDetails = this.$device;
                }
                this.this$0.handlePermissionsDisplayAndConnect(hawkeyeMbpInfoWithDetails);
                return Unit.INSTANCE;
            }
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            hawkeyeMbpInfoWithDetails = (HawkeyeMbpInfoWithDetails) obj;
            this.this$0.handlePermissionsDisplayAndConnect(hawkeyeMbpInfoWithDetails);
            return Unit.INSTANCE;
        }
    }

    private final void handleSelectedMBPlusDetailsDisplay(HawkeyeMbpInfoWithDetails device) {
        BuildersKt.launch$default(ViewModelKt.getViewModelScope(this), (CoroutineContext) null, (CoroutineStart) null, new C05501(device, this, null), 3, (Object) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object getUpdatedMbpPhysicalDeviceForVid(HawkeyeMbpInfoWithDetails hawkeyeMbpInfoWithDetails, Continuation<? super HawkeyeMbpInfoWithDetails> continuation) throws NoWhenBranchMatchedException {
        C05481 c05481;
        if (continuation instanceof C05481) {
            c05481 = (C05481) continuation;
            int i = c05481.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c05481.label = i - Integer.MIN_VALUE;
            } else {
                c05481 = new C05481(continuation);
            }
        } else {
            c05481 = new C05481(continuation);
        }
        Object previouslyBondedDevices = c05481.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c05481.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(previouslyBondedDevices);
            HawkeyeHeadless hawkeyeHeadless = this.hawkeyeHeadless;
            c05481.L$0 = this;
            c05481.L$1 = hawkeyeMbpInfoWithDetails;
            c05481.label = 1;
            previouslyBondedDevices = hawkeyeHeadless.getPreviouslyBondedDevices(c05481);
            if (previouslyBondedDevices == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            hawkeyeMbpInfoWithDetails = (HawkeyeMbpInfoWithDetails) c05481.L$1;
            this = (MagicBandLandingViewModel) c05481.L$0;
            ResultKt.throwOnFailure(previouslyBondedDevices);
        }
        HawkeyeMbpInfoWithDetails hawkeyeMbpInfoWithDetails2 = hawkeyeMbpInfoWithDetails;
        Result.Success mAResult = ResultExtKt.toMAResult((HawkeyeResult) previouslyBondedDevices);
        if (mAResult instanceof Result.Success) {
            HawkeyeDevice hawkeyeDeviceInvoke = this.findDeviceForVidUseCase.invoke(hawkeyeMbpInfoWithDetails2.getBaseInfo().getVid(), (List) mAResult.getData());
            if (hawkeyeDeviceInvoke != null) {
                final HawkeyeMbpInfoWithDetails hawkeyeMbpInfoWithDetailsCopy$default = HawkeyeMbpInfoWithDetails.copy$default(hawkeyeMbpInfoWithDetails2, null, null, hawkeyeDeviceInvoke, null, 11, null);
                this.magicBandPlusDevices = CollectionsExtensionsKt.update(this.magicBandPlusDevices, new Function1() { // from class: com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.ui.MagicBandLandingViewModel$$ExternalSyntheticLambda3
                    public final Object invoke(Object obj) {
                        return Boolean.valueOf(MagicBandLandingViewModel.getUpdatedMbpPhysicalDeviceForVid$lambda$24$lambda$22(hawkeyeMbpInfoWithDetailsCopy$default, (HawkeyeMbpInfoWithDetails) obj));
                    }
                }, new Function1() { // from class: com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.ui.MagicBandLandingViewModel$$ExternalSyntheticLambda4
                    public final Object invoke(Object obj) {
                        return MagicBandLandingViewModel.getUpdatedMbpPhysicalDeviceForVid$lambda$24$lambda$23(hawkeyeMbpInfoWithDetailsCopy$default, (HawkeyeMbpInfoWithDetails) obj);
                    }
                });
                if (hawkeyeMbpInfoWithDetailsCopy$default != null) {
                    return hawkeyeMbpInfoWithDetailsCopy$default;
                }
            }
        } else if (!(mAResult instanceof Result.Failure)) {
            throw new NoWhenBranchMatchedException();
        }
        return hawkeyeMbpInfoWithDetails2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean getUpdatedMbpPhysicalDeviceForVid$lambda$24$lambda$22(HawkeyeMbpInfoWithDetails hawkeyeMbpInfoWithDetails, HawkeyeMbpInfoWithDetails hawkeyeMbpInfoWithDetails2) {
        Intrinsics.checkNotNullParameter(hawkeyeMbpInfoWithDetails2, "oldUiBand");
        return Intrinsics.areEqual(hawkeyeMbpInfoWithDetails.getBaseInfo().getVid(), hawkeyeMbpInfoWithDetails2.getBaseInfo().getVid());
    }

    /* JADX INFO: renamed from: com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.ui.MagicBandLandingViewModel$handlePermissionsDisplayAndConnect$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: MagicBandLandingViewModel.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    @DebugMetadata(c = "com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.ui.MagicBandLandingViewModel$handlePermissionsDisplayAndConnect$1", f = "MagicBandLandingViewModel.kt", i = {}, l = {894}, m = "invokeSuspend", n = {}, s = {})
    static final class C05491 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ HawkeyeMbpInfoWithDetails $mbpDevice;
        int label;
        final /* synthetic */ MagicBandLandingViewModel this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C05491(HawkeyeMbpInfoWithDetails hawkeyeMbpInfoWithDetails, MagicBandLandingViewModel magicBandLandingViewModel, Continuation<? super C05491> continuation) {
            super(2, continuation);
            this.$mbpDevice = hawkeyeMbpInfoWithDetails;
            this.this$0 = magicBandLandingViewModel;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C05491(this.$mbpDevice, this.this$0, continuation);
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                if (this.$mbpDevice.getPhysicalDevice() != null) {
                    MutableSharedFlow mutableSharedFlow = this.this$0.mbpConnectionRequestsFlow;
                    HawkeyeMbpInfoWithDetails hawkeyeMbpInfoWithDetails = this.$mbpDevice;
                    this.label = 1;
                    if (mutableSharedFlow.emit(hawkeyeMbpInfoWithDetails, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    this.this$0._viewStateLiveData.setValue(new MagicBandsPlusViewState.ShowBandDetails(this.this$0.toUiModel(this.$mbpDevice)));
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void handlePermissionsDisplayAndConnect(HawkeyeMbpInfoWithDetails mbpDevice) {
        BuildersKt.launch$default(ViewModelKt.getViewModelScope(this), (CoroutineContext) null, (CoroutineStart) null, new C05491(mbpDevice, this, null), 3, (Object) null);
    }

    public static /* synthetic */ void checkShouldDisplayPermissions$default(MagicBandLandingViewModel magicBandLandingViewModel, boolean z, boolean z2, int i, Object obj) {
        if ((i & 1) != 0) {
            z = false;
        }
        if ((i & 2) != 0) {
            z2 = false;
        }
        magicBandLandingViewModel.checkShouldDisplayPermissions(z, z2);
    }

    /* JADX INFO: renamed from: com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.ui.MagicBandLandingViewModel$checkShouldDisplayPermissions$1, reason: invalid class name */
    /* JADX INFO: compiled from: MagicBandLandingViewModel.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    @DebugMetadata(c = "com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.ui.MagicBandLandingViewModel$checkShouldDisplayPermissions$1", f = "MagicBandLandingViewModel.kt", i = {}, l = {904}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ boolean $isFromResult;
        final /* synthetic */ boolean $isFromSettingsModal;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(boolean z, boolean z2, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$isFromSettingsModal = z;
            this.$isFromResult = z2;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return MagicBandLandingViewModel.this.new AnonymousClass1(this.$isFromSettingsModal, this.$isFromResult, continuation);
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                MagicBandLandingViewModel magicBandLandingViewModel = MagicBandLandingViewModel.this;
                HawkeyeMbpInfoWithDetails hawkeyeMbpInfoWithDetails = (HawkeyeMbpInfoWithDetails) magicBandLandingViewModel.magicBandPlusDevices.get(MagicBandLandingViewModel.this.selectedMagicBandPlusPosition);
                boolean z = this.$isFromSettingsModal;
                boolean z2 = this.$isFromResult;
                this.label = 1;
                if (magicBandLandingViewModel.checkPermissionsAndConnect(hawkeyeMbpInfoWithDetails, z, z2, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }
    }

    public final void checkShouldDisplayPermissions(boolean isFromSettingsModal, boolean isFromResult) {
        if (this.magicBandPlusDevices.isEmpty()) {
            return;
        }
        BuildersKt.launch$default(ViewModelKt.getViewModelScope(this), (CoroutineContext) null, (CoroutineStart) null, new AnonymousClass1(isFromSettingsModal, isFromResult, null), 3, (Object) null);
    }

    public final void startFirmwareUpdate() {
        HawkeyeMbpInfoWithDetails hawkeyeMbpInfoWithDetails = (HawkeyeMbpInfoWithDetails) CollectionsKt.getOrNull(this.magicBandPlusDevices, this.selectedMagicBandPlusPosition);
        if (hawkeyeMbpInfoWithDetails != null) {
            if (this.updateType == null) {
                this._viewStateLiveData.setValue(new MagicBandsPlusViewState.FirmwareUpdateFailed(toUiModel(hawkeyeMbpInfoWithDetails)));
            } else {
                this._viewStateLiveData.setValue(new MagicBandsPlusViewState.FirmwareUpdateReady(getUpdateScreenParams()));
            }
        }
    }

    private final HawkeyeUpdateScreenParams getUpdateScreenParams() {
        MagicBandDetails magicBandDetails;
        MagicBandDetails magicBandDetails2;
        MagicBandManageBandContent magicBandManageBandContent;
        String text = toUiModel(this.magicBandPlusDevices.get(this.selectedMagicBandPlusPosition)).getVid().getText();
        String text2 = toUiModel(this.magicBandPlusDevices.get(this.selectedMagicBandPlusPosition)).getVid().getText();
        HawkeyeUpdateType hawkeyeUpdateType = this.updateType;
        Intrinsics.checkNotNull(hawkeyeUpdateType);
        MagicBandLandingPageResponse viewContent = getViewContent();
        MagicBandConfiguration magicBandConfiguration = null;
        Assets assets = (viewContent == null || (magicBandDetails2 = viewContent.getMagicBandDetails()) == null || (magicBandManageBandContent = magicBandDetails2.getMagicBandManageBandContent()) == null) ? null : magicBandManageBandContent.getAssets();
        MagicBandLandingPageResponse viewContent2 = getViewContent();
        if (viewContent2 != null && (magicBandDetails = viewContent2.getMagicBandDetails()) != null) {
            magicBandConfiguration = magicBandDetails.getMagicBandConfiguration();
        }
        return new HawkeyeUpdateScreenParams(text, text2, hawkeyeUpdateType, assets, magicBandConfiguration);
    }

    public final MagicBandLandingPageResponse getViewContent() {
        return this.viewContent;
    }

    public final HawkeyeMediaType.HawkeyeMediaTypeStatus getMagicBandPlusActivate() {
        HawkeyeMbpBaseInfoWithPhysicalDevice.HawkeyeMagicBandPlusBaseInfo baseInfo;
        HawkeyeMbpInfoWithDetails hawkeyeMbpInfoWithDetails = (HawkeyeMbpInfoWithDetails) CollectionsKt.getOrNull(this.magicBandPlusDevices, this.selectedMagicBandPlusPosition);
        if (hawkeyeMbpInfoWithDetails == null || (baseInfo = hawkeyeMbpInfoWithDetails.getBaseInfo()) == null) {
            return null;
        }
        return baseInfo.getActivationStatus();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final Object checkPermissionsAndConnect(HawkeyeMbpInfoWithDetails hawkeyeMbpInfoWithDetails, boolean z, boolean z2, Continuation<? super Unit> continuation) throws NoWhenBranchMatchedException {
        HawkeyeReadyToQueryStatus readyToQueryStatus = this.hawkeyeHeadless.getReadyToQueryStatus();
        if (Intrinsics.areEqual(readyToQueryStatus, HawkeyeReadyToQueryStatus.Ready.INSTANCE)) {
            LogInstrumentation.d("MagicBandLandingViewModel", "Device is Ready");
            if (hawkeyeMbpInfoWithDetails.getPhysicalDevice() != null && !z && !z2) {
                Object objEmit = this.mbpConnectionRequestsFlow.emit(hawkeyeMbpInfoWithDetails, continuation);
                return objEmit == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objEmit : Unit.INSTANCE;
            }
            if (!z && z2) {
                this._viewStateLiveData.setValue(MagicBandsPlusViewState.Connecting.INSTANCE);
            } else {
                this._viewStateLiveData.setValue(new MagicBandsPlusViewState.ShowBandDetails(toUiModel(hawkeyeMbpInfoWithDetails)));
            }
        } else {
            if (!(readyToQueryStatus instanceof HawkeyeReadyToQueryStatus.PermissionsNeeded) && !(readyToQueryStatus instanceof HawkeyeReadyToQueryStatus.Unknown)) {
                throw new NoWhenBranchMatchedException();
            }
            LogInstrumentation.d("MagicBandLandingViewModel", "PermissionsNeeded");
            if (hawkeyeMbpInfoWithDetails.getPhysicalDevice() != null) {
                updateUIToNotConnectedState();
            } else {
                this._viewStateLiveData.setValue(new MagicBandsPlusViewState.ShowBandDetails(toUiModel(hawkeyeMbpInfoWithDetails)));
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void checkAndReportBandUpdate(HawkeyeMbpInfoWithDetails mbpDevice) {
        HawkeyeMbpBaseInfoWithPhysicalDevice.HawkeyeMBPDetailsInfo details;
        HawkeyeMbpBaseInfoWithPhysicalDevice.HawkeyeMBPDetailsInfo.HawkeyeUpdateDetail updateDetail;
        HawkeyeMBPDetailsInfoResult detailsInfo = mbpDevice.getDetailsInfo();
        HawkeyeMBPDetailsInfoResult.HawkeyeMbpDetailsInfoSuccess hawkeyeMbpDetailsInfoSuccess = detailsInfo instanceof HawkeyeMBPDetailsInfoResult.HawkeyeMbpDetailsInfoSuccess ? (HawkeyeMBPDetailsInfoResult.HawkeyeMbpDetailsInfoSuccess) detailsInfo : null;
        if (((hawkeyeMbpDetailsInfoSuccess == null || (details = hawkeyeMbpDetailsInfoSuccess.getDetails()) == null || (updateDetail = details.getUpdateDetail()) == null) ? null : updateDetail.getQuickUpdateStatus()) == HawkeyeMBPlusUpdateStatus.UPDATE_NEEDED) {
            HawkeyeReporterProvider hawkeyeReporterProvider = this.hawkeyeReporterProvider;
            String vid = mbpDevice.getBaseInfo().getVid();
            HawkeyeHubGuest hawkeyeHubGuest = this.guest;
            if (hawkeyeHubGuest == null) {
                Intrinsics.throwUninitializedPropertyAccessException("guest");
                hawkeyeHubGuest = null;
            }
            hawkeyeReporterProvider.reportBandUpdate(vid, hawkeyeHubGuest.getSimpleGuest().getId(), "bandInfo", null);
        }
    }

    public final void updatePairingLocationPermissions(boolean canShowDialogAgain) {
        this.pairingPermissionsPreferences.setFirstTimeAskingLocationPermission(false);
        this.pairingPermissionsPreferences.setNeverAskAgainLocationPermission(!canShowDialogAgain);
    }

    public final void updatePairingBluetoothPermissions(boolean canShowDialogAgain) {
        this.pairingPermissionsPreferences.setFirstTimeAskingBluetoothScanningPermission(false);
        this.pairingPermissionsPreferences.setNeverAskAgainBluetoothScanningPermission(!canShowDialogAgain);
    }

    public final void navigateToLocationSettingScreen() {
        this.navigateToLocationSettingScreen.setValue(Boolean.valueOf(this.pairingPermissionsPreferences.getNeverAskAgainLocationPermission() || this.pairingPermissionsPreferences.isFirstTimeAskingLocationPermission()));
    }

    public final void navigateToBluetoothSettingScreen() {
        this.navigateToBluetoothSettingScreen.setValue(Boolean.valueOf(this.pairingPermissionsPreferences.getNeverAskAgainBluetoothPermission() || this.pairingPermissionsPreferences.isFirstTimeAskingBluetoothPermission()));
    }

    public final void refreshPairingPermissions(boolean allPermissionsGranted) {
        if (allPermissionsGranted) {
            this.pairingPermissionsPreferences.setNeverAskAgainBluetoothScanningPermission(false);
            this.pairingPermissionsPreferences.setNeverAskAgainLocationPermission(false);
        }
    }

    public final void logBTPermissionAccepted() {
        this.magicBLETracker.logPermissionAcceptedFromDisneyBandPlus();
    }

    public final void logBTPermissionRejected() {
        this.magicBLETracker.logPermissionRejectedFromDisneyBandPlus();
    }

    public final HawkeyeSettingsModalActivity.HawkeyeSettingsData createSettingData() {
        MAAssetType image = toUiModel(this.magicBandPlusDevices.get(this.selectedMagicBandPlusPosition)).getImage();
        HawkeyeHubGuest hawkeyeHubGuest = null;
        if (image == null) {
            return null;
        }
        HawkeyeMediaType.HawkeyeMagicBandPlus hawkeyeMagicBandPlus = new HawkeyeMediaType.HawkeyeMagicBandPlus(toUiModel(this.magicBandPlusDevices.get(this.selectedMagicBandPlusPosition)).getVid().getText(), image, HawkeyeMediaType.HawkeyeMediaTypeStatus.ACTIVATED, toUiModel(this.magicBandPlusDevices.get(this.selectedMagicBandPlusPosition)).getProductName().getText(), true);
        HawkeyeHubGuest hawkeyeHubGuest2 = this.guest;
        if (hawkeyeHubGuest2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("guest");
        } else {
            hawkeyeHubGuest = hawkeyeHubGuest2;
        }
        return new HawkeyeSettingsModalActivity.HawkeyeSettingsData(hawkeyeMagicBandPlus, new HawkeyeHubGuest(hawkeyeHubGuest.getSimpleGuest(), HawkeyeHubGuest.HawkeyeMediaLinkStatus.VIEW_MAGIC_BAND, ArraysKt.toList(HawkeyeHubGuest.HawkeyeAvailableProductType.values())));
    }
}
