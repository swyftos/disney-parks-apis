package com.disney.ore_self_encode_plugin;

import com.adobe.marketing.mobile.aepcomposeui.AepUIConstants;
import com.adobe.marketing.mobile.messaging.MessagingConstants;
import com.disney.id.android.Guest;
import com.disney.ore_self_encode_plugin.domain.AndroidNFCNotEnabledErrorEvent;
import com.disney.ore_self_encode_plugin.domain.BandNotAssociatedData;
import com.disney.ore_self_encode_plugin.domain.BandNotAssociatedEvent;
import com.disney.ore_self_encode_plugin.domain.EncodeMediaErrorEvent;
import com.disney.ore_self_encode_plugin.domain.EncodingStatusData;
import com.disney.ore_self_encode_plugin.domain.EncodingStatusEvent;
import com.disney.ore_self_encode_plugin.domain.EncodingStatusResult;
import com.disney.ore_self_encode_plugin.domain.EncodingSuccessEvent;
import com.disney.ore_self_encode_plugin.domain.RecordDiagnosticLogData;
import com.disney.ore_self_encode_plugin.domain.RecordDiagnosticLogEvent;
import com.disney.ore_self_encode_plugin.domain.RetrieveTrackData;
import com.disney.ore_self_encode_plugin.domain.RetrieveTrackInfoEvent;
import com.disney.ore_self_encode_plugin.domain.SelfEncodeArgumentsKt;
import com.disney.ore_self_encode_plugin.domain.SelfEncodeEventsKt;
import com.disney.ore_self_encode_plugin.domain.ServerErrorEvent;
import com.disney.wdpro.self_encode_core.NfcEncoder;
import com.disney.wdpro.self_encode_core.NfcEncoderReaderModeDelegate;
import com.disney.wdpro.self_encode_core.adapters.DesfireEV1AdapterImpl;
import com.disney.wdpro.self_encode_core.encode.Encoder;
import com.disney.wdpro.self_encode_core.encode.EncoderState;
import com.disney.wdpro.self_encode_core.encode.TrackError;
import com.disney.wdpro.self_encode_core.encode.TrackResponse;
import com.disney.wdpro.self_encode_core.interfaces.EncodeRemote;
import com.disney.wdpro.self_encode_core.interfaces.EncodingStatus;
import com.disney.wdpro.self_encode_core.services.dto.self_encode.ErrorModel;
import com.disney.wdpro.self_encode_core.utils.AESEncryptionAndDecryption;
import io.flutter.embedding.engine.plugins.FlutterPlugin;
import io.flutter.embedding.engine.plugins.activity.ActivityAware;
import io.flutter.embedding.engine.plugins.activity.ActivityPluginBinding;
import io.flutter.plugin.common.EventChannel;
import io.flutter.plugin.common.MethodCall;
import io.flutter.plugin.common.MethodChannel;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.CancellationException;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.SupervisorKt;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.MutableSharedFlow;

