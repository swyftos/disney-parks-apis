package com.disney.wdpro.zootopia_ui_lib.ticketlist.vm;

import dagger.internal.Factory;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
public final class ZootopiaChooseTicketSharedViewModel_Factory implements Factory {
    private static final ZootopiaChooseTicketSharedViewModel_Factory INSTANCE = new ZootopiaChooseTicketSharedViewModel_Factory();

    public static ZootopiaChooseTicketSharedViewModel_Factory create() {
        return INSTANCE;
    }

    public static ZootopiaChooseTicketSharedViewModel newZootopiaChooseTicketSharedViewModel() {
        return new ZootopiaChooseTicketSharedViewModel();
    }

    public static ZootopiaChooseTicketSharedViewModel provideInstance() {
        return new ZootopiaChooseTicketSharedViewModel();
    }

    @Override // javax.inject.Provider
    public ZootopiaChooseTicketSharedViewModel get() {
        return provideInstance();
    }
}
