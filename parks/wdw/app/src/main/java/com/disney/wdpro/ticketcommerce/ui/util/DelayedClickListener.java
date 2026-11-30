package com.disney.wdpro.ticketcommerce.ui.util;

import android.view.View;

/* JADX INFO: loaded from: classes28.dex */
public abstract class DelayedClickListener implements View.OnClickListener {
    private boolean canExecute = true;
    private long delayTime;

    public DelayedClickListener(long j) {
        this.delayTime = j;
    }

    protected abstract void fireAction(View view);

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        if (this.canExecute) {
            this.canExecute = false;
            fireAction(view);
            new Thread() { // from class: com.disney.wdpro.ticketcommerce.ui.util.DelayedClickListener.1
                @Override // java.lang.Thread, java.lang.Runnable
                public void run() {
                    super.run();
                    try {
                        Thread.sleep(DelayedClickListener.this.delayTime);
                        DelayedClickListener.this.canExecute = true;
                    } catch (InterruptedException e) {
                        e.printStackTrace();
                    }
                }
            }.start();
        }
    }
}
