package com.disney.wdpro.smed_ui.adapter;

import android.content.Context;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.disney.wdpro.park.fragments.MyFavoriteFragment;
import com.disney.wdpro.smed_ui.R;
import com.disney.wdpro.smed_ui.service.model.LuckyDrawPrizeBean;
import com.disney.wdpro.smed_ui.utils.HarmonyConstantsKt;
import com.disney.wdpro.smed_ui.utils.Utils;
import com.disney.wdpro.support.acp.ACPUtils;
import com.disney.wdpro.support.acp.model.HarmonyWallpaper;
import com.disney.wdpro.support.views.DebouncedOnClickListener;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010!\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u001aB5\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00020\b\u0012\u0006\u0010\t\u001a\u00020\n\u0012\u0006\u0010\u000b\u001a\u00020\f¢\u0006\u0004\b\r\u0010\u000eJ\u0018\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u0006H\u0016R\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\u000b\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u001b"}, d2 = {"Lcom/disney/wdpro/smed_ui/adapter/GeneralPrizeAdapter;", "Lcom/disney/wdpro/smed_ui/adapter/BaseAdapter;", "Lcom/disney/wdpro/smed_ui/service/model/LuckyDrawPrizeBean;", "context", "Landroid/content/Context;", "layoutRes", "", "data", "", "generalAdapterListener", "Lcom/disney/wdpro/smed_ui/adapter/GeneralPrizeAdapter$GeneralPrizeAdapterListener;", "acpUtils", "Lcom/disney/wdpro/support/acp/ACPUtils;", "<init>", "(Landroid/content/Context;ILjava/util/List;Lcom/disney/wdpro/smed_ui/adapter/GeneralPrizeAdapter$GeneralPrizeAdapterListener;Lcom/disney/wdpro/support/acp/ACPUtils;)V", "getContext", "()Landroid/content/Context;", "getGeneralAdapterListener", "()Lcom/disney/wdpro/smed_ui/adapter/GeneralPrizeAdapter$GeneralPrizeAdapterListener;", "getAcpUtils", "()Lcom/disney/wdpro/support/acp/ACPUtils;", "convert", "", "holder", "Lcom/disney/wdpro/smed_ui/adapter/BaseHolder;", MyFavoriteFragment.MY_FAVORITE_FRAGMENT_POSITION, "GeneralPrizeAdapterListener", "smed-ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class GeneralPrizeAdapter extends BaseAdapter<LuckyDrawPrizeBean> {
    private final ACPUtils acpUtils;
    private final Context context;
    private final GeneralPrizeAdapterListener generalAdapterListener;

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u001c\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005H&¨\u0006\u0007À\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/smed_ui/adapter/GeneralPrizeAdapter$GeneralPrizeAdapterListener;", "", "navigateToWallPaperActivity", "", "downloadUrl", "", "recordDate", "smed-ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public interface GeneralPrizeAdapterListener {
        void navigateToWallPaperActivity(String downloadUrl, String recordDate);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GeneralPrizeAdapter(Context context, int i, List<LuckyDrawPrizeBean> data, GeneralPrizeAdapterListener generalAdapterListener, ACPUtils acpUtils) {
        super(context, i, data);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(generalAdapterListener, "generalAdapterListener");
        Intrinsics.checkNotNullParameter(acpUtils, "acpUtils");
        this.context = context;
        this.generalAdapterListener = generalAdapterListener;
        this.acpUtils = acpUtils;
    }

    /* JADX WARN: Code duplicated, block: B:33:0x0133  */
    /* JADX WARN: Code duplicated, block: B:39:0x016c  */
    /* JADX WARN: Code duplicated, block: B:42:0x0177  */
    /* JADX WARN: Code duplicated, block: B:44:0x017c  */
    /* JADX WARN: Code duplicated, block: B:51:0x01a6  */
    /* JADX WARN: Code duplicated, block: B:54:0x01b0  */
    /* JADX WARN: Code duplicated, block: B:55:0x01ca  */
    /* JADX WARN: Code duplicated, block: B:58:0x01d4  */
    @Override // com.disney.wdpro.smed_ui.adapter.BaseAdapter
    public void convert(BaseHolder holder, final int position) {
        LuckyDrawPrizeBean luckyDrawPrizeBean;
        String upperCase;
        int iHashCode;
        LuckyDrawPrizeBean luckyDrawPrizeBean2;
        String endTime;
        String status;
        String imageUrl;
        String endTime2;
        Intrinsics.checkNotNullParameter(holder, "holder");
        LinearLayout linearLayout = (LinearLayout) holder.getView(R.id.item_layout);
        ImageView imageView = (ImageView) holder.getView(R.id.result_image);
        ImageView imageView2 = (ImageView) holder.getView(R.id.place_holder_icon);
        TextView textView = (TextView) holder.getView(R.id.result_name);
        TextView textView2 = (TextView) holder.getView(R.id.winner_text_view);
        TextView textView3 = (TextView) holder.getView(R.id.result_vid);
        LinearLayout linearLayout2 = (LinearLayout) holder.getView(R.id.valid_date_layout);
        TextView textView4 = (TextView) holder.getView(R.id.valid_date_text_view);
        Button button = (Button) holder.getView(R.id.result_redeem);
        LuckyDrawPrizeBean luckyDrawPrizeBean3 = getData().get(position);
        textView.setText(luckyDrawPrizeBean3 != null ? luckyDrawPrizeBean3.getName() : null);
        Utils utils = Utils.INSTANCE;
        textView2.setText(utils.getDisplayName(this.context, getData().get(position).getTicketName(), getData().get(position).getVid()));
        textView3.setVisibility(8);
        LuckyDrawPrizeBean luckyDrawPrizeBean4 = getData().get(position);
        textView3.setText(luckyDrawPrizeBean4 != null ? luckyDrawPrizeBean4.getVid() : null);
        LuckyDrawPrizeBean luckyDrawPrizeBean5 = getData().get(position);
        String str = "";
        if (StringsKt.equals(HarmonyConstantsKt.LUCKY_RESULT_GENERAL, luckyDrawPrizeBean5 != null ? luckyDrawPrizeBean5.getPrizeCategory() : null, true)) {
            LuckyDrawPrizeBean luckyDrawPrizeBean6 = getData().get(position);
            if (StringsKt.equals(HarmonyConstantsKt.LUCKYHISTORYTYPE, luckyDrawPrizeBean6 != null ? luckyDrawPrizeBean6.getPrizeType() : null, true)) {
                Context context = this.context;
                HarmonyWallpaper.ThumbImage wallpaperThumbImage = this.acpUtils.getHarmonyWallPaper().getWallpaperThumbImage();
                if (wallpaperThumbImage == null || (imageUrl = wallpaperThumbImage.getImageUrl()) == null) {
                    imageUrl = "";
                }
                utils.setScaledImage(context, linearLayout, imageUrl, imageView, imageView2, this.context.getDrawable(R.drawable.wallpapericon));
                imageView2.setVisibility(8);
                button.setText(this.context.getString(R.string.harmony_download));
                linearLayout2.setVisibility(8);
                Context context2 = this.context;
                LuckyDrawPrizeBean luckyDrawPrizeBean7 = getData().get(position);
                if (luckyDrawPrizeBean7 != null && (endTime2 = luckyDrawPrizeBean7.getEndTime()) != null) {
                    str = endTime2;
                }
                textView4.setText(utils.getDate(context2, str));
            } else {
                utils.setScaledImage(this.context, linearLayout, getData().get(position).getIconUrl(), imageView, imageView2, this.context.getDrawable(R.drawable.place_holder_bg));
                luckyDrawPrizeBean = getData().get(position);
                if (luckyDrawPrizeBean != null) {
                    upperCase = "";
                } else {
                    upperCase = "";
                }
                iHashCode = upperCase.hashCode();
                if (iHashCode != -591252731) {
                    if (iHashCode != 2408251) {
                        if (iHashCode == 1964909896) {
                            button.setText(this.context.getString(R.string.harmony_redeem));
                            button.setEnabled(true);
                            button.setBackground(this.context.getDrawable(R.drawable.redeem_selector));
                        }
                    } else if (upperCase.equals(HarmonyConstantsKt.LUCKY_DRAW_STATUS_REDEEMEDS)) {
                        button.setText(this.context.getString(R.string.harmony_redeemed));
                        button.setEnabled(false);
                        button.setBackground(this.context.getDrawable(R.drawable.redeemed_button_bg));
                    }
                } else if (upperCase.equals(HarmonyConstantsKt.LUCKY_DRAW_STATUS_EXPIRED)) {
                    button.setText(this.context.getString(R.string.harmony_expired));
                    button.setEnabled(false);
                    button.setBackground(this.context.getDrawable(R.drawable.redeemed_button_bg));
                }
                linearLayout2.setVisibility(0);
                Context context3 = this.context;
                luckyDrawPrizeBean2 = getData().get(position);
                if (luckyDrawPrizeBean2 != null) {
                    str = endTime;
                }
                textView4.setText(utils.getDate(context3, str));
            }
        } else {
            utils.setScaledImage(this.context, linearLayout, getData().get(position).getIconUrl(), imageView, imageView2, this.context.getDrawable(R.drawable.place_holder_bg));
            luckyDrawPrizeBean = getData().get(position);
            if (luckyDrawPrizeBean != null || (status = luckyDrawPrizeBean.getStatus()) == null) {
                upperCase = "";
            } else {
                upperCase = status.toUpperCase();
                Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
                if (upperCase == null) {
                    upperCase = "";
                }
            }
            iHashCode = upperCase.hashCode();
            if (iHashCode != -591252731) {
                if (iHashCode != 2408251) {
                    if (iHashCode == 1964909896 && upperCase.equals(HarmonyConstantsKt.LUCKY_DRAW_STATUS_BOOKED)) {
                        button.setText(this.context.getString(R.string.harmony_redeem));
                        button.setEnabled(true);
                        button.setBackground(this.context.getDrawable(R.drawable.redeem_selector));
                    }
                } else if (upperCase.equals(HarmonyConstantsKt.LUCKY_DRAW_STATUS_REDEEMEDS)) {
                    button.setText(this.context.getString(R.string.harmony_redeemed));
                    button.setEnabled(false);
                    button.setBackground(this.context.getDrawable(R.drawable.redeemed_button_bg));
                }
            } else if (upperCase.equals(HarmonyConstantsKt.LUCKY_DRAW_STATUS_EXPIRED)) {
                button.setText(this.context.getString(R.string.harmony_expired));
                button.setEnabled(false);
                button.setBackground(this.context.getDrawable(R.drawable.redeemed_button_bg));
            }
            linearLayout2.setVisibility(0);
            Context context4 = this.context;
            luckyDrawPrizeBean2 = getData().get(position);
            if (luckyDrawPrizeBean2 != null && (endTime = luckyDrawPrizeBean2.getEndTime()) != null) {
                str = endTime;
            }
            textView4.setText(utils.getDate(context4, str));
        }
        button.setOnClickListener(new DebouncedOnClickListener() { // from class: com.disney.wdpro.smed_ui.adapter.GeneralPrizeAdapter.convert.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1500L);
            }

            @Override // com.disney.wdpro.support.views.DebouncedOnClickListener
            public void onDebouncedClick(View v) {
                Intrinsics.checkNotNullParameter(v, "v");
                LuckyDrawPrizeBean luckyDrawPrizeBean8 = GeneralPrizeAdapter.this.getData().get(position);
                if (StringsKt.equals(HarmonyConstantsKt.LUCKY_RESULT_GENERAL, luckyDrawPrizeBean8 != null ? luckyDrawPrizeBean8.getPrizeCategory() : null, true)) {
                    LuckyDrawPrizeBean luckyDrawPrizeBean9 = GeneralPrizeAdapter.this.getData().get(position);
                    if (StringsKt.equals(HarmonyConstantsKt.LUCKYHISTORYTYPE, luckyDrawPrizeBean9 != null ? luckyDrawPrizeBean9.getPrizeType() : null, true)) {
                        GeneralPrizeAdapterListener generalAdapterListener = GeneralPrizeAdapter.this.getGeneralAdapterListener();
                        LuckyDrawPrizeBean luckyDrawPrizeBean10 = GeneralPrizeAdapter.this.getData().get(position);
                        String downloadUrl = luckyDrawPrizeBean10 != null ? luckyDrawPrizeBean10.getDownloadUrl() : null;
                        LuckyDrawPrizeBean luckyDrawPrizeBean11 = GeneralPrizeAdapter.this.getData().get(position);
                        generalAdapterListener.navigateToWallPaperActivity(downloadUrl, luckyDrawPrizeBean11 != null ? luckyDrawPrizeBean11.getRecordDate() : null);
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

    public final GeneralPrizeAdapterListener getGeneralAdapterListener() {
        return this.generalAdapterListener;
    }
}
