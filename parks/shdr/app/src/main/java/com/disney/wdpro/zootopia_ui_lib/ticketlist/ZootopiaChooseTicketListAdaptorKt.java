package com.disney.wdpro.zootopia_ui_lib.ticketlist;

import com.disney.wdpro.zootopia_ui_lib.model.ticketlist.ZootopiaTicketListItemModel;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\n\u0010\u0000\u001a\u00020\u0001*\u00020\u0002\"\u0015\u0010\u0003\u001a\u00020\u0001*\u00020\u00048F¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"toCreatePartyViewTypeWrapper", "Lcom/disney/wdpro/zootopia_ui_lib/ticketlist/CreatePartyViewTypeWrapper;", "", "viewTypeWrapper", "Lcom/disney/wdpro/zootopia_ui_lib/model/ticketlist/ZootopiaTicketListItemModel;", "getViewTypeWrapper", "(Lcom/disney/wdpro/zootopia_ui_lib/model/ticketlist/ZootopiaTicketListItemModel;)Lcom/disney/wdpro/zootopia_ui_lib/ticketlist/CreatePartyViewTypeWrapper;", "zootopia-ui-lib_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class ZootopiaChooseTicketListAdaptorKt {
    public static final CreatePartyViewTypeWrapper getViewTypeWrapper(ZootopiaTicketListItemModel zootopiaTicketListItemModel) {
        Intrinsics.checkNotNullParameter(zootopiaTicketListItemModel, "<this>");
        if (zootopiaTicketListItemModel instanceof ZootopiaTicketListItemModel.BindTicket) {
            return CreatePartyViewTypeWrapper.LinkTicket;
        }
        if (zootopiaTicketListItemModel instanceof ZootopiaTicketListItemModel.Normal) {
            return CreatePartyViewTypeWrapper.Normal;
        }
        if (zootopiaTicketListItemModel instanceof ZootopiaTicketListItemModel.NotInPark) {
            return CreatePartyViewTypeWrapper.NotInPark;
        }
        if (zootopiaTicketListItemModel instanceof ZootopiaTicketListItemModel.NoData) {
            return CreatePartyViewTypeWrapper.NoData;
        }
        throw new NoWhenBranchMatchedException();
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0017  */
    /* JADX WARN: Code duplicated, block: B:12:0x001a A[RETURN] */
    public static final CreatePartyViewTypeWrapper toCreatePartyViewTypeWrapper(int i) {
        for (CreatePartyViewTypeWrapper createPartyViewTypeWrapper : CreatePartyViewTypeWrapper.values()) {
            if (i == createPartyViewTypeWrapper.getValue()) {
                if (createPartyViewTypeWrapper == null) {
                    return CreatePartyViewTypeWrapper.Normal;
                }
                return createPartyViewTypeWrapper;
            }
        }
        createPartyViewTypeWrapper = null;
        if (createPartyViewTypeWrapper == null) {
            return CreatePartyViewTypeWrapper.Normal;
        }
        return createPartyViewTypeWrapper;
    }
}
