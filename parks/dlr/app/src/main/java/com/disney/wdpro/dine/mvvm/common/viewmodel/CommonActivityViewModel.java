package com.disney.wdpro.dine.mvvm.common.viewmodel;

import androidx.lifecycle.m0;
import androidx.lifecycle.r1;
import androidx.lifecycle.t0;
import androidx.lifecycle.u;
import com.disney.wdpro.commons.livedata.b;
import com.disney.wdpro.profile_ui.manager.ProfileManager;
import com.squareup.otto.StickyEventBus;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0000¢\u0006\u0004\b\b\u0010\tJ\u0015\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0006H\u0000¢\u0006\u0004\b\f\u0010\tJ\u0015\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000e0\u0006H\u0000¢\u0006\u0004\b\u000f\u0010\tJ\u0015\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0012\u001a\u00020\u0011¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0016\u001a\u00020\u0013H\u0007¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0018\u001a\u00020\u0013H\u0007¢\u0006\u0004\b\u0018\u0010\u0017J\r\u0010\u0019\u001a\u00020\u0013¢\u0006\u0004\b\u0019\u0010\u0017J\r\u0010\u001a\u001a\u00020\u0013¢\u0006\u0004\b\u001a\u0010\u0017J\r\u0010\u001b\u001a\u00020\u0013¢\u0006\u0004\b\u001b\u0010\u0017R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR\u001a\u0010 \u001a\b\u0012\u0004\u0012\u00020\u00070\u001f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010!R\u001a\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u000b0\u001f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u0010!R\u001a\u0010#\u001a\b\u0012\u0004\u0012\u00020\u000e0\u001f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010!¨\u0006$"}, d2 = {"Lcom/disney/wdpro/dine/mvvm/common/viewmodel/CommonActivityViewModel;", "Landroidx/lifecycle/r1;", "Lcom/squareup/otto/StickyEventBus;", "event", "<init>", "(Lcom/squareup/otto/StickyEventBus;)V", "Landroidx/lifecycle/m0;", "", "getLoginResultLiveData$dine_ui_release", "()Landroidx/lifecycle/m0;", "getLoginResultLiveData", "Ljava/lang/Void;", "getBackPressedLiveData$dine_ui_release", "getBackPressedLiveData", "", "getUpdateConfirmPanelLiveData$dine_ui_release", "getUpdateConfirmPanelLiveData", "Lcom/disney/wdpro/profile_ui/manager/ProfileManager$LoginDataEvent;", "loginResult", "", "onLoginEvent", "(Lcom/disney/wdpro/profile_ui/manager/ProfileManager$LoginDataEvent;)V", "registerLogin", "()V", "unregisterLogin", "onBackPressed", "enableConfirmPanel", "disableConfirmPanel", "Lcom/squareup/otto/StickyEventBus;", "getEvent", "()Lcom/squareup/otto/StickyEventBus;", "Lcom/disney/wdpro/commons/livedata/b;", "loginResultLiveData", "Lcom/disney/wdpro/commons/livedata/b;", "backPressedLiveData", "updateConfirmPanel", "dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class CommonActivityViewModel extends r1 {

    @NotNull
    private final b<Void> backPressedLiveData;

    @NotNull
    private final StickyEventBus event;

    @NotNull
    private final b<Integer> loginResultLiveData;

    @NotNull
    private final b<Boolean> updateConfirmPanel;

    @Inject
    public CommonActivityViewModel(@NotNull StickyEventBus stickyEventBus) {
        Intrinsics.checkNotNullParameter(stickyEventBus, "event");
        this.event = stickyEventBus;
        this.loginResultLiveData = new b<>();
        this.backPressedLiveData = new b<>();
        this.updateConfirmPanel = new b<>();
    }

    public final void disableConfirmPanel() {
        this.updateConfirmPanel.setValue(Boolean.FALSE);
    }

    public final void enableConfirmPanel() {
        this.updateConfirmPanel.setValue(Boolean.TRUE);
    }

    @NotNull
    public final m0<Void> getBackPressedLiveData$dine_ui_release() {
        return this.backPressedLiveData;
    }

    @NotNull
    public final StickyEventBus getEvent() {
        return this.event;
    }

    @NotNull
    public final m0<Integer> getLoginResultLiveData$dine_ui_release() {
        return this.loginResultLiveData;
    }

    @NotNull
    public final m0<Boolean> getUpdateConfirmPanelLiveData$dine_ui_release() {
        return this.updateConfirmPanel;
    }

    public final void onBackPressed() {
        this.backPressedLiveData.call();
    }

    public final void onLoginEvent(@NotNull ProfileManager.LoginDataEvent loginResult) {
        Intrinsics.checkNotNullParameter(loginResult, "loginResult");
        if (loginResult.isSuccess()) {
            this.loginResultLiveData.setValue(-1);
        } else {
            this.loginResultLiveData.setValue(0);
        }
    }

    @t0(u.a.ON_RESUME)
    public final void registerLogin() {
        this.event.register(this);
    }

    @t0(u.a.ON_STOP)
    public final void unregisterLogin() {
        this.event.unregister(this);
    }
}
