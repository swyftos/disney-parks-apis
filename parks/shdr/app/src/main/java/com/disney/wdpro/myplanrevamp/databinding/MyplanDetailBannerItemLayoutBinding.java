package com.disney.wdpro.myplanrevamp.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.cardview.widget.CardView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.disney.wdpro.myplanrevamp.R;
import com.google.android.material.textview.MaterialTextView;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public final class MyplanDetailBannerItemLayoutBinding implements ViewBinding {
    public final MaterialTextView countTv;
    public final MaterialTextView idNumberTv;
    public final ImageView invalidQrCodeIv;
    public final MaterialTextView nameTv;
    public final CardView qrCodeCard;
    public final FrameLayout qrCodeFl;
    public final ImageView qrCodeIv;
    public final ImageView qrCodeTagIv;
    public final ImageView redemptionQrcodeRefreshImageView;
    public final LinearLayout redemptionQrcodeRefreshLayout;
    public final TextView redemptionQrcodeRefreshText;
    public final MaterialTextView redemptionTimeTick;
    private final LinearLayout rootView;
    public final MaterialTextView ticketNumberTv;

    private MyplanDetailBannerItemLayoutBinding(LinearLayout linearLayout, MaterialTextView materialTextView, MaterialTextView materialTextView2, ImageView imageView, MaterialTextView materialTextView3, CardView cardView, FrameLayout frameLayout, ImageView imageView2, ImageView imageView3, ImageView imageView4, LinearLayout linearLayout2, TextView textView, MaterialTextView materialTextView4, MaterialTextView materialTextView5) {
        this.rootView = linearLayout;
        this.countTv = materialTextView;
        this.idNumberTv = materialTextView2;
        this.invalidQrCodeIv = imageView;
        this.nameTv = materialTextView3;
        this.qrCodeCard = cardView;
        this.qrCodeFl = frameLayout;
        this.qrCodeIv = imageView2;
        this.qrCodeTagIv = imageView3;
        this.redemptionQrcodeRefreshImageView = imageView4;
        this.redemptionQrcodeRefreshLayout = linearLayout2;
        this.redemptionQrcodeRefreshText = textView;
        this.redemptionTimeTick = materialTextView4;
        this.ticketNumberTv = materialTextView5;
    }

    public static MyplanDetailBannerItemLayoutBinding bind(View view) {
        int i = R.id.count_tv;
        MaterialTextView materialTextView = (MaterialTextView) ViewBindings.findChildViewById(view, i);
        if (materialTextView != null) {
            i = R.id.id_number_tv;
            MaterialTextView materialTextView2 = (MaterialTextView) ViewBindings.findChildViewById(view, i);
            if (materialTextView2 != null) {
                i = R.id.invalid_qr_code_iv;
                ImageView imageView = (ImageView) ViewBindings.findChildViewById(view, i);
                if (imageView != null) {
                    i = R.id.name_tv;
                    MaterialTextView materialTextView3 = (MaterialTextView) ViewBindings.findChildViewById(view, i);
                    if (materialTextView3 != null) {
                        i = R.id.qr_code_card;
                        CardView cardView = (CardView) ViewBindings.findChildViewById(view, i);
                        if (cardView != null) {
                            i = R.id.qr_code_fl;
                            FrameLayout frameLayout = (FrameLayout) ViewBindings.findChildViewById(view, i);
                            if (frameLayout != null) {
                                i = R.id.qr_code_iv;
                                ImageView imageView2 = (ImageView) ViewBindings.findChildViewById(view, i);
                                if (imageView2 != null) {
                                    i = R.id.qr_code_tag_iv;
                                    ImageView imageView3 = (ImageView) ViewBindings.findChildViewById(view, i);
                                    if (imageView3 != null) {
                                        i = R.id.redemption_qrcode_refresh_image_view;
                                        ImageView imageView4 = (ImageView) ViewBindings.findChildViewById(view, i);
                                        if (imageView4 != null) {
                                            i = R.id.redemption_qrcode_refresh_layout;
                                            LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(view, i);
                                            if (linearLayout != null) {
                                                i = R.id.redemption_qrcode_refresh_text;
                                                TextView textView = (TextView) ViewBindings.findChildViewById(view, i);
                                                if (textView != null) {
                                                    i = R.id.redemption_time_tick;
                                                    MaterialTextView materialTextView4 = (MaterialTextView) ViewBindings.findChildViewById(view, i);
                                                    if (materialTextView4 != null) {
                                                        i = R.id.ticket_number_tv;
                                                        MaterialTextView materialTextView5 = (MaterialTextView) ViewBindings.findChildViewById(view, i);
                                                        if (materialTextView5 != null) {
                                                            return new MyplanDetailBannerItemLayoutBinding((LinearLayout) view, materialTextView, materialTextView2, imageView, materialTextView3, cardView, frameLayout, imageView2, imageView3, imageView4, linearLayout, textView, materialTextView4, materialTextView5);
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

    public static MyplanDetailBannerItemLayoutBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static MyplanDetailBannerItemLayoutBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.myplan_detail_banner_item_layout, viewGroup, false);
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
