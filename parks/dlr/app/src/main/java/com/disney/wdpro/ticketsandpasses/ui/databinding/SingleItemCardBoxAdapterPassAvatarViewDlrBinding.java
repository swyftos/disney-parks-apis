package com.disney.wdpro.ticketsandpasses.ui.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.cardview.widget.CardView;
import com.disney.wdpro.ticketsandpasses.ui.R;
import z9.a;
import z9.b;

/* JADX INFO: loaded from: dlr-dex\classes28.dex */
public final class SingleItemCardBoxAdapterPassAvatarViewDlrBinding implements a {
    public final TextView addOnsName;
    public final TextView ageGroup;
    public final ImageView avatar;
    public final ImageView barcodeImage;
    public final FrameLayout barcodeImageFramelayout;
    public final LinearLayout barcodeImageLayoutGroup;
    public final TextView barcodeNumber;
    public final TextView cardName;
    public final TextView daysRemainingDay;
    public final TextView daysRemainingText;
    public final CardView entitlementBrick;
    public final LinearLayout layoutPassHeader;
    public final TextView ownerName;
    public final TextView resortPackageTv;
    private final LinearLayout rootView;
    public final TextView validDates;
    public final LinearLayout validDatesLayoutGroup;
    public final LinearLayout validDaysRemainingLayoutGroup;
    public final TextView validityLabel;

    private SingleItemCardBoxAdapterPassAvatarViewDlrBinding(LinearLayout linearLayout, TextView textView, TextView textView2, ImageView imageView, ImageView imageView2, FrameLayout frameLayout, LinearLayout linearLayout2, TextView textView3, TextView textView4, TextView textView5, TextView textView6, CardView cardView, LinearLayout linearLayout3, TextView textView7, TextView textView8, TextView textView9, LinearLayout linearLayout4, LinearLayout linearLayout5, TextView textView10) {
        this.rootView = linearLayout;
        this.addOnsName = textView;
        this.ageGroup = textView2;
        this.avatar = imageView;
        this.barcodeImage = imageView2;
        this.barcodeImageFramelayout = frameLayout;
        this.barcodeImageLayoutGroup = linearLayout2;
        this.barcodeNumber = textView3;
        this.cardName = textView4;
        this.daysRemainingDay = textView5;
        this.daysRemainingText = textView6;
        this.entitlementBrick = cardView;
        this.layoutPassHeader = linearLayout3;
        this.ownerName = textView7;
        this.resortPackageTv = textView8;
        this.validDates = textView9;
        this.validDatesLayoutGroup = linearLayout4;
        this.validDaysRemainingLayoutGroup = linearLayout5;
        this.validityLabel = textView10;
    }

    public static SingleItemCardBoxAdapterPassAvatarViewDlrBinding bind(View view) {
        CardView cardViewA;
        int i = R.id.add_ons_name;
        TextView textView = (TextView) b.a(view, i);
        if (textView != null) {
            i = R.id.age_group;
            TextView textView2 = (TextView) b.a(view, i);
            if (textView2 != null) {
                i = R.id.avatar;
                ImageView imageView = (ImageView) b.a(view, i);
                if (imageView != null) {
                    i = R.id.barcode_image;
                    ImageView imageView2 = (ImageView) b.a(view, i);
                    if (imageView2 != null) {
                        i = R.id.barcode_image_framelayout;
                        FrameLayout frameLayout = (FrameLayout) b.a(view, i);
                        if (frameLayout != null) {
                            i = R.id.barcode_image_layout_group;
                            LinearLayout linearLayout = (LinearLayout) b.a(view, i);
                            if (linearLayout != null) {
                                i = R.id.barcode_number;
                                TextView textView3 = (TextView) b.a(view, i);
                                if (textView3 != null) {
                                    i = R.id.card_name;
                                    TextView textView4 = (TextView) b.a(view, i);
                                    if (textView4 != null) {
                                        i = R.id.days_remaining_day;
                                        TextView textView5 = (TextView) b.a(view, i);
                                        if (textView5 != null) {
                                            i = R.id.days_remaining_text;
                                            TextView textView6 = (TextView) b.a(view, i);
                                            if (textView6 != null && (cardViewA = b.a(view, (i = R.id.entitlement_brick))) != null) {
                                                i = R.id.layout_pass_header;
                                                LinearLayout linearLayout2 = (LinearLayout) b.a(view, i);
                                                if (linearLayout2 != null) {
                                                    i = R.id.owner_name;
                                                    TextView textView7 = (TextView) b.a(view, i);
                                                    if (textView7 != null) {
                                                        i = R.id.resort_package_tv;
                                                        TextView textView8 = (TextView) b.a(view, i);
                                                        if (textView8 != null) {
                                                            i = R.id.valid_dates;
                                                            TextView textView9 = (TextView) b.a(view, i);
                                                            if (textView9 != null) {
                                                                i = R.id.valid_dates_layout_group;
                                                                LinearLayout linearLayout3 = (LinearLayout) b.a(view, i);
                                                                if (linearLayout3 != null) {
                                                                    i = R.id.valid_days_remaining_layout_group;
                                                                    LinearLayout linearLayout4 = (LinearLayout) b.a(view, i);
                                                                    if (linearLayout4 != null) {
                                                                        i = R.id.validity_label;
                                                                        TextView textView10 = (TextView) b.a(view, i);
                                                                        if (textView10 != null) {
                                                                            return new SingleItemCardBoxAdapterPassAvatarViewDlrBinding((LinearLayout) view, textView, textView2, imageView, imageView2, frameLayout, linearLayout, textView3, textView4, textView5, textView6, cardViewA, linearLayout2, textView7, textView8, textView9, linearLayout3, linearLayout4, textView10);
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

    public static SingleItemCardBoxAdapterPassAvatarViewDlrBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static SingleItemCardBoxAdapterPassAvatarViewDlrBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.single_item_card_box_adapter_pass_avatar_view_dlr, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public LinearLayout getRoot() {
        return this.rootView;
    }
}
