package p000;

import com.assaabloy.mobilekeys.api.internal.InternalErrorCode;
import com.assaabloy.mobilekeys.api.internal.util.ApiException;
import java.util.Collections;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: νεββρλνλοϕγώγθθ.κκϏκκκϏ, reason: contains not printable characters */
/* JADX INFO: loaded from: aulani-dex\classes8.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\u0004\n\u0002\b\u0002\u0018\u0000 \f2\u00020\u0001:\u0001\fB\u0011\b\u0016\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0004B\u0019\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0002\u0010\u0007J\u0014\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\tH\u0016¨\u0006\r"}, d2 = {"Lcom/assaabloy/mobilekeys/api/internal/statistics/PersonalizationFailEvent;", "Lcom/assaabloy/mobilekeys/api/internal/statistics/StatisticsEventImpl;", "exception", "Lcom/assaabloy/mobilekeys/api/internal/util/ApiException;", "(Lcom/assaabloy/mobilekeys/api/internal/util/ApiException;)V", "sequence", "", "(Lcom/assaabloy/mobilekeys/api/internal/util/ApiException;Ljava/lang/Integer;)V", "increments", "", "", "", "Companion", "mobilekeys-api"}, k = 1, mv = {1, 1, 16})
public final class C0257 extends C0304 {

    /* JADX INFO: renamed from: ѩ0469046904690469ѩѩ, reason: contains not printable characters */
    private static final String f8580469046904690469;

    /* JADX INFO: renamed from: ѩ0469ѩѩѩ0469ѩ, reason: contains not printable characters */
    private static final String f85904690469;

    /* JADX INFO: renamed from: ѩѩ0469ѩѩ0469ѩ, reason: contains not printable characters */
    public static final C0258 f86004690469 = new C0258(null);

    /* JADX INFO: renamed from: ѩѩѩѩѩ0469ѩ, reason: contains not printable characters */
    private static final String f8610469;

    /* JADX INFO: renamed from: νεββρλνλοϕγώγθθ.κκϏκκκϏ$κϏϏκκκϏ, reason: contains not printable characters */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0082D¢\u0006\u0002\n\u0000¨\u0006\u0007"}, d2 = {"Lcom/assaabloy/mobilekeys/api/internal/statistics/PersonalizationFailEvent$Companion;", "", "()V", "DETAILS", "", "PERSONALIZATION_FAILED_COUNT", "STATUS", "mobilekeys-api"}, k = 1, mv = {1, 1, 16})
    public static final class C0258 {
        private C0258() {
        }

        public /* synthetic */ C0258(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    static {
        f8580469046904690469 = C0441.m1557040F040F040F040F("%G5IKJ", (char) (C0420.m1522046D046D() ^ 831682898), (char) (C0421.m1523046D046D046D046D() ^ (-2116079836)), (char) (C0418.m1516046D046D046D() ^ 1672317488));
        f8610469 = C0441.m1559040F040F040F("D\u0016cj!NC", (char) (C0419.m1520046D046D046D() ^ 402053413), (char) (C0418.m1516046D046D046D() ^ 1672317489));
        f85904690469 = C0441.m1559040F040F040F("-AMMHF8B>N4F:?=m3-46.,f)4916", (char) (C0419.m1520046D046D046D() ^ 402053613), (char) (C0420.m1522046D046D() ^ 831682820));
        f8580469046904690469 = C0441.m1557040F040F040F040F("o$&8\u0018\u0007", (char) (C0420.m1522046D046D() ^ 831682844), (char) (C0419.m1520046D046D046D() ^ 402053435), (char) (C0420.m1522046D046D() ^ 831682819));
        f8610469 = C0441.m1557040F040F040F040F("p\u0011\u001f\u000b\u0012\u0014\u001a", (char) (C0418.m1516046D046D046D() ^ 1672317498), (char) (C0420.m1522046D046D() ^ 831683012), (char) (C0421.m1523046D046D046D046D() ^ (-2116079833)));
        f85904690469 = C0441.m1559040F040F040F("Mcqshh\\h^pXlZaa\u0014SOX\\NN\u000bOT[U\\", (char) (C0420.m1522046D046D() ^ 831682940), (char) (C0418.m1516046D046D046D() ^ 1672317493));
    }

    public C0257(ApiException apiException) {
        this(apiException, null);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public C0257(ApiException apiException, Integer num) {
        InternalErrorCode errorCode;
        String strName;
        String strM732042A042A042A042A042A;
        InterfaceC0309.EnumC0310 enumC0310 = InterfaceC0309.EnumC0310.f99404690469;
        Pair[] pairArr = new Pair[2];
        String str = "";
        pairArr[0] = TuplesKt.to(f8610469, (num == null ? "" : C0441.m1559040F040F040F(">OZ\b!\u0006", (char) (C0420.m1522046D046D() ^ 831682837), (char) (C0421.m1523046D046D046D046D() ^ (-2116079838))) + num + C0441.m1559040F040F040F("WJ", (char) (C0420.m1522046D046D() ^ 831683027), (char) (C0419.m1520046D046D046D() ^ 402053596))) + ((Object) ((apiException == null || (strM732042A042A042A042A042A = C0118.m732042A042A042A042A042A(apiException)) == null) ? "" : strM732042A042A042A042A042A)));
        String str2 = f8580469046904690469;
        if (apiException != null && (errorCode = apiException.getErrorCode()) != null && (strName = errorCode.name()) != null) {
            str = strName;
        }
        pairArr[1] = TuplesKt.to(str2, str);
        super(enumC0310, pairArr);
    }

    @Override // p000.C0304, p000.InterfaceC0309
    /* JADX INFO: renamed from: ѱѱѱѱ047104710471, reason: contains not printable characters */
    public Map<String, Number> mo1133047104710471() {
        Map<String, Number> mapSingletonMap = Collections.singletonMap(f85904690469, 1);
        Intrinsics.checkExpressionValueIsNotNull(mapSingletonMap, C0441.m1557040F040F040F040F("=jhicbtjqqw3ypvpvp\u0001||\\q\u0002‸_]oWkahhzb^gkee\u0002fszt{TI[T", (char) (C0420.m1522046D046D() ^ 831682979), (char) (C0420.m1522046D046D() ^ 831682985), (char) (C0420.m1522046D046D() ^ 831682820)));
        return mapSingletonMap;
    }
}
