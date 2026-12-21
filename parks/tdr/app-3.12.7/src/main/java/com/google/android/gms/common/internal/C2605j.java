package com.google.android.gms.common.internal;

import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: renamed from: com.google.android.gms.common.internal.j, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-basement@@18.3.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
@Deprecated
public class C2605j {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final C2604i f26739b = new C2604i("LibraryVersion", "");

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final C2605j f26740c = new C2605j();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ConcurrentHashMap f26741a = new ConcurrentHashMap();

    protected C2605j() {
    }

    public static C2605j a() {
        return f26740c;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v0 */
    /* JADX WARN: Type inference failed for: r3v1 */
    /* JADX WARN: Type inference failed for: r3v11 */
    /* JADX WARN: Type inference failed for: r3v14 */
    /* JADX WARN: Type inference failed for: r3v15 */
    /* JADX WARN: Type inference failed for: r3v16 */
    /* JADX WARN: Type inference failed for: r3v2, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r3v4 */
    /* JADX WARN: Type inference failed for: r3v5 */
    /* JADX WARN: Type inference failed for: r3v6, types: [java.lang.Object, java.lang.String] */
    /* JADX WARN: Type inference failed for: r3v7, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r3v8 */
    /* JADX WARN: Type inference failed for: r3v9 */
    /* JADX WARN: Type inference failed for: r4v0 */
    /* JADX WARN: Type inference failed for: r4v1 */
    /* JADX WARN: Type inference failed for: r4v7 */
    /* JADX WARN: Type inference failed for: r7v0 */
    @Deprecated
    public String b(String str) throws Throwable {
        ?? r10;
        InputStream resourceAsStream;
        C2608m.g(str, "Please provide a valid libraryName");
        if (this.f26741a.containsKey(str)) {
            return (String) this.f26741a.get(str);
        }
        Properties properties = new Properties();
        ?? r11 = 0;
        r11 = 0;
        r11 = 0;
        InputStream inputStream = null;
        try {
            try {
                resourceAsStream = C2605j.class.getResourceAsStream(String.format("/%s.properties", str));
                try {
                    if (resourceAsStream != null) {
                        properties.load(resourceAsStream);
                        String property = properties.getProperty("version", null);
                        f26739b.e("LibraryVersion", str + " version is " + property);
                        r11 = property;
                    } else {
                        f26739b.f("LibraryVersion", "Failed to get app version for libraryName: " + str);
                    }
                } catch (IOException e10) {
                    e = e10;
                    r10 = r11;
                    inputStream = resourceAsStream;
                    f26739b.d("LibraryVersion", "Failed to get app version for libraryName: " + str, e);
                    ?? r12 = r10;
                    resourceAsStream = inputStream;
                    r11 = r12;
                } catch (Throwable th) {
                    th = th;
                    r11 = resourceAsStream;
                    if (r11 != 0) {
                        A4.k.a(r11);
                    }
                    throw th;
                }
            } catch (Throwable th2) {
                th = th2;
            }
        } catch (IOException e11) {
            e = e11;
            r10 = 0;
        }
        if (resourceAsStream != null) {
            A4.k.a(resourceAsStream);
        }
        if (r11 == 0) {
            f26739b.b("LibraryVersion", ".properties file is dropped during release process. Failure to read app version is expected during Google internal testing where locally-built libraries are used");
            r11 = "UNKNOWN";
        }
        this.f26741a.put(str, r11);
        return r11;
    }
}
