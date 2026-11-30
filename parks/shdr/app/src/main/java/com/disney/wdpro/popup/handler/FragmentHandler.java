package com.disney.wdpro.popup.handler;

import android.app.Activity;
import android.content.ComponentCallbacks2;
import android.content.Context;
import com.disney.wdpro.commons.di.CommonsComponentProvider;
import com.disney.wdpro.popup.events.TabSelectedEvent;
import com.disney.wdpro.popup.viewmodel.PopupViewModel;
import com.squareup.otto.StickyEventBus;
import com.squareup.otto.Subscribe;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public class FragmentHandler extends AbsHandler {
    private StickyEventBus bus;
    private final PopupViewModel viewModel;

    public FragmentHandler(PopupViewModel popupViewModel) {
        this.viewModel = popupViewModel;
    }

    @Override // com.disney.wdpro.popup.handler.AbsHandler
    public void handle(Context context) {
        if (context instanceof Activity) {
            ComponentCallbacks2 application = ((Activity) context).getApplication();
            if (application instanceof CommonsComponentProvider) {
                StickyEventBus stickyEventBus = ((CommonsComponentProvider) application).getCommonsComponent().getStickyEventBus();
                this.bus = stickyEventBus;
                stickyEventBus.register(this);
            }
        }
        if (getNext() != null) {
            getNext().handle(context);
        }
    }

    @Subscribe
    public void onTabSelectedEvent(TabSelectedEvent tabSelectedEvent) {
        this.viewModel.updateCardVisible(tabSelectedEvent.getOldPos(), tabSelectedEvent.getNewPos());
    }

    @Override // com.disney.wdpro.popup.handler.AbsHandler
    public void unHandle(Context context) {
        StickyEventBus stickyEventBus = this.bus;
        if (stickyEventBus != null) {
            try {
                stickyEventBus.unregister(this);
            } catch (Throwable th) {
                th.printStackTrace();
            }
        }
        if (getNext() != null) {
            getNext().unHandle(context);
        }
    }
}
