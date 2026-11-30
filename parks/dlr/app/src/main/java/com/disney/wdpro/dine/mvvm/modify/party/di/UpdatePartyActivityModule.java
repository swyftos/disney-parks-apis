package com.disney.wdpro.dine.mvvm.modify.party.di;

import androidx.lifecycle.v1;
import com.disney.wdpro.dine.mvvm.common.navigation.NavigatorProvider;
import com.disney.wdpro.dine.mvvm.modify.party.UpdatePartyActivity;
import com.disney.wdpro.dine.mvvm.modify.party.navigator.UpdatePartyNavigator;
import com.disney.wdpro.dine.mvvm.modify.party.navigator.UpdatePartyNavigatorImpl;
import com.disney.wdpro.dinecheckin.dine.header.HeaderActions;
import com.disney.wdpro.dinecheckin.dine.header.HeaderViewModel;
import com.disney.wdpro.fnb.commons.k;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u0000 \t2\u00020\u0001:\u0001\tB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0001¢\u0006\u0002\b\b¨\u0006\n"}, d2 = {"Lcom/disney/wdpro/dine/mvvm/modify/party/di/UpdatePartyActivityModule;", "", "<init>", "()V", "provideUpdatePartyNavigator", "Lcom/disney/wdpro/dine/mvvm/modify/party/navigator/UpdatePartyNavigator;", "updatePartyNavigatorImpl", "Lcom/disney/wdpro/dine/mvvm/modify/party/navigator/UpdatePartyNavigatorImpl;", "provideUpdatePartyNavigator$dine_ui_release", "Companion", "dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class UpdatePartyActivityModule {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\bJ%\u0010\r\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\u00042\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\tH\u0007¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, d2 = {"Lcom/disney/wdpro/dine/mvvm/modify/party/di/UpdatePartyActivityModule$Companion;", "", "<init>", "()V", "Lcom/disney/wdpro/dine/mvvm/modify/party/UpdatePartyActivity;", "activity", "Lcom/disney/wdpro/dine/mvvm/common/navigation/NavigatorProvider;", "provideNavigatorProvider", "(Lcom/disney/wdpro/dine/mvvm/modify/party/UpdatePartyActivity;)Lcom/disney/wdpro/dine/mvvm/common/navigation/NavigatorProvider;", "Lcom/disney/wdpro/fnb/commons/k;", "Lcom/disney/wdpro/dinecheckin/dine/header/HeaderViewModel;", "factory", "Lcom/disney/wdpro/dinecheckin/dine/header/HeaderActions;", "provideHeaderActions", "(Lcom/disney/wdpro/dine/mvvm/modify/party/UpdatePartyActivity;Lcom/disney/wdpro/fnb/commons/k;)Lcom/disney/wdpro/dinecheckin/dine/header/HeaderActions;", "dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nUpdatePartyActivityModule.kt\nKotlin\n*S Kotlin\n*F\n+ 1 UpdatePartyActivityModule.kt\ncom/disney/wdpro/dine/mvvm/modify/party/di/UpdatePartyActivityModule$Companion\n+ 2 ViewModelExt.kt\ncom/disney/wdpro/dinecheckin/ext/ViewModelExtKt\n+ 3 ViewModelExt.kt\ncom/disney/wdpro/dinecheckin/ext/ViewModelExtKt$getViewModel$2\n*L\n1#1,43:1\n19#2,3:44\n22#2:48\n19#3:47\n*S KotlinDebug\n*F\n+ 1 UpdatePartyActivityModule.kt\ncom/disney/wdpro/dine/mvvm/modify/party/di/UpdatePartyActivityModule$Companion\n*L\n41#1:44,3\n41#1:48\n41#1:47\n*E\n"})
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final HeaderActions provideHeaderActions(@NotNull UpdatePartyActivity activity, @NotNull k<HeaderViewModel> factory) {
            Intrinsics.checkNotNullParameter(activity, "activity");
            Intrinsics.checkNotNullParameter(factory, "factory");
            return v1.f(activity, factory).a(HeaderViewModel.class);
        }

        @NotNull
        public final NavigatorProvider provideNavigatorProvider(@NotNull UpdatePartyActivity activity) {
            Intrinsics.checkNotNullParameter(activity, "activity");
            return activity;
        }

        private Companion() {
        }
    }

    @NotNull
    public final UpdatePartyNavigator provideUpdatePartyNavigator$dine_ui_release(@NotNull UpdatePartyNavigatorImpl updatePartyNavigatorImpl) {
        Intrinsics.checkNotNullParameter(updatePartyNavigatorImpl, "updatePartyNavigatorImpl");
        return updatePartyNavigatorImpl;
    }
}
