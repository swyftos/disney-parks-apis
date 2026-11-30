package com.disney.wdpro.park.dashboard;

import android.content.Context;
import javax.inject.Inject;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes21.dex */
@Singleton
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\r\u0010\t\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ\r\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\f\u0010\rR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u000eR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u000fR\u0014\u0010\u0011\u001a\u00020\u00108\u0002X\u0082D¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, d2 = {"Lcom/disney/wdpro/park/dashboard/a1;", "", "Landroid/content/Context;", "context", "Lcom/disney/wdpro/commons/n;", "parkAppConfiguration", "<init>", "(Landroid/content/Context;Lcom/disney/wdpro/commons/n;)V", "", "a", "()Z", "", "b", "()V", "Landroid/content/Context;", "Lcom/disney/wdpro/commons/n;", "", "STARTUP_SEQUENCE_VERSION", "Ljava/lang/String;", "park-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class a1 {
    public static final int $stable = 8;

    @NotNull
    private final String STARTUP_SEQUENCE_VERSION;

    @NotNull
    private final Context context;

    @NotNull
    private final com.disney.wdpro.commons.n parkAppConfiguration;

    @Inject
    public a1(@NotNull Context context, @NotNull com.disney.wdpro.commons.n nVar) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(nVar, "parkAppConfiguration");
        this.context = context;
        this.parkAppConfiguration = nVar;
        this.STARTUP_SEQUENCE_VERSION = "startup_messages_sequence_version";
    }

    public final boolean a() {
        int iH = com.disney.wdpro.commons.utils.x.h(this.context, this.STARTUP_SEQUENCE_VERSION, -1);
        return iH == -1 || iH < this.parkAppConfiguration.e();
    }

    public final void b() {
        com.disney.wdpro.commons.utils.x.o(this.context, this.STARTUP_SEQUENCE_VERSION, this.parkAppConfiguration.e());
    }
}
