package com.disney.wdpro.smed_ui.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.cardview.widget.CardView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.disney.wdpro.smed_ui.R;
import com.google.android.material.textview.MaterialTextView;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
public final class ItemLuckyDrawMagicalRoundBinding implements ViewBinding {
    public final LinearLayout bundleLinearLayout;
    public final MaterialTextView dateNameTextView;
    public final LinearLayout itemLayout;
    public final MaterialTextView magicalDateTextView;
    public final MaterialTextView partySizeTextView;
    public final ImageView placeHolderIcon;
    public final CardView resultIcon;
    public final ImageView resultImage;
    public final MaterialTextView resultName;
    public final Button resultRedeem;
    private final CardView rootView;
    public final LinearLayout winnerLinearLayout;
    public final MaterialTextView winnerTextView;

    private ItemLuckyDrawMagicalRoundBinding(CardView cardView, LinearLayout linearLayout, MaterialTextView materialTextView, LinearLayout linearLayout2, MaterialTextView materialTextView2, MaterialTextView materialTextView3, ImageView imageView, CardView cardView2, ImageView imageView2, MaterialTextView materialTextView4, Button button, LinearLayout linearLayout3, MaterialTextView materialTextView5) {
        this.rootView = cardView;
        this.bundleLinearLayout = linearLayout;
        this.dateNameTextView = materialTextView;
        this.itemLayout = linearLayout2;
        this.magicalDateTextView = materialTextView2;
        this.partySizeTextView = materialTextView3;
        this.placeHolderIcon = imageView;
        this.resultIcon = cardView2;
        this.resultImage = imageView2;
        this.resultName = materialTextView4;
        this.resultRedeem = button;
        this.winnerLinearLayout = linearLayout3;
        this.winnerTextView = materialTextView5;
    }

    public static ItemLuckyDrawMagicalRoundBinding bind(View view) {
        int i = R.id.bundle_linear_layout;
        LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(view, i);
        if (linearLayout != null) {
            i = R.id.date_name_text_view;
            MaterialTextView materialTextView = (MaterialTextView) ViewBindings.findChildViewById(view, i);
            if (materialTextView != null) {
                i = R.id.item_layout;
                LinearLayout linearLayout2 = (LinearLayout) ViewBindings.findChildViewById(view, i);
                if (linearLayout2 != null) {
                    i = R.id.magical_date_text_view;
                    MaterialTextView materialTextView2 = (MaterialTextView) ViewBindings.findChildViewById(view, i);
                    if (materialTextView2 != null) {
                        i = R.id.party_size_text_view;
                        MaterialTextView materialTextView3 = (MaterialTextView) ViewBindings.findChildViewById(view, i);
                        if (materialTextView3 != null) {
                            i = R.id.place_holder_icon;
                            ImageView imageView = (ImageView) ViewBindings.findChildViewById(view, i);
                            if (imageView != null) {
                                i = R.id.result_icon;
                                CardView cardView = (CardView) ViewBindings.findChildViewById(view, i);
                                if (cardView != null) {
                                    i = R.id.result_image;
                                    ImageView imageView2 = (ImageView) ViewBindings.findChildViewById(view, i);
                                    if (imageView2 != null) {
                                        i = R.id.result_name;
                                        MaterialTextView materialTextView4 = (MaterialTextView) ViewBindings.findChildViewById(view, i);
                                        if (materialTextView4 != null) {
                                            i = R.id.result_redeem;
                                            Button button = (Button) ViewBindings.findChildViewById(view, i);
                                            if (button != null) {
                                                i = R.id.winner_linear_layout;
                                                LinearLayout linearLayout3 = (LinearLayout) ViewBindings.findChildViewById(view, i);
                                                if (linearLayout3 != null) {
                                                    i = R.id.winner_text_view;
                                                    MaterialTextView materialTextView5 = (MaterialTextView) ViewBindings.findChildViewById(view, i);
                                                    if (materialTextView5 != null) {
                                                        return new ItemLuckyDrawMagicalRoundBinding((CardView) view, linearLayout, materialTextView, linearLayout2, materialTextView2, materialTextView3, imageView, cardView, imageView2, materialTextView4, button, linearLayout3, materialTextView5);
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

    public static ItemLuckyDrawMagicalRoundBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static ItemLuckyDrawMagicalRoundBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.item_lucky_draw_magical_round, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // androidx.viewbinding.ViewBinding
    public CardView getRoot() {
        return this.rootView;
    }
}
