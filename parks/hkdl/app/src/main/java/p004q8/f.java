package p004q8;

import androidx.compose.animation.d;
import androidx.compose.animation.h;
import androidx.compose.animation.j;
import androidx.compose.runtime.Composer;
import androidx.view.c2;
import androidx.view.f0;
import androidx.view.l1;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function4;
import kotlin.reflect.KClass;
import kotlin.reflect.KType;
import y.b;
import y.u;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
@Metadata(d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B8\b\u0016\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u001d\u0010\f\u001a\u0019\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\u0007¢\u0006\u0002\b\u000b¢\u0006\u0004\b\r\u0010\u000eBY\b\u0016\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\n\u0010\u0006\u001a\u0006\u0012\u0002\b\u00030\u000f\u0012\u001b\u0010\u0014\u001a\u0017\u0012\u0004\u0012\u00020\u0011\u0012\r\u0012\u000b\u0012\u0002\b\u00030\u0012¢\u0006\u0002\b\u00130\u0010\u0012\u001d\u0010\f\u001a\u0019\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\u0007¢\u0006\u0002\b\u000b¢\u0006\u0004\b\r\u0010\u0015J\u000f\u0010\u0016\u001a\u00020\u0002H\u0014¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0018\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0018\u0010\u0017R\u0014\u0010\u001b\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR+\u0010\f\u001a\u0019\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\u0007¢\u0006\u0002\b\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dRB\u0010'\u001a\"\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\u001f\u0012\u0006\u0012\u0004\u0018\u00010 \u0018\u00010\u001e¢\u0006\u0002\b\u0013¢\u0006\u0002\b\u000b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010$\"\u0004\b%\u0010&RB\u0010+\u001a\"\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\u001f\u0012\u0006\u0012\u0004\u0018\u00010(\u0018\u00010\u001e¢\u0006\u0002\b\u0013¢\u0006\u0002\b\u000b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b)\u0010\"\u001a\u0004\b*\u0010$\"\u0004\b\u0019\u0010&RB\u0010.\u001a\"\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\u001f\u0012\u0006\u0012\u0004\u0018\u00010 \u0018\u00010\u001e¢\u0006\u0002\b\u0013¢\u0006\u0002\b\u000b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b,\u0010\"\u001a\u0004\b-\u0010$\"\u0004\b\u001c\u0010&RB\u00101\u001a\"\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\u001f\u0012\u0006\u0012\u0004\u0018\u00010(\u0018\u00010\u001e¢\u0006\u0002\b\u0013¢\u0006\u0002\b\u000b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b/\u0010\"\u001a\u0004\b0\u0010$\"\u0004\b!\u0010&RB\u00105\u001a\"\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\u001f\u0012\u0006\u0012\u0004\u0018\u000102\u0018\u00010\u001e¢\u0006\u0002\b\u0013¢\u0006\u0002\b\u000b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b3\u0010\"\u001a\u0004\b4\u0010$\"\u0004\b)\u0010&¨\u00066"}, d2 = {"Lq8/f;", "Landroidx/navigation/l1;", "Lq8/e$b;", "Lq8/e;", "navigator", "", "route", "Lkotlin/Function2;", "Ly/b;", "Landroidx/navigation/f0;", "", "Lkotlin/ExtensionFunctionType;", "content", "<init>", "(Lq8/e;Ljava/lang/String;Lkotlin/jvm/functions/Function4;)V", "Lkotlin/reflect/KClass;", "", "Lkotlin/reflect/KType;", "Landroidx/navigation/c2;", "Lkotlin/jvm/JvmSuppressWildcards;", "typeMap", "(Lq8/e;Lkotlin/reflect/KClass;Ljava/util/Map;Lkotlin/jvm/functions/Function4;)V", "g", "()Lq8/e$b;", "f", "i", "Lq8/e;", "composeNavigator", "j", "Lkotlin/jvm/functions/Function4;", "Lkotlin/Function1;", "Landroidx/compose/animation/d;", "Landroidx/compose/animation/h;", "k", "Lkotlin/jvm/functions/Function1;", "getEnterTransition", "()Lkotlin/jvm/functions/Function1;", "h", "(Lkotlin/jvm/functions/Function1;)V", "enterTransition", "Landroidx/compose/animation/j;", "l", "getExitTransition", "exitTransition", "m", "getPopEnterTransition", "popEnterTransition", "n", "getPopExitTransition", "popExitTransition", "Ly/u;", "o", "getSizeTransform", "sizeTransform", "navigation-compose_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class f extends l1<e.b> {

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    private final e composeNavigator;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    private final Function4<b, f0, Composer, Integer, Unit> content;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    private Function1<d<f0>, h> enterTransition;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    private Function1<d<f0>, j> exitTransition;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    private Function1<d<f0>, h> popEnterTransition;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    private Function1<d<f0>, j> popExitTransition;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    private Function1<d<f0>, u> sizeTransform;

    public f(e eVar, String str, Function4<? super b, ? super f0, ? super Composer, ? super Integer, Unit> function4) {
        super(eVar, str);
        this.composeNavigator = eVar;
        this.content = function4;
    }

    @Override // androidx.view.l1
    /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
    public e.b b() {
        e.b bVar = (e.b) super.b();
        bVar.N(this.enterTransition);
        bVar.O(this.exitTransition);
        bVar.P(this.popEnterTransition);
        bVar.Q(this.popExitTransition);
        bVar.R(this.sizeTransform);
        return bVar;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.view.l1
    /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
    public e.b e() {
        return new e.b(this.composeNavigator, this.content);
    }

    public final void h(Function1<d<f0>, h> function1) {
        this.enterTransition = function1;
    }

    public final void i(Function1<d<f0>, j> function1) {
        this.exitTransition = function1;
    }

    public final void j(Function1<d<f0>, h> function1) {
        this.popEnterTransition = function1;
    }

    public final void k(Function1<d<f0>, j> function1) {
        this.popExitTransition = function1;
    }

    public final void l(Function1<d<f0>, u> function1) {
        this.sizeTransform = function1;
    }

    public f(e eVar, KClass<?> kClass, Map<KType, c2<?>> map, Function4<? super b, ? super f0, ? super Composer, ? super Integer, Unit> function4) {
        super(eVar, kClass, map);
        this.composeNavigator = eVar;
        this.content = function4;
    }
}
