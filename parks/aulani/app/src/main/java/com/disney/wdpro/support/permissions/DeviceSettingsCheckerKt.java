package com.disney.wdpro.support.permissions;

import android.app.Activity;
import android.content.Context;
import android.content.IntentSender;
import com.disney.wdpro.dlog.DLog;
import com.google.android.gms.common.api.ResolvableApiException;
import com.google.android.gms.location.LocationRequest;
import com.google.android.gms.location.LocationServices;
import com.google.android.gms.location.LocationSettingsRequest;
import com.google.android.gms.location.LocationSettingsResponse;
import com.google.android.gms.location.SettingsClient;
import com.google.android.gms.tasks.OnFailureListener;
import com.google.android.gms.tasks.OnSuccessListener;
import com.google.android.gms.tasks.Task;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DeviceSettingsChecker.kt */
/* JADX INFO: loaded from: aulani-dex\classes5.dex */
@Metadata(d1 = {"\u0000*\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u001a\u0016\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u0004H\u0007\u001a7\u0010\u0000\u001a\u00020\u00052\u0006\u0010\u0003\u001a\u00020\u00042\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t2\b\b\u0002\u0010\n\u001a\u00020\u000bH\u0007¢\u0006\u0002\u0010\f¨\u0006\r"}, d2 = {"checkHighAccuracy", "Lcom/google/android/gms/tasks/Task;", "Lcom/google/android/gms/location/LocationSettingsResponse;", "context", "Landroid/content/Context;", "", "requestCode", "", "deviceCheckSuccessfulResponse", "Lcom/disney/wdpro/support/permissions/DeviceCheckSuccessfulResponse;", "isAlwaysShow", "", "(Landroid/content/Context;Ljava/lang/Integer;Lcom/disney/wdpro/support/permissions/DeviceCheckSuccessfulResponse;Z)V", "disney-support-lib_release"}, k = 2, mv = {1, 7, 1}, xi = 48)
public final class DeviceSettingsCheckerKt {
    public static /* synthetic */ void checkHighAccuracy$default(Context context, Integer num, DeviceCheckSuccessfulResponse deviceCheckSuccessfulResponse, boolean z, int i, Object obj) {
        if ((i & 2) != 0) {
            num = null;
        }
        if ((i & 4) != 0) {
            deviceCheckSuccessfulResponse = null;
        }
        if ((i & 8) != 0) {
            z = false;
        }
        checkHighAccuracy(context, num, deviceCheckSuccessfulResponse, z);
    }

    @Deprecated(message = "not supported after 7.13 use LocationServiceChecker")
    public static final void checkHighAccuracy(final Context context, final Integer num, final DeviceCheckSuccessfulResponse deviceCheckSuccessfulResponse, boolean z) {
        Intrinsics.checkNotNullParameter(context, "context");
        LocationRequest locationRequestCreate = LocationRequest.create();
        locationRequestCreate.setPriority(100);
        Task<LocationSettingsResponse> taskCheckLocationSettings = LocationServices.getSettingsClient(context).checkLocationSettings(new LocationSettingsRequest.Builder().addLocationRequest(locationRequestCreate).setAlwaysShow(z).build());
        final Function1<LocationSettingsResponse, Unit> function1 = new Function1<LocationSettingsResponse, Unit>() { // from class: com.disney.wdpro.support.permissions.DeviceSettingsCheckerKt.checkHighAccuracy.1
            {
                super(1);
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((LocationSettingsResponse) obj);
                return Unit.INSTANCE;
            }

            public final void invoke(LocationSettingsResponse locationSettingsResponse) {
                DeviceCheckSuccessfulResponse deviceCheckSuccessfulResponse2 = deviceCheckSuccessfulResponse;
                if (deviceCheckSuccessfulResponse2 != null) {
                    deviceCheckSuccessfulResponse2.onSuccess();
                }
            }
        };
        taskCheckLocationSettings.addOnSuccessListener(new OnSuccessListener() { // from class: com.disney.wdpro.support.permissions.DeviceSettingsCheckerKt$$ExternalSyntheticLambda0
            @Override // com.google.android.gms.tasks.OnSuccessListener
            public final void onSuccess(Object obj) {
                DeviceSettingsCheckerKt.checkHighAccuracy$lambda$0(function1, obj);
            }
        });
        taskCheckLocationSettings.addOnFailureListener(new OnFailureListener() { // from class: com.disney.wdpro.support.permissions.DeviceSettingsCheckerKt$$ExternalSyntheticLambda1
            @Override // com.google.android.gms.tasks.OnFailureListener
            public final void onFailure(Exception exc) {
                DeviceSettingsCheckerKt.checkHighAccuracy$lambda$1(num, context, exc);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void checkHighAccuracy$lambda$0(Function1 function1, Object obj) {
        Intrinsics.checkNotNullParameter(function1, "$tmp0");
        function1.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void checkHighAccuracy$lambda$1(Integer num, Context context, Exception exc) {
        Intrinsics.checkNotNullParameter(context, "$context");
        Intrinsics.checkNotNullParameter(exc, "e");
        if (num != null && (exc instanceof ResolvableApiException) && (context instanceof Activity)) {
            try {
                ((ResolvableApiException) exc).startResolutionForResult((Activity) context, num.intValue());
            } catch (IntentSender.SendIntentException e) {
                DLog.e(e, "Error while expecting resolution for High accuracy check", new Object[0]);
            }
        }
    }

    @Deprecated(message = "not supported after 7.13 use LocationServiceChecker")
    public static final Task<LocationSettingsResponse> checkHighAccuracy(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        LocationRequest locationRequestCreate = LocationRequest.create();
        locationRequestCreate.setPriority(100);
        LocationSettingsRequest.Builder builderAddLocationRequest = new LocationSettingsRequest.Builder().addLocationRequest(locationRequestCreate);
        SettingsClient settingsClient = LocationServices.getSettingsClient(context);
        Intrinsics.checkNotNullExpressionValue(settingsClient, "getSettingsClient(context)");
        Task<LocationSettingsResponse> taskCheckLocationSettings = settingsClient.checkLocationSettings(builderAddLocationRequest.build());
        Intrinsics.checkNotNullExpressionValue(taskCheckLocationSettings, "client.checkLocationSettings(builder.build())");
        return taskCheckLocationSettings;
    }
}
