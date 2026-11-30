package com.disney.wdpro.profile_ui.ui.activities.base;

import android.app.Activity;
import android.app.Application;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.view.View;
import com.disney.wdpro.aligator.IntentNavigationEntry;
import com.disney.wdpro.aligator.c;
import com.disney.wdpro.profile_ui.ProfileConfiguration;
import com.disney.wdpro.profile_ui.di.ProfileComponent;
import com.disney.wdpro.profile_ui.di.ProfileUIComponentProvider;
import com.disney.wdpro.profile_ui.utils.NavigationUtils;
import com.disney.wdpro.profile_ui.utils.SharedTransitionHelper;
import com.disney.wdpro.support.activities.k;
import com.disney.wdpro.support.anim.d;
import com.disney.wdpro.support.bottombar.a;
import im.b;
import java.io.Serializable;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.JvmField;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\u0018\u0000 \u00042\u00020\u0001:\u0001\u0004B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, d2 = {"Lcom/disney/wdpro/profile_ui/ui/activities/base/HelperBaymaxDesign;", "", "<init>", "()V", "Companion", "profile-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class HelperBaymaxDesign {
    public static final boolean DEFAULT_SHOW_BOTTOM_BAR = true;

    @NotNull
    public static final String NO_INTENT_ID = "";
    public static final int NO_REQUEST_CODE = -1;

    @NotNull
    public static final String SCREEN_BAYMAX_DESIGN_CONFIG_KEY = "ProfileBaymaxDesign.ScreenBaymaxConfigKey";

    @NotNull
    public static final String SHOW_BOTTOM_BAR = "ProfileBaymaxDesign.ScreenShowBottomBar";

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @JvmField
    @NotNull
    public static final ScreenBaymaxDesign.Type DEFAULT_INTENT_SCREEN_BAYMAX_DESIGN = ScreenBaymaxDesign.Type.NOT_SET;

    @JvmField
    @NotNull
    public static final d ANIMATIONS = new d();

    @Metadata(d1 = {"\u0000\u0080\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ7\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u00062\u0006\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J7\u0010\u0013\u001a\u00020\u00102\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u00062\u0006\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0013\u0010\u0012J;\u0010\u0019\u001a\u00020\u00102\u0006\u0010\u0014\u001a\u00020\u00042\b\u0010\u0016\u001a\u0004\u0018\u00010\u00152\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000b2\b\u0010\u0018\u001a\u0004\u0018\u00010\u0017H\u0003¢\u0006\u0004\b\u0019\u0010\u001aJE\u0010\u001d\u001a\u00020\u00102\u0006\u0010\u0014\u001a\u00020\u00042\b\u0010\u0016\u001a\u0004\u0018\u00010\u00152\u0006\u0010\n\u001a\u00020\t2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001b2\u0006\u0010\f\u001a\u00020\u000b2\b\u0010\u0018\u001a\u0004\u0018\u00010\u0017H\u0003¢\u0006\u0004\b\u001d\u0010\u001eJ\u001f\u0010!\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020\u001f2\u0006\u0010\u000f\u001a\u00020\u000eH\u0003¢\u0006\u0004\b!\u0010\"J)\u0010#\u001a\u00020\u00102\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\t2\b\b\u0002\u0010\f\u001a\u00020\u000bH\u0007¢\u0006\u0004\b#\u0010$J\u001f\u0010#\u001a\u00020\u00102\u0006\u0010\u0014\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\tH\u0007¢\u0006\u0004\b#\u0010%J)\u0010(\u001a\u00020\u00102\u0006\u0010 \u001a\u00020\u001f2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001b2\u0006\u0010'\u001a\u00020&H\u0007¢\u0006\u0004\b(\u0010)J\u001f\u0010*\u001a\u00020\u001f2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\n\u001a\u00020\tH\u0007¢\u0006\u0004\b*\u0010+J\u0017\u0010,\u001a\u00020\u001f2\u0006\u0010\u0014\u001a\u00020\u0004H\u0007¢\u0006\u0004\b,\u0010-J\u0017\u00100\u001a\u00020/2\u0006\u0010\u0005\u001a\u00020.H\u0007¢\u0006\u0004\b0\u00101J/\u0010(\u001a\u00020\u00102\u0006\u0010 \u001a\u00020\u001f2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001b2\u0006\u0010\n\u001a\u00020\t2\u0006\u00103\u001a\u000202¢\u0006\u0004\b(\u00104R\u0014\u00105\u001a\u00020\u001f8\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b5\u00106R\u0014\u00108\u001a\u0002078\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b8\u00109R\u0014\u0010:\u001a\u00020&8\u0006X\u0086T¢\u0006\u0006\n\u0004\b:\u0010;R\u0014\u0010<\u001a\u00020\u000b8\u0006X\u0086T¢\u0006\u0006\n\u0004\b<\u0010=R\u0014\u0010?\u001a\u00020>8\u0006X\u0086T¢\u0006\u0006\n\u0004\b?\u0010@R\u0014\u0010A\u001a\u00020>8\u0006X\u0086T¢\u0006\u0006\n\u0004\bA\u0010@R\u0014\u0010B\u001a\u00020>8\u0006X\u0086T¢\u0006\u0006\n\u0004\bB\u0010@¨\u0006C"}, d2 = {"Lcom/disney/wdpro/profile_ui/ui/activities/base/HelperBaymaxDesign$Companion;", "", "<init>", "()V", "Landroid/content/Context;", "activity", "Lcom/disney/wdpro/profile_ui/ui/activities/base/ScreenBaymaxDesign;", "getScreenBaymaxDesign", "(Landroid/content/Context;)Lcom/disney/wdpro/profile_ui/ui/activities/base/ScreenBaymaxDesign;", "Landroid/content/Intent;", "intent", "", "requestCode", "currentActivityBaymaxType", "Landroid/app/Application;", "application", "", "navigateForNoBaymaxIntent", "(Landroid/content/Context;Landroid/content/Intent;ILcom/disney/wdpro/profile_ui/ui/activities/base/ScreenBaymaxDesign;Landroid/app/Application;)V", "navigateForBaymaxIntent", "context", "Lcom/disney/wdpro/aligator/c;", "navigator", "Lcom/disney/wdpro/profile_ui/utils/NavigationUtils;", "navigationUtils", "useCommonNavigation", "(Landroid/content/Context;Lcom/disney/wdpro/aligator/c;Landroid/content/Intent;ILcom/disney/wdpro/profile_ui/utils/NavigationUtils;)V", "Landroid/view/View;", "bottomBar", "useBaymaxNavigation", "(Landroid/content/Context;Lcom/disney/wdpro/aligator/c;Landroid/content/Intent;Landroid/view/View;ILcom/disney/wdpro/profile_ui/utils/NavigationUtils;)V", "Lcom/disney/wdpro/profile_ui/ui/activities/base/ScreenBaymaxDesign$Type;", "baymaxDesignType", "getDefaultBaymaxDesignIfNotSet", "(Lcom/disney/wdpro/profile_ui/ui/activities/base/ScreenBaymaxDesign$Type;Landroid/app/Application;)Lcom/disney/wdpro/profile_ui/ui/activities/base/ScreenBaymaxDesign$Type;", "navigateUsingBaymaxConf", "(Landroid/content/Context;Landroid/content/Intent;I)V", "(Landroid/content/Context;Landroid/content/Intent;)V", "", "showBottomBar", "updateBottomBarVisibility", "(Lcom/disney/wdpro/profile_ui/ui/activities/base/ScreenBaymaxDesign$Type;Landroid/view/View;Z)V", "extractIntentBaymaxDesign", "(Landroid/app/Application;Landroid/content/Intent;)Lcom/disney/wdpro/profile_ui/ui/activities/base/ScreenBaymaxDesign$Type;", "getDefaultBaymaxDesign", "(Landroid/content/Context;)Lcom/disney/wdpro/profile_ui/ui/activities/base/ScreenBaymaxDesign$Type;", "Landroid/app/Activity;", "Lcom/disney/wdpro/profile_ui/utils/SharedTransitionHelper;", "initSharedTransitionHelper", "(Landroid/app/Activity;)Lcom/disney/wdpro/profile_ui/utils/SharedTransitionHelper;", "Lcom/disney/wdpro/support/bottombar/a;", "bottomBarViewModel", "(Lcom/disney/wdpro/profile_ui/ui/activities/base/ScreenBaymaxDesign$Type;Landroid/view/View;Landroid/content/Intent;Lcom/disney/wdpro/support/bottombar/a;)V", "DEFAULT_INTENT_SCREEN_BAYMAX_DESIGN", "Lcom/disney/wdpro/profile_ui/ui/activities/base/ScreenBaymaxDesign$Type;", "Lcom/disney/wdpro/support/anim/d;", "ANIMATIONS", "Lcom/disney/wdpro/support/anim/d;", "DEFAULT_SHOW_BOTTOM_BAR", "Z", "NO_REQUEST_CODE", "I", "", "SCREEN_BAYMAX_DESIGN_CONFIG_KEY", "Ljava/lang/String;", "SHOW_BOTTOM_BAR", "NO_INTENT_ID", "profile-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {

        @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
        public static final /* synthetic */ class WhenMappings {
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

        /* JADX INFO: Access modifiers changed from: private */
        @JvmStatic
        public final ScreenBaymaxDesign.Type getDefaultBaymaxDesignIfNotSet(ScreenBaymaxDesign.Type baymaxDesignType, Application application) {
            return WhenMappings.$EnumSwitchMapping$0[baymaxDesignType.ordinal()] == 3 ? getDefaultBaymaxDesign(application) : baymaxDesignType;
        }

        /* JADX WARN: Multi-variable type inference failed */
        private final ScreenBaymaxDesign getScreenBaymaxDesign(Context activity) {
            return activity instanceof ScreenBaymaxDesign ? (ScreenBaymaxDesign) activity : new ScreenBaymaxDesign() { // from class: com.disney.wdpro.profile_ui.ui.activities.base.HelperBaymaxDesign$Companion$getScreenBaymaxDesign$1
                private final View bottomBarView;
                private final c navigator;
                private final ScreenBaymaxDesign.Type screenDesign = ScreenBaymaxDesign.Type.NO_BAYMAX_SCREEN;
                private final NavigationUtils snowballNavigationUtils;

                @Override // com.disney.wdpro.profile_ui.ui.activities.base.ScreenBaymaxDesign
                public View getBottomBarView() {
                    return this.bottomBarView;
                }

                @Override // com.disney.wdpro.profile_ui.ui.activities.base.ScreenBaymaxDesign
                public c getNavigator() {
                    return this.navigator;
                }

                @Override // com.disney.wdpro.profile_ui.ui.activities.base.ScreenBaymaxDesign
                public ScreenBaymaxDesign.Type getScreenDesign() {
                    return this.screenDesign;
                }

                @Override // com.disney.wdpro.profile_ui.ui.activities.base.ScreenBaymaxDesign
                public NavigationUtils getSnowballNavigationUtils() {
                    return this.snowballNavigationUtils;
                }
            };
        }

        private final void navigateForBaymaxIntent(Context activity, Intent intent, int requestCode, ScreenBaymaxDesign currentActivityBaymaxType, Application application) {
            int i = WhenMappings.$EnumSwitchMapping$0[getDefaultBaymaxDesignIfNotSet(currentActivityBaymaxType.getScreenDesign(), application).ordinal()];
            if (i == 1) {
                useCommonNavigation(activity, currentActivityBaymaxType.getNavigator(), intent, requestCode, currentActivityBaymaxType.getSnowballNavigationUtils());
            } else {
                if (i != 2) {
                    throw new IllegalStateException("No design found in order to navigate to next Activity");
                }
                useBaymaxNavigation(activity, currentActivityBaymaxType.getNavigator(), intent, currentActivityBaymaxType.getBottomBarView(), requestCode, currentActivityBaymaxType.getSnowballNavigationUtils());
            }
        }

        private final void navigateForNoBaymaxIntent(Context activity, Intent intent, int requestCode, ScreenBaymaxDesign currentActivityBaymaxType, Application application) {
            int i = WhenMappings.$EnumSwitchMapping$0[getDefaultBaymaxDesignIfNotSet(currentActivityBaymaxType.getScreenDesign(), application).ordinal()];
            if (i != 1 && i != 2) {
                throw new IllegalStateException("No design found in order to navigate to next Activity");
            }
            useCommonNavigation(activity, currentActivityBaymaxType.getNavigator(), intent, requestCode, currentActivityBaymaxType.getSnowballNavigationUtils());
        }

        public static /* synthetic */ void navigateUsingBaymaxConf$default(Companion companion, Context context, Intent intent, int i, int i2, Object obj) {
            if ((i2 & 4) != 0) {
                i = -1;
            }
            companion.navigateUsingBaymaxConf(context, intent, i);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX WARN: Code duplicated, block: B:10:0x003b  */
        @JvmStatic
        public final void useBaymaxNavigation(Context context, c navigator, Intent intent, View bottomBar, int requestCode, NavigationUtils navigationUtils) {
            IntentNavigationEntry.b bVarA;
            if (bottomBar == null || bottomBar.getVisibility() != 0) {
                useCommonNavigation(context, navigator, intent, requestCode, navigationUtils);
                return;
            }
            Intrinsics.checkNotNull(context, "null cannot be cast to non-null type android.app.Activity");
            Activity activity = (Activity) context;
            if (intent.getComponent() != null) {
                ComponentName component = intent.getComponent();
                Intrinsics.checkNotNull(component);
                if (k.class.isAssignableFrom(Class.forName(component.getClassName()))) {
                    bVarA = (IntentNavigationEntry.b) new IntentNavigationEntry.b(intent).withAnimations(HelperBaymaxDesign.ANIMATIONS);
                } else {
                    bVarA = com.disney.wdpro.support.activities.d.Companion.a(activity, intent);
                }
            } else {
                bVarA = com.disney.wdpro.support.activities.d.Companion.a(activity, intent);
            }
            if (requestCode != -1) {
                bVarA.v(requestCode);
            }
            if (navigator == null) {
                ((b) context).navigate("", bVarA.m());
            } else {
                navigator.o(bVarA.m());
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        @JvmStatic
        public final void useCommonNavigation(Context context, c navigator, Intent intent, int requestCode, NavigationUtils navigationUtils) {
            if (navigationUtils != null) {
                if (requestCode == -1) {
                    navigationUtils.navigateToSecondLevelActivity(intent);
                    return;
                } else {
                    navigationUtils.navigateToSecondLevelActivityWithRequestCode(intent, null, requestCode);
                    return;
                }
            }
            IntentNavigationEntry.b bVar = new IntentNavigationEntry.b(intent);
            bVar.withAnimations(HelperBaymaxDesign.ANIMATIONS);
            if (requestCode != -1) {
                bVar.v(requestCode);
            }
            if (navigator != null) {
                navigator.o(bVar.m());
            } else {
                Intrinsics.checkNotNull(context, "null cannot be cast to non-null type com.disney.wdpro.commons.navigation.NavigationExecutor");
                ((b) context).navigate("", bVar.m());
            }
        }

        @JvmStatic
        @NotNull
        public final ScreenBaymaxDesign.Type extractIntentBaymaxDesign(@NotNull Application application, @NotNull Intent intent) {
            Intrinsics.checkNotNullParameter(application, "application");
            Intrinsics.checkNotNullParameter(intent, "intent");
            Serializable serializableExtra = intent.getSerializableExtra(HelperBaymaxDesign.SCREEN_BAYMAX_DESIGN_CONFIG_KEY);
            ScreenBaymaxDesign.Type type = serializableExtra instanceof ScreenBaymaxDesign.Type ? (ScreenBaymaxDesign.Type) serializableExtra : null;
            if (type == null) {
                type = ScreenBaymaxDesign.Type.NOT_SET;
            }
            return getDefaultBaymaxDesignIfNotSet(type, application);
        }

        @JvmStatic
        @NotNull
        public final ScreenBaymaxDesign.Type getDefaultBaymaxDesign(@NotNull Context context) {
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
        @NotNull
        public final SharedTransitionHelper initSharedTransitionHelper(@NotNull Activity activity) {
            Intrinsics.checkNotNullParameter(activity, "activity");
            SharedTransitionHelper sharedTransitionHelper = new SharedTransitionHelper(activity, 0, 2, null);
            SharedTransitionHelper.initSecondLevelActivityTransition$default(sharedTransitionHelper, null, 1, null);
            return sharedTransitionHelper;
        }

        @JvmStatic
        public final void navigateUsingBaymaxConf(@NotNull Context activity, @NotNull Intent intent, int requestCode) {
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
                if (i != 2) {
                    throw new IllegalStateException("No design found in order to navigate to next Activity");
                }
                navigateForBaymaxIntent(activity, intent, requestCode, screenBaymaxDesign, application);
            }
        }

        @JvmStatic
        public final void updateBottomBarVisibility(@NotNull ScreenBaymaxDesign.Type baymaxDesignType, @Nullable View bottomBar, boolean showBottomBar) {
            Intrinsics.checkNotNullParameter(baymaxDesignType, "baymaxDesignType");
            if (baymaxDesignType != ScreenBaymaxDesign.Type.BAYMAX_SCREEN || showBottomBar || bottomBar == null) {
                return;
            }
            bottomBar.setVisibility(8);
        }

        private Companion() {
        }

        /* JADX WARN: Code duplicated, block: B:10:0x0031  */
        public final void updateBottomBarVisibility(@NotNull ScreenBaymaxDesign.Type baymaxDesignType, @Nullable View bottomBar, @NotNull Intent intent, @NotNull a bottomBarViewModel) {
            boolean z;
            Intrinsics.checkNotNullParameter(baymaxDesignType, "baymaxDesignType");
            Intrinsics.checkNotNullParameter(intent, "intent");
            Intrinsics.checkNotNullParameter(bottomBarViewModel, "bottomBarViewModel");
            if (intent.getBooleanExtra(HelperBaymaxDesign.SHOW_BOTTOM_BAR, true)) {
                List list = (List) bottomBarViewModel.y().getValue();
                z = list != null ? list.isEmpty() ^ true : false;
            }
            updateBottomBarVisibility(baymaxDesignType, bottomBar, z);
        }

        @JvmStatic
        public final void navigateUsingBaymaxConf(@NotNull Context context, @NotNull Intent intent) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(intent, "intent");
            navigateUsingBaymaxConf(context, intent, -1);
        }
    }

    @JvmStatic
    @NotNull
    public static final ScreenBaymaxDesign.Type extractIntentBaymaxDesign(@NotNull Application application, @NotNull Intent intent) {
        return INSTANCE.extractIntentBaymaxDesign(application, intent);
    }

    @JvmStatic
    @NotNull
    public static final ScreenBaymaxDesign.Type getDefaultBaymaxDesign(@NotNull Context context) {
        return INSTANCE.getDefaultBaymaxDesign(context);
    }

    @JvmStatic
    private static final ScreenBaymaxDesign.Type getDefaultBaymaxDesignIfNotSet(ScreenBaymaxDesign.Type type, Application application) {
        return INSTANCE.getDefaultBaymaxDesignIfNotSet(type, application);
    }

    @JvmStatic
    @NotNull
    public static final SharedTransitionHelper initSharedTransitionHelper(@NotNull Activity activity) {
        return INSTANCE.initSharedTransitionHelper(activity);
    }

    @JvmStatic
    public static final void navigateUsingBaymaxConf(@NotNull Context context, @NotNull Intent intent) {
        INSTANCE.navigateUsingBaymaxConf(context, intent);
    }

    @JvmStatic
    public static final void updateBottomBarVisibility(@NotNull ScreenBaymaxDesign.Type type, @Nullable View view, boolean z) {
        INSTANCE.updateBottomBarVisibility(type, view, z);
    }

    @JvmStatic
    private static final void useBaymaxNavigation(Context context, c cVar, Intent intent, View view, int i, NavigationUtils navigationUtils) {
        INSTANCE.useBaymaxNavigation(context, cVar, intent, view, i, navigationUtils);
    }

    @JvmStatic
    private static final void useCommonNavigation(Context context, c cVar, Intent intent, int i, NavigationUtils navigationUtils) {
        INSTANCE.useCommonNavigation(context, cVar, intent, i, navigationUtils);
    }

    @JvmStatic
    public static final void navigateUsingBaymaxConf(@NotNull Context context, @NotNull Intent intent, int i) {
        INSTANCE.navigateUsingBaymaxConf(context, intent, i);
    }
}
