package com.disney.wdpro.dine.mvvm.reservation;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import androidx.lifecycle.v1;
import com.disney.wdpro.aligator.c;
import com.disney.wdpro.aligator.d;
import com.disney.wdpro.commons.config.RemoteConfigurationKt;
import com.disney.wdpro.dine.mvvm.common.view.DineFoundationActivity;
import com.disney.wdpro.dine.mvvm.common.view.ext.ActivityExtensionsKt;
import com.disney.wdpro.dine.mvvm.common.view.ext.KotlinExtKt;
import com.disney.wdpro.dine.mvvm.dfm.DineDownScreenFragment;
import com.disney.wdpro.dine.mvvm.reservation.detail.ReservationDetailFragment;
import com.disney.wdpro.dine.util.DineConstants;
import com.disney.wdpro.fnb.commons.k;
import com.disney.wdpro.payments.models.ProcessedCards;
import com.disney.wdpro.profile_ui.manager.ProfileManager;
import com.disney.wdpro.service.business.dining.DineOrderConfirmation;
import com.disney.wdpro.service.model.dining.DiningItem;
import com.disney.wdpro.service.model.dining.DiningItemsOrder;
import com.squareup.otto.Subscribe;
import java.io.Serializable;
import javax.inject.Inject;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
@Metadata(d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\r\u0018\u0000 02\u00020\u0001:\u00010B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0014¢\u0006\u0004\b\u0007\u0010\bJ)\u0010\u000e\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\t2\b\u0010\r\u001a\u0004\u0018\u00010\fH\u0014¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0012\u001a\u00020\u00062\u0006\u0010\u0011\u001a\u00020\u0010H\u0007¢\u0006\u0004\b\u0012\u0010\u0013R\u0016\u0010\u0015\u001a\u00020\u00148\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u0018\u0010\u0018\u001a\u0004\u0018\u00010\u00178\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u0018\u0010\u001b\u001a\u0004\u0018\u00010\u001a8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\u0018\u0010\u001e\u001a\u0004\u0018\u00010\u001d8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR\u0018\u0010!\u001a\u0004\u0018\u00010 8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b!\u0010\"R(\u0010%\u001a\b\u0012\u0004\u0012\u00020$0#8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b%\u0010&\u001a\u0004\b'\u0010(\"\u0004\b)\u0010*R\u001b\u0010/\u001a\u00020$8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b+\u0010,\u001a\u0004\b-\u0010.¨\u00061"}, d2 = {"Lcom/disney/wdpro/dine/mvvm/reservation/ReservationDetailStackActivity;", "Lcom/disney/wdpro/dine/mvvm/common/view/DineFoundationActivity;", "<init>", "()V", "Landroid/os/Bundle;", "savedInstanceState", "", "onCreate", "(Landroid/os/Bundle;)V", "", "requestCode", "resultCode", "Landroid/content/Intent;", "data", "onActivityResult", "(IILandroid/content/Intent;)V", "Lcom/disney/wdpro/profile_ui/manager/ProfileManager$LoginDataEvent;", "loginEvent", "onLoginEvent", "(Lcom/disney/wdpro/profile_ui/manager/ProfileManager$LoginDataEvent;)V", "Lcom/disney/wdpro/service/model/dining/DiningItem;", "diningItem", "Lcom/disney/wdpro/service/model/dining/DiningItem;", "", "diningAsset", "Ljava/lang/String;", "Lcom/disney/wdpro/service/model/dining/DiningItemsOrder;", "diningItemsOrder", "Lcom/disney/wdpro/service/model/dining/DiningItemsOrder;", "Lcom/disney/wdpro/service/business/dining/DineOrderConfirmation;", "dineOrderConfirmation", "Lcom/disney/wdpro/service/business/dining/DineOrderConfirmation;", "Lcom/disney/wdpro/payments/models/ProcessedCards;", "processedCards", "Lcom/disney/wdpro/payments/models/ProcessedCards;", "Lcom/disney/wdpro/fnb/commons/k;", "Lcom/disney/wdpro/dine/mvvm/reservation/ReservationDetailActivityViewModel;", "reservationDetailActivityViewModelFactory", "Lcom/disney/wdpro/fnb/commons/k;", "getReservationDetailActivityViewModelFactory", "()Lcom/disney/wdpro/fnb/commons/k;", "setReservationDetailActivityViewModelFactory", "(Lcom/disney/wdpro/fnb/commons/k;)V", "reservationDetailActivityViewModel$delegate", "Lkotlin/Lazy;", "getReservationDetailActivityViewModel", "()Lcom/disney/wdpro/dine/mvvm/reservation/ReservationDetailActivityViewModel;", "reservationDetailActivityViewModel", "Companion", "dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nReservationDetailStackActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ReservationDetailStackActivity.kt\ncom/disney/wdpro/dine/mvvm/reservation/ReservationDetailStackActivity\n+ 2 ViewModelExt.kt\ncom/disney/wdpro/dinecheckin/ext/ViewModelExtKt\n+ 3 ViewModelExt.kt\ncom/disney/wdpro/dinecheckin/ext/ViewModelExtKt$getViewModel$2\n*L\n1#1,111:1\n19#2,3:112\n22#2:116\n19#3:115\n*S KotlinDebug\n*F\n+ 1 ReservationDetailStackActivity.kt\ncom/disney/wdpro/dine/mvvm/reservation/ReservationDetailStackActivity\n*L\n43#1:112,3\n43#1:116\n43#1:115\n*E\n"})
public final class ReservationDetailStackActivity extends DineFoundationActivity {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    private static final String EXTRA_COMPLETION_DEEP_LINK = "EXTRA_COMPLETION_DEEP_LINK";

