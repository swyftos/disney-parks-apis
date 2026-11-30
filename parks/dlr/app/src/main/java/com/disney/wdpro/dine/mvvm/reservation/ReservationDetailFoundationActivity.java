package com.disney.wdpro.dine.mvvm.reservation;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import androidx.lifecycle.v1;
import com.disney.wdpro.aligator.IntentNavigationEntry;
import com.disney.wdpro.aligator.d;
import com.disney.wdpro.commons.config.RemoteConfigurationKt;
import com.disney.wdpro.dine.mvvm.common.view.DineFoundationActivity;
import com.disney.wdpro.dine.mvvm.common.view.ext.KotlinExtKt;
import com.disney.wdpro.dine.mvvm.dfm.DineDownScreenFragment;
import com.disney.wdpro.dine.mvvm.reservation.detail.ReservationDetailFragment;
import com.disney.wdpro.dine.util.DineConstants;
import com.disney.wdpro.dine.util.DineCrashHelper;
import com.disney.wdpro.fnb.commons.k;
import com.disney.wdpro.profile_ui.manager.ProfileManager;
import com.disney.wdpro.service.model.dining.DiningItem;
import com.disney.wdpro.service.model.itinerary.ItineraryItem;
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
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\r\u0018\u0000 ,2\u00020\u0001:\u0001,B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0014¢\u0006\u0004\b\u0007\u0010\bJ)\u0010\u000e\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\t2\b\u0010\r\u001a\u0004\u0018\u00010\fH\u0014¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0011\u001a\u00020\u00062\u0006\u0010\u0010\u001a\u00020\fH\u0014¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0015\u001a\u00020\u00062\u0006\u0010\u0014\u001a\u00020\u0013H\u0007¢\u0006\u0004\b\u0015\u0010\u0016R\u0018\u0010\u0018\u001a\u0004\u0018\u00010\u00178\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u0018\u0010\u001b\u001a\u0004\u0018\u00010\u001a8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\u0018\u0010\u001d\u001a\u0004\u0018\u00010\u001a8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001d\u0010\u001cR\u0018\u0010\u001e\u001a\u0004\u0018\u00010\u001a8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001e\u0010\u001cR(\u0010!\u001a\b\u0012\u0004\u0012\u00020 0\u001f8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010$\"\u0004\b%\u0010&R\u001b\u0010+\u001a\u00020 8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b'\u0010(\u001a\u0004\b)\u0010*¨\u0006-"}, d2 = {"Lcom/disney/wdpro/dine/mvvm/reservation/ReservationDetailFoundationActivity;", "Lcom/disney/wdpro/dine/mvvm/common/view/DineFoundationActivity;", "<init>", "()V", "Landroid/os/Bundle;", "savedInstanceState", "", "onCreate", "(Landroid/os/Bundle;)V", "", "requestCode", "resultCode", "Landroid/content/Intent;", "data", "onActivityResult", "(IILandroid/content/Intent;)V", "intent", "onNewIntent", "(Landroid/content/Intent;)V", "Lcom/disney/wdpro/profile_ui/manager/ProfileManager$LoginDataEvent;", "loginEvent", "onLoginEvent", "(Lcom/disney/wdpro/profile_ui/manager/ProfileManager$LoginDataEvent;)V", "Lcom/disney/wdpro/service/model/dining/DiningItem;", "diningItem", "Lcom/disney/wdpro/service/model/dining/DiningItem;", "", "diningAsset", "Ljava/lang/String;", DineCrashHelper.DINE_RESERVATION_ITINERARY, DineConstants.DEEP_LINK_COMPLETION_DEEP_LINK, "Lcom/disney/wdpro/fnb/commons/k;", "Lcom/disney/wdpro/dine/mvvm/reservation/ReservationDetailActivityViewModel;", "reservationDetailActivityViewModelFactory", "Lcom/disney/wdpro/fnb/commons/k;", "getReservationDetailActivityViewModelFactory", "()Lcom/disney/wdpro/fnb/commons/k;", "setReservationDetailActivityViewModelFactory", "(Lcom/disney/wdpro/fnb/commons/k;)V", "reservationDetailActivityViewModel$delegate", "Lkotlin/Lazy;", "getReservationDetailActivityViewModel", "()Lcom/disney/wdpro/dine/mvvm/reservation/ReservationDetailActivityViewModel;", "reservationDetailActivityViewModel", "Companion", "dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nReservationDetailFoundationActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ReservationDetailFoundationActivity.kt\ncom/disney/wdpro/dine/mvvm/reservation/ReservationDetailFoundationActivity\n+ 2 ViewModelExt.kt\ncom/disney/wdpro/dinecheckin/ext/ViewModelExtKt\n+ 3 ViewModelExt.kt\ncom/disney/wdpro/dinecheckin/ext/ViewModelExtKt$getViewModel$2\n*L\n1#1,134:1\n19#2,3:135\n22#2:139\n19#3:138\n*S KotlinDebug\n*F\n+ 1 ReservationDetailFoundationActivity.kt\ncom/disney/wdpro/dine/mvvm/reservation/ReservationDetailFoundationActivity\n*L\n39#1:135,3\n39#1:139\n39#1:138\n*E\n"})
public final class ReservationDetailFoundationActivity extends DineFoundationActivity {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    private static final String EXTRA_COMPLETION_DEEP_LINK = "EXTRA_COMPLETION_DEEP_LINK";

