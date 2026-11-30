package gj;

import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\bÂ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\b\u001a\u00020\u00072\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Lgj/s;", ResidentOffersDataFactory.EMPTY_STRING, "<init>", "()V", ResidentOffersDataFactory.EMPTY_STRING, "patternStr", "value", ResidentOffersDataFactory.EMPTY_STRING, "a", "(Ljava/lang/String;Ljava/lang/String;)Z", "core_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
final class s {

    @NotNull
    public static final s a = new s();

    @Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
    public /* synthetic */ class a {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[o.values().length];
            try {
                iArr[o.LT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[o.LTE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[o.GT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[o.GTE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            a = iArr;
        }
    }

    private s() {
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: Code duplicated, block: B:32:0x0093  */
    @JvmStatic
    public static final boolean a(String patternStr, String value) throws NoWhenBranchMatchedException {
        o oVar;
        x xVarA;
        Intrinsics.checkNotNullParameter(patternStr, "patternStr");
        Intrinsics.checkNotNullParameter(value, "value");
        x.Companion companion = x.INSTANCE;
        x xVarA2 = companion.a(value);
        String string = StringsKt.trim(patternStr).toString();
        boolean z = false;
        if (StringsKt.startsWith$default(string, "<=", false, 2, (Object) null)) {
            oVar = o.LTE;
            xVarA = companion.a(StringsKt.drop(string, 2));
        } else if (StringsKt.startsWith$default(string, "<", false, 2, (Object) null)) {
            oVar = o.LT;
            xVarA = companion.a(StringsKt.drop(string, 1));
        } else if (StringsKt.startsWith$default(string, ">=", false, 2, (Object) null)) {
            oVar = o.GTE;
            xVarA = companion.a(StringsKt.drop(string, 2));
        } else {
            oVar = o.GT;
            xVarA = companion.a(StringsKt.drop(string, 1));
        }
        int i = a.a[oVar.ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i != 4) {
                        throw new NoWhenBranchMatchedException();
                    }
                    if (xVarA2.f(xVarA, oVar) >= 0) {
                        z = true;
                    }
                } else if (xVarA2.f(xVarA, oVar) > 0) {
                    z = true;
                }
            } else if (xVarA2.f(xVarA, oVar) <= 0) {
                z = true;
            }
        } else if (xVarA2.f(xVarA, oVar) < 0) {
            z = true;
        }
        companion.c(xVarA);
        companion.c(xVarA2);
        return z;
    }
}
