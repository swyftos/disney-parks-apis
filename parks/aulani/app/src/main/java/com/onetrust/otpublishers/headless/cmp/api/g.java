package com.onetrust.otpublishers.headless.cmp.api;

import com.onetrust.otpublishers.headless.Public.OTCallback;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.SupervisorKt;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
public final class g extends Lambda implements Function0<Unit> {
    public final /* synthetic */ a a;
    public final /* synthetic */ String b;
    public final /* synthetic */ OTCallback c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(a aVar, String str, OTCallback oTCallback) {
        super(0);
        this.a = aVar;
        this.b = str;
        this.c = oTCallback;
    }

    public final Object invoke() {
        Ref.BooleanRef booleanRef = new Ref.BooleanRef();
        booleanRef.element = true;
        BuildersKt.launch$default(CoroutineScopeKt.CoroutineScope(SupervisorKt.SupervisorJob$default((Job) null, 1, (Object) null).plus(Dispatchers.getIO())), Dispatchers.getDefault(), (CoroutineStart) null, new f(this.a, this.b, booleanRef, this.c, null), 2, (Object) null);
        return Unit.INSTANCE;
    }
}
