package com.disney.wdpro.profile_ui.utils;

import android.R;
import android.annotation.TargetApi;
import android.app.Activity;
import android.transition.Slide;
import android.transition.Transition;
import android.view.View;
import androidx.core.util.Pair;
import com.couchbase.lite.internal.core.C4Constants;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: SharedTransitionHelper.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 \u00182\u00020\u0001:\u0002\u0018\u0019B\u0019\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\u0010\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u0015H\u0003J\u0014\u0010\u0016\u001a\u00020\u00132\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\bH\u0007R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0007\u001a\u00020\b8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\t\u0010\nR#\u0010\u000b\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000f0\r0\f8F¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u001a"}, d2 = {"Lcom/disney/wdpro/profile_ui/utils/SharedTransitionHelper;", "", "activity", "Landroid/app/Activity;", "color", "", "(Landroid/app/Activity;I)V", "listenerToSetTransparentBackground", "Lcom/disney/wdpro/profile_ui/utils/SharedTransitionHelper$DefaultTransitionListener;", "getListenerToSetTransparentBackground", "()Lcom/disney/wdpro/profile_ui/utils/SharedTransitionHelper$DefaultTransitionListener;", "pairedViewsSecondLevelActivityTransition", "", "Landroidx/core/util/Pair;", "Landroid/view/View;", "", "getPairedViewsSecondLevelActivityTransition", "()[Landroidx/core/util/Pair;", "excludeStatusAndNavigationBar", "", "transition", "Landroid/transition/Transition;", "initSecondLevelActivityTransition", "listener", "Companion", "DefaultTransitionListener", "profile-ui_release"}, k = 1, mv = {1, 8, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
@SourceDebugExtension({"SMAP\nSharedTransitionHelper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SharedTransitionHelper.kt\ncom/disney/wdpro/profile_ui/utils/SharedTransitionHelper\n+ 2 ArraysJVM.kt\nkotlin/collections/ArraysKt__ArraysJVMKt\n*L\n1#1,101:1\n37#2,2:102\n*S KotlinDebug\n*F\n+ 1 SharedTransitionHelper.kt\ncom/disney/wdpro/profile_ui/utils/SharedTransitionHelper\n*L\n44#1:102,2\n*E\n"})
public final class SharedTransitionHelper {
    private final Activity activity;

    /* JADX INFO: compiled from: SharedTransitionHelper.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0017\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0016J\u0010\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0016J\u0010\u0010\b\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0016J\u0010\u0010\t\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0016J\u0010\u0010\n\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0016¨\u0006\u000b"}, d2 = {"Lcom/disney/wdpro/profile_ui/utils/SharedTransitionHelper$DefaultTransitionListener;", "Landroid/transition/Transition$TransitionListener;", "()V", "onTransitionCancel", "", "transition", "Landroid/transition/Transition;", "onTransitionEnd", "onTransitionPause", "onTransitionResume", "onTransitionStart", "profile-ui_release"}, k = 1, mv = {1, 8, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    @TargetApi(19)
    public static class DefaultTransitionListener implements Transition.TransitionListener {
        @Override // android.transition.Transition.TransitionListener
        public void onTransitionCancel(Transition transition) {
            Intrinsics.checkNotNullParameter(transition, "transition");
        }

        @Override // android.transition.Transition.TransitionListener
        public void onTransitionEnd(Transition transition) {
            Intrinsics.checkNotNullParameter(transition, "transition");
        }

        @Override // android.transition.Transition.TransitionListener
        public void onTransitionPause(Transition transition) {
            Intrinsics.checkNotNullParameter(transition, "transition");
        }

        @Override // android.transition.Transition.TransitionListener
        public void onTransitionResume(Transition transition) {
            Intrinsics.checkNotNullParameter(transition, "transition");
        }

        @Override // android.transition.Transition.TransitionListener
        public void onTransitionStart(Transition transition) {
            Intrinsics.checkNotNullParameter(transition, "transition");
        }
    }

    @JvmOverloads
    public SharedTransitionHelper(Activity activity, int i) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.activity = activity;
        activity.getWindow().requestFeature(13);
        activity.getWindow().requestFeature(12);
        activity.getWindow().getDecorView().setBackgroundColor(i);
    }

    public /* synthetic */ SharedTransitionHelper(Activity activity, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(activity, (i2 & 2) != 0 ? 0 : i);
    }

    public final Pair<View, String>[] getPairedViewsSecondLevelActivityTransition() {
        ArrayList arrayList = new ArrayList();
        View viewFindViewById = this.activity.findViewById(R.id.statusBarBackground);
        if (viewFindViewById != null) {
            Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById<View>(id.statusBarBackground)");
            arrayList.add(Pair.create(viewFindViewById, "android:status:background"));
        }
        View viewFindViewById2 = this.activity.findViewById(R.id.navigationBarBackground);
        if (viewFindViewById2 != null) {
            Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById<View>(id.navigationBarBackground)");
            arrayList.add(Pair.create(viewFindViewById2, "android:navigation:background"));
        }
        return (Pair[]) arrayList.toArray(new Pair[0]);
    }

    private final DefaultTransitionListener getListenerToSetTransparentBackground() {
        return new DefaultTransitionListener() { // from class: com.disney.wdpro.profile_ui.utils.SharedTransitionHelper$listenerToSetTransparentBackground$1
            @Override // com.disney.wdpro.profile_ui.utils.SharedTransitionHelper.DefaultTransitionListener, android.transition.Transition.TransitionListener
            public void onTransitionEnd(Transition transition) {
                Intrinsics.checkNotNullParameter(transition, "transition");
                this.this$0.activity.getWindow().getDecorView().setBackgroundColor(0);
            }
        };
    }

    public static /* synthetic */ void initSecondLevelActivityTransition$default(SharedTransitionHelper sharedTransitionHelper, DefaultTransitionListener defaultTransitionListener, int i, Object obj) {
        if ((i & 1) != 0) {
            defaultTransitionListener = null;
        }
        sharedTransitionHelper.initSecondLevelActivityTransition(defaultTransitionListener);
    }

    @JvmOverloads
    public final void initSecondLevelActivityTransition(DefaultTransitionListener listener) {
        Slide slide = new Slide(80);
        slide.addListener(getListenerToSetTransparentBackground());
        if (listener != null) {
            slide.addListener(listener);
        }
        slide.setDuration(500L);
        excludeStatusAndNavigationBar(slide);
        this.activity.getWindow().setEnterTransition(slide);
    }

    @TargetApi(21)
    private final void excludeStatusAndNavigationBar(Transition transition) {
        transition.excludeTarget(R.id.statusBarBackground, true);
        transition.excludeTarget(R.id.navigationBarBackground, true);
    }
}
