package p270u8;

import Ka.a;
import Ka.l;
import Z7.e;
import p144kotlin.Metadata;
import p144kotlin.jvm.internal.C4448t;
import p337za.G;

/* JADX INFO: renamed from: u8.a, reason: from Kotlin metadata */
/* JADX INFO: compiled from: ParkSelectVideoDownloadPlan.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a1\u0010\u0006\u001a\u00020\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u00002\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00040\u0003H\u0000¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lkotlin/Function0;", "LZ7/e;", "dayNightProvider", "Lkotlin/Function1;", "Lza/G;", "saveDayNight", "a", "(LKa/a;LKa/l;)LZ7/e;", "portalapp_v3.12.7_20261207_prdRelease"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class Function0 {
    public static final e a(a<? extends e> dayNightProvider, l<? super e, G> saveDayNight) {
        C4448t.f(dayNightProvider, "dayNightProvider");
        C4448t.f(saveDayNight, "saveDayNight");
        e eVarInvoke = dayNightProvider.invoke();
        saveDayNight.invoke(eVarInvoke);
        return eVarInvoke;
    }
}
