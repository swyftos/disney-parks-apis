package com.disney.wdpro.paymentsui.utils;

import android.graphics.Bitmap;
import android.os.AsyncTask;
import android.widget.ImageView;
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
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes21.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0011\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0018\u00002\u0014\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0001B\u000f\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ#\u0010\f\u001a\u0004\u0018\u00010\u00042\u0012\u0010\r\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00020\u000e\"\u00020\u0002H\u0014¢\u0006\u0002\u0010\u000fJ\u0012\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0004H\u0014R\u001a\u0010\u0005\u001a\u00020\u0006X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\b¨\u0006\u0013"}, d2 = {"Lcom/disney/wdpro/paymentsui/utils/ImageDownloaderUtil;", "Landroid/os/AsyncTask;", "", "Ljava/lang/Void;", "Landroid/graphics/Bitmap;", "bmImage", "Landroid/widget/ImageView;", "<init>", "(Landroid/widget/ImageView;)V", "getBmImage$dpay_ui_release", "()Landroid/widget/ImageView;", "setBmImage$dpay_ui_release", "doInBackground", "urls", "", "([Ljava/lang/String;)Landroid/graphics/Bitmap;", "onPostExecute", "", "result", "dpay-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@Instrumented
@SourceDebugExtension({"SMAP\nImageDownloaderUtil.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ImageDownloaderUtil.kt\ncom/disney/wdpro/paymentsui/utils/ImageDownloaderUtil\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,40:1\n1#2:41\n*E\n"})
public final class ImageDownloaderUtil extends AsyncTask implements TraceFieldInterface {
    public Trace _nr_trace;

    @NotNull
    private ImageView bmImage;

    public ImageDownloaderUtil(@NotNull ImageView imageView) {
        Intrinsics.checkNotNullParameter(imageView, "bmImage");
        this.bmImage = imageView;
    }

    public void _nr_setTrace(Trace trace) {
        try {
            this._nr_trace = trace;
        } catch (Exception unused) {
        }
    }

    @Override // android.os.AsyncTask
    public /* bridge */ /* synthetic */ Object doInBackground(Object[] objArr) {
        try {
            TraceMachine.enterMethod(this._nr_trace, "ImageDownloaderUtil#doInBackground", (ArrayList) null);
        } catch (NoSuchFieldError unused) {
            TraceMachine.enterMethod((Trace) null, "ImageDownloaderUtil#doInBackground", (ArrayList) null);
        }
        Bitmap bitmapDoInBackground = doInBackground((String[]) objArr);
        TraceMachine.exitMethod();
        return bitmapDoInBackground;
    }

    @NotNull
    /* JADX INFO: renamed from: getBmImage$dpay_ui_release, reason: from getter */
    public final ImageView getBmImage() {
        return this.bmImage;
    }

    @Override // android.os.AsyncTask
    public /* bridge */ /* synthetic */ void onPostExecute(Object obj) {
        try {
            TraceMachine.enterMethod(this._nr_trace, "ImageDownloaderUtil#onPostExecute", (ArrayList) null);
        } catch (NoSuchFieldError unused) {
            TraceMachine.enterMethod((Trace) null, "ImageDownloaderUtil#onPostExecute", (ArrayList) null);
        }
        onPostExecute((Bitmap) obj);
        TraceMachine.exitMethod();
    }

    public final void setBmImage$dpay_ui_release(@NotNull ImageView imageView) {
        Intrinsics.checkNotNullParameter(imageView, "<set-?>");
        this.bmImage = imageView;
    }

    @Nullable
    protected Bitmap doInBackground(@NotNull String... urls) {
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

    protected void onPostExecute(@Nullable Bitmap result) {
        if (result != null) {
            this.bmImage.setImageBitmap(result);
        }
    }
}
