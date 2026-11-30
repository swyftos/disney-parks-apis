package wu;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ScrollView;
import android.widget.TextView;
import com.disney.wdpro.ma.support.hyperion.button.MAHyperionButton;
import com.disney.wdpro.ma.support.hyperion.text.entry.MAHyperionTextField;

/* JADX INFO: loaded from: dlr-dex\classes31.dex */
public final class h implements z9.a {
    public final MAHyperionTextField confirmNewPinTextField;
    public final View disclaimerDivider;
    public final TextView disclaimerTv;
    public final MAHyperionTextField newPinTextField;
    public final TextView pinRequirementsTv;
    public final TextView pinTitleTv;
    public final MAHyperionButton resetPinBtn;
    private final ScrollView rootView;

    private h(ScrollView scrollView, MAHyperionTextField mAHyperionTextField, View view, TextView textView, MAHyperionTextField mAHyperionTextField2, TextView textView2, TextView textView3, MAHyperionButton mAHyperionButton) {
        this.rootView = scrollView;
        this.confirmNewPinTextField = mAHyperionTextField;
        this.disclaimerDivider = view;
        this.disclaimerTv = textView;
        this.newPinTextField = mAHyperionTextField2;
        this.pinRequirementsTv = textView2;
        this.pinTitleTv = textView3;
        this.resetPinBtn = mAHyperionButton;
    }

    public static h a(View view) {
        View viewA;
        MAHyperionTextField mAHyperionTextFieldA;
        MAHyperionButton mAHyperionButtonA;
        int i = gu.l.confirmNewPinTextField;
        MAHyperionTextField mAHyperionTextFieldA2 = z9.b.a(view, i);
        if (mAHyperionTextFieldA2 != null && (viewA = z9.b.a(view, (i = gu.l.disclaimerDivider))) != null) {
            i = gu.l.disclaimerTv;
            TextView textView = (TextView) z9.b.a(view, i);
            if (textView != null && (mAHyperionTextFieldA = z9.b.a(view, (i = gu.l.newPinTextField))) != null) {
                i = gu.l.pinRequirementsTv;
                TextView textView2 = (TextView) z9.b.a(view, i);
                if (textView2 != null) {
                    i = gu.l.pinTitleTv;
                    TextView textView3 = (TextView) z9.b.a(view, i);
                    if (textView3 != null && (mAHyperionButtonA = z9.b.a(view, (i = gu.l.resetPinBtn))) != null) {
                        return new h((ScrollView) view, mAHyperionTextFieldA2, viewA, textView, mAHyperionTextFieldA, textView2, textView3, mAHyperionButtonA);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static h c(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(gu.n.hawkeye_fragment_manage_pin, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return a(viewInflate);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public ScrollView getRoot() {
        return this.rootView;
    }
}
