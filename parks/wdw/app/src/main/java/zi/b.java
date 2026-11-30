package zi;

import com.contentsquare.android.core.features.config.model.JsonConfig;
import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import gj.t;
import gj.y;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u0000 \u001a2\u00020\u0001:\u0001&B%\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0011\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u0011\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u0015\u0010\u0014\u001a\u00020\n2\u0006\u0010\u0013\u001a\u00020\u0010¢\u0006\u0004\b\u0014\u0010\u0015J\r\u0010\u0016\u001a\u00020\n¢\u0006\u0004\b\u0016\u0010\fJ\r\u0010\u0018\u001a\u00020\u0017¢\u0006\u0004\b\u0018\u0010\u0019J\r\u0010\u001a\u001a\u00020\n¢\u0006\u0004\b\u001a\u0010\fJ\u0015\u0010\u001d\u001a\u00020\n2\u0006\u0010\u001c\u001a\u00020\u001b¢\u0006\u0004\b\u001d\u0010\u001eJ\u0017\u0010!\u001a\u00020\n2\u0006\u0010 \u001a\u00020\u001fH\u0016¢\u0006\u0004\b!\u0010\"J\u0015\u0010$\u001a\u00020\u00172\u0006\u0010#\u001a\u00020\u0010¢\u0006\u0004\b$\u0010%R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b&\u0010'R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b(\u0010)R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010*R\u0018\u0010,\u001a\u0004\u0018\u00010\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b$\u0010+R\"\u0010/\u001a\u00020\u00108\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000e\u0010-\u001a\u0004\b&\u0010\u0012\"\u0004\b.\u0010\u0015R\u0013\u00102\u001a\u0004\u0018\u0001008F¢\u0006\u0006\u001a\u0004\b(\u00101¨\u00063"}, d2 = {"Lzi/b;", "Ldj/d$b;", "Ldj/d;", "preferencesStore", "Lgj/b;", "buildInstantiable", "Lgj/t;", "systemInstantiable", "<init>", "(Ldj/d;Lgj/b;Lgj/t;)V", ResidentOffersDataFactory.EMPTY_STRING, "i", "()V", "Lcom/contentsquare/android/core/features/config/model/JsonConfig$RootConfig;", "e", "()Lcom/contentsquare/android/core/features/config/model/JsonConfig$RootConfig;", ResidentOffersDataFactory.EMPTY_STRING, "g", "()Ljava/lang/String;", "jsonConfiguration", "j", "(Ljava/lang/String;)V", "h", ResidentOffersDataFactory.EMPTY_STRING, "c", "()Z", "f", "Lvi/c;", "logMonitor", "m", "(Lvi/c;)V", "Ldj/c;", "key", "l", "(Ldj/c;)V", "name", "d", "(Ljava/lang/String;)Z", "a", "Ldj/d;", "b", "Lgj/b;", "Lgj/t;", "Lcom/contentsquare/android/core/features/config/model/JsonConfig$RootConfig;", "rootConfig", "Ljava/lang/String;", "k", "lastETag", "Lcom/contentsquare/android/core/features/config/model/JsonConfig$ProjectConfiguration;", "()Lcom/contentsquare/android/core/features/config/model/JsonConfig$ProjectConfiguration;", "projectConfig", "core_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nConfiguration.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Configuration.kt\ncom/contentsquare/android/core/features/config/Configuration\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,225:1\n288#2,2:226\n*S KotlinDebug\n*F\n+ 1 Configuration.kt\ncom/contentsquare/android/core/features/config/Configuration\n*L\n218#1:226,2\n*E\n"})
public final class b implements dj.d.b {

    @NotNull
    private static final cj.c g = new cj.c("Configuration");

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    private final dj.d preferencesStore;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    private final gj.b buildInstantiable;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @NotNull
    private final t systemInstantiable;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @Nullable
    private JsonConfig.RootConfig rootConfig;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    @NotNull
    private String lastETag;

    @JvmOverloads
    public b(dj.d dVar, gj.b bVar, t tVar) {
        JsonConfig.RootConfig rootConfigE;
        Intrinsics.checkNotNullParameter(dVar, "preferencesStore");
        Intrinsics.checkNotNullParameter(bVar, "buildInstantiable");
        Intrinsics.checkNotNullParameter(tVar, "systemInstantiable");
        this.preferencesStore = dVar;
        this.buildInstantiable = bVar;
        this.systemInstantiable = tVar;
        if (c()) {
            i();
            rootConfigE = null;
        } else {
            rootConfigE = e();
        }
        this.rootConfig = rootConfigE;
        this.lastETag = ResidentOffersDataFactory.EMPTY_STRING;
        dVar.n(this);
    }

    private final JsonConfig.RootConfig e() {
        String strG = g();
        if (strG == null) {
            return null;
        }
        return JsonConfig.INSTANCE.a(strG);
    }

    private final String g() {
        cj.c cVar = g;
        cVar.f("retrieving last config from preferences...");
        String strF = this.preferencesStore.f(dj.c.RAW_CONFIGURATION_AS_JSON, null);
        if (strF == null || strF.length() == 0) {
            cVar.f("No configuration saved.");
            return null;
        }
        cVar.f("config is: " + strF);
        return strF;
    }

