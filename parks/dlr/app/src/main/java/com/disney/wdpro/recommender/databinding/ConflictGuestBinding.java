package com.disney.wdpro.recommender.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.cardview.widget.CardView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.disney.wdpro.recommender.R;
import z9.a;
import z9.b;

/* JADX INFO: loaded from: dlr-dex\classes23.dex */
public final class ConflictGuestBinding implements a {
    public final Button action1Button;
    public final Button action2Button;
    public final ConflictConfirmContainerBinding conflictConfirmContainer;
    public final ConstraintLayout conflictGuestItem;
    public final TextView guestAge;
    public final ImageView guestIcon;
    public final TextView guestIconCheckmark;
    public final TextView guestIconPeptasia;
    public final LinearLayout guestInfo;
    public final TextView guestName;
    public final LinearLayout guestText;
    public final Button removeButton;
    private final CardView rootView;

    private ConflictGuestBinding(CardView cardView, Button button, Button button2, ConflictConfirmContainerBinding conflictConfirmContainerBinding, ConstraintLayout constraintLayout, TextView textView, ImageView imageView, TextView textView2, TextView textView3, LinearLayout linearLayout, TextView textView4, LinearLayout linearLayout2, Button button3) {
        this.rootView = cardView;
        this.action1Button = button;
        this.action2Button = button2;
        this.conflictConfirmContainer = conflictConfirmContainerBinding;
        this.conflictGuestItem = constraintLayout;
        this.guestAge = textView;
        this.guestIcon = imageView;
        this.guestIconCheckmark = textView2;
        this.guestIconPeptasia = textView3;
        this.guestInfo = linearLayout;
        this.guestName = textView4;
        this.guestText = linearLayout2;
        this.removeButton = button3;
    }

    public static ConflictGuestBinding bind(View view) {
        View viewA;
        int i = R.id.action1Button;
        Button button = (Button) b.a(view, i);
        if (button != null) {
            i = R.id.action2Button;
            Button button2 = (Button) b.a(view, i);
            if (button2 != null && (viewA = b.a(view, (i = R.id.conflict_confirm_container))) != null) {
                ConflictConfirmContainerBinding conflictConfirmContainerBindingBind = ConflictConfirmContainerBinding.bind(viewA);
                i = R.id.conflictGuestItem;
                ConstraintLayout constraintLayoutA = b.a(view, i);
                if (constraintLayoutA != null) {
                    i = R.id.guestAge;
                    TextView textView = (TextView) b.a(view, i);
                    if (textView != null) {
                        i = R.id.guestIcon;
                        ImageView imageView = (ImageView) b.a(view, i);
                        if (imageView != null) {
                            i = R.id.guestIconCheckmark;
                            TextView textView2 = (TextView) b.a(view, i);
                            if (textView2 != null) {
                                i = R.id.guestIconPeptasia;
                                TextView textView3 = (TextView) b.a(view, i);
                                if (textView3 != null) {
                                    i = R.id.guestInfo;
                                    LinearLayout linearLayout = (LinearLayout) b.a(view, i);
                                    if (linearLayout != null) {
                                        i = R.id.guestName;
                                        TextView textView4 = (TextView) b.a(view, i);
                                        if (textView4 != null) {
                                            i = R.id.guestText;
                                            LinearLayout linearLayout2 = (LinearLayout) b.a(view, i);
                                            if (linearLayout2 != null) {
                                                i = R.id.removeButton;
                                                Button button3 = (Button) b.a(view, i);
                                                if (button3 != null) {
                                                    return new ConflictGuestBinding((CardView) view, button, button2, conflictConfirmContainerBindingBind, constraintLayoutA, textView, imageView, textView2, textView3, linearLayout, textView4, linearLayout2, button3);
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

    public static ConflictGuestBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static ConflictGuestBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.conflict_guest, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public CardView getRoot() {
        return this.rootView;
    }
}
