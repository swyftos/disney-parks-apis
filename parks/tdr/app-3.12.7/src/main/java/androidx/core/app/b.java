package androidx.core.app;

import android.app.Activity;
import android.app.ActivityOptions;
import android.os.Bundle;
import android.util.Pair;
import android.view.View;

/* JADX INFO: compiled from: ActivityOptionsCompat.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public class b {

    /* JADX INFO: compiled from: ActivityOptionsCompat.java */
    private static class a extends b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final ActivityOptions f17732a;

        a(ActivityOptions activityOptions) {
            this.f17732a = activityOptions;
        }

        @Override // androidx.core.app.b
        public Bundle b() {
            return this.f17732a.toBundle();
        }
    }

    /* JADX INFO: renamed from: androidx.core.app.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: ActivityOptionsCompat.java */
    static class C0204b {
        @SafeVarargs
        static ActivityOptions a(Activity activity, Pair<View, String>... pairArr) {
            return ActivityOptions.makeSceneTransitionAnimation(activity, pairArr);
        }
    }

    protected b() {
    }

    public static b a(Activity activity, p146l0.d<View, String>... dVarArr) {
        Pair[] pairArr;
        if (dVarArr != null) {
            pairArr = new Pair[dVarArr.length];
            for (int i10 = 0; i10 < dVarArr.length; i10++) {
                p146l0.d<View, String> dVar = dVarArr[i10];
                pairArr[i10] = Pair.create(dVar.f47324a, dVar.f47325b);
            }
        } else {
            pairArr = null;
        }
        return new a(C0204b.a(activity, pairArr));
    }

    public Bundle b() {
        throw null;
    }
}
