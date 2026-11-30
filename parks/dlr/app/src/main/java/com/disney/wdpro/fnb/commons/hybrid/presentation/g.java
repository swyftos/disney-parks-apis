package com.disney.wdpro.fnb.commons.hybrid.presentation;

import androidx.lifecycle.m0;
import androidx.lifecycle.r1;
import com.disney.wdpro.analytics.k;
import com.disney.wdpro.fnb.commons.hybrid.plugins.FnBHybridWebViewLifecyclePlugin;
import com.disney.wdpro.general_ticket_sales_ui.activities.TicketSalesHybridActivity;
import com.wdpr.ee.ra.rahybrid.model.HybridWebConfig;
import com.wdpr.ee.ra.rahybrid.model.PluginConfig;
import com.wdpr.ee.ra.rahybrid.plugin.Plugin;
import com.wdpr.ee.ra.rahybrid.plugin.analytics.WebAnalyticsPlugin;
import com.wdpr.ee.ra.rahybrid.plugin.camera.CameraPermissionPlugin;
import com.wdpr.ee.ra.rahybrid.plugin.geolocation.GeoLocationPermissionPlugin;
import com.wdpr.ee.ra.rahybrid.plugin.sso.SSOPlugin;
import fq.FnbHybridConfiguration;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import org.apache.tika.utils.StringUtils;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes3.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010%\n\u0002\u0010\u0000\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001:\u0001#B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\f\u0010\rJ\u0015\u0010\u0010\u001a\u00020\b2\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0010\u0010\u0011J-\u0010\u0016\u001a\u00020\b2\b\u0010\u0012\u001a\u0004\u0018\u00010\u000e2\u0014\u0010\u0015\u001a\u0010\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u0014\u0018\u00010\u0013¢\u0006\u0004\b\u0016\u0010\u0017J-\u0010\u0019\u001a\u00020\b2\b\u0010\u0018\u001a\u0004\u0018\u00010\u000e2\u0014\u0010\u0015\u001a\u0010\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u0014\u0018\u00010\u0013¢\u0006\u0004\b\u0019\u0010\u0017R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u001aR\u001a\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u001c0\u001b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\u0017\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u001c0\u001f8F¢\u0006\u0006\u001a\u0004\b \u0010!¨\u0006$"}, d2 = {"Lcom/disney/wdpro/fnb/commons/hybrid/presentation/g;", "Landroidx/lifecycle/r1;", "Lcom/disney/wdpro/analytics/k;", "analyticsHelper", "<init>", "(Lcom/disney/wdpro/analytics/k;)V", "Lfq/a;", "fnbHybridConfiguration", StringUtils.EMPTY, "s", "(Lfq/a;)V", "Lcom/wdpr/ee/ra/rahybrid/model/HybridWebConfig;", "t", "(Lfq/a;)Lcom/wdpr/ee/ra/rahybrid/model/HybridWebConfig;", StringUtils.EMPTY, TicketSalesHybridActivity.BUNDLE_ENTRY_POINT_KEY, "u", "(Ljava/lang/String;)V", "stateTitle", StringUtils.EMPTY, StringUtils.EMPTY, "contextDataMap", "onReceivedTrackStateData", "(Ljava/lang/String;Ljava/util/Map;)V", "trackActionTitle", "v", "Lcom/disney/wdpro/analytics/k;", "Lcom/disney/wdpro/commons/livedata/b;", "Lcom/disney/wdpro/fnb/commons/hybrid/presentation/g$a;", "fnBHybridEventsMutableLiveData", "Lcom/disney/wdpro/commons/livedata/b;", "Landroidx/lifecycle/m0;", "r", "()Landroidx/lifecycle/m0;", "fnBHybridHybridEvents", "a", "android-fnb-commons_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nFnBHybridViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FnBHybridViewModel.kt\ncom/disney/wdpro/fnb/commons/hybrid/presentation/FnBHybridViewModel\n+ 2 Maps.kt\nkotlin/collections/MapsKt__MapsKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,122:1\n463#2:123\n413#2:124\n463#2:129\n413#2:130\n1252#3,4:125\n1252#3,4:131\n*S KotlinDebug\n*F\n+ 1 FnBHybridViewModel.kt\ncom/disney/wdpro/fnb/commons/hybrid/presentation/FnBHybridViewModel\n*L\n93#1:123\n93#1:124\n109#1:129\n109#1:130\n93#1:125,4\n109#1:131,4\n*E\n"})
public final class g extends r1 {
    public static final int $stable = 8;

