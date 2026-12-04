package com.disney.id.android;

import V3.C0717d;
import android.content.Context;
import android.content.SharedPreferences;
import java.io.File;
import java.io.IOException;
import java.net.URL;
import java.util.Iterator;
import java.util.Map;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;

/* JADX INFO: compiled from: MigrationHandler.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
@Metadata(d1 = {"\u0000r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0000\u0018\u0000 \u00142\u00020\u0001:\u0001\"B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\b\u001a\u00020\u00072\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\u000b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u001f\u0010\u000f\u001a\u00020\u00072\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u001f\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0014\u0010\u0015J!\u0010\u0016\u001a\u0004\u0018\u00010\u00132\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0016\u0010\u0015J9\u0010\u001c\u001a\u00020\r2\u0006\u0010\u0017\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0018\u001a\u00020\r2\u0006\u0010\u0019\u001a\u00020\r2\b\u0010\u001b\u001a\u0004\u0018\u00010\u001aH\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ\u001f\u0010\u001e\u001a\u00020\r2\u0006\u0010\u0017\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ\u000f\u0010!\u001a\u00020 H\u0016¢\u0006\u0004\b!\u0010\u0003J\u000f\u0010\"\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\"\u0010#R\"\u0010*\u001a\u00020$8\u0000@\u0000X\u0081.¢\u0006\u0012\n\u0004\b\"\u0010%\u001a\u0004\b&\u0010'\"\u0004\b(\u0010)R\"\u00101\u001a\u00020+8\u0000@\u0000X\u0081.¢\u0006\u0012\n\u0004\b!\u0010,\u001a\u0004\b-\u0010.\"\u0004\b/\u00100R\"\u00109\u001a\u0002028\u0000@\u0000X\u0081.¢\u0006\u0012\n\u0004\b3\u00104\u001a\u0004\b5\u00106\"\u0004\b7\u00108R\"\u0010@\u001a\u00020:8\u0000@\u0000X\u0081.¢\u0006\u0012\n\u0004\b\u001c\u0010;\u001a\u0004\b<\u0010=\"\u0004\b>\u0010?R\"\u0010G\u001a\u00020A8\u0000@\u0000X\u0081.¢\u0006\u0012\n\u0004\b\u001e\u0010B\u001a\u0004\bC\u0010D\"\u0004\bE\u0010FR\u0016\u0010J\u001a\u00020H8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b<\u0010IR\u0016\u0010K\u001a\u00020H8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b-\u0010IR\u0014\u0010M\u001a\u00020H8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b3\u0010L¨\u0006N"}, d2 = {"Lcom/disney/id/android/F;", "Lcom/disney/id/android/n;", "<init>", "()V", "Ld4/a;", "from", "to", "Lcom/disney/id/android/o;", "o", "(Ld4/a;Ld4/a;)Lcom/disney/id/android/o;", "migrationInfo", "m", "(Lcom/disney/id/android/o;)Lcom/disney/id/android/o;", "", "useVersion", "n", "(Ljava/lang/String;Lcom/disney/id/android/o;)Lcom/disney/id/android/o;", "Lcom/disney/id/android/d;", "config", "Ljava/io/File;", "h", "(Lcom/disney/id/android/d;Ljava/lang/String;)Ljava/io/File;", "j", "clientId", "env", "lang", "Ljava/net/URL;", "cssOverideUrl", "d", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/net/URL;)Ljava/lang/String;", "e", "(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;", "Lza/G;", "b", "a", "()Lcom/disney/id/android/o;", "LX3/d;", "LX3/d;", "k", "()LX3/d;", "setStorage$OneID_release", "(LX3/d;)V", "storage", "Landroid/content/Context;", "Landroid/content/Context;", "g", "()Landroid/content/Context;", "setContext$OneID_release", "(Landroid/content/Context;)V", "context", "Lcom/disney/id/android/Z;", "c", "Lcom/disney/id/android/Z;", "l", "()Lcom/disney/id/android/Z;", "setSwidController$OneID_release", "(Lcom/disney/id/android/Z;)V", "swidController", "Lcom/disney/id/android/f;", "Lcom/disney/id/android/f;", "f", "()Lcom/disney/id/android/f;", "setConfigHandler$OneID_release", "(Lcom/disney/id/android/f;)V", "configHandler", "LY3/a;", "LY3/a;", "i", "()LY3/a;", "setLogger$OneID_release", "(LY3/a;)V", "logger", "", "Z", "guestMigrationAttempted", "guestMigrationFailed", "()Z", "shouldNotifyOfLogout", "OneID_release"}, k = 1, mv = {1, p123z0.e.DOUBLE_FIELD_NUMBER, 1}, xi = 48)
public final class F implements InterfaceC1134n {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final String f16193i = F.class.getSimpleName();

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    @o7.a
    public X3.d storage;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    @o7.a
    public Context context;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    @o7.a
    public Z swidController;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    @o7.a
    public InterfaceC1121f configHandler;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    @o7.a
    public Y3.a logger;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private boolean guestMigrationAttempted;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private boolean guestMigrationFailed;

    public F() {
        C0717d.a().y(this);
    }

    private final String d(String clientId, String useVersion, String env, String lang, URL cssOverideUrl) {
        String path;
        String str = g().getFilesDir().getPath() + "/Bundle." + env + "." + clientId + "." + useVersion + "." + lang;
        if (cssOverideUrl == null || (path = cssOverideUrl.getPath()) == null) {
            return str;
        }
        return ((Object) str) + "." + path.hashCode();
    }

    private final String e(String clientId, String useVersion) {
        return g().getFilesDir().getPath() + "/Bundle" + clientId + useVersion;
    }

    private final File h(C1119d config, String useVersion) {
        return new File(d(config.getClientId(), useVersion, config.getEnvironment().getEnv(), config.getLanguage(), config.getCssOverrideUrl()));
    }

    private final File j(C1119d config, String useVersion) {
        Iterator it = kotlin.collections.q.n(new String[]{d(config.getClientId(), useVersion, config.getEnvironment().getEnv(), config.getLanguage(), null), e(config.getClientId(), useVersion)}).iterator();
        while (it.hasNext()) {
            File file = new File((String) it.next());
            if (file.exists()) {
                return file;
            }
        }
        return null;
    }

    private final MigrationInfo m(MigrationInfo migrationInfo) {
        return n("v4", n("v2", migrationInfo));
    }

    private final MigrationInfo n(String useVersion, MigrationInfo migrationInfo) {
        File fileH = h(f().get(), useVersion);
        if (fileH.exists()) {
            String info = migrationInfo.getInfo();
            migrationInfo.g((info != null ? info : "") + "bundlerCacheMigration(latest)");
            return migrationInfo;
        }
        File fileJ = j(f().get(), useVersion);
        if (fileJ != null) {
            String info2 = migrationInfo.getInfo();
            if (info2 == null) {
                info2 = "";
            }
            migrationInfo.g(info2 + "bundlerCache(from(" + fileJ.getPath() + "),(to" + fileH.getPath() + "))");
            try {
                fileJ.renameTo(fileH);
            } catch (Exception e5) {
                Y3.a aVarI = i();
                String str = f16193i;
                kotlin.jvm.internal.t.e(str, "TAG");
                aVarI.c(str, "Error copying bundler cache", e5);
                migrationInfo.e(OneIDError.UNKNOWN);
                migrationInfo.f(OneIDError.INVALID_JSON);
                String info3 = migrationInfo.getInfo();
                migrationInfo.g((info3 != null ? info3 : "") + "bundlerCacheMigration(failure)");
                za.G g5 = za.G.a;
            }
        }
        return migrationInfo;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private final MigrationInfo o(d4.a from, d4.a to) throws NoWhenBranchMatchedException {
        q6.m mVarH;
        q6.m mVarZ;
        q6.k kVarY;
        MigrationInfo migrationInfo = new MigrationInfo();
        SharedPreferences sharedPreferences = g().getSharedPreferences("OneIDTracker", 0);
        migrationInfo.g("from(" + from.g() + "),to(" + to.g() + ")");
        SharedPreferences sharedPreferences2 = g().getSharedPreferences("DisneyID", 0);
        String string = sharedPreferences2.getString("did.anonSwid", null);
        if (string == null) {
            string = null;
        }
        String string2 = sharedPreferences2.getString("did.newrelic.uuid", null);
        if (string2 != null) {
            sharedPreferences.edit().putString("install_id_key", string2).apply();
        }
        SharedPreferences sharedPreferencesA = X3.a.INSTANCE.a(g(), "did_local_data");
        String str = "did.session." + f().get().getClientId() + ".guest";
        String string3 = sharedPreferencesA.getString(str, null);
        if (string3 != null) {
            try {
                this.guestMigrationAttempted = true;
                this.guestMigrationFailed = true;
                q6.k kVar = (q6.k) c4.b.Companion.b(c4.b.INSTANCE, false, false, 3, null).h(string3, q6.k.class);
                String strJ = (kVar == null || (mVarH = kVar.h()) == null || (mVarZ = mVarH.z("token")) == null || (kVarY = mVarZ.y("swid")) == null) ? null : kVarY.j();
                if (strJ != null) {
                    string = strJ;
                }
            } catch (Exception e5) {
                Y3.a aVarI = i();
                String str2 = f16193i;
                kotlin.jvm.internal.t.e(str2, "TAG");
                aVarI.c(str2, "Error reading v3 guest object", e5);
                migrationInfo.e(OneIDError.UNKNOWN);
                migrationInfo.f(OneIDError.INVALID_JSON);
                migrationInfo.g(migrationInfo.getInfo() + "migrateSharedPrefsParseGuest(failure)");
            }
        }
        Map<String, ?> all = sharedPreferencesA.getAll();
        kotlin.jvm.internal.t.e(all, "v3SharedPrefs.all");
        for (Map.Entry<String, ?> entry : all.entrySet()) {
            String key = entry.getKey();
            Object value = entry.getValue();
            kotlin.jvm.internal.t.e(key, "key");
            if (Ua.s.N(key, "did.session.", false, 2, (Object) null)) {
                k().a(Ua.s.S0(key, "did.session.", (String) null, 2, (Object) null), String.valueOf(value));
            } else {
                k().a(key, String.valueOf(value));
            }
            if (this.guestMigrationAttempted && kotlin.jvm.internal.t.a(key, str)) {
                this.guestMigrationFailed = false;
            }
        }
        if (string != null) {
            l().b(string);
            if (!Ua.s.N(string, "{", false, 2, (Object) null)) {
                l().a();
            }
        }
        sharedPreferences2.edit().clear().apply();
        sharedPreferencesA.edit().clear().apply();
        return migrationInfo;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @Override // com.disney.id.android.InterfaceC1134n
    public MigrationInfo a() throws NoWhenBranchMatchedException, IOException {
        MigrationInfo migrationInfo = new MigrationInfo();
        String str = k().get("lastUpdatedVersion");
        if (str == null || str.length() == 0) {
            Map<String, ?> all = g().getSharedPreferences("did_local_data_enc", 0).getAll();
            kotlin.jvm.internal.t.e(all, "v3SharedPrefs.all");
            if (!all.isEmpty()) {
                str = "3.x";
            }
        }
        d4.a.Companion companion = d4.a.INSTANCE;
        if (str == null) {
            str = "";
        }
        d4.a aVarA = companion.a(str);
        d4.a aVarA2 = companion.a("4.10.3");
        if (aVarA == null || aVarA2 == null) {
            k().a("lastUpdatedVersion", "4.10.3");
            return migrationInfo;
        }
        if (aVarA.compareTo(aVarA2) >= 0) {
            k().a("lastUpdatedVersion", "4.10.3");
            return migrationInfo;
        }
        if (Integer.compareUnsigned(aVarA.getMajor(), 4) < 0 && aVarA2.getMajor() == 4) {
            migrationInfo = o(aVarA, aVarA2);
        } else if (aVarA.getMajor() == 4 && aVarA2.getMajor() == 4) {
            migrationInfo = m(migrationInfo);
        }
        k().a("lastUpdatedVersion", aVarA2.g());
        return migrationInfo;
    }

    @Override // com.disney.id.android.InterfaceC1134n
    public void b() {
        this.guestMigrationAttempted = false;
        this.guestMigrationFailed = false;
    }

    @Override // com.disney.id.android.InterfaceC1134n
    public boolean c() {
        return this.guestMigrationAttempted && this.guestMigrationFailed;
    }

    public final InterfaceC1121f f() {
        InterfaceC1121f interfaceC1121f = this.configHandler;
        if (interfaceC1121f != null) {
            return interfaceC1121f;
        }
        kotlin.jvm.internal.t.w("configHandler");
        return null;
    }

    public final Context g() {
        Context context = this.context;
        if (context != null) {
            return context;
        }
        kotlin.jvm.internal.t.w("context");
        return null;
    }

    public final Y3.a i() {
        Y3.a aVar = this.logger;
        if (aVar != null) {
            return aVar;
        }
        kotlin.jvm.internal.t.w("logger");
        return null;
    }

    public final X3.d k() {
        X3.d dVar = this.storage;
        if (dVar != null) {
            return dVar;
        }
        kotlin.jvm.internal.t.w("storage");
        return null;
    }

    public final Z l() {
        Z z4 = this.swidController;
        if (z4 != null) {
            return z4;
        }
        kotlin.jvm.internal.t.w("swidController");
        return null;
    }
}
