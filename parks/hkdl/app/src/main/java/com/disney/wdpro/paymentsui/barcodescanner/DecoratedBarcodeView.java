package com.disney.wdpro.paymentsui.barcodescanner;

import android.content.Context;
import android.content.Intent;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.widget.FrameLayout;
import android.widget.TextView;
import i30.j;
import j30.i;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import k30.f;
import k30.g;
import np.e;
import t30.f0;
import vd0.k;
import vd0.s;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
public class DecoratedBarcodeView extends FrameLayout {
    private BarcodeView barcodeView;
    private e binding;
    private TextView statusView;
    private a torchListener;
    private ViewfinderView viewFinder;

    public interface a {
        void G0();

        void X();
    }

    private class b implements i30.a {
        private i30.a delegate;

        public b(i30.a aVar) {
            this.delegate = aVar;
        }

        @Override // i30.a
        public void a(List<s> list) {
            Iterator<s> it = list.iterator();
            while (it.hasNext()) {
                DecoratedBarcodeView.this.viewFinder.a(it.next());
            }
            this.delegate.a(list);
        }

        @Override // i30.a
        public void b(i30.b bVar) {
            this.delegate.b(bVar);
        }
    }

    public DecoratedBarcodeView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        c(attributeSet);
    }

    private void c(AttributeSet attributeSet) {
        e eVarB = e.b(LayoutInflater.from(getContext()), this);
        this.binding = eVarB;
        BarcodeView barcodeView = eVarB.zxingBarcodeSurface;
        this.barcodeView = barcodeView;
        this.viewFinder = eVarB.zxingViewfinderView;
        this.statusView = eVarB.zxingStatusView;
        if (barcodeView == null) {
            throw new IllegalArgumentException("There is no a com.journeyapps.barcodescanner.BarcodeView on provided layout with the id \"zxing_barcode_surface\".");
        }
        barcodeView.q(attributeSet);
        ViewfinderView viewfinderView = this.viewFinder;
        if (viewfinderView == null) {
            throw new IllegalArgumentException("There is no a com.journeyapps.barcodescanner.ViewfinderView on provided layout with the id \"zxing_viewfinder_view\".");
        }
        viewfinderView.setCameraPreview(this.barcodeView);
        TextView textView = this.statusView;
        if (textView != null) {
            textView.setText(f0.i("zxing_status_view"));
        }
    }

    public void b(i30.a aVar) {
        this.barcodeView.I(new b(aVar));
    }

    public void d(Intent intent) {
        int intExtra;
        Set<vd0.a> setA = f.a(intent);
        Map<vd0.e, Object> mapA = g.a(intent);
        i iVar = new i();
        if (intent.hasExtra("SCAN_CAMERA_ID") && (intExtra = intent.getIntExtra("SCAN_CAMERA_ID", -1)) >= 0) {
            iVar.i(intExtra);
        }
        if (intent.hasExtra("TORCH_ENABLED") && intent.getBooleanExtra("TORCH_ENABLED", false)) {
            i();
        }
        String stringExtra = intent.getStringExtra("PROMPT_MESSAGE");
        if (stringExtra != null) {
            setStatusText(stringExtra);
        }
        int intExtra2 = intent.getIntExtra("SCAN_TYPE", 0);
        String stringExtra2 = intent.getStringExtra("CHARACTER_SET");
        new k().e(mapA);
        this.barcodeView.setCameraSettings(iVar);
        this.barcodeView.setDecoderFactory(new j(setA, mapA, stringExtra2, intExtra2));
    }

    public void e() {
        this.barcodeView.u();
    }

    public void f() {
        this.barcodeView.v();
    }

    public void g() {
        this.barcodeView.y();
    }

    public BarcodeView getBarcodeView() {
        return (BarcodeView) findViewById(pm.f.zxing_barcode_surface);
    }

    public i getCameraSettings() {
        return this.barcodeView.getCameraSettings();
    }

    public i30.g getDecoderFactory() {
        return this.barcodeView.getDecoderFactory();
    }

    public TextView getStatusView() {
        return this.statusView;
    }

    public ViewfinderView getViewFinder() {
        return this.viewFinder;
    }

    public void h() {
        this.barcodeView.setTorch(false);
        a aVar = this.torchListener;
        if (aVar != null) {
            aVar.G0();
        }
    }

    public void i() {
        this.barcodeView.setTorch(true);
        a aVar = this.torchListener;
        if (aVar != null) {
            aVar.X();
        }
    }

    @Override // android.view.View, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i, KeyEvent keyEvent) {
        if (i == 24) {
            i();
            return true;
        }
        if (i == 25) {
            h();
            return true;
        }
        if (i == 27 || i == 80) {
            return true;
        }
        return super.onKeyDown(i, keyEvent);
    }

    public void setCameraSettings(i iVar) {
        this.barcodeView.setCameraSettings(iVar);
    }

    public void setDecoderFactory(i30.g gVar) {
        this.barcodeView.setDecoderFactory(gVar);
    }

    public void setStatusText(String str) {
        TextView textView = this.statusView;
        if (textView != null) {
            textView.setText(str);
        }
    }

    public void setTorchListener(a aVar) {
        this.torchListener = aVar;
    }
}
