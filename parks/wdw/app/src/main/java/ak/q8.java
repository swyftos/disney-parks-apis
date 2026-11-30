package ak;

import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes13.dex */
@SourceDebugExtension({"SMAP\nJsonView.kt\nKotlin\n*S Kotlin\n*F\n+ 1 JsonView.kt\ncom/contentsquare/android/analytics/internal/features/clientmode/screencapture/JsonView\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,133:1\n1#2:134\n1549#3:135\n1620#3,3:136\n1855#3,2:139\n*S KotlinDebug\n*F\n+ 1 JsonView.kt\ncom/contentsquare/android/analytics/internal/features/clientmode/screencapture/JsonView\n*L\n112#1:135\n112#1:136,3\n112#1:139,2\n*E\n"})
public final class q8 {

    @NotNull
    public String a;

    @Nullable
    public String b;

    @NotNull
    public JSONObject c;

    @Nullable
    public List<q8> d;

    @Nullable
    public JSONObject e;

    @Nullable
    public JSONArray f;

    @NotNull
    public JSONObject g;
    public int h;

    @NotNull
    public a i;

    public enum a {
        VIEW,
        ANDROID_COMPOSE_VIEW,
        ANDROID_VIEWS_HANDLER,
        COMPOSE_NODE
    }

    public q8() {
        JSONObject jSONObject;
        this.a = ResidentOffersDataFactory.EMPTY_STRING;
        Intrinsics.checkNotNullParameter(ResidentOffersDataFactory.EMPTY_STRING, "className");
        Intrinsics.checkNotNullParameter(ResidentOffersDataFactory.EMPTY_STRING, "fullPath");
        cj.c cVar = new cj.c("JsonMetadataView");
        try {
            jSONObject = new JSONObject();
            jSONObject.put("class_name", ResidentOffersDataFactory.EMPTY_STRING);
            jSONObject.put("fullpath", ResidentOffersDataFactory.EMPTY_STRING);
            jSONObject.put("child_order", 0);
        } catch (JSONException e) {
            wd.a(cVar, "Failed to build metadata object", e);
            jSONObject = new JSONObject();
        }
        this.c = jSONObject;
        this.g = new e8(0, 0, 0, 0, 0.0f, null, null, false, 0.0f, 1023).a();
        this.h = 1;
        this.i = a.VIEW;
    }

    @NotNull
    public final JSONObject a() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("id", this.a);
        String str = this.b;
        if (str != null) {
            jSONObject.put("heatmap_id", str);
        }
        jSONObject.put("style", this.g);
        jSONObject.put("format", this.h);
        jSONObject.put("metadata", this.c);
        List<q8> list = this.d;
        if (list != null) {
            JSONArray jSONArray = new JSONArray();
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(((q8) it.next()).a());
            }
            Iterator it2 = arrayList.iterator();
            while (it2.hasNext()) {
                jSONArray.put(it2.next());
            }
            jSONObject.put("children", jSONArray);
        }
        JSONArray jSONArray2 = this.f;
        if (jSONArray2 != null) {
            jSONObject.put("children", jSONArray2);
        }
        JSONObject jSONObject2 = this.e;
        if (jSONObject2 != null) {
            jSONObject.put("children", jSONObject2);
        }
        return jSONObject;
    }

    @NotNull
    public final String toString() {
        return "JsonView{id=\\'" + this.a + "\\', heatmapId=" + this.b + ", metadata=" + this.c + ", children=" + this.d + ", webViewChildren=" + this.e + ", externalChildren=" + this.f + ", style=" + this.g + ", format=" + this.h + '}';
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public q8(@NotNull q8 q8Var) {
        this();
        Intrinsics.checkNotNullParameter(q8Var, "other");
        this.a = q8Var.a;
        this.b = q8Var.b;
        this.c = q8Var.c;
        this.d = q8Var.d;
        this.e = q8Var.e;
        this.f = q8Var.f;
        this.g = q8Var.g;
        this.h = q8Var.h;
        this.i = q8Var.i;
    }
}
