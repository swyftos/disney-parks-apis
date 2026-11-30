package dp;

import com.disney.wdpro.analytics.k;
import com.disney.wdpro.friendsservices.utils.Constants;
import java.util.HashMap;
import java.util.Map;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import org.apache.tika.utils.StringUtils;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010$\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0013\b\u0007\u0018\u0000 +2\u00020\u0001:\u0001\u000eB\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\f\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\f\u0010\nJ\u0017\u0010\u000e\u001a\u00020\b2\u0006\u0010\r\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u000e\u0010\nJ\u001f\u0010\u0010\u001a\u00020\b2\u0006\u0010\u000f\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0010\u0010\u0011J?\u0010\u0016\u001a\u001e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\b0\u0014j\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\b`\u00152\u0012\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\b0\u0012H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J+\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u0018\u001a\u00020\b2\u0012\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\b0\u0012H\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ+\u0010\u001d\u001a\u00020\u00192\u0006\u0010\u001c\u001a\u00020\b2\u0012\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\b0\u0012H\u0002¢\u0006\u0004\b\u001d\u0010\u001bJI\u0010\u001e\u001a\u00020\u00192\u0006\u0010\u001c\u001a\u00020\b2\u0012\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\b0\u00122\u0006\u0010\u000f\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u001e\u0010\u001fJ)\u0010 \u001a\u00020\u00192\u0006\u0010\u0018\u001a\u00020\b2\u0012\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\b0\u0012¢\u0006\u0004\b \u0010\u001bJ)\u0010!\u001a\u00020\u00192\u0006\u0010\u001c\u001a\u00020\b2\u0012\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\b0\u0012¢\u0006\u0004\b!\u0010\u001bJ)\u0010\"\u001a\u00020\u00192\u0006\u0010\u001c\u001a\u00020\b2\u0012\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\b0\u0012¢\u0006\u0004\b\"\u0010\u001bJ)\u0010#\u001a\u00020\u00192\u0006\u0010\u001c\u001a\u00020\b2\u0012\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\b0\u0012¢\u0006\u0004\b#\u0010\u001bJ)\u0010$\u001a\u00020\u00192\u0006\u0010\u001c\u001a\u00020\b2\u0012\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\b0\u0012¢\u0006\u0004\b$\u0010\u001bJ1\u0010&\u001a\u00020\u00192\u0006\u0010\u0018\u001a\u00020\b2\u0012\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\b0\u00122\u0006\u0010%\u001a\u00020\b¢\u0006\u0004\b&\u0010'R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010(\u001a\u0004\b)\u0010*¨\u0006,"}, d2 = {"Ldp/a;", StringUtils.EMPTY, "Lcom/disney/wdpro/analytics/k;", "analyticsHelper", "<init>", "(Lcom/disney/wdpro/analytics/k;)V", StringUtils.EMPTY, "pushNotificationsEnabled", StringUtils.EMPTY, "e", "(Z)Ljava/lang/String;", "preciseLocationEnabled", "c", "coarseLocationEnabled", "a", "backgroundLocationEnabled", "b", "(ZZ)Ljava/lang/String;", StringUtils.EMPTY, "data", "Ljava/util/HashMap;", "Lkotlin/collections/HashMap;", "d", "(Ljava/util/Map;)Ljava/util/HashMap;", "state", StringUtils.EMPTY, "m", "(Ljava/lang/String;Ljava/util/Map;)V", "action", "f", "k", "(Ljava/lang/String;Ljava/util/Map;ZZZZ)V", "l", "i", "h", "g", "j", "alertMessage", "n", "(Ljava/lang/String;Ljava/util/Map;Ljava/lang/String;)V", "Lcom/disney/wdpro/analytics/k;", "getAnalyticsHelper", "()Lcom/disney/wdpro/analytics/k;", "Companion", "android-fnb-commons_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class a {

    @NotNull
    private final k analyticsHelper;
    public static final int $stable = 8;

    @Nullable
    private static final String TAG = Reflection.getOrCreateKotlinClass(a.class).getSimpleName();

    @Inject
    public a(@NotNull k kVar) {
        Intrinsics.checkNotNullParameter(kVar, "analyticsHelper");
        this.analyticsHelper = kVar;
    }

    private final String a(boolean coarseLocationEnabled) {
        return coarseLocationEnabled ? "Location ON" : "Location OFF";
    }

    private final String b(boolean backgroundLocationEnabled, boolean coarseLocationEnabled) {
        if (backgroundLocationEnabled && coarseLocationEnabled) {
            return "Always";
        }
        return coarseLocationEnabled ? "While in use" : "Never";
    }

    private final String c(boolean preciseLocationEnabled) {
        return preciseLocationEnabled ? "Precise" : "General";
    }

    private final HashMap<String, String> d(Map<String, String> data) {
        HashMap<String, String> map = new HashMap<>();
        map.putAll(data);
        return map;
    }

    private final String e(boolean pushNotificationsEnabled) {
        return pushNotificationsEnabled ? Constants.START_ITEM_VALUE : "1";
    }

    private final void f(String action, Map<String, String> data) {
        this.analyticsHelper.b(action, data);
    }

    private final void m(String state, Map<String, String> data) {
        this.analyticsHelper.d(state, TAG, data);
    }

    public final void g(@NotNull String action, @NotNull Map<String, String> data) {
        Intrinsics.checkNotNullParameter(action, "action");
        Intrinsics.checkNotNullParameter(data, "data");
        HashMap<String, String> mapD = d(data);
        mapD.put("permission.state", "LocationServicesPrompt");
        f(action, mapD);
    }

    public final void h(@NotNull String action, @NotNull Map<String, String> data) {
        Intrinsics.checkNotNullParameter(action, "action");
        Intrinsics.checkNotNullParameter(data, "data");
        HashMap<String, String> mapD = d(data);
        mapD.put("permission.state", "LocationServicesPrompt");
        f(action, mapD);
    }

    public final void i(@NotNull String action, @NotNull Map<String, String> data) {
        Intrinsics.checkNotNullParameter(action, "action");
        Intrinsics.checkNotNullParameter(data, "data");
        HashMap<String, String> mapD = d(data);
        mapD.put("page.detailname", "Location Reminder");
        mapD.put("permission.state", "LocationServicesPrompt");
        f(action, mapD);
    }

    public final void j(@NotNull String action, @NotNull Map<String, String> data) {
        Intrinsics.checkNotNullParameter(action, "action");
        Intrinsics.checkNotNullParameter(data, "data");
        HashMap<String, String> mapD = d(data);
        mapD.put("page.detailname", "Location Reminder");
        mapD.put("permission.state", "LocationServicesPrompt");
        f(action, mapD);
    }

    public final void k(@NotNull String action, @NotNull Map<String, String> data, boolean backgroundLocationEnabled, boolean coarseLocationEnabled, boolean preciseLocationEnabled, boolean pushNotificationsEnabled) {
        Intrinsics.checkNotNullParameter(action, "action");
        Intrinsics.checkNotNullParameter(data, "data");
        HashMap<String, String> mapD = d(data);
        mapD.put("location.info", b(backgroundLocationEnabled, coarseLocationEnabled));
        mapD.put("optin", e(pushNotificationsEnabled));
        mapD.put("location.device", a(coarseLocationEnabled));
        mapD.put("location.precise", c(preciseLocationEnabled));
        f(action, mapD);
    }

    public final void l(@NotNull String state, @NotNull Map<String, String> data) {
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(data, "data");
        HashMap<String, String> mapD = d(data);
        mapD.put("permission.state", "LocationServicesPrompt");
        m(state, mapD);
    }

    public final void n(@NotNull String state, @NotNull Map<String, String> data, @NotNull String alertMessage) {
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(alertMessage, "alertMessage");
        HashMap<String, String> mapD = d(data);
        mapD.put("alert.message", alertMessage);
        m(state, mapD);
    }
}
