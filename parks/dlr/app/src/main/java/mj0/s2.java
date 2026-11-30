package mj0;

import androidx.compose.foundation.OverscrollEffect;
import androidx.compose.foundation.layout.f3;
import androidx.compose.foundation.layout.i3;
import androidx.compose.foundation.lazy.LazyDslKt;
import androidx.compose.foundation.lazy.LazyListScope;
import androidx.compose.foundation.lazy.LazyListState;
import i1.h7;
import i1.l7;
import i1.p7;
import i1.z7;
import java.util.List;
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
import n1.b3;
import n1.i4;
import n1.j4;
import n1.w3;
import n1.z4;
import org.bouncycastle.pqc.crypto.crystals.kyber.KyberEngine;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p003jj0.Attachment;

/* JADX INFO: loaded from: dlr-dex\classes11.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\u001a3\u0010\u0007\u001a\u00020\u00052\u000e\u0010\u0002\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u00002\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003H\u0001¢\u0006\u0004\b\u0007\u0010\b¨\u0006\u000b²\u0006\u000e\u0010\n\u001a\u00020\t8\n@\nX\u008a\u008e\u0002"}, d2 = {"", "Ljj0/i;", "attachments", "Lkotlin/Function1;", "", "", "onIndexRemoved", "o", "(Ljava/util/List;Lkotlin/jvm/functions/Function1;Ln1/m;I)V", "", "didAddAttachment", "ui_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nInputFieldAttachments.kt\nKotlin\n*S Kotlin\n*F\n+ 1 InputFieldAttachments.kt\ncom/salesforce/android/smi/ui/internal/screens/chatfeed/component/input/InputFieldAttachmentsKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n+ 4 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 5 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 6 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 7 Composer.kt\nandroidx/compose/runtime/Updater\n*L\n1#1,175:1\n1282#2,6:176\n1282#2,6:182\n1282#2,6:188\n1282#2,6:194\n1282#2,6:239\n1282#2,6:249\n1282#2,6:255\n1282#2,6:261\n1282#2,6:308\n85#3:200\n117#3,2:201\n70#4:203\n68#4,8:204\n77#4:248\n70#4:267\n67#4,9:268\n77#4:307\n80#5,6:212\n87#5,3:227\n90#5,2:236\n94#5:247\n80#5,6:277\n87#5,3:292\n90#5,2:301\n94#5:306\n391#6,9:218\n400#6:238\n401#6,2:245\n391#6,9:283\n400#6,3:303\n4360#7,6:230\n4360#7,6:295\n*S KotlinDebug\n*F\n+ 1 InputFieldAttachments.kt\ncom/salesforce/android/smi/ui/internal/screens/chatfeed/component/input/InputFieldAttachmentsKt\n*L\n53#1:176,6\n57#1:182,6\n68#1:188,6\n78#1:194,6\n92#1:239,6\n100#1:249,6\n109#1:255,6\n138#1:261,6\n125#1:308,6\n53#1:200\n53#1:201,2\n80#1:203\n80#1:204,8\n80#1:248\n134#1:267\n134#1:268,9\n134#1:307\n80#1:212,6\n80#1:227,3\n80#1:236,2\n80#1:247\n134#1:277,6\n134#1:292,3\n134#1:301,2\n134#1:306\n80#1:218,9\n80#1:238\n80#1:245,2\n134#1:283,9\n134#1:303,3\n80#1:230,6\n134#1:295,6\n*E\n"})
public final class s2 {

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 0, 0})
    @DebugMetadata(c = "com.salesforce.android.smi.ui.internal.screens.chatfeed.component.input.InputFieldAttachmentsKt$InputFieldAttachments$1$1", f = "InputFieldAttachments.kt", i = {}, l = {59}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class a extends SuspendLambda implements Function2<kotlinx.coroutines.p0, Continuation<? super Unit>, Object> {
        int o;
        final /* synthetic */ LazyListState p;
        final /* synthetic */ n1.b2<Boolean> q;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(LazyListState lazyListState, n1.b2<Boolean> b2Var, Continuation<? super a> continuation) {
            super(2, continuation);
            this.p = lazyListState;
            this.q = b2Var;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.p, this.q, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.o;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                if (s2.p(this.q)) {
                    LazyListState lazyListState = this.p;
                    this.o = 1;
                    if (l2.m.d(lazyListState, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            s2.q(this.q, true);
            return Unit.INSTANCE;
        }

        public final Object invoke(kotlinx.coroutines.p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit A(final Attachment attachment, final int i, androidx.compose.foundation.layout.v vVar, n1.m mVar, int i2) {
        Intrinsics.checkNotNullParameter(vVar, "$this$BadgedBox");
        if (mVar.e((i2 & 17) != 16, i2 & 1)) {
            if (n1.w.P()) {
                n1.w.Y(-42073562, i2, -1, "com.salesforce.android.smi.ui.internal.screens.chatfeed.component.input.InputFieldAttachments.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (InputFieldAttachments.kt:118)");
            }
            zg0.a aVar = zg0.a.a;
            if (aVar.h(attachment.getMimeType()) || aVar.g(attachment.getMimeType())) {
                mVar.s(717085916);
                i1.g1.c((androidx.compose.ui.e) null, (androidx.compose.ui.graphics.x1) null, (i1.b1) null, (i1.d1) null, (androidx.compose.foundation.t) null, v1.v.e(-2079711373, true, new Function3() { // from class: mj0.q2
                    public final Object invoke(Object obj, Object obj2, Object obj3) {
                        return s2.B(i, attachment, (androidx.compose.foundation.layout.f0) obj, (n1.m) obj2, ((Integer) obj3).intValue());
                    }
                }, mVar, 54), mVar, 196608, 31);
                mVar.q();
            } else {
                mVar.s(717916375);
                androidx.compose.ui.e.a aVar2 = androidx.compose.ui.e.a;
                androidx.compose.ui.e eVarC = i3.C(aVar2, (b2.e) null, false, 3, (Object) null);
                boolean zW = mVar.w(i);
                Object objN = mVar.N();
                if (zW || objN == n1.m.a.a()) {
                    objN = new Function1() { // from class: mj0.r2
                        public final Object invoke(Object obj) {
                            return s2.D(i, (g3.g0) obj);
                        }
                    };
                    mVar.G(objN);
                }
                androidx.compose.ui.e eVarF = g3.u.f(eVarC, false, (Function1) objN, 1, (Object) null);
                x2.d0 d0VarI = androidx.compose.foundation.layout.q.i(b2.e.a.o(), false);
                int iHashCode = Long.hashCode(n1.h.b(mVar, 0));
                n1.i0 i0VarF = mVar.f();
                androidx.compose.ui.e eVarE = androidx.compose.ui.c.e(mVar, eVarF);
                z2.g.a aVar3 = z2.g.k0;
                Function0 function0A = aVar3.a();
                if (mVar.B() == null) {
                    n1.h.d();
                }
                mVar.k();
                if (mVar.z()) {
                    mVar.T(function0A);
                } else {
                    mVar.g();
                }
                n1.m mVarA = z4.a(mVar);
                z4.b(mVarA, d0VarI, aVar3.e());
                z4.b(mVarA, i0VarF, aVar3.g());
                Function2 function2B = aVar3.b();
                if (mVarA.z() || !Intrinsics.areEqual(mVarA.N(), Integer.valueOf(iHashCode))) {
                    mVarA.G(Integer.valueOf(iHashCode));
                    mVarA.c(Integer.valueOf(iHashCode), function2B);
                }
                z4.b(mVarA, eVarE, aVar3.f());
                androidx.compose.foundation.layout.w wVar = androidx.compose.foundation.layout.w.a;
                d2.b(i3.r(aVar2, zj0.a.e.a.h()), attachment.getMimeType(), attachment.getMimeType(), mVar, 6);
                mVar.i();
                mVar.q();
            }
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVar.n();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit B(final int i, Attachment attachment, androidx.compose.foundation.layout.f0 f0Var, n1.m mVar, int i2) {
        Intrinsics.checkNotNullParameter(f0Var, "$this$Card");
        if (mVar.e((i2 & 17) != 16, i2 & 1)) {
            if (n1.w.P()) {
                n1.w.Y(-2079711373, i2, -1, "com.salesforce.android.smi.ui.internal.screens.chatfeed.component.input.InputFieldAttachments.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (InputFieldAttachments.kt:120)");
            }
            androidx.compose.ui.e eVarC = i3.C(androidx.compose.ui.e.a, (b2.e) null, false, 3, (Object) null);
            boolean zW = mVar.w(i);
            Object objN = mVar.N();
            if (zW || objN == n1.m.a.a()) {
                objN = new Function1() { // from class: mj0.f2
                    public final Object invoke(Object obj) {
                        return s2.C(i, (g3.g0) obj);
                    }
                };
                mVar.G(objN);
            }
            p003jj0.v.k(g3.u.f(eVarC, false, (Function1) objN, 1, (Object) null), attachment.getUri(), x2.h.a.e(), null, null, e3.h.a(ui0.h.r0, mVar, 0), mVar, KyberEngine.KyberPolyBytes, 24);
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVar.n();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit C(int i, g3.g0 g0Var) {
        Intrinsics.checkNotNullParameter(g0Var, "$this$semantics");
        g3.d0.G0(g0Var, i);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit D(int i, g3.g0 g0Var) {
        Intrinsics.checkNotNullParameter(g0Var, "$this$semantics");
        g3.d0.G0(g0Var, i);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit E(List list, Function1 function1, int i, n1.m mVar, int i2) {
        o(list, function1, mVar, b3.a(i | 1));
        return Unit.INSTANCE;
    }

    public static final void o(@NotNull final List<Attachment> list, @NotNull final Function1<? super Integer, Unit> function1, @Nullable n1.m mVar, final int i) {
        int i2;
        Intrinsics.checkNotNullParameter(list, "attachments");
        Intrinsics.checkNotNullParameter(function1, "onIndexRemoved");
        n1.m mVarA = mVar.A(-1085795052);
        if ((i & 6) == 0) {
            i2 = (mVarA.P(list) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= mVarA.P(function1) ? 32 : 16;
        }
        if (mVarA.e((i2 & 19) != 18, i2 & 1)) {
            if (n1.w.P()) {
                n1.w.Y(-1085795052, i2, -1, "com.salesforce.android.smi.ui.internal.screens.chatfeed.component.input.InputFieldAttachments (InputFieldAttachments.kt:50)");
            }
            LazyListState lazyListStateC = androidx.compose.foundation.lazy.b.c(0, 0, mVarA, 0, 3);
            Object objN = mVarA.N();
            n1.m.a aVar = n1.m.a;
            if (objN == aVar.a()) {
                objN = j4.i(Boolean.TRUE, (i4) null, 2, (Object) null);
                mVarA.G(objN);
            }
            final n1.b2 b2Var = (n1.b2) objN;
            Integer numValueOf = Integer.valueOf(list.size());
            boolean zChanged = mVarA.changed(lazyListStateC);
            Object objN2 = mVarA.N();
            if (zChanged || objN2 == aVar.a()) {
                objN2 = new a(lazyListStateC, b2Var, null);
                mVarA.G(objN2);
            }
            n1.z0.g(numValueOf, (Function2) objN2, mVarA, 0);
            androidx.compose.ui.e.a aVar2 = androidx.compose.ui.e.a;
            Object objN3 = mVarA.N();
            if (objN3 == aVar.a()) {
                objN3 = new Function1() { // from class: mj0.e2
                    public final Object invoke(Object obj) {
                        return s2.r((g3.g0) obj);
                    }
                };
                mVarA.G(objN3);
            }
            androidx.compose.ui.e eVarF = g3.u.f(aVar2, false, (Function1) objN3, 1, (Object) null);
            zj0.a.c cVar = zj0.a.c.a;
            androidx.compose.ui.e eVarR = androidx.compose.foundation.layout.p2.r(eVarF, cVar.f(), 0.0f, cVar.f(), 0.0f, 10, (Object) null);
            boolean zP = mVarA.P(list) | ((i2 & 112) == 32);
            Object objN4 = mVarA.N();
            if (zP || objN4 == aVar.a()) {
                objN4 = new Function1() { // from class: mj0.j2
                    public final Object invoke(Object obj) {
                        return s2.s(list, function1, b2Var, (LazyListScope) obj);
                    }
                };
                mVarA.G(objN4);
            }
            LazyDslKt.LazyRow(eVarR, lazyListStateC, (androidx.compose.foundation.layout.s2) null, false, (androidx.compose.foundation.layout.j.e) null, (b2.e.c) null, (d0.w0) null, false, (OverscrollEffect) null, (Function1) objN4, mVarA, 3072, 500);
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVarA.n();
        }
        w3 w3VarC = mVarA.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: mj0.k2
                public final Object invoke(Object obj, Object obj2) {
                    return s2.E(list, function1, i, (n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean p(n1.b2<Boolean> b2Var) {
        return ((Boolean) b2Var.getValue()).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void q(n1.b2<Boolean> b2Var, boolean z) {
        b2Var.setValue(Boolean.valueOf(z));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit r(g3.g0 g0Var) {
        Intrinsics.checkNotNullParameter(g0Var, "$this$semantics");
        g3.d0.F0(g0Var, true);
        g3.d0.l0(g0Var, g3.g.b.a());
        g3.d0.w0(g0Var, "INPUT_FIELD_ATTACHMENTS_TEST_TAG");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit s(final List list, final Function1 function1, final n1.b2 b2Var, LazyListScope lazyListScope) {
        Intrinsics.checkNotNullParameter(lazyListScope, "$this$LazyRow");
        LazyListScope.items$default(lazyListScope, list.size(), (Function1) null, (Function1) null, v1.v.c(-538199320, true, new Function4() { // from class: mj0.l2
            public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
                return s2.t(list, function1, b2Var, (i0.h) obj, ((Integer) obj2).intValue(), (n1.m) obj3, ((Integer) obj4).intValue());
            }
        }), 6, (Object) null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit t(List list, final Function1 function1, final n1.b2 b2Var, i0.h hVar, final int i, n1.m mVar, int i2) {
        int i3;
        Intrinsics.checkNotNullParameter(hVar, "$this$items");
        if ((i2 & 48) == 0) {
            i3 = i2 | (mVar.w(i) ? 32 : 16);
        } else {
            i3 = i2;
        }
        if (mVar.e((i3 & 145) != 144, i3 & 1)) {
            if (n1.w.P()) {
                n1.w.Y(-538199320, i3, -1, "com.salesforce.android.smi.ui.internal.screens.chatfeed.component.input.InputFieldAttachments.<anonymous>.<anonymous>.<anonymous> (InputFieldAttachments.kt:79)");
            }
            androidx.compose.ui.e.a aVar = androidx.compose.ui.e.a;
            androidx.compose.ui.e eVarV = i3.v(aVar, 0.0f, 0.0f, 0.0f, zj0.a.e.a.i(), 7, (Object) null);
            x2.d0 d0VarI = androidx.compose.foundation.layout.q.i(b2.e.a.n(), false);
            int iHashCode = Long.hashCode(n1.h.b(mVar, 0));
            n1.i0 i0VarF = mVar.f();
            androidx.compose.ui.e eVarE = androidx.compose.ui.c.e(mVar, eVarV);
            z2.g.a aVar2 = z2.g.k0;
            Function0 function0A = aVar2.a();
            if (mVar.B() == null) {
                n1.h.d();
            }
            mVar.k();
            if (mVar.z()) {
                mVar.T(function0A);
            } else {
                mVar.g();
            }
            n1.m mVarA = z4.a(mVar);
            z4.b(mVarA, d0VarI, aVar2.e());
            z4.b(mVarA, i0VarF, aVar2.g());
            Function2 function2B = aVar2.b();
            if (mVarA.z() || !Intrinsics.areEqual(mVarA.N(), Integer.valueOf(iHashCode))) {
                mVarA.G(Integer.valueOf(iHashCode));
                mVarA.c(Integer.valueOf(iHashCode), function2B);
            }
            z4.b(mVarA, eVarE, aVar2.f());
            androidx.compose.foundation.layout.w wVar = androidx.compose.foundation.layout.w.a;
            final Attachment attachment = (Attachment) list.get(i);
            if ((attachment != null ? attachment.getMimeType() : null) == null) {
                mVar.s(-790462140);
                mVar.q();
            } else {
                mVar.s(-790462139);
                zj0.a.c cVar = zj0.a.c.a;
                androidx.compose.ui.e eVarR = androidx.compose.foundation.layout.p2.r(aVar, 0.0f, cVar.b(), cVar.b(), 0.0f, 9, (Object) null);
                boolean z = (i3 & 112) == 32;
                Object objN = mVar.N();
                if (z || objN == n1.m.a.a()) {
                    objN = new Function1() { // from class: mj0.m2
                        public final Object invoke(Object obj) {
                            return s2.u(i, (g3.g0) obj);
                        }
                    };
                    mVar.G(objN);
                }
                i1.e0.e(v1.v.e(-856128536, true, new Function3() { // from class: mj0.n2
                    public final Object invoke(Object obj, Object obj2, Object obj3) {
                        return s2.v(function1, i, b2Var, (androidx.compose.foundation.layout.v) obj, (n1.m) obj2, ((Integer) obj3).intValue());
                    }
                }, mVar, 54), g3.u.f(eVarR, false, (Function1) objN, 1, (Object) null), v1.v.e(-42073562, true, new Function3() { // from class: mj0.o2
                    public final Object invoke(Object obj, Object obj2, Object obj3) {
                        return s2.A(attachment, i, (androidx.compose.foundation.layout.v) obj, (n1.m) obj2, ((Integer) obj3).intValue());
                    }
                }, mVar, 54), mVar, 390, 0);
                mVar.q();
            }
            mVar.i();
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVar.n();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit u(int i, g3.g0 g0Var) {
        Intrinsics.checkNotNullParameter(g0Var, "$this$semantics");
        g3.d0.G0(g0Var, i);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit v(final Function1 function1, final int i, final n1.b2 b2Var, androidx.compose.foundation.layout.v vVar, n1.m mVar, int i2) {
        Intrinsics.checkNotNullParameter(vVar, "$this$BadgedBox");
        if (mVar.e((i2 & 17) != 16, i2 & 1)) {
            if (n1.w.P()) {
                n1.w.Y(-856128536, i2, -1, "com.salesforce.android.smi.ui.internal.screens.chatfeed.component.input.InputFieldAttachments.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (InputFieldAttachments.kt:93)");
            }
            androidx.compose.ui.e eVarR = i3.r(androidx.compose.ui.e.a, zj0.a.e.a.c());
            z7 z7Var = z7.a;
            int i3 = z7.b;
            i1.e0.c(eVarR, zj0.k.j(z7Var, mVar, i3).getCommon().getCancelButtonBgActive(), zj0.k.j(z7Var, mVar, i3).getCommon().getCancelButtonActive(), v1.v.e(2134258709, true, new Function3() { // from class: mj0.p2
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return s2.w(function1, i, b2Var, (f3) obj, (n1.m) obj2, ((Integer) obj3).intValue());
                }
            }, mVar, 54), mVar, 3078, 0);
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVar.n();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit w(final Function1 function1, final int i, final n1.b2 b2Var, f3 f3Var, n1.m mVar, int i2) {
        Intrinsics.checkNotNullParameter(f3Var, "$this$Badge");
        if (mVar.e((i2 & 17) != 16, i2 & 1)) {
            if (n1.w.P()) {
                n1.w.Y(2134258709, i2, -1, "com.salesforce.android.smi.ui.internal.screens.chatfeed.component.input.InputFieldAttachments.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (InputFieldAttachments.kt:98)");
            }
            boolean zChanged = mVar.changed(function1) | mVar.w(i);
            Object objN = mVar.N();
            if (zChanged || objN == n1.m.a.a()) {
                objN = new Function0() { // from class: mj0.g2
                    public final Object invoke() {
                        return s2.x(function1, i, b2Var);
                    }
                };
                mVar.G(objN);
            }
            l7.c((Function0) objN, (androidx.compose.ui.e) null, false, (h7) null, (f0.m) null, (androidx.compose.ui.graphics.x1) null, v1.v.e(-1886912205, true, new Function2() { // from class: mj0.h2
                public final Object invoke(Object obj, Object obj2) {
                    return s2.y(i, (n1.m) obj, ((Integer) obj2).intValue());
                }
            }, mVar, 54), mVar, 1572864, 62);
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVar.n();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit x(Function1 function1, int i, n1.b2 b2Var) {
        q(b2Var, false);
        function1.invoke(Integer.valueOf(i));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit y(final int i, n1.m mVar, int i2) {
        if (mVar.e((i2 & 3) != 2, i2 & 1)) {
            if (n1.w.P()) {
                n1.w.Y(-1886912205, i2, -1, "com.salesforce.android.smi.ui.internal.screens.chatfeed.component.input.InputFieldAttachments.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (InputFieldAttachments.kt:104)");
            }
            androidx.compose.ui.e eVarF = i3.f(androidx.compose.ui.e.a, 0.0f, 1, (Object) null);
            boolean zW = mVar.w(i);
            Object objN = mVar.N();
            if (zW || objN == n1.m.a.a()) {
                objN = new Function1() { // from class: mj0.i2
                    public final Object invoke(Object obj) {
                        return s2.z(i, (g3.g0) obj);
                    }
                };
                mVar.G(objN);
            }
            p7.d(zj0.k.k(z7.a, mVar, z7.b).h(mVar, 0), e3.h.a(ui0.h.a, mVar, 0), g3.u.f(eVarF, false, (Function1) objN, 1, (Object) null), 0L, mVar, 0, 8);
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVar.n();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit z(int i, g3.g0 g0Var) {
        Intrinsics.checkNotNullParameter(g0Var, "$this$semantics");
        g3.d0.G0(g0Var, i);
        return Unit.INSTANCE;
    }
}
