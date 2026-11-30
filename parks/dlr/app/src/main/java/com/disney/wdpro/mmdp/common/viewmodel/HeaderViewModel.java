package com.disney.wdpro.mmdp.common.viewmodel;

import android.view.View;
import androidx.lifecycle.r0;
import androidx.lifecycle.r1;
import com.disney.wdpro.mmdp.common.analytics.product.MmdpAnalyticsProductStringFunctionsKt;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes20.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0010\b\u0000\u0018\u00002\u00020\u00012\u00020\u0002B\t\b\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0019\u0010\b\u001a\u00020\u00072\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0016¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\u000b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u000b\u0010\tJ\u0017\u0010\u000e\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0011\u001a\u00020\u00072\u0006\u0010\u0010\u001a\u00020\fH\u0016¢\u0006\u0004\b\u0011\u0010\u000fJ\u0017\u0010\u0014\u001a\u00020\u00072\u0006\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0016\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u0016\u0010\u0004J\u0017\u0010\u0017\u001a\u00020\u00072\u0006\u0010\u0010\u001a\u00020\fH\u0016¢\u0006\u0004\b\u0017\u0010\u000fJ\u0017\u0010\u0018\u001a\u00020\u00072\u0006\u0010\u0010\u001a\u00020\fH\u0016¢\u0006\u0004\b\u0018\u0010\u000fR \u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00050\u00198\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR \u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00050\u00198\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u001e\u0010\u001b\u001a\u0004\b\u001f\u0010\u001dR \u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\f0\u00198\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u000e\u0010\u001b\u001a\u0004\b \u0010\u001dR \u0010!\u001a\b\u0012\u0004\u0012\u00020\f0\u00198\u0000X\u0080\u0004¢\u0006\f\n\u0004\b!\u0010\u001b\u001a\u0004\b\"\u0010\u001dR \u0010#\u001a\b\u0012\u0004\u0012\u00020\u00120\u00198\u0000X\u0080\u0004¢\u0006\f\n\u0004\b#\u0010\u001b\u001a\u0004\b$\u0010\u001dR \u0010%\u001a\b\u0012\u0004\u0012\u00020\f0\u00198\u0000X\u0080\u0004¢\u0006\f\n\u0004\b%\u0010\u001b\u001a\u0004\b&\u0010\u001dR \u0010'\u001a\b\u0012\u0004\u0012\u00020\f0\u00198\u0000X\u0080\u0004¢\u0006\f\n\u0004\b'\u0010\u001b\u001a\u0004\b(\u0010\u001d¨\u0006)"}, d2 = {"Lcom/disney/wdpro/mmdp/common/viewmodel/HeaderViewModel;", "Landroidx/lifecycle/r1;", "Lcom/disney/wdpro/mmdp/common/viewmodel/HeaderActions;", "<init>", "()V", "", "title", "", "updateTitle", "(Ljava/lang/String;)V", "description", "updateTitleContentDescription", "", "focus", "focusTitleForAccessibility", "(Z)V", "show", "showTitle", "Landroid/view/View;", "view", "addRightView", "(Landroid/view/View;)V", "removeRightView", "showBackNavigationIcon", "showCloseNavigationIcon", "Landroidx/lifecycle/r0;", "headerTitleLiveData", "Landroidx/lifecycle/r0;", "getHeaderTitleLiveData$mmdp_lib_release", "()Landroidx/lifecycle/r0;", "headerTitleContentDescriptionLiveData", "getHeaderTitleContentDescriptionLiveData$mmdp_lib_release", "getFocusTitleForAccessibility$mmdp_lib_release", "showTitleLiveData", "getShowTitleLiveData$mmdp_lib_release", "rightViewTextLiveData", "getRightViewTextLiveData$mmdp_lib_release", "showBackNavigationIconLiveData", "getShowBackNavigationIconLiveData$mmdp_lib_release", "showCloseNavigationIconLiveData", "getShowCloseNavigationIconLiveData$mmdp_lib_release", "mmdp-lib_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
public final class HeaderViewModel extends r1 implements HeaderActions {

    @NotNull
    private final r0<String> headerTitleLiveData = new r0<>();

    @NotNull
    private final r0<String> headerTitleContentDescriptionLiveData = new r0<>();

    @NotNull
    private final r0<Boolean> focusTitleForAccessibility = new r0<>();

    @NotNull
    private final r0<Boolean> showTitleLiveData = new r0<>();

    @NotNull
    private final r0<View> rightViewTextLiveData = new r0<>();

    @NotNull
    private final r0<Boolean> showBackNavigationIconLiveData = new r0<>();

    @NotNull
    private final r0<Boolean> showCloseNavigationIconLiveData = new r0<>();

    @Inject
    public HeaderViewModel() {
    }

    @Override // com.disney.wdpro.mmdp.common.viewmodel.HeaderActions
    public void addRightView(@NotNull View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        this.rightViewTextLiveData.setValue(view);
    }

    @Override // com.disney.wdpro.mmdp.common.viewmodel.HeaderActions
    public void focusTitleForAccessibility(boolean focus) {
        this.focusTitleForAccessibility.setValue(Boolean.valueOf(focus));
    }

    @NotNull
    public final r0<Boolean> getFocusTitleForAccessibility$mmdp_lib_release() {
        return this.focusTitleForAccessibility;
    }

    @NotNull
    public final r0<String> getHeaderTitleContentDescriptionLiveData$mmdp_lib_release() {
        return this.headerTitleContentDescriptionLiveData;
    }

    @NotNull
    public final r0<String> getHeaderTitleLiveData$mmdp_lib_release() {
        return this.headerTitleLiveData;
    }

    @NotNull
    public final r0<View> getRightViewTextLiveData$mmdp_lib_release() {
        return this.rightViewTextLiveData;
    }

    @NotNull
    public final r0<Boolean> getShowBackNavigationIconLiveData$mmdp_lib_release() {
        return this.showBackNavigationIconLiveData;
    }

    @NotNull
    public final r0<Boolean> getShowCloseNavigationIconLiveData$mmdp_lib_release() {
        return this.showCloseNavigationIconLiveData;
    }

    @NotNull
    public final r0<Boolean> getShowTitleLiveData$mmdp_lib_release() {
        return this.showTitleLiveData;
    }

    @Override // com.disney.wdpro.mmdp.common.viewmodel.HeaderActions
    public void removeRightView() {
        this.rightViewTextLiveData.setValue((Object) null);
    }

    @Override // com.disney.wdpro.mmdp.common.viewmodel.HeaderActions
    public void showBackNavigationIcon(boolean show) {
        this.showBackNavigationIconLiveData.setValue(Boolean.valueOf(show));
    }

    @Override // com.disney.wdpro.mmdp.common.viewmodel.HeaderActions
    public void showCloseNavigationIcon(boolean show) {
        this.showCloseNavigationIconLiveData.setValue(Boolean.valueOf(show));
    }

    @Override // com.disney.wdpro.mmdp.common.viewmodel.HeaderActions
    public void showTitle(boolean show) {
        this.showTitleLiveData.setValue(Boolean.valueOf(show));
    }

    @Override // com.disney.wdpro.mmdp.common.viewmodel.HeaderActions
    public void updateTitle(@Nullable String title) {
        this.headerTitleLiveData.setValue(title);
    }

    @Override // com.disney.wdpro.mmdp.common.viewmodel.HeaderActions
    public void updateTitleContentDescription(@NotNull String description) {
        Intrinsics.checkNotNullParameter(description, "description");
        this.headerTitleContentDescriptionLiveData.setValue(description);
    }
}
