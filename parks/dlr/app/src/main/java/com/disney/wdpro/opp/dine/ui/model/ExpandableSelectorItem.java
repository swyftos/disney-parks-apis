package com.disney.wdpro.opp.dine.ui.model;

import com.disney.wdpro.opp.dine.common.OppStringUtils;
import java.util.List;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes15.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\b\u0010\u0004\u001a\u00020\u0003H&J\b\u0010\u0005\u001a\u00020\u0006H&J\u000e\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\bH&ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\nÀ\u0006\u0001"}, d2 = {"Lcom/disney/wdpro/opp/dine/ui/model/ExpandableSelectorItem;", OppStringUtils.EMPTY_STRING, "title", OppStringUtils.EMPTY_STRING, "currentSelection", "isExpanded", OppStringUtils.EMPTY_STRING, "items", OppStringUtils.EMPTY_STRING, "Lcom/disney/wdpro/opp/dine/ui/model/SelectorItemModel;", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface ExpandableSelectorItem {
    @NotNull
    String currentSelection();

    boolean isExpanded();

    @NotNull
    List<SelectorItemModel> items();

    @NotNull
    String title();
}
