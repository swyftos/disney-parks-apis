package y70;

import android.content.Context;
import com.disney.wdpro.aligator.NavigationEntry;
import com.disney.wdpro.service.business.APIConstants;
import java.util.Map;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes26.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010$\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001JG\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0003\u001a\u00020\u00022\u0014\u0010\u0005\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u00042\b\u0010\u0006\u001a\u0004\u0018\u00010\u00022\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\tH&¢\u0006\u0004\b\f\u0010\rJ\u001b\u0010\u0011\u001a\u0006\u0012\u0002\b\u00030\u00102\u0006\u0010\u000f\u001a\u00020\u000eH&¢\u0006\u0004\b\u0011\u0010\u0012J\u001b\u0010\u0013\u001a\u0006\u0012\u0002\b\u00030\u00102\u0006\u0010\u000f\u001a\u00020\u000eH&¢\u0006\u0004\b\u0013\u0010\u0012¨\u0006\u0014À\u0006\u0003"}, d2 = {"Ly70/a;", "", "", "id", "", "extraData", APIConstants.JsonKeys.NAME, "Ly70/c;", "tabType", "Ly70/e;", "reservationLinkingCallBack", "", "validateLink", "(Ljava/lang/String;Ljava/util/Map;Ljava/lang/String;Ly70/c;Ly70/e;)V", "Landroid/content/Context;", "context", "Lcom/disney/wdpro/aligator/NavigationEntry;", "navigateTo", "(Landroid/content/Context;)Lcom/disney/wdpro/aligator/NavigationEntry;", "navigateToConfirmation", "disney-support-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface a {
    @NotNull
    NavigationEntry<?> navigateTo(@NotNull Context context);

    @NotNull
    NavigationEntry<?> navigateToConfirmation(@NotNull Context context);

    void validateLink(@NotNull String id, @Nullable Map<String, String> extraData, @Nullable String name, @NotNull c tabType, @NotNull e reservationLinkingCallBack);
}
