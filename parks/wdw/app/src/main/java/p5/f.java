package p5;

import android.text.InputFilter;
import android.text.method.PasswordTransformationMethod;
import android.text.method.TransformationMethod;
import android.util.SparseArray;
import android.widget.TextView;
import x4.j;

/* JADX INFO: loaded from: classes.dex */
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final b f20446a;

    private static class a extends b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final TextView f20447a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final d f20448b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private boolean f20449c = true;

        a(TextView textView) {
            this.f20447a = textView;
            this.f20448b = new d(textView);
        }

        private InputFilter[] f(InputFilter[] inputFilterArr) {
            int length = inputFilterArr.length;
            for (InputFilter inputFilter : inputFilterArr) {
                if (inputFilter == this.f20448b) {
                    return inputFilterArr;
                }
            }
            InputFilter[] inputFilterArr2 = new InputFilter[inputFilterArr.length + 1];
            System.arraycopy(inputFilterArr, 0, inputFilterArr2, 0, length);
            inputFilterArr2[length] = this.f20448b;
            return inputFilterArr2;
        }

        private SparseArray<InputFilter> g(InputFilter[] inputFilterArr) {
            SparseArray<InputFilter> sparseArray = new SparseArray<>(1);
            for (int i6 = 0; i6 < inputFilterArr.length; i6++) {
                InputFilter inputFilter = inputFilterArr[i6];
                if (inputFilter instanceof d) {
                    sparseArray.put(i6, inputFilter);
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
            int i6 = 0;
            for (int i7 = 0; i7 < length; i7++) {
                if (sparseArrayG.indexOfKey(i7) < 0) {
                    inputFilterArr2[i6] = inputFilterArr[i7];
                    i6++;
                }
            }
            return inputFilterArr2;
        }

        private TransformationMethod j(TransformationMethod transformationMethod) {
            return transformationMethod instanceof h ? ((h) transformationMethod).a() : transformationMethod;
        }

        private void k() {
            this.f20447a.setFilters(a(this.f20447a.getFilters()));
        }

        private TransformationMethod m(TransformationMethod transformationMethod) {
            return ((transformationMethod instanceof h) || (transformationMethod instanceof PasswordTransformationMethod)) ? transformationMethod : new h(transformationMethod);
        }

        @Override // p5.f.b
        InputFilter[] a(InputFilter[] inputFilterArr) {
            return !this.f20449c ? h(inputFilterArr) : f(inputFilterArr);
        }

        @Override // p5.f.b
        public boolean b() {
            return this.f20449c;
        }

        @Override // p5.f.b
        void c(boolean z5) {
            if (z5) {
                l();
            }
        }

        @Override // p5.f.b
        void d(boolean z5) {
            this.f20449c = z5;
            l();
            k();
        }

        @Override // p5.f.b
        TransformationMethod e(TransformationMethod transformationMethod) {
            return this.f20449c ? m(transformationMethod) : j(transformationMethod);
        }

        void i(boolean z5) {
            this.f20449c = z5;
        }

        void l() {
            this.f20447a.setTransformationMethod(e(this.f20447a.getTransformationMethod()));
        }
    }

    static class b {
        b() {
        }

        InputFilter[] a(InputFilter[] inputFilterArr) {
            throw null;
        }

        public boolean b() {
            throw null;
        }

        void c(boolean z5) {
            throw null;
        }

        void d(boolean z5) {
            throw null;
        }

        TransformationMethod e(TransformationMethod transformationMethod) {
            throw null;
        }
    }

    private static class c extends b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final a f20450a;

        c(TextView textView) {
            this.f20450a = new a(textView);
        }

        private boolean f() {
            return !androidx.emoji2.text.e.k();
        }

        @Override // p5.f.b
        InputFilter[] a(InputFilter[] inputFilterArr) {
            return f() ? inputFilterArr : this.f20450a.a(inputFilterArr);
        }

        @Override // p5.f.b
        public boolean b() {
            return this.f20450a.b();
        }

        @Override // p5.f.b
        void c(boolean z5) {
            if (f()) {
                return;
            }
            this.f20450a.c(z5);
        }

        @Override // p5.f.b
        void d(boolean z5) {
            if (f()) {
                this.f20450a.i(z5);
            } else {
                this.f20450a.d(z5);
            }
        }

        @Override // p5.f.b
        TransformationMethod e(TransformationMethod transformationMethod) {
            return f() ? transformationMethod : this.f20450a.e(transformationMethod);
        }
    }

    public f(TextView textView, boolean z5) {
        j.k(textView, "textView cannot be null");
        if (z5) {
            this.f20446a = new a(textView);
        } else {
            this.f20446a = new c(textView);
        }
    }

    public InputFilter[] a(InputFilter[] inputFilterArr) {
        return this.f20446a.a(inputFilterArr);
    }

    public boolean b() {
        return this.f20446a.b();
    }

    public void c(boolean z5) {
        this.f20446a.c(z5);
    }

    public void d(boolean z5) {
        this.f20446a.d(z5);
    }

    public TransformationMethod e(TransformationMethod transformationMethod) {
        return this.f20446a.e(transformationMethod);
    }
}
