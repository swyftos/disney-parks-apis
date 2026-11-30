package com.disney.wdpro.ma.orion.ui.pam.jam;

import android.content.ComponentCallbacks2;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcelable;
import com.disney.wdpro.aligator.IntentNavigationEntry;
import com.disney.wdpro.aligator.NavigationEntry;
import com.disney.wdpro.aligator.d;
import com.disney.wdpro.ma.orion.ui.R;
import com.disney.wdpro.ma.orion.ui.common.ScreenNavigationHelper;
import com.disney.wdpro.ma.orion.ui.di.OrionUiSubComponentProvider;
import com.disney.wdpro.ma.orion.ui.pam.jam.config.OrionPamJamPurchaseNavData;
import com.disney.wdpro.ma.orion.ui.pam.jam.di.OrionPamJamPurchaseActivityModule;
import com.disney.wdpro.ma.orion.ui.pam.jam.di.OrionPamJamPurchaseActivitySubComponent;
import com.disney.wdpro.ma.orion.ui.pam.jam.di.OrionPamJamPurchaseSubcomponent;
import com.disney.wdpro.ma.orion.ui.pam.jam.di.OrionPamJamPurchaseSubcomponentBuilderProvider;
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
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u0000 \u00162\u00020\u00012\u00020\u00022\u00020\u0003:\u0001\u0016B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u0019\u0010\t\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0014¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\bH\u0017¢\u0006\u0004\b\u000b\u0010\u0005J\u0011\u0010\r\u001a\u0004\u0018\u00010\fH\u0016¢\u0006\u0004\b\r\u0010\u000eR\u0016\u0010\u0010\u001a\u00020\u000f8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0015\u001a\u00020\u00128VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0017"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/pam/jam/OrionPamJamPurchaseActivity;", "Lcom/disney/wdpro/ma/support/core/common/DaggerOptionalFoundationStackActivity;", "Lcom/disney/wdpro/ma/orion/ui/pam/jam/di/OrionPamJamPurchaseSubcomponentBuilderProvider;", "Lcom/disney/wdpro/ma/orion/ui/common/ScreenNavigationHelper;", "<init>", "()V", "Landroid/os/Bundle;", "savedInstanceState", "", "onCreate", "(Landroid/os/Bundle;)V", "onBackPressed", "Lcom/disney/wdpro/aligator/c;", "getNavigator", "()Lcom/disney/wdpro/aligator/c;", "Lcom/disney/wdpro/ma/orion/ui/pam/jam/di/OrionPamJamPurchaseActivitySubComponent;", "jamPurchaseActivitySubcomponent", "Lcom/disney/wdpro/ma/orion/ui/pam/jam/di/OrionPamJamPurchaseActivitySubComponent;", "Lcom/disney/wdpro/ma/orion/ui/pam/jam/di/OrionPamJamPurchaseSubcomponent$Builder;", "getJamPurchaseSubcomponentBuilder", "()Lcom/disney/wdpro/ma/orion/ui/pam/jam/di/OrionPamJamPurchaseSubcomponent$Builder;", "jamPurchaseSubcomponentBuilder", "Companion", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nOrionPamJamPurchaseActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OrionPamJamPurchaseActivity.kt\ncom/disney/wdpro/ma/orion/ui/pam/jam/OrionPamJamPurchaseActivity\n+ 2 IntentExtensions.kt\ncom/disney/wdpro/ma/support/core/extensions/IntentExtensionsKt\n*L\n1#1,67:1\n9#2,4:68\n*S KotlinDebug\n*F\n+ 1 OrionPamJamPurchaseActivity.kt\ncom/disney/wdpro/ma/orion/ui/pam/jam/OrionPamJamPurchaseActivity\n*L\n31#1:68,4\n*E\n"})
public final class OrionPamJamPurchaseActivity extends DaggerOptionalFoundationStackActivity implements OrionPamJamPurchaseSubcomponentBuilderProvider, ScreenNavigationHelper {

