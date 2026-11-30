package com.disney.wdpro.ma.support.core.common;

import com.disney.wdpro.opp.dine.common.OppStringUtils;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes15.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\u0018\u0000 \u00042\u00020\u0001:\u0001\u0004B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, d2 = {"Lcom/disney/wdpro/ma/support/core/common/MAStackTraceAtCurrentLocation;", OppStringUtils.EMPTY_STRING, "<init>", "()V", "Companion", "ma-core_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class MAStackTraceAtCurrentLocation {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0003\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\u0004\u001a\u00020\u0005J\u0006\u0010\u0006\u001a\u00020\u0007¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/ma/support/core/common/MAStackTraceAtCurrentLocation$Companion;", OppStringUtils.EMPTY_STRING, "<init>", "()V", "get", OppStringUtils.EMPTY_STRING, "getThrowable", OppStringUtils.EMPTY_STRING, "ma-core_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final String get() {
            String string = Arrays.toString(Thread.currentThread().getStackTrace());
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            return string;
        }

        @NotNull
        public final Throwable getThrowable() {
            return new Throwable(get());
        }

        private Companion() {
        }
    }
}
