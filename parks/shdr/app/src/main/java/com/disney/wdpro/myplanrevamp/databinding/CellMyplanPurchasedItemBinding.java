package com.disney.wdpro.myplanrevamp.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.cardview.widget.CardView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.disney.wdpro.myplanrevamp.R;
import com.disney.wdpro.support.widget.CircleImageView;
import com.google.android.material.textview.MaterialTextView;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public final class CellMyplanPurchasedItemBinding implements ViewBinding {
    public final MaterialTextView availableTimeTv;
    public final MaterialTextView availableTipTv;
    public final LinearLayout bgPurchasedLayout;
    public final MaterialTextView cardTitleTv;
    public final ImageView checkedInIv;
    public final ConstraintLayout clBgView;
    public final MaterialTextView countTv;
    public final TextView defaultPreviewTv;
    public final MaterialTextView descriptionTv;
    public final View downLine;
    public final CircleImageView imageIv;
    public final AppCompatTextView indexTv;
    public final CardView itemCardView;
    public final CardView itemIndexCardView;
    public final ImageView membersIcon;
    public final MaterialTextView nameTv;
    public final CellMyplanListParkhourItemBinding openParkLl;
    public final LinearLayout purchasedItemLayout;
    public final ImageView qrcodeIcon;
    public final LinearLayout rightAreaLayout;
    private final LinearLayout rootView;
    public final CardView sortIv;
    public final View stakeholder;
    public final MaterialTextView subtitleTv;
    public final View upLine;

    private CellMyplanPurchasedItemBinding(LinearLayout linearLayout, MaterialTextView materialTextView, MaterialTextView materialTextView2, LinearLayout linearLayout2, MaterialTextView materialTextView3, ImageView imageView, ConstraintLayout constraintLayout, MaterialTextView materialTextView4, TextView textView, MaterialTextView materialTextView5, View view, CircleImageView circleImageView, AppCompatTextView appCompatTextView, CardView cardView, CardView cardView2, ImageView imageView2, MaterialTextView materialTextView6, CellMyplanListParkhourItemBinding cellMyplanListParkhourItemBinding, LinearLayout linearLayout3, ImageView imageView3, LinearLayout linearLayout4, CardView cardView3, View view2, MaterialTextView materialTextView7, View view3) {
        this.rootView = linearLayout;
        this.availableTimeTv = materialTextView;
        this.availableTipTv = materialTextView2;
        this.bgPurchasedLayout = linearLayout2;
        this.cardTitleTv = materialTextView3;
        this.checkedInIv = imageView;
        this.clBgView = constraintLayout;
        this.countTv = materialTextView4;
        this.defaultPreviewTv = textView;
        this.descriptionTv = materialTextView5;
        this.downLine = view;
        this.imageIv = circleImageView;
        this.indexTv = appCompatTextView;
        this.itemCardView = cardView;
        this.itemIndexCardView = cardView2;
        this.membersIcon = imageView2;
        this.nameTv = materialTextView6;
        this.openParkLl = cellMyplanListParkhourItemBinding;
        this.purchasedItemLayout = linearLayout3;
        this.qrcodeIcon = imageView3;
        this.rightAreaLayout = linearLayout4;
        this.sortIv = cardView3;
        this.stakeholder = view2;
        this.subtitleTv = materialTextView7;
        this.upLine = view3;
    }

    public static CellMyplanPurchasedItemBinding bind(View view) {
        View viewFindChildViewById;
        View viewFindChildViewById2;
        View viewFindChildViewById3;
        View viewFindChildViewById4;
        int i = R.id.available_time_tv;
        MaterialTextView materialTextView = (MaterialTextView) ViewBindings.findChildViewById(view, i);
        if (materialTextView != null) {
            i = R.id.available_tip_tv;
            MaterialTextView materialTextView2 = (MaterialTextView) ViewBindings.findChildViewById(view, i);
            if (materialTextView2 != null) {
                i = R.id.bg_purchased_layout;
                LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(view, i);
                if (linearLayout != null) {
                    i = R.id.card_title_tv;
                    MaterialTextView materialTextView3 = (MaterialTextView) ViewBindings.findChildViewById(view, i);
                    if (materialTextView3 != null) {
                        i = R.id.checked_in_iv;
                        ImageView imageView = (ImageView) ViewBindings.findChildViewById(view, i);
                        if (imageView != null) {
                            i = R.id.cl_bg_view;
                            ConstraintLayout constraintLayout = (ConstraintLayout) ViewBindings.findChildViewById(view, i);
                            if (constraintLayout != null) {
                                i = R.id.count_tv;
                                MaterialTextView materialTextView4 = (MaterialTextView) ViewBindings.findChildViewById(view, i);
                                if (materialTextView4 != null) {
                                    i = R.id.default_preview_tv;
                                    TextView textView = (TextView) ViewBindings.findChildViewById(view, i);
                                    if (textView != null) {
                                        i = R.id.description_tv;
                                        MaterialTextView materialTextView5 = (MaterialTextView) ViewBindings.findChildViewById(view, i);
                                        if (materialTextView5 != null && (viewFindChildViewById = ViewBindings.findChildViewById(view, (i = R.id.down_line))) != null) {
                                            i = R.id.image_iv;
                                            CircleImageView circleImageView = (CircleImageView) ViewBindings.findChildViewById(view, i);
                                            if (circleImageView != null) {
                                                i = R.id.index_tv;
                                                AppCompatTextView appCompatTextView = (AppCompatTextView) ViewBindings.findChildViewById(view, i);
                                                if (appCompatTextView != null) {
                                                    i = R.id.item_card_view;
                                                    CardView cardView = (CardView) ViewBindings.findChildViewById(view, i);
                                                    if (cardView != null) {
                                                        i = R.id.item_index_card_view;
                                                        CardView cardView2 = (CardView) ViewBindings.findChildViewById(view, i);
                                                        if (cardView2 != null) {
                                                            i = R.id.members_icon;
                                                            ImageView imageView2 = (ImageView) ViewBindings.findChildViewById(view, i);
                                                            if (imageView2 != null) {
                                                                i = R.id.name_tv;
                                                                MaterialTextView materialTextView6 = (MaterialTextView) ViewBindings.findChildViewById(view, i);
                                                                if (materialTextView6 != null && (viewFindChildViewById2 = ViewBindings.findChildViewById(view, (i = R.id.open_park_ll))) != null) {
                                                                    CellMyplanListParkhourItemBinding cellMyplanListParkhourItemBindingBind = CellMyplanListParkhourItemBinding.bind(viewFindChildViewById2);
                                                                    i = R.id.purchased_item_layout;
                                                                    LinearLayout linearLayout2 = (LinearLayout) ViewBindings.findChildViewById(view, i);
                                                                    if (linearLayout2 != null) {
                                                                        i = R.id.qrcode_icon;
                                                                        ImageView imageView3 = (ImageView) ViewBindings.findChildViewById(view, i);
                                                                        if (imageView3 != null) {
                                                                            i = R.id.right_area_layout;
                                                                            LinearLayout linearLayout3 = (LinearLayout) ViewBindings.findChildViewById(view, i);
                                                                            if (linearLayout3 != null) {
                                                                                i = R.id.sort_iv;
                                                                                CardView cardView3 = (CardView) ViewBindings.findChildViewById(view, i);
                                                                                if (cardView3 != null && (viewFindChildViewById3 = ViewBindings.findChildViewById(view, (i = R.id.stakeholder))) != null) {
                                                                                    i = R.id.subtitle_tv;
                                                                                    MaterialTextView materialTextView7 = (MaterialTextView) ViewBindings.findChildViewById(view, i);
                                                                                    if (materialTextView7 != null && (viewFindChildViewById4 = ViewBindings.findChildViewById(view, (i = R.id.up_line))) != null) {
                                                                                        return new CellMyplanPurchasedItemBinding((LinearLayout) view, materialTextView, materialTextView2, linearLayout, materialTextView3, imageView, constraintLayout, materialTextView4, textView, materialTextView5, viewFindChildViewById, circleImageView, appCompatTextView, cardView, cardView2, imageView2, materialTextView6, cellMyplanListParkhourItemBindingBind, linearLayout2, imageView3, linearLayout3, cardView3, viewFindChildViewById3, materialTextView7, viewFindChildViewById4);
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
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static CellMyplanPurchasedItemBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static CellMyplanPurchasedItemBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.cell_myplan_purchased_item, viewGroup, false);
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
