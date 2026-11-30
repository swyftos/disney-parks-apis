package z;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.os.Build;
import android.view.View;
import android.view.Window;
import android.webkit.WebView;
import androidx.compose.runtime.Composer;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.window.j;
import androidx.compose.ui.window.k;
import androidx.compose.ui.window.s;
import id.m;
import k1.d3;
import k1.k2;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import s1.v;

/* JADX INFO: loaded from: hkdl-dex\classes12.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u001ac\u0010\r\u001a\u00020\u00062\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u00042\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00060\b2\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00060\b2\u0012\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u00060\u0004H\u0001¢\u0006\u0004\b\r\u0010\u000e\u001a]\u0010\u0014\u001a\u00020\u00062\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0013\u001a\u00020\u00122\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u00042\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00060\b2\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00060\bH\u0001¢\u0006\u0004\b\u0014\u0010\u0015¨\u0006\u0016"}, d2 = {"Lld/d;", "presentationStateManager", "Lod/g;", "inAppMessageSettings", "Lkotlin/Function1;", "Landroid/webkit/WebView;", "", "onCreated", "Lkotlin/Function0;", "onDisposed", "onBackPressed", "Lod/g$d;", "onGestureDetected", "b", "(Lld/d;Lod/g;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;I)V", "Lz/a1;", "", "isVisible", "Lod/c;", "gestureTracker", "a", "(Lz/a1;Lod/g;Lod/c;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "core_phoneRelease"}, k = 2, mv = {1, 5, 1}, xi = 48)
@SourceDebugExtension({"SMAP\nMessage.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Message.kt\ncom/adobe/marketing/mobile/services/ui/message/views/MessageKt\n+ 2 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 3 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 4 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n*L\n1#1,181:1\n25#2:182\n36#2:189\n36#2:196\n36#2:203\n25#2:211\n36#2:218\n1114#3,6:183\n1114#3,6:190\n1114#3,6:197\n1114#3,6:204\n1114#3,6:212\n1114#3,6:219\n76#4:210\n*S KotlinDebug\n*F\n+ 1 Message.kt\ncom/adobe/marketing/mobile/services/ui/message/views/MessageKt\n*L\n58#1:182\n70#1:189\n78#1:196\n79#1:203\n108#1:211\n121#1:218\n58#1:183,6\n70#1:190,6\n78#1:197,6\n79#1:204,6\n108#1:212,6\n121#1:219,6\n107#1:210\n*E\n"})
public final class d {

    @Metadata(k = 3, mv = {1, 5, 1}, xi = 48)
    static final class a extends Lambda implements Function0<Unit> {
        final /* synthetic */ Function0<Unit> a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(Function0<Unit> function0) {
            super(0);
            this.a = function0;
        }

        public /* bridge */ /* synthetic */ Object invoke() {
            m242invoke();
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
        public final void m242invoke() {
            this.a.invoke();
        }
    }

    @Metadata(k = 3, mv = {1, 5, 1}, xi = 48)
    @SourceDebugExtension({"SMAP\nMessage.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Message.kt\ncom/adobe/marketing/mobile/services/ui/message/views/MessageKt$Message$2\n+ 2 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n*L\n1#1,181:1\n76#2:182\n*S KotlinDebug\n*F\n+ 1 Message.kt\ncom/adobe/marketing/mobile/services/ui/message/views/MessageKt$Message$2\n*L\n125#1:182\n*E\n"})
    static final class b extends Lambda implements Function2<Composer, Integer, Unit> {
        final /* synthetic */ a1<Boolean> a;
        final /* synthetic */ od.g b;
        final /* synthetic */ od.c c;
        final /* synthetic */ int d;
        final /* synthetic */ Function1<WebView, Unit> e;
        final /* synthetic */ Function0<Unit> f;
        final /* synthetic */ Integer g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        b(a1<Boolean> a1Var, od.g gVar, od.c cVar, int i, Function1<? super WebView, Unit> function1, Function0<Unit> function0, Integer num) {
            super(2);
            this.a = a1Var;
            this.b = gVar;
            this.c = cVar;
            this.d = i;
            this.e = function1;
            this.f = function0;
            this.g = num;
        }

        public final void a(Composer composer, int i) {
            if ((i & 11) == 2 && composer.c()) {
                composer.r();
                return;
            }
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(264536819, i, -1, "com.adobe.marketing.mobile.services.ui.message.views.Message.<anonymous> (Message.kt:123)");
            }
            k parent = ((View) composer.p(AndroidCompositionLocals_androidKt.k())).getParent();
            k kVar = parent instanceof k ? parent : null;
            Window window = kVar != null ? kVar.getWindow() : null;
            if (window != null) {
                Integer num = this.g;
                window.setDimAmount(0.0f);
                window.setWindowAnimations(-1);
                window.addFlags(Integer.MIN_VALUE);
                window.setLayout(-1, -1);
                if (Build.VERSION.SDK_INT >= 35 && num != null && num.intValue() >= 35) {
                    window.getAttributes().setFitInsetsTypes(0);
                    window.getAttributes().setFitInsetsSides(0);
                }
            }
            a1<Boolean> a1Var = this.a;
            od.g gVar = this.b;
            od.c cVar = this.c;
            int i2 = a1.d;
            a1.a(a1Var, gVar, cVar, composer, i2 | 576 | (this.d & 14));
            a1<Boolean> a1Var2 = this.a;
            od.g gVar2 = this.b;
            od.c cVar2 = this.c;
            Function1<WebView, Unit> function1 = this.e;
            Function0<Unit> function0 = this.f;
            int i3 = this.d;
            C0173c.a(a1Var2, gVar2, cVar2, function1, function0, composer, i2 | 576 | (i3 & 14) | (i3 & 7168) | (i3 & 57344));
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            a((Composer) obj, ((Number) obj2).intValue());
            return Unit.INSTANCE;
        }
    }

    @Metadata(k = 3, mv = {1, 5, 1}, xi = 48)
    static final class c extends Lambda implements Function2<Composer, Integer, Unit> {
        final /* synthetic */ a1<Boolean> a;
        final /* synthetic */ od.g b;
        final /* synthetic */ od.c c;
        final /* synthetic */ Function1<WebView, Unit> d;
        final /* synthetic */ Function0<Unit> e;
        final /* synthetic */ Function0<Unit> f;
        final /* synthetic */ int g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        c(a1<Boolean> a1Var, od.g gVar, od.c cVar, Function1<? super WebView, Unit> function1, Function0<Unit> function0, Function0<Unit> function2, int i) {
            super(2);
            this.a = a1Var;
            this.b = gVar;
            this.c = cVar;
            this.d = function1;
            this.e = function0;
            this.f = function2;
            this.g = i;
        }

        public final void a(Composer composer, int i) {
            d.a(this.a, this.b, this.c, this.d, this.e, this.f, composer, k2.a(this.g | 1));
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            a((Composer) obj, ((Number) obj2).intValue());
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: qd.d$d, reason: collision with other inner class name */
    @Metadata(k = 3, mv = {1, 5, 1}, xi = 48)
    static final class C0094d extends Lambda implements Function0<Unit> {
        final /* synthetic */ Function0<Unit> a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C0094d(Function0<Unit> function0) {
            super(0);
            this.a = function0;
        }

        public /* bridge */ /* synthetic */ Object invoke() {
            m243invoke();
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
        public final void m243invoke() {
            this.a.invoke();
        }
    }

    @Metadata(k = 3, mv = {1, 5, 1}, xi = 48)
    static final class e extends Lambda implements Function1<WebView, Unit> {
        final /* synthetic */ Function1<WebView, Unit> a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        e(Function1<? super WebView, Unit> function1) {
            super(1);
            this.a = function1;
        }

        public final void a(WebView webView) {
            Intrinsics.checkNotNullParameter(webView, "it");
            this.a.invoke(webView);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            a((WebView) obj);
            return Unit.INSTANCE;
        }
    }

    @Metadata(k = 3, mv = {1, 5, 1}, xi = 48)
    static final class f extends Lambda implements Function0<Unit> {
        final /* synthetic */ Function0<Unit> a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        f(Function0<Unit> function0) {
            super(0);
            this.a = function0;
        }

        public /* bridge */ /* synthetic */ Object invoke() {
            m244invoke();
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
        public final void m244invoke() {
            this.a.invoke();
        }
    }

    @Metadata(k = 3, mv = {1, 5, 1}, xi = 48)
    static final class g extends Lambda implements Function2<Composer, Integer, Unit> {
        final /* synthetic */ ld.d a;
        final /* synthetic */ od.g b;
        final /* synthetic */ Function1<WebView, Unit> c;
        final /* synthetic */ Function0<Unit> d;
        final /* synthetic */ Function0<Unit> e;
        final /* synthetic */ Function1<od.g.d, Unit> f;
        final /* synthetic */ int g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        g(ld.d dVar, od.g gVar, Function1<? super WebView, Unit> function1, Function0<Unit> function0, Function0<Unit> function2, Function1<? super od.g.d, Unit> function3, int i) {
            super(2);
            this.a = dVar;
            this.b = gVar;
            this.c = function1;
            this.d = function0;
            this.e = function2;
            this.f = function3;
            this.g = i;
        }

        public final void a(Composer composer, int i) {
            d.b(this.a, this.b, this.c, this.d, this.e, this.f, composer, k2.a(this.g | 1));
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            a((Composer) obj, ((Number) obj2).intValue());
            return Unit.INSTANCE;
        }
    }

    @Metadata(k = 3, mv = {1, 5, 1}, xi = 48)
    static final class h extends Lambda implements Function1<od.g.d, Unit> {
        final /* synthetic */ Function1<od.g.d, Unit> a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        h(Function1<? super od.g.d, Unit> function1) {
            super(1);
            this.a = function1;
        }

        public final void a(od.g.d dVar) {
            Intrinsics.checkNotNullParameter(dVar, "it");
            this.a.invoke(dVar);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            a((od.g.d) obj);
            return Unit.INSTANCE;
        }
    }

    public static final void a(a1<Boolean> a1Var, od.g gVar, od.c cVar, Function1<? super WebView, Unit> function1, Function0<Unit> function0, Function0<Unit> function2, Composer composer, int i) {
        Composer composer2;
        Intrinsics.checkNotNullParameter(a1Var, "isVisible");
        Intrinsics.checkNotNullParameter(gVar, "inAppMessageSettings");
        Intrinsics.checkNotNullParameter(cVar, "gestureTracker");
        Intrinsics.checkNotNullParameter(function1, "onCreated");
        Intrinsics.checkNotNullParameter(function0, "onDisposed");
        Intrinsics.checkNotNullParameter(function2, "onBackPressed");
        Composer composerD = composer.D(-509574427);
        if (androidx.compose.runtime.d.P()) {
            androidx.compose.runtime.d.Y(-509574427, i, -1, "com.adobe.marketing.mobile.services.ui.message.views.Message (Message.kt:92)");
        }
        if (gVar.getShouldTakeOverUi()) {
            composerD.N(1613314286);
            Context context = (Context) composerD.p(AndroidCompositionLocals_androidKt.g());
            composerD.N(-492369756);
            Object objO = composerD.O();
            if (objO == Composer.a.a()) {
                objO = null;
                try {
                    ApplicationInfo applicationInfo = context.getPackageManager().getPackageInfo(context.getPackageName(), 0).applicationInfo;
                    if (applicationInfo != null) {
                        objO = Integer.valueOf(applicationInfo.targetSdkVersion);
                    }
                } catch (PackageManager.NameNotFoundException unused) {
                }
                composerD.I(objO);
            }
            composerD.Z();
            Integer num = (Integer) objO;
            j jVar = new j(true, false, (s) null, 4, (DefaultConstructorMarker) null);
            composerD.N(1157296644);
            boolean zChanged = composerD.changed(function2);
            Object objO2 = composerD.O();
            if (zChanged || objO2 == Composer.a.a()) {
                objO2 = new a(function2);
                composerD.I(objO2);
            }
            composerD.Z();
            composer2 = composerD;
            androidx.compose.ui.window.a.a((Function0) objO2, jVar, v.b(composerD, 264536819, true, new b(a1Var, gVar, cVar, i, function1, function0, num)), composer2, 432, 0);
            composer2.Z();
        } else {
            composerD.N(1613317521);
            C0173c.a(a1Var, gVar, cVar, function1, function0, composerD, a1.d | 576 | (i & 14) | (i & 7168) | (57344 & i));
            composer2 = composerD;
            composer2.Z();
        }
        if (androidx.compose.runtime.d.P()) {
            androidx.compose.runtime.d.X();
        }
        d3 d3VarF = composer2.F();
        if (d3VarF == null) {
            return;
        }
        d3VarF.a(new c(a1Var, gVar, cVar, function1, function0, function2, i));
    }

    public static final void b(ld.d dVar, od.g gVar, Function1<? super WebView, Unit> function1, Function0<Unit> function0, Function0<Unit> function2, Function1<? super od.g.d, Unit> function3, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(dVar, "presentationStateManager");
        Intrinsics.checkNotNullParameter(gVar, "inAppMessageSettings");
        Intrinsics.checkNotNullParameter(function1, "onCreated");
        Intrinsics.checkNotNullParameter(function0, "onDisposed");
        Intrinsics.checkNotNullParameter(function2, "onBackPressed");
        Intrinsics.checkNotNullParameter(function3, "onGestureDetected");
        Composer composerD = composer.D(119985709);
        if (androidx.compose.runtime.d.P()) {
            androidx.compose.runtime.d.Y(119985709, i, -1, "com.adobe.marketing.mobile.services.ui.message.views.MessageScreen (Message.kt:46)");
        }
        composerD.N(-492369756);
        Object objO = composerD.O();
        Composer.a aVar = Composer.a;
        if (objO == aVar.a()) {
            objO = new od.c(pd.b.a.b(gVar.getDismissAnimation()), gVar.i().keySet(), new h(function3));
            composerD.I(objO);
        }
        composerD.Z();
        od.c cVar = (od.c) objO;
        boolean z = dVar.a().getValue() == m.a.VISIBLE;
        composerD.N(1157296644);
        boolean zChanged = composerD.changed(function2);
        Object objO2 = composerD.O();
        if (zChanged || objO2 == aVar.a()) {
            objO2 = new C0094d(function2);
            composerD.I(objO2);
        }
        composerD.Z();
        d.m.g(z, (Function0) objO2, composerD, 0, 0);
        a1<Boolean> a1VarB = dVar.b();
        composerD.N(1157296644);
        boolean zChanged2 = composerD.changed(function1);
        Object objO3 = composerD.O();
        if (zChanged2 || objO3 == aVar.a()) {
            objO3 = new e(function1);
            composerD.I(objO3);
        }
        composerD.Z();
        Function1 function4 = (Function1) objO3;
        composerD.N(1157296644);
        boolean zChanged3 = composerD.changed(function0);
        Object objO4 = composerD.O();
        if (zChanged3 || objO4 == aVar.a()) {
            objO4 = new f(function0);
            composerD.I(objO4);
        }
        composerD.Z();
        a(a1VarB, gVar, cVar, function4, (Function0) objO4, function2, composerD, a1.d | 576 | ((i << 3) & 458752));
        if (androidx.compose.runtime.d.P()) {
            androidx.compose.runtime.d.X();
        }
        d3 d3VarF = composerD.F();
        if (d3VarF == null) {
            return;
        }
        d3VarF.a(new g(dVar, gVar, function1, function0, function2, function3, i));
    }
}
