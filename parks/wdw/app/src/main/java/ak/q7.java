package ak;

import com.contentsquare.proto.sessionreplay.v1.SessionRecordingV1$NetworkRequestMetric;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes13.dex */
public final class q7 {

    @NotNull
    public final fj.e a;

    @NotNull
    public final ej.b b;

    @NotNull
    public final zi.b c;

    @Nullable
    public rm d;

    public q7(@NotNull fj.e eVar, @NotNull ej.b bVar, @NotNull zi.b bVar2) {
        Intrinsics.checkNotNullParameter(eVar, "deviceInfo");
        Intrinsics.checkNotNullParameter(bVar, "session");
        Intrinsics.checkNotNullParameter(bVar2, "configuration");
        this.a = eVar;
        this.b = bVar;
        this.c = bVar2;
    }

    public static ti.a.AbstractC0313a b(q7 q7Var, int i) {
        rm rmVar = q7Var.d;
        return q7Var.a(i, rmVar != null ? rmVar.d : null);
    }

    @NotNull
    public final <T extends ti.a.AbstractC0313a<? extends ti.a>> T a(int i, @Nullable String str) {
        ti.a.AbstractC0313a aVar;
        switch (i) {
            case androidx.viewpager.widget.a.POSITION_NONE /* -2 */:
                aVar = new y2.a();
                break;
            case -1:
            case 3:
            case 7:
            case 11:
            case 12:
            case 13:
            case 14:
            case 15:
            case 17:
            case 20:
            case 27:
            default:
                aVar = new v4.a();
                break;
            case 0:
                aVar = new b1.a();
                break;
            case 1:
                aVar = new q0.a();
                break;
            case 2:
                aVar = new an.a();
                break;
            case 4:
                aVar = new b3.a();
                break;
            case 5:
                aVar = new ji.a();
                break;
            case 6:
                aVar = new b6.a();
                break;
            case 8:
                aVar = new ke.a();
                break;
            case 9:
                aVar = new pk.a();
                break;
            case 10:
                aVar = new jd.a();
                break;
            case 16:
                aVar = new w1.a();
                break;
            case 18:
                aVar = new fm.a();
                break;
            case 19:
                aVar = new ul.a();
                break;
            case 21:
                aVar = new a4.a();
                break;
            case 22:
                aVar = new f4.a();
                break;
            case SessionRecordingV1$NetworkRequestMetric.RESPONSE_BODY_ATTRIBUTES_FIELD_NUMBER /* 23 */:
                aVar = new v7.a();
                break;
            case 24:
                aVar = new cn.a();
                break;
            case 25:
                aVar = new hb.a();
                break;
            case 26:
                aVar = new h6.a();
                break;
            case 28:
                aVar = new c2.a();
                break;
            case 29:
                aVar = new w.a();
                break;
            case 30:
                aVar = new fb.a();
                break;
        }
        ti.a.AbstractC0313a abstractC0313aN = aVar.l(this.a.m()).m(this.a.c()).n(this.a.n());
        fj.e eVar = this.a;
        T t = (T) abstractC0313aN.o(eVar.r(eVar.getBuildInformation())).q(this.b.getSessionId()).p(this.b.a());
        if (str != null && str.length() != 0) {
            t.s(str);
        }
        Intrinsics.checkNotNull(t, "null cannot be cast to non-null type T of com.contentsquare.android.analytics.internal.model.EventsBuildersFactory.builderFor");
        return t;
    }
}
