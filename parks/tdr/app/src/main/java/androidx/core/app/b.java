package androidx.core.app;

import android.app.Activity;
import android.app.ActivityOptions;
import android.os.Bundle;
import android.util.Pair;
import android.view.View;

/* JADX INFO: compiled from: ActivityOptionsCompat.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public class b {

    /* JADX INFO: compiled from: ActivityOptionsCompat.java */
    private static class a extends b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final ActivityOptions f8380a;

        a(ActivityOptions activityOptions) {
            this.f8380a = activityOptions;
        }

        @Override // androidx.core.app.b
        public Bundle b() {
            return this.f8380a.toBundle();
        }
    }

    /* JADX INFO: renamed from: androidx.core.app.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: ActivityOptionsCompat.java */
    static class C0088b {
        @SafeVarargs
        static ActivityOptions a(Activity activity, Pair<View, String>... pairArr) {
            return ActivityOptions.makeSceneTransitionAnimation(activity, pairArr);
        }
    }

    protected b() {
    }

    public static b a(Activity activity, p062m0.d<View, String>... dVarArr) {
        Pair[] pairArr;
        if (dVarArr != null) {
            pairArr = new Pair[dVarArr.length];
            for (int i5 = 0; i5 < dVarArr.length; i5++) {
                p062m0.d<View, String> dVar = dVarArr[i5];
                pairArr[i5] = Pair.create(dVar.f18202a, dVar.f18203b);
            }
        } else {
            pairArr = null;
        }
        return new a(C0088b.a(activity, pairArr));
    }

    public Bundle b() {
        throw null;
    }
}
