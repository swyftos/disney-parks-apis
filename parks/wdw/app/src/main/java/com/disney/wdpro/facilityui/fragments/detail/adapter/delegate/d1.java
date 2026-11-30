package com.disney.wdpro.facilityui.fragments.detail.adapter.delegate;

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.aligator.DeepLinkNavigationEntry;
import com.disney.wdpro.commons.config.LiveConfigurations;
import com.disney.wdpro.facility.model.Facility;
import com.disney.wdpro.facility.model.FinderConfigurationModel;
import com.disney.wdpro.facilityui.fragments.detail.ExpeditedAccessDataModel;
import com.disney.wdpro.facilityui.g2;
import com.disney.wdpro.facilityui.k2;
import com.disney.wdpro.facilityui.m2;
import com.disney.wdpro.facilityui.o2;
import java.util.HashMap;
import java.util.Map;
import javax.inject.Inject;
import yo.TitleItem;

/* JADX INFO: loaded from: classes3.dex */
public class d1 implements com.disney.wdpro.support.sticky_header.f<a, TitleItem> {
    private static final String DINING_WAIT_TIME_MIDDLE_TEXT = "diningWaitTimeMiddleText";
    private static final String MINUTES_WAIT = "minutesWait";
    private static final String WAIT_TIME_BOTTOM_TEXT = "waitTimeBottomText";
    private final com.disney.wdpro.analytics.k analyticsHelper;
    private final Context context;
    private final com.disney.wdpro.facilityui.business.v facilityStatusRule;
    private Map<String, String> finderDetailStrings;
    private final com.disney.wdpro.commons.utils.l glueTextUtil;

    public class a extends RecyclerView.g0 {
        private final TextView iconTextView;
        private final TextView locationTextView;
        private final TextView nameTextView;
        private final TextView partySizeTextView;
        private final TextView sponsorTextView;
        private final TextView statusTextView;
        private final Button titleSectionButton;
        private final TextView waitTimesTextView;

        public a(ViewGroup viewGroup) {
            super(LayoutInflater.from(viewGroup.getContext()).inflate(m2.finderitem_row_title, viewGroup, false));
            this.iconTextView = (TextView) ((RecyclerView.g0) this).itemView.findViewById(k2.finder_detail_icon);
            this.nameTextView = (TextView) ((RecyclerView.g0) this).itemView.findViewById(k2.finder_detail_name);
            this.sponsorTextView = (TextView) ((RecyclerView.g0) this).itemView.findViewById(k2.finder_detail_sponsor);
            this.locationTextView = (TextView) ((RecyclerView.g0) this).itemView.findViewById(k2.finder_detail_location);
            this.waitTimesTextView = (TextView) ((RecyclerView.g0) this).itemView.findViewById(k2.finder_detail_wait_time_minutes);
            this.partySizeTextView = (TextView) ((RecyclerView.g0) this).itemView.findViewById(k2.finder_detail_party_size);
            this.statusTextView = (TextView) ((RecyclerView.g0) this).itemView.findViewById(k2.finder_detail_closed);
            this.titleSectionButton = (Button) ((RecyclerView.g0) this).itemView.findViewById(k2.finder_detail_title_section_button);
        }
    }

