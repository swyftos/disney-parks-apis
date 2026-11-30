package z;

import android.R;
import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.view.View;
import android.webkit.WebView;
import androidx.compose.foundation.layout.b3;
import androidx.compose.foundation.layout.e2;
import androidx.compose.foundation.layout.g3;
import androidx.compose.foundation.layout.i;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.d;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.i0;
import androidx.compose.ui.graphics.x1;
import androidx.compose.ui.layout.q;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.platform.g1;
import androidx.compose.ui.platform.h3;
import androidx.compose.ui.platform.v2;
import b1.c0;
import c0.j1;
import c0.u0;
import e0.m;
import ed.t;
import k1.d3;
import k1.f3;
import k1.k2;
import k1.l3;
import k1.m0;
import k1.n0;
import k1.o1;
import k1.q0;
import k1.q3;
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
import od.g;
import s1.v;
import u2.d0;
import u2.r;
import u2.w;
import u3.h;

/* JADX INFO: renamed from: qd.c, reason: from Kotlin metadata and case insensitive filesystem */
/* JADX INFO: loaded from: hkdl-dex\classes12.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001aO\u0010\r\u001a\u00020\t2\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u00002\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u00052\u0012\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u00072\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\t0\u000bH\u0001¢\u0006\u0004\b\r\u0010\u000e\u001a\u0015\u0010\u0011\u001a\u0004\u0018\u00010\u0010*\u00020\u000fH\u0002¢\u0006\u0004\b\u0011\u0010\u0012\u001a*\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0004\u001a\u00020\u0003H\u0002ø\u0001\u0000¢\u0006\u0004\b\u0018\u0010\u0019\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u001a"}, d2 = {"Lz/a1;", "", "visibility", "Lod/g;", "inAppMessageSettings", "Lod/c;", "gestureTracker", "Lkotlin/Function1;", "Landroid/webkit/WebView;", "", "onCreated", "Lkotlin/Function0;", "onDisposed", "a", "(Lz/a1;Lod/g;Lod/c;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "Landroid/content/Context;", "Landroid/app/Activity;", "c", "(Landroid/content/Context;)Landroid/app/Activity;", "Lu3/d;", "density", "", "contentViewWidthPx", "Lu3/h;", "d", "(Lu3/d;ILod/g;)F", "core_phoneRelease"}, k = 2, mv = {1, 5, 1}, xi = 48)
@SourceDebugExtension({"SMAP\nMessageFrame.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MessageFrame.kt\ncom/adobe/marketing/mobile/services/ui/message/views/MessageFrameKt\n+ 2 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 5 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 6 Dp.kt\nandroidx/compose/ui/unit/Dp\n*L\n1#1,246:1\n76#2:247\n76#2:248\n1#3:249\n25#4:250\n25#4:259\n25#4:266\n25#4:273\n25#4:280\n25#4:287\n25#4:294\n1114#5,3:251\n1117#5,3:256\n1114#5,6:260\n1114#5,6:267\n1114#5,6:274\n1114#5,6:281\n1114#5,6:288\n1114#5,6:295\n92#6:254\n75#6:255\n*S KotlinDebug\n*F\n+ 1 MessageFrame.kt\ncom/adobe/marketing/mobile/services/ui/message/views/MessageFrameKt\n*L\n76#1:247\n87#1:248\n91#1:250\n92#1:259\n105#1:266\n106#1:273\n107#1:280\n108#1:287\n110#1:294\n91#1:251,3\n91#1:256,3\n92#1:260,6\n105#1:267,6\n106#1:274,6\n107#1:281,6\n108#1:288,6\n110#1:295,6\n91#1:254\n91#1:255\n*E\n"})
public final class C0173c {

    /* JADX INFO: renamed from: qd.c$a */
    @Metadata(k = 3, mv = {1, 5, 1}, xi = 48)
    @SourceDebugExtension({"SMAP\nMessageFrame.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MessageFrame.kt\ncom/adobe/marketing/mobile/services/ui/message/views/MessageFrameKt$MessageFrame$1\n+ 2 Row.kt\nandroidx/compose/foundation/layout/RowKt\n+ 3 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 4 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 5 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 6 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 7 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,246:1\n79#2,2:247\n81#2:275\n85#2:303\n75#3:249\n76#3,11:251\n89#3:302\n76#4:250\n460#5,13:262\n36#5:278\n36#5:285\n36#5:292\n473#5,3:299\n154#6:276\n174#6:277\n1114#7,6:279\n1114#7,6:286\n1114#7,6:293\n*S KotlinDebug\n*F\n+ 1 MessageFrame.kt\ncom/adobe/marketing/mobile/services/ui/message/views/MessageFrameKt$MessageFrame$1\n*L\n118#1:247,2\n118#1:275\n118#1:303\n118#1:249\n118#1:251,11\n118#1:302\n118#1:250\n118#1:262,13\n149#1:278\n166#1:285\n204#1:292\n118#1:299,3\n139#1:276\n141#1:277\n149#1:279,6\n166#1:286,6\n204#1:293,6\n*E\n"})
    static final class a extends Lambda implements Function3<y.e, Composer, Integer, Unit> {
        final /* synthetic */ float a;
        final /* synthetic */ float b;
        final /* synthetic */ od.g c;
        final /* synthetic */ o1<h> d;
        final /* synthetic */ u3.d e;
        final /* synthetic */ o1<h> f;
        final /* synthetic */ View g;
        final /* synthetic */ o1<Float> h;
        final /* synthetic */ boolean i;
        final /* synthetic */ o1<Float> j;
        final /* synthetic */ Function0<Unit> k;
        final /* synthetic */ int l;
        final /* synthetic */ boolean m;
        final /* synthetic */ od.c n;
        final /* synthetic */ o1<Float> o;
        final /* synthetic */ Function1<WebView, Unit> p;

        /* JADX INFO: renamed from: qd.c$a$a, reason: collision with other inner class name */
        @Metadata(k = 3, mv = {1, 5, 1}, xi = 48)
        @SourceDebugExtension({"SMAP\nMessageFrame.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MessageFrame.kt\ncom/adobe/marketing/mobile/services/ui/message/views/MessageFrameKt$MessageFrame$1$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 Dp.kt\nandroidx/compose/ui/unit/Dp\n*L\n1#1,246:1\n1#2:247\n92#3:248\n75#3:249\n*S KotlinDebug\n*F\n+ 1 MessageFrame.kt\ncom/adobe/marketing/mobile/services/ui/message/views/MessageFrameKt$MessageFrame$1$1\n*L\n124#1:248\n124#1:249\n*E\n"})
        static final class C0091a extends Lambda implements Function1<r, Unit> {
            final /* synthetic */ od.g a;
            final /* synthetic */ o1<h> b;
            final /* synthetic */ u3.d c;
            final /* synthetic */ o1<h> d;
            final /* synthetic */ View e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C0091a(od.g gVar, o1<h> o1Var, u3.d dVar, o1<h> o1Var2, View view) {
                super(1);
                this.a = gVar;
                this.b = o1Var;
                this.c = dVar;
                this.d = o1Var2;
                this.e = view;
            }

            public final void a(r rVar) {
                Intrinsics.checkNotNullParameter(rVar, "it");
                if (!this.a.getFitToContent()) {
                    this.b.setValue(h.e(h.h(h.h(this.c.z0(this.e.getHeight()) * this.a.getHeight()) / 100)));
                }
                this.d.setValue(h.e(C0173c.d(this.c, this.e.getWidth(), this.a)));
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                a((r) obj);
                return Unit.INSTANCE;
            }
        }

        /* JADX INFO: renamed from: qd.c$a$b */
        @Metadata(k = 3, mv = {1, 5, 1}, xi = 48)
        static final class b extends Lambda implements Function1<Float, Unit> {
            final /* synthetic */ o1<Float> a;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            b(o1<Float> o1Var) {
                super(1);
                this.a = o1Var;
            }

            public final void a(float f) {
                o1<Float> o1Var = this.a;
                o1Var.setValue(Float.valueOf(((Number) o1Var.getValue()).floatValue() + f));
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                a(((Number) obj).floatValue());
                return Unit.INSTANCE;
            }
        }

        /* JADX INFO: renamed from: qd.c$a$c */
        @Metadata(k = 3, mv = {1, 5, 1}, xi = 48)
        @DebugMetadata(c = "com.adobe.marketing.mobile.services.ui.message.views.MessageFrameKt$MessageFrame$1$2$3", f = "MessageFrame.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        static final class c extends SuspendLambda implements Function3<p0, Float, Continuation<? super Unit>, Object> {
            int j;
            /* synthetic */ float k;
            final /* synthetic */ od.c l;
            final /* synthetic */ o1<Float> m;
            final /* synthetic */ o1<Float> n;
            final /* synthetic */ o1<Float> o;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            c(od.c cVar, o1<Float> o1Var, o1<Float> o1Var2, o1<Float> o1Var3, Continuation<? super c> continuation) {
                super(3, continuation);
                this.l = cVar;
                this.m = o1Var;
                this.n = o1Var2;
                this.o = o1Var3;
            }

            public final Object a(p0 p0Var, float f, Continuation<? super Unit> continuation) {
                c cVar = new c(this.l, this.m, this.n, this.o, continuation);
                cVar.k = f;
                return cVar.invokeSuspend(Unit.INSTANCE);
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                return a((p0) obj, ((Number) obj2).floatValue(), (Continuation) obj3);
            }

            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.j != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                this.l.b(((Number) this.m.getValue()).floatValue(), ((Number) this.n.getValue()).floatValue(), this.k);
                this.o.setValue(Boxing.boxFloat(0.0f));
                this.n.setValue(Boxing.boxFloat(0.0f));
                this.m.setValue(Boxing.boxFloat(0.0f));
                return Unit.INSTANCE;
            }
        }

        /* JADX INFO: renamed from: qd.c$a$d */
        @Metadata(k = 3, mv = {1, 5, 1}, xi = 48)
        static final class d extends Lambda implements Function1<Float, Unit> {
            final /* synthetic */ o1<Float> a;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            d(o1<Float> o1Var) {
                super(1);
                this.a = o1Var;
            }

            public final void a(float f) {
                o1<Float> o1Var = this.a;
                o1Var.setValue(Float.valueOf(((Number) o1Var.getValue()).floatValue() + f));
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                a(((Number) obj).floatValue());
                return Unit.INSTANCE;
            }
        }

        /* JADX INFO: renamed from: qd.c$a$e */
        @Metadata(k = 3, mv = {1, 5, 1}, xi = 48)
        @DebugMetadata(c = "com.adobe.marketing.mobile.services.ui.message.views.MessageFrameKt$MessageFrame$1$2$5", f = "MessageFrame.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        static final class e extends SuspendLambda implements Function3<p0, Float, Continuation<? super Unit>, Object> {
            int j;
            /* synthetic */ float k;
            final /* synthetic */ od.c l;
            final /* synthetic */ o1<Float> m;
            final /* synthetic */ o1<Float> n;
            final /* synthetic */ o1<Float> o;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            e(od.c cVar, o1<Float> o1Var, o1<Float> o1Var2, o1<Float> o1Var3, Continuation<? super e> continuation) {
                super(3, continuation);
                this.l = cVar;
                this.m = o1Var;
                this.n = o1Var2;
                this.o = o1Var3;
            }

            public final Object a(p0 p0Var, float f, Continuation<? super Unit> continuation) {
                e eVar = new e(this.l, this.m, this.n, this.o, continuation);
                eVar.k = f;
                return eVar.invokeSuspend(Unit.INSTANCE);
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                return a((p0) obj, ((Number) obj2).floatValue(), (Continuation) obj3);
            }

            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.j != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                this.l.b(((Number) this.m.getValue()).floatValue(), ((Number) this.n.getValue()).floatValue(), this.k);
                this.o.setValue(Boxing.boxFloat(0.0f));
                this.n.setValue(Boxing.boxFloat(0.0f));
                this.m.setValue(Boxing.boxFloat(0.0f));
                return Unit.INSTANCE;
            }
        }

        /* JADX INFO: renamed from: qd.c$a$f */
        @Metadata(k = 3, mv = {1, 5, 1}, xi = 48)
        static final class f extends Lambda implements Function2<Composer, Integer, Unit> {
            final /* synthetic */ o1<h> a;
            final /* synthetic */ o1<h> b;
            final /* synthetic */ od.g c;
            final /* synthetic */ Function1<WebView, Unit> d;
            final /* synthetic */ int e;

            /* JADX INFO: renamed from: qd.c$a$f$a, reason: collision with other inner class name */
            @Metadata(k = 3, mv = {1, 5, 1}, xi = 48)
            @SourceDebugExtension({"SMAP\nMessageFrame.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MessageFrame.kt\ncom/adobe/marketing/mobile/services/ui/message/views/MessageFrameKt$MessageFrame$1$2$6$1\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n*L\n1#1,246:1\n154#2:247\n*S KotlinDebug\n*F\n+ 1 MessageFrame.kt\ncom/adobe/marketing/mobile/services/ui/message/views/MessageFrameKt$MessageFrame$1$2$6$1\n*L\n189#1:247\n*E\n"})
            static final class C0092a extends Lambda implements Function1<String, Unit> {
                final /* synthetic */ od.g a;
                final /* synthetic */ o1<h> b;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                C0092a(od.g gVar, o1<h> o1Var) {
                    super(1);
                    this.a = gVar;
                    this.b = o1Var;
                }

                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    invoke((String) obj);
                    return Unit.INSTANCE;
                }

                public final void invoke(String str) {
                    Unit unit;
                    Integer intOrNull;
                    if (this.a.getFitToContent()) {
                        if (str == null || (intOrNull = StringsKt.toIntOrNull(str)) == null) {
                            unit = null;
                        } else {
                            this.b.setValue(h.e(h.h(intOrNull.intValue())));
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
            f(o1<h> o1Var, o1<h> o1Var2, od.g gVar, Function1<? super WebView, Unit> function1, int i) {
                super(2);
                this.a = o1Var;
                this.b = o1Var2;
                this.c = gVar;
                this.d = function1;
                this.e = i;
            }

            public final void a(Composer composer, int i) {
                if ((i & 11) == 2 && composer.c()) {
                    composer.r();
                    return;
                }
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.Y(-582408732, i, -1, "com.adobe.marketing.mobile.services.ui.message.views.MessageFrame.<anonymous>.<anonymous>.<anonymous> (MessageFrame.kt:180)");
                }
                Modifier modifierW = g3.w(g3.i(Modifier.a, ((h) this.a.getValue()).o()), ((h) this.b.getValue()).o());
                od.g gVar = this.c;
                z.b.a(modifierW, gVar, new C0092a(gVar, this.a), this.d, composer, (this.e & 7168) | 64);
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.X();
                }
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                a((Composer) obj, ((Number) obj2).intValue());
                return Unit.INSTANCE;
            }
        }

        /* JADX INFO: renamed from: qd.c$a$g */
        @Metadata(k = 3, mv = {1, 5, 1}, xi = 48)
        @SourceDebugExtension({"SMAP\nMessageFrame.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MessageFrame.kt\ncom/adobe/marketing/mobile/services/ui/message/views/MessageFrameKt$MessageFrame$1$2$7$1\n+ 2 Effects.kt\nandroidx/compose/runtime/DisposableEffectScope\n*L\n1#1,246:1\n62#2,5:247\n*S KotlinDebug\n*F\n+ 1 MessageFrame.kt\ncom/adobe/marketing/mobile/services/ui/message/views/MessageFrameKt$MessageFrame$1$2$7$1\n*L\n205#1:247,5\n*E\n"})
        static final class g extends Lambda implements Function1<n0, m0> {
            final /* synthetic */ Function0<Unit> a;

            /* JADX INFO: renamed from: qd.c$a$g$a, reason: collision with other inner class name */
            @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"qd/c$a$g$a", "Lk1/m0;", "", "dispose", "()V", "runtime_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
            @SourceDebugExtension({"SMAP\nEffects.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Effects.kt\nandroidx/compose/runtime/DisposableEffectScope$onDispose$1\n+ 2 MessageFrame.kt\ncom/adobe/marketing/mobile/services/ui/message/views/MessageFrameKt$MessageFrame$1$2$7$1\n*L\n1#1,484:1\n206#2,2:485\n*E\n"})
            public static final class C0093a implements m0 {
                final /* synthetic */ Function0 a;

                public C0093a(Function0 function0) {
                    this.a = function0;
                }

                public void dispose() {
                    this.a.invoke();
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            g(Function0<Unit> function0) {
                super(1);
                this.a = function0;
            }

            public final m0 invoke(n0 n0Var) {
                Intrinsics.checkNotNullParameter(n0Var, "$this$DisposableEffect");
                return new C0093a(this.a);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        a(float f2, float f3, od.g gVar, o1<h> o1Var, u3.d dVar, o1<h> o1Var2, View view, o1<Float> o1Var3, boolean z, o1<Float> o1Var4, Function0<Unit> function0, int i, boolean z2, od.c cVar, o1<Float> o1Var5, Function1<? super WebView, Unit> function1) {
            super(3);
            this.a = f2;
            this.b = f3;
            this.c = gVar;
            this.d = o1Var;
            this.e = dVar;
            this.f = o1Var2;
            this.g = view;
            this.h = o1Var3;
            this.i = z;
            this.j = o1Var4;
            this.k = function0;
            this.l = i;
            this.m = z2;
            this.n = cVar;
            this.o = o1Var5;
            this.p = function1;
        }

        public final void a(y.e eVar, Composer composer, int i) {
            Intrinsics.checkNotNullParameter(eVar, "$this$AnimatedVisibility");
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(-813844469, i, -1, "com.adobe.marketing.mobile.services.ui.message.views.MessageFrame.<anonymous> (MessageFrame.kt:116)");
            }
            Modifier.a aVar = Modifier.a;
            Modifier modifierE = e2.e(q.a(g3.f(aVar, 0.0f, 1, (Object) null), new C0091a(this.c, this.d, this.e, this.f, this.g)), this.a, this.b);
            i0.a aVar2 = i0.b;
            Modifier modifierA = v2.a(androidx.compose.foundation.h.d(modifierE, aVar2.h(), (x1) null, 2, (Object) null), "messageFrame");
            i.e eVarA = pd.c.a.a(this.c.getHorizontalAlignment());
            y1.e.c cVarA = pd.a.a.a(this.c.getVerticalAlignment());
            od.g gVar = this.c;
            o1<Float> o1Var = this.h;
            boolean z = this.i;
            o1<Float> o1Var2 = this.j;
            Function0<Unit> function0 = this.k;
            int i2 = this.l;
            boolean z2 = this.m;
            od.c cVar = this.n;
            o1<Float> o1Var3 = this.o;
            o1<h> o1Var4 = this.d;
            o1<h> o1Var5 = this.f;
            Function1<WebView, Unit> function1 = this.p;
            composer.N(693286680);
            d0 d0VarB = b3.b(eVarA, cVarA, composer, 0);
            composer.N(-1323940314);
            u3.d dVar = (u3.d) composer.p(g1.f());
            u3.t tVar = (u3.t) composer.p(g1.l());
            h3 h3Var = (h3) composer.p(g1.s());
            w2.g.a aVar3 = w2.g.y0;
            Function0 function0A = aVar3.a();
            Function3 function3B = w.b(modifierA);
            if (composer.E() == null) {
                k1.g.d();
            }
            composer.n();
            if (composer.C()) {
                composer.V(function0A);
            } else {
                composer.j();
            }
            composer.U();
            Composer composerA = q3.a(composer);
            q3.b(composerA, d0VarB, aVar3.e());
            q3.b(composerA, dVar, aVar3.c());
            q3.b(composerA, tVar, aVar3.d());
            q3.b(composerA, h3Var, aVar3.h());
            composer.y();
            function3B.invoke(f3.a(f3.b(composer)), composer, 0);
            composer.N(2058660585);
            androidx.compose.foundation.layout.f3 f3Var = androidx.compose.foundation.layout.f3.a;
            long jH = aVar2.h();
            float fH = h.h(0);
            Modifier modifierA2 = c2.e.a(aVar, n0.h.d(h.h(gVar.getCornerRadius())));
            if (z2) {
                modifierA2 = c2.a.a(modifierA2, 0.99f);
            }
            composer.N(1157296644);
            boolean zChanged = composer.changed(o1Var);
            Object objO = composer.O();
            if (zChanged || objO == Composer.a.a()) {
                objO = new b(o1Var);
                composer.I(objO);
            }
            composer.Z();
            Modifier modifierI = u0.i(modifierA2, u0.j((Function1) objO, composer, 0), j1.Horizontal, z, (m) null, false, (Function3) null, new c(cVar, o1Var, o1Var2, o1Var3, null), false, 184, (Object) null);
            composer.N(1157296644);
            boolean zChanged2 = composer.changed(o1Var2);
            Object objO2 = composer.O();
            if (zChanged2 || objO2 == Composer.a.a()) {
                objO2 = new d(o1Var2);
                composer.I(objO2);
            }
            composer.Z();
            c0.a(u0.i(modifierI, u0.j((Function1) objO2, composer, 0), j1.Vertical, z, (m) null, false, (Function3) null, new e(cVar, o1Var, o1Var2, o1Var3, null), false, 184, (Object) null), (x1) null, jH, 0L, (androidx.compose.foundation.t) null, fH, v.b(composer, -582408732, true, new f(o1Var4, o1Var5, gVar, function1, i2)), composer, 1769856, 26);
            Unit unit = Unit.INSTANCE;
            composer.N(1157296644);
            boolean zChanged3 = composer.changed(function0);
            Object objO3 = composer.O();
            if (zChanged3 || objO3 == Composer.a.a()) {
                objO3 = new g(function0);
                composer.I(objO3);
            }
            composer.Z();
            q0.c(unit, (Function1) objO3, composer, 6);
            composer.Z();
            composer.l();
            composer.Z();
            composer.Z();
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
            a((y.e) obj, (Composer) obj2, ((Number) obj3).intValue());
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: qd.c$b */
    @Metadata(k = 3, mv = {1, 5, 1}, xi = 48)
    static final class b extends Lambda implements Function2<Composer, Integer, Unit> {
        final /* synthetic */ a1<Boolean> a;
        final /* synthetic */ g b;
        final /* synthetic */ od.c c;
        final /* synthetic */ Function1<WebView, Unit> d;
        final /* synthetic */ Function0<Unit> e;
        final /* synthetic */ int f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        b(a1<Boolean> a1Var, g gVar, od.c cVar, Function1<? super WebView, Unit> function1, Function0<Unit> function0, int i) {
            super(2);
            this.a = a1Var;
            this.b = gVar;
            this.c = cVar;
            this.d = function1;
            this.e = function0;
            this.f = i;
        }

        public final void a(Composer composer, int i) {
            C0173c.a(this.a, this.b, this.c, this.d, this.e, composer, k2.a(this.f | 1));
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            a((Composer) obj, ((Number) obj2).intValue());
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: qd.c$c */
    @Metadata(k = 3, mv = {1, 5, 1}, xi = 48)
    static final class c extends Lambda implements Function2<Composer, Integer, Unit> {
        final /* synthetic */ a1<Boolean> a;
        final /* synthetic */ g b;
        final /* synthetic */ od.c c;
        final /* synthetic */ Function1<WebView, Unit> d;
        final /* synthetic */ Function0<Unit> e;
        final /* synthetic */ int f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        c(a1<Boolean> a1Var, g gVar, od.c cVar, Function1<? super WebView, Unit> function1, Function0<Unit> function0, int i) {
            super(2);
            this.a = a1Var;
            this.b = gVar;
            this.c = cVar;
            this.d = function1;
            this.e = function0;
            this.f = i;
        }

        public final void a(Composer composer, int i) {
            C0173c.a(this.a, this.b, this.c, this.d, this.e, composer, k2.a(this.f | 1));
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            a((Composer) obj, ((Number) obj2).intValue());
            return Unit.INSTANCE;
        }
    }

    public static final void a(a1<Boolean> a1Var, g gVar, od.c cVar, Function1<? super WebView, Unit> function1, Function0<Unit> function0, Composer composer, int i) {
        Float fValueOf = Float.valueOf(0.0f);
        Intrinsics.checkNotNullParameter(a1Var, "visibility");
        Intrinsics.checkNotNullParameter(gVar, "inAppMessageSettings");
        Intrinsics.checkNotNullParameter(cVar, "gestureTracker");
        Intrinsics.checkNotNullParameter(function1, "onCreated");
        Intrinsics.checkNotNullParameter(function0, "onDisposed");
        Composer composerD = composer.D(1004155363);
        if (d.P()) {
            d.Y(1004155363, i, -1, "com.adobe.marketing.mobile.services.ui.message.views.MessageFrame (MessageFrame.kt:65)");
        }
        Activity activityC = c((Context) composerD.p(AndroidCompositionLocals_androidKt.g()));
        if (activityC == null) {
            function0.invoke();
            t.a("Services", "MessageFrame", "Unable to get the current activity. Dismissing the message.", new Object[0]);
            if (d.P()) {
                d.X();
            }
            d3 d3VarF = composerD.F();
            if (d3VarF == null) {
                return;
            }
            d3VarF.a(new c(a1Var, gVar, cVar, function1, function0, i));
            return;
        }
        u3.d dVar = (u3.d) composerD.p(g1.f());
        View viewFindViewById = activityC.findViewById(R.id.content);
        float fZ0 = dVar.z0(viewFindViewById.getHeight());
        float fZ1 = dVar.z0(viewFindViewById.getWidth());
        composerD.N(-492369756);
        Object objO = composerD.O();
        Composer.a aVar = Composer.a;
        if (objO == aVar.a()) {
            objO = androidx.compose.runtime.d0.i(h.e(h.h(h.h(gVar.getHeight() * fZ0) / 100)), (l3) null, 2, (Object) null);
            composerD.I(objO);
        }
        composerD.Z();
        o1 o1Var = (o1) objO;
        composerD.N(-492369756);
        Object objO2 = composerD.O();
        if (objO2 == aVar.a()) {
            objO2 = androidx.compose.runtime.d0.i(h.e(d(dVar, viewFindViewById.getWidth(), gVar)), (l3) null, 2, (Object) null);
            composerD.I(objO2);
        }
        composerD.Z();
        o1 o1Var2 = (o1) objO2;
        pd.d dVar2 = pd.d.a;
        float fA = dVar2.a(gVar.getHorizontalAlignment(), gVar.getHorizontalInset(), fZ1);
        float fB = dVar2.b(gVar.getVerticalAlignment(), gVar.getVerticalInset(), fZ0);
        composerD.N(-492369756);
        Object objO3 = composerD.O();
        if (objO3 == aVar.a()) {
            objO3 = Boolean.valueOf(!gVar.i().isEmpty());
            composerD.I(objO3);
        }
        composerD.Z();
        boolean zBooleanValue = ((Boolean) objO3).booleanValue();
        composerD.N(-492369756);
        Object objO4 = composerD.O();
        if (objO4 == aVar.a()) {
            objO4 = androidx.compose.runtime.d0.i(fValueOf, (l3) null, 2, (Object) null);
            composerD.I(objO4);
        }
        composerD.Z();
        o1 o1Var3 = (o1) objO4;
        composerD.N(-492369756);
        Object objO5 = composerD.O();
        if (objO5 == aVar.a()) {
            objO5 = androidx.compose.runtime.d0.i(fValueOf, (l3) null, 2, (Object) null);
            composerD.I(objO5);
        }
        composerD.Z();
        o1 o1Var4 = (o1) objO5;
        composerD.N(-492369756);
        Object objO6 = composerD.O();
        if (objO6 == aVar.a()) {
            objO6 = androidx.compose.runtime.d0.i(fValueOf, (l3) null, 2, (Object) null);
            composerD.I(objO6);
        }
        composerD.Z();
        o1 o1Var5 = (o1) objO6;
        composerD.N(-492369756);
        Object objO7 = composerD.O();
        if (objO7 == aVar.a()) {
            objO7 = false;
            composerD.I(objO7);
        }
        composerD.Z();
        y.d.f(a1Var, (Modifier) null, pd.b.a.a(gVar.getDisplayAnimation()), cVar.getCurrentExitTransition(), (String) null, v.b(composerD, -813844469, true, new a(fA, fB, gVar, o1Var, dVar, o1Var2, viewFindViewById, o1Var3, zBooleanValue, o1Var4, function0, i, ((Boolean) objO7).booleanValue(), cVar, o1Var5, function1)), composerD, 196608 | a1.d | (i & 14), 18);
        if (d.P()) {
            d.X();
        }
        d3 d3VarF2 = composerD.F();
        if (d3VarF2 == null) {
            return;
        }
        d3VarF2.a(new b(a1Var, gVar, cVar, function1, function0, i));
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
    public static final float d(u3.d dVar, int i, g gVar) {
        return dVar.z0(Math.min((i * gVar.getWidth()) / 100, gVar.getMaxWidth()));
    }
}
