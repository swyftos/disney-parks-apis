package com.disney.wdpro.dinecheckin.checkin.di;

import androidx.lifecycle.v1;
import com.disney.wdpro.dinecheckin.analytics.MixedAnalyticsHelper;
import com.disney.wdpro.dinecheckin.analytics.MixedAnalyticsHelperImpl;
import com.disney.wdpro.dinecheckin.checkin.CheckInActionsActivity;
import com.disney.wdpro.dinecheckin.checkin.CheckInActionsActivityImpl;
import com.disney.wdpro.dinecheckin.checkin.CheckInActivity;
import com.disney.wdpro.dinecheckin.dine.header.HeaderActions;
import com.disney.wdpro.dinecheckin.dine.header.HeaderViewModel;
import com.disney.wdpro.dinecheckin.monitoring.partymix.DineCheckInQuestionnaireEventRecorder;
import com.disney.wdpro.dinecheckin.monitoring.partymix.DineCheckInQuestionnaireEventRecorderImpl;
import com.disney.wdpro.dinecheckin.walkup.NavigatorProvider;
import com.disney.wdpro.fnb.commons.k;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u0000 \u000e2\u00020\u0001:\u0001\u000eB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0007J\u0010\u0010\b\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\nH\u0007J\u0010\u0010\u000b\u001a\u00020\f2\u0006\u0010\u0006\u001a\u00020\rH\u0007¨\u0006\u000f"}, d2 = {"Lcom/disney/wdpro/dinecheckin/checkin/di/CheckInActivityModule;", "", "<init>", "()V", "provideDineActionsActivity", "Lcom/disney/wdpro/dinecheckin/checkin/CheckInActionsActivity;", "impl", "Lcom/disney/wdpro/dinecheckin/checkin/CheckInActionsActivityImpl;", "provideMixedAnalyticsHelper", "Lcom/disney/wdpro/dinecheckin/analytics/MixedAnalyticsHelper;", "Lcom/disney/wdpro/dinecheckin/analytics/MixedAnalyticsHelperImpl;", "provideConfirmationEventRecorder", "Lcom/disney/wdpro/dinecheckin/monitoring/partymix/DineCheckInQuestionnaireEventRecorder;", "Lcom/disney/wdpro/dinecheckin/monitoring/partymix/DineCheckInQuestionnaireEventRecorderImpl;", "Companion", "dinecheckin_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class CheckInActivityModule {
    public static final int $stable = 0;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0087\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J%\u0010\n\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u00042\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0007¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"Lcom/disney/wdpro/dinecheckin/checkin/di/CheckInActivityModule$Companion;", "", "<init>", "()V", "Lcom/disney/wdpro/dinecheckin/checkin/CheckInActivity;", "activity", "Lcom/disney/wdpro/fnb/commons/k;", "Lcom/disney/wdpro/dinecheckin/dine/header/HeaderViewModel;", "factory", "Lcom/disney/wdpro/dinecheckin/dine/header/HeaderActions;", "provideHeaderActions", "(Lcom/disney/wdpro/dinecheckin/checkin/CheckInActivity;Lcom/disney/wdpro/fnb/commons/k;)Lcom/disney/wdpro/dinecheckin/dine/header/HeaderActions;", "navigatorProvider", "Lcom/disney/wdpro/dinecheckin/walkup/NavigatorProvider;", "provideNavigatorProvider", "(Lcom/disney/wdpro/dinecheckin/checkin/CheckInActivity;)Lcom/disney/wdpro/dinecheckin/walkup/NavigatorProvider;", "dinecheckin_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nCheckInActivityModule.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CheckInActivityModule.kt\ncom/disney/wdpro/dinecheckin/checkin/di/CheckInActivityModule$Companion\n+ 2 ViewModelExt.kt\ncom/disney/wdpro/dinecheckin/ext/ViewModelExtKt\n+ 3 ViewModelExt.kt\ncom/disney/wdpro/dinecheckin/ext/ViewModelExtKt$getViewModel$2\n*L\n1#1,57:1\n19#2,3:58\n22#2:62\n19#3:61\n*S KotlinDebug\n*F\n+ 1 CheckInActivityModule.kt\ncom/disney/wdpro/dinecheckin/checkin/di/CheckInActivityModule$Companion\n*L\n49#1:58,3\n49#1:62\n49#1:61\n*E\n"})
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final HeaderActions provideHeaderActions(@NotNull CheckInActivity activity, @NotNull k<HeaderViewModel> factory) {
            Intrinsics.checkNotNullParameter(activity, "activity");
            Intrinsics.checkNotNullParameter(factory, "factory");
            return v1.f(activity, factory).a(HeaderViewModel.class);
        }

        @NotNull
        public final NavigatorProvider provideNavigatorProvider(@NotNull CheckInActivity navigatorProvider) {
            Intrinsics.checkNotNullParameter(navigatorProvider, "navigatorProvider");
            return navigatorProvider;
        }

        private Companion() {
        }
    }

    @NotNull
    public final DineCheckInQuestionnaireEventRecorder provideConfirmationEventRecorder(@NotNull DineCheckInQuestionnaireEventRecorderImpl impl) {
        Intrinsics.checkNotNullParameter(impl, "impl");
        return impl;
    }

    @NotNull
    public final CheckInActionsActivity provideDineActionsActivity(@NotNull CheckInActionsActivityImpl impl) {
        Intrinsics.checkNotNullParameter(impl, "impl");
        return impl;
    }

    @NotNull
    public final MixedAnalyticsHelper provideMixedAnalyticsHelper(@NotNull MixedAnalyticsHelperImpl impl) {
        Intrinsics.checkNotNullParameter(impl, "impl");
        return impl;
    }
}
