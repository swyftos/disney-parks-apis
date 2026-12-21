package com.disney.wdpro.profile_ui.mvp;

import com.couchbase.lite.internal.core.C4Constants;
import com.disney.wdpro.profile_ui.mvp.BaseView;
import com.squareup.otto.Bus;
import kotlin.Metadata;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: BasePresenter.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\b\b\u0016\u0018\u0000*\b\b\u0000\u0010\u0001*\u00020\u00022\u00020\u0003B\u000f\b\u0004\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\u0013\u0010\f\u001a\u00020\r2\u0006\u0010\n\u001a\u00028\u0000¢\u0006\u0002\u0010\u000eJ\b\u0010\u000f\u001a\u00020\rH\u0016J\b\u0010\u0010\u001a\u00020\rH\u0016J\b\u0010\u0011\u001a\u00020\rH\u0016J\b\u0010\u0012\u001a\u00020\rH\u0016J\u0012\u0010\u0013\u001a\u00020\r*\u00020\u00052\u0006\u0010\u0014\u001a\u00020\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\u0007\u001a\u00020\b8F¢\u0006\u0006\u001a\u0004\b\u0007\u0010\tR\u0016\u0010\n\u001a\u0004\u0018\u00018\u00008\u0004@\u0004X\u0085\u000e¢\u0006\u0004\n\u0002\u0010\u000b¨\u0006\u0015"}, d2 = {"Lcom/disney/wdpro/profile_ui/mvp/BasePresenter;", "BV", "Lcom/disney/wdpro/profile_ui/mvp/BaseView;", "", "bus", "Lcom/squareup/otto/Bus;", "(Lcom/squareup/otto/Bus;)V", "isViewAttached", "", "()Z", "view", "Lcom/disney/wdpro/profile_ui/mvp/BaseView;", "attachView", "", "(Lcom/disney/wdpro/profile_ui/mvp/BaseView;)V", "detachView", "init", "register", "unregister", "registerSafely", "objects", "profile-ui_release"}, k = 1, mv = {1, 8, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public class BasePresenter<BV extends BaseView> {
    private final Bus bus;

    @JvmField
    protected BV view;

    protected BasePresenter(Bus bus) {
        Intrinsics.checkNotNullParameter(bus, "bus");
        this.bus = bus;
    }

    public final boolean isViewAttached() {
        return this.view != null;
    }

    public void init() {
        isViewAttached();
    }

    public final void attachView(BV view) {
        Intrinsics.checkNotNullParameter(view, "view");
        this.view = view;
    }

    public void detachView() {
        this.view = null;
    }

    public void register() {
        registerSafely(this.bus, this);
    }

    public void unregister() {
        this.bus.unregister(this);
    }

    public final void registerSafely(Bus bus, Object obj) {
        Intrinsics.checkNotNullParameter(bus, "<this>");
        Intrinsics.checkNotNullParameter(obj, "objects");
        try {
            bus.register(obj);
        } catch (IllegalArgumentException e) {
            String message = e.getMessage();
            if (message == null || !StringsKt.contains(message, "Object already registered", true)) {
                throw e;
            }
        }
    }
}
