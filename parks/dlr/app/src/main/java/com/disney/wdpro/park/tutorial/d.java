package com.disney.wdpro.park.tutorial;

import android.os.Build;
import javax.inject.Inject;
import kotlin.Metadata;

/* JADX INFO: loaded from: dlr-dex\classes21.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0017¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lcom/disney/wdpro/park/tutorial/d;", "Lcom/disney/wdpro/park/tutorial/f;", "<init>", "()V", "", "a", "()Z", "park-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class d implements f {
    public static final int $stable = 0;

    @Inject
    public d() {
    }

    @Override // com.disney.wdpro.park.tutorial.f
    public boolean a() {
        return Build.VERSION.SDK_INT >= 33;
    }
}
