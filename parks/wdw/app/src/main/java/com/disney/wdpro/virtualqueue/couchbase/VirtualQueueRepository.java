package com.disney.wdpro.virtualqueue.couchbase;

import com.disney.wdpro.virtualqueue.couchbase.dto.VirtualQueueDocument;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes30.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\bf\u0018\u00002\u00020\u0001J\u0012\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&¨\u0006\u0006À\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/virtualqueue/couchbase/VirtualQueueRepository;", "", "getQueueInfo", "Lcom/disney/wdpro/virtualqueue/couchbase/dto/VirtualQueueDocument;", TtmlNode.ATTR_ID, "", "virtual-queue-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface VirtualQueueRepository {
    @Nullable
    VirtualQueueDocument getQueueInfo(@NotNull String id);
}
