package jp.tokyodisneyresort.portalapp.utils;

import android.content.Context;
import p144kotlin.Metadata;
import p144kotlin.jvm.internal.C4448t;

/* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.utils.t, reason: case insensitive filesystem */
/* JADX INFO: compiled from: DimensionUtil.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0007\u001a\u001f\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\u0007¢\u0006\u0004\b\u0005\u0010\u0006\u001a\u001d\u0010\b\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0007\u001a\u00020\u0004¢\u0006\u0004\b\b\u0010\t\u001a\u001d\u0010\n\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0007\u001a\u00020\u0004¢\u0006\u0004\b\n\u0010\t¨\u0006\u000b"}, d2 = {"Landroid/content/Context;", "context", "", "dp", "", "c", "(Landroid/content/Context;I)F", "centiMeter", "a", "(Landroid/content/Context;F)I", "b", "portalapp_v3.12.7_20261207_prdRelease"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class C4390t {
    public static final int a(Context context, float f10) {
        C4448t.f(context, "context");
        return (int) ((context.getResources().getDisplayMetrics().xdpi / 2.54f) * f10);
    }

    public static final int b(Context context, float f10) {
        C4448t.f(context, "context");
        return (int) ((context.getResources().getDisplayMetrics().ydpi / 2.54f) * f10);
    }

    public static final float c(Context context, int i10) {
        C4448t.f(context, "context");
        return context.getResources().getDisplayMetrics().density * i10;
    }
}
