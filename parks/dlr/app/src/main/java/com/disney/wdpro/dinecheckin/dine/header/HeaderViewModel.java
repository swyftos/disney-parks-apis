package com.disney.wdpro.dinecheckin.dine.header;

import android.view.View;
import androidx.lifecycle.r0;
import androidx.lifecycle.r1;
import com.disney.wdpro.dinecheckin.services.checkin.model.CheckInServiceConstantsKt;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000f\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002B\t\b\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\b\u0010\tJ\u0019\u0010\f\u001a\u00020\u00072\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0016¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u000f\u001a\u00020\u00072\u0006\u0010\u000e\u001a\u00020\nH\u0016¢\u0006\u0004\b\u000f\u0010\rJ\u0017\u0010\u0011\u001a\u00020\u00072\u0006\u0010\u0010\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0011\u0010\tJ\u0017\u0010\u0014\u001a\u00020\u00072\u0006\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0016\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u0016\u0010\u0004J\u0011\u0010\u0017\u001a\u0004\u0018\u00010\nH\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u0019\u0010\u001b\u001a\u00020\u00072\b\u0010\u001a\u001a\u0004\u0018\u00010\u0019H\u0016¢\u0006\u0004\b\u001b\u0010\u001cR\u001d\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\n0\u001d8\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!R\u001d\u0010\"\u001a\b\u0012\u0004\u0012\u00020\n0\u001d8\u0006¢\u0006\f\n\u0004\b\"\u0010\u001f\u001a\u0004\b#\u0010!R\u001d\u0010$\u001a\b\u0012\u0004\u0012\u00020\u00050\u001d8\u0006¢\u0006\f\n\u0004\b$\u0010\u001f\u001a\u0004\b%\u0010!R\u001d\u0010&\u001a\b\u0012\u0004\u0012\u00020\u00120\u001d8\u0006¢\u0006\f\n\u0004\b&\u0010\u001f\u001a\u0004\b'\u0010!R\u001d\u0010(\u001a\b\u0012\u0004\u0012\u00020\u00050\u001d8\u0006¢\u0006\f\n\u0004\b(\u0010\u001f\u001a\u0004\b)\u0010!R\u001d\u0010*\u001a\b\u0012\u0004\u0012\u00020\u00190\u001d8\u0006¢\u0006\f\n\u0004\b*\u0010\u001f\u001a\u0004\b+\u0010!¨\u0006,"}, d2 = {"Lcom/disney/wdpro/dinecheckin/dine/header/HeaderViewModel;", "Landroidx/lifecycle/r1;", "Lcom/disney/wdpro/dinecheckin/dine/header/HeaderActions;", "<init>", "()V", "", "visible", "", "toggleHeaderVisibility", "(Z)V", "", CheckInServiceConstantsKt.PROPERTY_TITLE, "updateTitle", "(Ljava/lang/String;)V", "description", "updateTitleContentDescription", "show", "showTitle", "Landroid/view/View;", "view", "addRightView", "(Landroid/view/View;)V", "removeRightView", "getHeaderTitle", "()Ljava/lang/String;", "Lcom/disney/wdpro/dinecheckin/dine/header/HeaderActions$HeaderNavigationAction;", "navigationAction", "setNavigationHeader", "(Lcom/disney/wdpro/dinecheckin/dine/header/HeaderActions$HeaderNavigationAction;)V", "Landroidx/lifecycle/r0;", "headerTitleLiveData", "Landroidx/lifecycle/r0;", "getHeaderTitleLiveData", "()Landroidx/lifecycle/r0;", "headerTitleContentDescriptionLiveData", "getHeaderTitleContentDescriptionLiveData", "showTitleLiveData", "getShowTitleLiveData", "rightViewTextLiveData", "getRightViewTextLiveData", "toggleHeaderVisibilityLiveData", "getToggleHeaderVisibilityLiveData", "headerNavigationIcon", "getHeaderNavigationIcon", "dinecheckin_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nHeaderViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HeaderViewModel.kt\ncom/disney/wdpro/dinecheckin/dine/header/HeaderViewModel\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,55:1\n1#2:56\n*E\n"})
public final class HeaderViewModel extends r1 implements HeaderActions {
    public static final int $stable = 8;

    @NotNull
    private final r0<String> headerTitleLiveData = new r0<>();

    @NotNull
    private final r0<String> headerTitleContentDescriptionLiveData = new r0<>();

    @NotNull
    private final r0<Boolean> showTitleLiveData = new r0<>();

    @NotNull
    private final r0<View> rightViewTextLiveData = new r0<>();

    @NotNull
    private final r0<Boolean> toggleHeaderVisibilityLiveData = new r0<>();

    @NotNull
    private final r0<HeaderActions.HeaderNavigationAction> headerNavigationIcon = new r0<>();

    @Inject
    public HeaderViewModel() {
    }

    @Override // com.disney.wdpro.dinecheckin.dine.header.HeaderActions
    public void addRightView(@NotNull View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        this.rightViewTextLiveData.setValue(view);
    }

    @NotNull
    public final r0<HeaderActions.HeaderNavigationAction> getHeaderNavigationIcon() {
        return this.headerNavigationIcon;
    }

    @Override // com.disney.wdpro.dinecheckin.dine.header.HeaderActions
    @Nullable
    public String getHeaderTitle() {
        String str = (String) this.headerTitleLiveData.getValue();
        return str != null ? str : "";
    }

    @NotNull
    public final r0<String> getHeaderTitleContentDescriptionLiveData() {
        return this.headerTitleContentDescriptionLiveData;
    }

    @NotNull
    public final r0<String> getHeaderTitleLiveData() {
        return this.headerTitleLiveData;
    }

    @NotNull
    public final r0<View> getRightViewTextLiveData() {
        return this.rightViewTextLiveData;
    }

    @NotNull
    public final r0<Boolean> getShowTitleLiveData() {
        return this.showTitleLiveData;
    }

    @NotNull
    public final r0<Boolean> getToggleHeaderVisibilityLiveData() {
        return this.toggleHeaderVisibilityLiveData;
    }

    @Override // com.disney.wdpro.dinecheckin.dine.header.HeaderActions
    public void removeRightView() {
        this.rightViewTextLiveData.setValue((Object) null);
    }

    @Override // com.disney.wdpro.dinecheckin.dine.header.HeaderActions
    public void setNavigationHeader(@Nullable HeaderActions.HeaderNavigationAction navigationAction) {
        this.headerNavigationIcon.setValue(navigationAction);
    }

    @Override // com.disney.wdpro.dinecheckin.dine.header.HeaderActions
    public void showTitle(boolean show) {
        this.showTitleLiveData.setValue(Boolean.valueOf(show));
    }

    @Override // com.disney.wdpro.dinecheckin.dine.header.HeaderActions
    public void toggleHeaderVisibility(boolean visible) {
        this.toggleHeaderVisibilityLiveData.setValue(Boolean.valueOf(visible));
    }

    @Override // com.disney.wdpro.dinecheckin.dine.header.HeaderActions
    public void updateTitle(@Nullable String title) {
        this.headerTitleLiveData.setValue(title);
    }

    @Override // com.disney.wdpro.dinecheckin.dine.header.HeaderActions
    public void updateTitleContentDescription(@NotNull String description) {
        Intrinsics.checkNotNullParameter(description, "description");
        this.headerTitleContentDescriptionLiveData.setValue(description);
    }
}
