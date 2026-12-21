package org.picocontainer.behaviors;

import org.picocontainer.ComponentAdapter;
import org.picocontainer.ObjectReference;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes7.dex */
public class Behavior {
    public static final org.picocontainer.Behavior cached(ComponentAdapter componentAdapter) {
        return new Cached(componentAdapter);
    }

    public static final org.picocontainer.Behavior cached(ComponentAdapter componentAdapter, ObjectReference objectReference) {
        return new Cached(componentAdapter, objectReference);
    }

    public static final org.picocontainer.Behavior decorated(ComponentAdapter componentAdapter, Decorated.Decorator decorator) {
        return new Decorated(componentAdapter, decorator);
    }
}
