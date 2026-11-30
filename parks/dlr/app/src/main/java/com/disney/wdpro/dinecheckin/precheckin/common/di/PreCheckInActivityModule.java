package com.disney.wdpro.dinecheckin.precheckin.common.di;

import androidx.lifecycle.v1;
import com.disney.wdpro.dinecheckin.dine.header.HeaderActions;
import com.disney.wdpro.dinecheckin.dine.header.HeaderViewModel;
import com.disney.wdpro.dinecheckin.precheckin.common.DinePreCheckInActivity;
import com.disney.wdpro.dinecheckin.precheckin.common.DinePreCheckInActivityNavigator;
import com.disney.wdpro.dinecheckin.precheckin.common.DinePreCheckInNavigator;
import com.disney.wdpro.dinecheckin.walkup.NavigatorProvider;
import com.disney.wdpro.fnb.commons.k;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u0000 \b2\u00020\u0001:\u0001\bB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0007¨\u0006\t"}, d2 = {"Lcom/disney/wdpro/dinecheckin/precheckin/common/di/PreCheckInActivityModule;", "", "<init>", "()V", "provideDinePreCheckInActivityNavigator", "Lcom/disney/wdpro/dinecheckin/precheckin/common/DinePreCheckInNavigator;", "navigator", "Lcom/disney/wdpro/dinecheckin/precheckin/common/DinePreCheckInActivityNavigator;", "Companion", "dinecheckin_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class PreCheckInActivityModule {
    public static final int $stable = 0;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0087\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J%\u0010\n\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u00042\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0007¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, d2 = {"Lcom/disney/wdpro/dinecheckin/precheckin/common/di/PreCheckInActivityModule$Companion;", "", "<init>", "()V", "Lcom/disney/wdpro/dinecheckin/precheckin/common/DinePreCheckInActivity;", "activity", "Lcom/disney/wdpro/fnb/commons/k;", "Lcom/disney/wdpro/dinecheckin/dine/header/HeaderViewModel;", "factory", "Lcom/disney/wdpro/dinecheckin/dine/header/HeaderActions;", "provideHeaderActions", "(Lcom/disney/wdpro/dinecheckin/precheckin/common/DinePreCheckInActivity;Lcom/disney/wdpro/fnb/commons/k;)Lcom/disney/wdpro/dinecheckin/dine/header/HeaderActions;", "Lcom/disney/wdpro/dinecheckin/walkup/NavigatorProvider;", "provideNavigatorProvider", "(Lcom/disney/wdpro/dinecheckin/precheckin/common/DinePreCheckInActivity;)Lcom/disney/wdpro/dinecheckin/walkup/NavigatorProvider;", "dinecheckin_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nPreCheckInActivityModule.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PreCheckInActivityModule.kt\ncom/disney/wdpro/dinecheckin/precheckin/common/di/PreCheckInActivityModule$Companion\n+ 2 ViewModelExt.kt\ncom/disney/wdpro/dinecheckin/ext/ViewModelExtKt\n+ 3 ViewModelExt.kt\ncom/disney/wdpro/dinecheckin/ext/ViewModelExtKt$getViewModel$2\n*L\n1#1,44:1\n19#2,3:45\n22#2:49\n19#3:48\n*S KotlinDebug\n*F\n+ 1 PreCheckInActivityModule.kt\ncom/disney/wdpro/dinecheckin/precheckin/common/di/PreCheckInActivityModule$Companion\n*L\n32#1:45,3\n32#1:49\n32#1:48\n*E\n"})
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final HeaderActions provideHeaderActions(@NotNull DinePreCheckInActivity activity, @NotNull k<HeaderViewModel> factory) {
            Intrinsics.checkNotNullParameter(activity, "activity");
            Intrinsics.checkNotNullParameter(factory, "factory");
            return v1.f(activity, factory).a(HeaderViewModel.class);
        }

        @NotNull
        public final NavigatorProvider provideNavigatorProvider(@NotNull DinePreCheckInActivity activity) {
            Intrinsics.checkNotNullParameter(activity, "activity");
            return activity;
        }

        private Companion() {
        }
    }

    @NotNull
    public final DinePreCheckInNavigator provideDinePreCheckInActivityNavigator(@NotNull DinePreCheckInActivityNavigator navigator) {
        Intrinsics.checkNotNullParameter(navigator, "navigator");
        return navigator;
    }
}
