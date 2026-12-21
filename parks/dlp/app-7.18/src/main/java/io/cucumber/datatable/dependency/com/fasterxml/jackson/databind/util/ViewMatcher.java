package io.cucumber.datatable.dependency.com.fasterxml.jackson.databind.util;

import java.io.Serializable;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes5.dex */
public class ViewMatcher implements Serializable {
    protected static final ViewMatcher EMPTY = new ViewMatcher();
    private static final long serialVersionUID = 1;

    public boolean isVisibleForView(Class<?> cls) {
        return false;
    }

    public static ViewMatcher construct(Class<?>[] clsArr) {
        if (clsArr == null) {
            return EMPTY;
        }
        int length = clsArr.length;
        if (length == 0) {
            return EMPTY;
        }
        if (length == 1) {
            return new Single(clsArr[0]);
        }
        return new Multi(clsArr);
    }

    private static final class Single extends ViewMatcher {
        private static final long serialVersionUID = 1;
        private final Class _view;

        public Single(Class cls) {
            this._view = cls;
        }

        @Override // io.cucumber.datatable.dependency.com.fasterxml.jackson.databind.util.ViewMatcher
        public boolean isVisibleForView(Class cls) {
            Class cls2 = this._view;
            return cls == cls2 || cls2.isAssignableFrom(cls);
        }
    }

    private static final class Multi extends ViewMatcher implements Serializable {
        private static final long serialVersionUID = 1;
        private final Class[] _views;

        public Multi(Class[] clsArr) {
            this._views = clsArr;
        }

        @Override // io.cucumber.datatable.dependency.com.fasterxml.jackson.databind.util.ViewMatcher
        public boolean isVisibleForView(Class cls) {
            int length = this._views.length;
            for (int i = 0; i < length; i++) {
                Class cls2 = this._views[i];
                if (cls == cls2 || cls2.isAssignableFrom(cls)) {
                    return true;
                }
            }
            return false;
        }
    }
}
