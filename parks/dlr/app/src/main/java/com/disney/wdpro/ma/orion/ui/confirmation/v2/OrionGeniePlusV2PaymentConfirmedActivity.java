package com.disney.wdpro.ma.orion.ui.confirmation.v2;

import android.content.ComponentCallbacks2;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcelable;
import com.disney.wdpro.aligator.IntentNavigationEntry;
import com.disney.wdpro.aligator.NavigationEntry;
import com.disney.wdpro.ma.orion.ui.R;
import com.disney.wdpro.ma.orion.ui.common.ScreenNavigationHelper;
import com.disney.wdpro.ma.orion.ui.confirmation.v2.config.OrionGeniePlusPaymentConfirmedV2NavData;
import com.disney.wdpro.ma.orion.ui.confirmation.v2.di.OrionGeniePlusV2PaymentConfirmationActivityModule;
import com.disney.wdpro.ma.orion.ui.confirmation.v2.di.OrionGeniePlusV2PaymentConfirmationActivitySubComponent;
import com.disney.wdpro.ma.orion.ui.confirmation.v2.di.OrionGeniePlusV2PaymentConfirmedSubcomponent;
import com.disney.wdpro.ma.orion.ui.confirmation.v2.di.OrionGeniePlusV2PaymentConfirmedSubcomponentBuilderProvider;
import com.disney.wdpro.ma.orion.ui.di.OrionUiSubComponentProvider;
import com.disney.wdpro.ma.support.core.common.DaggerOptionalFoundationStackActivity;
import java.io.Serializable;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u0000 \u00162\u00020\u00012\u00020\u00022\u00020\u0003:\u0001\u0016B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u0019\u0010\t\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0014¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\bH\u0017¢\u0006\u0004\b\u000b\u0010\u0005J\u0011\u0010\r\u001a\u0004\u0018\u00010\fH\u0016¢\u0006\u0004\b\r\u0010\u000eR\u0016\u0010\u0010\u001a\u00020\u000f8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0015\u001a\u00020\u00128VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0017"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/confirmation/v2/OrionGeniePlusV2PaymentConfirmedActivity;", "Lcom/disney/wdpro/ma/support/core/common/DaggerOptionalFoundationStackActivity;", "Lcom/disney/wdpro/ma/orion/ui/confirmation/v2/di/OrionGeniePlusV2PaymentConfirmedSubcomponentBuilderProvider;", "Lcom/disney/wdpro/ma/orion/ui/common/ScreenNavigationHelper;", "<init>", "()V", "Landroid/os/Bundle;", "savedInstanceState", "", "onCreate", "(Landroid/os/Bundle;)V", "onBackPressed", "Lcom/disney/wdpro/aligator/c;", "getNavigator", "()Lcom/disney/wdpro/aligator/c;", "Lcom/disney/wdpro/ma/orion/ui/confirmation/v2/di/OrionGeniePlusV2PaymentConfirmationActivitySubComponent;", "confirmationActivitySubcomponent", "Lcom/disney/wdpro/ma/orion/ui/confirmation/v2/di/OrionGeniePlusV2PaymentConfirmationActivitySubComponent;", "Lcom/disney/wdpro/ma/orion/ui/confirmation/v2/di/OrionGeniePlusV2PaymentConfirmedSubcomponent$Builder;", "getPaymentConfirmedSubcomponentBuilder", "()Lcom/disney/wdpro/ma/orion/ui/confirmation/v2/di/OrionGeniePlusV2PaymentConfirmedSubcomponent$Builder;", "paymentConfirmedSubcomponentBuilder", "Companion", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nOrionGeniePlusV2PaymentConfirmedActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OrionGeniePlusV2PaymentConfirmedActivity.kt\ncom/disney/wdpro/ma/orion/ui/confirmation/v2/OrionGeniePlusV2PaymentConfirmedActivity\n+ 2 IntentExtensions.kt\ncom/disney/wdpro/ma/support/core/extensions/IntentExtensionsKt\n*L\n1#1,67:1\n9#2,4:68\n*S KotlinDebug\n*F\n+ 1 OrionGeniePlusV2PaymentConfirmedActivity.kt\ncom/disney/wdpro/ma/orion/ui/confirmation/v2/OrionGeniePlusV2PaymentConfirmedActivity\n*L\n31#1:68,4\n*E\n"})
public final class OrionGeniePlusV2PaymentConfirmedActivity extends DaggerOptionalFoundationStackActivity implements OrionGeniePlusV2PaymentConfirmedSubcomponentBuilderProvider, ScreenNavigationHelper {

