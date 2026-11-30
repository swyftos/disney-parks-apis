package kr;

import kotlin.Metadata;
import ms.HawkeyeRawAlertContent;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes33.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0013\u0010\u0002\u001a\u00020\u0001*\u0004\u0018\u00010\u0000¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lms/h;", "Lkr/a;", "a", "(Lms/h;)Lkr/a;", "hawkeye-cms_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
public final class b {
    @NotNull
    public static final HawkeyeAlertDialogScreenContent a(@Nullable HawkeyeRawAlertContent hawkeyeRawAlertContent) {
        if (hawkeyeRawAlertContent == null) {
            return new HawkeyeAlertDialogScreenContent("", "", "", "");
        }
        String title = hawkeyeRawAlertContent.getTitle();
        if (title == null) {
            title = "";
        }
        String message = hawkeyeRawAlertContent.getMessage();
        if (message == null) {
            message = "";
        }
        String primary = hawkeyeRawAlertContent.getPrimary();
        if (primary == null) {
            primary = "";
        }
        String secondary = hawkeyeRawAlertContent.getSecondary();
        return new HawkeyeAlertDialogScreenContent(title, message, primary, secondary != null ? secondary : "");
    }
}
