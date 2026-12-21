package L5;

import K5.A;
import K5.B;
import K5.C0967a;
import android.util.Base64;
import android.util.JsonReader;
import java.io.IOException;
import java.io.StringReader;
import java.util.ArrayList;

/* JADX INFO: compiled from: CrashlyticsReportJsonTransform.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final T5.a f6601a = new V5.d().j(C0967a.f4570a).k(true).i();

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: compiled from: CrashlyticsReportJsonTransform.java */
    interface a<T> {
        T a(JsonReader jsonReader) throws IOException;
    }

    private static A A(JsonReader jsonReader) throws IOException {
        A.b bVarB = A.b();
        jsonReader.beginObject();
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            strNextName.getClass();
            switch (strNextName) {
                case "ndkPayload":
                    bVarB.f(y(jsonReader));
                    break;
                case "sdkVersion":
                    bVarB.h(jsonReader.nextString());
                    break;
                case "buildVersion":
                    bVarB.b(jsonReader.nextString());
                    break;
                case "gmpAppId":
                    bVarB.d(jsonReader.nextString());
                    break;
                case "installationUuid":
                    bVarB.e(jsonReader.nextString());
                    break;
                case "platform":
                    bVarB.g(jsonReader.nextInt());
                    break;
                case "displayVersion":
                    bVarB.c(jsonReader.nextString());
                    break;
                case "session":
                    bVarB.i(B(jsonReader));
                    break;
                default:
                    jsonReader.skipValue();
                    break;
            }
        }
        jsonReader.endObject();
        return bVarB.a();
    }

    private static A.e B(JsonReader jsonReader) throws IOException {
        A.e.b bVarA = A.e.a();
        jsonReader.beginObject();
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            strNextName.getClass();
            switch (strNextName) {
                case "startedAt":
                    bVarA.l(jsonReader.nextLong());
                    break;
                case "identifier":
                    bVarA.j(Base64.decode(jsonReader.nextString(), 2));
                    break;
                case "endedAt":
                    bVarA.e(Long.valueOf(jsonReader.nextLong()));
                    break;
                case "device":
                    bVarA.d(m(jsonReader));
                    break;
                case "events":
                    bVarA.f(k(jsonReader, new a() { // from class: L5.b
                        @Override // L5.g.a
                        public final Object a(JsonReader jsonReader2) {
                            return g.n(jsonReader2);
                        }
                    }));
                    break;
                case "os":
                    bVarA.k(z(jsonReader));
                    break;
                case "app":
                    bVarA.b(i(jsonReader));
                    break;
                case "user":
                    bVarA.m(C(jsonReader));
                    break;
                case "generator":
                    bVarA.g(jsonReader.nextString());
                    break;
                case "crashed":
                    bVarA.c(jsonReader.nextBoolean());
                    break;
                case "generatorType":
                    bVarA.h(jsonReader.nextInt());
                    break;
                default:
                    jsonReader.skipValue();
                    break;
            }
        }
        jsonReader.endObject();
        return bVarA.a();
    }

    private static A.e.f C(JsonReader jsonReader) throws IOException {
        A.e.f.a aVarA = A.e.f.a();
        jsonReader.beginObject();
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            strNextName.getClass();
            if (strNextName.equals("identifier")) {
                aVarA.b(jsonReader.nextString());
            } else {
                jsonReader.skipValue();
            }
        }
        jsonReader.endObject();
        return aVarA.a();
    }

    private static A.e.a i(JsonReader jsonReader) throws IOException {
        A.e.a.AbstractC0057a abstractC0057aA = A.e.a.a();
        jsonReader.beginObject();
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            strNextName.getClass();
            switch (strNextName) {
                case "identifier":
                    abstractC0057aA.e(jsonReader.nextString());
                    break;
                case "developmentPlatform":
                    abstractC0057aA.b(jsonReader.nextString());
                    break;
                case "developmentPlatformVersion":
                    abstractC0057aA.c(jsonReader.nextString());
                    break;
                case "version":
                    abstractC0057aA.g(jsonReader.nextString());
                    break;
                case "installationUuid":
                    abstractC0057aA.f(jsonReader.nextString());
                    break;
                case "displayVersion":
                    abstractC0057aA.d(jsonReader.nextString());
                    break;
                default:
                    jsonReader.skipValue();
                    break;
            }
        }
        jsonReader.endObject();
        return abstractC0057aA.a();
    }

    private static A.a j(JsonReader jsonReader) throws IOException {
        A.a.AbstractC0056a abstractC0056aA = A.a.a();
        jsonReader.beginObject();
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            strNextName.getClass();
            switch (strNextName) {
                case "pid":
                    abstractC0056aA.c(jsonReader.nextInt());
                    break;
                case "pss":
                    abstractC0056aA.e(jsonReader.nextLong());
                    break;
                case "rss":
                    abstractC0056aA.g(jsonReader.nextLong());
                    break;
                case "timestamp":
                    abstractC0056aA.h(jsonReader.nextLong());
                    break;
                case "processName":
                    abstractC0056aA.d(jsonReader.nextString());
                    break;
                case "reasonCode":
                    abstractC0056aA.f(jsonReader.nextInt());
                    break;
                case "traceFile":
                    abstractC0056aA.i(jsonReader.nextString());
                    break;
                case "importance":
                    abstractC0056aA.b(jsonReader.nextInt());
                    break;
                default:
                    jsonReader.skipValue();
                    break;
            }
        }
        jsonReader.endObject();
        return abstractC0056aA.a();
    }

    private static <T> B<T> k(JsonReader jsonReader, a<T> aVar) throws IOException {
        ArrayList arrayList = new ArrayList();
        jsonReader.beginArray();
        while (jsonReader.hasNext()) {
            arrayList.add(aVar.a(jsonReader));
        }
        jsonReader.endArray();
        return B.a(arrayList);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static A.c l(JsonReader jsonReader) throws IOException {
        A.c.a aVarA = A.c.a();
        jsonReader.beginObject();
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            strNextName.getClass();
            if (strNextName.equals("key")) {
                aVarA.b(jsonReader.nextString());
            } else if (strNextName.equals("value")) {
                aVarA.c(jsonReader.nextString());
            } else {
                jsonReader.skipValue();
            }
        }
        jsonReader.endObject();
        return aVarA.a();
    }

    private static A.e.c m(JsonReader jsonReader) throws IOException {
        A.e.c.a aVarA = A.e.c.a();
        jsonReader.beginObject();
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            strNextName.getClass();
            switch (strNextName) {
                case "simulator":
                    aVarA.i(jsonReader.nextBoolean());
                    break;
                case "manufacturer":
                    aVarA.e(jsonReader.nextString());
                    break;
                case "ram":
                    aVarA.h(jsonReader.nextLong());
                    break;
                case "arch":
                    aVarA.b(jsonReader.nextInt());
                    break;
                case "diskSpace":
                    aVarA.d(jsonReader.nextLong());
                    break;
                case "cores":
                    aVarA.c(jsonReader.nextInt());
                    break;
                case "model":
                    aVarA.f(jsonReader.nextString());
                    break;
                case "state":
                    aVarA.j(jsonReader.nextInt());
                    break;
                case "modelClass":
                    aVarA.g(jsonReader.nextString());
                    break;
                default:
                    jsonReader.skipValue();
                    break;
            }
        }
        jsonReader.endObject();
        return aVarA.a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static A.e.d n(JsonReader jsonReader) throws IOException {
        A.e.d.b bVarA = A.e.d.a();
        jsonReader.beginObject();
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            strNextName.getClass();
            switch (strNextName) {
                case "device":
                    bVarA.c(q(jsonReader));
                    break;
                case "app":
                    bVarA.b(o(jsonReader));
                    break;
                case "log":
                    bVarA.d(u(jsonReader));
                    break;
                case "type":
                    bVarA.f(jsonReader.nextString());
                    break;
                case "timestamp":
                    bVarA.e(jsonReader.nextLong());
                    break;
                default:
                    jsonReader.skipValue();
                    break;
            }
        }
        jsonReader.endObject();
        return bVarA.a();
    }

    private static A.e.d.a o(JsonReader jsonReader) throws IOException {
        A.e.d.a.AbstractC0058a abstractC0058aA = A.e.d.a.a();
        jsonReader.beginObject();
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            strNextName.getClass();
            switch (strNextName) {
                case "background":
                    abstractC0058aA.b(Boolean.valueOf(jsonReader.nextBoolean()));
                    break;
                case "execution":
                    abstractC0058aA.d(r(jsonReader));
                    break;
                case "internalKeys":
                    abstractC0058aA.e(k(jsonReader, new a() { // from class: L5.a
                        @Override // L5.g.a
                        public final Object a(JsonReader jsonReader2) {
                            return g.l(jsonReader2);
                        }
                    }));
                    break;
                case "customAttributes":
                    abstractC0058aA.c(k(jsonReader, new a() { // from class: L5.a
                        @Override // L5.g.a
                        public final Object a(JsonReader jsonReader2) {
                            return g.l(jsonReader2);
                        }
                    }));
                    break;
                case "uiOrientation":
                    abstractC0058aA.f(jsonReader.nextInt());
                    break;
                default:
                    jsonReader.skipValue();
                    break;
            }
        }
        jsonReader.endObject();
        return abstractC0058aA.a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static A.e.d.a.b.AbstractC0059a p(JsonReader jsonReader) throws IOException {
        A.e.d.a.b.AbstractC0059a.AbstractC0060a abstractC0060aA = A.e.d.a.b.AbstractC0059a.a();
        jsonReader.beginObject();
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            strNextName.getClass();
            switch (strNextName) {
                case "name":
                    abstractC0060aA.c(jsonReader.nextString());
                    break;
                case "size":
                    abstractC0060aA.d(jsonReader.nextLong());
                    break;
                case "uuid":
                    abstractC0060aA.f(Base64.decode(jsonReader.nextString(), 2));
                    break;
                case "baseAddress":
                    abstractC0060aA.b(jsonReader.nextLong());
                    break;
                default:
                    jsonReader.skipValue();
                    break;
            }
        }
        jsonReader.endObject();
        return abstractC0060aA.a();
    }

    private static A.e.d.c q(JsonReader jsonReader) throws IOException {
        A.e.d.c.a aVarA = A.e.d.c.a();
        jsonReader.beginObject();
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            strNextName.getClass();
            switch (strNextName) {
                case "batteryLevel":
                    aVarA.b(Double.valueOf(jsonReader.nextDouble()));
                    break;
                case "batteryVelocity":
                    aVarA.c(jsonReader.nextInt());
                    break;
                case "orientation":
                    aVarA.e(jsonReader.nextInt());
                    break;
                case "diskUsed":
                    aVarA.d(jsonReader.nextLong());
                    break;
                case "ramUsed":
                    aVarA.g(jsonReader.nextLong());
                    break;
                case "proximityOn":
                    aVarA.f(jsonReader.nextBoolean());
                    break;
                default:
                    jsonReader.skipValue();
                    break;
            }
        }
        jsonReader.endObject();
        return aVarA.a();
    }

    private static A.e.d.a.b r(JsonReader jsonReader) throws IOException {
        A.e.d.a.b.AbstractC0061b abstractC0061bA = A.e.d.a.b.a();
        jsonReader.beginObject();
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            strNextName.getClass();
            switch (strNextName) {
                case "appExitInfo":
                    abstractC0061bA.b(j(jsonReader));
                    break;
                case "threads":
                    abstractC0061bA.f(k(jsonReader, new a() { // from class: L5.d
                        @Override // L5.g.a
                        public final Object a(JsonReader jsonReader2) {
                            return g.w(jsonReader2);
                        }
                    }));
                    break;
                case "signal":
                    abstractC0061bA.e(v(jsonReader));
                    break;
                case "binaries":
                    abstractC0061bA.c(k(jsonReader, new a() { // from class: L5.e
                        @Override // L5.g.a
                        public final Object a(JsonReader jsonReader2) {
                            return g.p(jsonReader2);
                        }
                    }));
                    break;
                case "exception":
                    abstractC0061bA.d(s(jsonReader));
                    break;
                default:
                    jsonReader.skipValue();
                    break;
            }
        }
        jsonReader.endObject();
        return abstractC0061bA.a();
    }

    private static A.e.d.a.b.c s(JsonReader jsonReader) throws IOException {
        A.e.d.a.b.c.AbstractC0062a abstractC0062aA = A.e.d.a.b.c.a();
        jsonReader.beginObject();
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            strNextName.getClass();
            switch (strNextName) {
                case "frames":
                    abstractC0062aA.c(k(jsonReader, new f()));
                    break;
                case "reason":
                    abstractC0062aA.e(jsonReader.nextString());
                    break;
                case "type":
                    abstractC0062aA.f(jsonReader.nextString());
                    break;
                case "causedBy":
                    abstractC0062aA.b(s(jsonReader));
                    break;
                case "overflowCount":
                    abstractC0062aA.d(jsonReader.nextInt());
                    break;
                default:
                    jsonReader.skipValue();
                    break;
            }
        }
        jsonReader.endObject();
        return abstractC0062aA.a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static A.e.d.a.b.AbstractC0065e.AbstractC0067b t(JsonReader jsonReader) throws IOException {
        A.e.d.a.b.AbstractC0065e.AbstractC0067b.AbstractC0068a abstractC0068aA = A.e.d.a.b.AbstractC0065e.AbstractC0067b.a();
        jsonReader.beginObject();
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            strNextName.getClass();
            switch (strNextName) {
                case "offset":
                    abstractC0068aA.d(jsonReader.nextLong());
                    break;
                case "symbol":
                    abstractC0068aA.f(jsonReader.nextString());
                    break;
                case "pc":
                    abstractC0068aA.e(jsonReader.nextLong());
                    break;
                case "file":
                    abstractC0068aA.b(jsonReader.nextString());
                    break;
                case "importance":
                    abstractC0068aA.c(jsonReader.nextInt());
                    break;
                default:
                    jsonReader.skipValue();
                    break;
            }
        }
        jsonReader.endObject();
        return abstractC0068aA.a();
    }

    private static A.e.d.AbstractC0069d u(JsonReader jsonReader) throws IOException {
        A.e.d.AbstractC0069d.a aVarA = A.e.d.AbstractC0069d.a();
        jsonReader.beginObject();
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            strNextName.getClass();
            if (strNextName.equals("content")) {
                aVarA.b(jsonReader.nextString());
            } else {
                jsonReader.skipValue();
            }
        }
        jsonReader.endObject();
        return aVarA.a();
    }

    private static A.e.d.a.b.AbstractC0063d v(JsonReader jsonReader) throws IOException {
        A.e.d.a.b.AbstractC0063d.AbstractC0064a abstractC0064aA = A.e.d.a.b.AbstractC0063d.a();
        jsonReader.beginObject();
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            strNextName.getClass();
            switch (strNextName) {
                case "address":
                    abstractC0064aA.b(jsonReader.nextLong());
                    break;
                case "code":
                    abstractC0064aA.c(jsonReader.nextString());
                    break;
                case "name":
                    abstractC0064aA.d(jsonReader.nextString());
                    break;
                default:
                    jsonReader.skipValue();
                    break;
            }
        }
        jsonReader.endObject();
        return abstractC0064aA.a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static A.e.d.a.b.AbstractC0065e w(JsonReader jsonReader) throws IOException {
        A.e.d.a.b.AbstractC0065e.AbstractC0066a abstractC0066aA = A.e.d.a.b.AbstractC0065e.a();
        jsonReader.beginObject();
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            strNextName.getClass();
            switch (strNextName) {
                case "frames":
                    abstractC0066aA.b(k(jsonReader, new f()));
                    break;
                case "name":
                    abstractC0066aA.d(jsonReader.nextString());
                    break;
                case "importance":
                    abstractC0066aA.c(jsonReader.nextInt());
                    break;
                default:
                    jsonReader.skipValue();
                    break;
            }
        }
        jsonReader.endObject();
        return abstractC0066aA.a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static A.d.b x(JsonReader jsonReader) throws IOException {
        A.d.b.a aVarA = A.d.b.a();
        jsonReader.beginObject();
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            strNextName.getClass();
            if (strNextName.equals("filename")) {
                aVarA.c(jsonReader.nextString());
            } else if (strNextName.equals("contents")) {
                aVarA.b(Base64.decode(jsonReader.nextString(), 2));
            } else {
                jsonReader.skipValue();
            }
        }
        jsonReader.endObject();
        return aVarA.a();
    }

    private static A.d y(JsonReader jsonReader) throws IOException {
        A.d.a aVarA = A.d.a();
        jsonReader.beginObject();
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            strNextName.getClass();
            if (strNextName.equals("files")) {
                aVarA.b(k(jsonReader, new a() { // from class: L5.c
                    @Override // L5.g.a
                    public final Object a(JsonReader jsonReader2) {
                        return g.x(jsonReader2);
                    }
                }));
            } else if (strNextName.equals("orgId")) {
                aVarA.c(jsonReader.nextString());
            } else {
                jsonReader.skipValue();
            }
        }
        jsonReader.endObject();
        return aVarA.a();
    }

    private static A.e.AbstractC0070e z(JsonReader jsonReader) throws IOException {
        A.e.AbstractC0070e.a aVarA = A.e.AbstractC0070e.a();
        jsonReader.beginObject();
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            strNextName.getClass();
            switch (strNextName) {
                case "buildVersion":
                    aVarA.b(jsonReader.nextString());
                    break;
                case "jailbroken":
                    aVarA.c(jsonReader.nextBoolean());
                    break;
                case "version":
                    aVarA.e(jsonReader.nextString());
                    break;
                case "platform":
                    aVarA.d(jsonReader.nextInt());
                    break;
                default:
                    jsonReader.skipValue();
                    break;
            }
        }
        jsonReader.endObject();
        return aVarA.a();
    }

    public A D(String str) throws IOException {
        try {
            JsonReader jsonReader = new JsonReader(new StringReader(str));
            try {
                A A10 = A(jsonReader);
                jsonReader.close();
                return A10;
            } catch (Throwable th) {
                try {
                    jsonReader.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
                throw th;
            }
        } catch (IllegalStateException e10) {
            throw new IOException(e10);
        }
    }

    public String E(A a10) {
        return f6601a.b(a10);
    }

    public A.e.d g(String str) throws IOException {
        try {
            JsonReader jsonReader = new JsonReader(new StringReader(str));
            try {
                A.e.d dVarN = n(jsonReader);
                jsonReader.close();
                return dVarN;
            } catch (Throwable th) {
                try {
                    jsonReader.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
                throw th;
            }
        } catch (IllegalStateException e10) {
            throw new IOException(e10);
        }
    }

    public String h(A.e.d dVar) {
        return f6601a.b(dVar);
    }
}
