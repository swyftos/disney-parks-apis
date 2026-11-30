package com.disney.wdpro.ma.orion.ui.experiences.parkselector;

import android.content.ComponentCallbacks2;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import androidx.fragment.app.n0;
import androidx.lifecycle.t1;
import androidx.lifecycle.u1;
import androidx.lifecycle.w1;
import com.disney.wdpro.ma.orion.domain.repositories.tipboard.model.OrionParkUiModel;
import com.disney.wdpro.ma.orion.ui.R;
import com.disney.wdpro.ma.orion.ui.common.analytics.OrionCommonAnalyticsConstants;
import com.disney.wdpro.ma.orion.ui.common.analytics.helpers.OrionGlobalCtaAnalyticsHelper;
import com.disney.wdpro.ma.orion.ui.common.deeplinks.OrionDeepLinkConstants;
import com.disney.wdpro.ma.orion.ui.di.OrionUiSubComponentProvider;
import com.disney.wdpro.ma.orion.ui.experiences.parkselector.di.OrionParkSelectorActivitySubcomponent;
import com.disney.wdpro.ma.orion.ui.experiences.parkselector.di.OrionParkSelectorActivitySubcomponentProvider;
import com.disney.wdpro.ma.orion.ui.hub.di.OrionHubModule;
import com.disney.wdpro.ma.support.core.common.MAEdgeToEdgeExt;
import com.disney.wdpro.ma.view_commons.modal.MABottomSheetActivity;
import java.util.ArrayList;
import java.util.List;
import javax.inject.Inject;
import kotlin.Deprecated;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u0000  2\u00020\u00012\u00020\u0002:\u0001 B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0012\u0010\u0019\u001a\u00020\u001a2\b\u0010\u001b\u001a\u0004\u0018\u00010\u001cH\u0014J\b\u0010\u001d\u001a\u00020\fH\u0016J\b\u0010\u001e\u001a\u00020\u001aH\u0017J\b\u0010\u001f\u001a\u00020\u001aH\u0016R\u0014\u0010\u0005\u001a\u00020\u0006X\u0094D¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0014\u0010\t\u001a\u00020\u0006X\u0094D¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\bR\u000e\u0010\u000b\u001a\u00020\fX\u0082.¢\u0006\u0002\n\u0000R\u001e\u0010\r\u001a\u00020\u000e8\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R\u001b\u0010\u0013\u001a\u00020\u00148BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0015\u0010\u0016¨\u0006!"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/experiences/parkselector/OrionParkSelectorModalActivity;", "Lcom/disney/wdpro/ma/view_commons/modal/MABottomSheetActivity;", "Lcom/disney/wdpro/ma/orion/ui/experiences/parkselector/di/OrionParkSelectorActivitySubcomponentProvider;", "<init>", "()V", "hasModalDash", "", "getHasModalDash", "()Z", "skipCollapsed", "getSkipCollapsed", "subcomponent", "Lcom/disney/wdpro/ma/orion/ui/experiences/parkselector/di/OrionParkSelectorActivitySubcomponent;", "globalCtaAnalyticsHelper", "Lcom/disney/wdpro/ma/orion/ui/common/analytics/helpers/OrionGlobalCtaAnalyticsHelper;", "getGlobalCtaAnalyticsHelper", "()Lcom/disney/wdpro/ma/orion/ui/common/analytics/helpers/OrionGlobalCtaAnalyticsHelper;", "setGlobalCtaAnalyticsHelper", "(Lcom/disney/wdpro/ma/orion/ui/common/analytics/helpers/OrionGlobalCtaAnalyticsHelper;)V", "orionParkSelectorViewModel", "Lcom/disney/wdpro/ma/orion/ui/experiences/parkselector/OrionParkSelectorViewModel;", "getOrionParkSelectorViewModel", "()Lcom/disney/wdpro/ma/orion/ui/experiences/parkselector/OrionParkSelectorViewModel;", "orionParkSelectorViewModel$delegate", "Lkotlin/Lazy;", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "getParkSelectorActivitySubcomponent", "onBackPressed", OrionDeepLinkConstants.FINISH_KEY, "Companion", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nOrionParkSelectorModalActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OrionParkSelectorModalActivity.kt\ncom/disney/wdpro/ma/orion/ui/experiences/parkselector/OrionParkSelectorModalActivity\n+ 2 ActivityViewModelLazy.kt\nandroidx/activity/ActivityViewModelLazyKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 IntentExtensions.kt\ncom/disney/wdpro/ma/support/core/extensions/IntentExtensionsKt\n*L\n1#1,85:1\n70#2,11:86\n1#3:97\n14#4,4:98\n*S KotlinDebug\n*F\n+ 1 OrionParkSelectorModalActivity.kt\ncom/disney/wdpro/ma/orion/ui/experiences/parkselector/OrionParkSelectorModalActivity\n*L\n32#1:86,11\n48#1:98,4\n*E\n"})
public final class OrionParkSelectorModalActivity extends MABottomSheetActivity implements OrionParkSelectorActivitySubcomponentProvider {

