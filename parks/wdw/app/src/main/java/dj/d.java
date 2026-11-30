package dj;

import android.content.Context;
import android.content.SharedPreferences;
import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import java.util.ArrayList;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.WeakHashMap;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\"\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010%\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u0000 $2\u00020\u0001:\u0002,*B\u0019\b\u0001\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007B\u0011\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0006\u0010\bJ\u001f\u0010\u000e\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\t2\b\u0010\f\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\u000e\u0010\u000fJ'\u0010\u0011\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\t2\u0010\u0010\f\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u000b\u0018\u00010\u0010¢\u0006\u0004\b\u0011\u0010\u0012J\u001d\u0010\u0014\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u0013¢\u0006\u0004\b\u0014\u0010\u0015J\u001d\u0010\u0017\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u001d\u0010\u001a\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u0019¢\u0006\u0004\b\u001a\u0010\u001bJ\u001d\u0010\u001d\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u001c¢\u0006\u0004\b\u001d\u0010\u001eJ!\u0010 \u001a\u0004\u0018\u00010\u000b2\u0006\u0010\n\u001a\u00020\t2\b\u0010\u001f\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b \u0010!J/\u0010\"\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\u00102\u0006\u0010\n\u001a\u00020\t2\u0010\u0010\u001f\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u000b\u0018\u00010\u0010¢\u0006\u0004\b\"\u0010#J\u001d\u0010$\u001a\u00020\u00132\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u001f\u001a\u00020\u0013¢\u0006\u0004\b$\u0010%J\u001d\u0010&\u001a\u00020\u00162\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u001f\u001a\u00020\u0016¢\u0006\u0004\b&\u0010'J\u001d\u0010(\u001a\u00020\u00192\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u001f\u001a\u00020\u0019¢\u0006\u0004\b(\u0010)J\u001d\u0010*\u001a\u00020\u001c2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u001f\u001a\u00020\u001c¢\u0006\u0004\b*\u0010+J\u0015\u0010,\u001a\u00020\u001c2\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b,\u0010-J\u0015\u00100\u001a\u00020\r2\u0006\u0010/\u001a\u00020.¢\u0006\u0004\b0\u00101J!\u00104\u001a\u00020\r2\u0012\u00103\u001a\n\u0012\u0006\b\u0001\u0012\u00020\t02\"\u00020\t¢\u0006\u0004\b4\u00105J\r\u00106\u001a\u00020\r¢\u0006\u0004\b6\u00107J!\u0010:\u001a\u00020\r2\u0006\u00109\u001a\u0002082\b\u0010\n\u001a\u0004\u0018\u00010\u000bH\u0016¢\u0006\u0004\b:\u0010;R\u001c\u0010>\u001a\n <*\u0004\u0018\u000108088\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b,\u0010=R \u0010A\u001a\u000e\u0012\u0004\u0012\u00020.\u0012\u0004\u0012\u00020\u001c0?8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b*\u0010@R\u0014\u0010D\u001a\u00020B8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b(\u0010C¨\u0006E"}, d2 = {"Ldj/d;", "Landroid/content/SharedPreferences$OnSharedPreferenceChangeListener;", "Landroid/content/Context;", "applicationContext", "Ldj/b;", "oldPrefsMigration", "<init>", "(Landroid/content/Context;Ldj/b;)V", "(Landroid/content/Context;)V", "Ldj/c;", "key", ResidentOffersDataFactory.EMPTY_STRING, "value", ResidentOffersDataFactory.EMPTY_STRING, "l", "(Ldj/c;Ljava/lang/String;)V", ResidentOffersDataFactory.EMPTY_STRING, "m", "(Ldj/c;Ljava/util/Set;)V", ResidentOffersDataFactory.EMPTY_STRING, "j", "(Ldj/c;I)V", ResidentOffersDataFactory.EMPTY_STRING, "k", "(Ldj/c;J)V", ResidentOffersDataFactory.EMPTY_STRING, "i", "(Ldj/c;F)V", ResidentOffersDataFactory.EMPTY_STRING, "h", "(Ldj/c;Z)V", "defValue", "f", "(Ldj/c;Ljava/lang/String;)Ljava/lang/String;", "g", "(Ldj/c;Ljava/util/Set;)Ljava/util/Set;", "d", "(Ldj/c;I)I", "e", "(Ldj/c;J)J", "c", "(Ldj/c;F)F", "b", "(Ldj/c;Z)Z", "a", "(Ldj/c;)Z", "Ldj/d$b;", "listener", "n", "(Ldj/d$b;)V", ResidentOffersDataFactory.EMPTY_STRING, "keys", "o", "([Ldj/c;)V", "p", "()V", "Landroid/content/SharedPreferences;", "sharedPreferences", "onSharedPreferenceChanged", "(Landroid/content/SharedPreferences;Ljava/lang/String;)V", "kotlin.jvm.PlatformType", "Landroid/content/SharedPreferences;", "sharedPref", ResidentOffersDataFactory.EMPTY_STRING, "Ljava/util/Map;", "listeners", "Lcj/c;", "Lcj/c;", "logger", "core_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nPreferencesStore.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PreferencesStore.kt\ncom/contentsquare/android/core/features/preferences/PreferencesStore\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n+ 4 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,277:1\n1#2:278\n3792#3:279\n4307#3,2:280\n1855#4,2:282\n1855#4,2:284\n*S KotlinDebug\n*F\n+ 1 PreferencesStore.kt\ncom/contentsquare/android/core/features/preferences/PreferencesStore\n*L\n245#1:279\n245#1:280,2\n246#1:282,2\n261#1:284,2\n*E\n"})
public final class d implements SharedPreferences.OnSharedPreferenceChangeListener {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final SharedPreferences sharedPref;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    private final Map<b, Boolean> listeners;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @NotNull
    private final cj.c logger;

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Ldj/d$b;", ResidentOffersDataFactory.EMPTY_STRING, "Ldj/c;", "key", ResidentOffersDataFactory.EMPTY_STRING, "l", "(Ldj/c;)V", "core_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public interface b {
        void l(c key);
    }

