package androidx.fragment.app;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Rect;
import android.os.Build;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import androidx.view.C0769b;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;

/* JADX INFO: renamed from: androidx.fragment.app.f, reason: case insensitive filesystem */
/* JADX INFO: compiled from: DefaultSpecialEffectsController.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0010\u001e\n\u0002\b\u0003\n\u0002\u0010%\n\u0002\b\u000e\b\u0000\u0018\u00002\u00020\u0001:\b%&'#()*+B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001d\u0010\n\u001a\u00020\t2\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u001d\u0010\u000e\u001a\u00020\t2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u0006H\u0003¢\u0006\u0004\b\u000e\u0010\u000bJ9\u0010\u0015\u001a\u00020\t2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u00062\u0006\u0010\u0012\u001a\u00020\u00112\b\u0010\u0013\u001a\u0004\u0018\u00010\u00072\b\u0010\u0014\u001a\u0004\u0018\u00010\u0007H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J-\u0010\u001c\u001a\u00020\t*\u000e\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\u00190\u00172\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00180\u001aH\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ+\u0010!\u001a\u00020\t2\u0012\u0010\u001f\u001a\u000e\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\u00190\u001e2\u0006\u0010 \u001a\u00020\u0019H\u0002¢\u0006\u0004\b!\u0010\"J%\u0010#\u001a\u00020\t2\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u0006\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b#\u0010$¨\u0006,"}, d2 = {"Landroidx/fragment/app/f;", "Landroidx/fragment/app/Z;", "Landroid/view/ViewGroup;", "container", "<init>", "(Landroid/view/ViewGroup;)V", "", "Landroidx/fragment/app/Z$d;", "operations", "Lza/G;", "K", "(Ljava/util/List;)V", "Landroidx/fragment/app/f$b;", "animationInfos", "F", "Landroidx/fragment/app/f$h;", "transitionInfos", "", "isPop", "firstOut", "lastIn", "H", "(Ljava/util/List;ZLandroidx/fragment/app/Z$d;Landroidx/fragment/app/Z$d;)V", "LS/a;", "", "Landroid/view/View;", "", "names", "J", "(LS/a;Ljava/util/Collection;)V", "", "namedViews", "view", "I", "(Ljava/util/Map;Landroid/view/View;)V", "d", "(Ljava/util/List;Z)V", "a", "b", "c", "e", "f", "g", "h", "fragment_release"}, k = 1, mv = {1, p123z0.e.BYTES_FIELD_NUMBER, 0}, xi = 48)
public final class C0834f extends Z {

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: androidx.fragment.app.f$a */
    /* JADX INFO: compiled from: DefaultSpecialEffectsController.kt */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0002\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\u000b\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u000b\u0010\nR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\t\u0010\f\u001a\u0004\b\r\u0010\u000e¨\u0006\u000f"}, d2 = {"Landroidx/fragment/app/f$a;", "Landroidx/fragment/app/Z$b;", "Landroidx/fragment/app/f$b;", "animationInfo", "<init>", "(Landroidx/fragment/app/f$b;)V", "Landroid/view/ViewGroup;", "container", "Lza/G;", "d", "(Landroid/view/ViewGroup;)V", "c", "Landroidx/fragment/app/f$b;", "h", "()Landroidx/fragment/app/f$b;", "fragment_release"}, k = 1, mv = {1, p123z0.e.BYTES_FIELD_NUMBER, 0}, xi = 48)
    static final class a extends Z.b {

        /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
        private final b animationInfo;

        /* JADX INFO: renamed from: androidx.fragment.app.f$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: DefaultSpecialEffectsController.kt */
        @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0007\u0010\u0006J\u0017\u0010\b\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\b\u0010\u0006¨\u0006\t"}, d2 = {"androidx/fragment/app/f$a$a", "Landroid/view/animation/Animation$AnimationListener;", "Landroid/view/animation/Animation;", "animation", "Lza/G;", "onAnimationStart", "(Landroid/view/animation/Animation;)V", "onAnimationEnd", "onAnimationRepeat", "fragment_release"}, k = 1, mv = {1, p123z0.e.BYTES_FIELD_NUMBER, 0}, xi = 48)
        public static final class AnimationAnimationListenerC0102a implements Animation.AnimationListener {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ Z.d f9515a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ ViewGroup f9516b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ View f9517c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            final /* synthetic */ a f9518d;

            AnimationAnimationListenerC0102a(Z.d dVar, ViewGroup viewGroup, View view, a aVar) {
                this.f9515a = dVar;
                this.f9516b = viewGroup;
                this.f9517c = view;
                this.f9518d = aVar;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final void b(ViewGroup viewGroup, View view, a aVar) {
                kotlin.jvm.internal.t.f(viewGroup, "$container");
                kotlin.jvm.internal.t.f(aVar, "this$0");
                viewGroup.endViewTransition(view);
                aVar.getAnimationInfo().getOperation().e(aVar);
            }

            @Override // android.view.animation.Animation.AnimationListener
            public void onAnimationEnd(Animation animation) {
                kotlin.jvm.internal.t.f(animation, "animation");
                final ViewGroup viewGroup = this.f9516b;
                final View view = this.f9517c;
                final a aVar = this.f9518d;
                viewGroup.post(new Runnable() { // from class: androidx.fragment.app.e
                    @Override // java.lang.Runnable
                    public final void run() {
                        C0834f.a.AnimationAnimationListenerC0102a.b(viewGroup, view, aVar);
                    }
                });
                if (FragmentManager.P0(2)) {
                    Log.v("FragmentManager", "Animation from operation " + this.f9515a + " has ended.");
                }
            }

            @Override // android.view.animation.Animation.AnimationListener
            public void onAnimationRepeat(Animation animation) {
                kotlin.jvm.internal.t.f(animation, "animation");
            }

            @Override // android.view.animation.Animation.AnimationListener
            public void onAnimationStart(Animation animation) {
                kotlin.jvm.internal.t.f(animation, "animation");
                if (FragmentManager.P0(2)) {
                    Log.v("FragmentManager", "Animation from operation " + this.f9515a + " has reached onAnimationStart.");
                }
            }
        }

        public a(b bVar) {
            kotlin.jvm.internal.t.f(bVar, "animationInfo");
            this.animationInfo = bVar;
        }

        @Override // androidx.fragment.app.Z.b
        public void c(ViewGroup container) {
            kotlin.jvm.internal.t.f(container, "container");
            Z.d operation = this.animationInfo.getOperation();
            View view = operation.getFragment().mView;
            view.clearAnimation();
            container.endViewTransition(view);
            this.animationInfo.getOperation().e(this);
            if (FragmentManager.P0(2)) {
                Log.v("FragmentManager", "Animation from operation " + operation + " has been cancelled.");
            }
        }

        @Override // androidx.fragment.app.Z.b
        public void d(ViewGroup container) {
            kotlin.jvm.internal.t.f(container, "container");
            if (this.animationInfo.b()) {
                this.animationInfo.getOperation().e(this);
                return;
            }
            Context context = container.getContext();
            Z.d operation = this.animationInfo.getOperation();
            View view = operation.getFragment().mView;
            b bVar = this.animationInfo;
            kotlin.jvm.internal.t.e(context, "context");
            C0849v.a aVarC = bVar.c(context);
            if (aVarC == null) {
                throw new IllegalStateException("Required value was null.");
            }
            Animation animation = aVarC.f9612a;
            if (animation == null) {
                throw new IllegalStateException("Required value was null.");
            }
            if (operation.getFinalState() != Z.d.b.REMOVED) {
                view.startAnimation(animation);
                this.animationInfo.getOperation().e(this);
                return;
            }
            container.startViewTransition(view);
            C0849v.b bVar2 = new C0849v.b(animation, container, view);
            bVar2.setAnimationListener(new AnimationAnimationListenerC0102a(operation, container, view, this));
            view.startAnimation(bVar2);
            if (FragmentManager.P0(2)) {
                Log.v("FragmentManager", "Animation from operation " + operation + " has started.");
            }
        }

        /* JADX INFO: renamed from: h, reason: from getter */
        public final b getAnimationInfo() {
            return this.animationInfo;
        }
    }

    /* JADX INFO: renamed from: androidx.fragment.app.f$b */
    /* JADX INFO: compiled from: DefaultSpecialEffectsController.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\b\u0002\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\u000b\u001a\u0004\u0018\u00010\n2\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u000b\u0010\fR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000eR\u0016\u0010\u000f\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000b\u0010\u000eR\u0018\u0010\u0012\u001a\u0004\u0018\u00010\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011¨\u0006\u0013"}, d2 = {"Landroidx/fragment/app/f$b;", "Landroidx/fragment/app/f$f;", "Landroidx/fragment/app/Z$d;", "operation", "", "isPop", "<init>", "(Landroidx/fragment/app/Z$d;Z)V", "Landroid/content/Context;", "context", "Landroidx/fragment/app/v$a;", "c", "(Landroid/content/Context;)Landroidx/fragment/app/v$a;", "b", "Z", "isAnimLoaded", "d", "Landroidx/fragment/app/v$a;", "animation", "fragment_release"}, k = 1, mv = {1, p123z0.e.BYTES_FIELD_NUMBER, 0}, xi = 48)
    private static final class b extends C0103f {

        /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
        private final boolean isPop;

        /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
        private boolean isAnimLoaded;

        /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
        private C0849v.a animation;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(Z.d dVar, boolean z4) {
            super(dVar);
            kotlin.jvm.internal.t.f(dVar, "operation");
            this.isPop = z4;
        }

        public final C0849v.a c(Context context) {
            kotlin.jvm.internal.t.f(context, "context");
            if (this.isAnimLoaded) {
                return this.animation;
            }
            C0849v.a aVarB = C0849v.b(context, getOperation().getFragment(), getOperation().getFinalState() == Z.d.b.VISIBLE, this.isPop);
            this.animation = aVarB;
            this.isAnimLoaded = true;
            return aVarB;
        }
    }

    /* JADX INFO: renamed from: androidx.fragment.app.f$c */
    /* JADX INFO: compiled from: DefaultSpecialEffectsController.kt */
    @Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0002\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\nJ\u001f\u0010\r\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u000f\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u000f\u0010\nJ\u0017\u0010\u0010\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0010\u0010\nR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R$\u0010\u001a\u001a\u0004\u0018\u00010\u00148\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\r\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019R\u0014\u0010\u001e\u001a\u00020\u001b8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001c\u0010\u001d¨\u0006\u001f"}, d2 = {"Landroidx/fragment/app/f$c;", "Landroidx/fragment/app/Z$b;", "Landroidx/fragment/app/f$b;", "animatorInfo", "<init>", "(Landroidx/fragment/app/f$b;)V", "Landroid/view/ViewGroup;", "container", "Lza/G;", "f", "(Landroid/view/ViewGroup;)V", "Landroidx/activity/b;", "backEvent", "e", "(Landroidx/activity/b;Landroid/view/ViewGroup;)V", "d", "c", "Landroidx/fragment/app/f$b;", "h", "()Landroidx/fragment/app/f$b;", "Landroid/animation/AnimatorSet;", "Landroid/animation/AnimatorSet;", "getAnimator", "()Landroid/animation/AnimatorSet;", "setAnimator", "(Landroid/animation/AnimatorSet;)V", "animator", "", "b", "()Z", "isSeekingSupported", "fragment_release"}, k = 1, mv = {1, p123z0.e.BYTES_FIELD_NUMBER, 0}, xi = 48)
    private static final class c extends Z.b {

        /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
        private final b animatorInfo;

        /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
        private AnimatorSet animator;

        /* JADX INFO: renamed from: androidx.fragment.app.f$c$a */
        /* JADX INFO: compiled from: DefaultSpecialEffectsController.kt */
        @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"androidx/fragment/app/f$c$a", "Landroid/animation/AnimatorListenerAdapter;", "Landroid/animation/Animator;", "anim", "Lza/G;", "onAnimationEnd", "(Landroid/animation/Animator;)V", "fragment_release"}, k = 1, mv = {1, p123z0.e.BYTES_FIELD_NUMBER, 0}, xi = 48)
        public static final class a extends AnimatorListenerAdapter {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ ViewGroup f9524a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ View f9525b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ boolean f9526c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            final /* synthetic */ Z.d f9527d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            final /* synthetic */ c f9528e;

            a(ViewGroup viewGroup, View view, boolean z4, Z.d dVar, c cVar) {
                this.f9524a = viewGroup;
                this.f9525b = view;
                this.f9526c = z4;
                this.f9527d = dVar;
                this.f9528e = cVar;
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator anim) {
                kotlin.jvm.internal.t.f(anim, "anim");
                this.f9524a.endViewTransition(this.f9525b);
                if (this.f9526c || this.f9527d.getFinalState() == Z.d.b.GONE) {
                    Z.d.b finalState = this.f9527d.getFinalState();
                    View view = this.f9525b;
                    kotlin.jvm.internal.t.e(view, "viewToAnimate");
                    finalState.b(view, this.f9524a);
                }
                this.f9528e.getAnimatorInfo().getOperation().e(this.f9528e);
                if (FragmentManager.P0(2)) {
                    Log.v("FragmentManager", "Animator from operation " + this.f9527d + " has ended.");
                }
            }
        }

        public c(b bVar) {
            kotlin.jvm.internal.t.f(bVar, "animatorInfo");
            this.animatorInfo = bVar;
        }

        @Override // androidx.fragment.app.Z.b
        /* JADX INFO: renamed from: b */
        public boolean getIsSeekingSupported() {
            return true;
        }

        @Override // androidx.fragment.app.Z.b
        public void c(ViewGroup container) {
            kotlin.jvm.internal.t.f(container, "container");
            AnimatorSet animatorSet = this.animator;
            if (animatorSet == null) {
                this.animatorInfo.getOperation().e(this);
                return;
            }
            Z.d operation = this.animatorInfo.getOperation();
            if (operation.getIsSeeking()) {
                e.f9530a.a(animatorSet);
            } else {
                animatorSet.end();
            }
            if (FragmentManager.P0(2)) {
                StringBuilder sb = new StringBuilder();
                sb.append("Animator from operation ");
                sb.append(operation);
                sb.append(" has been canceled");
                sb.append(operation.getIsSeeking() ? " with seeking." : ".");
                sb.append(' ');
                Log.v("FragmentManager", sb.toString());
            }
        }

        @Override // androidx.fragment.app.Z.b
        public void d(ViewGroup container) {
            kotlin.jvm.internal.t.f(container, "container");
            Z.d operation = this.animatorInfo.getOperation();
            AnimatorSet animatorSet = this.animator;
            if (animatorSet == null) {
                this.animatorInfo.getOperation().e(this);
                return;
            }
            animatorSet.start();
            if (FragmentManager.P0(2)) {
                Log.v("FragmentManager", "Animator from operation " + operation + " has started.");
            }
        }

        @Override // androidx.fragment.app.Z.b
        public void e(C0769b backEvent, ViewGroup container) {
            kotlin.jvm.internal.t.f(backEvent, "backEvent");
            kotlin.jvm.internal.t.f(container, "container");
            Z.d operation = this.animatorInfo.getOperation();
            AnimatorSet animatorSet = this.animator;
            if (animatorSet == null) {
                this.animatorInfo.getOperation().e(this);
                return;
            }
            if (Build.VERSION.SDK_INT < 34 || !operation.getFragment().mTransitioning) {
                return;
            }
            if (FragmentManager.P0(2)) {
                Log.v("FragmentManager", "Adding BackProgressCallbacks for Animators to operation " + operation);
            }
            long jA = d.f9529a.a(animatorSet);
            long progress = (long) (backEvent.getProgress() * jA);
            if (progress == 0) {
                progress = 1;
            }
            if (progress == jA) {
                progress = jA - 1;
            }
            if (FragmentManager.P0(2)) {
                Log.v("FragmentManager", "Setting currentPlayTime to " + progress + " for Animator " + animatorSet + " on operation " + operation);
            }
            e.f9530a.b(animatorSet, progress);
        }

        @Override // androidx.fragment.app.Z.b
        public void f(ViewGroup container) {
            c cVar;
            kotlin.jvm.internal.t.f(container, "container");
            if (this.animatorInfo.b()) {
                return;
            }
            Context context = container.getContext();
            b bVar = this.animatorInfo;
            kotlin.jvm.internal.t.e(context, "context");
            C0849v.a aVarC = bVar.c(context);
            this.animator = aVarC != null ? aVarC.f9613b : null;
            Z.d operation = this.animatorInfo.getOperation();
            Fragment fragment = operation.getFragment();
            boolean z4 = operation.getFinalState() == Z.d.b.GONE;
            View view = fragment.mView;
            container.startViewTransition(view);
            AnimatorSet animatorSet = this.animator;
            if (animatorSet != null) {
                cVar = this;
                animatorSet.addListener(new a(container, view, z4, operation, cVar));
            } else {
                cVar = this;
            }
            AnimatorSet animatorSet2 = cVar.animator;
            if (animatorSet2 != null) {
                animatorSet2.setTarget(view);
            }
        }

        /* JADX INFO: renamed from: h, reason: from getter */
        public final b getAnimatorInfo() {
            return this.animatorInfo;
        }
    }

    /* JADX INFO: renamed from: androidx.fragment.app.f$d */
    /* JADX INFO: compiled from: DefaultSpecialEffectsController.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Landroidx/fragment/app/f$d;", "", "<init>", "()V", "Landroid/animation/AnimatorSet;", "animatorSet", "", "a", "(Landroid/animation/AnimatorSet;)J", "fragment_release"}, k = 1, mv = {1, p123z0.e.BYTES_FIELD_NUMBER, 0}, xi = 48)
    public static final class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final d f9529a = new d();

        private d() {
        }

        public final long a(AnimatorSet animatorSet) {
            kotlin.jvm.internal.t.f(animatorSet, "animatorSet");
            return animatorSet.getTotalDuration();
        }
    }

    /* JADX INFO: renamed from: androidx.fragment.app.f$e */
    /* JADX INFO: compiled from: DefaultSpecialEffectsController.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0004\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\bJ\u001f\u0010\u000b\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\tH\u0007¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"Landroidx/fragment/app/f$e;", "", "<init>", "()V", "Landroid/animation/AnimatorSet;", "animatorSet", "Lza/G;", "a", "(Landroid/animation/AnimatorSet;)V", "", "time", "b", "(Landroid/animation/AnimatorSet;J)V", "fragment_release"}, k = 1, mv = {1, p123z0.e.BYTES_FIELD_NUMBER, 0}, xi = 48)
    public static final class e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final e f9530a = new e();

        private e() {
        }

        public final void a(AnimatorSet animatorSet) {
            kotlin.jvm.internal.t.f(animatorSet, "animatorSet");
            animatorSet.reverse();
        }

        public final void b(AnimatorSet animatorSet, long time) {
            kotlin.jvm.internal.t.f(animatorSet, "animatorSet");
            animatorSet.setCurrentPlayTime(time);
        }
    }

    /* JADX INFO: renamed from: androidx.fragment.app.f$f, reason: collision with other inner class name */
    /* JADX INFO: compiled from: DefaultSpecialEffectsController.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0010\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\u0006\u0010\bR\u0011\u0010\f\u001a\u00020\t8F¢\u0006\u0006\u001a\u0004\b\n\u0010\u000b¨\u0006\r"}, d2 = {"Landroidx/fragment/app/f$f;", "", "Landroidx/fragment/app/Z$d;", "operation", "<init>", "(Landroidx/fragment/app/Z$d;)V", "a", "Landroidx/fragment/app/Z$d;", "()Landroidx/fragment/app/Z$d;", "", "b", "()Z", "isVisibilityUnchanged", "fragment_release"}, k = 1, mv = {1, p123z0.e.BYTES_FIELD_NUMBER, 0}, xi = 48)
    public static class C0103f {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
        private final Z.d operation;

        public C0103f(Z.d dVar) {
            kotlin.jvm.internal.t.f(dVar, "operation");
            this.operation = dVar;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final Z.d getOperation() {
            return this.operation;
        }

        public final boolean b() {
            View view = this.operation.getFragment().mView;
            Z.d.b bVarA = view != null ? Z.d.b.INSTANCE.a(view) : null;
            Z.d.b finalState = this.operation.getFinalState();
            if (bVarA == finalState) {
                return true;
            }
            Z.d.b bVar = Z.d.b.VISIBLE;
            return (bVarA == bVar || finalState == bVar) ? false : true;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: androidx.fragment.app.f$g */
    /* JADX INFO: compiled from: DefaultSpecialEffectsController.kt */
    @Metadata(d1 = {"\u0000t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b'\n\u0002\u0018\u0002\n\u0002\b\u0015\b\u0002\u0018\u00002\u00020\u0001Bß\u0001\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\t\u001a\u00020\b\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\u0016\u0010\u000f\u001a\u0012\u0012\u0004\u0012\u00020\r0\fj\b\u0012\u0004\u0012\u00020\r`\u000e\u0012\u0016\u0010\u0010\u001a\u0012\u0012\u0004\u0012\u00020\r0\fj\b\u0012\u0004\u0012\u00020\r`\u000e\u0012\u0012\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u00120\u0011\u0012\u0016\u0010\u0014\u001a\u0012\u0012\u0004\u0012\u00020\u00120\fj\b\u0012\u0004\u0012\u00020\u0012`\u000e\u0012\u0016\u0010\u0015\u001a\u0012\u0012\u0004\u0012\u00020\u00120\fj\b\u0012\u0004\u0012\u00020\u0012`\u000e\u0012\u0012\u0010\u0016\u001a\u000e\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\r0\u0011\u0012\u0012\u0010\u0017\u001a\u000e\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\r0\u0011\u0012\u0006\u0010\u0019\u001a\u00020\u0018¢\u0006\u0004\b\u001a\u0010\u001bJG\u0010\u001f\u001a\u001e\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\r0\fj\b\u0012\u0004\u0012\u00020\r`\u000e\u0012\u0004\u0012\u00020\n0\u001e2\u0006\u0010\u001d\u001a\u00020\u001c2\b\u0010\u0007\u001a\u0004\u0018\u00010\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0002¢\u0006\u0004\b\u001f\u0010 J=\u0010%\u001a\u00020#2\u0016\u0010!\u001a\u0012\u0012\u0004\u0012\u00020\r0\fj\b\u0012\u0004\u0012\u00020\r`\u000e2\u0006\u0010\u001d\u001a\u00020\u001c2\f\u0010$\u001a\b\u0012\u0004\u0012\u00020#0\"H\u0002¢\u0006\u0004\b%\u0010&J/\u0010)\u001a\u00020#2\u0016\u0010'\u001a\u0012\u0012\u0004\u0012\u00020\r0\fj\b\u0012\u0004\u0012\u00020\r`\u000e2\u0006\u0010(\u001a\u00020\rH\u0002¢\u0006\u0004\b)\u0010*J\u0017\u0010+\u001a\u00020#2\u0006\u0010\u001d\u001a\u00020\u001cH\u0016¢\u0006\u0004\b+\u0010,J\u001f\u0010/\u001a\u00020#2\u0006\u0010.\u001a\u00020-2\u0006\u0010\u001d\u001a\u00020\u001cH\u0016¢\u0006\u0004\b/\u00100J\u0017\u00101\u001a\u00020#2\u0006\u0010\u001d\u001a\u00020\u001cH\u0016¢\u0006\u0004\b1\u0010,J\u0017\u00102\u001a\u00020#2\u0006\u0010\u001d\u001a\u00020\u001cH\u0016¢\u0006\u0004\b2\u0010,R\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b1\u00103\u001a\u0004\b4\u00105R\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b/\u00106\u001a\u0004\b7\u00108R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b+\u00106\u001a\u0004\b9\u00108R\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b:\u0010;\u001a\u0004\b<\u0010=R\u0019\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0006¢\u0006\f\n\u0004\b>\u0010?\u001a\u0004\b@\u0010AR'\u0010\u000f\u001a\u0012\u0012\u0004\u0012\u00020\r0\fj\b\u0012\u0004\u0012\u00020\r`\u000e8\u0006¢\u0006\f\n\u0004\bB\u0010C\u001a\u0004\bD\u0010ER'\u0010\u0010\u001a\u0012\u0012\u0004\u0012\u00020\r0\fj\b\u0012\u0004\u0012\u00020\r`\u000e8\u0006¢\u0006\f\n\u0004\bF\u0010C\u001a\u0004\bG\u0010ER#\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\bH\u0010I\u001a\u0004\bJ\u0010KR'\u0010\u0014\u001a\u0012\u0012\u0004\u0012\u00020\u00120\fj\b\u0012\u0004\u0012\u00020\u0012`\u000e8\u0006¢\u0006\f\n\u0004\bL\u0010C\u001a\u0004\bM\u0010ER'\u0010\u0015\u001a\u0012\u0012\u0004\u0012\u00020\u00120\fj\b\u0012\u0004\u0012\u00020\u0012`\u000e8\u0006¢\u0006\f\n\u0004\bN\u0010C\u001a\u0004\bO\u0010ER#\u0010\u0016\u001a\u000e\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\r0\u00118\u0006¢\u0006\f\n\u0004\b)\u0010I\u001a\u0004\bP\u0010KR#\u0010\u0017\u001a\u000e\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\r0\u00118\u0006¢\u0006\f\n\u0004\b\u001f\u0010I\u001a\u0004\bQ\u0010KR\u0017\u0010\u0019\u001a\u00020\u00188\u0006¢\u0006\f\n\u0004\bR\u0010S\u001a\u0004\b\u0019\u0010TR\u001d\u0010\\\u001a\u00020U8\u0006¢\u0006\u0012\n\u0004\bV\u0010W\u0012\u0004\bZ\u0010[\u001a\u0004\bX\u0010YR$\u0010a\u001a\u0004\u0018\u00010\n8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b]\u0010?\u001a\u0004\b^\u0010A\"\u0004\b_\u0010`R\"\u0010e\u001a\u00020\u00188\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b^\u0010S\u001a\u0004\bb\u0010T\"\u0004\bc\u0010dR\u0014\u0010g\u001a\u00020\u00188VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bf\u0010TR\u0011\u0010i\u001a\u00020\u00188F¢\u0006\u0006\u001a\u0004\bh\u0010T¨\u0006j"}, d2 = {"Landroidx/fragment/app/f$g;", "Landroidx/fragment/app/Z$b;", "", "Landroidx/fragment/app/f$h;", "transitionInfos", "Landroidx/fragment/app/Z$d;", "firstOut", "lastIn", "Landroidx/fragment/app/U;", "transitionImpl", "", "sharedElementTransition", "Ljava/util/ArrayList;", "Landroid/view/View;", "Lkotlin/collections/ArrayList;", "sharedElementFirstOutViews", "sharedElementLastInViews", "LS/a;", "", "sharedElementNameMapping", "enteringNames", "exitingNames", "firstOutViews", "lastInViews", "", "isPop", "<init>", "(Ljava/util/List;Landroidx/fragment/app/Z$d;Landroidx/fragment/app/Z$d;Landroidx/fragment/app/U;Ljava/lang/Object;Ljava/util/ArrayList;Ljava/util/ArrayList;LS/a;Ljava/util/ArrayList;Ljava/util/ArrayList;LS/a;LS/a;Z)V", "Landroid/view/ViewGroup;", "container", "Lza/q;", "o", "(Landroid/view/ViewGroup;Landroidx/fragment/app/Z$d;Landroidx/fragment/app/Z$d;)Lza/q;", "enteringViews", "Lkotlin/Function0;", "Lza/G;", "executeTransition", "B", "(Ljava/util/ArrayList;Landroid/view/ViewGroup;LKa/a;)V", "transitioningViews", "view", "n", "(Ljava/util/ArrayList;Landroid/view/View;)V", "f", "(Landroid/view/ViewGroup;)V", "Landroidx/activity/b;", "backEvent", "e", "(Landroidx/activity/b;Landroid/view/ViewGroup;)V", "d", "c", "Ljava/util/List;", "w", "()Ljava/util/List;", "Landroidx/fragment/app/Z$d;", "t", "()Landroidx/fragment/app/Z$d;", "u", "g", "Landroidx/fragment/app/U;", "v", "()Landroidx/fragment/app/U;", "h", "Ljava/lang/Object;", "getSharedElementTransition", "()Ljava/lang/Object;", "i", "Ljava/util/ArrayList;", "getSharedElementFirstOutViews", "()Ljava/util/ArrayList;", "j", "getSharedElementLastInViews", "k", "LS/a;", "getSharedElementNameMapping", "()LS/a;", "l", "getEnteringNames", "m", "getExitingNames", "getFirstOutViews", "getLastInViews", "p", "Z", "()Z", "Lj0/e;", "q", "Lj0/e;", "getTransitionSignal", "()Lj0/e;", "getTransitionSignal$annotations", "()V", "transitionSignal", "r", "s", "C", "(Ljava/lang/Object;)V", "controller", "getNoControllerReturned", "D", "(Z)V", "noControllerReturned", "b", "isSeekingSupported", "x", "transitioning", "fragment_release"}, k = 1, mv = {1, p123z0.e.BYTES_FIELD_NUMBER, 0}, xi = 48)
    static final class g extends Z.b {

        /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
        private final List<h> transitionInfos;

        /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
        private final Z.d firstOut;

        /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
        private final Z.d lastIn;

        /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
        private final U transitionImpl;

        /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
        private final Object sharedElementTransition;

        /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
        private final ArrayList<View> sharedElementFirstOutViews;

        /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata */
        private final ArrayList<View> sharedElementLastInViews;

        /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
        private final S.a<String, String> sharedElementNameMapping;

        /* JADX INFO: renamed from: l, reason: collision with root package name and from kotlin metadata */
        private final ArrayList<String> enteringNames;

        /* JADX INFO: renamed from: m, reason: collision with root package name and from kotlin metadata */
        private final ArrayList<String> exitingNames;

        /* JADX INFO: renamed from: n, reason: collision with root package name and from kotlin metadata */
        private final S.a<String, View> firstOutViews;

        /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
        private final S.a<String, View> lastInViews;

        /* JADX INFO: renamed from: p, reason: collision with root package name and from kotlin metadata */
        private final boolean isPop;

        /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
        private final p047j0.e transitionSignal;

        /* JADX INFO: renamed from: r, reason: collision with root package name and from kotlin metadata */
        private Object controller;

        /* JADX INFO: renamed from: s, reason: collision with root package name and from kotlin metadata */
        private boolean noControllerReturned;

        /* JADX INFO: renamed from: androidx.fragment.app.f$g$a */
        /* JADX INFO: compiled from: DefaultSpecialEffectsController.kt */
        @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lza/G;", "a", "()V"}, k = 3, mv = {1, p123z0.e.BYTES_FIELD_NUMBER, 0})
        static final class a extends kotlin.jvm.internal.v implements Ka.a<za.G> {

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ ViewGroup f9549b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ Object f9550c;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(ViewGroup viewGroup, Object obj) {
                super(0);
                this.f9549b = viewGroup;
                this.f9550c = obj;
            }

            public final void a() {
                g.this.getTransitionImpl().e(this.f9549b, this.f9550c);
            }

            public /* bridge */ /* synthetic */ Object invoke() {
                a();
                return za.G.a;
            }
        }

        /* JADX INFO: renamed from: androidx.fragment.app.f$g$b */
        /* JADX INFO: compiled from: DefaultSpecialEffectsController.kt */
        @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lza/G;", "a", "()V"}, k = 3, mv = {1, p123z0.e.BYTES_FIELD_NUMBER, 0})
        static final class b extends kotlin.jvm.internal.v implements Ka.a<za.G> {

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ ViewGroup f9552b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ Object f9553c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            final /* synthetic */ kotlin.jvm.internal.N<Ka.a<za.G>> f9554d;

            /* JADX INFO: renamed from: androidx.fragment.app.f$g$b$a */
            /* JADX INFO: compiled from: DefaultSpecialEffectsController.kt */
            @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lza/G;", "c", "()V"}, k = 3, mv = {1, p123z0.e.BYTES_FIELD_NUMBER, 0})
            static final class a extends kotlin.jvm.internal.v implements Ka.a<za.G> {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                final /* synthetic */ g f9555a;

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                final /* synthetic */ Object f9556b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                final /* synthetic */ ViewGroup f9557c;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                a(g gVar, Object obj, ViewGroup viewGroup) {
                    super(0);
                    this.f9555a = gVar;
                    this.f9556b = obj;
                    this.f9557c = viewGroup;
                }

                /* JADX INFO: Access modifiers changed from: private */
                public static final void d(g gVar, ViewGroup viewGroup) {
                    kotlin.jvm.internal.t.f(gVar, "this$0");
                    kotlin.jvm.internal.t.f(viewGroup, "$container");
                    Iterator<T> it = gVar.w().iterator();
                    while (it.hasNext()) {
                        Z.d operation = ((h) it.next()).getOperation();
                        View view = operation.getFragment().getView();
                        if (view != null) {
                            operation.getFinalState().b(view, viewGroup);
                        }
                    }
                }

                /* JADX INFO: Access modifiers changed from: private */
                public static final void e(g gVar) {
                    kotlin.jvm.internal.t.f(gVar, "this$0");
                    if (FragmentManager.P0(2)) {
                        Log.v("FragmentManager", "Transition for all operations has completed");
                    }
                    Iterator<T> it = gVar.w().iterator();
                    while (it.hasNext()) {
                        ((h) it.next()).getOperation().e(gVar);
                    }
                }

                public final void c() {
                    List<h> listW = this.f9555a.w();
                    if (listW == null || !listW.isEmpty()) {
                        Iterator<T> it = listW.iterator();
                        while (it.hasNext()) {
                            if (!((h) it.next()).getOperation().getIsSeeking()) {
                                if (FragmentManager.P0(2)) {
                                    Log.v("FragmentManager", "Completing animating immediately");
                                }
                                p047j0.e eVar = new p047j0.e();
                                U transitionImpl = this.f9555a.getTransitionImpl();
                                Fragment fragment = this.f9555a.w().get(0).getOperation().getFragment();
                                Object obj = this.f9556b;
                                final g gVar = this.f9555a;
                                transitionImpl.w(fragment, obj, eVar, new Runnable() { // from class: androidx.fragment.app.n
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        C0834f.g.b.a.e(gVar);
                                    }
                                });
                                eVar.a();
                                return;
                            }
                        }
                    }
                    if (FragmentManager.P0(2)) {
                        Log.v("FragmentManager", "Animating to start");
                    }
                    U transitionImpl2 = this.f9555a.getTransitionImpl();
                    Object controller = this.f9555a.getController();
                    kotlin.jvm.internal.t.c(controller);
                    final g gVar2 = this.f9555a;
                    final ViewGroup viewGroup = this.f9557c;
                    transitionImpl2.d(controller, new Runnable() { // from class: androidx.fragment.app.m
                        @Override // java.lang.Runnable
                        public final void run() {
                            C0834f.g.b.a.d(gVar2, viewGroup);
                        }
                    });
                }

                public /* bridge */ /* synthetic */ Object invoke() {
                    c();
                    return za.G.a;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            b(ViewGroup viewGroup, Object obj, kotlin.jvm.internal.N<Ka.a<za.G>> n5) {
                super(0);
                this.f9552b = viewGroup;
                this.f9553c = obj;
                this.f9554d = n5;
            }

            public final void a() {
                if (FragmentManager.P0(2)) {
                    Log.v("FragmentManager", "Attempting to create TransitionSeekController");
                }
                g gVar = g.this;
                gVar.C(gVar.getTransitionImpl().j(this.f9552b, this.f9553c));
                if (g.this.getController() == null) {
                    if (FragmentManager.P0(2)) {
                        Log.v("FragmentManager", "TransitionSeekController was not created.");
                    }
                    g.this.D(true);
                    return;
                }
                this.f9554d.a = new a(g.this, this.f9553c, this.f9552b);
                if (FragmentManager.P0(2)) {
                    Log.v("FragmentManager", "Started executing operations from " + g.this.getFirstOut() + " to " + g.this.getLastIn());
                }
            }

            public /* bridge */ /* synthetic */ Object invoke() {
                a();
                return za.G.a;
            }
        }

        public g(List<h> list, Z.d dVar, Z.d dVar2, U u4, Object obj, ArrayList<View> arrayList, ArrayList<View> arrayList2, S.a<String, String> aVar, ArrayList<String> arrayList3, ArrayList<String> arrayList4, S.a<String, View> aVar2, S.a<String, View> aVar3, boolean z4) {
            kotlin.jvm.internal.t.f(list, "transitionInfos");
            kotlin.jvm.internal.t.f(u4, "transitionImpl");
            kotlin.jvm.internal.t.f(arrayList, "sharedElementFirstOutViews");
            kotlin.jvm.internal.t.f(arrayList2, "sharedElementLastInViews");
            kotlin.jvm.internal.t.f(aVar, "sharedElementNameMapping");
            kotlin.jvm.internal.t.f(arrayList3, "enteringNames");
            kotlin.jvm.internal.t.f(arrayList4, "exitingNames");
            kotlin.jvm.internal.t.f(aVar2, "firstOutViews");
            kotlin.jvm.internal.t.f(aVar3, "lastInViews");
            this.transitionInfos = list;
            this.firstOut = dVar;
            this.lastIn = dVar2;
            this.transitionImpl = u4;
            this.sharedElementTransition = obj;
            this.sharedElementFirstOutViews = arrayList;
            this.sharedElementLastInViews = arrayList2;
            this.sharedElementNameMapping = aVar;
            this.enteringNames = arrayList3;
            this.exitingNames = arrayList4;
            this.firstOutViews = aVar2;
            this.lastInViews = aVar3;
            this.isPop = z4;
            this.transitionSignal = new p047j0.e();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void A(Z.d dVar, g gVar) {
            kotlin.jvm.internal.t.f(dVar, "$operation");
            kotlin.jvm.internal.t.f(gVar, "this$0");
            if (FragmentManager.P0(2)) {
                Log.v("FragmentManager", "Transition for operation " + dVar + " has completed");
            }
            dVar.e(gVar);
        }

        private final void B(ArrayList<View> enteringViews, ViewGroup container, Ka.a<za.G> executeTransition) {
            S.e(enteringViews, 4);
            ArrayList<String> arrayListQ = this.transitionImpl.q(this.sharedElementLastInViews);
            if (FragmentManager.P0(2)) {
                Log.v("FragmentManager", ">>>>> Beginning transition <<<<<");
                Log.v("FragmentManager", ">>>>> SharedElementFirstOutViews <<<<<");
                for (View view : this.sharedElementFirstOutViews) {
                    kotlin.jvm.internal.t.e(view, "sharedElementFirstOutViews");
                    View view2 = view;
                    Log.v("FragmentManager", "View: " + view2 + " Name: " + Ta.Q.G(view2));
                }
                Log.v("FragmentManager", ">>>>> SharedElementLastInViews <<<<<");
                for (View view3 : this.sharedElementLastInViews) {
                    kotlin.jvm.internal.t.e(view3, "sharedElementLastInViews");
                    View view4 = view3;
                    Log.v("FragmentManager", "View: " + view4 + " Name: " + Ta.Q.G(view4));
                }
            }
            executeTransition.invoke();
            this.transitionImpl.y(container, this.sharedElementFirstOutViews, this.sharedElementLastInViews, arrayListQ, this.sharedElementNameMapping);
            S.e(enteringViews, 0);
            this.transitionImpl.A(this.sharedElementTransition, this.sharedElementFirstOutViews, this.sharedElementLastInViews);
        }

        private final void n(ArrayList<View> transitioningViews, View view) {
            if (!(view instanceof ViewGroup)) {
                if (transitioningViews.contains(view)) {
                    return;
                }
                transitioningViews.add(view);
                return;
            }
            ViewGroup viewGroup = (ViewGroup) view;
            if (Ta.V.a(viewGroup)) {
                if (transitioningViews.contains(view)) {
                    return;
                }
                transitioningViews.add(view);
                return;
            }
            int childCount = viewGroup.getChildCount();
            for (int i5 = 0; i5 < childCount; i5++) {
                View childAt = viewGroup.getChildAt(i5);
                if (childAt.getVisibility() == 0) {
                    kotlin.jvm.internal.t.e(childAt, "child");
                    n(transitioningViews, childAt);
                }
            }
        }

        private final za.q<ArrayList<View>, Object> o(ViewGroup container, final Z.d lastIn, final Z.d firstOut) {
            lastIn = lastIn;
            View view = new View(container.getContext());
            final Rect rect = new Rect();
            Iterator<h> it = this.transitionInfos.iterator();
            boolean z4 = false;
            View view2 = null;
            while (it.hasNext()) {
                if (it.next().g() && firstOut != null && lastIn != null && !this.sharedElementNameMapping.isEmpty() && this.sharedElementTransition != null) {
                    S.a(lastIn.getFragment(), firstOut.getFragment(), this.isPop, this.firstOutViews, true);
                    Ta.J.a(container, new Runnable() { // from class: androidx.fragment.app.j
                        @Override // java.lang.Runnable
                        public final void run() {
                            C0834f.g.p(lastIn, firstOut, this);
                        }
                    });
                    this.sharedElementFirstOutViews.addAll(this.firstOutViews.values());
                    if (!this.exitingNames.isEmpty()) {
                        String str = this.exitingNames.get(0);
                        kotlin.jvm.internal.t.e(str, "exitingNames[0]");
                        view2 = this.firstOutViews.get(str);
                        this.transitionImpl.v(this.sharedElementTransition, view2);
                    }
                    this.sharedElementLastInViews.addAll(this.lastInViews.values());
                    if (!this.enteringNames.isEmpty()) {
                        String str2 = this.enteringNames.get(0);
                        kotlin.jvm.internal.t.e(str2, "enteringNames[0]");
                        final View view3 = this.lastInViews.get(str2);
                        if (view3 != null) {
                            final U u4 = this.transitionImpl;
                            Ta.J.a(container, new Runnable() { // from class: androidx.fragment.app.k
                                @Override // java.lang.Runnable
                                public final void run() {
                                    C0834f.g.q(u4, view3, rect);
                                }
                            });
                            z4 = true;
                        }
                    }
                    this.transitionImpl.z(this.sharedElementTransition, view, this.sharedElementFirstOutViews);
                    U u5 = this.transitionImpl;
                    Object obj = this.sharedElementTransition;
                    u5.s(obj, null, null, null, null, obj, this.sharedElementLastInViews);
                }
            }
            ArrayList arrayList = new ArrayList();
            Iterator<h> it2 = this.transitionInfos.iterator();
            Object objP = null;
            Object objP2 = null;
            while (it2.hasNext()) {
                h next = it2.next();
                Z.d operation = next.getOperation();
                z4 = z4;
                Object objH = this.transitionImpl.h(next.getTransition());
                if (objH != null) {
                    final ArrayList<View> arrayList2 = new ArrayList<>();
                    Iterator<h> it3 = it2;
                    View view4 = operation.getFragment().mView;
                    kotlin.jvm.internal.t.e(view4, "operation.fragment.mView");
                    n(arrayList2, view4);
                    if (this.sharedElementTransition != null && (operation == firstOut || operation == lastIn)) {
                        if (operation == firstOut) {
                            arrayList2.removeAll(kotlin.collections.q.g1(this.sharedElementFirstOutViews));
                        } else {
                            arrayList2.removeAll(kotlin.collections.q.g1(this.sharedElementLastInViews));
                        }
                    }
                    if (arrayList2.isEmpty()) {
                        this.transitionImpl.a(objH, view);
                    } else {
                        this.transitionImpl.b(objH, arrayList2);
                        this.transitionImpl.s(objH, objH, arrayList2, null, null, null, null);
                        if (operation.getFinalState() == Z.d.b.GONE) {
                            operation.q(false);
                            ArrayList<View> arrayList3 = new ArrayList<>(arrayList2);
                            arrayList3.remove(operation.getFragment().mView);
                            this.transitionImpl.r(objH, operation.getFragment().mView, arrayList3);
                            Ta.J.a(container, new Runnable() { // from class: androidx.fragment.app.l
                                @Override // java.lang.Runnable
                                public final void run() {
                                    C0834f.g.r(arrayList2);
                                }
                            });
                        }
                    }
                    if (operation.getFinalState() == Z.d.b.VISIBLE) {
                        arrayList.addAll(arrayList2);
                        if (z4) {
                            this.transitionImpl.u(objH, rect);
                        }
                        if (FragmentManager.P0(2)) {
                            Log.v("FragmentManager", "Entering Transition: " + objH);
                            Log.v("FragmentManager", ">>>>> EnteringViews <<<<<");
                            for (View view5 : arrayList2) {
                                kotlin.jvm.internal.t.e(view5, "transitioningViews");
                                Log.v("FragmentManager", "View: " + view5);
                            }
                        }
                    } else {
                        this.transitionImpl.v(objH, view2);
                        if (FragmentManager.P0(2)) {
                            Log.v("FragmentManager", "Exiting Transition: " + objH);
                            Log.v("FragmentManager", ">>>>> ExitingViews <<<<<");
                            for (View view6 : arrayList2) {
                                kotlin.jvm.internal.t.e(view6, "transitioningViews");
                                Log.v("FragmentManager", "View: " + view6);
                            }
                        }
                    }
                    if (next.getIsOverlapAllowed()) {
                        objP = this.transitionImpl.p(objP, objH, null);
                    } else {
                        objP2 = this.transitionImpl.p(objP2, objH, null);
                    }
                    it2 = it3;
                }
            }
            Object objO = this.transitionImpl.o(objP, objP2, this.sharedElementTransition);
            if (FragmentManager.P0(2)) {
                Log.v("FragmentManager", "Final merged transition: " + objO + " for container " + container);
            }
            return new za.q<>(arrayList, objO);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void p(Z.d dVar, Z.d dVar2, g gVar) {
            kotlin.jvm.internal.t.f(gVar, "this$0");
            S.a(dVar.getFragment(), dVar2.getFragment(), gVar.isPop, gVar.lastInViews, false);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void q(U u4, View view, Rect rect) {
            kotlin.jvm.internal.t.f(u4, "$impl");
            kotlin.jvm.internal.t.f(rect, "$lastInEpicenterRect");
            u4.k(view, rect);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void r(ArrayList arrayList) {
            kotlin.jvm.internal.t.f(arrayList, "$transitioningViews");
            S.e(arrayList, 4);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void y(Z.d dVar, g gVar) {
            kotlin.jvm.internal.t.f(dVar, "$operation");
            kotlin.jvm.internal.t.f(gVar, "this$0");
            if (FragmentManager.P0(2)) {
                Log.v("FragmentManager", "Transition for operation " + dVar + " has completed");
            }
            dVar.e(gVar);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void z(kotlin.jvm.internal.N n5) {
            kotlin.jvm.internal.t.f(n5, "$seekCancelLambda");
            Ka.a aVar = (Ka.a) n5.a;
            if (aVar != null) {
                aVar.invoke();
            }
        }

        public final void C(Object obj) {
            this.controller = obj;
        }

        public final void D(boolean z4) {
            this.noControllerReturned = z4;
        }

        @Override // androidx.fragment.app.Z.b
        /* JADX INFO: renamed from: b */
        public boolean getIsSeekingSupported() {
            if (!this.transitionImpl.m()) {
                return false;
            }
            List<h> list = this.transitionInfos;
            if (list == null || !list.isEmpty()) {
                for (h hVar : list) {
                    if (Build.VERSION.SDK_INT < 34 || hVar.getTransition() == null || !this.transitionImpl.n(hVar.getTransition())) {
                        return false;
                    }
                }
            }
            Object obj = this.sharedElementTransition;
            return obj == null || this.transitionImpl.n(obj);
        }

        @Override // androidx.fragment.app.Z.b
        public void c(ViewGroup container) {
            kotlin.jvm.internal.t.f(container, "container");
            this.transitionSignal.a();
        }

        @Override // androidx.fragment.app.Z.b
        public void d(ViewGroup container) {
            kotlin.jvm.internal.t.f(container, "container");
            if (!container.isLaidOut() || this.noControllerReturned) {
                for (h hVar : this.transitionInfos) {
                    Z.d operation = hVar.getOperation();
                    if (FragmentManager.P0(2)) {
                        if (this.noControllerReturned) {
                            Log.v("FragmentManager", "SpecialEffectsController: TransitionSeekController was not created. Completing operation " + operation);
                        } else {
                            Log.v("FragmentManager", "SpecialEffectsController: Container " + container + " has not been laid out. Completing operation " + operation);
                        }
                    }
                    hVar.getOperation().e(this);
                }
                this.noControllerReturned = false;
                return;
            }
            Object obj = this.controller;
            if (obj != null) {
                U u4 = this.transitionImpl;
                kotlin.jvm.internal.t.c(obj);
                u4.c(obj);
                if (FragmentManager.P0(2)) {
                    Log.v("FragmentManager", "Ending execution of operations from " + this.firstOut + " to " + this.lastIn);
                    return;
                }
                return;
            }
            za.q<ArrayList<View>, Object> qVarO = o(container, this.lastIn, this.firstOut);
            ArrayList<View> arrayList = (ArrayList) qVarO.a();
            Object objB = qVarO.b();
            List<h> list = this.transitionInfos;
            ArrayList<Z.d> arrayList2 = new ArrayList(kotlin.collections.q.v(list, 10));
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                arrayList2.add(((h) it.next()).getOperation());
            }
            for (final Z.d dVar : arrayList2) {
                this.transitionImpl.w(dVar.getFragment(), objB, this.transitionSignal, new Runnable() { // from class: androidx.fragment.app.i
                    @Override // java.lang.Runnable
                    public final void run() {
                        C0834f.g.y(dVar, this);
                    }
                });
            }
            B(arrayList, container, new a(container, objB));
            if (FragmentManager.P0(2)) {
                Log.v("FragmentManager", "Completed executing operations from " + this.firstOut + " to " + this.lastIn);
            }
        }

        @Override // androidx.fragment.app.Z.b
        public void e(C0769b backEvent, ViewGroup container) {
            kotlin.jvm.internal.t.f(backEvent, "backEvent");
            kotlin.jvm.internal.t.f(container, "container");
            Object obj = this.controller;
            if (obj != null) {
                this.transitionImpl.t(obj, backEvent.getProgress());
            }
        }

        @Override // androidx.fragment.app.Z.b
        public void f(ViewGroup container) {
            kotlin.jvm.internal.t.f(container, "container");
            if (!container.isLaidOut()) {
                Iterator<T> it = this.transitionInfos.iterator();
                while (it.hasNext()) {
                    Z.d operation = ((h) it.next()).getOperation();
                    if (FragmentManager.P0(2)) {
                        Log.v("FragmentManager", "SpecialEffectsController: Container " + container + " has not been laid out. Skipping onStart for operation " + operation);
                    }
                }
                return;
            }
            if (x() && this.sharedElementTransition != null && !getIsSeekingSupported()) {
                Log.i("FragmentManager", "Ignoring shared elements transition " + this.sharedElementTransition + " between " + this.firstOut + " and " + this.lastIn + " as neither fragment has set a Transition. In order to run a SharedElementTransition, you must also set either an enter or exit transition on a fragment involved in the transaction. The sharedElementTransition will run after the back gesture has been committed.");
            }
            if (getIsSeekingSupported() && x()) {
                final kotlin.jvm.internal.N n5 = new kotlin.jvm.internal.N();
                za.q<ArrayList<View>, Object> qVarO = o(container, this.lastIn, this.firstOut);
                ArrayList<View> arrayList = (ArrayList) qVarO.a();
                Object objB = qVarO.b();
                List<h> list = this.transitionInfos;
                ArrayList<Z.d> arrayList2 = new ArrayList(kotlin.collections.q.v(list, 10));
                Iterator<T> it2 = list.iterator();
                while (it2.hasNext()) {
                    arrayList2.add(((h) it2.next()).getOperation());
                }
                for (final Z.d dVar : arrayList2) {
                    this.transitionImpl.x(dVar.getFragment(), objB, this.transitionSignal, new Runnable() { // from class: androidx.fragment.app.g
                        @Override // java.lang.Runnable
                        public final void run() {
                            C0834f.g.z(n5);
                        }
                    }, new Runnable() { // from class: androidx.fragment.app.h
                        @Override // java.lang.Runnable
                        public final void run() {
                            C0834f.g.A(dVar, this);
                        }
                    });
                }
                B(arrayList, container, new b(container, objB, n5));
            }
        }

        /* JADX INFO: renamed from: s, reason: from getter */
        public final Object getController() {
            return this.controller;
        }

        /* JADX INFO: renamed from: t, reason: from getter */
        public final Z.d getFirstOut() {
            return this.firstOut;
        }

        /* JADX INFO: renamed from: u, reason: from getter */
        public final Z.d getLastIn() {
            return this.lastIn;
        }

        /* JADX INFO: renamed from: v, reason: from getter */
        public final U getTransitionImpl() {
            return this.transitionImpl;
        }

        public final List<h> w() {
            return this.transitionInfos;
        }

        public final boolean x() {
            List<h> list = this.transitionInfos;
            if (list != null && list.isEmpty()) {
                return true;
            }
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                if (!((h) it.next()).getOperation().getFragment().mTransitioning) {
                    return false;
                }
            }
            return true;
        }
    }

    /* JADX INFO: renamed from: androidx.fragment.app.f$h */
    /* JADX INFO: compiled from: DefaultSpecialEffectsController.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0011\b\u0002\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u001b\u0010\f\u001a\u0004\u0018\u00010\u000b2\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0002¢\u0006\u0004\b\f\u0010\rJ\r\u0010\u000e\u001a\u00020\u0004¢\u0006\u0004\b\u000e\u0010\u000fR\u0019\u0010\n\u001a\u0004\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0017\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u000fR\u0019\u0010\u0019\u001a\u0004\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\b\f\u0010\u0011\u001a\u0004\b\u0018\u0010\u0013R\u0013\u0010\u001b\u001a\u0004\u0018\u00010\u000b8F¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u001a¨\u0006\u001c"}, d2 = {"Landroidx/fragment/app/f$h;", "Landroidx/fragment/app/f$f;", "Landroidx/fragment/app/Z$d;", "operation", "", "isPop", "providesSharedElementTransition", "<init>", "(Landroidx/fragment/app/Z$d;ZZ)V", "", "transition", "Landroidx/fragment/app/U;", "d", "(Ljava/lang/Object;)Landroidx/fragment/app/U;", "g", "()Z", "b", "Ljava/lang/Object;", "f", "()Ljava/lang/Object;", "c", "Z", "h", "isOverlapAllowed", "e", "sharedElementTransition", "()Landroidx/fragment/app/U;", "handlingImpl", "fragment_release"}, k = 1, mv = {1, p123z0.e.BYTES_FIELD_NUMBER, 0}, xi = 48)
    private static final class h extends C0103f {

        /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
        private final Object transition;

        /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
        private final boolean isOverlapAllowed;

        /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
        private final Object sharedElementTransition;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public h(Z.d dVar, boolean z4, boolean z5) {
            Object returnTransition;
            super(dVar);
            kotlin.jvm.internal.t.f(dVar, "operation");
            Z.d.b finalState = dVar.getFinalState();
            Z.d.b bVar = Z.d.b.VISIBLE;
            if (finalState == bVar) {
                Fragment fragment = dVar.getFragment();
                returnTransition = z4 ? fragment.getReenterTransition() : fragment.getEnterTransition();
            } else {
                Fragment fragment2 = dVar.getFragment();
                returnTransition = z4 ? fragment2.getReturnTransition() : fragment2.getExitTransition();
            }
            this.transition = returnTransition;
            this.isOverlapAllowed = dVar.getFinalState() == bVar ? z4 ? dVar.getFragment().getAllowReturnTransitionOverlap() : dVar.getFragment().getAllowEnterTransitionOverlap() : true;
            this.sharedElementTransition = z5 ? z4 ? dVar.getFragment().getSharedElementReturnTransition() : dVar.getFragment().getSharedElementEnterTransition() : null;
        }

        private final U d(Object transition) {
            if (transition == null) {
                return null;
            }
            U u4 = S.PLATFORM_IMPL;
            if (u4 != null && u4.g(transition)) {
                return u4;
            }
            U u5 = S.SUPPORT_IMPL;
            if (u5 != null && u5.g(transition)) {
                return u5;
            }
            throw new IllegalArgumentException("Transition " + transition + " for fragment " + getOperation().getFragment() + " is not a valid framework Transition or AndroidX Transition");
        }

        public final U c() {
            U uD = d(this.transition);
            U uD2 = d(this.sharedElementTransition);
            if (uD == null || uD2 == null || uD == uD2) {
                return uD == null ? uD2 : uD;
            }
            throw new IllegalArgumentException(("Mixing framework transitions and AndroidX transitions is not allowed. Fragment " + getOperation().getFragment() + " returned Transition " + this.transition + " which uses a different Transition  type than its shared element transition " + this.sharedElementTransition).toString());
        }

        /* JADX INFO: renamed from: e, reason: from getter */
        public final Object getSharedElementTransition() {
            return this.sharedElementTransition;
        }

        /* JADX INFO: renamed from: f, reason: from getter */
        public final Object getTransition() {
            return this.transition;
        }

        public final boolean g() {
            return this.sharedElementTransition != null;
        }

        /* JADX INFO: renamed from: h, reason: from getter */
        public final boolean getIsOverlapAllowed() {
            return this.isOverlapAllowed;
        }
    }

    /* JADX INFO: renamed from: androidx.fragment.app.f$i */
    /* JADX INFO: compiled from: DefaultSpecialEffectsController.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0010'\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0006\u001a\u00020\u00052\"\u0010\u0004\u001a\u001e\u0012\f\u0012\n \u0002*\u0004\u0018\u00010\u00010\u0001\u0012\f\u0012\n \u0002*\u0004\u0018\u00010\u00030\u00030\u0000H\n¢\u0006\u0004\b\u0006\u0010\u0007"}, d2 = {"", "", "kotlin.jvm.PlatformType", "Landroid/view/View;", "entry", "", "a", "(Ljava/util/Map$Entry;)Ljava/lang/Boolean;"}, k = 3, mv = {1, p123z0.e.BYTES_FIELD_NUMBER, 0})
    static final class i extends kotlin.jvm.internal.v implements Ka.l<Map.Entry<String, View>, Boolean> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Collection<String> f9561a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        i(Collection<String> collection) {
            super(1);
            this.f9561a = collection;
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Boolean invoke(Map.Entry<String, View> entry) {
            kotlin.jvm.internal.t.f(entry, "entry");
            return Boolean.valueOf(kotlin.collections.q.Z(this.f9561a, Ta.Q.G(entry.getValue())));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0834f(ViewGroup viewGroup) {
        super(viewGroup);
        kotlin.jvm.internal.t.f(viewGroup, "container");
    }

    @SuppressLint({"NewApi", "PrereleaseSdkCoreDependency"})
    private final void F(List<b> animationInfos) {
        ArrayList<b> arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        Iterator<T> it = animationInfos.iterator();
        while (it.hasNext()) {
            kotlin.collections.q.B(arrayList2, ((b) it.next()).getOperation().f());
        }
        boolean zIsEmpty = arrayList2.isEmpty();
        boolean z4 = false;
        for (b bVar : animationInfos) {
            Context context = getContainer().getContext();
            Z.d operation = bVar.getOperation();
            kotlin.jvm.internal.t.e(context, "context");
            C0849v.a aVarC = bVar.c(context);
            if (aVarC != null) {
                if (aVarC.f9613b == null) {
                    arrayList.add(bVar);
                } else {
                    Fragment fragment = operation.getFragment();
                    if (operation.f().isEmpty()) {
                        if (operation.getFinalState() == Z.d.b.GONE) {
                            operation.q(false);
                        }
                        operation.b(new c(bVar));
                        z4 = true;
                    } else if (FragmentManager.P0(2)) {
                        Log.v("FragmentManager", "Ignoring Animator set on " + fragment + " as this Fragment was involved in a Transition.");
                    }
                }
            }
        }
        for (b bVar2 : arrayList) {
            Z.d operation2 = bVar2.getOperation();
            Fragment fragment2 = operation2.getFragment();
            if (zIsEmpty) {
                if (!z4) {
                    operation2.b(new a(bVar2));
                } else if (FragmentManager.P0(2)) {
                    Log.v("FragmentManager", "Ignoring Animation set on " + fragment2 + " as Animations cannot run alongside Animators.");
                }
            } else if (FragmentManager.P0(2)) {
                Log.v("FragmentManager", "Ignoring Animation set on " + fragment2 + " as Animations cannot run alongside Transitions.");
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void G(C0834f c0834f, Z.d dVar) {
        kotlin.jvm.internal.t.f(c0834f, "this$0");
        kotlin.jvm.internal.t.f(dVar, "$operation");
        c0834f.c(dVar);
    }

    private final void H(List<h> transitionInfos, boolean isPop, Z.d firstOut, Z.d lastIn) {
        ArrayList arrayList;
        U u4;
        ArrayList arrayList2;
        ArrayList arrayList3;
        Iterator it;
        Object obj;
        int i5;
        String strB;
        ArrayList arrayList4 = new ArrayList();
        for (Object obj2 : transitionInfos) {
            if (!((h) obj2).b()) {
                arrayList4.add(obj2);
            }
        }
        ArrayList<h> arrayList5 = new ArrayList();
        for (Object obj3 : arrayList4) {
            if (((h) obj3).c() != null) {
                arrayList5.add(obj3);
            }
        }
        Object obj4 = null;
        ArrayList arrayList6 = arrayList5;
        U u5 = null;
        for (h hVar : arrayList5) {
            U uC = hVar.c();
            if (u5 != null && uC != u5) {
                throw new IllegalArgumentException(("Mixing framework transitions and AndroidX transitions is not allowed. Fragment " + hVar.getOperation().getFragment() + " returned Transition " + hVar.getTransition() + " which uses a different Transition type than other Fragments.").toString());
            }
            u5 = uC;
        }
        if (u5 == null) {
            return;
        }
        ArrayList arrayList7 = new ArrayList();
        ArrayList arrayList8 = new ArrayList();
        S.a aVar = new S.a();
        ArrayList<String> arrayList9 = new ArrayList<>();
        ArrayList<String> arrayList10 = new ArrayList<>();
        S.a<String, View> aVar2 = new S.a<>();
        S.a<String, View> aVar3 = new S.a<>();
        Iterator it2 = arrayList6.iterator();
        while (it2.hasNext()) {
            h hVar2 = (h) it2.next();
            if (!hVar2.g() || firstOut == null || lastIn == null) {
                arrayList = arrayList6;
                u4 = u5;
                arrayList2 = arrayList7;
                arrayList3 = arrayList8;
                it = it2;
            } else {
                Object objB = u5.B(u5.h(hVar2.getSharedElementTransition()));
                arrayList10 = lastIn.getFragment().getSharedElementSourceNames();
                kotlin.jvm.internal.t.e(arrayList10, "lastIn.fragment.sharedElementSourceNames");
                ArrayList<String> sharedElementSourceNames = firstOut.getFragment().getSharedElementSourceNames();
                kotlin.jvm.internal.t.e(sharedElementSourceNames, "firstOut.fragment.sharedElementSourceNames");
                ArrayList<String> sharedElementTargetNames = firstOut.getFragment().getSharedElementTargetNames();
                kotlin.jvm.internal.t.e(sharedElementTargetNames, "firstOut.fragment.sharedElementTargetNames");
                int size = sharedElementTargetNames.size();
                arrayList = arrayList6;
                u4 = u5;
                int i6 = 0;
                while (i6 < size) {
                    ArrayList arrayList11 = arrayList7;
                    int iIndexOf = arrayList10.indexOf(sharedElementTargetNames.get(i6));
                    if (iIndexOf != -1) {
                        arrayList10.set(iIndexOf, sharedElementSourceNames.get(i6));
                    }
                    i6++;
                    arrayList7 = arrayList11;
                }
                arrayList2 = arrayList7;
                arrayList9 = lastIn.getFragment().getSharedElementTargetNames();
                kotlin.jvm.internal.t.e(arrayList9, "lastIn.fragment.sharedElementTargetNames");
                za.q qVarA = !isPop ? za.w.a(firstOut.getFragment().getExitTransitionCallback(), lastIn.getFragment().getEnterTransitionCallback()) : za.w.a(firstOut.getFragment().getEnterTransitionCallback(), lastIn.getFragment().getExitTransitionCallback());
                androidx.core.app.u uVar = (androidx.core.app.u) qVarA.a();
                androidx.core.app.u uVar2 = (androidx.core.app.u) qVarA.b();
                int size2 = arrayList10.size();
                int i7 = 0;
                while (true) {
                    arrayList3 = arrayList8;
                    if (i7 >= size2) {
                        break;
                    }
                    Iterator it3 = it2;
                    String str = arrayList10.get(i7);
                    kotlin.jvm.internal.t.e(str, "exitingNames[i]");
                    String str2 = arrayList9.get(i7);
                    kotlin.jvm.internal.t.e(str2, "enteringNames[i]");
                    aVar.put(str, str2);
                    i7++;
                    arrayList8 = arrayList3;
                    it2 = it3;
                }
                it = it2;
                int i8 = 2;
                if (FragmentManager.P0(2)) {
                    Log.v("FragmentManager", ">>> entering view names <<<");
                    Iterator<String> it4 = arrayList9.iterator();
                    while (true) {
                        i5 = i8;
                        if (!it4.hasNext()) {
                            break;
                        }
                        Iterator<String> it5 = it4;
                        Log.v("FragmentManager", "Name: " + it4.next());
                        objB = objB;
                        i8 = i5;
                        it4 = it5;
                    }
                    obj = objB;
                    Log.v("FragmentManager", ">>> exiting view names <<<");
                    for (Iterator<String> it6 = arrayList10.iterator(); it6.hasNext(); it6 = it6) {
                        Log.v("FragmentManager", "Name: " + it6.next());
                    }
                } else {
                    obj = objB;
                    i5 = 2;
                }
                View view = firstOut.getFragment().mView;
                kotlin.jvm.internal.t.e(view, "firstOut.fragment.mView");
                I(aVar2, view);
                aVar2.o(arrayList10);
                if (uVar != null) {
                    if (FragmentManager.P0(i5)) {
                        Log.v("FragmentManager", "Executing exit callback for operation " + firstOut);
                    }
                    uVar.a(arrayList10, aVar2);
                    int size3 = arrayList10.size() - 1;
                    if (size3 >= 0) {
                        while (true) {
                            int i9 = size3 - 1;
                            String str3 = arrayList10.get(size3);
                            kotlin.jvm.internal.t.e(str3, "exitingNames[i]");
                            String str4 = str3;
                            View view2 = aVar2.get(str4);
                            if (view2 == null) {
                                aVar.remove(str4);
                            } else if (!kotlin.jvm.internal.t.a(str4, Ta.Q.G(view2))) {
                                aVar.put(Ta.Q.G(view2), (String) aVar.remove(str4));
                            }
                            if (i9 < 0) {
                                break;
                            } else {
                                size3 = i9;
                            }
                        }
                    }
                } else {
                    aVar.o(aVar2.keySet());
                }
                View view3 = lastIn.getFragment().mView;
                kotlin.jvm.internal.t.e(view3, "lastIn.fragment.mView");
                I(aVar3, view3);
                aVar3.o(arrayList9);
                aVar3.o(aVar.values());
                if (uVar2 != null) {
                    if (FragmentManager.P0(i5)) {
                        Log.v("FragmentManager", "Executing enter callback for operation " + lastIn);
                    }
                    uVar2.a(arrayList9, aVar3);
                    int size4 = arrayList9.size() - 1;
                    if (size4 >= 0) {
                        while (true) {
                            int i10 = size4 - 1;
                            String str5 = arrayList9.get(size4);
                            kotlin.jvm.internal.t.e(str5, "enteringNames[i]");
                            String str6 = str5;
                            View view4 = aVar3.get(str6);
                            if (view4 == null) {
                                String strB2 = S.b(aVar, str6);
                                if (strB2 != null) {
                                    aVar.remove(strB2);
                                }
                            } else if (!kotlin.jvm.internal.t.a(str6, Ta.Q.G(view4)) && (strB = S.b(aVar, str6)) != null) {
                                aVar.put(strB, Ta.Q.G(view4));
                            }
                            if (i10 < 0) {
                                break;
                            } else {
                                size4 = i10;
                            }
                        }
                    }
                } else {
                    S.d(aVar, aVar3);
                }
                Collection<String> collectionKeySet = aVar.keySet();
                kotlin.jvm.internal.t.e(collectionKeySet, "sharedElementNameMapping.keys");
                J(aVar2, collectionKeySet);
                Collection<String> collectionValues = aVar.values();
                kotlin.jvm.internal.t.e(collectionValues, "sharedElementNameMapping.values");
                J(aVar3, collectionValues);
                if (aVar.isEmpty()) {
                    Log.i("FragmentManager", "Ignoring shared elements transition " + obj + " between " + firstOut + " and " + lastIn + " as there are no matching elements in both the entering and exiting fragment. In order to run a SharedElementTransition, both fragments involved must have the element.");
                    arrayList2.clear();
                    arrayList3.clear();
                    arrayList6 = arrayList;
                    u5 = u4;
                    arrayList7 = arrayList2;
                    arrayList8 = arrayList3;
                    it2 = it;
                    obj4 = null;
                } else {
                    obj4 = obj;
                }
            }
            arrayList6 = arrayList;
            u5 = u4;
            arrayList7 = arrayList2;
            arrayList8 = arrayList3;
            it2 = it;
        }
        ArrayList arrayList12 = arrayList6;
        U u6 = u5;
        ArrayList arrayList13 = arrayList7;
        ArrayList arrayList14 = arrayList8;
        if (obj4 == null) {
            if (arrayList12.isEmpty()) {
                return;
            }
            Iterator it7 = arrayList12.iterator();
            while (it7.hasNext()) {
                if (((h) it7.next()).getTransition() == null) {
                }
            }
            return;
        }
        g gVar = new g(arrayList12, firstOut, lastIn, u6, obj4, arrayList13, arrayList14, aVar, arrayList9, arrayList10, aVar2, aVar3, isPop);
        Iterator it8 = arrayList12.iterator();
        while (it8.hasNext()) {
            ((h) it8.next()).getOperation().b(gVar);
        }
    }

    private final void I(Map<String, View> namedViews, View view) {
        String strG = Ta.Q.G(view);
        if (strG != null) {
            namedViews.put(strG, view);
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            int childCount = viewGroup.getChildCount();
            for (int i5 = 0; i5 < childCount; i5++) {
                View childAt = viewGroup.getChildAt(i5);
                if (childAt.getVisibility() == 0) {
                    kotlin.jvm.internal.t.e(childAt, "child");
                    I(namedViews, childAt);
                }
            }
        }
    }

    private final void J(S.a<String, View> aVar, Collection<String> collection) {
        Set<Map.Entry<String, View>> setEntrySet = aVar.entrySet();
        kotlin.jvm.internal.t.e(setEntrySet, "entries");
        kotlin.collections.q.K(setEntrySet, new i(collection));
    }

    private final void K(List<? extends Z.d> operations) {
        Fragment fragment = ((Z.d) kotlin.collections.q.x0(operations)).getFragment();
        for (Z.d dVar : operations) {
            dVar.getFragment().mAnimationInfo.f9243c = fragment.mAnimationInfo.f9243c;
            dVar.getFragment().mAnimationInfo.f9244d = fragment.mAnimationInfo.f9244d;
            dVar.getFragment().mAnimationInfo.f9245e = fragment.mAnimationInfo.f9245e;
            dVar.getFragment().mAnimationInfo.f9246f = fragment.mAnimationInfo.f9246f;
        }
    }

    /* JADX WARN: Code duplicated, block: B:31:0x00c4  */
    @Override // androidx.fragment.app.Z
    public void d(List<? extends Z.d> operations, boolean isPop) {
        Z.d dVar;
        Object next;
        kotlin.jvm.internal.t.f(operations, "operations");
        if (FragmentManager.P0(2)) {
            Log.v("FragmentManager", "Collecting Effects");
        }
        Iterator<T> it = operations.iterator();
        while (true) {
            dVar = null;
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            Z.d dVar2 = (Z.d) next;
            Z.d.b.Companion companion = Z.d.b.INSTANCE;
            View view = dVar2.getFragment().mView;
            kotlin.jvm.internal.t.e(view, "operation.fragment.mView");
            Z.d.b bVarA = companion.a(view);
            Z.d.b bVar = Z.d.b.VISIBLE;
            if (bVarA == bVar && dVar2.getFinalState() != bVar) {
                break;
            }
        }
        Z.d dVar3 = (Z.d) next;
        ListIterator<? extends Z.d> listIterator = operations.listIterator(operations.size());
        while (listIterator.hasPrevious()) {
            Z.d dVarPrevious = listIterator.previous();
            Z.d dVar4 = dVarPrevious;
            Z.d.b.Companion companion2 = Z.d.b.INSTANCE;
            View view2 = dVar4.getFragment().mView;
            kotlin.jvm.internal.t.e(view2, "operation.fragment.mView");
            Z.d.b bVarA2 = companion2.a(view2);
            Z.d.b bVar2 = Z.d.b.VISIBLE;
            if (bVarA2 != bVar2 && dVar4.getFinalState() == bVar2) {
                dVar = dVarPrevious;
                break;
            }
        }
        Z.d dVar5 = dVar;
        if (FragmentManager.P0(2)) {
            Log.v("FragmentManager", "Executing operations from " + dVar3 + " to " + dVar5);
        }
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        K(operations);
        for (final Z.d dVar6 : operations) {
            arrayList.add(new b(dVar6, isPop));
            boolean z4 = false;
            if (isPop) {
                if (dVar6 == dVar3) {
                    z4 = true;
                }
            } else if (dVar6 == dVar5) {
                z4 = true;
            }
            arrayList2.add(new h(dVar6, isPop, z4));
            dVar6.a(new Runnable() { // from class: androidx.fragment.app.d
                @Override // java.lang.Runnable
                public final void run() {
                    C0834f.G(this.f9509a, dVar6);
                }
            });
        }
        H(arrayList2, isPop, dVar3, dVar5);
        F(arrayList);
    }
}
