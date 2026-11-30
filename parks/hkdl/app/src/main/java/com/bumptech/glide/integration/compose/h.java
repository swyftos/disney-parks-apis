package com.bumptech.glide.integration.compose;

import androidx.compose.ui.graphics.j0;
import e2.k;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function5;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\bf\u0018\u00002\u00020\u0001:\u0001\u0005J!\u0010\u0005\u001a\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H¦@ø\u0001\u0000¢\u0006\u0004\b\u0005\u0010\u0006J\u0013\u0010\u0007\u001a\u00020\u0003H¦@ø\u0001\u0000¢\u0006\u0004\b\u0007\u0010\bRJ\u0010\u0013\u001a5\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\r\u0012\u0006\u0012\u0004\u0018\u00010\u000e\u0012\u0004\u0012\u00020\u0003\u0018\u00010\tj\u0004\u0018\u0001`\u000f¢\u0006\u0002\b\u00108&X¦\u0004ø\u0001\u0000¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u0012RF\u0010\u0015\u001a1\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\r\u0012\u0006\u0012\u0004\u0018\u00010\u000e\u0012\u0004\u0012\u00020\u00030\tj\u0002`\u000f¢\u0006\u0002\b\u00108&X¦\u0004ø\u0001\u0000¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u0012\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u0016"}, d2 = {"Lcom/bumptech/glide/integration/compose/h;", "", "Lkotlin/Function0;", "", "invalidate", "a", "(Lkotlin/jvm/functions/Function0;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", com.baidu.mapsdkplatform.comapi.d.a, "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lkotlin/Function5;", "Lg2/f;", "Li2/d;", "Le2/k;", "", "Landroidx/compose/ui/graphics/j0;", "Lcom/bumptech/glide/integration/compose/DrawPainter;", "Lkotlin/ExtensionFunctionType;", "c", "()Lkotlin/jvm/functions/Function5;", "drawPlaceholder", "b", "drawCurrent", "compose_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public interface h {

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lcom/bumptech/glide/integration/compose/h$a;", "", "Lcom/bumptech/glide/integration/compose/h;", "build", "()Lcom/bumptech/glide/integration/compose/h;", "compose_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public interface a {
        h build();
    }

    Object a(Function0<Unit> function0, Continuation<? super Unit> continuation);

    Function5<g2.f, i2.d, k, Float, j0, Unit> b();

    Function5<g2.f, i2.d, k, Float, j0, Unit> c();

    Object d(Continuation<? super Unit> continuation);
}
