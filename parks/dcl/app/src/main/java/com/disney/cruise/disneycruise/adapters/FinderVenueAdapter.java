package com.disney.cruise.disneycruise.adapters;

import androidx.fragment.app.Fragment;
import com.disney.cruise.disneycruise.adapters.delegates.EmptyListPlaceHolderDelegate;
import com.disney.cruise.disneycruise.adapters.delegates.FinderVenueElementDelegate;
import com.disney.cruise.disneycruise.adapters.delegates.VenueHeaderDelegate;
import com.disney.cruise.disneycruise.model.EmptyPlaceHolder;
import com.disney.cruise.disneycruise.model.Filter;
import com.disney.cruise.disneycruise.model.FinderVenueInfo;
import com.disney.cruise.disneycruise.model.VenueHeader;
import com.disney.wdpro.commons.utils.CollectionsUtils;
import com.go.disney.disneycruise.widget.adapter.DividerDelegate;
import com.go.disney.disneycruise.widget.adapter.MultiViewTypeAdapter;
import com.go.disney.disneycruise.widget.adapter.stickyheader.StickyHeaders;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public class FinderVenueAdapter extends MultiViewTypeAdapter implements StickyHeaders {
    /* JADX WARN: Multi-variable type inference failed */
    public FinderVenueAdapter(Fragment fragment) {
        putDelegate(ViewType.VENUE_INFO_ELEMENT.ordinal(), new FinderVenueElementDelegate((FinderVenueElementDelegate.OnFinderVenueClickListener) fragment));
        putDelegate(ViewType.DIVIDER.ordinal(), new DividerDelegate());
        putDelegate(ViewType.VENUE_HEADER.ordinal(), new VenueHeaderDelegate());
        putDelegate(ViewType.NO_DATA_ITEM.ordinal(), new EmptyListPlaceHolderDelegate());
    }

    public void setItems(List<FinderVenueInfo> items, final Filter filter) {
        clearItemList();
        if (items.isEmpty()) {
            addItem(ViewType.NO_DATA_ITEM.ordinal(), new EmptyPlaceHolder(filter.getIconHexCharacter(), filter.getEmptyList()));
        } else if (CollectionsUtils.isNullOrEmpty(filter.getSubfilters())) {
            setVenueData(items);
        } else {
            setVenueGroupByCategory(items);
        }
    }

    private void setVenueData(List<FinderVenueInfo> finderVenueInfoList) {
        Iterator<FinderVenueInfo> it = finderVenueInfoList.iterator();
        while (it.hasNext()) {
            addItem(ViewType.VENUE_INFO_ELEMENT.ordinal(), it.next());
            addItem(ViewType.DIVIDER.ordinal(), DividerDelegate.Type.MINI);
        }
        notifyDataSetChanged();
    }

    private void setVenueGroupByCategory(List<FinderVenueInfo> finderVenueInfoList) {
        String category = "";
        for (int i = 0; i < finderVenueInfoList.size(); i++) {
            FinderVenueInfo finderVenueInfo = finderVenueInfoList.get(i);
            if (!finderVenueInfo.getCategory().equals(category)) {
                category = finderVenueInfo.getCategory();
                VenueHeader venueHeader = new VenueHeader();
                venueHeader.setName(category);
                venueHeader.setPast(finderVenueInfo.isPastVenueDate());
                addItem(ViewType.VENUE_HEADER.ordinal(), venueHeader);
            }
            addItem(ViewType.VENUE_INFO_ELEMENT.ordinal(), finderVenueInfo);
            if (i == finderVenueInfoList.size() - 1 || finderVenueInfoList.get(i + 1).getCategory().equals(category)) {
                addItem(ViewType.DIVIDER.ordinal(), DividerDelegate.Type.MINI);
            }
        }
        notifyDataSetChanged();
    }

    @Override // com.go.disney.disneycruise.widget.adapter.stickyheader.StickyHeaders
    public boolean isStickyHeader(int position) {
        return getViewType(position) == ViewType.VENUE_HEADER.ordinal();
    }
}
