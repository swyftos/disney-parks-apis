package com.disney.wdpro.fnb.commons.util;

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
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.p0;
import n1.b2;
import n1.i4;
import n1.j4;
import n1.v4;
import n1.z0;
import org.apache.tika.utils.StringUtils;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes3.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a/\u0010\u0007\u001a\u00020\u0000*\u00020\u00002\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u00012\b\b\u0002\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\b¨\u0006\u000b²\u0006\u0012\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00020\t8\nX\u008a\u0084\u0002"}, d2 = {"Landroidx/compose/ui/e;", "Lkotlin/Function1;", StringUtils.EMPTY, StringUtils.EMPTY, "visibilityChanged", StringUtils.EMPTY, "visibilityPercent", "e", "(Landroidx/compose/ui/e;Lkotlin/jvm/functions/Function1;I)Landroidx/compose/ui/e;", "Ln1/b2;", "isVisible", "android-fnb-commons_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nComposableExt.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ComposableExt.kt\ncom/disney/wdpro/fnb/commons/util/ComposableExtKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n+ 4 Rect.kt\nandroidx/compose/ui/geometry/Rect\n+ 5 IntSize.kt\nandroidx/compose/ui/unit/IntSize\n+ 6 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n*L\n1#1,32:1\n1282#2,6:33\n1282#2,6:39\n1282#2,6:45\n85#3:51\n62#4:52\n59#5:53\n90#6:54\n*S KotlinDebug\n*F\n+ 1 ComposableExt.kt\ncom/disney/wdpro/fnb/commons/util/ComposableExtKt\n*L\n22#1:33,6\n23#1:39,6\n24#1:45,6\n22#1:51\n29#1:52\n29#1:53\n29#1:54\n*E\n"})
public final class f {

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", StringUtils.EMPTY, "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.fnb.commons.util.ComposableExtKt$isVisible$1$1$1", f = "ComposableExt.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class a extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        final /* synthetic */ v4<b2<Boolean>> $isVisible$delegate;
        final /* synthetic */ Function1<Boolean, Unit> $visibilityChanged;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        a(Function1<? super Boolean, Unit> function1, v4<? extends b2<Boolean>> v4Var, Continuation<? super a> continuation) {
            super(2, continuation);
            this.$visibilityChanged = function1;
            this.$isVisible$delegate = v4Var;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.$visibilityChanged, this.$isVisible$delegate, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            this.$visibilityChanged.invoke(f.i(this.$isVisible$delegate).getValue());
            return Unit.INSTANCE;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @NotNull
    public static final androidx.compose.ui.e e(@NotNull androidx.compose.ui.e eVar, @NotNull final Function1<? super Boolean, Unit> function1, final int i) {
        Intrinsics.checkNotNullParameter(eVar, "<this>");
        Intrinsics.checkNotNullParameter(function1, "visibilityChanged");
        return androidx.compose.ui.c.c(eVar, (Function1) null, new Function3() { // from class: com.disney.wdpro.fnb.commons.util.c
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                return f.g(function1, i, (androidx.compose.ui.e) obj, (n1.m) obj2, ((Integer) obj3).intValue());
            }
        }, 1, (Object) null);
    }

    public static /* synthetic */ androidx.compose.ui.e f(androidx.compose.ui.e eVar, Function1 function1, int i, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            i = 100;
        }
        return e(eVar, function1, i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final androidx.compose.ui.e g(Function1 function1, final int i, androidx.compose.ui.e eVar, n1.m mVar, int i2) {
        Intrinsics.checkNotNullParameter(eVar, "$this$composed");
        mVar.s(-236876751);
        if (n1.w.P()) {
            n1.w.Y(-236876751, i2, -1, "com.disney.wdpro.fnb.commons.util.isVisible.<anonymous> (ComposableExt.kt:21)");
        }
        Object objN = mVar.N();
        n1.m.a aVar = n1.m.a;
        if (objN == aVar.a()) {
            objN = j4.d(new Function0() { // from class: com.disney.wdpro.fnb.commons.util.d
                public final Object invoke() {
                    return f.h();
                }
            });
            mVar.G(objN);
        }
        final v4 v4Var = (v4) objN;
        Object value = i(v4Var).getValue();
        boolean zChanged = mVar.changed(function1);
        Object objN2 = mVar.N();
        if (zChanged || objN2 == aVar.a()) {
            objN2 = new a(function1, v4Var, null);
            mVar.G(objN2);
        }
        z0.g(value, (Function2) objN2, mVar, 0);
        boolean zW = mVar.w(i);
        Object objN3 = mVar.N();
        if (zW || objN3 == aVar.a()) {
            objN3 = new Function1() { // from class: com.disney.wdpro.fnb.commons.util.e
                public final Object invoke(Object obj) {
                    return f.j(v4Var, i, (x2.r) obj);
                }
            };
            mVar.G(objN3);
        }
        androidx.compose.ui.e eVarA = androidx.compose.ui.layout.o.a(eVar, (Function1) objN3);
        if (n1.w.P()) {
            n1.w.X();
        }
        mVar.q();
        return eVarA;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final b2 h() {
        return j4.i(Boolean.FALSE, (i4) null, 2, (Object) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final b2<Boolean> i(v4<? extends b2<Boolean>> v4Var) {
        return (b2) v4Var.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit j(v4 v4Var, int i, x2.r rVar) {
        Intrinsics.checkNotNullParameter(rVar, "layoutCoordinates");
        b2<Boolean> b2VarI = i(v4Var);
        x2.r rVarQ = rVar.Q();
        boolean z = false;
        if (rVarQ != null) {
            h2.g gVarP = x2.s.c(rVarQ).p(x2.s.c(rVar));
            if (gVarP.e() - gVarP.l() >= ((int) (rVar.a() & 4294967295L)) * (i / 100)) {
                z = true;
            }
        }
        b2VarI.setValue(Boolean.valueOf(z));
        return Unit.INSTANCE;
    }
}
