package b50;

import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.cardview.widget.CardView;

/* JADX INFO: loaded from: hkdl-dex\classes9.dex */
public final class f0 implements s9.a {
    public final TextView nextParkIcon;
    public final TextView nextParkLabel;
    private final CardView rootView;
    public final CardView selectNextParkCardview;
    public final LinearLayout selectNextParkContainer;

    private f0(CardView cardView, TextView textView, TextView textView2, CardView cardView2, LinearLayout linearLayout) {
        this.rootView = cardView;
        this.nextParkIcon = textView;
        this.nextParkLabel = textView2;
        this.selectNextParkCardview = cardView2;
        this.selectNextParkContainer = linearLayout;
    }

    public static f0 a(View view) {
        int i = b40.f.next_park_icon;
        TextView textView = (TextView) s9.b.a(view, i);
        if (textView != null) {
            i = b40.f.next_park_label;
            TextView textView2 = (TextView) s9.b.a(view, i);
            if (textView2 != null) {
                CardView cardView = (CardView) view;
                i = b40.f.select_next_park_container;
                LinearLayout linearLayout = (LinearLayout) s9.b.a(view, i);
                if (linearLayout != null) {
                    return new f0(cardView, textView, textView2, cardView, linearLayout);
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
