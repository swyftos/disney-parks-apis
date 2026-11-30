package wq;

import kotlin.Metadata;
import org.apache.tika.utils.StringUtils;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import yr.HawkeyeRawAlertContent;

/* JADX INFO: loaded from: dlr-dex\classes3.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0013\u0010\u0002\u001a\u00020\u0001*\u0004\u0018\u00010\u0000¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lyr/h;", "Lwq/a;", "a", "(Lyr/h;)Lwq/a;", "hawkeye-cms_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
public final class b {
    @NotNull
    public static final HawkeyeAlertDialogScreenContent a(@Nullable HawkeyeRawAlertContent hawkeyeRawAlertContent) {
        String str = StringUtils.EMPTY;
        if (hawkeyeRawAlertContent == null) {
            return new HawkeyeAlertDialogScreenContent(StringUtils.EMPTY, StringUtils.EMPTY, StringUtils.EMPTY, StringUtils.EMPTY);
        }
        String title = hawkeyeRawAlertContent.getTitle();
        if (title == null) {
            title = StringUtils.EMPTY;
        }
        String message = hawkeyeRawAlertContent.getMessage();
        if (message == null) {
            message = StringUtils.EMPTY;
        }
        String primary = hawkeyeRawAlertContent.getPrimary();
        if (primary == null) {
            primary = StringUtils.EMPTY;
        }
        String secondary = hawkeyeRawAlertContent.getSecondary();
        if (secondary != null) {
            str = secondary;
        }
        return new HawkeyeAlertDialogScreenContent(title, message, primary, str);
    }
}
