package p256t7;

import Z1.a;
import Z1.b;
import android.view.View;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Group;
import jp.tokyodisneyresort.portalapp.R$id;
import jp.tokyodisneyresort.portalapp.ui.common.ClearEditTextView;

/* JADX INFO: renamed from: t7.v2, reason: case insensitive filesystem */
/* JADX INFO: compiled from: CustomPremierAccessCreditInfoBinding.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public final class C5086v2 implements a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final View f54188a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final TextView f54189b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final TextView f54190c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final TextView f54191d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Group f54192e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final TextView f54193f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final TextView f54194g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final TextView f54195h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final ConstraintLayout f54196i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final TextView f54197j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final ClearEditTextView f54198k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final TextView f54199l;

    private C5086v2(View view, TextView textView, TextView textView2, TextView textView3, Group group, TextView textView4, TextView textView5, TextView textView6, ConstraintLayout constraintLayout, TextView textView7, ClearEditTextView clearEditTextView, TextView textView8) {
        this.f54188a = view;
        this.f54189b = textView;
        this.f54190c = textView2;
        this.f54191d = textView3;
        this.f54192e = group;
        this.f54193f = textView4;
        this.f54194g = textView5;
        this.f54195h = textView6;
        this.f54196i = constraintLayout;
        this.f54197j = textView7;
        this.f54198k = clearEditTextView;
        this.f54199l = textView8;
    }

    public static C5086v2 a(View view) {
        int i10 = R$id.credit_add;
        TextView textView = (TextView) b.a(view, i10);
        if (textView != null) {
            i10 = R$id.credit_description;
            TextView textView2 = (TextView) b.a(view, i10);
            if (textView2 != null) {
                i10 = R$id.credit_edit;
                TextView textView3 = (TextView) b.a(view, i10);
                if (textView3 != null) {
                    i10 = R$id.credit_info_group;
                    Group group = (Group) b.a(view, i10);
                    if (group != null) {
                        i10 = R$id.credit_number;
                        TextView textView4 = (TextView) b.a(view, i10);
                        if (textView4 != null) {
                            i10 = R$id.credit_payment_method;
                            TextView textView5 = (TextView) b.a(view, i10);
                            if (textView5 != null) {
                                i10 = R$id.credit_title;
                                TextView textView6 = (TextView) b.a(view, i10);
                                if (textView6 != null) {
                                    i10 = R$id.email_address;
                                    ConstraintLayout constraintLayout = (ConstraintLayout) b.a(view, i10);
                                    if (constraintLayout != null) {
                                        i10 = R$id.email_address_description;
                                        TextView textView7 = (TextView) b.a(view, i10);
                                        if (textView7 != null) {
                                            i10 = R$id.email_address_edit;
                                            ClearEditTextView clearEditTextView = (ClearEditTextView) b.a(view, i10);
                                            if (clearEditTextView != null) {
                                                i10 = R$id.email_address_title;
                                                TextView textView8 = (TextView) b.a(view, i10);
                                                if (textView8 != null) {
                                                    return new C5086v2(view, textView, textView2, textView3, group, textView4, textView5, textView6, constraintLayout, textView7, clearEditTextView, textView8);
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
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }
}
