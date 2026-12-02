package jp.tokyodisneyresort.portalapp.ui.main.map.card;

import Ka.l;
import Ta.j;
import Ta.m;
import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.graphics.Rect;
import android.transition.Transition;
import android.transition.TransitionValues;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import java.util.List;
import java.util.Map;
import jp.tokyodisneyresort.portalapp.ui.main.map.card.CardTransition;
import jp.tokyodisneyresort.portalapp.ui.main.map.card.CircleScaleImageView;
import jp.tokyodisneyresort.portalapp.utils.C1276d0;
import n0.W;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p032kotlin.Metadata;
import p032kotlin.jvm.internal.C1346t;

/* JADX INFO: compiled from: CardTransition.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u0000 \u001a2\u00020\u0001:\u0001\u001aB\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0015\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\rH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0011\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0011\u0010\fJ\u0017\u0010\u0012\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0012\u0010\fJ-\u0010\u0018\u001a\u0004\u0018\u00010\u00172\u0006\u0010\u0014\u001a\u00020\u00132\b\u0010\u0015\u001a\u0004\u0018\u00010\b2\b\u0010\u0016\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\u0018\u0010\u0019¨\u0006\u001b"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/main/map/card/CardTransition;", "Landroid/transition/Transition;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "Landroid/transition/TransitionValues;", "transitionValues", "Lza/G;", "d", "(Landroid/transition/TransitionValues;)V", "", "", "getTransitionProperties", "()[Ljava/lang/String;", "captureStartValues", "captureEndValues", "Landroid/view/ViewGroup;", "sceneRoot", "startValues", "endValues", "Landroid/animation/Animator;", "createAnimator", "(Landroid/view/ViewGroup;Landroid/transition/TransitionValues;Landroid/transition/TransitionValues;)Landroid/animation/Animator;", "a", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public final class CardTransition extends Transition {
    private static final String[] b = {"jp.tokyodisneyresort.portalapp.ui.main.map.card:CardTransition:bounds"};

    /* JADX INFO: compiled from: _Sequences.kt */
    @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class b implements l<Object, Boolean> {
        public static final b a = new b();

        @Override // Ka.l
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Boolean invoke(Object obj) {
            return Boolean.valueOf(obj instanceof CircleScaleImageView);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CardTransition(Context context, AttributeSet attr) {
        super(context, attr);
        C1346t.f(context, "context");
        C1346t.f(attr, "attr");
    }

    private final void d(TransitionValues transitionValues) {
        View view = transitionValues.view;
        C1346t.e(view, "view");
        Rect rect = new Rect();
        rect.left = view.getLeft();
        rect.right = view.getRight();
        rect.top = view.getTop();
        rect.bottom = view.getBottom();
        Map values = transitionValues.values;
        C1346t.e(values, "values");
        values.put("jp.tokyodisneyresort.portalapp.ui.main.map.card:CardTransition:bounds", rect);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Animator e(Rect rect, Rect rect2, CircleScaleImageView it) {
        C1346t.f(it, "it");
        return it.g(rect.height(), rect.width(), rect2.height(), rect2.width());
    }

    @Override // android.transition.Transition
    public void captureEndValues(TransitionValues transitionValues) {
        C1346t.f(transitionValues, "transitionValues");
        if (C1346t.a(transitionValues.view.getTransitionName(), "image")) {
            d(transitionValues);
        }
    }

    @Override // android.transition.Transition
    public void captureStartValues(TransitionValues transitionValues) {
        C1346t.f(transitionValues, "transitionValues");
        if (C1346t.a(transitionValues.view.getTransitionName(), "image")) {
            d(transitionValues);
        }
    }

    @Override // android.transition.Transition
    public Animator createAnimator(ViewGroup sceneRoot, TransitionValues startValues, TransitionValues endValues) {
        C1346t.f(sceneRoot, "sceneRoot");
        if (startValues == null || endValues == null) {
            return null;
        }
        View view = startValues.view;
        if (!(view instanceof FrameLayout)) {
            return null;
        }
        C1346t.d(view, "null cannot be cast to non-null type android.widget.FrameLayout");
        FrameLayout frameLayout = (FrameLayout) view;
        Object obj = startValues.values.get("jp.tokyodisneyresort.portalapp.ui.main.map.card:CardTransition:bounds");
        C1346t.d(obj, "null cannot be cast to non-null type android.graphics.Rect");
        final Rect rect = (Rect) obj;
        Object obj2 = endValues.values.get("jp.tokyodisneyresort.portalapp.ui.main.map.card:CardTransition:bounds");
        C1346t.d(obj2, "null cannot be cast to non-null type android.graphics.Rect");
        final Rect rect2 = (Rect) obj2;
        j jVarY = m.y(W.a(frameLayout), b.a);
        C1346t.d(jVarY, "null cannot be cast to non-null type kotlin.sequences.Sequence<R of kotlin.sequences.SequencesKt___SequencesKt.filterIsInstance>");
        List listR = m.R(m.I(jVarY, new l() { // from class: s9.c
            @Override // Ka.l
            public final Object invoke(Object obj3) {
                return CardTransition.e(rect, rect2, (CircleScaleImageView) obj3);
            }
        }));
        View childAt = frameLayout.getChildAt(frameLayout.getChildCount() - 1);
        boolean z = rect.width() < rect2.width();
        childAt.setVisibility(0);
        childAt.setAlpha(z ? 1.0f : 0.0f);
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(childAt, "alpha", z ? 0.0f : 1.0f);
        C1346t.c(objectAnimatorOfFloat);
        listR.add(objectAnimatorOfFloat);
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playTogether(listR);
        return new C1276d0(animatorSet);
    }

    @Override // android.transition.Transition
    public String[] getTransitionProperties() {
        return b;
    }
}
