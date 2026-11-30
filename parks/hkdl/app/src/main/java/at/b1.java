package at;

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.commons.config.LiveConfigurations;
import com.disney.wdpro.facility.model.Facility;
import com.disney.wdpro.facility.model.FinderConfigurationModel;
import ft.TitleItem;
import java.util.HashMap;
import java.util.Map;
import javax.inject.Inject;
import ls.f2;
import ls.j2;
import ls.l2;
import ls.n2;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public class b1 implements com.disney.wdpro.commons.adapter.c {
    private final qm.j analyticsHelper;
    private final Context context;
    private final qs.v facilityStatusRule;
    private Map<String, String> finderDetailStrings;
    private final bp.l glueTextUtil;

    public class a extends RecyclerView.f0 {
        private final TextView iconTextView;
        private final TextView locationTextView;
        private final TextView nameTextView;
        private final TextView partySizeTextView;
        private final TextView sponsorTextView;
        private final TextView statusTextView;
        private final Button titleSectionButton;
        private final TextView waitTimesTextView;

        public a(ViewGroup viewGroup) {
            super(LayoutInflater.from(viewGroup.getContext()).inflate(l2.finderitem_row_title, viewGroup, false));
            this.iconTextView = (TextView) ((RecyclerView.f0) this).itemView.findViewById(j2.finder_detail_icon);
            this.nameTextView = (TextView) ((RecyclerView.f0) this).itemView.findViewById(j2.finder_detail_name);
            this.sponsorTextView = (TextView) ((RecyclerView.f0) this).itemView.findViewById(j2.finder_detail_sponsor);
            this.locationTextView = (TextView) ((RecyclerView.f0) this).itemView.findViewById(j2.finder_detail_location);
            this.waitTimesTextView = (TextView) ((RecyclerView.f0) this).itemView.findViewById(j2.finder_detail_wait_time_minutes);
            this.partySizeTextView = (TextView) ((RecyclerView.f0) this).itemView.findViewById(j2.finder_detail_party_size);
            this.statusTextView = (TextView) ((RecyclerView.f0) this).itemView.findViewById(j2.finder_detail_closed);
            this.titleSectionButton = (Button) ((RecyclerView.f0) this).itemView.findViewById(j2.finder_detail_title_section_button);
        }
    }

    @Inject
    public b1(qs.v vVar, Context context, LiveConfigurations liveConfigurations, bp.l lVar, qm.j jVar) {
        this.facilityStatusRule = vVar;
        this.context = context;
        this.analyticsHelper = jVar;
        this.glueTextUtil = lVar;
        try {
            this.finderDetailStrings = liveConfigurations.getFinderConfiguration().getStrings().getDetailStrings();
        } catch (NullPointerException unused) {
            this.finderDetailStrings = new HashMap();
        }
    }

    /* JADX WARN: Code duplicated, block: B:15:0x00ac  */
    @Override // com.disney.wdpro.commons.adapter.c
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(a aVar, TitleItem titleItem) {
        zs.n finderDetailViewModel = titleItem.getFinderDetailViewModel();
        au.x xVarN = finderDetailViewModel.n();
        ws.i iVarO = finderDetailViewModel.m().o();
        ws.g gVarM = finderDetailViewModel.m().m();
        aVar.nameTextView.setText(!TextUtils.isEmpty(finderDetailViewModel.l()) ? finderDetailViewModel.l() : xVarN.getName());
        aVar.iconTextView.setText(xVarN.M1(this.context));
        aVar.iconTextView.setTextColor(androidx.core.content.a.getColor(this.context, f2.finder_icon));
        CharSequence charSequenceC = this.facilityStatusRule.c(finderDetailViewModel.n(), iVarO, new ws.g(xVarN.getId(), finderDetailViewModel.m().l()));
        if (charSequenceC.length() != 0) {
            aVar.statusTextView.setText(charSequenceC);
            aVar.statusTextView.setVisibility(0);
        } else {
            aVar.statusTextView.setVisibility(8);
        }
        if (xVarN instanceof au.v) {
            au.v vVar = (au.v) xVarN;
            if (TextUtils.isEmpty(vVar.h())) {
                aVar.sponsorTextView.setVisibility(8);
            } else {
                aVar.sponsorTextView.setText(vVar.h());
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
            String strJ = iVarO.j(xVarN);
            String strC = this.glueTextUtil.c(this.context.getString(n2.cb_finder_wait_times_text));
            if (xVarN.getType() == Facility.FacilityDataType.DINING || xVarN.getType() == Facility.FacilityDataType.DINING_EVENT) {
                strC = this.glueTextUtil.c(this.context.getString(n2.cb_finder_estimated_times_text));
                aVar.partySizeTextView.setText(this.finderDetailStrings.get(FinderConfigurationModel.BASE_PARTY_KEY));
                aVar.partySizeTextView.setVisibility(0);
            } else {
                aVar.partySizeTextView.setVisibility(8);
            }
            aVar.waitTimesTextView.setText(new SpannableStringBuilder(r4.b.a(String.format(strC, strJ), 0)));
            aVar.waitTimesTextView.setVisibility(0);
        }
        finderDetailViewModel.f();
        aVar.titleSectionButton.setVisibility(8);
    }

    @Override // com.disney.wdpro.commons.adapter.c
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public a onCreateViewHolder(ViewGroup viewGroup) {
        return new a(viewGroup);
    }
}
