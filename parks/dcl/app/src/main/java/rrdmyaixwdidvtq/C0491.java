package rrdmyaixwdidvtq;

import android.annotation.SuppressLint;
import android.content.Context;
import android.provider.Settings;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: rrdmyaixwdidvtq.πλλλλππ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u00002\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0001B\r\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0002\u0010\u0005J\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0002H\u0097@ø\u0001\u0000¢\u0006\u0002\u0010\u0007R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\b"}, d2 = {"Lcom/inmobile/sse/core/ids/AndroidIdProvider;", "Lcom/inmobile/sse/datacollection/providers/SingleDatumProvider;", "", "appContext", "Landroid/content/Context;", "(Landroid/content/Context;)V", "provide", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "sse_stNormalRelease"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class C0491 extends AbstractC0306<String> {

    /* JADX INFO: renamed from: Ъ042A042A042A042A042AЪ, reason: contains not printable characters */
    public static int f3641042A042A042A042A042A = 0;

    /* JADX INFO: renamed from: Ъ042AЪЪЪЪ042A, reason: contains not printable characters */
    public static int f3642042A042A = 2;

    /* JADX INFO: renamed from: ЪЪ042A042A042A042AЪ, reason: contains not printable characters */
    public static int f3643042A042A042A042A = 68;

    /* JADX INFO: renamed from: ЪЪЪЪЪЪ042A, reason: contains not printable characters */
    public static int f3644042A = 1;

    /* JADX INFO: renamed from: Б0411БББББ, reason: contains not printable characters */
    private final Context f36450411;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0491(Context appContext) {
        super(C0291.C0293.f2743046304630463.m92810454(), null, 2, null);
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        this.f36450411 = appContext;
    }

    /* JADX INFO: renamed from: ЪЪ042AЪЪЪ042A, reason: contains not printable characters */
    public static int m10145042A042A() {
        return 11;
    }

    @Override // rrdmyaixwdidvtq.AbstractC0306
    @SuppressLint({"HardwareIds"})
    /* JADX INFO: renamed from: Ѥ0464046404640464ѤѤ */
    public Object mo92910464046404640464(Continuation<? super String> continuation) {
        String string = Settings.Secure.getString(this.f36450411.getContentResolver(), "android_id");
        if (string == null) {
            return null;
        }
        int i = f3643042A042A042A042A;
        if (((f3644042A + i) * i) % f3642042A042A != f3641042A042A042A042A042A) {
            f3643042A042A042A042A = m10145042A042A();
            f3641042A042A042A042A042A = m10145042A042A();
        }
        Locale ROOT = Locale.ROOT;
        Intrinsics.checkNotNullExpressionValue(ROOT, "ROOT");
        String lowerCase = string.toLowerCase(ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "this as java.lang.String).toLowerCase(locale)");
        return lowerCase;
    }
}
