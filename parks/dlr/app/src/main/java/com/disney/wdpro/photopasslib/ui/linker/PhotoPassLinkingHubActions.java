package com.disney.wdpro.photopasslib.ui.linker;

import com.disney.wdpro.photopass.services.model.Association;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\b\u0010\u0006\u001a\u00020\u0003H\u0016¨\u0006\u0007À\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/photopasslib/ui/linker/PhotoPassLinkingHubActions;", "", "navigateToGallery", "", "association", "Lcom/disney/wdpro/photopass/services/model/Association;", "navigateToTicketsAndPasses", "photopass_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface PhotoPassLinkingHubActions {

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class DefaultImpls {
        @Deprecated
        public static void navigateToTicketsAndPasses(@NotNull PhotoPassLinkingHubActions photoPassLinkingHubActions) {
            PhotoPassLinkingHubActions.super.navigateToTicketsAndPasses();
        }
    }

    void navigateToGallery(@NotNull Association association);

    default void navigateToTicketsAndPasses() {
    }
}
