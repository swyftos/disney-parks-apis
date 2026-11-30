package com.launchdarkly.sdk.android;

import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonWriter;
import java.io.IOException;
import java.io.StringReader;
import java.io.StringWriter;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;

/* JADX INFO: loaded from: hkdl-dex\classes4.dex */
final class j0 {
    final List<b> a;

    class a implements Comparator<b> {
        a() {
        }

        @Override // java.util.Comparator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(b bVar, b bVar2) {
            return Long.compare(bVar.b, bVar2.b);
        }
    }

    static class b {
        final String a;
        final long b;

        b(String str, long j) {
            this.a = str;
            this.b = j;
        }
    }

    j0() {
        this(new ArrayList());
    }

    public static j0 a(String str) throws com.launchdarkly.sdk.json.g {
        ArrayList arrayList = new ArrayList();
        JsonReader jsonReader = new JsonReader(new StringReader(str));
        try {
            jsonReader.beginArray();
            while (jsonReader.hasNext()) {
                jsonReader.beginArray();
                if (jsonReader.hasNext()) {
                    String strNextString = jsonReader.nextString();
                    if (jsonReader.hasNext()) {
                        arrayList.add(new b(strNextString, jsonReader.nextLong()));
                    }
                }
                while (jsonReader.hasNext()) {
                }
                jsonReader.endArray();
            }
            jsonReader.endArray();
            return new j0(arrayList);
        } catch (Exception e) {
            throw new com.launchdarkly.sdk.json.g(e);
        }
    }

    public j0 b(int i, List<String> list) {
        if (this.a.size() <= i || i < 0) {
            return this;
        }
        List<b> list2 = this.a;
        b[] bVarArr = (b[]) list2.toArray(new b[list2.size()]);
        Arrays.sort(bVarArr, new a());
        ArrayList arrayList = new ArrayList(Arrays.asList(bVarArr));
        int size = arrayList.size() - i;
        for (int i2 = 0; i2 < size; i2++) {
            list.add(((b) arrayList.get(0)).a);
            arrayList.remove(0);
        }
        return new j0(arrayList);
    }

    public String c() {
        StringWriter stringWriter = new StringWriter();
        try {
            JsonWriter jsonWriter = new JsonWriter(stringWriter);
            jsonWriter.beginArray();
            for (b bVar : this.a) {
                jsonWriter.beginArray();
                jsonWriter.value(bVar.a);
                jsonWriter.value(bVar.b);
                jsonWriter.endArray();
            }
            jsonWriter.endArray();
            jsonWriter.flush();
            return stringWriter.toString();
        } catch (IOException e) {
            throw new IllegalArgumentException(e);
        }
    }

    public j0 d(String str, long j) {
        ArrayList arrayList = new ArrayList();
        for (b bVar : this.a) {
            if (!bVar.a.equals(str)) {
                arrayList.add(bVar);
            }
        }
        arrayList.add(new b(str, j));
        return new j0(arrayList);
    }

    j0(List<b> list) {
        this.a = list == null ? new ArrayList<>() : list;
    }
}
