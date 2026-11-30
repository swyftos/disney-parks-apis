package com.disney.wdpro.dash.couchbase;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import zm0.h0;
import zm0.j0;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\b\u001a\u00020\u00072\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0016¢\u0006\u0004\b\b\u0010\tR \u0010\u000b\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00040\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\fR#\u0010\u000e\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00040\r8\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, d2 = {"Lcom/disney/wdpro/dash/couchbase/h;", "Lcom/disney/wdpro/dash/couchbase/n;", "<init>", "()V", "", "", "documentIds", "", "collectionChanged", "(Ljava/util/List;)V", "Lzm0/c0;", "_collectionChanges", "Lzm0/c0;", "Lzm0/h0;", "collectionChanges", "Lzm0/h0;", "a", "()Lzm0/h0;", "dash-android_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class h implements n {

    @NotNull
    private final zm0.c0<List<String>> _collectionChanges;

    @NotNull
    private final h0<List<String>> collectionChanges;

    public h() {
        zm0.c0<List<String>> c0VarA = j0.a(0, 10, ym0.a.DROP_OLDEST);
        this._collectionChanges = c0VarA;
        this.collectionChanges = zm0.k.b(c0VarA);
    }

    @NotNull
    public final h0<List<String>> a() {
        return this.collectionChanges;
    }

    @Override // com.disney.wdpro.dash.couchbase.n
    public void collectionChanged(@NotNull List<String> documentIds) {
        Intrinsics.checkNotNullParameter(documentIds, "documentIds");
        if (this._collectionChanges.h(documentIds)) {
            return;
        }
        new Exception("CollectionChangeManager buffer overflow: " + documentIds.size() + " docs in dropped batch");
    }
}
