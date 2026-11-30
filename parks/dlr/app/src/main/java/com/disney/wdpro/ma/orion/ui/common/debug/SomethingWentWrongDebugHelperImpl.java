package com.disney.wdpro.ma.orion.ui.common.debug;

import com.disney.wdpro.analytics.o;
import javax.inject.Inject;
import kotlin.ExceptionsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\nR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u000b\u001a\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/common/debug/SomethingWentWrongDebugHelperImpl;", "Lcom/disney/wdpro/ma/orion/ui/common/debug/SomethingWentWrongDebugHelper;", "Lcom/disney/wdpro/analytics/o;", "crashHelper", "<init>", "(Lcom/disney/wdpro/analytics/o;)V", "Lcom/disney/wdpro/ma/orion/ui/common/debug/SomethingWentWrongDebugHelper$DebugInfo;", "info", "", "log", "(Lcom/disney/wdpro/ma/orion/ui/common/debug/SomethingWentWrongDebugHelper$DebugInfo;)V", "Lcom/disney/wdpro/analytics/o;", "getCrashHelper", "()Lcom/disney/wdpro/analytics/o;", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class SomethingWentWrongDebugHelperImpl implements SomethingWentWrongDebugHelper {
    public static final int $stable = 8;

    @NotNull
    private final o crashHelper;

    @Inject
    public SomethingWentWrongDebugHelperImpl(@NotNull o oVar) {
        Intrinsics.checkNotNullParameter(oVar, "crashHelper");
        this.crashHelper = oVar;
    }

    @NotNull
    public final o getCrashHelper() {
        return this.crashHelper;
    }

    @Override // com.disney.wdpro.ma.orion.ui.common.debug.SomethingWentWrongDebugHelper
    public void log(@NotNull SomethingWentWrongDebugHelper.DebugInfo info) {
        Exception exc;
        Intrinsics.checkNotNullParameter(info, "info");
        o oVar = this.crashHelper;
        Throwable throwable = info.getThrowable();
        if (throwable instanceof Exception) {
            exc = (Exception) throwable;
        } else {
            exc = new Exception("Something Went Wrong: " + throwable.getMessage() + "\n" + ExceptionsKt.stackTraceToString(throwable));
        }
        oVar.recordHandledException(exc);
    }
}