/* JADX INFO: compiled from: OreSelfEncodePlugin.kt */
/* JADX INFO: loaded from: aulani-dex\classes4.dex */
@Metadata(d1 = {"\u0000\u0092\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0002\b\b\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u0000 ;2\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u00042\u00020\u0005:\u0001;B\u0007¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u0019H\u0016J\b\u0010\u001a\u001a\u00020\u0017H\u0002J\u0010\u0010\u001b\u001a\u00020\u00172\u0006\u0010\u001c\u001a\u00020\u001dH\u0002J\u0010\u0010\u001e\u001a\u00020\u00172\u0006\u0010\u001f\u001a\u00020 H\u0002J\u0010\u0010!\u001a\u00020\u00172\u0006\u0010\"\u001a\u00020#H\u0002J\u0018\u0010$\u001a\u00020\u00172\u0006\u0010%\u001a\u00020&2\u0006\u0010'\u001a\u00020(H\u0016J\u0010\u0010)\u001a\u00020\u00172\u0006\u0010*\u001a\u00020\u0019H\u0016J\u001c\u0010+\u001a\u00020\u00172\b\u0010,\u001a\u0004\u0018\u00010-2\b\u0010.\u001a\u0004\u0018\u00010\rH\u0016J\u0012\u0010/\u001a\u00020\u00172\b\u0010,\u001a\u0004\u0018\u00010-H\u0016J\u0010\u00100\u001a\u00020\u00172\u0006\u0010*\u001a\u00020\u0011H\u0016J\u0010\u00101\u001a\u00020\u00172\u0006\u0010*\u001a\u00020\u0011H\u0016J\b\u00102\u001a\u00020\u0017H\u0016J\b\u00103\u001a\u00020\u0017H\u0016J\u0010\u00104\u001a\u00020\u00172\u0006\u00105\u001a\u000206H\u0016J \u00107\u001a\u00020\u00172\u0006\u00105\u001a\u0002062\u0006\u00108\u001a\u0002092\u0006\u0010:\u001a\u000206H\u0016R\u000e\u0010\b\u001a\u00020\tX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082.¢\u0006\u0002\n\u0000R\u0010\u0010\f\u001a\u0004\u0018\u00010\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082.¢\u0006\u0002\n\u0000R\u0010\u0010\u0010\u001a\u0004\u0018\u00010\u0011X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0013X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0014\u001a\u0004\u0018\u00010\u0015X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006<"}, d2 = {"Lcom/disney/ore_self_encode_plugin/OreSelfEncodePlugin;", "Lio/flutter/embedding/engine/plugins/FlutterPlugin;", "Lio/flutter/embedding/engine/plugins/activity/ActivityAware;", "Lio/flutter/plugin/common/EventChannel$StreamHandler;", "Lio/flutter/plugin/common/MethodChannel$MethodCallHandler;", "Lcom/disney/wdpro/self_encode_core/interfaces/EncodeRemote;", "<init>", "()V", "channel", "Lio/flutter/plugin/common/MethodChannel;", "eventChannel", "Lio/flutter/plugin/common/EventChannel;", "eventListener", "Lio/flutter/plugin/common/EventChannel$EventSink;", "encoder", "Lcom/disney/wdpro/self_encode_core/NfcEncoder;", "activityBinding", "Lio/flutter/embedding/engine/plugins/activity/ActivityPluginBinding;", "encoderScope", "Lkotlinx/coroutines/CoroutineScope;", "job", "Lkotlinx/coroutines/Job;", "onAttachedToEngine", "", "flutterPluginBinding", "Lio/flutter/embedding/engine/plugins/FlutterPlugin$FlutterPluginBinding;", "sendEncodeCoreEvents", "sendRecordDiagnosticLogError", "errorModel", "Lcom/disney/wdpro/self_encode_core/services/dto/self_encode/ErrorModel;", "sendRecordDiagnosticLogBandNotAssociated", "noBandAssociatedState", "Lcom/disney/wdpro/self_encode_core/encode/EncoderState$NoBandAssociated;", "sendRecordDiagnosticLogSuccess", "success", "Lcom/disney/wdpro/self_encode_core/encode/EncoderState$Success;", "onMethodCall", "call", "Lio/flutter/plugin/common/MethodCall;", "result", "Lio/flutter/plugin/common/MethodChannel$Result;", "onDetachedFromEngine", "binding", "onListen", "arguments", "", "events", "onCancel", "onAttachedToActivity", "onReattachedToActivityForConfigChanges", "onDetachedFromActivity", "onDetachedFromActivityForConfigChanges", "retrieveTrackInfo", SelfEncodeEventsKt.MANUFACTURER_ID_ATTRIBUTE, "", "updateEncodingStatus", "encodingStatus", "Lcom/disney/wdpro/self_encode_core/interfaces/EncodingStatus;", MessagingConstants.Inbox.UIKeys.MESSAGE, "Companion", "ore_self_encode_plugin_release"}, k = 1, mv = {2, 2, 0}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
public final class OreSelfEncodePlugin implements FlutterPlugin, ActivityAware, EventChannel.StreamHandler, MethodChannel.MethodCallHandler, EncodeRemote {
    private static final String CHANNEL_NAME = "ore_self_encode_plugin";
    private static final String EVENT_CHANNEL = "ore_self_encode_plugin_state";
    private static final String INIT = "init";
    private static final String RETURN_TRACK_INFO = "returnTrackInfo";
    private static final String START_ENCODING = "startEncoding";
    private static final String TRACK_ERROR = "trackError";
    private ActivityPluginBinding activityBinding;
    private MethodChannel channel;
    private NfcEncoder encoder;
    private final CoroutineScope encoderScope = CoroutineScopeKt.CoroutineScope(Dispatchers.getMain().plus(SupervisorKt.SupervisorJob$default((Job) null, 1, (Object) null)));
    private EventChannel eventChannel;
    private EventChannel.EventSink eventListener;
    private Job job;

    public void onAttachedToEngine(FlutterPlugin.FlutterPluginBinding flutterPluginBinding) {
        Intrinsics.checkNotNullParameter(flutterPluginBinding, "flutterPluginBinding");
        NfcEncoder nfcEncoder = new NfcEncoder(new Encoder(new NfcEncoderReaderModeDelegate(), new AESEncryptionAndDecryption(), new DesfireEV1AdapterImpl(), Dispatchers.getIO()));
        this.encoder = nfcEncoder;
        nfcEncoder.setEncodeRemote(this);
        MethodChannel methodChannel = new MethodChannel(flutterPluginBinding.getBinaryMessenger(), CHANNEL_NAME);
        this.channel = methodChannel;
        methodChannel.setMethodCallHandler(this);
        EventChannel eventChannel = new EventChannel(flutterPluginBinding.getBinaryMessenger(), EVENT_CHANNEL);
        this.eventChannel = eventChannel;
        eventChannel.setStreamHandler(this);
        sendEncodeCoreEvents();
    }

    /* JADX INFO: renamed from: com.disney.ore_self_encode_plugin.OreSelfEncodePlugin$sendEncodeCoreEvents$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: OreSelfEncodePlugin.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
    @DebugMetadata(c = "com.disney.ore_self_encode_plugin.OreSelfEncodePlugin$sendEncodeCoreEvents$1", f = "OreSelfEncodePlugin.kt", i = {}, l = {87}, m = "invokeSuspend", n = {}, s = {})
    static final class C01301 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        C01301(Continuation<? super C01301> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return OreSelfEncodePlugin.this.new C01301(continuation);
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.KotlinNothingValueException */
        public final Object invokeSuspend(Object obj) throws KotlinNothingValueException {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                NfcEncoder nfcEncoder = OreSelfEncodePlugin.this.encoder;
                if (nfcEncoder == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("encoder");
                    nfcEncoder = null;
                }
                MutableSharedFlow<EncoderState> encoderState = nfcEncoder.getEncoderState();
                final OreSelfEncodePlugin oreSelfEncodePlugin = OreSelfEncodePlugin.this;
                this.label = 1;
                if (encoderState.collect(new FlowCollector() { // from class: com.disney.ore_self_encode_plugin.OreSelfEncodePlugin.sendEncodeCoreEvents.1.1
                    public /* bridge */ /* synthetic */ Object emit(Object obj2, Continuation continuation) {
                        return emit((EncoderState) obj2, (Continuation<? super Unit>) continuation);
                    }

                    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
                    public final Object emit(EncoderState encoderState2, Continuation<? super Unit> continuation) throws NoWhenBranchMatchedException {
                        if (!Intrinsics.areEqual(encoderState2, EncoderState.None.INSTANCE)) {
                            if (encoderState2 instanceof EncoderState.Success) {
                                EventChannel.EventSink eventSink = oreSelfEncodePlugin.eventListener;
                                if (eventSink != null) {
                                    eventSink.success(SelfEncodeEventsKt.toMap(new EncodingSuccessEvent(null, 1, null)));
                                }
                                oreSelfEncodePlugin.sendRecordDiagnosticLogSuccess((EncoderState.Success) encoderState2);
                            } else if (encoderState2 instanceof EncoderState.NoBandAssociated) {
                                EventChannel.EventSink eventSink2 = oreSelfEncodePlugin.eventListener;
                                if (eventSink2 != null) {
                                    String visualId = ((EncoderState.NoBandAssociated) encoderState2).getVisualId();
                                    if (visualId == null) {
                                        visualId = "";
                                    }
                                    eventSink2.success(SelfEncodeEventsKt.toMap(new BandNotAssociatedEvent(null, new BandNotAssociatedData(visualId), 1, null)));
                                }
                                oreSelfEncodePlugin.sendRecordDiagnosticLogBandNotAssociated((EncoderState.NoBandAssociated) encoderState2);
                            } else if (encoderState2 instanceof EncoderState.NfcDisabled) {
                                EventChannel.EventSink eventSink3 = oreSelfEncodePlugin.eventListener;
                                if (eventSink3 != null) {
                                    eventSink3.success(SelfEncodeEventsKt.toMap(new AndroidNFCNotEnabledErrorEvent(null, 1, null)));
                                }
                                oreSelfEncodePlugin.sendRecordDiagnosticLogError(((EncoderState.NfcDisabled) encoderState2).getError());
                            } else if (encoderState2 instanceof EncoderState.Error) {
                                EventChannel.EventSink eventSink4 = oreSelfEncodePlugin.eventListener;
                                if (eventSink4 != null) {
                                    eventSink4.success(SelfEncodeEventsKt.toMap(new EncodeMediaErrorEvent(null, 1, null)));
                                }
                                oreSelfEncodePlugin.sendRecordDiagnosticLogError(((EncoderState.Error) encoderState2).getError());
                            } else if (encoderState2 instanceof EncoderState.ServerError) {
                                EventChannel.EventSink eventSink5 = oreSelfEncodePlugin.eventListener;
                                if (eventSink5 != null) {
                                    eventSink5.success(SelfEncodeEventsKt.toMap(new ServerErrorEvent(null, 1, null)));
                                }
                                oreSelfEncodePlugin.sendRecordDiagnosticLogError(((EncoderState.ServerError) encoderState2).getError());
                            } else {
                                throw new NoWhenBranchMatchedException();
                            }
                        }
                        return Unit.INSTANCE;
                    }
                }, (Continuation) this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            throw new KotlinNothingValueException();
        }
    }

    private final void sendEncodeCoreEvents() {
        this.job = BuildersKt.launch$default(this.encoderScope, (CoroutineContext) null, (CoroutineStart) null, new C01301(null), 3, (Object) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void sendRecordDiagnosticLogError(ErrorModel errorModel) {
        Map mapEmptyMap;
        HashMap<String, Object> errorData = errorModel.getErrorData();
        if (errorData != null) {
            errorData.put("errorMessage", errorModel.getErrorMessage());
            errorData.put("errorType", errorModel.getEventName());
        }
        EventChannel.EventSink eventSink = this.eventListener;
        if (eventSink != null) {
            if (errorData == null || (mapEmptyMap = MapsKt.toMap(errorData)) == null) {
                mapEmptyMap = MapsKt.emptyMap();
            }
            eventSink.success(SelfEncodeEventsKt.toMap(new RecordDiagnosticLogEvent(null, new RecordDiagnosticLogData("SelfEncodeError", mapEmptyMap), 1, null)));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void sendRecordDiagnosticLogBandNotAssociated(EncoderState.NoBandAssociated noBandAssociatedState) {
        EventChannel.EventSink eventSink = this.eventListener;
        if (eventSink != null) {
            eventSink.success(SelfEncodeEventsKt.toMap(new RecordDiagnosticLogEvent(null, new RecordDiagnosticLogData("SelfEncodeBandNotAssociated", MapsKt.mapOf(new Pair[]{TuplesKt.to(SelfEncodeEventsKt.MANUFACTURER_ID_ATTRIBUTE, noBandAssociatedState.getMuId()), TuplesKt.to(SelfEncodeEventsKt.MEDIA_PRODUCT_ID_ATTRIBUTE, noBandAssociatedState.getMediaProductId()), TuplesKt.to(SelfEncodeEventsKt.VISUAL_ID_ATTRIBUTE, noBandAssociatedState.getVisualId())})), 1, null)));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void sendRecordDiagnosticLogSuccess(EncoderState.Success success) {
        EventChannel.EventSink eventSink = this.eventListener;
        if (eventSink != null) {
            eventSink.success(SelfEncodeEventsKt.toMap(new RecordDiagnosticLogEvent(null, new RecordDiagnosticLogData("SelfEncodeSuccess", MapsKt.mapOf(new Pair[]{TuplesKt.to(SelfEncodeEventsKt.MANUFACTURER_ID_ATTRIBUTE, success.getMuId()), TuplesKt.to(SelfEncodeEventsKt.ENCODE_STATUS_ATTRIBUTE, EncodingStatusResult.Success.getStatus())})), 1, null)));
        }
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public void onMethodCall(MethodCall call, MethodChannel.Result result) {
        Intrinsics.checkNotNullParameter(call, "call");
        Intrinsics.checkNotNullParameter(result, "result");
        String str = call.method;
        if (str != null) {
            switch (str.hashCode()) {
                case -1608981175:
                    if (str.equals(RETURN_TRACK_INFO)) {
                        Object obj = call.arguments;
                        Map map = obj instanceof Map ? (Map) obj : null;
                        Object obj2 = map != null ? map.get(Guest.DATA) : null;
                        TrackResponse trackResponseFromMap = SelfEncodeArgumentsKt.getTrackResponseFromMap(obj2 instanceof Map ? (Map) obj2 : null);
                        NfcEncoder nfcEncoder = this.encoder;
                        if (nfcEncoder == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("encoder");
                            nfcEncoder = null;
                        }
                        ActivityPluginBinding activityPluginBinding = this.activityBinding;
                        nfcEncoder.onTrackInfo(activityPluginBinding != null ? activityPluginBinding.getActivity() : null, trackResponseFromMap);
                        result.success((Object) null);
                        return;
                    }
                    break;
                case 3237136:
                    if (str.equals(INIT)) {
                        NfcEncoder nfcEncoder2 = this.encoder;
                        if (nfcEncoder2 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("encoder");
                            nfcEncoder2 = null;
                        }
                        ActivityPluginBinding activityPluginBinding2 = this.activityBinding;
                        nfcEncoder2.enableScanWithOutListener(activityPluginBinding2 != null ? activityPluginBinding2.getActivity() : null);
                        result.success((Object) null);
                        return;
                    }
                    break;
                case 1135871869:
                    if (str.equals(TRACK_ERROR)) {
                        Object obj3 = call.arguments;
                        TrackError trackErrorFromMap = SelfEncodeArgumentsKt.getTrackErrorFromMap(obj3 instanceof Map ? (Map) obj3 : null);
                        NfcEncoder nfcEncoder3 = this.encoder;
                        if (nfcEncoder3 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("encoder");
                            nfcEncoder3 = null;
                        }
                        ActivityPluginBinding activityPluginBinding3 = this.activityBinding;
                        nfcEncoder3.onTrackError(activityPluginBinding3 != null ? activityPluginBinding3.getActivity() : null, trackErrorFromMap);
                        result.success((Object) null);
                        return;
                    }
                    break;
                case 1838339029:
                    if (str.equals(START_ENCODING)) {
                        NfcEncoder nfcEncoder4 = this.encoder;
                        if (nfcEncoder4 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("encoder");
                            nfcEncoder4 = null;
                        }
                        ActivityPluginBinding activityPluginBinding4 = this.activityBinding;
                        nfcEncoder4.startScan(activityPluginBinding4 != null ? activityPluginBinding4.getActivity() : null);
                        result.success((Object) null);
                        return;
                    }
                    break;
            }
        }
        result.notImplemented();
    }

    public void onDetachedFromEngine(FlutterPlugin.FlutterPluginBinding binding) {
        Intrinsics.checkNotNullParameter(binding, "binding");
        EventChannel eventChannel = this.eventChannel;
        NfcEncoder nfcEncoder = null;
        if (eventChannel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("eventChannel");
            eventChannel = null;
        }
        eventChannel.setStreamHandler((EventChannel.StreamHandler) null);
        MethodChannel methodChannel = this.channel;
        if (methodChannel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("channel");
            methodChannel = null;
        }
        methodChannel.setMethodCallHandler((MethodChannel.MethodCallHandler) null);
        Job job = this.job;
        if (job != null) {
            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
        CoroutineScopeKt.cancel$default(this.encoderScope, (CancellationException) null, 1, (Object) null);
        NfcEncoder nfcEncoder2 = this.encoder;
        if (nfcEncoder2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("encoder");
        } else {
            nfcEncoder = nfcEncoder2;
        }
        nfcEncoder.onCleared();
    }

    public void onListen(Object arguments, EventChannel.EventSink events) {
        this.eventListener = events;
    }

    public void onCancel(Object arguments) {
        this.eventListener = null;
    }

    public void onAttachedToActivity(ActivityPluginBinding binding) {
        Intrinsics.checkNotNullParameter(binding, "binding");
        this.activityBinding = binding;
    }

    public void onReattachedToActivityForConfigChanges(ActivityPluginBinding binding) {
        Intrinsics.checkNotNullParameter(binding, "binding");
        this.activityBinding = binding;
    }

    public void onDetachedFromActivity() {
        this.activityBinding = null;
    }

    public void onDetachedFromActivityForConfigChanges() {
        this.activityBinding = null;
    }

    /* JADX INFO: renamed from: com.disney.ore_self_encode_plugin.OreSelfEncodePlugin$retrieveTrackInfo$1, reason: invalid class name */
    /* JADX INFO: compiled from: OreSelfEncodePlugin.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
    @DebugMetadata(c = "com.disney.ore_self_encode_plugin.OreSelfEncodePlugin$retrieveTrackInfo$1", f = "OreSelfEncodePlugin.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $muId;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(String str, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$muId = str;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return OreSelfEncodePlugin.this.new AnonymousClass1(this.$muId, continuation);
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
        }

        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                EventChannel.EventSink eventSink = OreSelfEncodePlugin.this.eventListener;
                if (eventSink != null) {
                    eventSink.success(SelfEncodeEventsKt.toMap(new RetrieveTrackInfoEvent(null, new RetrieveTrackData(this.$muId), 1, null)));
                }
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    @Override // com.disney.wdpro.self_encode_core.interfaces.EncodeRemote
    public void retrieveTrackInfo(String muId) {
        Intrinsics.checkNotNullParameter(muId, SelfEncodeEventsKt.MANUFACTURER_ID_ATTRIBUTE);
        BuildersKt.launch$default(this.encoderScope, (CoroutineContext) null, (CoroutineStart) null, new AnonymousClass1(muId, null), 3, (Object) null);
    }

    /* JADX INFO: renamed from: com.disney.ore_self_encode_plugin.OreSelfEncodePlugin$updateEncodingStatus$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: OreSelfEncodePlugin.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
    @DebugMetadata(c = "com.disney.ore_self_encode_plugin.OreSelfEncodePlugin$updateEncodingStatus$1", f = "OreSelfEncodePlugin.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class C01311 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ EncodingStatus $encodingStatus;
        final /* synthetic */ String $muId;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C01311(String str, EncodingStatus encodingStatus, Continuation<? super C01311> continuation) {
            super(2, continuation);
            this.$muId = str;
            this.$encodingStatus = encodingStatus;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return OreSelfEncodePlugin.this.new C01311(this.$muId, this.$encodingStatus, continuation);
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
        }

        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                EventChannel.EventSink eventSink = OreSelfEncodePlugin.this.eventListener;
                if (eventSink != null) {
                    eventSink.success(SelfEncodeEventsKt.toMap(new EncodingStatusEvent(null, new EncodingStatusData(this.$muId, this.$encodingStatus.name()), 1, null)));
                }
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    @Override // com.disney.wdpro.self_encode_core.interfaces.EncodeRemote
    public void updateEncodingStatus(String muId, EncodingStatus encodingStatus, String message) {
        Intrinsics.checkNotNullParameter(muId, SelfEncodeEventsKt.MANUFACTURER_ID_ATTRIBUTE);
        Intrinsics.checkNotNullParameter(encodingStatus, "encodingStatus");
        Intrinsics.checkNotNullParameter(message, MessagingConstants.Inbox.UIKeys.MESSAGE);
        BuildersKt.launch$default(this.encoderScope, (CoroutineContext) null, (CoroutineStart) null, new C01311(muId, encodingStatus, null), 3, (Object) null);
    }
}
