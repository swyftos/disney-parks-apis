package g80;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes9.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\r\b\u0007\u0018\u0000 #2\u00020\u0001:\u0001\u0019B7\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0003\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0011\u0010\u0012J'\u0010\u0019\u001a\u00020\u00172\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u00152\b\b\u0002\u0010\u0018\u001a\u00020\u0017¢\u0006\u0004\b\u0019\u0010\u001aJ\u0015\u0010\u001b\u001a\u00020\u00172\u0006\u0010\u0014\u001a\u00020\u0013¢\u0006\u0004\b\u001b\u0010\u001cR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u001dR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u001eR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u001fR\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010 R\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010!R\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\"¨\u0006$"}, d2 = {"Lg80/e;", "", "Landroid/content/Context;", "context", "Lq80/a0;", "permissionsUtil", "Lq80/m;", "locationSettings", "Lq80/b;", "bluetoothSettingsHelper", "Lq80/n;", "notificationsSettingsHelper", "Lq80/o;", "overrideSettingsHelper", "<init>", "(Landroid/content/Context;Lq80/a0;Lq80/m;Lq80/b;Lq80/n;Lq80/o;)V", "", "b", "(Landroid/content/Context;)V", "", "actionUrl", "Lwo/h;", "launcher", "", "isDeniedPermanently", "a", "(Ljava/lang/String;Lwo/h;Z)Z", "c", "(Ljava/lang/String;)Z", "Landroid/content/Context;", "Lq80/a0;", "Lq80/m;", "Lq80/b;", "Lq80/n;", "Lq80/o;", "Companion", "disney-support-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class e {
    private final wo.b bluetoothSettingsHelper;
    private final Context context;
    private final wo.m locationSettings;
    private final wo.n notificationsSettingsHelper;
    private final wo.o overrideSettingsHelper;
    private final wo.a0 permissionsUtil;
    public static final int $stable = 8;

    public e(Context context, wo.a0 a0Var, wo.m mVar, wo.b bVar, wo.n nVar, wo.o oVar) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(a0Var, "permissionsUtil");
        Intrinsics.checkNotNullParameter(mVar, "locationSettings");
        Intrinsics.checkNotNullParameter(bVar, "bluetoothSettingsHelper");
        Intrinsics.checkNotNullParameter(nVar, "notificationsSettingsHelper");
        Intrinsics.checkNotNullParameter(oVar, "overrideSettingsHelper");
        this.context = context;
        this.permissionsUtil = a0Var;
        this.locationSettings = mVar;
        this.bluetoothSettingsHelper = bVar;
        this.notificationsSettingsHelper = nVar;
        this.overrideSettingsHelper = oVar;
    }

    private final void b(Context context) {
        Intent intent = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
        intent.addFlags(268435456);
        intent.setData(Uri.fromParts("package", context.getPackageName(), null));
        context.startActivity(intent);
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public final boolean a(String actionUrl, wo.h launcher, boolean isDeniedPermanently) {
        Intrinsics.checkNotNullParameter(actionUrl, "actionUrl");
        Intrinsics.checkNotNullParameter(launcher, "launcher");
        if (isDeniedPermanently) {
            b(launcher.asContext());
            return true;
        }
        switch (actionUrl.hashCode()) {
            case -1367751899:
                if (!actionUrl.equals("camera")) {
                    return false;
                }
                this.permissionsUtil.f(launcher, wo.f.CAMERA);
                return true;
            case -989034367:
                if (!actionUrl.equals("photos")) {
                    return false;
                }
                if (Build.VERSION.SDK_INT < 33) {
                    this.permissionsUtil.f(launcher, wo.f.STORAGE);
                }
                return true;
            case 529996748:
                if (!actionUrl.equals("override")) {
                    return false;
                }
                this.overrideSettingsHelper.c();
                return true;
            case 1272354024:
                if (!actionUrl.equals("notifications")) {
                    return false;
                }
                this.notificationsSettingsHelper.c(launcher);
                return true;
            case 1370921258:
                if (!actionUrl.equals("microphone")) {
                    return false;
                }
                this.permissionsUtil.f(launcher, wo.f.MICROPHONE);
                return true;
            case 1901043637:
                if (!actionUrl.equals("location")) {
                    return false;
                }
                this.locationSettings.m(launcher);
                return true;
            case 1968882350:
                if (!actionUrl.equals("bluetooth")) {
                    return false;
                }
                this.bluetoothSettingsHelper.e(launcher);
                return true;
            default:
                return false;
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public final boolean c(String actionUrl) {
        Intrinsics.checkNotNullParameter(actionUrl, "actionUrl");
        switch (actionUrl.hashCode()) {
            case -1367751899:
                if (actionUrl.equals("camera")) {
                    return this.permissionsUtil.l(this.context, wo.f.CAMERA);
                }
                return false;
            case -989034367:
                if (actionUrl.equals("photos")) {
                    return Build.VERSION.SDK_INT >= 33 || this.permissionsUtil.l(this.context, wo.f.STORAGE);
                }
                return false;
            case 529996748:
                return actionUrl.equals("override") && this.overrideSettingsHelper.a() == null;
            case 1272354024:
                return actionUrl.equals("notifications") && this.notificationsSettingsHelper.a() == null;
            case 1370921258:
                if (actionUrl.equals("microphone")) {
                    return this.permissionsUtil.l(this.context, wo.f.MICROPHONE);
                }
                return false;
            case 1901043637:
                if (actionUrl.equals("location")) {
                    return this.locationSettings.j(this.context);
                }
                return false;
            case 1968882350:
                return actionUrl.equals("bluetooth") && this.bluetoothSettingsHelper.c() == null;
            default:
                return false;
        }
    }
}
