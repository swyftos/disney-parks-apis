package com.disney.wdpro.support.dashboard;

import com.google.android.exoplayer2.text.ttml.TtmlNode;
import kotlin.Metadata;

/* JADX INFO: compiled from: CardsWriter.kt */
/* JADX INFO: loaded from: aulani-dex\classes5.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H'J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0006H'J\u0010\u0010\u0007\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\tH'¨\u0006\n"}, d2 = {"Lcom/disney/wdpro/support/dashboard/CardsWriter;", "", "delete", "", TtmlNode.ATTR_ID, "Lcom/disney/wdpro/support/dashboard/CardItem$Module;", "", "upsert", "item", "Lcom/disney/wdpro/support/dashboard/CardItem;", "disney-support-lib_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public interface CardsWriter {
    void delete(CardItem.Module id);

    void delete(String id);

    void upsert(CardItem item);
}
