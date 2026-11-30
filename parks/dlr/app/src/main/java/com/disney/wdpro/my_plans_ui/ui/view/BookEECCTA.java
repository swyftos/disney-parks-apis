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
public class BookEECCTA extends j {
    private final k analyticsHelper;
    private final BookEECCTAANavigationEntry bookEECCTANavigationEntry;

    public interface BookEECCTAANavigationEntry {
        NavigationEntry getNavigationEntry();
    }

    @Inject
    public BookEECCTA(BookEECCTAANavigationEntry bookEECCTAANavigationEntry, k kVar) {
        this.bookEECCTANavigationEntry = bookEECCTAANavigationEntry;
        this.analyticsHelper = kVar;
    }

    public int contentDescriptionResource() {
        return R.string.accessibility_book_eec_cta_txt;
    }

    public NavigationEntry getNavigationEntry() {
        this.analyticsHelper.e(MyPlansAnalytics.ACTION_BOOK_A_EXPERIENCE, new Map.Entry[]{MyPlansAnalytics.LINK_CATEGORY_MY_PLANS});
        return this.bookEECCTANavigationEntry.getNavigationEntry();
    }

    public int iconStringResource() {
        return R.string.icon_personal_magic;
    }

    public int textResource() {
        return R.string.book_experience_cta_txt;
    }
}
