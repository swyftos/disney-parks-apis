package p066w8;

import Ka.l;
import Tb.c;
import Tb.g;
import Xb.b;
import java.util.Arrays;
import jp.tokyodisneyresort.portalapp.utils.C1293o;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p032kotlin.Metadata;
import p032kotlin.jvm.internal.C1338k;
import p032kotlin.jvm.internal.C1346t;
import p079za.G;
import r7.a;

/* JADX INFO: compiled from: OlcDispatcher.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u00012\u00020\u0001BQ\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00000\u0005\u0012,\b\u0002\u0010\n\u001a\u0016\u0012\u0012\b\u0001\u0012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\t0\b0\u0007\"\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\t0\b¢\u0006\u0004\b\u000b\u0010\fJ[\u0010\u0015\u001a\u00020\u001428\b\u0002\u0010\u000f\u001a\u001c\u0012\u0018\b\u0001\u0012\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\t0\u000e0\r0\u0007\"\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\t0\u000e0\r2\b\b\u0002\u0010\u0011\u001a\u00020\u00102\b\b\u0002\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b\u0015\u0010\u0016R\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u001a\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00000\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR(\u0010\n\u001a\u0016\u0012\u0012\b\u0001\u0012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\t0\b0\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001c¨\u0006\u001d"}, d2 = {"Lw8/q;", "", "T", "Lw8/r;", "reducer", "Lr7/a;", "store", "", "Lq7/a;", "Lw8/i;", "middleWares", "<init>", "(Lw8/r;Lr7/a;[Lq7/a;)V", "Lkotlin/Function0;", "Lp7/a;", "actions", "Lw8/u;", "displayType", "", "errorTag", "Lza/G;", "f", "([LKa/a;Lw8/u;Ljava/lang/String;)V", "a", "Lw8/r;", "b", "Lr7/a;", "c", "[Lq7/a;", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public final class q<T> {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final r<T> reducer;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final a<T> store;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final q7.a<T, i>[] middleWares;

    public q(r<T> reducer, a<T> store, q7.a<T, i>... middleWares) {
        C1346t.f(reducer, "reducer");
        C1346t.f(store, "store");
        C1346t.f(middleWares, "middleWares");
        this.reducer = reducer;
        this.store = store;
        this.middleWares = middleWares;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void g(q qVar, Ka.a[] aVarArr, u uVar, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            aVarArr = new Ka.a[0];
        }
        if ((i & 2) != 0) {
            uVar = u.NONE;
        }
        if ((i & 4) != 0) {
            str = "";
        }
        qVar.f(aVarArr, uVar, str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void h(Ka.a[] aVarArr, g gVar) {
        if (gVar.b()) {
            return;
        }
        for (Ka.a aVar : aVarArr) {
            gVar.e((p7.a) aVar.invoke());
        }
        gVar.a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G i(q qVar, p7.a element) {
        C1293o c1293o = C1293o.a;
        C1346t.e(element, "element");
        c1293o.a(element);
        for (q7.a<T, i> aVar : qVar.middleWares) {
            a<T> aVar2 = qVar.store;
            C1346t.e(element, "element");
            element = aVar.a(aVar2, element);
        }
        a<T> aVar3 = qVar.store;
        r<T> rVar = qVar.reducer;
        Object objA = aVar3.a();
        C1346t.e(objA, "copyCurrentState(...)");
        C1346t.e(element, "element");
        aVar3.c(rVar.b((T) objA, (p7.a<T, i>) element));
        return G.a;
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
    public static final void k(q qVar, Ka.a[] aVarArr, String str, Throwable th) {
        a<T> aVar = qVar.store;
        r<T> rVar = qVar.reducer;
        Object objA = aVar.a();
        C1346t.e(objA, "copyCurrentState(...)");
        C1346t.c(th);
        aVar.c(rVar.a((T) objA, th, (Ka.a[]) Arrays.copyOf(aVarArr, aVarArr.length), str));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void l(q qVar, u uVar) {
        for (q7.a<T, i> aVar : qVar.middleWares) {
            if (aVar instanceof k) {
                ((k) aVar).e(qVar.store, uVar);
            }
        }
    }

    public final void f(final Ka.a<? extends p7.a<T, i>>[] actions, final u displayType, final String errorTag) {
        C1346t.f(actions, "actions");
        C1346t.f(displayType, "displayType");
        C1346t.f(errorTag, "errorTag");
        c element = c.g(new c.a() { // from class: w8.l
            @Override // Xb.b
            public final void a(Object obj) {
                q.h(actions, (g) obj);
            }
        });
        for (q7.a<T, i> aVar : this.middleWares) {
            if (aVar instanceof k) {
                ((k) aVar).d(this.store, displayType);
            } else {
                aVar.b(this.store);
            }
            C1346t.e(element, "element");
            element = aVar.c(element);
        }
        final l lVar = new l() { // from class: w8.m
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return q.i(this.a, (p7.a) obj);
            }
        };
        element.w(new b() { // from class: w8.n
            @Override // Xb.b
            public final void a(Object obj) {
                q.j(lVar, obj);
            }
        }, new b() { // from class: w8.o
            @Override // Xb.b
            public final void a(Object obj) {
                q.k(this.a, actions, errorTag, (Throwable) obj);
            }
        }, new Xb.a() { // from class: w8.p
            @Override // Xb.a
            public final void call() {
                q.l(this.a, displayType);
            }
        });
    }

    public /* synthetic */ q(r rVar, a aVar, q7.a[] aVarArr, int i, C1338k c1338k) {
        this(rVar, aVar, (i & 4) != 0 ? new q7.a[0] : aVarArr);
    }
}
