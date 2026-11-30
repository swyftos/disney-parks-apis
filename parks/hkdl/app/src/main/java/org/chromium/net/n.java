package org.chromium.net;

import java.util.concurrent.RejectedExecutionException;

/* JADX INFO: loaded from: hkdl-dex\classes10.dex */
public final class n extends RejectedExecutionException {
    public n() {
        super("Inline execution is prohibited for this request");
    }
}
