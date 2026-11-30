package co.ujet.android.libs.materialprogressbar.internal;

import android.animation.ObjectAnimator;
import android.annotation.TargetApi;
import android.graphics.Path;

/* JADX INFO: loaded from: classes2.dex */
@TargetApi(21)
class ObjectAnimatorCompatLollipop {
    public static ObjectAnimator a(Object obj, String str, String str2, Path path) {
        return ObjectAnimator.ofFloat(obj, str, str2, path);
    }
}
