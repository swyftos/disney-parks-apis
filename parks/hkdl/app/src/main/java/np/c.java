package np;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.disney.wdpro.paymentsui.barcodescanner.DecoratedBarcodeView;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public final class c implements s9.a {
    public final LinearLayout dpayBarcodeInstrLayout;
    public final LinearLayout paymentScanFrame;
    public final TextView paymentScanInstructions;
    public final TextView paymentScannerTitle;
    private final RelativeLayout rootView;
    public final Button switchFlashlight;
    public final DecoratedBarcodeView zxingBarcodeScanner;

    private c(RelativeLayout relativeLayout, LinearLayout linearLayout, LinearLayout linearLayout2, TextView textView, TextView textView2, Button button, DecoratedBarcodeView decoratedBarcodeView) {
        this.rootView = relativeLayout;
        this.dpayBarcodeInstrLayout = linearLayout;
        this.paymentScanFrame = linearLayout2;
        this.paymentScanInstructions = textView;
        this.paymentScannerTitle = textView2;
        this.switchFlashlight = button;
        this.zxingBarcodeScanner = decoratedBarcodeView;
    }

    public static c a(View view) {
        DecoratedBarcodeView decoratedBarcodeViewA;
        int i = pm.f.dpay_barcode_instr_layout;
        LinearLayout linearLayout = (LinearLayout) s9.b.a(view, i);
        if (linearLayout != null) {
            i = pm.f.payment_scan_frame;
            LinearLayout linearLayout2 = (LinearLayout) s9.b.a(view, i);
            if (linearLayout2 != null) {
                i = pm.f.payment_scan_instructions;
                TextView textView = (TextView) s9.b.a(view, i);
                if (textView != null) {
                    i = pm.f.payment_scanner_title;
                    TextView textView2 = (TextView) s9.b.a(view, i);
                    if (textView2 != null) {
                        i = pm.f.switch_flashlight;
                        Button button = (Button) s9.b.a(view, i);
                        if (button != null && (decoratedBarcodeViewA = s9.b.a(view, (i = pm.f.zxing_barcode_scanner))) != null) {
                            return new c((RelativeLayout) view, linearLayout, linearLayout2, textView, textView2, button, decoratedBarcodeViewA);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static c c(LayoutInflater layoutInflater) {
        return d(layoutInflater, null, false);
    }

    public static c d(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(pm.h.activity_dpay_barcode_scanner, viewGroup, false);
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
