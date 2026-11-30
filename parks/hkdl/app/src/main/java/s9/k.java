package s9;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.PropertyValuesHolder;
import android.util.Property;
import android.view.View;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.JvmName;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: hkdl-dex\classes9.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u001a=\u0010\u0007\u001a\u00020\u0006*\u00020\u00002*\u0010\u0005\u001a\u0016\u0012\u0012\b\u0001\u0012\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u00020\u0001\"\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0002¢\u0006\u0004\b\u0007\u0010\b\u001a/\u0010\r\u001a\u00020\f*\u00020\u00002\b\b\u0002\u0010\t\u001a\u00020\u00042\b\b\u0002\u0010\n\u001a\u00020\u00032\b\b\u0002\u0010\u000b\u001a\u00020\u0003¢\u0006\u0004\b\r\u0010\u000e\u001a/\u0010\u000f\u001a\u00020\f*\u00020\u00002\b\b\u0002\u0010\t\u001a\u00020\u00042\b\b\u0002\u0010\n\u001a\u00020\u00032\b\b\u0002\u0010\u000b\u001a\u00020\u0003¢\u0006\u0004\b\u000f\u0010\u000e\u001a\u0013\u0010\u0012\u001a\u00020\u0011*\u0004\u0018\u00010\u0010¢\u0006\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, d2 = {"Landroid/view/View;", "", "Lkotlin/Pair;", "", "", "scalePercentages", "Landroid/animation/AnimatorSet;", "f", "(Landroid/view/View;[Lkotlin/Pair;)Landroid/animation/AnimatorSet;", "duration", "from", "to", "Landroid/animation/ObjectAnimator;", "a", "(Landroid/view/View;JFF)Landroid/animation/ObjectAnimator;", "c", "Landroid/animation/Animator;", "", "e", "(Landroid/animation/Animator;)V", "recommender-lib_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
@JvmName(name = "RecommenderViewAnimUtils")
@SourceDebugExtension({"SMAP\nViewAnimationExtension.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ViewAnimationExtension.kt\ncom/disney/wdpro/recommender/core/utils/RecommenderViewAnimUtils\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,189:1\n74#1,8:194\n74#1,8:202\n102#1,7:210\n11561#2:190\n11896#2,3:191\n1#3:217\n*S KotlinDebug\n*F\n+ 1 ViewAnimationExtension.kt\ncom/disney/wdpro/recommender/core/utils/RecommenderViewAnimUtils\n*L\n57#1:194,8\n66#1:202,8\n94#1:210,7\n42#1:190\n42#1:191,3\n*E\n"})
public final class k {
    public static final ObjectAnimator a(View view, long j, float f, float f2) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view, (Property<View, Float>) View.ALPHA, f, f2);
        objectAnimatorOfFloat.setDuration(j);
        Intrinsics.checkNotNullExpressionValue(objectAnimatorOfFloat, "apply(...)");
        return objectAnimatorOfFloat;
    }

    public static /* synthetic */ ObjectAnimator b(View view, long j, float f, float f2, int i, Object obj) {
        if ((i & 1) != 0) {
            j = 300;
        }
        if ((i & 2) != 0) {
            f = 0.0f;
        }
        if ((i & 4) != 0) {
            f2 = 1.0f;
        }
        return a(view, j, f, f2);
    }

    public static final ObjectAnimator c(View view, long j, float f, float f2) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view, (Property<View, Float>) View.ALPHA, f, f2);
        objectAnimatorOfFloat.setDuration(j);
        Intrinsics.checkNotNullExpressionValue(objectAnimatorOfFloat, "apply(...)");
        return objectAnimatorOfFloat;
    }

    public static /* synthetic */ ObjectAnimator d(View view, long j, float f, float f2, int i, Object obj) {
        if ((i & 1) != 0) {
            j = 300;
        }
        if ((i & 2) != 0) {
            f = 1.0f;
        }
        if ((i & 4) != 0) {
            f2 = 0.0f;
        }
        return c(view, j, f, f2);
    }

    public static final void e(Animator animator) {
        if (animator == null || !animator.isRunning()) {
            return;
        }
        animator.cancel();
    }

    public static final AnimatorSet f(View view, Pair<Float, Long>... pairArr) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        Intrinsics.checkNotNullParameter(pairArr, "scalePercentages");
        AnimatorSet animatorSet = new AnimatorSet();
        ArrayList arrayList = new ArrayList(pairArr.length);
        for (Pair<Float, Long> pair : pairArr) {
            float fFloatValue = ((Number) pair.getFirst()).floatValue();
            arrayList.add(ObjectAnimator.ofPropertyValuesHolder(view, PropertyValuesHolder.ofFloat("scaleX", fFloatValue), PropertyValuesHolder.ofFloat("scaleY", fFloatValue)).setDuration(((Number) pair.getSecond()).longValue()));
        }
        animatorSet.playSequentially(arrayList);
        return animatorSet;
    }
}
