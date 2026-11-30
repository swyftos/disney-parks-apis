package com.disney.wdpro.support.di;

import android.content.Context;
import javax.inject.Named;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes26.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0017\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0017¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0017¢\u0006\u0004\b\n\u0010\u000bJA\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\t2\b\b\u0001\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u0013H\u0017¢\u0006\u0004\b\u0016\u0010\u0017J)\u0010\u0019\u001a\u00020\u00182\b\b\u0001\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u0011H\u0017¢\u0006\u0004\b\u0019\u0010\u001aJ)\u0010\u001b\u001a\u00020\u00182\b\b\u0001\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u0011H\u0017¢\u0006\u0004\b\u001b\u0010\u001a¨\u0006\u001c"}, d2 = {"Lcom/disney/wdpro/support/di/c;", "", "<init>", "()V", "Landroid/content/Context;", "context", "Lcom/disney/wdpro/commons/deeplink/a0;", "d", "(Landroid/content/Context;)Lcom/disney/wdpro/commons/deeplink/a0;", "Lcom/disney/wdpro/support/permissions/a0;", "e", "()Lcom/disney/wdpro/support/permissions/a0;", "permissionsUtil", "Lcom/disney/wdpro/support/permissions/m;", "locationSettingsHelper", "Lcom/disney/wdpro/support/permissions/b;", "bluetoothSettingsHelper", "Lcom/disney/wdpro/support/permissions/n;", "notificationsSettingsHelper", "Lcom/disney/wdpro/support/permissions/o;", "overrideSettingsHelper", "Lcom/disney/wdpro/support/ftue/e;", "c", "(Landroid/content/Context;Lcom/disney/wdpro/support/permissions/a0;Lcom/disney/wdpro/support/permissions/m;Lcom/disney/wdpro/support/permissions/b;Lcom/disney/wdpro/support/permissions/n;Lcom/disney/wdpro/support/permissions/o;)Lcom/disney/wdpro/support/ftue/e;", "Lk70/g;", "a", "(Lcom/disney/wdpro/support/permissions/m;Lcom/disney/wdpro/support/permissions/b;Lcom/disney/wdpro/support/permissions/n;)Lk70/g;", "b", "disney-support-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public class c {
    public static final int $stable = 0;

    @Named("launcherRegistration")
    @NotNull
    public k70.g a(@Named("locationSettingsDefault") @NotNull com.disney.wdpro.support.permissions.m locationSettingsHelper, @NotNull com.disney.wdpro.support.permissions.b bluetoothSettingsHelper, @NotNull com.disney.wdpro.support.permissions.n notificationsSettingsHelper) {
        Intrinsics.checkNotNullParameter(locationSettingsHelper, "locationSettingsHelper");
        Intrinsics.checkNotNullParameter(bluetoothSettingsHelper, "bluetoothSettingsHelper");
        Intrinsics.checkNotNullParameter(notificationsSettingsHelper, "notificationsSettingsHelper");
        return new k70.g(locationSettingsHelper, bluetoothSettingsHelper, notificationsSettingsHelper);
    }

    @Named("")
    @NotNull
    public k70.g b(@Named("locationSettingsOnboarding") @NotNull com.disney.wdpro.support.permissions.m locationSettingsHelper, @NotNull com.disney.wdpro.support.permissions.b bluetoothSettingsHelper, @NotNull com.disney.wdpro.support.permissions.n notificationsSettingsHelper) {
        Intrinsics.checkNotNullParameter(locationSettingsHelper, "locationSettingsHelper");
        Intrinsics.checkNotNullParameter(bluetoothSettingsHelper, "bluetoothSettingsHelper");
        Intrinsics.checkNotNullParameter(notificationsSettingsHelper, "notificationsSettingsHelper");
        return new k70.g(locationSettingsHelper, bluetoothSettingsHelper, notificationsSettingsHelper);
    }

    @Singleton
    @NotNull
    public com.disney.wdpro.support.ftue.e c(@NotNull Context context, @NotNull com.disney.wdpro.support.permissions.a0 permissionsUtil, @Named("locationSettingsDefault") @NotNull com.disney.wdpro.support.permissions.m locationSettingsHelper, @NotNull com.disney.wdpro.support.permissions.b bluetoothSettingsHelper, @NotNull com.disney.wdpro.support.permissions.n notificationsSettingsHelper, @NotNull com.disney.wdpro.support.permissions.o overrideSettingsHelper) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(permissionsUtil, "permissionsUtil");
        Intrinsics.checkNotNullParameter(locationSettingsHelper, "locationSettingsHelper");
        Intrinsics.checkNotNullParameter(bluetoothSettingsHelper, "bluetoothSettingsHelper");
        Intrinsics.checkNotNullParameter(notificationsSettingsHelper, "notificationsSettingsHelper");
        Intrinsics.checkNotNullParameter(overrideSettingsHelper, "overrideSettingsHelper");
        return new com.disney.wdpro.support.ftue.e(context, permissionsUtil, locationSettingsHelper, bluetoothSettingsHelper, notificationsSettingsHelper, overrideSettingsHelper);
    }

    @Singleton
    @NotNull
    public com.disney.wdpro.commons.deeplink.a0 d(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return new com.disney.wdpro.support.ftue.j(context).c();
    }

    @Singleton
    @NotNull
    public com.disney.wdpro.support.permissions.a0 e() {
        return new com.disney.wdpro.support.permissions.a0();
    }
}
