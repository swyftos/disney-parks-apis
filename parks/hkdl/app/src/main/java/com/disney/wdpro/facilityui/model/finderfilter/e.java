package com.disney.wdpro.facilityui.model.finderfilter;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\t\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\t\u0010\bJ\u0017\u0010\n\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\n\u0010\bJ\u0017\u0010\u000b\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u000b\u0010\b¨\u0006\f"}, d2 = {"Lcom/disney/wdpro/facilityui/model/finderfilter/e;", "", "<init>", "()V", "", "sessionKey", "", "d", "(Ljava/lang/String;)Z", "c", "a", "b", "facility-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class e {
    public static final e INSTANCE = new e();

    private e() {
    }

    public final boolean a(String sessionKey) {
        return (sessionKey == null || Intrinsics.areEqual(sessionKey, "generalDrawer") || Intrinsics.areEqual(sessionKey, "locationsGroupKey")) ? false : true;
    }

    public final boolean b(String sessionKey) {
        return c(sessionKey) || a(sessionKey);
    }

    public final boolean c(String sessionKey) {
        return Intrinsics.areEqual(sessionKey, "locationsGroupKey");
    }

    public final boolean d(String sessionKey) {
        return sessionKey == null;
    }
}
