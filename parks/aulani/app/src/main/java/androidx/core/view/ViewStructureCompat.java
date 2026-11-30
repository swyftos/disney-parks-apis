package androidx.core.view;

import android.view.ViewStructure;

/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
public class ViewStructureCompat {
    private final Object mWrappedObj;

    private static class Api23Impl {
        private Api23Impl() {
        }

        static void setDimens(ViewStructure r0, int r1, int r2, int r3, int r4, int r5, int r6) {
            r0.setDimens(r1, r2, r3, r4, r5, r6);
        }

        static void setText(ViewStructure r0, CharSequence r1) {
            r0.setText(r1);
        }

        static void setClassName(ViewStructure r0, String r1) {
            r0.setClassName(r1);
        }

        static void setContentDescription(ViewStructure r0, CharSequence r1) {
            r0.setContentDescription(r1);
        }
    }

    public static ViewStructureCompat toViewStructureCompat(ViewStructure r1) {
        return new ViewStructureCompat(r1);
    }

    public ViewStructure toViewStructure() {
        return (ViewStructure) this.mWrappedObj;
    }

    private ViewStructureCompat(ViewStructure r1) {
        this.mWrappedObj = r1;
    }

    public void setText(CharSequence r1) {
        Api23Impl.setText((ViewStructure) this.mWrappedObj, r1);
    }

    public void setClassName(String r1) {
        Api23Impl.setClassName((ViewStructure) this.mWrappedObj, r1);
    }

    public void setContentDescription(CharSequence r1) {
        Api23Impl.setContentDescription((ViewStructure) this.mWrappedObj, r1);
    }

    public void setDimens(int r8, int r9, int r10, int r11, int r12, int r13) {
        Api23Impl.setDimens((ViewStructure) this.mWrappedObj, r8, r9, r10, r11, r12, r13);
    }
}
