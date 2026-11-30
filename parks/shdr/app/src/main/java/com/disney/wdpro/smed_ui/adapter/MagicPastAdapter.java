package com.disney.wdpro.smed_ui.adapter;

import android.content.Context;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.disney.wdpro.facility.dao.FacilityDAO;
import com.disney.wdpro.facility.model.Facility;
import com.disney.wdpro.park.fragments.MyFavoriteFragment;
import com.disney.wdpro.smed_ui.R;
import com.disney.wdpro.smed_ui.service.model.Experience;
import com.disney.wdpro.smed_ui.service.model.LuckyDrawMagicPrizeDetail;
import com.disney.wdpro.smed_ui.service.model.PartyGuest;
import com.disney.wdpro.smed_ui.utils.Utils;
import com.disney.wdpro.support.views.DebouncedOnClickListener;
import com.google.android.exoplayer2.source.rtsp.RtspHeaders;
import java.text.ParseException;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010!\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B=\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00020\b\u0012\u000e\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\n\u0012\u0006\u0010\f\u001a\u00020\r¢\u0006\u0004\b\u000e\u0010\u000fJ\u0018\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u0006H\u0016J \u0010\u0017\u001a\u00020\u00132\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u001b\u001a\u00020\u000bH\u0002R\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0016\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001c"}, d2 = {"Lcom/disney/wdpro/smed_ui/adapter/MagicPastAdapter;", "Lcom/disney/wdpro/smed_ui/adapter/BaseAdapter;", "Lcom/disney/wdpro/smed_ui/service/model/LuckyDrawMagicPrizeDetail;", "context", "Landroid/content/Context;", "layoutRes", "", "data", "", "timeBasedReasonCodesList", "", "", "facilityDao", "Lcom/disney/wdpro/facility/dao/FacilityDAO;", "<init>", "(Landroid/content/Context;ILjava/util/List;Ljava/util/List;Lcom/disney/wdpro/facility/dao/FacilityDAO;)V", "getContext", "()Landroid/content/Context;", "convert", "", "holder", "Lcom/disney/wdpro/smed_ui/adapter/BaseHolder;", MyFavoriteFragment.MY_FAVORITE_FRAGMENT_POSITION, "setDateFormat", "title", "Landroid/widget/TextView;", "subtitle", RtspHeaders.DATE, "smed-ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class MagicPastAdapter extends BaseAdapter<LuckyDrawMagicPrizeDetail> {
    private final Context context;
    private final FacilityDAO facilityDao;
    private final List<String> timeBasedReasonCodesList;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MagicPastAdapter(Context context, int i, List<LuckyDrawMagicPrizeDetail> data, List<String> list, FacilityDAO facilityDao) {
        super(context, i, data);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(facilityDao, "facilityDao");
        this.context = context;
        this.timeBasedReasonCodesList = list;
        this.facilityDao = facilityDao;
    }

    private final void setDateFormat(TextView title, TextView subtitle, String date) {
        Utils utils = Utils.INSTANCE;
        title.setText(utils.getWeek(this.context, date));
        subtitle.setText(utils.getMonth(this.context, date));
    }

    @Override // com.disney.wdpro.smed_ui.adapter.BaseAdapter
    public void convert(BaseHolder holder, int position) throws ParseException {
        String detailImageUrl;
        String endDateTime;
        String startDateTime;
        List<PartyGuest> partyGuests;
        Intrinsics.checkNotNullParameter(holder, "holder");
        LinearLayout linearLayout = (LinearLayout) holder.getView(R.id.item_layout);
        LinearLayout linearLayout2 = (LinearLayout) holder.getView(R.id.title_linear_layout);
        TextView textView = (TextView) holder.getView(R.id.title_text_view);
        TextView textView2 = (TextView) holder.getView(R.id.data_text_view);
        ImageView imageView = (ImageView) holder.getView(R.id.result_image);
        ImageView imageView2 = (ImageView) holder.getView(R.id.place_holder_icon);
        TextView textView3 = (TextView) holder.getView(R.id.result_name);
        LinearLayout linearLayout3 = (LinearLayout) holder.getView(R.id.winner_linear_layout);
        TextView textView4 = (TextView) holder.getView(R.id.winner_text_view);
        LinearLayout linearLayout4 = (LinearLayout) holder.getView(R.id.bundle_linear_layout);
        TextView textView5 = (TextView) holder.getView(R.id.party_size_text_view);
        TextView textView6 = (TextView) holder.getView(R.id.date_name_text_view);
        TextView textView7 = (TextView) holder.getView(R.id.magical_date_text_view);
        Button button = (Button) holder.getView(R.id.result_redeem);
        Experience experience = getData().get(position).getExperiences().get(0);
        Integer numValueOf = null;
        Facility facilityFuzzyFindWithId = this.facilityDao.fuzzyFindWithId(experience != null ? experience.getFacility() : null);
        Utils utils = Utils.INSTANCE;
        Context context = this.context;
        if (facilityFuzzyFindWithId == null || (detailImageUrl = facilityFuzzyFindWithId.getDetailImageUrl()) == null) {
            detailImageUrl = "";
        }
        utils.setScaledImage(context, linearLayout, detailImageUrl, imageView, imageView2, this.context.getDrawable(R.drawable.place_holder_bg));
        textView3.setText(facilityFuzzyFindWithId != null ? facilityFuzzyFindWithId.getName() : null);
        if (getData().get(position).getPartyGuests().size() > 1) {
            linearLayout4.setVisibility(0);
            linearLayout3.setVisibility(8);
            LuckyDrawMagicPrizeDetail luckyDrawMagicPrizeDetail = getData().get(position);
            if (luckyDrawMagicPrizeDetail != null && (partyGuests = luckyDrawMagicPrizeDetail.getPartyGuests()) != null) {
                numValueOf = Integer.valueOf(partyGuests.size());
            }
            textView5.setText(String.valueOf(numValueOf));
        } else {
            linearLayout3.setVisibility(0);
            linearLayout4.setVisibility(8);
            textView4.setText(utils.getDisplayName(this.context, getData().get(position).getTicketName(), getData().get(position).getPartyGuests().get(0).getGuestId()));
        }
        Context context2 = this.context;
        List<String> list = this.timeBasedReasonCodesList;
        String reason = getData().get(position).getReason();
        LuckyDrawMagicPrizeDetail luckyDrawMagicPrizeDetail2 = getData().get(position);
        String str = (luckyDrawMagicPrizeDetail2 == null || (startDateTime = luckyDrawMagicPrizeDetail2.getStartDateTime()) == null) ? "" : startDateTime;
        LuckyDrawMagicPrizeDetail luckyDrawMagicPrizeDetail3 = getData().get(position);
        utils.setMagicalPrizeTimeInfo(context2, textView6, textView7, list, reason, str, (luckyDrawMagicPrizeDetail3 == null || (endDateTime = luckyDrawMagicPrizeDetail3.getEndDateTime()) == null) ? "" : endDateTime);
        if (position == 0) {
            linearLayout2.setVisibility(0);
            setDateFormat(textView, textView2, getData().get(0).getStartDateTime());
        } else {
            linearLayout2.setVisibility(8);
        }
        button.setEnabled(false);
        utils.setButtonStates(this.context, button, getData().get(position).getPartyGuests().get(0).getStatus(), getData().get(position).getPartyGuests().get(0).getCanRedeem());
        button.setOnClickListener(new DebouncedOnClickListener() { // from class: com.disney.wdpro.smed_ui.adapter.MagicPastAdapter.convert.1
            @Override // com.disney.wdpro.support.views.DebouncedOnClickListener
            public void onDebouncedClick(View v) {
                Intrinsics.checkNotNullParameter(v, "v");
            }
        });
    }

    public final Context getContext() {
        return this.context;
    }
}
