package com.disney.wdpro.dlr.di;

import com.disney.wdpro.dlr.settings.DLREnvironment;
import com.disney.wdpro.service.model.dining.BookingEnvironment;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
public final class d4 implements tk0.e<BookingEnvironment> {
    private final tk0.j<DLREnvironment> dlrEnvironmentProvider;
    private final a4 module;

    private d4(a4 a4Var, tk0.j<DLREnvironment> jVar) {
        this.module = a4Var;
        this.dlrEnvironmentProvider = jVar;
    }

    public static d4 a(a4 a4Var, tk0.j<DLREnvironment> jVar) {
        return new d4(a4Var, jVar);
    }

    public static BookingEnvironment c(a4 a4Var, DLREnvironment dLREnvironment) {
        return (BookingEnvironment) tk0.i.e(a4Var.d(dLREnvironment));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public BookingEnvironment get() {
        return c(this.module, (DLREnvironment) this.dlrEnvironmentProvider.get());
    }
}
