package com.disney.wdpro.support.permissions;

import android.app.PendingIntent;
import android.content.Context;
import androidx.activity.result.IntentSenderRequest;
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
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes26.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\b\u0010\tJ%\u0010\u000f\u001a\u00020\r2\u0006\u0010\u000b\u001a\u00020\n2\u000e\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\f¢\u0006\u0004\b\u000f\u0010\u0010J\u001b\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0011\u0010\t¨\u0006\u0012"}, d2 = {"Lcom/disney/wdpro/support/permissions/k;", "", "<init>", "()V", "Landroid/content/Context;", "context", "Lcom/google/android/gms/tasks/Task;", "Lcom/google/android/gms/location/LocationSettingsResponse;", "i", "(Landroid/content/Context;)Lcom/google/android/gms/tasks/Task;", "Lcom/disney/wdpro/support/permissions/l;", "launcher", "Lkotlin/Function0;", "", "onSuccess", "e", "(Lcom/disney/wdpro/support/permissions/l;Lkotlin/jvm/functions/Function0;)V", "d", "disney-support-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class k {
    public static final int $stable = 0;

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit f(Function0 function0, LocationSettingsResponse locationSettingsResponse) {
        if (function0 != null) {
            function0.invoke();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void g(Function1 function1, Object obj) {
        function1.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void h(l lVar, Exception exc) {
        Intrinsics.checkNotNullParameter(exc, "e");
        if (exc instanceof ResolvableApiException) {
            PendingIntent resolution = ((ResolvableApiException) exc).getResolution();
            Intrinsics.checkNotNullExpressionValue(resolution, "getResolution(...)");
            lVar.getLocationServiceLauncher().a(new IntentSenderRequest.a(resolution).a());
        }
    }

    private final Task<LocationSettingsResponse> i(Context context) {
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

    @NotNull
    public final Task<LocationSettingsResponse> d(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return i(context);
    }

    public final void e(@NotNull final l launcher, @Nullable final Function0<Unit> onSuccess) {
        Intrinsics.checkNotNullParameter(launcher, "launcher");
        Task<LocationSettingsResponse> taskI = i(launcher.asContext());
        final Function1 function1 = new Function1() { // from class: com.disney.wdpro.support.permissions.h
            public final Object invoke(Object obj) {
                return k.f(onSuccess, (LocationSettingsResponse) obj);
            }
        };
        taskI.addOnSuccessListener(new OnSuccessListener() { // from class: com.disney.wdpro.support.permissions.i
            public final void onSuccess(Object obj) {
                k.g(function1, obj);
            }
        });
        taskI.addOnFailureListener(new OnFailureListener() { // from class: com.disney.wdpro.support.permissions.j
            public final void onFailure(Exception exc) {
                k.h(launcher, exc);
            }
        });
    }
}
