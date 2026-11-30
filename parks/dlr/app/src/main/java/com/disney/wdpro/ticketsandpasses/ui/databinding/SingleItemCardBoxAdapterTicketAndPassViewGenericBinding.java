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
public final class SingleItemCardBoxAdapterTicketAndPassViewGenericBinding implements a {
    public final TextView addOnsName;
    public final TextView ageGroup;
    public final ImageView barcodeImage;
    public final FrameLayout barcodeImageFramelayout;
    public final LinearLayout barcodeImageLayoutGroup;
    public final TextView barcodeNumber;
    public final TextView cardName;
    public final CardView entitlementBrick;
    public final ImageView imgBottomBrick;
    public final ImageView imgTopBrick;
    public final LinearLayout individualGatesOgaValidDaysRemainingLayoutGroup;
    public final LinearLayout individualGatesThemeParkValidDaysRemainingLayoutGroup;
    public final LinearLayout individualGatesWaterParkValidDaysRemainingLayoutGroup;
    public final FrameLayout layoutPassHeader;
    public final TextView ogaLabel;
    public final LinearLayout ogaValidVisitsRemainingLayoutGroup;
    public final TextView ogaVisitsRemaining;
    public final TextView ownerName;
    public final TextView paperTicketRequiredDescription;
    public final LinearLayout paperTicketRequiredLayoutGroup;
    public final TextView paperTicketRequiredTitle;
    public final TextView parkEntryDescription;
    public final LinearLayout parkEntryLayoutGroup;
    public final TextView parkEntryTitle;
    public final TextView parkHours;
    public final TextView parkHoursLabel;
    public final LinearLayout parkHoursLayoutGroup;
    public final TextView resortPackageTv;
    private final LinearLayout rootView;
    public final TextView seeImportantDetails;
    public final TextView themeParksDaysRemaining;
    public final TextView themeParksLabel;
    public final TextView useCount;
    public final TextView validDates;
    public final LinearLayout validDatesLayoutGroup;
    public final LinearLayout validDaysRemainingLayoutGroup;
    public final LinearLayout validInfoViewLayoutGroup;
    public final TextView validityLabel;
    public final TextView wpsOgaLabel;
    public final LinearLayout wpsOgaValidVisitsRemainingLayoutGroup;
    public final TextView wpsOgaVisitsRemaining;

    private SingleItemCardBoxAdapterTicketAndPassViewGenericBinding(LinearLayout linearLayout, TextView textView, TextView textView2, ImageView imageView, FrameLayout frameLayout, LinearLayout linearLayout2, TextView textView3, TextView textView4, CardView cardView, ImageView imageView2, ImageView imageView3, LinearLayout linearLayout3, LinearLayout linearLayout4, LinearLayout linearLayout5, FrameLayout frameLayout2, TextView textView5, LinearLayout linearLayout6, TextView textView6, TextView textView7, TextView textView8, LinearLayout linearLayout7, TextView textView9, TextView textView10, LinearLayout linearLayout8, TextView textView11, TextView textView12, TextView textView13, LinearLayout linearLayout9, TextView textView14, TextView textView15, TextView textView16, TextView textView17, TextView textView18, TextView textView19, LinearLayout linearLayout10, LinearLayout linearLayout11, LinearLayout linearLayout12, TextView textView20, TextView textView21, LinearLayout linearLayout13, TextView textView22) {
        this.rootView = linearLayout;
        this.addOnsName = textView;
        this.ageGroup = textView2;
        this.barcodeImage = imageView;
        this.barcodeImageFramelayout = frameLayout;
        this.barcodeImageLayoutGroup = linearLayout2;
        this.barcodeNumber = textView3;
        this.cardName = textView4;
        this.entitlementBrick = cardView;
        this.imgBottomBrick = imageView2;
        this.imgTopBrick = imageView3;
        this.individualGatesOgaValidDaysRemainingLayoutGroup = linearLayout3;
        this.individualGatesThemeParkValidDaysRemainingLayoutGroup = linearLayout4;
        this.individualGatesWaterParkValidDaysRemainingLayoutGroup = linearLayout5;
        this.layoutPassHeader = frameLayout2;
        this.ogaLabel = textView5;
        this.ogaValidVisitsRemainingLayoutGroup = linearLayout6;
        this.ogaVisitsRemaining = textView6;
        this.ownerName = textView7;
        this.paperTicketRequiredDescription = textView8;
        this.paperTicketRequiredLayoutGroup = linearLayout7;
        this.paperTicketRequiredTitle = textView9;
        this.parkEntryDescription = textView10;
        this.parkEntryLayoutGroup = linearLayout8;
        this.parkEntryTitle = textView11;
        this.parkHours = textView12;
        this.parkHoursLabel = textView13;
        this.parkHoursLayoutGroup = linearLayout9;
        this.resortPackageTv = textView14;
        this.seeImportantDetails = textView15;
        this.themeParksDaysRemaining = textView16;
        this.themeParksLabel = textView17;
        this.useCount = textView18;
        this.validDates = textView19;
        this.validDatesLayoutGroup = linearLayout10;
        this.validDaysRemainingLayoutGroup = linearLayout11;
        this.validInfoViewLayoutGroup = linearLayout12;
        this.validityLabel = textView20;
        this.wpsOgaLabel = textView21;
        this.wpsOgaValidVisitsRemainingLayoutGroup = linearLayout13;
        this.wpsOgaVisitsRemaining = textView22;
    }

