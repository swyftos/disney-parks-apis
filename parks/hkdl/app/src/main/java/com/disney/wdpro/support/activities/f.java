package com.disney.wdpro.support.activities;

import android.R;
import android.os.Bundle;
import android.transition.Slide;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.appcompat.app.v;
import androidx.core.view.q0;
import androidx.core.view.v0;
import com.disney.wdpro.aligator.FragmentNavigationEntry;
import com.disney.wdpro.commons.x;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import ln0.a0;
import ln0.i0;

/* JADX INFO: loaded from: hkdl-dex\classes9.dex */
@Metadata(d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0003\b'\u0018\u00002\u00020\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0019\u0010\b\u001a\u00020\u00072\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0002¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\n\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\n\u0010\u0004J\u0019\u0010\u000b\u001a\u00020\u00072\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0014¢\u0006\u0004\b\u000b\u0010\tJ\u000f\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\fH\u0016¢\u0006\u0004\b\u000f\u0010\u000eJ\u000f\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u0013\u0010\u0004J\u000f\u0010\u0015\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0018\u001a\u00020\u0017H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\r\u0010\u001b\u001a\u00020\u001a¢\u0006\u0004\b\u001b\u0010\u001cJ\r\u0010\u001e\u001a\u00020\u001d¢\u0006\u0004\b\u001e\u0010\u001fJ\u000f\u0010 \u001a\u00020\u0007H\u0016¢\u0006\u0004\b \u0010\u0004R\"\u0010\"\u001a\u00020!8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010%\"\u0004\b&\u0010'R\"\u0010)\u001a\u00020(8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b)\u0010*\u001a\u0004\b+\u0010,\"\u0004\b-\u0010.R\u0016\u0010/\u001a\u00020\u00148\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b/\u00100R\u001a\u00101\u001a\u00020\u00178\u0014X\u0095\u0004¢\u0006\f\n\u0004\b1\u00102\u001a\u0004\b3\u0010\u0019R\u0018\u00104\u001a\u0004\u0018\u00010\u001a8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b4\u00105R\u0016\u00107\u001a\u0002068\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b7\u00108¨\u00069"}, d2 = {"Lcom/disney/wdpro/support/activities/f;", "Lcom/disney/wdpro/commons/d;", "", "<init>", "()V", "Landroid/os/Bundle;", "savedInstanceState", "", "setupFoundation", "(Landroid/os/Bundle;)V", "fetchScreenType", "onCreate", "", "useThirdLevelAnimation", "()Z", "overlapToolbar", "Landroidx/appcompat/app/g;", "getDelegate", "()Landroidx/appcompat/app/g;", "onBackPressed", "Lcom/disney/wdpro/aligator/d;", "getType", "()Lcom/disney/wdpro/aligator/d;", "", "getLayoutResourceId", "()I", "Landroid/widget/FrameLayout;", "getBottomBar", "()Landroid/widget/FrameLayout;", "Lcom/disney/wdpro/support/activities/n;", "getStackComponent", "()Lcom/disney/wdpro/support/activities/n;", "finish", "Lcom/disney/wdpro/commons/x;", "time", "Lcom/disney/wdpro/commons/x;", "getTime", "()Lcom/disney/wdpro/commons/x;", "setTime", "(Lcom/disney/wdpro/commons/x;)V", "Ls70/i0;", "navigationBarStrategy", "Ls70/i0;", "getNavigationBarStrategy", "()Ls70/i0;", "setNavigationBarStrategy", "(Ls70/i0;)V", "screenType", "Lcom/disney/wdpro/aligator/d;", "contentContainerId", "I", "getContentContainerId", "bottomBar", "Landroid/widget/FrameLayout;", "Landroidx/appcompat/app/v;", "stackComponentImpl", "Landroidx/appcompat/app/v;", "disney-support-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public abstract class f extends com.disney.wdpro.commons.d {
    public static final int $stable = 8;
    private FrameLayout bottomBar;
    private final int contentContainerId = j70.g.fragment_container;

    @Inject
    public i0 navigationBarStrategy;
    private com.disney.wdpro.aligator.d screenType;
    private v stackComponentImpl;

    @Inject
    public x time;

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class a {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[com.disney.wdpro.aligator.d.values().length];
            try {
                iArr[com.disney.wdpro.aligator.d.STACK.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[com.disney.wdpro.aligator.d.FOUNDATION.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void fetchScreenType() {
        if (this.screenType == null) {
            com.disney.wdpro.aligator.d serializableExtra = getIntent().getSerializableExtra("aligator_extra_activity_type");
            com.disney.wdpro.aligator.d dVar = serializableExtra instanceof com.disney.wdpro.aligator.d ? serializableExtra : null;
            if (dVar == null) {
                dVar = com.disney.wdpro.aligator.d.FOUNDATION;
            }
            this.screenType = dVar;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void setupFoundation(Bundle savedInstanceState) {
        v0.d((ViewGroup) findViewById(R.id.content), true);
        if (savedInstanceState == null) {
            ((com.disney.wdpro.commons.d) this).navigator.o(new FragmentNavigationEntry.b(getNavigationBarStrategy().createFragment()).o(j70.g.tabContainer).m().k());
        }
        FrameLayout frameLayout = (FrameLayout) findViewById(j70.g.tabContainer);
        q0.C0(frameLayout, getString(j70.l.foundationTransitionName));
        Slide slide = new Slide();
        slide.excludeTarget(R.id.statusBarBackground, true);
        slide.excludeTarget(R.id.navigationBarBackground, true);
        slide.setSlideEdge(5);
        getWindow().setEnterTransition(slide);
        getWindow().setAllowEnterTransitionOverlap(true);
        if (frameLayout != null) {
            a0.INSTANCE.d(getNavigationBarStrategy().getType(), (ViewGroup) findViewById(getContentContainerId()), frameLayout, this);
        } else {
            frameLayout = null;
        }
        this.bottomBar = frameLayout;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void finish() {
        super/*android.app.Activity*/.finish();
        v vVar = this.stackComponentImpl;
        if (vVar != null) {
            if (vVar == null) {
                Intrinsics.throwUninitializedPropertyAccessException("stackComponentImpl");
                vVar = null;
            }
            vVar.b0();
        }
    }

    public final FrameLayout getBottomBar() {
        FrameLayout frameLayout = this.bottomBar;
        if (frameLayout != null) {
            return frameLayout;
        }
        throw new UnsupportedOperationException("Screen type is not FOUNDATION");
    }

    protected int getContentContainerId() {
        return this.contentContainerId;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: Multi-variable type inference failed */
    public androidx.appcompat.app.g getDelegate() throws NoWhenBranchMatchedException {
        if (getIntent() == null) {
            return super/*androidx.appcompat.app.d*/.getDelegate();
        }
        fetchScreenType();
        Enum r0 = this.screenType;
        if (r0 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("screenType");
            r0 = null;
        }
        int i = a.$EnumSwitchMapping$0[r0.ordinal()];
        if (i != 1) {
            if (i == 2) {
                return super/*androidx.appcompat.app.d*/.getDelegate();
            }
            throw new NoWhenBranchMatchedException();
        }
        if (this.stackComponentImpl == null) {
            androidx.appcompat.app.g delegate = super/*androidx.appcompat.app.d*/.getDelegate();
            Intrinsics.checkNotNullExpressionValue(delegate, "getDelegate(...)");
            this.stackComponentImpl = new v(this, delegate, useThirdLevelAnimation(), overlapToolbar());
        }
        v vVar = this.stackComponentImpl;
        if (vVar != null) {
            return vVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("stackComponentImpl");
        return null;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public int getLayoutResourceId() throws NoWhenBranchMatchedException {
        Enum r1 = this.screenType;
        if (r1 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("screenType");
            r1 = null;
        }
        int i = a.$EnumSwitchMapping$0[r1.ordinal()];
        if (i == 1) {
            return j70.i.activity_stack;
        }
        if (i == 2) {
            return j70.i.foundation_base_activity;
        }
        throw new NoWhenBranchMatchedException();
    }

    public final i0 getNavigationBarStrategy() {
        i0 i0Var = this.navigationBarStrategy;
        if (i0Var != null) {
            return i0Var;
        }
        Intrinsics.throwUninitializedPropertyAccessException("navigationBarStrategy");
        return null;
    }

    public final n getStackComponent() {
        v vVar = this.stackComponentImpl;
        if (vVar != null) {
            return vVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("stackComponentImpl");
        return null;
    }

    public final x getTime() {
        x xVar = this.time;
        if (xVar != null) {
            return xVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("time");
        return null;
    }

    public com.disney.wdpro.aligator.d getType() {
        com.disney.wdpro.aligator.d dVar = this.screenType;
        if (dVar != null) {
            return dVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("screenType");
        return null;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public void onBackPressed() throws NoWhenBranchMatchedException {
        Enum r0 = this.screenType;
        v vVar = null;
        if (r0 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("screenType");
            r0 = null;
        }
        int i = a.$EnumSwitchMapping$0[r0.ordinal()];
        if (i != 1) {
            if (i != 2) {
                throw new NoWhenBranchMatchedException();
            }
            super/*androidx.activity.s*/.onBackPressed();
        } else {
            v vVar2 = this.stackComponentImpl;
            if (vVar2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("stackComponentImpl");
            } else {
                vVar = vVar2;
            }
            vVar.d0();
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: Multi-variable type inference failed */
    public void onCreate(Bundle savedInstanceState) throws NoWhenBranchMatchedException {
        fetchScreenType();
        com.disney.wdpro.aligator.d dVar = this.screenType;
        v vVar = null;
        if (dVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("screenType");
            dVar = null;
        }
        if (dVar == com.disney.wdpro.aligator.d.FOUNDATION) {
            getWindow().requestFeature(12);
        }
        super.onCreate(savedInstanceState);
        setContentView(getLayoutResourceId());
        Enum r0 = this.screenType;
        if (r0 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("screenType");
            r0 = null;
        }
        int i = a.$EnumSwitchMapping$0[r0.ordinal()];
        if (i != 1) {
            if (i != 2) {
                throw new NoWhenBranchMatchedException();
            }
            setupFoundation(savedInstanceState);
            return;
        }
        v vVar2 = this.stackComponentImpl;
        if (vVar2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("stackComponentImpl");
        } else {
            vVar = vVar2;
        }
        qm.j jVar = ((com.disney.wdpro.commons.d) this).analyticsHelper;
        Intrinsics.checkNotNullExpressionValue(jVar, "analyticsHelper");
        vVar.f0(jVar);
    }

    public boolean overlapToolbar() {
        return false;
    }

    public final void setNavigationBarStrategy(i0 i0Var) {
        Intrinsics.checkNotNullParameter(i0Var, "<set-?>");
        this.navigationBarStrategy = i0Var;
    }

    public final void setTime(x xVar) {
        Intrinsics.checkNotNullParameter(xVar, "<set-?>");
        this.time = xVar;
    }

    public boolean useThirdLevelAnimation() {
        return true;
    }
}
