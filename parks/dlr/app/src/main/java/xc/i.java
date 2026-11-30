package xc;

import ae.k;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.JSONObjectInstrumentation;
import java.io.File;
import java.util.Arrays;
import java.util.Date;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.text.StringsKt;
import ld.k0;
import ld.t;
import ld.v;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONException;
import org.json.JSONObject;
import org.json.JSONTokener;

/* JADX INFO: loaded from: dlr-dex\classes24.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010%\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0000\u0018\u0000 *2\u00020\u0001:\u0001-B\u0011\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005B\u0019\b\u0011\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0004\u0010\bJ\u001f\u0010\u000b\u001a\u0012\u0012\u0004\u0012\u00020\n\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010\tH\u0002¢\u0006\u0004\b\u000b\u0010\fJ'\u0010\u000e\u001a\u0012\u0012\u0004\u0012\u00020\n\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010\t2\u0006\u0010\r\u001a\u00020\nH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u001f\u0010\u0015\u001a\u00020\n2\u0006\u0010\u0013\u001a\u00020\n2\u0006\u0010\u0014\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u001d\u0010\u0017\u001a\u0010\u0012\u0004\u0012\u00020\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\tH\u0000¢\u0006\u0004\b\u0017\u0010\fJ'\u0010\u0019\u001a\u0012\u0012\u0004\u0012\u00020\n\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010\t2\u0006\u0010\u0018\u001a\u00020\nH\u0001¢\u0006\u0004\b\u0019\u0010\u000fJ\u0017\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u001a\u001a\u00020\nH\u0000¢\u0006\u0004\b\u001c\u0010\u001dJ\u0017\u0010\u001f\u001a\u00020\u001b2\u0006\u0010\u001e\u001a\u00020\nH\u0000¢\u0006\u0004\b\u001f\u0010\u001dJ'\u0010 \u001a\u0012\u0012\u0004\u0012\u00020\n\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010\t2\u0006\u0010\u001e\u001a\u00020\nH\u0001¢\u0006\u0004\b \u0010\u000fJ;\u0010#\u001a\u00020\u00102\u0006\u0010\r\u001a\u00020\n2\"\u0010\"\u001a\u001e\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\n\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010\t\u0012\u0004\u0012\u00020\u00100!H\u0000¢\u0006\u0004\b#\u0010$J\u000f\u0010%\u001a\u00020\u0010H\u0000¢\u0006\u0004\b%\u0010\u0012J'\u0010'\u001a\u00020\u00102\u0016\u0010&\u001a\u0012\u0012\u0004\u0012\u00020\n\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010\tH\u0001¢\u0006\u0004\b'\u0010(J%\u0010)\u001a\u00020\u00102\u0014\u0010&\u001a\u0010\u0012\u0004\u0012\u00020\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\tH\u0000¢\u0006\u0004\b)\u0010(J\u0017\u0010*\u001a\u00020\u001b2\u0006\u0010\r\u001a\u00020\nH\u0000¢\u0006\u0004\b*\u0010\u001dJ3\u0010+\u001a\u0010\u0012\u0004\u0012\u00020\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\t2\u0014\u0010&\u001a\u0010\u0012\u0004\u0012\u00020\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\tH\u0001¢\u0006\u0004\b+\u0010,R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b-\u0010.R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b%\u0010/R\"\u00102\u001a\u0010\u0012\u0004\u0012\u00020\n\u0012\u0006\u0012\u0004\u0018\u00010\u0001008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u00101R\"\u00103\u001a\u0010\u0012\u0004\u0012\u00020\n\u0012\u0006\u0012\u0004\u0018\u00010\u0001008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u00101R.\u00107\u001a\u0010\u0012\u0004\u0012\u00020\n\u0012\u0006\u0012\u0004\u0018\u00010\u0001008\u0000X\u0081\u0004¢\u0006\u0012\n\u0004\b4\u00101\u0012\u0004\b6\u0010\u0012\u001a\u0004\b5\u0010\fR@\u00109\u001a\u0010\u0012\u0004\u0012\u00020\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\t2\u0014\u00108\u001a\u0010\u0012\u0004\u0012\u00020\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\t8\u0000@BX\u0080\u000e¢\u0006\f\n\u0004\b\u0015\u00101\u001a\u0004\b4\u0010\fR \u0010;\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020:008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u00101¨\u0006<"}, d2 = {"Lxc/i;", "", "Lxc/a;", "appIdManager", "<init>", "(Lxc/a;)V", "Lxc/c;", "configDownloader", "(Lxc/a;Lxc/c;)V", "", "", "g", "()Ljava/util/Map;", "appId", "j", "(Ljava/lang/String;)Ljava/util/Map;", "", "c", "()V", "baseKey", "environment", "f", "(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;", "k", "bundledConfigFileName", "i", "fileAssetName", "", "o", "(Ljava/lang/String;)Z", "filePath", "p", "d", "Lkotlin/Function1;", "completion", "n", "(Ljava/lang/String;Lkotlin/jvm/functions/Function1;)V", "b", "config", "m", "(Ljava/util/Map;)V", "q", "h", "l", "(Ljava/util/Map;)Ljava/util/Map;", "a", "Lxc/a;", "Lxc/c;", "", "Ljava/util/Map;", "unmergedConfiguration", "programmaticConfiguration", "e", "getCurrentConfiguration$core_phoneRelease", "getCurrentConfiguration$core_phoneRelease$annotations", "currentConfiguration", "<set-?>", "environmentAwareConfiguration", "Ljava/util/Date;", "configDownloadMap", "core_phoneRelease"}, k = 1, mv = {1, 5, 1}, xi = 48)
@Instrumented
@SourceDebugExtension({"SMAP\nConfigurationStateManager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ConfigurationStateManager.kt\ncom/adobe/marketing/mobile/internal/configuration/ConfigurationStateManager\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,547:1\n1#2:548\n1855#3,2:549\n1855#3,2:551\n*S KotlinDebug\n*F\n+ 1 ConfigurationStateManager.kt\ncom/adobe/marketing/mobile/internal/configuration/ConfigurationStateManager\n*L\n479#1:549,2\n511#1:551,2\n*E\n"})
public final class i {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    private final a appIdManager;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    private final c configDownloader;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @NotNull
    private final Map<String, Object> unmergedConfiguration;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @NotNull
    private final Map<String, Object> programmaticConfiguration;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    @NotNull
    private final Map<String, Object> currentConfiguration;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    @NotNull
    private Map<String, ? extends Object> environmentAwareConfiguration;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    @NotNull
    private final Map<String, Date> configDownloadMap;

    @Metadata(d1 = {"\u0000\u0016\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0000\u0010\u0000\u001a\u00020\u00012\u0016\u0010\u0002\u001a\u0012\u0012\u0004\u0012\u00020\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u0005\u0018\u00010\u0003H\n¢\u0006\u0002\b\u0006"}, d2 = {"<anonymous>", "", "config", "", "", "", "invoke"}, k = 3, mv = {1, 5, 1}, xi = 48)
    static final class b extends Lambda implements Function1<Map<String, ? extends Object>, Unit> {
        final /* synthetic */ String p;
        final /* synthetic */ Function1<Map<String, ? extends Object>, Unit> q;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        b(String str, Function1<? super Map<String, ? extends Object>, Unit> function1) {
            super(1);
            this.p = str;
            this.q = function1;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((Map<String, ? extends Object>) obj);
            return Unit.INSTANCE;
        }

        public final void invoke(@Nullable Map<String, ? extends Object> map) {
            if (map == null) {
                this.q.invoke((Object) null);
                return;
            }
            i.this.m(map);
            i.this.configDownloadMap.put(this.p, new Date());
            this.q.invoke(i.this.e());
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public i(@NotNull a aVar) {
        this(aVar, new c());
        Intrinsics.checkNotNullParameter(aVar, "appIdManager");
    }

    private final void c() {
        Object obj = this.currentConfiguration.get("build.environment");
        String str = obj instanceof String ? (String) obj : null;
        if (str == null) {
            str = "";
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Iterator<T> it = this.currentConfiguration.entrySet().iterator();
        while (it.hasNext()) {
            String str2 = (String) ((Map.Entry) it.next()).getKey();
            if (!StringsKt.startsWith$default(str2, "__", false, 2, (Object) null)) {
                String strF = f(str2, str);
                if (this.currentConfiguration.get(strF) == null) {
                    strF = str2;
                }
                Object obj2 = this.currentConfiguration.get(strF);
                if (obj2 != null) {
                    linkedHashMap.put(str2, obj2);
                }
            }
        }
        this.environmentAwareConfiguration = linkedHashMap;
    }

    private final String f(String baseKey, String environment) {
        if (environment.length() == 0) {
            return baseKey;
        }
        return "__" + environment + "__" + baseKey;
    }

    private final Map<String, Object> g() {
        v vVarA = k0.f().d().a("AdobeMobile_ConfigState");
        Intrinsics.checkNotNullExpressionValue(vVarA, "getInstance().dataStoreS…Collection(DATASTORE_KEY)");
        String string = vVarA.getString("config.overridden.map", null);
        if (string != null && string.length() != 0) {
            try {
                JSONObject jSONObject = new JSONObject(new JSONTokener(string));
                t.e("Configuration", "ConfigurationStateManager", "Loaded persisted programmatic Configuration", new Object[0]);
                return com.adobe.marketing.mobile.internal.util.h.c(jSONObject);
            } catch (JSONException e) {
                t.a("Configuration", "ConfigurationStateManager", "Unable to parse the Configuration from JSON Object. Exception: (" + e + ')', new Object[0]);
            }
        }
        return null;
    }

    private final Map<String, Object> j(String appId) {
        t.e("Configuration", "ConfigurationStateManager", "Attempting to load cached config.", new Object[0]);
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        String str = String.format("https://assets.adobedtm.com/%s.json", Arrays.copyOf(new Object[]{appId}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "format(format, *args)");
        md.c cVar = k0.f().b().get("config", str);
        String strA = k.a(cVar != null ? cVar.getData() : null);
        if (strA == null || strA.length() == 0) {
            t.e("Configuration", "ConfigurationStateManager", "Cached config is null/empty.", new Object[0]);
            return null;
        }
        try {
            return com.adobe.marketing.mobile.internal.util.h.c(new JSONObject(new JSONTokener(strA)));
        } catch (JSONException e) {
            t.a("Configuration", "ConfigurationStateManager", "Failed to load cached config " + e, new Object[0]);
            return null;
        }
    }

    public final void b() {
        v vVarA = k0.f().d().a("AdobeMobile_ConfigState");
        Intrinsics.checkNotNullExpressionValue(vVarA, "getInstance().dataStoreS…Collection(DATASTORE_KEY)");
        vVarA.remove("config.overridden.map");
        this.programmaticConfiguration.clear();
        this.currentConfiguration.clear();
        this.currentConfiguration.putAll(this.unmergedConfiguration);
        c();
        t.e("Configuration", "ConfigurationStateManager", "Cleared programmatic configuration.", new Object[0]);
    }

    @Nullable
    public final Map<String, Object> d(@NotNull String filePath) {
        Map<String, Object> mapC;
        Intrinsics.checkNotNullParameter(filePath, "filePath");
        String strG = com.adobe.marketing.mobile.internal.util.g.g(new File(filePath));
        if (strG == null || strG.length() == 0) {
            t.a("Configuration", "ConfigurationStateManager", "Empty configuration from file path while configuring with file path.", new Object[0]);
            return null;
        }
        try {
            mapC = com.adobe.marketing.mobile.internal.util.h.c(new JSONObject(new JSONTokener(strG)));
        } catch (JSONException unused) {
            t.f("Configuration", "ConfigurationStateManager", "Failed to parse JSON config from file while configuring with file path.", new Object[0]);
            mapC = null;
        }
        if (mapC != null && !mapC.isEmpty()) {
            return mapC;
        }
        t.a("Configuration", "ConfigurationStateManager", "Empty configuration found when processing JSON string.", new Object[0]);
        return null;
    }

    @NotNull
    public final Map<String, Object> e() {
        return this.environmentAwareConfiguration;
    }

    public final boolean h(@NotNull String appId) {
        Intrinsics.checkNotNullParameter(appId, "appId");
        Date date = this.configDownloadMap.get(appId);
        return date == null || new Date(date.getTime() + 15000).compareTo(new Date()) < 0;
    }

    @Nullable
    public final Map<String, Object> i(@NotNull String bundledConfigFileName) {
        Intrinsics.checkNotNullParameter(bundledConfigFileName, "bundledConfigFileName");
        t.e("Configuration", "ConfigurationStateManager", "Attempting to load bundled config.", new Object[0]);
        String strA = k.a(k0.f().e().getAsset(bundledConfigFileName));
        if (strA == null || strA.length() == 0) {
            t.a("Configuration", "ConfigurationStateManager", "Bundled config asset is not present/is empty. Cannot load bundled config.", new Object[0]);
            return null;
        }
        try {
            return com.adobe.marketing.mobile.internal.util.h.c(new JSONObject(new JSONTokener(strA)));
        } catch (JSONException e) {
            t.a("Configuration", "ConfigurationStateManager", "Failed to load bundled config " + e, new Object[0]);
            return null;
        }
    }

    @NotNull
    public final Map<String, Object> k() {
        Map<String, Object> mapI;
        this.currentConfiguration.clear();
        String strC = this.appIdManager.c();
        if (strC == null || strC.length() == 0) {
            t.e("Configuration", "ConfigurationStateManager", "AppID from persistence and manifest is null.", new Object[0]);
            mapI = i("ADBMobileConfig.json");
        } else {
            mapI = j(strC);
            if (mapI == null) {
                mapI = i("ADBMobileConfig.json");
            }
        }
        m(mapI);
        return this.environmentAwareConfiguration;
    }

    @NotNull
    public final Map<String, Object> l(@NotNull Map<String, ? extends Object> config) {
        Intrinsics.checkNotNullParameter(config, "config");
        Object obj = this.currentConfiguration.get("build.environment");
        String str = obj instanceof String ? (String) obj : null;
        if (str == null) {
            return config;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Iterator<T> it = config.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            String str2 = (String) entry.getKey();
            String strF = f(str2, str);
            if (this.currentConfiguration.get(strF) != null) {
                str2 = strF;
            }
            linkedHashMap.put(str2, entry.getValue());
        }
        return linkedHashMap;
    }

    public final void m(@Nullable Map<String, ? extends Object> config) {
        this.unmergedConfiguration.clear();
        if (config != null) {
            this.unmergedConfiguration.putAll(config);
        }
        this.currentConfiguration.clear();
        this.currentConfiguration.putAll(this.unmergedConfiguration);
        this.currentConfiguration.putAll(this.programmaticConfiguration);
        c();
        t.e("Configuration", "ConfigurationStateManager", "Replaced configuration.", new Object[0]);
    }

    public final void n(@NotNull String appId, @NotNull Function1<? super Map<String, ? extends Object>, Unit> completion) {
        Intrinsics.checkNotNullParameter(appId, "appId");
        Intrinsics.checkNotNullParameter(completion, "completion");
        if (StringsKt.isBlank(appId)) {
            t.e("Configuration", "ConfigurationStateManager", "Attempting to set empty App Id into persistence.", new Object[0]);
            return;
        }
        this.appIdManager.e(appId);
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        String str = String.format("https://assets.adobedtm.com/%s.json", Arrays.copyOf(new Object[]{appId}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "format(format, *args)");
        this.configDownloader.b(str, new b(appId, completion));
    }

    public final boolean o(@NotNull String fileAssetName) {
        Intrinsics.checkNotNullParameter(fileAssetName, "fileAssetName");
        Map<String, Object> mapI = i(fileAssetName);
        if (mapI == null || mapI.isEmpty()) {
            t.a("Configuration", "ConfigurationStateManager", "Empty configuration found when processing JSON string.", new Object[0]);
            return false;
        }
        m(mapI);
        return true;
    }

    public final boolean p(@NotNull String filePath) {
        Intrinsics.checkNotNullParameter(filePath, "filePath");
        Map<String, Object> mapD = d(filePath);
        if (mapD == null) {
            t.a("Configuration", "ConfigurationStateManager", "Unable to read config from provided file (content is invalid)", new Object[0]);
            return false;
        }
        m(mapD);
        return true;
    }

    public final void q(@NotNull Map<String, ? extends Object> config) {
        Intrinsics.checkNotNullParameter(config, "config");
        this.programmaticConfiguration.putAll(l(config));
        v vVarA = k0.f().d().a("AdobeMobile_ConfigState");
        Intrinsics.checkNotNullExpressionValue(vVarA, "getInstance().dataStoreS…Collection(DATASTORE_KEY)");
        String string = JSONObjectInstrumentation.toString(new JSONObject(this.programmaticConfiguration));
        Intrinsics.checkNotNullExpressionValue(string, "JSONObject(programmaticConfiguration).toString()");
        vVarA.setString("config.overridden.map", string);
        this.currentConfiguration.putAll(this.programmaticConfiguration);
        c();
        t.a("Configuration", "ConfigurationStateManager", "Updated programmatic configuration.", new Object[0]);
    }

    public i(@NotNull a aVar, @NotNull c cVar) {
        Intrinsics.checkNotNullParameter(aVar, "appIdManager");
        Intrinsics.checkNotNullParameter(cVar, "configDownloader");
        this.unmergedConfiguration = new LinkedHashMap();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        this.programmaticConfiguration = linkedHashMap;
        this.currentConfiguration = new LinkedHashMap();
        this.environmentAwareConfiguration = MapsKt.emptyMap();
        this.configDownloadMap = new LinkedHashMap();
        this.appIdManager = aVar;
        this.configDownloader = cVar;
        Map<String, Object> mapG = g();
        if (mapG != null) {
            linkedHashMap.putAll(mapG);
        }
    }
}
