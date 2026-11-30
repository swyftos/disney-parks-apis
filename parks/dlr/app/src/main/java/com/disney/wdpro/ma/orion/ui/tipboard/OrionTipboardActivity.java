package com.disney.wdpro.ma.orion.ui.tipboard;

import android.R;
import android.annotation.SuppressLint;
import android.content.ComponentCallbacks2;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcelable;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.core.view.f1;
import androidx.core.view.l1;
import androidx.core.view.n1;
import androidx.core.view.r0;
import com.disney.wdpro.aligator.c;
import com.disney.wdpro.commons.d;
import com.disney.wdpro.ma.orion.hub.OrionHubActions;
import com.disney.wdpro.ma.orion.hub.OrionHubTabType;
import com.disney.wdpro.ma.orion.hub.OrionHubViewModel;
import com.disney.wdpro.ma.orion.hub.ShouldEnableLLTogglePreset;
import com.disney.wdpro.ma.orion.ui.common.ScreenNavigationHelper;
import com.disney.wdpro.ma.orion.ui.common.deeplinks.OrionDeepLinkConstants;
import com.disney.wdpro.ma.orion.ui.di.OrionUiSubComponentProvider;
import com.disney.wdpro.ma.orion.ui.experiences.OrionExperienceTimeFragment;
import com.disney.wdpro.ma.orion.ui.experiences.di.OrionExperienceTimeFragmentSubComponent;
import com.disney.wdpro.ma.orion.ui.experiences.di.OrionExperienceTimeFragmentSubcomponentBuilderProvider;
import com.disney.wdpro.ma.orion.ui.hub.CheckCanDoPullToRefreshExtraConditionProvider;
import com.disney.wdpro.ma.orion.ui.hub.di.OrionHubModule;
import com.disney.wdpro.ma.orion.ui.tipboard.di.OrionTipBoardActivityModule;
import com.disney.wdpro.ma.orion.ui.tipboard.di.OrionTipBoardActivitySubcomponent;
import com.disney.wdpro.ma.orion.ui.tipboard.di.OrionTipBoardActivitySubcomponentProvider;
import com.disney.wdpro.ma.support.core.common.DaggerOptionalFoundationStackActivity;
import com.disney.wdpro.ma.support.core.common.MAEdgeToEdgeActivityPreferences;
import com.disney.wdpro.ma.support.core.common.MAEdgeToEdgeExt;
import com.disney.wdpro.ma.support.core.common.MANavigationIconFactory;
import com.disney.wdpro.ma.support.core.graphics.MAColorType;
import com.disney.wdpro.ma.support.core.result.Result;
import com.disney.wdpro.support.bottombar.i0;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import javax.inject.Inject;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import m4.e;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000¨\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u0000 X2\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u00042\u00020\u00052\u00020\u00062\u00020\u00072\u00020\b:\u0001XB\u0007¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\f\u0010\nJ\u000f\u0010\r\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\r\u0010\nJ\u000f\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u0019\u0010\u0016\u001a\u00020\u000b2\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014H\u0015¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0019\u001a\u00020\u0018H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u001f\u0010\u001e\u001a\u00020\u000b2\u0006\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u001d\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ\u000f\u0010!\u001a\u00020 H\u0016¢\u0006\u0004\b!\u0010\"J\u0017\u0010$\u001a\u00020\u000b2\u0006\u0010#\u001a\u00020\u0011H\u0016¢\u0006\u0004\b$\u0010%J\u0011\u0010'\u001a\u0004\u0018\u00010&H\u0016¢\u0006\u0004\b'\u0010(J\u000f\u0010)\u001a\u00020\u0011H\u0016¢\u0006\u0004\b)\u0010\u0013J\u000f\u0010+\u001a\u00020*H\u0016¢\u0006\u0004\b+\u0010,J!\u0010/\u001a\u00020\u000b2\u0006\u0010\u001c\u001a\u00020\u001b2\b\u0010.\u001a\u0004\u0018\u00010-H\u0016¢\u0006\u0004\b/\u00100J)\u00105\u001a\u00020\u000b2\u0006\u00101\u001a\u00020\u000e2\u0006\u00102\u001a\u00020\u000e2\b\u00104\u001a\u0004\u0018\u000103H\u0015¢\u0006\u0004\b5\u00106J\u000f\u00107\u001a\u00020\u000bH\u0016¢\u0006\u0004\b7\u0010\nJ\u0017\u0010:\u001a\u00020\u000b2\u0006\u00109\u001a\u000208H\u0016¢\u0006\u0004\b:\u0010;J\u000f\u0010<\u001a\u00020\u0011H\u0016¢\u0006\u0004\b<\u0010\u0013J\u000f\u0010=\u001a\u00020\u0011H\u0016¢\u0006\u0004\b=\u0010\u0013R\"\u0010?\u001a\u00020>8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b?\u0010@\u001a\u0004\bA\u0010B\"\u0004\bC\u0010DR\"\u0010F\u001a\u00020E8\u0016@\u0016X\u0096.¢\u0006\u0012\n\u0004\bF\u0010G\u001a\u0004\bH\u0010I\"\u0004\bJ\u0010KR\"\u0010M\u001a\u00020L8\u0016@\u0016X\u0096.¢\u0006\u0012\n\u0004\bM\u0010N\u001a\u0004\bO\u0010P\"\u0004\bQ\u0010RR\u0018\u0010T\u001a\u0004\u0018\u00010S8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bT\u0010UR\u0014\u0010W\u001a\u00020\u000e8TX\u0094\u0004¢\u0006\u0006\u001a\u0004\bV\u0010\u0010¨\u0006Y"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/tipboard/OrionTipboardActivity;", "Lcom/disney/wdpro/ma/support/core/common/DaggerOptionalFoundationStackActivity;", "Lcom/disney/wdpro/ma/orion/ui/tipboard/di/OrionTipBoardActivitySubcomponentProvider;", "Lcom/disney/wdpro/ma/orion/ui/experiences/di/OrionExperienceTimeFragmentSubcomponentBuilderProvider;", "Lcom/disney/wdpro/ma/orion/hub/OrionHubActions;", "Lcom/disney/wdpro/ma/orion/ui/common/ScreenNavigationHelper;", "Lcom/disney/wdpro/ma/orion/ui/hub/CheckCanDoPullToRefreshExtraConditionProvider;", "Lcom/disney/wdpro/ma/orion/ui/tipboard/OrionStatusBarColorHelper;", "Lcom/disney/wdpro/ma/support/core/common/MAEdgeToEdgeActivityPreferences;", "<init>", "()V", "", "injectDependencies", "enforceLightStatusAndNavBar", "", "getLayoutResourceId", "()I", "", "canDoPullToRefresh", "()Z", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "Lcom/disney/wdpro/aligator/c;", "getNavigator", "()Lcom/disney/wdpro/aligator/c;", "Lcom/disney/wdpro/ma/orion/hub/OrionHubTabType;", "tabType", "isAnimated", "setTabSelected", "(Lcom/disney/wdpro/ma/orion/hub/OrionHubTabType;Z)V", "Lcom/disney/wdpro/ma/orion/hub/OrionHubViewModel$OrionHubToolbarState;", "getToolbarState", "()Lcom/disney/wdpro/ma/orion/hub/OrionHubViewModel$OrionHubToolbarState;", "expanded", "setToolbarExpanded", "(Z)V", "Ljava/time/LocalDate;", "getDisplayDate", "()Ljava/time/LocalDate;", "shouldRefreshPlans", "Lcom/disney/wdpro/ma/orion/hub/ShouldEnableLLTogglePreset;", OrionDeepLinkConstants.TipboardParams.SHOULD_ENABLE_LL_TOGGLE, "()Lcom/disney/wdpro/ma/orion/hub/ShouldEnableLLTogglePreset;", "", "parkId", "switchTab", "(Lcom/disney/wdpro/ma/orion/hub/OrionHubTabType;Ljava/lang/String;)V", OrionDeepLinkConstants.REQUEST_CODE_KEY, "resultCode", "Landroid/content/Intent;", "data", "onActivityResult", "(IILandroid/content/Intent;)V", "resetStatusBarColor", "Lcom/disney/wdpro/ma/support/core/graphics/MAColorType;", "color", "setStatusBarColor", "(Lcom/disney/wdpro/ma/support/core/graphics/MAColorType;)V", "shouldSkipTopPadding", "shouldSkipBottomPadding", "Lcom/disney/wdpro/ma/support/core/common/MANavigationIconFactory;", "navigationIconFactory", "Lcom/disney/wdpro/ma/support/core/common/MANavigationIconFactory;", "getNavigationIconFactory", "()Lcom/disney/wdpro/ma/support/core/common/MANavigationIconFactory;", "setNavigationIconFactory", "(Lcom/disney/wdpro/ma/support/core/common/MANavigationIconFactory;)V", "Lcom/disney/wdpro/ma/orion/ui/tipboard/di/OrionTipBoardActivitySubcomponent;", "tipboardActivitySubcomponent", "Lcom/disney/wdpro/ma/orion/ui/tipboard/di/OrionTipBoardActivitySubcomponent;", "getTipboardActivitySubcomponent", "()Lcom/disney/wdpro/ma/orion/ui/tipboard/di/OrionTipBoardActivitySubcomponent;", "setTipboardActivitySubcomponent", "(Lcom/disney/wdpro/ma/orion/ui/tipboard/di/OrionTipBoardActivitySubcomponent;)V", "Lcom/disney/wdpro/ma/orion/ui/experiences/di/OrionExperienceTimeFragmentSubComponent$Builder;", "experienceTimeFragmentSubcomponentBuilder", "Lcom/disney/wdpro/ma/orion/ui/experiences/di/OrionExperienceTimeFragmentSubComponent$Builder;", "getExperienceTimeFragmentSubcomponentBuilder", "()Lcom/disney/wdpro/ma/orion/ui/experiences/di/OrionExperienceTimeFragmentSubComponent$Builder;", "setExperienceTimeFragmentSubcomponentBuilder", "(Lcom/disney/wdpro/ma/orion/ui/experiences/di/OrionExperienceTimeFragmentSubComponent$Builder;)V", "Lcom/disney/wdpro/ma/orion/ui/tipboard/OrionTipboardConfig;", "orionTipboardConfig", "Lcom/disney/wdpro/ma/orion/ui/tipboard/OrionTipboardConfig;", "getContentContainerId", "contentContainerId", "Companion", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nOrionTipboardActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OrionTipboardActivity.kt\ncom/disney/wdpro/ma/orion/ui/tipboard/OrionTipboardActivity\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 IntentExtensions.kt\ncom/disney/wdpro/ma/support/core/extensions/IntentExtensionsKt\n+ 4 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 5 View.kt\nandroidx/core/view/ViewKt\n*L\n1#1,241:1\n1#2:242\n9#3,4:243\n808#4,11:247\n1869#4,2:258\n327#5,4:260\n*S KotlinDebug\n*F\n+ 1 OrionTipboardActivity.kt\ncom/disney/wdpro/ma/orion/ui/tipboard/OrionTipboardActivity\n*L\n104#1:243,4\n182#1:247,11\n214#1:258,2\n125#1:260,4\n*E\n"})
public final class OrionTipboardActivity extends DaggerOptionalFoundationStackActivity implements OrionTipBoardActivitySubcomponentProvider, OrionExperienceTimeFragmentSubcomponentBuilderProvider, OrionHubActions, ScreenNavigationHelper, CheckCanDoPullToRefreshExtraConditionProvider, OrionStatusBarColorHelper, MAEdgeToEdgeActivityPreferences {

