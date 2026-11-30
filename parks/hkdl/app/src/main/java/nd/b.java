package nd;

import android.content.res.Configuration;
import androidx.compose.animation.f;
import androidx.compose.animation.j;
import androidx.compose.runtime.Composer;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.z0;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import k1.d3;
import k1.k2;
import k1.n3;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import md.d;
import s1.v;
import y.e;
import z.a1;
import z.h0;

/* JADX INFO: loaded from: hkdl-dex\classes12.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001aL\u0010\f\u001a\u00020\u00072\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00070\tH\u0001ø\u0001\u0000¢\u0006\u0004\b\f\u0010\r\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u000e"}, d2 = {"Lld/d;", "presentationStateManager", "Lmd/d;", "floatingButtonSettings", "Lmd/e;", "floatingButtonViewModel", "Lkotlin/Function0;", "", "onTapDetected", "Lkotlin/Function1;", "Le2/e;", "onPanDetected", "a", "(Lld/d;Lmd/d;Lmd/e;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;I)V", "core_phoneRelease"}, k = 2, mv = {1, 5, 1}, xi = 48)
public final class b {

    @Metadata(k = 3, mv = {1, 5, 1}, xi = 48)
    @SourceDebugExtension({"SMAP\nFloatingButtonScreen.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FloatingButtonScreen.kt\ncom/adobe/marketing/mobile/services/ui/floatingbutton/views/FloatingButtonScreenKt$FloatingButtonScreen$1\n+ 2 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 3 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 4 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,63:1\n76#2:64\n36#3:65\n1114#4,6:66\n*S KotlinDebug\n*F\n+ 1 FloatingButtonScreen.kt\ncom/adobe/marketing/mobile/services/ui/floatingbutton/views/FloatingButtonScreenKt$FloatingButtonScreen$1\n*L\n45#1:64\n55#1:65\n55#1:66,6\n*E\n"})
    static final class a extends Lambda implements Function3<e, Composer, Integer, Unit> {
        final /* synthetic */ d a;
        final /* synthetic */ md.e b;
        final /* synthetic */ Function0<Unit> c;
        final /* synthetic */ int d;
        final /* synthetic */ Function1<e2.e, Unit> e;

        /* JADX INFO: renamed from: nd.b$a$a, reason: collision with other inner class name */
        @Metadata(k = 3, mv = {1, 5, 1}, xi = 48)
        static final class C0079a extends Lambda implements Function0<Unit> {
            final /* synthetic */ Function0<Unit> a;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C0079a(Function0<Unit> function0) {
                super(0);
                this.a = function0;
            }

            public /* bridge */ /* synthetic */ Object invoke() {
                m238invoke();
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m238invoke() {
                this.a.invoke();
            }
        }

        /* JADX INFO: renamed from: nd.b$a$b, reason: collision with other inner class name */
        @Metadata(k = 3, mv = {1, 5, 1}, xi = 48)
        static final class C0080b extends Lambda implements Function1<e2.e, Unit> {
            final /* synthetic */ md.e a;
            final /* synthetic */ int b;
            final /* synthetic */ Function1<e2.e, Unit> c;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C0080b(md.e eVar, int i, Function1<? super e2.e, Unit> function1) {
                super(1);
                this.a = eVar;
                this.b = i;
                this.c = function1;
            }

            public final void a(long j) {
                this.a.e(j, this.b);
                this.c.invoke(e2.e.d(j));
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                a(((e2.e) obj).t());
                return Unit.INSTANCE;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(d dVar, md.e eVar, Function0<Unit> function0, int i, Function1<? super e2.e, Unit> function1) {
            super(3);
            this.a = dVar;
            this.b = eVar;
            this.c = function0;
            this.d = i;
            this.e = function1;
        }

        public final void a(e eVar, Composer composer, int i) {
            Intrinsics.checkNotNullParameter(eVar, "$this$AnimatedVisibility");
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(-771451050, i, -1, "com.adobe.marketing.mobile.services.ui.floatingbutton.views.FloatingButtonScreen.<anonymous> (FloatingButtonScreen.kt:43)");
            }
            int i2 = ((Configuration) composer.p(AndroidCompositionLocals_androidKt.f())).orientation;
            d dVar = this.a;
            n3<z0> n3VarA = this.b.a();
            long landscapeOffSet = i2 == 2 ? this.b.getLandscapeOffSet() : this.b.getPortraitOffSet();
            Function0<Unit> function0 = this.c;
            composer.N(1157296644);
            boolean zChanged = composer.changed(function0);
            Object objO = composer.O();
            if (zChanged || objO == Composer.a.a()) {
                objO = new C0079a(function0);
                composer.I(objO);
            }
            composer.Z();
            nd.a.a(dVar, n3VarA, landscapeOffSet, (Function0) objO, new C0080b(this.b, i2, this.e), composer, 8, 0);
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
            a((e) obj, (Composer) obj2, ((Number) obj3).intValue());
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: nd.b$b, reason: collision with other inner class name */
    @Metadata(k = 3, mv = {1, 5, 1}, xi = 48)
    static final class C0081b extends Lambda implements Function2<Composer, Integer, Unit> {
        final /* synthetic */ ld.d a;
        final /* synthetic */ d b;
        final /* synthetic */ md.e c;
        final /* synthetic */ Function0<Unit> d;
        final /* synthetic */ Function1<e2.e, Unit> e;
        final /* synthetic */ int f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C0081b(ld.d dVar, d dVar2, md.e eVar, Function0<Unit> function0, Function1<? super e2.e, Unit> function1, int i) {
            super(2);
            this.a = dVar;
            this.b = dVar2;
            this.c = eVar;
            this.d = function0;
            this.e = function1;
            this.f = i;
        }

        public final void a(Composer composer, int i) {
            b.a(this.a, this.b, this.c, this.d, this.e, composer, k2.a(this.f | 1));
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            a((Composer) obj, ((Number) obj2).intValue());
            return Unit.INSTANCE;
        }
    }

    public static final void a(ld.d dVar, d dVar2, md.e eVar, Function0<Unit> function0, Function1<? super e2.e, Unit> function1, Composer composer, int i) {
        int i2;
        Intrinsics.checkNotNullParameter(dVar, "presentationStateManager");
        Intrinsics.checkNotNullParameter(dVar2, "floatingButtonSettings");
        Intrinsics.checkNotNullParameter(eVar, "floatingButtonViewModel");
        Intrinsics.checkNotNullParameter(function0, "onTapDetected");
        Intrinsics.checkNotNullParameter(function1, "onPanDetected");
        Composer composerD = composer.D(687015214);
        if (androidx.compose.runtime.d.P()) {
            i2 = i;
            androidx.compose.runtime.d.Y(687015214, i2, -1, "com.adobe.marketing.mobile.services.ui.floatingbutton.views.FloatingButtonScreen (FloatingButtonScreen.kt:33)");
        } else {
            i2 = i;
        }
        y.d.f(dVar.b(), (Modifier) null, f.o((h0) null, 0.0f, 3, (Object) null), (j) null, (String) null, v.b(composerD, -771451050, true, new a(dVar2, eVar, function0, i2, function1)), composerD, 196992 | a1.d, 26);
        if (androidx.compose.runtime.d.P()) {
            androidx.compose.runtime.d.X();
        }
        d3 d3VarF = composerD.F();
        if (d3VarF == null) {
            return;
        }
        d3VarF.a(new C0081b(dVar, dVar2, eVar, function0, function1, i));
    }
}
