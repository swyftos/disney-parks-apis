package fq;

import com.wdpr.ee.ra.rahybrid.model.EntryPointsConfig;
import com.wdpr.ee.ra.rahybrid.model.PluginConfig;
import com.wdpr.ee.ra.rahybrid.plugin.Plugin;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.apache.tika.utils.StringUtils;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: fq.a, reason: from toString */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\f\b\u0087\b\u0018\u0000 $2\u00020\u0001:\u0001\u0011BQ\u0012\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u0002\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012&\u0010\f\u001a\"\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020\n0\t0\bj\u0010\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020\n0\t`\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0013\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0013\u001a\u00020\u0003HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0016\u001a\u00020\u0015HÖ\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u001a\u0010\u001a\u001a\u00020\u00192\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001a\u0010\u001bR#\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR\u001d\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u00058\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u001f\u001a\u0004\b \u0010\u0012R7\u0010\f\u001a\"\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020\n0\t0\bj\u0010\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020\n0\t`\u000b8\u0006¢\u0006\f\n\u0004\b\f\u0010!\u001a\u0004\b\"\u0010#¨\u0006%"}, d2 = {"Lfq/a;", StringUtils.EMPTY, StringUtils.EMPTY, StringUtils.EMPTY, "entryPoints", StringUtils.EMPTY, "Lcom/wdpr/ee/ra/rahybrid/model/PluginConfig;", "pluginConfig", "Ljava/util/ArrayList;", "Ljava/lang/Class;", "Lcom/wdpr/ee/ra/rahybrid/plugin/Plugin;", "Lkotlin/collections/ArrayList;", "pluginClasses", "<init>", "(Ljava/util/Map;Ljava/util/List;Ljava/util/ArrayList;)V", StringUtils.EMPTY, "Lcom/wdpr/ee/ra/rahybrid/model/EntryPointsConfig;", "a", "()Ljava/util/List;", "toString", "()Ljava/lang/String;", StringUtils.EMPTY, "hashCode", "()I", "other", StringUtils.EMPTY, "equals", "(Ljava/lang/Object;)Z", "Ljava/util/Map;", "getEntryPoints", "()Ljava/util/Map;", "Ljava/util/List;", "c", "Ljava/util/ArrayList;", "b", "()Ljava/util/ArrayList;", "Companion", "android-fnb-commons_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nFnbHybridConfiguration.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FnbHybridConfiguration.kt\ncom/disney/wdpro/fnb/commons/hybrid/plugins/FnbHybridConfiguration\n+ 2 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n*L\n1#1,39:1\n126#2:40\n153#2,3:41\n*S KotlinDebug\n*F\n+ 1 FnbHybridConfiguration.kt\ncom/disney/wdpro/fnb/commons/hybrid/plugins/FnbHybridConfiguration\n*L\n28#1:40\n28#1:41,3\n*E\n"})
public final /* data */ class FnbHybridConfiguration {

    @NotNull
    public static final String ENTRY_POINT_START_URL = "START_URL";

    @NotNull
    private final Map<String, String> entryPoints;

    @NotNull
    private final ArrayList<Class<? extends Plugin>> pluginClasses;

    @NotNull
    private final List<PluginConfig> pluginConfig;
    public static final int $stable = 8;

    public FnbHybridConfiguration(@NotNull Map<String, String> map, @NotNull List<PluginConfig> list, @NotNull ArrayList<Class<? extends Plugin>> arrayList) {
        Intrinsics.checkNotNullParameter(map, "entryPoints");
        Intrinsics.checkNotNullParameter(list, "pluginConfig");
        Intrinsics.checkNotNullParameter(arrayList, "pluginClasses");
        this.entryPoints = map;
        this.pluginConfig = list;
        this.pluginClasses = arrayList;
    }

    @NotNull
    public final List<EntryPointsConfig> a() {
        Map<String, String> map = this.entryPoints;
        ArrayList arrayList = new ArrayList(map.size());
        for (Map.Entry<String, String> entry : map.entrySet()) {
            String key = entry.getKey();
            String value = entry.getValue();
            EntryPointsConfig entryPointsConfig = new EntryPointsConfig();
            entryPointsConfig.setId(key);
            entryPointsConfig.setStartUrl(value);
            arrayList.add(entryPointsConfig);
        }
        return arrayList;
    }

    @NotNull
    public final ArrayList<Class<? extends Plugin>> b() {
        return this.pluginClasses;
    }

    @NotNull
    public final List<PluginConfig> c() {
        return this.pluginConfig;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FnbHybridConfiguration)) {
            return false;
        }
        FnbHybridConfiguration fnbHybridConfiguration = (FnbHybridConfiguration) other;
        return Intrinsics.areEqual(this.entryPoints, fnbHybridConfiguration.entryPoints) && Intrinsics.areEqual(this.pluginConfig, fnbHybridConfiguration.pluginConfig) && Intrinsics.areEqual(this.pluginClasses, fnbHybridConfiguration.pluginClasses);
    }

    public int hashCode() {
        return (((this.entryPoints.hashCode() * 31) + this.pluginConfig.hashCode()) * 31) + this.pluginClasses.hashCode();
    }

    @NotNull
    public String toString() {
        return "FnbHybridConfiguration(entryPoints=" + this.entryPoints + ", pluginConfig=" + this.pluginConfig + ", pluginClasses=" + this.pluginClasses + ")";
    }
}
