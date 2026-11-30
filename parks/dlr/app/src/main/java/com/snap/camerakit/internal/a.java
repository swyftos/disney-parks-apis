package com.snap.camerakit.internal;

import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class a implements r8 {
    public static final a a = new a();

    @Override // com.snap.camerakit.internal.r8
    public final long a(TimeUnit timeUnit) {
        vc0.j(timeUnit, "timeUnit");
        return timeUnit.convert(System.currentTimeMillis(), TimeUnit.MILLISECONDS);
    }
}
