package p283v8;

import Ka.l;
import Tb.c;
import Tb.g;
import Xb.b;
import java.util.Arrays;
import jp.tokyodisneyresort.portalapp.utils.C4388q;
import p144kotlin.Metadata;
import p144kotlin.jvm.internal.C4440k;
import p144kotlin.jvm.internal.C4448t;
import p178n7.a;
import p337za.G;

/* JADX INFO: compiled from: OlcDispatcher.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u00012\u00020\u0001BQ\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00000\u0005\u0012,\b\u0002\u0010\n\u001a\u0016\u0012\u0012\b\u0001\u0012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\t0\b0\u0007\"\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\t0\b¢\u0006\u0004\b\u000b\u0010\fJ[\u0010\u0015\u001a\u00020\u001428\b\u0002\u0010\u000f\u001a\u001c\u0012\u0018\b\u0001\u0012\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\t0\u000e0\r0\u0007\"\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\t0\u000e0\r2\b\b\u0002\u0010\u0011\u001a\u00020\u00102\b\b\u0002\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b\u0015\u0010\u0016R\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u001a\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00000\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR(\u0010\n\u001a\u0016\u0012\u0012\b\u0001\u0012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\t0\b0\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001c¨\u0006\u001d"}, d2 = {"Lv8/r;", "", "T", "Lv8/s;", "reducer", "Ln7/a;", "store", "", "Lm7/a;", "Lv8/j;", "middleWares", "<init>", "(Lv8/s;Ln7/a;[Lm7/a;)V", "Lkotlin/Function0;", "Ll7/a;", "actions", "Lv8/v;", "displayType", "", "errorTag", "Lza/G;", "f", "([LKa/a;Lv8/v;Ljava/lang/String;)V", "a", "Lv8/s;", "b", "Ln7/a;", "c", "[Lm7/a;", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class r<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final s<T> reducer;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final a<T> store;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final p166m7.a<T, j>[] middleWares;

    public r(s<T> reducer, a<T> store, p166m7.a<T, j>... middleWares) {
        C4448t.f(reducer, "reducer");
        C4448t.f(store, "store");
        C4448t.f(middleWares, "middleWares");
        this.reducer = reducer;
        this.store = store;
        this.middleWares = middleWares;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void g(r rVar, Ka.a[] aVarArr, v vVar, String str, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            aVarArr = new Ka.a[0];
        }
        if ((i10 & 2) != 0) {
            vVar = v.NONE;
        }
        if ((i10 & 4) != 0) {
            str = "";
        }
        rVar.f(aVarArr, vVar, str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void h(Ka.a[] aVarArr, g gVar) {
        if (gVar.b()) {
            return;
        }
        for (Ka.a aVar : aVarArr) {
            gVar.e((p153l7.a) aVar.invoke());
        }
        gVar.a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G i(r rVar, p153l7.a element) {
        C4388q c4388q = C4388q.f46950a;
        C4448t.e(element, "element");
        c4388q.a(element);
        for (p166m7.a<T, j> aVar : rVar.middleWares) {
            a<T> aVar2 = rVar.store;
            C4448t.e(element, "element");
            element = aVar.a(aVar2, element);
        }
        a<T> aVar3 = rVar.store;
        s<T> sVar = rVar.reducer;
        T tA = aVar3.a();
        C4448t.e(tA, "copyCurrentState(...)");
        C4448t.e(element, "element");
        aVar3.c(sVar.b(tA, (p153l7.a<T, j>) element));
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void j(l lVar, Object obj) {
        lVar.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$ArrayArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public static final void k(r rVar, Ka.a[] aVarArr, String str, Throwable th) {
        a<T> aVar = rVar.store;
        s<T> sVar = rVar.reducer;
        Object objA = aVar.a();
        C4448t.e(objA, "copyCurrentState(...)");
        C4448t.c(th);
        aVar.c((T) sVar.a((T) objA, th, (Ka.a[]) Arrays.copyOf(aVarArr, aVarArr.length), str));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void l(r rVar, v vVar) {
        for (p166m7.a<T, j> aVar : rVar.middleWares) {
            if (aVar instanceof l) {
                ((l) aVar).e(rVar.store, vVar);
            }
        }
    }

    public final void f(final Ka.a<? extends p153l7.a<T, j>>[] actions, final v displayType, final String errorTag) {
        C4448t.f(actions, "actions");
        C4448t.f(displayType, "displayType");
        C4448t.f(errorTag, "errorTag");
        c element = c.g(new c.a() { // from class: v8.m
            @Override // Xb.b
            public final void a(Object obj) {
                r.h(actions, (g) obj);
            }
        });
        for (p166m7.a<T, j> aVar : this.middleWares) {
            if (aVar instanceof l) {
                ((l) aVar).d(this.store, displayType);
            } else {
                aVar.b(this.store);
            }
            C4448t.e(element, "element");
            element = aVar.c(element);
        }
        final l lVar = new l() { // from class: v8.n
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return r.i(this.f57418a, (p153l7.a) obj);
            }
        };
        element.w(new b() { // from class: v8.o
            @Override // Xb.b
            public final void a(Object obj) {
                r.j(lVar, obj);
            }
        }, new b() { // from class: v8.p
            @Override // Xb.b
            public final void a(Object obj) {
                r.k(this.f57420a, actions, errorTag, (Throwable) obj);
            }
        }, new Xb.a() { // from class: v8.q
            @Override // Xb.a
            public final void call() {
                r.l(this.f57423a, displayType);
            }
        });
    }

    public /* synthetic */ r(s sVar, a aVar, p166m7.a[] aVarArr, int i10, C4440k c4440k) {
        this(sVar, aVar, (i10 & 4) != 0 ? new p166m7.a[0] : aVarArr);
    }
}
