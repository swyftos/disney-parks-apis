package com.contentsquare.android.sdk;

import ch.qos.logback.core.CoreConstants;
import com.amplitude.android.migration.DatabaseConstants;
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

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes2.dex */
@SourceDebugExtension({"SMAP\nJsonView.kt\nKotlin\n*S Kotlin\n*F\n+ 1 JsonView.kt\ncom/contentsquare/android/analytics/internal/features/clientmode/screencapture/JsonView\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,123:1\n1#2:124\n1549#3:125\n1620#3,3:126\n1855#3,2:129\n*S KotlinDebug\n*F\n+ 1 JsonView.kt\ncom/contentsquare/android/analytics/internal/features/clientmode/screencapture/JsonView\n*L\n103#1:125\n103#1:126,3\n103#1:129,2\n*E\n"})
public final class G2 {

    @NotNull
    public String a;

    @NotNull
    public JSONObject b;

    @Nullable
    public List<G2> c;

    @Nullable
    public JSONObject d;

    @Nullable
    public JSONArray e;

    @NotNull
    public JSONObject f;
    public int g;

    @NotNull
    public a h;

    public enum a {
        VIEW,
        ANDROID_COMPOSE_VIEW,
        ANDROID_VIEWS_HANDLER,
        COMPOSE_NODE
    }

    public G2() {
        this.a = "";
        this.b = new D2(0, "", "").a();
        this.f = new F2(0, 0, 0, 0, 0.0f, null, null, false, 0.0f, 1023).a();
        this.g = 1;
        this.h = a.VIEW;
    }

    @NotNull
    public final JSONObject a() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put(DatabaseConstants.ID_FIELD, this.a);
        jSONObject.put("style", this.f);
        jSONObject.put("format", this.g);
        jSONObject.put("metadata", this.b);
        List<G2> list = this.c;
        if (list != null) {
            JSONArray jSONArray = new JSONArray();
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(((G2) it.next()).a());
            }
            Iterator it2 = arrayList.iterator();
            while (it2.hasNext()) {
                jSONArray.put(it2.next());
            }
            jSONObject.put("children", jSONArray);
        }
        JSONArray jSONArray2 = this.e;
        if (jSONArray2 != null) {
            jSONObject.put("children", jSONArray2);
        }
        JSONObject jSONObject2 = this.d;
        if (jSONObject2 != null) {
            jSONObject.put("children", jSONObject2);
        }
        return jSONObject;
    }

    @NotNull
    public final String toString() {
        return "JsonView{id=\\'" + this.a + "\\', metadata=" + this.b + ", children=" + this.c + ", webViewChildren=" + this.d + ", externalChildren=" + this.e + ", style=" + this.f + ", format=" + this.g + CoreConstants.CURLY_RIGHT;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public G2(@NotNull G2 g2) {
        this();
        Intrinsics.checkNotNullParameter(g2, "other");
        this.a = g2.a;
        this.b = g2.b;
        this.c = g2.c;
        this.d = g2.d;
        this.e = g2.e;
        this.f = g2.f;
        this.g = g2.g;
        this.h = g2.h;
    }
}
