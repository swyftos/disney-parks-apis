package org.wonday.pdf;

import android.content.Context;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.facebook.infer.annotation.Assertions;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.module.annotations.ReactModule;
import com.facebook.react.uimanager.SimpleViewManager;
import com.facebook.react.uimanager.ThemedReactContext;
import com.facebook.react.uimanager.ViewManagerDelegate;
import com.facebook.react.uimanager.annotations.ReactProp;
import com.facebook.react.viewmanagers.RNPDFPdfViewManagerDelegate;
import com.facebook.react.viewmanagers.RNPDFPdfViewManagerInterface;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes7.dex */
@ReactModule(name = PdfManager.REACT_CLASS)
public class PdfManager extends SimpleViewManager<PdfView> implements RNPDFPdfViewManagerInterface<PdfView> {
    static final /* synthetic */ boolean $assertionsDisabled = false;
    public static final String REACT_CLASS = "RNPDFPdfView";
    private Context context;
    private final ViewManagerDelegate<PdfView> mDelegate = new RNPDFPdfViewManagerDelegate(this);
    private PdfView pdfView;

    public void onDropViewInstance(PdfView pdfView) {
    }

    public void setShowsHorizontalScrollIndicator(PdfView pdfView, boolean z) {
    }

    public void setShowsVerticalScrollIndicator(PdfView pdfView, boolean z) {
    }

    @Nullable
    protected ViewManagerDelegate<PdfView> getDelegate() {
        return this.mDelegate;
    }

    public PdfManager() {
    }

    public PdfManager(ReactApplicationContext reactApplicationContext) {
        this.context = reactApplicationContext;
    }

    public String getName() {
        return REACT_CLASS;
    }

    public PdfView createViewInstance(ThemedReactContext themedReactContext) {
        PdfView pdfView = new PdfView(themedReactContext, null);
        this.pdfView = pdfView;
        return pdfView;
    }

    @ReactProp(name = "path")
    public void setPath(PdfView pdfView, String str) {
        pdfView.setPath(str);
    }

    @ReactProp(name = "page")
    public void setPage(PdfView pdfView, int i) {
        pdfView.setPage(i);
    }

    @ReactProp(name = "scale")
    public void setScale(PdfView pdfView, float f) {
        pdfView.setScale(f);
    }

    @ReactProp(name = "minScale")
    public void setMinScale(PdfView pdfView, float f) {
        pdfView.setMinScale(f);
    }

    @ReactProp(name = "maxScale")
    public void setMaxScale(PdfView pdfView, float f) {
        pdfView.setMaxScale(f);
    }

    @ReactProp(name = "horizontal")
    public void setHorizontal(PdfView pdfView, boolean z) {
        pdfView.setHorizontal(z);
    }

    @ReactProp(name = "enableRTL")
    public void setEnableRTL(PdfView pdfView, boolean z) {
        this.pdfView.setEnableRTL(z);
    }

    @ReactProp(name = "scrollEnabled")
    public void setScrollEnabled(PdfView pdfView, boolean z) {
        this.pdfView.setScrollEnabled(z);
    }

    @ReactProp(name = "spacing")
    public void setSpacing(PdfView pdfView, int i) {
        pdfView.setSpacing(i);
    }

    @ReactProp(name = "password")
    public void setPassword(PdfView pdfView, String str) {
        pdfView.setPassword(str);
    }

    @ReactProp(name = "enableAntialiasing")
    public void setEnableAntialiasing(PdfView pdfView, boolean z) {
        pdfView.setEnableAntialiasing(z);
    }

    @ReactProp(name = "enableAnnotationRendering")
    public void setEnableAnnotationRendering(PdfView pdfView, boolean z) {
        pdfView.setEnableAnnotationRendering(z);
    }

    @ReactProp(name = "enableDoubleTapZoom")
    public void setEnableDoubleTapZoom(PdfView pdfView, boolean z) {
        pdfView.setEnableDoubleTapZoom(z);
    }

    @ReactProp(name = "enablePaging")
    public void setEnablePaging(PdfView pdfView, boolean z) {
        pdfView.setEnablePaging(z);
    }

    @ReactProp(name = "fitPolicy")
    public void setFitPolicy(PdfView pdfView, int i) {
        pdfView.setFitPolicy(i);
    }

    @ReactProp(name = "singlePage")
    public void setSinglePage(PdfView pdfView, boolean z) {
        pdfView.setSinglePage(z);
    }

    public void setNativePage(PdfView pdfView, int i) {
        this.pdfView.setPage(i);
    }

    public void receiveCommand(@NonNull PdfView pdfView, String str, @Nullable ReadableArray readableArray) {
        Assertions.assertNotNull(pdfView);
        if ("setNativePage".equals(str)) {
            Assertions.assertNotNull(readableArray);
            setNativePage(pdfView, readableArray.getInt(0));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void onAfterUpdateTransaction(PdfView pdfView) {
        super/*com.facebook.react.uimanager.BaseViewManager*/.onAfterUpdateTransaction(pdfView);
        pdfView.drawPdf();
    }
}
