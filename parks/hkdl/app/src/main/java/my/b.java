package my;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.fragment.app.r;
import androidx.viewpager.widget.ViewPager;
import bp.l;
import com.disney.wdpro.commons.f;
import com.disney.wdpro.commons.monitor.v;
import com.disney.wdpro.support.widget.SnowballHeader;
import com.google.android.material.tabs.TabLayout;
import com.google.common.base.p;
import com.google.common.collect.v0;
import com.squareup.otto.Subscribe;
import java.util.List;
import java.util.Map;
import javax.inject.Inject;
import rx.h;
import rx.j;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
public class b extends f {
    public static final String TRACK_STATE_STEM_ERROR = String.format("%s/error", "content/dining/menu");
    private String errorDetails;
    private String errorTitle;
    private String facilityId;
    private String facilityName;

    @Inject
    l glueTextUtil;
    private c listener;
    private FrameLayout loadingView;
    private List<Object> menus;
    private boolean mustShowHeader;
    private o70.d pagerAdapter;
    private v reachabilityMonitor;
    private TabLayout tabLayout;
    private ViewPager viewPager;
    private boolean isLoading = true;
    private final View.OnClickListener toolbarNavigationClickListener = new View.OnClickListener() { // from class: my.a
        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            this.a.r2(view);
        }
    };

    class a implements ViewPager.j {
        a() {
        }

        public void a(int i, float f, int i2) {
        }

        public void b(int i) {
        }

        public void c(int i) {
            b.this.t2(i);
        }
    }

    /* JADX INFO: renamed from: my.b$b, reason: collision with other inner class name */
    static /* synthetic */ class C0058b {
        static final /* synthetic */ int[] $SwitchMap$com$disney$wdpro$opp$dine$menu_list$ui$fragments$MenuListFragmentLanding$LoadingViewError;

        static {
            int[] iArr = new int[d.values().length];
            $SwitchMap$com$disney$wdpro$opp$dine$menu_list$ui$fragments$MenuListFragmentLanding$LoadingViewError = iArr;
            try {
                iArr[d.NO_INTERNET.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$disney$wdpro$opp$dine$menu_list$ui$fragments$MenuListFragmentLanding$LoadingViewError[d.NO_MENUS.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$disney$wdpro$opp$dine$menu_list$ui$fragments$MenuListFragmentLanding$LoadingViewError[d.UNKNOWN.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    public interface c {
        ny.a O();
    }

    public enum d {
        NO_INTERNET,
        NO_MENUS,
        UNKNOWN
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void r2(View view) {
        r activity = getActivity();
        if (activity != null) {
            activity.finish();
        }
    }

    private void s2(String str) {
        ((f) this).analyticsHelper.g(TRACK_STATE_STEM_ERROR, requireActivity().getClass().getSimpleName(), new Map.Entry[]{v0.k("error.code", str), v0.k("error.message", String.format("%s. %s", this.errorTitle, this.errorDetails)), v0.k("page.detailname", this.facilityName), v0.k("onesourceid", this.facilityId)});
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void t2(int i) {
        if (this.isLoading) {
            return;
        }
        ((f) this).analyticsHelper.g("content/dining/menu", getClass().getSimpleName(), new Map.Entry[]{v0.k("page.detailname", this.facilityName), v0.k("onesourceid", this.facilityId), v0.k("menu.time", this.pagerAdapter.e(i).toString())});
    }

    private void u2(d dVar) {
        v2(dVar, getView());
    }

    private void v2(d dVar, View view) {
        if (view != null) {
            this.loadingView.findViewById(rx.f.menu_loader).setVisibility(8);
            this.loadingView.findViewById(rx.f.view_internet_problems).setVisibility(0);
            TextView textView = (TextView) view.findViewById(rx.f.view_no_results_title);
            TextView textView2 = (TextView) view.findViewById(rx.f.view_no_results_subtitle);
            int i = C0058b.$SwitchMap$com$disney$wdpro$opp$dine$menu_list$ui$fragments$MenuListFragmentLanding$LoadingViewError[dVar.ordinal()];
            if (i == 1) {
                this.errorTitle = this.glueTextUtil.c(getResources().getString(j.cb_finder_list_internet_required));
                this.errorDetails = this.glueTextUtil.c(getResources().getString(j.cb_finder_list_please_check_connection));
            } else if (i == 2) {
                this.errorTitle = this.glueTextUtil.c(getResources().getString(j.cb_finder_menu_no_menus));
                this.errorDetails = "";
            } else if (i != 3) {
                this.errorTitle = "";
                this.errorDetails = "";
            } else {
                this.errorTitle = this.glueTextUtil.c(getResources().getString(j.cb_finder_menu_error_something_not_right));
                this.errorDetails = this.glueTextUtil.c(getResources().getString(j.cb_finder_menu_error_sorry_inconvenience));
            }
            textView.setText(this.errorTitle);
            textView2.setText(this.errorDetails);
        }
    }

    public String getAnalyticsPageName() {
        return "ignore";
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void onAttach(Context context) {
        super.onAttach(context);
        p.z(context instanceof c, "activity must implement " + c.class.getName());
        c cVar = (c) context;
        this.listener = cVar;
        cVar.O();
    }

    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (getArguments() != null) {
            this.facilityId = getArguments().getString("facility_id");
            this.facilityName = getArguments().getString("facility_name");
            this.mustShowHeader = getArguments().getBoolean("header_flag", true);
        }
        p.e(this.facilityId != null, "FACILITY_ID can not be null");
        this.pagerAdapter = new ky.a(getChildFragmentManager());
    }

    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        ViewGroup viewGroup2 = (ViewGroup) layoutInflater.inflate(h.view_menu_pager_layout, viewGroup, false);
        this.viewPager = viewGroup2.findViewById(rx.f.viewPager);
        this.tabLayout = viewGroup2.findViewById(rx.f.tabLayout);
        this.loadingView = (FrameLayout) viewGroup2.findViewById(rx.f.loadingView);
        SnowballHeader snowballHeaderFindViewById = viewGroup2.findViewById(rx.f.viewMenuHeader);
        snowballHeaderFindViewById.setHeaderTitle(this.glueTextUtil.c(getString(j.cb_dining_menu_title)));
        qu.a.c(snowballHeaderFindViewById);
        snowballHeaderFindViewById.setNavigationIcon(rx.d.mobile_order_back_arrow);
        snowballHeaderFindViewById.getToolbar().setNavigationOnClickListener(this.toolbarNavigationClickListener);
        if (!this.mustShowHeader) {
            snowballHeaderFindViewById.setVisibility(8);
        }
        this.viewPager.c(new a());
        this.viewPager.setAdapter(this.pagerAdapter);
        this.tabLayout.setupWithViewPager(this.viewPager);
        return viewGroup2;
    }

    @Subscribe
    public void onMenusLookup(ly.a aVar) {
        throw null;
    }

    @Subscribe
    public void onReachabilityStatusUpdated(v.c cVar) {
        boolean z = cVar != null && cVar.b();
        if (this.menus == null) {
            if (z) {
                throw null;
            }
            u2(d.NO_INTERNET);
            s2("ERROR_INTERNET_DISCONNECTED");
        }
    }

    public void onResume() {
        super.onResume();
        this.reachabilityMonitor.q();
    }
}
