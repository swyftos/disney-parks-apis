package com.disney.wdpro.facilityui.fragments.finders.adapters;

import android.content.Context;
import android.graphics.Bitmap;
import android.text.Html;
import android.text.TextUtils;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import com.baidu.platform.comapi.map.MapBundleKey;
import com.disney.wdpro.facility.dto.FacilityCategoryDTO;
import com.disney.wdpro.facilityui.R;
import com.disney.wdpro.facilityui.adapters.FacilityBaseAdapter;
import com.disney.wdpro.facilityui.adapters.FacilityBaseHolder;
import com.disney.wdpro.park.fragments.MyFavoriteFragment;
import com.disney.wdpro.profile_ui.utils.Constants;
import com.disney.wdpro.support.font.DisneyFonts;
import com.disney.wdpro.support.util.AccessibilityUtil;
import com.squareup.picasso.Picasso;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010!\n\u0002\b\n\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B%\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00020\b¢\u0006\u0004\b\t\u0010\nJ\u0018\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u0006H\u0016J\u000e\u0010\u0017\u001a\u00020\u00132\u0006\u0010\u0018\u001a\u00020\u0006J \u0010\u0019\u001a\u00020\u00132\u0006\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u001fH\u0002R\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u001a\u0010\r\u001a\u00020\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011¨\u0006 "}, d2 = {"Lcom/disney/wdpro/facilityui/fragments/finders/adapters/FacilityCategoryAdapter;", "Lcom/disney/wdpro/facilityui/adapters/FacilityBaseAdapter;", "Lcom/disney/wdpro/facility/dto/FacilityCategoryDTO;", "context", "Landroid/content/Context;", "layoutRes", "", "data", "", "<init>", "(Landroid/content/Context;ILjava/util/List;)V", "getContext", "()Landroid/content/Context;", MapBundleKey.MapObjKey.OBJ_SL_INDEX, "getIndex", "()I", "setIndex", "(I)V", "convert", "", "holderFacility", "Lcom/disney/wdpro/facilityui/adapters/FacilityBaseHolder;", MyFavoriteFragment.MY_FAVORITE_FRAGMENT_POSITION, "setSelection", "pos", "setItemViewAccessibilityDelegate", "itemView", "Landroid/view/View;", "isSelected", "", "subTitle", "", "facility-ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class FacilityCategoryAdapter extends FacilityBaseAdapter<FacilityCategoryDTO> {
    private final Context context;
    private int index;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FacilityCategoryAdapter(Context context, int i, List<FacilityCategoryDTO> data) {
        super(context, i, data);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(data, "data");
        this.context = context;
        this.index = 1;
    }

    private final void setItemViewAccessibilityDelegate(View itemView, boolean isSelected, String subTitle) {
        if (AccessibilityUtil.getInstance(itemView.getContext()).isAccessibilityService()) {
            itemView.setSelected(isSelected);
            AccessibilityUtil.setAccessibilityDelegate(itemView, subTitle, Button.class.getName());
        }
    }

    @Override // com.disney.wdpro.facilityui.adapters.FacilityBaseAdapter
    public void convert(FacilityBaseHolder holderFacility, int position) {
        Intrinsics.checkNotNullParameter(holderFacility, "holderFacility");
        int layoutPosition = holderFacility.getLayoutPosition();
        boolean z = layoutPosition == this.index;
        TextView textView = (TextView) holderFacility.getView(R.id.facilityTypeIcon);
        ImageView imageView = (ImageView) holderFacility.getView(R.id.facilityTypeImage);
        TextView textView2 = (TextView) holderFacility.getView(R.id.facilityTypeTitle);
        if (TextUtils.isEmpty(getData().get(layoutPosition).getImage()) || TextUtils.isEmpty(getData().get(layoutPosition).getDisabledImage())) {
            textView.setVisibility(0);
            imageView.setVisibility(8);
            if (z) {
                textView.setTextColor(this.context.getColor(com.disney.wdpro.support.R.color.shdr_mulan_gray));
            } else {
                textView.setTextColor(this.context.getColor(com.disney.wdpro.support.R.color.shdr_mulan_gray_forty));
            }
            if (TextUtils.isEmpty(getData().get(layoutPosition).getIcon())) {
                textView.setVisibility(4);
            } else {
                textView.setVisibility(0);
                textView.setText(Html.fromHtml("&#" + getData().get(layoutPosition).getIcon() + Constants.SEMICOLON_STRING));
            }
        } else {
            textView.setVisibility(8);
            imageView.setVisibility(0);
            if (z) {
                Picasso.get().load(getData().get(layoutPosition).getImage()).config(Bitmap.Config.RGB_565).into(imageView);
            } else {
                Picasso.get().load(getData().get(layoutPosition).getDisabledImage()).config(Bitmap.Config.RGB_565).into(imageView);
            }
        }
        if (z) {
            textView2.setTextColor(this.context.getColor(com.disney.wdpro.support.R.color.shdr_mulan_gray));
            textView2.setTypeface(DisneyFonts.getAvenirHeavyTypeface(this.context), 1);
        } else {
            textView2.setTextColor(this.context.getColor(com.disney.wdpro.support.R.color.shdr_mulan_gray_sixty));
            textView2.setTypeface(DisneyFonts.getAvenirRomanTypeface(this.context), 0);
        }
        textView2.setText(getData().get(layoutPosition).getName());
        View itemView = holderFacility.itemView;
        Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
        String name = getData().get(layoutPosition).getName();
        Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
        setItemViewAccessibilityDelegate(itemView, z, name);
    }

    public final Context getContext() {
        return this.context;
    }

    public final int getIndex() {
        return this.index;
    }

    public final void setIndex(int i) {
        this.index = i;
    }

    public final void setSelection(int pos) {
        this.index = pos;
        notifyDataSetChanged();
    }
}
