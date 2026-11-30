package com.snap.camerakit.internal;

import java.util.concurrent.atomic.AtomicReference;
import java.util.logging.Level;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public abstract class pk1 {
    public static final lu1 a;

    static {
        lu1 dy5Var;
        AtomicReference atomicReference = new AtomicReference();
        try {
            dy5Var = (lu1) Class.forName("io.grpc.override.ContextStorageOverride").asSubclass(lu1.class).getConstructor(null).newInstance(null);
        } catch (ClassNotFoundException e) {
            atomicReference.set(e);
            dy5Var = new dy5();
        } catch (Exception e2) {
            throw new RuntimeException("Storage override failed to initialize", e2);
        }
        a = dy5Var;
        Throwable th = (Throwable) atomicReference.get();
        if (th != null) {
            x42.a.log(Level.FINE, "Storage override doesn't exist. Using default", th);
        }
    }
}