    @NotNull
    private final k analyticsHelper;

    @NotNull
    private final com.disney.wdpro.commons.livedata.b<a> fnBHybridEventsMutableLiveData;

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0003\u0004\u0005\u0006B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0003\u0007\b\t¨\u0006\n"}, d2 = {"Lcom/disney/wdpro/fnb/commons/hybrid/presentation/g$a;", StringUtils.EMPTY, "<init>", "()V", "c", "a", "b", "Lcom/disney/wdpro/fnb/commons/hybrid/presentation/g$a$a;", "Lcom/disney/wdpro/fnb/commons/hybrid/presentation/g$a$b;", "Lcom/disney/wdpro/fnb/commons/hybrid/presentation/g$a$c;", "android-fnb-commons_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static abstract class a {
        public static final int $stable = 0;

        /* JADX INFO: renamed from: com.disney.wdpro.fnb.commons.hybrid.presentation.g$a$a, reason: collision with other inner class name */
        @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/disney/wdpro/fnb/commons/hybrid/presentation/g$a$a;", "Lcom/disney/wdpro/fnb/commons/hybrid/presentation/g$a;", StringUtils.EMPTY, TicketSalesHybridActivity.BUNDLE_ENTRY_POINT_KEY, "<init>", "(Ljava/lang/String;)V", "Ljava/lang/String;", "a", "()Ljava/lang/String;", "android-fnb-commons_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class C0011a extends a {
            public static final int $stable = 0;

            @NotNull
            private final String entryPoint;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C0011a(@NotNull String str) {
                super(null);
                Intrinsics.checkNotNullParameter(str, TicketSalesHybridActivity.BUNDLE_ENTRY_POINT_KEY);
                this.entryPoint = str;
            }

            @NotNull
            /* JADX INFO: renamed from: a, reason: from getter */
            public final String getEntryPoint() {
                return this.entryPoint;
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/wdpro/fnb/commons/hybrid/presentation/g$a$b;", "Lcom/disney/wdpro/fnb/commons/hybrid/presentation/g$a;", "<init>", "()V", "android-fnb-commons_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class b extends a {
            public static final int $stable = 0;

            @NotNull
            public static final b INSTANCE = new b();

            private b() {
                super(null);
            }
        }

        @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\n\b\u0007\u0018\u00002\u00020\u0001B7\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012&\u0010\b\u001a\"\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020\u00060\u00050\u0004j\u0010\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020\u00060\u0005`\u0007¢\u0006\u0004\b\t\u0010\nR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u000b\u001a\u0004\b\f\u0010\rR7\u0010\b\u001a\"\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020\u00060\u00050\u0004j\u0010\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020\u00060\u0005`\u00078\u0006¢\u0006\f\n\u0004\b\b\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, d2 = {"Lcom/disney/wdpro/fnb/commons/hybrid/presentation/g$a$c;", "Lcom/disney/wdpro/fnb/commons/hybrid/presentation/g$a;", "Lcom/wdpr/ee/ra/rahybrid/model/HybridWebConfig;", "config", "Ljava/util/ArrayList;", "Ljava/lang/Class;", "Lcom/wdpr/ee/ra/rahybrid/plugin/Plugin;", "Lkotlin/collections/ArrayList;", "pluginClasses", "<init>", "(Lcom/wdpr/ee/ra/rahybrid/model/HybridWebConfig;Ljava/util/ArrayList;)V", "Lcom/wdpr/ee/ra/rahybrid/model/HybridWebConfig;", "a", "()Lcom/wdpr/ee/ra/rahybrid/model/HybridWebConfig;", "Ljava/util/ArrayList;", "b", "()Ljava/util/ArrayList;", "android-fnb-commons_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class c extends a {
            public static final int $stable = 8;

            @NotNull
            private final HybridWebConfig config;

            @NotNull
            private final ArrayList<Class<? extends Plugin>> pluginClasses;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public c(@NotNull HybridWebConfig hybridWebConfig, @NotNull ArrayList<Class<? extends Plugin>> arrayList) {
                super(null);
                Intrinsics.checkNotNullParameter(hybridWebConfig, "config");
                Intrinsics.checkNotNullParameter(arrayList, "pluginClasses");
                this.config = hybridWebConfig;
                this.pluginClasses = arrayList;
            }

            @NotNull
            /* JADX INFO: renamed from: a, reason: from getter */
            public final HybridWebConfig getConfig() {
                return this.config;
            }

            @NotNull
            public final ArrayList<Class<? extends Plugin>> b() {
                return this.pluginClasses;
            }
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    @Inject
    public g(@NotNull k kVar) {
        Intrinsics.checkNotNullParameter(kVar, "analyticsHelper");
        this.analyticsHelper = kVar;
        this.fnBHybridEventsMutableLiveData = new com.disney.wdpro.commons.livedata.b<>();
    }

    public final void onReceivedTrackStateData(@Nullable String stateTitle, @Nullable Map<String, Object> contextDataMap) {
        if (contextDataMap == null || stateTitle == null || stateTitle.length() == 0) {
            return;
        }
        for (Map.Entry<String, Object> entry : contextDataMap.entrySet()) {
            entry.setValue(entry.getValue().toString());
        }
        k kVar = this.analyticsHelper;
        String simpleName = Reflection.getOrCreateKotlinClass(g.class).getSimpleName();
        LinkedHashMap linkedHashMap = new LinkedHashMap(MapsKt.mapCapacity(contextDataMap.size()));
        Iterator<T> it = contextDataMap.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry entry2 = (Map.Entry) it.next();
            linkedHashMap.put(entry2.getKey(), entry2.getValue().toString());
        }
        kVar.d(stateTitle, simpleName, linkedHashMap);
    }

    @NotNull
    public final m0<a> r() {
        return this.fnBHybridEventsMutableLiveData;
    }

    public final void s(@NotNull FnbHybridConfiguration fnbHybridConfiguration) {
        Intrinsics.checkNotNullParameter(fnbHybridConfiguration, "fnbHybridConfiguration");
        HybridWebConfig hybridWebConfigT = t(fnbHybridConfiguration);
        com.disney.wdpro.commons.livedata.b<a> bVar = this.fnBHybridEventsMutableLiveData;
        ArrayList<Class<? extends Plugin>> arrayListB = fnbHybridConfiguration.b();
        arrayListB.add(FnBHybridWebViewLifecyclePlugin.class);
        arrayListB.add(WebAnalyticsPlugin.class);
        arrayListB.add(CameraPermissionPlugin.class);
        arrayListB.add(GeoLocationPermissionPlugin.class);
        arrayListB.add(SSOPlugin.class);
        Unit unit = Unit.INSTANCE;
        bVar.postValue(new a.c(hybridWebConfigT, arrayListB));
    }

    @NotNull
    public final HybridWebConfig t(@NotNull FnbHybridConfiguration fnbHybridConfiguration) {
        Intrinsics.checkNotNullParameter(fnbHybridConfiguration, "fnbHybridConfiguration");
        HybridWebConfig hybridWebConfig = new HybridWebConfig();
        hybridWebConfig.setEntryPoints(fnbHybridConfiguration.a());
        List<PluginConfig> listC = fnbHybridConfiguration.c();
        listC.add(new PluginConfig(FnBHybridWebViewLifecyclePlugin.ID, (Map) null));
        listC.add(new PluginConfig("AnalyticsPlugin", (Map) null));
        listC.add(new PluginConfig("CameraPermissionPlugin", (Map) null));
        listC.add(new PluginConfig("GeoLocationPermissionPlugin", (Map) null));
        listC.add(new PluginConfig("SSOPlugin", (Map) null));
        hybridWebConfig.setPlugins(listC);
        return hybridWebConfig;
    }

    public final void u(@NotNull String entryPoint) {
        Intrinsics.checkNotNullParameter(entryPoint, TicketSalesHybridActivity.BUNDLE_ENTRY_POINT_KEY);
        this.fnBHybridEventsMutableLiveData.postValue(new a.C0011a(entryPoint));
    }

    public final void v(@Nullable String trackActionTitle, @Nullable Map<String, Object> contextDataMap) {
        if (contextDataMap == null || trackActionTitle == null || trackActionTitle.length() == 0) {
            return;
        }
        for (Map.Entry<String, Object> entry : contextDataMap.entrySet()) {
            entry.setValue(entry.getValue().toString());
        }
        k kVar = this.analyticsHelper;
        LinkedHashMap linkedHashMap = new LinkedHashMap(MapsKt.mapCapacity(contextDataMap.size()));
        Iterator<T> it = contextDataMap.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry entry2 = (Map.Entry) it.next();
            linkedHashMap.put(entry2.getKey(), entry2.getValue().toString());
        }
        kVar.b(trackActionTitle, linkedHashMap);
    }
}
