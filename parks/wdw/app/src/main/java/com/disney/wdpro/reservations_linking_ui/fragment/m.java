package com.disney.wdpro.reservations_linking_ui.fragment;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.commons.x;
import com.disney.wdpro.friendsservices.utils.TextUtils;
import com.disney.wdpro.reservations_linking_ui.adapters.o;
import com.disney.wdpro.support.dialog.Banner;
import com.google.common.base.y;
import com.google.common.collect.i3;
import com.newrelic.agent.android.instrumentation.BitmapFactoryInstrumentation;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.squareup.picasso.Picasso;
import java.text.SimpleDateFormat;
import java.util.List;
import u60.p;

/* JADX INFO: loaded from: classes26.dex */
@Instrumented
public abstract class m extends com.disney.wdpro.commons.f {
    private static final String MONTH_DAY_YEAR = "MMM d, yyyy";
    protected ScrollView containerScrollView;
    private com.disney.wdpro.reservations_linking_ui.view.a defaultFacilityRoundedAvatar;
    protected com.disney.wdpro.reservations_linking_ui.model.c detailViewModel;
    protected com.disney.wdpro.commons.i18n.a disneyLocale;
    protected ImageView imageAttraction;
    protected o partyMemberListAdapter;
    protected com.disney.wdpro.reservations_linking_ui.manager.d reservationsManager;
    protected x time;

    public interface a {
        void c(String str);

        void j0(String str);
    }

    private View h0(com.disney.wdpro.reservations_linking_ui.model.c.d dVar, int i) {
        View viewInflate = LayoutInflater.from(getContext()).inflate(i, (ViewGroup) null);
        TextView textView = (TextView) viewInflate.findViewById(s60.e.detail_field_title);
        TextView textView2 = (TextView) viewInflate.findViewById(s60.e.detail_field_value);
        if (dVar.a() != null) {
            textView2.setContentDescription(dVar.a());
        }
        textView.setText(com.disney.wdpro.commons.utils.m.a(getString(dVar.getTitle())));
        textView2.setText(dVar.getValue());
        return viewInflate;
    }

    protected abstract int getLayoutId();

    protected List<com.disney.wdpro.reservations_linking_ui.model.j> j0() {
        return this.detailViewModel.f();
    }

    protected void k0() {
        RecyclerView recyclerViewFindViewById = getView().findViewById(s60.e.detail_party_manage_carousel);
        recyclerViewFindViewById.setLayoutManager(new LinearLayoutManager(getContext(), 0, false));
        recyclerViewFindViewById.addItemDecoration(new com.disney.wdpro.reservations_linking_ui.view.b((int) getResources().getDimension(s60.c.margin_normal)));
        if (com.disney.wdpro.commons.utils.d.a(this.detailViewModel.g())) {
            showErrorBannerMessage();
            return;
        }
        this.partyMemberListAdapter.b0(j0());
        recyclerViewFindViewById.setAdapter(this.partyMemberListAdapter);
        int size = this.detailViewModel.g().size();
        ((TextView) getView().findViewById(s60.e.detail_party_manage_header_count)).setText(getString(s60.h.detail_party_size, new Object[]{Integer.valueOf(size)}));
        View viewFindViewById = getView().findViewById(s60.e.detail_party_manage_header);
        com.disney.wdpro.support.accessibility.d dVar = new com.disney.wdpro.support.accessibility.d(getContext());
        dVar.i(s60.h.party_member_title).m(String.format(com.disney.wdpro.commons.utils.m.a(getString(size == 1 ? s60.h.party_num_guest_label : s60.h.party_num_guests_label)), Integer.valueOf(size)));
        viewFindViewById.setContentDescription(dVar.toString());
    }

