package p314y0;

import Ca.e;
import Ka.p;
import Ka.q;
import android.content.Context;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;
import p144kotlin.Metadata;
import p144kotlin.collections.C4423q;
import p144kotlin.coroutines.jvm.internal.l;
import p144kotlin.jvm.internal.C4448t;
import p301x0.c;
import p327z0.i;
import p337za.G;
import p337za.s;

/* JADX INFO: compiled from: SharedPreferencesMigration.android.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\"\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0007\u001a5\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00020\u0004H\u0007¢\u0006\u0004\b\b\u0010\t\u001a1\u0010\u000e\u001a$\b\u0001\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u0007\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\f\u0012\u0006\u0012\u0004\u0018\u00010\r0\nH\u0002¢\u0006\u0004\b\u000e\u0010\u000f\u001a9\u0010\u0012\u001a\u001e\b\u0001\u0012\u0004\u0012\u00020\u0007\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00110\f\u0012\u0006\u0012\u0004\u0018\u00010\r0\u00102\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00020\u0004H\u0002¢\u0006\u0004\b\u0012\u0010\u0013\" \u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00020\u00048\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\b\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016¨\u0006\u0018"}, d2 = {"Landroid/content/Context;", "context", "", "sharedPreferencesName", "", "keysToMigrate", "Lx0/a;", "Lz0/f;", "a", "(Landroid/content/Context;Ljava/lang/String;Ljava/util/Set;)Lx0/a;", "Lkotlin/Function3;", "Lx0/c;", "LCa/e;", "", "d", "()LKa/q;", "Lkotlin/Function2;", "", "e", "(Ljava/util/Set;)LKa/p;", "Ljava/util/Set;", "c", "()Ljava/util/Set;", "MIGRATE_ALL_KEYS", "datastore-preferences_release"}, k = 2, mv = {1, e.BYTES_FIELD_NUMBER, 0}, xi = 48)
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Set<String> f60808a = new LinkedHashSet();

    /* JADX INFO: compiled from: SharedPreferencesMigration.android.kt */
    @p144kotlin.coroutines.jvm.internal.f(c = "androidx.datastore.preferences.SharedPreferencesMigrationKt$getMigrationFunction$1", f = "SharedPreferencesMigration.android.kt", l = {}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\u008a@¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lx0/c;", "sharedPrefs", "Lz0/f;", "currentData", "<anonymous>", "(Lx0/c;Lz0/f;)Lz0/f;"}, k = 3, mv = {1, e.BYTES_FIELD_NUMBER, 0})
    static final class a extends l implements q<c, p327z0.f, e<? super p327z0.f>, Object> {

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        int f60809j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        /* synthetic */ Object f60810k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        /* synthetic */ Object f60811l;

        a(e<? super a> eVar) {
            super(3, eVar);
        }

        @Override // Ka.q
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final Object invoke(c cVar, p327z0.f fVar, e<? super p327z0.f> eVar) {
            a aVar = new a(eVar);
            aVar.f60810k = cVar;
            aVar.f60811l = fVar;
            return aVar.invokeSuspend(G.f62060a);
        }

        @Override // p144kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Da.b.f();
            if (this.f60809j != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            s.b(obj);
            c cVar = (c) this.f60810k;
            p327z0.f fVar = (p327z0.f) this.f60811l;
            Set<z0.f.a<?>> setKeySet = fVar.a().keySet();
            ArrayList arrayList = new ArrayList(C4423q.v(setKeySet, 10));
            Iterator<T> it = setKeySet.iterator();
            while (it.hasNext()) {
                arrayList.add(((z0.f.a) it.next()).getName());
            }
            Map<String, Object> mapB = cVar.b();
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            for (Map.Entry<String, Object> entry : mapB.entrySet()) {
                if (!arrayList.contains(entry.getKey())) {
                    linkedHashMap.put(entry.getKey(), entry.getValue());
                }
            }
            p327z0.c cVarD = fVar.d();
            for (Map.Entry entry2 : linkedHashMap.entrySet()) {
                String str = (String) entry2.getKey();
                Object value = entry2.getValue();
                if (value instanceof Boolean) {
                    cVarD.k(i.a(str), value);
                } else if (value instanceof Float) {
                    cVarD.k(i.d(str), value);
                } else if (value instanceof Integer) {
                    cVarD.k(i.e(str), value);
                } else if (value instanceof Long) {
                    cVarD.k(i.f(str), value);
                } else if (value instanceof String) {
                    cVarD.k(i.g(str), value);
                } else if (value instanceof Set) {
                    z0.f.a<Set<String>> aVarH = i.h(str);
                    C4448t.d(value, "null cannot be cast to non-null type kotlin.collections.Set<kotlin.String>");
                    cVarD.k(aVarH, (Set) value);
                }
            }
            return cVarD.e();
        }
    }

    /* JADX INFO: compiled from: SharedPreferencesMigration.android.kt */
    @p144kotlin.coroutines.jvm.internal.f(c = "androidx.datastore.preferences.SharedPreferencesMigrationKt$getShouldRunMigration$1", f = "SharedPreferencesMigration.android.kt", l = {}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u008a@¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lz0/f;", "prefs", "", "<anonymous>", "(Lz0/f;)Z"}, k = 3, mv = {1, e.BYTES_FIELD_NUMBER, 0})
    static final class b extends l implements p<p327z0.f, e<? super Boolean>, Object> {

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        int f60812j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        /* synthetic */ Object f60813k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        final /* synthetic */ Set<String> f60814l;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(Set<String> set, e<? super b> eVar) {
            super(2, eVar);
            this.f60814l = set;
        }

        @Override // Ka.p
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final Object invoke(p327z0.f fVar, e<? super Boolean> eVar) {
            return ((b) create(fVar, eVar)).invokeSuspend(G.f62060a);
        }

        @Override // p144kotlin.coroutines.jvm.internal.a
        public final e<G> create(Object obj, e<?> eVar) {
            b bVar = new b(this.f60814l, eVar);
            bVar.f60813k = obj;
            return bVar;
        }

        @Override // p144kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Da.b.f();
            if (this.f60812j != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            s.b(obj);
            Set<z0.f.a<?>> setKeySet = ((p327z0.f) this.f60813k).a().keySet();
            ArrayList arrayList = new ArrayList(C4423q.v(setKeySet, 10));
            Iterator<T> it = setKeySet.iterator();
            while (it.hasNext()) {
                arrayList.add(((z0.f.a) it.next()).getName());
            }
            boolean z10 = true;
            if (this.f60814l != f.c()) {
                Set<String> set = this.f60814l;
                if (set == null || !set.isEmpty()) {
                    Iterator<T> it2 = set.iterator();
                    while (it2.hasNext()) {
                        if (!arrayList.contains((String) it2.next())) {
                        }
                    }
                    z10 = false;
                } else {
                    z10 = false;
                }
            }
            return p144kotlin.coroutines.jvm.internal.b.a(z10);
        }
    }

    public static final p301x0.a<p327z0.f> a(Context context, String sharedPreferencesName, Set<String> keysToMigrate) {
        C4448t.f(context, "context");
        C4448t.f(sharedPreferencesName, "sharedPreferencesName");
        C4448t.f(keysToMigrate, "keysToMigrate");
        if (keysToMigrate != f60808a) {
            return new p301x0.a<>(context, sharedPreferencesName, keysToMigrate, e(keysToMigrate), d());
        }
        return new p301x0.a<>(context, sharedPreferencesName, null, e(keysToMigrate), d(), 4, null);
    }

    public static /* synthetic */ p301x0.a b(Context context, String str, Set set, int i10, Object obj) {
        if ((i10 & 4) != 0) {
            set = f60808a;
        }
        return a(context, str, set);
    }

    public static final Set<String> c() {
        return f60808a;
    }

    private static final q<c, p327z0.f, e<? super p327z0.f>, Object> d() {
        return new a(null);
    }

    private static final p<p327z0.f, e<? super Boolean>, Object> e(Set<String> set) {
        return new b(set, null);
    }
}
