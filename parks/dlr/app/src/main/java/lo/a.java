package lo;

import android.view.ViewGroup;
import android.widget.TextView;
import com.disney.wdpro.commons.utils.l;
import com.disney.wdpro.facilityui.j2;
import com.disney.wdpro.facilityui.n2;

/* JADX INFO: loaded from: dlr-dex\classes35.dex */
public class a {
    private final l glueTextUtil;
    private final TextView noResultsViewSubTitle;
    private final TextView noResultsViewTitle;
    private final ViewGroup viewGroup;

    public a(ViewGroup viewGroup, l lVar) {
        this.noResultsViewTitle = (TextView) viewGroup.findViewById(j2.view_no_results_title);
        this.noResultsViewSubTitle = (TextView) viewGroup.findViewById(j2.view_no_results_subtitle);
        this.viewGroup = viewGroup;
        this.glueTextUtil = lVar;
    }

    public void a() {
        this.noResultsViewTitle.setText("");
        this.noResultsViewSubTitle.setText("");
    }

    public void b() {
        this.noResultsViewTitle.setText(this.glueTextUtil.c(this.viewGroup.getResources().getString(n2.cb_finder_characters_closed_park)));
        this.noResultsViewSubTitle.setText(this.glueTextUtil.c(this.viewGroup.getResources().getString(n2.cb_finder_characters_closed_park_description)));
    }

    public void c() {
        this.noResultsViewTitle.setText(this.glueTextUtil.c(this.viewGroup.getResources().getString(n2.cb_finder_list_filter_results_empty_tile)));
        this.noResultsViewSubTitle.setText(this.glueTextUtil.c(this.viewGroup.getResources().getString(n2.cb_finder_list_filter_results_empty_body)));
    }

    public void d() {
        this.noResultsViewTitle.setText(this.glueTextUtil.c(this.viewGroup.getResources().getString(n2.cb_finder_list_no_results_found)));
        this.noResultsViewSubTitle.setText(this.glueTextUtil.c(this.viewGroup.getResources().getString(n2.cb_finder_list_please_search_again)));
    }

    public void e() {
        this.noResultsViewTitle.setText(this.glueTextUtil.c(this.viewGroup.getResources().getString(n2.cb_finder_search_list_no_results_found)));
        this.noResultsViewSubTitle.setText(this.glueTextUtil.c(this.viewGroup.getResources().getString(n2.cb_finder_search_list_please_search_again)));
    }
}