    public static SingleItemCardBoxAdapterTicketAndPassViewGenericBinding bind(View view) {
        CardView cardViewA;
        int i = R.id.add_ons_name;
        TextView textView = (TextView) b.a(view, i);
        if (textView != null) {
            i = R.id.age_group;
            TextView textView2 = (TextView) b.a(view, i);
            if (textView2 != null) {
                i = R.id.barcode_image;
                ImageView imageView = (ImageView) b.a(view, i);
                if (imageView != null) {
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
                                if (textView4 != null && (cardViewA = b.a(view, (i = R.id.entitlement_brick))) != null) {
                                    i = R.id.img_bottom_brick;
                                    ImageView imageView2 = (ImageView) b.a(view, i);
                                    if (imageView2 != null) {
                                        i = R.id.img_top_brick;
                                        ImageView imageView3 = (ImageView) b.a(view, i);
                                        if (imageView3 != null) {
                                            i = R.id.individual_gates_oga_valid_days_remaining_layout_group;
                                            LinearLayout linearLayout2 = (LinearLayout) b.a(view, i);
                                            if (linearLayout2 != null) {
                                                i = R.id.individual_gates_theme_park_valid_days_remaining_layout_group;
                                                LinearLayout linearLayout3 = (LinearLayout) b.a(view, i);
                                                if (linearLayout3 != null) {
                                                    i = R.id.individual_gates_water_park_valid_days_remaining_layout_group;
                                                    LinearLayout linearLayout4 = (LinearLayout) b.a(view, i);
                                                    if (linearLayout4 != null) {
                                                        i = R.id.layout_pass_header;
                                                        FrameLayout frameLayout2 = (FrameLayout) b.a(view, i);
                                                        if (frameLayout2 != null) {
                                                            i = R.id.oga_label;
                                                            TextView textView5 = (TextView) b.a(view, i);
                                                            if (textView5 != null) {
                                                                i = R.id.oga_valid_visits_remaining_layout_group;
                                                                LinearLayout linearLayout5 = (LinearLayout) b.a(view, i);
                                                                if (linearLayout5 != null) {
                                                                    i = R.id.oga_visits_remaining;
                                                                    TextView textView6 = (TextView) b.a(view, i);
                                                                    if (textView6 != null) {
                                                                        i = R.id.owner_name;
                                                                        TextView textView7 = (TextView) b.a(view, i);
                                                                        if (textView7 != null) {
                                                                            i = R.id.paper_ticket_required_description;
                                                                            TextView textView8 = (TextView) b.a(view, i);
                                                                            if (textView8 != null) {
                                                                                i = R.id.paper_ticket_required_layout_group;
                                                                                LinearLayout linearLayout6 = (LinearLayout) b.a(view, i);
                                                                                if (linearLayout6 != null) {
                                                                                    i = R.id.paper_ticket_required_title;
                                                                                    TextView textView9 = (TextView) b.a(view, i);
                                                                                    if (textView9 != null) {
                                                                                        i = R.id.park_entry_description;
                                                                                        TextView textView10 = (TextView) b.a(view, i);
                                                                                        if (textView10 != null) {
                                                                                            i = R.id.park_entry_layout_group;
                                                                                            LinearLayout linearLayout7 = (LinearLayout) b.a(view, i);
                                                                                            if (linearLayout7 != null) {
                                                                                                i = R.id.park_entry_title;
                                                                                                TextView textView11 = (TextView) b.a(view, i);
                                                                                                if (textView11 != null) {
                                                                                                    i = R.id.park_hours;
                                                                                                    TextView textView12 = (TextView) b.a(view, i);
                                                                                                    if (textView12 != null) {
                                                                                                        i = R.id.park_hours_label;
                                                                                                        TextView textView13 = (TextView) b.a(view, i);
                                                                                                        if (textView13 != null) {
                                                                                                            i = R.id.park_hours_layout_group;
                                                                                                            LinearLayout linearLayout8 = (LinearLayout) b.a(view, i);
                                                                                                            if (linearLayout8 != null) {
                                                                                                                i = R.id.resort_package_tv;
                                                                                                                TextView textView14 = (TextView) b.a(view, i);
                                                                                                                if (textView14 != null) {
                                                                                                                    i = R.id.see_important_details;
                                                                                                                    TextView textView15 = (TextView) b.a(view, i);
                                                                                                                    if (textView15 != null) {
                                                                                                                        i = R.id.theme_parks_days_remaining;
                                                                                                                        TextView textView16 = (TextView) b.a(view, i);
                                                                                                                        if (textView16 != null) {
                                                                                                                            i = R.id.theme_parks_label;
                                                                                                                            TextView textView17 = (TextView) b.a(view, i);
                                                                                                                            if (textView17 != null) {
                                                                                                                                i = R.id.use_count;
                                                                                                                                TextView textView18 = (TextView) b.a(view, i);
                                                                                                                                if (textView18 != null) {
                                                                                                                                    i = R.id.valid_dates;
                                                                                                                                    TextView textView19 = (TextView) b.a(view, i);
                                                                                                                                    if (textView19 != null) {
                                                                                                                                        i = R.id.valid_dates_layout_group;
                                                                                                                                        LinearLayout linearLayout9 = (LinearLayout) b.a(view, i);
                                                                                                                                        if (linearLayout9 != null) {
                                                                                                                                            i = R.id.valid_days_remaining_layout_group;
                                                                                                                                            LinearLayout linearLayout10 = (LinearLayout) b.a(view, i);
                                                                                                                                            if (linearLayout10 != null) {
                                                                                                                                                i = R.id.valid_info_view_layout_group;
                                                                                                                                                LinearLayout linearLayout11 = (LinearLayout) b.a(view, i);
                                                                                                                                                if (linearLayout11 != null) {
                                                                                                                                                    i = R.id.validity_label;
                                                                                                                                                    TextView textView20 = (TextView) b.a(view, i);
                                                                                                                                                    if (textView20 != null) {
                                                                                                                                                        i = R.id.wps_oga_label;
                                                                                                                                                        TextView textView21 = (TextView) b.a(view, i);
                                                                                                                                                        if (textView21 != null) {
                                                                                                                                                            i = R.id.wps_oga_valid_visits_remaining_layout_group;
                                                                                                                                                            LinearLayout linearLayout12 = (LinearLayout) b.a(view, i);
                                                                                                                                                            if (linearLayout12 != null) {
                                                                                                                                                                i = R.id.wps_oga_visits_remaining;
                                                                                                                                                                TextView textView22 = (TextView) b.a(view, i);
                                                                                                                                                                if (textView22 != null) {
                                                                                                                                                                    return new SingleItemCardBoxAdapterTicketAndPassViewGenericBinding((LinearLayout) view, textView, textView2, imageView, frameLayout, linearLayout, textView3, textView4, cardViewA, imageView2, imageView3, linearLayout2, linearLayout3, linearLayout4, frameLayout2, textView5, linearLayout5, textView6, textView7, textView8, linearLayout6, textView9, textView10, linearLayout7, textView11, textView12, textView13, linearLayout8, textView14, textView15, textView16, textView17, textView18, textView19, linearLayout9, linearLayout10, linearLayout11, textView20, textView21, linearLayout12, textView22);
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

    public static SingleItemCardBoxAdapterTicketAndPassViewGenericBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static SingleItemCardBoxAdapterTicketAndPassViewGenericBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.single_item_card_box_adapter_ticket_and_pass_view_generic, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public LinearLayout getRoot() {
        return this.rootView;
    }
}
