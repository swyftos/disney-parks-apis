package com.disney.wdpro.paymentsui.barcodescanner;

import android.content.Context;
import android.os.Handler;
import android.os.Message;
import android.util.AttributeSet;
import i30.g;
import i30.h;
import i30.i;
import i30.j;
import i30.m;
import java.util.HashMap;
import java.util.List;
import pm.f;
import vd0.e;
import vd0.s;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
public class BarcodeView extends CameraPreview {
    private i30.a callback;
    private b decodeMode;
    private g decoderFactory;
    private i decoderThread;
    private final Handler.Callback resultCallback;
    private Handler resultHandler;

    class a implements Handler.Callback {
        a() {
        }

        @Override // android.os.Handler.Callback
        public boolean handleMessage(Message message) {
            int i = message.what;
            if (i == f.zxing_decode_succeeded) {
                i30.b bVar = (i30.b) message.obj;
                if (bVar != null && BarcodeView.this.callback != null && BarcodeView.this.decodeMode != b.NONE) {
                    BarcodeView.this.callback.b(bVar);
                    if (BarcodeView.this.decodeMode == b.SINGLE) {
                        BarcodeView.this.M();
                    }
                }
                return true;
            }
            if (i == f.zxing_decode_failed) {
                return true;
            }
            if (i != f.zxing_possible_result_points) {
                return false;
            }
            List<s> list = (List) message.obj;
            if (BarcodeView.this.callback != null && BarcodeView.this.decodeMode != b.NONE) {
                BarcodeView.this.callback.a(list);
            }
            return true;
        }
    }

    private enum b {
        NONE,
        SINGLE,
        CONTINUOUS
    }

    public BarcodeView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.decodeMode = b.NONE;
        this.callback = null;
        this.resultCallback = new a();
        J();
    }

    private i30.f G() {
        if (this.decoderFactory == null) {
            this.decoderFactory = H();
        }
        h hVar = new h();
        HashMap map = new HashMap();
        map.put(e.NEED_RESULT_POINT_CALLBACK, hVar);
        i30.f fVarA = this.decoderFactory.a(map);
        hVar.b(fVarA);
        return fVarA;
    }

    private void J() {
        this.decoderFactory = new j();
        this.resultHandler = new Handler(this.resultCallback);
    }

    private void K() {
        L();
        if (this.decodeMode == b.NONE || !t()) {
            return;
        }
        i iVar = new i(getCameraInstance(), G(), this.resultHandler);
        this.decoderThread = iVar;
        iVar.i(getPreviewFramingRect());
        this.decoderThread.k();
    }

    private void L() {
        i iVar = this.decoderThread;
        if (iVar != null) {
            iVar.l();
            this.decoderThread = null;
        }
    }

    protected g H() {
        return new j();
    }

    public void I(i30.a aVar) {
        this.decodeMode = b.SINGLE;
        this.callback = aVar;
        K();
    }

    public void M() {
        this.decodeMode = b.NONE;
        this.callback = null;
        L();
    }

    public g getDecoderFactory() {
        return this.decoderFactory;
    }

    public void setDecoderFactory(g gVar) {
        m.a();
        this.decoderFactory = gVar;
        i iVar = this.decoderThread;
        if (iVar != null) {
            iVar.j(G());
        }
    }

    @Override // com.disney.wdpro.paymentsui.barcodescanner.CameraPreview
    public void u() {
        L();
        super.u();
    }

    @Override // com.disney.wdpro.paymentsui.barcodescanner.CameraPreview
    protected void x() {
        super.x();
        K();
    }
}
