package a0;

import android.graphics.Color;
import androidx.compose.animation.f;
import androidx.compose.foundation.e1;
import androidx.compose.foundation.h;
import androidx.compose.foundation.layout.i3;
import androidx.compose.foundation.layout.q;
import androidx.compose.foundation.z;
import androidx.compose.ui.graphics.i0;
import androidx.compose.ui.graphics.k0;
import androidx.compose.ui.graphics.x1;
import androidx.compose.ui.platform.x2;
import f0.l;
import g3.j;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import n1.b3;
import n1.m;
import n1.w;
import n1.w3;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import v1.v;
import vd.c;
import vd.g;
import z.d;
import z.e;

/* JADX INFO: renamed from: xd.a, reason: from Kotlin metadata */
/* JADX INFO: loaded from: classes24.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u001a-\u0010\b\u001a\u00020\u00072\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u00002\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0005H\u0001¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"La0/a1;", "", "visibility", "Lvd/g;", "inAppMessageSettings", "Lvd/c;", "gestureTracker", "", "a", "(La0/a1;Lvd/g;Lvd/c;Ln1/m;I)V", "core_phoneRelease"}, k = 2, mv = {1, 5, 1}, xi = 48)
@SourceDebugExtension({"SMAP\nMessageBackdrop.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MessageBackdrop.kt\ncom/adobe/marketing/mobile/services/ui/message/views/MessageBackdropKt\n+ 2 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 3 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 4 Color.kt\nandroidx/core/graphics/ColorKt\n*L\n1#1,64:1\n25#2:65\n1114#3,3:66\n1117#3,3:70\n470#4:69\n*S KotlinDebug\n*F\n+ 1 MessageBackdrop.kt\ncom/adobe/marketing/mobile/services/ui/message/views/MessageBackdropKt\n*L\n43#1:65\n43#1:66,3\n43#1:70,3\n43#1:69\n*E\n"})
public final class a1 {

    /* JADX INFO: renamed from: xd.a$a */
    @Metadata(k = 3, mv = {1, 5, 1}, xi = 48)
    @SourceDebugExtension({"SMAP\nMessageBackdrop.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MessageBackdrop.kt\ncom/adobe/marketing/mobile/services/ui/message/views/MessageBackdropKt$MessageBackdrop$1\n+ 2 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 3 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,64:1\n25#2:65\n1114#3,6:66\n*S KotlinDebug\n*F\n+ 1 MessageBackdrop.kt\ncom/adobe/marketing/mobile/services/ui/message/views/MessageBackdropKt$MessageBackdrop$1\n*L\n55#1:65\n55#1:66,6\n*E\n"})
    static final class a extends Lambda implements Function3<e, m, Integer, Unit> {
        final /* synthetic */ long l;
        final /* synthetic */ g p;
        final /* synthetic */ c q;

        /* JADX INFO: renamed from: xd.a$a$a, reason: collision with other inner class name */
        @Metadata(k = 3, mv = {1, 5, 1}, xi = 48)
        static final class C0107a extends Lambda implements Function0<Unit> {
            final /* synthetic */ c l;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C0107a(c cVar) {
                super(0);
                this.l = cVar;
            }

            public /* bridge */ /* synthetic */ Object invoke() {
                m253invoke();
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m253invoke() {
                this.l.c(g.d.TAP_BACKGROUND);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(long j, g gVar, c cVar) {
            super(3);
            this.l = j;
            this.p = gVar;
            this.q = cVar;
        }

        public final void a(@NotNull e eVar, @Nullable m mVar, int i) {
            Intrinsics.checkNotNullParameter(eVar, "$this$AnimatedVisibility");
            if (w.P()) {
                w.Y(-1477579204, i, -1, "com.adobe.marketing.mobile.services.ui.message.views.MessageBackdrop.<anonymous> (MessageBackdrop.kt:46)");
            }
            androidx.compose.ui.e eVarD = h.d(i3.f(androidx.compose.ui.e.a, 0.0f, 1, (Object) null), i0.q(this.l, this.p.getBackdropOpacity(), 0.0f, 0.0f, 0.0f, 14, (Object) null), (x1) null, 2, (Object) null);
            mVar.L(-492369756);
            Object objN = mVar.N();
            if (objN == m.a.a()) {
                objN = l.a();
                mVar.G(objN);
            }
            mVar.X();
            q.b(x2.a(z.f(eVarD, (f0.m) objN, (e1) null, true, (String) null, (j) null, new C0107a(this.q), 24, (Object) null), "messageBackdrop"), mVar, 0);
            if (w.P()) {
                w.X();
            }
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
            a((e) obj, (m) obj2, ((Number) obj3).intValue());
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: xd.a$b */
    @Metadata(k = 3, mv = {1, 5, 1}, xi = 48)
    static final class b extends Lambda implements Function2<m, Integer, Unit> {
        final /* synthetic */ a0.a1<Boolean> l;
        final /* synthetic */ g p;
        final /* synthetic */ c q;
        final /* synthetic */ int r;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(a0.a1<Boolean> a1Var, g gVar, c cVar, int i) {
            super(2);
            this.l = a1Var;
            this.p = gVar;
            this.q = cVar;
            this.r = i;
        }

        public final void a(@Nullable m mVar, int i) {
            a1.a(this.l, this.p, this.q, mVar, b3.a(this.r | 1));
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            a((m) obj, ((Number) obj2).intValue());
            return Unit.INSTANCE;
        }
    }

    public static final void a(@NotNull a0.a1<Boolean> a1Var, @NotNull g gVar, @NotNull c cVar, @Nullable m mVar, int i) {
        Intrinsics.checkNotNullParameter(a1Var, "visibility");
        Intrinsics.checkNotNullParameter(gVar, "inAppMessageSettings");
        Intrinsics.checkNotNullParameter(cVar, "gestureTracker");
        m mVarA = mVar.A(1950745108);
        if (w.P()) {
            w.Y(1950745108, i, -1, "com.adobe.marketing.mobile.services.ui.message.views.MessageBackdrop (MessageBackdrop.kt:37)");
        }
        mVarA.L(-492369756);
        Object objN = mVarA.N();
        if (objN == m.a.a()) {
            objN = i0.m(k0.b(Color.parseColor(gVar.getBackdropColor())));
            mVarA.G(objN);
        }
        mVarA.X();
        d.d(a1Var, (androidx.compose.ui.e) null, f.o((h0) null, 0.0f, 3, (Object) null), f.q((h0) null, 0.0f, 3, (Object) null), (String) null, v.b(mVarA, -1477579204, true, new a(((i0) objN).A(), gVar, cVar)), mVarA, 200064 | a0.a1.d | (i & 14), 18);
        if (w.P()) {
            w.X();
        }
        w3 w3VarC = mVarA.C();
        if (w3VarC == null) {
            return;
        }
        w3VarC.a(new b(a1Var, gVar, cVar, i));
    }
}
