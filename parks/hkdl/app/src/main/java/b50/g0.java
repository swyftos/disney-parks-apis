package b50;

import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.cardview.widget.CardView;
import androidx.constraintlayout.widget.ConstraintLayout;

/* JADX INFO: loaded from: hkdl-dex\classes9.dex */
public final class g0 implements s9.a {
    public final ConstraintLayout additionalHours;
    public final TextView changeParkCta;
    public final TextView extraMagicHoursText;
    public final TextView parkHopperHoursText;
    public final ImageView parkImage;
    public final TextView parkName;
    public final TextView parkTime;
    private final CardView rootView;
    public final CardView selectParkContainer;
    public final LinearLayout selectParkItem;

    private g0(CardView cardView, ConstraintLayout constraintLayout, TextView textView, TextView textView2, TextView textView3, ImageView imageView, TextView textView4, TextView textView5, CardView cardView2, LinearLayout linearLayout) {
        this.rootView = cardView;
        this.additionalHours = constraintLayout;
        this.changeParkCta = textView;
        this.extraMagicHoursText = textView2;
        this.parkHopperHoursText = textView3;
        this.parkImage = imageView;
        this.parkName = textView4;
        this.parkTime = textView5;
        this.selectParkContainer = cardView2;
        this.selectParkItem = linearLayout;
    }

    public static g0 a(View view) {
        int i = b40.f.additional_hours;
        ConstraintLayout constraintLayoutA = s9.b.a(view, i);
        if (constraintLayoutA != null) {
            i = b40.f.change_park_cta;
            TextView textView = (TextView) s9.b.a(view, i);
            if (textView != null) {
                i = b40.f.extra_magic_hours_text;
                TextView textView2 = (TextView) s9.b.a(view, i);
                if (textView2 != null) {
                    i = b40.f.park_hopper_hours_text;
                    TextView textView3 = (TextView) s9.b.a(view, i);
                    if (textView3 != null) {
                        i = b40.f.park_image;
                        ImageView imageView = (ImageView) s9.b.a(view, i);
                        if (imageView != null) {
                            i = b40.f.park_name;
                            TextView textView4 = (TextView) s9.b.a(view, i);
                            if (textView4 != null) {
                                i = b40.f.park_time;
                                TextView textView5 = (TextView) s9.b.a(view, i);
                                if (textView5 != null) {
                                    CardView cardView = (CardView) view;
                                    i = b40.f.select_park_item;
                                    LinearLayout linearLayout = (LinearLayout) s9.b.a(view, i);
                                    if (linearLayout != null) {
                                        return new g0(cardView, constraintLayoutA, textView, textView2, textView3, imageView, textView4, textView5, cardView, linearLayout);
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

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public CardView getRoot() {
        return this.rootView;
    }
}
