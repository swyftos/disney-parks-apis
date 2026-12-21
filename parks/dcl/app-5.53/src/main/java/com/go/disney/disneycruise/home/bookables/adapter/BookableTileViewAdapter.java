package com.go.disney.disneycruise.home.bookables.adapter;

import com.go.disney.disneycruise.home.HomeScreenContent;
import com.go.disney.disneycruise.widget.adapter.MultiViewTypeAdapter;
import com.go.disney.disneycruise.widget.adapter.ViewType;
import java.util.List;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public class BookableTileViewAdapter extends MultiViewTypeAdapter {
    private BookableTileDelegate bookableDelegate = new BookableTileDelegate();

    public BookableTileViewAdapter() {
        putDelegate(ViewType.BOOKABLE_DASHBOARD_TILE.ordinal(), this.bookableDelegate);
    }

    public void setBookableTileItems(List<HomeScreenContent.Bookables.Section.Tile> list) {
        setItemList(ViewType.BOOKABLE_DASHBOARD_TILE.ordinal(), list);
    }

    public void setBookableTileClickListener(BookableTileDelegate.OnBookableTileClickListener onBookableTileClickListener) {
        this.bookableDelegate.setListener(onBookableTileClickListener);
    }
}
