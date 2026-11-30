package com.braze.managers;

import com.braze.support.BrazeLogger;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public final class e extends SuspendLambda implements Function1 {
    public e(Continuation continuation) {
        super(1, continuation);
    }

    public static final String a(c cVar) {
        return "Removing banner from monitor list " + cVar.a();
    }

    public static final String b(c cVar) {
        return "Error checking banner visibility for " + cVar.a() + ".Removing banner from visibility monitoring.";
    }

    public final Continuation create(Continuation continuation) {
        return new e(continuation);
    }

    public final Object invoke(Object obj) {
        return new e((Continuation) obj).invokeSuspend(Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        ResultKt.throwOnFailure(obj);
        ReentrantLock reentrantLock = i.k;
        reentrantLock.lock();
        try {
            i.j = null;
            Iterator it = i.l.iterator();
            while (it.hasNext()) {
                final c cVar = (c) it.next();
                try {
                    if (!cVar.c) {
                        f fVar = i.h;
                        if (fVar.a(cVar)) {
                            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) fVar, (BrazeLogger.Priority) null, (Throwable) null, false, new Function0() { // from class: ff.x1
                                public final Object invoke() {
                                    return com.braze.managers.e.a(cVar);
                                }
                            }, 7, (Object) null);
                            it.remove();
                        }
                    }
                } catch (Exception e) {
                    BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) i.h, BrazeLogger.Priority.E, (Throwable) e, false, new Function0() { // from class: ff.y1
                        public final Object invoke() {
                            return com.braze.managers.e.b(cVar);
                        }
                    }, 4, (Object) null);
                    it.remove();
                }
            }
            ArrayList arrayList = i.l;
            if (arrayList == null || !arrayList.isEmpty()) {
                Iterator it2 = arrayList.iterator();
                while (it2.hasNext()) {
                    if (!((c) it2.next()).c) {
                        f fVar2 = i.h;
                        f.b();
                        break;
                    }
                }
            }
            Unit unit = Unit.INSTANCE;
            reentrantLock.unlock();
            return unit;
        } catch (Throwable th2) {
            reentrantLock.unlock();
            throw th2;
        }
    }
}
