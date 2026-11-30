package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.Resources;
import android.view.LayoutInflater;
import android.widget.SpinnerAdapter;
import androidx.appcompat.view.ContextThemeWrapper;

/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
public interface ThemedSpinnerAdapter extends SpinnerAdapter {

    public static final class Helper {
        private final Context mContext;
        private LayoutInflater mDropDownInflater;
        private final LayoutInflater mInflater;

        public Helper(Context r1) {
            this.mContext = r1;
            this.mInflater = LayoutInflater.from(r1);
        }

        public void setDropDownViewTheme(Resources.Theme r3) {
            if (r3 != null) goto L6;
            this.mDropDownInflater = null;
            return;
        L6:
            if (r3.equals(this.mContext.getTheme()) == false) goto L9;
            this.mDropDownInflater = this.mInflater;
            return;
        L9:
            this.mDropDownInflater = LayoutInflater.from(new ContextThemeWrapper(this.mContext, r3));
        }

        public Resources.Theme getDropDownViewTheme() {
            LayoutInflater r0 = this.mDropDownInflater;
            if (r0 != null) goto L7;
            return null;
        L7:
            return r0.getContext().getTheme();
        }

        public LayoutInflater getDropDownViewInflater() {
            LayoutInflater r0 = this.mDropDownInflater;
            if (r0 == null) goto L6;
            return r0;
        L6:
            return this.mInflater;
        }
    }

    Resources.Theme getDropDownViewTheme();

    void setDropDownViewTheme(Resources.Theme r1);
}
