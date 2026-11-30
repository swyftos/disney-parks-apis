package ud;

import a0.a1;
import a0.h0;
import android.content.res.Configuration;
import androidx.compose.animation.f;
import androidx.compose.animation.j;
import androidx.compose.ui.graphics.z0;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import n1.b3;
import n1.m;
import n1.v4;
import n1.w;
import n1.w3;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import td.d;
import v1.v;
import z.e;

/* JADX INFO: loaded from: dlr-dex\classes24.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001aL\u0010\f\u001a\u00020\u00072\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00070\tH\u0001ø\u0001\u0000¢\u0006\u0004\b\f\u0010\r\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u000e"}, d2 = {"Lsd/d;", "presentationStateManager", "Ltd/d;", "floatingButtonSettings", "Ltd/e;", "floatingButtonViewModel", "Lkotlin/Function0;", "", "onTapDetected", "Lkotlin/Function1;", "Lh2/e;", "onPanDetected", "a", "(Lsd/d;Ltd/d;Ltd/e;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Ln1/m;I)V", "core_phoneRelease"}, k = 2, mv = {1, 5, 1}, xi = 48)
public final class b {

    @Metadata(k = 3, mv = {1, 5, 1}, xi = 48)
    @SourceDebugExtension({"SMAP\nFloatingButtonScreen.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FloatingButtonScreen.kt\ncom/adobe/marketing/mobile/services/ui/floatingbutton/views/FloatingButtonScreenKt$FloatingButtonScreen$1\n+ 2 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 3 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 4 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,63:1\n76#2:64\n36#3:65\n1114#4,6:66\n*S KotlinDebug\n*F\n+ 1 FloatingButtonScreen.kt\ncom/adobe/marketing/mobile/services/ui/floatingbutton/views/FloatingButtonScreenKt$FloatingButtonScreen$1\n*L\n45#1:64\n55#1:65\n55#1:66,6\n*E\n"})
    static final class a extends Lambda implements Function3<e, m, Integer, Unit> {
        final /* synthetic */ d l;
        final /* synthetic */ td.e p;
        final /* synthetic */ Function0<Unit> q;
        final /* synthetic */ int r;
        final /* synthetic */ Function1<h2.e, Unit> s;

        /* JADX INFO: renamed from: ud.b$a$a, reason: collision with other inner class name */
        @Metadata(k = 3, mv = {1, 5, 1}, xi = 48)
        static final class C0098a extends Lambda implements Function0<Unit> {
            final /* synthetic */ Function0<Unit> l;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C0098a(Function0<Unit> function0) {
                super(0);
                this.l = function0;
            }

            public /* bridge */ /* synthetic */ Object invoke() {
                m250invoke();
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m250invoke() {
                this.l.invoke();
            }
        }

        /* JADX INFO: renamed from: ud.b$a$b, reason: collision with other inner class name */
        @Metadata(k = 3, mv = {1, 5, 1}, xi = 48)
        static final class C0099b extends Lambda implements Function1<h2.e, Unit> {
            final /* synthetic */ td.e l;
            final /* synthetic */ int p;
            final /* synthetic */ Function1<h2.e, Unit> q;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C0099b(td.e eVar, int i, Function1<? super h2.e, Unit> function1) {
                super(1);
                this.l = eVar;
                this.p = i;
                this.q = function1;
            }

            public final void a(long j) {
                this.l.e(j, this.p);
                this.q.invoke(h2.e.d(j));
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                a(((h2.e) obj).t());
                return Unit.INSTANCE;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(d dVar, td.e eVar, Function0<Unit> function0, int i, Function1<? super h2.e, Unit> function1) {
            super(3);
            this.l = dVar;
            this.p = eVar;
            this.q = function0;
            this.r = i;
            this.s = function1;
        }

        public final void a(@NotNull e eVar, @Nullable m mVar, int i) {
            Intrinsics.checkNotNullParameter(eVar, "$this$AnimatedVisibility");
            if (w.P()) {
                w.Y(-771451050, i, -1, "com.adobe.marketing.mobile.services.ui.floatingbutton.views.FloatingButtonScreen.<anonymous> (FloatingButtonScreen.kt:43)");
            }
            int i2 = ((Configuration) mVar.l(AndroidCompositionLocals_androidKt.f())).orientation;
            d dVar = this.l;
            v4<z0> v4VarA = this.p.a();
            long landscapeOffSet = i2 == 2 ? this.p.getLandscapeOffSet() : this.p.getPortraitOffSet();
            Function0<Unit> function0 = this.q;
            mVar.L(1157296644);
            boolean zChanged = mVar.changed(function0);
            Object objN = mVar.N();
            if (zChanged || objN == m.a.a()) {
                objN = new C0098a(function0);
                mVar.G(objN);
            }
            mVar.X();
            ud.a.a(dVar, v4VarA, landscapeOffSet, (Function0) objN, new C0099b(this.p, i2, this.s), mVar, 8, 0);
            if (w.P()) {
                w.X();
            }
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
            a((e) obj, (m) obj2, ((Number) obj3).intValue());
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: ud.b$b, reason: collision with other inner class name */
    @Metadata(k = 3, mv = {1, 5, 1}, xi = 48)
    static final class C0100b extends Lambda implements Function2<m, Integer, Unit> {
        final /* synthetic */ sd.d l;
        final /* synthetic */ d p;
        final /* synthetic */ td.e q;
        final /* synthetic */ Function0<Unit> r;
        final /* synthetic */ Function1<h2.e, Unit> s;
        final /* synthetic */ int t;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C0100b(sd.d dVar, d dVar2, td.e eVar, Function0<Unit> function0, Function1<? super h2.e, Unit> function1, int i) {
            super(2);
            this.l = dVar;
            this.p = dVar2;
            this.q = eVar;
            this.r = function0;
            this.s = function1;
            this.t = i;
        }

        public final void a(@Nullable m mVar, int i) {
            b.a(this.l, this.p, this.q, this.r, this.s, mVar, b3.a(this.t | 1));
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            a((m) obj, ((Number) obj2).intValue());
            return Unit.INSTANCE;
        }
    }

    public static final void a(@NotNull sd.d dVar, @NotNull d dVar2, @NotNull td.e eVar, @NotNull Function0<Unit> function0, @NotNull Function1<? super h2.e, Unit> function1, @Nullable m mVar, int i) {
        int i2;
        Intrinsics.checkNotNullParameter(dVar, "presentationStateManager");
        Intrinsics.checkNotNullParameter(dVar2, "floatingButtonSettings");
        Intrinsics.checkNotNullParameter(eVar, "floatingButtonViewModel");
        Intrinsics.checkNotNullParameter(function0, "onTapDetected");
        Intrinsics.checkNotNullParameter(function1, "onPanDetected");
        m mVarA = mVar.A(687015214);
        if (w.P()) {
            i2 = i;
            w.Y(687015214, i2, -1, "com.adobe.marketing.mobile.services.ui.floatingbutton.views.FloatingButtonScreen (FloatingButtonScreen.kt:33)");
        } else {
            i2 = i;
        }
        z.d.d(dVar.b(), (androidx.compose.ui.e) null, f.o((h0) null, 0.0f, 3, (Object) null), (j) null, (String) null, v.b(mVarA, -771451050, true, new a(dVar2, eVar, function0, i2, function1)), mVarA, 196992 | a1.d, 26);
        if (w.P()) {
            w.X();
        }
        w3 w3VarC = mVarA.C();
        if (w3VarC == null) {
            return;
        }
        w3VarC.a(new C0100b(dVar, dVar2, eVar, function0, function1, i));
    }
}
