package com.disney.wdpro.dinecheckin.common;

import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.os.Build;
import com.disney.wdpro.analytics.k;
import com.disney.wdpro.commons.f;
import com.disney.wdpro.commons.monitor.ContextExtKt;
import com.disney.wdpro.commons.monitor.GeneralExtKt;
import com.disney.wdpro.dinecheckin.common.BaseDineCheckInFragment;
import com.disney.wdpro.dinecheckin.common.copy.DineCheckInCopyProvider;
import com.disney.wdpro.fnb.commons.geolocation.LocationValidatorActivity;
import com.disney.wdpro.fnb.commons.geolocation.model.ContentModel;
import com.disney.wdpro.fnb.commons.geolocation.model.Coordinates;
import com.disney.wdpro.fnb.commons.geolocation.model.LocationValidatorParams;
import com.disney.wdpro.support.permissions.p;
import com.disney.wdpro.support.permissions.r;
import com.disney.wdpro.support.permissions.s;
import com.disney.wdpro.support.permissions.z;
import cq.a;
import cq.b;
import cq.c;
import java.util.List;
import java.util.Map;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmField;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0015\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b'\u0018\u0000 +2\u00020\u00012\u00020\u0002:\u0001+B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0006\u0010\u0004J\r\u0010\u0007\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\u0004J\u000f\u0010\t\u001a\u00020\u0005H\u0000¢\u0006\u0004\b\b\u0010\u0004J-\u0010\u0011\u001a\u00020\u00052\u0006\u0010\u000b\u001a\u00020\n2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\f2\u0006\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J%\u0010\u0015\u001a\u00020\u00052\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\f2\u0006\u0010\u0010\u001a\u00020\u000fH\u0000¢\u0006\u0004\b\u0013\u0010\u0014J\r\u0010\u0016\u001a\u00020\u0005¢\u0006\u0004\b\u0016\u0010\u0004J)\u0010\u001a\u001a\u00020\u00052\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0017\u001a\u00020\n2\b\u0010\u0019\u001a\u0004\u0018\u00010\u0018H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u0017\u0010\u001e\u001a\u00020\u00052\u0006\u0010\u001d\u001a\u00020\u001cH\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ\u000f\u0010 \u001a\u00020\u0005H\u0016¢\u0006\u0004\b \u0010\u0004J\u000f\u0010!\u001a\u00020\u0005H\u0016¢\u0006\u0004\b!\u0010\u0004J\u000f\u0010\"\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\"\u0010\u0004J\u000f\u0010#\u001a\u00020\rH\u0016¢\u0006\u0004\b#\u0010$R\u0018\u0010&\u001a\u0004\u0018\u00010%8\u0006@\u0006X\u0087\u000e¢\u0006\u0006\n\u0004\b&\u0010'R\u0018\u0010)\u001a\u0004\u0018\u00010(8\u0006@\u0006X\u0087\u000e¢\u0006\u0006\n\u0004\b)\u0010*¨\u0006,"}, d2 = {"Lcom/disney/wdpro/dinecheckin/common/BaseDineCheckInFragment;", "Lcom/disney/wdpro/commons/f;", "Lcom/disney/wdpro/support/permissions/s;", "<init>", "()V", "", "requestPreciseLocation", "checkOrRequestLocationPermission", "showDialogSettingsWhenLocationPermissionsAreDenied$dinecheckin_release", "showDialogSettingsWhenLocationPermissionsAreDenied", "", "requestCode", "", "", "permissions", "", "grantResults", "onRequestPermissionsResult", "(I[Ljava/lang/String;[I)V", "showPermissionsDialog$dinecheckin_release", "([Ljava/lang/String;[I)V", "showPermissionsDialog", "handleLocationServicesRequired", "resultCode", "Landroid/content/Intent;", "data", "onActivityResult", "(IILandroid/content/Intent;)V", "Ljm/f;", "permission", "granted", "(Ljm/f;)V", "showLocationServicesRequiredScreen", "onPrecisedLocationEnabled", "onGeolocationValidatorDismissed", "getAnalyticsPageName", "()Ljava/lang/String;", "Lcom/disney/wdpro/analytics/k;", "analyticsHelper", "Lcom/disney/wdpro/analytics/k;", "Lcom/disney/wdpro/dinecheckin/common/copy/DineCheckInCopyProvider;", "copyProvider", "Lcom/disney/wdpro/dinecheckin/common/copy/DineCheckInCopyProvider;", "Companion", "dinecheckin_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public abstract class BaseDineCheckInFragment extends f implements s {
    public static final int LOCATION_VALIDATOR_ACTIVITY_REQUEST_CODE = 2022;
    public static final int REQUEST_CODE_LOCATION_PERMISSION = 2023;

    @Inject
    @JvmField
    @Nullable
    public k analyticsHelper;

    @Inject
    @JvmField
    @Nullable
    public DineCheckInCopyProvider copyProvider;
    public static final int $stable = 8;

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[b.values().length];
            try {
                iArr[b.PreciseLocationEnabled.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[b.Dismiss.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    private final void requestPreciseLocation() {
        DineCheckInCopyProvider dineCheckInCopyProvider = this.copyProvider;
        if (dineCheckInCopyProvider != null) {
            LocationValidatorActivity.a aVar = LocationValidatorActivity.Companion;
            Context contextRequireContext = requireContext();
            Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
            startActivityForResult(aVar.a(contextRequireContext, new LocationValidatorParams((Coordinates) null, (List) null, CollectionsKt.listOf(new ContentModel((String) null, dineCheckInCopyProvider.getPreciseLocationRequiredTitle(), dineCheckInCopyProvider.getPreciseLocationRequiredSubTitle(), dineCheckInCopyProvider.getPreciseLocationRequiredCta(), "", a.PRECISE_LOCATION, 1, (DefaultConstructorMarker) null)), 0, dineCheckInCopyProvider.getPreciseLocationRequiredHeader(), true, c.PRECISE_LOCATION, (List) null, 0, false, false, 1931, (DefaultConstructorMarker) null)), LOCATION_VALIDATOR_ACTIVITY_REQUEST_CODE);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit showDialogSettingsWhenLocationPermissionsAreDenied$lambda$0$0(Context context, DialogInterface dialogInterface, int i) {
        Intrinsics.checkNotNullParameter(dialogInterface, "<unused var>");
        com.disney.wdpro.support.util.c.a(context);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void showDialogSettingsWhenLocationPermissionsAreDenied$lambda$0$1$0(Function2 function2, DialogInterface dialogInterface, int i) {
        function2.invoke(dialogInterface, Integer.valueOf(i));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void showDialogSettingsWhenLocationPermissionsAreDenied$lambda$0$1$1(DialogInterface dialogInterface, int i) {
    }

    public final void checkOrRequestLocationPermission() {
        z.i(this, REQUEST_CODE_LOCATION_PERMISSION, this, new jm.f[]{jm.f.LOCATION});
    }

    public /* bridge */ /* synthetic */ void denied(@NotNull jm.f fVar) {
        super.denied(fVar);
    }

    public /* bridge */ /* synthetic */ void deniedPermanently(@NotNull jm.f fVar) {
        super.deniedPermanently(fVar);
    }

    @NotNull
    public String getAnalyticsPageName() {
        return "ignore";
    }

    public void granted(@NotNull jm.f permission) {
        Intrinsics.checkNotNullParameter(permission, "permission");
        super.granted(permission);
        if (permission == jm.f.LOCATION) {
            onPrecisedLocationEnabled();
        }
    }

    public final void handleLocationServicesRequired() {
        if (Build.VERSION.SDK_INT < 31) {
            showLocationServicesRequiredScreen();
        } else if (ContextExtKt.isLocationPermissionTotallyDisabled(getContext())) {
            showLocationServicesRequiredScreen();
        } else {
            requestPreciseLocation();
        }
    }

    public void onActivityResult(int requestCode, int resultCode, @Nullable Intent data) {
        super/*androidx.fragment.app.Fragment*/.onActivityResult(requestCode, resultCode, data);
        int intExtra = data != null ? data.getIntExtra("LOCATION_VALIDATION_RESULT", -1) : -1;
        if (requestCode == 2022 && resultCode == -1 && intExtra != -1) {
            int i = WhenMappings.$EnumSwitchMapping$0[b.values()[intExtra].ordinal()];
            if (i == 1) {
                onPrecisedLocationEnabled();
            } else {
                if (i != 2) {
                    return;
                }
                onGeolocationValidatorDismissed();
            }
        }
    }

    public void onGeolocationValidatorDismissed() {
    }

    public void onPrecisedLocationEnabled() {
    }

    public void onRequestPermissionsResult(int requestCode, @NotNull String[] permissions, @NotNull int[] grantResults) {
        Intrinsics.checkNotNullParameter(permissions, "permissions");
        Intrinsics.checkNotNullParameter(grantResults, "grantResults");
        super/*androidx.fragment.app.Fragment*/.onRequestPermissionsResult(requestCode, permissions, grantResults);
        if (requestCode == 2023) {
            if (Build.VERSION.SDK_INT < 31) {
                showPermissionsDialog$dinecheckin_release(permissions, grantResults);
                return;
            }
            if (ContextExtKt.isLocationPermissionTotallyDisabled(getContext())) {
                showDialogSettingsWhenLocationPermissionsAreDenied$dinecheckin_release();
            } else if (GeneralExtKt.isPreciseLocationEnabled(grantResults)) {
                onPrecisedLocationEnabled();
            } else {
                requestPreciseLocation();
            }
        }
    }

    public final void showDialogSettingsWhenLocationPermissionsAreDenied$dinecheckin_release() {
        final Context context = getContext();
        if (context != null) {
            final Function2 function2 = new Function2() { // from class: wm.a
                public final Object invoke(Object obj, Object obj2) {
                    return BaseDineCheckInFragment.showDialogSettingsWhenLocationPermissionsAreDenied$lambda$0$0(context, (DialogInterface) obj, ((Integer) obj2).intValue());
                }
            };
            androidx.appcompat.app.c.a aVar = new androidx.appcompat.app.c.a(context);
            DineCheckInCopyProvider dineCheckInCopyProvider = this.copyProvider;
            aVar.setTitle(dineCheckInCopyProvider != null ? dineCheckInCopyProvider.getLocationPermissionDeniedSettingsDialogTitle() : null);
            aVar.b(true);
            DineCheckInCopyProvider dineCheckInCopyProvider2 = this.copyProvider;
            aVar.h(dineCheckInCopyProvider2 != null ? dineCheckInCopyProvider2.getLocationPermissionDeniedSettingsDialogMessage() : null);
            DineCheckInCopyProvider dineCheckInCopyProvider3 = this.copyProvider;
            aVar.o(dineCheckInCopyProvider3 != null ? dineCheckInCopyProvider3.getLocationPermissionDeniedSettingsPositiveButton() : null, new DialogInterface.OnClickListener() { // from class: wm.b
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i) {
                    BaseDineCheckInFragment.showDialogSettingsWhenLocationPermissionsAreDenied$lambda$0$1$0(function2, dialogInterface, i);
                }
            });
            DineCheckInCopyProvider dineCheckInCopyProvider4 = this.copyProvider;
            aVar.j(dineCheckInCopyProvider4 != null ? dineCheckInCopyProvider4.getLocationPermissionDeniedSettingsNegativeButton() : null, new DialogInterface.OnClickListener() { // from class: wm.c
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i) {
                    BaseDineCheckInFragment.showDialogSettingsWhenLocationPermissionsAreDenied$lambda$0$1$1(dialogInterface, i);
                }
            });
            aVar.r();
        }
    }

    public void showLocationServicesRequiredScreen() {
    }

    public final void showPermissionsDialog$dinecheckin_release(@NotNull String[] permissions, @NotNull int[] grantResults) {
        Intrinsics.checkNotNullParameter(permissions, "permissions");
        Intrinsics.checkNotNullParameter(grantResults, "grantResults");
        k kVar = this.analyticsHelper;
        if (kVar != null) {
            r rVar = new r((Map) null, (Map) null, false, 7, (DefaultConstructorMarker) null);
            jm.f fVar = jm.f.LOCATION;
            DineCheckInCopyProvider dineCheckInCopyProvider = this.copyProvider;
            String locationPermissionDeniedTitle = dineCheckInCopyProvider != null ? dineCheckInCopyProvider.getLocationPermissionDeniedTitle() : null;
            DineCheckInCopyProvider dineCheckInCopyProvider2 = this.copyProvider;
            String locationPermissionDeniedMessage = dineCheckInCopyProvider2 != null ? dineCheckInCopyProvider2.getLocationPermissionDeniedMessage() : null;
            if (locationPermissionDeniedMessage == null) {
                locationPermissionDeniedMessage = "";
            }
            rVar.a(fVar, new p(locationPermissionDeniedTitle, locationPermissionDeniedMessage));
            z.m(this, permissions, grantResults, rVar, kVar, this);
        }
    }
}
