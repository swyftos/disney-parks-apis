package jy;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0001¢\u0006\u0004\b\u0007\u0010\bR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\t¨\u0006\n"}, d2 = {"Ljy/a;", "", "Landroidx/appcompat/app/d;", "activity", "<init>", "(Landroidx/appcompat/app/d;)V", "Lcom/disney/wdpro/hawkeye/headless/nfc/b;", "a", "()Lcom/disney/wdpro/hawkeye/headless/nfc/b;", "Landroidx/appcompat/app/d;", "hawkeye-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class a {
    public static final int $stable = 8;

    @NotNull
    private final androidx.appcompat.app.d activity;

    public a(@NotNull androidx.appcompat.app.d dVar) {
        Intrinsics.checkNotNullParameter(dVar, "activity");
        this.activity = dVar;
    }

    @NotNull
    public final com.disney.wdpro.hawkeye.headless.nfc.b a() {
        return new com.disney.wdpro.hawkeye.headless.nfc.c(this.activity, (com.disney.wdpro.hawkeye.headless.nfc.b.a) null, 2, (DefaultConstructorMarker) null);
    }
}
