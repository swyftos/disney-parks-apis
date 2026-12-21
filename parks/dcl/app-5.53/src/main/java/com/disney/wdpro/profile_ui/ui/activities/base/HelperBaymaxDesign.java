package com.disney.wdpro.profile_ui.ui.activities.base;

import android.app.Activity;
import android.app.Application;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.view.View;
import com.couchbase.lite.internal.core.C4Constants;
import com.disney.wdpro.aligator.IntentNavigationEntry;
import com.disney.wdpro.aligator.Navigator;
import com.disney.wdpro.commons.navigation.NavigationExecutor;
import com.disney.wdpro.profile_ui.ProfileConfiguration;
import com.disney.wdpro.profile_ui.di.ProfileComponent;
import com.disney.wdpro.profile_ui.di.ProfileUIComponentProvider;
import com.disney.wdpro.profile_ui.utils.NavigationUtils;
import com.disney.wdpro.profile_ui.utils.SharedTransitionHelper;
import com.disney.wdpro.support.activities.FoundationActivity;
import com.disney.wdpro.support.activities.StackActivity;
import com.disney.wdpro.support.anim.SlidingUpAnimation;
import com.disney.wdpro.support.bottombar.BottomBarViewModel;
import java.io.Serializable;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.JvmField;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: HelperBaymaxDesign.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\u0018\u0000 \u00032\u00020\u0001:\u0001\u0003B\u0005¢\u0006\u0002\u0010\u0002¨\u0006\u0004"}, d2 = {"Lcom/disney/wdpro/profile_ui/ui/activities/base/HelperBaymaxDesign;", "", "()V", "Companion", "profile-ui_release"}, k = 1, mv = {1, 8, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final class HelperBaymaxDesign {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    @JvmField
    public static final ScreenBaymaxDesign.Type DEFAULT_INTENT_SCREEN_BAYMAX_DESIGN = ScreenBaymaxDesign.Type.NOT_SET;

    @JvmField
    public static final SlidingUpAnimation ANIMATIONS = new SlidingUpAnimation();

    /* JADX INFO: compiled from: HelperBaymaxDesign.kt */
    @Metadata(d1 = {"\u0000x\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0018\u0010\u000f\u001a\u00020\u00062\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0013H\u0007J\u0010\u0010\u0014\u001a\u00020\u00062\u0006\u0010\u0015\u001a\u00020\u0016H\u0007J\u0018\u0010\u0017\u001a\u00020\u00062\u0006\u0010\u0018\u001a\u00020\u00062\u0006\u0010\u0010\u001a\u00020\u0011H\u0003J\u0010\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u0016H\u0002J\u0010\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u001b\u001a\u00020\u001eH\u0007J0\u0010\u001f\u001a\u00020 2\u0006\u0010\u001b\u001a\u00020\u00162\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010!\u001a\u00020\f2\u0006\u0010\"\u001a\u00020\u001a2\u0006\u0010\u0010\u001a\u00020\u0011H\u0002J0\u0010#\u001a\u00020 2\u0006\u0010\u001b\u001a\u00020\u00162\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010!\u001a\u00020\f2\u0006\u0010\"\u001a\u00020\u001a2\u0006\u0010\u0010\u001a\u00020\u0011H\u0002J\u0018\u0010$\u001a\u00020 2\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0012\u001a\u00020\u0013H\u0007J\"\u0010$\u001a\u00020 2\u0006\u0010\u001b\u001a\u00020\u00162\u0006\u0010\u0012\u001a\u00020\u00132\b\b\u0002\u0010!\u001a\u00020\fH\u0007J(\u0010%\u001a\u00020 2\u0006\u0010\u0018\u001a\u00020\u00062\b\u0010&\u001a\u0004\u0018\u00010'2\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010(\u001a\u00020)J\"\u0010%\u001a\u00020 2\u0006\u0010\u0018\u001a\u00020\u00062\b\u0010&\u001a\u0004\u0018\u00010'2\u0006\u0010*\u001a\u00020\bH\u0007J>\u0010+\u001a\u00020 2\u0006\u0010\u0015\u001a\u00020\u00162\b\u0010,\u001a\u0004\u0018\u00010-2\u0006\u0010\u0012\u001a\u00020\u00132\b\u0010&\u001a\u0004\u0018\u00010'2\u0006\u0010!\u001a\u00020\f2\b\u0010.\u001a\u0004\u0018\u00010/H\u0003J4\u00100\u001a\u00020 2\u0006\u0010\u0015\u001a\u00020\u00162\b\u0010,\u001a\u0004\u0018\u00010-2\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010!\u001a\u00020\f2\b\u0010.\u001a\u0004\u0018\u00010/H\u0003R\u0010\u0010\u0003\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0005\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\nX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\nX\u0086T¢\u0006\u0002\n\u0000¨\u00061"}, d2 = {"Lcom/disney/wdpro/profile_ui/ui/activities/base/HelperBaymaxDesign$Companion;", "", "()V", "ANIMATIONS", "Lcom/disney/wdpro/support/anim/SlidingUpAnimation;", "DEFAULT_INTENT_SCREEN_BAYMAX_DESIGN", "Lcom/disney/wdpro/profile_ui/ui/activities/base/ScreenBaymaxDesign$Type;", "DEFAULT_SHOW_BOTTOM_BAR", "", "NO_INTENT_ID", "", "NO_REQUEST_CODE", "", "SCREEN_BAYMAX_DESIGN_CONFIG_KEY", "SHOW_BOTTOM_BAR", "extractIntentBaymaxDesign", "application", "Landroid/app/Application;", "intent", "Landroid/content/Intent;", "getDefaultBaymaxDesign", "context", "Landroid/content/Context;", "getDefaultBaymaxDesignIfNotSet", "baymaxDesignType", "getScreenBaymaxDesign", "Lcom/disney/wdpro/profile_ui/ui/activities/base/ScreenBaymaxDesign;", "activity", "initSharedTransitionHelper", "Lcom/disney/wdpro/profile_ui/utils/SharedTransitionHelper;", "Landroid/app/Activity;", "navigateForBaymaxIntent", "", "requestCode", "currentActivityBaymaxType", "navigateForNoBaymaxIntent", "navigateUsingBaymaxConf", "updateBottomBarVisibility", "bottomBar", "Landroid/view/View;", "bottomBarViewModel", "Lcom/disney/wdpro/support/bottombar/BottomBarViewModel;", "showBottomBar", "useBaymaxNavigation", "navigator", "Lcom/disney/wdpro/aligator/Navigator;", "navigationUtils", "Lcom/disney/wdpro/profile_ui/utils/NavigationUtils;", "useCommonNavigation", "profile-ui_release"}, k = 1, mv = {1, 8, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    public static final class Companion {

        /* JADX INFO: compiled from: HelperBaymaxDesign.kt */
        @Metadata(k = 3, mv = {1, 8, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
        public /* synthetic */ class WhenMappings {
            public static final /* synthetic */ int[] $EnumSwitchMapping$0;

            static {
                int[] iArr = new int[ScreenBaymaxDesign.Type.values().length];
                try {
                    iArr[ScreenBaymaxDesign.Type.NO_BAYMAX_SCREEN.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[ScreenBaymaxDesign.Type.BAYMAX_SCREEN.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[ScreenBaymaxDesign.Type.NOT_SET.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                $EnumSwitchMapping$0 = iArr;
            }
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        @JvmStatic
        public final void navigateUsingBaymaxConf(Context activity, Intent intent, int requestCode) {
            Intrinsics.checkNotNullParameter(activity, "activity");
            Intrinsics.checkNotNullParameter(intent, "intent");
            Context applicationContext = activity.getApplicationContext();
            Intrinsics.checkNotNull(applicationContext, "null cannot be cast to non-null type android.app.Application");
            Application application = (Application) applicationContext;
            ScreenBaymaxDesign screenBaymaxDesign = getScreenBaymaxDesign(activity);
            int i = WhenMappings.$EnumSwitchMapping$0[extractIntentBaymaxDesign(application, intent).ordinal()];
            if (i == 1) {
                navigateForNoBaymaxIntent(activity, intent, requestCode, screenBaymaxDesign, application);
            } else {
                if (i == 2) {
                    navigateForBaymaxIntent(activity, intent, requestCode, screenBaymaxDesign, application);
                    return;
                }
                throw new IllegalStateException("No design found in order to navigate to next Activity");
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        private final ScreenBaymaxDesign getScreenBaymaxDesign(Context activity) {
            if (activity instanceof ScreenBaymaxDesign) {
                return (ScreenBaymaxDesign) activity;
            }
            return new ScreenBaymaxDesign() { // from class: com.disney.wdpro.profile_ui.ui.activities.base.HelperBaymaxDesign$Companion$getScreenBaymaxDesign$1
                private final View bottomBarView;
                private final Navigator navigator;
                private final ScreenBaymaxDesign.Type screenDesign = ScreenBaymaxDesign.Type.NO_BAYMAX_SCREEN;
                private final NavigationUtils snowballNavigationUtils;

                @Override // com.disney.wdpro.profile_ui.ui.activities.base.ScreenBaymaxDesign
                public ScreenBaymaxDesign.Type getScreenDesign() {
                    return this.screenDesign;
                }

                @Override // com.disney.wdpro.profile_ui.ui.activities.base.ScreenBaymaxDesign
                public Navigator getNavigator() {
                    return this.navigator;
                }

                @Override // com.disney.wdpro.profile_ui.ui.activities.base.ScreenBaymaxDesign
                public View getBottomBarView() {
                    return this.bottomBarView;
                }

                @Override // com.disney.wdpro.profile_ui.ui.activities.base.ScreenBaymaxDesign
                public NavigationUtils getSnowballNavigationUtils() {
                    return this.snowballNavigationUtils;
                }
            };
        }

        private final void navigateForNoBaymaxIntent(Context activity, Intent intent, int requestCode, ScreenBaymaxDesign currentActivityBaymaxType, Application application) {
            int i = WhenMappings.$EnumSwitchMapping$0[getDefaultBaymaxDesignIfNotSet(currentActivityBaymaxType.getScreenDesign(), application).ordinal()];
            if (i == 1 || i == 2) {
                useCommonNavigation(activity, currentActivityBaymaxType.getNavigator(), intent, requestCode, currentActivityBaymaxType.getSnowballNavigationUtils());
                return;
            }
            throw new IllegalStateException("No design found in order to navigate to next Activity");
        }

        private final void navigateForBaymaxIntent(Context activity, Intent intent, int requestCode, ScreenBaymaxDesign currentActivityBaymaxType, Application application) {
            int i = WhenMappings.$EnumSwitchMapping$0[getDefaultBaymaxDesignIfNotSet(currentActivityBaymaxType.getScreenDesign(), application).ordinal()];
            if (i == 1) {
                useCommonNavigation(activity, currentActivityBaymaxType.getNavigator(), intent, requestCode, currentActivityBaymaxType.getSnowballNavigationUtils());
            } else {
                if (i == 2) {
                    useBaymaxNavigation(activity, currentActivityBaymaxType.getNavigator(), intent, currentActivityBaymaxType.getBottomBarView(), requestCode, currentActivityBaymaxType.getSnowballNavigationUtils());
                    return;
                }
                throw new IllegalStateException("No design found in order to navigate to next Activity");
            }
        }

        @JvmStatic
        public final void navigateUsingBaymaxConf(Context context, Intent intent) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(intent, "intent");
            navigateUsingBaymaxConf(context, intent, -1);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @JvmStatic
        private final void useCommonNavigation(Context context, Navigator navigator, Intent intent, int requestCode, NavigationUtils navigationUtils) {
            if (navigationUtils != null) {
                if (requestCode == -1) {
                    navigationUtils.navigateToSecondLevelActivity(intent);
                    return;
                } else {
                    navigationUtils.navigateToSecondLevelActivityWithRequestCode(intent, null, requestCode);
                    return;
                }
            }
            IntentNavigationEntry.Builder builder = new IntentNavigationEntry.Builder(intent);
            builder.withAnimations(HelperBaymaxDesign.ANIMATIONS);
            if (requestCode != -1) {
                builder.withRequestCode(requestCode);
            }
            if (navigator == null) {
                Intrinsics.checkNotNull(context, "null cannot be cast to non-null type com.disney.wdpro.commons.navigation.NavigationExecutor");
                ((NavigationExecutor) context).navigate("", builder.build2());
            } else {
                navigator.navigateTo(builder.build2());
            }
        }

        /* JADX WARN: Code duplicated, block: B:10:0x003c  */
        /* JADX WARN: Multi-variable type inference failed */
        @JvmStatic
        private final void useBaymaxNavigation(Context context, Navigator navigator, Intent intent, View bottomBar, int requestCode, NavigationUtils navigationUtils) {
            IntentNavigationEntry.Builder foundationNavigation;
            if (bottomBar != null && bottomBar.getVisibility() == 0) {
                Intrinsics.checkNotNull(context, "null cannot be cast to non-null type android.app.Activity");
                Activity activity = (Activity) context;
                if (intent.getComponent() != null) {
                    ComponentName component = intent.getComponent();
                    Intrinsics.checkNotNull(component);
                    if (StackActivity.class.isAssignableFrom(Class.forName(component.getClassName()))) {
                        foundationNavigation = new IntentNavigationEntry.Builder(intent).withAnimations(HelperBaymaxDesign.ANIMATIONS);
                    } else {
                        foundationNavigation = FoundationActivity.INSTANCE.getFoundationNavigation(activity, intent);
                    }
                } else {
                    foundationNavigation = FoundationActivity.INSTANCE.getFoundationNavigation(activity, intent);
                }
                if (requestCode != -1) {
                    foundationNavigation.withRequestCode(requestCode);
                }
                if (navigator == null) {
                    ((NavigationExecutor) context).navigate("", foundationNavigation.build2());
                    return;
                } else {
                    navigator.navigateTo(foundationNavigation.build2());
                    return;
                }
            }
            useCommonNavigation(context, navigator, intent, requestCode, navigationUtils);
        }

        @JvmStatic
        public final void updateBottomBarVisibility(ScreenBaymaxDesign.Type baymaxDesignType, View bottomBar, boolean showBottomBar) {
            Intrinsics.checkNotNullParameter(baymaxDesignType, "baymaxDesignType");
            if (baymaxDesignType != ScreenBaymaxDesign.Type.BAYMAX_SCREEN || showBottomBar || bottomBar == null) {
                return;
            }
            bottomBar.setVisibility(8);
        }

        @JvmStatic
        public final ScreenBaymaxDesign.Type extractIntentBaymaxDesign(Application application, Intent intent) {
            Intrinsics.checkNotNullParameter(application, "application");
            Intrinsics.checkNotNullParameter(intent, "intent");
            Serializable serializableExtra = intent.getSerializableExtra("ProfileBaymaxDesign.ScreenBaymaxConfigKey");
            ScreenBaymaxDesign.Type type = serializableExtra instanceof ScreenBaymaxDesign.Type ? (ScreenBaymaxDesign.Type) serializableExtra : null;
            if (type == null) {
                type = ScreenBaymaxDesign.Type.NOT_SET;
            }
            return getDefaultBaymaxDesignIfNotSet(type, application);
        }

        @JvmStatic
        private final ScreenBaymaxDesign.Type getDefaultBaymaxDesignIfNotSet(ScreenBaymaxDesign.Type baymaxDesignType, Application application) {
            return WhenMappings.$EnumSwitchMapping$0[baymaxDesignType.ordinal()] == 3 ? getDefaultBaymaxDesign(application) : baymaxDesignType;
        }

        @JvmStatic
        public final ScreenBaymaxDesign.Type getDefaultBaymaxDesign(Context context) {
            ProfileConfiguration.BaymaxType profileBaymaxConfiguration;
            ScreenBaymaxDesign.Type screenDesign;
            ProfileComponent profileUiComponent;
            Intrinsics.checkNotNullParameter(context, "context");
            Object applicationContext = context.getApplicationContext();
            ProfileConfiguration profileConfiguration = null;
            ProfileUIComponentProvider profileUIComponentProvider = applicationContext instanceof ProfileUIComponentProvider ? (ProfileUIComponentProvider) applicationContext : null;
            if (profileUIComponentProvider != null && (profileUiComponent = profileUIComponentProvider.getProfileUiComponent()) != null) {
                profileConfiguration = profileUiComponent.getProfileConfiguration();
            }
            return (profileConfiguration == null || (profileBaymaxConfiguration = profileConfiguration.getProfileBaymaxConfiguration()) == null || (screenDesign = profileBaymaxConfiguration.toScreenDesign()) == null) ? HelperBaymaxDesign.DEFAULT_INTENT_SCREEN_BAYMAX_DESIGN : screenDesign;
        }

        @JvmStatic
        public final SharedTransitionHelper initSharedTransitionHelper(Activity activity) {
            Intrinsics.checkNotNullParameter(activity, "activity");
            SharedTransitionHelper sharedTransitionHelper = new SharedTransitionHelper(activity, 0, 2, null);
            SharedTransitionHelper.initSecondLevelActivityTransition$default(sharedTransitionHelper, null, 1, null);
            return sharedTransitionHelper;
        }

        /* JADX WARN: Code duplicated, block: B:10:0x0032  */
        public final void updateBottomBarVisibility(ScreenBaymaxDesign.Type baymaxDesignType, View bottomBar, Intent intent, BottomBarViewModel bottomBarViewModel) {
            boolean z;
            Intrinsics.checkNotNullParameter(baymaxDesignType, "baymaxDesignType");
            Intrinsics.checkNotNullParameter(intent, "intent");
            Intrinsics.checkNotNullParameter(bottomBarViewModel, "bottomBarViewModel");
            if (intent.getBooleanExtra("ProfileBaymaxDesign.ScreenShowBottomBar", true)) {
                List list = (List) bottomBarViewModel.items().getValue();
                z = list != null ? list.isEmpty() ^ true : false;
            }
            updateBottomBarVisibility(baymaxDesignType, bottomBar, z);
        }
    }
}
