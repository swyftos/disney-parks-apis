package com.disney.wdpro.ma.detail.ui.cancel;

import android.content.ComponentCallbacks2;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import androidx.lifecycle.u;
import com.disney.wdpro.itinerary_cache.domain.interactor.ItineraryCacheApiClient;
import com.disney.wdpro.ma.detail.ui.R;
import com.disney.wdpro.ma.detail.ui.cancel.choose_party.itinerary.ItineraryCacheHelper;
import com.disney.wdpro.ma.detail.ui.cancel.choose_party.model.MAEntitlementPartyGuest;
import com.disney.wdpro.ma.detail.ui.cancel.di.CancelActivitySubComponent;
import com.disney.wdpro.ma.detail.ui.cancel.di.CancelActivitySubComponentProvider;
import com.disney.wdpro.ma.detail.ui.common.MADetailConstants;
import com.disney.wdpro.ma.detail.ui.detail.di.MADetailUiSubcomponentProvider;
import com.disney.wdpro.ma.support.core.common.MANavigationIcon;
import com.disney.wdpro.ma.support.core.common.MANavigationIconFactory;
import com.disney.wdpro.ma.support.core.common.MANavigationIconKt;
import com.disney.wdpro.support.activities.f;
import com.disney.wdpro.support.widget.SnowballHeader;
import com.squareup.otto.StickyEventBus;
import java.util.ArrayList;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import ya0.o0;

/* JADX INFO: loaded from: dlr-dex\classes7.dex */
@Metadata(d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u0000 92\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u0004:\u00019B\u0007¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\b\u0010\u0006J\u000f\u0010\t\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\t\u0010\u0006J\u0017\u0010\f\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\f\u0010\rJ\u0019\u0010\u0010\u001a\u00020\u00072\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0014¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u0012\u0010\u0006J%\u0010\u0018\u001a\u00020\u00072\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00140\u00132\u0006\u0010\u0017\u001a\u00020\u0016H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u0017\u0010\u001b\u001a\u00020\u00072\u0006\u0010\u001a\u001a\u00020\u0016H\u0016¢\u0006\u0004\b\u001b\u0010\u001cR\"\u0010\u001e\u001a\u00020\u001d8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!\"\u0004\b\"\u0010#R\"\u0010%\u001a\u00020$8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b%\u0010&\u001a\u0004\b'\u0010(\"\u0004\b)\u0010*R\"\u0010,\u001a\u00020+8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b,\u0010-\u001a\u0004\b.\u0010/\"\u0004\b0\u00101R\"\u00103\u001a\u0002028\u0016@\u0016X\u0096.¢\u0006\u0012\n\u0004\b3\u00104\u001a\u0004\b5\u00106\"\u0004\b7\u00108¨\u0006:"}, d2 = {"Lcom/disney/wdpro/ma/detail/ui/cancel/MACancelActivity;", "Lcom/disney/wdpro/support/activities/f;", "Lcom/disney/wdpro/ma/detail/ui/cancel/di/CancelActivitySubComponentProvider;", "Lcom/disney/wdpro/ma/detail/ui/cancel/MACancelPartyFragment$Listener;", "Lcom/disney/wdpro/ma/detail/ui/cancel/choose_party/itinerary/ItineraryCacheHelper$Callback;", "<init>", "()V", "", "injectDependencies", "addCloseXNavigationIcon", "Lcom/disney/wdpro/ma/detail/ui/cancel/MACancelPartyConfig;", "config", "displayCancelParty", "(Lcom/disney/wdpro/ma/detail/ui/cancel/MACancelPartyConfig;)V", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "finish", "", "", "entitlementIds", "", "isAnyPartyMemberUnselected", "onCancelSuccess", "(Ljava/util/List;Z)V", "isSuccess", "onDeleteItineraryItemsResult", "(Z)V", "Lcom/disney/wdpro/ma/support/core/common/MANavigationIconFactory;", "navigationIconFactory", "Lcom/disney/wdpro/ma/support/core/common/MANavigationIconFactory;", "getNavigationIconFactory", "()Lcom/disney/wdpro/ma/support/core/common/MANavigationIconFactory;", "setNavigationIconFactory", "(Lcom/disney/wdpro/ma/support/core/common/MANavigationIconFactory;)V", "Lcom/disney/wdpro/ma/detail/ui/cancel/choose_party/itinerary/ItineraryCacheHelper;", "itineraryCacheHelper", "Lcom/disney/wdpro/ma/detail/ui/cancel/choose_party/itinerary/ItineraryCacheHelper;", "getItineraryCacheHelper", "()Lcom/disney/wdpro/ma/detail/ui/cancel/choose_party/itinerary/ItineraryCacheHelper;", "setItineraryCacheHelper", "(Lcom/disney/wdpro/ma/detail/ui/cancel/choose_party/itinerary/ItineraryCacheHelper;)V", "Lcom/disney/wdpro/itinerary_cache/domain/interactor/ItineraryCacheApiClient;", "itineraryCacheApiClient", "Lcom/disney/wdpro/itinerary_cache/domain/interactor/ItineraryCacheApiClient;", "getItineraryCacheApiClient", "()Lcom/disney/wdpro/itinerary_cache/domain/interactor/ItineraryCacheApiClient;", "setItineraryCacheApiClient", "(Lcom/disney/wdpro/itinerary_cache/domain/interactor/ItineraryCacheApiClient;)V", "Lcom/disney/wdpro/ma/detail/ui/cancel/di/CancelActivitySubComponent;", "cancelActivitySubComponent", "Lcom/disney/wdpro/ma/detail/ui/cancel/di/CancelActivitySubComponent;", "getCancelActivitySubComponent", "()Lcom/disney/wdpro/ma/detail/ui/cancel/di/CancelActivitySubComponent;", "setCancelActivitySubComponent", "(Lcom/disney/wdpro/ma/detail/ui/cancel/di/CancelActivitySubComponent;)V", "Companion", "ma-detail-ui_release"}, k = 1, mv = {2, 2, o0.UNKNOWN_PREFIX_VALUE}, xi = 48)
@SourceDebugExtension({"SMAP\nMACancelActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MACancelActivity.kt\ncom/disney/wdpro/ma/detail/ui/cancel/MACancelActivity\n+ 2 IntentExtensions.kt\ncom/disney/wdpro/ma/support/core/extensions/IntentExtensionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,102:1\n14#2,4:103\n1#3:107\n*S KotlinDebug\n*F\n+ 1 MACancelActivity.kt\ncom/disney/wdpro/ma/detail/ui/cancel/MACancelActivity\n*L\n47#1:103,4\n*E\n"})
public final class MACancelActivity extends f implements CancelActivitySubComponentProvider, MACancelPartyFragment.Listener, ItineraryCacheHelper.Callback {

