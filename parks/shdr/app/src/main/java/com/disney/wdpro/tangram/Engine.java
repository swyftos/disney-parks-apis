package com.disney.wdpro.tangram;

import android.view.View;
import com.disney.wdpro.tangram.core.service.ServiceManager;
import com.disney.wdpro.tangram.dataparser.concrete.Card;
import com.disney.wdpro.tangram.structure.BaseCell;
import java.util.List;
import kotlin.Metadata;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\b\u0010\u0002\u001a\u00020\u0003H&J\u0018\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\bH&J,\u0010\n\u001a\u00020\u00032\b\u0010\u000b\u001a\u0004\u0018\u00010\b2\u0018\u0010\f\u001a\u0014\u0012\u000e\u0012\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010\u000f0\u000e\u0018\u00010\rH&J\u0012\u0010\u0010\u001a\u00020\u00032\b\u0010\u0011\u001a\u0004\u0018\u00010\bH&J\u001a\u0010\u0010\u001a\u00020\u00032\u0010\u0010\u0012\u001a\f\u0012\u0006\b\u0001\u0012\u00020\u000f\u0018\u00010\u000eH&J\u001a\u0010\u0013\u001a\u00020\u00032\u0010\u0010\u0012\u001a\f\u0012\u0006\b\u0001\u0012\u00020\u000f\u0018\u00010\u000eH&J\u0012\u0010\u0013\u001a\u00020\u00032\b\u0010\u0011\u001a\u0004\u0018\u00010\bH&¨\u0006\u0014"}, d2 = {"Lcom/disney/wdpro/tangram/Engine;", "Lcom/disney/wdpro/tangram/core/service/ServiceManager;", "refresh", "", "layoutUpdate", "", "replaceCard", "oldCard", "Lcom/disney/wdpro/tangram/dataparser/concrete/Card;", "newCard", "replaceCells", "parent", "cells", "", "Lcom/disney/wdpro/tangram/structure/BaseCell;", "Landroid/view/View;", "scrollToPosition", "card", "cell", "topPosition", "tangram_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public interface Engine extends ServiceManager {
    void refresh();

    void refresh(boolean layoutUpdate);

    void replaceCard(Card oldCard, Card newCard);

    void replaceCells(Card parent, List<? extends BaseCell<? extends View>> cells);

    void scrollToPosition(Card card);

    void scrollToPosition(BaseCell<? extends View> cell);

    void topPosition(Card card);

    void topPosition(BaseCell<? extends View> cell);
}
