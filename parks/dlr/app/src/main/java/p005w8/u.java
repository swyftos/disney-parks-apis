package p005w8;

import com.newrelic.agent.android.instrumentation.ComposeNavigationInstrumentationKt;
import kotlin.Metadata;
import kotlin.k1;
import kotlin.l2;
import kotlin.v1;
import n1.m;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes13.dex */
@Metadata(d1 = {"w8/y"}, d2 = {}, k = 4, mv = {2, 0, 0}, xi = 48)
public final class u {
    @NotNull
    public static final v1 a(@NotNull l2<? extends k1>[] l2VarArr, @Nullable m mVar, int i) {
        return ComposeNavigationInstrumentationKt.withNewRelicNavigationListener(y.h(l2VarArr, mVar, i), mVar, i);
    }
}