    protected void l0(com.disney.wdpro.reservations_linking_ui.model.c cVar, boolean z, boolean z2) {
        this.detailViewModel = cVar;
        View view = getView();
        if (z2) {
            View viewFindViewById = view.findViewById(s60.e.detail_date_header_container);
            TextView textView = (TextView) view.findViewById(s60.e.detail_date_header_day);
            TextView textView2 = (TextView) view.findViewById(s60.e.detail_date_header_date);
            textView.setText(getString(s60.h.detail_week_day, new Object[]{com.disney.wdpro.reservations_linking_ui.util.f.g(getActivity(), this.time, this.disneyLocale, cVar.i())}));
            SimpleDateFormat simpleDateFormat = new SimpleDateFormat("MMM d, yyyy", this.disneyLocale.b());
            simpleDateFormat.setTimeZone(this.time.F());
            textView2.setText(m60.a.EMPTY_VALUE_NOTIFICATIONS_PREF + simpleDateFormat.format(cVar.i()));
            SimpleDateFormat simpleDateFormat2 = new SimpleDateFormat(getString(s60.h.reservations_accessible_date_formatter), this.disneyLocale.b());
            simpleDateFormat2.setTimeZone(this.time.F());
            viewFindViewById.setContentDescription(simpleDateFormat2.format(cVar.i()));
            viewFindViewById.setVisibility(0);
        }
        TextView textView3 = (TextView) view.findViewById(s60.e.attraction_park);
        TextView textView4 = (TextView) view.findViewById(s60.e.itinerary_name);
        TextView textView5 = (TextView) view.findViewById(s60.e.attraction_land);
        textView3.setText(cVar.e());
        textView4.setText(cVar.getName());
        if (!y.b(cVar.d())) {
            textView5.setVisibility(0);
            textView5.setText(cVar.d());
        }
        com.disney.wdpro.reservations_linking_ui.view.a aVar = new com.disney.wdpro.reservations_linking_ui.view.a(BitmapFactoryInstrumentation.decodeResource(getResources(), s60.d.ic_avatar_default_square));
        this.defaultFacilityRoundedAvatar = aVar;
        this.imageAttraction.setImageDrawable(aVar);
        Picasso.get().load(cVar.h()).transform(com.disney.wdpro.reservations_linking_ui.util.k.g()).placeholder(this.defaultFacilityRoundedAvatar).into(this.imageAttraction);
        LinearLayout linearLayout = (LinearLayout) view.findViewById(s60.e.detail_card_attributes_container);
        linearLayout.removeAllViews();
        if (cVar.c() != null) {
            i3 i3VarJ = cVar.c().j();
            while (i3VarJ.hasNext()) {
                com.disney.wdpro.reservations_linking_ui.model.c.d dVar = (com.disney.wdpro.reservations_linking_ui.model.c.d) i3VarJ.next();
                if (dVar.b()) {
                    linearLayout.addView(LayoutInflater.from(getContext()).inflate(s60.g.link_resort_reservation_details_line_separator, (ViewGroup) this.containerScrollView, false));
                } else if (!TextUtils.isEmpty(dVar.getValue())) {
                    linearLayout.addView(h0(dVar, s60.g.item_card_items_extras));
                }
            }
        }
        if (z) {
            k0();
        }
    }

    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        u60.o oVarF = ((p) getActivity().getApplication()).f();
        this.time = oVarF.getTime();
        this.disneyLocale = oVarF.a();
        this.reservationsManager = oVarF.e();
        this.partyMemberListAdapter = oVarF.d();
    }

    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        View viewInflate = layoutInflater.inflate(getLayoutId(), viewGroup, false);
        this.imageAttraction = (ImageView) viewInflate.findViewById(s60.e.itinerary_main_image);
        this.containerScrollView = (ScrollView) viewInflate.findViewById(s60.e.detail_scrollview);
        return viewInflate;
    }

    protected void showErrorBannerMessage() {
        Banner.from(com.disney.wdpro.commons.utils.m.a(getString(s60.h.common_error_message)), getClass().getSimpleName(), getActivity()).w(Banner.a.MESSAGE).g().y();
    }
}