    @NotNull
    private static final String NAVIGATION_DATA_KEY = "NAVIGATION_DATA_KEY";
    private OrionGeniePlusV2PaymentConfirmationActivitySubComponent confirmationActivitySubcomponent;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\f"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/confirmation/v2/OrionGeniePlusV2PaymentConfirmedActivity$Companion;", "", "<init>", "()V", OrionGeniePlusV2PaymentConfirmedActivity.NAVIGATION_DATA_KEY, "", "createNavigationEntry", "Lcom/disney/wdpro/aligator/IntentNavigationEntry;", "context", "Landroid/content/Context;", "navigationData", "Lcom/disney/wdpro/ma/orion/ui/confirmation/v2/config/OrionGeniePlusPaymentConfirmedV2NavData;", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final IntentNavigationEntry createNavigationEntry(@NotNull Context context, @NotNull OrionGeniePlusPaymentConfirmedV2NavData navigationData) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(navigationData, "navigationData");
            Intent intent = new Intent(context, (Class<?>) OrionGeniePlusV2PaymentConfirmedActivity.class);
            intent.putExtra(OrionGeniePlusV2PaymentConfirmedActivity.NAVIGATION_DATA_KEY, navigationData);
            intent.putExtra("aligator_extra_activity_type", (Serializable) com.disney.wdpro.aligator.d.STACK);
            IntentNavigationEntry intentNavigationEntryM = new IntentNavigationEntry.b(intent).withAnimations(new NavigationEntry.b(R.anim.fade_in, R.anim.fade_out)).m();
            Intrinsics.checkNotNullExpressionValue(intentNavigationEntryM, "let(...)");
            return intentNavigationEntryM;
        }

        private Companion() {
        }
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

    @Override // com.disney.wdpro.ma.orion.ui.confirmation.v2.di.OrionGeniePlusV2PaymentConfirmedSubcomponentBuilderProvider
    @NotNull
    public OrionGeniePlusV2PaymentConfirmedSubcomponent.Builder getPaymentConfirmedSubcomponentBuilder() {
        OrionGeniePlusV2PaymentConfirmationActivitySubComponent orionGeniePlusV2PaymentConfirmationActivitySubComponent = this.confirmationActivitySubcomponent;
        if (orionGeniePlusV2PaymentConfirmationActivitySubComponent == null) {
            Intrinsics.throwUninitializedPropertyAccessException("confirmationActivitySubcomponent");
            orionGeniePlusV2PaymentConfirmationActivitySubComponent = null;
        }
        return orionGeniePlusV2PaymentConfirmationActivitySubComponent.getPaymentConfirmedSubcomponentBuilder();
    }

    @Override // com.disney.wdpro.ma.orion.ui.common.ScreenNavigationHelper
    public /* bridge */ void navigateOneStepBack() {
        super.navigateOneStepBack();
    }

    @Deprecated(message = "Deprecated in Java")
    public void onBackPressed() {
        super/*com.disney.wdpro.support.activities.f*/.onBackPressed();
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        Parcelable parcelable;
        super/*com.disney.wdpro.support.activities.f*/.onCreate(savedInstanceState);
        Intent intent = getIntent();
        if (intent != null) {
            if (Build.VERSION.SDK_INT >= 33) {
                parcelable = (Parcelable) intent.getParcelableExtra(NAVIGATION_DATA_KEY, OrionGeniePlusPaymentConfirmedV2NavData.class);
            } else {
                Parcelable parcelableExtra = intent.getParcelableExtra(NAVIGATION_DATA_KEY);
                if (!(parcelableExtra instanceof OrionGeniePlusPaymentConfirmedV2NavData)) {
                    parcelableExtra = null;
                }
                parcelable = (OrionGeniePlusPaymentConfirmedV2NavData) parcelableExtra;
            }
            OrionGeniePlusPaymentConfirmedV2NavData orionGeniePlusPaymentConfirmedV2NavData = (OrionGeniePlusPaymentConfirmedV2NavData) parcelable;
            if (orionGeniePlusPaymentConfirmedV2NavData != null) {
                ComponentCallbacks2 application = getApplication();
                Intrinsics.checkNotNull(application, "null cannot be cast to non-null type com.disney.wdpro.ma.orion.ui.di.OrionUiSubComponentProvider");
                this.confirmationActivitySubcomponent = ((OrionUiSubComponentProvider) application).getOrionUiSubComponent().getActivitySubComponent().getGeniePlusV2ConfirmationActivitySubcomponentBuilder().confirmationActivityModule(new OrionGeniePlusV2PaymentConfirmationActivityModule(this)).build();
                ((com.disney.wdpro.commons.d) this).navigator.o(GeniePlusV2PaymentConfirmedFragment.INSTANCE.navigationEntry(orionGeniePlusPaymentConfirmedV2NavData));
            }
        }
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
