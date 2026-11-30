package com.disney.wdpro.tangram;

import android.content.Context;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.tangram.config.model.BaseData;
import com.disney.wdpro.tangram.config.model.PageBean;
import com.disney.wdpro.tangram.config.model.SegmentBean;
import com.disney.wdpro.tangram.core.adapter.GroupBasicAdapter;
import com.disney.wdpro.tangram.core.service.PageDataManager;
import com.disney.wdpro.tangram.core.service.PageOwner;
import com.disney.wdpro.tangram.core.service.imp.PageOwnerImp;
import com.disney.wdpro.tangram.dataparser.DataParser;
import com.disney.wdpro.tangram.dataparser.IAdapterBuilder;
import com.disney.wdpro.tangram.dataparser.concrete.Card;
import com.disney.wdpro.tangram.structure.BaseCell;
import com.disney.wdpro.tangram.structure.card.CompositeCellCard;
import com.disney.wdpro.tangram.support.ClickEventsSupport;
import com.disney.wdpro.tangram.support.TrackEventsSupport;
import com.disney.wdpro.tangram.util.TangramUtils;
import com.disney.wdpro.tangram.vlayout.VirtualLayoutManager;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
@Metadata(d1 = {"\u0000x\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u0016\u0012\u0006\u0012\u0004\u0018\u00010\u0002\u0012\n\u0012\b\u0012\u0002\b\u0003\u0018\u00010\u00030\u00012\u00020\u0004BG\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u001a\u0010\u0007\u001a\u0016\u0012\u0006\u0012\u0004\u0018\u00010\u0002\u0012\n\u0012\b\u0012\u0002\b\u0003\u0018\u00010\u00030\b\u0012\u001a\u0010\t\u001a\u0016\u0012\u0006\u0012\u0004\u0018\u00010\u0002\u0012\n\u0012\b\u0012\u0002\b\u0003\u0018\u00010\u00030\n¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u00102\u0010\u0010\u0011\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0013\u0018\u00010\u0012H\u0016J\u001e\u0010\u000f\u001a\u00020\u00102\u000e\u0010\u0011\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00130\u00122\u0006\u0010\u0014\u001a\u00020\u0015J\u0010\u0010\u0016\u001a\u0004\u0018\u00010\u00172\u0006\u0010\u0014\u001a\u00020\u0015J\u000e\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u0014\u001a\u00020\u0015J\u0018\u0010\u001a\u001a\u00020\u00102\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u001b\u001a\u00020\u0017H\u0002J\u0018\u0010\u001c\u001a\u00020\u00102\u000e\u0010\u001d\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0012H\u0016J\u0010\u0010\u001e\u001a\u00020\u00102\u0006\u0010\u001f\u001a\u00020 H\u0016J\b\u0010!\u001a\u00020\u0010H\u0016J\u000e\u0010\"\u001a\u00020\u00102\u0006\u0010#\u001a\u00020$J\u000e\u0010%\u001a\u00020\u00102\u0006\u0010#\u001a\u00020&J\u0010\u0010'\u001a\u00020\u00102\u0006\u0010(\u001a\u00020\u0019H\u0016J\b\u0010'\u001a\u00020\u0010H\u0016J\u0018\u0010)\u001a\u00020\u00102\u0006\u0010*\u001a\u00020\u00022\u0006\u0010+\u001a\u00020\u0002H\u0016J,\u0010,\u001a\u00020\u00102\b\u0010-\u001a\u0004\u0018\u00010\u00022\u0018\u0010.\u001a\u0014\u0012\u000e\u0012\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010/0\u0003\u0018\u00010\u0012H\u0016J\u0012\u00100\u001a\u00020\u00102\b\u00101\u001a\u0004\u0018\u00010\u0002H\u0016J\u001a\u00100\u001a\u00020\u00102\u0010\u00102\u001a\f\u0012\u0006\b\u0001\u0012\u00020/\u0018\u00010\u0003H\u0016J\u0012\u00103\u001a\u00020\u00102\b\u00101\u001a\u0004\u0018\u00010\u0002H\u0016J\u001a\u00103\u001a\u00020\u00102\u0010\u00102\u001a\f\u0012\u0006\b\u0001\u0012\u00020/\u0018\u00010\u0003H\u0016J\b\u00104\u001a\u00020\u0010H\u0016J\u0012\u00105\u001a\u0004\u0018\u00010\u00022\b\u00106\u001a\u0004\u0018\u00010\u0015J\f\u00107\u001a\b\u0012\u0004\u0012\u0002080\u0012R\u0010\u0010\r\u001a\u0004\u0018\u00010\u000eX\u0082\u000e¢\u0006\u0002\n\u0000¨\u00069"}, d2 = {"Lcom/disney/wdpro/tangram/TangramEngine;", "Lcom/disney/wdpro/tangram/BaseTangramEngine;", "Lcom/disney/wdpro/tangram/dataparser/concrete/Card;", "Lcom/disney/wdpro/tangram/structure/BaseCell;", "Lcom/disney/wdpro/tangram/Engine;", "context", "Landroid/content/Context;", "dataParser", "Lcom/disney/wdpro/tangram/dataparser/DataParser;", "adapterBuilder", "Lcom/disney/wdpro/tangram/dataparser/IAdapterBuilder;", "<init>", "(Landroid/content/Context;Lcom/disney/wdpro/tangram/dataparser/DataParser;Lcom/disney/wdpro/tangram/dataparser/IAdapterBuilder;)V", "updateRunnable", "Ljava/lang/Runnable;", "setListDataAsync", "", "segmentBeanList", "", "Lcom/disney/wdpro/tangram/config/model/SegmentBean;", "pageCategory", "", "getCurrentPageBean", "Lcom/disney/wdpro/tangram/config/model/PageBean;", "refreshCurrentPage", "", "addHookCardForHomePageLegal", "currentPageBean", "setData", "data", "bindView", "recyclerView", "Landroidx/recyclerview/widget/RecyclerView;", "unbindView", "addClickSupport", "support", "Lcom/disney/wdpro/tangram/support/ClickEventsSupport;", "addTrackSupport", "Lcom/disney/wdpro/tangram/support/TrackEventsSupport;", "refresh", "layoutUpdate", "replaceCard", "oldCard", "newCard", "replaceCells", "parent", "cells", "Landroid/view/View;", "scrollToPosition", "card", "cell", "topPosition", "destroy", "findCardById", "id", "getSectionListWithCompositeCellCard", "Lcom/disney/wdpro/tangram/config/model/BaseData;", "tangram_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class TangramEngine extends BaseTangramEngine<Card, BaseCell<?>> implements Engine {
    private Runnable updateRunnable;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TangramEngine(Context context, DataParser<Card, BaseCell<?>> dataParser, IAdapterBuilder<Card, BaseCell<?>> adapterBuilder) {
        super(context, dataParser, adapterBuilder);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(dataParser, "dataParser");
        Intrinsics.checkNotNullParameter(adapterBuilder, "adapterBuilder");
        register(DataParser.class, dataParser);
    }

    private final void addHookCardForHomePageLegal(String pageCategory, PageBean currentPageBean) {
        if (Intrinsics.areEqual(TangramUtils.HOME_PAGE_CATEGORY, pageCategory)) {
            List<SegmentBean> segmentsList = currentPageBean.getSegmentsList();
            if (segmentsList != null) {
                Iterator<T> it = segmentsList.iterator();
                while (it.hasNext()) {
                    if (Intrinsics.areEqual(((SegmentBean) it.next()).getStyleId(), TangramUtils.HOME_PAGE_HOOK_LEGAL_STYLE_ID)) {
                        return;
                    }
                }
            }
            SegmentBean segmentBean = new SegmentBean(null, 1, null);
            segmentBean.setStyleId(TangramUtils.HOME_PAGE_HOOK_LEGAL_STYLE_ID);
            ArrayList arrayList = new ArrayList();
            List<SegmentBean> segmentsList2 = currentPageBean.getSegmentsList();
            if (segmentsList2 != null) {
                arrayList.addAll(segmentsList2);
            }
            arrayList.add(segmentBean);
            currentPageBean.setSegmentsList(arrayList);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void refresh$lambda$3(RecyclerView recyclerView, TangramEngine tangramEngine, boolean z) {
        if (recyclerView.isComputingLayout()) {
            return;
        }
        tangramEngine.getGroupBasicAdapter().notifyUpdate(z);
    }

    public final void addClickSupport(ClickEventsSupport support) {
        Intrinsics.checkNotNullParameter(support, "support");
        register(ClickEventsSupport.class, support);
    }

    public final void addTrackSupport(TrackEventsSupport support) {
        Intrinsics.checkNotNullParameter(support, "support");
        register(TrackEventsSupport.class, support);
    }

    @Override // com.disney.wdpro.tangram.BaseTangramEngine
    public void bindView(RecyclerView recyclerView) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.bindView(recyclerView);
    }

    @Override // com.disney.wdpro.tangram.BaseTangramEngine
    public void destroy() {
        RecyclerView contentView = getContentView();
        if (contentView != null) {
            contentView.removeCallbacks(this.updateRunnable);
        }
        super.destroy();
    }

    public final Card findCardById(String id) {
        GroupBasicAdapter<Card, BaseCell<?>> groupBasicAdapter = getGroupBasicAdapter();
        Intrinsics.checkNotNull(id);
        return groupBasicAdapter.getCardById(id);
    }

    public final PageBean getCurrentPageBean(String pageCategory) {
        Intrinsics.checkNotNullParameter(pageCategory, "pageCategory");
        PageDataManager pageDataManager = (PageDataManager) getService(PageDataManager.class);
        if (pageDataManager == null) {
            return null;
        }
        return pageDataManager.getPageBean(pageCategory);
    }

    public final List<BaseData> getSectionListWithCompositeCellCard() {
        RecyclerView contentView = getContentView();
        RecyclerView.Adapter adapter = contentView != null ? contentView.getAdapter() : null;
        Intrinsics.checkNotNull(adapter, "null cannot be cast to non-null type com.disney.wdpro.tangram.core.adapter.GroupBasicAdapter<*, *>");
        GroupBasicAdapter groupBasicAdapter = (GroupBasicAdapter) adapter;
        ArrayList arrayList = new ArrayList();
        int size = groupBasicAdapter.getGroups().size();
        for (int i = 0; i < size; i++) {
            if (i > 0) {
                Object obj = groupBasicAdapter.getGroups().get(i);
                Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.disney.wdpro.tangram.structure.card.CompositeCellCard");
                arrayList.add(((CompositeCellCard) obj).getBaseData());
            }
        }
        return arrayList;
    }

    @Override // com.disney.wdpro.tangram.Engine
    public void refresh() {
        refresh(true);
    }

    @Override // com.disney.wdpro.tangram.Engine
    public void refresh(final boolean layoutUpdate) {
        final RecyclerView contentView = getContentView();
        if (contentView == null) {
            return;
        }
        Runnable runnable = new Runnable() { // from class: com.disney.wdpro.tangram.TangramEngine$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                TangramEngine.refresh$lambda$3(contentView, this, layoutUpdate);
            }
        };
        this.updateRunnable = runnable;
        contentView.post(runnable);
        if (contentView.getScrollState() != 0) {
            contentView.stopScroll();
        }
    }

    public final boolean refreshCurrentPage(String pageCategory) {
        Intrinsics.checkNotNullParameter(pageCategory, "pageCategory");
        PageBean currentPageBean = getCurrentPageBean(pageCategory);
        if (currentPageBean == null) {
            return false;
        }
        List<SegmentBean> segmentsList = currentPageBean.getSegmentsList();
        List<SegmentBean> list = segmentsList;
        if (list == null || list.isEmpty()) {
            return false;
        }
        setListDataAsync(segmentsList, pageCategory);
        return true;
    }

    @Override // com.disney.wdpro.tangram.Engine
    public void replaceCard(Card oldCard, Card newCard) {
        Intrinsics.checkNotNullParameter(oldCard, "oldCard");
        Intrinsics.checkNotNullParameter(newCard, "newCard");
        int iFindCardIndexForCard = getGroupBasicAdapter().findCardIndexForCard(oldCard);
        if (iFindCardIndexForCard >= 0) {
            replaceData(iFindCardIndexForCard, CollectionsKt.listOf(newCard));
        }
    }

    @Override // com.disney.wdpro.tangram.Engine
    public void replaceCells(Card parent, List<? extends BaseCell<? extends View>> cells) {
        if (parent == null || cells == null) {
            return;
        }
        parent.setCells(cells);
        parent.notifyDataChange();
    }

    @Override // com.disney.wdpro.tangram.Engine
    public void scrollToPosition(Card card) {
        RecyclerView contentView;
        Intrinsics.checkNotNull(card);
        List<BaseCell<? extends View>> cells = card.getCells();
        if (cells.isEmpty()) {
            return;
        }
        int iIndexOf = getGroupBasicAdapter().getComponents().indexOf(cells.get(0));
        if (iIndexOf <= 0 || (contentView = getContentView()) == null) {
            return;
        }
        contentView.scrollToPosition(iIndexOf);
    }

    @Override // com.disney.wdpro.tangram.Engine
    public void scrollToPosition(BaseCell<? extends View> cell) {
        int iIndexOf;
        RecyclerView contentView;
        if (cell == null || (iIndexOf = getGroupBasicAdapter().getComponents().indexOf(cell)) <= 0 || (contentView = getContentView()) == null) {
            return;
        }
        contentView.scrollToPosition(iIndexOf);
    }

    @Override // com.disney.wdpro.tangram.BaseTangramEngine
    public void setData(List<? extends Card> data) {
        Intrinsics.checkNotNullParameter(data, "data");
        super.setData(data);
    }

    @Override // com.disney.wdpro.tangram.BaseTangramEngine
    public void setListDataAsync(List<SegmentBean> segmentBeanList) {
        super.setListDataAsync(segmentBeanList);
    }

    public final void setListDataAsync(List<SegmentBean> segmentBeanList, String pageCategory) {
        Intrinsics.checkNotNullParameter(segmentBeanList, "segmentBeanList");
        Intrinsics.checkNotNullParameter(pageCategory, "pageCategory");
        register(PageOwner.class, new PageOwnerImp(pageCategory));
        super.setListDataAsync(segmentBeanList);
    }

    @Override // com.disney.wdpro.tangram.Engine
    public void topPosition(Card card) {
        Intrinsics.checkNotNull(card);
        List<BaseCell<? extends View>> cells = card.getCells();
        if (cells.isEmpty()) {
            return;
        }
        int iIndexOf = getGroupBasicAdapter().getComponents().indexOf(cells.get(0));
        if (iIndexOf > 0) {
            VirtualLayoutManager virtualLayoutManager = getVirtualLayoutManager();
            View viewFindViewByPosition = virtualLayoutManager.findViewByPosition(iIndexOf);
            if (viewFindViewByPosition == null) {
                RecyclerView contentView = getContentView();
                if (contentView != null) {
                    contentView.scrollToPosition(iIndexOf);
                    return;
                }
                return;
            }
            int decoratedTop = virtualLayoutManager.getDecoratedTop(viewFindViewByPosition);
            RecyclerView contentView2 = getContentView();
            if (contentView2 != null) {
                contentView2.scrollBy(0, decoratedTop);
            }
        }
    }

    @Override // com.disney.wdpro.tangram.Engine
    public void topPosition(BaseCell<? extends View> cell) {
        int iIndexOf;
        if (cell == null || (iIndexOf = getGroupBasicAdapter().getComponents().indexOf(cell)) <= 0) {
            return;
        }
        VirtualLayoutManager virtualLayoutManager = getVirtualLayoutManager();
        View viewFindViewByPosition = virtualLayoutManager.findViewByPosition(iIndexOf);
        if (viewFindViewByPosition == null) {
            RecyclerView contentView = getContentView();
            if (contentView != null) {
                contentView.scrollToPosition(iIndexOf);
                return;
            }
            return;
        }
        int decoratedTop = virtualLayoutManager.getDecoratedTop(viewFindViewByPosition);
        RecyclerView contentView2 = getContentView();
        if (contentView2 != null) {
            contentView2.scrollBy(0, decoratedTop);
        }
    }

    @Override // com.disney.wdpro.tangram.BaseTangramEngine
    public void unbindView() {
        getContentView();
        super.unbindView();
    }
}