    @Inject
    public d1(com.disney.wdpro.facilityui.business.v vVar, Context context, LiveConfigurations liveConfigurations, com.disney.wdpro.commons.utils.l lVar, com.disney.wdpro.analytics.k kVar) {
        this.facilityStatusRule = vVar;
        this.context = context;
        this.analyticsHelper = kVar;
        this.glueTextUtil = lVar;
        try {
            this.finderDetailStrings = liveConfigurations.getFinderConfiguration().getStrings().getDetailStrings();
        } catch (NullPointerException unused) {
            this.finderDetailStrings = new HashMap();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void b(ExpeditedAccessDataModel expeditedAccessDataModel, com.disney.wdpro.support.recyclerview.e eVar, TitleItem titleItem, View view) {
        if (expeditedAccessDataModel.getRedeemCTAAnalytics() != null) {
            this.analyticsHelper.l(new com.disney.wdpro.analytics.m.a(expeditedAccessDataModel.getRedeemCTAAnalytics()).d());
        }
        eVar.onItemClicked(new DeepLinkNavigationEntry.b(expeditedAccessDataModel.getRedeemButtonDeeplink()).k(), titleItem);
    }

    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public void onBindStickyHeaderViewHolder(a aVar, TitleItem titleItem) {
        onBindViewHolder(aVar, titleItem);
    }

    /* JADX WARN: Code duplicated, block: B:15:0x00ac  */
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(a aVar, final TitleItem titleItem) {
        com.disney.wdpro.facilityui.fragments.detail.q finderDetailViewModel = titleItem.getFinderDetailViewModel();
        gp.x xVarN = finderDetailViewModel.n();
        com.disney.wdpro.facilityui.event.i iVarO = finderDetailViewModel.m().o();
        com.disney.wdpro.facilityui.event.g gVarM = finderDetailViewModel.m().m();
        aVar.nameTextView.setText(!TextUtils.isEmpty(finderDetailViewModel.l()) ? finderDetailViewModel.l() : xVarN.getName());
        aVar.iconTextView.setText(xVarN.getFinderIcon(this.context));
        aVar.iconTextView.setTextColor(androidx.core.content.a.getColor(this.context, g2.finder_icon));
        CharSequence charSequenceC = this.facilityStatusRule.c(finderDetailViewModel.n(), iVarO, new com.disney.wdpro.facilityui.event.g(xVarN.getId(), finderDetailViewModel.m().l()));
        if (charSequenceC.length() != 0) {
            aVar.statusTextView.setText(charSequenceC);
            aVar.statusTextView.setVisibility(0);
        } else {
            aVar.statusTextView.setVisibility(8);
        }
        if (xVarN instanceof gp.v) {
            gp.v vVar = (gp.v) xVarN;
            if (TextUtils.isEmpty(vVar.i())) {
                aVar.sponsorTextView.setVisibility(8);
            } else {
                aVar.sponsorTextView.setText(vVar.i());
                aVar.sponsorTextView.setVisibility(0);
            }
        } else {
            aVar.sponsorTextView.setVisibility(8);
        }
        if (TextUtils.isEmpty(finderDetailViewModel.q())) {
            aVar.locationTextView.setVisibility(8);
        } else {
            aVar.locationTextView.setVisibility(0);
            aVar.locationTextView.setText(finderDetailViewModel.q());
        }
        if (gVarM == null || gVarM.d(xVarN.getId()) || !this.facilityStatusRule.h(xVarN, iVarO)) {
            aVar.waitTimesTextView.setVisibility(8);
            aVar.partySizeTextView.setVisibility(8);
        } else {
            String strK = iVarO.k(xVarN);
            String strC = this.glueTextUtil.c(this.context.getString(o2.cb_finder_wait_times_text));
            if (xVarN.getType() == Facility.FacilityDataType.DINING || xVarN.getType() == Facility.FacilityDataType.DINING_EVENT) {
                strC = this.glueTextUtil.c(this.context.getString(o2.cb_finder_estimated_times_text));
                aVar.partySizeTextView.setText(this.finderDetailStrings.get(FinderConfigurationModel.BASE_PARTY_KEY));
                aVar.partySizeTextView.setVisibility(0);
            } else {
                aVar.partySizeTextView.setVisibility(8);
            }
            aVar.waitTimesTextView.setText(new SpannableStringBuilder(v4.b.a(String.format(strC, strK), 0)));
            aVar.waitTimesTextView.setVisibility(0);
        }
        final ExpeditedAccessDataModel expeditedAccessDataModelF = finderDetailViewModel.f();
        if (expeditedAccessDataModelF == null || TextUtils.isEmpty(expeditedAccessDataModelF.getRedeemButtonTitle()) || TextUtils.isEmpty(expeditedAccessDataModelF.getRedeemButtonDeeplink()) || expeditedAccessDataModelF.getIsRedeemable() == null || !expeditedAccessDataModelF.getIsRedeemable().booleanValue()) {
            aVar.titleSectionButton.setVisibility(8);
            return;
        }
        aVar.titleSectionButton.setVisibility(0);
        aVar.titleSectionButton.setText(expeditedAccessDataModelF.getRedeemButtonTitle());
        if (!TextUtils.isEmpty(expeditedAccessDataModelF.getRedeemCTAAccessibility())) {
            aVar.titleSectionButton.setContentDescription(expeditedAccessDataModelF.getRedeemCTAAccessibility());
        }
        final com.disney.wdpro.support.recyclerview.e eVarC = com.disney.wdpro.support.recyclerview.h.c(aVar.titleSectionButton);
        aVar.titleSectionButton.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.facilityui.fragments.detail.adapter.delegate.c1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.a.b(expeditedAccessDataModelF, eVarC, titleItem, view);
            }
        });
    }

    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public a onCreateViewHolder(ViewGroup viewGroup) {
        return new a(viewGroup);
    }
}
