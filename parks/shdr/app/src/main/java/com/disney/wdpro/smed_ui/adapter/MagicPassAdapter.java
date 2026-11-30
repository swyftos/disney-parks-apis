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
import com.disney.wdpro.smed_ui.utils.HarmonyConstantsKt;
import com.disney.wdpro.smed_ui.utils.OnActionClickListener;
import com.disney.wdpro.smed_ui.utils.Utils;
import com.disney.wdpro.support.views.DebouncedOnClickListener;
import java.text.ParseException;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010!\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001BE\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00020\b\u0012\u000e\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\n\u0012\u0006\u0010\f\u001a\u00020\r\u0012\u0006\u0010\u000e\u001a\u00020\u000f¢\u0006\u0004\b\u0010\u0010\u0011J\u0018\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u0006H\u0016R\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0016\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\u000e\u001a\u00020\u000f¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u001b"}, d2 = {"Lcom/disney/wdpro/smed_ui/adapter/MagicPassAdapter;", "Lcom/disney/wdpro/smed_ui/adapter/BaseAdapter;", "Lcom/disney/wdpro/smed_ui/service/model/LuckyDrawMagicPrizeDetail;", "context", "Landroid/content/Context;", "layoutRes", "", "data", "", "timeBasedReasonCodesList", "", "", "facilityDao", "Lcom/disney/wdpro/facility/dao/FacilityDAO;", "magicPassOnActionClickListener", "Lcom/disney/wdpro/smed_ui/utils/OnActionClickListener;", "<init>", "(Landroid/content/Context;ILjava/util/List;Ljava/util/List;Lcom/disney/wdpro/facility/dao/FacilityDAO;Lcom/disney/wdpro/smed_ui/utils/OnActionClickListener;)V", "getContext", "()Landroid/content/Context;", "getMagicPassOnActionClickListener", "()Lcom/disney/wdpro/smed_ui/utils/OnActionClickListener;", "convert", "", "holder", "Lcom/disney/wdpro/smed_ui/adapter/BaseHolder;", MyFavoriteFragment.MY_FAVORITE_FRAGMENT_POSITION, "smed-ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class MagicPassAdapter extends BaseAdapter<LuckyDrawMagicPrizeDetail> {
    private final Context context;
    private final FacilityDAO facilityDao;
    private final OnActionClickListener magicPassOnActionClickListener;
    private final List<String> timeBasedReasonCodesList;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MagicPassAdapter(Context context, int i, List<LuckyDrawMagicPrizeDetail> data, List<String> list, FacilityDAO facilityDao, OnActionClickListener magicPassOnActionClickListener) {
        super(context, i, data);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(facilityDao, "facilityDao");
        Intrinsics.checkNotNullParameter(magicPassOnActionClickListener, "magicPassOnActionClickListener");
        this.context = context;
        this.timeBasedReasonCodesList = list;
        this.facilityDao = facilityDao;
        this.magicPassOnActionClickListener = magicPassOnActionClickListener;
    }

    @Override // com.disney.wdpro.smed_ui.adapter.BaseAdapter
    public void convert(BaseHolder holder, final int position) throws ParseException {
        String detailImageUrl;
        String endDateTime;
        String startDateTime;
        List<PartyGuest> partyGuests;
        Intrinsics.checkNotNullParameter(holder, "holder");
        LinearLayout linearLayout = (LinearLayout) holder.getView(R.id.item_layout);
        ImageView imageView = (ImageView) holder.getView(R.id.result_image);
        ImageView imageView2 = (ImageView) holder.getView(R.id.place_holder_icon);
        TextView textView = (TextView) holder.getView(R.id.result_name);
        LinearLayout linearLayout2 = (LinearLayout) holder.getView(R.id.winner_linear_layout);
        TextView textView2 = (TextView) holder.getView(R.id.winner_text_view);
        LinearLayout linearLayout3 = (LinearLayout) holder.getView(R.id.bundle_linear_layout);
        TextView textView3 = (TextView) holder.getView(R.id.party_size_text_view);
        TextView textView4 = (TextView) holder.getView(R.id.date_name_text_view);
        TextView textView5 = (TextView) holder.getView(R.id.magical_date_text_view);
        Button button = (Button) holder.getView(R.id.result_redeem);
        Experience experience = getData().get(position).getExperiences().get(0);
        Facility facilityFuzzyFindWithId = this.facilityDao.fuzzyFindWithId(experience != null ? experience.getFacility() : null);
        Utils utils = Utils.INSTANCE;
        Context context = this.context;
        if (facilityFuzzyFindWithId == null || (detailImageUrl = facilityFuzzyFindWithId.getDetailImageUrl()) == null) {
            detailImageUrl = "";
        }
        utils.setScaledImage(context, linearLayout, detailImageUrl, imageView, imageView2, this.context.getDrawable(R.drawable.place_holder_bg));
        if (facilityFuzzyFindWithId == null) {
            getData().get(position).getPartyGuests().get(0).setStatus(HarmonyConstantsKt.LUCKY_DRAW_STATUS_EXCEPTION);
        }
        textView.setText(facilityFuzzyFindWithId != null ? facilityFuzzyFindWithId.getName() : null);
        if (getData().get(position).getPartyGuests().size() > 1) {
            linearLayout2.setVisibility(8);
            linearLayout3.setVisibility(0);
            LuckyDrawMagicPrizeDetail luckyDrawMagicPrizeDetail = getData().get(position);
            textView3.setText(String.valueOf((luckyDrawMagicPrizeDetail == null || (partyGuests = luckyDrawMagicPrizeDetail.getPartyGuests()) == null) ? null : Integer.valueOf(partyGuests.size())));
            String status = getData().get(position).getPartyGuests().get(0).getStatus();
            boolean canRedeem = getData().get(position).getPartyGuests().get(0).getCanRedeem();
            int size = getData().get(position).getPartyGuests().size();
            for (int i = 0; i < size; i++) {
                PartyGuest partyGuest = getData().get(position).getPartyGuests().get(i);
                if (StringsKt.equals(HarmonyConstantsKt.LUCKY_DRAW_STATUS_BOOKED, partyGuest != null ? partyGuest.getStatus() : null, true)) {
                    status = HarmonyConstantsKt.LUCKY_DRAW_STATUS_BOOKED;
                }
                if (getData().get(position).getPartyGuests().get(i).getCanRedeem()) {
                    canRedeem = true;
                }
            }
            Utils.INSTANCE.setButtonStates(this.context, button, status, canRedeem);
        } else {
            linearLayout2.setVisibility(0);
            linearLayout3.setVisibility(8);
            textView2.setText(utils.getDisplayName(this.context, getData().get(position).getTicketName(), getData().get(position).getPartyGuests().get(0).getGuestId()));
            utils.setButtonStates(this.context, button, getData().get(position).getPartyGuests().get(0).getStatus(), getData().get(position).getPartyGuests().get(0).getCanRedeem());
        }
        Utils utils2 = Utils.INSTANCE;
        Context context2 = this.context;
        List<String> list = this.timeBasedReasonCodesList;
        String reason = getData().get(position).getReason();
        LuckyDrawMagicPrizeDetail luckyDrawMagicPrizeDetail2 = getData().get(position);
        String str = (luckyDrawMagicPrizeDetail2 == null || (startDateTime = luckyDrawMagicPrizeDetail2.getStartDateTime()) == null) ? "" : startDateTime;
        LuckyDrawMagicPrizeDetail luckyDrawMagicPrizeDetail3 = getData().get(position);
        utils2.setMagicalPrizeTimeInfo(context2, textView4, textView5, list, reason, str, (luckyDrawMagicPrizeDetail3 == null || (endDateTime = luckyDrawMagicPrizeDetail3.getEndDateTime()) == null) ? "" : endDateTime);
        button.setOnClickListener(new DebouncedOnClickListener() { // from class: com.disney.wdpro.smed_ui.adapter.MagicPassAdapter.convert.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1500L);
            }

            @Override // com.disney.wdpro.support.views.DebouncedOnClickListener
            public void onDebouncedClick(View v) {
                Intrinsics.checkNotNullParameter(v, "v");
                MagicPassAdapter.this.getMagicPassOnActionClickListener().onRedeemClick(position);
            }
        });
    }

    public final Context getContext() {
        return this.context;
    }

    public final OnActionClickListener getMagicPassOnActionClickListener() {
        return this.magicPassOnActionClickListener;
    }
}
