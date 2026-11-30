package com.disney.wdpro.park.dashboard.module.onboarding.client;

import com.disney.wdpro.support.dashboard.module.onboarding.ClientCardSource;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes21.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0018\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\u0006H\u0096@¢\u0006\u0004\b\u000b\u0010\fR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\r¨\u0006\u000e"}, d2 = {"Lcom/disney/wdpro/park/dashboard/module/onboarding/client/a;", "Lcom/disney/wdpro/support/dashboard/module/onboarding/ClientCardSource;", "Lcom/disney/wdpro/support/permissions/b;", "bluetoothSettingsHelper", "<init>", "(Lcom/disney/wdpro/support/permissions/b;)V", "", "a", "()Z", com.disney.wdpro.park.analytics.a.ON_PROPERTY, "Lcom/disney/wdpro/support/dashboard/module/onboarding/ClientCardSource$EnrollmentStatus;", "fetchStatus", "(ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/disney/wdpro/support/permissions/b;", "park-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class a implements ClientCardSource {
    public static final int $stable = com.disney.wdpro.support.permissions.b.$stable;

    @NotNull
    private final com.disney.wdpro.support.permissions.b bluetoothSettingsHelper;

    @Inject
    public a(@NotNull com.disney.wdpro.support.permissions.b bVar) {
        Intrinsics.checkNotNullParameter(bVar, "bluetoothSettingsHelper");
        this.bluetoothSettingsHelper = bVar;
    }

    private final boolean a() {
        return this.bluetoothSettingsHelper.c() == null;
    }

    @Nullable
    public Object fetchStatus(boolean z, @NotNull Continuation<? super ClientCardSource.EnrollmentStatus> continuation) {
        if (z) {
            return a() ? ClientCardSource.EnrollmentStatus.COMPLETED : ClientCardSource.EnrollmentStatus.INCOMPLETE;
        }
        return ClientCardSource.EnrollmentStatus.DISABLED;
    }
}
