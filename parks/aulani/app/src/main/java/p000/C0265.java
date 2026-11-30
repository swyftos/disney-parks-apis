package p000;

import com.assaabloy.mobilekeys.api.internal.statistics.ValidEventFilter;
import com.google.gson.Gson;
import com.newrelic.agent.android.instrumentation.GsonInstrumentation;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: νεββρλνλοϕγώγθθ.κκϏκϏϏκ, reason: contains not printable characters */
/* JADX INFO: loaded from: aulani-dex\classes8.dex */
public final class C0265 extends Lambda implements Function1<C0578, Unit> {

    /* JADX INFO: renamed from: ѩ046904690469ѩѩѩ, reason: contains not printable characters */
    public final /* synthetic */ C0261 f876046904690469;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0265(C0261 c0261) {
        super(1);
        this.f876046904690469 = c0261;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        m11440471047104710471((C0578) obj);
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: ѱ0471ѱ0471ѱ04710471, reason: contains not printable characters */
    public final void m11440471047104710471(C0578 c0578) {
        Intrinsics.checkParameterIsNotNull(c0578, C0441.m1559040F040F040F("\u007fq~zxvzk", (char) (C0419.m1520046D046D046D() ^ 402053629), (char) (C0420.m1522046D046D() ^ 831682820)));
        if (c0578.m2253046C()) {
            C0261 c0261 = this.f876046904690469;
            Gson gson = new Gson();
            String strM2252046C = c0578.m2252046C();
            Object objFromJson = !(gson instanceof Gson) ? gson.fromJson(strM2252046C, ValidEventFilter.class) : GsonInstrumentation.fromJson(gson, strM2252046C, ValidEventFilter.class);
            Intrinsics.checkExpressionValueIsNotNull(objFromJson, C0441.m1559040F040F040F("\u0012?<<vx~8ECB JGG\u0002MAPNNNTG⊄H*\\LV]0TXaSa*+U_Uhi%bZp\\%", (char) (C0421.m1523046D046D046D046D() ^ (-2116079641)), (char) (C0419.m1520046D046D046D() ^ 402053586)));
            c0261.f870043B043B043B = (ValidEventFilter) objFromJson;
            this.f876046904690469.f871043B043B043B.edit().putStringSet(C0441.m1557040F040F040F040F("o\u0002q{\u0003cx\u0004\u0002\b\t\u0002{Z\b\b\u0001\u0005\u0004", (char) (C0418.m1516046D046D046D() ^ 1672317440), (char) (C0419.m1520046D046D046D() ^ 402053617), (char) (831682820 ^ C0420.m1522046D046D())), this.f876046904690469.f870043B043B043B.getEvents()).apply();
        }
    }
}
