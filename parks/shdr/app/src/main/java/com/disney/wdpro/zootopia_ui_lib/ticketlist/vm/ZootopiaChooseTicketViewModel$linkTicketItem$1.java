package com.disney.wdpro.zootopia_ui_lib.ticketlist.vm;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
@Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
/* synthetic */ class ZootopiaChooseTicketViewModel$linkTicketItem$1 extends FunctionReferenceImpl implements Function0 {
    ZootopiaChooseTicketViewModel$linkTicketItem$1(Object obj) {
        super(0, obj, ZootopiaChooseTicketViewModel.class, "onClickLinkTicketWithHintDialog", "onClickLinkTicketWithHintDialog()V", 0);
    }

    @Override // kotlin.jvm.functions.Function0
    /* JADX INFO: renamed from: invoke */
    public /* bridge */ /* synthetic */ Object mo3339invoke() {
        m3167invoke();
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
    public final void m3167invoke() {
        ((ZootopiaChooseTicketViewModel) this.receiver).onClickLinkTicketWithHintDialog();
    }
}
