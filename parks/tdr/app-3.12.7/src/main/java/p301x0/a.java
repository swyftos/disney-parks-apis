package p301x0;

import Ka.p;
import Ka.q;
import android.content.Context;
import android.content.SharedPreferences;
import java.io.IOException;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import p144kotlin.Metadata;
import p144kotlin.collections.C4423q;
import p144kotlin.coroutines.jvm.internal.f;
import p144kotlin.coroutines.jvm.internal.l;
import p144kotlin.jvm.internal.AbstractC4450v;
import p144kotlin.jvm.internal.C4440k;
import p144kotlin.jvm.internal.C4448t;
import p275v0.InterfaceC5346f;
import p314y0.e;
import p337za.G;
import p337za.k;
import p337za.s;

/* JADX INFO: compiled from: SharedPreferencesMigration.android.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\"\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010#\n\u0002\b\u0004\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u0002:\u0001\u001fB\u0089\u0001\b\u0002\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012$\b\u0002\u0010\r\u001a\u001e\b\u0001\u0012\u0004\u0012\u00028\u0000\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0\n\u0012\u0006\u0012\u0004\u0018\u00010\f0\t\u0012(\u0010\u0010\u001a$\b\u0001\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00028\u0000\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\n\u0012\u0006\u0012\u0004\u0018\u00010\f0\u000e\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011\u0012\b\u0010\u0013\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\u0014\u0010\u0015By\b\u0017\u0012\u0006\u0010\u0012\u001a\u00020\u0011\u0012\u0006\u0010\u0016\u001a\u00020\u0007\u0012\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012$\b\u0002\u0010\r\u001a\u001e\b\u0001\u0012\u0004\u0012\u00028\u0000\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0\n\u0012\u0006\u0012\u0004\u0018\u00010\f0\t\u0012(\u0010\u0010\u001a$\b\u0001\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00028\u0000\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\n\u0012\u0006\u0012\u0004\u0018\u00010\f0\u000e¢\u0006\u0004\b\u0014\u0010\u0017J\u001f\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0013\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u0018\u0010\u001c\u001a\u00020\u000b2\u0006\u0010\u001b\u001a\u00028\u0000H\u0096@¢\u0006\u0004\b\u001c\u0010\u001dJ\u0018\u0010\u001e\u001a\u00028\u00002\u0006\u0010\u001b\u001a\u00028\u0000H\u0096@¢\u0006\u0004\b\u001e\u0010\u001dJ\u0010\u0010\u001f\u001a\u00020\u0018H\u0096@¢\u0006\u0004\b\u001f\u0010 R0\u0010\r\u001a\u001e\b\u0001\u0012\u0004\u0012\u00028\u0000\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0\n\u0012\u0006\u0012\u0004\u0018\u00010\f0\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010!R6\u0010\u0010\u001a$\b\u0001\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00028\u0000\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\n\u0012\u0006\u0012\u0004\u0018\u00010\f0\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\"R\u0016\u0010\u0012\u001a\u0004\u0018\u00010\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010#R\u0016\u0010\u0013\u001a\u0004\u0018\u00010\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010$R\u001b\u0010(\u001a\u00020\u00048BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b%\u0010&\u001a\u0004\b%\u0010'R\u001c\u0010,\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010)8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b*\u0010+¨\u0006-"}, d2 = {"Lx0/a;", "T", "Lv0/f;", "Lkotlin/Function0;", "Landroid/content/SharedPreferences;", "produceSharedPreferences", "", "", "keysToMigrate", "Lkotlin/Function2;", "LCa/e;", "", "", "shouldRunMigration", "Lkotlin/Function3;", "Lx0/c;", "migrate", "Landroid/content/Context;", "context", "name", "<init>", "(LKa/a;Ljava/util/Set;LKa/p;LKa/q;Landroid/content/Context;Ljava/lang/String;)V", "sharedPreferencesName", "(Landroid/content/Context;Ljava/lang/String;Ljava/util/Set;LKa/p;LKa/q;)V", "Lza/G;", "d", "(Landroid/content/Context;Ljava/lang/String;)V", "currentData", "b", "(Ljava/lang/Object;LCa/e;)Ljava/lang/Object;", "a", "c", "(LCa/e;)Ljava/lang/Object;", "LKa/p;", "LKa/q;", "Landroid/content/Context;", "Ljava/lang/String;", "e", "Lza/k;", "()Landroid/content/SharedPreferences;", "sharedPrefs", "", "f", "Ljava/util/Set;", "keySet", "datastore_release"}, k = 1, mv = {1, e.BYTES_FIELD_NUMBER, 0}, xi = 48)
public final class a<T> implements InterfaceC5346f<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final p<T, Ca.e<? super Boolean>, Object> shouldRunMigration;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final q<p301x0.c, T, Ca.e<? super T>, Object> migrate;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final Context context;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final String name;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final k sharedPrefs;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private final Set<String> keySet;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX INFO: renamed from: x0.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: SharedPreferencesMigration.android.kt */
    @f(c = "androidx.datastore.migrations.SharedPreferencesMigration$3", f = "SharedPreferencesMigration.android.kt", l = {}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u00022\u0006\u0010\u0003\u001a\u0002H\u0002H\u008a@"}, d2 = {"<anonymous>", "", "T", "it"}, k = 3, mv = {1, e.BYTES_FIELD_NUMBER, 0}, xi = 48)
    public static final class C0565a extends l implements p<T, Ca.e<? super Boolean>, Object> {

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        int f60114j;

        C0565a(Ca.e<? super C0565a> eVar) {
            super(2, eVar);
        }

        @Override // Ka.p
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final Object invoke(T t10, Ca.e<? super Boolean> eVar) {
            return ((C0565a) create(t10, eVar)).invokeSuspend(G.f62060a);
        }

        @Override // p144kotlin.coroutines.jvm.internal.a
        public final Ca.e<G> create(Object obj, Ca.e<?> eVar) {
            return new C0565a(eVar);
        }

        @Override // p144kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Da.b.f();
            if (this.f60114j != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            s.b(obj);
            return p144kotlin.coroutines.jvm.internal.b.a(true);
        }
    }

    /* JADX INFO: compiled from: SharedPreferencesMigration.android.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"T", "Landroid/content/SharedPreferences;", "a", "()Landroid/content/SharedPreferences;"}, k = 3, mv = {1, e.BYTES_FIELD_NUMBER, 0})
    static final class b extends AbstractC4450v implements Ka.a<SharedPreferences> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Context f60115a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ String f60116b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(Context context, String str) {
            super(0);
            this.f60115a = context;
            this.f60116b = str;
        }

        @Override // Ka.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final SharedPreferences invoke() {
            SharedPreferences sharedPreferences = this.f60115a.getSharedPreferences(this.f60116b, 0);
            C4448t.e(sharedPreferences, "context.getSharedPrefere…me, Context.MODE_PRIVATE)");
            return sharedPreferences;
        }
    }

    /* JADX INFO: compiled from: SharedPreferencesMigration.android.kt */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\bÃ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Lx0/a$c;", "", "<init>", "()V", "Landroid/content/Context;", "context", "", "name", "", "a", "(Landroid/content/Context;Ljava/lang/String;)Z", "datastore_release"}, k = 1, mv = {1, e.BYTES_FIELD_NUMBER, 0}, xi = 48)
    private static final class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final c f60117a = new c();

        private c() {
        }

        public static final boolean a(Context context, String name) {
            C4448t.f(context, "context");
            C4448t.f(name, "name");
            return context.deleteSharedPreferences(name);
        }
    }

    /* JADX INFO: compiled from: SharedPreferencesMigration.android.kt */
    @f(c = "androidx.datastore.migrations.SharedPreferencesMigration", f = "SharedPreferencesMigration.android.kt", l = {151}, m = "shouldMigrate")
    @Metadata(k = 3, mv = {1, e.BYTES_FIELD_NUMBER, 0}, xi = 48)
    static final class d extends p144kotlin.coroutines.jvm.internal.d {

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        Object f60118j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        /* synthetic */ Object f60119k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        final /* synthetic */ a<T> f60120l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        int f60121m;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        d(a<T> aVar, Ca.e<? super d> eVar) {
            super(eVar);
            this.f60120l = aVar;
        }

        @Override // p144kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            this.f60119k = obj;
            this.f60121m |= Integer.MIN_VALUE;
            return this.f60120l.b(null, this);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private a(Ka.a<? extends SharedPreferences> aVar, Set<String> set, p<? super T, ? super Ca.e<? super Boolean>, ? extends Object> pVar, q<? super p301x0.c, ? super T, ? super Ca.e<? super T>, ? extends Object> qVar, Context context, String str) {
        this.shouldRunMigration = pVar;
        this.migrate = qVar;
        this.context = context;
        this.name = str;
        this.sharedPrefs = p337za.l.a(aVar);
        this.keySet = set == p301x0.b.a() ? null : C4423q.f1(set);
    }

    private final void d(Context context, String name) {
        c.a(context, name);
    }

    private final SharedPreferences e() {
        return (SharedPreferences) this.sharedPrefs.getValue();
    }

    @Override // p275v0.InterfaceC5346f
    public Object a(T t10, Ca.e<? super T> eVar) {
        return this.migrate.invoke(new p301x0.c(e(), this.keySet), t10, eVar);
    }

    /* JADX WARN: Code duplicated, block: B:26:0x006b  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // p275v0.InterfaceC5346f
    public Object b(T t10, Ca.e<? super Boolean> eVar) {
        d dVar;
        if (eVar instanceof d) {
            dVar = (d) eVar;
            int i10 = dVar.f60121m;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                dVar.f60121m = i10 - Integer.MIN_VALUE;
            } else {
                dVar = new d(this, eVar);
            }
        } else {
            dVar = new d(this, eVar);
        }
        Object objInvoke = dVar.f60119k;
        Object objF = Da.b.f();
        int i11 = dVar.f60121m;
        boolean z10 = true;
        if (i11 == 0) {
            s.b(objInvoke);
            p<T, Ca.e<? super Boolean>, Object> pVar = this.shouldRunMigration;
            dVar.f60118j = this;
            dVar.f60121m = 1;
            objInvoke = pVar.invoke(t10, dVar);
            if (objInvoke == objF) {
                return objF;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            this = (a) dVar.f60118j;
            s.b(objInvoke);
        }
        if (!((Boolean) objInvoke).booleanValue()) {
            return p144kotlin.coroutines.jvm.internal.b.a(false);
        }
        Set<String> set = this.keySet;
        if (set == null) {
            Map<String, ?> all = this.e().getAll();
            C4448t.e(all, "sharedPrefs.all");
            if (all.isEmpty()) {
                z10 = false;
            }
        } else {
            SharedPreferences sharedPreferencesE = this.e();
            if (set == null || !set.isEmpty()) {
                Iterator<T> it = set.iterator();
                while (it.hasNext()) {
                    if (sharedPreferencesE.contains((String) it.next())) {
                    }
                }
                z10 = false;
            } else {
                z10 = false;
            }
        }
        return p144kotlin.coroutines.jvm.internal.b.a(z10);
    }

    @Override // p275v0.InterfaceC5346f
    public Object c(Ca.e<? super G> eVar) throws IOException {
        Context context;
        String str;
        SharedPreferences.Editor editorEdit = e().edit();
        Set<String> set = this.keySet;
        if (set == null) {
            editorEdit.clear();
        } else {
            Iterator<T> it = set.iterator();
            while (it.hasNext()) {
                editorEdit.remove((String) it.next());
            }
        }
        if (!editorEdit.commit()) {
            throw new IOException("Unable to delete migrated keys from SharedPreferences.");
        }
        if (e().getAll().isEmpty() && (context = this.context) != null && (str = this.name) != null) {
            d(context, str);
        }
        Set<String> set2 = this.keySet;
        if (set2 != null) {
            set2.clear();
        }
        return G.f62060a;
    }

    public /* synthetic */ a(Context context, String str, Set set, p pVar, q qVar, int i10, C4440k c4440k) {
        this(context, str, (i10 & 4) != 0 ? p301x0.b.a() : set, (i10 & 8) != 0 ? new C0565a(null) : pVar, qVar);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public a(Context context, String sharedPreferencesName, Set<String> keysToMigrate, p<? super T, ? super Ca.e<? super Boolean>, ? extends Object> shouldRunMigration, q<? super p301x0.c, ? super T, ? super Ca.e<? super T>, ? extends Object> migrate) {
        this(new b(context, sharedPreferencesName), keysToMigrate, shouldRunMigration, migrate, context, sharedPreferencesName);
        C4448t.f(context, "context");
        C4448t.f(sharedPreferencesName, "sharedPreferencesName");
        C4448t.f(keysToMigrate, "keysToMigrate");
        C4448t.f(shouldRunMigration, "shouldRunMigration");
        C4448t.f(migrate, "migrate");
    }
}
