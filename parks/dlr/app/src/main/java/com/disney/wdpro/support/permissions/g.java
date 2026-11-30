package com.disney.wdpro.support.permissions;

import android.app.Activity;
import android.content.Context;
import android.content.IntentSender;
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
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes26.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a9\u0010\t\u001a\u00020\b2\u0006\u0010\u0001\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\t\u0010\n\u001a\u001d\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000b2\u0006\u0010\u0001\u001a\u00020\u0000H\u0007¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, d2 = {"Landroid/content/Context;", "context", "", "requestCode", "Lcom/disney/wdpro/support/permissions/c;", "deviceCheckSuccessfulResponse", "", "isAlwaysShow", "", "e", "(Landroid/content/Context;Ljava/lang/Integer;Lcom/disney/wdpro/support/permissions/c;Z)V", "Lcom/google/android/gms/tasks/Task;", "Lcom/google/android/gms/location/LocationSettingsResponse;", "d", "(Landroid/content/Context;)Lcom/google/android/gms/tasks/Task;", "disney-support-lib_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
public final class g {
    @Deprecated(message = "not supported after 7.13 use LocationServiceChecker")
    @NotNull
    public static final Task<LocationSettingsResponse> d(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        LocationRequest locationRequestCreate = LocationRequest.create();
        Intrinsics.checkNotNullExpressionValue(locationRequestCreate, "create(...)");
        locationRequestCreate.setPriority(100);
        LocationSettingsRequest.Builder builderAddLocationRequest = new LocationSettingsRequest.Builder().addLocationRequest(locationRequestCreate);
        Intrinsics.checkNotNullExpressionValue(builderAddLocationRequest, "addLocationRequest(...)");
        SettingsClient settingsClient = LocationServices.getSettingsClient(context);
        Intrinsics.checkNotNullExpressionValue(settingsClient, "getSettingsClient(...)");
        Task<LocationSettingsResponse> taskCheckLocationSettings = settingsClient.checkLocationSettings(builderAddLocationRequest.build());
        Intrinsics.checkNotNullExpressionValue(taskCheckLocationSettings, "checkLocationSettings(...)");
        return taskCheckLocationSettings;
    }

    @Deprecated(message = "not supported after 7.13 use LocationServiceChecker")
    public static final void e(@NotNull final Context context, @Nullable final Integer num, @Nullable final c cVar, boolean z) {
        Intrinsics.checkNotNullParameter(context, "context");
        LocationRequest locationRequestCreate = LocationRequest.create();
        Intrinsics.checkNotNullExpressionValue(locationRequestCreate, "create(...)");
        locationRequestCreate.setPriority(100);
        LocationSettingsRequest.Builder alwaysShow = new LocationSettingsRequest.Builder().addLocationRequest(locationRequestCreate).setAlwaysShow(z);
        Intrinsics.checkNotNullExpressionValue(alwaysShow, "setAlwaysShow(...)");
        SettingsClient settingsClient = LocationServices.getSettingsClient(context);
        Intrinsics.checkNotNullExpressionValue(settingsClient, "getSettingsClient(...)");
        Task taskCheckLocationSettings = settingsClient.checkLocationSettings(alwaysShow.build());
        Intrinsics.checkNotNullExpressionValue(taskCheckLocationSettings, "checkLocationSettings(...)");
        final Function1 function1 = new Function1() { // from class: com.disney.wdpro.support.permissions.d
            public final Object invoke(Object obj) {
                return g.f(cVar, (LocationSettingsResponse) obj);
            }
        };
        taskCheckLocationSettings.addOnSuccessListener(new OnSuccessListener() { // from class: com.disney.wdpro.support.permissions.e
            public final void onSuccess(Object obj) {
                g.g(function1, obj);
            }
        });
        taskCheckLocationSettings.addOnFailureListener(new OnFailureListener() { // from class: com.disney.wdpro.support.permissions.f
            public final void onFailure(Exception exc) {
                g.h(num, context, exc);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit f(c cVar, LocationSettingsResponse locationSettingsResponse) {
        if (cVar != null) {
            cVar.onSuccess();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void g(Function1 function1, Object obj) {
        function1.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void h(Integer num, Context context, Exception exc) {
        Intrinsics.checkNotNullParameter(exc, "e");
        if (num != null && (exc instanceof ResolvableApiException) && (context instanceof Activity)) {
            try {
                ((ResolvableApiException) exc).startResolutionForResult((Activity) context, num.intValue());
            } catch (IntentSender.SendIntentException unused) {
            }
        }
    }
}
