package com.disney.wdpro.eservices_ui.folio.detail.di;

import com.disney.wdpro.eservices_ui.commons.ui.fragments.listeners.ScrollableLayoutManager;
import com.disney.wdpro.eservices_ui.folio.detail.FolioDetailFragment;
import com.disney.wdpro.eservices_ui.folio.detail.listener.DisclaimerListener;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes37.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0001¢\u0006\u0002\b\bJ\u0015\u0010\t\u001a\u00020\n2\u0006\u0010\u0006\u001a\u00020\u0007H\u0001¢\u0006\u0002\b\u000b¨\u0006\f"}, d2 = {"Lcom/disney/wdpro/eservices_ui/folio/detail/di/DetailsModule;", "", "<init>", "()V", "provideScrollableLayoutManager", "Lcom/disney/wdpro/eservices_ui/commons/ui/fragments/listeners/ScrollableLayoutManager;", "folioDetailFragment", "Lcom/disney/wdpro/eservices_ui/folio/detail/FolioDetailFragment;", "provideScrollableLayoutManager$resort_folio_release", "provideDisclaimerListener", "Lcom/disney/wdpro/eservices_ui/folio/detail/listener/DisclaimerListener;", "provideDisclaimerListener$resort_folio_release", "resort-folio_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class DetailsModule {
    @NotNull
    public final DisclaimerListener provideDisclaimerListener$resort_folio_release(@NotNull FolioDetailFragment folioDetailFragment) {
        Intrinsics.checkNotNullParameter(folioDetailFragment, "folioDetailFragment");
        Object context = folioDetailFragment.getContext();
        Intrinsics.checkNotNull(context, "null cannot be cast to non-null type com.disney.wdpro.eservices_ui.folio.detail.listener.DisclaimerListener");
        return (DisclaimerListener) context;
    }

    @NotNull
    public final ScrollableLayoutManager provideScrollableLayoutManager$resort_folio_release(@NotNull FolioDetailFragment folioDetailFragment) {
        Intrinsics.checkNotNullParameter(folioDetailFragment, "folioDetailFragment");
        return new ScrollableLayoutManager(folioDetailFragment.getContext());
    }
}
