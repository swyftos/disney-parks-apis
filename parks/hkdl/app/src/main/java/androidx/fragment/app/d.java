package androidx.fragment.app;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Rect;
import android.os.Build;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import androidx.p000activity.BackEventCompat;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0010\u001e\n\u0002\b\u0003\n\u0002\u0010%\n\u0002\b\u000e\b\u0000\u0018\u00002\u00020\u0001:\b%&'#()*+B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001d\u0010\n\u001a\u00020\t2\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u001d\u0010\u000e\u001a\u00020\t2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u0006H\u0003¢\u0006\u0004\b\u000e\u0010\u000bJ9\u0010\u0015\u001a\u00020\t2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u00062\u0006\u0010\u0012\u001a\u00020\u00112\b\u0010\u0013\u001a\u0004\u0018\u00010\u00072\b\u0010\u0014\u001a\u0004\u0018\u00010\u0007H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J-\u0010\u001c\u001a\u00020\t*\u000e\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\u00190\u00172\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00180\u001aH\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ+\u0010!\u001a\u00020\t2\u0012\u0010\u001f\u001a\u000e\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\u00190\u001e2\u0006\u0010 \u001a\u00020\u0019H\u0002¢\u0006\u0004\b!\u0010\"J%\u0010#\u001a\u00020\t2\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u0006\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b#\u0010$¨\u0006,"}, d2 = {"Landroidx/fragment/app/d;", "Landroidx/fragment/app/v0;", "Landroid/view/ViewGroup;", "container", "<init>", "(Landroid/view/ViewGroup;)V", "", "Landroidx/fragment/app/v0$d;", "operations", "", "I", "(Ljava/util/List;)V", "Landroidx/fragment/app/d$b;", "animationInfos", "D", "Landroidx/fragment/app/d$h;", "transitionInfos", "", "isPop", "firstOut", "lastIn", "F", "(Ljava/util/List;ZLandroidx/fragment/app/v0$d;Landroidx/fragment/app/v0$d;)V", "Landroidx/collection/a;", "", "Landroid/view/View;", "", "names", "H", "(Landroidx/collection/a;Ljava/util/Collection;)V", "", "namedViews", "view", "G", "(Ljava/util/Map;Landroid/view/View;)V", "d", "(Ljava/util/List;Z)V", "a", "b", "c", "e", "f", "g", "h", "fragment_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nDefaultSpecialEffectsController.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DefaultSpecialEffectsController.kt\nandroidx/fragment/app/DefaultSpecialEffectsController\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,1129:1\n288#2,2:1130\n533#2,6:1132\n1360#2:1138\n1446#2,5:1139\n819#2:1144\n847#2,2:1145\n766#2:1147\n857#2,2:1148\n1789#2,3:1150\n1726#2,3:1153\n1855#2,2:1156\n*S KotlinDebug\n*F\n+ 1 DefaultSpecialEffectsController.kt\nandroidx/fragment/app/DefaultSpecialEffectsController\n*L\n52#1:1130,2\n58#1:1132,6\n117#1:1138\n117#1:1139,5\n190#1:1144\n190#1:1145,2\n193#1:1147\n193#1:1148,2\n197#1:1150,3\n355#1:1153,3\n366#1:1156,2\n*E\n"})
public final class d extends v0 {

