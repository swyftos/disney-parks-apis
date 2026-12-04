package D0;

import android.text.InputFilter;
import android.text.method.PasswordTransformationMethod;
import android.text.method.TransformationMethod;
import android.util.SparseArray;
import android.widget.TextView;

/* JADX INFO: compiled from: EmojiTextViewHelper.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final b f587a;

    /* JADX INFO: compiled from: EmojiTextViewHelper.java */
    private static class a extends b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final TextView f588a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final d f589b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private boolean f590c = true;

        a(TextView textView) {
            this.f588a = textView;
            this.f589b = new d(textView);
        }

        private InputFilter[] f(InputFilter[] inputFilterArr) {
            int length = inputFilterArr.length;
            for (InputFilter inputFilter : inputFilterArr) {
                if (inputFilter == this.f589b) {
                    return inputFilterArr;
                }
            }
            InputFilter[] inputFilterArr2 = new InputFilter[inputFilterArr.length + 1];
            System.arraycopy(inputFilterArr, 0, inputFilterArr2, 0, length);
            inputFilterArr2[length] = this.f589b;
            return inputFilterArr2;
        }

        private SparseArray<InputFilter> g(InputFilter[] inputFilterArr) {
            SparseArray<InputFilter> sparseArray = new SparseArray<>(1);
            for (int i5 = 0; i5 < inputFilterArr.length; i5++) {
                InputFilter inputFilter = inputFilterArr[i5];
                if (inputFilter instanceof d) {
                    sparseArray.put(i5, inputFilter);
                }
            }
            return sparseArray;
        }

        private InputFilter[] h(InputFilter[] inputFilterArr) {
            SparseArray<InputFilter> sparseArrayG = g(inputFilterArr);
            if (sparseArrayG.size() == 0) {
                return inputFilterArr;
            }
            int length = inputFilterArr.length;
            InputFilter[] inputFilterArr2 = new InputFilter[inputFilterArr.length - sparseArrayG.size()];
            int i5 = 0;
            for (int i6 = 0; i6 < length; i6++) {
                if (sparseArrayG.indexOfKey(i6) < 0) {
                    inputFilterArr2[i5] = inputFilterArr[i6];
                    i5++;
                }
            }
            return inputFilterArr2;
        }

        private TransformationMethod j(TransformationMethod transformationMethod) {
            return transformationMethod instanceof h ? ((h) transformationMethod).a() : transformationMethod;
        }

        private void k() {
            this.f588a.setFilters(a(this.f588a.getFilters()));
        }

        private TransformationMethod m(TransformationMethod transformationMethod) {
            return ((transformationMethod instanceof h) || (transformationMethod instanceof PasswordTransformationMethod)) ? transformationMethod : new h(transformationMethod);
        }

        @Override // D0.f.b
        InputFilter[] a(InputFilter[] inputFilterArr) {
            return !this.f590c ? h(inputFilterArr) : f(inputFilterArr);
        }

        @Override // D0.f.b
        public boolean b() {
            return this.f590c;
        }

        @Override // D0.f.b
        void c(boolean z4) {
            if (z4) {
                l();
            }
        }

        @Override // D0.f.b
        void d(boolean z4) {
            this.f590c = z4;
            l();
            k();
        }

        @Override // D0.f.b
        TransformationMethod e(TransformationMethod transformationMethod) {
            return this.f590c ? m(transformationMethod) : j(transformationMethod);
        }

        void i(boolean z4) {
            this.f590c = z4;
        }

        void l() {
            this.f588a.setTransformationMethod(e(this.f588a.getTransformationMethod()));
        }
    }

    /* JADX INFO: compiled from: EmojiTextViewHelper.java */
    static class b {
        b() {
        }

        InputFilter[] a(InputFilter[] inputFilterArr) {
            throw null;
        }

        public boolean b() {
            throw null;
        }

        void c(boolean z4) {
            throw null;
        }

        void d(boolean z4) {
            throw null;
        }

        TransformationMethod e(TransformationMethod transformationMethod) {
            throw null;
        }
    }

    /* JADX INFO: compiled from: EmojiTextViewHelper.java */
    private static class c extends b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final a f591a;

        c(TextView textView) {
            this.f591a = new a(textView);
        }

        private boolean f() {
            return !androidx.emoji2.text.e.h();
        }

        @Override // D0.f.b
        InputFilter[] a(InputFilter[] inputFilterArr) {
            return f() ? inputFilterArr : this.f591a.a(inputFilterArr);
        }

        @Override // D0.f.b
        public boolean b() {
            return this.f591a.b();
        }

        @Override // D0.f.b
        void c(boolean z4) {
            if (f()) {
                return;
            }
            this.f591a.c(z4);
        }

        @Override // D0.f.b
        void d(boolean z4) {
            if (f()) {
                this.f591a.i(z4);
            } else {
                this.f591a.d(z4);
            }
        }

        @Override // D0.f.b
        TransformationMethod e(TransformationMethod transformationMethod) {
            return f() ? transformationMethod : this.f591a.e(transformationMethod);
        }
    }

    public f(TextView textView, boolean z4) {
        p062m0.h.h(textView, "textView cannot be null");
        if (z4) {
            this.f587a = new a(textView);
        } else {
            this.f587a = new c(textView);
        }
    }

    public InputFilter[] a(InputFilter[] inputFilterArr) {
        return this.f587a.a(inputFilterArr);
    }

    public boolean b() {
        return this.f587a.b();
    }

    public void c(boolean z4) {
        this.f587a.c(z4);
    }

    public void d(boolean z4) {
        this.f587a.d(z4);
    }

    public TransformationMethod e(TransformationMethod transformationMethod) {
        return this.f587a.e(transformationMethod);
    }
}
