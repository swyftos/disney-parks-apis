package com.disney.flutter.scanning.scanning_lib;

import android.app.Activity;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.graphics.Bitmap;
import android.nfc.NfcAdapter;
import android.nfc.NfcManager;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import com.adobe.marketing.mobile.aepcomposeui.AepUIConstants;
import com.disney.wdpro.commons.permissions.Permissions;
import com.disney.wdpro.hawkeye.headless.nfc.NfcDefaultTagDecoder;
import com.disney.wdpro.hawkeye.headless.nfc.readers.common.NFCReaderResponse;
import com.disney.wdpro.scanner.zxing.client.interfaces.ScanCallback;
import com.disney.wdpro.support.permissions.PermissionsListener;
import com.google.zxing.Result;
import io.flutter.embedding.android.FlutterFragment;
import io.flutter.embedding.engine.plugins.FlutterPlugin;
import io.flutter.embedding.engine.plugins.activity.ActivityAware;
import io.flutter.embedding.engine.plugins.activity.ActivityPluginBinding;
import io.flutter.plugin.common.EventChannel;
import io.flutter.plugin.common.MethodCall;
import io.flutter.plugin.common.MethodChannel;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.NotImplementedError;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.GlobalScope;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;

/* JADX INFO: compiled from: ScanningLibPlugin.kt */
/* JADX INFO: loaded from: aulani-dex\classes4.dex */
@Metadata(d1 = {"\u0000°\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0002\b\u0004\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u00042\u00020\u0005:\u0002FGB\u0007¢\u0006\u0004\b\u0006\u0010\u0007J\u0012\u0010#\u001a\u00020$2\b\b\u0001\u0010%\u001a\u00020&H\u0016J\u001c\u0010'\u001a\u00020$2\b\b\u0001\u0010(\u001a\u00020)2\b\b\u0001\u0010*\u001a\u00020+H\u0016J\u0012\u0010,\u001a\u00020$2\b\b\u0001\u0010*\u001a\u00020+H\u0002J2\u0010-\u001a\u00020$2\n\b\u0002\u0010.\u001a\u0004\u0018\u00010\u001a2\u0010\b\u0002\u0010/\u001a\n\u0018\u000100j\u0004\u0018\u0001`12\n\b\u0002\u0010*\u001a\u0004\u0018\u00010+H\u0002J\u0016\u00102\u001a\u00020$2\f\u00103\u001a\b\u0012\u0004\u0012\u00020$04H\u0002J\b\u00105\u001a\u00020$H\u0002J\u0012\u00106\u001a\u00020$2\b\b\u0001\u00107\u001a\u00020&H\u0016J\u0010\u00108\u001a\u00020$2\u0006\u00107\u001a\u000209H\u0016J\b\u0010:\u001a\u00020$H\u0016J\u0010\u0010;\u001a\u00020$2\u0006\u00107\u001a\u000209H\u0016J\b\u0010<\u001a\u00020$H\u0016J\u001c\u0010=\u001a\u00020$2\b\u0010>\u001a\u0004\u0018\u00010?2\b\u0010@\u001a\u0004\u0018\u00010AH\u0016J\u0012\u0010B\u001a\u00020$2\b\u0010C\u001a\u0004\u0018\u00010DH\u0016J\b\u0010E\u001a\u00020$H\u0016R\u000e\u0010\b\u001a\u00020\tX\u0082.¢\u0006\u0002\n\u0000R\u0010\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\f\u001a\u0004\u0018\u00010\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082.¢\u0006\u0002\n\u0000R\u0010\u0010\u0010\u001a\u0004\u0018\u00010\u0011X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0012\u001a\u0004\u0018\u00010\u0013X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0015X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0015X\u0082.¢\u0006\u0002\n\u0000R\u0010\u0010\u0017\u001a\u0004\u0018\u00010\u0018X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0019\u001a\u0004\u0018\u00010\u001aX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u001b\u001a\u0004\u0018\u00010\u001aX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u001c\u001a\u0004\u0018\u00010\u001aX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u001d\u001a\u0004\u0018\u00010\u001aX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u001e\u001a\u0004\u0018\u00010\u001aX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u001f\u001a\u0004\u0018\u00010 X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010!\u001a\u0004\u0018\u00010\"X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006H"}, d2 = {"Lcom/disney/flutter/scanning/scanning_lib/ScanningLibPlugin;", "Lio/flutter/embedding/engine/plugins/FlutterPlugin;", "Lio/flutter/plugin/common/MethodChannel$MethodCallHandler;", "Lio/flutter/embedding/engine/plugins/activity/ActivityAware;", "Lcom/disney/wdpro/scanner/zxing/client/interfaces/ScanCallback;", "Lcom/disney/wdpro/support/permissions/PermissionsListener;", "<init>", "()V", "channel", "Lio/flutter/plugin/common/MethodChannel;", "scanningJob", "Lkotlinx/coroutines/Job;", "flutterNFCScanner", "Lcom/disney/flutter/scanning/scanning_lib/FlutterNFCScanner;", "flutterActivity", "Landroid/app/Activity;", "androidNFCManager", "Landroid/nfc/NfcManager;", "androidNFCAdapter", "Landroid/nfc/NfcAdapter;", "eventChannelNFC", "Lio/flutter/plugin/common/EventChannel;", "eventChannelCamera", "captureFragment", "Lio/flutter/embedding/android/FlutterFragment;", "primaryColorQRScanner", "", "secondaryColorQRScanner", "appBarColorQRScanner", "appBarTitle", "lookingMediaMessage", "broadcastReceiver", "Landroid/content/BroadcastReceiver;", "nfcInfo", "Lcom/disney/wdpro/hawkeye/headless/nfc/readers/common/NFCReaderResponse;", "onAttachedToEngine", "", "flutterPluginBinding", "Lio/flutter/embedding/engine/plugins/FlutterPlugin$FlutterPluginBinding;", "onMethodCall", "call", "Lio/flutter/plugin/common/MethodCall;", "result", "Lio/flutter/plugin/common/MethodChannel$Result;", "doScanAndTransform", "handleError", "errorMessage", "exception", "Ljava/lang/Exception;", "Lkotlin/Exception;", "runOnUiThread", "run", "Lkotlin/Function0;", "initializeCameraScanner", "onDetachedFromEngine", "binding", "onAttachedToActivity", "Lio/flutter/embedding/engine/plugins/activity/ActivityPluginBinding;", "onDetachedFromActivityForConfigChanges", "onReattachedToActivityForConfigChanges", "onDetachedFromActivity", "onScanSuccess", "scanResult", "Lcom/google/zxing/Result;", "barcode", "Landroid/graphics/Bitmap;", "onScanError", "e", "", "onScanTimeOut", "NFCHandler", "CameraHandler", "scanning_lib_release"}, k = 1, mv = {2, 2, 0}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
public final class ScanningLibPlugin implements FlutterPlugin, MethodChannel.MethodCallHandler, ActivityAware, ScanCallback, PermissionsListener {
    private NfcAdapter androidNFCAdapter;
    private NfcManager androidNFCManager;
    private String appBarColorQRScanner;
    private String appBarTitle;
    private BroadcastReceiver broadcastReceiver;
    private FlutterFragment captureFragment;
    private MethodChannel channel;
    private EventChannel eventChannelCamera;
    private EventChannel eventChannelNFC;
    private Activity flutterActivity;
    private FlutterNFCScanner flutterNFCScanner;
    private String lookingMediaMessage;
    private NFCReaderResponse nfcInfo;
    private String primaryColorQRScanner;
    private Job scanningJob;
    private String secondaryColorQRScanner;

    /* JADX INFO: compiled from: ScanningLibPlugin.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[Method.values().length];
            try {
                iArr[Method.Initialize.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[Method.DoScanAndTransform.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[Method.StopScan.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[Method.IsNfcTurnedOn.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[Method.TechnologyAvailable.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[Method.DoScanAndTransformWithCamera.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public void onDetachedFromActivityForConfigChanges() {
    }

    public void denied(Permissions permissions) {
        PermissionsListener.DefaultImpls.denied(this, permissions);
    }

    public void deniedPermanently(Permissions permissions) {
        PermissionsListener.DefaultImpls.deniedPermanently(this, permissions);
    }

    public void granted(Permissions permissions) {
        PermissionsListener.DefaultImpls.granted(this, permissions);
    }

    public void onAttachedToEngine(FlutterPlugin.FlutterPluginBinding flutterPluginBinding) {
        Intrinsics.checkNotNullParameter(flutterPluginBinding, "flutterPluginBinding");
        MethodChannel methodChannel = new MethodChannel(flutterPluginBinding.getBinaryMessenger(), "scanning_lib");
        this.channel = methodChannel;
        methodChannel.setMethodCallHandler(this);
        this.eventChannelNFC = new EventChannel(flutterPluginBinding.getBinaryMessenger(), "scanning_lib_stream_nfc");
        this.eventChannelCamera = new EventChannel(flutterPluginBinding.getBinaryMessenger(), "scanning_lib_stream_camera");
        EventChannel eventChannel = this.eventChannelNFC;
        EventChannel eventChannel2 = null;
        if (eventChannel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("eventChannelNFC");
            eventChannel = null;
        }
        eventChannel.setStreamHandler(NFCHandler.INSTANCE);
        EventChannel eventChannel3 = this.eventChannelCamera;
        if (eventChannel3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("eventChannelCamera");
        } else {
            eventChannel2 = eventChannel3;
        }
        eventChannel2.setStreamHandler(CameraHandler.INSTANCE);
        this.broadcastReceiver = new BroadcastReceiver() { // from class: com.disney.flutter.scanning.scanning_lib.ScanningLibPlugin.onAttachedToEngine.1
            @Override // android.content.BroadcastReceiver
            public void onReceive(Context p0, Intent p1) {
                Bundle extras;
                String string;
                EventChannel.EventSink eventSink;
                if (p1 == null || (extras = p1.getExtras()) == null || (string = extras.getString("vid")) == null || (eventSink = CameraHandler.INSTANCE.getEventSink()) == null) {
                    return;
                }
                eventSink.success(string);
            }
        };
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: Code duplicated, block: B:43:0x00e5  */
    public void onMethodCall(MethodCall call, MethodChannel.Result result) throws NoWhenBranchMatchedException {
        boolean z;
        NfcAdapter defaultAdapter;
        NfcAdapter defaultAdapter2;
        Intrinsics.checkNotNullParameter(call, "call");
        Intrinsics.checkNotNullParameter(result, "result");
        try {
            Method.Companion companion = Method.INSTANCE;
            String str = call.method;
            Intrinsics.checkNotNullExpressionValue(str, "method");
            String str2 = "";
            Object obj = null;
            switch (WhenMappings.$EnumSwitchMapping$0[companion.fromMethodName(str).ordinal()]) {
                case 1:
                    FlutterNFCScanner flutterNFCScanner = this.flutterNFCScanner;
                    if (flutterNFCScanner != null) {
                        flutterNFCScanner.onStart();
                    }
                    FlutterNFCScanner flutterNFCScanner2 = this.flutterNFCScanner;
                    if (flutterNFCScanner2 != null) {
                        flutterNFCScanner2.attach();
                    }
                    result.success((Object) null);
                    return;
                case 2:
                    doScanAndTransform(result);
                    return;
                case 3:
                    Job job = this.scanningJob;
                    if (job != null) {
                        Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
                    }
                    FlutterNFCScanner flutterNFCScanner3 = this.flutterNFCScanner;
                    if (flutterNFCScanner3 != null) {
                        flutterNFCScanner3.detach();
                    }
                    Activity activity = this.flutterActivity;
                    if (activity == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("flutterActivity");
                        activity = null;
                    }
                    activity.runOnUiThread(new Runnable() { // from class: com.disney.flutter.scanning.scanning_lib.ScanningLibPlugin$$ExternalSyntheticLambda0
                        @Override // java.lang.Runnable
                        public final void run() {
                            ScanningLibPlugin.onMethodCall$lambda$0();
                        }
                    });
                    result.success((Object) null);
                    return;
                case 4:
                    try {
                        Activity activity2 = this.flutterActivity;
                        if (activity2 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("flutterActivity");
                            activity2 = null;
                        }
                        NfcManager nfcManager = (NfcManager) activity2.getSystemService("nfc");
                        this.androidNFCManager = nfcManager;
                        if (nfcManager != null && (defaultAdapter2 = nfcManager.getDefaultAdapter()) != null && defaultAdapter2.isEnabled()) {
                            NfcManager nfcManager2 = this.androidNFCManager;
                            this.androidNFCAdapter = nfcManager2 != null ? nfcManager2.getDefaultAdapter() : null;
                            Activity activity3 = this.flutterActivity;
                            if (activity3 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("flutterActivity");
                                activity3 = null;
                            }
                            Object obj2 = this.flutterActivity;
                            if (obj2 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("flutterActivity");
                            } else {
                                obj = obj2;
                            }
                            NfcAdapter defaultAdapter3 = NfcAdapter.getDefaultAdapter((Context) obj);
                            Intrinsics.checkNotNullExpressionValue(defaultAdapter3, "getDefaultAdapter(...)");
                            this.flutterNFCScanner = new FlutterNFCScanner(activity3, defaultAdapter3, new FlutterNFCScanner.Config(false, new NfcDefaultTagDecoder()));
                        }
                        break;
                    } catch (Exception e) {
                        String string = e.toString();
                        String message = e.getMessage();
                        if (message != null) {
                            str2 = message;
                        }
                        Log.e(string, str2);
                    }
                    NfcAdapter nfcAdapter = this.androidNFCAdapter;
                    result.success(Boolean.valueOf(nfcAdapter != null ? nfcAdapter.isEnabled() : false));
                    return;
                case 5:
                    try {
                        Activity activity4 = this.flutterActivity;
                        if (activity4 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("flutterActivity");
                            activity4 = null;
                        }
                        NfcManager nfcManager3 = (NfcManager) activity4.getSystemService("nfc");
                        this.androidNFCManager = nfcManager3;
                        if (nfcManager3 != null && (defaultAdapter = nfcManager3.getDefaultAdapter()) != null && defaultAdapter.isEnabled()) {
                            NfcManager nfcManager4 = this.androidNFCManager;
                            this.androidNFCAdapter = nfcManager4 != null ? nfcManager4.getDefaultAdapter() : null;
                            Activity activity5 = this.flutterActivity;
                            if (activity5 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("flutterActivity");
                                activity5 = null;
                            }
                            Activity activity6 = this.flutterActivity;
                            if (activity6 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("flutterActivity");
                                activity6 = null;
                            }
                            NfcAdapter defaultAdapter4 = NfcAdapter.getDefaultAdapter(activity6);
                            Intrinsics.checkNotNullExpressionValue(defaultAdapter4, "getDefaultAdapter(...)");
                            this.flutterNFCScanner = new FlutterNFCScanner(activity5, defaultAdapter4, new FlutterNFCScanner.Config(false, new NfcDefaultTagDecoder()));
                        }
                        break;
                    } catch (Exception e2) {
                        String string2 = e2.toString();
                        String message2 = e2.getMessage();
                        if (message2 != null) {
                            str2 = message2;
                        }
                        Log.e(string2, str2);
                    }
                    if (this.androidNFCAdapter == null) {
                        NfcManager nfcManager5 = this.androidNFCManager;
                        z = (nfcManager5 != null ? nfcManager5.getDefaultAdapter() : null) != null;
                    }
                    result.success(Boolean.valueOf(z));
                    return;
                case 6:
                    this.primaryColorQRScanner = (String) call.argument("primaryColor");
                    this.secondaryColorQRScanner = (String) call.argument("secondaryColor");
                    this.appBarColorQRScanner = (String) call.argument("appBarColor");
                    this.lookingMediaMessage = (String) call.argument("androidLookingMediaMessage");
                    this.appBarTitle = (String) call.argument("appBarTitle");
                    initializeCameraScanner();
                    result.success((Object) null);
                    return;
                default:
                    throw new NoWhenBranchMatchedException();
            }
        } catch (Exception e3) {
            handleError$default(this, null, e3, result, 1, null);
        }
        handleError$default(this, null, e3, result, 1, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onMethodCall$lambda$0() {
        EventChannel.EventSink eventSink = NFCHandler.INSTANCE.getEventSink();
        if (eventSink != null) {
            eventSink.success("NFC Modal was canceled by the user");
        }
    }

    /* JADX INFO: compiled from: ScanningLibPlugin.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001c\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0005H\u0016J\u0012\u0010\u000f\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rH\u0016R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\t¨\u0006\u0010"}, d2 = {"Lcom/disney/flutter/scanning/scanning_lib/ScanningLibPlugin$NFCHandler;", "Lio/flutter/plugin/common/EventChannel$StreamHandler;", "<init>", "()V", "eventSink", "Lio/flutter/plugin/common/EventChannel$EventSink;", "getEventSink", "()Lio/flutter/plugin/common/EventChannel$EventSink;", "setEventSink", "(Lio/flutter/plugin/common/EventChannel$EventSink;)V", "onListen", "", "arguments", "", "events", "onCancel", "scanning_lib_release"}, k = 1, mv = {2, 2, 0}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
    public static final class NFCHandler implements EventChannel.StreamHandler {
        public static final NFCHandler INSTANCE = new NFCHandler();
        private static EventChannel.EventSink eventSink;

        private NFCHandler() {
        }

        public final EventChannel.EventSink getEventSink() {
            return eventSink;
        }

        public final void setEventSink(EventChannel.EventSink eventSink2) {
            eventSink = eventSink2;
        }

        public void onListen(Object arguments, EventChannel.EventSink events) {
            eventSink = events;
        }

        public void onCancel(Object arguments) {
            eventSink = null;
        }
    }

    /* JADX INFO: compiled from: ScanningLibPlugin.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001c\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0005H\u0016J\u0012\u0010\u000f\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rH\u0016R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\t¨\u0006\u0010"}, d2 = {"Lcom/disney/flutter/scanning/scanning_lib/ScanningLibPlugin$CameraHandler;", "Lio/flutter/plugin/common/EventChannel$StreamHandler;", "<init>", "()V", "eventSink", "Lio/flutter/plugin/common/EventChannel$EventSink;", "getEventSink", "()Lio/flutter/plugin/common/EventChannel$EventSink;", "setEventSink", "(Lio/flutter/plugin/common/EventChannel$EventSink;)V", "onListen", "", "arguments", "", "events", "onCancel", "scanning_lib_release"}, k = 1, mv = {2, 2, 0}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
    public static final class CameraHandler implements EventChannel.StreamHandler {
        public static final CameraHandler INSTANCE = new CameraHandler();
        private static EventChannel.EventSink eventSink;

        private CameraHandler() {
        }

        public final EventChannel.EventSink getEventSink() {
            return eventSink;
        }

        public final void setEventSink(EventChannel.EventSink eventSink2) {
            eventSink = eventSink2;
        }

        public void onListen(Object arguments, EventChannel.EventSink events) {
            eventSink = events;
        }

        public void onCancel(Object arguments) {
            eventSink = null;
        }
    }

    /* JADX INFO: renamed from: com.disney.flutter.scanning.scanning_lib.ScanningLibPlugin$doScanAndTransform$1, reason: invalid class name */
    /* JADX INFO: compiled from: ScanningLibPlugin.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
    @DebugMetadata(c = "com.disney.flutter.scanning.scanning_lib.ScanningLibPlugin$doScanAndTransform$1", f = "ScanningLibPlugin.kt", i = {}, l = {176}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return ScanningLibPlugin.this.new AnonymousClass1(continuation);
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX INFO: renamed from: com.disney.flutter.scanning.scanning_lib.ScanningLibPlugin$doScanAndTransform$1$1, reason: invalid class name and collision with other inner class name */
        /* JADX INFO: compiled from: ScanningLibPlugin.kt */
        @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "it", "Lcom/disney/wdpro/hawkeye/headless/nfc/readers/common/NFCReaderResponse;"}, k = 3, mv = {2, 2, 0}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
        @DebugMetadata(c = "com.disney.flutter.scanning.scanning_lib.ScanningLibPlugin$doScanAndTransform$1$1", f = "ScanningLibPlugin.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        static final class C00091 extends SuspendLambda implements Function2<NFCReaderResponse, Continuation<? super Unit>, Object> {
            /* synthetic */ Object L$0;
            int label;
            final /* synthetic */ ScanningLibPlugin this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C00091(ScanningLibPlugin scanningLibPlugin, Continuation<? super C00091> continuation) {
                super(2, continuation);
                this.this$0 = scanningLibPlugin;
            }

            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                Continuation<Unit> c00091 = new C00091(this.this$0, continuation);
                c00091.L$0 = obj;
                return c00091;
            }

            public final Object invoke(NFCReaderResponse nFCReaderResponse, Continuation<? super Unit> continuation) {
                return create(nFCReaderResponse, continuation).invokeSuspend(Unit.INSTANCE);
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
            public final Object invokeSuspend(Object obj) throws NoWhenBranchMatchedException {
                final NFCReaderResponse nFCReaderResponse = (NFCReaderResponse) this.L$0;
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                Activity activity = null;
                if (nFCReaderResponse instanceof NFCReaderResponse.Failure) {
                    Log.d("DebugNFCScanning", ((NFCReaderResponse.Failure) nFCReaderResponse).getMessage());
                    Activity activity2 = this.this$0.flutterActivity;
                    if (activity2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("flutterActivity");
                    } else {
                        activity = activity2;
                    }
                    activity.runOnUiThread(new Runnable() { // from class: com.disney.flutter.scanning.scanning_lib.ScanningLibPlugin$doScanAndTransform$1$1$$ExternalSyntheticLambda0
                        @Override // java.lang.Runnable
                        public final void run() {
                            ScanningLibPlugin.AnonymousClass1.C00091.invokeSuspend$lambda$0(nFCReaderResponse);
                        }
                    });
                } else if (nFCReaderResponse instanceof NFCReaderResponse.Vid) {
                    this.this$0.nfcInfo = nFCReaderResponse;
                    Log.d("DebugNFCScanning", ((NFCReaderResponse.Vid) nFCReaderResponse).getVid());
                    Activity activity3 = this.this$0.flutterActivity;
                    if (activity3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("flutterActivity");
                    } else {
                        activity = activity3;
                    }
                    activity.runOnUiThread(new Runnable() { // from class: com.disney.flutter.scanning.scanning_lib.ScanningLibPlugin$doScanAndTransform$1$1$$ExternalSyntheticLambda1
                        @Override // java.lang.Runnable
                        public final void run() {
                            ScanningLibPlugin.AnonymousClass1.C00091.invokeSuspend$lambda$1(nFCReaderResponse);
                        }
                    });
                } else if (nFCReaderResponse instanceof NFCReaderResponse.Pid) {
                    this.this$0.nfcInfo = nFCReaderResponse;
                    Log.d("DebugNFCScanning", ((NFCReaderResponse.Pid) nFCReaderResponse).getPid());
                    Activity activity4 = this.this$0.flutterActivity;
                    if (activity4 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("flutterActivity");
                    } else {
                        activity = activity4;
                    }
                    activity.runOnUiThread(new Runnable() { // from class: com.disney.flutter.scanning.scanning_lib.ScanningLibPlugin$doScanAndTransform$1$1$$ExternalSyntheticLambda2
                        @Override // java.lang.Runnable
                        public final void run() {
                            ScanningLibPlugin.AnonymousClass1.C00091.invokeSuspend$lambda$2(nFCReaderResponse);
                        }
                    });
                } else {
                    throw new NoWhenBranchMatchedException();
                }
                return Unit.INSTANCE;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final void invokeSuspend$lambda$0(NFCReaderResponse nFCReaderResponse) {
                EventChannel.EventSink eventSink = NFCHandler.INSTANCE.getEventSink();
                if (eventSink != null) {
                    eventSink.success(((NFCReaderResponse.Failure) nFCReaderResponse).getMessage());
                }
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final void invokeSuspend$lambda$1(NFCReaderResponse nFCReaderResponse) {
                EventChannel.EventSink eventSink = NFCHandler.INSTANCE.getEventSink();
                if (eventSink != null) {
                    eventSink.success(((NFCReaderResponse.Vid) nFCReaderResponse).getVid());
                }
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final void invokeSuspend$lambda$2(NFCReaderResponse nFCReaderResponse) {
                EventChannel.EventSink eventSink = NFCHandler.INSTANCE.getEventSink();
                if (eventSink != null) {
                    eventSink.success(((NFCReaderResponse.Pid) nFCReaderResponse).getPid());
                }
            }
        }

        public final Object invokeSuspend(Object obj) {
            Flow<NFCReaderResponse> results;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                FlutterNFCScanner flutterNFCScanner = ScanningLibPlugin.this.flutterNFCScanner;
                if (flutterNFCScanner != null && (results = flutterNFCScanner.getResults()) != null) {
                    this.label = 1;
                    if (FlowKt.collectLatest(results, new C00091(ScanningLibPlugin.this, null), (Continuation) this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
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

    private final void doScanAndTransform(MethodChannel.Result result) {
        Job job = this.scanningJob;
        if (job != null) {
            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
        this.scanningJob = BuildersKt.launch$default(GlobalScope.INSTANCE, (CoroutineContext) null, (CoroutineStart) null, new AnonymousClass1(null), 3, (Object) null);
        result.success((Object) null);
    }

    static /* synthetic */ void handleError$default(ScanningLibPlugin scanningLibPlugin, String str, Exception exc, MethodChannel.Result result, int i, Object obj) {
        if ((i & 1) != 0) {
            str = null;
        }
        if ((i & 2) != 0) {
            exc = null;
        }
        if ((i & 4) != 0) {
            result = null;
        }
        scanningLibPlugin.handleError(str, exc, result);
    }

    private final void handleError(final String errorMessage, final Exception exception, final MethodChannel.Result result) {
        runOnUiThread(new Function0() { // from class: com.disney.flutter.scanning.scanning_lib.ScanningLibPlugin$$ExternalSyntheticLambda4
            public final Object invoke() {
                return ScanningLibPlugin.handleError$lambda$1(result, exception, errorMessage);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit handleError$lambda$1(MethodChannel.Result result, Exception exc, String str) {
        String message;
        if (result != null) {
            if (exc != null && (message = exc.getMessage()) != null) {
                str = message;
            } else if (str == null) {
                str = "An unknown error has occurred in Scanning Plugin";
            }
            result.error("SCANNER-FLUTTER", str, (Object) null);
        }
        return Unit.INSTANCE;
    }

    private final void runOnUiThread(final Function0<Unit> run) {
        new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: com.disney.flutter.scanning.scanning_lib.ScanningLibPlugin$$ExternalSyntheticLambda2
            @Override // java.lang.Runnable
            public final void run() {
                run.invoke();
            }
        });
    }

    private final void initializeCameraScanner() {
        Activity activity = this.flutterActivity;
        if (activity == null) {
            Intrinsics.throwUninitializedPropertyAccessException("flutterActivity");
            activity = null;
        }
        final Intent intent = new Intent(activity, (Class<?>) CameraActivity.class);
        intent.putExtra("primaryColor", this.primaryColorQRScanner);
        intent.putExtra("secondaryColor", this.secondaryColorQRScanner);
        intent.putExtra("appBarColor", this.appBarColorQRScanner);
        intent.putExtra("lookingMediaMessage", this.lookingMediaMessage);
        intent.putExtra("appBarTitle", this.appBarTitle);
        runOnUiThread(new Function0() { // from class: com.disney.flutter.scanning.scanning_lib.ScanningLibPlugin$$ExternalSyntheticLambda1
            public final Object invoke() {
                return ScanningLibPlugin.initializeCameraScanner$lambda$3(this.f$0, intent);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit initializeCameraScanner$lambda$3(ScanningLibPlugin scanningLibPlugin, Intent intent) {
        Activity activity = scanningLibPlugin.flutterActivity;
        if (activity == null) {
            Intrinsics.throwUninitializedPropertyAccessException("flutterActivity");
            activity = null;
        }
        activity.startActivity(intent);
        return Unit.INSTANCE;
    }

    public void onDetachedFromEngine(FlutterPlugin.FlutterPluginBinding binding) {
        Intrinsics.checkNotNullParameter(binding, "binding");
        try {
            MethodChannel methodChannel = this.channel;
            Activity activity = null;
            if (methodChannel == null) {
                Intrinsics.throwUninitializedPropertyAccessException("channel");
                methodChannel = null;
            }
            methodChannel.setMethodCallHandler((MethodChannel.MethodCallHandler) null);
            Job job = this.scanningJob;
            if (job != null) {
                Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
            }
            this.captureFragment = null;
            Activity activity2 = this.flutterActivity;
            if (activity2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("flutterActivity");
            } else {
                activity = activity2;
            }
            activity.unregisterReceiver(this.broadcastReceiver);
            FlutterNFCScanner flutterNFCScanner = this.flutterNFCScanner;
            if (flutterNFCScanner != null) {
                flutterNFCScanner.detach();
            }
        } catch (Exception e) {
            String string = e.toString();
            String message = e.getMessage();
            if (message == null) {
                message = "";
            }
            Log.e(string, message);
        }
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0037 A[Catch: Exception -> 0x006f, TryCatch #0 {Exception -> 0x006f, blocks: (B:4:0x0015, B:5:0x0019, B:7:0x0026, B:9:0x002c, B:11:0x0033, B:13:0x0037, B:15:0x003d, B:17:0x0045, B:18:0x0049, B:20:0x004d, B:21:0x0051), top: B:41:0x0015 }] */
    /* JADX WARN: Code duplicated, block: B:14:0x003c  */
    /* JADX WARN: Code duplicated, block: B:17:0x0045 A[Catch: Exception -> 0x006f, TryCatch #0 {Exception -> 0x006f, blocks: (B:4:0x0015, B:5:0x0019, B:7:0x0026, B:9:0x002c, B:11:0x0033, B:13:0x0037, B:15:0x003d, B:17:0x0045, B:18:0x0049, B:20:0x004d, B:21:0x0051), top: B:41:0x0015 }] */
    /* JADX WARN: Code duplicated, block: B:20:0x004d A[Catch: Exception -> 0x006f, TryCatch #0 {Exception -> 0x006f, blocks: (B:4:0x0015, B:5:0x0019, B:7:0x0026, B:9:0x002c, B:11:0x0033, B:13:0x0037, B:15:0x003d, B:17:0x0045, B:18:0x0049, B:20:0x004d, B:21:0x0051), top: B:41:0x0015 }] */
    public void onAttachedToActivity(ActivityPluginBinding binding) {
        NfcManager nfcManager;
        NfcAdapter defaultAdapter;
        NfcManager nfcManager2;
        NfcAdapter defaultAdapter2;
        Activity activity;
        Activity activity2;
        Intrinsics.checkNotNullParameter(binding, "binding");
        Activity activity3 = binding.getActivity();
        Intrinsics.checkNotNullExpressionValue(activity3, "getActivity(...)");
        this.flutterActivity = activity3;
        Activity activity4 = null;
        if (activity3 == null) {
            try {
                Intrinsics.throwUninitializedPropertyAccessException("flutterActivity");
                activity3 = null;
                nfcManager = (NfcManager) activity3.getSystemService("nfc");
                this.androidNFCManager = nfcManager;
                if (nfcManager != null && (defaultAdapter = nfcManager.getDefaultAdapter()) != null && defaultAdapter.isEnabled()) {
                    nfcManager2 = this.androidNFCManager;
                    if (nfcManager2 != null) {
                        defaultAdapter2 = nfcManager2.getDefaultAdapter();
                    } else {
                        defaultAdapter2 = null;
                    }
                    this.androidNFCAdapter = defaultAdapter2;
                    activity = this.flutterActivity;
                    if (activity == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("flutterActivity");
                        activity = null;
                    }
                    activity2 = this.flutterActivity;
                    if (activity2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("flutterActivity");
                        activity2 = null;
                    }
                    NfcAdapter defaultAdapter3 = NfcAdapter.getDefaultAdapter(activity2);
                    Intrinsics.checkNotNullExpressionValue(defaultAdapter3, "getDefaultAdapter(...)");
                    this.flutterNFCScanner = new FlutterNFCScanner(activity, defaultAdapter3, new FlutterNFCScanner.Config(false, new NfcDefaultTagDecoder()));
                }
            } catch (Exception e) {
                String string = e.toString();
                String message = e.getMessage();
                if (message == null) {
                    message = "";
                }
                Log.e(string, message);
            }
        } else {
            nfcManager = (NfcManager) activity3.getSystemService("nfc");
            this.androidNFCManager = nfcManager;
            if (nfcManager != null) {
                nfcManager2 = this.androidNFCManager;
                if (nfcManager2 != null) {
                    defaultAdapter2 = nfcManager2.getDefaultAdapter();
                } else {
                    defaultAdapter2 = null;
                }
                this.androidNFCAdapter = defaultAdapter2;
                activity = this.flutterActivity;
                if (activity == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("flutterActivity");
                    activity = null;
                }
                activity2 = this.flutterActivity;
                if (activity2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("flutterActivity");
                    activity2 = null;
                }
                NfcAdapter defaultAdapter4 = NfcAdapter.getDefaultAdapter(activity2);
                Intrinsics.checkNotNullExpressionValue(defaultAdapter4, "getDefaultAdapter(...)");
                this.flutterNFCScanner = new FlutterNFCScanner(activity, defaultAdapter4, new FlutterNFCScanner.Config(false, new NfcDefaultTagDecoder()));
            }
        }
        if (Build.VERSION.SDK_INT >= 33) {
            Activity activity5 = this.flutterActivity;
            if (activity5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("flutterActivity");
            } else {
                activity4 = activity5;
            }
            activity4.registerReceiver(this.broadcastReceiver, new IntentFilter("CAMERA_RESULT"), 2);
            return;
        }
        Activity activity6 = this.flutterActivity;
        if (activity6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("flutterActivity");
        } else {
            activity4 = activity6;
        }
        activity4.registerReceiver(this.broadcastReceiver, new IntentFilter("CAMERA_RESULT"));
    }

    public void onReattachedToActivityForConfigChanges(ActivityPluginBinding binding) {
        NfcAdapter defaultAdapter;
        Intrinsics.checkNotNullParameter(binding, "binding");
        Activity activity = binding.getActivity();
        Intrinsics.checkNotNullExpressionValue(activity, "getActivity(...)");
        this.flutterActivity = activity;
        Activity activity2 = null;
        try {
            NfcManager nfcManager = this.androidNFCManager;
            if (nfcManager != null && (defaultAdapter = nfcManager.getDefaultAdapter()) != null && defaultAdapter.isEnabled()) {
                Activity activity3 = this.flutterActivity;
                if (activity3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("flutterActivity");
                    activity3 = null;
                }
                Activity activity4 = this.flutterActivity;
                if (activity4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("flutterActivity");
                    activity4 = null;
                }
                NfcAdapter defaultAdapter2 = NfcAdapter.getDefaultAdapter(activity4);
                Intrinsics.checkNotNullExpressionValue(defaultAdapter2, "getDefaultAdapter(...)");
                FlutterNFCScanner flutterNFCScanner = new FlutterNFCScanner(activity3, defaultAdapter2, new FlutterNFCScanner.Config(false, new NfcDefaultTagDecoder()));
                this.flutterNFCScanner = flutterNFCScanner;
                flutterNFCScanner.onStart();
            }
        } catch (Exception e) {
            String string = e.toString();
            String message = e.getMessage();
            if (message == null) {
                message = "";
            }
            Log.e(string, message);
        }
        if (Build.VERSION.SDK_INT >= 33) {
            Activity activity5 = this.flutterActivity;
            if (activity5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("flutterActivity");
            } else {
                activity2 = activity5;
            }
            activity2.registerReceiver(this.broadcastReceiver, new IntentFilter("CAMERA_RESULT"), 2);
            return;
        }
        Activity activity6 = this.flutterActivity;
        if (activity6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("flutterActivity");
        } else {
            activity2 = activity6;
        }
        activity2.registerReceiver(this.broadcastReceiver, new IntentFilter("CAMERA_RESULT"));
    }

    public void onDetachedFromActivity() {
        Activity activity = null;
        try {
            this.captureFragment = null;
            FlutterNFCScanner flutterNFCScanner = this.flutterNFCScanner;
            if (flutterNFCScanner != null) {
                flutterNFCScanner.onPause();
            }
            Activity activity2 = this.flutterActivity;
            if (activity2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("flutterActivity");
            } else {
                activity = activity2;
            }
            activity.unregisterReceiver(this.broadcastReceiver);
        } catch (Exception e) {
            String string = e.toString();
            String message = e.getMessage();
            if (message == null) {
                message = "";
            }
            Log.e(string, message);
        }
    }

    @Override // com.disney.wdpro.scanner.zxing.client.interfaces.ScanCallback
    public void onScanSuccess(final Result scanResult, Bitmap barcode) {
        if (barcode == null || scanResult == null) {
            return;
        }
        Activity activity = this.flutterActivity;
        Activity activity2 = null;
        if (activity == null) {
            Intrinsics.throwUninitializedPropertyAccessException("flutterActivity");
            activity = null;
        }
        activity.runOnUiThread(new Runnable() { // from class: com.disney.flutter.scanning.scanning_lib.ScanningLibPlugin$$ExternalSyntheticLambda3
            @Override // java.lang.Runnable
            public final void run() {
                ScanningLibPlugin.onScanSuccess$lambda$4(scanResult);
            }
        });
        Activity activity3 = this.flutterActivity;
        if (activity3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("flutterActivity");
        } else {
            activity2 = activity3;
        }
        activity2.setResult(0, new Intent().putExtra("CODE_RESULT", scanResult.getText()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onScanSuccess$lambda$4(Result result) {
        EventChannel.EventSink eventSink = NFCHandler.INSTANCE.getEventSink();
        if (eventSink != null) {
            eventSink.success(result.getText());
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NotImplementedError */
    @Override // com.disney.wdpro.scanner.zxing.client.interfaces.ScanCallback
    public void onScanError(Throwable e) throws NotImplementedError {
        throw new NotImplementedError("An operation is not implemented: Not yet implemented");
    }

    @Override // com.disney.wdpro.scanner.zxing.client.interfaces.ScanCallback
    public void onScanTimeOut() {
        FlutterFragment flutterFragment = this.captureFragment;
        if (flutterFragment != null) {
            flutterFragment.onResume();
        }
    }
}
