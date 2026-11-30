package com.disney.wdpro.ma.support.navigation;

import kotlin.Metadata;
import kotlin.Pair;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes18.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0016\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J2\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u0002H\u0006\u0012\u0004\u0012\u0002H\u00070\u0005\"\u0004\b\u0000\u0010\u0006\"\u0004\b\u0001\u0010\u0007*\u0002H\u00062\u0006\u0010\b\u001a\u0002H\u0007H\u0084\u0004¢\u0006\u0002\u0010\tJ2\u0010\n\u001a\u000e\u0012\u0004\u0012\u0002H\u0006\u0012\u0004\u0012\u0002H\u00070\u0005\"\u0004\b\u0000\u0010\u0006\"\u0004\b\u0001\u0010\u0007*\u0002H\u00062\u0006\u0010\b\u001a\u0002H\u0007H\u0084\u0004¢\u0006\u0002\u0010\t¨\u0006\u000b"}, d2 = {"Lcom/disney/wdpro/ma/support/navigation/MANavigationPathInfixes;", "", "<init>", "()V", "moveTo", "Lcom/disney/wdpro/ma/support/navigation/MANavigationDirection;", "A", "B", "that", "(Ljava/lang/Object;Ljava/lang/Object;)Lcom/disney/wdpro/ma/support/navigation/MANavigationDirection;", "backTo", "ma-navigation_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public class MANavigationPathInfixes {
    @NotNull
    protected final <A, B> MANavigationDirection<A, B> backTo(A a, B b) {
        return new MANavigationDirection<>(MANavigationDirectionType.BACKWARD, new Pair(a, b));
    }

    @NotNull
    protected final <A, B> MANavigationDirection<A, B> moveTo(A a, B b) {
        return new MANavigationDirection<>(MANavigationDirectionType.FORWARD, new Pair(a, b));
    }
}
