package com.disney.wdpro.dash.couchbase;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlinx.coroutines.flow.StateFlow;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import zm0.s0;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u0000 \u00152\u00020\u0001:\u0001\u0016B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\t\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\t\u0010\bR\u001c\u0010\u000b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\fR\u001f\u0010\u000e\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040\r8\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011R\u001c\u0010\u0012\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\fR\u001f\u0010\u0013\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040\r8\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u000f\u001a\u0004\b\u0014\u0010\u0011¨\u0006\u0017"}, d2 = {"Lcom/disney/wdpro/dash/couchbase/y;", "", "<init>", "()V", "Lcom/disney/wdpro/dash/couchbase/w;", "database", "", "e", "(Lcom/disney/wdpro/dash/couchbase/w;)V", "d", "Lzm0/d0;", "_publicDatabase", "Lzm0/d0;", "Lkotlinx/coroutines/flow/StateFlow;", "publicDatabase", "Lkotlinx/coroutines/flow/StateFlow;", "c", "()Lkotlinx/coroutines/flow/StateFlow;", "_privateDatabase", "privateDatabase", "b", "Companion", "a", "dash-android_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class y {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    private static final y shared = new y();

    @NotNull
    private final zm0.d0<w> _privateDatabase;

    @NotNull
    private final zm0.d0<w> _publicDatabase;

    @NotNull
    private final StateFlow<w> privateDatabase;

    @NotNull
    private final StateFlow<w> publicDatabase;

    /* JADX INFO: renamed from: com.disney.wdpro.dash.couchbase.y$a, reason: from kotlin metadata */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R \u0010\u0005\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0005\u0010\u0006\u0012\u0004\b\t\u0010\u0003\u001a\u0004\b\u0007\u0010\b¨\u0006\n"}, d2 = {"Lcom/disney/wdpro/dash/couchbase/y$a;", "", "<init>", "()V", "Lcom/disney/wdpro/dash/couchbase/y;", "shared", "Lcom/disney/wdpro/dash/couchbase/y;", "a", "()Lcom/disney/wdpro/dash/couchbase/y;", "getShared$annotations", "dash-android_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final y a() {
            return y.shared;
        }

        private Companion() {
        }
    }

    private y() {
        zm0.d0<w> d0VarA = s0.a(null);
        this._publicDatabase = d0VarA;
        this.publicDatabase = zm0.k.c(d0VarA);
        zm0.d0<w> d0VarA2 = s0.a(null);
        this._privateDatabase = d0VarA2;
        this.privateDatabase = zm0.k.c(d0VarA2);
    }

    @NotNull
    public final StateFlow<w> b() {
        return this.privateDatabase;
    }

    @NotNull
    public final StateFlow<w> c() {
        return this.publicDatabase;
    }

    public final void d(@Nullable w database) {
        this._privateDatabase.setValue(database);
    }

    public final void e(@Nullable w database) {
        this._publicDatabase.setValue(database);
    }
}
