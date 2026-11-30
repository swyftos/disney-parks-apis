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
import com.disney.wdpro.smed_ui.service.model.CurrentPrize;
import com.disney.wdpro.smed_ui.service.model.Experience;
import com.disney.wdpro.smed_ui.service.model.PartyGuest;
import com.disney.wdpro.smed_ui.utils.HarmonyConstantsKt;
import com.disney.wdpro.smed_ui.utils.OnActionClickListener;
import com.disney.wdpro.smed_ui.utils.Utils;
import com.disney.wdpro.support.acp.ACPUtils;
import com.disney.wdpro.support.acp.model.HarmonyWallpaper;
import com.disney.wdpro.support.views.DebouncedOnClickListener;
import com.google.android.exoplayer2.source.rtsp.RtspHeaders;
import java.text.ParseException;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
@Metadata(d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010!\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001.BU\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00020\b\u0012\u0006\u0010\t\u001a\u00020\n\u0012\u000e\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\f\u0012\u0006\u0010\u000e\u001a\u00020\u000f\u0012\u0006\u0010\u0010\u001a\u00020\u0011\u0012\u0006\u0010\u0012\u001a\u00020\u0013¢\u0006\u0004\b\u0014\u0010\u0015J\u0018\u0010 \u001a\u00020!2\u0006\u0010\"\u001a\u00020#2\u0006\u0010$\u001a\u00020\u0006H\u0016J \u0010%\u001a\u00020!2\u0006\u0010&\u001a\u00020'2\u0006\u0010(\u001a\u00020'2\u0006\u0010)\u001a\u00020\rH\u0002J\u0018\u0010*\u001a\u00020!2\u0006\u0010+\u001a\u00020\r2\u0006\u0010,\u001a\u00020-H\u0002R\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u000e\u0010\t\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u000e\u001a\u00020\u000fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001bR\u0011\u0010\u0010\u001a\u00020\u0011¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001dR\u0011\u0010\u0012\u001a\u00020\u0013¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001f¨\u0006/"}, d2 = {"Lcom/disney/wdpro/smed_ui/adapter/CurrentPrizeHistoryAdapter;", "Lcom/disney/wdpro/smed_ui/adapter/BaseAdapter;", "Lcom/disney/wdpro/smed_ui/service/model/CurrentPrize;", "context", "Landroid/content/Context;", "layoutRes", "", "data", "", "facilityDao", "Lcom/disney/wdpro/facility/dao/FacilityDAO;", "timeBasedReasonCodesList", "", "", "currentPrizeHistoryAdapterListener", "Lcom/disney/wdpro/smed_ui/adapter/CurrentPrizeHistoryAdapter$CurrentPrizeHistoryAdapterListener;", "magicPassOnActionClickListener", "Lcom/disney/wdpro/smed_ui/utils/OnActionClickListener;", "acpUtils", "Lcom/disney/wdpro/support/acp/ACPUtils;", "<init>", "(Landroid/content/Context;ILjava/util/List;Lcom/disney/wdpro/facility/dao/FacilityDAO;Ljava/util/List;Lcom/disney/wdpro/smed_ui/adapter/CurrentPrizeHistoryAdapter$CurrentPrizeHistoryAdapterListener;Lcom/disney/wdpro/smed_ui/utils/OnActionClickListener;Lcom/disney/wdpro/support/acp/ACPUtils;)V", "getContext", "()Landroid/content/Context;", "getCurrentPrizeHistoryAdapterListener", "()Lcom/disney/wdpro/smed_ui/adapter/CurrentPrizeHistoryAdapter$CurrentPrizeHistoryAdapterListener;", "setCurrentPrizeHistoryAdapterListener", "(Lcom/disney/wdpro/smed_ui/adapter/CurrentPrizeHistoryAdapter$CurrentPrizeHistoryAdapterListener;)V", "getMagicPassOnActionClickListener", "()Lcom/disney/wdpro/smed_ui/utils/OnActionClickListener;", "getAcpUtils", "()Lcom/disney/wdpro/support/acp/ACPUtils;", "convert", "", "holder", "Lcom/disney/wdpro/smed_ui/adapter/BaseHolder;", MyFavoriteFragment.MY_FAVORITE_FRAGMENT_POSITION, "setDateFormat", "title", "Landroid/widget/TextView;", "subtitle", RtspHeaders.DATE, "setButtonStatus", "status", "redeem", "Landroid/widget/Button;", "CurrentPrizeHistoryAdapterListener", "smed-ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class CurrentPrizeHistoryAdapter extends BaseAdapter<CurrentPrize> {
    private final ACPUtils acpUtils;
    private final Context context;
    private CurrentPrizeHistoryAdapterListener currentPrizeHistoryAdapterListener;
    private final FacilityDAO facilityDao;
    private final OnActionClickListener magicPassOnActionClickListener;
    private final List<String> timeBasedReasonCodesList;

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u001c\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005H&¨\u0006\u0007À\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/smed_ui/adapter/CurrentPrizeHistoryAdapter$CurrentPrizeHistoryAdapterListener;", "", "navigateToWallPaperActivity", "", "downloadUrl", "", "recordDate", "smed-ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public interface CurrentPrizeHistoryAdapterListener {
        void navigateToWallPaperActivity(String downloadUrl, String recordDate);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CurrentPrizeHistoryAdapter(Context context, int i, List<CurrentPrize> data, FacilityDAO facilityDao, List<String> list, CurrentPrizeHistoryAdapterListener currentPrizeHistoryAdapterListener, OnActionClickListener magicPassOnActionClickListener, ACPUtils acpUtils) {
        super(context, i, data);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(facilityDao, "facilityDao");
        Intrinsics.checkNotNullParameter(currentPrizeHistoryAdapterListener, "currentPrizeHistoryAdapterListener");
        Intrinsics.checkNotNullParameter(magicPassOnActionClickListener, "magicPassOnActionClickListener");
        Intrinsics.checkNotNullParameter(acpUtils, "acpUtils");
        this.context = context;
        this.facilityDao = facilityDao;
        this.timeBasedReasonCodesList = list;
        this.currentPrizeHistoryAdapterListener = currentPrizeHistoryAdapterListener;
        this.magicPassOnActionClickListener = magicPassOnActionClickListener;
        this.acpUtils = acpUtils;
    }

    private final void setButtonStatus(String status, Button redeem) {
        String upperCase = status.toUpperCase();
        Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
        if (upperCase == null) {
            upperCase = "";
        }
        int iHashCode = upperCase.hashCode();
        if (iHashCode != -591252731) {
            if (iHashCode != 2408251) {
                if (iHashCode == 1964909896 && upperCase.equals(HarmonyConstantsKt.LUCKY_DRAW_STATUS_BOOKED)) {
                    redeem.setText(this.context.getString(R.string.harmony_redeem));
                    redeem.setEnabled(true);
                    redeem.setBackground(this.context.getDrawable(R.drawable.redeem_selector));
                    return;
                }
            } else if (upperCase.equals(HarmonyConstantsKt.LUCKY_DRAW_STATUS_REDEEMEDS)) {
                redeem.setText(this.context.getString(R.string.harmony_redeemed));
                redeem.setEnabled(false);
                redeem.setBackground(this.context.getDrawable(R.drawable.redeemed_button_bg));
                return;
            }
        } else if (upperCase.equals(HarmonyConstantsKt.LUCKY_DRAW_STATUS_EXPIRED)) {
            redeem.setText(this.context.getString(R.string.harmony_expired));
            redeem.setEnabled(false);
            redeem.setBackground(this.context.getDrawable(R.drawable.redeemed_button_bg));
            return;
        }
        redeem.setText(this.context.getString(R.string.harmony_expired));
        redeem.setEnabled(false);
        redeem.setBackground(this.context.getDrawable(R.drawable.redeemed_button_bg));
    }

    private final void setDateFormat(TextView title, TextView subtitle, String date) {
        title.setText(this.context.getString(R.string.harmony_title_date_format));
        subtitle.setText(Utils.INSTANCE.getMonth(this.context, date));
    }

    /* JADX WARN: Code duplicated, block: B:26:0x01a0  */
    /* JADX WARN: Code duplicated, block: B:27:0x01a5  */
    /* JADX WARN: Code duplicated, block: B:34:0x01bf  */
    /* JADX WARN: Code duplicated, block: B:41:0x01f2  */
    /* JADX WARN: Code duplicated, block: B:42:0x01f7  */
    /* JADX WARN: Code duplicated, block: B:45:0x0206  */
    /* JADX WARN: Code duplicated, block: B:47:0x0215  */
    /* JADX WARN: Code duplicated, block: B:48:0x021e  */
    /* JADX WARN: Code duplicated, block: B:51:0x0250  */
    /* JADX WARN: Code duplicated, block: B:53:0x025c  */
    /* JADX WARN: Code duplicated, block: B:54:0x0261  */
    /* JADX WARN: Code duplicated, block: B:57:0x026c  */
    /* JADX WARN: Code duplicated, block: B:60:0x027d  */
    /* JADX WARN: Code duplicated, block: B:63:0x0289  */
    /* JADX WARN: Code duplicated, block: B:66:0x02de  */
    /* JADX WARN: Code duplicated, block: B:67:0x02e1  */
    /* JADX WARN: Code duplicated, block: B:70:0x02e9  */
    /* JADX WARN: Code duplicated, block: B:71:0x02f0  */
    /* JADX WARN: Code duplicated, block: B:86:0x027e A[SYNTHETIC] */
    @Override // com.disney.wdpro.smed_ui.adapter.BaseAdapter
    public void convert(BaseHolder holder, final int position) throws ParseException {
        Experience experience;
        String facility;
        Facility facilityFuzzyFindWithId;
        Utils utils;
        String detailImageUrl;
        CurrentPrize currentPrize;
        String name;
        String startDateTime;
        String str;
        String endDateTime;
        String str2;
        List<PartyGuest> partyGuests;
        Integer numValueOf;
        String status;
        int size;
        boolean z;
        int i;
        PartyGuest partyGuest;
        String status2;
        PartyGuest partyGuest2;
        CurrentPrize currentPrize2;
        String imageUrl;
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
        CurrentPrize currentPrize3 = getData().get(position);
        String str3 = "";
        if (StringsKt.equals(HarmonyConstantsKt.LUCKY_DRAW_HISTORY_SINGLE, currentPrize3.getPrizeCode(), true)) {
            experience = currentPrize3.getExperiences().get(0);
            if (experience != null) {
                facility = experience.getFacility();
            } else {
                facility = null;
            }
            facilityFuzzyFindWithId = this.facilityDao.fuzzyFindWithId(facility);
            utils = Utils.INSTANCE;
            Context context = this.context;
            if (facilityFuzzyFindWithId != null || (detailImageUrl = facilityFuzzyFindWithId.getDetailImageUrl()) == null) {
                detailImageUrl = "";
            }
            currentPrize = currentPrize3;
            utils.setScaledImage(context, linearLayout, detailImageUrl, imageView, imageView2, this.context.getDrawable(R.drawable.place_holder_bg));
            if (facilityFuzzyFindWithId == null && (partyGuest2 = currentPrize.getPartyGuests().get(0)) != null) {
                partyGuest2.setStatus(HarmonyConstantsKt.LUCKY_DRAW_STATUS_EXCEPTION);
            }
            if (facilityFuzzyFindWithId != null) {
                name = facilityFuzzyFindWithId.getName();
            } else {
                name = null;
            }
            textView3.setText(name);
            if (currentPrize.getPartyGuests().size() > 1) {
                linearLayout3.setVisibility(8);
                linearLayout4.setVisibility(0);
                partyGuests = currentPrize.getPartyGuests();
                if (partyGuests != null) {
                    numValueOf = Integer.valueOf(partyGuests.size());
                } else {
                    numValueOf = null;
                }
                textView5.setText(String.valueOf(numValueOf));
                status = currentPrize.getPartyGuests().get(0).getStatus();
                boolean canRedeem = currentPrize.getPartyGuests().get(0).getCanRedeem();
                size = currentPrize.getPartyGuests().size();
                z = canRedeem;
                for (i = 0; i < size; i++) {
                    partyGuest = currentPrize.getPartyGuests().get(i);
                    if (partyGuest != null) {
                        status2 = partyGuest.getStatus();
                    } else {
                        status2 = null;
                    }
                    if (StringsKt.equals(HarmonyConstantsKt.LUCKY_DRAW_STATUS_BOOKED, status2, true)) {
                        status = HarmonyConstantsKt.LUCKY_DRAW_STATUS_BOOKED;
                    }
                    if (currentPrize.getPartyGuests().get(i).getCanRedeem()) {
                        z = true;
                    }
                }
                Utils.INSTANCE.setButtonStates(this.context, button, status, z);
            } else {
                linearLayout3.setVisibility(0);
                linearLayout4.setVisibility(8);
                textView4.setText(utils.getDisplayName(this.context, currentPrize.getTicketName(), currentPrize.getPartyGuests().get(0).getGuestId()));
                utils.setButtonStates(this.context, button, currentPrize.getPartyGuests().get(0).getStatus(), currentPrize.getPartyGuests().get(0).getCanRedeem());
            }
            Utils utils2 = Utils.INSTANCE;
            Context context2 = this.context;
            List<String> list = this.timeBasedReasonCodesList;
            String reason = currentPrize.getReason();
            startDateTime = currentPrize.getStartDateTime();
            if (startDateTime == null) {
                str = "";
            } else {
                str = startDateTime;
            }
            endDateTime = currentPrize.getEndDateTime();
            if (endDateTime == null) {
                str2 = "";
            } else {
                str2 = endDateTime;
            }
            utils2.setMagicalPrizeTimeInfo(context2, textView6, textView7, list, reason, str, str2);
        } else if (StringsKt.equals(HarmonyConstantsKt.LUCKY_DRAW_HISTORY_BUNDLE, currentPrize3.getPrizeCode(), true)) {
            imageView = imageView;
            experience = currentPrize3.getExperiences().get(0);
            if (experience != null) {
                facility = experience.getFacility();
            } else {
                facility = null;
            }
            facilityFuzzyFindWithId = this.facilityDao.fuzzyFindWithId(facility);
            utils = Utils.INSTANCE;
            Context context3 = this.context;
            if (facilityFuzzyFindWithId != null) {
                detailImageUrl = "";
            } else {
                detailImageUrl = "";
            }
            currentPrize = currentPrize3;
            utils.setScaledImage(context3, linearLayout, detailImageUrl, imageView, imageView2, this.context.getDrawable(R.drawable.place_holder_bg));
            if (facilityFuzzyFindWithId == null) {
                partyGuest2.setStatus(HarmonyConstantsKt.LUCKY_DRAW_STATUS_EXCEPTION);
            }
            if (facilityFuzzyFindWithId != null) {
                name = facilityFuzzyFindWithId.getName();
            } else {
                name = null;
            }
            textView3.setText(name);
            if (currentPrize.getPartyGuests().size() > 1) {
                linearLayout3.setVisibility(8);
                linearLayout4.setVisibility(0);
                partyGuests = currentPrize.getPartyGuests();
                if (partyGuests != null) {
                    numValueOf = Integer.valueOf(partyGuests.size());
                } else {
                    numValueOf = null;
                }
                textView5.setText(String.valueOf(numValueOf));
                status = currentPrize.getPartyGuests().get(0).getStatus();
                boolean canRedeem2 = currentPrize.getPartyGuests().get(0).getCanRedeem();
                size = currentPrize.getPartyGuests().size();
                z = canRedeem2;
                while (i < size) {
                    partyGuest = currentPrize.getPartyGuests().get(i);
                    if (partyGuest != null) {
                        status2 = partyGuest.getStatus();
                    } else {
                        status2 = null;
                    }
                    if (StringsKt.equals(HarmonyConstantsKt.LUCKY_DRAW_STATUS_BOOKED, status2, true)) {
                        status = HarmonyConstantsKt.LUCKY_DRAW_STATUS_BOOKED;
                    }
                    if (currentPrize.getPartyGuests().get(i).getCanRedeem()) {
                        z = true;
                    }
                }
                Utils.INSTANCE.setButtonStates(this.context, button, status, z);
            } else {
                linearLayout3.setVisibility(0);
                linearLayout4.setVisibility(8);
                textView4.setText(utils.getDisplayName(this.context, currentPrize.getTicketName(), currentPrize.getPartyGuests().get(0).getGuestId()));
                utils.setButtonStates(this.context, button, currentPrize.getPartyGuests().get(0).getStatus(), currentPrize.getPartyGuests().get(0).getCanRedeem());
            }
            Utils utils3 = Utils.INSTANCE;
            Context context4 = this.context;
            List<String> list2 = this.timeBasedReasonCodesList;
            String reason2 = currentPrize.getReason();
            startDateTime = currentPrize.getStartDateTime();
            if (startDateTime == null) {
                str = "";
            } else {
                str = startDateTime;
            }
            endDateTime = currentPrize.getEndDateTime();
            if (endDateTime == null) {
                str2 = "";
            } else {
                str2 = endDateTime;
            }
            utils3.setMagicalPrizeTimeInfo(context4, textView6, textView7, list2, reason2, str, str2);
        } else {
            linearLayout3.setVisibility(0);
            linearLayout4.setVisibility(8);
            textView3.setText(currentPrize3.getName());
            textView5.setText(currentPrize3.getVid());
            textView6.setText(this.context.getString(R.string.harmony_valid_util));
            Utils utils4 = Utils.INSTANCE;
            textView4.setText(utils4.getDisplayName(this.context, currentPrize3.getTicketName(), currentPrize3.getVid()));
            if (StringsKt.equals(HarmonyConstantsKt.LUCKY_RESULT_GENERAL, currentPrize3.getPrizeCategory(), true) && StringsKt.equals(HarmonyConstantsKt.LUCKYHISTORYTYPE, currentPrize3.getPrizeType(), true)) {
                Context context5 = this.context;
                HarmonyWallpaper.ThumbImage wallpaperThumbImage = this.acpUtils.getHarmonyWallPaper().getWallpaperThumbImage();
                if (wallpaperThumbImage != null && (imageUrl = wallpaperThumbImage.getImageUrl()) != null) {
                    str3 = imageUrl;
                }
                currentPrize2 = currentPrize3;
                utils4.setScaledImage(context5, linearLayout, str3, imageView, imageView2, this.context.getDrawable(R.drawable.wallpapericon));
                imageView2.setVisibility(8);
                textView7.setVisibility(8);
                textView6.setVisibility(8);
                button.setText(this.context.getString(R.string.harmony_download));
            } else {
                currentPrize2 = currentPrize3;
                utils4.setScaledImage(this.context, linearLayout, currentPrize2.getIcon(), imageView, imageView2, this.context.getDrawable(R.drawable.placeholder));
                Context context6 = this.context;
                String endTime = currentPrize2.getEndTime();
                if (endTime == null) {
                    endTime = "";
                }
                textView7.setText(utils4.getDate(context6, endTime));
                button.setText(this.context.getString(R.string.harmony_redeem));
                setButtonStatus(currentPrize2.getStatus(), button);
            }
            currentPrize = currentPrize2;
        }
        if (currentPrize.getIsTitle() && StringsKt.equals(HarmonyConstantsKt.LUCKY_DRAW_HISTORY_SINGLE, currentPrize.getPrizeCode(), true)) {
            setDateFormat(textView, textView2, currentPrize.getStartDateTime());
            linearLayout2.setVisibility(0);
        } else if (currentPrize.getIsTitle()) {
            setDateFormat(textView, textView2, currentPrize.getRecordDate());
            linearLayout2.setVisibility(0);
        } else {
            linearLayout2.setVisibility(8);
        }
        final CurrentPrize currentPrize4 = currentPrize;
        button.setOnClickListener(new DebouncedOnClickListener() { // from class: com.disney.wdpro.smed_ui.adapter.CurrentPrizeHistoryAdapter.convert.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1500L);
            }

            @Override // com.disney.wdpro.support.views.DebouncedOnClickListener
            public void onDebouncedClick(View v) {
                Intrinsics.checkNotNullParameter(v, "v");
                CurrentPrize currentPrize5 = currentPrize4;
                if (StringsKt.equals(HarmonyConstantsKt.LUCKY_RESULT_GENERAL, currentPrize5 != null ? currentPrize5.getPrizeCategory() : null, true)) {
                    CurrentPrize currentPrize6 = currentPrize4;
                    if (StringsKt.equals(HarmonyConstantsKt.LUCKYHISTORYTYPE, currentPrize6 != null ? currentPrize6.getPrizeType() : null, true)) {
                        CurrentPrizeHistoryAdapterListener currentPrizeHistoryAdapterListener = this.getCurrentPrizeHistoryAdapterListener();
                        CurrentPrize currentPrize7 = currentPrize4;
                        String downloadUrl = currentPrize7 != null ? currentPrize7.getDownloadUrl() : null;
                        CurrentPrize currentPrize8 = currentPrize4;
                        currentPrizeHistoryAdapterListener.navigateToWallPaperActivity(downloadUrl, currentPrize8 != null ? currentPrize8.getRecordDate() : null);
                        return;
                    }
                }
                CurrentPrize currentPrize9 = currentPrize4;
                if (StringsKt.equals(HarmonyConstantsKt.LUCKY_DRAW_HISTORY_SINGLE, currentPrize9 != null ? currentPrize9.getPrizeCode() : null, true) || StringsKt.equals(HarmonyConstantsKt.LUCKY_DRAW_HISTORY_BUNDLE, currentPrize4.getPrizeCode(), true)) {
                    this.getMagicPassOnActionClickListener().onRedeemClick(position);
                }
            }
        });
    }

    public final ACPUtils getAcpUtils() {
        return this.acpUtils;
    }

    public final Context getContext() {
        return this.context;
    }

    public final CurrentPrizeHistoryAdapterListener getCurrentPrizeHistoryAdapterListener() {
        return this.currentPrizeHistoryAdapterListener;
    }

    public final OnActionClickListener getMagicPassOnActionClickListener() {
        return this.magicPassOnActionClickListener;
    }

    public final void setCurrentPrizeHistoryAdapterListener(CurrentPrizeHistoryAdapterListener currentPrizeHistoryAdapterListener) {
        Intrinsics.checkNotNullParameter(currentPrizeHistoryAdapterListener, "<set-?>");
        this.currentPrizeHistoryAdapterListener = currentPrizeHistoryAdapterListener;
    }
}
