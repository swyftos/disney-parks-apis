package zi;

import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.SetsKt;
import kotlin.jvm.JvmName;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\u001a\u001b\u0010\u0004\u001a\u00020\u0003*\u0004\u0018\u00010\u00002\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lpi/a;", ResidentOffersDataFactory.EMPTY_STRING, "featureFlagName", ResidentOffersDataFactory.EMPTY_STRING, "a", "(Lpi/a;Ljava/lang/String;)Z", "core_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
@JvmName(name = "ConfigurationExtensions")
public final class c {
    public static final boolean a(pi.a aVar, String str) {
        Intrinsics.checkNotNullParameter(str, "featureFlagName");
        if (aVar == null) {
            return false;
        }
        if (!aVar.getPreferencesStore().b(dj.c.DEVELOPER_OVERRIDE_FEATURE_FLAGS_ENABLED, false)) {
            return aVar.getConfiguration().d(str);
        }
        Set<String> setG = aVar.getPreferencesStore().g(dj.c.DEVELOPER_OVERRIDE_FEATURE_FLAGS_STATES, SetsKt.emptySet());
        if (setG == null) {
            setG = SetsKt.emptySet();
        }
        return setG.contains(str);
    }
}
