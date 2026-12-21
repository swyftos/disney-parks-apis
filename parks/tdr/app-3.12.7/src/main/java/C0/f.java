package C0;

import android.text.InputFilter;
import android.text.method.PasswordTransformationMethod;
import android.text.method.TransformationMethod;
import android.util.SparseArray;
import android.widget.TextView;

/* JADX INFO: compiled from: EmojiTextViewHelper.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final b f806a;

    /* JADX INFO: compiled from: EmojiTextViewHelper.java */
    private static class a extends b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final TextView f807a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final d f808b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private boolean f809c = true;

        a(TextView textView) {
            this.f807a = textView;
            this.f808b = new d(textView);
        }

        private InputFilter[] f(InputFilter[] inputFilterArr) {
            int length = inputFilterArr.length;
            for (InputFilter inputFilter : inputFilterArr) {
                if (inputFilter == this.f808b) {
                    return inputFilterArr;
                }
            }
            InputFilter[] inputFilterArr2 = new InputFilter[inputFilterArr.length + 1];
            System.arraycopy(inputFilterArr, 0, inputFilterArr2, 0, length);
            inputFilterArr2[length] = this.f808b;
            return inputFilterArr2;
        }

        private SparseArray<InputFilter> g(InputFilter[] inputFilterArr) {
            SparseArray<InputFilter> sparseArray = new SparseArray<>(1);
            for (int i10 = 0; i10 < inputFilterArr.length; i10++) {
                InputFilter inputFilter = inputFilterArr[i10];
                if (inputFilter instanceof d) {
                    sparseArray.put(i10, inputFilter);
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
            int i10 = 0;
            for (int i11 = 0; i11 < length; i11++) {
                if (sparseArrayG.indexOfKey(i11) < 0) {
                    inputFilterArr2[i10] = inputFilterArr[i11];
                    i10++;
                }
            }
            return inputFilterArr2;
        }

        private TransformationMethod j(TransformationMethod transformationMethod) {
            return transformationMethod instanceof h ? ((h) transformationMethod).a() : transformationMethod;
        }

        private void k() {
            this.f807a.setFilters(a(this.f807a.getFilters()));
        }

        private TransformationMethod m(TransformationMethod transformationMethod) {
            return ((transformationMethod instanceof h) || (transformationMethod instanceof PasswordTransformationMethod)) ? transformationMethod : new h(transformationMethod);
        }

        @Override // C0.f.b
        InputFilter[] a(InputFilter[] inputFilterArr) {
            return !this.f809c ? h(inputFilterArr) : f(inputFilterArr);
        }

        @Override // C0.f.b
        public boolean b() {
            return this.f809c;
        }

        @Override // C0.f.b
        void c(boolean z10) {
            if (z10) {
                l();
            }
        }

        @Override // C0.f.b
        void d(boolean z10) {
            this.f809c = z10;
            l();
            k();
        }

        @Override // C0.f.b
        TransformationMethod e(TransformationMethod transformationMethod) {
            return this.f809c ? m(transformationMethod) : j(transformationMethod);
        }

        void i(boolean z10) {
            this.f809c = z10;
        }

        void l() {
            this.f807a.setTransformationMethod(e(this.f807a.getTransformationMethod()));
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

        void c(boolean z10) {
            throw null;
        }

        void d(boolean z10) {
            throw null;
        }

        TransformationMethod e(TransformationMethod transformationMethod) {
            throw null;
        }
    }

    /* JADX INFO: compiled from: EmojiTextViewHelper.java */
    private static class c extends b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final a f810a;

        c(TextView textView) {
            this.f810a = new a(textView);
        }

        private boolean f() {
            return !androidx.emoji2.text.e.h();
        }

        @Override // C0.f.b
        InputFilter[] a(InputFilter[] inputFilterArr) {
            return f() ? inputFilterArr : this.f810a.a(inputFilterArr);
        }

        @Override // C0.f.b
        public boolean b() {
            return this.f810a.b();
        }

        @Override // C0.f.b
        void c(boolean z10) {
            if (f()) {
                return;
            }
            this.f810a.c(z10);
        }

        @Override // C0.f.b
        void d(boolean z10) {
            if (f()) {
                this.f810a.i(z10);
            } else {
                this.f810a.d(z10);
            }
        }

        @Override // C0.f.b
        TransformationMethod e(TransformationMethod transformationMethod) {
            return f() ? transformationMethod : this.f810a.e(transformationMethod);
        }
    }

    public f(TextView textView, boolean z10) {
        p146l0.h.h(textView, "textView cannot be null");
        if (z10) {
            this.f806a = new a(textView);
        } else {
            this.f806a = new c(textView);
        }
    }

    public InputFilter[] a(InputFilter[] inputFilterArr) {
        return this.f806a.a(inputFilterArr);
    }

    public boolean b() {
        return this.f806a.b();
    }

    public void c(boolean z10) {
        this.f806a.c(z10);
    }

    public void d(boolean z10) {
        this.f806a.d(z10);
    }

    public TransformationMethod e(TransformationMethod transformationMethod) {
        return this.f806a.e(transformationMethod);
    }
}
