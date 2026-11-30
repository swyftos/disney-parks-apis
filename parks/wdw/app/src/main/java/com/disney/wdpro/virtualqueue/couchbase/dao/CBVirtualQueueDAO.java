package com.disney.wdpro.virtualqueue.couchbase.dao;

import com.disney.wdpro.dash.couchbase.w;
import com.disney.wdpro.dash.g;
import com.disney.wdpro.virtualqueue.couchbase.VirtualQueueRepository;
import com.disney.wdpro.virtualqueue.couchbase.dto.QueueDocumentDeserializer;
import com.disney.wdpro.virtualqueue.couchbase.dto.VirtualQueueDocument;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes30.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0019\u0010\t\u001a\u0004\u0018\u00010\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\nR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u000b¨\u0006\f"}, d2 = {"Lcom/disney/wdpro/virtualqueue/couchbase/dao/CBVirtualQueueDAO;", "Lcom/disney/wdpro/virtualqueue/couchbase/VirtualQueueRepository;", "Lcom/disney/wdpro/dash/couchbase/w;", "database", "<init>", "(Lcom/disney/wdpro/dash/couchbase/w;)V", "", TtmlNode.ATTR_ID, "Lcom/disney/wdpro/virtualqueue/couchbase/dto/VirtualQueueDocument;", "getQueueInfo", "(Ljava/lang/String;)Lcom/disney/wdpro/virtualqueue/couchbase/dto/VirtualQueueDocument;", "Lcom/disney/wdpro/dash/couchbase/w;", "virtual-queue-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class CBVirtualQueueDAO implements VirtualQueueRepository {
    public static final int $stable = 8;

    @NotNull
    private final w database;

    public CBVirtualQueueDAO(@NotNull w wVar) {
        Intrinsics.checkNotNullParameter(wVar, "database");
        this.database = wVar;
    }

    @Override // com.disney.wdpro.virtualqueue.couchbase.VirtualQueueRepository
    @Nullable
    public VirtualQueueDocument getQueueInfo(@NotNull String id) {
        Intrinsics.checkNotNullParameter(id, TtmlNode.ATTR_ID);
        g document = this.database.getDocument(id, VirtualQueueDocument.class, new QueueDocumentDeserializer());
        Intrinsics.checkNotNullExpressionValue(document, "getDocument(...)");
        if (document.size() > 0) {
            return (VirtualQueueDocument) document.get(0);
        }
        return null;
    }
}
