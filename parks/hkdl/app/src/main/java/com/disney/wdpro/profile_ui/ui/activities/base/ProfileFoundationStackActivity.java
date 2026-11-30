package com.disney.wdpro.profile_ui.ui.activities.base;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.Parcelable;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.v1;
import com.disney.wdpro.aligator.FragmentNavigationEntry;
import com.disney.wdpro.aligator.d;
import com.disney.wdpro.support.activities.f;
import com.disney.wdpro.support.widget.SnowballHeader;
import com.disney.wdpro.support.widget.q;
import j70.g;
import java.io.Serializable;
import k70.a;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import m70.b;

/* JADX INFO: loaded from: hkdl-dex\classes9.dex */
@Metadata(d1 = {"\u0000s\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\r\n\u0002\b\t\n\u0002\u0010\u0007\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\b\u0005*\u0001=\b&\u0018\u0000 @2\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u0004:\u0001@B\u0007¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\u0007\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0019\u0010\f\u001a\u00020\u000b2\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0014¢\u0006\u0004\b\f\u0010\rJ\u0019\u0010\u000e\u001a\u00020\u000b2\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0014¢\u0006\u0004\b\u000e\u0010\rJ\u0019\u0010\u0011\u001a\u00020\u000b2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u0013\u0010\u0006J\u000f\u0010\u0014\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u0014\u0010\u0006J\u0017\u0010\u0016\u001a\u00020\u000b2\u0006\u0010\u0016\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J'\u0010\u001c\u001a\u00020\u000b2\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u001a\u001a\u00020\u00182\u0006\u0010\u001b\u001a\u00020\u0018H\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ\u000f\u0010\u001f\u001a\u00020\u001eH\u0014¢\u0006\u0004\b\u001f\u0010 J\u001f\u0010%\u001a\u00020\u000b2\u0006\u0010\"\u001a\u00020!2\u0006\u0010$\u001a\u00020#H\u0004¢\u0006\u0004\b%\u0010&J\u0019\u0010(\u001a\u00020\u000b2\b\u0010\u0019\u001a\u0004\u0018\u00010'H\u0016¢\u0006\u0004\b(\u0010)J\u000f\u0010*\u001a\u00020\u000bH\u0016¢\u0006\u0004\b*\u0010\u0006J\u000f\u0010+\u001a\u00020\u000bH\u0016¢\u0006\u0004\b+\u0010\u0006J\u000f\u0010,\u001a\u00020\u000bH\u0016¢\u0006\u0004\b,\u0010\u0006J\u000f\u0010-\u001a\u00020\u000bH\u0016¢\u0006\u0004\b-\u0010\u0006J\u000f\u0010.\u001a\u00020\u000bH\u0016¢\u0006\u0004\b.\u0010\u0006J\u000f\u0010/\u001a\u00020\u000bH\u0016¢\u0006\u0004\b/\u0010\u0006J\u000f\u00100\u001a\u00020\u000bH\u0016¢\u0006\u0004\b0\u0010\u0006J\u0017\u00103\u001a\u00020\u000b2\u0006\u00102\u001a\u000201H\u0016¢\u0006\u0004\b3\u00104J\u000f\u00105\u001a\u00020\u000bH\u0016¢\u0006\u0004\b5\u0010\u0006J\u0017\u00106\u001a\u00020\u000b2\u0006\u00102\u001a\u000201H\u0016¢\u0006\u0004\b6\u00104J\u0017\u00108\u001a\u00020\u000b2\u0006\u0010\u0019\u001a\u000207H\u0016¢\u0006\u0004\b8\u00109J\u0017\u0010:\u001a\u00020\u000b2\u0006\u0010\u0019\u001a\u000207H\u0016¢\u0006\u0004\b:\u00109J\u0017\u0010<\u001a\u00020\u000b2\u0006\u0010;\u001a\u000207H\u0016¢\u0006\u0004\b<\u00109R\u0014\u0010>\u001a\u00020=8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b>\u0010?¨\u0006A"}, d2 = {"Lcom/disney/wdpro/profile_ui/ui/activities/base/ProfileFoundationStackActivity;", "Lcom/disney/wdpro/support/activities/f;", "Lcom/disney/wdpro/support/widget/q;", "Lk70/a;", "Lm70/a;", "<init>", "()V", "confirmPanelConfiguration", "()Lm70/a;", "Landroid/os/Bundle;", "savedInstanceState", "", "onCreate", "(Landroid/os/Bundle;)V", "navigateToPendingFragmentIfNeeded", "Lm70/b;", "panelActions", "attachActionListener", "(Lm70/b;)V", "enableConfirmPanel", "disableConfirmPanel", "", "preventBackPress", "(Z)V", "", "title", "yesCancelButtonText", "noButtonText", "changeConfirmPanelTexts", "(III)V", "Lcom/disney/wdpro/support/widget/SnowballHeader;", "resolveSnowballHeader", "()Lcom/disney/wdpro/support/widget/SnowballHeader;", "Lcom/disney/wdpro/profile_ui/ui/activities/base/ScreenBaymaxDesign$Type;", "baymaxDesign", "Landroid/content/Intent;", "intent", "updateProfileBottomBarVisibility", "(Lcom/disney/wdpro/profile_ui/ui/activities/base/ScreenBaymaxDesign$Type;Landroid/content/Intent;)V", "", "setScreenTitle", "(Ljava/lang/CharSequence;)V", "hideHeader", "hideHeaderNoAnimation", "showHeader", "showHeaderTitle", "hideHeaderTitle", "showHeaderDivider", "hideHeaderDivider", "", "opacity", "setHeaderOpacity", "(F)V", "enableHeaderAndSwipe", "disableHeaderAndSwipe", "", "setScreenTitleContentDescription", "(Ljava/lang/String;)V", "setScreenTitleContentDescriptionWithoutHeading", "screenName", "announceScreenName", "com/disney/wdpro/profile_ui/ui/activities/base/ProfileFoundationStackActivity$foundationConfirmPanelConfiguration$1", "foundationConfirmPanelConfiguration", "Lcom/disney/wdpro/profile_ui/ui/activities/base/ProfileFoundationStackActivity$foundationConfirmPanelConfiguration$1;", "Companion", "profile-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public abstract class ProfileFoundationStackActivity extends f implements q, a, m70.a {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final String PENDING_NAVIGATION_KEY = "SwipeToDismissActivity.PendingNavigation";
    private final ProfileFoundationStackActivity$foundationConfirmPanelConfiguration$1 foundationConfirmPanelConfiguration = new m70.a() { // from class: com.disney.wdpro.profile_ui.ui.activities.base.ProfileFoundationStackActivity$foundationConfirmPanelConfiguration$1
        @Override // m70.a
        public void attachActionListener(b panelActions) {
        }

        @Override // m70.a
        public void changeConfirmPanelTexts(int title, int yesCancelButtonText, int noButtonText) {
        }

        @Override // m70.a
        public void disableConfirmPanel() {
        }

        @Override // m70.a
        public void enableConfirmPanel() {
        }

        @Override // m70.a
        public void preventBackPress(boolean preventBackPress) {
        }
    };

    @Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\bJ\u001f\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\f\u0010\rJ1\u0010\u0015\u001a\u00020\t2\u0006\u0010\u000f\u001a\u00020\u000e2\u000e\u0010\u0012\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00110\u00102\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013H\u0007¢\u0006\u0004\b\u0015\u0010\u0016R\u0014\u0010\u0018\u001a\u00020\u00178\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019¨\u0006\u001a"}, d2 = {"Lcom/disney/wdpro/profile_ui/ui/activities/base/ProfileFoundationStackActivity$Companion;", "", "<init>", "()V", "Lcom/disney/wdpro/profile_ui/ui/activities/base/ScreenBaymaxDesign$Type;", "baymaxDesign", "Lcom/disney/wdpro/aligator/d;", "resolveScreenType", "(Lcom/disney/wdpro/profile_ui/ui/activities/base/ScreenBaymaxDesign$Type;)Lcom/disney/wdpro/aligator/d;", "Landroid/content/Intent;", "intent", "", "applyScreenType", "(Landroid/content/Intent;Lcom/disney/wdpro/profile_ui/ui/activities/base/ScreenBaymaxDesign$Type;)V", "Landroid/content/Context;", "context", "Ljava/lang/Class;", "Lcom/disney/wdpro/profile_ui/ui/activities/base/ProfileFoundationStackActivity;", "activityClass", "Lcom/disney/wdpro/aligator/FragmentNavigationEntry;", "pendingNavigation", "createStackIntent", "(Landroid/content/Context;Ljava/lang/Class;Lcom/disney/wdpro/aligator/FragmentNavigationEntry;)Landroid/content/Intent;", "", "PENDING_NAVIGATION_KEY", "Ljava/lang/String;", "profile-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nProfileFoundationStackActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ProfileFoundationStackActivity.kt\ncom/disney/wdpro/profile_ui/ui/activities/base/ProfileFoundationStackActivity$Companion\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,204:1\n1#2:205\n*E\n"})
    public static final class Companion {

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
                    iArr[ScreenBaymaxDesign.Type.NO_BAYMAX_SCREEN.ordinal()] = 2;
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

        @JvmStatic
        public final void applyScreenType(Intent intent, ScreenBaymaxDesign.Type baymaxDesign) {
            Intrinsics.checkNotNullParameter(intent, "intent");
            Intrinsics.checkNotNullParameter(baymaxDesign, "baymaxDesign");
            intent.putExtra("aligator_extra_activity_type", (Serializable) resolveScreenType(baymaxDesign));
        }

        @JvmStatic
        public final Intent createStackIntent(Context context, Class<? extends ProfileFoundationStackActivity> activityClass, FragmentNavigationEntry pendingNavigation) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(activityClass, "activityClass");
            Intent intent = new Intent(context, activityClass);
            if (pendingNavigation != null) {
                intent.putExtra("SwipeToDismissActivity.PendingNavigation", (Parcelable) pendingNavigation);
            }
            intent.putExtra("aligator_extra_activity_type", (Serializable) d.STACK);
            return intent;
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
        @JvmStatic
        public final d resolveScreenType(ScreenBaymaxDesign.Type baymaxDesign) throws NoWhenBranchMatchedException {
            Intrinsics.checkNotNullParameter(baymaxDesign, "baymaxDesign");
            int i = WhenMappings.$EnumSwitchMapping$0[baymaxDesign.ordinal()];
            if (i == 1) {
                return d.FOUNDATION;
            }
            if (i == 2 || i == 3) {
                return d.STACK;
            }
            throw new NoWhenBranchMatchedException();
        }

        private Companion() {
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[d.values().length];
            try {
                iArr[d.STACK.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[d.FOUNDATION.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    @JvmStatic
    public static final void applyScreenType(Intent intent, ScreenBaymaxDesign.Type type) {
        INSTANCE.applyScreenType(intent, type);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private final m70.a confirmPanelConfiguration() throws NoWhenBranchMatchedException {
        int i = WhenMappings.$EnumSwitchMapping$0[getType().ordinal()];
        if (i == 1) {
            return getStackComponent();
        }
        if (i == 2) {
            return this.foundationConfirmPanelConfiguration;
        }
        throw new NoWhenBranchMatchedException();
    }

    @JvmStatic
    public static final Intent createStackIntent(Context context, Class<? extends ProfileFoundationStackActivity> cls, FragmentNavigationEntry fragmentNavigationEntry) {
        return INSTANCE.createStackIntent(context, cls, fragmentNavigationEntry);
    }

    @JvmStatic
    public static final d resolveScreenType(ScreenBaymaxDesign.Type type) {
        return INSTANCE.resolveScreenType(type);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void announceScreenName(String screenName) {
        Intrinsics.checkNotNullParameter(screenName, "screenName");
        v80.b.w(this, screenName);
    }

    @Override // m70.a
    public void attachActionListener(b panelActions) {
        confirmPanelConfiguration().attachActionListener(panelActions);
    }

    @Override // m70.a
    public void changeConfirmPanelTexts(int title, int yesCancelButtonText, int noButtonText) {
        confirmPanelConfiguration().changeConfirmPanelTexts(title, yesCancelButtonText, noButtonText);
    }

    @Override // m70.a
    public void disableConfirmPanel() {
        confirmPanelConfiguration().disableConfirmPanel();
    }

    public void disableHeaderAndSwipe(float opacity) {
        resolveSnowballHeader().g(opacity);
    }

    @Override // m70.a
    public void enableConfirmPanel() {
        confirmPanelConfiguration().enableConfirmPanel();
    }

    public void enableHeaderAndSwipe() {
        resolveSnowballHeader().h();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public void hideHeader() throws NoWhenBranchMatchedException {
        int i = WhenMappings.$EnumSwitchMapping$0[getType().ordinal()];
        if (i == 1) {
            getStackComponent().hideHeader();
        } else {
            if (i != 2) {
                throw new NoWhenBranchMatchedException();
            }
            resolveSnowballHeader().setVisibility(8);
        }
    }

    public void hideHeaderDivider() {
        resolveSnowballHeader().getDividerView().setVisibility(8);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public void hideHeaderNoAnimation() throws NoWhenBranchMatchedException {
        int i = WhenMappings.$EnumSwitchMapping$0[getType().ordinal()];
        if (i == 1) {
            getStackComponent().hideHeaderNoAnimation();
        } else {
            if (i != 2) {
                throw new NoWhenBranchMatchedException();
            }
            resolveSnowballHeader().setVisibility(8);
        }
    }

    public void hideHeaderTitle() {
        resolveSnowballHeader().setVisibility(8);
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected void navigateToPendingFragmentIfNeeded(Bundle savedInstanceState) {
        FragmentNavigationEntry parcelableExtra;
        if (savedInstanceState == null && (parcelableExtra = getIntent().getParcelableExtra("SwipeToDismissActivity.PendingNavigation")) != null) {
            ((com.disney.wdpro.commons.d) this).navigator.v((Fragment) parcelableExtra.getTarget()).m().navigate();
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.disney.wdpro.support.activities.f
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        navigateToPendingFragmentIfNeeded(savedInstanceState);
    }

    @Override // m70.a
    public void preventBackPress(boolean preventBackPress) {
        confirmPanelConfiguration().preventBackPress(preventBackPress);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    protected SnowballHeader resolveSnowballHeader() throws NoWhenBranchMatchedException {
        int i = WhenMappings.$EnumSwitchMapping$0[getType().ordinal()];
        if (i == 1) {
            return getStackComponent().getToolbar();
        }
        if (i != 2) {
            throw new NoWhenBranchMatchedException();
        }
        SnowballHeader snowballHeader = (SnowballHeader) findViewById(g.snowball_header);
        if (snowballHeader != null) {
            return snowballHeader;
        }
        throw new IllegalStateException("snowball_header is missing; Baymax foundation screens must use R.layout.foundation_activity");
    }

    public void setHeaderOpacity(float opacity) {
        resolveSnowballHeader().setAlpha(opacity);
    }

    @Override // com.disney.wdpro.support.widget.q
    public void setScreenTitle(CharSequence title) {
        resolveSnowballHeader().setHeaderTitle(title);
    }

    public void setScreenTitleContentDescription(String title) {
        Intrinsics.checkNotNullParameter(title, "title");
        resolveSnowballHeader().setTitleContentDescription(title);
    }

    public void setScreenTitleContentDescriptionWithoutHeading(String title) {
        Intrinsics.checkNotNullParameter(title, "title");
        resolveSnowballHeader().setScreenTitleContentDescriptionWithoutHeading(title);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public void showHeader() throws NoWhenBranchMatchedException {
        int i = WhenMappings.$EnumSwitchMapping$0[getType().ordinal()];
        if (i == 1) {
            getStackComponent().showHeader();
        } else {
            if (i != 2) {
                throw new NoWhenBranchMatchedException();
            }
            resolveSnowballHeader().setVisibility(0);
        }
    }

    public void showHeaderDivider() {
        resolveSnowballHeader().getDividerView().setVisibility(0);
    }

    public void showHeaderTitle() {
        resolveSnowballHeader().setVisibility(0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected final void updateProfileBottomBarVisibility(ScreenBaymaxDesign.Type baymaxDesign, Intent intent) {
        Intrinsics.checkNotNullParameter(baymaxDesign, "baymaxDesign");
        Intrinsics.checkNotNullParameter(intent, "intent");
        if (getType() != d.FOUNDATION) {
            return;
        }
        View viewFindViewById = findViewById(g.tabContainer);
        po.b application = getApplication();
        Intrinsics.checkNotNull(application, "null cannot be cast to non-null type com.disney.wdpro.commons.di.CommonsComponentProvider");
        HelperBaymaxDesign.INSTANCE.updateBottomBarVisibility(baymaxDesign, viewFindViewById, intent, (ln0.a) v1.d(this, application.s().d()).a(ln0.a.class));
    }
}
