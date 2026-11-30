package com.disney.wdpro.facilityui.fragments.detail.adapter;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;
import com.bumptech.glide.Glide;
import com.disney.wdpro.facility.dto.CouponDTO;
import com.disney.wdpro.facility.model.CouponDescription;
import com.disney.wdpro.facility.model.CouponProductLabel;
import com.disney.wdpro.facility.model.CouponTagGroup;
import com.disney.wdpro.facilityui.R;
import com.disney.wdpro.facilityui.adapters.FacilityBaseAdapter;
import com.disney.wdpro.facilityui.adapters.FacilityBaseHolder;
import com.disney.wdpro.facilityui.views.CouponPriceView;
import com.disney.wdpro.park.fragments.MyFavoriteFragment;
import com.disney.wdpro.support.views.RoundedCornerImageView;
import com.disney.wdpro.support.widget.TextFlowLayout;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010!\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B'\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00020\b¢\u0006\u0004\b\t\u0010\nJ\u0018\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0006H\u0016J\u0018\u0010\u0010\u001a\u00020\f2\u0006\u0010\u0011\u001a\u00020\u00022\u0006\u0010\u0012\u001a\u00020\u0013H\u0002¨\u0006\u0014"}, d2 = {"Lcom/disney/wdpro/facilityui/fragments/detail/adapter/FacilityCouponListAdapter;", "Lcom/disney/wdpro/facilityui/adapters/FacilityBaseAdapter;", "Lcom/disney/wdpro/facility/dto/CouponDTO;", "context", "Landroid/content/Context;", "layoutRes", "", "data", "", "<init>", "(Landroid/content/Context;ILjava/util/List;)V", "convert", "", "holderFacility", "Lcom/disney/wdpro/facilityui/adapters/FacilityBaseHolder;", MyFavoriteFragment.MY_FAVORITE_FRAGMENT_POSITION, "initTag", "couponInfo", "textFlowLayout", "Lcom/disney/wdpro/support/widget/TextFlowLayout;", "facility-ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class FacilityCouponListAdapter extends FacilityBaseAdapter<CouponDTO> {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FacilityCouponListAdapter(Context context, int i, List<CouponDTO> data) {
        super(context, i, data);
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNull(context);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void convert$lambda$2$lambda$0(TextView textView, TextView textView2) {
        textView.setVisibility(textView2.getLineCount() > 1 ? 8 : 0);
    }

    private final void initTag(CouponDTO couponInfo, TextFlowLayout textFlowLayout) {
        List<CouponTagGroup> tagGroups = couponInfo.getTagGroups();
        Intrinsics.checkNotNullExpressionValue(tagGroups, "getTagGroups(...)");
        textFlowLayout.setVisibility(!tagGroups.isEmpty() ? 0 : 8);
        if (tagGroups.isEmpty()) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        int size = tagGroups.size();
        for (int i = 0; i < size; i++) {
            if (tagGroups.get(i).getNames() != null && tagGroups.get(i).getNames().getTagLabel() != null) {
                String text = tagGroups.get(i).getNames().getTagLabel().getText();
                Intrinsics.checkNotNullExpressionValue(text, "getText(...)");
                arrayList.add(text);
            }
        }
        textFlowLayout.setSubTextColor(R.color.finder_coupon_tag);
        textFlowLayout.setSubTextSize(12.0f);
        textFlowLayout.setSubViewBackgroundResource(R.drawable.finder_detail_coupon_tag_drawable);
        textFlowLayout.initData(arrayList);
    }

    @Override // com.disney.wdpro.facilityui.adapters.FacilityBaseAdapter
    public void convert(FacilityBaseHolder holderFacility, int position) {
        CouponProductLabel productLabel;
        Intrinsics.checkNotNullParameter(holderFacility, "holderFacility");
        CouponDTO couponDTO = getData().get(position);
        View view = holderFacility.itemView;
        final TextView textView = (TextView) view.findViewById(R.id.titleTextView);
        if (couponDTO.getDescriptions() != null && couponDTO.getDescriptions().getMarketingTitle() != null && !TextUtils.isEmpty(couponDTO.getDescriptions().getMarketingTitle().getText())) {
            textView.setText(couponDTO.getDescriptions().getMarketingTitle().getText());
        }
        final TextView textView2 = (TextView) view.findViewById(R.id.subTextView);
        textView.post(new Runnable() { // from class: com.disney.wdpro.facilityui.fragments.detail.adapter.FacilityCouponListAdapter$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                FacilityCouponListAdapter.convert$lambda$2$lambda$0(textView2, textView);
            }
        });
        CouponDescription descriptions = couponDTO.getDescriptions();
        textView2.setText((descriptions == null || (productLabel = descriptions.getProductLabel()) == null) ? null : productLabel.getText());
        ((CouponPriceView) view.findViewById(R.id.priceView)).initPriceView(couponDTO.getPrice());
        View viewFindViewById = view.findViewById(R.id.textFlowLayout);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        initTag(couponDTO, (TextFlowLayout) viewFindViewById);
        if (couponDTO.getDescriptions() != null && couponDTO.getDescriptions().getProductMainPicture() != null) {
            RoundedCornerImageView roundedCornerImageView = (RoundedCornerImageView) view.findViewById(R.id.imageView);
            roundedCornerImageView.setCornerRadius(8);
            Glide.with(roundedCornerImageView.getContext()).load(couponDTO.getDescriptions().getProductMainPicture().getText()).into(roundedCornerImageView);
        }
        view.findViewById(R.id.spacingView).setVisibility(position != getItemCount() + (-1) ? 0 : 8);
    }
}
