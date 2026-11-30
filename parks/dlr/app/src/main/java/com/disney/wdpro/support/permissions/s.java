package com.disney.wdpro.support.permissions;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes26.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\bf\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0007\u0010\u0006J\u0017\u0010\b\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\b\u0010\u0006¨\u0006\tÀ\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/support/permissions/s;", "", "Ljm/f;", "permission", "", "denied", "(Ljm/f;)V", "granted", "deniedPermanently", "disney-support-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface s {
    default void denied(@NotNull jm.f permission) {
        Intrinsics.checkNotNullParameter(permission, "permission");
    }

    default void deniedPermanently(@NotNull jm.f permission) {
        Intrinsics.checkNotNullParameter(permission, "permission");
    }

    default void granted(@NotNull jm.f permission) {
        Intrinsics.checkNotNullParameter(permission, "permission");
    }
}
