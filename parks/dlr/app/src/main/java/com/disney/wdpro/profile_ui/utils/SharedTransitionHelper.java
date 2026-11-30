package com.disney.wdpro.profile_ui.utils;

import android.R;
import android.annotation.TargetApi;
import android.app.Activity;
import android.transition.Slide;
import android.transition.Transition;
import android.view.View;
import com.disney.wdpro.photopasslib.ui.linker.manual.PhotoPassCodeFormatValidator;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\u0018\u0000 \u001c2\u00020\u0001:\u0002\u001d\u001cB\u001b\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0003¢\u0006\u0004\b\u000b\u0010\fJ\u001b\u0010\u000f\u001a\u00020\n2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0007¢\u0006\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0011R\u0014\u0010\u0014\u001a\u00020\r8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u0013R#\u0010\u001b\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\u00180\u00160\u00158F¢\u0006\u0006\u001a\u0004\b\u0019\u0010\u001a¨\u0006\u001e"}, d2 = {"Lcom/disney/wdpro/profile_ui/utils/SharedTransitionHelper;", "", "Landroid/app/Activity;", "activity", "", "color", "<init>", "(Landroid/app/Activity;I)V", "Landroid/transition/Transition;", "transition", "", "excludeStatusAndNavigationBar", "(Landroid/transition/Transition;)V", "Lcom/disney/wdpro/profile_ui/utils/SharedTransitionHelper$DefaultTransitionListener;", "listener", "initSecondLevelActivityTransition", "(Lcom/disney/wdpro/profile_ui/utils/SharedTransitionHelper$DefaultTransitionListener;)V", "Landroid/app/Activity;", "getListenerToSetTransparentBackground", "()Lcom/disney/wdpro/profile_ui/utils/SharedTransitionHelper$DefaultTransitionListener;", "listenerToSetTransparentBackground", "", "Lx4/e;", "Landroid/view/View;", "", "getPairedViewsSecondLevelActivityTransition", "()[Lx4/e;", "pairedViewsSecondLevelActivityTransition", "Companion", "DefaultTransitionListener", "profile-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSharedTransitionHelper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SharedTransitionHelper.kt\ncom/disney/wdpro/profile_ui/utils/SharedTransitionHelper\n+ 2 ArraysJVM.kt\nkotlin/collections/ArraysKt__ArraysJVMKt\n*L\n1#1,101:1\n37#2,2:102\n*S KotlinDebug\n*F\n+ 1 SharedTransitionHelper.kt\ncom/disney/wdpro/profile_ui/utils/SharedTransitionHelper\n*L\n44#1:102,2\n*E\n"})
public final class SharedTransitionHelper {
    public static final int LENGTH_SHORT = 500;

    @NotNull
    private final Activity activity;

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0017\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0016J\u0010\u0010\b\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0016J\u0010\u0010\t\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0016J\u0010\u0010\n\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0016J\u0010\u0010\u000b\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0016¨\u0006\f"}, d2 = {"Lcom/disney/wdpro/profile_ui/utils/SharedTransitionHelper$DefaultTransitionListener;", "Landroid/transition/Transition$TransitionListener;", "<init>", "()V", "onTransitionStart", "", "transition", "Landroid/transition/Transition;", "onTransitionEnd", "onTransitionCancel", "onTransitionPause", "onTransitionResume", "profile-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    @TargetApi(PhotoPassCodeFormatValidator.PHOTOPASS_ID_CODE_LENGTH)
    public static class DefaultTransitionListener implements Transition.TransitionListener {
        @Override // android.transition.Transition.TransitionListener
        public void onTransitionCancel(@NotNull Transition transition) {
            Intrinsics.checkNotNullParameter(transition, "transition");
        }

        @Override // android.transition.Transition.TransitionListener
        public void onTransitionEnd(@NotNull Transition transition) {
            Intrinsics.checkNotNullParameter(transition, "transition");
        }

        @Override // android.transition.Transition.TransitionListener
        public void onTransitionPause(@NotNull Transition transition) {
            Intrinsics.checkNotNullParameter(transition, "transition");
        }

        @Override // android.transition.Transition.TransitionListener
        public void onTransitionResume(@NotNull Transition transition) {
            Intrinsics.checkNotNullParameter(transition, "transition");
        }

        @Override // android.transition.Transition.TransitionListener
        public void onTransitionStart(@NotNull Transition transition) {
            Intrinsics.checkNotNullParameter(transition, "transition");
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public SharedTransitionHelper(@NotNull Activity activity) {
        this(activity, 0, 2, null);
        Intrinsics.checkNotNullParameter(activity, "activity");
    }

    @TargetApi(21)
    private final void excludeStatusAndNavigationBar(Transition transition) {
        transition.excludeTarget(R.id.statusBarBackground, true);
        transition.excludeTarget(R.id.navigationBarBackground, true);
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

    @NotNull
    public final x4.e<View, String>[] getPairedViewsSecondLevelActivityTransition() {
        ArrayList arrayList = new ArrayList();
        View viewFindViewById = this.activity.findViewById(R.id.statusBarBackground);
        if (viewFindViewById != null) {
            arrayList.add(x4.e.a(viewFindViewById, "android:status:background"));
        }
        View viewFindViewById2 = this.activity.findViewById(R.id.navigationBarBackground);
        if (viewFindViewById2 != null) {
            arrayList.add(x4.e.a(viewFindViewById2, "android:navigation:background"));
        }
        return (x4.e[]) arrayList.toArray(new x4.e[0]);
    }

    @JvmOverloads
    public final void initSecondLevelActivityTransition() {
        initSecondLevelActivityTransition$default(this, null, 1, null);
    }

    @JvmOverloads
    public SharedTransitionHelper(@NotNull Activity activity, int i) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.activity = activity;
        activity.getWindow().requestFeature(13);
        activity.getWindow().requestFeature(12);
        activity.getWindow().getDecorView().setBackgroundColor(i);
    }

    @JvmOverloads
    public final void initSecondLevelActivityTransition(@Nullable DefaultTransitionListener listener) {
        Slide slide = new Slide(80);
        slide.addListener(getListenerToSetTransparentBackground());
        if (listener != null) {
            slide.addListener(listener);
        }
        slide.setDuration(500L);
        excludeStatusAndNavigationBar(slide);
        this.activity.getWindow().setEnterTransition(slide);
    }

    public /* synthetic */ SharedTransitionHelper(Activity activity, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(activity, (i2 & 2) != 0 ? 0 : i);
    }
}
