package yj;

import com.baidu.platform.comapi.map.MapBundleKey;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.SourceDebugExtension;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
@SourceDebugExtension({"SMAP\nScreenCapture.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ScreenCapture.kt\ncom/contentsquare/android/analytics/internal/features/clientmode/screencapture/ScreenCapture\n+ 2 ArrayIntrinsics.kt\nkotlin/ArrayIntrinsicsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,112:1\n26#2:113\n1#3:114\n*S KotlinDebug\n*F\n+ 1 ScreenCapture.kt\ncom/contentsquare/android/analytics/internal/features/clientmode/screencapture/ScreenCapture\n*L\n51#1:113\n*E\n"})
public final class yl {
    public int a;
    public int b;
    public int c;
    public int d;
    public String f;
    public String g;
    public String h;
    public String i;
    public String j;
    public String k;
    public String l;
    public String m;
    public g n;
    public Integer q;
    public double e = 1.0d;
    public String o = "";
    public a p = a.b;

    public enum a {
        b("PerViews"),
        c("Fullscreen");

        public final String a;

        a(String str) {
            this.a = str;
        }

        @Override // java.lang.Enum
        public final String toString() {
            return this.a;
        }
    }

    public final JSONObject a(boolean z) throws JSONException {
        ci.a[] aVarArr;
        ci.a[] aVarArr2;
        g gVar = this.n;
        if (gVar == null) {
            throw new JSONException("Object is not valid. We are missing the ScreenGraph data.");
        }
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("device_height", this.b);
        jSONObject.put("device_width", this.a);
        jSONObject.put("device_ratio", this.e);
        jSONObject.put("device_model", this.f);
        jSONObject.put("device_manufacturer", this.g);
        jSONObject.put("version_sdk", this.h);
        jSONObject.put("version_json", this.i);
        jSONObject.put("device_id", this.c);
        jSONObject.put("project_id", this.d);
        jSONObject.put("version_app", this.j);
        jSONObject.put("version_os", this.k);
        jSONObject.put("inapp_user_id", this.l);
        jSONObject.put(MapBundleKey.MapObjKey.OBJ_URL, this.m);
        jSONObject.put("bmp_capture_type", this.p.a);
        g gVar2 = this.n;
        if (gVar2 == null || (aVarArr = gVar2.c) == null) {
            aVarArr = new ci.a[0];
        }
        if (aVarArr.length != 0) {
            ci.a.Companion companion = ci.a.INSTANCE;
            if (gVar2 == null || (aVarArr2 = gVar2.c) == null) {
                aVarArr2 = new ci.a[0];
            }
            jSONObject.put("cv", companion.a(aVarArr2));
        }
        Integer num = this.q;
        if (num != null) {
            jSONObject.put("status_bar_height", num.intValue());
        }
        JSONArray jSONArray = new JSONArray();
        for (q8 q8Var : gVar.d) {
            if (z) {
                q8Var = (q8) CollectionsKt.first(p.a(q8Var, true));
            }
            jSONArray.put(q8Var.a());
        }
        jSONObject.put("screengraph", jSONArray);
        jSONObject.put("screenshot", this.o);
        return jSONObject;
    }
}
