package com.disney.wdpro.support.permissions;

import com.disney.wdpro.commons.permissions.Permissions;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PermissionsManager.kt */
/* JADX INFO: loaded from: aulani-dex\classes5.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016J\u0010\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016J\u0010\u0010\u0007\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/support/permissions/PermissionsListener;", "", "denied", "", "permission", "Lcom/disney/wdpro/commons/permissions/Permissions;", "deniedPermanently", "granted", "disney-support-lib_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public interface PermissionsListener {

    /* JADX INFO: compiled from: PermissionsManager.kt */
    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    public static final class DefaultImpls {
        public static void denied(PermissionsListener permissionsListener, Permissions permissions) {
            Intrinsics.checkNotNullParameter(permissions, "permission");
        }

        public static void deniedPermanently(PermissionsListener permissionsListener, Permissions permissions) {
            Intrinsics.checkNotNullParameter(permissions, "permission");
        }

        public static void granted(PermissionsListener permissionsListener, Permissions permissions) {
            Intrinsics.checkNotNullParameter(permissions, "permission");
        }
    }

    void denied(Permissions permission);

    void deniedPermanently(Permissions permission);

    void granted(Permissions permission);
}
