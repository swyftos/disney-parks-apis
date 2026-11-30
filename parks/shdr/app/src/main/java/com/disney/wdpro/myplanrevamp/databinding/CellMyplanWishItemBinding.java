package com.disney.wdpro.myplanrevamp.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.cardview.widget.CardView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.airbnb.lottie.LottieAnimationView;
import com.disney.wdpro.myplanrevamp.R;
import com.disney.wdpro.support.widget.CircleImageView;
import com.google.android.material.textview.MaterialTextView;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public final class CellMyplanWishItemBinding implements ViewBinding {
    public final ImageView arrowIv;
    public final ImageView checkedInIv;
    public final ImageView checkinIconIv;
    public final LinearLayout checkinLayout;
    public final LottieAnimationView checkinSuccessLav;
    public final LinearLayout couponTag;
    public final TextView defaultPreviewTv;
    public final ImageView deleteIv;
    public final View downLine;
    public final LinearLayout dpaTag;
    public final MaterialTextView dspDescriptionTv;
    public final ImageView dspIconIv;
    public final LinearLayout dspLayout;
    public final CircleImageView imageIv;
    public final AppCompatTextView indexTv;
    public final CardView itemCardView;
    public final CardView itemIndexCardView;
    public final LinearLayout itemLayout;
    public final ConstraintLayout itemLayoutConstraint;
    public final MaterialTextView leftWaitTimeTv;
    public final MaterialTextView nameTv;
    public final CellMyplanListParkhourItemBinding openParkLl;
    public final MyplanRevampItemReminderTipLayoutBinding reminderTipView;
    public final FrameLayout rightFrameLayout;
    private final LinearLayout rootView;
    public final CardView sortIv;
    public final MaterialTextView statusTv;
    public final MaterialTextView subtitleTv;
    public final View upLine;
    public final LinearLayout waitTimeLl;
    public final MaterialTextView waitTimeTv;

    private CellMyplanWishItemBinding(LinearLayout linearLayout, ImageView imageView, ImageView imageView2, ImageView imageView3, LinearLayout linearLayout2, LottieAnimationView lottieAnimationView, LinearLayout linearLayout3, TextView textView, ImageView imageView4, View view, LinearLayout linearLayout4, MaterialTextView materialTextView, ImageView imageView5, LinearLayout linearLayout5, CircleImageView circleImageView, AppCompatTextView appCompatTextView, CardView cardView, CardView cardView2, LinearLayout linearLayout6, ConstraintLayout constraintLayout, MaterialTextView materialTextView2, MaterialTextView materialTextView3, CellMyplanListParkhourItemBinding cellMyplanListParkhourItemBinding, MyplanRevampItemReminderTipLayoutBinding myplanRevampItemReminderTipLayoutBinding, FrameLayout frameLayout, CardView cardView3, MaterialTextView materialTextView4, MaterialTextView materialTextView5, View view2, LinearLayout linearLayout7, MaterialTextView materialTextView6) {
        this.rootView = linearLayout;
        this.arrowIv = imageView;
        this.checkedInIv = imageView2;
        this.checkinIconIv = imageView3;
        this.checkinLayout = linearLayout2;
        this.checkinSuccessLav = lottieAnimationView;
        this.couponTag = linearLayout3;
        this.defaultPreviewTv = textView;
        this.deleteIv = imageView4;
        this.downLine = view;
        this.dpaTag = linearLayout4;
        this.dspDescriptionTv = materialTextView;
        this.dspIconIv = imageView5;
        this.dspLayout = linearLayout5;
        this.imageIv = circleImageView;
        this.indexTv = appCompatTextView;
        this.itemCardView = cardView;
        this.itemIndexCardView = cardView2;
        this.itemLayout = linearLayout6;
        this.itemLayoutConstraint = constraintLayout;
        this.leftWaitTimeTv = materialTextView2;
        this.nameTv = materialTextView3;
        this.openParkLl = cellMyplanListParkhourItemBinding;
        this.reminderTipView = myplanRevampItemReminderTipLayoutBinding;
        this.rightFrameLayout = frameLayout;
        this.sortIv = cardView3;
        this.statusTv = materialTextView4;
        this.subtitleTv = materialTextView5;
        this.upLine = view2;
        this.waitTimeLl = linearLayout7;
        this.waitTimeTv = materialTextView6;
    }

    public static CellMyplanWishItemBinding bind(View view) {
        View viewFindChildViewById;
        View viewFindChildViewById2;
        View viewFindChildViewById3;
        int i = R.id.arrow_iv;
        ImageView imageView = (ImageView) ViewBindings.findChildViewById(view, i);
        if (imageView != null) {
            i = R.id.checked_in_iv;
            ImageView imageView2 = (ImageView) ViewBindings.findChildViewById(view, i);
            if (imageView2 != null) {
                i = R.id.checkin_icon_iv;
                ImageView imageView3 = (ImageView) ViewBindings.findChildViewById(view, i);
                if (imageView3 != null) {
                    i = R.id.checkin_layout;
                    LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(view, i);
                    if (linearLayout != null) {
                        i = R.id.checkin_success_lav;
                        LottieAnimationView lottieAnimationView = (LottieAnimationView) ViewBindings.findChildViewById(view, i);
                        if (lottieAnimationView != null) {
                            i = R.id.coupon_tag;
                            LinearLayout linearLayout2 = (LinearLayout) ViewBindings.findChildViewById(view, i);
                            if (linearLayout2 != null) {
                                i = R.id.default_preview_tv;
                                TextView textView = (TextView) ViewBindings.findChildViewById(view, i);
                                if (textView != null) {
                                    i = R.id.delete_iv;
                                    ImageView imageView4 = (ImageView) ViewBindings.findChildViewById(view, i);
                                    if (imageView4 != null && (viewFindChildViewById = ViewBindings.findChildViewById(view, (i = R.id.down_line))) != null) {
                                        i = R.id.dpa_tag;
                                        LinearLayout linearLayout3 = (LinearLayout) ViewBindings.findChildViewById(view, i);
                                        if (linearLayout3 != null) {
                                            i = R.id.dsp_description_tv;
                                            MaterialTextView materialTextView = (MaterialTextView) ViewBindings.findChildViewById(view, i);
                                            if (materialTextView != null) {
                                                i = R.id.dsp_icon_iv;
                                                ImageView imageView5 = (ImageView) ViewBindings.findChildViewById(view, i);
                                                if (imageView5 != null) {
                                                    i = R.id.dsp_layout;
                                                    LinearLayout linearLayout4 = (LinearLayout) ViewBindings.findChildViewById(view, i);
                                                    if (linearLayout4 != null) {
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
                                                                        i = R.id.item_layout;
                                                                        LinearLayout linearLayout5 = (LinearLayout) ViewBindings.findChildViewById(view, i);
                                                                        if (linearLayout5 != null) {
                                                                            i = R.id.item_layout_constraint;
                                                                            ConstraintLayout constraintLayout = (ConstraintLayout) ViewBindings.findChildViewById(view, i);
                                                                            if (constraintLayout != null) {
                                                                                i = R.id.left_wait_time_tv;
                                                                                MaterialTextView materialTextView2 = (MaterialTextView) ViewBindings.findChildViewById(view, i);
                                                                                if (materialTextView2 != null) {
                                                                                    i = R.id.name_tv;
                                                                                    MaterialTextView materialTextView3 = (MaterialTextView) ViewBindings.findChildViewById(view, i);
                                                                                    if (materialTextView3 != null && (viewFindChildViewById2 = ViewBindings.findChildViewById(view, (i = R.id.open_park_ll))) != null) {
                                                                                        CellMyplanListParkhourItemBinding cellMyplanListParkhourItemBindingBind = CellMyplanListParkhourItemBinding.bind(viewFindChildViewById2);
                                                                                        i = R.id.reminder_tip_view;
                                                                                        View viewFindChildViewById4 = ViewBindings.findChildViewById(view, i);
                                                                                        if (viewFindChildViewById4 != null) {
                                                                                            MyplanRevampItemReminderTipLayoutBinding myplanRevampItemReminderTipLayoutBindingBind = MyplanRevampItemReminderTipLayoutBinding.bind(viewFindChildViewById4);
                                                                                            i = R.id.right_frame_layout;
                                                                                            FrameLayout frameLayout = (FrameLayout) ViewBindings.findChildViewById(view, i);
                                                                                            if (frameLayout != null) {
                                                                                                i = R.id.sort_iv;
                                                                                                CardView cardView3 = (CardView) ViewBindings.findChildViewById(view, i);
                                                                                                if (cardView3 != null) {
                                                                                                    i = R.id.status_tv;
                                                                                                    MaterialTextView materialTextView4 = (MaterialTextView) ViewBindings.findChildViewById(view, i);
                                                                                                    if (materialTextView4 != null) {
                                                                                                        i = R.id.subtitle_tv;
                                                                                                        MaterialTextView materialTextView5 = (MaterialTextView) ViewBindings.findChildViewById(view, i);
                                                                                                        if (materialTextView5 != null && (viewFindChildViewById3 = ViewBindings.findChildViewById(view, (i = R.id.up_line))) != null) {
                                                                                                            i = R.id.wait_time_ll;
                                                                                                            LinearLayout linearLayout6 = (LinearLayout) ViewBindings.findChildViewById(view, i);
                                                                                                            if (linearLayout6 != null) {
                                                                                                                i = R.id.wait_time_tv;
                                                                                                                MaterialTextView materialTextView6 = (MaterialTextView) ViewBindings.findChildViewById(view, i);
                                                                                                                if (materialTextView6 != null) {
                                                                                                                    return new CellMyplanWishItemBinding((LinearLayout) view, imageView, imageView2, imageView3, linearLayout, lottieAnimationView, linearLayout2, textView, imageView4, viewFindChildViewById, linearLayout3, materialTextView, imageView5, linearLayout4, circleImageView, appCompatTextView, cardView, cardView2, linearLayout5, constraintLayout, materialTextView2, materialTextView3, cellMyplanListParkhourItemBindingBind, myplanRevampItemReminderTipLayoutBindingBind, frameLayout, cardView3, materialTextView4, materialTextView5, viewFindChildViewById3, linearLayout6, materialTextView6);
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
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static CellMyplanWishItemBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static CellMyplanWishItemBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.cell_myplan_wish_item, viewGroup, false);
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
