package com.braze.managers;

import android.content.Context;
import android.view.View;
import com.braze.Braze;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public final class d extends SuspendLambda implements Function2 {
    public final /* synthetic */ View a;
    public final /* synthetic */ String b;
    public final /* synthetic */ c c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(View view, String str, c cVar, Continuation continuation) {
        super(2, continuation);
        this.a = view;
        this.b = str;
        this.c = cVar;
    }

    public final Continuation create(Object obj, Continuation continuation) {
        return new d(this.a, this.b, this.c, continuation);
    }

    public final Object invoke(Object obj, Object obj2) {
        return create((kotlinx.coroutines.p0) obj, (Continuation) obj2).invokeSuspend(Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        ResultKt.throwOnFailure(obj);
        Braze.Companion companion = Braze.INSTANCE;
        Context context = this.a.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        companion.getInstance(context).logBannerImpression(this.b);
        ReentrantLock reentrantLock = i.k;
        c cVar = this.c;
        reentrantLock.lock();
        try {
            cVar.c = true;
            return Unit.INSTANCE;
        } finally {
            reentrantLock.unlock();
        }
    }
}
