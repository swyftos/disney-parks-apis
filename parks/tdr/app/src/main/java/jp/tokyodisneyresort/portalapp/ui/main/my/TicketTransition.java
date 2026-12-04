package jp.tokyodisneyresort.portalapp.ui.main.my;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.transition.Transition;
import android.transition.TransitionValues;
import android.util.AttributeSet;
import android.util.Size;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.cardview.widget.CardView;
import java.util.ArrayList;
import jp.tokyodisneyresort.portalapp.R;
import jp.tokyodisneyresort.portalapp.utils.C1276d0;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p032kotlin.Metadata;
import p032kotlin.jvm.internal.C1346t;

/* JADX INFO: compiled from: TicketTransition.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u0000 \u001a2\u00020\u0001:\u0001\u001aB\u001d\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0015\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\rH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0011\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0011\u0010\fJ\u0017\u0010\u0012\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0012\u0010\fJ-\u0010\u0018\u001a\u0004\u0018\u00010\u00172\u0006\u0010\u0014\u001a\u00020\u00132\b\u0010\u0015\u001a\u0004\u0018\u00010\b2\b\u0010\u0016\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\u0018\u0010\u0019¨\u0006\u001b"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/main/my/TicketTransition;", "Landroid/transition/Transition;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "Landroid/transition/TransitionValues;", "transitionValues", "Lza/G;", "b", "(Landroid/transition/TransitionValues;)V", "", "", "getTransitionProperties", "()[Ljava/lang/String;", "captureStartValues", "captureEndValues", "Landroid/view/ViewGroup;", "sceneRoot", "startValues", "endValues", "Landroid/animation/Animator;", "createAnimator", "(Landroid/view/ViewGroup;Landroid/transition/TransitionValues;Landroid/transition/TransitionValues;)Landroid/animation/Animator;", "a", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public final class TicketTransition extends Transition {
    private static final String[] b = {"jp.tokyodisneyresort.portalapp.ui.main.my:TicketTransition:size"};

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TicketTransition(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        C1346t.f(context, "context");
    }

    private final void b(TransitionValues transitionValues) {
        View view = transitionValues.view;
        C1346t.e(view, "view");
        transitionValues.values.put("jp.tokyodisneyresort.portalapp.ui.main.my:TicketTransition:size", new Size(view.getWidth(), view.getHeight()));
    }

    @Override // android.transition.Transition
    public void captureEndValues(TransitionValues transitionValues) {
        C1346t.f(transitionValues, "transitionValues");
        b(transitionValues);
    }

    @Override // android.transition.Transition
    public void captureStartValues(TransitionValues transitionValues) {
        C1346t.f(transitionValues, "transitionValues");
        b(transitionValues);
    }

    @Override // android.transition.Transition
    public Animator createAnimator(ViewGroup sceneRoot, TransitionValues startValues, TransitionValues endValues) {
        C1346t.f(sceneRoot, "sceneRoot");
        if ((startValues != null ? startValues.view : null) instanceof CardView) {
            if ((endValues != null ? endValues.view : null) instanceof CardView) {
                CardView cardView = endValues.view;
                C1346t.d(cardView, "null cannot be cast to non-null type androidx.cardview.widget.CardView");
                CardView cardView2 = cardView;
                Object obj = startValues.values.get("jp.tokyodisneyresort.portalapp.ui.main.my:TicketTransition:size");
                C1346t.d(obj, "null cannot be cast to non-null type android.util.Size");
                Object obj2 = endValues.values.get("jp.tokyodisneyresort.portalapp.ui.main.my:TicketTransition:size");
                C1346t.d(obj2, "null cannot be cast to non-null type android.util.Size");
                AnimatorSet animatorSet = new AnimatorSet();
                ArrayList arrayList = new ArrayList();
                if (((Size) obj).getHeight() < ((Size) obj2).getHeight()) {
                    TextView textView = (TextView) cardView2.findViewById(R.id.text_ticket_no);
                    if (textView != null) {
                        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(textView, "alpha", 0.0f, 1.0f);
                        objectAnimatorOfFloat.setDuration(100L);
                        arrayList.add(objectAnimatorOfFloat);
                    }
                } else {
                    TextView textView2 = (TextView) cardView2.findViewById(R.id.text_ticket_no);
                    if (textView2 != null) {
                        ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(textView2, "alpha", 1.0f, 0.0f);
                        objectAnimatorOfFloat2.setDuration(500L);
                        arrayList.add(objectAnimatorOfFloat2);
                    }
                }
                animatorSet.playTogether(arrayList);
                return new C1276d0(animatorSet);
            }
        }
        return null;
    }

    @Override // android.transition.Transition
    public String[] getTransitionProperties() {
        return b;
    }
}
