package org.picocontainer.behaviors;

import org.picocontainer.ComponentAdapter;
import org.picocontainer.references.ThreadLocalReference;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes7.dex */
public final class ThreadCached<T> extends Stored<T> {
    public ThreadCached(ComponentAdapter<T> componentAdapter) {
        super(componentAdapter, new ThreadLocalReference());
    }

    @Override // org.picocontainer.behaviors.Stored, org.picocontainer.ComponentAdapter
    public String getDescriptor() {
        return "ThreadCached" + getLifecycleDescriptor();
    }
}
