package com.disney.wdpro.ma.orion.ui.party.cancel;

import android.content.ComponentCallbacks2;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import com.disney.wdpro.aligator.d;
import com.disney.wdpro.ma.orion.domain.repositories.model.common.OrionProductType;
import com.disney.wdpro.ma.orion.ui.R;
import com.disney.wdpro.ma.orion.ui.common.analytics.OrionAnalyticsProductType;
import com.disney.wdpro.ma.orion.ui.common.analytics.helpers.OrionGlobalCtaAnalyticsHelper;
import com.disney.wdpro.ma.orion.ui.common.deeplinks.OrionDeepLinkConstants;
import com.disney.wdpro.ma.orion.ui.di.OrionUiSubComponentProvider;
import com.disney.wdpro.ma.orion.ui.party.cancel.di.activity.OrionCancelPartyActivityModule;
import com.disney.wdpro.ma.orion.ui.party.cancel.di.activity.OrionCancelPartyActivitySubComponent;
import com.disney.wdpro.ma.orion.ui.party.cancel.di.activity.OrionCancelPartyActivitySubComponentProvider;
import com.disney.wdpro.ma.orion.ui.party.cancel.navigation.OrionCancelPartyNavData;
import com.disney.wdpro.ma.orion.ui.party.cancel.ui.OrionCancelPartyFragment;
import com.disney.wdpro.ma.support.core.common.DaggerOptionalFoundationStackActivity;
import com.disney.wdpro.ma.support.core.common.MANavigationIcon;
import com.disney.wdpro.ma.support.core.common.MANavigationIconFactory;
import com.disney.wdpro.ma.support.core.common.MANavigationIconKt;
import com.disney.wdpro.opp.dine.data.services.util.ServicesConstants;
import com.disney.wdpro.support.widget.SnowballHeader;
import java.io.Serializable;
import java.util.List;
import javax.inject.Inject;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\b\u0007\u0018\u0000 '2\u00020\u00012\u00020\u00022\u00020\u0003:\u0002&'B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u0012\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0019H\u0014J\b\u0010\u001a\u001a\u00020\u0017H\u0016J\u001e\u0010\u001b\u001a\u00020\u00172\f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u001e0\u001d2\u0006\u0010\u001f\u001a\u00020 H\u0016J\b\u0010!\u001a\u00020\u0013H\u0016J\b\u0010\"\u001a\u00020\u0017H\u0002J\b\u0010#\u001a\u00020\u0017H\u0002J\b\u0010$\u001a\u00020\u0017H\u0002J\b\u0010%\u001a\u00020\u0017H\u0017R\u001e\u0010\u0006\u001a\u00020\u00078\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR\u001e\u0010\f\u001a\u00020\r8\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R\u000e\u0010\u0012\u001a\u00020\u0013X\u0082.¢\u0006\u0002\n\u0000R\u0010\u0010\u0014\u001a\u0004\u0018\u00010\u0015X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006("}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/party/cancel/OrionCancelPartyActivity;", "Lcom/disney/wdpro/ma/support/core/common/DaggerOptionalFoundationStackActivity;", "Lcom/disney/wdpro/ma/orion/ui/party/cancel/di/activity/OrionCancelPartyActivitySubComponentProvider;", "Lcom/disney/wdpro/ma/orion/ui/party/cancel/ui/OrionCancelPartyFragment$Listener;", "<init>", "()V", "navigationIconFactory", "Lcom/disney/wdpro/ma/support/core/common/MANavigationIconFactory;", "getNavigationIconFactory", "()Lcom/disney/wdpro/ma/support/core/common/MANavigationIconFactory;", "setNavigationIconFactory", "(Lcom/disney/wdpro/ma/support/core/common/MANavigationIconFactory;)V", "globalCtaAnalyticsHelper", "Lcom/disney/wdpro/ma/orion/ui/common/analytics/helpers/OrionGlobalCtaAnalyticsHelper;", "getGlobalCtaAnalyticsHelper", "()Lcom/disney/wdpro/ma/orion/ui/common/analytics/helpers/OrionGlobalCtaAnalyticsHelper;", "setGlobalCtaAnalyticsHelper", "(Lcom/disney/wdpro/ma/orion/ui/common/analytics/helpers/OrionGlobalCtaAnalyticsHelper;)V", "cancelPartyActivitySubComponent", "Lcom/disney/wdpro/ma/orion/ui/party/cancel/di/activity/OrionCancelPartyActivitySubComponent;", "config", "Lcom/disney/wdpro/ma/orion/ui/party/cancel/OrionCancelPartyActivity$OrionCancelPartyConfig;", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", OrionDeepLinkConstants.FINISH_KEY, "onCancelSuccess", "entitlementIds", "", "", "isAnyPartyMemberUnselected", "", "getCancelPartyActivitySubComponent", "injectDependencies", "addCloseXNavigationIcon", "displayCancelParty", "onBackPressed", "OrionCancelPartyConfig", "Companion", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class OrionCancelPartyActivity extends DaggerOptionalFoundationStackActivity implements OrionCancelPartyActivitySubComponentProvider, OrionCancelPartyFragment.Listener {

    @NotNull
    private static final String ARG_CANCEL_PARTY = "ARG_CANCEL_PARTY";
    public static final int ORION_CANCEL_REFRESH_REQUEST_CODE = 1002;
    public static final int STANDARD_MA_DETAIL_REFRESH_RESULT_CODE = 1003;
    private OrionCancelPartyActivitySubComponent cancelPartyActivitySubComponent;

    @Nullable
    private OrionCancelPartyConfig config;

    @Inject
    public OrionGlobalCtaAnalyticsHelper globalCtaAnalyticsHelper;

    @Inject
    public MANavigationIconFactory navigationIconFactory;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0007R\u000e\u0010\n\u001a\u00020\u000bX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\rX\u0086T¢\u0006\u0002\n\u0000¨\u0006\u000f"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/party/cancel/OrionCancelPartyActivity$Companion;", "", "<init>", "()V", "createIntent", "Landroid/content/Intent;", "context", "Landroid/content/Context;", "config", "Lcom/disney/wdpro/ma/orion/ui/party/cancel/OrionCancelPartyActivity$OrionCancelPartyConfig;", OrionCancelPartyActivity.ARG_CANCEL_PARTY, "", "STANDARD_MA_DETAIL_REFRESH_RESULT_CODE", "", "ORION_CANCEL_REFRESH_REQUEST_CODE", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        @NotNull
        public final Intent createIntent(@NotNull Context context, @NotNull OrionCancelPartyConfig config) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(config, "config");
            Intent intent = new Intent(context, (Class<?>) OrionCancelPartyActivity.class);
            intent.putExtra(OrionCancelPartyActivity.ARG_CANCEL_PARTY, config);
            intent.putExtra("aligator_extra_activity_type", (Serializable) d.STACK);
            return intent;
        }

        private Companion() {
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void addCloseXNavigationIcon() {
        MANavigationIcon navigationIcon = getNavigationIconFactory().getNavigationIcon(this, MANavigationIconFactory.MANavigationIconStyle.CLOSE);
        SnowballHeader header = MANavigationIconKt.getHeader(this);
        Intrinsics.checkNotNull(header);
        MANavigationIconKt.setNavigationIconStyle(header, navigationIcon, new Function0() { // from class: com.disney.wdpro.ma.orion.ui.party.cancel.a
            public final Object invoke() {
                return OrionCancelPartyActivity.addCloseXNavigationIcon$lambda$0$0(this.a);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit addCloseXNavigationIcon$lambda$0$0(OrionCancelPartyActivity orionCancelPartyActivity) {
        orionCancelPartyActivity.onBackPressed();
        return Unit.INSTANCE;
    }

    @JvmStatic
    @NotNull
    public static final Intent createIntent(@NotNull Context context, @NotNull OrionCancelPartyConfig orionCancelPartyConfig) {
        return INSTANCE.createIntent(context, orionCancelPartyConfig);
    }

    private final void displayCancelParty() {
        OrionCancelPartyConfig orionCancelPartyConfig = this.config;
        if (orionCancelPartyConfig != null) {
            if (orionCancelPartyConfig.getPlanId() != null) {
                ((com.disney.wdpro.commons.d) this).navigator.v(OrionCancelPartyFragment.INSTANCE.newInstance(new OrionCancelPartyNavData(orionCancelPartyConfig.getPlanId(), orionCancelPartyConfig.getProductType()))).m().navigate();
            } else {
                ((com.disney.wdpro.commons.d) this).crashHelper.recordHandledException(new IllegalStateException("planId is null"));
                finish();
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void injectDependencies() {
        ComponentCallbacks2 application = getApplication();
        Intrinsics.checkNotNull(application, "null cannot be cast to non-null type com.disney.wdpro.ma.orion.ui.di.OrionUiSubComponentProvider");
        OrionCancelPartyActivitySubComponent orionCancelPartyActivitySubComponentPlus = ((OrionUiSubComponentProvider) application).getOrionUiSubComponent().getActivitySubComponent().plus(new OrionCancelPartyActivityModule(this));
        this.cancelPartyActivitySubComponent = orionCancelPartyActivitySubComponentPlus;
        if (orionCancelPartyActivitySubComponentPlus == null) {
            Intrinsics.throwUninitializedPropertyAccessException("cancelPartyActivitySubComponent");
            orionCancelPartyActivitySubComponentPlus = null;
        }
        orionCancelPartyActivitySubComponentPlus.inject(this);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void finish() {
        super/*com.disney.wdpro.support.activities.f*/.finish();
        overridePendingTransition(R.anim.do_nothing, R.anim.pull_down_to_bottom);
    }

    @Override // com.disney.wdpro.ma.orion.ui.party.cancel.di.activity.OrionCancelPartyActivitySubComponentProvider
    @NotNull
    public OrionCancelPartyActivitySubComponent getCancelPartyActivitySubComponent() {
        OrionCancelPartyActivitySubComponent orionCancelPartyActivitySubComponent = this.cancelPartyActivitySubComponent;
        if (orionCancelPartyActivitySubComponent != null) {
            return orionCancelPartyActivitySubComponent;
        }
        Intrinsics.throwUninitializedPropertyAccessException("cancelPartyActivitySubComponent");
        return null;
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

    @NotNull
    public final MANavigationIconFactory getNavigationIconFactory() {
        MANavigationIconFactory mANavigationIconFactory = this.navigationIconFactory;
        if (mANavigationIconFactory != null) {
            return mANavigationIconFactory;
        }
        Intrinsics.throwUninitializedPropertyAccessException("navigationIconFactory");
        return null;
    }

    @Deprecated(message = "Deprecated in Java")
    public void onBackPressed() {
        super/*com.disney.wdpro.support.activities.f*/.onBackPressed();
        OrionCancelPartyConfig orionCancelPartyConfig = this.config;
        if (orionCancelPartyConfig != null) {
            getGlobalCtaAnalyticsHelper().trackBackAction(OrionAnalyticsProductType.valueOf(orionCancelPartyConfig.getProductType().name()));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.disney.wdpro.ma.orion.ui.party.cancel.ui.OrionCancelPartyFragment.Listener
    public void onCancelSuccess(@NotNull List<String> entitlementIds, boolean isAnyPartyMemberUnselected) {
        Intrinsics.checkNotNullParameter(entitlementIds, "entitlementIds");
        setResult(1003);
        finish();
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        injectDependencies();
        super/*com.disney.wdpro.support.activities.f*/.onCreate(savedInstanceState);
        setContentView(R.layout.activity_orion_cancel_party);
        addCloseXNavigationIcon();
        this.config = (OrionCancelPartyConfig) getIntent().getParcelableExtra(ARG_CANCEL_PARTY);
        displayCancelParty();
    }

    public final void setGlobalCtaAnalyticsHelper(@NotNull OrionGlobalCtaAnalyticsHelper orionGlobalCtaAnalyticsHelper) {
        Intrinsics.checkNotNullParameter(orionGlobalCtaAnalyticsHelper, "<set-?>");
        this.globalCtaAnalyticsHelper = orionGlobalCtaAnalyticsHelper;
    }

    public final void setNavigationIconFactory(@NotNull MANavigationIconFactory mANavigationIconFactory) {
        Intrinsics.checkNotNullParameter(mANavigationIconFactory, "<set-?>");
        this.navigationIconFactory = mANavigationIconFactory;
    }

    @Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u000b\u0010\f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001f\u0010\u000e\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0006\u0010\u000f\u001a\u00020\u0010J\u0013\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0010HÖ\u0001J\t\u0010\u0016\u001a\u00020\u0003HÖ\u0001J\u0016\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u0010R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u001c"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/party/cancel/OrionCancelPartyActivity$OrionCancelPartyConfig;", "Landroid/os/Parcelable;", OrionDeepLinkConstants.PLAN_ID_KEY, "", ServicesConstants.PRODUCT_TYPE, "Lcom/disney/wdpro/ma/orion/domain/repositories/model/common/OrionProductType;", "<init>", "(Ljava/lang/String;Lcom/disney/wdpro/ma/orion/domain/repositories/model/common/OrionProductType;)V", "getPlanId", "()Ljava/lang/String;", "getProductType", "()Lcom/disney/wdpro/ma/orion/domain/repositories/model/common/OrionProductType;", "component1", "component2", "copy", "describeContents", "", "equals", "", "other", "", "hashCode", "toString", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class OrionCancelPartyConfig implements Parcelable {
        public static final int $stable = 0;

        @NotNull
        public static final Parcelable.Creator<OrionCancelPartyConfig> CREATOR = new Creator();

        @Nullable
        private final String planId;

        @NotNull
        private final OrionProductType productType;

        @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
        public static final class Creator implements Parcelable.Creator<OrionCancelPartyConfig> {
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final OrionCancelPartyConfig createFromParcel(Parcel parcel) {
                Intrinsics.checkNotNullParameter(parcel, "parcel");
                return new OrionCancelPartyConfig(parcel.readString(), OrionProductType.valueOf(parcel.readString()));
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final OrionCancelPartyConfig[] newArray(int i) {
                return new OrionCancelPartyConfig[i];
            }
        }

        public OrionCancelPartyConfig(@Nullable String str, @NotNull OrionProductType orionProductType) {
            Intrinsics.checkNotNullParameter(orionProductType, ServicesConstants.PRODUCT_TYPE);
            this.planId = str;
            this.productType = orionProductType;
        }

        public static /* synthetic */ OrionCancelPartyConfig copy$default(OrionCancelPartyConfig orionCancelPartyConfig, String str, OrionProductType orionProductType, int i, Object obj) {
            if ((i & 1) != 0) {
                str = orionCancelPartyConfig.planId;
            }
            if ((i & 2) != 0) {
                orionProductType = orionCancelPartyConfig.productType;
            }
            return orionCancelPartyConfig.copy(str, orionProductType);
        }

        @Nullable
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getPlanId() {
            return this.planId;
        }

        @NotNull
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final OrionProductType getProductType() {
            return this.productType;
        }

        @NotNull
        public final OrionCancelPartyConfig copy(@Nullable String planId, @NotNull OrionProductType productType) {
            Intrinsics.checkNotNullParameter(productType, ServicesConstants.PRODUCT_TYPE);
            return new OrionCancelPartyConfig(planId, productType);
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof OrionCancelPartyConfig)) {
                return false;
            }
            OrionCancelPartyConfig orionCancelPartyConfig = (OrionCancelPartyConfig) other;
            return Intrinsics.areEqual(this.planId, orionCancelPartyConfig.planId) && this.productType == orionCancelPartyConfig.productType;
        }

        @Nullable
        public final String getPlanId() {
            return this.planId;
        }

        @NotNull
        public final OrionProductType getProductType() {
            return this.productType;
        }

        public int hashCode() {
            String str = this.planId;
            return ((str == null ? 0 : str.hashCode()) * 31) + this.productType.hashCode();
        }

        @NotNull
        public String toString() {
            return "OrionCancelPartyConfig(planId=" + this.planId + ", productType=" + this.productType + ")";
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(@NotNull Parcel dest, int flags) {
            Intrinsics.checkNotNullParameter(dest, "dest");
            dest.writeString(this.planId);
            dest.writeString(this.productType.name());
        }

        public /* synthetic */ OrionCancelPartyConfig(String str, OrionProductType orionProductType, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, (i & 2) != 0 ? OrionProductType.INDIVIDUAL : orionProductType);
        }
    }
}
