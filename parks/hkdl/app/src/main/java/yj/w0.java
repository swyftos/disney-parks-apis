package yj;

import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.LinearLayoutManager;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public final class w0 {
    public final y9 a;
    public final ln0.d0<t1> b;
    public final j2 c;
    public final gg d;

    public w0(y9 y9Var, ln0.d0<t1> d0Var, j2 j2Var, gg ggVar) {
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
    public final Object a(ViewGroup viewGroup, String str, String str2, ci.a[] aVarArr, vg vgVar, v vVar, ContinuationImpl continuationImpl) {
        k0 k0Var;
        ci.a[] aVarArr2;
        n8 n8Var;
        Function2<? super View, ? super sg, ? extends h1> function2;
        ViewGroup viewGroup2;
        String str3;
        String str4;
        if (continuationImpl instanceof k0) {
            k0Var = (k0) continuationImpl;
            int i = k0Var.s;
            if ((i & LinearLayoutManager.INVALID_OFFSET) != 0) {
                k0Var.s = i - LinearLayoutManager.INVALID_OFFSET;
            } else {
                k0Var = new k0(this, continuationImpl);
            }
        } else {
            k0Var = new k0(this, continuationImpl);
        }
        Object obj = k0Var.q;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = k0Var.s;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            rh rhVar = new rh(new tk(), this.d.a);
            k0Var.j = this;
            k0Var.k = viewGroup;
            k0Var.l = str;
            k0Var.m = str2;
            k0Var.n = aVarArr;
            k0Var.o = vgVar;
            k0Var.p = vVar;
            k0Var.s = 1;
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
            Function2<? super View, ? super sg, ? extends h1> function3 = k0Var.p;
            n8 n8Var2 = k0Var.o;
            aVarArr2 = k0Var.n;
            String str5 = k0Var.m;
            String str6 = k0Var.l;
            ViewGroup viewGroup3 = k0Var.k;
            w0 w0Var = k0Var.j;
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
        g gVarB = this.c.b(viewGroup2, aVarArr2, this.a, sgVar, new a0(viewGroup2, sgVar.a()), function2, s2.a);
        gVarB.a = str3;
        Intrinsics.checkNotNullParameter(str4, "<set-?>");
        gVarB.b = str4;
        if (this.a.d()) {
            this.a.c(gVarB, strD, sgVar, n8Var, this.b);
        } else {
            this.b.h(t1.g.a);
            n8Var.a(gVarB, strD, sgVar.a());
        }
        return Unit.INSTANCE;
    }
}