    @NotNull
    private static final String EXTRA_DINE_ORDER_CONFIRMATION = "EXTRA_DINE_ORDER_CONFIRMATION";

    @NotNull
    private static final String EXTRA_DINING_ASSET = "EXTRA_DINING_ASSET";

    @NotNull
    private static final String EXTRA_DINING_ITEM = "EXTRA_DINING_ITEM";

    @NotNull
    private static final String EXTRA_DINING_ITEMS_ORDER = "EXTRA_DINING_ITEMS_ORDER";

    @NotNull
    private static final String EXTRA_PROCESSED_CARDS = "EXTRA_PROCESSED_CARDS";

    @Nullable
    private DineOrderConfirmation dineOrderConfirmation;

    @Nullable
    private String diningAsset;
    private DiningItem diningItem;

    @Nullable
    private DiningItemsOrder diningItemsOrder;

    @Nullable
    private ProcessedCards processedCards;

    /* JADX INFO: renamed from: reservationDetailActivityViewModel$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy reservationDetailActivityViewModel = KotlinExtKt.lazySingleThread(new Function0() { // from class: com.disney.wdpro.dine.mvvm.reservation.b
        public final Object invoke() {
            return ReservationDetailStackActivity.reservationDetailActivityViewModel_delegate$lambda$0(this.a);
        }
    });

    @Inject
    public k<ReservationDetailActivityViewModel> reservationDetailActivityViewModelFactory;

    @Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003JT\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00102\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00132\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u00152\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u0018H\u0007R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0019"}, d2 = {"Lcom/disney/wdpro/dine/mvvm/reservation/ReservationDetailStackActivity$Companion;", "", "<init>", "()V", ReservationDetailStackActivity.EXTRA_DINING_ITEM, "", ReservationDetailStackActivity.EXTRA_DINING_ASSET, ReservationDetailStackActivity.EXTRA_DINING_ITEMS_ORDER, ReservationDetailStackActivity.EXTRA_DINE_ORDER_CONFIRMATION, ReservationDetailStackActivity.EXTRA_PROCESSED_CARDS, ReservationDetailStackActivity.EXTRA_COMPLETION_DEEP_LINK, "createIntent", "Landroid/content/Intent;", "context", "Landroid/content/Context;", "diningItem", "Lcom/disney/wdpro/service/model/dining/DiningItem;", "diningAsset", "diningItemsOrder", "Lcom/disney/wdpro/service/model/dining/DiningItemsOrder;", "dineOrderConfirmation", "Lcom/disney/wdpro/service/business/dining/DineOrderConfirmation;", DineConstants.DEEP_LINK_COMPLETION_DEEP_LINK, "processedCards", "Lcom/disney/wdpro/payments/models/ProcessedCards;", "dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nReservationDetailStackActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ReservationDetailStackActivity.kt\ncom/disney/wdpro/dine/mvvm/reservation/ReservationDetailStackActivity$Companion\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,111:1\n1#2:112\n*E\n"})
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static /* synthetic */ Intent createIntent$default(Companion companion, Context context, DiningItem diningItem, String str, DiningItemsOrder diningItemsOrder, DineOrderConfirmation dineOrderConfirmation, String str2, ProcessedCards processedCards, int i, Object obj) {
            if ((i & 4) != 0) {
                str = null;
            }
            if ((i & 8) != 0) {
                diningItemsOrder = null;
            }
            if ((i & 16) != 0) {
                dineOrderConfirmation = null;
            }
            if ((i & 32) != 0) {
                str2 = null;
            }
            if ((i & 64) != 0) {
                processedCards = null;
            }
            return companion.createIntent(context, diningItem, str, diningItemsOrder, dineOrderConfirmation, str2, processedCards);
        }

