package com.disney.wdpro.support.activities;

import android.os.Bundle;
import android.transition.Slide;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.core.view.q0;
import com.disney.wdpro.aligator.FragmentNavigationEntry;
import com.disney.wdpro.commons.x;
import javax.inject.Inject;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ln0.a0;
import ln0.i0;

/* JADX INFO: loaded from: hkdl-dex\classes9.dex */
@Deprecated(message = "this class is no longer maintained. Please use {@link FoundationStackActivity} instead")
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u000e\b\u0017\u0018\u0000 #2\u00020\u00012\u00020\u0002:\u0001$B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0019\u0010\b\u001a\u00020\u00072\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0014¢\u0006\u0004\b\b\u0010\tJ\r\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u000e\u001a\u00020\rH\u0014¢\u0006\u0004\b\u000e\u0010\u000fR\"\u0010\u0011\u001a\u00020\u00108\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R\"\u0010\u0018\u001a\u00020\u00178\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001dR\u001a\u0010\u001e\u001a\u00020\r8\u0014X\u0095\u0004¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010\u000fR\u0016\u0010!\u001a\u00020\n8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b!\u0010\"¨\u0006%"}, d2 = {"Lcom/disney/wdpro/support/activities/a;", "Lcom/disney/wdpro/support/activities/t;", "Lcom/disney/wdpro/support/activities/b;", "<init>", "()V", "Landroid/os/Bundle;", "savedInstanceState", "", "onCreate", "(Landroid/os/Bundle;)V", "Landroid/widget/FrameLayout;", "getBottomBar", "()Landroid/widget/FrameLayout;", "", "getLayoutResourceId", "()I", "Lcom/disney/wdpro/commons/x;", "time", "Lcom/disney/wdpro/commons/x;", "getTime", "()Lcom/disney/wdpro/commons/x;", "setTime", "(Lcom/disney/wdpro/commons/x;)V", "Ls70/i0;", "navigationBarStrategy", "Ls70/i0;", "getNavigationBarStrategy", "()Ls70/i0;", "setNavigationBarStrategy", "(Ls70/i0;)V", "contentContainerId", "I", "getContentContainerId", "bottomBar", "Landroid/widget/FrameLayout;", "Companion", "a", "disney-support-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public class a extends t implements b {
    private FrameLayout bottomBar;
    private final int contentContainerId = j70.g.fragment_container;

    @Inject
    public i0 navigationBarStrategy;

    @Inject
    public x time;
    public static final int $stable = 8;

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

    @Override // com.disney.wdpro.support.activities.t, com.disney.wdpro.support.activities.p
    protected int getLayoutResourceId() {
        return j70.i.foundation_activity;
    }

    public final i0 getNavigationBarStrategy() {
        i0 i0Var = this.navigationBarStrategy;
        if (i0Var != null) {
            return i0Var;
        }
        Intrinsics.throwUninitializedPropertyAccessException("navigationBarStrategy");
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.disney.wdpro.support.activities.t, com.disney.wdpro.support.activities.r, com.disney.wdpro.support.activities.p
    protected void onCreate(Bundle savedInstanceState) {
        getWindow().requestFeature(12);
        super.onCreate(savedInstanceState);
        if (savedInstanceState == null) {
            ((com.disney.wdpro.commons.d) this).navigator.o(new FragmentNavigationEntry.b(getNavigationBarStrategy().createFragment()).o(j70.g.tabContainer).m().k());
        }
        disableSwipe(0.0f);
        this.pullDownBar.setVisibility(8);
        View viewFindViewById = findViewById(j70.g.tabContainer);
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
        q0.C0(frameLayout2, getString(j70.l.foundationTransitionName));
        Slide slide = new Slide();
        slide.setSlideEdge(5);
        getWindow().setEnterTransition(slide);
        getWindow().setAllowEnterTransitionOverlap(true);
        useThirdLevelAnimationsOnExit();
    }
}
