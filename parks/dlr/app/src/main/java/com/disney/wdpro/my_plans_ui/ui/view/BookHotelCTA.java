package com.disney.wdpro.my_plans_ui.ui.view;

import com.disney.wdpro.aligator.NavigationEntry;
import com.disney.wdpro.analytics.k;
import com.disney.wdpro.my_plans_ui.R;
import com.disney.wdpro.my_plans_ui.util.MyPlansAnalytics;
import com.disney.wdpro.support.views.j;
import java.util.Map;
import javax.inject.Inject;
import javax.inject.Singleton;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
@Singleton
public class BookHotelCTA extends j {
    private final k analyticsHelper;
    private final BookHotelCTANavigationEntry bookHotelCTANavigationEntry;

    public interface BookHotelCTANavigationEntry {
        NavigationEntry getNavigationEntry();
    }

    @Inject
    public BookHotelCTA(BookHotelCTANavigationEntry bookHotelCTANavigationEntry, k kVar) {
        this.bookHotelCTANavigationEntry = bookHotelCTANavigationEntry;
        this.analyticsHelper = kVar;
    }

    public int contentDescriptionResource() {
        return R.string.accessibility_book_hotel_cta_txt;
    }

    public NavigationEntry getNavigationEntry() {
        this.analyticsHelper.e(MyPlansAnalytics.ACTION_BOOK_A_HOTEL, new Map.Entry[]{MyPlansAnalytics.LINK_CATEGORY_MY_PLANS});
        return this.bookHotelCTANavigationEntry.getNavigationEntry();
    }

    public int iconStringResource() {
        return R.string.icon_call;
    }

    public int textResource() {
        return R.string.book_hotel_cta_txt;
    }
}
