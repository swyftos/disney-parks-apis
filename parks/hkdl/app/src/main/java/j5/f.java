package j5;

import android.text.InputFilter;
import android.text.method.PasswordTransformationMethod;
import android.text.method.TransformationMethod;
import android.util.SparseArray;
import android.widget.TextView;
import t4.j;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final b f18721a;

    private static class a extends b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final TextView f18722a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final d f18723b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private boolean f18724c = true;

        a(TextView textView) {
            this.f18722a = textView;
            this.f18723b = new d(textView);
        }

        private InputFilter[] f(InputFilter[] inputFilterArr) {
            int length = inputFilterArr.length;
            for (InputFilter inputFilter : inputFilterArr) {
                if (inputFilter == this.f18723b) {
                    return inputFilterArr;
                }
            }
            InputFilter[] inputFilterArr2 = new InputFilter[inputFilterArr.length + 1];
            System.arraycopy(inputFilterArr, 0, inputFilterArr2, 0, length);
            inputFilterArr2[length] = this.f18723b;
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
            this.f18722a.setFilters(a(this.f18722a.getFilters()));
        }

        private TransformationMethod m(TransformationMethod transformationMethod) {
            return ((transformationMethod instanceof h) || (transformationMethod instanceof PasswordTransformationMethod)) ? transformationMethod : new h(transformationMethod);
        }

        @Override // j5.f.b
        InputFilter[] a(InputFilter[] inputFilterArr) {
            return !this.f18724c ? h(inputFilterArr) : f(inputFilterArr);
        }

        @Override // j5.f.b
        public boolean b() {
            return this.f18724c;
        }

        @Override // j5.f.b
        void c(boolean z6) {
            if (z6) {
                l();
            }
        }

        @Override // j5.f.b
        void d(boolean z6) {
            this.f18724c = z6;
            l();
            k();
        }

        @Override // j5.f.b
        TransformationMethod e(TransformationMethod transformationMethod) {
            return this.f18724c ? m(transformationMethod) : j(transformationMethod);
        }

        void i(boolean z6) {
            this.f18724c = z6;
        }

        void l() {
            this.f18722a.setTransformationMethod(e(this.f18722a.getTransformationMethod()));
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

        void c(boolean z6) {
            throw null;
        }

        void d(boolean z6) {
            throw null;
        }

        TransformationMethod e(TransformationMethod transformationMethod) {
            throw null;
        }
    }

    private static class c extends b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final a f18725a;

        c(TextView textView) {
            this.f18725a = new a(textView);
        }

        private boolean f() {
            return !androidx.emoji2.text.e.k();
        }

        @Override // j5.f.b
        InputFilter[] a(InputFilter[] inputFilterArr) {
            return f() ? inputFilterArr : this.f18725a.a(inputFilterArr);
        }

        @Override // j5.f.b
        public boolean b() {
            return this.f18725a.b();
        }

        @Override // j5.f.b
        void c(boolean z6) {
            if (f()) {
                return;
            }
            this.f18725a.c(z6);
        }

        @Override // j5.f.b
        void d(boolean z6) {
            if (f()) {
                this.f18725a.i(z6);
            } else {
                this.f18725a.d(z6);
            }
        }

        @Override // j5.f.b
        TransformationMethod e(TransformationMethod transformationMethod) {
            return f() ? transformationMethod : this.f18725a.e(transformationMethod);
        }
    }

    public f(TextView textView, boolean z6) {
        j.k(textView, "textView cannot be null");
        if (z6) {
            this.f18721a = new a(textView);
        } else {
            this.f18721a = new c(textView);
        }
    }

    public InputFilter[] a(InputFilter[] inputFilterArr) {
        return this.f18721a.a(inputFilterArr);
    }

    public boolean b() {
        return this.f18721a.b();
    }

    public void c(boolean z6) {
        this.f18721a.c(z6);
    }

    public void d(boolean z6) {
        this.f18721a.d(z6);
    }

    public TransformationMethod e(TransformationMethod transformationMethod) {
        return this.f18721a.e(transformationMethod);
    }
}
