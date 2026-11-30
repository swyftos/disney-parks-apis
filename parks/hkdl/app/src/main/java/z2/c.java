package z2;

import android.os.Build;
import android.view.View;
import android.view.autofill.AutofillId;
import android.view.contentcapture.ContentCaptureSession;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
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

    /* JADX INFO: renamed from: z2.c$c, reason: collision with other inner class name */
    private static class C0320c {
        static void a(View view, int i6) {
            view.setImportantForContentCapture(i6);
        }
    }

    public static z2.a a(View view) {
        return z2.a.b(a.a(view));
    }

    public static z2.b b(View view) {
        ContentCaptureSession contentCaptureSessionA = b.a(view);
        if (contentCaptureSessionA == null) {
            return null;
        }
        return z2.b.g(contentCaptureSessionA, view);
    }

    public static void c(View view, int i6) {
        if (Build.VERSION.SDK_INT >= 30) {
            C0320c.a(view, i6);
        }
    }
}
