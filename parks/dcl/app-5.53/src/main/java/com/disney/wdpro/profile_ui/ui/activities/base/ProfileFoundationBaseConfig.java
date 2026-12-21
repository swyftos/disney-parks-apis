package com.disney.wdpro.profile_ui.ui.activities.base;

import android.app.Application;
import android.content.ComponentCallbacks2;
import android.content.Context;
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
import com.disney.wdpro.commons.BaseActivity;
import com.disney.wdpro.commons.di.CommonsComponentProvider;
import com.disney.wdpro.profile_ui.di.ProfileComponent;
import com.disney.wdpro.profile_ui.di.ProfileUIComponentProvider;
import com.disney.wdpro.profile_ui.manager.ProfileManager;
import com.disney.wdpro.profile_ui.manager.ProfilePluginProvider;
import com.disney.wdpro.profile_ui.utils.NavigationUtils;
import com.disney.wdpro.profile_ui.utils.SharedTransitionHelper;
import com.disney.wdpro.support.R$id;
import com.disney.wdpro.support.R$layout;
import com.disney.wdpro.support.R$string;
import com.disney.wdpro.support.accessibility.AccessibilityListener;
import com.disney.wdpro.support.bottombar.BottomBarViewModel;
import com.disney.wdpro.support.bottombar.BottomNavigationFragment;
import com.disney.wdpro.support.widget.SnowballHeader;
import com.disney.wdpro.support.widget.SnowballHeaderActionsListener;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: ProfileFoundationBaseConfig.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
@Metadata(d1 = {"\u0000n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\t\b&\u0018\u0000 M2\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u0004:\u0001MB\u0007¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H&¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\n\u001a\u00020\u0007H&¢\u0006\u0004\b\n\u0010\tJ\u000f\u0010\u000b\u001a\u00020\u0007H&¢\u0006\u0004\b\u000b\u0010\tJ\u0019\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fH\u0014¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\u0007H\u0017¢\u0006\u0004\b\u0011\u0010\tR$\u0010\u0013\u001a\u0004\u0018\u00010\u00128\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R\"\u0010\u001a\u001a\u00020\u00198\u0004@\u0004X\u0084.¢\u0006\u0012\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001fR$\u0010!\u001a\u0004\u0018\u00010 8\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010$\"\u0004\b%\u0010&R\"\u0010(\u001a\u00020'8\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\b(\u0010)\u001a\u0004\b*\u0010+\"\u0004\b,\u0010-R\"\u0010/\u001a\u00020.8\u0004@\u0004X\u0084.¢\u0006\u0012\n\u0004\b/\u00100\u001a\u0004\b1\u00102\"\u0004\b3\u00104R\"\u00106\u001a\u0002058\u0004@\u0004X\u0084.¢\u0006\u0012\n\u0004\b6\u00107\u001a\u0004\b8\u00109\"\u0004\b:\u0010;R\"\u0010=\u001a\u00020<8\u0004@\u0004X\u0084.¢\u0006\u0012\n\u0004\b=\u0010>\u001a\u0004\b?\u0010@\"\u0004\bA\u0010BR\u0014\u0010D\u001a\u00020'8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bC\u0010+R\u0014\u0010H\u001a\u00020E8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bF\u0010GR\u0016\u0010J\u001a\u0004\u0018\u00010\u00128VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bI\u0010\u0016R\u0016\u0010L\u001a\u0004\u0018\u00010 8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bK\u0010$¨\u0006N"}, d2 = {"Lcom/disney/wdpro/profile_ui/ui/activities/base/ProfileFoundationBaseConfig;", "Lcom/disney/wdpro/commons/BaseActivity;", "Lcom/disney/wdpro/support/widget/SnowballHeaderActionsListener;", "Lcom/disney/wdpro/support/accessibility/AccessibilityListener;", "Lcom/disney/wdpro/profile_ui/ui/activities/base/ScreenBaymaxDesign;", "<init>", "()V", "", "getTitleResourceId", "()I", "getTitleContentDescriptionResourceId", "getAccessibilityScreenNameResId", "Landroid/os/Bundle;", "savedInstanceState", "", "onCreate", "(Landroid/os/Bundle;)V", "getLayoutResourceId", "Landroid/view/View;", "bottomBar", "Landroid/view/View;", "getBottomBar", "()Landroid/view/View;", "setBottomBar", "(Landroid/view/View;)V", "Lcom/disney/wdpro/profile_ui/utils/SharedTransitionHelper;", "transitionHelper", "Lcom/disney/wdpro/profile_ui/utils/SharedTransitionHelper;", "getTransitionHelper", "()Lcom/disney/wdpro/profile_ui/utils/SharedTransitionHelper;", "setTransitionHelper", "(Lcom/disney/wdpro/profile_ui/utils/SharedTransitionHelper;)V", "Lcom/disney/wdpro/profile_ui/utils/NavigationUtils;", "navigationUtils", "Lcom/disney/wdpro/profile_ui/utils/NavigationUtils;", "getNavigationUtils", "()Lcom/disney/wdpro/profile_ui/utils/NavigationUtils;", "setNavigationUtils", "(Lcom/disney/wdpro/profile_ui/utils/NavigationUtils;)V", "Lcom/disney/wdpro/profile_ui/ui/activities/base/ScreenBaymaxDesign$Type;", "screenBaymaxDesign", "Lcom/disney/wdpro/profile_ui/ui/activities/base/ScreenBaymaxDesign$Type;", "getScreenBaymaxDesign", "()Lcom/disney/wdpro/profile_ui/ui/activities/base/ScreenBaymaxDesign$Type;", "setScreenBaymaxDesign", "(Lcom/disney/wdpro/profile_ui/ui/activities/base/ScreenBaymaxDesign$Type;)V", "Lcom/disney/wdpro/support/widget/SnowballHeader;", "snowballHeader", "Lcom/disney/wdpro/support/widget/SnowballHeader;", "getSnowballHeader", "()Lcom/disney/wdpro/support/widget/SnowballHeader;", "setSnowballHeader", "(Lcom/disney/wdpro/support/widget/SnowballHeader;)V", "Lcom/disney/wdpro/profile_ui/manager/ProfilePluginProvider;", "profilePluginProvider", "Lcom/disney/wdpro/profile_ui/manager/ProfilePluginProvider;", "getProfilePluginProvider", "()Lcom/disney/wdpro/profile_ui/manager/ProfilePluginProvider;", "setProfilePluginProvider", "(Lcom/disney/wdpro/profile_ui/manager/ProfilePluginProvider;)V", "Lcom/disney/wdpro/profile_ui/manager/ProfileManager;", "profileManager", "Lcom/disney/wdpro/profile_ui/manager/ProfileManager;", "getProfileManager", "()Lcom/disney/wdpro/profile_ui/manager/ProfileManager;", "setProfileManager", "(Lcom/disney/wdpro/profile_ui/manager/ProfileManager;)V", "getScreenDesign", "screenDesign", "Lcom/disney/wdpro/aligator/Navigator;", "getNavigator", "()Lcom/disney/wdpro/aligator/Navigator;", "navigator", "getBottomBarView", "bottomBarView", "getSnowballNavigationUtils", "snowballNavigationUtils", "Companion", "profile-ui_release"}, k = 1, mv = {1, 8, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public abstract class ProfileFoundationBaseConfig extends BaseActivity implements SnowballHeaderActionsListener, AccessibilityListener, ScreenBaymaxDesign {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private View bottomBar;
    private NavigationUtils navigationUtils;
    protected ProfileManager profileManager;
    protected ProfilePluginProvider profilePluginProvider;
    private ScreenBaymaxDesign.Type screenBaymaxDesign = ScreenBaymaxDesign.Type.NOT_SET;
    protected SnowballHeader snowballHeader;
    protected SharedTransitionHelper transitionHelper;

    /* JADX INFO: compiled from: ProfileFoundationBaseConfig.kt */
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

    public abstract int getAccessibilityScreenNameResId();

    public abstract int getTitleContentDescriptionResourceId();

    public abstract int getTitleResourceId();

    protected final SharedTransitionHelper getTransitionHelper() {
        SharedTransitionHelper sharedTransitionHelper = this.transitionHelper;
        if (sharedTransitionHelper != null) {
            return sharedTransitionHelper;
        }
        Intrinsics.throwUninitializedPropertyAccessException("transitionHelper");
        return null;
    }

    protected final void setTransitionHelper(SharedTransitionHelper sharedTransitionHelper) {
        Intrinsics.checkNotNullParameter(sharedTransitionHelper, "<set-?>");
        this.transitionHelper = sharedTransitionHelper;
    }

    protected final ScreenBaymaxDesign.Type getScreenBaymaxDesign() {
        return this.screenBaymaxDesign;
    }

    protected final SnowballHeader getSnowballHeader() {
        SnowballHeader snowballHeader = this.snowballHeader;
        if (snowballHeader != null) {
            return snowballHeader;
        }
        Intrinsics.throwUninitializedPropertyAccessException("snowballHeader");
        return null;
    }

    protected final void setSnowballHeader(SnowballHeader snowballHeader) {
        Intrinsics.checkNotNullParameter(snowballHeader, "<set-?>");
        this.snowballHeader = snowballHeader;
    }

    protected final void setProfilePluginProvider(ProfilePluginProvider profilePluginProvider) {
        Intrinsics.checkNotNullParameter(profilePluginProvider, "<set-?>");
        this.profilePluginProvider = profilePluginProvider;
    }

    protected final ProfileManager getProfileManager() {
        ProfileManager profileManager = this.profileManager;
        if (profileManager != null) {
            return profileManager;
        }
        Intrinsics.throwUninitializedPropertyAccessException("profileManager");
        return null;
    }

    protected final void setProfileManager(ProfileManager profileManager) {
        Intrinsics.checkNotNullParameter(profileManager, "<set-?>");
        this.profileManager = profileManager;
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
        return this.navigationUtils;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.disney.wdpro.commons.BaseActivity
    protected void onCreate(Bundle savedInstanceState) {
        HelperBaymaxDesign.Companion companion = HelperBaymaxDesign.INSTANCE;
        Application application = getApplication();
        Intrinsics.checkNotNullExpressionValue(application, "application");
        Intent intent = getIntent();
        Intrinsics.checkNotNullExpressionValue(intent, "intent");
        this.screenBaymaxDesign = companion.extractIntentBaymaxDesign(application, intent);
        ComponentCallbacks2 application2 = getApplication();
        Intrinsics.checkNotNull(application2, "null cannot be cast to non-null type com.disney.wdpro.profile_ui.di.ProfileUIComponentProvider");
        ProfileComponent profileUiComponent = ((ProfileUIComponentProvider) application2).getProfileUiComponent();
        setProfilePluginProvider(profileUiComponent.getProfilePluginProvider());
        setProfileManager(profileUiComponent.getProfileManager());
        int i = WhenMappings.$EnumSwitchMapping$0[this.screenBaymaxDesign.ordinal()];
        if (i != 1) {
            if (i == 2 || i == 3) {
                setTransitionHelper(companion.initSharedTransitionHelper(this));
                SharedTransitionHelper transitionHelper = getTransitionHelper();
                Navigator navigator = this.navigator;
                Intrinsics.checkNotNullExpressionValue(navigator, "navigator");
                this.navigationUtils = new NavigationUtils(this, transitionHelper, navigator);
                super.onCreate(savedInstanceState);
                setContentView(getLayoutResourceId());
                View viewFindViewById = findViewById(R$id.snowball_header);
                Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(R.id.snowball_header)");
                setSnowballHeader((SnowballHeader) viewFindViewById);
                setScreenTitle(getString(getTitleResourceId()));
                setScreenTitleContentDescription(getString(getTitleContentDescriptionResourceId()));
                announceScreenName(getString(getAccessibilityScreenNameResId()));
                return;
            }
            return;
        }
        getWindow().requestFeature(12);
        super.onCreate(savedInstanceState);
        setContentView(getLayoutResourceId());
        View viewFindViewById2 = findViewById(R$id.snowball_header);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(R.id.snowball_header)");
        setSnowballHeader((SnowballHeader) viewFindViewById2);
        if (savedInstanceState == null) {
            this.navigator.navigateTo((NavigationEntry<?>) new FragmentNavigationEntry.Builder(BottomNavigationFragment.Companion.newInstance$default(BottomNavigationFragment.INSTANCE, 0, false, false, 7, null)).withContainerId(R$id.tabContainer).noPush().build2());
        }
        View viewFindViewById3 = findViewById(R$id.tabContainer);
        this.bottomBar = viewFindViewById3;
        Intrinsics.checkNotNull(viewFindViewById3);
        ViewCompat.setTransitionName(viewFindViewById3, getString(R$string.foundationTransitionName));
        Window window = getWindow();
        Slide slide = new Slide();
        slide.setSlideEdge(5);
        window.setEnterTransition(slide);
        getWindow().setAllowEnterTransitionOverlap(true);
        ComponentCallbacks2 application3 = getApplication();
        Intrinsics.checkNotNull(application3, "null cannot be cast to non-null type com.disney.wdpro.commons.di.CommonsComponentProvider");
        BottomBarViewModel bottomBarViewModel = (BottomBarViewModel) ViewModelProviders.of(this, ((CommonsComponentProvider) application3).getCommonsComponent().getViewModelFactory()).get(BottomBarViewModel.class);
        ScreenBaymaxDesign.Type type = this.screenBaymaxDesign;
        View view = this.bottomBar;
        Intent intent2 = getIntent();
        Intrinsics.checkNotNullExpressionValue(intent2, "intent");
        companion.updateBottomBarVisibility(type, view, intent2, bottomBarViewModel);
    }

    public int getLayoutResourceId() {
        if (WhenMappings.$EnumSwitchMapping$0[this.screenBaymaxDesign.ordinal()] == 3) {
            return R$layout.activity_base;
        }
        return R$layout.foundation_base_activity;
    }

    /* JADX INFO: compiled from: ProfileFoundationBaseConfig.kt */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J-\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\b\u0002\u0010\t\u001a\u00020\bH\u0007¢\u0006\u0004\b\u000b\u0010\fR\u0014\u0010\u000e\u001a\u00020\r8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"Lcom/disney/wdpro/profile_ui/ui/activities/base/ProfileFoundationBaseConfig$Companion;", "", "<init>", "()V", "Landroid/content/Context;", "context", "Lcom/disney/wdpro/aligator/FragmentNavigationEntry;", "pendingNavigation", "", "showBottomBar", "Landroid/content/Intent;", "createLandingIntent", "(Landroid/content/Context;Lcom/disney/wdpro/aligator/FragmentNavigationEntry;Z)Landroid/content/Intent;", "", "PENDING_NAVIGATION_KEY", "Ljava/lang/String;", "profile-ui_release"}, k = 1, mv = {1, 8, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    @SourceDebugExtension({"SMAP\nProfileFoundationBaseConfig.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ProfileFoundationBaseConfig.kt\ncom/disney/wdpro/profile_ui/ui/activities/base/ProfileFoundationBaseConfig$Companion\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,174:1\n1#2:175\n*E\n"})
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public static /* synthetic */ Intent createLandingIntent$default(Companion companion, Context context, FragmentNavigationEntry fragmentNavigationEntry, boolean z, int i, Object obj) {
            if ((i & 2) != 0) {
                fragmentNavigationEntry = null;
            }
            if ((i & 4) != 0) {
                z = true;
            }
            return companion.createLandingIntent(context, fragmentNavigationEntry, z);
        }

        @JvmStatic
        public final Intent createLandingIntent(Context context, FragmentNavigationEntry pendingNavigation, boolean showBottomBar) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intent intent = new Intent();
            if (pendingNavigation != null) {
                intent.putExtra("SwipeToDismissActivity.PendingNavigation", pendingNavigation);
            }
            intent.putExtra("ProfileBaymaxDesign.ScreenShowBottomBar", showBottomBar);
            intent.putExtra("ProfileBaymaxDesign.ScreenBaymaxConfigKey", HelperBaymaxDesign.INSTANCE.getDefaultBaymaxDesign(context));
            return intent;
        }
    }
}
