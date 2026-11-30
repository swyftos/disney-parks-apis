package com.go.disney.disneycruise.onboard.content.feature.dayselector.ui.adapter;

import com.go.disney.disneycruise.onboard.content.feature.dayselector.ui.OnDaySelectedListener;
import com.go.disney.disneycruise.onboard.content.feature.dayselector.vo.DaySelectorItem;
import com.go.disney.disneycruise.widget.adapter.MultiViewTypeAdapter;
import java.util.List;
import javax.inject.Inject;

/* JADX INFO: loaded from: classes5.dex */
public class DaySelectorAdapter extends MultiViewTypeAdapter {
    private DaySelectorItemDelegate daySelectItemDelegate;

    @Inject
    public DaySelectorAdapter() {
        DaySelectorItemDelegate daySelectorItemDelegate = new DaySelectorItemDelegate();
        this.daySelectItemDelegate = daySelectorItemDelegate;
        putDelegate(0, daySelectorItemDelegate);
    }

    public void setOnDaySelectedListener(OnDaySelectedListener listener) {
        this.daySelectItemDelegate.setOnDaySelectedListener(listener);
    }

    public void setItemList(List<DaySelectorItem> items) {
        setItemList(0, items);
        this.daySelectItemDelegate.setListSize(getItemCount());
    }

    private static final class ViewType {
        static final int VOYAGE_DAY_ITEM = 0;

        private ViewType() {
        }
    }
}
