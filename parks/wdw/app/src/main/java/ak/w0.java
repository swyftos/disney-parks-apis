package ak;

import android.view.View;
import android.view.ViewGroup;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes13.dex */
public final class w0 {

    @NotNull
    public final y9 a;

    @NotNull
    public final po0.d0<t1> b;

    @NotNull
    public final j2 c;

    @NotNull
    public final gg d;

    public w0(@NotNull y9 y9Var, @NotNull po0.d0<t1> d0Var, @NotNull j2 j2Var, @NotNull gg ggVar) {
        Intrinsics.checkNotNullParameter(y9Var, "externalViewsProcessor");
        Intrinsics.checkNotNullParameter(d0Var, "snapshotStateFlow");
        Intrinsics.checkNotNullParameter(j2Var, "treeTraverser");
        Intrinsics.checkNotNullParameter(ggVar, "viewBitmapProviderFactory");
        this.a = y9Var;
        this.b = d0Var;
        this.c = j2Var;
        this.d = ggVar;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0015  */
    @Nullable
    public final Object a(@NotNull ViewGroup viewGroup, @NotNull String str, @NotNull String str2, @NotNull ei.a[] aVarArr, @NotNull vg vgVar, @NotNull v vVar, @NotNull ContinuationImpl continuationImpl) {
        k0 k0Var;
        ei.a[] aVarArr2;
        n8 n8Var;
        Function2<? super View, ? super sg, ? extends h1> function2;
        ViewGroup viewGroup2;
        String str3;
        String str4;
        if (continuationImpl instanceof k0) {
            k0Var = (k0) continuationImpl;
            int i = k0Var.x;
            if ((i & Integer.MIN_VALUE) != 0) {
                k0Var.x = i - Integer.MIN_VALUE;
            } else {
                k0Var = new k0(this, continuationImpl);
            }
        } else {
            k0Var = new k0(this, continuationImpl);
        }
        Object obj = k0Var.v;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = k0Var.x;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            rh rhVar = new rh(new tk(), this.d.a);
            k0Var.o = this;
            k0Var.p = viewGroup;
            k0Var.q = str;
            k0Var.r = str2;
            k0Var.s = aVarArr;
            k0Var.t = vgVar;
            k0Var.u = vVar;
            k0Var.x = 1;
            Object objA = rhVar.a(k0Var);
            if (objA == coroutine_suspended) {
                return coroutine_suspended;
            }
            aVarArr2 = aVarArr;
            obj = objA;
            n8Var = vgVar;
            function2 = vVar;
            viewGroup2 = viewGroup;
            str3 = str;
            str4 = str2;
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Function2<? super View, ? super sg, ? extends h1> function3 = k0Var.u;
            n8 n8Var2 = k0Var.t;
            aVarArr2 = k0Var.s;
            String str5 = k0Var.r;
            String str6 = k0Var.q;
            ViewGroup viewGroup3 = k0Var.p;
            w0 w0Var = k0Var.o;
            ResultKt.throwOnFailure(obj);
            function2 = function3;
            n8Var = n8Var2;
            this = w0Var;
            str4 = str5;
            str3 = str6;
            viewGroup2 = viewGroup3;
        }
        sg sgVar = (sg) obj;
        String strD = sgVar.d(viewGroup2);
        this.b.h(t1.f.a);
        g gVarA = this.c.a(viewGroup2, aVarArr2, this.a, sgVar, new a0(viewGroup2, sgVar.a()), function2, s2.a);
        gVarA.a = str3;
        Intrinsics.checkNotNullParameter(str4, "<set-?>");
        gVarA.b = str4;
        if (this.a.d()) {
            this.a.b(gVarA, strD, sgVar, n8Var, this.b);
        } else {
            this.b.h(t1.g.a);
            n8Var.a(gVarA, strD, sgVar.a());
        }
        return Unit.INSTANCE;
    }
}
