package com.braze.managers;

import Xa.J;
import android.content.Context;
import android.view.View;
import com.braze.Braze;
import java.util.concurrent.locks.ReentrantLock;
import za.G;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class e extends kotlin.coroutines.jvm.internal.l implements Ka.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ View f14588a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f14589b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ d f14590c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(View view, String str, d dVar, Ca.e eVar) {
        super(2, eVar);
        this.f14588a = view;
        this.f14589b = str;
        this.f14590c = dVar;
    }

    public final Ca.e create(Object obj, Ca.e eVar) {
        return new e(this.f14588a, this.f14589b, this.f14590c, eVar);
    }

    public final Object invoke(Object obj, Object obj2) {
        return create((J) obj, (Ca.e) obj2).invokeSuspend(G.a);
    }

    public final Object invokeSuspend(Object obj) {
        Da.b.f();
        za.s.b(obj);
        Braze.Companion companion = Braze.INSTANCE;
        Context context = this.f14588a.getContext();
        kotlin.jvm.internal.t.e(context, "getContext(...)");
        companion.getInstance(context).logBannerImpression(this.f14589b);
        ReentrantLock reentrantLock = j.f14624k;
        d dVar = this.f14590c;
        reentrantLock.lock();
        try {
            dVar.f14581c = true;
            return G.a;
        } finally {
            reentrantLock.unlock();
        }
    }
}
