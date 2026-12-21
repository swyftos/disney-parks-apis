package com.disney.wdpro.profile_ui.ui.activities.base;

import android.app.Application;
import android.content.ComponentCallbacks2;
import android.content.Intent;
import android.os.Bundle;
import android.transition.Slide;
import android.view.View;
import android.view.Window;
import androidx.core.view.ViewCompat;
import androidx.lifecycle.ViewModelProviders;
import com.couchbase.lite.internal.core.C4Constants;
import com.disney.wdpro.aligator.FragmentNavigationEntry;
import com.disney.wdpro.aligator.NavigationEntry;
import com.disney.wdpro.aligator.Navigator;
import com.disney.wdpro.commons.di.CommonsComponentProvider;
import com.disney.wdpro.profile_ui.ui.activities.ProfileSecondLevelActivity;
import com.disney.wdpro.profile_ui.utils.NavigationUtils;
import com.disney.wdpro.support.R$id;
import com.disney.wdpro.support.R$layout;
import com.disney.wdpro.support.R$string;
import com.disney.wdpro.support.bottombar.BottomBarViewModel;
import com.disney.wdpro.support.bottombar.BottomNavigationFragment;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ProfileFoundationConfig.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\b&\u0018\u00002\u00020\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0019\u0010\b\u001a\u00020\u00072\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0014¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0015¢\u0006\u0004\b\u000b\u0010\fR$\u0010\u000e\u001a\u0004\u0018\u00010\r8\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R\"\u0010\u0015\u001a\u00020\u00148\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001aR\u0014\u0010\u001c\u001a\u00020\u00148VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001b\u0010\u0018R\u0014\u0010 \u001a\u00020\u001d8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001e\u0010\u001fR\u0016\u0010\"\u001a\u0004\u0018\u00010\r8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b!\u0010\u0011R\u0016\u0010&\u001a\u0004\u0018\u00010#8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b$\u0010%¨\u0006'"}, d2 = {"Lcom/disney/wdpro/profile_ui/ui/activities/base/ProfileFoundationConfig;", "Lcom/disney/wdpro/profile_ui/ui/activities/ProfileSecondLevelActivity;", "Lcom/disney/wdpro/profile_ui/ui/activities/base/ScreenBaymaxDesign;", "<init>", "()V", "Landroid/os/Bundle;", "savedInstanceState", "", "onCreate", "(Landroid/os/Bundle;)V", "", "getLayoutResourceId", "()I", "Landroid/view/View;", "bottomBar", "Landroid/view/View;", "getBottomBar", "()Landroid/view/View;", "setBottomBar", "(Landroid/view/View;)V", "Lcom/disney/wdpro/profile_ui/ui/activities/base/ScreenBaymaxDesign$Type;", "screenBaymaxDesign", "Lcom/disney/wdpro/profile_ui/ui/activities/base/ScreenBaymaxDesign$Type;", "getScreenBaymaxDesign", "()Lcom/disney/wdpro/profile_ui/ui/activities/base/ScreenBaymaxDesign$Type;", "setScreenBaymaxDesign", "(Lcom/disney/wdpro/profile_ui/ui/activities/base/ScreenBaymaxDesign$Type;)V", "getScreenDesign", "screenDesign", "Lcom/disney/wdpro/aligator/Navigator;", "getNavigator", "()Lcom/disney/wdpro/aligator/Navigator;", "navigator", "getBottomBarView", "bottomBarView", "Lcom/disney/wdpro/profile_ui/utils/NavigationUtils;", "getSnowballNavigationUtils", "()Lcom/disney/wdpro/profile_ui/utils/NavigationUtils;", "snowballNavigationUtils", "profile-ui_release"}, k = 1, mv = {1, 8, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public abstract class ProfileFoundationConfig extends ProfileSecondLevelActivity implements ScreenBaymaxDesign {
    private View bottomBar;
    private ScreenBaymaxDesign.Type screenBaymaxDesign = ScreenBaymaxDesign.Type.NOT_SET;

    /* JADX INFO: compiled from: ProfileFoundationConfig.kt */
    @Metadata(k = 3, mv = {1, 8, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[ScreenBaymaxDesign.Type.values().length];
            try {
                iArr[ScreenBaymaxDesign.Type.BAYMAX_SCREEN.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[ScreenBaymaxDesign.Type.NOT_SET.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[ScreenBaymaxDesign.Type.NO_BAYMAX_SCREEN.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    @Override // com.disney.wdpro.profile_ui.ui.activities.base.ScreenBaymaxDesign
    public ScreenBaymaxDesign.Type getScreenDesign() {
        return this.screenBaymaxDesign;
    }

    @Override // com.disney.wdpro.profile_ui.ui.activities.base.ScreenBaymaxDesign
    public Navigator getNavigator() {
        Navigator navigator = this.navigator;
        Intrinsics.checkNotNullExpressionValue(navigator, "navigator");
        return navigator;
    }

    @Override // com.disney.wdpro.profile_ui.ui.activities.base.ScreenBaymaxDesign
    public View getBottomBarView() {
        return this.bottomBar;
    }

    @Override // com.disney.wdpro.profile_ui.ui.activities.base.ScreenBaymaxDesign
    public NavigationUtils getSnowballNavigationUtils() {
        return getNavigationUtils();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.disney.wdpro.profile_ui.ui.activities.ProfileSecondLevelActivity, com.disney.wdpro.support.activities.SwipeToDismissWithHeaderActivity, com.disney.wdpro.support.activities.SwipeToDismissWithConfirmPanelActivity, com.disney.wdpro.support.activities.SwipeToDismissActivity, com.disney.wdpro.commons.BaseActivity
    protected void onCreate(Bundle savedInstanceState) {
        HelperBaymaxDesign.Companion companion = HelperBaymaxDesign.INSTANCE;
        Application application = getApplication();
        Intrinsics.checkNotNullExpressionValue(application, "application");
        Intent intent = getIntent();
        Intrinsics.checkNotNullExpressionValue(intent, "intent");
        ScreenBaymaxDesign.Type typeExtractIntentBaymaxDesign = companion.extractIntentBaymaxDesign(application, intent);
        this.screenBaymaxDesign = typeExtractIntentBaymaxDesign;
        int i = WhenMappings.$EnumSwitchMapping$0[typeExtractIntentBaymaxDesign.ordinal()];
        if (i != 1) {
            if (i == 2 || i == 3) {
                super.onCreate(savedInstanceState);
                return;
            }
            return;
        }
        getWindow().requestFeature(12);
        super.onCreate(savedInstanceState);
        if (savedInstanceState == null) {
            this.navigator.navigateTo((NavigationEntry<?>) new FragmentNavigationEntry.Builder(BottomNavigationFragment.Companion.newInstance$default(BottomNavigationFragment.INSTANCE, 0, false, false, 7, null)).withContainerId(R$id.tabContainer).noPush().build2());
        }
        disableSwipe(0.0f);
        this.pullDownBar.setVisibility(8);
        View viewFindViewById = findViewById(R$id.tabContainer);
        this.bottomBar = viewFindViewById;
        Intrinsics.checkNotNull(viewFindViewById);
        ViewCompat.setTransitionName(viewFindViewById, getString(R$string.foundationTransitionName));
        Window window = getWindow();
        Slide slide = new Slide();
        slide.setSlideEdge(5);
        window.setEnterTransition(slide);
        getWindow().setAllowEnterTransitionOverlap(true);
        useThirdLevelAnimationsOnExit();
        ComponentCallbacks2 application2 = getApplication();
        Intrinsics.checkNotNull(application2, "null cannot be cast to non-null type com.disney.wdpro.commons.di.CommonsComponentProvider");
        BottomBarViewModel bottomBarViewModel = (BottomBarViewModel) ViewModelProviders.of(this, ((CommonsComponentProvider) application2).getCommonsComponent().getViewModelFactory()).get(BottomBarViewModel.class);
        ScreenBaymaxDesign.Type type = this.screenBaymaxDesign;
        View view = this.bottomBar;
        Intent intent2 = getIntent();
        Intrinsics.checkNotNullExpressionValue(intent2, "intent");
        companion.updateBottomBarVisibility(type, view, intent2, bottomBarViewModel);
    }

    @Override // com.disney.wdpro.support.activities.SwipeToDismissWithHeaderActivity, com.disney.wdpro.support.activities.SwipeToDismissActivity
    protected int getLayoutResourceId() {
        if (WhenMappings.$EnumSwitchMapping$0[this.screenBaymaxDesign.ordinal()] == 3) {
            return R$layout.activity_swipe_to_dismiss_with_header;
        }
        return R$layout.foundation_activity;
    }
}