    @NotNull
    private static final String ARG_TIPBOARD_CONFIG = "ARG_TIPBOARD_CONFIG";
    public OrionExperienceTimeFragmentSubComponent.Builder experienceTimeFragmentSubcomponentBuilder;

    @Inject
    public MANavigationIconFactory navigationIconFactory;

    @Nullable
    private OrionTipboardConfig orionTipboardConfig;
    public OrionTipBoardActivitySubcomponent tipboardActivitySubcomponent;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\f"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/tipboard/OrionTipboardActivity$Companion;", "", "<init>", "()V", OrionTipboardActivity.ARG_TIPBOARD_CONFIG, "", "createIntent", "Landroid/content/Intent;", "context", "Landroid/content/Context;", "config", "Lcom/disney/wdpro/ma/orion/ui/tipboard/OrionTipboardConfig;", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final Intent createIntent(@NotNull Context context, @NotNull OrionTipboardConfig config) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(config, "config");
            Intent intent = new Intent(context, (Class<?>) OrionTipboardActivity.class);
            intent.putExtra(OrionTipboardActivity.ARG_TIPBOARD_CONFIG, config);
            return intent;
        }

        private Companion() {
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void enforceLightStatusAndNavBar() {
        n1 n1VarB = f1.b(getWindow(), getWindow().getDecorView());
        Intrinsics.checkNotNullExpressionValue(n1VarB, "getInsetsController(...)");
        n1VarB.d(true);
        n1VarB.c(true);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void injectDependencies() {
        ComponentCallbacks2 application = getApplication();
        Intrinsics.checkNotNull(application, "null cannot be cast to non-null type com.disney.wdpro.ma.orion.ui.di.OrionUiSubComponentProvider");
        OrionTipBoardActivitySubcomponent orionTipBoardActivitySubcomponentPlus = ((OrionUiSubComponentProvider) application).getOrionUiSubComponent().getActivitySubComponent().plus(new OrionTipBoardActivityModule(), new OrionHubModule(this));
        orionTipBoardActivitySubcomponentPlus.inject(this);
        setExperienceTimeFragmentSubcomponentBuilder(orionTipBoardActivitySubcomponentPlus.getExperienceTimeFragmentSubComponentBuilder());
        setTipboardActivitySubcomponent(orionTipBoardActivitySubcomponentPlus);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onCreate$lambda$2(OrionTipboardActivity orionTipboardActivity) {
        e eVarG;
        l1 l1VarG = r0.G(orionTipboardActivity.findViewById(R.id.content));
        int i = (l1VarG == null || (eVarG = l1VarG.g(l1.r.h())) == null) ? 0 : eVarG.b;
        View viewFindViewById = orionTipboardActivity.findViewById(com.disney.wdpro.ma.orion.ui.R.id.status_bar_scrim);
        if (viewFindViewById != null) {
            ViewGroup.LayoutParams layoutParams = viewFindViewById.getLayoutParams();
            if (layoutParams == null) {
                throw new NullPointerException("null cannot be cast to non-null type android.widget.LinearLayout.LayoutParams");
            }
            LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) layoutParams;
            layoutParams2.height = i;
            viewFindViewById.setLayoutParams(layoutParams2);
        }
    }

    @Override // com.disney.wdpro.ma.orion.ui.hub.CheckCanDoPullToRefreshExtraConditionProvider
    public boolean canDoPullToRefresh() {
        return true;
    }

    @Override // com.disney.wdpro.ma.orion.ui.common.ScreenNavigationHelper
    public /* bridge */ void finishContainingActivity() {
        super.finishContainingActivity();
    }

    protected int getContentContainerId() {
        return com.disney.wdpro.ma.orion.ui.R.id.container;
    }

    @Nullable
    public LocalDate getDisplayDate() {
        return null;
    }

    @Override // com.disney.wdpro.ma.orion.ui.experiences.di.OrionExperienceTimeFragmentSubcomponentBuilderProvider
    @NotNull
    public OrionExperienceTimeFragmentSubComponent.Builder getExperienceTimeFragmentSubcomponentBuilder() {
        OrionExperienceTimeFragmentSubComponent.Builder builder = this.experienceTimeFragmentSubcomponentBuilder;
        if (builder != null) {
            return builder;
        }
        Intrinsics.throwUninitializedPropertyAccessException("experienceTimeFragmentSubcomponentBuilder");
        return null;
    }

    public int getLayoutResourceId() {
        return com.disney.wdpro.ma.orion.ui.R.layout.activity_orion_tipboard;
    }

    @NotNull
    public final MANavigationIconFactory getNavigationIconFactory() {
        MANavigationIconFactory mANavigationIconFactory = this.navigationIconFactory;
        if (mANavigationIconFactory != null) {
            return mANavigationIconFactory;
        }
        Intrinsics.throwUninitializedPropertyAccessException("navigationIconFactory");
        return null;
    }

    @Override // com.disney.wdpro.ma.orion.ui.common.ScreenNavigationHelper
    @NotNull
    public c getNavigator() {
        c cVar = ((d) this).navigator;
        Intrinsics.checkNotNullExpressionValue(cVar, "navigator");
        return cVar;
    }

    @Override // com.disney.wdpro.ma.orion.ui.tipboard.di.OrionTipBoardActivitySubcomponentProvider
    @NotNull
    public OrionTipBoardActivitySubcomponent getTipboardActivitySubcomponent() {
        OrionTipBoardActivitySubcomponent orionTipBoardActivitySubcomponent = this.tipboardActivitySubcomponent;
        if (orionTipBoardActivitySubcomponent != null) {
            return orionTipBoardActivitySubcomponent;
        }
        Intrinsics.throwUninitializedPropertyAccessException("tipboardActivitySubcomponent");
        return null;
    }

    @NotNull
    public OrionHubViewModel.OrionHubToolbarState getToolbarState() {
        return OrionHubViewModel.OrionHubToolbarState.Expanded.INSTANCE;
    }

    @Override // com.disney.wdpro.ma.orion.ui.common.ScreenNavigationHelper
    public /* bridge */ void navigateOneStepBack() {
        super.navigateOneStepBack();
    }

    @Deprecated(message = "Deprecated in Java")
    protected void onActivityResult(int requestCode, int resultCode, @Nullable Intent data) {
        super/*com.disney.wdpro.commons.d*/.onActivityResult(requestCode, resultCode, data);
        Objects.toString(data);
        List listE0 = getSupportFragmentManager().E0();
        Intrinsics.checkNotNullExpressionValue(listE0, "getFragments(...)");
        ArrayList arrayList = new ArrayList();
        for (Object obj : listE0) {
            if (obj instanceof OrionExperienceTimeFragment) {
                arrayList.add(obj);
            }
        }
        OrionExperienceTimeFragment orionExperienceTimeFragment = (OrionExperienceTimeFragment) CollectionsKt.firstOrNull(arrayList);
        if (orionExperienceTimeFragment != null) {
            orionExperienceTimeFragment.onActivityResult(requestCode, resultCode, data);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @SuppressLint({"CommitTransaction"})
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        Parcelable parcelable;
        injectDependencies();
        MAEdgeToEdgeExt mAEdgeToEdgeExt = MAEdgeToEdgeExt.INSTANCE;
        mAEdgeToEdgeExt.configureEdgeToEdgeWindow(this);
        super/*com.disney.wdpro.support.activities.f*/.onCreate(savedInstanceState);
        mAEdgeToEdgeExt.installEdgeToEdgeInsetListener(this);
        Intent intent = getIntent();
        OrionTipboardConfig orionTipboardConfig = null;
        if (intent != null) {
            if (Build.VERSION.SDK_INT >= 33) {
                parcelable = (Parcelable) intent.getParcelableExtra(ARG_TIPBOARD_CONFIG, OrionTipboardConfig.class);
            } else {
                Parcelable parcelableExtra = intent.getParcelableExtra(ARG_TIPBOARD_CONFIG);
                parcelable = (OrionTipboardConfig) (parcelableExtra instanceof OrionTipboardConfig ? parcelableExtra : null);
            }
            orionTipboardConfig = (OrionTipboardConfig) parcelable;
        }
        this.orionTipboardConfig = orionTipboardConfig;
        if (savedInstanceState == null) {
            getSupportFragmentManager().r().b(com.disney.wdpro.ma.orion.ui.R.id.container, new OrionExperienceTimeFragment()).k();
        }
        getWindow().getDecorView().post(new Runnable() { // from class: com.disney.wdpro.ma.orion.ui.tipboard.a
            @Override // java.lang.Runnable
            public final void run() {
                OrionTipboardActivity.onCreate$lambda$2(this.a);
            }
        });
    }

    @Override // com.disney.wdpro.ma.orion.ui.common.ScreenNavigationHelper
    public /* bridge */ void openUrlLink(@NotNull String str) {
        super.openUrlLink(str);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @Override // com.disney.wdpro.ma.orion.ui.tipboard.OrionStatusBarColorHelper
    public void resetStatusBarColor() throws NoWhenBranchMatchedException {
        setStatusBarColor(new MAColorType.MAHexColor("#FFFFFF"));
    }

    @Override // com.disney.wdpro.ma.orion.ui.experiences.di.OrionExperienceTimeFragmentSubcomponentBuilderProvider
    public void setExperienceTimeFragmentSubcomponentBuilder(@NotNull OrionExperienceTimeFragmentSubComponent.Builder builder) {
        Intrinsics.checkNotNullParameter(builder, "<set-?>");
        this.experienceTimeFragmentSubcomponentBuilder = builder;
    }

    public final void setNavigationIconFactory(@NotNull MANavigationIconFactory mANavigationIconFactory) {
        Intrinsics.checkNotNullParameter(mANavigationIconFactory, "<set-?>");
        this.navigationIconFactory = mANavigationIconFactory;
    }

    @Override // com.disney.wdpro.ma.orion.ui.common.ScreenNavigationHelper
    public /* bridge */ void setResultCodeAndFinishContainingActivity(int i) {
        super.setResultCodeAndFinishContainingActivity(i);
    }

    @Override // com.disney.wdpro.ma.orion.ui.common.ScreenNavigationHelper
    public /* bridge */ void setResultOkAndFinishContainingActivity() {
        super.setResultOkAndFinishContainingActivity();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.disney.wdpro.ma.orion.ui.tipboard.OrionStatusBarColorHelper
    public void setStatusBarColor(@NotNull MAColorType color) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(color, "color");
        Result.Failure colorInt = color.toColorInt(this);
        if (colorInt instanceof Result.Failure) {
            ((d) this).crashHelper.recordHandledException(colorInt.getException());
            return;
        }
        if (!(colorInt instanceof Result.Success)) {
            throw new NoWhenBranchMatchedException();
        }
        Iterator it = CollectionsKt.listOf(new Integer[]{Integer.valueOf(com.disney.wdpro.ma.orion.ui.R.id.experiencesPtr), Integer.valueOf(com.disney.wdpro.ma.orion.ui.R.id.snowball_toolbar), Integer.valueOf(com.disney.wdpro.ma.orion.ui.R.id.orion_ptr_container), Integer.valueOf(com.disney.wdpro.ma.orion.ui.R.id.status_bar_scrim)}).iterator();
        while (it.hasNext()) {
            View viewFindViewById = findViewById(((Number) it.next()).intValue());
            if (viewFindViewById != null) {
                viewFindViewById.setBackgroundColor(((Number) ((Result.Success) colorInt).getData()).intValue());
            }
        }
        enforceLightStatusAndNavBar();
    }

    public void setTabSelected(@NotNull OrionHubTabType tabType, boolean isAnimated) {
        Intrinsics.checkNotNullParameter(tabType, "tabType");
    }

    @Override // com.disney.wdpro.ma.orion.ui.tipboard.di.OrionTipBoardActivitySubcomponentProvider
    public void setTipboardActivitySubcomponent(@NotNull OrionTipBoardActivitySubcomponent orionTipBoardActivitySubcomponent) {
        Intrinsics.checkNotNullParameter(orionTipBoardActivitySubcomponent, "<set-?>");
        this.tipboardActivitySubcomponent = orionTipBoardActivitySubcomponent;
    }

    public void setToolbarExpanded(boolean expanded) {
    }

    @NotNull
    public ShouldEnableLLTogglePreset shouldEnableLLToggle() {
        ShouldEnableLLTogglePreset shouldEnableLLToggle;
        OrionTipboardConfig orionTipboardConfig = this.orionTipboardConfig;
        return (orionTipboardConfig == null || (shouldEnableLLToggle = orionTipboardConfig.getShouldEnableLLToggle()) == null) ? ShouldEnableLLTogglePreset.NotSet : shouldEnableLLToggle;
    }

    public boolean shouldRefreshPlans() {
        return false;
    }

    public boolean shouldSkipBottomPadding() {
        return getNavigationBarStrategy().getType() == i0.a.TRIP_EXPLORE;
    }

    public boolean shouldSkipTopPadding() {
        return true;
    }

    public void switchTab(@NotNull OrionHubTabType tabType, @Nullable String parkId) {
        Intrinsics.checkNotNullParameter(tabType, "tabType");
    }
}