    private final void i() {
        g.f("Removing config due it's too old");
        this.lastETag = ResidentOffersDataFactory.EMPTY_STRING;
        this.preferencesStore.o(dj.c.RAW_CONFIGURATION_UPDATED_AT);
        this.preferencesStore.o(dj.c.RAW_CONFIGURATION_AS_JSON);
    }

    @NotNull
    /* JADX INFO: renamed from: a, reason: from getter */
    public final String getLastETag() {
        return this.lastETag;
    }

    @Nullable
    public final JsonConfig.ProjectConfiguration b() {
        JsonConfig.ProjectConfigurations projectConfigurations;
        JsonConfig.RootConfig rootConfig = this.rootConfig;
        if (rootConfig == null || (projectConfigurations = rootConfig.getProjectConfigurations()) == null) {
            return null;
        }
        return projectConfigurations.getProjectConfig();
    }

    public final boolean c() {
        long jA = this.systemInstantiable.a();
        return jA - this.preferencesStore.e(dj.c.RAW_CONFIGURATION_UPDATED_AT, jA) >= 604800000;
    }

    public final boolean d(String name) {
        List<JsonConfig.FeatureFlag> listK;
        Object next;
        Intrinsics.checkNotNullParameter(name, "name");
        JsonConfig.ProjectConfiguration projectConfigurationB = b();
        if (projectConfigurationB == null || (listK = projectConfigurationB.k()) == null) {
            return false;
        }
        Iterator<T> it = listK.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!Intrinsics.areEqual(((JsonConfig.FeatureFlag) next).getName(), name));
        JsonConfig.FeatureFlag featureFlag = (JsonConfig.FeatureFlag) next;
        if (featureFlag == null || !featureFlag.getEnabled()) {
            return false;
        }
        StringBuilder sb = new StringBuilder(">=");
        sb.append(featureFlag.getMinVersion());
        return y.a(sb.toString(), this.buildInstantiable.b());
    }

    public final void f() {
        this.lastETag = ResidentOffersDataFactory.EMPTY_STRING;
        String strB = JsonConfig.INSTANCE.b(new JsonConfig.RootConfig(0, new JsonConfig.ProjectConfigurations(new JsonConfig.ProjectConfiguration(false, ResidentOffersDataFactory.EMPTY_STRING, 0.0f, 0, false, 0, false, new JsonConfig.ClientMode(false, ResidentOffersDataFactory.EMPTY_STRING), new JsonConfig.InAppConfig((String) null, false, 3, (DefaultConstructorMarker) null), new JsonConfig.SessionReplay((String) null, 0.0f, false, (String) null, (String) null, (List) null, false, (String) null, false, false, (JsonConfig.MaskingRules) null, 1533, (DefaultConstructorMarker) null), CollectionsKt.emptyList(), null, null, null, null, null, null, null, 0, 106496, null))));
        if (strB != null) {
            j(strB);
        } else {
            g.f("Can not create empty config");
        }
    }

    public final void h() {
        this.preferencesStore.k(dj.c.RAW_CONFIGURATION_UPDATED_AT, this.systemInstantiable.a());
    }

    public final void j(String jsonConfiguration) {
        Intrinsics.checkNotNullParameter(jsonConfiguration, "jsonConfiguration");
        JsonConfig.RootConfig rootConfigA = JsonConfig.INSTANCE.a(jsonConfiguration);
        if (!Intrinsics.areEqual(rootConfigA, this.rootConfig)) {
            this.rootConfig = rootConfigA;
            this.preferencesStore.l(dj.c.RAW_CONFIGURATION_AS_JSON, jsonConfiguration);
        }
        h();
    }

    public final void k(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.lastETag = str;
    }

    @Override // dj.d.b
    public void l(dj.c key) {
        Intrinsics.checkNotNullParameter(key, "key");
        if (key == dj.c.RAW_CONFIGURATION_AS_JSON) {
            this.rootConfig = e();
        }
    }

    public final void m(vi.c logMonitor) {
        JsonConfig.SessionReplay sessionReplay;
        Intrinsics.checkNotNullParameter(logMonitor, "logMonitor");
        if (d("log_recording_status")) {
            long jE = this.preferencesStore.e(dj.c.RAW_CONFIGURATION_UPDATED_AT, 0L);
            JsonConfig.ProjectConfiguration projectConfigurationB = b();
            List<String> listB = (projectConfigurationB == null || (sessionReplay = projectConfigurationB.getSessionReplay()) == null) ? null : sessionReplay.b();
            if (listB == null) {
                listB = CollectionsKt.emptyList();
            }
            logMonitor.a("Version allowed", MapsKt.mapOf(new Pair[]{TuplesKt.to("blockedVersions", CollectionsKt.joinToString$default(listB, "/", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 62, (Object) null)), TuplesKt.to("etag", StringsKt.replace$default(this.lastETag, "\"", ResidentOffersDataFactory.EMPTY_STRING, false, 4, (Object) null)), TuplesKt.to("configTimesamp", Long.valueOf(jE))}));
            g.f("Version allowed logged");
        }
    }

    public /* synthetic */ b(dj.d dVar, gj.b bVar, t tVar, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(dVar, (i & 2) != 0 ? new gj.b() : bVar, (i & 4) != 0 ? new t() : tVar);
    }
}
