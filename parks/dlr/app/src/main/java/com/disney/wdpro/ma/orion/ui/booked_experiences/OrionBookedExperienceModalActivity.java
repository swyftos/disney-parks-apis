package com.disney.wdpro.ma.orion.ui.booked_experiences;

import android.content.ComponentCallbacks2;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcelable;
import androidx.fragment.app.n0;
import com.disney.wdpro.ma.orion.ui.booked_experiences.config.OrionBookedExperienceModalNavData;
import com.disney.wdpro.ma.orion.ui.booked_experiences.di.OrionBookedExperienceModalActivitySubcomponent;
import com.disney.wdpro.ma.orion.ui.booked_experiences.di.OrionBookedExperienceModalActivitySubcomponentProvider;
import com.disney.wdpro.ma.orion.ui.common.ScreenNavigationHelper;
import com.disney.wdpro.ma.orion.ui.di.OrionUiSubComponentProvider;
import com.disney.wdpro.ma.orion.ui.hub.di.OrionHubModule;
import com.disney.wdpro.ma.view_commons.modal.MABottomSheetActivity;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\n\b\u0007\u0018\u0000 \u001a2\u00020\u00012\u00020\u00022\u00020\u0003:\u0001\u001aB\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u0019\u0010\t\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0014¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\f\u0010\rJ\u0011\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0012\u001a\u00020\u00118\u0014X\u0094D¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u001a\u0010\u0016\u001a\u00020\u00118\u0014X\u0094D¢\u0006\f\n\u0004\b\u0016\u0010\u0013\u001a\u0004\b\u0017\u0010\u0015R\u0016\u0010\u0018\u001a\u00020\u000b8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019¨\u0006\u001b"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/booked_experiences/OrionBookedExperienceModalActivity;", "Lcom/disney/wdpro/ma/view_commons/modal/MABottomSheetActivity;", "Lcom/disney/wdpro/ma/orion/ui/booked_experiences/di/OrionBookedExperienceModalActivitySubcomponentProvider;", "Lcom/disney/wdpro/ma/orion/ui/common/ScreenNavigationHelper;", "<init>", "()V", "Landroid/os/Bundle;", "savedInstanceState", "", "onCreate", "(Landroid/os/Bundle;)V", "Lcom/disney/wdpro/ma/orion/ui/booked_experiences/di/OrionBookedExperienceModalActivitySubcomponent;", "orionBookedExperienceModalActivitySubcomponent", "()Lcom/disney/wdpro/ma/orion/ui/booked_experiences/di/OrionBookedExperienceModalActivitySubcomponent;", "Lcom/disney/wdpro/aligator/c;", "getNavigator", "()Lcom/disney/wdpro/aligator/c;", "", "hasModalDash", "Z", "getHasModalDash", "()Z", "skipCollapsed", "getSkipCollapsed", "subcomponent", "Lcom/disney/wdpro/ma/orion/ui/booked_experiences/di/OrionBookedExperienceModalActivitySubcomponent;", "Companion", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nOrionBookedExperienceModalActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OrionBookedExperienceModalActivity.kt\ncom/disney/wdpro/ma/orion/ui/booked_experiences/OrionBookedExperienceModalActivity\n+ 2 IntentExtensions.kt\ncom/disney/wdpro/ma/support/core/extensions/IntentExtensionsKt\n*L\n1#1,58:1\n9#2,4:59\n*S KotlinDebug\n*F\n+ 1 OrionBookedExperienceModalActivity.kt\ncom/disney/wdpro/ma/orion/ui/booked_experiences/OrionBookedExperienceModalActivity\n*L\n36#1:59,4\n*E\n"})
public final class OrionBookedExperienceModalActivity extends MABottomSheetActivity implements OrionBookedExperienceModalActivitySubcomponentProvider, ScreenNavigationHelper {

