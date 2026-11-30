package com.disney.wdpro.dinecheckin.walkup.list.di;

import androidx.lifecycle.v1;
import com.disney.wdpro.commons.adapter.c;
import com.disney.wdpro.dinecheckin.analytics.ParkContextServiceImpl;
import com.disney.wdpro.dinecheckin.checkin.adapter.CheckInTextAccessibilityViewBinder;
import com.disney.wdpro.dinecheckin.checkin.adapter.CheckInTextViewBinder;
import com.disney.wdpro.dinecheckin.common.use_cases.GetWalkUpWaitTimeTextUseCase;
import com.disney.wdpro.dinecheckin.dine.adapter.da.EmptyViewBinder;
import com.disney.wdpro.dinecheckin.dine.adapter.da.LocationServicesDA;
import com.disney.wdpro.dinecheckin.dine.adapter.da.WiredDelegateAdapter;
import com.disney.wdpro.dinecheckin.walkup.list.WalkUpListFragment;
import com.disney.wdpro.dinecheckin.walkup.list.WalkUpListFragmentViewModel;
import com.disney.wdpro.dinecheckin.walkup.list.adapter.EmptyWalkUpListDA;
import com.disney.wdpro.dinecheckin.walkup.list.adapter.WalkUpListAdapter;
import com.disney.wdpro.dinecheckin.walkup.list.adapter.WalkUpListItemAccessibilityDA;
import com.disney.wdpro.dinecheckin.walkup.list.adapter.WalkUpListItemDA;
import com.disney.wdpro.dinecheckin.walkup.list.adapter.WalkUpListStickyHeaderDA;
import com.disney.wdpro.dinecheckin.walkup.list.use_cases.SplitWalkUpLocationsByGeofenceUseCase;
import com.disney.wdpro.dinecheckin.walkup.list.use_cases.WalkUpListUseCases;
import com.disney.wdpro.fnb.commons.k;
import com.disney.wdpro.support.recyclerview.a;
import java.util.Map;
import javax.inject.Named;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
@Metadata(d1 = {"\u0000\u008e\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u0000 32\u00020\u0001:\u00013B\u0007¢\u0006\u0004\b\u0002\u0010\u0003JI\u0010\u000b\u001a\u00020\n2!\b\u0001\u0010\b\u001a\u001b\u0012\u0004\u0012\u00020\u0005\u0012\u0011\u0012\u000f\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u0006¢\u0006\u0002\b\u00070\u00042\u0015\b\u0001\u0010\t\u001a\u000f\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u0006¢\u0006\u0002\b\u0007H\u0007¢\u0006\u0004\b\u000b\u0010\fJ\u001f\u0010\u000f\u001a\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u00062\u0006\u0010\u000e\u001a\u00020\rH\u0007¢\u0006\u0004\b\u000f\u0010\u0010J\u001f\u0010\u0012\u001a\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u00062\u0006\u0010\u000e\u001a\u00020\u0011H\u0007¢\u0006\u0004\b\u0012\u0010\u0013J'\u0010\u0017\u001a\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u00062\u0006\u0010\u000e\u001a\u00020\u00142\u0006\u0010\u0016\u001a\u00020\u0015H\u0007¢\u0006\u0004\b\u0017\u0010\u0018J+\u0010\u001d\u001a\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u00062\u0012\u0010\u001c\u001a\u000e\u0012\u0004\u0012\u00020\u001a\u0012\u0004\u0012\u00020\u001b0\u0019H\u0007¢\u0006\u0004\b\u001d\u0010\u001eJ3\u0010\"\u001a\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u00062\u0012\u0010\u001c\u001a\u000e\u0012\u0004\u0012\u00020\u001f\u0012\u0004\u0012\u00020 0\u00192\u0006\u0010\u0016\u001a\u00020!H\u0007¢\u0006\u0004\b\"\u0010#J\u001f\u0010%\u001a\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u00062\u0006\u0010\u001c\u001a\u00020$H\u0007¢\u0006\u0004\b%\u0010&J\u0017\u0010*\u001a\u00020)2\u0006\u0010(\u001a\u00020'H\u0007¢\u0006\u0004\b*\u0010+J\u001f\u00101\u001a\u0002002\u0006\u0010-\u001a\u00020,2\u0006\u0010/\u001a\u00020.H\u0007¢\u0006\u0004\b1\u00102¨\u00064"}, d2 = {"Lcom/disney/wdpro/dinecheckin/walkup/list/di/WalkUpListFragmentModule;", "", "<init>", "()V", "", "", "Lcom/disney/wdpro/commons/adapter/c;", "Lkotlin/jvm/JvmSuppressWildcards;", "delegateAdapters", "stickyHeaderDelegateAdapter", "Lcom/disney/wdpro/dinecheckin/walkup/list/adapter/WalkUpListAdapter;", "provideStickyHeaderViewAdapter", "(Ljava/util/Map;Lcom/disney/wdpro/commons/adapter/c;)Lcom/disney/wdpro/dinecheckin/walkup/list/adapter/WalkUpListAdapter;", "Lcom/disney/wdpro/dinecheckin/walkup/list/adapter/WalkUpListStickyHeaderDA;", "adapter", "provideWalkUpStickyHeaderDA", "(Lcom/disney/wdpro/dinecheckin/walkup/list/adapter/WalkUpListStickyHeaderDA;)Lcom/disney/wdpro/commons/adapter/c;", "Lcom/disney/wdpro/dinecheckin/walkup/list/adapter/EmptyWalkUpListDA;", "provideEmptyWalkUpListDA", "(Lcom/disney/wdpro/dinecheckin/walkup/list/adapter/EmptyWalkUpListDA;)Lcom/disney/wdpro/commons/adapter/c;", "Lcom/disney/wdpro/dinecheckin/walkup/list/adapter/WalkUpListItemDA;", "Lcom/disney/wdpro/dinecheckin/walkup/list/adapter/WalkUpListItemAccessibilityDA;", "accessibilityDelegateAdapter", "provideListItemDA", "(Lcom/disney/wdpro/dinecheckin/walkup/list/adapter/WalkUpListItemDA;Lcom/disney/wdpro/dinecheckin/walkup/list/adapter/WalkUpListItemAccessibilityDA;)Lcom/disney/wdpro/commons/adapter/c;", "Lcom/disney/wdpro/dinecheckin/dine/adapter/da/WiredDelegateAdapter;", "Lcom/disney/wdpro/dinecheckin/dine/adapter/da/EmptyViewBinder;", "Lcom/disney/wdpro/dinecheckin/dine/adapter/da/EmptyViewBinder$Model;", "delegateAdapter", "provideEmptyDelegateAdapter", "(Lcom/disney/wdpro/dinecheckin/dine/adapter/da/WiredDelegateAdapter;)Lcom/disney/wdpro/commons/adapter/c;", "Lcom/disney/wdpro/dinecheckin/checkin/adapter/CheckInTextViewBinder;", "Lcom/disney/wdpro/dinecheckin/checkin/adapter/CheckInTextViewBinder$Model;", "Lcom/disney/wdpro/dinecheckin/checkin/adapter/CheckInTextAccessibilityViewBinder;", "provideCheckInTextDelegateAdapter", "(Lcom/disney/wdpro/dinecheckin/dine/adapter/da/WiredDelegateAdapter;Lcom/disney/wdpro/dinecheckin/checkin/adapter/CheckInTextAccessibilityViewBinder;)Lcom/disney/wdpro/commons/adapter/c;", "Lcom/disney/wdpro/dinecheckin/dine/adapter/da/LocationServicesDA;", "provideLocationServicesDA", "(Lcom/disney/wdpro/dinecheckin/dine/adapter/da/LocationServicesDA;)Lcom/disney/wdpro/commons/adapter/c;", "Lcom/disney/wdpro/dinecheckin/analytics/ParkContextServiceImpl;", "impl", "Ljp/c;", "provideParkContextService", "(Lcom/disney/wdpro/dinecheckin/analytics/ParkContextServiceImpl;)Ljp/c;", "Lcom/disney/wdpro/dinecheckin/common/use_cases/GetWalkUpWaitTimeTextUseCase;", "getWalkUpWaitTimeTextUseCase", "Lcom/disney/wdpro/dinecheckin/walkup/list/use_cases/SplitWalkUpLocationsByGeofenceUseCase;", "splitWalkUpLocationsByGeofenceUseCase", "Lcom/disney/wdpro/dinecheckin/walkup/list/use_cases/WalkUpListUseCases;", "provideWalkUpListUseCases", "(Lcom/disney/wdpro/dinecheckin/common/use_cases/GetWalkUpWaitTimeTextUseCase;Lcom/disney/wdpro/dinecheckin/walkup/list/use_cases/SplitWalkUpLocationsByGeofenceUseCase;)Lcom/disney/wdpro/dinecheckin/walkup/list/use_cases/WalkUpListUseCases;", "Companion", "dinecheckin_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class WalkUpListFragmentModule {
    public static final int $stable = 0;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0087\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J%\u0010\n\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u00042\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0007¢\u0006\u0004\b\n\u0010\u000bJ%\u0010\r\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\u00042\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0007¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, d2 = {"Lcom/disney/wdpro/dinecheckin/walkup/list/di/WalkUpListFragmentModule$Companion;", "", "<init>", "()V", "Lcom/disney/wdpro/dinecheckin/walkup/list/WalkUpListFragment;", "fragment", "Lcom/disney/wdpro/fnb/commons/k;", "Lcom/disney/wdpro/dinecheckin/walkup/list/WalkUpListFragmentViewModel;", "factory", "Lcom/disney/wdpro/dinecheckin/walkup/list/adapter/WalkUpListItemDA$Actions;", "provideCheckInPartySizeStepperListener", "(Lcom/disney/wdpro/dinecheckin/walkup/list/WalkUpListFragment;Lcom/disney/wdpro/fnb/commons/k;)Lcom/disney/wdpro/dinecheckin/walkup/list/adapter/WalkUpListItemDA$Actions;", "Lcom/disney/wdpro/dinecheckin/dine/adapter/da/LocationServicesDA$ActionListener;", "provideLocationPermissionCtaActions", "(Lcom/disney/wdpro/dinecheckin/walkup/list/WalkUpListFragment;Lcom/disney/wdpro/fnb/commons/k;)Lcom/disney/wdpro/dinecheckin/dine/adapter/da/LocationServicesDA$ActionListener;", "dinecheckin_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nWalkUpListFragmentModule.kt\nKotlin\n*S Kotlin\n*F\n+ 1 WalkUpListFragmentModule.kt\ncom/disney/wdpro/dinecheckin/walkup/list/di/WalkUpListFragmentModule$Companion\n+ 2 ViewModelExt.kt\ncom/disney/wdpro/dinecheckin/ext/ViewModelExtKt\n+ 3 ViewModelExt.kt\ncom/disney/wdpro/dinecheckin/ext/ViewModelExtKt$getViewModel$1\n*L\n1#1,136:1\n13#2,3:137\n16#2:141\n13#2,3:142\n16#2:146\n13#3:140\n13#3:145\n*S KotlinDebug\n*F\n+ 1 WalkUpListFragmentModule.kt\ncom/disney/wdpro/dinecheckin/walkup/list/di/WalkUpListFragmentModule$Companion\n*L\n128#1:137,3\n128#1:141\n134#1:142,3\n134#1:146\n128#1:140\n134#1:145\n*E\n"})
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final WalkUpListItemDA.Actions provideCheckInPartySizeStepperListener(@NotNull WalkUpListFragment fragment, @NotNull k<WalkUpListFragmentViewModel> factory) {
            Intrinsics.checkNotNullParameter(fragment, "fragment");
            Intrinsics.checkNotNullParameter(factory, "factory");
            return v1.d(fragment, factory).a(WalkUpListFragmentViewModel.class);
        }

        @NotNull
        public final LocationServicesDA.ActionListener provideLocationPermissionCtaActions(@NotNull WalkUpListFragment fragment, @NotNull k<WalkUpListFragmentViewModel> factory) {
            Intrinsics.checkNotNullParameter(fragment, "fragment");
            Intrinsics.checkNotNullParameter(factory, "factory");
            return v1.d(fragment, factory).a(WalkUpListFragmentViewModel.class);
        }

        private Companion() {
        }
    }

    @Named(WalkUpListAdapter.WALK_UP_LIST_ADAPTERS)
    @NotNull
    public final c<?, ?> provideCheckInTextDelegateAdapter(@NotNull WiredDelegateAdapter<CheckInTextViewBinder, CheckInTextViewBinder.Model> delegateAdapter, @NotNull CheckInTextAccessibilityViewBinder accessibilityDelegateAdapter) {
        Intrinsics.checkNotNullParameter(delegateAdapter, "delegateAdapter");
        Intrinsics.checkNotNullParameter(accessibilityDelegateAdapter, "accessibilityDelegateAdapter");
        return new a(delegateAdapter, accessibilityDelegateAdapter);
    }

    @Named(WalkUpListAdapter.WALK_UP_LIST_ADAPTERS)
    @NotNull
    public final c<?, ?> provideEmptyDelegateAdapter(@NotNull WiredDelegateAdapter<EmptyViewBinder, EmptyViewBinder.Model> delegateAdapter) {
        Intrinsics.checkNotNullParameter(delegateAdapter, "delegateAdapter");
        return delegateAdapter;
    }

    @Named(WalkUpListAdapter.WALK_UP_LIST_ADAPTERS)
    @NotNull
    public final c<?, ?> provideEmptyWalkUpListDA(@NotNull EmptyWalkUpListDA adapter) {
        Intrinsics.checkNotNullParameter(adapter, "adapter");
        return adapter;
    }

    @Named(WalkUpListAdapter.WALK_UP_LIST_ADAPTERS)
    @NotNull
    public final c<?, ?> provideListItemDA(@NotNull WalkUpListItemDA adapter, @NotNull WalkUpListItemAccessibilityDA accessibilityDelegateAdapter) {
        Intrinsics.checkNotNullParameter(adapter, "adapter");
        Intrinsics.checkNotNullParameter(accessibilityDelegateAdapter, "accessibilityDelegateAdapter");
        return new a(adapter, accessibilityDelegateAdapter);
    }

    @Named(WalkUpListAdapter.WALK_UP_LIST_ADAPTERS)
    @NotNull
    public final c<?, ?> provideLocationServicesDA(@NotNull LocationServicesDA delegateAdapter) {
        Intrinsics.checkNotNullParameter(delegateAdapter, "delegateAdapter");
        return delegateAdapter;
    }

    @NotNull
    public final jp.c provideParkContextService(@NotNull ParkContextServiceImpl impl) {
        Intrinsics.checkNotNullParameter(impl, "impl");
        return impl;
    }

    @NotNull
    public final WalkUpListAdapter provideStickyHeaderViewAdapter(@Named(WalkUpListAdapter.WALK_UP_LIST_ADAPTERS) @NotNull Map<Integer, c<?, ?>> delegateAdapters, @Named(WalkUpListAdapter.WALK_UP_LIST_STICKY_HEADER_DA) @NotNull c<?, ?> stickyHeaderDelegateAdapter) {
        Intrinsics.checkNotNullParameter(delegateAdapters, "delegateAdapters");
        Intrinsics.checkNotNullParameter(stickyHeaderDelegateAdapter, "stickyHeaderDelegateAdapter");
        return new WalkUpListAdapter(delegateAdapters, stickyHeaderDelegateAdapter);
    }

    @NotNull
    public final WalkUpListUseCases provideWalkUpListUseCases(@NotNull GetWalkUpWaitTimeTextUseCase getWalkUpWaitTimeTextUseCase, @NotNull SplitWalkUpLocationsByGeofenceUseCase splitWalkUpLocationsByGeofenceUseCase) {
        Intrinsics.checkNotNullParameter(getWalkUpWaitTimeTextUseCase, "getWalkUpWaitTimeTextUseCase");
        Intrinsics.checkNotNullParameter(splitWalkUpLocationsByGeofenceUseCase, "splitWalkUpLocationsByGeofenceUseCase");
        return new WalkUpListUseCases(getWalkUpWaitTimeTextUseCase, splitWalkUpLocationsByGeofenceUseCase);
    }

    @Named(WalkUpListAdapter.WALK_UP_LIST_STICKY_HEADER_DA)
    @NotNull
    public final c<?, ?> provideWalkUpStickyHeaderDA(@NotNull WalkUpListStickyHeaderDA adapter) {
        Intrinsics.checkNotNullParameter(adapter, "adapter");
        return adapter;
    }
}
