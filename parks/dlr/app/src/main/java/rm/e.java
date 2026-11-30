package rm;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.disney.wdpro.paymentsui.barcodescanner.BarcodeView;
import com.disney.wdpro.paymentsui.barcodescanner.ViewfinderView;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class e implements z9.a {
    private final View rootView;
    public final BarcodeView zxingBarcodeSurface;
    public final TextView zxingStatusView;
    public final ViewfinderView zxingViewfinderView;

    private e(View view, BarcodeView barcodeView, TextView textView, ViewfinderView viewfinderView) {
        this.rootView = view;
        this.zxingBarcodeSurface = barcodeView;
        this.zxingStatusView = textView;
        this.zxingViewfinderView = viewfinderView;
    }

    public static e a(View view) {
        ViewfinderView viewfinderViewA;
        int i = com.disney.wdpro.f.zxing_barcode_surface;
        BarcodeView barcodeViewA = z9.b.a(view, i);
        if (barcodeViewA != null) {
            i = com.disney.wdpro.f.zxing_status_view;
            TextView textView = (TextView) z9.b.a(view, i);
            if (textView != null && (viewfinderViewA = z9.b.a(view, (i = com.disney.wdpro.f.zxing_viewfinder_view))) != null) {
                return new e(view, barcodeViewA, textView, viewfinderViewA);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static e b(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        if (viewGroup == null) {
            throw new NullPointerException("parent");
        }
        layoutInflater.inflate(com.disney.wdpro.h.dpay_zxing_barcode_scanner, viewGroup);
        return a(viewGroup);
    }

    public View getRoot() {
        return this.rootView;
    }
}
