package com.bumptech.glide.integration.compose;

import android.graphics.drawable.Drawable;
import android.os.Handler;
import android.os.Looper;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.j0;
import com.baidu.platform.comapi.bmsdk.BmLocated;
import com.baidu.platform.comapi.bmsdk.animation.BmTrackAnimation;
import com.bumptech.glide.n;
import d3.d0;
import d3.e0;
import d3.f0;
import d3.j;
import d3.u;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
@Metadata(d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\r\u001a\u0099\u0001\u0010\u0017\u001a\u00020\u0000*\u00020\u00002\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u00012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\f2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00102\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00122\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u00142\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u0014H\u0001¢\u0006\u0004\b\u0017\u0010\u0018\"\u001b\u0010\u001d\u001a\u00020\u00198BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001a\u0010\u001c\"(\u0010#\u001a\u0010\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u001f0\u001e8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0017\u0010 \u001a\u0004\b!\u0010\"\"(\u0010&\u001a\u0010\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00140\u001f0\u001e8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b$\u0010 \u001a\u0004\b%\u0010\"\"?\u0010/\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u001f*\u00020'2\u000e\u0010(\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u001f8@@@X\u0080\u008e\u0002¢\u0006\u0012\u001a\u0004\b)\u0010*\"\u0004\b+\u0010,*\u0004\b-\u0010.\"?\u00103\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00140\u001f*\u00020'2\u000e\u0010(\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00140\u001f8@@@X\u0080\u008e\u0002¢\u0006\u0012\u001a\u0004\b0\u0010*\"\u0004\b1\u0010,*\u0004\b2\u0010.¨\u00064"}, d2 = {"Landroidx/compose/ui/Modifier;", "Lcom/bumptech/glide/n;", "Landroid/graphics/drawable/Drawable;", "requestBuilder", "", "contentDescription", "Ly1/e;", "alignment", "Lu2/h;", "contentScale", "", "alpha", "Landroidx/compose/ui/graphics/j0;", "colorFilter", "Lcom/bumptech/glide/integration/compose/h$a;", "transitionFactory", "Lrg/e;", "requestListener", "", "draw", "Li2/d;", "loadingPlaceholder", "errorPlaceholder", "c", "(Landroidx/compose/ui/Modifier;Lcom/bumptech/glide/n;Ljava/lang/String;Ly1/e;Lu2/h;Ljava/lang/Float;Landroidx/compose/ui/graphics/j0;Lcom/bumptech/glide/integration/compose/h$a;Lrg/e;Ljava/lang/Boolean;Li2/d;Li2/d;)Landroidx/compose/ui/Modifier;", "Landroid/os/Handler;", "b", "Lkotlin/Lazy;", "()Landroid/os/Handler;", "MAIN_HANDLER", "Ld3/e0;", "Lkotlin/Function0;", "Ld3/e0;", "getDisplayedDrawableKey", "()Ld3/e0;", "DisplayedDrawableKey", com.baidu.mapsdkplatform.comapi.d.a, "getDisplayedPainterKey", "DisplayedPainterKey", "Ld3/f0;", "<set-?>", "getDisplayedDrawable", "(Ld3/f0;)Lkotlin/jvm/functions/Function0;", "e", "(Ld3/f0;Lkotlin/jvm/functions/Function0;)V", "getDisplayedDrawable$delegate", "(Ld3/f0;)Ljava/lang/Object;", "displayedDrawable", "getDisplayedPainter", "f", "getDisplayedPainter$delegate", "displayedPainter", "compose_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class c {
    static final /* synthetic */ KProperty<Object>[] a = {Reflection.mutableProperty1(new MutablePropertyReference1Impl(c.class, "displayedDrawable", "getDisplayedDrawable(Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;)Lkotlin/jvm/functions/Function0;", 1)), Reflection.mutableProperty1(new MutablePropertyReference1Impl(c.class, "displayedPainter", "getDisplayedPainter(Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;)Lkotlin/jvm/functions/Function0;", 1))};
    private static final Lazy b = LazyKt.lazy(LazyThreadSafetyMode.NONE, a.a);
    private static final e0<Function0<Drawable>> c = new e0<>("DisplayedDrawable", (Function2) null, 2, (DefaultConstructorMarker) null);
    private static final e0<Function0<i2.d>> d = new e0<>("DisplayedPainter", (Function2) null, 2, (DefaultConstructorMarker) null);

    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Landroid/os/Handler;", "a", "()Landroid/os/Handler;"}, k = 3, mv = {1, 8, 0})
    static final class a extends Lambda implements Function0<Handler> {
        public static final a a = new a();

        a() {
            super(0);
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Handler invoke() {
            return new Handler(Looper.getMainLooper());
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Ld3/f0;", "", "invoke", "(Ld3/f0;)V", "<anonymous>"}, k = 3, mv = {1, 8, 0})
    static final class b extends Lambda implements Function1<f0, Unit> {
        final /* synthetic */ String a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(String str) {
            super(1);
            this.a = str;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((f0) obj);
            return Unit.INSTANCE;
        }

        public final void invoke(f0 f0Var) {
            Intrinsics.checkNotNullParameter(f0Var, "$this$semantics");
            String str = this.a;
            if (str != null) {
                d0.d0(f0Var, str);
            }
            d0.m0(f0Var, j.b.e());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Handler b() {
        return (Handler) b.getValue();
    }

    public static final Modifier c(Modifier modifier, n<Drawable> nVar, String str, y1.e eVar, u2.h hVar, Float f, j0 j0Var, h.a aVar, rg.e eVar2, Boolean bool, i2.d dVar, i2.d dVar2) {
        Intrinsics.checkNotNullParameter(modifier, "<this>");
        Intrinsics.checkNotNullParameter(nVar, "requestBuilder");
        return modifier.then(u.f(c2.e.b(new GlideNodeElement(nVar, hVar == null ? u2.h.a.g() : hVar, eVar == null ? y1.e.a.e() : eVar, f, j0Var, eVar2, bool, aVar, dVar, dVar2)), false, new b(str), 1, (Object) null));
    }

    public static /* synthetic */ Modifier d(Modifier modifier, n nVar, String str, y1.e eVar, u2.h hVar, Float f, j0 j0Var, h.a aVar, rg.e eVar2, Boolean bool, i2.d dVar, i2.d dVar2, int i, Object obj) {
        if ((i & 2) != 0) {
            str = null;
        }
        if ((i & 4) != 0) {
            eVar = null;
        }
        if ((i & 8) != 0) {
            hVar = null;
        }
        if ((i & 16) != 0) {
            f = null;
        }
        if ((i & 32) != 0) {
            j0Var = null;
        }
        if ((i & 64) != 0) {
            aVar = null;
        }
        if ((i & BmTrackAnimation.TRACK_MOVE_FORWARD) != 0) {
            eVar2 = null;
        }
        if ((i & 256) != 0) {
            bool = null;
        }
        if ((i & 512) != 0) {
            dVar = null;
        }
        if ((i & BmLocated.HALF_TOP) != 0) {
            dVar2 = null;
        }
        return c(modifier, nVar, str, eVar, hVar, f, j0Var, aVar, eVar2, bool, dVar, dVar2);
    }

    public static final void e(f0 f0Var, Function0<? extends Drawable> function0) {
        Intrinsics.checkNotNullParameter(f0Var, "<this>");
        Intrinsics.checkNotNullParameter(function0, "<set-?>");
        c.f(f0Var, a[0], function0);
    }

    public static final void f(f0 f0Var, Function0<? extends i2.d> function0) {
        Intrinsics.checkNotNullParameter(f0Var, "<this>");
        Intrinsics.checkNotNullParameter(function0, "<set-?>");
        d.f(f0Var, a[1], function0);
    }
}
