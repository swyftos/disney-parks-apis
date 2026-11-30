package kd;

import androidx.compose.animation.f;
import androidx.compose.runtime.Composer;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.x1;
import androidx.compose.ui.window.j;
import androidx.compose.ui.window.s;
import apptentive.com.android.feedback.utils.StreamSearcher;
import b1.v;
import jd.c;
import k1.d3;
import k1.k2;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import ld.d;
import z.a1;
import z.h0;

/* JADX INFO: loaded from: hkdl-dex\classes12.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\u001aI\u0010\t\u001a\u00020\u00052\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0001¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Lld/d;", "presentationStateManager", "Ljd/c;", "alertSettings", "Lkotlin/Function0;", "", "onPositiveResponse", "onNegativeResponse", "onBackPressed", "a", "(Lld/d;Ljd/c;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "core_phoneRelease"}, k = 2, mv = {1, 5, 1}, xi = 48)
public final class a {

    /* JADX INFO: renamed from: kd.a$a, reason: collision with other inner class name */
    @Metadata(k = 3, mv = {1, 5, 1}, xi = 48)
    @SourceDebugExtension({"SMAP\nAlertScreen.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AlertScreen.kt\ncom/adobe/marketing/mobile/services/ui/alert/views/AlertScreenKt$AlertScreen$1\n+ 2 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 3 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,92:1\n36#2:93\n1114#3,6:94\n*S KotlinDebug\n*F\n+ 1 AlertScreen.kt\ncom/adobe/marketing/mobile/services/ui/alert/views/AlertScreenKt$AlertScreen$1\n*L\n79#1:93\n79#1:94,6\n*E\n"})
    static final class C0065a extends Lambda implements Function3<y.e, Composer, Integer, Unit> {
        final /* synthetic */ Function0<Unit> a;
        final /* synthetic */ int b;
        final /* synthetic */ Function0<Unit> c;
        final /* synthetic */ Function0<Unit> d;

        /* JADX INFO: renamed from: kd.a$a$a, reason: collision with other inner class name */
        @Metadata(k = 3, mv = {1, 5, 1}, xi = 48)
        static final class C0066a extends Lambda implements Function0<Unit> {
            final /* synthetic */ Function0<Unit> a;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C0066a(Function0<Unit> function0) {
                super(0);
                this.a = function0;
            }

            public /* bridge */ /* synthetic */ Object invoke() {
                m233invoke();
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m233invoke() {
                this.a.invoke();
            }
        }

        /* JADX INFO: renamed from: kd.a$a$b */
        @Metadata(k = 3, mv = {1, 5, 1}, xi = 48)
        @SourceDebugExtension({"SMAP\nAlertScreen.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AlertScreen.kt\ncom/adobe/marketing/mobile/services/ui/alert/views/AlertScreenKt$AlertScreen$1$2\n+ 2 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 3 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,92:1\n36#2:93\n1114#3,6:94\n*S KotlinDebug\n*F\n+ 1 AlertScreen.kt\ncom/adobe/marketing/mobile/services/ui/alert/views/AlertScreenKt$AlertScreen$1$2\n*L\n62#1:93\n62#1:94,6\n*E\n"})
        static final class b extends Lambda implements Function2<Composer, Integer, Unit> {
            final /* synthetic */ Function0<Unit> a;
            final /* synthetic */ int b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            b(jd.c cVar, Function0<Unit> function0, int i) {
                super(2);
                this.a = function0;
                this.b = i;
            }

            public final void a(Composer composer, int i) {
                if ((i & 11) == 2 && composer.c()) {
                    composer.r();
                } else {
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.Y(-577311655, i, -1, "com.adobe.marketing.mobile.services.ui.alert.views.AlertScreen.<anonymous>.<anonymous> (AlertScreen.kt:58)");
                    }
                    throw null;
                }
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                a((Composer) obj, ((Number) obj2).intValue());
                return Unit.INSTANCE;
            }
        }

        /* JADX INFO: renamed from: kd.a$a$c */
        @Metadata(k = 3, mv = {1, 5, 1}, xi = 48)
        @SourceDebugExtension({"SMAP\nAlertScreen.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AlertScreen.kt\ncom/adobe/marketing/mobile/services/ui/alert/views/AlertScreenKt$AlertScreen$1$3\n+ 2 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 3 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,92:1\n36#2:93\n1114#3,6:94\n*S KotlinDebug\n*F\n+ 1 AlertScreen.kt\ncom/adobe/marketing/mobile/services/ui/alert/views/AlertScreenKt$AlertScreen$1$3\n*L\n72#1:93\n72#1:94,6\n*E\n"})
        static final class c extends Lambda implements Function2<Composer, Integer, Unit> {
            final /* synthetic */ Function0<Unit> a;
            final /* synthetic */ int b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            c(jd.c cVar, Function0<Unit> function0, int i) {
                super(2);
                this.a = function0;
                this.b = i;
            }

            public final void a(Composer composer, int i) {
                if ((i & 11) == 2 && composer.c()) {
                    composer.r();
                } else {
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.Y(1587721179, i, -1, "com.adobe.marketing.mobile.services.ui.alert.views.AlertScreen.<anonymous>.<anonymous> (AlertScreen.kt:68)");
                    }
                    throw null;
                }
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                a((Composer) obj, ((Number) obj2).intValue());
                return Unit.INSTANCE;
            }
        }

        /* JADX INFO: renamed from: kd.a$a$d */
        @Metadata(k = 3, mv = {1, 5, 1}, xi = 48)
        static final class d extends Lambda implements Function2<Composer, Integer, Unit> {
            d(jd.c cVar) {
                super(2);
            }

            public final void a(Composer composer, int i) {
                if ((i & 11) == 2 && composer.c()) {
                    composer.r();
                } else {
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.Y(522753948, i, -1, "com.adobe.marketing.mobile.services.ui.alert.views.AlertScreen.<anonymous>.<anonymous> (AlertScreen.kt:46)");
                    }
                    throw null;
                }
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                a((Composer) obj, ((Number) obj2).intValue());
                return Unit.INSTANCE;
            }
        }

        /* JADX INFO: renamed from: kd.a$a$e */
        @Metadata(k = 3, mv = {1, 5, 1}, xi = 48)
        static final class e extends Lambda implements Function2<Composer, Integer, Unit> {
            e(jd.c cVar) {
                super(2);
            }

            public final void a(Composer composer, int i) {
                if ((i & 11) == 2 && composer.c()) {
                    composer.r();
                } else {
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.Y(-542213283, i, -1, "com.adobe.marketing.mobile.services.ui.alert.views.AlertScreen.<anonymous>.<anonymous> (AlertScreen.kt:52)");
                    }
                    throw null;
                }
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                a((Composer) obj, ((Number) obj2).intValue());
                return Unit.INSTANCE;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C0065a(Function0<Unit> function0, int i, jd.c cVar, Function0<Unit> function1, Function0<Unit> function2) {
            super(3);
            this.a = function0;
            this.b = i;
            this.c = function1;
            this.d = function2;
        }

        public final void a(y.e eVar, Composer composer, int i) {
            Intrinsics.checkNotNullParameter(eVar, "$this$AnimatedVisibility");
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(238366737, i, -1, "com.adobe.marketing.mobile.services.ui.alert.views.AlertScreen.<anonymous> (AlertScreen.kt:44)");
            }
            j jVar = new j(true, false, (s) null, 4, (DefaultConstructorMarker) null);
            Function0<Unit> function0 = this.a;
            composer.N(1157296644);
            boolean zChanged = composer.changed(function0);
            Object objO = composer.O();
            if (zChanged || objO == Composer.a.a()) {
                objO = new C0066a(function0);
                composer.I(objO);
            }
            composer.Z();
            v.c((Function0) objO, s1.v.b(composer, -577311655, true, new b(null, this.c, this.b)), (Modifier) null, s1.v.b(composer, 1587721179, true, new c(null, this.d, this.b)), s1.v.b(composer, 522753948, true, new d(null)), s1.v.b(composer, -542213283, true, new e(null)), (x1) null, 0L, 0L, jVar, composer, 805530672, 452);
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
            a((y.e) obj, (Composer) obj2, ((Number) obj3).intValue());
            return Unit.INSTANCE;
        }
    }

    @Metadata(k = 3, mv = {1, 5, 1}, xi = 48)
    static final class b extends Lambda implements Function2<Composer, Integer, Unit> {
        final /* synthetic */ d a;
        final /* synthetic */ Function0<Unit> b;
        final /* synthetic */ Function0<Unit> c;
        final /* synthetic */ Function0<Unit> d;
        final /* synthetic */ int e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(d dVar, c cVar, Function0<Unit> function0, Function0<Unit> function1, Function0<Unit> function2, int i) {
            super(2);
            this.a = dVar;
            this.b = function0;
            this.c = function1;
            this.d = function2;
            this.e = i;
        }

        public final void a(Composer composer, int i) {
            a.a(this.a, null, this.b, this.c, this.d, composer, k2.a(this.e | 1));
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            a((Composer) obj, ((Number) obj2).intValue());
            return Unit.INSTANCE;
        }
    }

    public static final void a(d dVar, c cVar, Function0<Unit> function0, Function0<Unit> function1, Function0<Unit> function2, Composer composer, int i) {
        int i2;
        Intrinsics.checkNotNullParameter(dVar, "presentationStateManager");
        Intrinsics.checkNotNullParameter(cVar, "alertSettings");
        Intrinsics.checkNotNullParameter(function0, "onPositiveResponse");
        Intrinsics.checkNotNullParameter(function1, "onNegativeResponse");
        Intrinsics.checkNotNullParameter(function2, "onBackPressed");
        Composer composerD = composer.D(-628276247);
        if ((i & 14) == 0) {
            i2 = (composerD.changed(dVar) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 112) == 0) {
            i2 |= composerD.changed(cVar) ? 32 : 16;
        }
        if ((i & 896) == 0) {
            i2 |= composerD.R(function0) ? 256 : 128;
        }
        if ((i & 7168) == 0) {
            i2 |= composerD.R(function1) ? 2048 : StreamSearcher.MAX_PATTERN_LENGTH;
        }
        if ((57344 & i) == 0) {
            i2 |= composerD.R(function2) ? 16384 : 8192;
        }
        if ((46811 & i2) == 9362 && composerD.c()) {
            composerD.r();
        } else {
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(-628276247, i2, -1, "com.adobe.marketing.mobile.services.ui.alert.views.AlertScreen (AlertScreen.kt:34)");
            }
            y.d.f(dVar.b(), (Modifier) null, f.o((h0) null, 0.0f, 3, (Object) null), (androidx.compose.animation.j) null, (String) null, s1.v.b(composerD, 238366737, true, new C0065a(function2, i2, cVar, function0, function1)), composerD, a1.d | 196992, 26);
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
        }
        d3 d3VarF = composerD.F();
        if (d3VarF == null) {
            return;
        }
        d3VarF.a(new b(dVar, cVar, function0, function1, function2, i));
    }
}
