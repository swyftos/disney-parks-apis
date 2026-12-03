package p073x7;

import a2.a;
import a2.b;
import android.view.View;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Group;
import jp.tokyodisneyresort.portalapp.R$id;
import jp.tokyodisneyresort.portalapp.ui.common.ClearEditTextView;

/* JADX INFO: renamed from: x7.x2, reason: case insensitive filesystem */
/* JADX INFO: compiled from: CustomPremierAccessCreditInfoBinding.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public final class C2162x2 implements a {
    private final View a;
    public final TextView b;
    public final TextView c;
    public final TextView d;
    public final Group e;
    public final TextView f;
    public final TextView g;
    public final TextView h;
    public final ConstraintLayout i;
    public final TextView j;
    public final ClearEditTextView k;
    public final TextView l;

    private C2162x2(View view, TextView textView, TextView textView2, TextView textView3, Group group, TextView textView4, TextView textView5, TextView textView6, ConstraintLayout constraintLayout, TextView textView7, ClearEditTextView clearEditTextView, TextView textView8) {
        this.a = view;
        this.b = textView;
        this.c = textView2;
        this.d = textView3;
        this.e = group;
        this.f = textView4;
        this.g = textView5;
        this.h = textView6;
        this.i = constraintLayout;
        this.j = textView7;
        this.k = clearEditTextView;
        this.l = textView8;
    }

    public static C2162x2 a(View view) {
        Group groupA;
        ConstraintLayout constraintLayoutA;
        ClearEditTextView clearEditTextViewA;
        int i = R$id.credit_add;
        TextView textView = (TextView) b.a(view, i);
        if (textView != null) {
            i = R$id.credit_description;
            TextView textView2 = (TextView) b.a(view, i);
            if (textView2 != null) {
                i = R$id.credit_edit;
                TextView textView3 = (TextView) b.a(view, i);
                if (textView3 != null && (groupA = b.a(view, (i = R$id.credit_info_group))) != null) {
                    i = R$id.credit_number;
                    TextView textView4 = (TextView) b.a(view, i);
                    if (textView4 != null) {
                        i = R$id.credit_payment_method;
                        TextView textView5 = (TextView) b.a(view, i);
                        if (textView5 != null) {
                            i = R$id.credit_title;
                            TextView textView6 = (TextView) b.a(view, i);
                            if (textView6 != null && (constraintLayoutA = b.a(view, (i = R$id.email_address))) != null) {
                                i = R$id.email_address_description;
                                TextView textView7 = (TextView) b.a(view, i);
                                if (textView7 != null && (clearEditTextViewA = b.a(view, (i = R$id.email_address_edit))) != null) {
                                    i = R$id.email_address_title;
                                    TextView textView8 = (TextView) b.a(view, i);
                                    if (textView8 != null) {
                                        return new C2162x2(view, textView, textView2, textView3, groupA, textView4, textView5, textView6, constraintLayoutA, textView7, clearEditTextViewA, textView8);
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
}
