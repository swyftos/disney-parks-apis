package p005w8;

import androidx.compose.animation.d;
import androidx.compose.animation.h;
import androidx.compose.animation.j;
import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.b2;
import kotlin.f0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function4;
import kotlin.l1;
import kotlin.reflect.KClass;
import kotlin.reflect.KType;
import n1.m;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import z.b;
import z.u;

/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B8\b\u0016\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u001d\u0010\f\u001a\u0019\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\u0007¢\u0006\u0002\b\u000b¢\u0006\u0004\b\r\u0010\u000eBY\b\u0016\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\n\u0010\u0006\u001a\u0006\u0012\u0002\b\u00030\u000f\u0012\u001b\u0010\u0014\u001a\u0017\u0012\u0004\u0012\u00020\u0011\u0012\r\u0012\u000b\u0012\u0002\b\u00030\u0012¢\u0006\u0002\b\u00130\u0010\u0012\u001d\u0010\f\u001a\u0019\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\u0007¢\u0006\u0002\b\u000b¢\u0006\u0004\b\r\u0010\u0015J\u000f\u0010\u0016\u001a\u00020\u0002H\u0014¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0018\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0018\u0010\u0017R\u0014\u0010\u001b\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR+\u0010\f\u001a\u0019\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\u0007¢\u0006\u0002\b\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dRB\u0010'\u001a\"\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\u001f\u0012\u0006\u0012\u0004\u0018\u00010 \u0018\u00010\u001e¢\u0006\u0002\b\u0013¢\u0006\u0002\b\u000b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010$\"\u0004\b%\u0010&RB\u0010+\u001a\"\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\u001f\u0012\u0006\u0012\u0004\u0018\u00010(\u0018\u00010\u001e¢\u0006\u0002\b\u0013¢\u0006\u0002\b\u000b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b)\u0010\"\u001a\u0004\b*\u0010$\"\u0004\b\u0019\u0010&RB\u0010.\u001a\"\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\u001f\u0012\u0006\u0012\u0004\u0018\u00010 \u0018\u00010\u001e¢\u0006\u0002\b\u0013¢\u0006\u0002\b\u000b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b,\u0010\"\u001a\u0004\b-\u0010$\"\u0004\b\u001c\u0010&RB\u00101\u001a\"\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\u001f\u0012\u0006\u0012\u0004\u0018\u00010(\u0018\u00010\u001e¢\u0006\u0002\b\u0013¢\u0006\u0002\b\u000b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b/\u0010\"\u001a\u0004\b0\u0010$\"\u0004\b!\u0010&RB\u00105\u001a\"\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\u001f\u0012\u0006\u0012\u0004\u0018\u000102\u0018\u00010\u001e¢\u0006\u0002\b\u0013¢\u0006\u0002\b\u000b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b3\u0010\"\u001a\u0004\b4\u0010$\"\u0004\b)\u0010&¨\u00066"}, d2 = {"Lw8/f;", "Lu8/l1;", "Lw8/e$b;", "Lw8/e;", "navigator", ResidentOffersDataFactory.EMPTY_STRING, "route", "Lkotlin/Function2;", "Lz/b;", "Lu8/f0;", ResidentOffersDataFactory.EMPTY_STRING, "Lkotlin/ExtensionFunctionType;", "content", "<init>", "(Lw8/e;Ljava/lang/String;Lkotlin/jvm/functions/Function4;)V", "Lkotlin/reflect/KClass;", ResidentOffersDataFactory.EMPTY_STRING, "Lkotlin/reflect/KType;", "Lu8/b2;", "Lkotlin/jvm/JvmSuppressWildcards;", "typeMap", "(Lw8/e;Lkotlin/reflect/KClass;Ljava/util/Map;Lkotlin/jvm/functions/Function4;)V", "g", "()Lw8/e$b;", "f", "i", "Lw8/e;", "composeNavigator", "j", "Lkotlin/jvm/functions/Function4;", "Lkotlin/Function1;", "Landroidx/compose/animation/d;", "Landroidx/compose/animation/h;", "k", "Lkotlin/jvm/functions/Function1;", "getEnterTransition", "()Lkotlin/jvm/functions/Function1;", "h", "(Lkotlin/jvm/functions/Function1;)V", "enterTransition", "Landroidx/compose/animation/j;", "l", "getExitTransition", "exitTransition", "m", "getPopEnterTransition", "popEnterTransition", "n", "getPopExitTransition", "popExitTransition", "Lz/u;", "o", "getSizeTransform", "sizeTransform", "navigation-compose_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class f extends l1<e.b> {

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    @NotNull
    private final e composeNavigator;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    @NotNull
    private final Function4<b, f0, m, Integer, Unit> content;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    @Nullable
    private Function1<d<f0>, h> enterTransition;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    @Nullable
    private Function1<d<f0>, j> exitTransition;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    @Nullable
    private Function1<d<f0>, h> popEnterTransition;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    @Nullable
    private Function1<d<f0>, j> popExitTransition;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    @Nullable
    private Function1<d<f0>, u> sizeTransform;

    public f(@NotNull e eVar, @NotNull String str, @NotNull Function4<? super b, ? super f0, ? super m, ? super Integer, Unit> function4) {
        super(eVar, str);
        this.composeNavigator = eVar;
        this.content = function4;
    }

    @Override // kotlin.l1
    @NotNull
    /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
    public e.b b() {
        e.b bVar = (e.b) super.b();
        bVar.L(this.enterTransition);
        bVar.M(this.exitTransition);
        bVar.N(this.popEnterTransition);
        bVar.O(this.popExitTransition);
        bVar.P(this.sizeTransform);
        return bVar;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // kotlin.l1
    @NotNull
    /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
    public e.b e() {
        return new e.b(this.composeNavigator, this.content);
    }

    public final void h(@Nullable Function1<d<f0>, h> function1) {
        this.enterTransition = function1;
    }

    public final void i(@Nullable Function1<d<f0>, j> function1) {
        this.exitTransition = function1;
    }

    public final void j(@Nullable Function1<d<f0>, h> function1) {
        this.popEnterTransition = function1;
    }

    public final void k(@Nullable Function1<d<f0>, j> function1) {
        this.popExitTransition = function1;
    }

    public final void l(@Nullable Function1<d<f0>, u> function1) {
        this.sizeTransform = function1;
    }

    public f(@NotNull e eVar, @NotNull KClass<?> kClass, @NotNull Map<KType, b2<?>> map, @NotNull Function4<? super b, ? super f0, ? super m, ? super Integer, Unit> function4) {
        super(eVar, kClass, map);
        this.composeNavigator = eVar;
        this.content = function4;
    }
}