    @NotNull
    private static final String EXTRA_DINING_ASSET = "EXTRA_DINING_ASSET";

    @NotNull
    private static final String EXTRA_DINING_ITEM = "EXTRA_DINING_ITEM";

    @NotNull
    private static final String EXTRA_ITINERARY_ID = "EXTRA_ITINERARY_ID";

    @Nullable
    private String completionDeepLink;

    @Nullable
    private String diningAsset;

    @Nullable
    private DiningItem diningItem;

    @Nullable
    private String itineraryId;

    /* JADX INFO: renamed from: reservationDetailActivityViewModel$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy reservationDetailActivityViewModel = KotlinExtKt.lazySingleThread(new Function0() { // from class: com.disney.wdpro.dine.mvvm.reservation.a
        public final Object invoke() {
            return ReservationDetailFoundationActivity.reservationDetailActivityViewModel_delegate$lambda$0(this.a);
        }
    });

    @Inject
    public k<ReservationDetailActivityViewModel> reservationDetailActivityViewModelFactory;

    @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000eH\u0007J\u0018\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000eH\u0007J$\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\u0011\u001a\u00020\u00052\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0005H\u0007J\u001a\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u000b\u001a\u00020\f2\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014H\u0007J$\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\u0011\u001a\u00020\u00052\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0005H\u0007R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0015"}, d2 = {"Lcom/disney/wdpro/dine/mvvm/reservation/ReservationDetailFoundationActivity$Companion;", "", "<init>", "()V", ReservationDetailFoundationActivity.EXTRA_DINING_ITEM, "", ReservationDetailFoundationActivity.EXTRA_DINING_ASSET, ReservationDetailFoundationActivity.EXTRA_ITINERARY_ID, ReservationDetailFoundationActivity.EXTRA_COMPLETION_DEEP_LINK, "newNavigationEntry", "Lcom/disney/wdpro/aligator/IntentNavigationEntry;", "context", "Landroid/content/Context;", "diningItem", "Lcom/disney/wdpro/service/model/dining/DiningItem;", "createIntent", "Landroid/content/Intent;", DineCrashHelper.DINE_RESERVATION_ITINERARY, DineConstants.DEEP_LINK_COMPLETION_DEEP_LINK, "itineraryItem", "Lcom/disney/wdpro/service/model/itinerary/ItineraryItem;", "dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static /* synthetic */ Intent createIntent$default(Companion companion, Context context, String str, String str2, int i, Object obj) {
            if ((i & 4) != 0) {
                str2 = null;
            }
            return companion.createIntent(context, str, str2);
        }

