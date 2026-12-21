package co.ujet.android.api.lib;

import android.net.Uri;
import co.ujet.android.api.constant.HttpMethod;
import java.io.File;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.text.Regex;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\u0018\u00002\u00020\u0001:\u0001\u0002¨\u0006\u0003"}, d2 = {"Lco/ujet/android/api/lib/HttpRequest;", "", "Builder", "ujet_basicRelease"}, k = 1, mv = {1, 8, 0})
public final class HttpRequest {
    public String a;
    public final HttpMethod b;
    public HashMap c;
    public String d;
    public List e;
    public int f;
    public File g;

    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lco/ujet/android/api/lib/HttpRequest$Builder;", "", "ujet_basicRelease"}, k = 1, mv = {1, 8, 0})
    @SourceDebugExtension({"SMAP\nHttpRequest.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HttpRequest.kt\nco/ujet/android/api/lib/HttpRequest$Builder\n+ 2 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n*L\n1#1,175:1\n126#2:176\n153#2,3:177\n*S KotlinDebug\n*F\n+ 1 HttpRequest.kt\nco/ujet/android/api/lib/HttpRequest$Builder\n*L\n164#1:176\n164#1:177,3\n*E\n"})
    public static final class Builder {
        public String a;
        public String b;
        public final HttpMethod c;
        public HashMap d;
        public HashMap e;
        public HashMap f;
        public String g;
        public List h;
        public int i;
        public File j;

        public Builder(String str) {
            HttpMethod httpMethod = HttpMethod.Post;
            Intrinsics.checkNotNullParameter(httpMethod, "method");
            this.a = str;
            this.c = httpMethod;
        }

        public final HttpRequest a() {
            HttpRequest httpRequest = new HttpRequest(b(), this.c);
            List list = this.h;
            httpRequest.e = list != null ? CollectionsKt.toList(list) : null;
            String str = this.g;
            if (str != null) {
                httpRequest.d = str;
            }
            HashMap map = this.f;
            if (map != null) {
                httpRequest.c = map;
            }
            int i = this.i;
            if (i > 0) {
                httpRequest.f = i;
            }
            File file = this.j;
            if (file != null) {
                httpRequest.g = file;
            }
            return httpRequest;
        }

        public final String b() {
            String strReplace;
            HashMap map = this.d;
            if (map != null) {
                for (Map.Entry entry : map.entrySet()) {
                    String str = (String) entry.getKey();
                    Object value = entry.getValue();
                    String str2 = this.a;
                    String strReplace2 = null;
                    if (str2 != null) {
                        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
                        strReplace = new Regex(a.a(new Object[]{str}, 1, "\\{%s\\}", "format(...)")).replace(str2, value.toString());
                    } else {
                        strReplace = null;
                    }
                    this.a = strReplace;
                    String str3 = this.b;
                    if (str3 != null) {
                        StringCompanionObject stringCompanionObject2 = StringCompanionObject.INSTANCE;
                        strReplace2 = new Regex(a.a(new Object[]{str}, 1, "\\{%s\\}", "format(...)")).replace(str3, value.toString());
                    }
                    this.b = strReplace2;
                }
            }
            StringBuilder sb = new StringBuilder();
            sb.append(this.a);
            String str4 = this.b;
            if (str4 != null) {
                sb.append(str4);
            }
            HashMap map2 = this.e;
            if (map2 != null) {
                ArrayList arrayList = new ArrayList(map2.size());
                for (Map.Entry entry2 : map2.entrySet()) {
                    arrayList.add(Uri.encode((String) entry2.getKey()) + "=" + Uri.encode(String.valueOf(entry2.getValue())));
                }
                String strJoinToString$default = CollectionsKt.joinToString$default(arrayList, "&", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 62, (Object) null);
                if (strJoinToString$default != null) {
                    sb.append("?" + strJoinToString$default);
                }
            }
            String string = sb.toString();
            Intrinsics.checkNotNullExpressionValue(string, "url.toString()");
            return string;
        }

        public Builder(String str, String str2, HttpMethod httpMethod) {
            Intrinsics.checkNotNullParameter(httpMethod, "method");
            this.a = str;
            this.b = str2;
            this.c = httpMethod;
        }

        public final Builder b(String str, Object obj) {
            Intrinsics.checkNotNullParameter(str, "key");
            HashMap map = this.e;
            if (map == null) {
                map = new HashMap();
            }
            map.put(str, obj);
            this.e = map;
            return this;
        }

        public final Builder a(String str, String str2) {
            Intrinsics.checkNotNullParameter(str, "key");
            Intrinsics.checkNotNullParameter(str2, "value");
            HashMap map = this.f;
            if (map == null) {
                map = new HashMap();
            }
            map.put(str, str2);
            this.f = map;
            return this;
        }

        public final Builder a(String str) {
            this.g = str;
            a("Content-Type", "application/json; charset=UTF-8");
            return this;
        }

        public final Builder a(MultipartContent... multipartContentArr) {
            Intrinsics.checkNotNullParameter(multipartContentArr, "multipartContents");
            List arrayList = this.h;
            if (arrayList == null) {
                arrayList = new ArrayList();
            }
            Collections.addAll(arrayList, Arrays.copyOf(multipartContentArr, multipartContentArr.length));
            this.h = arrayList;
            return this;
        }

        public final Builder a(String str, Object obj) {
            Intrinsics.checkNotNullParameter(str, "key");
            Intrinsics.checkNotNullParameter(obj, "value");
            HashMap map = this.d;
            if (map == null) {
                map = new HashMap();
            }
            map.put(str, obj);
            this.d = map;
            return this;
        }
    }

    public HttpRequest(String str, HttpMethod httpMethod) {
        this.a = str;
        this.b = httpMethod;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final File getG() {
        return this.g;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final HttpMethod getB() {
        return this.b;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final String getA() {
        return this.a;
    }

    public final String toString() {
        return "[" + this.b + "] " + this.a;
    }
}
