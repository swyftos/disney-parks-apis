package c3;

import android.os.Build;
import android.view.View;
import android.view.autofill.AutofillId;
import android.view.contentcapture.ContentCaptureSession;

/* JADX INFO: loaded from: classes.dex */
public class c {

    static class a {
        public static AutofillId a(View view) {
            return view.getAutofillId();
        }
    }

    private static class b {
        static ContentCaptureSession a(View view) {
            return view.getContentCaptureSession();
        }
    }

    /* JADX INFO: renamed from: c3.c$c, reason: collision with other inner class name */
    private static class C0135c {
        static void a(View view, int i6) {
            view.setImportantForContentCapture(i6);
        }
    }

    public static c3.a a(View view) {
        return c3.a.b(a.a(view));
    }

    public static c3.b b(View view) {
        ContentCaptureSession contentCaptureSessionA = b.a(view);
        if (contentCaptureSessionA == null) {
            return null;
        }
        return c3.b.g(contentCaptureSessionA, view);
    }

    public static void c(View view, int i6) {
        if (Build.VERSION.SDK_INT >= 30) {
            C0135c.a(view, i6);
        }
    }
}
