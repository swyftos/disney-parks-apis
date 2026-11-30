package androidx.core.app;

import android.app.Activity;
import android.app.ActivityOptions;
import android.content.Context;
import android.os.Bundle;
import android.util.Pair;
import android.view.View;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
public class c {

    private static class a extends c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final ActivityOptions f7232a;

        a(ActivityOptions activityOptions) {
            this.f7232a = activityOptions;
        }

        @Override // androidx.core.app.c
        public Bundle e() {
            return this.f7232a.toBundle();
        }
    }

    protected c() {
    }

    public static c a(View view, int i6, int i7, int i8, int i9) {
        return new a(ActivityOptions.makeClipRevealAnimation(view, i6, i7, i8, i9));
    }

    public static c b(Context context, int i6, int i7) {
        return new a(ActivityOptions.makeCustomAnimation(context, i6, i7));
    }

    public static c c(Activity activity, View view, String str) {
        return new a(ActivityOptions.makeSceneTransitionAnimation(activity, view, str));
    }

    public static c d(Activity activity, t4.e<View, String>... eVarArr) {
        Pair[] pairArr;
        if (eVarArr != null) {
            pairArr = new Pair[eVarArr.length];
            for (int i6 = 0; i6 < eVarArr.length; i6++) {
                t4.e<View, String> eVar = eVarArr[i6];
                pairArr[i6] = Pair.create(eVar.f21970a, eVar.f21971b);
            }
        } else {
            pairArr = null;
        }
        return new a(ActivityOptions.makeSceneTransitionAnimation(activity, pairArr));
    }

    public Bundle e() {
        throw null;
    }
}
