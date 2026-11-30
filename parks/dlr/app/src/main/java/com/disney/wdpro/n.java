package com.disney.wdpro;

import com.disney.wdpro.aligator.IntentNavigationEntry;
import com.disney.wdpro.aligator.NavigationEntry;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
public class n {
    private NavigationEntry ticketAndPassesNavigationEntry;

    class a implements m {
        a() {
        }

        @Override // com.disney.wdpro.m
        public NavigationEntry getTicketAndPassesNavigationEntry() {
            return n.this.ticketAndPassesNavigationEntry;
        }
    }

    public m b() {
        return new a();
    }

    public n c(IntentNavigationEntry intentNavigationEntry) {
        this.ticketAndPassesNavigationEntry = intentNavigationEntry;
        return this;
    }
}
