package android.view;

import android.content.Context;

/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
class JavaViewSpy extends View {
    JavaViewSpy(Context context) {
        super(context);
        throw new UnsupportedOperationException("This class isn't meant to be instantiated");
    }

    static int windowAttachCount(View view) {
        return view.getWindowAttachCount();
    }
}
