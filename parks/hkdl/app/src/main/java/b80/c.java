package b80;

import android.content.Context;
import javax.inject.Named;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes9.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0017\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0017¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0017¢\u0006\u0004\b\n\u0010\u000bJA\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\t2\b\b\u0001\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u0013H\u0017¢\u0006\u0004\b\u0016\u0010\u0017J)\u0010\u0019\u001a\u00020\u00182\b\b\u0001\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u0011H\u0017¢\u0006\u0004\b\u0019\u0010\u001aJ)\u0010\u001b\u001a\u00020\u00182\b\b\u0001\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u0011H\u0017¢\u0006\u0004\b\u001b\u0010\u001a¨\u0006\u001c"}, d2 = {"Lb80/c;", "", "<init>", "()V", "Landroid/content/Context;", "context", "Lcom/disney/wdpro/commons/deeplink/x;", "d", "(Landroid/content/Context;)Lcom/disney/wdpro/commons/deeplink/x;", "Lq80/a0;", "e", "()Lq80/a0;", "permissionsUtil", "Lq80/m;", "locationSettingsHelper", "Lq80/b;", "bluetoothSettingsHelper", "Lq80/n;", "notificationsSettingsHelper", "Lq80/o;", "overrideSettingsHelper", "Lg80/e;", "c", "(Landroid/content/Context;Lq80/a0;Lq80/m;Lq80/b;Lq80/n;Lq80/o;)Lg80/e;", "Ln70/g;", "a", "(Lq80/m;Lq80/b;Lq80/n;)Ln70/g;", "b", "disney-support-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public class c {
    @Named("launcherRegistration")
    public n70.g a(@Named("locationSettingsDefault") wo.m locationSettingsHelper, wo.b bluetoothSettingsHelper, wo.n notificationsSettingsHelper) {
        Intrinsics.checkNotNullParameter(locationSettingsHelper, "locationSettingsHelper");
        Intrinsics.checkNotNullParameter(bluetoothSettingsHelper, "bluetoothSettingsHelper");
        Intrinsics.checkNotNullParameter(notificationsSettingsHelper, "notificationsSettingsHelper");
        return new n70.g(locationSettingsHelper, bluetoothSettingsHelper, notificationsSettingsHelper);
    }

    @Named("")
    public n70.g b(@Named("locationSettingsOnboarding") wo.m locationSettingsHelper, wo.b bluetoothSettingsHelper, wo.n notificationsSettingsHelper) {
        Intrinsics.checkNotNullParameter(locationSettingsHelper, "locationSettingsHelper");
        Intrinsics.checkNotNullParameter(bluetoothSettingsHelper, "bluetoothSettingsHelper");
        Intrinsics.checkNotNullParameter(notificationsSettingsHelper, "notificationsSettingsHelper");
        return new n70.g(locationSettingsHelper, bluetoothSettingsHelper, notificationsSettingsHelper);
    }

    @Singleton
    public g80.e c(Context context, wo.a0 permissionsUtil, @Named("locationSettingsDefault") wo.m locationSettingsHelper, wo.b bluetoothSettingsHelper, wo.n notificationsSettingsHelper, wo.o overrideSettingsHelper) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(permissionsUtil, "permissionsUtil");
        Intrinsics.checkNotNullParameter(locationSettingsHelper, "locationSettingsHelper");
        Intrinsics.checkNotNullParameter(bluetoothSettingsHelper, "bluetoothSettingsHelper");
        Intrinsics.checkNotNullParameter(notificationsSettingsHelper, "notificationsSettingsHelper");
        Intrinsics.checkNotNullParameter(overrideSettingsHelper, "overrideSettingsHelper");
        return new g80.e(context, permissionsUtil, locationSettingsHelper, bluetoothSettingsHelper, notificationsSettingsHelper, overrideSettingsHelper);
    }

    @Singleton
    public com.disney.wdpro.commons.deeplink.x d(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return new g80.j(context).c();
    }

    @Singleton
    public wo.a0 e() {
        return new wo.a0();
    }
}
