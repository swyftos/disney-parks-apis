package com.disney.wdpro.park.dashboard;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes21.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u0000*\u0004\b\u0000\u0010\u00012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00030\u0002B\u0015\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0014¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\bH\u0014¢\u0006\u0004\b\u000b\u0010\nR\u001a\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\fR \u0010\u000f\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u000e0\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, d2 = {"Lcom/disney/wdpro/park/dashboard/d;", "E", "Landroidx/lifecycle/m0;", "", "Lcom/disney/wdpro/dash/couchbase/g;", "cbResultList", "<init>", "(Lcom/disney/wdpro/dash/couchbase/g;)V", "", "onActive", "()V", "onInactive", "Lcom/disney/wdpro/dash/couchbase/g;", "Lcom/disney/wdpro/dash/a;", "Lcom/disney/wdpro/dash/g;", "listener", "Lcom/disney/wdpro/dash/a;", "park-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class d<E> extends androidx.lifecycle.m0<List<? extends E>> {
    public static final int $stable = 8;

    @NotNull
    private final com.disney.wdpro.dash.couchbase.g<E> cbResultList;

    @NotNull
    private final com.disney.wdpro.dash.a<com.disney.wdpro.dash.g<E>> listener;

    public d(@NotNull com.disney.wdpro.dash.couchbase.g<E> gVar) {
        Intrinsics.checkNotNullParameter(gVar, "cbResultList");
        this.cbResultList = gVar;
        this.listener = new com.disney.wdpro.dash.a() { // from class: com.disney.wdpro.park.dashboard.c
            public final void a(Object obj) {
                d.b(this.a, (com.disney.wdpro.dash.g) obj);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void b(d dVar, com.disney.wdpro.dash.g gVar) {
        dVar.postValue(gVar);
    }

    protected void onActive() {
        super.onActive();
        this.cbResultList.q1(this.listener);
    }

    protected void onInactive() {
        this.cbResultList.j0(this.listener);
        super.onInactive();
    }
}
