package com.disney.wdpro.support.activities;

import android.R;
import android.os.Bundle;
import android.transition.Slide;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.appcompat.app.AppCompatDelegate;
import androidx.appcompat.app.StackComponentImpl;
import androidx.core.view.ViewCompat;
import androidx.core.view.ViewGroupCompat;
import com.disney.wdpro.aligator.FragmentNavigationEntry;
import com.disney.wdpro.aligator.ScreenType;
import com.disney.wdpro.analytics.AnalyticsHelper;
import com.disney.wdpro.commons.BaseActivity;
import com.disney.wdpro.commons.Time;
import com.disney.wdpro.support.bottombar.BottomNavigationFragment;
import java.util.LinkedHashMap;
import java.util.Map;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: FoundationStackActivity.kt */
/* JADX INFO: loaded from: aulani-dex\classes5.dex */
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\b&\u0018\u00002\u00020\u00012\u00020\u0002B\u0005¢\u0006\u0002\u0010\u0003J\b\u0010\u0010\u001a\u00020\u0011H\u0002J\b\u0010\u0012\u001a\u00020\u0011H\u0016J\u0006\u0010\u0013\u001a\u00020\u0005J\b\u0010\u0014\u001a\u00020\u0015H\u0016J\b\u0010\u0016\u001a\u00020\u0017H\u0016J\u0006\u0010\u0018\u001a\u00020\u0019J\b\u0010\u001a\u001a\u00020\u0007H\u0016J\b\u0010\u001b\u001a\u00020\u0011H\u0016J\u0012\u0010\u001c\u001a\u00020\u00112\b\u0010\u001d\u001a\u0004\u0018\u00010\u001eH\u0014J\b\u0010\u001f\u001a\u00020 H\u0016J\u0012\u0010!\u001a\u00020\u00112\b\u0010\u001d\u001a\u0004\u0018\u00010\u001eH\u0002J\b\u0010\"\u001a\u00020 H\u0016R\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082.¢\u0006\u0002\n\u0000R\u001e\u0010\n\u001a\u00020\u000b8\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000f¨\u0006#"}, d2 = {"Lcom/disney/wdpro/support/activities/FoundationStackActivity;", "Lcom/disney/wdpro/commons/BaseActivity;", "Lcom/disney/wdpro/support/activities/ActivityType;", "()V", "bottomBar", "Landroid/widget/FrameLayout;", "screenType", "Lcom/disney/wdpro/aligator/ScreenType;", "stackComponentImpl", "Landroidx/appcompat/app/StackComponentImpl;", "time", "Lcom/disney/wdpro/commons/Time;", "getTime", "()Lcom/disney/wdpro/commons/Time;", "setTime", "(Lcom/disney/wdpro/commons/Time;)V", "fetchScreenType", "", "finish", "getBottomBar", "getDelegate", "Landroidx/appcompat/app/AppCompatDelegate;", "getLayoutResourceId", "", "getStackComponent", "Lcom/disney/wdpro/support/activities/StackComponent;", "getType", "onBackPressed", "onCreate", "savedInstanceState", "Landroid/os/Bundle;", "overlapToolbar", "", "setupFoundation", "useThirdLevelAnimation", "disney-support-lib_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public abstract class FoundationStackActivity extends BaseActivity implements ActivityType {
    public Map<Integer, View> _$_findViewCache = new LinkedHashMap();
    private FrameLayout bottomBar;
    private ScreenType screenType;
    private StackComponentImpl stackComponentImpl;

    @Inject
    public Time time;

    /* JADX INFO: compiled from: FoundationStackActivity.kt */
    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[ScreenType.values().length];
            try {
                iArr[ScreenType.STACK.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[ScreenType.FOUNDATION.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public void _$_clearFindViewByIdCache() {
        this._$_findViewCache.clear();
    }

    public View _$_findCachedViewById(int i) {
        Map<Integer, View> map = this._$_findViewCache;
        View view = map.get(Integer.valueOf(i));
        if (view != null) {
            return view;
        }
        View viewFindViewById = findViewById(i);
        if (viewFindViewById == null) {
            return null;
        }
        map.put(Integer.valueOf(i), viewFindViewById);
        return viewFindViewById;
    }

    public boolean overlapToolbar() {
        return false;
    }

    public boolean useThirdLevelAnimation() {
        return true;
    }

    public final Time getTime() {
        Time time = this.time;
        if (time != null) {
            return time;
        }
        Intrinsics.throwUninitializedPropertyAccessException("time");
        return null;
    }

    public final void setTime(Time time) {
        Intrinsics.checkNotNullParameter(time, "<set-?>");
        this.time = time;
    }

    protected void onCreate(Bundle savedInstanceState) {
        fetchScreenType();
        ScreenType screenType = this.screenType;
        StackComponentImpl stackComponentImpl = null;
        if (screenType == null) {
            Intrinsics.throwUninitializedPropertyAccessException("screenType");
            screenType = null;
        }
        if (screenType == ScreenType.FOUNDATION) {
            getWindow().requestFeature(12);
        }
        super.onCreate(savedInstanceState);
        setContentView(getLayoutResourceId());
        ScreenType screenType2 = this.screenType;
        if (screenType2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("screenType");
            screenType2 = null;
        }
        int i = WhenMappings.$EnumSwitchMapping$0[screenType2.ordinal()];
        if (i != 1) {
            if (i != 2) {
                return;
            }
            setupFoundation(savedInstanceState);
            return;
        }
        StackComponentImpl stackComponentImpl2 = this.stackComponentImpl;
        if (stackComponentImpl2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("stackComponentImpl");
        } else {
            stackComponentImpl = stackComponentImpl2;
        }
        AnalyticsHelper analyticsHelper = ((BaseActivity) this).analyticsHelper;
        Intrinsics.checkNotNullExpressionValue(analyticsHelper, "analyticsHelper");
        stackComponentImpl.setAnalyticsHelper(analyticsHelper);
    }

    private final void setupFoundation(Bundle savedInstanceState) {
        ViewGroupCompat.setTransitionGroup((ViewGroup) findViewById(R.id.content), true);
        if (savedInstanceState == null) {
            ((BaseActivity) this).navigator.navigateTo(new FragmentNavigationEntry.Builder(BottomNavigationFragment.Companion.newInstance$default(BottomNavigationFragment.INSTANCE, 0, false, false, 7, null)).withContainerId(com.disney.wdpro.support.R.id.tabContainer).noPush().build());
        }
        FrameLayout frameLayout = (FrameLayout) findViewById(com.disney.wdpro.support.R.id.tabContainer);
        ViewCompat.setTransitionName(frameLayout, getString(com.disney.wdpro.support.R.string.foundationTransitionName));
        Slide slide = new Slide();
        slide.excludeTarget(R.id.statusBarBackground, true);
        slide.setSlideEdge(5);
        getWindow().setEnterTransition(slide);
        getWindow().setAllowEnterTransitionOverlap(true);
        this.bottomBar = frameLayout;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public AppCompatDelegate getDelegate() throws NoWhenBranchMatchedException {
        if (getIntent() != null) {
            fetchScreenType();
            ScreenType screenType = this.screenType;
            AppCompatDelegate appCompatDelegate = null;
            if (screenType == null) {
                Intrinsics.throwUninitializedPropertyAccessException("screenType");
                screenType = null;
            }
            int i = WhenMappings.$EnumSwitchMapping$0[screenType.ordinal()];
            if (i != 1) {
                if (i == 2) {
                    return super.getDelegate();
                }
                throw new NoWhenBranchMatchedException();
            }
            if (this.stackComponentImpl == null) {
                AppCompatDelegate delegate = super.getDelegate();
                Intrinsics.checkNotNullExpressionValue(delegate, "super.getDelegate()");
                this.stackComponentImpl = new StackComponentImpl(this, delegate, useThirdLevelAnimation(), overlapToolbar());
            }
            AppCompatDelegate appCompatDelegate2 = this.stackComponentImpl;
            if (appCompatDelegate2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("stackComponentImpl");
            } else {
                appCompatDelegate = appCompatDelegate2;
            }
            return appCompatDelegate;
        }
        return super.getDelegate();
    }

    private final void fetchScreenType() {
        if (this.screenType == null) {
            ScreenType serializableExtra = getIntent().getSerializableExtra("aligator_extra_activity_type");
            ScreenType screenType = serializableExtra instanceof ScreenType ? serializableExtra : null;
            if (screenType == null) {
                screenType = ScreenType.FOUNDATION;
            }
            this.screenType = screenType;
        }
    }

    public void onBackPressed() {
        ScreenType screenType = this.screenType;
        StackComponentImpl stackComponentImpl = null;
        if (screenType == null) {
            Intrinsics.throwUninitializedPropertyAccessException("screenType");
            screenType = null;
        }
        int i = WhenMappings.$EnumSwitchMapping$0[screenType.ordinal()];
        if (i != 1) {
            if (i != 2) {
                return;
            }
            super.onBackPressed();
        } else {
            StackComponentImpl stackComponentImpl2 = this.stackComponentImpl;
            if (stackComponentImpl2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("stackComponentImpl");
            } else {
                stackComponentImpl = stackComponentImpl2;
            }
            stackComponentImpl.onBackPressed();
        }
    }

    @Override // com.disney.wdpro.support.activities.ActivityType
    public ScreenType getType() {
        ScreenType screenType = this.screenType;
        if (screenType != null) {
            return screenType;
        }
        Intrinsics.throwUninitializedPropertyAccessException("screenType");
        return null;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public int getLayoutResourceId() throws NoWhenBranchMatchedException {
        ScreenType screenType = this.screenType;
        if (screenType == null) {
            Intrinsics.throwUninitializedPropertyAccessException("screenType");
            screenType = null;
        }
        int i = WhenMappings.$EnumSwitchMapping$0[screenType.ordinal()];
        if (i == 1) {
            return com.disney.wdpro.support.R.layout.activity_stack;
        }
        if (i == 2) {
            return com.disney.wdpro.support.R.layout.foundation_base_activity;
        }
        throw new NoWhenBranchMatchedException();
    }

    public final FrameLayout getBottomBar() {
        FrameLayout frameLayout = this.bottomBar;
        if (frameLayout != null) {
            return frameLayout;
        }
        throw new UnsupportedOperationException("Screen type is not FOUNDATION");
    }

    public final StackComponent getStackComponent() {
        StackComponentImpl stackComponentImpl = this.stackComponentImpl;
        if (stackComponentImpl == null) {
            Intrinsics.throwUninitializedPropertyAccessException("stackComponentImpl");
            stackComponentImpl = null;
        }
        return (StackComponent) stackComponentImpl;
    }

    public void finish() {
        super.finish();
        StackComponentImpl stackComponentImpl = this.stackComponentImpl;
        if (stackComponentImpl != null) {
            if (stackComponentImpl == null) {
                Intrinsics.throwUninitializedPropertyAccessException("stackComponentImpl");
                stackComponentImpl = null;
            }
            stackComponentImpl.finish();
        }
    }
}
