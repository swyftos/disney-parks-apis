package wo;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.bluetooth.BluetoothAdapter;
import android.content.Context;
import android.content.Intent;
import android.location.LocationManager;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.m0;
import androidx.lifecycle.r0;
import com.google.android.gms.location.LocationSettingsResponse;
import com.google.android.gms.tasks.Task;
import javax.inject.Inject;
import javax.inject.Singleton;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes9.dex */
@Singleton
@Metadata(d1 = {"\u0000\u0080\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u0000 82\u00020\u0001:\u0001$B\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\u001d\u0010\r\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\r\u0010\u000eJ1\u0010\u0014\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\u00102\b\u0010\u0013\u001a\u0004\u0018\u00010\u00122\u0006\u0010\u0007\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\u0014\u0010\u0015J1\u0010\u0017\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u00162\u0006\u0010\u0011\u001a\u00020\u00102\b\u0010\u0013\u001a\u0004\u0018\u00010\u00122\u0006\u0010\u0007\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\u0017\u0010\u0018J'\u0010\u001e\u001a\u00020\u001c2\u0006\u0010\u001a\u001a\u00020\u00192\u0010\b\u0002\u0010\u001d\u001a\n\u0012\u0004\u0012\u00020\u001c\u0018\u00010\u001b¢\u0006\u0004\b\u001e\u0010\u001fJ1\u0010$\u001a\u00020\u001c2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010 \u001a\u00020\u00102\u0006\u0010\"\u001a\u00020!2\b\b\u0002\u0010#\u001a\u00020\bH\u0007¢\u0006\u0004\b$\u0010%J\u001b\u0010(\u001a\b\u0012\u0004\u0012\u00020'0&2\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b(\u0010)J\u0015\u0010*\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b*\u0010+J\u0013\u0010-\u001a\b\u0012\u0004\u0012\u00020\b0,¢\u0006\u0004\b-\u0010.J\r\u0010/\u001a\u00020\u001c¢\u0006\u0004\b/\u0010\u0003J\u000f\u00100\u001a\u00020\bH\u0007¢\u0006\u0004\b0\u00101J\u0017\u00103\u001a\u00020\u001c2\u0006\u0010\u001a\u001a\u000202H\u0007¢\u0006\u0004\b3\u00104R\u001a\u00106\u001a\b\u0012\u0004\u0012\u00020\b058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b6\u00107¨\u00069"}, d2 = {"Lq80/a0;", "", "<init>", "()V", "Landroid/content/Context;", "context", "Lwo/f;", "permissions", "", "l", "(Landroid/content/Context;Lwo/f;)Z", "Lwo/h;", "target", "f", "(Lwo/h;Lwo/f;)Z", "Landroid/app/Activity;", "", "requestCode", "Lq80/s;", "permissionsListener", "d", "(Landroid/app/Activity;ILq80/s;Lwo/f;)Z", "Landroidx/fragment/app/Fragment;", "e", "(Landroidx/fragment/app/Fragment;ILq80/s;Lwo/f;)Z", "Lq80/l;", "launcher", "Lkotlin/Function0;", "", "onSuccess", "b", "(Lq80/l;Lkotlin/jvm/functions/Function0;)V", "settingsRequestCode", "Lq80/c;", "response", "isAlwaysShow", "a", "(Landroid/content/Context;ILq80/c;Z)V", "Lcom/google/android/gms/tasks/Task;", "Lcom/google/android/gms/location/LocationSettingsResponse;", "h", "(Landroid/content/Context;)Lcom/google/android/gms/tasks/Task;", "k", "(Landroid/content/Context;)Z", "Landroidx/lifecycle/m0;", "i", "()Landroidx/lifecycle/m0;", "m", "j", "()Z", "Lq80/a;", "g", "(Lq80/a;)V", "Landroidx/lifecycle/r0;", "hasLocation", "Landroidx/lifecycle/r0;", "Companion", "disney-support-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class a0 {
    private final r0<Boolean> hasLocation = new r0<>();
    public static final int $stable = 8;

    @Inject
    public a0() {
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void c(a0 a0Var, l lVar, Function0 function0, int i, Object obj) {
        if ((i & 2) != 0) {
            function0 = null;
        }
        a0Var.b(lVar, function0);
    }

    @Deprecated(message = "Not supported after 7.12. Use checkOrEnableLocationService(ResultLauncher, onSuccess: () -> Unit) instead")
    public final void a(Context context, int settingsRequestCode, c response, boolean isAlwaysShow) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(response, "response");
        g.e(context, Integer.valueOf(settingsRequestCode), response, isAlwaysShow);
    }

    public final void b(l launcher, Function0<Unit> onSuccess) {
        Intrinsics.checkNotNullParameter(launcher, "launcher");
        new k().e(launcher, onSuccess);
    }

    @Deprecated(message = "Not supported after 7.12. Please use checkOrRequestPermission(ResultLauncher, Permissions) instead")
    public final boolean d(Activity target, int requestCode, s permissionsListener, f permissions) {
        Intrinsics.checkNotNullParameter(target, "target");
        Intrinsics.checkNotNullParameter(permissions, "permissions");
        return C0144z.h(target, requestCode, permissionsListener, permissions);
    }

    @Deprecated(message = "Not supported after 7.12. Please use checkOrRequestPermission(ResultLauncher, Permissions) instead")
    public final boolean e(Fragment target, int requestCode, s permissionsListener, f permissions) {
        Intrinsics.checkNotNullParameter(target, "target");
        Intrinsics.checkNotNullParameter(permissions, "permissions");
        return C0144z.i(target, requestCode, permissionsListener, permissions);
    }

    public final boolean f(h target, f permissions) {
        Intrinsics.checkNotNullParameter(target, "target");
        Intrinsics.checkNotNullParameter(permissions, "permissions");
        return C0144z.j(target, permissions);
    }

    @SuppressLint({"MissingPermission"})
    public final void g(a launcher) {
        Intrinsics.checkNotNullParameter(launcher, "launcher");
        launcher.b2().a(new Intent("android.bluetooth.adapter.action.REQUEST_ENABLE"));
    }

    public final Task<LocationSettingsResponse> h(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return new k().d(context);
    }

    public final m0<Boolean> i() {
        return this.hasLocation;
    }

    @SuppressLint({"MissingPermission"})
    public final boolean j() {
        BluetoothAdapter defaultAdapter = BluetoothAdapter.getDefaultAdapter();
        return defaultAdapter != null && defaultAdapter.isEnabled();
    }

    public final boolean k(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        Object systemService = context.getSystemService("location");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.location.LocationManager");
        return ((LocationManager) systemService).isProviderEnabled("gps");
    }

    public final boolean l(Context context, f permissions) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(permissions, "permissions");
        return g.c(context, permissions);
    }

    public final void m() {
        this.hasLocation.setValue(Boolean.TRUE);
    }
}