        @JvmStatic
        @NotNull
        public final Intent createIntent(@NotNull Context context, @NotNull DiningItem diningItem, @Nullable String diningAsset, @Nullable DiningItemsOrder diningItemsOrder, @Nullable DineOrderConfirmation dineOrderConfirmation, @Nullable String completionDeepLink, @Nullable ProcessedCards processedCards) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(diningItem, "diningItem");
            Intent intent = new Intent(context, (Class<?>) ReservationDetailStackActivity.class);
            intent.putExtra(ReservationDetailStackActivity.EXTRA_DINING_ITEM, (Serializable) diningItem);
            intent.putExtra(ReservationDetailStackActivity.EXTRA_DINING_ASSET, diningAsset);
            if (diningItemsOrder != null) {
                intent.putExtra(ReservationDetailStackActivity.EXTRA_DINING_ITEMS_ORDER, (Serializable) diningItemsOrder);
            }
            if (dineOrderConfirmation != null) {
                intent.putExtra(ReservationDetailStackActivity.EXTRA_DINE_ORDER_CONFIRMATION, (Serializable) dineOrderConfirmation);
            }
            if (completionDeepLink != null) {
                intent.putExtra(ReservationDetailStackActivity.EXTRA_COMPLETION_DEEP_LINK, completionDeepLink);
            }
            if (processedCards != null) {
                intent.putExtra(ReservationDetailStackActivity.EXTRA_PROCESSED_CARDS, (Serializable) processedCards);
            }
            intent.putExtra("aligator_extra_activity_type", (Serializable) d.STACK);
            return intent;
        }

        private Companion() {
        }
    }

    @JvmStatic
    @NotNull
    public static final Intent createIntent(@NotNull Context context, @NotNull DiningItem diningItem, @Nullable String str, @Nullable DiningItemsOrder diningItemsOrder, @Nullable DineOrderConfirmation dineOrderConfirmation, @Nullable String str2, @Nullable ProcessedCards processedCards) {
        return INSTANCE.createIntent(context, diningItem, str, diningItemsOrder, dineOrderConfirmation, str2, processedCards);
    }

    private final ReservationDetailActivityViewModel getReservationDetailActivityViewModel() {
        return (ReservationDetailActivityViewModel) this.reservationDetailActivityViewModel.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ReservationDetailActivityViewModel reservationDetailActivityViewModel_delegate$lambda$0(ReservationDetailStackActivity reservationDetailStackActivity) {
        return (ReservationDetailActivityViewModel) v1.f(reservationDetailStackActivity, reservationDetailStackActivity.getReservationDetailActivityViewModelFactory()).a(ReservationDetailActivityViewModel.class);
    }

    @NotNull
    public final k<ReservationDetailActivityViewModel> getReservationDetailActivityViewModelFactory() {
        k<ReservationDetailActivityViewModel> kVar = this.reservationDetailActivityViewModelFactory;
        if (kVar != null) {
            return kVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("reservationDetailActivityViewModelFactory");
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected void onActivityResult(int requestCode, int resultCode, @Nullable Intent data) {
        super/*com.disney.wdpro.commons.d*/.onActivityResult(requestCode, resultCode, data);
        getReservationDetailActivityViewModel().onActivityResult(requestCode, resultCode);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.disney.wdpro.dine.mvvm.common.view.DineFoundationActivity
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        DiningItem diningItem;
        DiningItem serializableExtra = getIntent().getSerializableExtra(EXTRA_DINING_ITEM);
        DiningItem diningItem2 = serializableExtra instanceof DiningItem ? serializableExtra : null;
        if (diningItem2 == null) {
            throw new IllegalStateException("DiningItem cannot be null");
        }
        this.diningItem = diningItem2;
        this.diningAsset = getIntent().getStringExtra(EXTRA_DINING_ASSET);
        DiningItemsOrder serializableExtra2 = getIntent().getSerializableExtra(EXTRA_DINING_ITEMS_ORDER);
        this.diningItemsOrder = serializableExtra2 instanceof DiningItemsOrder ? serializableExtra2 : null;
        DineOrderConfirmation serializableExtra3 = getIntent().getSerializableExtra(EXTRA_DINE_ORDER_CONFIRMATION);
        this.dineOrderConfirmation = serializableExtra3 instanceof DineOrderConfirmation ? serializableExtra3 : null;
        String stringExtra = getIntent().getStringExtra(EXTRA_COMPLETION_DEEP_LINK);
        ProcessedCards serializableExtra4 = getIntent().getSerializableExtra(EXTRA_PROCESSED_CARDS);
        this.processedCards = serializableExtra4 instanceof ProcessedCards ? serializableExtra4 : null;
        super.onCreate(savedInstanceState);
        ActivityExtensionsKt.overridePendingTransitionEnterNextAnimation(this);
        if (savedInstanceState == null) {
            if (!Intrinsics.areEqual(RemoteConfigurationKt.getAsBoolean(getRemoteConfiguration(), "enableDineBooking"), Boolean.TRUE) || !getAppVersionUtils().b(RemoteConfigurationKt.getAsString(getRemoteConfiguration(), "minAppVersionForDineBooking"), false)) {
                this.navigator.v(DineDownScreenFragment.INSTANCE.newInstance()).m().navigate();
                return;
            }
            c cVar = this.navigator;
            ReservationDetailFragment.Companion companion = ReservationDetailFragment.INSTANCE;
            DiningItem diningItem3 = this.diningItem;
            if (diningItem3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("diningItem");
                diningItem = null;
            } else {
                diningItem = diningItem3;
            }
            cVar.o(ReservationDetailFragment.Companion.createNavigationEntryForConfirmation$default(companion, diningItem, this.diningAsset, false, this.diningItemsOrder, this.dineOrderConfirmation, stringExtra, this.processedCards, 4, null));
        }
    }

    @Subscribe
    public final void onLoginEvent(@NotNull ProfileManager.LoginDataEvent loginEvent) {
        Intrinsics.checkNotNullParameter(loginEvent, "loginEvent");
        onLoginDataEvent(loginEvent);
    }

    public final void setReservationDetailActivityViewModelFactory(@NotNull k<ReservationDetailActivityViewModel> kVar) {
        Intrinsics.checkNotNullParameter(kVar, "<set-?>");
        this.reservationDetailActivityViewModelFactory = kVar;
    }
}
