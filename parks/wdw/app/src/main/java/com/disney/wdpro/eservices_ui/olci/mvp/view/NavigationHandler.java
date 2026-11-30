package com.disney.wdpro.eservices_ui.olci.mvp.view;

import com.disney.wdpro.facilityui.fragments.detail.n;
import gp.x;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\u0007\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0005H&¢\u0006\u0004\b\u0007\u0010\b¨\u0006\tÀ\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/eservices_ui/olci/mvp/view/NavigationHandler;", "", "", "navigateToLoginScreen", "()V", "Lgp/x;", n.FACILITY_PARAM, "navigateToFacility", "(Lgp/x;)V", "resort-olci_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface NavigationHandler {
    void navigateToFacility(@NotNull x facility);

    void navigateToLoginScreen();
}
