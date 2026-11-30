package yp;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;
import androidx.appcompat.widget.LinearLayoutCompat;
import androidx.constraintlayout.widget.ConstraintLayout;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public final class i implements s9.a {
    public final LinearLayoutCompat notificationHalfStackBackground;
    public final Button notificationHalfStackButtonBottom;
    public final Button notificationHalfStackButtonTop;
    public final ConstraintLayout notificationHalfStackLayout;
    public final TextView notificationHalfStackText;
    private final ConstraintLayout rootView;

    private i(ConstraintLayout constraintLayout, LinearLayoutCompat linearLayoutCompat, Button button, Button button2, ConstraintLayout constraintLayout2, TextView textView) {
        this.rootView = constraintLayout;
        this.notificationHalfStackBackground = linearLayoutCompat;
        this.notificationHalfStackButtonBottom = button;
        this.notificationHalfStackButtonTop = button2;
        this.notificationHalfStackLayout = constraintLayout2;
        this.notificationHalfStackText = textView;
    }

    public static i a(View view) {
        int i = op.d.notificationHalfStackBackground;
        LinearLayoutCompat linearLayoutCompatA = s9.b.a(view, i);
        if (linearLayoutCompatA != null) {
            i = op.d.notificationHalfStackButtonBottom;
            Button button = (Button) s9.b.a(view, i);
            if (button != null) {
                i = op.d.notificationHalfStackButtonTop;
                Button button2 = (Button) s9.b.a(view, i);
                if (button2 != null) {
                    ConstraintLayout constraintLayout = (ConstraintLayout) view;
                    i = op.d.notificationHalfStackText;
                    TextView textView = (TextView) s9.b.a(view, i);
                    if (textView != null) {
                        return new i(constraintLayout, linearLayoutCompatA, button, button2, constraintLayout, textView);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static i c(LayoutInflater layoutInflater) {
        return d(layoutInflater, null, false);
    }

    public static i d(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(op.e.dine_check_in_notification_bottom_sheet, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return a(viewInflate);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public ConstraintLayout getRoot() {
        return this.rootView;
    }
}
