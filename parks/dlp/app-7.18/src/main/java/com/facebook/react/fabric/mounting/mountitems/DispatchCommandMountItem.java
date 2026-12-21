package com.facebook.react.fabric.mounting.mountitems;

import androidx.annotation.UiThread;
import kotlin.Metadata;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes3.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\b&\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0006\u001a\u00020\u0007H\u0007J\b\u0010\b\u001a\u00020\u0005H\u0007R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\t"}, d2 = {"Lcom/facebook/react/fabric/mounting/mountitems/DispatchCommandMountItem;", "Lcom/facebook/react/fabric/mounting/mountitems/MountItem;", "<init>", "()V", "numRetries", "", "incrementRetries", "", "getRetries", "ReactAndroid_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public abstract class DispatchCommandMountItem implements MountItem {
    private int numRetries;

    @UiThread
    public final void incrementRetries() {
        this.numRetries++;
    }

    @UiThread
    /* JADX INFO: renamed from: getRetries, reason: from getter */
    public final int getNumRetries() {
        return this.numRetries;
    }
}
