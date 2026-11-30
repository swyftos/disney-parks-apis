package com.disney.wdpro.support.activities;

import android.R;
import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.transition.Slide;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.core.app.ActivityOptionsCompat;
import androidx.core.view.r0;
import androidx.core.view.w0;
import com.disney.wdpro.aligator.FragmentNavigationEntry;
import com.disney.wdpro.aligator.IntentNavigationEntry;
import com.disney.wdpro.commons.x;
import com.disney.wdpro.support.bottombar.a0;
import com.disney.wdpro.support.bottombar.i0;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes26.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u000e\b\u0017\u0018\u0000 #2\u00020\u00012\u00020\u0002:\u0001$B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0019\u0010\b\u001a\u00020\u00072\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0014¢\u0006\u0004\b\b\u0010\tJ\r\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000e\u0010\u000fR\"\u0010\u0011\u001a\u00020\u00108\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R\"\u0010\u0018\u001a\u00020\u00178\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001dR\u001a\u0010\u001e\u001a\u00020\r8\u0014X\u0095\u0004¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010\u000fR\u0016\u0010!\u001a\u00020\n8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b!\u0010\"¨\u0006%"}, d2 = {"Lcom/disney/wdpro/support/activities/d;", "Lcom/disney/wdpro/commons/d;", "Lcom/disney/wdpro/support/activities/b;", "<init>", "()V", "Landroid/os/Bundle;", "savedInstanceState", "", "onCreate", "(Landroid/os/Bundle;)V", "Landroid/widget/FrameLayout;", "getBottomBar", "()Landroid/widget/FrameLayout;", "", "getLayoutResourceId", "()I", "Lcom/disney/wdpro/commons/x;", "time", "Lcom/disney/wdpro/commons/x;", "getTime", "()Lcom/disney/wdpro/commons/x;", "setTime", "(Lcom/disney/wdpro/commons/x;)V", "Lcom/disney/wdpro/support/bottombar/i0;", "navigationBarStrategy", "Lcom/disney/wdpro/support/bottombar/i0;", "getNavigationBarStrategy", "()Lcom/disney/wdpro/support/bottombar/i0;", "setNavigationBarStrategy", "(Lcom/disney/wdpro/support/bottombar/i0;)V", "contentContainerId", "I", "getContentContainerId", "bottomBar", "Landroid/widget/FrameLayout;", "Companion", "a", "disney-support-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public class d extends com.disney.wdpro.commons.d implements b {
    private FrameLayout bottomBar;
    private final int contentContainerId = h70.g.fragment_container;

    @Inject
    public i0 navigationBarStrategy;

    @Inject
    public x time;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    /* JADX INFO: renamed from: com.disney.wdpro.support.activities.d$a, reason: from kotlin metadata */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Lcom/disney/wdpro/support/activities/d$a;", "", "<init>", "()V", "Landroid/app/Activity;", "activity", "Landroid/content/Intent;", "intent", "Lcom/disney/wdpro/aligator/IntentNavigationEntry$b;", "a", "(Landroid/app/Activity;Landroid/content/Intent;)Lcom/disney/wdpro/aligator/IntentNavigationEntry$b;", "disney-support-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        @NotNull
        public final IntentNavigationEntry.b a(@NotNull Activity activity, @NotNull Intent intent) {
            Intrinsics.checkNotNullParameter(activity, "activity");
            Intrinsics.checkNotNullParameter(intent, "intent");
            IntentNavigationEntry.b bVar = new IntentNavigationEntry.b(intent);
            ActivityOptionsCompat activityOptionsCompatMakeSceneTransitionAnimation = ActivityOptionsCompat.makeSceneTransitionAnimation(activity, (FrameLayout) activity.findViewById(h70.g.tabContainer), activity.getString(h70.l.foundationTransitionName));
            Intrinsics.checkNotNullExpressionValue(activityOptionsCompatMakeSceneTransitionAnimation, "makeSceneTransitionAnimation(...)");
            bVar.t(activityOptionsCompatMakeSceneTransitionAnimation);
            return bVar;
        }

        private Companion() {
        }
    }

    @JvmStatic
    @NotNull
    public static final IntentNavigationEntry.b getFoundationNavigation(@NotNull Activity activity, @NotNull Intent intent) {
        return INSTANCE.a(activity, intent);
    }

    @NotNull
    public final FrameLayout getBottomBar() {
        FrameLayout frameLayout = this.bottomBar;
        if (frameLayout != null) {
            return frameLayout;
        }
        Intrinsics.throwUninitializedPropertyAccessException("bottomBar");
        return null;
    }

    protected int getContentContainerId() {
        return this.contentContainerId;
    }

    public int getLayoutResourceId() {
        return h70.i.foundation_base_activity;
    }

    @NotNull
    public final i0 getNavigationBarStrategy() {
        i0 i0Var = this.navigationBarStrategy;
        if (i0Var != null) {
            return i0Var;
        }
        Intrinsics.throwUninitializedPropertyAccessException("navigationBarStrategy");
        return null;
    }

    @NotNull
    public final x getTime() {
        x xVar = this.time;
        if (xVar != null) {
            return xVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("time");
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        getWindow().requestFeature(12);
        super.onCreate(savedInstanceState);
        setContentView(getLayoutResourceId());
        w0.d((ViewGroup) findViewById(R.id.content), true);
        if (savedInstanceState == null) {
            ((com.disney.wdpro.commons.d) this).navigator.o(new FragmentNavigationEntry.b(getNavigationBarStrategy().createFragment()).o(h70.g.tabContainer).m().k());
        }
        View viewFindViewById = findViewById(h70.g.tabContainer);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        this.bottomBar = (FrameLayout) viewFindViewById;
        a0 a0Var = a0.INSTANCE;
        i0.a type = getNavigationBarStrategy().getType();
        ViewGroup viewGroup = (ViewGroup) findViewById(getContentContainerId());
        FrameLayout frameLayout = this.bottomBar;
        FrameLayout frameLayout2 = null;
        if (frameLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bottomBar");
            frameLayout = null;
        }
        a0Var.d(type, viewGroup, frameLayout, this);
        FrameLayout frameLayout3 = this.bottomBar;
        if (frameLayout3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bottomBar");
        } else {
            frameLayout2 = frameLayout3;
        }
        r0.F0(frameLayout2, getString(h70.l.foundationTransitionName));
        Slide slide = new Slide();
        slide.excludeTarget(R.id.statusBarBackground, true);
        slide.setSlideEdge(5);
        getWindow().setEnterTransition(slide);
        getWindow().setAllowEnterTransitionOverlap(true);
    }

    public final void setNavigationBarStrategy(@NotNull i0 i0Var) {
        Intrinsics.checkNotNullParameter(i0Var, "<set-?>");
        this.navigationBarStrategy = i0Var;
    }

    public final void setTime(@NotNull x xVar) {
        Intrinsics.checkNotNullParameter(xVar, "<set-?>");
        this.time = xVar;
    }
}
