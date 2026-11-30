package com.disney.wdpro.dash.userEvent;

import com.disney.wdpro.commons.x;
import com.disney.wdpro.dine.util.DineCrashHelper;
import javax.inject.Inject;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
@Singleton
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\t¨\u0006\n"}, d2 = {"Lcom/disney/wdpro/dash/userEvent/m;", "Lcom/disney/wdpro/dash/userEvent/l;", "Lcom/disney/wdpro/commons/x;", DineCrashHelper.DINE_RESERVATION_TIME, "<init>", "(Lcom/disney/wdpro/commons/x;)V", "", "a", "()Ljava/lang/String;", "Lcom/disney/wdpro/commons/x;", "dash-android_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class m implements l {

    @NotNull
    private final x time;

    @Inject
    public m(@NotNull x xVar) {
        Intrinsics.checkNotNullParameter(xVar, DineCrashHelper.DINE_RESERVATION_TIME);
        this.time = xVar;
    }

    @Override // com.disney.wdpro.dash.userEvent.l
    @NotNull
    public String a() {
        String str = this.time.H().format(this.time.i().getTime());
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        return str;
    }
}
