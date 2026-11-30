package t30;

import android.graphics.Bitmap;
import android.os.AsyncTask;
import android.widget.ImageView;
import com.disney.wdpro.mmdp.common.analytics.product.MmdpAnalyticsProductStringFunctionsKt;
import com.newrelic.agent.android.api.v2.TraceFieldInterface;
import com.newrelic.agent.android.instrumentation.BitmapFactoryInstrumentation;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import com.newrelic.agent.android.tracing.Trace;
import com.newrelic.agent.android.tracing.TraceMachine;
import java.net.URL;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0007\u0018\u00002\u0014\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0001B\u000f\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ%\u0010\u000b\u001a\u0004\u0018\u00010\u00042\u0012\u0010\n\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00020\t\"\u00020\u0002H\u0014¢\u0006\u0004\b\u000b\u0010\fJ\u0019\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0004H\u0014¢\u0006\u0004\b\u000f\u0010\u0010R\"\u0010\u0006\u001a\u00020\u00058\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\u0006\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\b¨\u0006\u0015"}, d2 = {"Lt30/c0;", "Landroid/os/AsyncTask;", "", "Ljava/lang/Void;", "Landroid/graphics/Bitmap;", "Landroid/widget/ImageView;", "bmImage", "<init>", "(Landroid/widget/ImageView;)V", "", "urls", "a", "([Ljava/lang/String;)Landroid/graphics/Bitmap;", "result", "", "b", "(Landroid/graphics/Bitmap;)V", "Landroid/widget/ImageView;", "getBmImage$dpay_ui_release", "()Landroid/widget/ImageView;", "setBmImage$dpay_ui_release", "dpay-ui_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
@Instrumented
@SourceDebugExtension({"SMAP\nImageDownloaderUtil.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ImageDownloaderUtil.kt\ncom/disney/wdpro/paymentsui/utils/ImageDownloaderUtil\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,40:1\n1#2:41\n*E\n"})
public final class c0 extends AsyncTask implements TraceFieldInterface {
    public Trace _nr_trace;
    private ImageView bmImage;

    public c0(ImageView imageView) {
        Intrinsics.checkNotNullParameter(imageView, "bmImage");
        this.bmImage = imageView;
    }

    public void _nr_setTrace(Trace trace) {
        try {
            this._nr_trace = trace;
        } catch (Exception unused) {
        }
    }

    protected Bitmap a(String... urls) {
        Intrinsics.checkNotNullParameter(urls, "urls");
        try {
            return BitmapFactoryInstrumentation.decodeStream(new URL(urls[0]).openStream());
        } catch (Exception e) {
            String message = e.getMessage();
            if (message == null) {
                message = "";
            }
            LogInstrumentation.e("Error", message);
            e.printStackTrace();
            return null;
        }
    }

    protected void b(Bitmap result) {
        if (result != null) {
            this.bmImage.setImageBitmap(result);
        }
    }

    @Override // android.os.AsyncTask
    public /* bridge */ /* synthetic */ Object doInBackground(Object[] objArr) {
        try {
            TraceMachine.enterMethod(this._nr_trace, "ImageDownloaderUtil#doInBackground", (ArrayList) null);
        } catch (NoSuchFieldError unused) {
            TraceMachine.enterMethod((Trace) null, "ImageDownloaderUtil#doInBackground", (ArrayList) null);
        }
        Bitmap bitmapA = a((String[]) objArr);
        TraceMachine.exitMethod();
        return bitmapA;
    }

    @Override // android.os.AsyncTask
    public /* bridge */ /* synthetic */ void onPostExecute(Object obj) {
        try {
            TraceMachine.enterMethod(this._nr_trace, "ImageDownloaderUtil#onPostExecute", (ArrayList) null);
        } catch (NoSuchFieldError unused) {
            TraceMachine.enterMethod((Trace) null, "ImageDownloaderUtil#onPostExecute", (ArrayList) null);
        }
        b((Bitmap) obj);
        TraceMachine.exitMethod();
    }
}
