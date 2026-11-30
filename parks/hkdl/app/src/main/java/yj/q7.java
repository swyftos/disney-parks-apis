package yj;

import com.baidu.platform.comapi.map.MapBundleKey;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public final class q7 {
    public final dj.e a;
    public final cj.b b;
    public final xi.b c;
    public rm d;

    public q7(dj.e eVar, cj.b bVar, xi.b bVar2) {
        Intrinsics.checkNotNullParameter(eVar, "deviceInfo");
        Intrinsics.checkNotNullParameter(bVar, "session");
        Intrinsics.checkNotNullParameter(bVar2, "configuration");
        this.a = eVar;
        this.b = bVar;
        this.c = bVar2;
    }

    public static ri.a.AbstractC0243a b(q7 q7Var, int i) {
        rm rmVar = q7Var.d;
        return q7Var.a(i, rmVar != null ? rmVar.d : null);
    }

    public final <T extends ri.a.AbstractC0243a<? extends ri.a>> T a(int i, String str) {
        ri.a.AbstractC0243a aVar;
        switch (i) {
            case -2:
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
            case 23:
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
            case MapBundleKey.MapLayerType.EMAP_COMPPOI /* 28 */:
                aVar = new c2.a();
                break;
            case MapBundleKey.MapLayerType.EMAP_SHARELOCATIONBUBBLE /* 29 */:
                aVar = new w.a();
                break;
            case MapBundleKey.MapLayerType.EMAP_STREET_POPUP /* 30 */:
                aVar = new fb.a();
                break;
        }
        ri.a.AbstractC0243a abstractC0243aN = aVar.l(this.a.m()).m(this.a.c()).n(this.a.n());
        dj.e eVar = this.a;
        T t = (T) abstractC0243aN.o(eVar.r(eVar.getBuildInformation())).q(this.b.getSessionId()).p(this.b.b());
        if (str != null && str.length() != 0) {
            t.s(str);
        }
        Intrinsics.checkNotNull(t, "null cannot be cast to non-null type T of com.contentsquare.android.analytics.internal.model.EventsBuildersFactory.builderFor");
        return t;
    }
}
