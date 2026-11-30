package rd;

import a0.a1;
import a0.h0;
import androidx.compose.animation.f;
import androidx.compose.ui.e;
import androidx.compose.ui.graphics.x1;
import androidx.compose.ui.window.j;
import androidx.compose.ui.window.s;
import apptentive.com.android.feedback.utils.StreamSearcher;
import c1.u;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import n1.b3;
import n1.m;
import n1.w;
import n1.w3;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import qd.c;
import sd.d;
import v1.v;

/* JADX INFO: loaded from: dlr-dex\classes24.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\u001aI\u0010\t\u001a\u00020\u00052\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0001¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Lsd/d;", "presentationStateManager", "Lqd/c;", "alertSettings", "Lkotlin/Function0;", "", "onPositiveResponse", "onNegativeResponse", "onBackPressed", "a", "(Lsd/d;Lqd/c;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Ln1/m;I)V", "core_phoneRelease"}, k = 2, mv = {1, 5, 1}, xi = 48)
public final class a {

    /* JADX INFO: renamed from: rd.a$a, reason: collision with other inner class name */
    @Metadata(k = 3, mv = {1, 5, 1}, xi = 48)
    @SourceDebugExtension({"SMAP\nAlertScreen.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AlertScreen.kt\ncom/adobe/marketing/mobile/services/ui/alert/views/AlertScreenKt$AlertScreen$1\n+ 2 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 3 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,92:1\n36#2:93\n1114#3,6:94\n*S KotlinDebug\n*F\n+ 1 AlertScreen.kt\ncom/adobe/marketing/mobile/services/ui/alert/views/AlertScreenKt$AlertScreen$1\n*L\n79#1:93\n79#1:94,6\n*E\n"})
    static final class C0084a extends Lambda implements Function3<z.e, m, Integer, Unit> {
        final /* synthetic */ Function0<Unit> l;
        final /* synthetic */ int p;
        final /* synthetic */ Function0<Unit> q;
        final /* synthetic */ Function0<Unit> r;

        /* JADX INFO: renamed from: rd.a$a$a, reason: collision with other inner class name */
        @Metadata(k = 3, mv = {1, 5, 1}, xi = 48)
        static final class C0085a extends Lambda implements Function0<Unit> {
            final /* synthetic */ Function0<Unit> l;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C0085a(Function0<Unit> function0) {
                super(0);
                this.l = function0;
            }

            public /* bridge */ /* synthetic */ Object invoke() {
                m245invoke();
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m245invoke() {
                this.l.invoke();
            }
        }

        /* JADX INFO: renamed from: rd.a$a$b */
        @Metadata(k = 3, mv = {1, 5, 1}, xi = 48)
        @SourceDebugExtension({"SMAP\nAlertScreen.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AlertScreen.kt\ncom/adobe/marketing/mobile/services/ui/alert/views/AlertScreenKt$AlertScreen$1$2\n+ 2 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 3 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,92:1\n36#2:93\n1114#3,6:94\n*S KotlinDebug\n*F\n+ 1 AlertScreen.kt\ncom/adobe/marketing/mobile/services/ui/alert/views/AlertScreenKt$AlertScreen$1$2\n*L\n62#1:93\n62#1:94,6\n*E\n"})
        static final class b extends Lambda implements Function2<m, Integer, Unit> {
            final /* synthetic */ Function0<Unit> l;
            final /* synthetic */ int p;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            b(qd.c cVar, Function0<Unit> function0, int i) {
                super(2);
                this.l = function0;
                this.p = i;
            }

            public final void a(@Nullable m mVar, int i) {
                if ((i & 11) == 2 && mVar.b()) {
                    mVar.n();
                } else {
                    if (w.P()) {
                        w.Y(-577311655, i, -1, "com.adobe.marketing.mobile.services.ui.alert.views.AlertScreen.<anonymous>.<anonymous> (AlertScreen.kt:58)");
                    }
                    throw null;
                }
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                a((m) obj, ((Number) obj2).intValue());
                return Unit.INSTANCE;
            }
        }

        /* JADX INFO: renamed from: rd.a$a$c */
        @Metadata(k = 3, mv = {1, 5, 1}, xi = 48)
        @SourceDebugExtension({"SMAP\nAlertScreen.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AlertScreen.kt\ncom/adobe/marketing/mobile/services/ui/alert/views/AlertScreenKt$AlertScreen$1$3\n+ 2 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 3 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,92:1\n36#2:93\n1114#3,6:94\n*S KotlinDebug\n*F\n+ 1 AlertScreen.kt\ncom/adobe/marketing/mobile/services/ui/alert/views/AlertScreenKt$AlertScreen$1$3\n*L\n72#1:93\n72#1:94,6\n*E\n"})
        static final class c extends Lambda implements Function2<m, Integer, Unit> {
            final /* synthetic */ Function0<Unit> l;
            final /* synthetic */ int p;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            c(qd.c cVar, Function0<Unit> function0, int i) {
                super(2);
                this.l = function0;
                this.p = i;
            }

            public final void a(@Nullable m mVar, int i) {
                if ((i & 11) == 2 && mVar.b()) {
                    mVar.n();
                } else {
                    if (w.P()) {
                        w.Y(1587721179, i, -1, "com.adobe.marketing.mobile.services.ui.alert.views.AlertScreen.<anonymous>.<anonymous> (AlertScreen.kt:68)");
                    }
                    throw null;
                }
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                a((m) obj, ((Number) obj2).intValue());
                return Unit.INSTANCE;
            }
        }

        /* JADX INFO: renamed from: rd.a$a$d */
        @Metadata(k = 3, mv = {1, 5, 1}, xi = 48)
        static final class d extends Lambda implements Function2<m, Integer, Unit> {
            d(qd.c cVar) {
                super(2);
            }

            public final void a(@Nullable m mVar, int i) {
                if ((i & 11) == 2 && mVar.b()) {
                    mVar.n();
                } else {
                    if (w.P()) {
                        w.Y(522753948, i, -1, "com.adobe.marketing.mobile.services.ui.alert.views.AlertScreen.<anonymous>.<anonymous> (AlertScreen.kt:46)");
                    }
                    throw null;
                }
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                a((m) obj, ((Number) obj2).intValue());
                return Unit.INSTANCE;
            }
        }

        /* JADX INFO: renamed from: rd.a$a$e */
        @Metadata(k = 3, mv = {1, 5, 1}, xi = 48)
        static final class e extends Lambda implements Function2<m, Integer, Unit> {
            e(qd.c cVar) {
                super(2);
            }

            public final void a(@Nullable m mVar, int i) {
                if ((i & 11) == 2 && mVar.b()) {
                    mVar.n();
                } else {
                    if (w.P()) {
                        w.Y(-542213283, i, -1, "com.adobe.marketing.mobile.services.ui.alert.views.AlertScreen.<anonymous>.<anonymous> (AlertScreen.kt:52)");
                    }
                    throw null;
                }
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                a((m) obj, ((Number) obj2).intValue());
                return Unit.INSTANCE;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C0084a(Function0<Unit> function0, int i, qd.c cVar, Function0<Unit> function1, Function0<Unit> function2) {
            super(3);
            this.l = function0;
            this.p = i;
            this.q = function1;
            this.r = function2;
        }

        public final void a(@NotNull z.e eVar, @Nullable m mVar, int i) {
            Intrinsics.checkNotNullParameter(eVar, "$this$AnimatedVisibility");
            if (w.P()) {
                w.Y(238366737, i, -1, "com.adobe.marketing.mobile.services.ui.alert.views.AlertScreen.<anonymous> (AlertScreen.kt:44)");
            }
            j jVar = new j(true, false, (s) null, 4, (DefaultConstructorMarker) null);
            Function0<Unit> function0 = this.l;
            mVar.L(1157296644);
            boolean zChanged = mVar.changed(function0);
            Object objN = mVar.N();
            if (zChanged || objN == m.a.a()) {
                objN = new C0085a(function0);
                mVar.G(objN);
            }
            mVar.X();
            u.c((Function0) objN, v.b(mVar, -577311655, true, new b(null, this.q, this.p)), (androidx.compose.ui.e) null, v.b(mVar, 1587721179, true, new c(null, this.r, this.p)), v.b(mVar, 522753948, true, new d(null)), v.b(mVar, -542213283, true, new e(null)), (x1) null, 0L, 0L, jVar, mVar, 805530672, 452);
            if (w.P()) {
                w.X();
            }
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
            a((z.e) obj, (m) obj2, ((Number) obj3).intValue());
            return Unit.INSTANCE;
        }
    }

    @Metadata(k = 3, mv = {1, 5, 1}, xi = 48)
    static final class b extends Lambda implements Function2<m, Integer, Unit> {
        final /* synthetic */ d l;
        final /* synthetic */ Function0<Unit> p;
        final /* synthetic */ Function0<Unit> q;
        final /* synthetic */ Function0<Unit> r;
        final /* synthetic */ int s;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(d dVar, c cVar, Function0<Unit> function0, Function0<Unit> function1, Function0<Unit> function2, int i) {
            super(2);
            this.l = dVar;
            this.p = function0;
            this.q = function1;
            this.r = function2;
            this.s = i;
        }

        public final void a(@Nullable m mVar, int i) {
            a.a(this.l, null, this.p, this.q, this.r, mVar, b3.a(this.s | 1));
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            a((m) obj, ((Number) obj2).intValue());
            return Unit.INSTANCE;
        }
    }

    public static final void a(@NotNull d dVar, @NotNull c cVar, @NotNull Function0<Unit> function0, @NotNull Function0<Unit> function1, @NotNull Function0<Unit> function2, @Nullable m mVar, int i) {
        int i2;
        Intrinsics.checkNotNullParameter(dVar, "presentationStateManager");
        Intrinsics.checkNotNullParameter(cVar, "alertSettings");
        Intrinsics.checkNotNullParameter(function0, "onPositiveResponse");
        Intrinsics.checkNotNullParameter(function1, "onNegativeResponse");
        Intrinsics.checkNotNullParameter(function2, "onBackPressed");
        m mVarA = mVar.A(-628276247);
        if ((i & 14) == 0) {
            i2 = (mVarA.changed(dVar) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 112) == 0) {
            i2 |= mVarA.changed(cVar) ? 32 : 16;
        }
        if ((i & 896) == 0) {
            i2 |= mVarA.P(function0) ? 256 : 128;
        }
        if ((i & 7168) == 0) {
            i2 |= mVarA.P(function1) ? 2048 : StreamSearcher.MAX_PATTERN_LENGTH;
        }
        if ((57344 & i) == 0) {
            i2 |= mVarA.P(function2) ? 16384 : 8192;
        }
        if ((46811 & i2) == 9362 && mVarA.b()) {
            mVarA.n();
        } else {
            if (w.P()) {
                w.Y(-628276247, i2, -1, "com.adobe.marketing.mobile.services.ui.alert.views.AlertScreen (AlertScreen.kt:34)");
            }
            z.d.d(dVar.b(), (e) null, f.o((h0) null, 0.0f, 3, (Object) null), (androidx.compose.animation.j) null, (String) null, v.b(mVarA, 238366737, true, new C0084a(function2, i2, cVar, function0, function1)), mVarA, a1.d | 196992, 26);
            if (w.P()) {
                w.X();
            }
        }
        w3 w3VarC = mVarA.C();
        if (w3VarC == null) {
            return;
        }
        w3VarC.a(new b(dVar, cVar, function0, function1, function2, i));
    }
}
