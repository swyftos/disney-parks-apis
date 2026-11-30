package com.disney.wdpro.commerce.admissionsoverview.mvp.presenters;

import com.disney.wdpro.commerce.admissionsoverview.mvp.views.BaseView;
import com.google.common.base.s;
import com.squareup.otto.Bus;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes31.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\b&\u0018\u0000*\n\b\u0000\u0010\u0001*\u0004\u0018\u00010\u00022\u00020\u0003B\u0011\b\u0000\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0013\u0010\u0010\u001a\u00020\u00112\u0006\u0010\b\u001a\u00028\u0000¢\u0006\u0002\u0010\fJ\u0006\u0010\u0012\u001a\u00020\u0011R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u001e\u0010\b\u001a\u0004\u0018\u00018\u0000X\u0080\u000e¢\u0006\u0010\n\u0002\u0010\r\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u0013\u001a\u00020\u000f8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0016"}, d2 = {"Lcom/disney/wdpro/commerce/admissionsoverview/mvp/presenters/BasePresenter;", "BV", "Lcom/disney/wdpro/commerce/admissionsoverview/mvp/views/BaseView;", "", "bus", "Lcom/squareup/otto/Bus;", "<init>", "(Lcom/squareup/otto/Bus;)V", "view", "getView$admissions_overview_commerce_ui_release", "()Lcom/disney/wdpro/commerce/admissionsoverview/mvp/views/BaseView;", "setView$admissions_overview_commerce_ui_release", "(Lcom/disney/wdpro/commerce/admissionsoverview/mvp/views/BaseView;)V", "Lcom/disney/wdpro/commerce/admissionsoverview/mvp/views/BaseView;", "isBusRegistered", "", "attachView", "", "detachView", "isViewAttached", "isViewAttached$admissions_overview_commerce_ui_release", "()Z", "admissions-overview-commerce-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public abstract class BasePresenter<BV extends BaseView> {

    @NotNull
    private final Bus bus;
    private boolean isBusRegistered;

    @Nullable
    private BV view;

    public BasePresenter(@NotNull Bus bus) {
        Intrinsics.checkNotNullParameter(bus, "bus");
        this.bus = bus;
    }

    public final void attachView(BV view) {
        s.u(view, "view to be attached must not be null", new Object[0]);
        if (!this.isBusRegistered) {
            this.bus.register(this);
            this.isBusRegistered = true;
        }
        this.view = view;
    }

    public final void detachView() {
        if (this.isBusRegistered) {
            this.bus.unregister(this);
            this.isBusRegistered = false;
        }
        this.view = null;
    }

    @Nullable
    public final BV getView$admissions_overview_commerce_ui_release() {
        return this.view;
    }

    public final boolean isViewAttached$admissions_overview_commerce_ui_release() {
        return this.view != null;
    }

    public final void setView$admissions_overview_commerce_ui_release(@Nullable BV bv2) {
        this.view = bv2;
    }
}
