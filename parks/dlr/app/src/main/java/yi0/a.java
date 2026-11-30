package yi0;

import android.os.Build;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes11.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000f\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003JZ\u0010\u000b\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u00042\u0006\u0010\u0006\u001a\u00020\u00052\u001c\u0010\t\u001a\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\b\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u00072\u001c\u0010\n\u001a\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\b\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0007H\u0087@¢\u0006\u0004\b\u000b\u0010\fR\u0014\u0010\u000f\u001a\u00020\u00058\u0002X\u0082D¢\u0006\u0006\n\u0004\b\r\u0010\u000eR(\u0010\u0016\u001a\u00020\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b\u0010\u0010\u000e\u0012\u0004\b\u0015\u0010\u0003\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014¨\u0006\u0017"}, d2 = {"Lyi0/a;", "", "<init>", "()V", "T", "", "version", "Lkotlin/Function1;", "Lkotlin/coroutines/Continuation;", "block", "elseBlock", "a", "(ILkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "b", "I", "staticVersionCode", "c", "getSdkVersionCode", "()I", "setSdkVersionCode", "(I)V", "getSdkVersionCode$annotations", "sdkVersionCode", "ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class a {

    @NotNull
    public static final a a = new a();

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private static final int staticVersionCode;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private static int sdkVersionCode;
    public static final int d;

    static {
        int i = Build.VERSION.SDK_INT;
        staticVersionCode = i;
        sdkVersionCode = i;
        d = 8;
    }

    private a() {
    }

    @Nullable
    public final <T> Object a(int i, @NotNull Function1<? super Continuation<? super T>, ? extends Object> function1, @NotNull Function1<? super Continuation<? super T>, ? extends Object> function2, @NotNull Continuation<? super T> continuation) {
        return sdkVersionCode >= i ? function1.invoke(continuation) : function2.invoke(continuation);
    }
}
