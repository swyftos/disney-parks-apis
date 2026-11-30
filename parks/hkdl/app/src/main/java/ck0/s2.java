package ck0;

import androidx.compose.foundation.OverscrollEffect;
import androidx.compose.foundation.layout.e3;
import androidx.compose.foundation.layout.g3;
import androidx.compose.foundation.lazy.LazyDslKt;
import androidx.compose.foundation.lazy.LazyListScope;
import androidx.compose.foundation.lazy.LazyListState;
import androidx.compose.runtime.Composer;
import androidx.compose.ui.Modifier;
import g1.c7;
import g1.g7;
import g1.k7;
import g1.u7;
import java.util.List;
import k1.d3;
import k1.l3;
import k1.q3;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import p003zj0.Attachment;

/* JADX INFO: loaded from: hkdl-dex\classes7.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\u001a3\u0010\u0007\u001a\u00020\u00052\u000e\u0010\u0002\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u00002\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003H\u0001¢\u0006\u0004\b\u0007\u0010\b¨\u0006\u000b²\u0006\u000e\u0010\n\u001a\u00020\t8\n@\nX\u008a\u008e\u0002"}, d2 = {"", "Lzj0/i;", "attachments", "Lkotlin/Function1;", "", "", "onIndexRemoved", "o", "(Ljava/util/List;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;I)V", "", "didAddAttachment", "ui_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nInputFieldAttachments.kt\nKotlin\n*S Kotlin\n*F\n+ 1 InputFieldAttachments.kt\ncom/salesforce/android/smi/ui/internal/screens/chatfeed/component/input/InputFieldAttachmentsKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n+ 4 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 5 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 6 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 7 Composer.kt\nandroidx/compose/runtime/Updater\n*L\n1#1,175:1\n1282#2,6:176\n1282#2,6:182\n1282#2,6:188\n1282#2,6:194\n1282#2,6:239\n1282#2,6:249\n1282#2,6:255\n1282#2,6:261\n1282#2,6:308\n85#3:200\n117#3,2:201\n70#4:203\n68#4,8:204\n77#4:248\n70#4:267\n67#4,9:268\n77#4:307\n80#5,6:212\n87#5,3:227\n90#5,2:236\n94#5:247\n80#5,6:277\n87#5,3:292\n90#5,2:301\n94#5:306\n391#6,9:218\n400#6:238\n401#6,2:245\n391#6,9:283\n400#6,3:303\n4360#7,6:230\n4360#7,6:295\n*S KotlinDebug\n*F\n+ 1 InputFieldAttachments.kt\ncom/salesforce/android/smi/ui/internal/screens/chatfeed/component/input/InputFieldAttachmentsKt\n*L\n53#1:176,6\n57#1:182,6\n68#1:188,6\n78#1:194,6\n92#1:239,6\n100#1:249,6\n109#1:255,6\n138#1:261,6\n125#1:308,6\n53#1:200\n53#1:201,2\n80#1:203\n80#1:204,8\n80#1:248\n134#1:267\n134#1:268,9\n134#1:307\n80#1:212,6\n80#1:227,3\n80#1:236,2\n80#1:247\n134#1:277,6\n134#1:292,3\n134#1:301,2\n134#1:306\n80#1:218,9\n80#1:238\n80#1:245,2\n134#1:283,9\n134#1:303,3\n80#1:230,6\n134#1:295,6\n*E\n"})
public final class s2 {

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 0, 0})
    @DebugMetadata(c = "com.salesforce.android.smi.ui.internal.screens.chatfeed.component.input.InputFieldAttachmentsKt$InputFieldAttachments$1$1", f = "InputFieldAttachments.kt", i = {}, l = {59}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class a extends SuspendLambda implements Function2<kotlinx.coroutines.p0, Continuation<? super Unit>, Object> {
        int j;
        final /* synthetic */ LazyListState k;
        final /* synthetic */ k1.o1<Boolean> l;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(LazyListState lazyListState, k1.o1<Boolean> o1Var, Continuation<? super a> continuation) {
            super(2, continuation);
            this.k = lazyListState;
            this.l = o1Var;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.k, this.l, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.j;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                if (s2.p(this.l)) {
                    LazyListState lazyListState = this.k;
                    this.j = 1;
                    if (i2.m.c(lazyListState, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            s2.q(this.l, true);
            return Unit.INSTANCE;
        }

        public final Object invoke(kotlinx.coroutines.p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit A(final Attachment attachment, final int i, androidx.compose.foundation.layout.u uVar, Composer composer, int i2) {
        Intrinsics.checkNotNullParameter(uVar, "$this$BadgedBox");
        if (composer.g((i2 & 17) != 16, i2 & 1)) {
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(-42073562, i2, -1, "com.salesforce.android.smi.ui.internal.screens.chatfeed.component.input.InputFieldAttachments.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (InputFieldAttachments.kt:118)");
            }
            qh0.a aVar = qh0.a.a;
            if (aVar.h(attachment.getMimeType()) || aVar.g(attachment.getMimeType())) {
                composer.v(717085916);
                g1.j1.e((Modifier) null, (androidx.compose.ui.graphics.x1) null, (g1.c1) null, (g1.e1) null, (androidx.compose.foundation.t) null, s1.v.e(-2079711373, true, new Function3() { // from class: ck0.q2
                    public final Object invoke(Object obj, Object obj2, Object obj3) {
                        return s2.B(i, attachment, (androidx.compose.foundation.layout.e0) obj, (Composer) obj2, ((Integer) obj3).intValue());
                    }
                }, composer, 54), composer, 196608, 31);
                composer.t();
            } else {
                composer.v(717916375);
                Modifier.a aVar2 = Modifier.a;
                Modifier modifierC = g3.C(aVar2, (y1.e) null, false, 3, (Object) null);
                boolean z = composer.z(i);
                Object objO = composer.O();
                if (z || objO == Composer.a.a()) {
                    objO = new Function1() { // from class: ck0.r2
                        public final Object invoke(Object obj) {
                            return s2.D(i, (d3.f0) obj);
                        }
                    };
                    composer.I(objO);
                }
                Modifier modifierF = d3.u.f(modifierC, false, (Function1) objO, 1, (Object) null);
                u2.d0 d0VarI = androidx.compose.foundation.layout.p.i(y1.e.a.o(), false);
                int iHashCode = Long.hashCode(k1.g.b(composer, 0));
                k1.c0 c0VarI = composer.i();
                Modifier modifierE = androidx.compose.ui.c.e(composer, modifierF);
                w2.g.a aVar3 = w2.g.y0;
                Function0 function0A = aVar3.a();
                if (composer.E() == null) {
                    k1.g.d();
                }
                composer.n();
                if (composer.C()) {
                    composer.V(function0A);
                } else {
                    composer.j();
                }
                Composer composerA = q3.a(composer);
                q3.b(composerA, d0VarI, aVar3.e());
                q3.b(composerA, c0VarI, aVar3.g());
                Function2 function2B = aVar3.b();
                if (composerA.C() || !Intrinsics.areEqual(composerA.O(), Integer.valueOf(iHashCode))) {
                    composerA.I(Integer.valueOf(iHashCode));
                    composerA.e(Integer.valueOf(iHashCode), function2B);
                }
                q3.b(composerA, modifierE, aVar3.f());
                androidx.compose.foundation.layout.v vVar = androidx.compose.foundation.layout.v.a;
                d2.b(g3.r(aVar2, pk0.a.e.a.h()), attachment.getMimeType(), attachment.getMimeType(), composer, 6);
                composer.l();
                composer.t();
            }
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
        } else {
            composer.r();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit B(final int i, Attachment attachment, androidx.compose.foundation.layout.e0 e0Var, Composer composer, int i2) {
        Intrinsics.checkNotNullParameter(e0Var, "$this$Card");
        if (composer.g((i2 & 17) != 16, i2 & 1)) {
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(-2079711373, i2, -1, "com.salesforce.android.smi.ui.internal.screens.chatfeed.component.input.InputFieldAttachments.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (InputFieldAttachments.kt:120)");
            }
            Modifier modifierC = g3.C(Modifier.a, (y1.e) null, false, 3, (Object) null);
            boolean z = composer.z(i);
            Object objO = composer.O();
            if (z || objO == Composer.a.a()) {
                objO = new Function1() { // from class: ck0.f2
                    public final Object invoke(Object obj) {
                        return s2.C(i, (d3.f0) obj);
                    }
                };
                composer.I(objO);
            }
            p003zj0.v.k(d3.u.f(modifierC, false, (Function1) objO, 1, (Object) null), attachment.getUri(), u2.h.a.e(), null, null, b3.h.a(kj0.h.r0, composer, 0), composer, 384, 24);
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
        } else {
            composer.r();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit C(int i, d3.f0 f0Var) {
        Intrinsics.checkNotNullParameter(f0Var, "$this$semantics");
        d3.d0.C0(f0Var, i);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit D(int i, d3.f0 f0Var) {
        Intrinsics.checkNotNullParameter(f0Var, "$this$semantics");
        d3.d0.C0(f0Var, i);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit E(List list, Function1 function1, int i, Composer composer, int i2) {
        o(list, function1, composer, k1.k2.a(i | 1));
        return Unit.INSTANCE;
    }

    public static final void o(final List<Attachment> list, final Function1<? super Integer, Unit> function1, Composer composer, final int i) {
        int i2;
        Intrinsics.checkNotNullParameter(list, "attachments");
        Intrinsics.checkNotNullParameter(function1, "onIndexRemoved");
        Composer composerD = composer.D(-1085795052);
        if ((i & 6) == 0) {
            i2 = (composerD.R(list) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerD.R(function1) ? 32 : 16;
        }
        if (composerD.g((i2 & 19) != 18, i2 & 1)) {
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(-1085795052, i2, -1, "com.salesforce.android.smi.ui.internal.screens.chatfeed.component.input.InputFieldAttachments (InputFieldAttachments.kt:50)");
            }
            LazyListState lazyListStateC = androidx.compose.foundation.lazy.b.c(0, 0, composerD, 0, 3);
            Object objO = composerD.O();
            Composer.a aVar = Composer.a;
            if (objO == aVar.a()) {
                objO = androidx.compose.runtime.d0.i(Boolean.TRUE, (l3) null, 2, (Object) null);
                composerD.I(objO);
            }
            final k1.o1 o1Var = (k1.o1) objO;
            Integer numValueOf = Integer.valueOf(list.size());
            boolean zChanged = composerD.changed(lazyListStateC);
            Object objO2 = composerD.O();
            if (zChanged || objO2 == aVar.a()) {
                objO2 = new a(lazyListStateC, o1Var, null);
                composerD.I(objO2);
            }
            k1.q0.g(numValueOf, (Function2) objO2, composerD, 0);
            Modifier.a aVar2 = Modifier.a;
            Object objO3 = composerD.O();
            if (objO3 == aVar.a()) {
                objO3 = new Function1() { // from class: ck0.e2
                    public final Object invoke(Object obj) {
                        return s2.r((d3.f0) obj);
                    }
                };
                composerD.I(objO3);
            }
            Modifier modifierF = d3.u.f(aVar2, false, (Function1) objO3, 1, (Object) null);
            pk0.a.c cVar = pk0.a.c.a;
            Modifier modifierR = androidx.compose.foundation.layout.o2.r(modifierF, cVar.f(), 0.0f, cVar.f(), 0.0f, 10, (Object) null);
            boolean zR = composerD.R(list) | ((i2 & 112) == 32);
            Object objO4 = composerD.O();
            if (zR || objO4 == aVar.a()) {
                objO4 = new Function1() { // from class: ck0.j2
                    public final Object invoke(Object obj) {
                        return s2.s(list, function1, o1Var, (LazyListScope) obj);
                    }
                };
                composerD.I(objO4);
            }
            LazyDslKt.LazyRow(modifierR, lazyListStateC, (androidx.compose.foundation.layout.r2) null, false, (androidx.compose.foundation.layout.i.e) null, (y1.e.c) null, (c0.w0) null, false, (OverscrollEffect) null, (Function1) objO4, composerD, 3072, 500);
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
        } else {
            composerD.r();
        }
        d3 d3VarF = composerD.F();
        if (d3VarF != null) {
            d3VarF.a(new Function2() { // from class: ck0.k2
                public final Object invoke(Object obj, Object obj2) {
                    return s2.E(list, function1, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean p(k1.o1<Boolean> o1Var) {
        return ((Boolean) o1Var.getValue()).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void q(k1.o1<Boolean> o1Var, boolean z) {
        o1Var.setValue(Boolean.valueOf(z));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit r(d3.f0 f0Var) {
        Intrinsics.checkNotNullParameter(f0Var, "$this$semantics");
        d3.d0.B0(f0Var, true);
        d3.d0.j0(f0Var, d3.g.b.a());
        d3.d0.s0(f0Var, "INPUT_FIELD_ATTACHMENTS_TEST_TAG");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit s(final List list, final Function1 function1, final k1.o1 o1Var, LazyListScope lazyListScope) {
        Intrinsics.checkNotNullParameter(lazyListScope, "$this$LazyRow");
        LazyListScope.items$default(lazyListScope, list.size(), (Function1) null, (Function1) null, s1.v.c(-538199320, true, new Function4() { // from class: ck0.l2
            public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
                return s2.t(list, function1, o1Var, (h0.h) obj, ((Integer) obj2).intValue(), (Composer) obj3, ((Integer) obj4).intValue());
            }
        }), 6, (Object) null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit t(List list, final Function1 function1, final k1.o1 o1Var, h0.h hVar, final int i, Composer composer, int i2) {
        int i3;
        Intrinsics.checkNotNullParameter(hVar, "$this$items");
        if ((i2 & 48) == 0) {
            i3 = i2 | (composer.z(i) ? 32 : 16);
        } else {
            i3 = i2;
        }
        if (composer.g((i3 & 145) != 144, i3 & 1)) {
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(-538199320, i3, -1, "com.salesforce.android.smi.ui.internal.screens.chatfeed.component.input.InputFieldAttachments.<anonymous>.<anonymous>.<anonymous> (InputFieldAttachments.kt:79)");
            }
            Modifier.a aVar = Modifier.a;
            Modifier modifierV = g3.v(aVar, 0.0f, 0.0f, 0.0f, pk0.a.e.a.i(), 7, (Object) null);
            u2.d0 d0VarI = androidx.compose.foundation.layout.p.i(y1.e.a.n(), false);
            int iHashCode = Long.hashCode(k1.g.b(composer, 0));
            k1.c0 c0VarI = composer.i();
            Modifier modifierE = androidx.compose.ui.c.e(composer, modifierV);
            w2.g.a aVar2 = w2.g.y0;
            Function0 function0A = aVar2.a();
            if (composer.E() == null) {
                k1.g.d();
            }
            composer.n();
            if (composer.C()) {
                composer.V(function0A);
            } else {
                composer.j();
            }
            Composer composerA = q3.a(composer);
            q3.b(composerA, d0VarI, aVar2.e());
            q3.b(composerA, c0VarI, aVar2.g());
            Function2 function2B = aVar2.b();
            if (composerA.C() || !Intrinsics.areEqual(composerA.O(), Integer.valueOf(iHashCode))) {
                composerA.I(Integer.valueOf(iHashCode));
                composerA.e(Integer.valueOf(iHashCode), function2B);
            }
            q3.b(composerA, modifierE, aVar2.f());
            androidx.compose.foundation.layout.v vVar = androidx.compose.foundation.layout.v.a;
            final Attachment attachment = (Attachment) list.get(i);
            if ((attachment != null ? attachment.getMimeType() : null) == null) {
                composer.v(-790462140);
                composer.t();
            } else {
                composer.v(-790462139);
                pk0.a.c cVar = pk0.a.c.a;
                Modifier modifierR = androidx.compose.foundation.layout.o2.r(aVar, 0.0f, cVar.b(), cVar.b(), 0.0f, 9, (Object) null);
                boolean z = (i3 & 112) == 32;
                Object objO = composer.O();
                if (z || objO == Composer.a.a()) {
                    objO = new Function1() { // from class: ck0.m2
                        public final Object invoke(Object obj) {
                            return s2.u(i, (d3.f0) obj);
                        }
                    };
                    composer.I(objO);
                }
                g1.g0.h(s1.v.e(-856128536, true, new Function3() { // from class: ck0.n2
                    public final Object invoke(Object obj, Object obj2, Object obj3) {
                        return s2.v(function1, i, o1Var, (androidx.compose.foundation.layout.u) obj, (Composer) obj2, ((Integer) obj3).intValue());
                    }
                }, composer, 54), d3.u.f(modifierR, false, (Function1) objO, 1, (Object) null), s1.v.e(-42073562, true, new Function3() { // from class: ck0.o2
                    public final Object invoke(Object obj, Object obj2, Object obj3) {
                        return s2.A(attachment, i, (androidx.compose.foundation.layout.u) obj, (Composer) obj2, ((Integer) obj3).intValue());
                    }
                }, composer, 54), composer, 390, 0);
                composer.t();
            }
            composer.l();
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
        } else {
            composer.r();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit u(int i, d3.f0 f0Var) {
        Intrinsics.checkNotNullParameter(f0Var, "$this$semantics");
        d3.d0.C0(f0Var, i);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit v(final Function1 function1, final int i, final k1.o1 o1Var, androidx.compose.foundation.layout.u uVar, Composer composer, int i2) {
        Intrinsics.checkNotNullParameter(uVar, "$this$BadgedBox");
        if (composer.g((i2 & 17) != 16, i2 & 1)) {
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(-856128536, i2, -1, "com.salesforce.android.smi.ui.internal.screens.chatfeed.component.input.InputFieldAttachments.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (InputFieldAttachments.kt:93)");
            }
            Modifier modifierR = g3.r(Modifier.a, pk0.a.e.a.c());
            u7 u7Var = u7.a;
            int i3 = u7.b;
            g1.g0.f(modifierR, pk0.k.j(u7Var, composer, i3).getCommon().getCancelButtonBgActive(), pk0.k.j(u7Var, composer, i3).getCommon().getCancelButtonActive(), s1.v.e(2134258709, true, new Function3() { // from class: ck0.p2
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return s2.w(function1, i, o1Var, (e3) obj, (Composer) obj2, ((Integer) obj3).intValue());
                }
            }, composer, 54), composer, 3078, 0);
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
        } else {
            composer.r();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit w(final Function1 function1, final int i, final k1.o1 o1Var, e3 e3Var, Composer composer, int i2) {
        Intrinsics.checkNotNullParameter(e3Var, "$this$Badge");
        if (composer.g((i2 & 17) != 16, i2 & 1)) {
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(2134258709, i2, -1, "com.salesforce.android.smi.ui.internal.screens.chatfeed.component.input.InputFieldAttachments.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (InputFieldAttachments.kt:98)");
            }
            boolean zChanged = composer.changed(function1) | composer.z(i);
            Object objO = composer.O();
            if (zChanged || objO == Composer.a.a()) {
                objO = new Function0() { // from class: ck0.g2
                    public final Object invoke() {
                        return s2.x(function1, i, o1Var);
                    }
                };
                composer.I(objO);
            }
            g7.c((Function0) objO, (Modifier) null, false, (c7) null, (e0.m) null, (androidx.compose.ui.graphics.x1) null, s1.v.e(-1886912205, true, new Function2() { // from class: ck0.h2
                public final Object invoke(Object obj, Object obj2) {
                    return s2.y(i, (Composer) obj, ((Integer) obj2).intValue());
                }
            }, composer, 54), composer, 1572864, 62);
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
        } else {
            composer.r();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit x(Function1 function1, int i, k1.o1 o1Var) {
        q(o1Var, false);
        function1.invoke(Integer.valueOf(i));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit y(final int i, Composer composer, int i2) {
        if (composer.g((i2 & 3) != 2, i2 & 1)) {
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(-1886912205, i2, -1, "com.salesforce.android.smi.ui.internal.screens.chatfeed.component.input.InputFieldAttachments.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (InputFieldAttachments.kt:104)");
            }
            Modifier modifierF = g3.f(Modifier.a, 0.0f, 1, (Object) null);
            boolean z = composer.z(i);
            Object objO = composer.O();
            if (z || objO == Composer.a.a()) {
                objO = new Function1() { // from class: ck0.i2
                    public final Object invoke(Object obj) {
                        return s2.z(i, (d3.f0) obj);
                    }
                };
                composer.I(objO);
            }
            k7.d(pk0.k.k(u7.a, composer, u7.b).h(composer, 0), b3.h.a(kj0.h.a, composer, 0), d3.u.f(modifierF, false, (Function1) objO, 1, (Object) null), 0L, composer, 0, 8);
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
        } else {
            composer.r();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit z(int i, d3.f0 f0Var) {
        Intrinsics.checkNotNullParameter(f0Var, "$this$semantics");
        d3.d0.C0(f0Var, i);
        return Unit.INSTANCE;
    }
}
