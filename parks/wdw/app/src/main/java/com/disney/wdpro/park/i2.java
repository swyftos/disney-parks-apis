package com.disney.wdpro.park;

import android.content.Context;
import android.net.Uri;
import com.disney.wdpro.aligator.IntentNavigationEntry;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes22.dex */
public final class i2 implements jm0.e<Function1<Uri, IntentNavigationEntry>> {
    private final jm0.j<Context> contextProvider;
    private final n1 module;

    private i2(n1 n1Var, jm0.j<Context> jVar) {
        this.module = n1Var;
        this.contextProvider = jVar;
    }

    public static i2 a(n1 n1Var, jm0.j<Context> jVar) {
        return new i2(n1Var, jVar);
    }

    public static Function1<Uri, IntentNavigationEntry> c(n1 n1Var, Context context) {
        return (Function1) jm0.i.e(n1Var.T(context));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public Function1<Uri, IntentNavigationEntry> get() {
        return c(this.module, (Context) this.contextProvider.get());
    }
}
