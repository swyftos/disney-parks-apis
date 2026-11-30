package com.disney.wdpro.support.permissions;

import kotlin.Metadata;

/* JADX INFO: compiled from: PermissionsManager.kt */
/* JADX INFO: loaded from: aulani-dex\classes5.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H\u0016J\b\u0010\u0004\u001a\u00020\u0003H\u0016¨\u0006\u0005"}, d2 = {"Lcom/disney/wdpro/support/permissions/PermissionsDialogActions;", "", "negativeAction", "", "positiveAction", "disney-support-lib_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public interface PermissionsDialogActions {

    /* JADX INFO: compiled from: PermissionsManager.kt */
    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    public static final class DefaultImpls {
        public static void negativeAction(PermissionsDialogActions permissionsDialogActions) {
        }

        public static void positiveAction(PermissionsDialogActions permissionsDialogActions) {
        }
    }

    void negativeAction();

    void positiveAction();
}