    /* JADX INFO: Access modifiers changed from: private */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\b\u0002\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\u000b\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u000b\u0010\nR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\t\u0010\f\u001a\u0004\b\r\u0010\u000e¨\u0006\u000f"}, d2 = {"Landroidx/fragment/app/d$a;", "Landroidx/fragment/app/v0$b;", "Landroidx/fragment/app/d$b;", "animationInfo", "<init>", "(Landroidx/fragment/app/d$b;)V", "Landroid/view/ViewGroup;", "container", "", "d", "(Landroid/view/ViewGroup;)V", "c", "Landroidx/fragment/app/d$b;", "h", "()Landroidx/fragment/app/d$b;", "fragment_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    static final class a extends v0.b {

        /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
        private final b animationInfo;

        /* JADX INFO: renamed from: androidx.fragment.app.d$a$a, reason: collision with other inner class name */
        @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0007\u0010\u0006J\u0017\u0010\b\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\b\u0010\u0006¨\u0006\t"}, d2 = {"androidx/fragment/app/d$a$a", "Landroid/view/animation/Animation$AnimationListener;", "Landroid/view/animation/Animation;", "animation", "", "onAnimationStart", "(Landroid/view/animation/Animation;)V", "onAnimationEnd", "onAnimationRepeat", "fragment_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
        public static final class AnimationAnimationListenerC0108a implements Animation.AnimationListener {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ v0.d f8166a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ ViewGroup f8167b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ View f8168c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            final /* synthetic */ a f8169d;

            AnimationAnimationListenerC0108a(v0.d dVar, ViewGroup viewGroup, View view, a aVar) {
                this.f8166a = dVar;
                this.f8167b = viewGroup;
                this.f8168c = view;
                this.f8169d = aVar;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final void b(ViewGroup viewGroup, View view, a aVar) {
                Intrinsics.checkNotNullParameter(viewGroup, "$container");
                Intrinsics.checkNotNullParameter(aVar, "this$0");
                viewGroup.endViewTransition(view);
                aVar.getAnimationInfo().getOperation().f(aVar);
            }

            @Override // android.view.animation.Animation.AnimationListener
            public void onAnimationEnd(Animation animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                final ViewGroup viewGroup = this.f8167b;
                final View view = this.f8168c;
                final a aVar = this.f8169d;
                viewGroup.post(new Runnable() { // from class: androidx.fragment.app.c
                    @Override // java.lang.Runnable
                    public final void run() {
                        d.a.AnimationAnimationListenerC0108a.b(viewGroup, view, aVar);
                    }
                });
                if (FragmentManager.S0(2)) {
                    Objects.toString(this.f8166a);
                }
            }

            @Override // android.view.animation.Animation.AnimationListener
            public void onAnimationRepeat(Animation animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
            }

            @Override // android.view.animation.Animation.AnimationListener
            public void onAnimationStart(Animation animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                if (FragmentManager.S0(2)) {
                    Objects.toString(this.f8166a);
                }
            }
        }

        public a(b bVar) {
            Intrinsics.checkNotNullParameter(bVar, "animationInfo");
            this.animationInfo = bVar;
        }

        @Override // androidx.fragment.app.v0.b
        public void c(ViewGroup container) {
            Intrinsics.checkNotNullParameter(container, "container");
            v0.d operation = this.animationInfo.getOperation();
            View view = operation.getFragment().mView;
            view.clearAnimation();
            container.endViewTransition(view);
            this.animationInfo.getOperation().f(this);
            if (FragmentManager.S0(2)) {
                operation.toString();
            }
        }

        @Override // androidx.fragment.app.v0.b
        public void d(ViewGroup container) {
            Intrinsics.checkNotNullParameter(container, "container");
            if (this.animationInfo.b()) {
                this.animationInfo.getOperation().f(this);
                return;
            }
            Context context = container.getContext();
            v0.d operation = this.animationInfo.getOperation();
            View view = operation.getFragment().mView;
            b bVar = this.animationInfo;
            Intrinsics.checkNotNullExpressionValue(context, "context");
            s.a aVarC = bVar.c(context);
            if (aVarC == null) {
                throw new IllegalStateException("Required value was null.");
            }
            Animation animation = aVarC.f8319a;
            if (animation == null) {
                throw new IllegalStateException("Required value was null.");
            }
            if (operation.getFinalState() != v0.d.b.REMOVED) {
                view.startAnimation(animation);
                this.animationInfo.getOperation().f(this);
                return;
            }
            container.startViewTransition(view);
            s.b bVar2 = new s.b(animation, container, view);
            bVar2.setAnimationListener(new AnimationAnimationListenerC0108a(operation, container, view, this));
            view.startAnimation(bVar2);
            if (FragmentManager.S0(2)) {
                operation.toString();
            }
        }

        /* JADX INFO: renamed from: h, reason: from getter */
        public final b getAnimationInfo() {
            return this.animationInfo;
        }
    }

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\b\u0002\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\u000b\u001a\u0004\u0018\u00010\n2\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u000b\u0010\fR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000eR\u0016\u0010\u000f\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000b\u0010\u000eR\u0018\u0010\u0012\u001a\u0004\u0018\u00010\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011¨\u0006\u0013"}, d2 = {"Landroidx/fragment/app/d$b;", "Landroidx/fragment/app/d$f;", "Landroidx/fragment/app/v0$d;", "operation", "", "isPop", "<init>", "(Landroidx/fragment/app/v0$d;Z)V", "Landroid/content/Context;", "context", "Landroidx/fragment/app/s$a;", "c", "(Landroid/content/Context;)Landroidx/fragment/app/s$a;", "b", "Z", "isAnimLoaded", "d", "Landroidx/fragment/app/s$a;", "animation", "fragment_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    private static final class b extends f {

        /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
        private final boolean isPop;

        /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
        private boolean isAnimLoaded;

        /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
        private s.a animation;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(v0.d dVar, boolean z6) {
            super(dVar);
            Intrinsics.checkNotNullParameter(dVar, "operation");
            this.isPop = z6;
        }

        public final s.a c(Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            if (this.isAnimLoaded) {
                return this.animation;
            }
            s.a aVarB = s.b(context, getOperation().getFragment(), getOperation().getFinalState() == v0.d.b.VISIBLE, this.isPop);
            this.animation = aVarB;
            this.isAnimLoaded = true;
            return aVarB;
        }
    }

    @Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0002\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\nJ\u001f\u0010\r\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u000f\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u000f\u0010\nJ\u0017\u0010\u0010\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0010\u0010\nR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R$\u0010\u001a\u001a\u0004\u0018\u00010\u00148\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\r\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019R\u0014\u0010\u001e\u001a\u00020\u001b8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001c\u0010\u001d¨\u0006\u001f"}, d2 = {"Landroidx/fragment/app/d$c;", "Landroidx/fragment/app/v0$b;", "Landroidx/fragment/app/d$b;", "animatorInfo", "<init>", "(Landroidx/fragment/app/d$b;)V", "Landroid/view/ViewGroup;", "container", "", "f", "(Landroid/view/ViewGroup;)V", "Landroidx/activity/e;", "backEvent", "e", "(Landroidx/activity/e;Landroid/view/ViewGroup;)V", "d", "c", "Landroidx/fragment/app/d$b;", "h", "()Landroidx/fragment/app/d$b;", "Landroid/animation/AnimatorSet;", "Landroid/animation/AnimatorSet;", "getAnimator", "()Landroid/animation/AnimatorSet;", "setAnimator", "(Landroid/animation/AnimatorSet;)V", "animator", "", "b", "()Z", "isSeekingSupported", "fragment_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    private static final class c extends v0.b {

        /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
        private final b animatorInfo;

        /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
        private AnimatorSet animator;

        @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"androidx/fragment/app/d$c$a", "Landroid/animation/AnimatorListenerAdapter;", "Landroid/animation/Animator;", "anim", "", "onAnimationEnd", "(Landroid/animation/Animator;)V", "fragment_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
        public static final class a extends AnimatorListenerAdapter {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ ViewGroup f8175a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ View f8176b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ boolean f8177c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            final /* synthetic */ v0.d f8178d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            final /* synthetic */ c f8179e;

            a(ViewGroup viewGroup, View view, boolean z6, v0.d dVar, c cVar) {
                this.f8175a = viewGroup;
                this.f8176b = view;
                this.f8177c = z6;
                this.f8178d = dVar;
                this.f8179e = cVar;
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator anim) {
                Intrinsics.checkNotNullParameter(anim, "anim");
                this.f8175a.endViewTransition(this.f8176b);
                if (this.f8177c) {
                    v0.d.b finalState = this.f8178d.getFinalState();
                    View view = this.f8176b;
                    Intrinsics.checkNotNullExpressionValue(view, "viewToAnimate");
                    finalState.applyState(view, this.f8175a);
                }
                this.f8179e.getAnimatorInfo().getOperation().f(this.f8179e);
                if (FragmentManager.S0(2)) {
                    Objects.toString(this.f8178d);
                }
            }
        }

        public c(b bVar) {
            Intrinsics.checkNotNullParameter(bVar, "animatorInfo");
            this.animatorInfo = bVar;
        }

        @Override // androidx.fragment.app.v0.b
        /* JADX INFO: renamed from: b */
        public boolean getIsSeekingSupported() {
            return true;
        }

        @Override // androidx.fragment.app.v0.b
        public void c(ViewGroup container) {
            Intrinsics.checkNotNullParameter(container, "container");
            AnimatorSet animatorSet = this.animator;
            if (animatorSet == null) {
                this.animatorInfo.getOperation().f(this);
                return;
            }
            v0.d operation = this.animatorInfo.getOperation();
            if (operation.getIsSeeking()) {
                e.f8181a.a(animatorSet);
            } else {
                animatorSet.end();
            }
            if (FragmentManager.S0(2)) {
                operation.toString();
                operation.getIsSeeking();
            }
        }

        @Override // androidx.fragment.app.v0.b
        public void d(ViewGroup container) {
            Intrinsics.checkNotNullParameter(container, "container");
            v0.d operation = this.animatorInfo.getOperation();
            AnimatorSet animatorSet = this.animator;
            if (animatorSet == null) {
                this.animatorInfo.getOperation().f(this);
                return;
            }
            animatorSet.start();
            if (FragmentManager.S0(2)) {
                Objects.toString(operation);
            }
        }

        @Override // androidx.fragment.app.v0.b
        public void e(BackEventCompat backEvent, ViewGroup container) {
            Intrinsics.checkNotNullParameter(backEvent, "backEvent");
            Intrinsics.checkNotNullParameter(container, "container");
            v0.d operation = this.animatorInfo.getOperation();
            AnimatorSet animatorSet = this.animator;
            if (animatorSet == null) {
                this.animatorInfo.getOperation().f(this);
                return;
            }
            if (Build.VERSION.SDK_INT < 34 || !operation.getFragment().mTransitioning) {
                return;
            }
            if (FragmentManager.S0(2)) {
                operation.toString();
            }
            long jA = C0109d.f8180a.a(animatorSet);
            long progress = (long) (backEvent.getProgress() * jA);
            if (progress == 0) {
                progress = 1;
            }
            if (progress == jA) {
                progress = jA - 1;
            }
            if (FragmentManager.S0(2)) {
                animatorSet.toString();
                operation.toString();
            }
            e.f8181a.b(animatorSet, progress);
        }

        @Override // androidx.fragment.app.v0.b
        public void f(ViewGroup container) {
            c cVar;
            Intrinsics.checkNotNullParameter(container, "container");
            if (this.animatorInfo.b()) {
                return;
            }
            Context context = container.getContext();
            b bVar = this.animatorInfo;
            Intrinsics.checkNotNullExpressionValue(context, "context");
            s.a aVarC = bVar.c(context);
            this.animator = aVarC != null ? aVarC.f8320b : null;
            v0.d operation = this.animatorInfo.getOperation();
            Fragment fragment = operation.getFragment();
            boolean z6 = operation.getFinalState() == v0.d.b.GONE;
            View view = fragment.mView;
            container.startViewTransition(view);
            AnimatorSet animatorSet = this.animator;
            if (animatorSet != null) {
                cVar = this;
                animatorSet.addListener(new a(container, view, z6, operation, cVar));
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

    /* JADX INFO: renamed from: androidx.fragment.app.d$d, reason: collision with other inner class name */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Landroidx/fragment/app/d$d;", "", "<init>", "()V", "Landroid/animation/AnimatorSet;", "animatorSet", "", "a", "(Landroid/animation/AnimatorSet;)J", "fragment_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class C0109d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final C0109d f8180a = new C0109d();

        private C0109d() {
        }

        public final long a(AnimatorSet animatorSet) {
            Intrinsics.checkNotNullParameter(animatorSet, "animatorSet");
            return animatorSet.getTotalDuration();
        }
    }

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0004\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\bJ\u001f\u0010\u000b\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\tH\u0007¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"Landroidx/fragment/app/d$e;", "", "<init>", "()V", "Landroid/animation/AnimatorSet;", "animatorSet", "", "a", "(Landroid/animation/AnimatorSet;)V", "", "time", "b", "(Landroid/animation/AnimatorSet;J)V", "fragment_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final e f8181a = new e();

        private e() {
        }

        public final void a(AnimatorSet animatorSet) {
            Intrinsics.checkNotNullParameter(animatorSet, "animatorSet");
            animatorSet.reverse();
        }

        public final void b(AnimatorSet animatorSet, long time) {
            Intrinsics.checkNotNullParameter(animatorSet, "animatorSet");
            animatorSet.setCurrentPlayTime(time);
        }
    }

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0010\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\u0006\u0010\bR\u0011\u0010\f\u001a\u00020\t8F¢\u0006\u0006\u001a\u0004\b\n\u0010\u000b¨\u0006\r"}, d2 = {"Landroidx/fragment/app/d$f;", "", "Landroidx/fragment/app/v0$d;", "operation", "<init>", "(Landroidx/fragment/app/v0$d;)V", "a", "Landroidx/fragment/app/v0$d;", "()Landroidx/fragment/app/v0$d;", "", "b", "()Z", "isVisibilityUnchanged", "fragment_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static class f {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
        private final v0.d operation;

        public f(v0.d dVar) {
            Intrinsics.checkNotNullParameter(dVar, "operation");
            this.operation = dVar;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final v0.d getOperation() {
            return this.operation;
        }

        public final boolean b() {
            View view = this.operation.getFragment().mView;
            v0.d.b bVarA = view != null ? v0.d.b.INSTANCE.a(view) : null;
            v0.d.b finalState = this.operation.getFinalState();
            if (bVarA == finalState) {
                return true;
            }
            v0.d.b bVar = v0.d.b.VISIBLE;
            return (bVarA == bVar || finalState == bVar) ? false : true;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Metadata(d1 = {"\u0000t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b'\n\u0002\u0018\u0002\n\u0002\b\u0011\b\u0002\u0018\u00002\u00020\u0001Bß\u0001\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\t\u001a\u00020\b\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\u0016\u0010\u000f\u001a\u0012\u0012\u0004\u0012\u00020\r0\fj\b\u0012\u0004\u0012\u00020\r`\u000e\u0012\u0016\u0010\u0010\u001a\u0012\u0012\u0004\u0012\u00020\r0\fj\b\u0012\u0004\u0012\u00020\r`\u000e\u0012\u0012\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u00120\u0011\u0012\u0016\u0010\u0014\u001a\u0012\u0012\u0004\u0012\u00020\u00120\fj\b\u0012\u0004\u0012\u00020\u0012`\u000e\u0012\u0016\u0010\u0015\u001a\u0012\u0012\u0004\u0012\u00020\u00120\fj\b\u0012\u0004\u0012\u00020\u0012`\u000e\u0012\u0012\u0010\u0016\u001a\u000e\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\r0\u0011\u0012\u0012\u0010\u0017\u001a\u000e\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\r0\u0011\u0012\u0006\u0010\u0019\u001a\u00020\u0018¢\u0006\u0004\b\u001a\u0010\u001bJG\u0010\u001f\u001a\u001e\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\r0\fj\b\u0012\u0004\u0012\u00020\r`\u000e\u0012\u0004\u0012\u00020\n0\u001e2\u0006\u0010\u001d\u001a\u00020\u001c2\b\u0010\u0007\u001a\u0004\u0018\u00010\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0002¢\u0006\u0004\b\u001f\u0010 J=\u0010%\u001a\u00020#2\u0016\u0010!\u001a\u0012\u0012\u0004\u0012\u00020\r0\fj\b\u0012\u0004\u0012\u00020\r`\u000e2\u0006\u0010\u001d\u001a\u00020\u001c2\f\u0010$\u001a\b\u0012\u0004\u0012\u00020#0\"H\u0002¢\u0006\u0004\b%\u0010&J/\u0010)\u001a\u00020#2\u0016\u0010'\u001a\u0012\u0012\u0004\u0012\u00020\r0\fj\b\u0012\u0004\u0012\u00020\r`\u000e2\u0006\u0010(\u001a\u00020\rH\u0002¢\u0006\u0004\b)\u0010*J\u0017\u0010+\u001a\u00020#2\u0006\u0010\u001d\u001a\u00020\u001cH\u0016¢\u0006\u0004\b+\u0010,J\u001f\u0010/\u001a\u00020#2\u0006\u0010.\u001a\u00020-2\u0006\u0010\u001d\u001a\u00020\u001cH\u0016¢\u0006\u0004\b/\u00100J\u0017\u00101\u001a\u00020#2\u0006\u0010\u001d\u001a\u00020\u001cH\u0016¢\u0006\u0004\b1\u0010,J\u0017\u00102\u001a\u00020#2\u0006\u0010\u001d\u001a\u00020\u001cH\u0016¢\u0006\u0004\b2\u0010,R\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b1\u00103\u001a\u0004\b4\u00105R\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b/\u00106\u001a\u0004\b7\u00108R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b+\u00106\u001a\u0004\b9\u00108R\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b:\u0010;\u001a\u0004\b<\u0010=R\u0019\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0006¢\u0006\f\n\u0004\b>\u0010?\u001a\u0004\b@\u0010AR'\u0010\u000f\u001a\u0012\u0012\u0004\u0012\u00020\r0\fj\b\u0012\u0004\u0012\u00020\r`\u000e8\u0006¢\u0006\f\n\u0004\bB\u0010C\u001a\u0004\bD\u0010ER'\u0010\u0010\u001a\u0012\u0012\u0004\u0012\u00020\r0\fj\b\u0012\u0004\u0012\u00020\r`\u000e8\u0006¢\u0006\f\n\u0004\bF\u0010C\u001a\u0004\bG\u0010ER#\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\bH\u0010I\u001a\u0004\bJ\u0010KR'\u0010\u0014\u001a\u0012\u0012\u0004\u0012\u00020\u00120\fj\b\u0012\u0004\u0012\u00020\u0012`\u000e8\u0006¢\u0006\f\n\u0004\bL\u0010C\u001a\u0004\bM\u0010ER'\u0010\u0015\u001a\u0012\u0012\u0004\u0012\u00020\u00120\fj\b\u0012\u0004\u0012\u00020\u0012`\u000e8\u0006¢\u0006\f\n\u0004\bN\u0010C\u001a\u0004\bO\u0010ER#\u0010\u0016\u001a\u000e\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\r0\u00118\u0006¢\u0006\f\n\u0004\b)\u0010I\u001a\u0004\bP\u0010KR#\u0010\u0017\u001a\u000e\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\r0\u00118\u0006¢\u0006\f\n\u0004\b\u001f\u0010I\u001a\u0004\bQ\u0010KR\u0017\u0010\u0019\u001a\u00020\u00188\u0006¢\u0006\f\n\u0004\bR\u0010S\u001a\u0004\b\u0019\u0010TR\u001d\u0010\\\u001a\u00020U8\u0006¢\u0006\u0012\n\u0004\bV\u0010W\u0012\u0004\bZ\u0010[\u001a\u0004\bX\u0010YR$\u0010a\u001a\u0004\u0018\u00010\n8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b]\u0010?\u001a\u0004\b^\u0010A\"\u0004\b_\u0010`R\u0014\u0010c\u001a\u00020\u00188VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bb\u0010TR\u0011\u0010e\u001a\u00020\u00188F¢\u0006\u0006\u001a\u0004\bd\u0010T¨\u0006f"}, d2 = {"Landroidx/fragment/app/d$g;", "Landroidx/fragment/app/v0$b;", "", "Landroidx/fragment/app/d$h;", "transitionInfos", "Landroidx/fragment/app/v0$d;", "firstOut", "lastIn", "Landroidx/fragment/app/p0;", "transitionImpl", "", "sharedElementTransition", "Ljava/util/ArrayList;", "Landroid/view/View;", "Lkotlin/collections/ArrayList;", "sharedElementFirstOutViews", "sharedElementLastInViews", "Landroidx/collection/a;", "", "sharedElementNameMapping", "enteringNames", "exitingNames", "firstOutViews", "lastInViews", "", "isPop", "<init>", "(Ljava/util/List;Landroidx/fragment/app/v0$d;Landroidx/fragment/app/v0$d;Landroidx/fragment/app/p0;Ljava/lang/Object;Ljava/util/ArrayList;Ljava/util/ArrayList;Landroidx/collection/a;Ljava/util/ArrayList;Ljava/util/ArrayList;Landroidx/collection/a;Landroidx/collection/a;Z)V", "Landroid/view/ViewGroup;", "container", "Lkotlin/Pair;", "o", "(Landroid/view/ViewGroup;Landroidx/fragment/app/v0$d;Landroidx/fragment/app/v0$d;)Lkotlin/Pair;", "enteringViews", "Lkotlin/Function0;", "", "executeTransition", "B", "(Ljava/util/ArrayList;Landroid/view/ViewGroup;Lkotlin/jvm/functions/Function0;)V", "transitioningViews", "view", "n", "(Ljava/util/ArrayList;Landroid/view/View;)V", "f", "(Landroid/view/ViewGroup;)V", "Landroidx/activity/e;", "backEvent", "e", "(Landroidx/activity/e;Landroid/view/ViewGroup;)V", "d", "c", "Ljava/util/List;", "w", "()Ljava/util/List;", "Landroidx/fragment/app/v0$d;", "t", "()Landroidx/fragment/app/v0$d;", "u", "g", "Landroidx/fragment/app/p0;", "v", "()Landroidx/fragment/app/p0;", "h", "Ljava/lang/Object;", "getSharedElementTransition", "()Ljava/lang/Object;", "i", "Ljava/util/ArrayList;", "getSharedElementFirstOutViews", "()Ljava/util/ArrayList;", "j", "getSharedElementLastInViews", "k", "Landroidx/collection/a;", "getSharedElementNameMapping", "()Landroidx/collection/a;", "l", "getEnteringNames", "m", "getExitingNames", "getFirstOutViews", "getLastInViews", "p", "Z", "()Z", "Lp4/f;", "q", "Lp4/f;", "getTransitionSignal", "()Lp4/f;", "getTransitionSignal$annotations", "()V", "transitionSignal", "r", "s", "C", "(Ljava/lang/Object;)V", "controller", "b", "isSeekingSupported", "x", "transitioning", "fragment_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nDefaultSpecialEffectsController.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DefaultSpecialEffectsController.kt\nandroidx/fragment/app/DefaultSpecialEffectsController$TransitionEffect\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,1129:1\n1726#2,3:1130\n1726#2,3:1133\n1855#2,2:1136\n1549#2:1138\n1620#2,3:1139\n1855#2,2:1142\n1855#2,2:1145\n1549#2:1147\n1620#2,3:1148\n1855#2,2:1151\n1#3:1144\n*S KotlinDebug\n*F\n+ 1 DefaultSpecialEffectsController.kt\nandroidx/fragment/app/DefaultSpecialEffectsController$TransitionEffect\n*L\n722#1:1130,3\n731#1:1133,3\n739#1:1136,2\n768#1:1138\n768#1:1139,3\n768#1:1142,2\n824#1:1145,2\n845#1:1147\n845#1:1148,3\n845#1:1151,2\n*E\n"})
    static final class g extends v0.b {

        /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
        private final List<h> transitionInfos;

        /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
        private final v0.d firstOut;

        /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
        private final v0.d lastIn;

        /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
        private final p0 transitionImpl;

        /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
        private final Object sharedElementTransition;

        /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
        private final ArrayList<View> sharedElementFirstOutViews;

        /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata */
        private final ArrayList<View> sharedElementLastInViews;

        /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
        private final androidx.collection.a<String, String> sharedElementNameMapping;

        /* JADX INFO: renamed from: l, reason: collision with root package name and from kotlin metadata */
        private final ArrayList<String> enteringNames;

        /* JADX INFO: renamed from: m, reason: collision with root package name and from kotlin metadata */
        private final ArrayList<String> exitingNames;

        /* JADX INFO: renamed from: n, reason: collision with root package name and from kotlin metadata */
        private final androidx.collection.a<String, View> firstOutViews;

        /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
        private final androidx.collection.a<String, View> lastInViews;

        /* JADX INFO: renamed from: p, reason: collision with root package name and from kotlin metadata */
        private final boolean isPop;

        /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
        private final p4.f transitionSignal;

        /* JADX INFO: renamed from: r, reason: collision with root package name and from kotlin metadata */
        private Object controller;

        @Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "invoke"}, k = 3, mv = {1, 8, 0}, xi = 48)
        static final class a extends Lambda implements Function0<Unit> {

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ ViewGroup f8199b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ Object f8200c;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(ViewGroup viewGroup, Object obj) {
                super(0);
                this.f8199b = viewGroup;
                this.f8200c = obj;
            }

            public /* bridge */ /* synthetic */ Object invoke() {
                m50invoke();
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m50invoke() {
                g.this.getTransitionImpl().e(this.f8199b, this.f8200c);
            }
        }

        @Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "invoke"}, k = 3, mv = {1, 8, 0}, xi = 48)
        static final class b extends Lambda implements Function0<Unit> {

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ ViewGroup f8202b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ Object f8203c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            final /* synthetic */ Ref.ObjectRef<Function0<Unit>> f8204d;

            @Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "invoke"}, k = 3, mv = {1, 8, 0}, xi = 48)
            @SourceDebugExtension({"SMAP\nDefaultSpecialEffectsController.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DefaultSpecialEffectsController.kt\nandroidx/fragment/app/DefaultSpecialEffectsController$TransitionEffect$onStart$4$2\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,1129:1\n1855#2,2:1130\n*S KotlinDebug\n*F\n+ 1 DefaultSpecialEffectsController.kt\nandroidx/fragment/app/DefaultSpecialEffectsController$TransitionEffect$onStart$4$2\n*L\n799#1:1130,2\n*E\n"})
            static final class a extends Lambda implements Function0<Unit> {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                final /* synthetic */ g f8205a;

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                final /* synthetic */ ViewGroup f8206b;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                a(g gVar, ViewGroup viewGroup) {
                    super(0);
                    this.f8205a = gVar;
                    this.f8206b = viewGroup;
                }

                /* JADX INFO: Access modifiers changed from: private */
                public static final void b(g gVar, ViewGroup viewGroup) {
                    Intrinsics.checkNotNullParameter(gVar, "this$0");
                    Intrinsics.checkNotNullParameter(viewGroup, "$container");
                    Iterator<T> it = gVar.w().iterator();
                    while (it.hasNext()) {
                        v0.d operation = ((h) it.next()).getOperation();
                        View view = operation.getFragment().getView();
                        if (view != null) {
                            operation.getFinalState().applyState(view, viewGroup);
                        }
                    }
                }

                public /* bridge */ /* synthetic */ Object invoke() {
                    m52invoke();
                    return Unit.INSTANCE;
                }

                /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                public final void m52invoke() {
                    FragmentManager.S0(2);
                    p0 transitionImpl = this.f8205a.getTransitionImpl();
                    Object controller = this.f8205a.getController();
                    Intrinsics.checkNotNull(controller);
                    final g gVar = this.f8205a;
                    final ViewGroup viewGroup = this.f8206b;
                    transitionImpl.d(controller, new Runnable() { // from class: androidx.fragment.app.k
                        @Override // java.lang.Runnable
                        public final void run() {
                            d.g.b.a.b(gVar, viewGroup);
                        }
                    });
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            b(ViewGroup viewGroup, Object obj, Ref.ObjectRef<Function0<Unit>> objectRef) {
                super(0);
                this.f8202b = viewGroup;
                this.f8203c = obj;
                this.f8204d = objectRef;
            }

            public /* bridge */ /* synthetic */ Object invoke() {
                m51invoke();
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m51invoke() {
                g gVar = g.this;
                gVar.C(gVar.getTransitionImpl().j(this.f8202b, this.f8203c));
                boolean z6 = g.this.getController() != null;
                Object obj = this.f8203c;
                ViewGroup viewGroup = this.f8202b;
                if (z6) {
                    this.f8204d.element = new a(g.this, viewGroup);
                    if (FragmentManager.S0(2)) {
                        Objects.toString(g.this.getFirstOut());
                        Objects.toString(g.this.getLastIn());
                        return;
                    }
                    return;
                }
                throw new IllegalStateException(("Unable to start transition " + obj + " for container " + viewGroup + '.').toString());
            }
        }

        public g(List<h> list, v0.d dVar, v0.d dVar2, p0 p0Var, Object obj, ArrayList<View> arrayList, ArrayList<View> arrayList2, androidx.collection.a<String, String> aVar, ArrayList<String> arrayList3, ArrayList<String> arrayList4, androidx.collection.a<String, View> aVar2, androidx.collection.a<String, View> aVar3, boolean z6) {
            Intrinsics.checkNotNullParameter(list, "transitionInfos");
            Intrinsics.checkNotNullParameter(p0Var, "transitionImpl");
            Intrinsics.checkNotNullParameter(arrayList, "sharedElementFirstOutViews");
            Intrinsics.checkNotNullParameter(arrayList2, "sharedElementLastInViews");
            Intrinsics.checkNotNullParameter(aVar, "sharedElementNameMapping");
            Intrinsics.checkNotNullParameter(arrayList3, "enteringNames");
            Intrinsics.checkNotNullParameter(arrayList4, "exitingNames");
            Intrinsics.checkNotNullParameter(aVar2, "firstOutViews");
            Intrinsics.checkNotNullParameter(aVar3, "lastInViews");
            this.transitionInfos = list;
            this.firstOut = dVar;
            this.lastIn = dVar2;
            this.transitionImpl = p0Var;
            this.sharedElementTransition = obj;
            this.sharedElementFirstOutViews = arrayList;
            this.sharedElementLastInViews = arrayList2;
            this.sharedElementNameMapping = aVar;
            this.enteringNames = arrayList3;
            this.exitingNames = arrayList4;
            this.firstOutViews = aVar2;
            this.lastInViews = aVar3;
            this.isPop = z6;
            this.transitionSignal = new p4.f();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void A(v0.d dVar, g gVar) {
            Intrinsics.checkNotNullParameter(dVar, "$operation");
            Intrinsics.checkNotNullParameter(gVar, "this$0");
            if (FragmentManager.S0(2)) {
                Objects.toString(dVar);
            }
            dVar.f(gVar);
        }

        private final void B(ArrayList<View> enteringViews, ViewGroup container, Function0<Unit> executeTransition) {
            n0.e(enteringViews, 4);
            ArrayList<String> arrayListQ = this.transitionImpl.q(this.sharedElementLastInViews);
            if (FragmentManager.S0(2)) {
                for (View view : this.sharedElementFirstOutViews) {
                    Intrinsics.checkNotNullExpressionValue(view, "sharedElementFirstOutViews");
                    View view2 = view;
                    Objects.toString(view2);
                    androidx.core.view.q0.G(view2);
                }
                for (View view3 : this.sharedElementLastInViews) {
                    Intrinsics.checkNotNullExpressionValue(view3, "sharedElementLastInViews");
                    View view4 = view3;
                    Objects.toString(view4);
                    androidx.core.view.q0.G(view4);
                }
            }
            executeTransition.invoke();
            this.transitionImpl.y(container, this.sharedElementFirstOutViews, this.sharedElementLastInViews, arrayListQ, this.sharedElementNameMapping);
            n0.e(enteringViews, 0);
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
            if (androidx.core.view.v0.c(viewGroup)) {
                if (transitioningViews.contains(view)) {
                    return;
                }
                transitioningViews.add(view);
                return;
            }
            int childCount = viewGroup.getChildCount();
            for (int i6 = 0; i6 < childCount; i6++) {
                View childAt = viewGroup.getChildAt(i6);
                if (childAt.getVisibility() == 0) {
                    Intrinsics.checkNotNullExpressionValue(childAt, "child");
                    n(transitioningViews, childAt);
                }
            }
        }

        private final Pair<ArrayList<View>, Object> o(ViewGroup container, final v0.d lastIn, final v0.d firstOut) {
            lastIn = lastIn;
            View view = new View(container.getContext());
            final Rect rect = new Rect();
            Iterator<h> it = this.transitionInfos.iterator();
            boolean z6 = false;
            View view2 = null;
            while (it.hasNext()) {
                if (it.next().g() && firstOut != null && lastIn != null && !this.sharedElementNameMapping.isEmpty() && this.sharedElementTransition != null) {
                    n0.a(lastIn.getFragment(), firstOut.getFragment(), this.isPop, this.firstOutViews, true);
                    androidx.core.view.f0.a(container, new Runnable() { // from class: androidx.fragment.app.h
                        @Override // java.lang.Runnable
                        public final void run() {
                            d.g.p(lastIn, firstOut, this);
                        }
                    });
                    this.sharedElementFirstOutViews.addAll(this.firstOutViews.values());
                    if (!this.exitingNames.isEmpty()) {
                        String str = this.exitingNames.get(0);
                        Intrinsics.checkNotNullExpressionValue(str, "exitingNames[0]");
                        view2 = this.firstOutViews.get(str);
                        this.transitionImpl.v(this.sharedElementTransition, view2);
                    }
                    this.sharedElementLastInViews.addAll(this.lastInViews.values());
                    if (!this.enteringNames.isEmpty()) {
                        String str2 = this.enteringNames.get(0);
                        Intrinsics.checkNotNullExpressionValue(str2, "enteringNames[0]");
                        final View view3 = this.lastInViews.get(str2);
                        if (view3 != null) {
                            final p0 p0Var = this.transitionImpl;
                            androidx.core.view.f0.a(container, new Runnable() { // from class: androidx.fragment.app.i
                                @Override // java.lang.Runnable
                                public final void run() {
                                    d.g.q(p0Var, view3, rect);
                                }
                            });
                            z6 = true;
                        }
                    }
                    this.transitionImpl.z(this.sharedElementTransition, view, this.sharedElementFirstOutViews);
                    p0 p0Var2 = this.transitionImpl;
                    Object obj = this.sharedElementTransition;
                    p0Var2.s(obj, null, null, null, null, obj, this.sharedElementLastInViews);
                }
            }
            ArrayList arrayList = new ArrayList();
            Iterator<h> it2 = this.transitionInfos.iterator();
            Object objP = null;
            Object objP2 = null;
            while (it2.hasNext()) {
                h next = it2.next();
                v0.d operation = next.getOperation();
                Object objH = this.transitionImpl.h(next.getTransition());
                if (objH != null) {
                    final ArrayList<View> arrayList2 = new ArrayList<>();
                    boolean z7 = z6;
                    View view4 = operation.getFragment().mView;
                    Iterator<h> it3 = it2;
                    Intrinsics.checkNotNullExpressionValue(view4, "operation.fragment.mView");
                    n(arrayList2, view4);
                    if (this.sharedElementTransition != null && (operation == firstOut || operation == lastIn)) {
                        if (operation == firstOut) {
                            arrayList2.removeAll(CollectionsKt.toSet(this.sharedElementFirstOutViews));
                        } else {
                            arrayList2.removeAll(CollectionsKt.toSet(this.sharedElementLastInViews));
                        }
                    }
                    if (arrayList2.isEmpty()) {
                        this.transitionImpl.a(objH, view);
                    } else {
                        this.transitionImpl.b(objH, arrayList2);
                        this.transitionImpl.s(objH, objH, arrayList2, null, null, null, null);
                        if (operation.getFinalState() == v0.d.b.GONE) {
                            operation.r(false);
                            ArrayList<View> arrayList3 = new ArrayList<>(arrayList2);
                            arrayList3.remove(operation.getFragment().mView);
                            this.transitionImpl.r(objH, operation.getFragment().mView, arrayList3);
                            androidx.core.view.f0.a(container, new Runnable() { // from class: androidx.fragment.app.j
                                @Override // java.lang.Runnable
                                public final void run() {
                                    d.g.r(arrayList2);
                                }
                            });
                        }
                    }
                    if (operation.getFinalState() == v0.d.b.VISIBLE) {
                        arrayList.addAll(arrayList2);
                        if (z7) {
                            this.transitionImpl.u(objH, rect);
                        }
                        if (FragmentManager.S0(2)) {
                            objH.toString();
                            for (View view5 : arrayList2) {
                                Intrinsics.checkNotNullExpressionValue(view5, "transitioningViews");
                                Objects.toString(view5);
                            }
                        }
                    } else {
                        this.transitionImpl.v(objH, view2);
                        if (FragmentManager.S0(2)) {
                            objH.toString();
                            for (View view6 : arrayList2) {
                                Intrinsics.checkNotNullExpressionValue(view6, "transitioningViews");
                                Objects.toString(view6);
                            }
                        }
                    }
                    if (next.getIsOverlapAllowed()) {
                        objP = this.transitionImpl.p(objP, objH, null);
                    } else {
                        objP2 = this.transitionImpl.p(objP2, objH, null);
                    }
                    z6 = z7;
                    it2 = it3;
                }
            }
            Object objO = this.transitionImpl.o(objP, objP2, this.sharedElementTransition);
            if (FragmentManager.S0(2)) {
                Objects.toString(objO);
            }
            return new Pair<>(arrayList, objO);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void p(v0.d dVar, v0.d dVar2, g gVar) {
            Intrinsics.checkNotNullParameter(gVar, "this$0");
            n0.a(dVar.getFragment(), dVar2.getFragment(), gVar.isPop, gVar.lastInViews, false);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void q(p0 p0Var, View view, Rect rect) {
            Intrinsics.checkNotNullParameter(p0Var, "$impl");
            Intrinsics.checkNotNullParameter(rect, "$lastInEpicenterRect");
            p0Var.k(view, rect);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void r(ArrayList arrayList) {
            Intrinsics.checkNotNullParameter(arrayList, "$transitioningViews");
            n0.e(arrayList, 4);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void y(v0.d dVar, g gVar) {
            Intrinsics.checkNotNullParameter(dVar, "$operation");
            Intrinsics.checkNotNullParameter(gVar, "this$0");
            if (FragmentManager.S0(2)) {
                Objects.toString(dVar);
            }
            dVar.f(gVar);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void z(Ref.ObjectRef objectRef) {
            Intrinsics.checkNotNullParameter(objectRef, "$seekCancelLambda");
            Function0 function0 = (Function0) objectRef.element;
            if (function0 != null) {
                function0.invoke();
            }
        }

        public final void C(Object obj) {
            this.controller = obj;
        }

        @Override // androidx.fragment.app.v0.b
        /* JADX INFO: renamed from: b */
        public boolean getIsSeekingSupported() {
            if (!this.transitionImpl.m()) {
                return false;
            }
            List<h> list = this.transitionInfos;
            if (!(list instanceof Collection) || !list.isEmpty()) {
                for (h hVar : list) {
                    if (Build.VERSION.SDK_INT < 34 || hVar.getTransition() == null || !this.transitionImpl.n(hVar.getTransition())) {
                        return false;
                    }
                }
            }
            Object obj = this.sharedElementTransition;
            return obj == null || this.transitionImpl.n(obj);
        }

        @Override // androidx.fragment.app.v0.b
        public void c(ViewGroup container) {
            Intrinsics.checkNotNullParameter(container, "container");
            this.transitionSignal.a();
        }

        @Override // androidx.fragment.app.v0.b
        public void d(ViewGroup container) {
            Intrinsics.checkNotNullParameter(container, "container");
            if (!container.isLaidOut()) {
                for (h hVar : this.transitionInfos) {
                    v0.d operation = hVar.getOperation();
                    if (FragmentManager.S0(2)) {
                        container.toString();
                        Objects.toString(operation);
                    }
                    hVar.getOperation().f(this);
                }
                return;
            }
            Object obj = this.controller;
            if (obj != null) {
                p0 p0Var = this.transitionImpl;
                Intrinsics.checkNotNull(obj);
                p0Var.c(obj);
                if (FragmentManager.S0(2)) {
                    Objects.toString(this.firstOut);
                    Objects.toString(this.lastIn);
                    return;
                }
                return;
            }
            Pair<ArrayList<View>, Object> pairO = o(container, this.lastIn, this.firstOut);
            ArrayList<View> arrayList = (ArrayList) pairO.component1();
            Object objComponent2 = pairO.component2();
            List<h> list = this.transitionInfos;
            ArrayList<v0.d> arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                arrayList2.add(((h) it.next()).getOperation());
            }
            for (final v0.d dVar : arrayList2) {
                this.transitionImpl.w(dVar.getFragment(), objComponent2, this.transitionSignal, new Runnable() { // from class: androidx.fragment.app.g
                    @Override // java.lang.Runnable
                    public final void run() {
                        d.g.y(dVar, this);
                    }
                });
            }
            B(arrayList, container, new a(container, objComponent2));
            if (FragmentManager.S0(2)) {
                Objects.toString(this.firstOut);
                Objects.toString(this.lastIn);
            }
        }

        @Override // androidx.fragment.app.v0.b
        public void e(BackEventCompat backEvent, ViewGroup container) {
            Intrinsics.checkNotNullParameter(backEvent, "backEvent");
            Intrinsics.checkNotNullParameter(container, "container");
            Object obj = this.controller;
            if (obj != null) {
                this.transitionImpl.t(obj, backEvent.getProgress());
            }
        }

        @Override // androidx.fragment.app.v0.b
        public void f(ViewGroup container) {
            Intrinsics.checkNotNullParameter(container, "container");
            if (!container.isLaidOut()) {
                Iterator<T> it = this.transitionInfos.iterator();
                while (it.hasNext()) {
                    v0.d operation = ((h) it.next()).getOperation();
                    if (FragmentManager.S0(2)) {
                        container.toString();
                        Objects.toString(operation);
                    }
                }
                return;
            }
            if (x() && this.sharedElementTransition != null && !getIsSeekingSupported()) {
                Objects.toString(this.sharedElementTransition);
                Objects.toString(this.firstOut);
                Objects.toString(this.lastIn);
            }
            if (getIsSeekingSupported() && x()) {
                final Ref.ObjectRef objectRef = new Ref.ObjectRef();
                Pair<ArrayList<View>, Object> pairO = o(container, this.lastIn, this.firstOut);
                ArrayList<View> arrayList = (ArrayList) pairO.component1();
                Object objComponent2 = pairO.component2();
                List<h> list = this.transitionInfos;
                ArrayList<v0.d> arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
                Iterator<T> it2 = list.iterator();
                while (it2.hasNext()) {
                    arrayList2.add(((h) it2.next()).getOperation());
                }
                for (final v0.d dVar : arrayList2) {
                    this.transitionImpl.x(dVar.getFragment(), objComponent2, this.transitionSignal, new Runnable() { // from class: androidx.fragment.app.e
                        @Override // java.lang.Runnable
                        public final void run() {
                            d.g.z(objectRef);
                        }
                    }, new Runnable() { // from class: androidx.fragment.app.f
                        @Override // java.lang.Runnable
                        public final void run() {
                            d.g.A(dVar, this);
                        }
                    });
                }
                B(arrayList, container, new b(container, objComponent2, objectRef));
            }
        }

        /* JADX INFO: renamed from: s, reason: from getter */
        public final Object getController() {
            return this.controller;
        }

        /* JADX INFO: renamed from: t, reason: from getter */
        public final v0.d getFirstOut() {
            return this.firstOut;
        }

        /* JADX INFO: renamed from: u, reason: from getter */
        public final v0.d getLastIn() {
            return this.lastIn;
        }

        /* JADX INFO: renamed from: v, reason: from getter */
        public final p0 getTransitionImpl() {
            return this.transitionImpl;
        }

        public final List<h> w() {
            return this.transitionInfos;
        }

        public final boolean x() {
            List<h> list = this.transitionInfos;
            if ((list instanceof Collection) && list.isEmpty()) {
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

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0011\b\u0002\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u001b\u0010\f\u001a\u0004\u0018\u00010\u000b2\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0002¢\u0006\u0004\b\f\u0010\rJ\r\u0010\u000e\u001a\u00020\u0004¢\u0006\u0004\b\u000e\u0010\u000fR\u0019\u0010\n\u001a\u0004\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0017\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u000fR\u0019\u0010\u0019\u001a\u0004\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\b\f\u0010\u0011\u001a\u0004\b\u0018\u0010\u0013R\u0013\u0010\u001b\u001a\u0004\u0018\u00010\u000b8F¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u001a¨\u0006\u001c"}, d2 = {"Landroidx/fragment/app/d$h;", "Landroidx/fragment/app/d$f;", "Landroidx/fragment/app/v0$d;", "operation", "", "isPop", "providesSharedElementTransition", "<init>", "(Landroidx/fragment/app/v0$d;ZZ)V", "", "transition", "Landroidx/fragment/app/p0;", "d", "(Ljava/lang/Object;)Landroidx/fragment/app/p0;", "g", "()Z", "b", "Ljava/lang/Object;", "f", "()Ljava/lang/Object;", "c", "Z", "h", "isOverlapAllowed", "e", "sharedElementTransition", "()Landroidx/fragment/app/p0;", "handlingImpl", "fragment_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    private static final class h extends f {

        /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
        private final Object transition;

        /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
        private final boolean isOverlapAllowed;

        /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
        private final Object sharedElementTransition;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public h(v0.d dVar, boolean z6, boolean z7) {
            Object returnTransition;
            super(dVar);
            Intrinsics.checkNotNullParameter(dVar, "operation");
            v0.d.b finalState = dVar.getFinalState();
            v0.d.b bVar = v0.d.b.VISIBLE;
            if (finalState == bVar) {
                Fragment fragment = dVar.getFragment();
                returnTransition = z6 ? fragment.getReenterTransition() : fragment.getEnterTransition();
            } else {
                Fragment fragment2 = dVar.getFragment();
                returnTransition = z6 ? fragment2.getReturnTransition() : fragment2.getExitTransition();
            }
            this.transition = returnTransition;
            this.isOverlapAllowed = dVar.getFinalState() == bVar ? z6 ? dVar.getFragment().getAllowReturnTransitionOverlap() : dVar.getFragment().getAllowEnterTransitionOverlap() : true;
            this.sharedElementTransition = z7 ? z6 ? dVar.getFragment().getSharedElementReturnTransition() : dVar.getFragment().getSharedElementEnterTransition() : null;
        }

        private final p0 d(Object transition) {
            if (transition == null) {
                return null;
            }
            p0 p0Var = n0.PLATFORM_IMPL;
            if (p0Var != null && p0Var.g(transition)) {
                return p0Var;
            }
            p0 p0Var2 = n0.SUPPORT_IMPL;
            if (p0Var2 != null && p0Var2.g(transition)) {
                return p0Var2;
            }
            throw new IllegalArgumentException("Transition " + transition + " for fragment " + getOperation().getFragment() + " is not a valid framework Transition or AndroidX Transition");
        }

        public final p0 c() {
            p0 p0VarD = d(this.transition);
            p0 p0VarD2 = d(this.sharedElementTransition);
            if (p0VarD == null || p0VarD2 == null || p0VarD == p0VarD2) {
                return p0VarD == null ? p0VarD2 : p0VarD;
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

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0010'\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0006\u001a\u00020\u00052\"\u0010\u0004\u001a\u001e\u0012\f\u0012\n \u0002*\u0004\u0018\u00010\u00010\u0001\u0012\f\u0012\n \u0002*\u0004\u0018\u00010\u00030\u00030\u0000H\n¢\u0006\u0004\b\u0006\u0010\u0007"}, d2 = {"", "", "kotlin.jvm.PlatformType", "Landroid/view/View;", "entry", "", "a", "(Ljava/util/Map$Entry;)Ljava/lang/Boolean;"}, k = 3, mv = {1, 8, 0})
    static final class i extends Lambda implements Function1<Map.Entry<String, View>, Boolean> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Collection<String> f8210a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        i(Collection<String> collection) {
            super(1);
            this.f8210a = collection;
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Boolean invoke(Map.Entry<String, View> entry) {
            Intrinsics.checkNotNullParameter(entry, "entry");
            return Boolean.valueOf(CollectionsKt.contains(this.f8210a, androidx.core.view.q0.G(entry.getValue())));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(ViewGroup viewGroup) {
        super(viewGroup);
        Intrinsics.checkNotNullParameter(viewGroup, "container");
    }

    @SuppressLint({"NewApi", "PrereleaseSdkCoreDependency"})
    private final void D(List<b> animationInfos) {
        ArrayList<b> arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        Iterator<T> it = animationInfos.iterator();
        while (it.hasNext()) {
            CollectionsKt.addAll(arrayList2, ((b) it.next()).getOperation().g());
        }
        boolean zIsEmpty = arrayList2.isEmpty();
        boolean z6 = false;
        for (b bVar : animationInfos) {
            Context context = getContainer().getContext();
            v0.d operation = bVar.getOperation();
            Intrinsics.checkNotNullExpressionValue(context, "context");
            s.a aVarC = bVar.c(context);
            if (aVarC != null) {
                if (aVarC.f8320b == null) {
                    arrayList.add(bVar);
                } else {
                    Fragment fragment = operation.getFragment();
                    if (operation.g().isEmpty()) {
                        if (operation.getFinalState() == v0.d.b.GONE) {
                            operation.r(false);
                        }
                        operation.b(new c(bVar));
                        z6 = true;
                    } else if (FragmentManager.S0(2)) {
                        Objects.toString(fragment);
                    }
                }
            }
        }
        for (b bVar2 : arrayList) {
            v0.d operation2 = bVar2.getOperation();
            Fragment fragment2 = operation2.getFragment();
            if (zIsEmpty) {
                if (!z6) {
                    operation2.b(new a(bVar2));
                } else if (FragmentManager.S0(2)) {
                    Objects.toString(fragment2);
                }
            } else if (FragmentManager.S0(2)) {
                Objects.toString(fragment2);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void E(d dVar, v0.d dVar2) {
        Intrinsics.checkNotNullParameter(dVar, "this$0");
        Intrinsics.checkNotNullParameter(dVar2, "$operation");
        dVar.c(dVar2);
    }

    private final void F(List<h> transitionInfos, boolean isPop, v0.d firstOut, v0.d lastIn) {
        Object objB;
        ArrayList arrayList;
        Iterator it;
        ArrayList<String> sharedElementTargetNames;
        String strB;
        int i6;
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : transitionInfos) {
            if (!((h) obj).b()) {
                arrayList2.add(obj);
            }
        }
        ArrayList<h> arrayList3 = new ArrayList();
        for (Object obj2 : arrayList2) {
            if (((h) obj2).c() != null) {
                arrayList3.add(obj2);
            }
        }
        p0 p0Var = null;
        for (h hVar : arrayList3) {
            p0 p0VarC = hVar.c();
            if (p0Var != null && p0VarC != p0Var) {
                throw new IllegalArgumentException(("Mixing framework transitions and AndroidX transitions is not allowed. Fragment " + hVar.getOperation().getFragment() + " returned Transition " + hVar.getTransition() + " which uses a different Transition type than other Fragments.").toString());
            }
            p0Var = p0VarC;
        }
        if (p0Var == null) {
            return;
        }
        ArrayList arrayList4 = new ArrayList();
        ArrayList arrayList5 = new ArrayList();
        androidx.collection.a aVar = new androidx.collection.a();
        ArrayList<String> arrayList6 = new ArrayList<>();
        ArrayList<String> arrayList7 = new ArrayList<>();
        androidx.collection.a<String, View> aVar2 = new androidx.collection.a<>();
        androidx.collection.a<String, View> aVar3 = new androidx.collection.a<>();
        Iterator it2 = arrayList3.iterator();
        ArrayList<String> arrayList8 = arrayList6;
        ArrayList<String> sharedElementSourceNames = arrayList7;
        loop3: while (true) {
            objB = null;
            while (true) {
                if (!it2.hasNext()) {
                    break loop3;
                }
                h hVar2 = (h) it2.next();
                if (!hVar2.g() || firstOut == null || lastIn == null) {
                    arrayList = arrayList3;
                    it = it2;
                } else {
                    objB = p0Var.B(p0Var.h(hVar2.getSharedElementTransition()));
                    sharedElementSourceNames = lastIn.getFragment().getSharedElementSourceNames();
                    Intrinsics.checkNotNullExpressionValue(sharedElementSourceNames, "lastIn.fragment.sharedElementSourceNames");
                    ArrayList<String> sharedElementSourceNames2 = firstOut.getFragment().getSharedElementSourceNames();
                    Intrinsics.checkNotNullExpressionValue(sharedElementSourceNames2, "firstOut.fragment.sharedElementSourceNames");
                    ArrayList<String> sharedElementTargetNames2 = firstOut.getFragment().getSharedElementTargetNames();
                    Intrinsics.checkNotNullExpressionValue(sharedElementTargetNames2, "firstOut.fragment.sharedElementTargetNames");
                    int size = sharedElementTargetNames2.size();
                    int i7 = 0;
                    while (i7 < size) {
                        ArrayList arrayList9 = arrayList3;
                        int iIndexOf = sharedElementSourceNames.indexOf(sharedElementTargetNames2.get(i7));
                        if (iIndexOf != -1) {
                            sharedElementSourceNames.set(iIndexOf, sharedElementSourceNames2.get(i7));
                        }
                        i7++;
                        arrayList3 = arrayList9;
                    }
                    arrayList = arrayList3;
                    sharedElementTargetNames = lastIn.getFragment().getSharedElementTargetNames();
                    Intrinsics.checkNotNullExpressionValue(sharedElementTargetNames, "lastIn.fragment.sharedElementTargetNames");
                    Pair pair = !isPop ? TuplesKt.to(firstOut.getFragment().getExitTransitionCallback(), lastIn.getFragment().getEnterTransitionCallback()) : TuplesKt.to(firstOut.getFragment().getEnterTransitionCallback(), lastIn.getFragment().getExitTransitionCallback());
                    androidx.core.app.z zVar = (androidx.core.app.z) pair.component1();
                    androidx.core.app.z zVar2 = (androidx.core.app.z) pair.component2();
                    int size2 = sharedElementSourceNames.size();
                    int i8 = 0;
                    while (true) {
                        it = it2;
                        if (i8 >= size2) {
                            break;
                        }
                        int i9 = size2;
                        String str = sharedElementSourceNames.get(i8);
                        Intrinsics.checkNotNullExpressionValue(str, "exitingNames[i]");
                        String str2 = sharedElementTargetNames.get(i8);
                        Intrinsics.checkNotNullExpressionValue(str2, "enteringNames[i]");
                        aVar.put(str, str2);
                        i8++;
                        it2 = it;
                        size2 = i9;
                    }
                    if (FragmentManager.S0(2)) {
                        for (String str3 : sharedElementTargetNames) {
                        }
                        for (String str4 : sharedElementSourceNames) {
                        }
                    }
                    View view = firstOut.getFragment().mView;
                    Intrinsics.checkNotNullExpressionValue(view, "firstOut.fragment.mView");
                    G(aVar2, view);
                    aVar2.q(sharedElementSourceNames);
                    if (zVar != null) {
                        if (FragmentManager.S0(2)) {
                            firstOut.toString();
                        }
                        zVar.d(sharedElementSourceNames, aVar2);
                        int size3 = sharedElementSourceNames.size() - 1;
                        if (size3 >= 0) {
                            while (true) {
                                int i10 = size3 - 1;
                                String str5 = sharedElementSourceNames.get(size3);
                                Intrinsics.checkNotNullExpressionValue(str5, "exitingNames[i]");
                                String str6 = str5;
                                View view2 = aVar2.get(str6);
                                if (view2 == null) {
                                    aVar.remove(str6);
                                    i6 = i10;
                                } else {
                                    i6 = i10;
                                    if (!Intrinsics.areEqual(str6, androidx.core.view.q0.G(view2))) {
                                        aVar.put(androidx.core.view.q0.G(view2), (String) aVar.remove(str6));
                                    }
                                }
                                if (i6 < 0) {
                                    break;
                                } else {
                                    size3 = i6;
                                }
                            }
                        }
                    } else {
                        aVar.q(aVar2.keySet());
                    }
                    View view3 = lastIn.getFragment().mView;
                    Intrinsics.checkNotNullExpressionValue(view3, "lastIn.fragment.mView");
                    G(aVar3, view3);
                    aVar3.q(sharedElementTargetNames);
                    aVar3.q(aVar.values());
                    if (zVar2 != null) {
                        if (FragmentManager.S0(2)) {
                            lastIn.toString();
                        }
                        zVar2.d(sharedElementTargetNames, aVar3);
                        int size4 = sharedElementTargetNames.size() - 1;
                        if (size4 >= 0) {
                            while (true) {
                                int i11 = size4 - 1;
                                String str7 = sharedElementTargetNames.get(size4);
                                Intrinsics.checkNotNullExpressionValue(str7, "enteringNames[i]");
                                String str8 = str7;
                                View view4 = aVar3.get(str8);
                                if (view4 == null) {
                                    String strB2 = n0.b(aVar, str8);
                                    if (strB2 != null) {
                                        aVar.remove(strB2);
                                    }
                                } else if (!Intrinsics.areEqual(str8, androidx.core.view.q0.G(view4)) && (strB = n0.b(aVar, str8)) != null) {
                                    aVar.put(strB, androidx.core.view.q0.G(view4));
                                }
                                if (i11 < 0) {
                                    break;
                                } else {
                                    size4 = i11;
                                }
                            }
                        }
                    } else {
                        n0.d(aVar, aVar3);
                    }
                    Collection<String> collectionKeySet = aVar.keySet();
                    Intrinsics.checkNotNullExpressionValue(collectionKeySet, "sharedElementNameMapping.keys");
                    H(aVar2, collectionKeySet);
                    Collection<String> collectionValues = aVar.values();
                    Intrinsics.checkNotNullExpressionValue(collectionValues, "sharedElementNameMapping.values");
                    H(aVar3, collectionValues);
                    if (aVar.isEmpty()) {
                        break;
                    } else {
                        arrayList8 = sharedElementTargetNames;
                    }
                }
                arrayList3 = arrayList;
                it2 = it;
            }
            Objects.toString(objB);
            firstOut.toString();
            lastIn.toString();
            arrayList4.clear();
            arrayList5.clear();
            arrayList8 = sharedElementTargetNames;
            arrayList3 = arrayList;
            it2 = it;
        }
        ArrayList arrayList10 = arrayList3;
        if (objB == null) {
            if (arrayList10.isEmpty()) {
                return;
            }
            Iterator it3 = arrayList10.iterator();
            while (it3.hasNext()) {
                if (((h) it3.next()).getTransition() == null) {
                }
            }
            return;
        }
        g gVar = new g(arrayList10, firstOut, lastIn, p0Var, objB, arrayList4, arrayList5, aVar, arrayList8, sharedElementSourceNames, aVar2, aVar3, isPop);
        Iterator it4 = arrayList10.iterator();
        while (it4.hasNext()) {
            ((h) it4.next()).getOperation().b(gVar);
        }
    }

    private final void G(Map<String, View> namedViews, View view) {
        String strG = androidx.core.view.q0.G(view);
        if (strG != null) {
            namedViews.put(strG, view);
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            int childCount = viewGroup.getChildCount();
            for (int i6 = 0; i6 < childCount; i6++) {
                View childAt = viewGroup.getChildAt(i6);
                if (childAt.getVisibility() == 0) {
                    Intrinsics.checkNotNullExpressionValue(childAt, "child");
                    G(namedViews, childAt);
                }
            }
        }
    }

    private final void H(androidx.collection.a<String, View> aVar, Collection<String> collection) {
        Set<Map.Entry<String, View>> setEntrySet = aVar.entrySet();
        Intrinsics.checkNotNullExpressionValue(setEntrySet, "entries");
        CollectionsKt.retainAll(setEntrySet, new i(collection));
    }

    private final void I(List<? extends v0.d> operations) {
        Fragment fragment = ((v0.d) CollectionsKt.last(operations)).getFragment();
        for (v0.d dVar : operations) {
            dVar.getFragment().mAnimationInfo.f8052c = fragment.mAnimationInfo.f8052c;
            dVar.getFragment().mAnimationInfo.f8053d = fragment.mAnimationInfo.f8053d;
            dVar.getFragment().mAnimationInfo.f8054e = fragment.mAnimationInfo.f8054e;
            dVar.getFragment().mAnimationInfo.f8055f = fragment.mAnimationInfo.f8055f;
        }
    }

    /* JADX WARN: Code duplicated, block: B:28:0x00a4  */
    @Override // androidx.fragment.app.v0
    public void d(List<? extends v0.d> operations, boolean isPop) {
        v0.d dVar;
        Object next;
        Intrinsics.checkNotNullParameter(operations, "operations");
        Iterator<T> it = operations.iterator();
        while (true) {
            dVar = null;
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            v0.d dVar2 = (v0.d) next;
            v0.d.b.Companion companion = v0.d.b.INSTANCE;
            View view = dVar2.getFragment().mView;
            Intrinsics.checkNotNullExpressionValue(view, "operation.fragment.mView");
            v0.d.b bVarA = companion.a(view);
            v0.d.b bVar = v0.d.b.VISIBLE;
            if (bVarA == bVar && dVar2.getFinalState() != bVar) {
                break;
            }
        }
        v0.d dVar3 = (v0.d) next;
        ListIterator<? extends v0.d> listIterator = operations.listIterator(operations.size());
        while (listIterator.hasPrevious()) {
            v0.d dVarPrevious = listIterator.previous();
            v0.d dVar4 = dVarPrevious;
            v0.d.b.Companion companion2 = v0.d.b.INSTANCE;
            View view2 = dVar4.getFragment().mView;
            Intrinsics.checkNotNullExpressionValue(view2, "operation.fragment.mView");
            v0.d.b bVarA2 = companion2.a(view2);
            v0.d.b bVar2 = v0.d.b.VISIBLE;
            if (bVarA2 != bVar2 && dVar4.getFinalState() == bVar2) {
                dVar = dVarPrevious;
                break;
            }
        }
        v0.d dVar5 = dVar;
        if (FragmentManager.S0(2)) {
            Objects.toString(dVar3);
            Objects.toString(dVar5);
        }
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        I(operations);
        for (final v0.d dVar6 : operations) {
            arrayList.add(new b(dVar6, isPop));
            boolean z6 = false;
            if (isPop) {
                if (dVar6 == dVar3) {
                    z6 = true;
                }
            } else if (dVar6 == dVar5) {
                z6 = true;
            }
            arrayList2.add(new h(dVar6, isPop, z6));
            dVar6.a(new Runnable() { // from class: androidx.fragment.app.b
                @Override // java.lang.Runnable
                public final void run() {
                    d.E(this.f8158a, dVar6);
                }
            });
        }
        F(arrayList2, isPop, dVar3, dVar5);
        D(arrayList);
    }
}
