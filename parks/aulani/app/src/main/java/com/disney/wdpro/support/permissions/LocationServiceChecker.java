package com.disney.wdpro.support.permissions;

import android.content.Context;
import androidx.activity.result.IntentSenderRequest;
import com.google.android.gms.common.api.ResolvableApiException;
import com.google.android.gms.location.LocationRequest;
import com.google.android.gms.location.LocationServices;
import com.google.android.gms.location.LocationSettingsRequest;
import com.google.android.gms.location.LocationSettingsResponse;
import com.google.android.gms.tasks.OnFailureListener;
import com.google.android.gms.tasks.OnSuccessListener;
import com.google.android.gms.tasks.Task;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: LocationServiceChecker.kt */
/* JADX INFO: loaded from: aulani-dex\classes5.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0014\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\u0006\u001a\u00020\u0007J\u001e\u0010\u0003\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u000e\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\fJ\u0016\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\u0006\u001a\u00020\u0007H\u0002¨\u0006\u000e"}, d2 = {"Lcom/disney/wdpro/support/permissions/LocationServiceChecker;", "", "()V", "checkHighAccuracy", "Lcom/google/android/gms/tasks/Task;", "Lcom/google/android/gms/location/LocationSettingsResponse;", "context", "Landroid/content/Context;", "", "launcher", "Lcom/disney/wdpro/support/permissions/LocationServiceLauncher;", "onSuccess", "Lkotlin/Function0;", "getTask", "disney-support-lib_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class LocationServiceChecker {
    private final Task<LocationSettingsResponse> getTask(Context context) {
        LocationRequest locationRequestCreate = LocationRequest.create();
        locationRequestCreate.setPriority(100);
        Task<LocationSettingsResponse> taskCheckLocationSettings = LocationServices.getSettingsClient(context).checkLocationSettings(new LocationSettingsRequest.Builder().addLocationRequest(locationRequestCreate).build());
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
            @Override // com.google.android.gms.tasks.OnSuccessListener
            public final void onSuccess(Object obj) {
                LocationServiceChecker.checkHighAccuracy$lambda$0(function1, obj);
            }
        });
        task.addOnFailureListener(new OnFailureListener() { // from class: com.disney.wdpro.support.permissions.LocationServiceChecker$$ExternalSyntheticLambda1
            @Override // com.google.android.gms.tasks.OnFailureListener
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
            IntentSenderRequest intentSenderRequestBuild = new IntentSenderRequest.Builder(((ResolvableApiException) exc).getResolution()).build();
            Intrinsics.checkNotNullExpressionValue(intentSenderRequestBuild, "Builder(e.resolution).build()");
            locationServiceLauncher.getLocationServiceLauncher().launch(intentSenderRequestBuild);
        }
    }

    public final Task<LocationSettingsResponse> checkHighAccuracy(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return getTask(context);
    }
}
