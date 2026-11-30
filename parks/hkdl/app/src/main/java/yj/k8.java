package yj;

import android.graphics.Bitmap;
import android.graphics.Rect;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
@DebugMetadata(c = "com.contentsquare.android.analytics.internal.features.clientmode.screencapture.screenrecorder.VerticalComposeLazyScreenRecorder$runRecorder$2$1", f = "VerticalComposeLazyScreenRecorder.kt", i = {}, l = {83}, m = "invokeSuspend", n = {}, s = {})
public final class k8 extends SuspendLambda implements Function2<kotlinx.coroutines.p0, Continuation<? super Unit>, Object> {
    public int j;
    public final /* synthetic */ r5 k;
    public final /* synthetic */ ViewGroup l;
    public final /* synthetic */ k7.a m;
    public final /* synthetic */ sg n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k8(r5 r5Var, ViewGroup viewGroup, k7.a aVar, sg sgVar, Continuation<? super k8> continuation) {
        super(2, continuation);
        this.k = r5Var;
        this.l = viewGroup;
        this.m = aVar;
        this.n = sgVar;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new k8(this.k, this.l, this.m, this.n, continuation);
    }

    public final Object invoke(Object obj, Object obj2) {
        return create((kotlinx.coroutines.p0) obj, (Continuation) obj2).invokeSuspend(Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object obj) {
        Integer num;
        Object objK;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.j;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            r5 r5Var = this.k;
            ViewGroup viewGroup = this.l;
            String strI = r5Var.i();
            k7.a aVar = this.m;
            sg sgVar = this.n;
            this.j = 1;
            Bitmap bitmapA = sgVar.a(viewGroup);
            if (aVar.d == 0) {
                v0 v0Var = r5Var.i;
                Rect rect = aVar.e;
                v0Var.getClass();
                Intrinsics.checkNotNullParameter(bitmapA, "screenshot");
                Intrinsics.checkNotNullParameter(rect, "scrollContainerRect");
                v0Var.a(bitmapA, new Rect(0, 0, bitmapA.getWidth(), rect.top));
                jj jjVar = r5Var.j;
                Rect rect2 = aVar.e;
                jjVar.getClass();
                Intrinsics.checkNotNullParameter(bitmapA, "screenshot");
                Intrinsics.checkNotNullParameter(rect2, "scrollContainerRect");
                Rect rect3 = new Rect(0, 0, bitmapA.getWidth(), rect2.top);
                jjVar.b(bitmapA, rect3);
                jjVar.b = rect3.height() + jjVar.b;
            }
            v0 v0Var2 = r5Var.i;
            Rect rect4 = aVar.g;
            v0Var2.getClass();
            Intrinsics.checkNotNullParameter(bitmapA, "screenshot");
            Intrinsics.checkNotNullParameter(rect4, "pageRect");
            v0Var2.a(bitmapA, new Rect(0, rect4.top, bitmapA.getWidth(), rect4.bottom));
            r5Var.j.c(bitmapA, aVar.g);
            jj jjVar2 = r5Var.j;
            jjVar2.getClass();
            Bitmap bitmap = jjVar2.a;
            Intrinsics.checkNotNull(bitmap);
            ni niVar = new ni(bitmap, jjVar2.c);
            int i2 = r5Var.j.d;
            List<si.e> list = aVar.f;
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(r5.m(r5.n((si.e) it.next(), niVar), 0, i2));
            }
            aj.c cVar = r5Var.n;
            StringBuilder sb = new StringBuilder("processed items: ");
            ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList, 10));
            Iterator it2 = arrayList.iterator();
            while (it2.hasNext()) {
                arrayList2.add(Boxing.boxInt(((si.e) it2.next()).getChildOrder()));
            }
            sb.append(arrayList2);
            cVar.f(sb.toString());
            r5Var.m.addAll(arrayList);
            Iterator<T> it3 = aVar.f.iterator();
            if (it3.hasNext()) {
                Integer numBoxInt = Boxing.boxInt(((si.e) it3.next()).getBounds().bottom);
                while (it3.hasNext()) {
                    Integer numBoxInt2 = Boxing.boxInt(((si.e) it3.next()).getBounds().bottom);
                    if (numBoxInt.compareTo(numBoxInt2) < 0) {
                        numBoxInt = numBoxInt2;
                    }
                }
                num = numBoxInt;
            } else {
                num = null;
            }
            if (num != null) {
                r5Var.j.a(num.intValue());
            }
            if (aVar.h) {
                v0 v0Var3 = r5Var.i;
                Rect rect5 = aVar.e;
                v0Var3.getClass();
                Intrinsics.checkNotNullParameter(bitmapA, "screenshot");
                Intrinsics.checkNotNullParameter(rect5, "scrollContainerRect");
                v0Var3.a(bitmapA, new Rect(0, rect5.bottom, bitmapA.getWidth(), bitmapA.getHeight()));
                objK = r5Var.k(strI, sgVar, this);
                if (objK != IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                    objK = Unit.INSTANCE;
                }
            } else {
                objK = Unit.INSTANCE;
            }
            if (objK == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return Unit.INSTANCE;
    }
}
