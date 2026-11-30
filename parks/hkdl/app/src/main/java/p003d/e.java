package p003d;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.d;
import androidx.compose.runtime.d0;
import g.f;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.SourceDebugExtension;
import p008k1.m0;
import p008k1.n0;
import p008k1.n3;
import u1.h;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001aO\u0010\b\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0007\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u00012\u0012\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00022\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00020\u00050\u0004H\u0007¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"I", "O", "Lh/a;", "contract", "Lkotlin/Function1;", "", "onResult", "Ld/x;", "d", "(Lh/a;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;I)Ld/x;", "activity-compose"}, k = 2, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nActivityResultRegistry.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ActivityResultRegistry.kt\nandroidx/activity/compose/ActivityResultRegistryKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 Effects.kt\nandroidx/compose/runtime/DisposableEffectScope\n*L\n1#1,157:1\n1282#2,6:158\n1282#2,6:164\n1282#2,6:170\n1282#2,6:176\n66#3,5:182\n*S KotlinDebug\n*F\n+ 1 ActivityResultRegistry.kt\nandroidx/activity/compose/ActivityResultRegistryKt\n*L\n90#1:158,6\n97#1:164,6\n98#1:170,6\n102#1:176,6\n105#1:182,5\n*E\n"})
public final class e {

    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"d/e$a", "Lk1/m0;", "", "dispose", "()V", "runtime"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nEffects.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Effects.kt\nandroidx/compose/runtime/DisposableEffectScope$onDispose$1\n+ 2 ActivityResultRegistry.kt\nandroidx/activity/compose/ActivityResultRegistryKt\n*L\n1#1,69:1\n105#2:70\n*E\n"})
    public static final class a implements m0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ p003d.a f11587a;

        public a(p003d.a aVar) {
            this.f11587a = aVar;
        }

        @Override // p008k1.m0
        public void dispose() {
            this.f11587a.c();
        }
    }

    public static final <I, O> x<I, O> d(final h.a<I, O> aVar, Function1<? super O, Unit> function1, Composer composer, int i6) {
        final g.e eVar;
        if (d.P()) {
            d.Y(-1408504823, i6, -1, "androidx.activity.compose.rememberLauncherForActivityResult (ActivityResultRegistry.kt:82)");
        }
        n3 n3VarO = d0.o(aVar, composer, i6 & 14);
        final n3 n3VarO2 = d0.o(function1, composer, (i6 >> 3) & 14);
        Object[] objArr = new Object[0];
        Object objO = composer.O();
        Composer.Companion companion = Composer.INSTANCE;
        if (objO == companion.a()) {
            objO = new Function0() { // from class: d.b
                public final Object invoke() {
                    return e.e();
                }
            };
            composer.I(objO);
        }
        final String str = (String) h.g(objArr, (Function0) objO, composer, 48);
        f fVarC = u.f11637a.c(composer, 6);
        if (fVarC == null) {
            throw new IllegalStateException("No ActivityResultRegistryOwner was provided via LocalActivityResultRegistryOwner");
        }
        g.e activityResultRegistry = fVarC.getActivityResultRegistry();
        Object objO2 = composer.O();
        if (objO2 == companion.a()) {
            objO2 = new p003d.a();
            composer.I(objO2);
        }
        final p003d.a aVar2 = (p003d.a) objO2;
        Object objO3 = composer.O();
        if (objO3 == companion.a()) {
            objO3 = new x(aVar2, n3VarO);
            composer.I(objO3);
        }
        x<I, O> xVar = (x) objO3;
        boolean zR = composer.R(aVar2) | composer.R(activityResultRegistry) | composer.changed(str) | composer.R(aVar) | composer.changed(n3VarO2);
        Object objO4 = composer.O();
        if (zR || objO4 == companion.a()) {
            eVar = activityResultRegistry;
            Object obj = new Function1() { // from class: d.c
                public final Object invoke(Object obj2) {
                    return e.f(aVar2, eVar, str, aVar, n3VarO2, (n0) obj2);
                }
            };
            str = str;
            composer.I(obj);
            objO4 = obj;
        } else {
            eVar = activityResultRegistry;
        }
        g.e eVar2 = eVar;
        p008k1.Function0.a(eVar2, str, aVar, (Function1) objO4, composer, (i6 << 6) & 896);
        if (d.P()) {
            d.X();
        }
        return xVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String e() {
        return UUID.randomUUID().toString();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final m0 f(p003d.a aVar, g.e eVar, String str, h.a aVar2, final n3 n3Var, n0 n0Var) {
        aVar.b(eVar.o(str, aVar2, new g.a() { // from class: d.d
            @Override // g.a
            public final void a(Object obj) {
                e.g(n3Var, obj);
            }
        }));
        return new a(aVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void g(n3 n3Var, Object obj) {
        ((Function1) n3Var.getValue()).invoke(obj);
    }
}
