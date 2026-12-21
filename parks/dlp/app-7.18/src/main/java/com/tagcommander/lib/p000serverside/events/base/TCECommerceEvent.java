package com.tagcommander.lib.p000serverside.events.base;

import com.tagcommander.lib.p000serverside.schemas.TCItem;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes4.dex */
public class TCECommerceEvent extends TCEvent {
    public String currency;
    public List<TCItem> items = new ArrayList();

    @Override // com.tagcommander.lib.p000serverside.events.base.TCEvent
    public boolean verifyEvent() {
        return true;
    }

    protected TCECommerceEvent() {
    }
}
