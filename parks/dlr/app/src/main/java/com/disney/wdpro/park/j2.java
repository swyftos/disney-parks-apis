package com.disney.wdpro.park;

import android.content.Context;
import android.net.Uri;
import com.disney.wdpro.aligator.IntentNavigationEntry;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: dlr-dex\classes21.dex */
public final class j2 implements tk0.e<Function1<Uri, IntentNavigationEntry>> {
    private final tk0.j<Context> contextProvider;
    private final n1 module;

    private j2(n1 n1Var, tk0.j<Context> jVar) {
        this.module = n1Var;
        this.contextProvider = jVar;
    }

    public static j2 a(n1 n1Var, tk0.j<Context> jVar) {
        return new j2(n1Var, jVar);
    }

    public static Function1<Uri, IntentNavigationEntry> c(n1 n1Var, Context context) {
        return (Function1) tk0.i.e(n1Var.U(context));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public Function1<Uri, IntentNavigationEntry> get() {
        return c(this.module, (Context) this.contextProvider.get());
    }
}
