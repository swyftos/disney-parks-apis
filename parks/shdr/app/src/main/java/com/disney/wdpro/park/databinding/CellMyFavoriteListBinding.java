package com.disney.wdpro.park.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.disney.wdpro.facilityui.views.FinderListLocationLayout;
import com.disney.wdpro.park.R;
import com.disney.wdpro.support.widget.CircleImageView;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public final class CellMyFavoriteListBinding implements ViewBinding {
    public final LinearLayout couponTag;
    public final View dividerView;
    public final LinearLayout dpaTag;
    public final TextView expireContent;
    public final CircleImageView expireImageview;
    public final TextView expireTitle;
    public final RelativeLayout myFavoriteContentLayout;
    public final LinearLayout myFavoriteDeleteLayout;
    public final LinearLayout myFavoriteExpireLayout;
    public final TextView myFavoriteItemDeleteText;
    public final LinearLayout myFavoriteItemLayout;
    public final FinderListLocationLayout normalFacetLayout;
    private final LinearLayout rootView;
    public final LinearLayout showTimeLayout;
    public final TextView txtDistance;
    public final TextView txtLocation;
    public final TextView txtStatus;
    public final TextView txtTitle;

    private CellMyFavoriteListBinding(LinearLayout linearLayout, LinearLayout linearLayout2, View view, LinearLayout linearLayout3, TextView textView, CircleImageView circleImageView, TextView textView2, RelativeLayout relativeLayout, LinearLayout linearLayout4, LinearLayout linearLayout5, TextView textView3, LinearLayout linearLayout6, FinderListLocationLayout finderListLocationLayout, LinearLayout linearLayout7, TextView textView4, TextView textView5, TextView textView6, TextView textView7) {
        this.rootView = linearLayout;
        this.couponTag = linearLayout2;
        this.dividerView = view;
        this.dpaTag = linearLayout3;
        this.expireContent = textView;
        this.expireImageview = circleImageView;
        this.expireTitle = textView2;
        this.myFavoriteContentLayout = relativeLayout;
        this.myFavoriteDeleteLayout = linearLayout4;
        this.myFavoriteExpireLayout = linearLayout5;
        this.myFavoriteItemDeleteText = textView3;
        this.myFavoriteItemLayout = linearLayout6;
        this.normalFacetLayout = finderListLocationLayout;
        this.showTimeLayout = linearLayout7;
        this.txtDistance = textView4;
        this.txtLocation = textView5;
        this.txtStatus = textView6;
        this.txtTitle = textView7;
    }

    public static CellMyFavoriteListBinding bind(View view) {
        View viewFindChildViewById;
        int i = R.id.coupon_tag;
        LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(view, i);
        if (linearLayout != null && (viewFindChildViewById = ViewBindings.findChildViewById(view, (i = R.id.divider_view))) != null) {
            i = R.id.dpa_tag;
            LinearLayout linearLayout2 = (LinearLayout) ViewBindings.findChildViewById(view, i);
            if (linearLayout2 != null) {
                i = R.id.expire_content;
                TextView textView = (TextView) ViewBindings.findChildViewById(view, i);
                if (textView != null) {
                    i = R.id.expire_imageview;
                    CircleImageView circleImageView = (CircleImageView) ViewBindings.findChildViewById(view, i);
                    if (circleImageView != null) {
                        i = R.id.expire_title;
                        TextView textView2 = (TextView) ViewBindings.findChildViewById(view, i);
                        if (textView2 != null) {
                            i = R.id.my_favorite_content_layout;
                            RelativeLayout relativeLayout = (RelativeLayout) ViewBindings.findChildViewById(view, i);
                            if (relativeLayout != null) {
                                i = R.id.my_favorite_delete_layout;
                                LinearLayout linearLayout3 = (LinearLayout) ViewBindings.findChildViewById(view, i);
                                if (linearLayout3 != null) {
                                    i = R.id.my_favorite_expire_layout;
                                    LinearLayout linearLayout4 = (LinearLayout) ViewBindings.findChildViewById(view, i);
                                    if (linearLayout4 != null) {
                                        i = R.id.my_favorite_item_delete_text;
                                        TextView textView3 = (TextView) ViewBindings.findChildViewById(view, i);
                                        if (textView3 != null) {
                                            i = R.id.my_favorite_item_layout;
                                            LinearLayout linearLayout5 = (LinearLayout) ViewBindings.findChildViewById(view, i);
                                            if (linearLayout5 != null) {
                                                i = R.id.normal_facet_layout;
                                                FinderListLocationLayout finderListLocationLayout = (FinderListLocationLayout) ViewBindings.findChildViewById(view, i);
                                                if (finderListLocationLayout != null) {
                                                    i = R.id.show_time_layout;
                                                    LinearLayout linearLayout6 = (LinearLayout) ViewBindings.findChildViewById(view, i);
                                                    if (linearLayout6 != null) {
                                                        i = R.id.txt_distance;
                                                        TextView textView4 = (TextView) ViewBindings.findChildViewById(view, i);
                                                        if (textView4 != null) {
                                                            i = R.id.txt_location;
                                                            TextView textView5 = (TextView) ViewBindings.findChildViewById(view, i);
                                                            if (textView5 != null) {
                                                                i = R.id.txt_status;
                                                                TextView textView6 = (TextView) ViewBindings.findChildViewById(view, i);
                                                                if (textView6 != null) {
                                                                    i = R.id.txt_title;
                                                                    TextView textView7 = (TextView) ViewBindings.findChildViewById(view, i);
                                                                    if (textView7 != null) {
                                                                        return new CellMyFavoriteListBinding((LinearLayout) view, linearLayout, viewFindChildViewById, linearLayout2, textView, circleImageView, textView2, relativeLayout, linearLayout3, linearLayout4, textView3, linearLayout5, finderListLocationLayout, linearLayout6, textView4, textView5, textView6, textView7);
                                                                    }
                                                                }
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static CellMyFavoriteListBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static CellMyFavoriteListBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.cell_my_favorite_list, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // androidx.viewbinding.ViewBinding
    public LinearLayout getRoot() {
        return this.rootView;
    }
}
