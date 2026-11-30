package zu;

import com.disney.wdpro.ma.assets.adapter.MAAssetDocument;
import com.disney.wdpro.ma.support.core.serialization.MASealedClassTypeAdapter;
import com.disney.wdpro.ma.support.couchbase.dynamicdata.MagicAccessDynamicDataChangeListener;
import com.disney.wdpro.ma.support.couchbase.dynamicdata.MagicAccessDynamicDataChangeNotifier;
import com.disney.wdpro.ma.support.couchbase.dynamicdata.MagicAccessLocalizedDynamicDataDAO;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import java.util.Set;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.collections.SetsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes31.dex */
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010#\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0001¢\u0006\u0004\b\u0005\u0010\u0006JS\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00110\u00132\b\b\u0001\u0010\b\u001a\u00020\u00072\b\b\u0001\u0010\n\u001a\u00020\t2\b\b\u0001\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\r2\b\b\u0001\u0010\u000f\u001a\u00020\u00042\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\u0010H\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0016\u001a\u00020\u0004H\u0001¢\u0006\u0004\b\u0016\u0010\u0006JS\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00170\u00132\b\b\u0001\u0010\b\u001a\u00020\u00072\b\b\u0001\u0010\n\u001a\u00020\t2\b\b\u0001\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\r2\b\b\u0001\u0010\u000f\u001a\u00020\u00042\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00170\u0010H\u0001¢\u0006\u0004\b\u0018\u0010\u0015J\u0015\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00170\u0010H\u0007¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u001b\u001a\u00020\u000bH\u0007¢\u0006\u0004\b\u001b\u0010\u001cJ)\u0010 \u001a\b\u0012\u0004\u0012\u00020\u00110\u00102\u0012\u0010\u001f\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00110\u001e0\u001dH\u0001¢\u0006\u0004\b \u0010!¨\u0006\""}, d2 = {"Lzu/n;", "", "<init>", "()V", "", "b", "()Ljava/lang/String;", "Lcom/disney/wdpro/dash/couchbase/w;", "database", "Lcom/disney/wdpro/dash/couchbase/i;", "channel", "Lcom/google/gson/Gson;", "gson", "Lcom/disney/wdpro/analytics/o;", "crashHelper", "documentSlug", "Lcom/disney/wdpro/ma/support/couchbase/dynamicdata/MagicAccessDynamicDataChangeNotifier;", "Lyr/l;", "documentChangeNotifier", "Lcom/disney/wdpro/ma/support/couchbase/dynamicdata/MagicAccessLocalizedDynamicDataDAO;", "e", "(Lcom/disney/wdpro/dash/couchbase/w;Lcom/disney/wdpro/dash/couchbase/i;Lcom/google/gson/Gson;Lcom/disney/wdpro/analytics/o;Ljava/lang/String;Lcom/disney/wdpro/ma/support/couchbase/dynamicdata/MagicAccessDynamicDataChangeNotifier;)Lcom/disney/wdpro/ma/support/couchbase/dynamicdata/MagicAccessLocalizedDynamicDataDAO;", "g", "Las/a;", "f", "a", "()Lcom/disney/wdpro/ma/support/couchbase/dynamicdata/MagicAccessDynamicDataChangeNotifier;", "d", "()Lcom/google/gson/Gson;", "", "Lcom/disney/wdpro/ma/support/couchbase/dynamicdata/MagicAccessDynamicDataChangeListener;", "listenersSet", "c", "(Ljava/util/Set;)Lcom/disney/wdpro/ma/support/couchbase/dynamicdata/MagicAccessDynamicDataChangeNotifier;", "hawkeye-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class n {
    public static final int $stable = 0;

    @Metadata(d1 = {"\u0000\u000f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"zu/n$a", "Lcom/disney/wdpro/ma/support/couchbase/dynamicdata/MagicAccessDynamicDataChangeNotifier;", "Las/a;", "hawkeye-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class a extends MagicAccessDynamicDataChangeNotifier<as.a> {
        a(Set<? extends MagicAccessDynamicDataChangeListener<as.a>> set) {
            super(set);
        }
    }

    @Metadata(d1 = {"\u0000\u000f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"zu/n$b", "Lcom/disney/wdpro/ma/support/couchbase/dynamicdata/MagicAccessDynamicDataChangeNotifier;", "Lyr/l;", "hawkeye-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class b extends MagicAccessDynamicDataChangeNotifier<yr.l> {
        b(Set<MagicAccessDynamicDataChangeListener<yr.l>> set) {
            super(set);
        }
    }

    @Singleton
    @NotNull
    public final MagicAccessDynamicDataChangeNotifier<as.a> a() {
        return new a(SetsKt.emptySet());
    }

    @Singleton
    @NotNull
    public final String b() {
        return "hawkeye-android";
    }

    @Singleton
    @NotNull
    public final MagicAccessDynamicDataChangeNotifier<yr.l> c(@NotNull Set<MagicAccessDynamicDataChangeListener<yr.l>> listenersSet) {
        Intrinsics.checkNotNullParameter(listenersSet, "listenersSet");
        return new b(listenersSet);
    }

    @Singleton
    @NotNull
    public final Gson d() {
        Gson gsonCreate = new GsonBuilder().registerTypeAdapter(MAAssetDocument.MACouchbaseAsset.class, new MASealedClassTypeAdapter("type", Reflection.getOrCreateKotlinClass(MAAssetDocument.MACouchbaseAsset.class))).create();
        Intrinsics.checkNotNullExpressionValue(gsonCreate, "create(...)");
        return gsonCreate;
    }

    @Singleton
    @NotNull
    public final MagicAccessLocalizedDynamicDataDAO<yr.l> e(@NotNull com.disney.wdpro.dash.couchbase.w database, @NotNull com.disney.wdpro.dash.couchbase.i channel, @NotNull Gson gson, @NotNull com.disney.wdpro.analytics.o crashHelper, @NotNull String documentSlug, @NotNull MagicAccessDynamicDataChangeNotifier<yr.l> documentChangeNotifier) {
        Intrinsics.checkNotNullParameter(database, "database");
        Intrinsics.checkNotNullParameter(channel, "channel");
        Intrinsics.checkNotNullParameter(gson, "gson");
        Intrinsics.checkNotNullParameter(crashHelper, "crashHelper");
        Intrinsics.checkNotNullParameter(documentSlug, "documentSlug");
        Intrinsics.checkNotNullParameter(documentChangeNotifier, "documentChangeNotifier");
        return new MagicAccessLocalizedDynamicDataDAO<>(database, channel, crashHelper, gson, documentChangeNotifier, documentSlug, yr.l.class);
    }

    @Singleton
    @NotNull
    public final MagicAccessLocalizedDynamicDataDAO<as.a> f(@NotNull com.disney.wdpro.dash.couchbase.w database, @NotNull com.disney.wdpro.dash.couchbase.i channel, @NotNull Gson gson, @NotNull com.disney.wdpro.analytics.o crashHelper, @NotNull String documentSlug, @NotNull MagicAccessDynamicDataChangeNotifier<as.a> documentChangeNotifier) {
        Intrinsics.checkNotNullParameter(database, "database");
        Intrinsics.checkNotNullParameter(channel, "channel");
        Intrinsics.checkNotNullParameter(gson, "gson");
        Intrinsics.checkNotNullParameter(crashHelper, "crashHelper");
        Intrinsics.checkNotNullParameter(documentSlug, "documentSlug");
        Intrinsics.checkNotNullParameter(documentChangeNotifier, "documentChangeNotifier");
        return new MagicAccessLocalizedDynamicDataDAO<>(database, channel, crashHelper, gson, documentChangeNotifier, documentSlug, as.a.class);
    }

    @Singleton
    @NotNull
    public final String g() {
        return "hawkeye-themes";
    }
}