    @NotNull
    private static final String NAVIGATION_DATA_KEY = "NAVIGATION_DATA_KEY";
    private OrionPamJamPurchaseActivitySubComponent jamPurchaseActivitySubcomponent;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\f"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/pam/jam/OrionPamJamPurchaseActivity$Companion;", "", "<init>", "()V", OrionPamJamPurchaseActivity.NAVIGATION_DATA_KEY, "", "createNavigationEntry", "Lcom/disney/wdpro/aligator/IntentNavigationEntry;", "context", "Landroid/content/Context;", "navigationData", "Lcom/disney/wdpro/ma/orion/ui/pam/jam/config/OrionPamJamPurchaseNavData;", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final IntentNavigationEntry createNavigationEntry(@NotNull Context context, @NotNull OrionPamJamPurchaseNavData navigationData) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(navigationData, "navigationData");
            Intent intent = new Intent(context, (Class<?>) OrionPamJamPurchaseActivity.class);
            intent.putExtra(OrionPamJamPurchaseActivity.NAVIGATION_DATA_KEY, navigationData);
            intent.putExtra("aligator_extra_activity_type", (Serializable) d.STACK);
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

    @Override // com.disney.wdpro.ma.orion.ui.pam.jam.di.OrionPamJamPurchaseSubcomponentBuilderProvider
    @NotNull
    public OrionPamJamPurchaseSubcomponent.Builder getJamPurchaseSubcomponentBuilder() {
        OrionPamJamPurchaseActivitySubComponent orionPamJamPurchaseActivitySubComponent = this.jamPurchaseActivitySubcomponent;
        if (orionPamJamPurchaseActivitySubComponent == null) {
            Intrinsics.throwUninitializedPropertyAccessException("jamPurchaseActivitySubcomponent");
            orionPamJamPurchaseActivitySubComponent = null;
        }
        return orionPamJamPurchaseActivitySubComponent.getJamPurchaseSubcomponentBuilder();
    }

    @Override // com.disney.wdpro.ma.orion.ui.common.ScreenNavigationHelper
    @Nullable
    public com.disney.wdpro.aligator.c getNavigator() {
        return ((com.disney.wdpro.commons.d) this).navigator;
    }

    @Override // com.disney.wdpro.ma.orion.ui.common.ScreenNavigationHelper
    public /* bridge */ void navigateOneStepBack() {
        super.navigateOneStepBack();
    }

    @Deprecated(message = "Deprecated in Java")
    public void onBackPressed() {
        super/*com.disney.wdpro.support.activities.f*/.onBackPressed();
        finish();
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        Parcelable parcelable;
        super/*com.disney.wdpro.support.activities.f*/.onCreate(savedInstanceState);
        Intent intent = getIntent();
        if (intent != null) {
            if (Build.VERSION.SDK_INT >= 33) {
                parcelable = (Parcelable) intent.getParcelableExtra(NAVIGATION_DATA_KEY, OrionPamJamPurchaseNavData.class);
            } else {
                Parcelable parcelableExtra = intent.getParcelableExtra(NAVIGATION_DATA_KEY);
                if (!(parcelableExtra instanceof OrionPamJamPurchaseNavData)) {
                    parcelableExtra = null;
                }
                parcelable = (OrionPamJamPurchaseNavData) parcelableExtra;
            }
            OrionPamJamPurchaseNavData orionPamJamPurchaseNavData = (OrionPamJamPurchaseNavData) parcelable;
            if (orionPamJamPurchaseNavData != null) {
                ComponentCallbacks2 application = getApplication();
                Intrinsics.checkNotNull(application, "null cannot be cast to non-null type com.disney.wdpro.ma.orion.ui.di.OrionUiSubComponentProvider");
                this.jamPurchaseActivitySubcomponent = ((OrionUiSubComponentProvider) application).getOrionUiSubComponent().getActivitySubComponent().getPamJamPurchaseActivitySubcomponentBuilder().jamPurchaseActivityModule(new OrionPamJamPurchaseActivityModule(this)).build();
                ((com.disney.wdpro.commons.d) this).navigator.o(OrionPamJamPurchaseFragment.INSTANCE.navigationEntry(orionPamJamPurchaseNavData));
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
