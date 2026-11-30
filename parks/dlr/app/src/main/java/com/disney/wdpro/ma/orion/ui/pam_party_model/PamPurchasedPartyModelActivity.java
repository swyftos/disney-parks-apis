package com.disney.wdpro.ma.orion.ui.pam_party_model;

import android.content.ComponentCallbacks2;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcelable;
import androidx.fragment.app.n0;
import com.disney.wdpro.aligator.c;
import com.disney.wdpro.commons.d;
import com.disney.wdpro.ma.orion.ui.common.ScreenNavigationHelper;
import com.disney.wdpro.ma.orion.ui.di.OrionUiSubComponentProvider;
import com.disney.wdpro.ma.orion.ui.hub.di.OrionHubModule;
import com.disney.wdpro.ma.orion.ui.pam_party_model.config.PamPurchasedPartyModalNavData;
import com.disney.wdpro.ma.orion.ui.pam_party_model.di.PamPurchasedPartyModalActivitySubcomponent;
import com.disney.wdpro.ma.orion.ui.pam_party_model.di.PamPurchasedPartyModalActivitySubcomponentProvider;
import com.disney.wdpro.ma.view_commons.modal.MABottomSheetActivity;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\n\b\u0007\u0018\u0000 \u001a2\u00020\u00012\u00020\u00022\u00020\u0003:\u0001\u001aB\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u0019\u0010\t\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0014¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\f\u0010\rJ\u0011\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0012\u001a\u00020\u00118\u0014X\u0094D¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u001a\u0010\u0016\u001a\u00020\u00118\u0014X\u0094D¢\u0006\f\n\u0004\b\u0016\u0010\u0013\u001a\u0004\b\u0017\u0010\u0015R\u0016\u0010\u0018\u001a\u00020\u000b8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019¨\u0006\u001b"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/pam_party_model/PamPurchasedPartyModelActivity;", "Lcom/disney/wdpro/ma/view_commons/modal/MABottomSheetActivity;", "Lcom/disney/wdpro/ma/orion/ui/pam_party_model/di/PamPurchasedPartyModalActivitySubcomponentProvider;", "Lcom/disney/wdpro/ma/orion/ui/common/ScreenNavigationHelper;", "<init>", "()V", "Landroid/os/Bundle;", "savedInstanceState", "", "onCreate", "(Landroid/os/Bundle;)V", "Lcom/disney/wdpro/ma/orion/ui/pam_party_model/di/PamPurchasedPartyModalActivitySubcomponent;", "pamPurchasedPartyModalActivitySubcomponent", "()Lcom/disney/wdpro/ma/orion/ui/pam_party_model/di/PamPurchasedPartyModalActivitySubcomponent;", "Lcom/disney/wdpro/aligator/c;", "getNavigator", "()Lcom/disney/wdpro/aligator/c;", "", "hasModalDash", "Z", "getHasModalDash", "()Z", "skipCollapsed", "getSkipCollapsed", "subcomponent", "Lcom/disney/wdpro/ma/orion/ui/pam_party_model/di/PamPurchasedPartyModalActivitySubcomponent;", "Companion", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nPamPurchasedPartyModelActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PamPurchasedPartyModelActivity.kt\ncom/disney/wdpro/ma/orion/ui/pam_party_model/PamPurchasedPartyModelActivity\n+ 2 IntentExtensions.kt\ncom/disney/wdpro/ma/support/core/extensions/IntentExtensionsKt\n*L\n1#1,58:1\n9#2,4:59\n*S KotlinDebug\n*F\n+ 1 PamPurchasedPartyModelActivity.kt\ncom/disney/wdpro/ma/orion/ui/pam_party_model/PamPurchasedPartyModelActivity\n*L\n35#1:59,4\n*E\n"})
public final class PamPurchasedPartyModelActivity extends MABottomSheetActivity implements PamPurchasedPartyModalActivitySubcomponentProvider, ScreenNavigationHelper {

