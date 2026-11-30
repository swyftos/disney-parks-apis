package dj;

import android.content.Context;
import android.content.SharedPreferences;
import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0000\u0018\u0000 \u00152\u00020\u0001:\u0005\u0015\u001a\u000b\t\u0019B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\nJ\u001f\u0010\u000b\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u000b\u0010\nJ/\u0010\u0012\u001a\u00020\b2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0015\u001a\u00020\b2\u0006\u0010\u0014\u001a\u00020\fH\u0002¢\u0006\u0004\b\u0015\u0010\u0016J#\u0010\u001a\u001a\u00020\b2\u0006\u0010\u0014\u001a\u00020\f2\n\u0010\u0019\u001a\u00060\u0017j\u0002`\u0018H\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\u001d\u0010\u0019\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u001c\u001a\u00020\u000e¢\u0006\u0004\b\u0019\u0010\u001d¨\u0006\u001e"}, d2 = {"Ldj/b;", ResidentOffersDataFactory.EMPTY_STRING, "<init>", "()V", "Landroid/content/Context;", "context", "Landroid/content/SharedPreferences$Editor;", "prefStoreEditor", ResidentOffersDataFactory.EMPTY_STRING, "d", "(Landroid/content/Context;Landroid/content/SharedPreferences$Editor;)V", "c", ResidentOffersDataFactory.EMPTY_STRING, "oldPrefsName", "Landroid/content/SharedPreferences;", "oldPrefs", "Ldj/b$c;", "oldKey", "f", "(Ljava/lang/String;Landroid/content/SharedPreferences;Ldj/b$c;Landroid/content/SharedPreferences$Editor;)V", "message", "a", "(Ljava/lang/String;)V", "Ljava/lang/Exception;", "Lkotlin/Exception;", "e", "b", "(Ljava/lang/String;Ljava/lang/Exception;)V", "prefStoreSharedPref", "(Landroid/content/Context;Landroid/content/SharedPreferences;)V", "core_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@Instrumented
public final class b {

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0017\u0010\t\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\bR\u0017\u0010\n\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u0006\u001a\u0004\b\u0005\u0010\bR\u0017\u0010\r\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u000b\u0010\u0006\u001a\u0004\b\f\u0010\bR\u0017\u0010\u000f\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u0006\u001a\u0004\b\u000b\u0010\b¨\u0006\u0010"}, d2 = {"Ldj/b$a;", ResidentOffersDataFactory.EMPTY_STRING, "<init>", "()V", "Ldj/b$c;", "b", "Ldj/b$c;", "c", "()Ldj/b$c;", "OPTOUT_DATA", "LAST_EVENT_TIMESTAMP_KEY", "d", "a", "IS_HIDE_EVENT_PENDING_KEY", "e", "SCHEDULED_APP_HIDE_EVENT_KEY", "core_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class a {

        @NotNull
        public static final a a = new a();

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        @NotNull
        private static final c OPTOUT_DATA;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        @NotNull
        private static final c LAST_EVENT_TIMESTAMP_KEY;

        /* JADX INFO: renamed from: d, reason: from kotlin metadata */
        @NotNull
        private static final c IS_HIDE_EVENT_PENDING_KEY;

        /* JADX INFO: renamed from: e, reason: from kotlin metadata */
        @NotNull
        private static final c SCHEDULED_APP_HIDE_EVENT_KEY;

        static {
            d dVar = d.BOOLEAN;
            OPTOUT_DATA = new c(dVar, "optout_data_collection", "dacf8be919a342da6b9726a3c3e6ab27", dj.c.IS_OPT_OUT);
            LAST_EVENT_TIMESTAMP_KEY = new c(d.LONG, "last_event_timestamp", "b979faa093058ea41897894dc2cfbb42", dj.c.LAST_EVENT_TIMESTAMP);
            IS_HIDE_EVENT_PENDING_KEY = new c(dVar, "is_hide_event_pending", "53ad207c8331f3770f3c39fc16eabf90", dj.c.IS_HIDE_EVENT_PENDING);
            SCHEDULED_APP_HIDE_EVENT_KEY = new c(d.STRING, "scheduled_app_hide_event", "9034f57360cfc17846093bfbb15f84d3", dj.c.SCHEDULED_APP_HIDE_EVENT);
        }

        private a() {
        }

        @NotNull
        public final c a() {
            return IS_HIDE_EVENT_PENDING_KEY;
        }

        @NotNull
        public final c b() {
            return LAST_EVENT_TIMESTAMP_KEY;
        }

        @NotNull
        public final c c() {
            return OPTOUT_DATA;
        }

        @NotNull
        public final c d() {
            return SCHEDULED_APP_HIDE_EVENT_KEY;
        }
    }

    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000e\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000eR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u000f\u0010\u0011R\u0017\u0010\u0006\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0010\u001a\u0004\b\u000b\u0010\u0011R\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\r\u0010\u0013\u001a\u0004\b\u0012\u0010\u0014¨\u0006\u0015"}, d2 = {"Ldj/b$c;", ResidentOffersDataFactory.EMPTY_STRING, "Ldj/b$d;", "prefType", ResidentOffersDataFactory.EMPTY_STRING, "name", "md5hash", "Ldj/c;", "newKey", "<init>", "(Ldj/b$d;Ljava/lang/String;Ljava/lang/String;Ldj/c;)V", "a", "Ldj/b$d;", "d", "()Ldj/b$d;", "b", "Ljava/lang/String;", "()Ljava/lang/String;", "c", "Ldj/c;", "()Ldj/c;", "core_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class c {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        @NotNull
        private final d prefType;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        @NotNull
        private final String name;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        @NotNull
        private final String md5hash;

        /* JADX INFO: renamed from: d, reason: from kotlin metadata */
        @NotNull
        private final dj.c newKey;

        public c(d dVar, String str, String str2, dj.c cVar) {
            Intrinsics.checkNotNullParameter(dVar, "prefType");
            Intrinsics.checkNotNullParameter(str, "name");
            Intrinsics.checkNotNullParameter(str2, "md5hash");
            Intrinsics.checkNotNullParameter(cVar, "newKey");
            this.prefType = dVar;
            this.name = str;
            this.md5hash = str2;
            this.newKey = cVar;
        }

        @NotNull
        /* JADX INFO: renamed from: a, reason: from getter */
        public final String getMd5hash() {
            return this.md5hash;
        }

        @NotNull
        /* JADX INFO: renamed from: b, reason: from getter */
        public final String getName() {
            return this.name;
        }

        @NotNull
        /* JADX INFO: renamed from: c, reason: from getter */
        public final dj.c getNewKey() {
            return this.newKey;
        }

        @NotNull
        /* JADX INFO: renamed from: d, reason: from getter */
        public final d getPrefType() {
            return this.prefType;
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\b"}, d2 = {"Ldj/b$d;", ResidentOffersDataFactory.EMPTY_STRING, "<init>", "(Ljava/lang/String;I)V", "BOOLEAN", "INT", "LONG", "STRING", "core_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public enum d {
        BOOLEAN,
        INT,
        LONG,
        STRING
    }

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0017\u0010\t\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\bR\u0017\u0010\u000b\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\n\u0010\u0006\u001a\u0004\b\u0005\u0010\b¨\u0006\f"}, d2 = {"Ldj/b$e;", ResidentOffersDataFactory.EMPTY_STRING, "<init>", "()V", "Ldj/b$c;", "b", "Ldj/b$c;", "a", "()Ldj/b$c;", "LAST_SEGMENT", "c", "TRACKABLE", "core_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class e {

        @NotNull
        public static final e a = new e();

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        @NotNull
        private static final c LAST_SEGMENT = new c(d.INT, "last_segment", "d1cd941e9361399f0433d63e6f7d7c76", dj.c.LAST_SEGMENT);

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        @NotNull
        private static final c TRACKABLE = new c(d.BOOLEAN, "trackable", "41acbd06dbc9316d28c0db48b144aaf8", dj.c.IS_TRACKABLE);

        private e() {
        }

        @NotNull
        public final c a() {
            return LAST_SEGMENT;
        }

        @NotNull
        public final c b() {
            return TRACKABLE;
        }
    }

    @Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
    public /* synthetic */ class f {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[d.values().length];
            try {
                iArr[d.BOOLEAN.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[d.INT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[d.LONG.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[d.STRING.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            a = iArr;
        }
    }

    private final void a(String message) {
    }

    private final void b(String message, Exception e2) {
        LogInstrumentation.e("CSLIB|OldPrefsMigration", message, e2);
    }

    private final void c(Context context, SharedPreferences.Editor prefStoreEditor) {
        SharedPreferences sharedPreferences = context.getSharedPreferences("cs_app", 0);
        Map<String, ?> all = sharedPreferences.getAll();
        Intrinsics.checkNotNullExpressionValue(all, "oldPrefs.all");
        if (all.isEmpty()) {
            return;
        }
        a("Migrating cs_app");
        a aVar = a.a;
        for (c cVar : CollectionsKt.listOf(new c[]{aVar.c(), aVar.b(), aVar.a(), aVar.d()})) {
            Intrinsics.checkNotNullExpressionValue(sharedPreferences, "oldPrefs");
            f("cs_app", sharedPreferences, cVar, prefStoreEditor);
        }
        sharedPreferences.edit().clear().apply();
        a("Old prefs cs_app cleared.");
    }

    private final void d(Context context, SharedPreferences.Editor prefStoreEditor) {
        SharedPreferences sharedPreferences = context.getSharedPreferences("cs", 0);
        Map<String, ?> all = sharedPreferences.getAll();
        Intrinsics.checkNotNullExpressionValue(all, "oldPrefs.all");
        if (all.isEmpty()) {
            return;
        }
        a("Migrating cs");
        e eVar = e.a;
        for (c cVar : CollectionsKt.listOf(new c[]{eVar.b(), eVar.a()})) {
            Intrinsics.checkNotNullExpressionValue(sharedPreferences, "oldPrefs");
            f("cs", sharedPreferences, cVar, prefStoreEditor);
        }
        sharedPreferences.edit().clear().apply();
        a("Old prefs cs cleared.");
    }

    private final void f(String oldPrefsName, SharedPreferences oldPrefs, c oldKey, SharedPreferences.Editor prefStoreEditor) {
        dj.c newKey = oldKey.getNewKey();
        try {
            if (oldPrefs.contains(oldKey.getMd5hash())) {
                int i = f.a[oldKey.getPrefType().ordinal()];
                if (i == 1) {
                    boolean z = oldPrefs.getBoolean(oldKey.getMd5hash(), false);
                    a("Migrating " + oldPrefsName + ' ' + oldKey.getName() + " -> " + newKey + ": " + z);
                    prefStoreEditor.putBoolean(newKey.name(), z);
                    return;
                }
                if (i == 2) {
                    int i2 = oldPrefs.getInt(oldKey.getMd5hash(), 0);
                    a("Migrating " + oldPrefsName + ' ' + oldKey.getName() + " -> " + newKey + ": " + i2);
                    prefStoreEditor.putInt(newKey.name(), i2);
                    return;
                }
                if (i == 3) {
                    long j = oldPrefs.getLong(oldKey.getMd5hash(), 0L);
                    a("Migrating " + oldPrefsName + ' ' + oldKey.getName() + " -> " + newKey + ": " + j);
                    prefStoreEditor.putLong(newKey.name(), j);
                    return;
                }
                if (i != 4) {
                    return;
                }
                String string = oldPrefs.getString(oldKey.getMd5hash(), ResidentOffersDataFactory.EMPTY_STRING);
                a("Migrating " + oldPrefsName + ' ' + oldKey.getName() + " -> " + newKey + ": " + string);
                prefStoreEditor.putString(newKey.name(), string);
            }
        } catch (Exception e2) {
            b("Migrating " + oldPrefsName + ' ' + oldKey.getName() + " -> " + newKey, e2);
        }
    }

    public final void e(Context context, SharedPreferences prefStoreSharedPref) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(prefStoreSharedPref, "prefStoreSharedPref");
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (prefStoreSharedPref.getBoolean("IS_MIGRATED_FROM_PREFS_HELPER", false)) {
            return;
        }
        a("Checking for old preferences migration ...");
        SharedPreferences.Editor editorEdit = prefStoreSharedPref.edit();
        editorEdit.putBoolean("IS_MIGRATED_FROM_PREFS_HELPER", true);
        Intrinsics.checkNotNullExpressionValue(editorEdit, "editor");
        d(context, editorEdit);
        c(context, editorEdit);
        editorEdit.apply();
        a("Migration done in " + (System.currentTimeMillis() - jCurrentTimeMillis) + " ms.");
    }
}
