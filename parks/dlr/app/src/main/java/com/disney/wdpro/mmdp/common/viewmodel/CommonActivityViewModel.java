package com.disney.wdpro.mmdp.common.viewmodel;

import androidx.lifecycle.m0;
import androidx.lifecycle.r1;
import com.disney.wdpro.commons.livedata.b;
import com.disney.wdpro.mmdp.common.analytics.product.MmdpAnalyticsProductStringFunctionsKt;
import com.disney.wdpro.mmdp.data.dynamic_data.MmdpDynamicData;
import com.disney.wdpro.mmdp.data.dynamic_data.cms.MmdpCMSDocument;
import com.disney.wdpro.mmdp.data.dynamic_data.config.MmdpConfigDocument;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes20.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u00002\u00020\u0001B-\b\u0007\u0012\u0010\u0010\u0005\u001a\f\u0012\u0004\u0012\u00020\u00030\u0002j\u0002`\u0004\u0012\u0010\u0010\b\u001a\f\u0012\u0004\u0012\u00020\u00060\u0002j\u0002`\u0007¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\f\u0010\rJ\u0015\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000eH\u0000¢\u0006\u0004\b\u0010\u0010\u0011J\u0015\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00130\u000eH\u0000¢\u0006\u0004\b\u0014\u0010\u0011J\u0015\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00160\u000eH\u0000¢\u0006\u0004\b\u0017\u0010\u0011J\r\u0010\u0019\u001a\u00020\u000b¢\u0006\u0004\b\u0019\u0010\rJ\u0015\u0010\u001b\u001a\u00020\u000b2\u0006\u0010\u001a\u001a\u00020\u000f¢\u0006\u0004\b\u001b\u0010\u001cJ\r\u0010\u001d\u001a\u00020\u000b¢\u0006\u0004\b\u001d\u0010\rJ\r\u0010\u001e\u001a\u00020\u000b¢\u0006\u0004\b\u001e\u0010\rJ\r\u0010\u001f\u001a\u00020\u000b¢\u0006\u0004\b\u001f\u0010\rR\u001e\u0010\u0005\u001a\f\u0012\u0004\u0012\u00020\u00030\u0002j\u0002`\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010 R\u001e\u0010\b\u001a\f\u0012\u0004\u0012\u00020\u00060\u0002j\u0002`\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010 R\u001a\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u000f0!8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u0010#R\u001a\u0010$\u001a\b\u0012\u0004\u0012\u00020\u00130!8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b$\u0010#R\u001a\u0010%\u001a\b\u0012\u0004\u0012\u00020\u00160!8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b%\u0010#¨\u0006&"}, d2 = {"Lcom/disney/wdpro/mmdp/common/viewmodel/CommonActivityViewModel;", "Landroidx/lifecycle/r1;", "Lcom/disney/wdpro/mmdp/data/dynamic_data/MmdpDynamicData;", "Lcom/disney/wdpro/mmdp/data/dynamic_data/cms/MmdpCMSDocument;", "Lcom/disney/wdpro/mmdp/data/dynamic_data/cms/MmdpCMSDynamicData;", "dynamicCMSData", "Lcom/disney/wdpro/mmdp/data/dynamic_data/config/MmdpConfigDocument;", "Lcom/disney/wdpro/mmdp/data/dynamic_data/config/MmdpConfigDynamicData;", "dynamicConfigData", "<init>", "(Lcom/disney/wdpro/mmdp/data/dynamic_data/MmdpDynamicData;Lcom/disney/wdpro/mmdp/data/dynamic_data/MmdpDynamicData;)V", "", "refreshDynamicDocuments", "()V", "Landroidx/lifecycle/m0;", "", "getLoginResultLiveData$mmdp_lib_release", "()Landroidx/lifecycle/m0;", "getLoginResultLiveData", "Ljava/lang/Void;", "getBackPressedLiveData$mmdp_lib_release", "getBackPressedLiveData", "", "getUpdateConfirmPanelLiveData$mmdp_lib_release", "getUpdateConfirmPanelLiveData", "initFlow", "resultCode", "onLoginResult", "(I)V", "onBackPressed", "enableConfirmPanel", "disableConfirmPanel", "Lcom/disney/wdpro/mmdp/data/dynamic_data/MmdpDynamicData;", "Lcom/disney/wdpro/commons/livedata/b;", "loginResultLiveData", "Lcom/disney/wdpro/commons/livedata/b;", "backPressedLiveData", "updateConfirmPanel", "mmdp-lib_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
public final class CommonActivityViewModel extends r1 {

    @NotNull
    private final b<Void> backPressedLiveData;

    @NotNull
    private final MmdpDynamicData<MmdpCMSDocument> dynamicCMSData;

    @NotNull
    private final MmdpDynamicData<MmdpConfigDocument> dynamicConfigData;

    @NotNull
    private final b<Integer> loginResultLiveData;

    @NotNull
    private final b<Boolean> updateConfirmPanel;

    @Inject
    public CommonActivityViewModel(@NotNull MmdpDynamicData<MmdpCMSDocument> mmdpDynamicData, @NotNull MmdpDynamicData<MmdpConfigDocument> mmdpDynamicData2) {
        Intrinsics.checkNotNullParameter(mmdpDynamicData, "dynamicCMSData");
        Intrinsics.checkNotNullParameter(mmdpDynamicData2, "dynamicConfigData");
        this.dynamicCMSData = mmdpDynamicData;
        this.dynamicConfigData = mmdpDynamicData2;
        this.loginResultLiveData = new b<>();
        this.backPressedLiveData = new b<>();
        this.updateConfirmPanel = new b<>();
    }

    private final void refreshDynamicDocuments() {
        this.dynamicConfigData.refreshDocument();
        this.dynamicCMSData.refreshDocument();
    }

    public final void disableConfirmPanel() {
        this.updateConfirmPanel.setValue(Boolean.FALSE);
    }

    public final void enableConfirmPanel() {
        this.updateConfirmPanel.setValue(Boolean.TRUE);
    }

    @NotNull
    public final m0<Void> getBackPressedLiveData$mmdp_lib_release() {
        return this.backPressedLiveData;
    }

    @NotNull
    public final m0<Integer> getLoginResultLiveData$mmdp_lib_release() {
        return this.loginResultLiveData;
    }

    @NotNull
    public final m0<Boolean> getUpdateConfirmPanelLiveData$mmdp_lib_release() {
        return this.updateConfirmPanel;
    }

    public final void initFlow() {
        refreshDynamicDocuments();
    }

    public final void onBackPressed() {
        this.backPressedLiveData.call();
    }

    public final void onLoginResult(int resultCode) {
        this.loginResultLiveData.setValue(Integer.valueOf(resultCode));
    }
}
