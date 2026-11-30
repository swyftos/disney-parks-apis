package se0;

import com.google.gson.Gson;
import com.google.gson.JsonIOException;
import com.google.gson.stream.JsonWriter;
import com.launchdarkly.sdk.AttributeRef;
import com.launchdarkly.sdk.LDContext;
import com.launchdarkly.sdk.LDValue;
import com.newrelic.agent.android.instrumentation.GsonInstrumentation;
import com.newrelic.agent.android.instrumentation.Instrumented;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
@Instrumented
class l {
    private final boolean a;
    private final AttributeRef[] b;

    l(boolean z, AttributeRef[] attributeRefArr) {
        this.a = z;
        this.b = attributeRefArr == null ? new AttributeRef[0] : attributeRefArr;
    }

    private static <T> List<T> a(List<T> list, T t) {
        if (list == null) {
            list = new ArrayList<>();
        }
        list.add(t);
        return list;
    }

    private AttributeRef b(LDContext lDContext, int i, String str, AttributeRef attributeRef) {
        AttributeRef[] attributeRefArr = this.b;
        AttributeRef attributeRef2 = null;
        if (attributeRefArr.length != 0) {
            for (AttributeRef attributeRef3 : attributeRefArr) {
                if (d(attributeRef3, i, str, attributeRef)) {
                    if (attributeRef3.f() == i) {
                        return attributeRef3;
                    }
                    attributeRef2 = attributeRef3;
                }
            }
        }
        for (int i2 = 0; i2 < lDContext.r(); i2++) {
            AttributeRef attributeRefQ = lDContext.q(i2);
            if (d(attributeRefQ, i, str, attributeRef)) {
                if (attributeRefQ.f() == i) {
                    return attributeRefQ;
                }
                attributeRef2 = attributeRefQ;
            }
        }
        return attributeRef2;
    }

    private boolean c(LDContext lDContext, String str, boolean z) {
        if (this.a) {
            return true;
        }
        if (z && lDContext.u()) {
            return true;
        }
        AttributeRef attributeRefB = b(lDContext, 1, str, null);
        return attributeRefB != null && attributeRefB.f() == 1;
    }

    private static boolean d(AttributeRef attributeRef, int i, String str, AttributeRef attributeRef2) {
        if (attributeRef.f() < i) {
            return false;
        }
        int i2 = 0;
        while (true) {
            int i3 = i - 1;
            if (i2 >= i3) {
                return attributeRef.e(i3).equals(str);
            }
            if (!attributeRef.e(i2).equals(attributeRef2.e(i2))) {
                return false;
            }
            i2++;
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.gson.JsonIOException */
    private static void f(JsonWriter jsonWriter, String str, LDValue lDValue) throws JsonIOException, IOException {
        jsonWriter.name(str);
        Gson gsonA = re0.a.a();
        if (gsonA == null) {
            gsonA.toJson(lDValue, LDValue.class, jsonWriter);
        } else {
            GsonInstrumentation.toJson(gsonA, lDValue, LDValue.class, jsonWriter);
        }
    }

    private List<String> g(JsonWriter jsonWriter, LDContext lDContext, String str, LDValue lDValue, List<String> list, boolean z) throws IOException {
        if (this.a) {
            return a(list, str);
        }
        return (z && lDContext.u()) ? a(list, str) : h(jsonWriter, lDContext, 0, str, lDValue, null, list);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.gson.JsonIOException */
    private List<String> h(JsonWriter jsonWriter, LDContext lDContext, int i, String str, LDValue lDValue, AttributeRef attributeRef, List<String> list) throws JsonIOException, IOException {
        int i2 = i + 1;
        AttributeRef attributeRefB = b(lDContext, i2, str, attributeRef);
        if (attributeRefB != null && attributeRefB.f() == i2) {
            return a(list, attributeRefB.toString());
        }
        if (attributeRefB == null || lDValue.h() != com.launchdarkly.sdk.i.OBJECT) {
            f(jsonWriter, str, lDValue);
            return list;
        }
        jsonWriter.name(str).beginObject();
        List<String> listH = list;
        for (String str2 : lDValue.n()) {
            listH = h(jsonWriter, lDContext, i2, str2, lDValue.g(str2), attributeRefB, listH);
        }
        jsonWriter.endObject();
        return listH;
    }

    private void i(LDContext lDContext, JsonWriter jsonWriter, boolean z, boolean z2) throws IOException {
        jsonWriter.beginObject();
        if (z) {
            jsonWriter.name("kind").value(lDContext.o().toString());
        }
        jsonWriter.name("key").value(lDContext.n());
        if (lDContext.u()) {
            jsonWriter.name("anonymous").value(true);
        }
        List<String> listA = null;
        if (lDContext.p() != null) {
            if (c(lDContext, "name", z2)) {
                listA = a(null, "name");
            } else {
                jsonWriter.name("name").value(lDContext.p());
            }
        }
        List<String> listG = listA;
        for (String str : lDContext.h()) {
            listG = g(jsonWriter, lDContext, str, lDContext.t(str), listG, z2);
        }
        if (listG != null && !listG.isEmpty()) {
            jsonWriter.name("_meta").beginObject();
            jsonWriter.name("redactedAttributes").beginArray();
            Iterator<String> it = listG.iterator();
            while (it.hasNext()) {
                jsonWriter.value(it.next());
            }
            jsonWriter.endArray();
            jsonWriter.endObject();
        }
        jsonWriter.endObject();
    }

    public void e(LDContext lDContext, JsonWriter jsonWriter, boolean z) throws IOException {
        if (!lDContext.v()) {
            i(lDContext, jsonWriter, true, z);
            return;
        }
        jsonWriter.beginObject();
        jsonWriter.name("kind").value("multi");
        for (int i = 0; i < lDContext.m(); i++) {
            LDContext lDContextK = lDContext.k(i);
            jsonWriter.name(lDContextK.o().toString());
            i(lDContextK, jsonWriter, false, z);
        }
        jsonWriter.endObject();
    }
}