    @NotNull
    private static final String ARG_MODAL_TITLE = "ARG_MODAL_TITLE";

    @NotNull
    private static final String ARG_PARKS = "ARG_PARKS";
    public static final int PARK_SELECTED_RESPONSE_CODE = 55;

    @NotNull
    public static final String SELECTED_PARK_KEY = "selectedParkKey";
    public static final int SELECT_PARK_REQUEST_CODE = 9995;

    @Inject
    public OrionGlobalCtaAnalyticsHelper globalCtaAnalyticsHelper;

    /* JADX INFO: renamed from: orionParkSelectorViewModel$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy orionParkSelectorViewModel;
    private OrionParkSelectorActivitySubcomponent subcomponent;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;
    private final boolean hasModalDash = true;
    private final boolean skipCollapsed = true;

    @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J$\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00052\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00120\u0011R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\tX\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0013"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/experiences/parkselector/OrionParkSelectorModalActivity$Companion;", "", "<init>", "()V", OrionParkSelectorModalActivity.ARG_MODAL_TITLE, "", OrionParkSelectorModalActivity.ARG_PARKS, "SELECTED_PARK_KEY", "SELECT_PARK_REQUEST_CODE", "", "PARK_SELECTED_RESPONSE_CODE", "createIntent", "Landroid/content/Intent;", "context", "Landroid/content/Context;", "title", "parks", "", "Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/model/OrionParkUiModel;", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final Intent createIntent(@NotNull Context context, @NotNull String title, @NotNull List<OrionParkUiModel> parks) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(title, "title");
            Intrinsics.checkNotNullParameter(parks, "parks");
            Intent intent = new Intent(context, (Class<?>) OrionParkSelectorModalActivity.class);
            intent.putExtra(OrionParkSelectorModalActivity.ARG_MODAL_TITLE, title);
            intent.putParcelableArrayListExtra(OrionParkSelectorModalActivity.ARG_PARKS, new ArrayList<>(parks));
            return intent;
        }

        private Companion() {
        }
    }

    public OrionParkSelectorModalActivity() {
        final Function0 function0 = null;
        this.orionParkSelectorViewModel = new t1(Reflection.getOrCreateKotlinClass(OrionParkSelectorViewModel.class), new Function0<w1>() { // from class: com.disney.wdpro.ma.orion.ui.experiences.parkselector.OrionParkSelectorModalActivity$special$$inlined$viewModels$default$2
            /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
            public final w1 m410invoke() {
                return this.getViewModelStore();
            }
        }, new Function0<u1.c>() { // from class: com.disney.wdpro.ma.orion.ui.experiences.parkselector.OrionParkSelectorModalActivity$special$$inlined$viewModels$default$1
            /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
            public final u1.c m409invoke() {
                return this.getDefaultViewModelProviderFactory();
            }
        }, new Function0<z5.a>() { // from class: com.disney.wdpro.ma.orion.ui.experiences.parkselector.OrionParkSelectorModalActivity$special$$inlined$viewModels$default$3
            public final z5.a invoke() {
                z5.a aVar;
                Function0 function1 = function0;
                return (function1 == null || (aVar = (z5.a) function1.invoke()) == null) ? this.getDefaultViewModelCreationExtras() : aVar;
            }
        });
    }

    private final OrionParkSelectorViewModel getOrionParkSelectorViewModel() {
        return (OrionParkSelectorViewModel) this.orionParkSelectorViewModel.getValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void finish() {
        super/*android.app.Activity*/.finish();
        int i = R.anim.do_nothing;
        overridePendingTransition(i, i);
    }

    @NotNull
    public final OrionGlobalCtaAnalyticsHelper getGlobalCtaAnalyticsHelper() {
        OrionGlobalCtaAnalyticsHelper orionGlobalCtaAnalyticsHelper = this.globalCtaAnalyticsHelper;
        if (orionGlobalCtaAnalyticsHelper != null) {
            return orionGlobalCtaAnalyticsHelper;
        }
        Intrinsics.throwUninitializedPropertyAccessException("globalCtaAnalyticsHelper");
        return null;
    }

    protected boolean getHasModalDash() {
        return this.hasModalDash;
    }

    @Override // com.disney.wdpro.ma.orion.ui.experiences.parkselector.di.OrionParkSelectorActivitySubcomponentProvider
    @NotNull
    public OrionParkSelectorActivitySubcomponent getParkSelectorActivitySubcomponent() {
        OrionParkSelectorActivitySubcomponent orionParkSelectorActivitySubcomponent = this.subcomponent;
        if (orionParkSelectorActivitySubcomponent != null) {
            return orionParkSelectorActivitySubcomponent;
        }
        Intrinsics.throwUninitializedPropertyAccessException("subcomponent");
        return null;
    }

    protected boolean getSkipCollapsed() {
        return this.skipCollapsed;
    }

    @Deprecated(message = "Deprecated in Java")
    public void onBackPressed() {
        super.onBackPressed();
        if (getOrionParkSelectorViewModel().getTrackBackButtonAnalytics()) {
            getGlobalCtaAnalyticsHelper().trackBackAction(OrionCommonAnalyticsConstants.VALUE_ORION_LINK_CATEGORY);
        }
    }

    /* JADX WARN: Code duplicated, block: B:19:0x0075  */
    /* JADX WARN: Multi-variable type inference failed */
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        String stringExtra;
        List<OrionParkUiModel> listEmptyList;
        super.onCreate(savedInstanceState);
        MAEdgeToEdgeExt.INSTANCE.applyEdgeToEdgeInsetsWithTopOptional(this);
        ComponentCallbacks2 application = getApplication();
        Intrinsics.checkNotNull(application, "null cannot be cast to non-null type com.disney.wdpro.ma.orion.ui.di.OrionUiSubComponentProvider");
        OrionParkSelectorActivitySubcomponent orionParkSelectorModalActivitySubcomponent = ((OrionUiSubComponentProvider) application).getOrionUiSubComponent().getActivitySubComponent().plus(new OrionHubModule(this)).getOrionParkSelectorModalActivitySubcomponent();
        this.subcomponent = orionParkSelectorModalActivitySubcomponent;
        if (orionParkSelectorModalActivitySubcomponent == null) {
            Intrinsics.throwUninitializedPropertyAccessException("subcomponent");
            orionParkSelectorModalActivitySubcomponent = null;
        }
        orionParkSelectorModalActivitySubcomponent.inject(this);
        n0 n0VarR = getSupportFragmentManager().r();
        int fragmentContainerId = getFragmentContainerId();
        OrionParkSelectorFragment.Companion companion = OrionParkSelectorFragment.INSTANCE;
        Intent intent = getIntent();
        if (intent == null || (stringExtra = intent.getStringExtra(ARG_MODAL_TITLE)) == null) {
            stringExtra = "";
        }
        Intent intent2 = getIntent();
        if (intent2 == null) {
            listEmptyList = CollectionsKt.emptyList();
        } else {
            ArrayList parcelableArrayListExtra = Build.VERSION.SDK_INT >= 33 ? intent2.getParcelableArrayListExtra(ARG_PARKS, OrionParkUiModel.class) : intent2.getParcelableArrayListExtra(ARG_PARKS);
            if (parcelableArrayListExtra == null || (listEmptyList = CollectionsKt.toList(parcelableArrayListExtra)) == null) {
                listEmptyList = CollectionsKt.emptyList();
            }
        }
        n0VarR.c(fragmentContainerId, companion.newInstance(stringExtra, listEmptyList), (String) null).k();
    }

    public final void setGlobalCtaAnalyticsHelper(@NotNull OrionGlobalCtaAnalyticsHelper orionGlobalCtaAnalyticsHelper) {
        Intrinsics.checkNotNullParameter(orionGlobalCtaAnalyticsHelper, "<set-?>");
        this.globalCtaAnalyticsHelper = orionGlobalCtaAnalyticsHelper;
    }
}
