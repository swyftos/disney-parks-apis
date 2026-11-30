package com.disney.wdpro.dine.mvvm.reservation.di;

import androidx.lifecycle.v1;
import com.disney.wdpro.dine.mvvm.common.navigation.NavigatorProvider;
import com.disney.wdpro.dine.mvvm.reservation.ReservationDetailFoundationActivity;
import com.disney.wdpro.dinecheckin.dine.header.HeaderActions;
import com.disney.wdpro.dinecheckin.dine.header.HeaderViewModel;
import com.disney.wdpro.fnb.commons.k;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\b\u0007\u0018\u0000 \u00042\u00020\u0001:\u0001\u0004B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, d2 = {"Lcom/disney/wdpro/dine/mvvm/reservation/di/ReservationDetailFoundationActivityModule;", "", "<init>", "()V", "Companion", "dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class ReservationDetailFoundationActivityModule {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\bJ%\u0010\r\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\u00042\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\tH\u0007¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, d2 = {"Lcom/disney/wdpro/dine/mvvm/reservation/di/ReservationDetailFoundationActivityModule$Companion;", "", "<init>", "()V", "Lcom/disney/wdpro/dine/mvvm/reservation/ReservationDetailFoundationActivity;", "activity", "Lcom/disney/wdpro/dine/mvvm/common/navigation/NavigatorProvider;", "provideNavigatorProvider", "(Lcom/disney/wdpro/dine/mvvm/reservation/ReservationDetailFoundationActivity;)Lcom/disney/wdpro/dine/mvvm/common/navigation/NavigatorProvider;", "Lcom/disney/wdpro/fnb/commons/k;", "Lcom/disney/wdpro/dinecheckin/dine/header/HeaderViewModel;", "factory", "Lcom/disney/wdpro/dinecheckin/dine/header/HeaderActions;", "provideHeaderActions", "(Lcom/disney/wdpro/dine/mvvm/reservation/ReservationDetailFoundationActivity;Lcom/disney/wdpro/fnb/commons/k;)Lcom/disney/wdpro/dinecheckin/dine/header/HeaderActions;", "dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nReservationDetailFoundationActivityModule.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ReservationDetailFoundationActivityModule.kt\ncom/disney/wdpro/dine/mvvm/reservation/di/ReservationDetailFoundationActivityModule$Companion\n+ 2 ViewModelExt.kt\ncom/disney/wdpro/dinecheckin/ext/ViewModelExtKt\n+ 3 ViewModelExt.kt\ncom/disney/wdpro/dinecheckin/ext/ViewModelExtKt$getViewModel$2\n*L\n1#1,36:1\n19#2,3:37\n22#2:41\n19#3:40\n*S KotlinDebug\n*F\n+ 1 ReservationDetailFoundationActivityModule.kt\ncom/disney/wdpro/dine/mvvm/reservation/di/ReservationDetailFoundationActivityModule$Companion\n*L\n34#1:37,3\n34#1:41\n34#1:40\n*E\n"})
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final HeaderActions provideHeaderActions(@NotNull ReservationDetailFoundationActivity activity, @NotNull k<HeaderViewModel> factory) {
            Intrinsics.checkNotNullParameter(activity, "activity");
            Intrinsics.checkNotNullParameter(factory, "factory");
            return v1.f(activity, factory).a(HeaderViewModel.class);
        }

        @NotNull
        public final NavigatorProvider provideNavigatorProvider(@NotNull ReservationDetailFoundationActivity activity) {
            Intrinsics.checkNotNullParameter(activity, "activity");
            return activity;
        }

        private Companion() {
        }
    }
}
