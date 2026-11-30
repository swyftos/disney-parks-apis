package com.disney.wdpro.dash.couchbase;

import com.couchbase.lite.ListenerToken;
import com.couchbase.lite.Query;
import com.couchbase.lite.QueryChange;
import com.couchbase.lite.QueryChangeListener;
import com.couchbase.lite.ResultSet;
import com.couchbase.lite.internal.CouchbaseLiteInternal;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010!\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u00022\b\u0012\u0004\u0012\u00028\u00000\u0003B?\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0010\b\u0002\u0010\u0007\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u0006\u0012\u0010\b\u0002\u0010\t\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\b\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0011\u0010\u0010J#\u0010\u0014\u001a\u00020\u000e2\u0012\u0010\u0013\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00030\u0012H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J#\u0010\u0016\u001a\u00020\u000e2\u0012\u0010\u0013\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00030\u0012H\u0016¢\u0006\u0004\b\u0016\u0010\u0015J\u000f\u0010\u0017\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0017\u0010\u0010J\u001d\u0010\u001a\u001a\u00020\u000e2\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00028\u00000\u0018H\u0014¢\u0006\u0004\b\u001a\u0010\u001bJ\u000f\u0010\u001d\u001a\u00020\u001cH\u0016¢\u0006\u0004\b\u001d\u0010\u001eR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u001fR&\u0010 \u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00030\u00120\u00188\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010!R\u0018\u0010#\u001a\u0004\u0018\u00010\"8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b#\u0010$¨\u0006%"}, d2 = {"Lcom/disney/wdpro/dash/couchbase/g;", "E", "Lcom/disney/wdpro/dash/couchbase/c;", "Lcom/disney/wdpro/dash/g;", "Lcom/couchbase/lite/Query;", "query", "Ljava/lang/Class;", "clazz", "Lcom/disney/wdpro/dash/couchbase/b0;", "deserializer", "", "ttl", "<init>", "(Lcom/couchbase/lite/Query;Ljava/lang/Class;Lcom/disney/wdpro/dash/couchbase/b0;Ljava/lang/Long;)V", "", "r", "()V", "t", "Lcom/disney/wdpro/dash/a;", "listener", "q1", "(Lcom/disney/wdpro/dash/a;)V", "j0", "O1", "", "elements", "m", "(Ljava/util/List;)V", "", "z0", "()Z", "Lcom/couchbase/lite/Query;", "listeners", "Ljava/util/List;", "Lcom/couchbase/lite/ListenerToken;", "listenerToken", "Lcom/couchbase/lite/ListenerToken;", "dash-android_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nCBResultList.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CBResultList.kt\ncom/disney/wdpro/dash/couchbase/CBResultList\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,80:1\n1869#2,2:81\n1#3:83\n*S KotlinDebug\n*F\n+ 1 CBResultList.kt\ncom/disney/wdpro/dash/couchbase/CBResultList\n*L\n67#1:81,2\n*E\n"})
public final class g<E> extends c<E> implements com.disney.wdpro.dash.g<E> {

    @Nullable
    private ListenerToken listenerToken;

    @NotNull
    private final List<com.disney.wdpro.dash.a<com.disney.wdpro.dash.g<E>>> listeners;

    @NotNull
    private final Query query;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(@NotNull Query query, @Nullable Class<E> cls, @Nullable b0<E> b0Var, @Nullable Long l) {
        super(query, cls, b0Var, l);
        Intrinsics.checkNotNullParameter(query, "query");
        this.query = query;
        this.listeners = new ArrayList();
    }

    private final void r() {
        this.listenerToken = this.query.addChangeListener(CouchbaseLiteInternal.getExecutionService().getConcurrentExecutor(), new QueryChangeListener() { // from class: com.disney.wdpro.dash.couchbase.f
            public final void changed(QueryChange queryChange) {
                g.s(this.a, queryChange);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void s(g gVar, QueryChange queryChange) {
        Intrinsics.checkNotNullParameter(queryChange, "it");
        if (queryChange.getError() != null) {
            queryChange.getError();
            return;
        }
        ResultSet results = queryChange.getResults();
        if (results != null) {
            gVar.o(results);
        }
    }

    private final void t() {
        ListenerToken listenerToken = this.listenerToken;
        if (listenerToken != null) {
            listenerToken.remove();
            super.clear();
            this.listenerToken = null;
        }
    }

    @Override // com.disney.wdpro.dash.g
    public synchronized void O1() {
        this.listeners.clear();
        t();
    }

    @Override // com.disney.wdpro.dash.g
    public synchronized void j0(@NotNull com.disney.wdpro.dash.a<com.disney.wdpro.dash.g<E>> listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.listeners.remove(listener);
        if (this.listeners.isEmpty()) {
            t();
        }
    }

    @Override // com.disney.wdpro.dash.couchbase.c
    protected void m(@NotNull List<E> elements) {
        Intrinsics.checkNotNullParameter(elements, "elements");
        super.m(elements);
        Iterator<T> it = this.listeners.iterator();
        while (it.hasNext()) {
            ((com.disney.wdpro.dash.a) it.next()).a(this);
        }
    }

    @Override // com.disney.wdpro.dash.g
    public synchronized void q1(@NotNull com.disney.wdpro.dash.a<com.disney.wdpro.dash.g<E>> listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.listeners.add(listener);
        if (this.listenerToken == null) {
            r();
        }
    }

    @Override // com.disney.wdpro.dash.g
    public boolean z0() {
        return !getIsDataExpired();
    }

    public /* synthetic */ g(Query query, Class cls, b0 b0Var, Long l, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(query, (i & 2) != 0 ? null : cls, (i & 4) != 0 ? null : b0Var, (i & 8) != 0 ? null : l);
    }
}
