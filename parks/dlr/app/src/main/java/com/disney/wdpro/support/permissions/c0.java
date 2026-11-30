package com.disney.wdpro.support.permissions;

import androidx.fragment.app.Fragment;
import kotlin.Deprecated;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes26.dex */
@Deprecated(message = "not supported after 7.12")
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\bg\u0018\u00002\u00020\u0001J3\u0010\n\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007H'¢\u0006\u0004\b\n\u0010\u000b¨\u0006\fÀ\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/support/permissions/c0;", "", "Landroidx/fragment/app/Fragment;", "fragment", "", "settingsRequestCode", "permissionRequestCode", "Lcom/disney/wdpro/support/permissions/s;", "permissionsListener", "", "b", "(Landroidx/fragment/app/Fragment;IILcom/disney/wdpro/support/permissions/s;)V", "disney-support-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface c0 {
    static /* synthetic */ void a(c0 c0Var, Fragment fragment, int i, int i2, s sVar, int i3, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: action");
        }
        if ((i3 & 8) != 0) {
            sVar = null;
        }
        c0Var.b(fragment, i, i2, sVar);
    }

    @Deprecated(message = "not supported after 7.12")
    void b(@NotNull Fragment fragment, int settingsRequestCode, int permissionRequestCode, @Nullable s permissionsListener);
}
