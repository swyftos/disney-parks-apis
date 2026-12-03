package p123z0;

import A0.i;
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
import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.l;
import kotlin.jvm.internal.t;
import p118y0.c;
import za.G;
import za.s;

/* JADX INFO: compiled from: SharedPreferencesMigration.android.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\"\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0007\u001a5\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00020\u0004H\u0007¢\u0006\u0004\b\b\u0010\t\u001a1\u0010\u000e\u001a$\b\u0001\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u0007\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\f\u0012\u0006\u0012\u0004\u0018\u00010\r0\nH\u0002¢\u0006\u0004\b\u000e\u0010\u000f\u001a9\u0010\u0012\u001a\u001e\b\u0001\u0012\u0004\u0012\u00020\u0007\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00110\f\u0012\u0006\u0012\u0004\u0018\u00010\r0\u00102\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00020\u0004H\u0002¢\u0006\u0004\b\u0012\u0010\u0013\" \u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00020\u00048\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\b\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016¨\u0006\u0018"}, d2 = {"Landroid/content/Context;", "context", "", "sharedPreferencesName", "", "keysToMigrate", "Ly0/a;", "LA0/f;", "a", "(Landroid/content/Context;Ljava/lang/String;Ljava/util/Set;)Ly0/a;", "Lkotlin/Function3;", "Ly0/c;", "LCa/e;", "", "d", "()LKa/q;", "Lkotlin/Function2;", "", "e", "(Ljava/util/Set;)LKa/p;", "Ljava/util/Set;", "c", "()Ljava/util/Set;", "MIGRATE_ALL_KEYS", "datastore-preferences_release"}, k = 2, mv = {1, e.BYTES_FIELD_NUMBER, 0}, xi = 48)
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Set<String> f21789a = new LinkedHashSet();

    /* JADX INFO: compiled from: SharedPreferencesMigration.android.kt */
    @kotlin.coroutines.jvm.internal.f(c = "androidx.datastore.preferences.SharedPreferencesMigrationKt$getMigrationFunction$1", f = "SharedPreferencesMigration.android.kt", l = {}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\u008a@¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Ly0/c;", "sharedPrefs", "LA0/f;", "currentData", "<anonymous>", "(Ly0/c;LA0/f;)LA0/f;"}, k = 3, mv = {1, e.BYTES_FIELD_NUMBER, 0})
    static final class a extends l implements q<c, A0.f, e<? super A0.f>, Object> {

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        int f21790j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        /* synthetic */ Object f21791k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        /* synthetic */ Object f21792l;

        a(e<? super a> eVar) {
            super(3, eVar);
        }

        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final Object invoke(c cVar, A0.f fVar, e<? super A0.f> eVar) {
            a aVar = new a(eVar);
            aVar.f21791k = cVar;
            aVar.f21792l = fVar;
            return aVar.invokeSuspend(G.a);
        }

        public final Object invokeSuspend(Object obj) {
            Da.b.f();
            if (this.f21790j != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            s.b(obj);
            c cVar = (c) this.f21791k;
            A0.f fVar = (A0.f) this.f21792l;
            Set<A0.f.a<?>> setKeySet = fVar.a().keySet();
            ArrayList arrayList = new ArrayList(kotlin.collections.q.v(setKeySet, 10));
            Iterator<T> it = setKeySet.iterator();
            while (it.hasNext()) {
                arrayList.add(((A0.f.a) it.next()).getName());
            }
            Map<String, Object> mapB = cVar.b();
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            for (Map.Entry<String, Object> entry : mapB.entrySet()) {
                if (!arrayList.contains(entry.getKey())) {
                    linkedHashMap.put(entry.getKey(), entry.getValue());
                }
            }
            A0.c cVarD = fVar.d();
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
                    A0.f.a<Set<String>> aVarH = i.h(str);
                    t.d(value, "null cannot be cast to non-null type kotlin.collections.Set<kotlin.String>");
                    cVarD.k(aVarH, (Set) value);
                }
            }
            return cVarD.e();
        }
    }

    /* JADX INFO: compiled from: SharedPreferencesMigration.android.kt */
    @kotlin.coroutines.jvm.internal.f(c = "androidx.datastore.preferences.SharedPreferencesMigrationKt$getShouldRunMigration$1", f = "SharedPreferencesMigration.android.kt", l = {}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u008a@¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"LA0/f;", "prefs", "", "<anonymous>", "(LA0/f;)Z"}, k = 3, mv = {1, e.BYTES_FIELD_NUMBER, 0})
    static final class b extends l implements p<A0.f, e<? super Boolean>, Object> {

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        int f21793j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        /* synthetic */ Object f21794k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        final /* synthetic */ Set<String> f21795l;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(Set<String> set, e<? super b> eVar) {
            super(2, eVar);
            this.f21795l = set;
        }

        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final Object invoke(A0.f fVar, e<? super Boolean> eVar) {
            return create(fVar, eVar).invokeSuspend(G.a);
        }

        public final e<G> create(Object obj, e<?> eVar) {
            b bVar = new b(this.f21795l, eVar);
            bVar.f21794k = obj;
            return bVar;
        }

        public final Object invokeSuspend(Object obj) {
            Da.b.f();
            if (this.f21793j != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            s.b(obj);
            Set<A0.f.a<?>> setKeySet = ((A0.f) this.f21794k).a().keySet();
            ArrayList arrayList = new ArrayList(kotlin.collections.q.v(setKeySet, 10));
            Iterator<T> it = setKeySet.iterator();
            while (it.hasNext()) {
                arrayList.add(((A0.f.a) it.next()).getName());
            }
            boolean z4 = true;
            if (this.f21795l != f.c()) {
                Set<String> set = this.f21795l;
                if (set == null || !set.isEmpty()) {
                    Iterator<T> it2 = set.iterator();
                    while (it2.hasNext()) {
                        if (!arrayList.contains((String) it2.next())) {
                        }
                    }
                    z4 = false;
                } else {
                    z4 = false;
                }
            }
            return kotlin.coroutines.jvm.internal.b.a(z4);
        }
    }

    public static final p118y0.a<A0.f> a(Context context, String str, Set<String> set) {
        t.f(context, "context");
        t.f(str, "sharedPreferencesName");
        t.f(set, "keysToMigrate");
        return set == f21789a ? new p118y0.a<>(context, str, null, e(set), d(), 4, null) : new p118y0.a<>(context, str, set, e(set), d());
    }

    public static /* synthetic */ p118y0.a b(Context context, String str, Set set, int i5, Object obj) {
        if ((i5 & 4) != 0) {
            set = f21789a;
        }
        return a(context, str, set);
    }

    public static final Set<String> c() {
        return f21789a;
    }

    private static final q<c, A0.f, e<? super A0.f>, Object> d() {
        return new a(null);
    }

    private static final p<A0.f, e<? super Boolean>, Object> e(Set<String> set) {
        return new b(set, null);
    }
}
