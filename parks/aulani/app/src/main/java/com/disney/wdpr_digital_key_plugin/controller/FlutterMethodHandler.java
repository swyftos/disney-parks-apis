package com.disney.wdpr_digital_key_plugin.controller;

import android.content.Context;
import com.adobe.marketing.mobile.aepcomposeui.AepUIConstants;
import com.disney.wdpr_digital_key_plugin.SampleReservation;
import com.disney.wdpr_digital_key_plugin.utils.Configuration;
import com.disney.wdpr_digital_key_plugin.utils.DateUtils;
import com.disney.wdpr_digital_key_plugin.utils.ExceptionUtilsKt;
import com.disney.wdpr_digital_key_plugin.utils.MethodChannelConstants;
import com.disney.wdpro.digital_key_core.domain.DigitalKeyManager;
import com.disney.wdpro.digital_key_core.domain.models.DeviceStatusResponse;
import com.disney.wdpro.digital_key_core.domain.models.ResortReservation;
import com.newrelic.agent.android.NewRelic;
import io.flutter.Log;
import io.flutter.plugin.common.MethodCall;
import io.flutter.plugin.common.MethodChannel;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: FlutterMethodHandler.kt */
/* JADX INFO: loaded from: aulani-dex\classes4.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\f\u0018\u00002\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J \u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fJ \u0010\u0010\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fJ\u0016\u0010\u0011\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rJ\u001a\u0010\u0012\u001a\u00020\t2\b\b\u0001\u0010\n\u001a\u00020\u000b2\b\b\u0001\u0010\f\u001a\u00020\rJ\u001a\u0010\u0013\u001a\u00020\t2\b\b\u0001\u0010\n\u001a\u00020\u000b2\b\b\u0001\u0010\f\u001a\u00020\rJ\u001a\u0010\u0014\u001a\u00020\t2\b\b\u0001\u0010\n\u001a\u00020\u000b2\b\b\u0001\u0010\f\u001a\u00020\rJ\u001a\u0010\u0015\u001a\u00020\t2\b\b\u0001\u0010\n\u001a\u00020\u000b2\b\b\u0001\u0010\f\u001a\u00020\rJ\u001a\u0010\u0016\u001a\u00020\t2\b\b\u0001\u0010\n\u001a\u00020\u000b2\b\b\u0001\u0010\f\u001a\u00020\rJ\u001a\u0010\u0017\u001a\u00020\t2\b\b\u0001\u0010\n\u001a\u00020\u000b2\b\b\u0001\u0010\f\u001a\u00020\rJ\u001e\u0010\u0018\u001a\u00020\t2\b\b\u0001\u0010\f\u001a\u00020\r2\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\t0\u001aJ\u001a\u0010\u001b\u001a\u00020\t2\b\b\u0001\u0010\n\u001a\u00020\u000b2\b\b\u0001\u0010\f\u001a\u00020\rJ\u001e\u0010\u001c\u001a\u00020\t2\b\b\u0001\u0010\f\u001a\u00020\r2\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\t0\u001aJ\u001a\u0010\u001d\u001a\u00020\t2\b\b\u0001\u0010\n\u001a\u00020\u000b2\b\b\u0001\u0010\f\u001a\u00020\rJ\u001a\u0010\u001e\u001a\u00020\t2\b\b\u0001\u0010\n\u001a\u00020\u000b2\b\b\u0001\u0010\f\u001a\u00020\rJ\u001e\u0010\u001f\u001a\u00020\t2\b\b\u0001\u0010\f\u001a\u00020\r2\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\t0\u001aJ\u0010\u0010 \u001a\u00020\t2\b\b\u0001\u0010\f\u001a\u00020\rJ\u001a\u0010!\u001a\u00020\t2\b\b\u0001\u0010\n\u001a\u00020\u000b2\b\b\u0001\u0010\f\u001a\u00020\rJ\u001a\u0010\"\u001a\u00020\t2\b\b\u0001\u0010\n\u001a\u00020\u000b2\b\b\u0001\u0010\f\u001a\u00020\rJ\u001a\u0010#\u001a\u00020\t2\b\b\u0001\u0010\n\u001a\u00020\u000b2\b\b\u0001\u0010\f\u001a\u00020\rJ\u001a\u0010$\u001a\u00020\t2\b\b\u0001\u0010\n\u001a\u00020\u000b2\b\b\u0001\u0010\f\u001a\u00020\rJ\u001a\u0010%\u001a\u00020\t2\b\b\u0001\u0010\n\u001a\u00020\u000b2\b\b\u0001\u0010\f\u001a\u00020\rR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006&"}, d2 = {"Lcom/disney/wdpr_digital_key_plugin/controller/FlutterMethodHandler;", "", "dateUtils", "Lcom/disney/wdpr_digital_key_plugin/utils/DateUtils;", "manager", "Lcom/disney/wdpro/digital_key_core/domain/DigitalKeyManager;", "<init>", "(Lcom/disney/wdpr_digital_key_plugin/utils/DateUtils;Lcom/disney/wdpro/digital_key_core/domain/DigitalKeyManager;)V", MethodChannelConstants.START_DEVICE_REGISTRATION, "", "call", "Lio/flutter/plugin/common/MethodCall;", "result", "Lio/flutter/plugin/common/MethodChannel$Result;", "context", "Landroid/content/Context;", MethodChannelConstants.START_BACKGROUND_DEVICE_REGISTRATION, "continueDeviceRegistration", "continueDeviceActivation", "handleRegistrationFailure", "handleActivationFailure", "handleRegistrationRetry", "handleActivationRetry", "handleUnlockRetry", "onEnableLocationPermission", "block", "Lkotlin/Function0;", "onLearnMorePressed", "onCallGuestServicesPressed", "handleOptInApproved", "handleOptInDenied", "onBluetoothEnableHandler", "onUnlockAnimationEnd", "handleOnUserLoggedIn", "handleOnUserLoggedOut", "handleWrongDoorRetry", MethodChannelConstants.ON_CLOSE_VIEW, MethodChannelConstants.IS_DEVICE_ACTIVATED, "wdpr_digital_key_plugin_release"}, k = 1, mv = {2, 2, 0}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
public final class FlutterMethodHandler {
    private final DateUtils dateUtils;
    private final DigitalKeyManager manager;

    @Inject
    public FlutterMethodHandler(DateUtils dateUtils, DigitalKeyManager digitalKeyManager) {
        Intrinsics.checkNotNullParameter(dateUtils, "dateUtils");
        Intrinsics.checkNotNullParameter(digitalKeyManager, "manager");
        this.dateUtils = dateUtils;
        this.manager = digitalKeyManager;
    }

    public final void startDeviceRegistration(MethodCall call, MethodChannel.Result result, Context context) {
        Intrinsics.checkNotNullParameter(call, "call");
        Intrinsics.checkNotNullParameter(result, "result");
        Object obj = call.arguments;
        Map map = obj instanceof Map ? (Map) obj : null;
        Map<String, ? extends Object> map2 = (Map) (map != null ? map.get("reservation") : null);
        Map<String, ? extends Object> map3 = (Map) (map != null ? map.get("userSession") : null);
        String str = (String) (map != null ? map.get("newRelicToken") : null);
        SampleReservation sampleReservationFromMap = SampleReservation.INSTANCE.fromMap(map2, map3, this.dateUtils);
        Log.d("DK Debug", String.valueOf(map));
        if (str != null) {
            if (!NewRelic.isStarted() && context != null) {
                NewRelic.withApplicationToken(str).start(context);
            }
            this.manager.initNewRelic(str);
        }
        Configuration.INSTANCE.setGuestServicesPhone(sampleReservationFromMap.getGuestServicesPhone());
        this.manager.startDeviceRegistration(sampleReservationFromMap);
        result.success((Object) null);
    }

    public final void startBackgroundDeviceRegistration(MethodCall call, MethodChannel.Result result, Context context) {
        Intrinsics.checkNotNullParameter(call, "call");
        Intrinsics.checkNotNullParameter(result, "result");
        Object obj = call.arguments;
        Map map = obj instanceof Map ? (Map) obj : null;
        Object obj2 = map != null ? map.get("reservations") : null;
        Intrinsics.checkNotNull(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.collections.Map<kotlin.String, kotlin.Any?>?>");
        List list = (List) obj2;
        Map<String, ? extends Object> map2 = (Map) (map != null ? map.get("userSession") : null);
        String str = (String) map.get("newRelicToken");
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(SampleReservation.INSTANCE.fromMap((Map) it.next(), map2, this.dateUtils));
        }
        Log.d("DK Debug", map.toString());
        if (str != null) {
            if (!NewRelic.isStarted() && context != null) {
                NewRelic.withApplicationToken(str).start(context);
            }
            this.manager.initNewRelic(str);
        }
        if (!arrayList.isEmpty()) {
            this.manager.startBackgroundDeviceRegistration((ResortReservation) CollectionsKt.first(arrayList));
        }
        result.success((Object) null);
    }

    public final void continueDeviceRegistration(MethodCall call, MethodChannel.Result result) {
        Intrinsics.checkNotNullParameter(call, "call");
        Intrinsics.checkNotNullParameter(result, "result");
        Log.d("DK DEBUG", call.arguments.toString());
        this.manager.continueDeviceRegistration((String) call.arguments);
        result.success((Object) null);
    }

    public final void continueDeviceActivation(MethodCall call, MethodChannel.Result result) {
        Intrinsics.checkNotNullParameter(call, "call");
        Intrinsics.checkNotNullParameter(result, "result");
        Log.d("DK DEBUG", call.arguments.toString());
        Object obj = call.arguments;
        Map map = obj instanceof Map ? (Map) obj : null;
        Object obj2 = map != null ? map.get("activationStatus") : null;
        String str = obj2 instanceof String ? (String) obj2 : null;
        Object obj3 = map != null ? map.get("deviceStatus") : null;
        String str2 = obj3 instanceof String ? (String) obj3 : null;
        Object obj4 = map != null ? map.get("deviceRegistrationStatus") : null;
        this.manager.processActivationStatus(new DeviceStatusResponse(str2, obj4 instanceof String ? (String) obj4 : null, str));
        result.success((Object) null);
    }

    public final void handleRegistrationFailure(MethodCall call, MethodChannel.Result result) {
        Intrinsics.checkNotNullParameter(call, "call");
        Intrinsics.checkNotNullParameter(result, "result");
        Object obj = call.arguments;
        this.manager.onDeviceRegistrationFailure(ExceptionUtilsKt.getError(ExceptionUtilsKt.getApiExceptionWrapper(obj instanceof Map ? (Map) obj : null)));
        result.success((Object) null);
    }

    public final void handleActivationFailure(MethodCall call, MethodChannel.Result result) {
        Intrinsics.checkNotNullParameter(call, "call");
        Intrinsics.checkNotNullParameter(result, "result");
        Object obj = call.arguments;
        this.manager.onDeviceActivationFailure(ExceptionUtilsKt.getError(ExceptionUtilsKt.getApiExceptionWrapper(obj instanceof Map ? (Map) obj : null)));
        result.success((Object) null);
    }

    public final void handleRegistrationRetry(MethodCall call, MethodChannel.Result result) {
        Intrinsics.checkNotNullParameter(call, "call");
        Intrinsics.checkNotNullParameter(result, "result");
        this.manager.onRegistrationRetried();
        result.success((Object) null);
    }

    public final void handleActivationRetry(MethodCall call, MethodChannel.Result result) {
        Intrinsics.checkNotNullParameter(call, "call");
        Intrinsics.checkNotNullParameter(result, "result");
        this.manager.onActivationRetried();
        result.success((Object) null);
    }

    public final void handleUnlockRetry(MethodCall call, MethodChannel.Result result) {
        Intrinsics.checkNotNullParameter(call, "call");
        Intrinsics.checkNotNullParameter(result, "result");
        this.manager.onUnlockRetried();
        result.success((Object) null);
    }

    public final void onEnableLocationPermission(MethodChannel.Result result, Function0<Unit> block) {
        Intrinsics.checkNotNullParameter(result, "result");
        Intrinsics.checkNotNullParameter(block, "block");
        block.invoke();
        result.success((Object) null);
    }

    public final void onLearnMorePressed(MethodCall call, MethodChannel.Result result) {
        Intrinsics.checkNotNullParameter(call, "call");
        Intrinsics.checkNotNullParameter(result, "result");
        result.success((Object) null);
    }

    public final void onCallGuestServicesPressed(MethodChannel.Result result, Function0<Unit> block) {
        Intrinsics.checkNotNullParameter(result, "result");
        Intrinsics.checkNotNullParameter(block, "block");
        block.invoke();
        result.success((Object) null);
    }

    public final void handleOptInApproved(MethodCall call, MethodChannel.Result result) {
        Intrinsics.checkNotNullParameter(call, "call");
        Intrinsics.checkNotNullParameter(result, "result");
        this.manager.onOptInAccepted();
        result.success((Object) null);
    }

    public final void handleOptInDenied(MethodCall call, MethodChannel.Result result) {
        Intrinsics.checkNotNullParameter(call, "call");
        Intrinsics.checkNotNullParameter(result, "result");
        this.manager.onOptInDenied();
        result.success((Object) null);
    }

    public final void onBluetoothEnableHandler(MethodChannel.Result result, Function0<Unit> block) {
        Intrinsics.checkNotNullParameter(result, "result");
        Intrinsics.checkNotNullParameter(block, "block");
        block.invoke();
        result.success((Object) null);
    }

    public final void onUnlockAnimationEnd(MethodChannel.Result result) {
        Intrinsics.checkNotNullParameter(result, "result");
        this.manager.onUnlockAnimationEnded();
        result.success((Object) null);
    }

    public final void handleOnUserLoggedIn(MethodCall call, MethodChannel.Result result) {
        Intrinsics.checkNotNullParameter(call, "call");
        Intrinsics.checkNotNullParameter(result, "result");
        this.manager.onUserLoggedIn();
        result.success((Object) null);
    }

    public final void handleOnUserLoggedOut(MethodCall call, MethodChannel.Result result) {
        Intrinsics.checkNotNullParameter(call, "call");
        Intrinsics.checkNotNullParameter(result, "result");
        this.manager.onUserLoggedOut();
        result.success((Object) null);
    }

    public final void handleWrongDoorRetry(MethodCall call, MethodChannel.Result result) {
        Intrinsics.checkNotNullParameter(call, "call");
        Intrinsics.checkNotNullParameter(result, "result");
        this.manager.onRetryUnlockWrongDoor();
        result.success((Object) null);
    }

    public final void onCloseView(MethodCall call, MethodChannel.Result result) {
        Intrinsics.checkNotNullParameter(call, "call");
        Intrinsics.checkNotNullParameter(result, "result");
        this.manager.onCloseView();
        result.success((Object) null);
    }

    public final void isDeviceActivated(MethodCall call, MethodChannel.Result result) {
        Intrinsics.checkNotNullParameter(call, "call");
        Intrinsics.checkNotNullParameter(result, "result");
        result.success(Boolean.valueOf(this.manager.isDeviceActivated()));
    }
}
