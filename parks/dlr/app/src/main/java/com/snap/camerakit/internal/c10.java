package com.snap.camerakit.internal;

import java.util.Random;
import java.util.UUID;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public abstract class c10 {
    public static final Random a = new Random();

    public static UUID a() {
        Random random = a;
        return new UUID(random.nextLong(), random.nextLong());
    }
}
