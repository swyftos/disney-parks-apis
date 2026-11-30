package com.disney.wdpro.profile_ui.ui.activities.base;

import android.app.Application;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import com.disney.wdpro.aligator.c;
import com.disney.wdpro.commons.d;
import com.disney.wdpro.profile_ui.R;
import com.disney.wdpro.profile_ui.ui.activities.ProfileSecondLevelActivity;
import com.disney.wdpro.profile_ui.utils.NavigationUtils;
import com.disney.wdpro.support.views.DisneySlidingUpPanelLayout;
import com.disney.wdpro.support.widget.SnowballHeader;
import h70.g;
import kotlin.Metadata;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\b&\u0018\u00002\u00020\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0006\u0010\u0004J\u000f\u0010\u0007\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0007\u0010\u0004J\u0019\u0010\n\u001a\u00020\u00052\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0014¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH\u0017¢\u0006\u0004\b\r\u0010\u000eR\u0018\u0010\u0010\u001a\u0004\u0018\u00010\u000f8\u0004@\u0004X\u0085\u000e¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011R$\u0010\u0013\u001a\u0004\u0018\u00010\u00128\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R\"\u0010\u001a\u001a\u00020\u00198\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001fR\u0014\u0010!\u001a\u00020\u00198VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b \u0010\u001dR\u0014\u0010%\u001a\u00020\"8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b#\u0010$R\u0016\u0010'\u001a\u0004\u0018\u00010\u00128VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b&\u0010\u0016R\u0016\u0010+\u001a\u0004\u0018\u00010(8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b)\u0010*¨\u0006,"}, d2 = {"Lcom/disney/wdpro/profile_ui/ui/activities/base/ProfileFoundationConfig;", "Lcom/disney/wdpro/profile_ui/ui/activities/ProfileSecondLevelActivity;", "Lcom/disney/wdpro/profile_ui/ui/activities/base/ScreenBaymaxDesign;", "<init>", "()V", "", "disableSlidingPanelSwipe", "clearContentBottomMarginWhenBottomBarHidden", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "", "getLayoutResourceId", "()I", "Lcom/disney/wdpro/support/widget/SnowballHeader;", "snowballHeader", "Lcom/disney/wdpro/support/widget/SnowballHeader;", "Landroid/view/View;", "bottomBar", "Landroid/view/View;", "getBottomBar", "()Landroid/view/View;", "setBottomBar", "(Landroid/view/View;)V", "Lcom/disney/wdpro/profile_ui/ui/activities/base/ScreenBaymaxDesign$Type;", "screenBaymaxDesign", "Lcom/disney/wdpro/profile_ui/ui/activities/base/ScreenBaymaxDesign$Type;", "getScreenBaymaxDesign", "()Lcom/disney/wdpro/profile_ui/ui/activities/base/ScreenBaymaxDesign$Type;", "setScreenBaymaxDesign", "(Lcom/disney/wdpro/profile_ui/ui/activities/base/ScreenBaymaxDesign$Type;)V", "getScreenDesign", "screenDesign", "Lcom/disney/wdpro/aligator/c;", "getNavigator", "()Lcom/disney/wdpro/aligator/c;", "navigator", "getBottomBarView", "bottomBarView", "Lcom/disney/wdpro/profile_ui/utils/NavigationUtils;", "getSnowballNavigationUtils", "()Lcom/disney/wdpro/profile_ui/utils/NavigationUtils;", "snowballNavigationUtils", "profile-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public abstract class ProfileFoundationConfig extends ProfileSecondLevelActivity implements ScreenBaymaxDesign {

    @Nullable
    private View bottomBar;

    @NotNull
    private ScreenBaymaxDesign.Type screenBaymaxDesign = ScreenBaymaxDesign.Type.NOT_SET;

    @JvmField
    @Nullable
    protected SnowballHeader snowballHeader;

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[ScreenBaymaxDesign.Type.values().length];
            try {
                iArr[ScreenBaymaxDesign.Type.NO_BAYMAX_SCREEN.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    private final void clearContentBottomMarginWhenBottomBarHidden() {
        View view = this.bottomBar;
        if (view == null || view.getVisibility() != 8) {
            return;
        }
        View viewFindViewById = findViewById(g.fragment_container);
        ViewGroup.LayoutParams layoutParams = viewFindViewById != null ? viewFindViewById.getLayoutParams() : null;
        ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams : null;
        if (marginLayoutParams != null) {
            marginLayoutParams.bottomMargin = 0;
        }
    }

    private final void disableSlidingPanelSwipe() {
        DisneySlidingUpPanelLayout disneySlidingUpPanelLayoutFindViewById = findViewById(g.sliding_layout);
        if (disneySlidingUpPanelLayoutFindViewById != null) {
            disneySlidingUpPanelLayoutFindViewById.setTouchEnabled(false);
        }
        View viewFindViewById = findViewById(g.img_pulldown_button);
        if (viewFindViewById != null) {
            viewFindViewById.setVisibility(8);
            viewFindViewById.setClickable(false);
            viewFindViewById.setAlpha(0.0f);
        }
    }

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
        return WhenMappings.$EnumSwitchMapping$0[this.screenBaymaxDesign.ordinal()] == 1 ? super.getLayoutResourceId() : R.layout.activity_profile_view;
    }

    @Override // com.disney.wdpro.profile_ui.ui.activities.base.ScreenBaymaxDesign
    @NotNull
    public c getNavigator() {
        c cVar = ((d) this).navigator;
        Intrinsics.checkNotNullExpressionValue(cVar, "navigator");
        return cVar;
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

    @Override // com.disney.wdpro.profile_ui.ui.activities.base.ScreenBaymaxDesign
    @Nullable
    public NavigationUtils getSnowballNavigationUtils() {
        return getNavigationUtils();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.disney.wdpro.profile_ui.ui.activities.ProfileSecondLevelActivity, com.disney.wdpro.profile_ui.ui.activities.base.ProfileFoundationStackActivity
    protected void onCreate(@Nullable Bundle savedInstanceState) {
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
        super.onCreate(savedInstanceState);
        this.snowballHeader = resolveSnowballHeader();
        if (this.screenBaymaxDesign == ScreenBaymaxDesign.Type.BAYMAX_SCREEN) {
            disableSlidingPanelSwipe();
            this.bottomBar = findViewById(g.tabContainer);
            ScreenBaymaxDesign.Type type = this.screenBaymaxDesign;
            Intent intent3 = getIntent();
            Intrinsics.checkNotNullExpressionValue(intent3, "getIntent(...)");
            updateProfileBottomBarVisibility(type, intent3);
            clearContentBottomMarginWhenBottomBarHidden();
        }
    }

    protected final void setBottomBar(@Nullable View view) {
        this.bottomBar = view;
    }

    protected final void setScreenBaymaxDesign(@NotNull ScreenBaymaxDesign.Type type) {
        Intrinsics.checkNotNullParameter(type, "<set-?>");
        this.screenBaymaxDesign = type;
    }
}
