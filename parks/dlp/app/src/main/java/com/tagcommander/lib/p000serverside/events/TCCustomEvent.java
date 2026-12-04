package com.tagcommander.lib.p000serverside.events;

import com.tagcommander.lib.p000serverside.events.base.TCEvent;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\dlp-dex\classes4.dex */
public class TCCustomEvent extends TCEvent {
    public TCCustomEvent(String str) {
        this.name = str;
    }

    @Override // com.tagcommander.lib.p000serverside.events.base.TCEvent
    public boolean verifyEvent() {
        return testString(this.name);
    }
}
