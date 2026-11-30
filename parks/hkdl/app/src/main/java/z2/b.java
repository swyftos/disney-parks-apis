package z2;

import android.view.View;
import android.view.ViewStructure;
import android.view.autofill.AutofillId;
import android.view.contentcapture.ContentCaptureSession;
import java.util.Objects;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
public class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Object f24692a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final View f24693b;

    private static class a {
        static AutofillId a(ContentCaptureSession contentCaptureSession, AutofillId autofillId, long j6) {
            return contentCaptureSession.newAutofillId(autofillId, j6);
        }

        static ViewStructure b(ContentCaptureSession contentCaptureSession, AutofillId autofillId, long j6) {
            return contentCaptureSession.newVirtualViewStructure(autofillId, j6);
        }

        static void c(ContentCaptureSession contentCaptureSession, ViewStructure viewStructure) {
            contentCaptureSession.notifyViewAppeared(viewStructure);
        }

        static void d(ContentCaptureSession contentCaptureSession, AutofillId autofillId) {
            contentCaptureSession.notifyViewDisappeared(autofillId);
        }

        public static void e(ContentCaptureSession contentCaptureSession, AutofillId autofillId, CharSequence charSequence) {
            contentCaptureSession.notifyViewTextChanged(autofillId, charSequence);
        }

        static void f(ContentCaptureSession contentCaptureSession, AutofillId autofillId, long[] jArr) {
            contentCaptureSession.notifyViewsDisappeared(autofillId, jArr);
        }
    }

    private b(ContentCaptureSession contentCaptureSession, View view) {
        this.f24692a = contentCaptureSession;
        this.f24693b = view;
    }

    public static b g(ContentCaptureSession contentCaptureSession, View view) {
        return new b(contentCaptureSession, view);
    }

    public void a() {
        ContentCaptureSession contentCaptureSession = (ContentCaptureSession) this.f24692a;
        z2.a aVarA = c.a(this.f24693b);
        Objects.requireNonNull(aVarA);
        a.f(contentCaptureSession, aVarA.a(), new long[]{Long.MIN_VALUE});
    }

    public AutofillId b(long j6) {
        ContentCaptureSession contentCaptureSession = (ContentCaptureSession) this.f24692a;
        z2.a aVarA = c.a(this.f24693b);
        Objects.requireNonNull(aVarA);
        return a.a(contentCaptureSession, aVarA.a(), j6);
    }

    public d c(AutofillId autofillId, long j6) {
        return d.i(a.b((ContentCaptureSession) this.f24692a, autofillId, j6));
    }

    public void d(ViewStructure viewStructure) {
        a.c((ContentCaptureSession) this.f24692a, viewStructure);
    }

    public void e(AutofillId autofillId) {
        a.d((ContentCaptureSession) this.f24692a, autofillId);
    }

    public void f(AutofillId autofillId, CharSequence charSequence) {
        a.e((ContentCaptureSession) this.f24692a, autofillId, charSequence);
    }
}
