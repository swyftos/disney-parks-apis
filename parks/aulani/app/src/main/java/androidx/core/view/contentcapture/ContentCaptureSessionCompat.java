package androidx.core.view.contentcapture;

import android.os.Build;
import android.os.Bundle;
import android.view.View;
import android.view.ViewStructure;
import android.view.autofill.AutofillId;
import android.view.contentcapture.ContentCaptureSession;
import androidx.core.view.ViewCompat;
import androidx.core.view.ViewStructureCompat;
import androidx.core.view.autofill.AutofillIdCompat;
import java.util.List;
import java.util.Objects;

/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
public class ContentCaptureSessionCompat {
    private static final String KEY_VIEW_TREE_APPEARED = "TREAT_AS_VIEW_TREE_APPEARED";
    private static final String KEY_VIEW_TREE_APPEARING = "TREAT_AS_VIEW_TREE_APPEARING";
    private final View mView;
    private final Object mWrappedObj;

    private static class Api23Impl {
        private Api23Impl() {
        }

        static Bundle getExtras(ViewStructure r0) {
            return r0.getExtras();
        }
    }

    private static class Api29Impl {
        private Api29Impl() {
        }

        static void notifyViewsDisappeared(ContentCaptureSession r0, AutofillId r1, long[] r2) {
            r0.notifyViewsDisappeared(r1, r2);
        }

        static void notifyViewAppeared(ContentCaptureSession r0, ViewStructure r1) {
            r0.notifyViewAppeared(r1);
        }

        static ViewStructure newViewStructure(ContentCaptureSession r0, View r1) {
            return r0.newViewStructure(r1);
        }

        static ViewStructure newVirtualViewStructure(ContentCaptureSession r0, AutofillId r1, long r2) {
            return r0.newVirtualViewStructure(r1, r2);
        }

        static AutofillId newAutofillId(ContentCaptureSession r0, AutofillId r1, long r2) {
            return r0.newAutofillId(r1, r2);
        }

        public static void notifyViewTextChanged(ContentCaptureSession r0, AutofillId r1, CharSequence r2) {
            r0.notifyViewTextChanged(r1, r2);
        }
    }

    private static class Api34Impl {
        private Api34Impl() {
        }

        static void notifyViewsAppeared(ContentCaptureSession r0, List<ViewStructure> r1) {
            r0.notifyViewsAppeared(r1);
        }
    }

    public static ContentCaptureSessionCompat toContentCaptureSessionCompat(ContentCaptureSession r1, View r2) {
        return new ContentCaptureSessionCompat(r1, r2);
    }

    public ContentCaptureSession toContentCaptureSession() {
        return (ContentCaptureSession) this.mWrappedObj;
    }

    private ContentCaptureSessionCompat(ContentCaptureSession r1, View r2) {
        this.mWrappedObj = r1;
        this.mView = r2;
    }

    public AutofillId newAutofillId(long r2) {
        return Api29Impl.newAutofillId((ContentCaptureSession) this.mWrappedObj, ((AutofillIdCompat) Objects.requireNonNull(ViewCompat.getAutofillId(this.mView))).toAutofillId(), r2);
    }

    public ViewStructureCompat newVirtualViewStructure(AutofillId r1, long r2) {
        return ViewStructureCompat.toViewStructureCompat(Api29Impl.newVirtualViewStructure((ContentCaptureSession) this.mWrappedObj, r1, r2));
    }

    public void notifyViewsAppeared(List<ViewStructure> r5) {
        if (Build.VERSION.SDK_INT < 34) goto L6;
        Api34Impl.notifyViewsAppeared((ContentCaptureSession) this.mWrappedObj, r5);
        return;
    L6:
        ViewStructure r0 = Api29Impl.newViewStructure((ContentCaptureSession) this.mWrappedObj, this.mView);
        Api23Impl.getExtras(r0).putBoolean(KEY_VIEW_TREE_APPEARING, true);
        Api29Impl.notifyViewAppeared((ContentCaptureSession) this.mWrappedObj, r0);
        int r1 = 0;
    L8:
        if (r1 >= r5.size()) goto L10;
        Api29Impl.notifyViewAppeared((ContentCaptureSession) this.mWrappedObj, r5.get(r1));
        r1 = r1 + 1;
        goto L8
    L10:
        ViewStructure r6 = Api29Impl.newViewStructure((ContentCaptureSession) this.mWrappedObj, this.mView);
        Api23Impl.getExtras(r6).putBoolean(KEY_VIEW_TREE_APPEARED, true);
        Api29Impl.notifyViewAppeared((ContentCaptureSession) this.mWrappedObj, r6);
    }

    public void notifyViewsDisappeared(long[] r5) {
        if (Build.VERSION.SDK_INT < 34) goto L6;
        Api29Impl.notifyViewsDisappeared((ContentCaptureSession) this.mWrappedObj, ((AutofillIdCompat) Objects.requireNonNull(ViewCompat.getAutofillId(this.mView))).toAutofillId(), r5);
        return;
    L6:
        ViewStructure r0 = Api29Impl.newViewStructure((ContentCaptureSession) this.mWrappedObj, this.mView);
        Api23Impl.getExtras(r0).putBoolean(KEY_VIEW_TREE_APPEARING, true);
        Api29Impl.notifyViewAppeared((ContentCaptureSession) this.mWrappedObj, r0);
        Api29Impl.notifyViewsDisappeared((ContentCaptureSession) this.mWrappedObj, ((AutofillIdCompat) Objects.requireNonNull(ViewCompat.getAutofillId(this.mView))).toAutofillId(), r5);
        ViewStructure r6 = Api29Impl.newViewStructure((ContentCaptureSession) this.mWrappedObj, this.mView);
        Api23Impl.getExtras(r6).putBoolean(KEY_VIEW_TREE_APPEARED, true);
        Api29Impl.notifyViewAppeared((ContentCaptureSession) this.mWrappedObj, r6);
    }

    public void notifyViewTextChanged(AutofillId r1, CharSequence r2) {
        Api29Impl.notifyViewTextChanged((ContentCaptureSession) this.mWrappedObj, r1, r2);
    }
}
