package com.disney.wdpro.ma.orion.ui.terms_and_condition;

import android.content.ComponentCallbacks2;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import com.disney.wdpro.aligator.IntentNavigationEntry;
import com.disney.wdpro.aligator.NavigationEntry;
import com.disney.wdpro.aligator.d;
import com.disney.wdpro.ma.orion.ui.R;
import com.disney.wdpro.ma.orion.ui.common.ScreenNavigationHelper;
import com.disney.wdpro.ma.orion.ui.common.deeplinks.OrionDeepLinkConstants;
import com.disney.wdpro.ma.orion.ui.di.OrionUiSubComponentProvider;
import com.disney.wdpro.ma.orion.ui.terms_and_condition.config.OrionTermsAndConditionsNavData;
import com.disney.wdpro.ma.orion.ui.terms_and_condition.di.OrionTermsAndConditionsActivityModule;
import com.disney.wdpro.ma.orion.ui.terms_and_condition.di.OrionTermsAndConditionsActivitySubComponent;
import com.disney.wdpro.ma.orion.ui.terms_and_condition.di.OrionTermsAndConditionsSubcomponent;
import com.disney.wdpro.ma.orion.ui.terms_and_condition.di.OrionTermsAndConditionsSubcomponentBuilderProvider;
import com.disney.wdpro.ma.support.core.common.DaggerOptionalFoundationStackActivity;
import java.io.Serializable;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u0000 \u00182\u00020\u00012\u00020\u00022\u00020\u0003:\u0001\u0018B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u0019\u0010\t\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0014¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\bH\u0017¢\u0006\u0004\b\u000b\u0010\u0005J\r\u0010\f\u001a\u00020\b¢\u0006\u0004\b\f\u0010\u0005J\u000f\u0010\r\u001a\u00020\bH\u0016¢\u0006\u0004\b\r\u0010\u0005J\u0011\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u0016\u0010\u0012\u001a\u00020\u00118\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0017\u001a\u00020\u00148VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0015\u0010\u0016¨\u0006\u0019"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/terms_and_condition/OrionTermsAndConditionsBottomSheetActivity;", "Lcom/disney/wdpro/ma/support/core/common/DaggerOptionalFoundationStackActivity;", "Lcom/disney/wdpro/ma/orion/ui/terms_and_condition/di/OrionTermsAndConditionsSubcomponentBuilderProvider;", "Lcom/disney/wdpro/ma/orion/ui/common/ScreenNavigationHelper;", "<init>", "()V", "Landroid/os/Bundle;", "savedInstanceState", "", "onCreate", "(Landroid/os/Bundle;)V", "onBackPressed", "onModalDismissed", OrionDeepLinkConstants.FINISH_KEY, "Lcom/disney/wdpro/aligator/c;", "getNavigator", "()Lcom/disney/wdpro/aligator/c;", "Lcom/disney/wdpro/ma/orion/ui/terms_and_condition/di/OrionTermsAndConditionsActivitySubComponent;", "confirmationActivitySubcomponent", "Lcom/disney/wdpro/ma/orion/ui/terms_and_condition/di/OrionTermsAndConditionsActivitySubComponent;", "Lcom/disney/wdpro/ma/orion/ui/terms_and_condition/di/OrionTermsAndConditionsSubcomponent$Builder;", "getTermsAndConditionsSubcomponentBuilder", "()Lcom/disney/wdpro/ma/orion/ui/terms_and_condition/di/OrionTermsAndConditionsSubcomponent$Builder;", "termsAndConditionsSubcomponentBuilder", "Companion", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class OrionTermsAndConditionsBottomSheetActivity extends DaggerOptionalFoundationStackActivity implements OrionTermsAndConditionsSubcomponentBuilderProvider, ScreenNavigationHelper {

    @NotNull
    private static final String NAVIGATION_DATA_KEY = "NAVIGATION_DATA_KEY";
    private OrionTermsAndConditionsActivitySubComponent confirmationActivitySubcomponent;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\f"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/terms_and_condition/OrionTermsAndConditionsBottomSheetActivity$Companion;", "", "<init>", "()V", OrionTermsAndConditionsBottomSheetActivity.NAVIGATION_DATA_KEY, "", "createNavigationEntry", "Lcom/disney/wdpro/aligator/IntentNavigationEntry;", "context", "Landroid/content/Context;", "navigationData", "Lcom/disney/wdpro/ma/orion/ui/terms_and_condition/config/OrionTermsAndConditionsNavData;", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final IntentNavigationEntry createNavigationEntry(@NotNull Context context, @NotNull OrionTermsAndConditionsNavData navigationData) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(navigationData, "navigationData");
            Intent intent = new Intent(context, (Class<?>) OrionTermsAndConditionsBottomSheetActivity.class);
            intent.putExtra(OrionTermsAndConditionsBottomSheetActivity.NAVIGATION_DATA_KEY, navigationData);
            d dVar = d.STACK;
            intent.putExtra("aligator_extra_activity_type", (Serializable) dVar);
            IntentNavigationEntry.b bVarW = new IntentNavigationEntry.b(intent).w(dVar);
            int i = R.anim.do_nothing;
            IntentNavigationEntry intentNavigationEntryM = bVarW.withAnimations(new NavigationEntry.b(i, i)).m();
            Intrinsics.checkNotNullExpressionValue(intentNavigationEntryM, "let(...)");
            return intentNavigationEntryM;
        }

        private Companion() {
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void finish() {
        super/*com.disney.wdpro.support.activities.f*/.finish();
        int i = R.anim.do_nothing;
        overridePendingTransition(i, i);
    }

    @Override // com.disney.wdpro.ma.orion.ui.common.ScreenNavigationHelper
    public /* bridge */ void finishContainingActivity() {
        super.finishContainingActivity();
    }

    @Override // com.disney.wdpro.ma.orion.ui.common.ScreenNavigationHelper
    @Nullable
    public com.disney.wdpro.aligator.c getNavigator() {
        return ((com.disney.wdpro.commons.d) this).navigator;
    }

    @Override // com.disney.wdpro.ma.orion.ui.terms_and_condition.di.OrionTermsAndConditionsSubcomponentBuilderProvider
    @NotNull
    public OrionTermsAndConditionsSubcomponent.Builder getTermsAndConditionsSubcomponentBuilder() {
        OrionTermsAndConditionsActivitySubComponent orionTermsAndConditionsActivitySubComponent = this.confirmationActivitySubcomponent;
        if (orionTermsAndConditionsActivitySubComponent == null) {
            Intrinsics.throwUninitializedPropertyAccessException("confirmationActivitySubcomponent");
            orionTermsAndConditionsActivitySubComponent = null;
        }
        return orionTermsAndConditionsActivitySubComponent.getTermsAndConditionsActivityModuleSubcomponentBuilder();
    }

    @Override // com.disney.wdpro.ma.orion.ui.common.ScreenNavigationHelper
    public /* bridge */ void navigateOneStepBack() {
        super.navigateOneStepBack();
    }

    @Deprecated(message = "Deprecated in Java")
    public void onBackPressed() {
        super/*com.disney.wdpro.support.activities.f*/.onBackPressed();
        onModalDismissed();
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        OrionTermsAndConditionsNavData orionTermsAndConditionsNavData;
        super/*com.disney.wdpro.support.activities.f*/.onCreate(savedInstanceState);
        Intent intent = getIntent();
        if (intent == null || (orionTermsAndConditionsNavData = (OrionTermsAndConditionsNavData) intent.getParcelableExtra(NAVIGATION_DATA_KEY)) == null) {
            return;
        }
        ComponentCallbacks2 application = getApplication();
        Intrinsics.checkNotNull(application, "null cannot be cast to non-null type com.disney.wdpro.ma.orion.ui.di.OrionUiSubComponentProvider");
        this.confirmationActivitySubcomponent = ((OrionUiSubComponentProvider) application).getOrionUiSubComponent().getActivitySubComponent().getTermsAndConditionsActivitySubcomponentBuilder().termsAndConditionsActivityModule(new OrionTermsAndConditionsActivityModule(this)).build();
        ((com.disney.wdpro.commons.d) this).navigator.o(OrionTermsAndConditionsFragment.INSTANCE.navigationEntry(orionTermsAndConditionsNavData));
    }

    public final void onModalDismissed() {
        finish();
    }

    @Override // com.disney.wdpro.ma.orion.ui.common.ScreenNavigationHelper
    public /* bridge */ void openUrlLink(@NotNull String str) {
        super.openUrlLink(str);
    }

    @Override // com.disney.wdpro.ma.orion.ui.common.ScreenNavigationHelper
    public /* bridge */ void setResultCodeAndFinishContainingActivity(int i) {
        super.setResultCodeAndFinishContainingActivity(i);
    }

    @Override // com.disney.wdpro.ma.orion.ui.common.ScreenNavigationHelper
    public /* bridge */ void setResultOkAndFinishContainingActivity() {
        super.setResultOkAndFinishContainingActivity();
    }
}