    public d(Context context, dj.b bVar) {
        Intrinsics.checkNotNullParameter(context, "applicationContext");
        Intrinsics.checkNotNullParameter(bVar, "oldPrefsMigration");
        SharedPreferences sharedPreferences = context.getSharedPreferences("CONTENTSQUARE_SHARED_PREFS", 0);
        this.sharedPref = sharedPreferences;
        this.listeners = new WeakHashMap();
        this.logger = new cj.c("PreferencesStore");
        Intrinsics.checkNotNullExpressionValue(sharedPreferences, "sharedPref");
        bVar.e(context, sharedPreferences);
        sharedPreferences.registerOnSharedPreferenceChangeListener(this);
    }

    public final boolean a(c key) {
        Intrinsics.checkNotNullParameter(key, "key");
        return this.sharedPref.contains(key.name());
    }

    public final boolean b(c key, boolean defValue) {
        Intrinsics.checkNotNullParameter(key, "key");
        return this.sharedPref.getBoolean(key.name(), defValue);
    }

    public final float c(c key, float defValue) {
        Intrinsics.checkNotNullParameter(key, "key");
        return this.sharedPref.getFloat(key.name(), defValue);
    }

    public final int d(c key, int defValue) {
        Intrinsics.checkNotNullParameter(key, "key");
        return this.sharedPref.getInt(key.name(), defValue);
    }

    public final long e(c key, long defValue) {
        Intrinsics.checkNotNullParameter(key, "key");
        return this.sharedPref.getLong(key.name(), defValue);
    }

    @Nullable
    public final String f(c key, String defValue) {
        Intrinsics.checkNotNullParameter(key, "key");
        return this.sharedPref.getString(key.name(), defValue);
    }

    @Nullable
    public final Set<String> g(c key, Set<String> defValue) {
        Intrinsics.checkNotNullParameter(key, "key");
        return this.sharedPref.getStringSet(key.name(), defValue);
    }

    public final void h(c key, boolean value) {
        Intrinsics.checkNotNullParameter(key, "key");
        this.sharedPref.edit().putBoolean(key.name(), value).apply();
    }

    public final void i(c key, float value) {
        Intrinsics.checkNotNullParameter(key, "key");
        this.sharedPref.edit().putFloat(key.name(), value).apply();
    }

    public final void j(c key, int value) {
        Intrinsics.checkNotNullParameter(key, "key");
        this.sharedPref.edit().putInt(key.name(), value).apply();
    }

    public final void k(c key, long value) {
        Intrinsics.checkNotNullParameter(key, "key");
        this.sharedPref.edit().putLong(key.name(), value).apply();
    }

    public final void l(c key, String value) {
        Intrinsics.checkNotNullParameter(key, "key");
        this.sharedPref.edit().putString(key.name(), value).apply();
    }

    public final void m(c key, Set<String> value) {
        Intrinsics.checkNotNullParameter(key, "key");
        this.sharedPref.edit().putStringSet(key.name(), value).apply();
    }

    public final void n(b listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        synchronized (this.listeners) {
            this.listeners.put(listener, Boolean.TRUE);
            Unit unit = Unit.INSTANCE;
        }
    }

    public final void o(c... keys) {
        Intrinsics.checkNotNullParameter(keys, "keys");
        SharedPreferences.Editor editorEdit = this.sharedPref.edit();
        for (c cVar : keys) {
            editorEdit.remove(cVar.name());
        }
        editorEdit.apply();
    }

    @Override // android.content.SharedPreferences.OnSharedPreferenceChangeListener
    public void onSharedPreferenceChanged(SharedPreferences sharedPreferences, String key) {
        Intrinsics.checkNotNullParameter(sharedPreferences, "sharedPreferences");
        if (key != null) {
            synchronized (this.listeners) {
                try {
                    try {
                        c cVarValueOf = c.valueOf(key);
                        Iterator it = CollectionsKt.toHashSet(this.listeners.keySet()).iterator();
                        while (it.hasNext()) {
                            ((b) it.next()).l(cVarValueOf);
                        }
                        Unit unit = Unit.INSTANCE;
                    } catch (IllegalArgumentException e) {
                        this.logger.m(e, "Key '" + key + "' is not a preference store entry");
                    } catch (ConcurrentModificationException e2) {
                        this.logger.m(e2, "ConcurrentModificationException during PreferenceStore listener call");
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
    }

    public final void p() {
        SharedPreferences.Editor editorEdit = this.sharedPref.edit();
        c[] cVarArrValues = c.values();
        ArrayList arrayList = new ArrayList();
        for (c cVar : cVarArrValues) {
            if (cVar.getIsGdpr()) {
                arrayList.add(cVar);
            }
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            editorEdit.remove(((c) it.next()).name());
        }
        editorEdit.apply();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public d(Context context) {
        this(context, new dj.b());
        Intrinsics.checkNotNullParameter(context, "applicationContext");
    }
}
