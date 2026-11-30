package com.disney.wdpro.park.contentsquare;

import android.content.Context;
import javax.inject.Inject;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes21.dex */
@Singleton
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\b\b\u0007\u0018\u00002\u00020\u0001B\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\u0003J\u000f\u0010\n\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\n\u0010\u0003J\u000f\u0010\u000b\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u000b\u0010\u0003J\u0017\u0010\u000e\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u001f\u0010\u0012\u001a\u00020\u00062\u0006\u0010\u0010\u001a\u00020\f2\u0006\u0010\u0011\u001a\u00020\fH\u0016¢\u0006\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, d2 = {"Lcom/disney/wdpro/park/contentsquare/d;", "Lcom/disney/wdpro/park/contentsquare/c;", "<init>", "()V", "Landroid/content/Context;", "context", "", "a", "(Landroid/content/Context;)V", "stopTracking", "c", "d", "", "screenName", "send", "(Ljava/lang/String;)V", "key", "value", "b", "(Ljava/lang/String;Ljava/lang/String;)V", "park-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class d implements c {
    public static final int $stable = 0;

    @Inject
    public d() {
    }

    @Override // com.disney.wdpro.park.contentsquare.c
    public void a(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        uh.j.q(context);
    }

    @Override // com.disney.wdpro.park.contentsquare.c
    public void b(@NotNull String key, @NotNull String value) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(value, "value");
        uh.j.p(key, value);
    }

    @Override // com.disney.wdpro.park.contentsquare.c
    public void c() {
        uh.j.k();
    }

    @Override // com.disney.wdpro.park.contentsquare.c
    public void d() {
        uh.j.l();
    }

    @Override // com.disney.wdpro.park.contentsquare.c
    public void send(@NotNull String screenName) {
        Intrinsics.checkNotNullParameter(screenName, "screenName");
        uh.j.n(screenName);
    }

    @Override // com.disney.wdpro.park.contentsquare.c
    public void stopTracking() {
        uh.j.r();
    }
}