        public static /* synthetic */ IntentNavigationEntry newNavigationEntry$default(Companion companion, Context context, String str, String str2, int i, Object obj) {
            if ((i & 4) != 0) {
                str2 = null;
            }
            return companion.newNavigationEntry(context, str, str2);
        }

        @JvmStatic
        @NotNull
        public final Intent createIntent(@NotNull Context context, @NotNull DiningItem diningItem) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(diningItem, "diningItem");
            Intent intent = new Intent(context, (Class<?>) ReservationDetailFoundationActivity.class);
            intent.putExtra(ReservationDetailFoundationActivity.EXTRA_DINING_ITEM, (Serializable) diningItem);
            intent.putExtra(ReservationDetailFoundationActivity.EXTRA_DINING_ASSET, diningItem.getDiningAsset());
            intent.putExtra("aligator_extra_activity_type", (Serializable) d.FOUNDATION);
            return intent;
        }

        @JvmStatic
        @NotNull
        public final IntentNavigationEntry newNavigationEntry(@NotNull Context context, @NotNull DiningItem diningItem) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(diningItem, "diningItem");
            IntentNavigationEntry intentNavigationEntryM = new IntentNavigationEntry.b(createIntent(context, diningItem)).withAnimations(new com.disney.wdpro.support.anim.d()).w(d.FOUNDATION).m();
            Intrinsics.checkNotNullExpressionValue(intentNavigationEntryM, "build(...)");
            return intentNavigationEntryM;
        }

        private Companion() {
        }

        @JvmStatic
        @NotNull
        public final Intent createIntent(@NotNull Context context, @Nullable ItineraryItem itineraryItem) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intent intent = new Intent(context, (Class<?>) ReservationDetailFoundationActivity.class);
            if (itineraryItem != null) {
                intent.putExtra(ReservationDetailFoundationActivity.EXTRA_ITINERARY_ID, itineraryItem.getId());
                intent.putExtra("aligator_extra_activity_type", (Serializable) d.FOUNDATION);
            }
            return intent;
        }

        @JvmStatic
        @NotNull
        public final IntentNavigationEntry newNavigationEntry(@NotNull Context context, @NotNull String itineraryId, @Nullable String completionDeepLink) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(itineraryId, DineCrashHelper.DINE_RESERVATION_ITINERARY);
            IntentNavigationEntry intentNavigationEntryM = new IntentNavigationEntry.b(createIntent(context, itineraryId, completionDeepLink)).withAnimations(new com.disney.wdpro.support.anim.d()).w(d.FOUNDATION).m();
            Intrinsics.checkNotNullExpressionValue(intentNavigationEntryM, "build(...)");
            return intentNavigationEntryM;
        }

        @JvmStatic
        @NotNull
        public final Intent createIntent(@NotNull Context context, @NotNull String itineraryId, @Nullable String completionDeepLink) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(itineraryId, DineCrashHelper.DINE_RESERVATION_ITINERARY);
            Intent intent = new Intent(context, (Class<?>) ReservationDetailFoundationActivity.class);
            intent.putExtra(ReservationDetailFoundationActivity.EXTRA_ITINERARY_ID, itineraryId);
            intent.putExtra("aligator_extra_activity_type", (Serializable) d.FOUNDATION);
            intent.putExtra(ReservationDetailFoundationActivity.EXTRA_COMPLETION_DEEP_LINK, completionDeepLink);
            return intent;
        }
    }

    @JvmStatic
    @NotNull
    public static final Intent createIntent(@NotNull Context context, @NotNull DiningItem diningItem) {
        return INSTANCE.createIntent(context, diningItem);
    }

    private final ReservationDetailActivityViewModel getReservationDetailActivityViewModel() {
        return (ReservationDetailActivityViewModel) this.reservationDetailActivityViewModel.getValue();
    }

    @JvmStatic
    @NotNull
    public static final IntentNavigationEntry newNavigationEntry(@NotNull Context context, @NotNull DiningItem diningItem) {
        return INSTANCE.newNavigationEntry(context, diningItem);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ReservationDetailActivityViewModel reservationDetailActivityViewModel_delegate$lambda$0(ReservationDetailFoundationActivity reservationDetailFoundationActivity) {
        return (ReservationDetailActivityViewModel) v1.f(reservationDetailFoundationActivity, reservationDetailFoundationActivity.getReservationDetailActivityViewModelFactory()).a(ReservationDetailActivityViewModel.class);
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
        DiningItem serializableExtra = getIntent().getSerializableExtra(EXTRA_DINING_ITEM);
        this.diningItem = serializableExtra instanceof DiningItem ? serializableExtra : null;
        this.diningAsset = getIntent().getStringExtra(EXTRA_DINING_ASSET);
        this.itineraryId = getIntent().getStringExtra(EXTRA_ITINERARY_ID);
        this.completionDeepLink = getIntent().getStringExtra(EXTRA_COMPLETION_DEEP_LINK);
        super.onCreate(savedInstanceState);
        if (savedInstanceState == null) {
            if (!Intrinsics.areEqual(RemoteConfigurationKt.getAsBoolean(getRemoteConfiguration(), "enableDineBooking"), Boolean.TRUE) || !getAppVersionUtils().b(RemoteConfigurationKt.getAsString(getRemoteConfiguration(), "minAppVersionForDineBooking"), false)) {
                this.navigator.v(DineDownScreenFragment.INSTANCE.newInstance()).m().navigate();
                return;
            }
            DiningItem diningItem = this.diningItem;
            if (diningItem != null) {
                this.navigator.o(ReservationDetailFragment.Companion.createNavigationEntry$default(ReservationDetailFragment.INSTANCE, diningItem, this.diningAsset, false, this.completionDeepLink, 4, null));
                return;
            }
            String str = this.itineraryId;
            if (str == null) {
                throw new IllegalStateException("DiningItem or itineraryId can't be null. Make sure you call createIntentToReservationDetail(Context, DiningItem)");
            }
            this.navigator.o(ReservationDetailFragment.Companion.createNavigationEntry$default(ReservationDetailFragment.INSTANCE, str, false, this.completionDeepLink, 2, (Object) null));
        }
    }

    @Subscribe
    public final void onLoginEvent(@NotNull ProfileManager.LoginDataEvent loginEvent) {
        Intrinsics.checkNotNullParameter(loginEvent, "loginEvent");
        onLoginDataEvent(loginEvent);
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected void onNewIntent(@NotNull Intent intent) {
        Intrinsics.checkNotNullParameter(intent, "intent");
        super/*com.disney.wdpro.commons.d*/.onNewIntent(intent);
        setIntent(intent);
        DiningItem diningItem = this.diningItem;
        if (diningItem != null) {
            this.navigator.o(ReservationDetailFragment.INSTANCE.createNavigationEntry(diningItem, this.diningAsset, true, this.completionDeepLink));
            return;
        }
        String str = this.itineraryId;
        if (str == null) {
            throw new IllegalStateException("DiningItem or itineraryId can't be null. Make sure you call createIntentToReservationDetail(Context, DiningItem)");
        }
        this.navigator.o(ReservationDetailFragment.INSTANCE.createNavigationEntry(str, true, this.completionDeepLink));
    }

    public final void setReservationDetailActivityViewModelFactory(@NotNull k<ReservationDetailActivityViewModel> kVar) {
        Intrinsics.checkNotNullParameter(kVar, "<set-?>");
        this.reservationDetailActivityViewModelFactory = kVar;
    }

    @JvmStatic
    @NotNull
    public static final Intent createIntent(@NotNull Context context, @Nullable ItineraryItem itineraryItem) {
        return INSTANCE.createIntent(context, itineraryItem);
    }

    @JvmStatic
    @NotNull
    public static final IntentNavigationEntry newNavigationEntry(@NotNull Context context, @NotNull String str, @Nullable String str2) {
        return INSTANCE.newNavigationEntry(context, str, str2);
    }

    @JvmStatic
    @NotNull
    public static final Intent createIntent(@NotNull Context context, @NotNull String str, @Nullable String str2) {
        return INSTANCE.createIntent(context, str, str2);
    }
}
