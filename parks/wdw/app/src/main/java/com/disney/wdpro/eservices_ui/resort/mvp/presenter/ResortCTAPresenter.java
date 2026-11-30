package com.disney.wdpro.eservices_ui.resort.mvp.presenter;

import com.disney.wdpro.eservices_ui.resort.mvp.view.ResortCTAView;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\t\b\u0001¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0006\u001a\u00020\u00072\u0006\u0010\u0004\u001a\u00020\u0005J\u0006\u0010\b\u001a\u00020\u0007R\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\t"}, d2 = {"Lcom/disney/wdpro/eservices_ui/resort/mvp/presenter/ResortCTAPresenter;", "", "<init>", "()V", "view", "Lcom/disney/wdpro/eservices_ui/resort/mvp/view/ResortCTAView;", "setView", "", "addPaddingCTA", "resort-ui_keyRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class ResortCTAPresenter {

    @Nullable
    private ResortCTAView view;

    @Inject
    public ResortCTAPresenter() {
    }

    public final void addPaddingCTA() {
        ResortCTAView resortCTAView = this.view;
        if (resortCTAView != null) {
            resortCTAView.addPadding();
        }
    }

    public final void setView(@NotNull ResortCTAView view) {
        Intrinsics.checkNotNullParameter(view, "view");
        this.view = view;
    }
}
