package com.disney.wdpro.support.permissions;

import android.app.PendingIntent;
import android.content.Context;
import androidx.activity.result.IntentSenderRequest;
import com.couchbase.lite.internal.core.C4Constants;
import com.google.android.gms.common.api.ResolvableApiException;
import com.google.android.gms.location.LocationRequest;
import com.google.android.gms.location.LocationServices;
import com.google.android.gms.location.LocationSettingsRequest;
import com.google.android.gms.location.LocationSettingsResponse;
import com.google.android.gms.location.SettingsClient;
import com.google.android.gms.tasks.OnFailureListener;
import com.google.android.gms.tasks.OnSuccessListener;
import com.google.android.gms.tasks.Task;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: LocationServiceChecker.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\b\u0010\tJ%\u0010\u000f\u001a\u00020\r2\u0006\u0010\u000b\u001a\u00020\n2\u000e\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\f¢\u0006\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, d2 = {"Lcom/disney/wdpro/support/permissions/LocationServiceChecker;", "", "<init>", "()V", "Landroid/content/Context;", "context", "Lcom/google/android/gms/tasks/Task;", "Lcom/google/android/gms/location/LocationSettingsResponse;", "getTask", "(Landroid/content/Context;)Lcom/google/android/gms/tasks/Task;", "Lcom/disney/wdpro/support/permissions/LocationServiceLauncher;", "launcher", "Lkotlin/Function0;", "", "onSuccess", "checkHighAccuracy", "(Lcom/disney/wdpro/support/permissions/LocationServiceLauncher;Lkotlin/jvm/functions/Function0;)V", "disney-support-lib_release"}, k = 1, mv = {1, 8, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final class LocationServiceChecker {
    private final Task<LocationSettingsResponse> getTask(Context context) {
        LocationRequest locationRequestCreate = LocationRequest.create();
        Intrinsics.checkNotNullExpressionValue(locationRequestCreate, "create()");
        locationRequestCreate.setPriority(100);
        LocationSettingsRequest.Builder builderAddLocationRequest = new LocationSettingsRequest.Builder().addLocationRequest(locationRequestCreate);
        Intrinsics.checkNotNullExpressionValue(builderAddLocationRequest, "Builder()\n            .a…nRequest(locationRequest)");
        SettingsClient settingsClient = LocationServices.getSettingsClient(context);
        Intrinsics.checkNotNullExpressionValue(settingsClient, "getSettingsClient(context)");
        Task<LocationSettingsResponse> taskCheckLocationSettings = settingsClient.checkLocationSettings(builderAddLocationRequest.build());
        Intrinsics.checkNotNullExpressionValue(taskCheckLocationSettings, "client.checkLocationSettings(builder.build())");
        return taskCheckLocationSettings;
    }

    public final void checkHighAccuracy(final LocationServiceLauncher launcher, final Function0<Unit> onSuccess) {
        Intrinsics.checkNotNullParameter(launcher, "launcher");
        Task<LocationSettingsResponse> task = getTask(launcher.asContext());
        final Function1<LocationSettingsResponse, Unit> function1 = new Function1<LocationSettingsResponse, Unit>() { // from class: com.disney.wdpro.support.permissions.LocationServiceChecker.checkHighAccuracy.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((LocationSettingsResponse) obj);
                return Unit.INSTANCE;
            }

            public final void invoke(LocationSettingsResponse locationSettingsResponse) {
                Function0<Unit> function0 = onSuccess;
                if (function0 != null) {
                    function0.invoke();
                }
            }
        };
        task.addOnSuccessListener(new OnSuccessListener() { // from class: com.disney.wdpro.support.permissions.LocationServiceChecker$$ExternalSyntheticLambda0
            public final void onSuccess(Object obj) {
                LocationServiceChecker.checkHighAccuracy$lambda$0(function1, obj);
            }
        });
        task.addOnFailureListener(new OnFailureListener() { // from class: com.disney.wdpro.support.permissions.LocationServiceChecker$$ExternalSyntheticLambda1
            public final void onFailure(Exception exc) {
                LocationServiceChecker.checkHighAccuracy$lambda$1(launcher, exc);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void checkHighAccuracy$lambda$0(Function1 function1, Object obj) {
        Intrinsics.checkNotNullParameter(function1, "$tmp0");
        function1.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void checkHighAccuracy$lambda$1(LocationServiceLauncher locationServiceLauncher, Exception exc) {
        Intrinsics.checkNotNullParameter(locationServiceLauncher, "$launcher");
        Intrinsics.checkNotNullParameter(exc, "e");
        if (exc instanceof ResolvableApiException) {
            PendingIntent resolution = ((ResolvableApiException) exc).getResolution();
            Intrinsics.checkNotNullExpressionValue(resolution, "e.resolution");
            locationServiceLauncher.getLocationServiceLauncher().launch(new IntentSenderRequest.Builder(resolution).build());
        }
    }
}
