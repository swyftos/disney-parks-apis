package com.disney.wdpro.facilityui.model.finderfilter;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes35.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\t\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\t\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\t\u0010\bJ\u0017\u0010\n\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\n\u0010\bJ\u0017\u0010\u000b\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u000b\u0010\bR\u0014\u0010\f\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\f\u0010\rR\u0014\u0010\u000e\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u000e\u0010\r¨\u0006\u000f"}, d2 = {"Lcom/disney/wdpro/facilityui/model/finderfilter/e;", "", "<init>", "()V", "", "sessionKey", "", "d", "(Ljava/lang/String;)Z", "c", "a", "b", "GENERAL_DRAWER", "Ljava/lang/String;", "LOCATIONS_GROUP", "facility-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class e {

    @NotNull
    public static final String GENERAL_DRAWER = "generalDrawer";

    @NotNull
    public static final e INSTANCE = new e();

    @NotNull
    public static final String LOCATIONS_GROUP = "locationsGroupKey";

    private e() {
    }

    public final boolean a(@Nullable String sessionKey) {
        return (sessionKey == null || Intrinsics.areEqual(sessionKey, GENERAL_DRAWER) || Intrinsics.areEqual(sessionKey, LOCATIONS_GROUP)) ? false : true;
    }

    public final boolean b(@Nullable String sessionKey) {
        return c(sessionKey) || a(sessionKey);
    }

    public final boolean c(@Nullable String sessionKey) {
        return Intrinsics.areEqual(sessionKey, LOCATIONS_GROUP);
    }

    public final boolean d(@Nullable String sessionKey) {
        return sessionKey == null;
    }
}
