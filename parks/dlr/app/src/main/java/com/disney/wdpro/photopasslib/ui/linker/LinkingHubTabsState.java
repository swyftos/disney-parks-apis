package com.disney.wdpro.photopasslib.ui.linker;

import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
@Singleton
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0004\u001a\u00020\u0005X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001a\u0010\n\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\u0007\"\u0004\b\f\u0010\t¨\u0006\r"}, d2 = {"Lcom/disney/wdpro/photopasslib/ui/linker/LinkingHubTabsState;", "", "<init>", "()V", "currentTab", "Lcom/disney/wdpro/photopasslib/ui/linker/LinkingHubTabType;", "getCurrentTab", "()Lcom/disney/wdpro/photopasslib/ui/linker/LinkingHubTabType;", "setCurrentTab", "(Lcom/disney/wdpro/photopasslib/ui/linker/LinkingHubTabType;)V", "oldTab", "getOldTab", "setOldTab", "photopass_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class LinkingHubTabsState {
    public static final int $stable = 8;
    public LinkingHubTabType currentTab;

    @NotNull
    private LinkingHubTabType oldTab = LinkingHubTabType.NO_TYPE;

    @NotNull
    public final LinkingHubTabType getCurrentTab() {
        LinkingHubTabType linkingHubTabType = this.currentTab;
        if (linkingHubTabType != null) {
            return linkingHubTabType;
        }
        Intrinsics.throwUninitializedPropertyAccessException("currentTab");
        return null;
    }

    @NotNull
    public final LinkingHubTabType getOldTab() {
        return this.oldTab;
    }

    public final void setCurrentTab(@NotNull LinkingHubTabType linkingHubTabType) {
        Intrinsics.checkNotNullParameter(linkingHubTabType, "<set-?>");
        this.currentTab = linkingHubTabType;
    }

    public final void setOldTab(@NotNull LinkingHubTabType linkingHubTabType) {
        Intrinsics.checkNotNullParameter(linkingHubTabType, "<set-?>");
        this.oldTab = linkingHubTabType;
    }
}
