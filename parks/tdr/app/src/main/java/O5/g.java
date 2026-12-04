package O5;

import N5.A;
import N5.B;
import N5.C0694a;
import android.util.Base64;
import android.util.JsonReader;
import java.io.IOException;
import java.io.StringReader;
import java.util.ArrayList;

/* JADX INFO: compiled from: CrashlyticsReportJsonTransform.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public class g {
    private static final W5.a a = new Y5.d().j(C0694a.a).k(true).i();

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
                    bVarA.f(k(jsonReader, new a() { // from class: O5.b
                        @Override // O5.g.a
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
        A.e.a.AbstractC0013a abstractC0013aA = A.e.a.a();
        jsonReader.beginObject();
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            strNextName.getClass();
            switch (strNextName) {
                case "identifier":
                    abstractC0013aA.e(jsonReader.nextString());
                    break;
                case "developmentPlatform":
                    abstractC0013aA.b(jsonReader.nextString());
                    break;
                case "developmentPlatformVersion":
                    abstractC0013aA.c(jsonReader.nextString());
                    break;
                case "version":
                    abstractC0013aA.g(jsonReader.nextString());
                    break;
                case "installationUuid":
                    abstractC0013aA.f(jsonReader.nextString());
                    break;
                case "displayVersion":
                    abstractC0013aA.d(jsonReader.nextString());
                    break;
                default:
                    jsonReader.skipValue();
                    break;
            }
        }
        jsonReader.endObject();
        return abstractC0013aA.a();
    }

    private static A.a j(JsonReader jsonReader) throws IOException {
        A.a.AbstractC0012a abstractC0012aA = A.a.a();
        jsonReader.beginObject();
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            strNextName.getClass();
            switch (strNextName) {
                case "pid":
                    abstractC0012aA.c(jsonReader.nextInt());
                    break;
                case "pss":
                    abstractC0012aA.e(jsonReader.nextLong());
                    break;
                case "rss":
                    abstractC0012aA.g(jsonReader.nextLong());
                    break;
                case "timestamp":
                    abstractC0012aA.h(jsonReader.nextLong());
                    break;
                case "processName":
                    abstractC0012aA.d(jsonReader.nextString());
                    break;
                case "reasonCode":
                    abstractC0012aA.f(jsonReader.nextInt());
                    break;
                case "traceFile":
                    abstractC0012aA.i(jsonReader.nextString());
                    break;
                case "importance":
                    abstractC0012aA.b(jsonReader.nextInt());
                    break;
                default:
                    jsonReader.skipValue();
                    break;
            }
        }
        jsonReader.endObject();
        return abstractC0012aA.a();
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
        A.e.d.a.AbstractC0014a abstractC0014aA = A.e.d.a.a();
        jsonReader.beginObject();
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            strNextName.getClass();
            switch (strNextName) {
                case "background":
                    abstractC0014aA.b(Boolean.valueOf(jsonReader.nextBoolean()));
                    break;
                case "execution":
                    abstractC0014aA.d(r(jsonReader));
                    break;
                case "internalKeys":
                    abstractC0014aA.e(k(jsonReader, new a() { // from class: O5.a
                        @Override // O5.g.a
                        public final Object a(JsonReader jsonReader2) {
                            return g.l(jsonReader2);
                        }
                    }));
                    break;
                case "customAttributes":
                    abstractC0014aA.c(k(jsonReader, new a() { // from class: O5.a
                        @Override // O5.g.a
                        public final Object a(JsonReader jsonReader2) {
                            return g.l(jsonReader2);
                        }
                    }));
                    break;
                case "uiOrientation":
                    abstractC0014aA.f(jsonReader.nextInt());
                    break;
                default:
                    jsonReader.skipValue();
                    break;
            }
        }
        jsonReader.endObject();
        return abstractC0014aA.a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static A.e.d.a.b.AbstractC0015a p(JsonReader jsonReader) throws IOException {
        A.e.d.a.b.AbstractC0015a.AbstractC0016a abstractC0016aA = A.e.d.a.b.AbstractC0015a.a();
        jsonReader.beginObject();
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            strNextName.getClass();
            switch (strNextName) {
                case "name":
                    abstractC0016aA.c(jsonReader.nextString());
                    break;
                case "size":
                    abstractC0016aA.d(jsonReader.nextLong());
                    break;
                case "uuid":
                    abstractC0016aA.f(Base64.decode(jsonReader.nextString(), 2));
                    break;
                case "baseAddress":
                    abstractC0016aA.b(jsonReader.nextLong());
                    break;
                default:
                    jsonReader.skipValue();
                    break;
            }
        }
        jsonReader.endObject();
        return abstractC0016aA.a();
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
        A.e.d.a.b.AbstractC0017b abstractC0017bA = A.e.d.a.b.a();
        jsonReader.beginObject();
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            strNextName.getClass();
            switch (strNextName) {
                case "appExitInfo":
                    abstractC0017bA.b(j(jsonReader));
                    break;
                case "threads":
                    abstractC0017bA.f(k(jsonReader, new a() { // from class: O5.d
                        @Override // O5.g.a
                        public final Object a(JsonReader jsonReader2) {
                            return g.w(jsonReader2);
                        }
                    }));
                    break;
                case "signal":
                    abstractC0017bA.e(v(jsonReader));
                    break;
                case "binaries":
                    abstractC0017bA.c(k(jsonReader, new a() { // from class: O5.e
                        @Override // O5.g.a
                        public final Object a(JsonReader jsonReader2) {
                            return g.p(jsonReader2);
                        }
                    }));
                    break;
                case "exception":
                    abstractC0017bA.d(s(jsonReader));
                    break;
                default:
                    jsonReader.skipValue();
                    break;
            }
        }
        jsonReader.endObject();
        return abstractC0017bA.a();
    }

    private static A.e.d.a.b.c s(JsonReader jsonReader) throws IOException {
        A.e.d.a.b.c.AbstractC0018a abstractC0018aA = A.e.d.a.b.c.a();
        jsonReader.beginObject();
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            strNextName.getClass();
            switch (strNextName) {
                case "frames":
                    abstractC0018aA.c(k(jsonReader, new f()));
                    break;
                case "reason":
                    abstractC0018aA.e(jsonReader.nextString());
                    break;
                case "type":
                    abstractC0018aA.f(jsonReader.nextString());
                    break;
                case "causedBy":
                    abstractC0018aA.b(s(jsonReader));
                    break;
                case "overflowCount":
                    abstractC0018aA.d(jsonReader.nextInt());
                    break;
                default:
                    jsonReader.skipValue();
                    break;
            }
        }
        jsonReader.endObject();
        return abstractC0018aA.a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static A.e.d.a.b.AbstractC0021e.AbstractC0023b t(JsonReader jsonReader) throws IOException {
        A.e.d.a.b.AbstractC0021e.AbstractC0023b.AbstractC0024a abstractC0024aA = A.e.d.a.b.AbstractC0021e.AbstractC0023b.a();
        jsonReader.beginObject();
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            strNextName.getClass();
            switch (strNextName) {
                case "offset":
                    abstractC0024aA.d(jsonReader.nextLong());
                    break;
                case "symbol":
                    abstractC0024aA.f(jsonReader.nextString());
                    break;
                case "pc":
                    abstractC0024aA.e(jsonReader.nextLong());
                    break;
                case "file":
                    abstractC0024aA.b(jsonReader.nextString());
                    break;
                case "importance":
                    abstractC0024aA.c(jsonReader.nextInt());
                    break;
                default:
                    jsonReader.skipValue();
                    break;
            }
        }
        jsonReader.endObject();
        return abstractC0024aA.a();
    }

    private static A.e.d.AbstractC0025d u(JsonReader jsonReader) throws IOException {
        A.e.d.AbstractC0025d.a aVarA = A.e.d.AbstractC0025d.a();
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

    private static A.e.d.a.b.AbstractC0019d v(JsonReader jsonReader) throws IOException {
        A.e.d.a.b.AbstractC0019d.AbstractC0020a abstractC0020aA = A.e.d.a.b.AbstractC0019d.a();
        jsonReader.beginObject();
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            strNextName.getClass();
            switch (strNextName) {
                case "address":
                    abstractC0020aA.b(jsonReader.nextLong());
                    break;
                case "code":
                    abstractC0020aA.c(jsonReader.nextString());
                    break;
                case "name":
                    abstractC0020aA.d(jsonReader.nextString());
                    break;
                default:
                    jsonReader.skipValue();
                    break;
            }
        }
        jsonReader.endObject();
        return abstractC0020aA.a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static A.e.d.a.b.AbstractC0021e w(JsonReader jsonReader) throws IOException {
        A.e.d.a.b.AbstractC0021e.AbstractC0022a abstractC0022aA = A.e.d.a.b.AbstractC0021e.a();
        jsonReader.beginObject();
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            strNextName.getClass();
            switch (strNextName) {
                case "frames":
                    abstractC0022aA.b(k(jsonReader, new f()));
                    break;
                case "name":
                    abstractC0022aA.d(jsonReader.nextString());
                    break;
                case "importance":
                    abstractC0022aA.c(jsonReader.nextInt());
                    break;
                default:
                    jsonReader.skipValue();
                    break;
            }
        }
        jsonReader.endObject();
        return abstractC0022aA.a();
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
                aVarA.b(k(jsonReader, new a() { // from class: O5.c
                    @Override // O5.g.a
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

    private static A.e.AbstractC0026e z(JsonReader jsonReader) throws IOException {
        A.e.AbstractC0026e.a aVarA = A.e.AbstractC0026e.a();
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
                A A = A(jsonReader);
                jsonReader.close();
                return A;
            } catch (Throwable th) {
                try {
                    jsonReader.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
                throw th;
            }
        } catch (IllegalStateException e) {
            throw new IOException(e);
        }
    }

    public String E(A a2) {
        return a.b(a2);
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
        } catch (IllegalStateException e) {
            throw new IOException(e);
        }
    }

    public String h(A.e.d dVar) {
        return a.b(dVar);
    }
}
