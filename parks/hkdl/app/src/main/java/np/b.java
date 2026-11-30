package np;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.RelativeLayout;
import android.widget.ScrollView;
import android.widget.TextView;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public final class b implements s9.a {
    public final FrameLayout addGiftCardFragmentContainer;
    public final FrameLayout addRewardsCardFragmentContainer;
    public final TextView barcodeScannerUsage;
    public final LinearLayout barcodeScannerUsageLayout;
    public final RadioButton giftCardRadioButton;
    public final RelativeLayout overall;
    public final RadioButton rewardsCardRadioButton;
    private final RelativeLayout rootView;
    public final TextView storedValueCardUsage;
    public final RadioGroup storedValueRadioGroup;
    public final ScrollView storedValueScrollView;
    public final Button svSavePaymentCard;

    private b(RelativeLayout relativeLayout, FrameLayout frameLayout, FrameLayout frameLayout2, TextView textView, LinearLayout linearLayout, RadioButton radioButton, RelativeLayout relativeLayout2, RadioButton radioButton2, TextView textView2, RadioGroup radioGroup, ScrollView scrollView, Button button) {
        this.rootView = relativeLayout;
        this.addGiftCardFragmentContainer = frameLayout;
        this.addRewardsCardFragmentContainer = frameLayout2;
        this.barcodeScannerUsage = textView;
        this.barcodeScannerUsageLayout = linearLayout;
        this.giftCardRadioButton = radioButton;
        this.overall = relativeLayout2;
        this.rewardsCardRadioButton = radioButton2;
        this.storedValueCardUsage = textView2;
        this.storedValueRadioGroup = radioGroup;
        this.storedValueScrollView = scrollView;
        this.svSavePaymentCard = button;
    }

    public static b a(View view) {
        int i = pm.f.addGiftCardFragmentContainer;
        FrameLayout frameLayout = (FrameLayout) s9.b.a(view, i);
        if (frameLayout != null) {
            i = pm.f.addRewardsCardFragmentContainer;
            FrameLayout frameLayout2 = (FrameLayout) s9.b.a(view, i);
            if (frameLayout2 != null) {
                i = pm.f.barcodeScannerUsage;
                TextView textView = (TextView) s9.b.a(view, i);
                if (textView != null) {
                    i = pm.f.barcodeScannerUsageLayout;
                    LinearLayout linearLayout = (LinearLayout) s9.b.a(view, i);
                    if (linearLayout != null) {
                        i = pm.f.giftCardRadioButton;
                        RadioButton radioButton = (RadioButton) s9.b.a(view, i);
                        if (radioButton != null) {
                            RelativeLayout relativeLayout = (RelativeLayout) view;
                            i = pm.f.rewardsCardRadioButton;
                            RadioButton radioButton2 = (RadioButton) s9.b.a(view, i);
                            if (radioButton2 != null) {
                                i = pm.f.storedValueCardUsage;
                                TextView textView2 = (TextView) s9.b.a(view, i);
                                if (textView2 != null) {
                                    i = pm.f.storedValueRadioGroup;
                                    RadioGroup radioGroup = (RadioGroup) s9.b.a(view, i);
                                    if (radioGroup != null) {
                                        i = pm.f.storedValueScrollView;
                                        ScrollView scrollView = (ScrollView) s9.b.a(view, i);
                                        if (scrollView != null) {
                                            i = pm.f.svSavePaymentCard;
                                            Button button = (Button) s9.b.a(view, i);
                                            if (button != null) {
                                                return new b(relativeLayout, frameLayout, frameLayout2, textView, linearLayout, radioButton, relativeLayout, radioButton2, textView2, radioGroup, scrollView, button);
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

    public static b c(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(pm.h.activity_add_stored_value, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return a(viewInflate);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public RelativeLayout getRoot() {
        return this.rootView;
    }
}
