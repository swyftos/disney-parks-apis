package com.disney.wdpro.facilityui.util;

import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes35.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0017\u0018\u0000*\u0004\b\u0000\u0010\u00012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00030\u0002B\u0015\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0014¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\n\u001a\u00020\u0007H\u0014¢\u0006\u0004\b\n\u0010\tR\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\u000bR \u0010\r\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00030\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000e¨\u0006\u000f"}, d2 = {"Lcom/disney/wdpro/facilityui/util/g0;", "E", "Landroidx/lifecycle/m0;", "Lcom/disney/wdpro/dash/g;", "resultList", "<init>", "(Lcom/disney/wdpro/dash/g;)V", "", "onActive", "()V", "onInactive", "Lcom/disney/wdpro/dash/g;", "Lcom/disney/wdpro/dash/a;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "Lcom/disney/wdpro/dash/a;", "facility-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public class g0<E> extends androidx.lifecycle.m0<com.disney.wdpro.dash.g<E>> {

    @NotNull
    private final com.disney.wdpro.dash.a<com.disney.wdpro.dash.g<E>> listener;

    @NotNull
    private final com.disney.wdpro.dash.g<E> resultList;

    public g0(@NotNull com.disney.wdpro.dash.g<E> gVar) {
        Intrinsics.checkNotNullParameter(gVar, "resultList");
        this.resultList = gVar;
        this.listener = new com.disney.wdpro.dash.a() { // from class: com.disney.wdpro.facilityui.util.f0
            public final void a(Object obj) {
                g0.b(this.a, (com.disney.wdpro.dash.g) obj);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void b(g0 g0Var, com.disney.wdpro.dash.g gVar) {
        g0Var.postValue(gVar);
    }

    protected void onActive() {
        super.onActive();
        this.resultList.q1(this.listener);
    }

    protected void onInactive() {
        this.resultList.j0(this.listener);
        super.onInactive();
    }
}
