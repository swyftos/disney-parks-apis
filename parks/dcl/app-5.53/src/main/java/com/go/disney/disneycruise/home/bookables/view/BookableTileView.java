package com.go.disney.disneycruise.home.bookables.view;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.LinearLayout;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.R;
import com.go.disney.disneycruise.R$id;
import com.go.disney.disneycruise.R$layout;
import com.go.disney.disneycruise.home.HomeScreenContent;
import com.go.disney.disneycruise.home.bookables.adapter.BookableTileDelegate;
import com.go.disney.disneycruise.home.bookables.adapter.BookableTileViewAdapter;
import java.util.List;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public class BookableTileView extends LinearLayout {
    private static final int COLUMN_COUNT = 2;
    private BookableTileViewAdapter adapter;

    public BookableTileView(Context context) {
        this(context, null);
    }

    public BookableTileView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public BookableTileView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        View.inflate(context, R$layout.bookable_tile_view, this);
        RecyclerView recyclerViewFindViewById = findViewById(R$id.bookable_tile_recyclerView);
        BookableTileViewAdapter bookableTileViewAdapter = new BookableTileViewAdapter();
        this.adapter = bookableTileViewAdapter;
        recyclerViewFindViewById.setAdapter(bookableTileViewAdapter);
        recyclerViewFindViewById.addItemDecoration(new GridSpacingItemDecoration(2, getResources().getDimensionPixelSize(R.dimen.margin_normal), true));
        recyclerViewFindViewById.setLayoutManager(new GridLayoutManager(context, 2, 1, false));
        recyclerViewFindViewById.setItemAnimator((RecyclerView.ItemAnimator) null);
        setOrientation(1);
    }

    public void setBookableTiles(List<HomeScreenContent.Bookables.Section.Tile> list) {
        this.adapter.setBookableTileItems(list);
    }

    public void setOnInteractionListener(BookableTileDelegate.OnBookableTileClickListener onBookableTileClickListener) {
        this.adapter.setBookableTileClickListener(onBookableTileClickListener);
    }
}
