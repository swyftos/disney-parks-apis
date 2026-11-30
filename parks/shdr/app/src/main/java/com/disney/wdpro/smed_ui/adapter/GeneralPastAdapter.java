package com.disney.wdpro.smed_ui.adapter;

import android.content.Context;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.disney.wdpro.aligator.Navigator;
import com.disney.wdpro.park.fragments.MyFavoriteFragment;
import com.disney.wdpro.smed_ui.R;
import com.disney.wdpro.smed_ui.service.model.LuckyDrawPrizeBean;
import com.disney.wdpro.smed_ui.utils.HarmonyConstantsKt;
import com.disney.wdpro.smed_ui.utils.Utils;
import com.disney.wdpro.support.acp.ACPUtils;
import com.disney.wdpro.support.acp.model.HarmonyWallpaper;
import com.disney.wdpro.support.views.DebouncedOnClickListener;
import com.google.android.exoplayer2.source.rtsp.RtspHeaders;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010!\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001$B=\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00020\n\u0012\u0006\u0010\u000b\u001a\u00020\f\u0012\u0006\u0010\r\u001a\u00020\u000e¢\u0006\u0004\b\u000f\u0010\u0010J\u0018\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\bH\u0016J \u0010\u001e\u001a\u00020\u001a2\u0006\u0010\u001f\u001a\u00020 2\u0006\u0010!\u001a\u00020 2\u0006\u0010\"\u001a\u00020#H\u0002R\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\u000b\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0011\u0010\r\u001a\u00020\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018¨\u0006%"}, d2 = {"Lcom/disney/wdpro/smed_ui/adapter/GeneralPastAdapter;", "Lcom/disney/wdpro/smed_ui/adapter/BaseAdapter;", "Lcom/disney/wdpro/smed_ui/service/model/LuckyDrawPrizeBean;", "context", "Landroid/content/Context;", "generalPastAdapterListener", "Lcom/disney/wdpro/smed_ui/adapter/GeneralPastAdapter$GeneralPastAdapterListener;", "layoutRes", "", "data", "", "navigator", "Lcom/disney/wdpro/aligator/Navigator;", "acpUtils", "Lcom/disney/wdpro/support/acp/ACPUtils;", "<init>", "(Landroid/content/Context;Lcom/disney/wdpro/smed_ui/adapter/GeneralPastAdapter$GeneralPastAdapterListener;ILjava/util/List;Lcom/disney/wdpro/aligator/Navigator;Lcom/disney/wdpro/support/acp/ACPUtils;)V", "getContext", "()Landroid/content/Context;", "getGeneralPastAdapterListener", "()Lcom/disney/wdpro/smed_ui/adapter/GeneralPastAdapter$GeneralPastAdapterListener;", "getNavigator", "()Lcom/disney/wdpro/aligator/Navigator;", "getAcpUtils", "()Lcom/disney/wdpro/support/acp/ACPUtils;", "convert", "", "holder", "Lcom/disney/wdpro/smed_ui/adapter/BaseHolder;", MyFavoriteFragment.MY_FAVORITE_FRAGMENT_POSITION, "setDateFormat", "title", "Landroid/widget/TextView;", "subtitle", RtspHeaders.DATE, "", "GeneralPastAdapterListener", "smed-ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class GeneralPastAdapter extends BaseAdapter<LuckyDrawPrizeBean> {
    private final ACPUtils acpUtils;
    private final Context context;
    private final GeneralPastAdapterListener generalPastAdapterListener;
    private final Navigator navigator;

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u001c\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005H&¨\u0006\u0007À\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/smed_ui/adapter/GeneralPastAdapter$GeneralPastAdapterListener;", "", "navigateToWallPaperActivity", "", "downloadUrl", "", "recordDate", "smed-ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public interface GeneralPastAdapterListener {
        void navigateToWallPaperActivity(String downloadUrl, String recordDate);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GeneralPastAdapter(Context context, GeneralPastAdapterListener generalPastAdapterListener, int i, List<LuckyDrawPrizeBean> data, Navigator navigator, ACPUtils acpUtils) {
        super(context, i, data);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(generalPastAdapterListener, "generalPastAdapterListener");
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(navigator, "navigator");
        Intrinsics.checkNotNullParameter(acpUtils, "acpUtils");
        this.context = context;
        this.generalPastAdapterListener = generalPastAdapterListener;
        this.navigator = navigator;
        this.acpUtils = acpUtils;
    }

    private final void setDateFormat(TextView title, TextView subtitle, String date) {
        Utils utils = Utils.INSTANCE;
        title.setText(utils.getWeek(this.context, date));
        subtitle.setText(utils.getMonth(this.context, date));
    }

    /* JADX WARN: Code duplicated, block: B:27:0x0179  */
    /* JADX WARN: Code duplicated, block: B:45:0x01e1  */
    @Override // com.disney.wdpro.smed_ui.adapter.BaseAdapter
    public void convert(BaseHolder holder, int position) {
        LuckyDrawPrizeBean luckyDrawPrizeBean;
        String str;
        int i;
        String upperCase;
        String imageUrl;
        Intrinsics.checkNotNullParameter(holder, "holder");
        LinearLayout linearLayout = (LinearLayout) holder.getView(R.id.item_layout);
        LinearLayout linearLayout2 = (LinearLayout) holder.getView(R.id.title_linear_layout);
        TextView textView = (TextView) holder.getView(R.id.title_text_view);
        TextView textView2 = (TextView) holder.getView(R.id.data_text_view);
        ImageView imageView = (ImageView) holder.getView(R.id.result_image);
        ImageView imageView2 = (ImageView) holder.getView(R.id.place_holder_icon);
        TextView textView3 = (TextView) holder.getView(R.id.result_name);
        TextView textView4 = (TextView) holder.getView(R.id.winner_text_view);
        LinearLayout linearLayout3 = (LinearLayout) holder.getView(R.id.bundle_linear_layout);
        TextView textView5 = (TextView) holder.getView(R.id.party_size_text_view);
        LinearLayout linearLayout4 = (LinearLayout) holder.getView(R.id.valid_date_layout);
        TextView textView6 = (TextView) holder.getView(R.id.valid_date_text_view);
        Button button = (Button) holder.getView(R.id.result_redeem);
        LuckyDrawPrizeBean luckyDrawPrizeBean2 = getData().get(position);
        textView3.setText(luckyDrawPrizeBean2 != null ? luckyDrawPrizeBean2.getName() : null);
        linearLayout3.setVisibility(8);
        Utils utils = Utils.INSTANCE;
        textView4.setText(utils.getDisplayName(this.context, luckyDrawPrizeBean2.getTicketName(), luckyDrawPrizeBean2.getVid()));
        textView5.setText(luckyDrawPrizeBean2.getVid());
        if (StringsKt.equals(HarmonyConstantsKt.LUCKY_RESULT_GENERAL, luckyDrawPrizeBean2.getPrizeCategory(), true) && StringsKt.equals(HarmonyConstantsKt.LUCKYHISTORYTYPE, luckyDrawPrizeBean2.getPrizeType(), true)) {
            str = HarmonyConstantsKt.LUCKY_RESULT_GENERAL;
            Context context = this.context;
            HarmonyWallpaper.ThumbImage wallpaperThumbImage = this.acpUtils.getHarmonyWallPaper().getWallpaperThumbImage();
            if (wallpaperThumbImage == null || (imageUrl = wallpaperThumbImage.getImageUrl()) == null) {
                imageUrl = "";
            }
            luckyDrawPrizeBean = luckyDrawPrizeBean2;
            utils.setScaledImage(context, linearLayout, imageUrl, imageView, imageView2, this.context.getDrawable(R.drawable.wallpapericon));
            imageView2.setVisibility(8);
            Context context2 = this.context;
            String endTime = luckyDrawPrizeBean.getEndTime();
            if (endTime == null) {
                endTime = "";
            }
            textView6.setText(utils.getDate(context2, endTime));
            linearLayout4.setVisibility(8);
            button.setText(this.context.getString(R.string.harmony_download));
            button.setEnabled(true);
            button.setBackground(this.context.getDrawable(R.drawable.redeem_selector));
            i = 0;
        } else {
            luckyDrawPrizeBean = luckyDrawPrizeBean2;
            str = HarmonyConstantsKt.LUCKY_RESULT_GENERAL;
            utils.setScaledImage(this.context, linearLayout, luckyDrawPrizeBean.getIconUrl(), imageView, imageView2, this.context.getDrawable(R.drawable.place_holder_bg));
            Context context3 = this.context;
            String endTime2 = luckyDrawPrizeBean.getEndTime();
            if (endTime2 == null) {
                endTime2 = "";
            }
            textView6.setText(utils.getDate(context3, endTime2));
            i = 0;
            linearLayout4.setVisibility(0);
            button.setBackground(this.context.getDrawable(R.drawable.redeemed_button_bg));
            String status = luckyDrawPrizeBean.getStatus();
            if (status != null) {
                upperCase = status.toUpperCase();
                Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
                if (upperCase == null) {
                    upperCase = "";
                }
            } else {
                upperCase = "";
            }
            int iHashCode = upperCase.hashCode();
            if (iHashCode != -591252731) {
                if (iHashCode != 2408251) {
                    if (iHashCode == 1964909896 && upperCase.equals(HarmonyConstantsKt.LUCKY_DRAW_STATUS_BOOKED)) {
                        button.setText(this.context.getString(R.string.harmony_redeem));
                        button.setEnabled(true);
                        button.setBackground(this.context.getDrawable(R.drawable.redeem_selector));
                    } else {
                        button.setText(this.context.getString(R.string.harmony_expired));
                        button.setEnabled(false);
                        button.setBackground(this.context.getDrawable(R.drawable.redeemed_button_bg));
                    }
                } else if (upperCase.equals(HarmonyConstantsKt.LUCKY_DRAW_STATUS_REDEEMEDS)) {
                    button.setText(this.context.getString(R.string.harmony_redeemed));
                    button.setEnabled(false);
                    button.setBackground(this.context.getDrawable(R.drawable.redeemed_button_bg));
                } else {
                    button.setText(this.context.getString(R.string.harmony_expired));
                    button.setEnabled(false);
                    button.setBackground(this.context.getDrawable(R.drawable.redeemed_button_bg));
                }
            } else if (upperCase.equals(HarmonyConstantsKt.LUCKY_DRAW_STATUS_EXPIRED)) {
                button.setText(this.context.getString(R.string.harmony_expired));
                button.setEnabled(false);
                button.setBackground(this.context.getDrawable(R.drawable.redeemed_button_bg));
            } else {
                button.setText(this.context.getString(R.string.harmony_expired));
                button.setEnabled(false);
                button.setBackground(this.context.getDrawable(R.drawable.redeemed_button_bg));
            }
        }
        if ((position == 0 && StringsKt.equals(str, luckyDrawPrizeBean.getPrizeCategory(), true)) || position == 0) {
            linearLayout2.setVisibility(i);
            setDateFormat(textView, textView2, getData().get(i).getRecordDate());
        } else {
            linearLayout2.setVisibility(8);
        }
        final LuckyDrawPrizeBean luckyDrawPrizeBean3 = luckyDrawPrizeBean;
        button.setOnClickListener(new DebouncedOnClickListener() { // from class: com.disney.wdpro.smed_ui.adapter.GeneralPastAdapter.convert.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1500L);
            }

            @Override // com.disney.wdpro.support.views.DebouncedOnClickListener
            public void onDebouncedClick(View v) {
                Intrinsics.checkNotNullParameter(v, "v");
                LuckyDrawPrizeBean luckyDrawPrizeBean4 = luckyDrawPrizeBean3;
                if (StringsKt.equals(HarmonyConstantsKt.LUCKY_RESULT_GENERAL, luckyDrawPrizeBean4 != null ? luckyDrawPrizeBean4.getPrizeCategory() : null, true)) {
                    LuckyDrawPrizeBean luckyDrawPrizeBean5 = luckyDrawPrizeBean3;
                    if (StringsKt.equals(HarmonyConstantsKt.LUCKYHISTORYTYPE, luckyDrawPrizeBean5 != null ? luckyDrawPrizeBean5.getPrizeType() : null, true)) {
                        GeneralPastAdapterListener generalPastAdapterListener = this.getGeneralPastAdapterListener();
                        LuckyDrawPrizeBean luckyDrawPrizeBean6 = luckyDrawPrizeBean3;
                        String downloadUrl = luckyDrawPrizeBean6 != null ? luckyDrawPrizeBean6.getDownloadUrl() : null;
                        LuckyDrawPrizeBean luckyDrawPrizeBean7 = luckyDrawPrizeBean3;
                        generalPastAdapterListener.navigateToWallPaperActivity(downloadUrl, luckyDrawPrizeBean7 != null ? luckyDrawPrizeBean7.getRecordDate() : null);
                    }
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

    public final GeneralPastAdapterListener getGeneralPastAdapterListener() {
        return this.generalPastAdapterListener;
    }

    public final Navigator getNavigator() {
        return this.navigator;
    }
}
