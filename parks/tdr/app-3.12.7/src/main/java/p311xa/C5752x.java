package p311xa;

import R7.StandbyPassAttraction;
import android.content.Context;
import java.util.Date;
import jp.tokyodisneyresort.portalapp.R$string;
import jp.tokyodisneyresort.portalapp.utils.O;
import p144kotlin.Metadata;
import p144kotlin.jvm.internal.C4448t;

/* JADX INFO: renamed from: xa.x, reason: case insensitive filesystem */
/* JADX INFO: compiled from: FastPassAttractionExt.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\u001a\u0019\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u0004\u0010\u0005\u001a\u0019\u0010\u0006\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u0006\u0010\u0005¨\u0006\u0007"}, d2 = {"LR7/s;", "Landroid/content/Context;", "context", "", "b", "(LR7/s;Landroid/content/Context;)Ljava/lang/String;", "a", "portalapp_v3.12.7_20261207_prdRelease"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class C5752x {
    public static final String a(StandbyPassAttraction standbyPassAttraction, Context context) {
        C4448t.f(standbyPassAttraction, "<this>");
        C4448t.f(context, "context");
        Date endAt = standbyPassAttraction.getEndAt();
        String string = context.getString(R$string.label_time);
        C4448t.e(string, "getString(...)");
        return O.a(endAt, string);
    }

    public static final String b(StandbyPassAttraction standbyPassAttraction, Context context) {
        C4448t.f(standbyPassAttraction, "<this>");
        C4448t.f(context, "context");
        Date startAt = standbyPassAttraction.getStartAt();
        String string = context.getString(R$string.label_time);
        C4448t.e(string, "getString(...)");
        return O.a(startAt, string);
    }
}
