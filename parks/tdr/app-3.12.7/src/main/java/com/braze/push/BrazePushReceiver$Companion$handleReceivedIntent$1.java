package com.braze.push;

import Ca.e;
import Ka.p;
import Xa.L;
import android.content.Context;
import android.content.Intent;
import p144kotlin.Metadata;
import p144kotlin.coroutines.jvm.internal.f;
import p144kotlin.coroutines.jvm.internal.l;
import p144kotlin.jvm.internal.C4448t;
import p337za.G;
import p337za.s;

/* JADX INFO: compiled from: BrazePushReceiver.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
@f(c = "com.braze.push.BrazePushReceiver$Companion$handleReceivedIntent$1", f = "BrazePushReceiver.kt", l = {}, m = "invokeSuspend")
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"LXa/L;", "Lza/G;", "<anonymous>", "(LXa/L;)V"}, k = 3, mv = {2, 0, 0})
final class BrazePushReceiver$Companion$handleReceivedIntent$1 extends l implements p<L, e<? super G>, Object> {
    final /* synthetic */ Context $context;
    final /* synthetic */ Intent $intent;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    BrazePushReceiver$Companion$handleReceivedIntent$1(Context context, Intent intent, e<? super BrazePushReceiver$Companion$handleReceivedIntent$1> eVar) {
        super(2, eVar);
        this.$context = context;
        this.$intent = intent;
    }

    @Override // p144kotlin.coroutines.jvm.internal.a
    public final e<G> create(Object obj, e<?> eVar) {
        return new BrazePushReceiver$Companion$handleReceivedIntent$1(this.$context, this.$intent, eVar);
    }

    @Override // Ka.p
    public final Object invoke(L l10, e<? super G> eVar) {
        return ((BrazePushReceiver$Companion$handleReceivedIntent$1) create(l10, eVar)).invokeSuspend(G.f62060a);
    }

    @Override // p144kotlin.coroutines.jvm.internal.a
    public final Object invokeSuspend(Object obj) {
        Da.b.f();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        s.b(obj);
        BrazePushReceiver.Companion companion = BrazePushReceiver.INSTANCE;
        Context applicationContext = this.$context.getApplicationContext();
        C4448t.e(applicationContext, "getApplicationContext(...)");
        companion.handlePush(applicationContext, this.$intent);
        return G.f62060a;
    }
}
