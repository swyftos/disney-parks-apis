package ak;

import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes13.dex */
@SourceDebugExtension({"SMAP\nScreenCapture.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ScreenCapture.kt\ncom/contentsquare/android/analytics/internal/features/clientmode/screencapture/ScreenCapture\n+ 2 ArrayIntrinsics.kt\nkotlin/ArrayIntrinsicsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,112:1\n26#2:113\n1#3:114\n*S KotlinDebug\n*F\n+ 1 ScreenCapture.kt\ncom/contentsquare/android/analytics/internal/features/clientmode/screencapture/ScreenCapture\n*L\n51#1:113\n*E\n"})
public final class yl {
    public int a;
    public int b;
    public int c;
    public int d;

    @Nullable
    public String f;

    @Nullable
    public String g;

    @Nullable
    public String h;

    @Nullable
    public String i;

    @Nullable
    public String j;

    @Nullable
    public String k;

    @Nullable
    public String l;

    @Nullable
    public String m;

    @Nullable
    public g n;

    @Nullable
    public Integer q;
    public double e = 1.0d;

    @NotNull
    public String o = ResidentOffersDataFactory.EMPTY_STRING;

    @NotNull
    public a p = a.b;

    public enum a {
        b("PerViews"),
        c("Fullscreen");


        @NotNull
        public final String a;

        a(String str) {
            this.a = str;
        }

        @Override // java.lang.Enum
        @NotNull
        public final String toString() {
            return this.a;
        }
    }

    @NotNull
    public final JSONObject a(boolean z) throws JSONException {
        ei.a[] aVarArr;
        ei.a[] aVarArr2;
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
        jSONObject.put("url", this.m);
        jSONObject.put("bmp_capture_type", this.p.a);
        g gVar2 = this.n;
        if (gVar2 == null || (aVarArr = gVar2.c) == null) {
            aVarArr = new ei.a[0];
        }
        if (aVarArr.length != 0) {
            ei.a.Companion companion = ei.a.INSTANCE;
            if (gVar2 == null || (aVarArr2 = gVar2.c) == null) {
                aVarArr2 = new ei.a[0];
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
