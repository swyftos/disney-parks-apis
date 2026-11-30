package com.disney.wdpro.mmdp.partyselection.adapter;

/* JADX INFO: loaded from: dlr-dex\classes20.dex */
public final /* synthetic */ class k implements Runnable {
    public final /* synthetic */ GuestSelectionRowDA.ViewHolder a;

    public /* synthetic */ k(GuestSelectionRowDA.ViewHolder viewHolder) {
        this.a = viewHolder;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.a.onAnimationEnd();
    }
}