    @NotNull
    private static final String ARG_BOOKED_EXPERIENCE = "ARG_BOOKED_EXPERIENCE";
    private final boolean hasModalDash = true;
    private final boolean skipCollapsed = true;
    private OrionBookedExperienceModalActivitySubcomponent subcomponent;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\f"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/booked_experiences/OrionBookedExperienceModalActivity$Companion;", "", "<init>", "()V", OrionBookedExperienceModalActivity.ARG_BOOKED_EXPERIENCE, "", "createIntent", "Landroid/content/Intent;", "context", "Landroid/content/Context;", "data", "Lcom/disney/wdpro/ma/orion/ui/booked_experiences/config/OrionBookedExperienceModalNavData;", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final Intent createIntent(@NotNull Context context, @NotNull OrionBookedExperienceModalNavData data) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(data, "data");
            Intent intent = new Intent(context, (Class<?>) OrionBookedExperienceModalActivity.class);
            intent.putExtra(OrionBookedExperienceModalActivity.ARG_BOOKED_EXPERIENCE, data);
            return intent;
        }

        private Companion() {
        }
    }

    @Override // com.disney.wdpro.ma.orion.ui.common.ScreenNavigationHelper
    public /* bridge */ void finishContainingActivity() {
        super.finishContainingActivity();
    }

    protected boolean getHasModalDash() {
        return this.hasModalDash;
    }

    @Override // com.disney.wdpro.ma.orion.ui.common.ScreenNavigationHelper
    @Nullable
    public com.disney.wdpro.aligator.c getNavigator() {
        return ((com.disney.wdpro.commons.d) this).navigator;
    }

    protected boolean getSkipCollapsed() {
        return this.skipCollapsed;
    }

    @Override // com.disney.wdpro.ma.orion.ui.common.ScreenNavigationHelper
    public /* bridge */ void navigateOneStepBack() {
        super.navigateOneStepBack();
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        Parcelable parcelable;
        super.onCreate(savedInstanceState);
        ComponentCallbacks2 application = getApplication();
        Intrinsics.checkNotNull(application, "null cannot be cast to non-null type com.disney.wdpro.ma.orion.ui.di.OrionUiSubComponentProvider");
        OrionBookedExperienceModalActivitySubcomponent orionBookedExperienceModalActivitySubcomponent = ((OrionUiSubComponentProvider) application).getOrionUiSubComponent().getActivitySubComponent().plus(new OrionHubModule(this)).getOrionBookedExperienceModalActivitySubcomponent();
        this.subcomponent = orionBookedExperienceModalActivitySubcomponent;
        if (orionBookedExperienceModalActivitySubcomponent == null) {
            Intrinsics.throwUninitializedPropertyAccessException("subcomponent");
            orionBookedExperienceModalActivitySubcomponent = null;
        }
        orionBookedExperienceModalActivitySubcomponent.inject(this);
        Intent intent = getIntent();
        Intrinsics.checkNotNullExpressionValue(intent, "getIntent(...)");
        if (Build.VERSION.SDK_INT >= 33) {
            parcelable = (Parcelable) intent.getParcelableExtra(ARG_BOOKED_EXPERIENCE, OrionBookedExperienceModalNavData.class);
        } else {
            Parcelable parcelableExtra = intent.getParcelableExtra(ARG_BOOKED_EXPERIENCE);
            if (!(parcelableExtra instanceof OrionBookedExperienceModalNavData)) {
                parcelableExtra = null;
            }
            parcelable = (OrionBookedExperienceModalNavData) parcelableExtra;
        }
        OrionBookedExperienceModalNavData orionBookedExperienceModalNavData = (OrionBookedExperienceModalNavData) parcelable;
        n0 n0VarR = getSupportFragmentManager().r();
        int fragmentContainerId = getFragmentContainerId();
        OrionBookedExperienceModalFragment.Companion companion = OrionBookedExperienceModalFragment.INSTANCE;
        if (orionBookedExperienceModalNavData == null) {
            throw new IllegalArgumentException("Required value was null.");
        }
        n0VarR.c(fragmentContainerId, companion.newInstance(orionBookedExperienceModalNavData), (String) null).k();
    }

    @Override // com.disney.wdpro.ma.orion.ui.common.ScreenNavigationHelper
    public /* bridge */ void openUrlLink(@NotNull String str) {
        super.openUrlLink(str);
    }

    @Override // com.disney.wdpro.ma.orion.ui.booked_experiences.di.OrionBookedExperienceModalActivitySubcomponentProvider
    @NotNull
    public OrionBookedExperienceModalActivitySubcomponent orionBookedExperienceModalActivitySubcomponent() {
        OrionBookedExperienceModalActivitySubcomponent orionBookedExperienceModalActivitySubcomponent = this.subcomponent;
        if (orionBookedExperienceModalActivitySubcomponent != null) {
            return orionBookedExperienceModalActivitySubcomponent;
        }
        Intrinsics.throwUninitializedPropertyAccessException("subcomponent");
        return null;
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
