package com.disney.wdpro.profile_ui.ui.activities.base;

import android.app.Application;
import android.content.ComponentCallbacks2;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.Parcelable;
import android.view.View;
import androidx.core.view.r0;
import com.disney.wdpro.aligator.FragmentNavigationEntry;
import com.disney.wdpro.aligator.c;
import com.disney.wdpro.commons.d;
import com.disney.wdpro.profile_ui.di.ProfileComponent;
import com.disney.wdpro.profile_ui.di.ProfileUIComponentProvider;
import com.disney.wdpro.profile_ui.manager.ProfileManager;
import com.disney.wdpro.profile_ui.manager.ProfilePluginProvider;
import com.disney.wdpro.profile_ui.utils.NavigationUtils;
import com.disney.wdpro.profile_ui.utils.ProfileGlueTextUtilsKt;
import com.disney.wdpro.profile_ui.utils.SharedTransitionHelper;
import com.disney.wdpro.support.accessibility.a;
import com.disney.wdpro.support.widget.SnowballHeader;
import com.disney.wdpro.support.widget.q;
import h70.g;
import h70.i;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
@Metadata(d1 = {"\u0000v\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\t\b&\u0018\u0000 P2\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u0004:\u0001PB\u0007¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH&¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\nH&¢\u0006\u0004\b\r\u0010\fJ\u000f\u0010\u000e\u001a\u00020\nH&¢\u0006\u0004\b\u000e\u0010\fJ\u0019\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0014¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0014\u001a\u00020\nH\u0017¢\u0006\u0004\b\u0014\u0010\fR$\u0010\u0016\u001a\u0004\u0018\u00010\u00158\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001bR\"\u0010\u001d\u001a\u00020\u001c8\u0004@\u0004X\u0084.¢\u0006\u0012\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 \"\u0004\b!\u0010\"R$\u0010$\u001a\u0004\u0018\u00010#8\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\b$\u0010%\u001a\u0004\b&\u0010'\"\u0004\b(\u0010)R\"\u0010+\u001a\u00020*8\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\b+\u0010,\u001a\u0004\b-\u0010.\"\u0004\b/\u00100R\"\u00102\u001a\u0002018\u0004@\u0004X\u0084.¢\u0006\u0012\n\u0004\b2\u00103\u001a\u0004\b4\u00105\"\u0004\b6\u00107R\"\u00109\u001a\u0002088\u0004@\u0004X\u0084.¢\u0006\u0012\n\u0004\b9\u0010:\u001a\u0004\b;\u0010<\"\u0004\b=\u0010>R\"\u0010@\u001a\u00020?8\u0004@\u0004X\u0084.¢\u0006\u0012\n\u0004\b@\u0010A\u001a\u0004\bB\u0010C\"\u0004\bD\u0010ER\u0014\u0010G\u001a\u00020*8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bF\u0010.R\u0014\u0010K\u001a\u00020H8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bI\u0010JR\u0016\u0010M\u001a\u0004\u0018\u00010\u00158VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bL\u0010\u0019R\u0016\u0010O\u001a\u0004\u0018\u00010#8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bN\u0010'¨\u0006Q"}, d2 = {"Lcom/disney/wdpro/profile_ui/ui/activities/base/ProfileFoundationBaseConfig;", "Lcom/disney/wdpro/profile_ui/ui/activities/base/ProfileFoundationStackActivity;", "Lcom/disney/wdpro/support/widget/q;", "Lcom/disney/wdpro/support/accessibility/a;", "Lcom/disney/wdpro/profile_ui/ui/activities/base/ScreenBaymaxDesign;", "<init>", "()V", "", "resolveAccessibilityScreenName", "()Ljava/lang/String;", "", "getTitleResourceId", "()I", "getTitleContentDescriptionResourceId", "getAccessibilityScreenNameResId", "Landroid/os/Bundle;", "savedInstanceState", "", "onCreate", "(Landroid/os/Bundle;)V", "getLayoutResourceId", "Landroid/view/View;", "bottomBar", "Landroid/view/View;", "getBottomBar", "()Landroid/view/View;", "setBottomBar", "(Landroid/view/View;)V", "Lcom/disney/wdpro/profile_ui/utils/SharedTransitionHelper;", "transitionHelper", "Lcom/disney/wdpro/profile_ui/utils/SharedTransitionHelper;", "getTransitionHelper", "()Lcom/disney/wdpro/profile_ui/utils/SharedTransitionHelper;", "setTransitionHelper", "(Lcom/disney/wdpro/profile_ui/utils/SharedTransitionHelper;)V", "Lcom/disney/wdpro/profile_ui/utils/NavigationUtils;", "navigationUtils", "Lcom/disney/wdpro/profile_ui/utils/NavigationUtils;", "getNavigationUtils", "()Lcom/disney/wdpro/profile_ui/utils/NavigationUtils;", "setNavigationUtils", "(Lcom/disney/wdpro/profile_ui/utils/NavigationUtils;)V", "Lcom/disney/wdpro/profile_ui/ui/activities/base/ScreenBaymaxDesign$Type;", "screenBaymaxDesign", "Lcom/disney/wdpro/profile_ui/ui/activities/base/ScreenBaymaxDesign$Type;", "getScreenBaymaxDesign", "()Lcom/disney/wdpro/profile_ui/ui/activities/base/ScreenBaymaxDesign$Type;", "setScreenBaymaxDesign", "(Lcom/disney/wdpro/profile_ui/ui/activities/base/ScreenBaymaxDesign$Type;)V", "Lcom/disney/wdpro/support/widget/SnowballHeader;", "snowballHeader", "Lcom/disney/wdpro/support/widget/SnowballHeader;", "getSnowballHeader", "()Lcom/disney/wdpro/support/widget/SnowballHeader;", "setSnowballHeader", "(Lcom/disney/wdpro/support/widget/SnowballHeader;)V", "Lcom/disney/wdpro/profile_ui/manager/ProfilePluginProvider;", "profilePluginProvider", "Lcom/disney/wdpro/profile_ui/manager/ProfilePluginProvider;", "getProfilePluginProvider", "()Lcom/disney/wdpro/profile_ui/manager/ProfilePluginProvider;", "setProfilePluginProvider", "(Lcom/disney/wdpro/profile_ui/manager/ProfilePluginProvider;)V", "Lcom/disney/wdpro/profile_ui/manager/ProfileManager;", "profileManager", "Lcom/disney/wdpro/profile_ui/manager/ProfileManager;", "getProfileManager", "()Lcom/disney/wdpro/profile_ui/manager/ProfileManager;", "setProfileManager", "(Lcom/disney/wdpro/profile_ui/manager/ProfileManager;)V", "getScreenDesign", "screenDesign", "Lcom/disney/wdpro/aligator/c;", "getNavigator", "()Lcom/disney/wdpro/aligator/c;", "navigator", "getBottomBarView", "bottomBarView", "getSnowballNavigationUtils", "snowballNavigationUtils", "Companion", "profile-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public abstract class ProfileFoundationBaseConfig extends ProfileFoundationStackActivity implements q, a, ScreenBaymaxDesign {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @Nullable
    private View bottomBar;

    @Nullable
    private NavigationUtils navigationUtils;
    protected ProfileManager profileManager;
    protected ProfilePluginProvider profilePluginProvider;

    @NotNull
    private ScreenBaymaxDesign.Type screenBaymaxDesign = ScreenBaymaxDesign.Type.NOT_SET;
    protected SnowballHeader snowballHeader;
    protected SharedTransitionHelper transitionHelper;

    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J&\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t2\b\b\u0002\u0010\n\u001a\u00020\u000bH\u0007J\u001c\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\tH\u0007J\"\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\t2\u0006\u0010\f\u001a\u00020\rH\u0007J,\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\t2\u0006\u0010\f\u001a\u00020\r2\b\b\u0002\u0010\n\u001a\u00020\u000bH\u0007¨\u0006\u000e"}, d2 = {"Lcom/disney/wdpro/profile_ui/ui/activities/base/ProfileFoundationBaseConfig$Companion;", "", "<init>", "()V", "createLandingIntent", "Landroid/content/Intent;", "context", "Landroid/content/Context;", "pendingNavigation", "Lcom/disney/wdpro/aligator/FragmentNavigationEntry;", "showBottomBar", "", "screenBaymaxDesign", "Lcom/disney/wdpro/profile_ui/ui/activities/base/ScreenBaymaxDesign$Type;", "profile-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nProfileFoundationBaseConfig.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ProfileFoundationBaseConfig.kt\ncom/disney/wdpro/profile_ui/ui/activities/base/ProfileFoundationBaseConfig$Companion\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,169:1\n1#2:170\n*E\n"})
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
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
        @NotNull
        public final Intent createLandingIntent(@NotNull Context context, @Nullable FragmentNavigationEntry pendingNavigation, boolean showBottomBar) {
            Intrinsics.checkNotNullParameter(context, "context");
            return createLandingIntent(context, pendingNavigation, HelperBaymaxDesign.INSTANCE.getDefaultBaymaxDesign(context), showBottomBar);
        }

        private Companion() {
        }

        public static /* synthetic */ Intent createLandingIntent$default(Companion companion, Context context, FragmentNavigationEntry fragmentNavigationEntry, int i, Object obj) {
            if ((i & 2) != 0) {
                fragmentNavigationEntry = null;
            }
            return companion.createLandingIntent(context, fragmentNavigationEntry);
        }

        @JvmStatic
        @NotNull
        public final Intent createLandingIntent(@NotNull Context context, @Nullable FragmentNavigationEntry pendingNavigation) {
            Intrinsics.checkNotNullParameter(context, "context");
            return createLandingIntent(context, pendingNavigation, true);
        }

        public static /* synthetic */ Intent createLandingIntent$default(Companion companion, Context context, FragmentNavigationEntry fragmentNavigationEntry, ScreenBaymaxDesign.Type type, boolean z, int i, Object obj) {
            if ((i & 8) != 0) {
                z = true;
            }
            return companion.createLandingIntent(context, fragmentNavigationEntry, type, z);
        }

        @JvmStatic
        @NotNull
        public final Intent createLandingIntent(@NotNull Context context, @Nullable FragmentNavigationEntry pendingNavigation, @NotNull ScreenBaymaxDesign.Type screenBaymaxDesign) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(screenBaymaxDesign, "screenBaymaxDesign");
            return createLandingIntent(context, pendingNavigation, screenBaymaxDesign, true);
        }

        @JvmStatic
        @NotNull
        public final Intent createLandingIntent(@NotNull Context context, @Nullable FragmentNavigationEntry pendingNavigation, @NotNull ScreenBaymaxDesign.Type screenBaymaxDesign, boolean showBottomBar) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(screenBaymaxDesign, "screenBaymaxDesign");
            Intent intent = new Intent();
            if (pendingNavigation != null) {
                intent.putExtra("SwipeToDismissActivity.PendingNavigation", (Parcelable) pendingNavigation);
            }
            intent.putExtra(HelperBaymaxDesign.SHOW_BOTTOM_BAR, showBottomBar);
            intent.putExtra(HelperBaymaxDesign.SCREEN_BAYMAX_DESIGN_CONFIG_KEY, screenBaymaxDesign);
            ProfileFoundationStackActivity.INSTANCE.applyScreenType(intent, screenBaymaxDesign);
            return intent;
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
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

    @JvmStatic
    @NotNull
    public static final Intent createLandingIntent(@NotNull Context context, @Nullable FragmentNavigationEntry fragmentNavigationEntry) {
        return INSTANCE.createLandingIntent(context, fragmentNavigationEntry);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final String resolveAccessibilityScreenName() {
        int accessibilityScreenNameResId = getAccessibilityScreenNameResId();
        return Intrinsics.areEqual(getResources().getResourceTypeName(accessibilityScreenNameResId), "array") ? ProfileGlueTextUtilsKt.resolveGlueTextFromRes(getResources(), accessibilityScreenNameResId, new String[0]) : ProfileGlueTextUtilsKt.asProfileGlueText(getString(accessibilityScreenNameResId));
    }

    public abstract int getAccessibilityScreenNameResId();

    @Nullable
    protected final View getBottomBar() {
        return this.bottomBar;
    }

    @Override // com.disney.wdpro.profile_ui.ui.activities.base.ScreenBaymaxDesign
    @Nullable
    public View getBottomBarView() {
        return this.bottomBar;
    }

    public int getLayoutResourceId() {
        return WhenMappings.$EnumSwitchMapping$0[this.screenBaymaxDesign.ordinal()] == 3 ? i.activity_base : i.foundation_activity;
    }

    @Nullable
    protected final NavigationUtils getNavigationUtils() {
        return this.navigationUtils;
    }

    @Override // com.disney.wdpro.profile_ui.ui.activities.base.ScreenBaymaxDesign
    @NotNull
    public c getNavigator() {
        c cVar = ((d) this).navigator;
        Intrinsics.checkNotNullExpressionValue(cVar, "navigator");
        return cVar;
    }

    @NotNull
    protected final ProfileManager getProfileManager() {
        ProfileManager profileManager = this.profileManager;
        if (profileManager != null) {
            return profileManager;
        }
        Intrinsics.throwUninitializedPropertyAccessException("profileManager");
        return null;
    }

    @NotNull
    protected final ProfilePluginProvider getProfilePluginProvider() {
        ProfilePluginProvider profilePluginProvider = this.profilePluginProvider;
        if (profilePluginProvider != null) {
            return profilePluginProvider;
        }
        Intrinsics.throwUninitializedPropertyAccessException("profilePluginProvider");
        return null;
    }

    @NotNull
    protected final ScreenBaymaxDesign.Type getScreenBaymaxDesign() {
        return this.screenBaymaxDesign;
    }

    @Override // com.disney.wdpro.profile_ui.ui.activities.base.ScreenBaymaxDesign
    @NotNull
    public ScreenBaymaxDesign.Type getScreenDesign() {
        return this.screenBaymaxDesign;
    }

    @NotNull
    protected final SnowballHeader getSnowballHeader() {
        SnowballHeader snowballHeader = this.snowballHeader;
        if (snowballHeader != null) {
            return snowballHeader;
        }
        Intrinsics.throwUninitializedPropertyAccessException("snowballHeader");
        return null;
    }

    @Override // com.disney.wdpro.profile_ui.ui.activities.base.ScreenBaymaxDesign
    @Nullable
    public NavigationUtils getSnowballNavigationUtils() {
        return this.navigationUtils;
    }

    public abstract int getTitleContentDescriptionResourceId();

    public abstract int getTitleResourceId();

    @NotNull
    protected final SharedTransitionHelper getTransitionHelper() {
        SharedTransitionHelper sharedTransitionHelper = this.transitionHelper;
        if (sharedTransitionHelper != null) {
            return sharedTransitionHelper;
        }
        Intrinsics.throwUninitializedPropertyAccessException("transitionHelper");
        return null;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.disney.wdpro.profile_ui.ui.activities.base.ProfileFoundationStackActivity
    protected void onCreate(@Nullable Bundle savedInstanceState) throws NoWhenBranchMatchedException {
        HelperBaymaxDesign.Companion companion = HelperBaymaxDesign.INSTANCE;
        Application application = getApplication();
        Intrinsics.checkNotNullExpressionValue(application, "getApplication(...)");
        Intent intent = getIntent();
        Intrinsics.checkNotNullExpressionValue(intent, "getIntent(...)");
        this.screenBaymaxDesign = companion.extractIntentBaymaxDesign(application, intent);
        ProfileFoundationStackActivity.Companion companion2 = ProfileFoundationStackActivity.INSTANCE;
        Intent intent2 = getIntent();
        Intrinsics.checkNotNullExpressionValue(intent2, "getIntent(...)");
        companion2.applyScreenType(intent2, this.screenBaymaxDesign);
        ComponentCallbacks2 application2 = getApplication();
        Intrinsics.checkNotNull(application2, "null cannot be cast to non-null type com.disney.wdpro.profile_ui.di.ProfileUIComponentProvider");
        ProfileComponent profileUiComponent = ((ProfileUIComponentProvider) application2).getProfileUiComponent();
        setProfilePluginProvider(profileUiComponent.getProfilePluginProvider());
        setProfileManager(profileUiComponent.getProfileManager());
        int i = WhenMappings.$EnumSwitchMapping$0[this.screenBaymaxDesign.ordinal()];
        if (i != 1) {
            if (i != 2 && i != 3) {
                throw new NoWhenBranchMatchedException();
            }
            setTransitionHelper(companion.initSharedTransitionHelper(this));
            super.onCreate(savedInstanceState);
            setSnowballHeader(resolveSnowballHeader());
            getSnowballHeader().setImportantForAccessibility(1);
            getSnowballHeader().setFocusable(true);
            r0.o0(getSnowballHeader(), true);
            this.navigationUtils = new NavigationUtils(this, getTransitionHelper(), getNavigator());
            setScreenTitle(ProfileGlueTextUtilsKt.asProfileGlueText(getString(getTitleResourceId())));
            setScreenTitleContentDescription(ProfileGlueTextUtilsKt.asProfileGlueText(getString(getTitleContentDescriptionResourceId())));
            getSnowballHeader().setContentDescription(ProfileGlueTextUtilsKt.asProfileGlueText(getString(getTitleContentDescriptionResourceId())));
            announceScreenName(resolveAccessibilityScreenName());
            return;
        }
        super.onCreate(savedInstanceState);
        this.bottomBar = findViewById(g.tabContainer);
        setSnowballHeader(resolveSnowballHeader());
        getSnowballHeader().setImportantForAccessibility(1);
        getSnowballHeader().setFocusable(true);
        r0.o0(getSnowballHeader(), true);
        setScreenTitle(ProfileGlueTextUtilsKt.asProfileGlueText(getString(getTitleResourceId())));
        setScreenTitleContentDescription(ProfileGlueTextUtilsKt.asProfileGlueText(getString(getTitleContentDescriptionResourceId())));
        getSnowballHeader().setContentDescription(ProfileGlueTextUtilsKt.asProfileGlueText(getString(getTitleContentDescriptionResourceId())));
        ScreenBaymaxDesign.Type type = this.screenBaymaxDesign;
        Intent intent3 = getIntent();
        Intrinsics.checkNotNullExpressionValue(intent3, "getIntent(...)");
        updateProfileBottomBarVisibility(type, intent3);
        announceScreenName(resolveAccessibilityScreenName());
    }

    protected final void setBottomBar(@Nullable View view) {
        this.bottomBar = view;
    }

    protected final void setNavigationUtils(@Nullable NavigationUtils navigationUtils) {
        this.navigationUtils = navigationUtils;
    }

    protected final void setProfileManager(@NotNull ProfileManager profileManager) {
        Intrinsics.checkNotNullParameter(profileManager, "<set-?>");
        this.profileManager = profileManager;
    }

    protected final void setProfilePluginProvider(@NotNull ProfilePluginProvider profilePluginProvider) {
        Intrinsics.checkNotNullParameter(profilePluginProvider, "<set-?>");
        this.profilePluginProvider = profilePluginProvider;
    }

    protected final void setScreenBaymaxDesign(@NotNull ScreenBaymaxDesign.Type type) {
        Intrinsics.checkNotNullParameter(type, "<set-?>");
        this.screenBaymaxDesign = type;
    }

    protected final void setSnowballHeader(@NotNull SnowballHeader snowballHeader) {
        Intrinsics.checkNotNullParameter(snowballHeader, "<set-?>");
        this.snowballHeader = snowballHeader;
    }

    protected final void setTransitionHelper(@NotNull SharedTransitionHelper sharedTransitionHelper) {
        Intrinsics.checkNotNullParameter(sharedTransitionHelper, "<set-?>");
        this.transitionHelper = sharedTransitionHelper;
    }

    @JvmStatic
    @NotNull
    public static final Intent createLandingIntent(@NotNull Context context, @Nullable FragmentNavigationEntry fragmentNavigationEntry, @NotNull ScreenBaymaxDesign.Type type) {
        return INSTANCE.createLandingIntent(context, fragmentNavigationEntry, type);
    }

    @JvmStatic
    @NotNull
    public static final Intent createLandingIntent(@NotNull Context context, @Nullable FragmentNavigationEntry fragmentNavigationEntry, @NotNull ScreenBaymaxDesign.Type type, boolean z) {
        return INSTANCE.createLandingIntent(context, fragmentNavigationEntry, type, z);
    }

    @JvmStatic
    @NotNull
    public static final Intent createLandingIntent(@NotNull Context context, @Nullable FragmentNavigationEntry fragmentNavigationEntry, boolean z) {
        return INSTANCE.createLandingIntent(context, fragmentNavigationEntry, z);
    }
}
