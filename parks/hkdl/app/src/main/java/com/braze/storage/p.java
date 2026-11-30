package com.braze.storage;

import com.braze.support.BrazeLogger;
import java.util.Map;
import java.util.Set;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Reflection;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public final class p extends SuspendLambda implements Function2 {
    public /* synthetic */ Object a;
    public final /* synthetic */ Set b;
    public final /* synthetic */ Map c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p(Set set, Map map, Continuation continuation) {
        super(2, continuation);
        this.b = set;
        this.c = map;
    }

    public static final String a(String str) {
        return "Removing key: " + str + " from DataStore.";
    }

    public static final String b(String str, Object obj) {
        return "Unsupported value type for key '" + str + "': " + Reflection.getOrCreateKotlinClass(obj.getClass()).getSimpleName();
    }

    public final Continuation create(Object obj, Continuation continuation) {
        p pVar = new p(this.b, this.c, continuation);
        pVar.a = obj;
        return pVar;
    }

    public final Object invoke(Object obj, Object obj2) {
        return create((g5.c) obj, (Continuation) obj2).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final Object invokeSuspend(Object obj) throws NoWhenBranchMatchedException {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        ResultKt.throwOnFailure(obj);
        g5.c cVar = (g5.c) this.a;
        for (final String str : this.b) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, DataStoreProvider.INSTANCE.getTAG(), BrazeLogger.Priority.V, (Throwable) null, false, new Function0() { // from class: vf.m3
                public final Object invoke() {
                    return com.braze.storage.p.a(str);
                }
            }, 12, (Object) null);
            cVar.j(g5.i.g(str));
            cVar.j(g5.i.e(str));
            cVar.j(g5.i.f(str));
            cVar.j(g5.i.d(str));
            cVar.j(g5.i.c(str));
            cVar.j(g5.i.a(str));
        }
        for (Map.Entry entry : this.c.entrySet()) {
            final String str2 = (String) entry.getKey();
            final Object value = entry.getValue();
            BrazeLogger brazeLogger = BrazeLogger.INSTANCE;
            DataStoreProvider.Companion companion = DataStoreProvider.INSTANCE;
            BrazeLogger.brazelog$default(brazeLogger, companion.getTAG(), BrazeLogger.Priority.V, (Throwable) null, false, new Function0() { // from class: vf.n3
                public final Object invoke() {
                    return com.braze.storage.p.a(str2, value);
                }
            }, 12, (Object) null);
            if (value instanceof String) {
                cVar.k(g5.i.g(str2), value);
            } else if (value instanceof Integer) {
                cVar.k(g5.i.e(str2), value);
            } else if (value instanceof Long) {
                cVar.k(g5.i.f(str2), value);
            } else if (value instanceof Float) {
                cVar.k(g5.i.d(str2), value);
            } else if (value instanceof Double) {
                cVar.k(g5.i.c(str2), value);
            } else if (value instanceof Boolean) {
                cVar.k(g5.i.a(str2), value);
            } else {
                BrazeLogger.brazelog$default(brazeLogger, companion.getTAG(), BrazeLogger.Priority.E, (Throwable) null, false, new Function0() { // from class: vf.o3
                    public final Object invoke() {
                        return com.braze.storage.p.b(str2, value);
                    }
                }, 12, (Object) null);
            }
        }
        return Unit.INSTANCE;
    }

    public static final String a(String str, Object obj) {
        return "Adding/updating key: " + str + " with value: " + obj + " in DataStore.";
    }
}
