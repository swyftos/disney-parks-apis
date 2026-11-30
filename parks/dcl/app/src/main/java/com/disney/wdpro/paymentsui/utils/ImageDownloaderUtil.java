package com.disney.wdpro.paymentsui.utils;

import android.graphics.Bitmap;
import android.os.AsyncTask;
import android.widget.ImageView;
import com.go.disney.disneycruise.athome.utils.AnalyticsConstants;
import com.newrelic.agent.android.api.v2.TraceFieldInterface;
import com.newrelic.agent.android.instrumentation.BitmapFactoryInstrumentation;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import com.newrelic.agent.android.tracing.Trace;
import com.newrelic.agent.android.tracing.TraceMachine;
import java.net.URL;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jivesoftware.smackx.mam.element.MamElements;

/* JADX INFO: compiled from: ImageDownloaderUtil.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0007\u0018\u00002\u0014\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0001B\u000f\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ%\u0010\u000b\u001a\u0004\u0018\u00010\u00042\u0012\u0010\n\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00020\t\"\u00020\u0002H\u0014¢\u0006\u0004\b\u000b\u0010\fJ\u0019\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0004H\u0014¢\u0006\u0004\b\u000f\u0010\u0010R\"\u0010\u0006\u001a\u00020\u00058\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\u0006\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\b¨\u0006\u0015"}, d2 = {"Lcom/disney/wdpro/paymentsui/utils/ImageDownloaderUtil;", "Landroid/os/AsyncTask;", "", "Ljava/lang/Void;", "Landroid/graphics/Bitmap;", "Landroid/widget/ImageView;", "bmImage", "<init>", "(Landroid/widget/ImageView;)V", "", "urls", "doInBackground", "([Ljava/lang/String;)Landroid/graphics/Bitmap;", MamElements.MamResultExtension.ELEMENT, "", "onPostExecute", "(Landroid/graphics/Bitmap;)V", "Landroid/widget/ImageView;", "getBmImage$dpay_ui_release", "()Landroid/widget/ImageView;", "setBmImage$dpay_ui_release", "dpay-ui_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
@Instrumented
public final class ImageDownloaderUtil extends AsyncTask implements TraceFieldInterface {
    public Trace _nr_trace;
    private ImageView bmImage;

    @Override // com.newrelic.agent.android.api.v2.TraceFieldInterface
    public void _nr_setTrace(Trace trace) {
        try {
            this._nr_trace = trace;
        } catch (Exception unused) {
        }
    }

    public ImageDownloaderUtil(ImageView bmImage) {
        Intrinsics.checkNotNullParameter(bmImage, "bmImage");
        this.bmImage = bmImage;
    }

    @Override // android.os.AsyncTask
    public /* bridge */ /* synthetic */ Object doInBackground(Object[] objArr) {
        try {
            TraceMachine.enterMethod(this._nr_trace, "ImageDownloaderUtil#doInBackground", null);
        } catch (NoSuchFieldError unused) {
            TraceMachine.enterMethod(null, "ImageDownloaderUtil#doInBackground", null);
        }
        Bitmap bitmapDoInBackground = doInBackground((String[]) objArr);
        TraceMachine.exitMethod();
        return bitmapDoInBackground;
    }

    @Override // android.os.AsyncTask
    public /* bridge */ /* synthetic */ void onPostExecute(Object obj) {
        try {
            TraceMachine.enterMethod(this._nr_trace, "ImageDownloaderUtil#onPostExecute", null);
        } catch (NoSuchFieldError unused) {
            TraceMachine.enterMethod(null, "ImageDownloaderUtil#onPostExecute", null);
        }
        onPostExecute((Bitmap) obj);
        TraceMachine.exitMethod();
    }

    protected Bitmap doInBackground(String... urls) {
        Intrinsics.checkNotNullParameter(urls, "urls");
        try {
            return BitmapFactoryInstrumentation.decodeStream(new URL(urls[0]).openStream());
        } catch (Exception e) {
            String message = e.getMessage();
            if (message == null) {
                message = "";
            }
            LogInstrumentation.e(AnalyticsConstants.RESERVATION_LIST_ERROR_PAGE_VARIANT, message);
            e.printStackTrace();
            return null;
        }
    }

    protected void onPostExecute(Bitmap result) {
        if (result != null) {
            this.bmImage.setImageBitmap(result);
        }
    }
}
