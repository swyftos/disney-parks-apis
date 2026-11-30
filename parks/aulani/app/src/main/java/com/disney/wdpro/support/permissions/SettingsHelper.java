package com.disney.wdpro.support.permissions;

import android.app.Activity;
import android.content.Context;
import androidx.fragment.app.Fragment;
import com.disney.wdpro.support.util.AnalyticsConstants;
import kotlin.Deprecated;
import kotlin.Metadata;

/* JADX INFO: compiled from: SettingsHelper.kt */
/* JADX INFO: loaded from: aulani-dex\classes5.dex */
@Deprecated(message = "not supported after 7.12")
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\bg\u0018\u00002\u00020\u0001J,\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u00072\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\nH'J,\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u00072\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\nH'J\u0010\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0010H'¨\u0006\u0011"}, d2 = {"Lcom/disney/wdpro/support/permissions/SettingsHelper;", "", AnalyticsConstants.ACTION, "", "activity", "Landroid/app/Activity;", "settingsRequestCode", "", "permissionRequestCode", "permissionsListener", "Lcom/disney/wdpro/support/permissions/PermissionsListener;", "fragment", "Landroidx/fragment/app/Fragment;", "hasServiceAndPermission", "", "context", "Landroid/content/Context;", "disney-support-lib_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public interface SettingsHelper {
    @Deprecated(message = "not supported after 7.12")
    void action(Activity activity, int settingsRequestCode, int permissionRequestCode, PermissionsListener permissionsListener);

    @Deprecated(message = "not supported after 7.12")
    void action(Fragment fragment, int settingsRequestCode, int permissionRequestCode, PermissionsListener permissionsListener);

    @Deprecated(message = "not supported after 7.12")
    boolean hasServiceAndPermission(Context context);

    /* JADX INFO: compiled from: SettingsHelper.kt */
    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    public static final class DefaultImpls {
        public static /* synthetic */ void action$default(SettingsHelper settingsHelper, Fragment fragment, int i, int i2, PermissionsListener permissionsListener, int i3, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: action");
            }
            if ((i3 & 8) != 0) {
                permissionsListener = null;
            }
            settingsHelper.action(fragment, i, i2, permissionsListener);
        }

        public static /* synthetic */ void action$default(SettingsHelper settingsHelper, Activity activity, int i, int i2, PermissionsListener permissionsListener, int i3, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: action");
            }
            if ((i3 & 8) != 0) {
                permissionsListener = null;
            }
            settingsHelper.action(activity, i, i2, permissionsListener);
        }
    }
}
