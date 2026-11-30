package u00;

import android.animation.AnimatorListenerAdapter;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.content.res.Resources;
import android.util.Property;
import android.util.TypedValue;
import android.view.View;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
public final class a {
    public static ValueAnimator a(View view, int i, AnimatorListenerAdapter animatorListenerAdapter) {
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view, (Property<View, Float>) View.ALPHA, c(view.getResources(), rx.c.opp_alpha_transparent), c(view.getResources(), rx.c.opp_alpha_opaque));
        if (animatorListenerAdapter != null) {
            objectAnimatorOfFloat.addListener(animatorListenerAdapter);
        }
        objectAnimatorOfFloat.setDuration(i);
        return objectAnimatorOfFloat;
    }

    public static ValueAnimator b(View view, int i, AnimatorListenerAdapter animatorListenerAdapter) {
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view, (Property<View, Float>) View.ALPHA, c(view.getResources(), rx.c.opp_alpha_opaque), c(view.getResources(), rx.c.opp_alpha_transparent));
        if (animatorListenerAdapter != null) {
            objectAnimatorOfFloat.addListener(animatorListenerAdapter);
        }
        objectAnimatorOfFloat.setDuration(i);
        return objectAnimatorOfFloat;
    }

    public static float c(Resources resources, int i) {
        TypedValue typedValue = new TypedValue();
        resources.getValue(i, typedValue, true);
        return typedValue.getFloat();
    }
}
