package com.disney.wdpro.tangram.structure.card;

import com.disney.wdpro.tangram.core.adapter.GroupBasicAdapter;
import com.disney.wdpro.tangram.core.service.ServiceManager;
import com.disney.wdpro.tangram.dataparser.concrete.Card;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\b&\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0004\u001a\u00020\u0005H\u0016¨\u0006\u0006"}, d2 = {"Lcom/disney/wdpro/tangram/structure/card/BaseNestedCard;", "Lcom/disney/wdpro/tangram/dataparser/concrete/Card;", "<init>", "()V", "notifyDataChange", "", "tangram_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public abstract class BaseNestedCard extends Card {
    @Override // com.disney.wdpro.tangram.dataparser.concrete.Card
    public void notifyDataChange() {
        ServiceManager serviceManager = getServiceManager();
        Intrinsics.checkNotNull(serviceManager);
        GroupBasicAdapter groupBasicAdapter = (GroupBasicAdapter) serviceManager.getService(GroupBasicAdapter.class);
        if (groupBasicAdapter == null) {
            throw new RuntimeException("Muster register GroupBasicAdapter first");
        }
        Integer num = (Integer) groupBasicAdapter.getCardRangeForCard(this).getLower();
        if (num.intValue() < 0) {
            super.notifyDataChange();
        } else {
            Intrinsics.checkNotNull(num);
            groupBasicAdapter.notifyItemChanged(num.intValue());
        }
    }
}
