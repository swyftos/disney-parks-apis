package com.disney.wdpro.dine.mvvm.modify.confirm.di;

import androidx.lifecycle.v1;
import com.disney.wdpro.commons.adapter.c;
import com.disney.wdpro.dine.mvvm.booking.confirm.review.adapter.GuestPoliciesDA;
import com.disney.wdpro.dine.mvvm.booking.confirm.review.adapter.PaymentInfoAccessibilityDA;
import com.disney.wdpro.dine.mvvm.booking.confirm.review.adapter.PaymentInfoDA;
import com.disney.wdpro.dine.mvvm.booking.confirm.review.adapter.ReviewConflictItemDA;
import com.disney.wdpro.dine.mvvm.common.adapter.FacilityDetailsDA;
import com.disney.wdpro.dine.mvvm.common.adapter.WiredDelegateAdapter;
import com.disney.wdpro.dine.mvvm.common.adapter.addons.AddOnSummaryFooterAccessibilityViewBinder;
import com.disney.wdpro.dine.mvvm.common.adapter.addons.AddOnSummaryFooterViewBinder;
import com.disney.wdpro.dine.mvvm.common.adapter.addons.AddOnSummaryHeaderAccessibilityDA;
import com.disney.wdpro.dine.mvvm.common.adapter.addons.AddOnSummaryHeaderDA;
import com.disney.wdpro.dine.mvvm.common.adapter.addons.AddOnSummaryProductAccessibilityDA;
import com.disney.wdpro.dine.mvvm.common.adapter.addons.AddOnSummaryProductDA;
import com.disney.wdpro.dine.mvvm.common.adapter.addons.AddOnSummaryProductHeaderAccessibilityDA;
import com.disney.wdpro.dine.mvvm.common.adapter.addons.AddOnSummaryProductHeaderDA;
import com.disney.wdpro.dine.mvvm.common.adapter.addons.AddOnSummaryProductQuantityDA;
import com.disney.wdpro.dine.mvvm.common.adapter.reservation.FacilityDetailsAccessibilityDA;
import com.disney.wdpro.dine.mvvm.common.adapter.reservation.ReservationDateAccessibilityDA;
import com.disney.wdpro.dine.mvvm.common.adapter.reservation.ReservationDateDA;
import com.disney.wdpro.dine.mvvm.common.adapter.reservation.ReservationInfoDA;
import com.disney.wdpro.dine.mvvm.common.binder.ReservationContactElementViewBinder;
import com.disney.wdpro.dine.mvvm.modify.confirm.ModifyConfirmFragment;
import com.disney.wdpro.dine.mvvm.modify.confirm.ModifyConfirmViewModel;
import com.disney.wdpro.dine.mvvm.modify.confirm.adapter.ModifyConfirmAdapter;
import com.disney.wdpro.fnb.commons.k;
import com.disney.wdpro.support.recyclerview.a;
import java.util.Map;
import javax.inject.Named;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
@Metadata(d1 = {"\u0000ª\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u0000 A2\u00020\u0001:\u0001AB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J2\u0010\n\u001a\u00020\t2!\b\u0001\u0010\b\u001a\u001b\u0012\u0004\u0012\u00020\u0005\u0012\u0011\u0012\u000f\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u0006¢\u0006\u0002\b\u00070\u0004H\u0007¢\u0006\u0004\b\n\u0010\u000bJ'\u0010\u0010\u001a\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u00062\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000eH\u0007¢\u0006\u0004\b\u0010\u0010\u0011J'\u0010\u0014\u001a\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u00062\u0006\u0010\r\u001a\u00020\u00122\u0006\u0010\u000f\u001a\u00020\u0013H\u0007¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0016\u001a\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u0006H\u0007¢\u0006\u0004\b\u0016\u0010\u0017J+\u0010\u001b\u001a\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u00062\u0012\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u0019\u0012\u0004\u0012\u00020\u001a0\u0018H\u0007¢\u0006\u0004\b\u001b\u0010\u001cJ'\u0010 \u001a\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u00062\u0006\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u000f\u001a\u00020\u001fH\u0007¢\u0006\u0004\b \u0010!J\u001f\u0010$\u001a\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u00062\u0006\u0010#\u001a\u00020\"H\u0007¢\u0006\u0004\b$\u0010%J\u0017\u0010&\u001a\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u0006H\u0007¢\u0006\u0004\b&\u0010\u0017J'\u0010+\u001a\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u00062\u0006\u0010(\u001a\u00020'2\u0006\u0010*\u001a\u00020)H\u0007¢\u0006\u0004\b+\u0010,J'\u00100\u001a\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u00062\u0006\u0010.\u001a\u00020-2\u0006\u0010*\u001a\u00020/H\u0007¢\u0006\u0004\b0\u00101J'\u00105\u001a\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u00062\u0006\u00103\u001a\u0002022\u0006\u0010*\u001a\u000204H\u0007¢\u0006\u0004\b5\u00106J\u001f\u00109\u001a\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u00062\u0006\u00108\u001a\u000207H\u0007¢\u0006\u0004\b9\u0010:J3\u0010?\u001a\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u00062\u0012\u0010=\u001a\u000e\u0012\u0004\u0012\u00020;\u0012\u0004\u0012\u00020<0\u00182\u0006\u0010*\u001a\u00020>H\u0007¢\u0006\u0004\b?\u0010@¨\u0006B"}, d2 = {"Lcom/disney/wdpro/dine/mvvm/modify/confirm/di/ModifyConfirmModule;", "", "<init>", "()V", "", "", "Lcom/disney/wdpro/commons/adapter/c;", "Lkotlin/jvm/JvmSuppressWildcards;", "map", "Lcom/disney/wdpro/dine/mvvm/modify/confirm/adapter/ModifyConfirmAdapter;", "provideDineConfirmAdapter", "(Ljava/util/Map;)Lcom/disney/wdpro/dine/mvvm/modify/confirm/adapter/ModifyConfirmAdapter;", "Lcom/disney/wdpro/dine/mvvm/common/adapter/reservation/ReservationDateDA;", "delegateAdapter", "Lcom/disney/wdpro/dine/mvvm/common/adapter/reservation/ReservationDateAccessibilityDA;", "accessibilityDelegateAdapter", "provideDineDateDA", "(Lcom/disney/wdpro/dine/mvvm/common/adapter/reservation/ReservationDateDA;Lcom/disney/wdpro/dine/mvvm/common/adapter/reservation/ReservationDateAccessibilityDA;)Lcom/disney/wdpro/commons/adapter/c;", "Lcom/disney/wdpro/dine/mvvm/common/adapter/FacilityDetailsDA;", "Lcom/disney/wdpro/dine/mvvm/common/adapter/reservation/FacilityDetailsAccessibilityDA;", "provideFacilityDetailsDA", "(Lcom/disney/wdpro/dine/mvvm/common/adapter/FacilityDetailsDA;Lcom/disney/wdpro/dine/mvvm/common/adapter/reservation/FacilityDetailsAccessibilityDA;)Lcom/disney/wdpro/commons/adapter/c;", "provideDineReservationDetailsDA", "()Lcom/disney/wdpro/commons/adapter/c;", "Lcom/disney/wdpro/dine/mvvm/common/adapter/WiredDelegateAdapter;", "Lcom/disney/wdpro/dine/mvvm/common/binder/ReservationContactElementViewBinder;", "Lcom/disney/wdpro/dine/mvvm/common/binder/ReservationContactElementViewBinder$Model;", "provideReservationContactElementViewBinder", "(Lcom/disney/wdpro/dine/mvvm/common/adapter/WiredDelegateAdapter;)Lcom/disney/wdpro/commons/adapter/c;", "Lcom/disney/wdpro/dine/mvvm/booking/confirm/review/adapter/PaymentInfoDA;", "paymentInfoDA", "Lcom/disney/wdpro/dine/mvvm/booking/confirm/review/adapter/PaymentInfoAccessibilityDA;", "providePaymentInfoDA", "(Lcom/disney/wdpro/dine/mvvm/booking/confirm/review/adapter/PaymentInfoDA;Lcom/disney/wdpro/dine/mvvm/booking/confirm/review/adapter/PaymentInfoAccessibilityDA;)Lcom/disney/wdpro/commons/adapter/c;", "Lcom/disney/wdpro/dine/mvvm/booking/confirm/review/adapter/GuestPoliciesDA;", "guestPoliciesDA", "provideGuestPoliciesDA", "(Lcom/disney/wdpro/dine/mvvm/booking/confirm/review/adapter/GuestPoliciesDA;)Lcom/disney/wdpro/commons/adapter/c;", "provideConflictItemDA", "Lcom/disney/wdpro/dine/mvvm/common/adapter/addons/AddOnSummaryHeaderDA;", "addOnSummaryHeaderDA", "Lcom/disney/wdpro/dine/mvvm/common/adapter/addons/AddOnSummaryHeaderAccessibilityDA;", "accessibilityDA", "provideAddOnSummaryHeaderDA", "(Lcom/disney/wdpro/dine/mvvm/common/adapter/addons/AddOnSummaryHeaderDA;Lcom/disney/wdpro/dine/mvvm/common/adapter/addons/AddOnSummaryHeaderAccessibilityDA;)Lcom/disney/wdpro/commons/adapter/c;", "Lcom/disney/wdpro/dine/mvvm/common/adapter/addons/AddOnSummaryProductHeaderDA;", "addOnSummaryProductHeaderDA", "Lcom/disney/wdpro/dine/mvvm/common/adapter/addons/AddOnSummaryProductHeaderAccessibilityDA;", "provideAddOnSummaryItemHeaderDA", "(Lcom/disney/wdpro/dine/mvvm/common/adapter/addons/AddOnSummaryProductHeaderDA;Lcom/disney/wdpro/dine/mvvm/common/adapter/addons/AddOnSummaryProductHeaderAccessibilityDA;)Lcom/disney/wdpro/commons/adapter/c;", "Lcom/disney/wdpro/dine/mvvm/common/adapter/addons/AddOnSummaryProductDA;", "addOnSummaryProductDA", "Lcom/disney/wdpro/dine/mvvm/common/adapter/addons/AddOnSummaryProductAccessibilityDA;", "provideAddOnSummaryItemDA", "(Lcom/disney/wdpro/dine/mvvm/common/adapter/addons/AddOnSummaryProductDA;Lcom/disney/wdpro/dine/mvvm/common/adapter/addons/AddOnSummaryProductAccessibilityDA;)Lcom/disney/wdpro/commons/adapter/c;", "Lcom/disney/wdpro/dine/mvvm/common/adapter/addons/AddOnSummaryProductQuantityDA;", "addOnSummaryProductQuantityDA", "provideAddOnSummaryQuantityDA", "(Lcom/disney/wdpro/dine/mvvm/common/adapter/addons/AddOnSummaryProductQuantityDA;)Lcom/disney/wdpro/commons/adapter/c;", "Lcom/disney/wdpro/dine/mvvm/common/adapter/addons/AddOnSummaryFooterViewBinder;", "Lcom/disney/wdpro/dine/mvvm/common/adapter/addons/AddOnSummaryFooterViewBinder$Model;", "addOnSummaryFooterViewBinder", "Lcom/disney/wdpro/dine/mvvm/common/adapter/addons/AddOnSummaryFooterAccessibilityViewBinder;", "provideAddOnSummaryFooterViewBinder", "(Lcom/disney/wdpro/dine/mvvm/common/adapter/WiredDelegateAdapter;Lcom/disney/wdpro/dine/mvvm/common/adapter/addons/AddOnSummaryFooterAccessibilityViewBinder;)Lcom/disney/wdpro/commons/adapter/c;", "Companion", "dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class ModifyConfirmModule {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    private static final String DELEGATE_ADAPTER_MAP = "ModifyConfirmAdapterMap";

    @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J%\u0010\n\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u00042\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0007¢\u0006\u0004\b\n\u0010\u000bJ%\u0010\r\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\u00042\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0007¢\u0006\u0004\b\r\u0010\u000eR\u0014\u0010\u0010\u001a\u00020\u000f8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, d2 = {"Lcom/disney/wdpro/dine/mvvm/modify/confirm/di/ModifyConfirmModule$Companion;", "", "<init>", "()V", "Lcom/disney/wdpro/dine/mvvm/modify/confirm/ModifyConfirmFragment;", "fragment", "Lcom/disney/wdpro/fnb/commons/k;", "Lcom/disney/wdpro/dine/mvvm/modify/confirm/ModifyConfirmViewModel;", "factory", "Lcom/disney/wdpro/dine/mvvm/booking/confirm/review/adapter/PaymentInfoDA$ActionsListener;", "providePaymentInfoDAActions", "(Lcom/disney/wdpro/dine/mvvm/modify/confirm/ModifyConfirmFragment;Lcom/disney/wdpro/fnb/commons/k;)Lcom/disney/wdpro/dine/mvvm/booking/confirm/review/adapter/PaymentInfoDA$ActionsListener;", "Lcom/disney/wdpro/dine/mvvm/booking/confirm/review/adapter/GuestPoliciesDA$ActionsListener;", "provideGuestPoliciesDAActions", "(Lcom/disney/wdpro/dine/mvvm/modify/confirm/ModifyConfirmFragment;Lcom/disney/wdpro/fnb/commons/k;)Lcom/disney/wdpro/dine/mvvm/booking/confirm/review/adapter/GuestPoliciesDA$ActionsListener;", "", "DELEGATE_ADAPTER_MAP", "Ljava/lang/String;", "dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nModifyConfirmModule.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ModifyConfirmModule.kt\ncom/disney/wdpro/dine/mvvm/modify/confirm/di/ModifyConfirmModule$Companion\n+ 2 ViewModelExt.kt\ncom/disney/wdpro/dinecheckin/ext/ViewModelExtKt\n+ 3 ViewModelExt.kt\ncom/disney/wdpro/dinecheckin/ext/ViewModelExtKt$getViewModel$1\n*L\n1#1,160:1\n13#2,3:161\n16#2:165\n13#2,3:166\n16#2:170\n13#3:164\n13#3:169\n*S KotlinDebug\n*F\n+ 1 ModifyConfirmModule.kt\ncom/disney/wdpro/dine/mvvm/modify/confirm/di/ModifyConfirmModule$Companion\n*L\n44#1:161,3\n44#1:165\n49#1:166,3\n49#1:170\n44#1:164\n49#1:169\n*E\n"})
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final GuestPoliciesDA.ActionsListener provideGuestPoliciesDAActions(@NotNull ModifyConfirmFragment fragment, @NotNull k<ModifyConfirmViewModel> factory) {
            Intrinsics.checkNotNullParameter(fragment, "fragment");
            Intrinsics.checkNotNullParameter(factory, "factory");
            return v1.d(fragment, factory).a(ModifyConfirmViewModel.class);
        }

        @NotNull
        public final PaymentInfoDA.ActionsListener providePaymentInfoDAActions(@NotNull ModifyConfirmFragment fragment, @NotNull k<ModifyConfirmViewModel> factory) {
            Intrinsics.checkNotNullParameter(fragment, "fragment");
            Intrinsics.checkNotNullParameter(factory, "factory");
            return v1.d(fragment, factory).a(ModifyConfirmViewModel.class);
        }

        private Companion() {
        }
    }

    @Named(DELEGATE_ADAPTER_MAP)
    @NotNull
    public final c<?, ?> provideAddOnSummaryFooterViewBinder(@NotNull WiredDelegateAdapter<AddOnSummaryFooterViewBinder, AddOnSummaryFooterViewBinder.Model> addOnSummaryFooterViewBinder, @NotNull AddOnSummaryFooterAccessibilityViewBinder accessibilityDA) {
        Intrinsics.checkNotNullParameter(addOnSummaryFooterViewBinder, "addOnSummaryFooterViewBinder");
        Intrinsics.checkNotNullParameter(accessibilityDA, "accessibilityDA");
        return new a(addOnSummaryFooterViewBinder, accessibilityDA);
    }

    @Named(DELEGATE_ADAPTER_MAP)
    @NotNull
    public final c<?, ?> provideAddOnSummaryHeaderDA(@NotNull AddOnSummaryHeaderDA addOnSummaryHeaderDA, @NotNull AddOnSummaryHeaderAccessibilityDA accessibilityDA) {
        Intrinsics.checkNotNullParameter(addOnSummaryHeaderDA, "addOnSummaryHeaderDA");
        Intrinsics.checkNotNullParameter(accessibilityDA, "accessibilityDA");
        return new a(addOnSummaryHeaderDA, accessibilityDA);
    }

    @Named(DELEGATE_ADAPTER_MAP)
    @NotNull
    public final c<?, ?> provideAddOnSummaryItemDA(@NotNull AddOnSummaryProductDA addOnSummaryProductDA, @NotNull AddOnSummaryProductAccessibilityDA accessibilityDA) {
        Intrinsics.checkNotNullParameter(addOnSummaryProductDA, "addOnSummaryProductDA");
        Intrinsics.checkNotNullParameter(accessibilityDA, "accessibilityDA");
        return new a(addOnSummaryProductDA, accessibilityDA);
    }

    @Named(DELEGATE_ADAPTER_MAP)
    @NotNull
    public final c<?, ?> provideAddOnSummaryItemHeaderDA(@NotNull AddOnSummaryProductHeaderDA addOnSummaryProductHeaderDA, @NotNull AddOnSummaryProductHeaderAccessibilityDA accessibilityDA) {
        Intrinsics.checkNotNullParameter(addOnSummaryProductHeaderDA, "addOnSummaryProductHeaderDA");
        Intrinsics.checkNotNullParameter(accessibilityDA, "accessibilityDA");
        return new a(addOnSummaryProductHeaderDA, accessibilityDA);
    }

    @Named(DELEGATE_ADAPTER_MAP)
    @NotNull
    public final c<?, ?> provideAddOnSummaryQuantityDA(@NotNull AddOnSummaryProductQuantityDA addOnSummaryProductQuantityDA) {
        Intrinsics.checkNotNullParameter(addOnSummaryProductQuantityDA, "addOnSummaryProductQuantityDA");
        return addOnSummaryProductQuantityDA;
    }

    @Named(DELEGATE_ADAPTER_MAP)
    @NotNull
    public final c<?, ?> provideConflictItemDA() {
        return new ReviewConflictItemDA();
    }

    @NotNull
    public final ModifyConfirmAdapter provideDineConfirmAdapter(@Named(DELEGATE_ADAPTER_MAP) @NotNull Map<Integer, c<?, ?>> map) {
        Intrinsics.checkNotNullParameter(map, "map");
        return new ModifyConfirmAdapter(map);
    }

    @Named(DELEGATE_ADAPTER_MAP)
    @NotNull
    public final c<?, ?> provideDineDateDA(@NotNull ReservationDateDA delegateAdapter, @NotNull ReservationDateAccessibilityDA accessibilityDelegateAdapter) {
        Intrinsics.checkNotNullParameter(delegateAdapter, "delegateAdapter");
        Intrinsics.checkNotNullParameter(accessibilityDelegateAdapter, "accessibilityDelegateAdapter");
        return new a(delegateAdapter, accessibilityDelegateAdapter);
    }

    @Named(DELEGATE_ADAPTER_MAP)
    @NotNull
    public final c<?, ?> provideDineReservationDetailsDA() {
        return new ReservationInfoDA();
    }

    @Named(DELEGATE_ADAPTER_MAP)
    @NotNull
    public final c<?, ?> provideFacilityDetailsDA(@NotNull FacilityDetailsDA delegateAdapter, @NotNull FacilityDetailsAccessibilityDA accessibilityDelegateAdapter) {
        Intrinsics.checkNotNullParameter(delegateAdapter, "delegateAdapter");
        Intrinsics.checkNotNullParameter(accessibilityDelegateAdapter, "accessibilityDelegateAdapter");
        return new a(delegateAdapter, accessibilityDelegateAdapter);
    }

    @Named(DELEGATE_ADAPTER_MAP)
    @NotNull
    public final c<?, ?> provideGuestPoliciesDA(@NotNull GuestPoliciesDA guestPoliciesDA) {
        Intrinsics.checkNotNullParameter(guestPoliciesDA, "guestPoliciesDA");
        return guestPoliciesDA;
    }

    @Named(DELEGATE_ADAPTER_MAP)
    @NotNull
    public final c<?, ?> providePaymentInfoDA(@NotNull PaymentInfoDA paymentInfoDA, @NotNull PaymentInfoAccessibilityDA accessibilityDelegateAdapter) {
        Intrinsics.checkNotNullParameter(paymentInfoDA, "paymentInfoDA");
        Intrinsics.checkNotNullParameter(accessibilityDelegateAdapter, "accessibilityDelegateAdapter");
        return new a(paymentInfoDA, accessibilityDelegateAdapter);
    }

    @Named(DELEGATE_ADAPTER_MAP)
    @NotNull
    public final c<?, ?> provideReservationContactElementViewBinder(@NotNull WiredDelegateAdapter<ReservationContactElementViewBinder, ReservationContactElementViewBinder.Model> delegateAdapter) {
        Intrinsics.checkNotNullParameter(delegateAdapter, "delegateAdapter");
        return delegateAdapter;
    }
}
