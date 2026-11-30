package z2;

import android.os.Bundle;
import android.view.ViewStructure;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
public class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Object f24694a;

    private static class a {
        static Bundle a(ViewStructure viewStructure) {
            return viewStructure.getExtras();
        }

        static void b(ViewStructure viewStructure, String str) {
            viewStructure.setClassName(str);
        }

        static void c(ViewStructure viewStructure, CharSequence charSequence) {
            viewStructure.setContentDescription(charSequence);
        }

        static void d(ViewStructure viewStructure, int i6, int i7, int i8, int i9, int i10, int i11) {
            viewStructure.setDimens(i6, i7, i8, i9, i10, i11);
        }

        static void e(ViewStructure viewStructure, int i6, String str, String str2, String str3) {
            viewStructure.setId(i6, str, str2, str3);
        }

        static void f(ViewStructure viewStructure, CharSequence charSequence) {
            viewStructure.setText(charSequence);
        }

        static void g(ViewStructure viewStructure, float f6, int i6, int i7, int i8) {
            viewStructure.setTextStyle(f6, i6, i7, i8);
        }
    }

    private d(ViewStructure viewStructure) {
        this.f24694a = viewStructure;
    }

    public static d i(ViewStructure viewStructure) {
        return new d(viewStructure);
    }

    public Bundle a() {
        return a.a((ViewStructure) this.f24694a);
    }

    public void b(String str) {
        a.b((ViewStructure) this.f24694a, str);
    }

    public void c(CharSequence charSequence) {
        a.c((ViewStructure) this.f24694a, charSequence);
    }

    public void d(int i6, int i7, int i8, int i9, int i10, int i11) {
        a.d((ViewStructure) this.f24694a, i6, i7, i8, i9, i10, i11);
    }

    public void e(int i6, String str, String str2, String str3) {
        a.e((ViewStructure) this.f24694a, i6, str, str2, str3);
    }

    public void f(CharSequence charSequence) {
        a.f((ViewStructure) this.f24694a, charSequence);
    }

    public void g(float f6, int i6, int i7, int i8) {
        a.g((ViewStructure) this.f24694a, f6, i6, i7, i8);
    }

    public ViewStructure h() {
        return (ViewStructure) this.f24694a;
    }
}
