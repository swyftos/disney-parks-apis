package com.snap.camerakit.internal;

import java.util.TimeZone;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class ob0 extends ec2 implements hc {
    public static final ob0 b = new ob0();

    public ob0() {
        super(0);
    }

    @Override // com.snap.camerakit.internal.hc
    public final Object a() {
        return TimeZone.getDefault().getID();
    }
}
