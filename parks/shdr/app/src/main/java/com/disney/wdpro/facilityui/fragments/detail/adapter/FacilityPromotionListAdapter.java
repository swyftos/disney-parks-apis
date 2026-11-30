package com.disney.wdpro.facilityui.fragments.detail.adapter;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.disney.wdpro.commons.LanguageChangeManager;
import com.disney.wdpro.facilityui.R;
import com.disney.wdpro.facilityui.adapters.FacilityBaseAdapter;
import com.disney.wdpro.facilityui.adapters.FacilityBaseHolder;
import com.disney.wdpro.facilityui.model.Description;
import com.disney.wdpro.facilityui.model.DescriptionDetail;
import com.disney.wdpro.facilityui.model.Premium;
import com.disney.wdpro.facilityui.model.PriceModel;
import com.disney.wdpro.facilityui.model.ProcessedData;
import com.disney.wdpro.facilityui.views.FinderPriceView;
import com.disney.wdpro.park.fragments.MyFavoriteFragment;
import com.google.android.material.textview.MaterialTextView;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
@Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010!\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B'\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00020\b¢\u0006\u0004\b\t\u0010\nJ\u0018\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0006H\u0016J\u0018\u0010\u0010\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u00062\u0006\u0010\u0011\u001a\u00020\u0012H\u0002J \u0010\u0013\u001a\u00020\f2\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u00022\u0006\u0010\u0017\u001a\u00020\u0018H\u0002J\u001a\u0010\u0019\u001a\u00020\f2\u0006\u0010\u001a\u001a\u00020\u001b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001dH\u0002J\u0018\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u001dH\u0002J\u0018\u0010\u001f\u001a\u00020 2\u0006\u0010\u0016\u001a\u00020\u00022\u0006\u0010\u0017\u001a\u00020\u0018H\u0002¨\u0006!"}, d2 = {"Lcom/disney/wdpro/facilityui/fragments/detail/adapter/FacilityPromotionListAdapter;", "Lcom/disney/wdpro/facilityui/adapters/FacilityBaseAdapter;", "Lcom/disney/wdpro/facilityui/model/ProcessedData;", "context", "Landroid/content/Context;", "layoutRes", "", "data", "", "<init>", "(Landroid/content/Context;ILjava/util/List;)V", "convert", "", "holderFacility", "Lcom/disney/wdpro/facilityui/adapters/FacilityBaseHolder;", MyFavoriteFragment.MY_FAVORITE_FRAGMENT_POSITION, "initBackgroundResource", "dapSubItemView", "Landroidx/constraintlayout/widget/ConstraintLayout;", "initPriceView", "finderPriceView", "Lcom/disney/wdpro/facilityui/views/FinderPriceView;", "processedData", "showPremium", "Lcom/disney/wdpro/facilityui/model/Premium;", "initTagView", "dpaTagText", "Landroid/widget/TextView;", "promotionTag", "", "getTagByLanguage", "isSoldOutStatus", "", "facility-ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class FacilityPromotionListAdapter extends FacilityBaseAdapter<ProcessedData> {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FacilityPromotionListAdapter(Context context, int i, List<ProcessedData> data) {
        super(context, i, data);
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNull(context);
    }

    private final String getTagByLanguage(TextView dpaTagText, String promotionTag) {
        LanguageChangeManager languageChangeManager = LanguageChangeManager.INSTANCE;
        Context context = dpaTagText.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        if (languageChangeManager.isSimpleChinese(context)) {
            if (promotionTag.length() <= 4) {
                return promotionTag;
            }
            String strSubstring = promotionTag.substring(0, 3);
            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
            return strSubstring + "...";
        }
        if (promotionTag.length() <= 22) {
            return promotionTag;
        }
        String strSubstring2 = promotionTag.substring(0, 21);
        Intrinsics.checkNotNullExpressionValue(strSubstring2, "substring(...)");
        return strSubstring2 + "...";
    }

    private final void initBackgroundResource(int position, ConstraintLayout dapSubItemView) {
        if (position == 0) {
            dapSubItemView.setBackgroundResource(R.drawable.finder_detail_promotion_list_item_top_bg);
        } else if (position == getItemCount() - 1) {
            dapSubItemView.setBackgroundResource(R.drawable.finder_detail_promotion_list_item_bottom_bg);
        } else {
            dapSubItemView.setBackgroundResource(com.disney.wdpro.support.R.color.white);
        }
        if (getItemCount() == 1) {
            dapSubItemView.setBackgroundResource(R.drawable.finder_detail_promotion_list_bg);
        }
    }

    private final void initPriceView(FinderPriceView finderPriceView, ProcessedData processedData, Premium showPremium) {
        if (isSoldOutStatus(processedData, showPremium)) {
            finderPriceView.setSoldOutStatus(finderPriceView.getContext().getString(R.string.finder_detail_dpa_sold_out_status_status));
            return;
        }
        String string = "";
        if (ProcessedData.ProcessedDataType.DPAContent != processedData.getDataType()) {
            if (ProcessedData.ProcessedDataType.ThemeParkContent == processedData.getDataType()) {
                finderPriceView.setPriceModel(new PriceModel(showPremium.getPrice(), finderPriceView.getContext().getString(R.string.rmb_symbol), "", true));
                return;
            }
            return;
        }
        boolean z = (TextUtils.isEmpty(showPremium.getMinPrice()) || TextUtils.isEmpty(showPremium.getMaxPrice()) || Intrinsics.areEqual(showPremium.getMinPrice(), showPremium.getMaxPrice())) ? false : true;
        String minPrice = showPremium.getMinPrice();
        String string2 = finderPriceView.getContext().getString(R.string.rmb_symbol);
        if (!z) {
            string = finderPriceView.getContext().getString(R.string.finder_detail_per_person);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        }
        finderPriceView.setPriceModel(new PriceModel(minPrice, string2, string, z));
    }

    private final void initTagView(TextView dpaTagText, String promotionTag) {
        if (!TextUtils.isEmpty(promotionTag)) {
            if (!TextUtils.isEmpty(promotionTag != null ? StringsKt.trim(promotionTag).toString() : null)) {
                dpaTagText.setVisibility(0);
                Intrinsics.checkNotNull(promotionTag);
                dpaTagText.setText(getTagByLanguage(dpaTagText, StringsKt.trim(promotionTag).toString()));
                return;
            }
        }
        dpaTagText.setVisibility(8);
    }

    private final boolean isSoldOutStatus(ProcessedData processedData, Premium showPremium) {
        return processedData.getDataType() == ProcessedData.ProcessedDataType.DPAContent && !showPremium.getInventoryAvailable();
    }

    @Override // com.disney.wdpro.facilityui.adapters.FacilityBaseAdapter
    public void convert(FacilityBaseHolder holderFacility, int position) {
        DescriptionDetail title;
        Intrinsics.checkNotNullParameter(holderFacility, "holderFacility");
        View view = holderFacility.itemView;
        Object data = getData().get(position).getData();
        Intrinsics.checkNotNull(data, "null cannot be cast to non-null type kotlin.collections.MutableList<com.disney.wdpro.facilityui.model.Premium>");
        Premium premium = (Premium) TypeIntrinsics.asMutableList(data).get(0);
        MaterialTextView materialTextView = (MaterialTextView) view.findViewById(R.id.dpaHintText);
        Description description = premium.getDescription();
        materialTextView.setText((description == null || (title = description.getTitle()) == null) ? null : title.getText());
        View viewFindViewById = view.findViewById(R.id.finderPriceView);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        initPriceView((FinderPriceView) viewFindViewById, getData().get(position), premium);
        View viewFindViewById2 = view.findViewById(R.id.dpaTagText);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
        initTagView((TextView) viewFindViewById2, premium.getPromotionTag());
        view.findViewById(R.id.dividerView).setVisibility(position == getItemCount() + (-1) ? 8 : 0);
        View viewFindViewById3 = view.findViewById(R.id.dapSubItemView);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
        initBackgroundResource(position, (ConstraintLayout) viewFindViewById3);
    }
}
