package mv;

import kotlin.ExceptionsKt;
import kotlin.Metadata;
import kotlin.jvm.JvmName;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0010\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\u001a\u0013\u0010\u0002\u001a\u00020\u0001*\u0004\u0018\u00010\u0000¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"", "", "a", "(Ljava/lang/Throwable;)Ljava/lang/String;", "android-fnb-commons_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
@JvmName(name = "ThrowableUtils")
public final class o {
    public static final String a(Throwable th) {
        String strStackTraceToString;
        String strTake;
        return (th == null || (strStackTraceToString = ExceptionsKt.stackTraceToString(th)) == null || (strTake = StringsKt.take(strStackTraceToString, 500)) == null) ? "" : strTake;
    }
}
