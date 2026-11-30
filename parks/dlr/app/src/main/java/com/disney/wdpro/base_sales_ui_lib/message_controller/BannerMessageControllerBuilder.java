package com.disney.wdpro.base_sales_ui_lib.message_controller;

/* JADX INFO: loaded from: dlr-dex\classes30.dex */
public class BannerMessageControllerBuilder extends MessageControllerBuilder {
    @Override // com.disney.wdpro.base_sales_ui_lib.message_controller.MessageControllerBuilder
    protected MessageController createMessageController() {
        return new BannerDialogImpl(this);
    }
}
