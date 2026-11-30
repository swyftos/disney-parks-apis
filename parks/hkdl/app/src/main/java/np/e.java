package np;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.disney.wdpro.paymentsui.barcodescanner.BarcodeView;
import com.disney.wdpro.paymentsui.barcodescanner.ViewfinderView;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public final class e implements s9.a {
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
        int i = pm.f.zxing_barcode_surface;
        BarcodeView barcodeViewA = s9.b.a(view, i);
        if (barcodeViewA != null) {
            i = pm.f.zxing_status_view;
            TextView textView = (TextView) s9.b.a(view, i);
            if (textView != null && (viewfinderViewA = s9.b.a(view, (i = pm.f.zxing_viewfinder_view))) != null) {
                return new e(view, barcodeViewA, textView, viewfinderViewA);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static e b(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        if (viewGroup == null) {
            throw new NullPointerException("parent");
        }
        layoutInflater.inflate(pm.h.dpay_zxing_barcode_scanner, viewGroup);
        return a(viewGroup);
    }

    public View getRoot() {
        return this.rootView;
    }
}
