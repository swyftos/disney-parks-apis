package com.disney.wdpro.dash.couchbase;

import com.couchbase.lite.ListenerToken;
import com.couchbase.lite.Query;
import com.couchbase.lite.QueryChange;
import com.couchbase.lite.QueryChangeListener;
import com.couchbase.lite.ResultSet;
import com.couchbase.lite.internal.CouchbaseLiteInternal;
import com.couchbase.lite.internal.core.C4Constants;
import com.disney.wdpro.dash.ChangeListener;
import com.disney.wdpro.dash.Result;
import com.disney.wdpro.dlog.DLog;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: CBResultList.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u00022\b\u0012\u0004\u0012\u00028\u00000\u0003B?\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0010\b\u0002\u0010\u0007\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u0006\u0012\u0010\b\u0002\u0010\t\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\b\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J#\u0010\u0013\u001a\u00020\u000e2\u0012\u0010\u0012\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00030\u0011H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u001d\u0010\u0017\u001a\u00020\u000e2\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00028\u00000\u0015H\u0014¢\u0006\u0004\b\u0017\u0010\u0018R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0019R&\u0010\u001a\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00030\u00110\u00158\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR\u0018\u0010\u001d\u001a\u0004\u0018\u00010\u001c8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001d\u0010\u001e¨\u0006\u001f"}, d2 = {"Lcom/disney/wdpro/dash/couchbase/CBResultList;", "E", "Lcom/disney/wdpro/dash/couchbase/CBList;", "Lcom/disney/wdpro/dash/Result;", "Lcom/couchbase/lite/Query;", "query", "Ljava/lang/Class;", "clazz", "Lcom/disney/wdpro/dash/couchbase/DocumentDeserializer;", "deserializer", "", "ttl", "<init>", "(Lcom/couchbase/lite/Query;Ljava/lang/Class;Lcom/disney/wdpro/dash/couchbase/DocumentDeserializer;Ljava/lang/Long;)V", "", "init", "()V", "Lcom/disney/wdpro/dash/ChangeListener;", "listener", "addChangeListener", "(Lcom/disney/wdpro/dash/ChangeListener;)V", "", "elements", "setElements", "(Ljava/util/List;)V", "Lcom/couchbase/lite/Query;", "listeners", "Ljava/util/List;", "Lcom/couchbase/lite/ListenerToken;", "listenerToken", "Lcom/couchbase/lite/ListenerToken;", "dash-android_release"}, k = 1, mv = {1, 8, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
@SourceDebugExtension({"SMAP\nCBResultList.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CBResultList.kt\ncom/disney/wdpro/dash/couchbase/CBResultList\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,80:1\n1855#2,2:81\n1#3:83\n*S KotlinDebug\n*F\n+ 1 CBResultList.kt\ncom/disney/wdpro/dash/couchbase/CBResultList\n*L\n67#1:81,2\n*E\n"})
public final class CBResultList<E> extends CBList<E> implements Result<E> {
    private ListenerToken listenerToken;
    private final List<ChangeListener<Result<E>>> listeners;
    private final Query query;

    public /* synthetic */ CBResultList(Query query, Class cls, DocumentDeserializer documentDeserializer, Long l, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(query, (i & 2) != 0 ? null : cls, (i & 4) != 0 ? null : documentDeserializer, (i & 8) != 0 ? null : l);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CBResultList(Query query, Class<E> cls, DocumentDeserializer<E> documentDeserializer, Long l) {
        super(query, cls, documentDeserializer, l);
        Intrinsics.checkNotNullParameter(query, "query");
        this.query = query;
        this.listeners = new ArrayList();
    }

    private final void init() {
        this.listenerToken = this.query.addChangeListener(CouchbaseLiteInternal.getExecutionService().getConcurrentExecutor(), new QueryChangeListener() { // from class: com.disney.wdpro.dash.couchbase.CBResultList$$ExternalSyntheticLambda0
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // com.couchbase.lite.QueryChangeListener, com.couchbase.lite.ChangeListener
            public final void changed(QueryChange queryChange) {
                CBResultList.init$lambda$0(this.f$0, queryChange);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void init$lambda$0(CBResultList cBResultList, QueryChange queryChange) {
        Intrinsics.checkNotNullParameter(cBResultList, "this$0");
        Intrinsics.checkNotNullParameter(queryChange, "it");
        if (queryChange.getError() != null) {
            DLog.e("Error in query change", queryChange.getError());
            return;
        }
        ResultSet results = queryChange.getResults();
        if (results != null) {
            cBResultList.setResultSet(results);
        }
    }

    @Override // com.disney.wdpro.dash.Result
    public synchronized void addChangeListener(ChangeListener<Result<E>> listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.listeners.add(listener);
        if (this.listenerToken == null) {
            init();
        }
    }

    @Override // com.disney.wdpro.dash.couchbase.CBList
    protected void setElements(List<E> elements) {
        Intrinsics.checkNotNullParameter(elements, "elements");
        super.setElements(elements);
        Iterator<T> it = this.listeners.iterator();
        while (it.hasNext()) {
            ((ChangeListener) it.next()).onChange(this);
        }
    }
}
