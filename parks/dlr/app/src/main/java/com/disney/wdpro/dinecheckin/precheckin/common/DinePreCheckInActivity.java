package com.disney.wdpro.dinecheckin.precheckin.common;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.v1;
import com.disney.wdpro.aligator.IntentNavigationEntry;
import com.disney.wdpro.aligator.c;
import com.disney.wdpro.commons.monitor.ActivityExtKt;
import com.disney.wdpro.commons.monitor.KotlinExtKt;
import com.disney.wdpro.dinecheckin.CheckInConstantsKt;
import com.disney.wdpro.dinecheckin.R;
import com.disney.wdpro.dinecheckin.checkin.BaseCheckInStackActivity;
import com.disney.wdpro.dinecheckin.checkin.BaseCheckInStackActivityKt;
import com.disney.wdpro.dinecheckin.precheckin.common.model.LocationServicesFlowEntryPoint;
import com.disney.wdpro.dinecheckin.precheckin.locationservices.PreCheckInLocationServicesFragment;
import com.disney.wdpro.dinecheckin.precheckin.locationservices.PreCheckInLocationServicesFragmentArgs;
import com.disney.wdpro.dinecheckin.services.checkin.model.CheckInFlowEntryPoint;
import com.disney.wdpro.dinecheckin.services.checkin.model.CheckInServiceConstantsKt;
import com.disney.wdpro.dinecheckin.walkup.NavigatorProvider;
import com.disney.wdpro.fnb.commons.k;
import com.disney.wdpro.service.model.dining.DiningItem;
import com.disney.wdpro.support.anim.d;
import java.io.Serializable;
import java.util.List;
import javax.inject.Inject;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import u8.n0;
import u8.o1;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\r\b\u0007\u0018\u0000 '2\u00020\u00012\u00020\u0002:\u0001'B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0006\u0010\u0004J\u0011\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0016¢\u0006\u0004\b\b\u0010\tJ\u0019\u0010\f\u001a\u00020\u00052\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0014¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000f\u001a\u0004\u0018\u00010\u000e¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u0004\u0018\u00010\u000e¢\u0006\u0004\b\u0011\u0010\u0010J\u000f\u0010\u0013\u001a\u0004\u0018\u00010\u0012¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0015\u001a\u0004\u0018\u00010\u000e¢\u0006\u0004\b\u0015\u0010\u0010J\u000f\u0010\u0016\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0016\u0010\u0004R\u0016\u0010\u0018\u001a\u00020\u00178\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R(\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u001b0\u001a8\u0000@\u0000X\u0081.¢\u0006\u0012\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!R\u001b\u0010&\u001a\u00020\u001b8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010%¨\u0006("}, d2 = {"Lcom/disney/wdpro/dinecheckin/precheckin/common/DinePreCheckInActivity;", "Lcom/disney/wdpro/dinecheckin/checkin/BaseCheckInStackActivity;", "Lcom/disney/wdpro/dinecheckin/walkup/NavigatorProvider;", "<init>", "()V", "", "determineStartingDestination", "Lcom/disney/wdpro/aligator/c;", "getNavigator", "()Lcom/disney/wdpro/aligator/c;", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "", "getReservationId", "()Ljava/lang/String;", "getFacilityId", "Ljava/io/Serializable;", "getEntryPoint", "()Ljava/io/Serializable;", "getVersionForQR", "onBackPressed", "", "isLocationCheckOnly", "Z", "Lcom/disney/wdpro/fnb/commons/k;", "Lcom/disney/wdpro/dinecheckin/precheckin/common/DinePreCheckInActivityViewModel;", "activityViewModelFactory", "Lcom/disney/wdpro/fnb/commons/k;", "getActivityViewModelFactory$dinecheckin_release", "()Lcom/disney/wdpro/fnb/commons/k;", "setActivityViewModelFactory$dinecheckin_release", "(Lcom/disney/wdpro/fnb/commons/k;)V", "activityViewModel$delegate", "Lkotlin/Lazy;", "getActivityViewModel", "()Lcom/disney/wdpro/dinecheckin/precheckin/common/DinePreCheckInActivityViewModel;", "activityViewModel", "Companion", "dinecheckin_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nDinePreCheckInActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DinePreCheckInActivity.kt\ncom/disney/wdpro/dinecheckin/precheckin/common/DinePreCheckInActivity\n+ 2 ViewModelExt.kt\ncom/disney/wdpro/dinecheckin/ext/ViewModelExtKt\n+ 3 ViewModelExt.kt\ncom/disney/wdpro/dinecheckin/ext/ViewModelExtKt$getViewModel$2\n*L\n1#1,148:1\n19#2,3:149\n22#2:153\n19#3:152\n*S KotlinDebug\n*F\n+ 1 DinePreCheckInActivity.kt\ncom/disney/wdpro/dinecheckin/precheckin/common/DinePreCheckInActivity\n*L\n39#1:149,3\n39#1:153\n39#1:152\n*E\n"})
public final class DinePreCheckInActivity extends BaseCheckInStackActivity implements NavigatorProvider {

    @NotNull
    private static final String CHECK_IN_DINING_ITEM_KEY = "CHECK_IN_DINING_ITEM_KEY";

    @NotNull
    private static final String CHECK_IN_ENTRY_POINT = "CHECK_IN_ENTRY_POINT_KEY";

    @NotNull
    private static final String CHECK_IN_FACILITY_ID_KEY = "CHECK_IN_FACILITY_ID_KEY";

    @NotNull
    private static final String CHECK_IN_LOCATION_CHECK_ONLY_FLAG = "CHECK_IN_LOCATION_CHECK_ONLY_FLAG";

    @NotNull
    private static final String CHECK_IN_LOCATION_PERMISSION_HEADER_TITLE_KEY = "CHECK_IN_LOCATION_PERMISSION_HEADER_TITLE_KEY";

    @NotNull
    private static final String CHECK_IN_LOCATION_PERMISSION_SUBTITLE_KEY = "CHECK_IN_LOCATION_PERMISSION_SUBTITLE_KEY";

    @NotNull
    private static final String CHECK_IN_LOCATION_PERMISSION_TITLE_KEY = "CHECK_IN_LOCATION_PERMISSION_TITLE_KEY";

    @NotNull
    private static final String CHECK_IN_RESERVATION_ID_KEY = "CHECK_IN_RESERVATION_ID_KEY";

    @NotNull
    private static final String CHECK_IN_VERSION_KEY = "CHECK_IN_VERSION_KEY";

    /* JADX INFO: renamed from: activityViewModel$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy activityViewModel = KotlinExtKt.lazySingleThread(new Function0() { // from class: com.disney.wdpro.dinecheckin.precheckin.common.b
        public final Object invoke() {
            return DinePreCheckInActivity.activityViewModel_delegate$lambda$0(this.a);
        }
    });

    @Inject
    public k<DinePreCheckInActivityViewModel> activityViewModelFactory;
    private boolean isLocationCheckOnly;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    @Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000e\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J6\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\t2\b\u0010\n\u001a\u0004\u0018\u00010\t2\u0006\u0010\u000b\u001a\u00020\f2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\tJ6\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\t2\b\u0010\n\u001a\u0004\u0018\u00010\t2\u0006\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\tH\u0002J<\u0010\u0010\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\t2\b\u0010\u0014\u001a\u0004\u0018\u00010\t2\b\u0010\u0015\u001a\u0004\u0018\u00010\t2\u0006\u0010\u000b\u001a\u00020\fJ>\u0010\u0016\u001a\u00020\u000f2\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\t2\b\u0010\u0014\u001a\u0004\u0018\u00010\t2\b\u0010\u0015\u001a\u0004\u0018\u00010\t2\u0006\u0010\u000b\u001a\u00020\fH\u0002R\u000e\u0010\u0017\u001a\u00020\tX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\tX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\tX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u001a\u001a\u00020\tX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u001b\u001a\u00020\tX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u001c\u001a\u00020\tX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u001d\u001a\u00020\tX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u001e\u001a\u00020\tX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u001f\u001a\u00020\tX\u0082T¢\u0006\u0002\n\u0000¨\u0006 "}, d2 = {"Lcom/disney/wdpro/dinecheckin/precheckin/common/DinePreCheckInActivity$Companion;", "", "<init>", "()V", "newNavigationEntry", "Lcom/disney/wdpro/aligator/IntentNavigationEntry;", "context", "Landroid/content/Context;", CheckInServiceConstantsKt.BODY_RESERVATION_ID, "", CheckInConstantsKt.DEEP_LINK_PARAMETER_FACILITY_ID, "checkInFlowEntryPoint", "Lcom/disney/wdpro/dinecheckin/services/checkin/model/CheckInFlowEntryPoint;", CheckInConstantsKt.DEEP_LINK_PARAMETER_VERSION, "newIntent", "Landroid/content/Intent;", "newLocationCheckNavigationEntry", "diningItem", "Lcom/disney/wdpro/service/model/dining/DiningItem;", CheckInServiceConstantsKt.PROPERTY_TITLE, "subtitle", "headerTitle", "newLocationIntent", DinePreCheckInActivity.CHECK_IN_RESERVATION_ID_KEY, DinePreCheckInActivity.CHECK_IN_FACILITY_ID_KEY, DinePreCheckInActivity.CHECK_IN_LOCATION_CHECK_ONLY_FLAG, DinePreCheckInActivity.CHECK_IN_DINING_ITEM_KEY, DinePreCheckInActivity.CHECK_IN_LOCATION_PERMISSION_SUBTITLE_KEY, DinePreCheckInActivity.CHECK_IN_LOCATION_PERMISSION_TITLE_KEY, DinePreCheckInActivity.CHECK_IN_LOCATION_PERMISSION_HEADER_TITLE_KEY, DinePreCheckInActivity.CHECK_IN_VERSION_KEY, "CHECK_IN_ENTRY_POINT", "dinecheckin_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private final Intent newIntent(Context context, String reservationId, String facilityId, CheckInFlowEntryPoint checkInFlowEntryPoint, String version) {
            Intent intentPutExtra = new Intent(context, (Class<?>) DinePreCheckInActivity.class).putExtra(DinePreCheckInActivity.CHECK_IN_RESERVATION_ID_KEY, reservationId).putExtra(DinePreCheckInActivity.CHECK_IN_FACILITY_ID_KEY, facilityId).putExtra(DinePreCheckInActivity.CHECK_IN_ENTRY_POINT, checkInFlowEntryPoint).putExtra(DinePreCheckInActivity.CHECK_IN_VERSION_KEY, version);
            Intrinsics.checkNotNullExpressionValue(intentPutExtra, "putExtra(...)");
            return BaseCheckInStackActivityKt.putExtraScreenTypeStack(intentPutExtra);
        }

        private final Intent newLocationIntent(Context context, DiningItem diningItem, String title, String subtitle, String headerTitle, CheckInFlowEntryPoint checkInFlowEntryPoint) {
            Intent intentPutExtra = new Intent(context, (Class<?>) DinePreCheckInActivity.class).putExtra(DinePreCheckInActivity.CHECK_IN_LOCATION_CHECK_ONLY_FLAG, true).putExtra(DinePreCheckInActivity.CHECK_IN_DINING_ITEM_KEY, (Serializable) diningItem).putExtra(DinePreCheckInActivity.CHECK_IN_LOCATION_PERMISSION_TITLE_KEY, title).putExtra(DinePreCheckInActivity.CHECK_IN_LOCATION_PERMISSION_SUBTITLE_KEY, subtitle).putExtra(DinePreCheckInActivity.CHECK_IN_LOCATION_PERMISSION_HEADER_TITLE_KEY, headerTitle).putExtra(DinePreCheckInActivity.CHECK_IN_ENTRY_POINT, checkInFlowEntryPoint);
            Intrinsics.checkNotNullExpressionValue(intentPutExtra, "putExtra(...)");
            return BaseCheckInStackActivityKt.putExtraScreenTypeStack(intentPutExtra);
        }

        public static /* synthetic */ IntentNavigationEntry newNavigationEntry$default(Companion companion, Context context, String str, String str2, CheckInFlowEntryPoint checkInFlowEntryPoint, String str3, int i, Object obj) {
            if ((i & 16) != 0) {
                str3 = "";
            }
            return companion.newNavigationEntry(context, str, str2, checkInFlowEntryPoint, str3);
        }

        @NotNull
        public final IntentNavigationEntry newLocationCheckNavigationEntry(@NotNull Context context, @NotNull DiningItem diningItem, @Nullable String title, @Nullable String subtitle, @Nullable String headerTitle, @NotNull CheckInFlowEntryPoint checkInFlowEntryPoint) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(diningItem, "diningItem");
            Intrinsics.checkNotNullParameter(checkInFlowEntryPoint, "checkInFlowEntryPoint");
            IntentNavigationEntry intentNavigationEntryM = new IntentNavigationEntry.b(newLocationIntent(context, diningItem, title, subtitle, headerTitle, checkInFlowEntryPoint)).withAnimations(new d()).m();
            Intrinsics.checkNotNullExpressionValue(intentNavigationEntryM, "build(...)");
            return intentNavigationEntryM;
        }

        @NotNull
        public final IntentNavigationEntry newNavigationEntry(@NotNull Context context, @Nullable String reservationId, @Nullable String facilityId, @NotNull CheckInFlowEntryPoint checkInFlowEntryPoint, @Nullable String version) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(checkInFlowEntryPoint, "checkInFlowEntryPoint");
            IntentNavigationEntry intentNavigationEntryM = new IntentNavigationEntry.b(newIntent(context, reservationId, facilityId, checkInFlowEntryPoint, version)).withAnimations(new d()).withLoginCheck().m();
            Intrinsics.checkNotNullExpressionValue(intentNavigationEntryM, "build(...)");
            return intentNavigationEntryM;
        }

        private Companion() {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final DinePreCheckInActivityViewModel activityViewModel_delegate$lambda$0(DinePreCheckInActivity dinePreCheckInActivity) {
        return (DinePreCheckInActivityViewModel) v1.f(dinePreCheckInActivity, dinePreCheckInActivity.getActivityViewModelFactory$dinecheckin_release()).a(DinePreCheckInActivityViewModel.class);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void determineStartingDestination() {
        n0 n0VarA = u8.b.a(this, R.id.pre_check_in_nav_host_fragment);
        o1 o1VarB = n0VarA.x().b(R.navigation.pre_check_in_navigation);
        boolean booleanExtra = getIntent().getBooleanExtra(CHECK_IN_LOCATION_CHECK_ONLY_FLAG, false);
        this.isLocationCheckOnly = booleanExtra;
        if (!booleanExtra) {
            o1VarB.S(R.id.dinePreCheckInLoadingFragment);
            n0VarA.d0(o1VarB);
            return;
        }
        DiningItem serializableExtra = getIntent().getSerializableExtra(CHECK_IN_DINING_ITEM_KEY);
        Intrinsics.checkNotNull(serializableExtra, "null cannot be cast to non-null type com.disney.wdpro.service.model.dining.DiningItem");
        DiningItem diningItem = serializableExtra;
        String stringExtra = getIntent().getStringExtra(CHECK_IN_LOCATION_PERMISSION_TITLE_KEY);
        if (stringExtra == null) {
            stringExtra = getCopyProvider().getLocationPermissionDisabledHeader();
        }
        String str = stringExtra;
        String stringExtra2 = getIntent().getStringExtra(CHECK_IN_LOCATION_PERMISSION_SUBTITLE_KEY);
        if (stringExtra2 == null) {
            stringExtra2 = getCopyProvider().getCheckInLocationPermissionDisabledMessage();
        }
        String str2 = stringExtra2;
        String stringExtra3 = getIntent().getStringExtra(CHECK_IN_LOCATION_PERMISSION_HEADER_TITLE_KEY);
        if (stringExtra3 == null) {
            stringExtra3 = getCopyProvider().getLocationPermissionDisabledHeader();
        }
        o1VarB.S(R.id.dinePreCheckInLocationServicesFragment);
        n0VarA.e0(o1VarB, new PreCheckInLocationServicesFragmentArgs.Builder(diningItem, str, str2, stringExtra3, LocationServicesFlowEntryPoint.MOBILE_APP).build().toBundle());
    }

    private final DinePreCheckInActivityViewModel getActivityViewModel() {
        return (DinePreCheckInActivityViewModel) this.activityViewModel.getValue();
    }

    @NotNull
    public final k<DinePreCheckInActivityViewModel> getActivityViewModelFactory$dinecheckin_release() {
        k<DinePreCheckInActivityViewModel> kVar = this.activityViewModelFactory;
        if (kVar != null) {
            return kVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("activityViewModelFactory");
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Nullable
    public final Serializable getEntryPoint() {
        return getIntent().getSerializableExtra(CHECK_IN_ENTRY_POINT);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Nullable
    public final String getFacilityId() {
        return getIntent().getStringExtra(CHECK_IN_FACILITY_ID_KEY);
    }

    @Override // com.disney.wdpro.dinecheckin.walkup.NavigatorProvider
    @Nullable
    public c getNavigator() {
        return ((com.disney.wdpro.commons.d) this).navigator;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Nullable
    public final String getReservationId() {
        return getIntent().getStringExtra(CHECK_IN_RESERVATION_ID_KEY);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Nullable
    public final String getVersionForQR() {
        return getIntent().getStringExtra(CHECK_IN_VERSION_KEY);
    }

    public void onBackPressed() {
        FragmentManager childFragmentManager;
        List listE0;
        if (ActivityExtKt.isBackPressHandled(this)) {
            return;
        }
        Fragment fragment = (Fragment) getSupportFragmentManager().E0().get(0);
        Fragment fragment2 = (fragment == null || (childFragmentManager = fragment.getChildFragmentManager()) == null || (listE0 = childFragmentManager.E0()) == null) ? null : (Fragment) listE0.get(0);
        if (fragment2 != null && (fragment2 instanceof PreCheckInLocationServicesFragment)) {
            getActivityViewModel().onBackPressed();
        }
        super.onBackPressed();
    }

    @Override // com.disney.wdpro.dinecheckin.checkin.BaseCheckInStackActivity
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.pre_check_in_activity_layout);
        determineStartingDestination();
    }

    public final void setActivityViewModelFactory$dinecheckin_release(@NotNull k<DinePreCheckInActivityViewModel> kVar) {
        Intrinsics.checkNotNullParameter(kVar, "<set-?>");
        this.activityViewModelFactory = kVar;
    }
}
