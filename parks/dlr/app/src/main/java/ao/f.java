package ao;

import com.disney.wdpro.family_and_friends_ui.util.AnalyticsConstants;
import com.google.common.collect.q1;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes35.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\u0018\u0000 \u00022\u00020\u0001:\u0001\u0003¨\u0006\u0004"}, d2 = {"Lao/f;", "", "Companion", "a", "facility-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class f {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: ao.f$a, reason: from kotlin metadata */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010&\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001b\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u0004H\u0007¢\u0006\u0004\b\u0006\u0010\u0007J\u0015\u0010\n\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lao/f$a;", "", "<init>", "()V", "", "", "a", "()Ljava/util/Map$Entry;", "", "isListView", "b", "(Z)Ljava/lang/String;", "facility-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        @NotNull
        public final Map.Entry<String, String> a() {
            Map.Entry<String, String> entryM = q1.m(AnalyticsConstants.LINK_CATEGORY, "Finder");
            Intrinsics.checkNotNullExpressionValue(entryM, "immutableEntry(...)");
            return entryM;
        }

        @NotNull
        public final String b(boolean isListView) {
            return isListView ? "List" : AnalyticsConstants.FINDER_VIEW_TYPE_MAP;
        }

        private Companion() {
        }
    }

    @JvmStatic
    @NotNull
    public static final Map.Entry<String, String> a() {
        return INSTANCE.a();
    }
}
