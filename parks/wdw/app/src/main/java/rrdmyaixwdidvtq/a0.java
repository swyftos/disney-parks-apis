package rrdmyaixwdidvtq;

import android.annotation.SuppressLint;
import android.content.Context;
import android.provider.Settings;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.slf4j.Logger;

/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0000\u0018\u00002\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0001B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0015\u0010\u0007\u001a\u0004\u0018\u00010\u0002H\u0097@ø\u0001\u0000¢\u0006\u0004\b\u0007\u0010\bR\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\t\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\n"}, d2 = {"Lcom/inmobile/sse/core/ids/AndroidIdProvider;", "Lcom/inmobile/sse/datacollection/providers/SingleDatumProvider;", "", "Landroid/content/Context;", "appContext", "<init>", "(Landroid/content/Context;)V", "provide", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Landroid/content/Context;", "sse_stNormalRelease"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class a0 extends wr0.d<String> {
    public static int i = 68;
    public static int j = 0;
    public static int k = 1;
    public static int l = 2;

    @NotNull
    private final Context h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a0(@NotNull Context context) {
        super(a.b.a.j(), null, 2, null);
        Intrinsics.checkNotNullParameter(context, "appContext");
        this.h = context;
    }

    public static int i() {
        return 11;
    }

    @Override // wr0.d
    @SuppressLint({"HardwareIds"})
    @Nullable
    public Object f(@NotNull Continuation<? super String> continuation) {
        String string = Settings.Secure.getString(this.h.getContentResolver(), "android_id");
        if (string == null) {
            return null;
        }
        int i2 = i;
        if (((k + i2) * i2) % l != j) {
            i = i();
            j = i();
        }
        Locale locale = Locale.ROOT;
        Intrinsics.checkNotNullExpressionValue(locale, Logger.ROOT_LOGGER_NAME);
        String lowerCase = string.toLowerCase(locale);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "this as java.lang.String).toLowerCase(locale)");
        return lowerCase;
    }
}
