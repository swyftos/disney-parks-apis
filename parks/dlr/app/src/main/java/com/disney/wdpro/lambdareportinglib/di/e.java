package com.disney.wdpro.lambdareportinglib.di;

import android.content.Context;
import com.disney.wdpro.lambdareportinglib.repository.db.AnalyticsDatabase;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes4.dex */
public final class e implements tk0.e<AnalyticsDatabase> {
    private final j<Context> contextProvider;
    private final a module;

    private e(a aVar, j<Context> jVar) {
        this.module = aVar;
        this.contextProvider = jVar;
    }

    public static e a(a aVar, j<Context> jVar) {
        return new e(aVar, jVar);
    }

    public static AnalyticsDatabase c(a aVar, Context context) {
        return (AnalyticsDatabase) i.e(aVar.d(context));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public AnalyticsDatabase get() {
        return c(this.module, (Context) this.contextProvider.get());
    }
}
