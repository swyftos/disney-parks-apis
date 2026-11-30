package org.chromium.net;

import java.util.concurrent.RejectedExecutionException;

/* JADX INFO: loaded from: dlr-dex\classes11.dex */
public final class n extends RejectedExecutionException {
    public n() {
        super("Inline execution is prohibited for this request");
    }
}
