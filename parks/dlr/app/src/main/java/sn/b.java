package sn;

import java.util.Locale;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0015\u0010\n\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\n\u0010\u000bR\"\u0010\f\u001a\u00020\t8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0014\u001a\u00020\u00048F¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u0015"}, d2 = {"Lsn/b;", "", "<init>", "()V", "", "environmentString", "", "c", "(Ljava/lang/String;)V", "Lsn/a;", "a", "(Ljava/lang/String;)Lsn/a;", "currentEnvironment", "Lsn/a;", "getCurrentEnvironment", "()Lsn/a;", "setCurrentEnvironment", "(Lsn/a;)V", "b", "()Ljava/lang/String;", "domainPrependString", "experiences-android_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class b {
    public static final int $stable = 8;

    @NotNull
    private sn.a currentEnvironment = sn.a.PROD;

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class a {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[sn.a.values().length];
            try {
                iArr[sn.a.PROD.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[sn.a.DEV.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[sn.a.QA.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[sn.a.LATEST.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[sn.a.STAGE.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[sn.a.LOAD.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @NotNull
    public final sn.a a(@NotNull String environmentString) {
        Intrinsics.checkNotNullParameter(environmentString, "environmentString");
        String lowerCase = environmentString.toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        switch (lowerCase.hashCode()) {
            case -1109880953:
                if (lowerCase.equals("latest")) {
                    return sn.a.LATEST;
                }
                break;
            case 3600:
                if (lowerCase.equals("qa")) {
                    return sn.a.QA;
                }
                break;
            case 99349:
                if (lowerCase.equals("dev")) {
                    return sn.a.DEV;
                }
                break;
            case 3327206:
                if (lowerCase.equals("load")) {
                    return sn.a.LOAD;
                }
                break;
            case 109757182:
                if (lowerCase.equals("stage")) {
                    return sn.a.STAGE;
                }
                break;
        }
        return sn.a.PROD;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @NotNull
    public final String b() throws NoWhenBranchMatchedException {
        switch (a.$EnumSwitchMapping$0[this.currentEnvironment.ordinal()]) {
            case 1:
                return "";
            case 2:
                return "dev.";
            case 3:
                return "qa.";
            case 4:
                return "latest.";
            case 5:
                return "stage.";
            case 6:
                return "load.";
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    public final void c(@NotNull String environmentString) {
        Intrinsics.checkNotNullParameter(environmentString, "environmentString");
        this.currentEnvironment = a(environmentString);
    }
}