    @NotNull
    private static final String ARG_PURCHASED_PARTY = "ARG_PURCHASED_PARTY";
    private final boolean hasModalDash = true;
    private final boolean skipCollapsed = true;
    private PamPurchasedPartyModalActivitySubcomponent subcomponent;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\f"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/pam_party_model/PamPurchasedPartyModelActivity$Companion;", "", "<init>", "()V", PamPurchasedPartyModelActivity.ARG_PURCHASED_PARTY, "", "createIntent", "Landroid/content/Intent;", "context", "Landroid/content/Context;", "data", "Lcom/disney/wdpro/ma/orion/ui/pam_party_model/config/PamPurchasedPartyModalNavData;", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final Intent createIntent(@NotNull Context context, @NotNull PamPurchasedPartyModalNavData data) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(data, "data");
            Intent intent = new Intent(context, (Class<?>) PamPurchasedPartyModelActivity.class);
            intent.putExtra(PamPurchasedPartyModelActivity.ARG_PURCHASED_PARTY, data);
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
    public c getNavigator() {
        return ((d) this).navigator;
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
        PamPurchasedPartyModalActivitySubcomponent pamPurchasedPartyModalActivitySubcomponent = ((OrionUiSubComponentProvider) application).getOrionUiSubComponent().getActivitySubComponent().plus(new OrionHubModule(this)).getPamPurchasedPartyModalActivitySubcomponent();
        this.subcomponent = pamPurchasedPartyModalActivitySubcomponent;
        if (pamPurchasedPartyModalActivitySubcomponent == null) {
            Intrinsics.throwUninitializedPropertyAccessException("subcomponent");
            pamPurchasedPartyModalActivitySubcomponent = null;
        }
        pamPurchasedPartyModalActivitySubcomponent.inject(this);
        Intent intent = getIntent();
        Intrinsics.checkNotNullExpressionValue(intent, "getIntent(...)");
        if (Build.VERSION.SDK_INT >= 33) {
            parcelable = (Parcelable) intent.getParcelableExtra(ARG_PURCHASED_PARTY, PamPurchasedPartyModalNavData.class);
        } else {
            Parcelable parcelableExtra = intent.getParcelableExtra(ARG_PURCHASED_PARTY);
            if (!(parcelableExtra instanceof PamPurchasedPartyModalNavData)) {
                parcelableExtra = null;
            }
            parcelable = (PamPurchasedPartyModalNavData) parcelableExtra;
        }
        PamPurchasedPartyModalNavData pamPurchasedPartyModalNavData = (PamPurchasedPartyModalNavData) parcelable;
        n0 n0VarR = getSupportFragmentManager().r();
        int fragmentContainerId = getFragmentContainerId();
        PamPurchasedPartyModalFragment.Companion companion = PamPurchasedPartyModalFragment.INSTANCE;
        if (pamPurchasedPartyModalNavData == null) {
            throw new IllegalArgumentException("Required value was null.");
        }
        n0VarR.c(fragmentContainerId, companion.newInstance(pamPurchasedPartyModalNavData), (String) null).k();
    }

    @Override // com.disney.wdpro.ma.orion.ui.common.ScreenNavigationHelper
    public /* bridge */ void openUrlLink(@NotNull String str) {
        super.openUrlLink(str);
    }

    @Override // com.disney.wdpro.ma.orion.ui.pam_party_model.di.PamPurchasedPartyModalActivitySubcomponentProvider
    @NotNull
    public PamPurchasedPartyModalActivitySubcomponent pamPurchasedPartyModalActivitySubcomponent() {
        PamPurchasedPartyModalActivitySubcomponent pamPurchasedPartyModalActivitySubcomponent = this.subcomponent;
        if (pamPurchasedPartyModalActivitySubcomponent != null) {
            return pamPurchasedPartyModalActivitySubcomponent;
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
