package gj;

import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\bÂ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\b\u001a\u00020\u00072\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Lgj/n;", ResidentOffersDataFactory.EMPTY_STRING, "<init>", "()V", ResidentOffersDataFactory.EMPTY_STRING, "patternStr", "value", ResidentOffersDataFactory.EMPTY_STRING, "a", "(Ljava/lang/String;Ljava/lang/String;)Z", "core_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
final class n {

    @NotNull
    public static final n a = new n();

    private n() {
    }

    @JvmStatic
    public static final boolean a(String patternStr, String value) {
        Intrinsics.checkNotNullParameter(patternStr, "patternStr");
        Intrinsics.checkNotNullParameter(value, "value");
        x.Companion companion = x.INSTANCE;
        x xVarA = companion.a(StringsKt.trim(patternStr).toString());
        x xVarA2 = companion.a(StringsKt.trim(value).toString());
        boolean zAreEqual = Intrinsics.areEqual(xVarA, xVarA2);
        companion.c(xVarA);
        companion.c(xVarA2);
        return zAreEqual;
    }
}