    @NotNull
    private static final String ARG_MA_ENTITLEMENT_PARTY_GUESTS = "MA_ENTITLEMENT_PARTY_GUESTS";

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    public CancelActivitySubComponent cancelActivitySubComponent;

    @Inject
    public ItineraryCacheApiClient itineraryCacheApiClient;

    @Inject
    public ItineraryCacheHelper itineraryCacheHelper;

    @Inject
    public MANavigationIconFactory navigationIconFactory;

    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001e\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000bH\u0007R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\r"}, d2 = {"Lcom/disney/wdpro/ma/detail/ui/cancel/MACancelActivity$Companion;", "", "<init>", "()V", "ARG_MA_ENTITLEMENT_PARTY_GUESTS", "", "createIntent", "Landroid/content/Intent;", "context", "Landroid/content/Context;", "entitlementGuests", "", "Lcom/disney/wdpro/ma/detail/ui/cancel/choose_party/model/MAEntitlementPartyGuest;", "ma-detail-ui_release"}, k = 1, mv = {2, 2, o0.UNKNOWN_PREFIX_VALUE}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        @NotNull
        public final Intent createIntent(@NotNull Context context, @NotNull List<MAEntitlementPartyGuest> entitlementGuests) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(entitlementGuests, "entitlementGuests");
            Intent intent = new Intent(context, (Class<?>) MACancelActivity.class);
            intent.putParcelableArrayListExtra(MACancelActivity.ARG_MA_ENTITLEMENT_PARTY_GUESTS, new ArrayList<>(entitlementGuests));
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
        MANavigationIconKt.setNavigationIconStyle(header, navigationIcon, new Function0() { // from class: com.disney.wdpro.ma.detail.ui.cancel.a
            public final Object invoke() {
                return MACancelActivity.addCloseXNavigationIcon$lambda$0$0(this.a);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit addCloseXNavigationIcon$lambda$0$0(MACancelActivity mACancelActivity) {
        mACancelActivity.onBackPressed();
        return Unit.INSTANCE;
    }

    @JvmStatic
    @NotNull
    public static final Intent createIntent(@NotNull Context context, @NotNull List<MAEntitlementPartyGuest> list) {
        return INSTANCE.createIntent(context, list);
    }

    private final void displayCancelParty(MACancelPartyConfig config) {
        ((com.disney.wdpro.commons.d) this).navigator.v(MACancelPartyFragment.INSTANCE.newInstance(config)).m().navigate();
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void injectDependencies() {
        ComponentCallbacks2 application = getApplication();
        Intrinsics.checkNotNull(application, "null cannot be cast to non-null type com.disney.wdpro.ma.detail.ui.detail.di.MADetailUiSubcomponentProvider");
        CancelActivitySubComponent cancelActivitySubComponent = ((MADetailUiSubcomponentProvider) application).getDetailUiSubcomponent().getCancelActivitySubComponent();
        cancelActivitySubComponent.inject(this);
        setCancelActivitySubComponent(cancelActivitySubComponent);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void finish() {
        super.finish();
        overridePendingTransition(R.anim.do_nothing, R.anim.pull_down_to_bottom);
    }

    @Override // com.disney.wdpro.ma.detail.ui.cancel.di.CancelActivitySubComponentProvider
    @NotNull
    public CancelActivitySubComponent getCancelActivitySubComponent() {
        CancelActivitySubComponent cancelActivitySubComponent = this.cancelActivitySubComponent;
        if (cancelActivitySubComponent != null) {
            return cancelActivitySubComponent;
        }
        Intrinsics.throwUninitializedPropertyAccessException("cancelActivitySubComponent");
        return null;
    }

    @NotNull
    public final ItineraryCacheApiClient getItineraryCacheApiClient() {
        ItineraryCacheApiClient itineraryCacheApiClient = this.itineraryCacheApiClient;
        if (itineraryCacheApiClient != null) {
            return itineraryCacheApiClient;
        }
        Intrinsics.throwUninitializedPropertyAccessException("itineraryCacheApiClient");
        return null;
    }

    @NotNull
    public final ItineraryCacheHelper getItineraryCacheHelper() {
        ItineraryCacheHelper itineraryCacheHelper = this.itineraryCacheHelper;
        if (itineraryCacheHelper != null) {
            return itineraryCacheHelper;
        }
        Intrinsics.throwUninitializedPropertyAccessException("itineraryCacheHelper");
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

    @Override // com.disney.wdpro.ma.detail.ui.cancel.MACancelPartyFragment.Listener
    public void onCancelSuccess(@NotNull List<String> entitlementIds, boolean isAnyPartyMemberUnselected) {
        Intrinsics.checkNotNullParameter(entitlementIds, "entitlementIds");
        getItineraryCacheApiClient().invalidateCache();
        getItineraryCacheHelper().removeItineraryItemsForSelectedParty(entitlementIds, isAnyPartyMemberUnselected);
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        injectDependencies();
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_park_pass_cancel);
        addCloseXNavigationIcon();
        ItineraryCacheHelper itineraryCacheHelper = getItineraryCacheHelper();
        u lifecycle = getLifecycle();
        StickyEventBus stickyEventBus = ((com.disney.wdpro.commons.d) this).bus;
        Intrinsics.checkNotNullExpressionValue(stickyEventBus, "bus");
        itineraryCacheHelper.init(lifecycle, stickyEventBus, this);
        Intent intent = getIntent();
        Intrinsics.checkNotNullExpressionValue(intent, "getIntent(...)");
        ArrayList parcelableArrayListExtra = Build.VERSION.SDK_INT >= 33 ? intent.getParcelableArrayListExtra(ARG_MA_ENTITLEMENT_PARTY_GUESTS, MAEntitlementPartyGuest.class) : intent.getParcelableArrayListExtra(ARG_MA_ENTITLEMENT_PARTY_GUESTS);
        if (parcelableArrayListExtra == null) {
            throw new IllegalArgumentException("Required value was null.");
        }
        displayCancelParty(new MACancelPartyConfig(CollectionsKt.toSet(parcelableArrayListExtra)));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.disney.wdpro.ma.detail.ui.cancel.choose_party.itinerary.ItineraryCacheHelper.Callback
    public void onDeleteItineraryItemsResult(boolean isSuccess) {
        setResult(MADetailConstants.MA_DETAIL_REFRESH_RESULT_CODE);
        finish();
    }

    @Override // com.disney.wdpro.ma.detail.ui.cancel.di.CancelActivitySubComponentProvider
    public void setCancelActivitySubComponent(@NotNull CancelActivitySubComponent cancelActivitySubComponent) {
        Intrinsics.checkNotNullParameter(cancelActivitySubComponent, "<set-?>");
        this.cancelActivitySubComponent = cancelActivitySubComponent;
    }

    public final void setItineraryCacheApiClient(@NotNull ItineraryCacheApiClient itineraryCacheApiClient) {
        Intrinsics.checkNotNullParameter(itineraryCacheApiClient, "<set-?>");
        this.itineraryCacheApiClient = itineraryCacheApiClient;
    }

    public final void setItineraryCacheHelper(@NotNull ItineraryCacheHelper itineraryCacheHelper) {
        Intrinsics.checkNotNullParameter(itineraryCacheHelper, "<set-?>");
        this.itineraryCacheHelper = itineraryCacheHelper;
    }

    public final void setNavigationIconFactory(@NotNull MANavigationIconFactory mANavigationIconFactory) {
        Intrinsics.checkNotNullParameter(mANavigationIconFactory, "<set-?>");
        this.navigationIconFactory = mANavigationIconFactory;
    }
}
