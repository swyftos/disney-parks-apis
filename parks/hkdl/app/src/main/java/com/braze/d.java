package com.braze;

import com.braze.managers.e1;
import com.braze.models.h;
import com.braze.storage.l;
import com.braze.support.BrazeLogger;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.p0;
import org.json.JSONObject;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public final class d extends SuspendLambda implements Function2 {
    public /* synthetic */ Object a;
    public final /* synthetic */ Braze b;
    public final /* synthetic */ JSONObject c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(Braze braze, JSONObject jSONObject, Continuation continuation) {
        super(2, continuation);
        this.b = braze;
        this.c = jSONObject;
    }

    public static final String a() {
        return "Content Cards are disabled. Not deserializing json. Returning null.";
    }

    public static final String b() {
        return "Cannot deserialize null content card json. Returning null.";
    }

    public final Continuation create(Object obj, Continuation continuation) {
        d dVar = new d(this.b, this.c, continuation);
        dVar.a = obj;
        return dVar;
    }

    public final Object invoke(Object obj, Object obj2) {
        return create((p0) obj, (Continuation) obj2).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final Object invokeSuspend(Object obj) throws NoWhenBranchMatchedException {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        ResultKt.throwOnFailure(obj);
        p0 p0Var = (p0) this.a;
        if (!((e1) this.b.getUdm$android_sdk_base_release()).n.D()) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) p0Var, BrazeLogger.Priority.W, (Throwable) null, false, new Function0() { // from class: we.y7
                public final Object invoke() {
                    return com.braze.d.a();
                }
            }, 6, (Object) null);
            return null;
        }
        if (this.c == null) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) p0Var, BrazeLogger.Priority.W, (Throwable) null, false, new Function0() { // from class: we.z7
                public final Object invoke() {
                    return com.braze.d.b();
                }
            }, 6, (Object) null);
            return null;
        }
        l lVar = ((e1) this.b.getUdm$android_sdk_base_release()).C;
        JSONObject jSONObject = this.c;
        lVar.getClass();
        Intrinsics.checkNotNullParameter(jSONObject, "cardJson");
        return h.a(jSONObject, lVar.b, lVar, lVar.j);
    }
}
