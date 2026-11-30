package com.disney.wdpro.park.fragments;

import com.disney.wdpro.park.model.About;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes21.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0019\u0010\u000b\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\t0\b¢\u0006\u0004\b\u000b\u0010\fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\r\u001a\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0010¨\u0006\u0011"}, d2 = {"Lcom/disney/wdpro/park/fragments/f;", "Landroidx/lifecycle/r1;", "Lcom/disney/wdpro/dash/couchbase/w;", "database", "Lcom/disney/wdpro/dash/couchbase/i;", "channel", "<init>", "(Lcom/disney/wdpro/dash/couchbase/w;Lcom/disney/wdpro/dash/couchbase/i;)V", "Landroidx/lifecycle/m0;", "Lcom/disney/wdpro/dash/g;", "Lcom/disney/wdpro/park/model/About;", "r", "()Landroidx/lifecycle/m0;", "Lcom/disney/wdpro/dash/couchbase/w;", "getDatabase", "()Lcom/disney/wdpro/dash/couchbase/w;", "Lcom/disney/wdpro/dash/couchbase/i;", "park-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class f extends androidx.lifecycle.r1 {
    public static final int $stable = 8;

    @NotNull
    private final com.disney.wdpro.dash.couchbase.i channel;

    @NotNull
    private final com.disney.wdpro.dash.couchbase.w database;

    public f(@NotNull com.disney.wdpro.dash.couchbase.w wVar, @NotNull com.disney.wdpro.dash.couchbase.i iVar) {
        Intrinsics.checkNotNullParameter(wVar, "database");
        Intrinsics.checkNotNullParameter(iVar, "channel");
        this.database = wVar;
        this.channel = iVar;
    }

    @NotNull
    public final androidx.lifecycle.m0<com.disney.wdpro.dash.g<About>> r() {
        return com.disney.wdpro.facilityui.util.h0.a(com.disney.wdpro.dash.couchbase.w.a(this.database, this.channel));
    }
}
