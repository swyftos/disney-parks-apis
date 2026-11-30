package com.disney.wdpro.tangram.dataparser.concrete;

import com.disney.wdpro.tangram.TangramBuilder;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
public abstract class ComponentLifecycle {
    public AtomicBoolean mIsActivated = new AtomicBoolean(false);

    public void added() {
        if (this.mIsActivated.get() && TangramBuilder.isPrintLog()) {
            throw new IllegalStateException("Component can not be added more than once");
        }
        if (this.mIsActivated.compareAndSet(false, true)) {
            onAdded();
        }
    }

    protected void onAdded() {
    }

    protected void onRemoved() {
    }

    public void removed() {
        if (!this.mIsActivated.get() && TangramBuilder.isPrintLog()) {
            throw new IllegalStateException("Component can not be removed more than once");
        }
        if (this.mIsActivated.compareAndSet(true, false)) {
            onRemoved();
        }
    }
}
