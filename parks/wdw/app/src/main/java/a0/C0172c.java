package a0;

import android.R;
import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.view.View;
import android.webkit.WebView;
import androidx.compose.foundation.layout.c3;
import androidx.compose.foundation.layout.f2;
import androidx.compose.foundation.layout.g3;
import androidx.compose.foundation.layout.i3;
import androidx.compose.foundation.layout.j;
import androidx.compose.ui.e;
import androidx.compose.ui.graphics.i0;
import androidx.compose.ui.graphics.x1;
import androidx.compose.ui.layout.q;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.platform.g1;
import androidx.compose.ui.platform.j3;
import androidx.compose.ui.platform.x2;
import c1.k0;
import d0.j1;
import d0.u0;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import kotlinx.coroutines.p0;
import ld.t;
import n1.b2;
import n1.b3;
import n1.i4;
import n1.j4;
import n1.m;
import n1.v0;
import n1.w;
import n1.w0;
import n1.w3;
import n1.y3;
import n1.z0;
import n1.z4;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import v1.v;
import vd.g;
import x2.d0;
import x2.r;
import x3.d;
import x3.h;

/* JADX INFO: renamed from: xd.c, reason: from Kotlin metadata and case insensitive filesystem */
/* JADX INFO: loaded from: classes24.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001aO\u0010\r\u001a\u00020\t2\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u00002\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u00052\u0012\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u00072\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\t0\u000bH\u0001¢\u0006\u0004\b\r\u0010\u000e\u001a\u0015\u0010\u0011\u001a\u0004\u0018\u00010\u0010*\u00020\u000fH\u0002¢\u0006\u0004\b\u0011\u0010\u0012\u001a*\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0004\u001a\u00020\u0003H\u0002ø\u0001\u0000¢\u0006\u0004\b\u0018\u0010\u0019\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u001a"}, d2 = {"La0/a1;", "", "visibility", "Lvd/g;", "inAppMessageSettings", "Lvd/c;", "gestureTracker", "Lkotlin/Function1;", "Landroid/webkit/WebView;", "", "onCreated", "Lkotlin/Function0;", "onDisposed", "a", "(La0/a1;Lvd/g;Lvd/c;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Ln1/m;I)V", "Landroid/content/Context;", "Landroid/app/Activity;", "c", "(Landroid/content/Context;)Landroid/app/Activity;", "Lx3/d;", "density", "", "contentViewWidthPx", "Lx3/h;", "d", "(Lx3/d;ILvd/g;)F", "core_phoneRelease"}, k = 2, mv = {1, 5, 1}, xi = 48)
@SourceDebugExtension({"SMAP\nMessageFrame.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MessageFrame.kt\ncom/adobe/marketing/mobile/services/ui/message/views/MessageFrameKt\n+ 2 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 5 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 6 Dp.kt\nandroidx/compose/ui/unit/Dp\n*L\n1#1,246:1\n76#2:247\n76#2:248\n1#3:249\n25#4:250\n25#4:259\n25#4:266\n25#4:273\n25#4:280\n25#4:287\n25#4:294\n1114#5,3:251\n1117#5,3:256\n1114#5,6:260\n1114#5,6:267\n1114#5,6:274\n1114#5,6:281\n1114#5,6:288\n1114#5,6:295\n92#6:254\n75#6:255\n*S KotlinDebug\n*F\n+ 1 MessageFrame.kt\ncom/adobe/marketing/mobile/services/ui/message/views/MessageFrameKt\n*L\n76#1:247\n87#1:248\n91#1:250\n92#1:259\n105#1:266\n106#1:273\n107#1:280\n108#1:287\n110#1:294\n91#1:251,3\n91#1:256,3\n92#1:260,6\n105#1:267,6\n106#1:274,6\n107#1:281,6\n108#1:288,6\n110#1:295,6\n91#1:254\n91#1:255\n*E\n"})
public final class C0172c {

    /* JADX INFO: renamed from: xd.c$a */
    @Metadata(k = 3, mv = {1, 5, 1}, xi = 48)
    @SourceDebugExtension({"SMAP\nMessageFrame.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MessageFrame.kt\ncom/adobe/marketing/mobile/services/ui/message/views/MessageFrameKt$MessageFrame$1\n+ 2 Row.kt\nandroidx/compose/foundation/layout/RowKt\n+ 3 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 4 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 5 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 6 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 7 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,246:1\n79#2,2:247\n81#2:275\n85#2:303\n75#3:249\n76#3,11:251\n89#3:302\n76#4:250\n460#5,13:262\n36#5:278\n36#5:285\n36#5:292\n473#5,3:299\n154#6:276\n174#6:277\n1114#7,6:279\n1114#7,6:286\n1114#7,6:293\n*S KotlinDebug\n*F\n+ 1 MessageFrame.kt\ncom/adobe/marketing/mobile/services/ui/message/views/MessageFrameKt$MessageFrame$1\n*L\n118#1:247,2\n118#1:275\n118#1:303\n118#1:249\n118#1:251,11\n118#1:302\n118#1:250\n118#1:262,13\n149#1:278\n166#1:285\n204#1:292\n118#1:299,3\n139#1:276\n141#1:277\n149#1:279,6\n166#1:286,6\n204#1:293,6\n*E\n"})
    static final class a extends Lambda implements Function3<z.e, m, Integer, Unit> {
        final /* synthetic */ boolean A;
        final /* synthetic */ vd.c B;
        final /* synthetic */ b2<Float> C;
        final /* synthetic */ Function1<WebView, Unit> D;
        final /* synthetic */ float l;
        final /* synthetic */ float p;
        final /* synthetic */ vd.g q;
        final /* synthetic */ b2<h> r;
        final /* synthetic */ x3.d s;
        final /* synthetic */ b2<h> t;
        final /* synthetic */ View u;
        final /* synthetic */ b2<Float> v;
        final /* synthetic */ boolean w;
        final /* synthetic */ b2<Float> x;
        final /* synthetic */ Function0<Unit> y;
        final /* synthetic */ int z;

        /* JADX INFO: renamed from: xd.c$a$a, reason: collision with other inner class name */
        @Metadata(k = 3, mv = {1, 5, 1}, xi = 48)
        @SourceDebugExtension({"SMAP\nMessageFrame.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MessageFrame.kt\ncom/adobe/marketing/mobile/services/ui/message/views/MessageFrameKt$MessageFrame$1$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 Dp.kt\nandroidx/compose/ui/unit/Dp\n*L\n1#1,246:1\n1#2:247\n92#3:248\n75#3:249\n*S KotlinDebug\n*F\n+ 1 MessageFrame.kt\ncom/adobe/marketing/mobile/services/ui/message/views/MessageFrameKt$MessageFrame$1$1\n*L\n124#1:248\n124#1:249\n*E\n"})
        static final class C0109a extends Lambda implements Function1<r, Unit> {
            final /* synthetic */ vd.g l;
            final /* synthetic */ b2<h> p;
            final /* synthetic */ x3.d q;
            final /* synthetic */ b2<h> r;
            final /* synthetic */ View s;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C0109a(vd.g gVar, b2<h> b2Var, x3.d dVar, b2<h> b2Var2, View view) {
                super(1);
                this.l = gVar;
                this.p = b2Var;
                this.q = dVar;
                this.r = b2Var2;
                this.s = view;
            }

            public final void a(@NotNull r rVar) {
                Intrinsics.checkNotNullParameter(rVar, "it");
                if (!this.l.getFitToContent()) {
                    this.p.setValue(h.e(h.h(h.h(this.q.v0(this.s.getHeight()) * this.l.getHeight()) / 100)));
                }
                this.r.setValue(h.e(C0172c.d(this.q, this.s.getWidth(), this.l)));
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                a((r) obj);
                return Unit.INSTANCE;
            }
        }

        /* JADX INFO: renamed from: xd.c$a$b */
        @Metadata(k = 3, mv = {1, 5, 1}, xi = 48)
        static final class b extends Lambda implements Function1<Float, Unit> {
            final /* synthetic */ b2<Float> l;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            b(b2<Float> b2Var) {
                super(1);
                this.l = b2Var;
            }

            public final void a(float f) {
                b2<Float> b2Var = this.l;
                b2Var.setValue(Float.valueOf(((Number) b2Var.getValue()).floatValue() + f));
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                a(((Number) obj).floatValue());
                return Unit.INSTANCE;
            }
        }

        /* JADX INFO: renamed from: xd.c$a$c */
        @Metadata(k = 3, mv = {1, 5, 1}, xi = 48)
        @DebugMetadata(c = "com.adobe.marketing.mobile.services.ui.message.views.MessageFrameKt$MessageFrame$1$2$3", f = "MessageFrame.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        static final class c extends SuspendLambda implements Function3<p0, Float, Continuation<? super Unit>, Object> {
            int o;
            /* synthetic */ float p;
            final /* synthetic */ vd.c q;
            final /* synthetic */ b2<Float> r;
            final /* synthetic */ b2<Float> s;
            final /* synthetic */ b2<Float> t;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            c(vd.c cVar, b2<Float> b2Var, b2<Float> b2Var2, b2<Float> b2Var3, Continuation<? super c> continuation) {
                super(3, continuation);
                this.q = cVar;
                this.r = b2Var;
                this.s = b2Var2;
                this.t = b2Var3;
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                return invoke((p0) obj, ((Number) obj2).floatValue(), (Continuation<? super Unit>) obj3);
            }

            @Nullable
            public final Object invokeSuspend(@NotNull Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.o != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                this.q.b(((Number) this.r.getValue()).floatValue(), ((Number) this.s.getValue()).floatValue(), this.p);
                this.t.setValue(Boxing.boxFloat(0.0f));
                this.s.setValue(Boxing.boxFloat(0.0f));
                this.r.setValue(Boxing.boxFloat(0.0f));
                return Unit.INSTANCE;
            }

            @Nullable
            public final Object invoke(@NotNull p0 p0Var, float f, @Nullable Continuation<? super Unit> continuation) {
                c cVar = new c(this.q, this.r, this.s, this.t, continuation);
                cVar.p = f;
                return cVar.invokeSuspend(Unit.INSTANCE);
            }
        }

        /* JADX INFO: renamed from: xd.c$a$d */
        @Metadata(k = 3, mv = {1, 5, 1}, xi = 48)
        static final class d extends Lambda implements Function1<Float, Unit> {
            final /* synthetic */ b2<Float> l;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            d(b2<Float> b2Var) {
                super(1);
                this.l = b2Var;
            }

            public final void a(float f) {
                b2<Float> b2Var = this.l;
                b2Var.setValue(Float.valueOf(((Number) b2Var.getValue()).floatValue() + f));
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                a(((Number) obj).floatValue());
                return Unit.INSTANCE;
            }
        }

        /* JADX INFO: renamed from: xd.c$a$e */
        @Metadata(k = 3, mv = {1, 5, 1}, xi = 48)
        @DebugMetadata(c = "com.adobe.marketing.mobile.services.ui.message.views.MessageFrameKt$MessageFrame$1$2$5", f = "MessageFrame.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        static final class e extends SuspendLambda implements Function3<p0, Float, Continuation<? super Unit>, Object> {
            int o;
            /* synthetic */ float p;
            final /* synthetic */ vd.c q;
            final /* synthetic */ b2<Float> r;
            final /* synthetic */ b2<Float> s;
            final /* synthetic */ b2<Float> t;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            e(vd.c cVar, b2<Float> b2Var, b2<Float> b2Var2, b2<Float> b2Var3, Continuation<? super e> continuation) {
                super(3, continuation);
                this.q = cVar;
                this.r = b2Var;
                this.s = b2Var2;
                this.t = b2Var3;
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                return invoke((p0) obj, ((Number) obj2).floatValue(), (Continuation<? super Unit>) obj3);
            }

            @Nullable
            public final Object invokeSuspend(@NotNull Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.o != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                this.q.b(((Number) this.r.getValue()).floatValue(), ((Number) this.s.getValue()).floatValue(), this.p);
                this.t.setValue(Boxing.boxFloat(0.0f));
                this.s.setValue(Boxing.boxFloat(0.0f));
                this.r.setValue(Boxing.boxFloat(0.0f));
                return Unit.INSTANCE;
            }

            @Nullable
            public final Object invoke(@NotNull p0 p0Var, float f, @Nullable Continuation<? super Unit> continuation) {
                e eVar = new e(this.q, this.r, this.s, this.t, continuation);
                eVar.p = f;
                return eVar.invokeSuspend(Unit.INSTANCE);
            }
        }

        /* JADX INFO: renamed from: xd.c$a$f */
        @Metadata(k = 3, mv = {1, 5, 1}, xi = 48)
        static final class f extends Lambda implements Function2<m, Integer, Unit> {
            final /* synthetic */ b2<h> l;
            final /* synthetic */ b2<h> p;
            final /* synthetic */ vd.g q;
            final /* synthetic */ Function1<WebView, Unit> r;
            final /* synthetic */ int s;

            /* JADX INFO: renamed from: xd.c$a$f$a, reason: collision with other inner class name */
            @Metadata(k = 3, mv = {1, 5, 1}, xi = 48)
            @SourceDebugExtension({"SMAP\nMessageFrame.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MessageFrame.kt\ncom/adobe/marketing/mobile/services/ui/message/views/MessageFrameKt$MessageFrame$1$2$6$1\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n*L\n1#1,246:1\n154#2:247\n*S KotlinDebug\n*F\n+ 1 MessageFrame.kt\ncom/adobe/marketing/mobile/services/ui/message/views/MessageFrameKt$MessageFrame$1$2$6$1\n*L\n189#1:247\n*E\n"})
            static final class C0110a extends Lambda implements Function1<String, Unit> {
                final /* synthetic */ vd.g l;
                final /* synthetic */ b2<h> p;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                C0110a(vd.g gVar, b2<h> b2Var) {
                    super(1);
                    this.l = gVar;
                    this.p = b2Var;
                }

                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    invoke((String) obj);
                    return Unit.INSTANCE;
                }

                public final void invoke(@Nullable String str) {
                    Unit unit;
                    Integer intOrNull;
                    if (this.l.getFitToContent()) {
                        if (str == null || (intOrNull = StringsKt.toIntOrNull(str)) == null) {
                            unit = null;
                        } else {
                            this.p.setValue(h.e(h.h(intOrNull.intValue())));
                            unit = Unit.INSTANCE;
                        }
                        if (unit == null) {
                            t.f("Services", "MessageFrame", "Invalid height value received: " + str, new Object[0]);
                        }
                    }
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            f(b2<h> b2Var, b2<h> b2Var2, vd.g gVar, Function1<? super WebView, Unit> function1, int i) {
                super(2);
                this.l = b2Var;
                this.p = b2Var2;
                this.q = gVar;
                this.r = function1;
                this.s = i;
            }

            public final void a(@Nullable m mVar, int i) {
                if ((i & 11) == 2 && mVar.b()) {
                    mVar.n();
                    return;
                }
                if (w.P()) {
                    w.Y(-582408732, i, -1, "com.adobe.marketing.mobile.services.ui.message.views.MessageFrame.<anonymous>.<anonymous>.<anonymous> (MessageFrame.kt:180)");
                }
                androidx.compose.ui.e eVarW = i3.w(i3.i(androidx.compose.ui.e.a, ((h) this.l.getValue()).o()), ((h) this.p.getValue()).o());
                vd.g gVar = this.q;
                a0.b.a(eVarW, gVar, new C0110a(gVar, this.l), this.r, mVar, (this.s & 7168) | 64);
                if (w.P()) {
                    w.X();
                }
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                a((m) obj, ((Number) obj2).intValue());
                return Unit.INSTANCE;
            }
        }

        /* JADX INFO: renamed from: xd.c$a$g */
        @Metadata(k = 3, mv = {1, 5, 1}, xi = 48)
        @SourceDebugExtension({"SMAP\nMessageFrame.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MessageFrame.kt\ncom/adobe/marketing/mobile/services/ui/message/views/MessageFrameKt$MessageFrame$1$2$7$1\n+ 2 Effects.kt\nandroidx/compose/runtime/DisposableEffectScope\n*L\n1#1,246:1\n62#2,5:247\n*S KotlinDebug\n*F\n+ 1 MessageFrame.kt\ncom/adobe/marketing/mobile/services/ui/message/views/MessageFrameKt$MessageFrame$1$2$7$1\n*L\n205#1:247,5\n*E\n"})
        static final class g extends Lambda implements Function1<w0, v0> {
            final /* synthetic */ Function0<Unit> l;

            /* JADX INFO: renamed from: xd.c$a$g$a, reason: collision with other inner class name */
            @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"xd/c$a$g$a", "Ln1/v0;", "", "dispose", "()V", "runtime_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
            @SourceDebugExtension({"SMAP\nEffects.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Effects.kt\nandroidx/compose/runtime/DisposableEffectScope$onDispose$1\n+ 2 MessageFrame.kt\ncom/adobe/marketing/mobile/services/ui/message/views/MessageFrameKt$MessageFrame$1$2$7$1\n*L\n1#1,484:1\n206#2,2:485\n*E\n"})
            public static final class C0111a implements v0 {
                final /* synthetic */ Function0 a;

                public C0111a(Function0 function0) {
                    this.a = function0;
                }

                public void dispose() {
                    this.a.invoke();
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            g(Function0<Unit> function0) {
                super(1);
                this.l = function0;
            }

            @NotNull
            public final v0 invoke(@NotNull w0 w0Var) {
                Intrinsics.checkNotNullParameter(w0Var, "$this$DisposableEffect");
                return new C0111a(this.l);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        a(float f2, float f3, vd.g gVar, b2<h> b2Var, x3.d dVar, b2<h> b2Var2, View view, b2<Float> b2Var3, boolean z, b2<Float> b2Var4, Function0<Unit> function0, int i, boolean z2, vd.c cVar, b2<Float> b2Var5, Function1<? super WebView, Unit> function1) {
            super(3);
            this.l = f2;
            this.p = f3;
            this.q = gVar;
            this.r = b2Var;
            this.s = dVar;
            this.t = b2Var2;
            this.u = view;
            this.v = b2Var3;
            this.w = z;
            this.x = b2Var4;
            this.y = function0;
            this.z = i;
            this.A = z2;
            this.B = cVar;
            this.C = b2Var5;
            this.D = function1;
        }

        public final void a(@NotNull z.e eVar, @Nullable m mVar, int i) {
            Intrinsics.checkNotNullParameter(eVar, "$this$AnimatedVisibility");
            if (w.P()) {
                w.Y(-813844469, i, -1, "com.adobe.marketing.mobile.services.ui.message.views.MessageFrame.<anonymous> (MessageFrame.kt:116)");
            }
            androidx.compose.ui.e.a aVar = androidx.compose.ui.e.a;
            androidx.compose.ui.e eVarE = f2.e(q.a(i3.f(aVar, 0.0f, 1, (Object) null), new C0109a(this.q, this.r, this.s, this.t, this.u)), this.l, this.p);
            i0.a aVar2 = i0.b;
            androidx.compose.ui.e eVarA = x2.a(androidx.compose.foundation.h.d(eVarE, aVar2.i(), (x1) null, 2, (Object) null), "messageFrame");
            j.e eVarA2 = wd.c.a.a(this.q.getHorizontalAlignment());
            b2.e.c cVarA = wd.a.a.a(this.q.getVerticalAlignment());
            vd.g gVar = this.q;
            b2<Float> b2Var = this.v;
            boolean z = this.w;
            b2<Float> b2Var2 = this.x;
            Function0<Unit> function0 = this.y;
            int i2 = this.z;
            boolean z2 = this.A;
            vd.c cVar = this.B;
            b2<Float> b2Var3 = this.C;
            b2<h> b2Var4 = this.r;
            b2<h> b2Var5 = this.t;
            Function1<WebView, Unit> function1 = this.D;
            mVar.L(693286680);
            d0 d0VarB = c3.b(eVarA2, cVarA, mVar, 0);
            mVar.L(-1323940314);
            x3.d dVar = (x3.d) mVar.l(g1.f());
            x3.t tVar = (x3.t) mVar.l(g1.l());
            j3 j3Var = (j3) mVar.l(g1.s());
            z2.g.a aVar3 = z2.g.k0;
            Function0 function0A = aVar3.a();
            Function3 function3B = x2.w.b(eVarA);
            if (mVar.B() == null) {
                n1.h.d();
            }
            mVar.k();
            if (mVar.z()) {
                mVar.T(function0A);
            } else {
                mVar.g();
            }
            mVar.S();
            m mVarA = z4.a(mVar);
            z4.b(mVarA, d0VarB, aVar3.e());
            z4.b(mVarA, dVar, aVar3.c());
            z4.b(mVarA, tVar, aVar3.d());
            z4.b(mVarA, j3Var, aVar3.h());
            mVar.v();
            function3B.invoke(y3.a(y3.b(mVar)), mVar, 0);
            mVar.L(2058660585);
            g3 g3Var = g3.a;
            long jI = aVar2.i();
            float fH = h.h(0);
            androidx.compose.ui.e eVarA3 = f2.e.a(aVar, o0.h.d(h.h(gVar.getCornerRadius())));
            if (z2) {
                eVarA3 = f2.a.a(eVarA3, 0.99f);
            }
            mVar.L(1157296644);
            boolean zChanged = mVar.changed(b2Var);
            Object objN = mVar.N();
            if (zChanged || objN == m.a.a()) {
                objN = new b(b2Var);
                mVar.G(objN);
            }
            mVar.X();
            androidx.compose.ui.e eVarI = u0.i(eVarA3, u0.j((Function1) objN, mVar, 0), j1.Horizontal, z, (f0.m) null, false, (Function3) null, new c(cVar, b2Var, b2Var2, b2Var3, null), false, 184, (Object) null);
            mVar.L(1157296644);
            boolean zChanged2 = mVar.changed(b2Var2);
            Object objN2 = mVar.N();
            if (zChanged2 || objN2 == m.a.a()) {
                objN2 = new d(b2Var2);
                mVar.G(objN2);
            }
            mVar.X();
            k0.a(u0.i(eVarI, u0.j((Function1) objN2, mVar, 0), j1.Vertical, z, (f0.m) null, false, (Function3) null, new e(cVar, b2Var, b2Var2, b2Var3, null), false, 184, (Object) null), (x1) null, jI, 0L, (androidx.compose.foundation.t) null, fH, v.b(mVar, -582408732, true, new f(b2Var4, b2Var5, gVar, function1, i2)), mVar, 1769856, 26);
            Unit unit = Unit.INSTANCE;
            mVar.L(1157296644);
            boolean zChanged3 = mVar.changed(function0);
            Object objN3 = mVar.N();
            if (zChanged3 || objN3 == m.a.a()) {
                objN3 = new g(function0);
                mVar.G(objN3);
            }
            mVar.X();
            z0.c(unit, (Function1) objN3, mVar, 6);
            mVar.X();
            mVar.i();
            mVar.X();
            mVar.X();
            if (w.P()) {
                w.X();
            }
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
            a((z.e) obj, (m) obj2, ((Number) obj3).intValue());
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: xd.c$b */
    @Metadata(k = 3, mv = {1, 5, 1}, xi = 48)
    static final class b extends Lambda implements Function2<m, Integer, Unit> {
        final /* synthetic */ a1<Boolean> l;
        final /* synthetic */ g p;
        final /* synthetic */ vd.c q;
        final /* synthetic */ Function1<WebView, Unit> r;
        final /* synthetic */ Function0<Unit> s;
        final /* synthetic */ int t;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        b(a1<Boolean> a1Var, g gVar, vd.c cVar, Function1<? super WebView, Unit> function1, Function0<Unit> function0, int i) {
            super(2);
            this.l = a1Var;
            this.p = gVar;
            this.q = cVar;
            this.r = function1;
            this.s = function0;
            this.t = i;
        }

        public final void a(@Nullable m mVar, int i) {
            C0172c.a(this.l, this.p, this.q, this.r, this.s, mVar, b3.a(this.t | 1));
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            a((m) obj, ((Number) obj2).intValue());
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: xd.c$c */
    @Metadata(k = 3, mv = {1, 5, 1}, xi = 48)
    static final class c extends Lambda implements Function2<m, Integer, Unit> {
        final /* synthetic */ a1<Boolean> l;
        final /* synthetic */ g p;
        final /* synthetic */ vd.c q;
        final /* synthetic */ Function1<WebView, Unit> r;
        final /* synthetic */ Function0<Unit> s;
        final /* synthetic */ int t;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        c(a1<Boolean> a1Var, g gVar, vd.c cVar, Function1<? super WebView, Unit> function1, Function0<Unit> function0, int i) {
            super(2);
            this.l = a1Var;
            this.p = gVar;
            this.q = cVar;
            this.r = function1;
            this.s = function0;
            this.t = i;
        }

        public final void a(@Nullable m mVar, int i) {
            C0172c.a(this.l, this.p, this.q, this.r, this.s, mVar, b3.a(this.t | 1));
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            a((m) obj, ((Number) obj2).intValue());
            return Unit.INSTANCE;
        }
    }

    public static final void a(@NotNull a1<Boolean> a1Var, @NotNull g gVar, @NotNull vd.c cVar, @NotNull Function1<? super WebView, Unit> function1, @NotNull Function0<Unit> function0, @Nullable m mVar, int i) {
        Float fValueOf = Float.valueOf(0.0f);
        Intrinsics.checkNotNullParameter(a1Var, "visibility");
        Intrinsics.checkNotNullParameter(gVar, "inAppMessageSettings");
        Intrinsics.checkNotNullParameter(cVar, "gestureTracker");
        Intrinsics.checkNotNullParameter(function1, "onCreated");
        Intrinsics.checkNotNullParameter(function0, "onDisposed");
        m mVarA = mVar.A(1004155363);
        if (w.P()) {
            w.Y(1004155363, i, -1, "com.adobe.marketing.mobile.services.ui.message.views.MessageFrame (MessageFrame.kt:65)");
        }
        Activity activityC = c((Context) mVarA.l(AndroidCompositionLocals_androidKt.g()));
        if (activityC == null) {
            function0.invoke();
            t.a("Services", "MessageFrame", "Unable to get the current activity. Dismissing the message.", new Object[0]);
            if (w.P()) {
                w.X();
            }
            w3 w3VarC = mVarA.C();
            if (w3VarC == null) {
                return;
            }
            w3VarC.a(new c(a1Var, gVar, cVar, function1, function0, i));
            return;
        }
        d dVar = (d) mVarA.l(g1.f());
        View viewFindViewById = activityC.findViewById(R.id.content);
        float fV0 = dVar.v0(viewFindViewById.getHeight());
        float fV1 = dVar.v0(viewFindViewById.getWidth());
        mVarA.L(-492369756);
        Object objN = mVarA.N();
        m.a aVar = m.a;
        if (objN == aVar.a()) {
            objN = j4.i(h.e(h.h(h.h(gVar.getHeight() * fV0) / 100)), (i4) null, 2, (Object) null);
            mVarA.G(objN);
        }
        mVarA.X();
        b2 b2Var = (b2) objN;
        mVarA.L(-492369756);
        Object objN2 = mVarA.N();
        if (objN2 == aVar.a()) {
            objN2 = j4.i(h.e(d(dVar, viewFindViewById.getWidth(), gVar)), (i4) null, 2, (Object) null);
            mVarA.G(objN2);
        }
        mVarA.X();
        b2 b2Var2 = (b2) objN2;
        wd.d dVar2 = wd.d.a;
        float fA = dVar2.a(gVar.getHorizontalAlignment(), gVar.getHorizontalInset(), fV1);
        float fB = dVar2.b(gVar.getVerticalAlignment(), gVar.getVerticalInset(), fV0);
        mVarA.L(-492369756);
        Object objN3 = mVarA.N();
        if (objN3 == aVar.a()) {
            objN3 = Boolean.valueOf(!gVar.i().isEmpty());
            mVarA.G(objN3);
        }
        mVarA.X();
        boolean zBooleanValue = ((Boolean) objN3).booleanValue();
        mVarA.L(-492369756);
        Object objN4 = mVarA.N();
        if (objN4 == aVar.a()) {
            objN4 = j4.i(fValueOf, (i4) null, 2, (Object) null);
            mVarA.G(objN4);
        }
        mVarA.X();
        b2 b2Var3 = (b2) objN4;
        mVarA.L(-492369756);
        Object objN5 = mVarA.N();
        if (objN5 == aVar.a()) {
            objN5 = j4.i(fValueOf, (i4) null, 2, (Object) null);
            mVarA.G(objN5);
        }
        mVarA.X();
        b2 b2Var4 = (b2) objN5;
        mVarA.L(-492369756);
        Object objN6 = mVarA.N();
        if (objN6 == aVar.a()) {
            objN6 = j4.i(fValueOf, (i4) null, 2, (Object) null);
            mVarA.G(objN6);
        }
        mVarA.X();
        b2 b2Var5 = (b2) objN6;
        mVarA.L(-492369756);
        Object objN7 = mVarA.N();
        if (objN7 == aVar.a()) {
            objN7 = false;
            mVarA.G(objN7);
        }
        mVarA.X();
        z.d.d(a1Var, (e) null, wd.b.a.a(gVar.getDisplayAnimation()), cVar.getCurrentExitTransition(), (String) null, v.b(mVarA, -813844469, true, new a(fA, fB, gVar, b2Var, dVar, b2Var2, viewFindViewById, b2Var3, zBooleanValue, b2Var4, function0, i, ((Boolean) objN7).booleanValue(), cVar, b2Var5, function1)), mVarA, 196608 | a1.d | (i & 14), 18);
        if (w.P()) {
            w.X();
        }
        w3 w3VarC2 = mVarA.C();
        if (w3VarC2 == null) {
            return;
        }
        w3VarC2.a(new b(a1Var, gVar, cVar, function1, function0, i));
    }

    private static final Activity c(Context context) {
        while (context instanceof ContextWrapper) {
            if (context instanceof Activity) {
                return (Activity) context;
            }
            context = ((ContextWrapper) context).getBaseContext();
            Intrinsics.checkNotNullExpressionValue(context, "context.baseContext");
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final float d(d dVar, int i, g gVar) {
        return dVar.v0(Math.min((i * gVar.getWidth()) / 100, gVar.getMaxWidth()));
    }
}
