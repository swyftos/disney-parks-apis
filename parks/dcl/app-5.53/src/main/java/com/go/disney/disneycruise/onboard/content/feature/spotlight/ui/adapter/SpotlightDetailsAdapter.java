package com.go.disney.disneycruise.onboard.content.feature.spotlight.ui.adapter;

import android.R;
import android.text.TextUtils;
import com.go.disney.disneycruise.articles.ui.adapter.ArticleSectionDelegate;
import com.go.disney.disneycruise.onboard.content.feature.spotlight.vo.SpotlightItem;
import com.go.disney.disneycruise.onboard.content.widget.adapter.ImageHeaderViewDelegate;
import com.go.disney.disneycruise.onboard.content.widget.vo.ImageHeaderItem;
import com.go.disney.disneycruise.onboard.util.ShipImageUtils;
import com.go.disney.disneycruise.util.StringUtils;
import com.go.disney.disneycruise.widget.OnHyperlinkClickListener;
import com.go.disney.disneycruise.widget.adapter.DividerDelegate;
import com.go.disney.disneycruise.widget.adapter.EmptySpaceDelegate;
import com.go.disney.disneycruise.widget.adapter.MultiViewTypeAdapter;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public class SpotlightDetailsAdapter extends MultiViewTypeAdapter {
    public SpotlightDetailsAdapter(ShipImageUtils shipImageUtils, OnHyperlinkClickListener listener) {
        putDelegate(0, new ImageHeaderViewDelegate(shipImageUtils));
        putDelegate(4, new ArticleSectionDelegate(R.color.white, listener));
        putDelegate(1, new EmptySpaceDelegate());
        putDelegate(5, new DividerDelegate());
    }

    public void setSpotlightInfo(SpotlightItem spotlightItem) {
        clearItemList();
        ImageHeaderItem imageHeaderItem = new ImageHeaderItem();
        imageHeaderItem.setImageUrl(spotlightItem.getImageUrl());
        imageHeaderItem.setTitle(spotlightItem.getName());
        imageHeaderItem.setIconVisible(false);
        addItem(0, imageHeaderItem);
        addItem(5, DividerDelegate.Type.FULL);
        addItem(1, EmptySpaceDelegate.Dimension.DIMEN_16dp);
        if (TextUtils.isEmpty(spotlightItem.getDescription())) {
            return;
        }
        addItems(4, StringUtils.splitIntoTextSections(spotlightItem.getDescription()));
    }

    private static final class ViewType {
        static final int ARTICLE_SECTION = 4;
        static final int DIVIDER = 5;
        static final int EMPTY_SPACE = 1;
        static final int INFO_HEADER = 0;

        private ViewType() {
        }
    }
}
