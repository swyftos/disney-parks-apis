package yj;

import com.baidu.platform.comapi.map.MapController;
import java.util.Date;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public final class d8 {
    public final String a;
    public final int b;
    public final dj.e.b c;
    public final String d;
    public final String e;
    public final String f;
    public final String g;
    public final String h;
    public final JSONObject i;
    public final JSONObject j;
    public final JSONArray k;
    public final long l;

    public static final class a {
        public final dj.e.b a;
        public final String b;
        public final String c;
        public final String d;
        public final String e;
        public final String f;
        public final JSONObject g;
        public final JSONObject h;
        public final JSONArray i;
        public final long j;
        public String k;
        public int l;

        public a(dj.e eVar) {
            Intrinsics.checkNotNullParameter(eVar, "deviceInfo");
            this.a = eVar.k();
            this.b = eVar.h();
            this.c = eVar.p();
            this.d = eVar.g();
            this.e = eVar.f();
            this.f = eVar.q();
            this.g = eVar.A();
            this.h = eVar.b(xi.c.a(ni.a.INSTANCE.a(), MapController.HEATMAP_LAYER_TAG));
            this.i = new JSONArray();
            this.j = new Date().getTime();
        }
    }

    public d8(a aVar) {
        this.a = aVar.k;
        this.b = aVar.l;
        this.c = aVar.a;
        this.d = aVar.b;
        this.e = aVar.c;
        this.f = aVar.d;
        this.g = aVar.e;
        this.h = aVar.f;
        this.i = aVar.g;
        this.j = aVar.h;
        this.k = aVar.i;
        this.l = aVar.j;
    }
}
