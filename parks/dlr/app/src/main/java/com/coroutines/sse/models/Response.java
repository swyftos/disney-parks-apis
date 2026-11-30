package com.coroutines.sse.models;

import com.google.gson.JsonElement;
import com.google.gson.annotations.SerializedName;
import com.newrelic.agent.android.analytics.AnalyticsAttribute;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0080\b\u0018\u00002\u00020\u0001:\u0001\u0019B\u001b\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0002\u0010\u0007J\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J#\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0001J\u0013\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0003HÖ\u0001R$\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR\u001e\u0010\u0002\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000f¨\u0006\u001a"}, d2 = {"Lcom/inmobile/sse/models/Response;", "", "version", "", "objs", "", "Lcom/inmobile/sse/models/Response$Obj;", "(Ljava/lang/String;Ljava/util/List;)V", "getObjs", "()Ljava/util/List;", "setObjs", "(Ljava/util/List;)V", "getVersion", "()Ljava/lang/String;", "setVersion", "(Ljava/lang/String;)V", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "Obj", "sse_stNormalRelease"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final /* data */ class Response {

    /* JADX INFO: renamed from: ѳ04730473ѳ0473ѳ0473, reason: contains not printable characters */
    public static int f7890473047304730473 = 0;

    /* JADX INFO: renamed from: ѳ0473ѳ04730473ѳ0473, reason: contains not printable characters */
    public static int f7900473047304730473 = 2;

    /* JADX INFO: renamed from: ѳѳ0473ѳ0473ѳ0473, reason: contains not printable characters */
    public static int f791047304730473 = 52;

    /* JADX INFO: renamed from: ѳѳѳ04730473ѳ0473, reason: contains not printable characters */
    public static int f792047304730473 = 1;

    @SerializedName("objs")
    @NotNull
    private List<Obj> objs;

    @SerializedName("version")
    @NotNull
    private String version;

    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0003HÖ\u0001R\u001e\u0010\u0004\u001a\u00020\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\u001e\u0010\u0002\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000e¨\u0006\u0018"}, d2 = {"Lcom/inmobile/sse/models/Response$Obj;", "", AnalyticsAttribute.TYPE_ATTRIBUTE, "", "data", "Lcom/google/gson/JsonElement;", "(Ljava/lang/String;Lcom/google/gson/JsonElement;)V", "getData", "()Lcom/google/gson/JsonElement;", "setData", "(Lcom/google/gson/JsonElement;)V", "getType", "()Ljava/lang/String;", "setType", "(Ljava/lang/String;)V", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "sse_stNormalRelease"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final /* data */ class Obj {

        /* JADX INFO: renamed from: ѳ04730473ѳѳ04730473, reason: contains not printable characters */
        public static int f7930473047304730473 = 0;

        /* JADX INFO: renamed from: ѳ0473ѳ0473ѳ04730473, reason: contains not printable characters */
        public static int f7940473047304730473 = 2;

        /* JADX INFO: renamed from: ѳѳ0473ѳѳ04730473, reason: contains not printable characters */
        public static int f795047304730473 = 43;

        /* JADX INFO: renamed from: ѳѳѳ0473ѳ04730473, reason: contains not printable characters */
        public static int f796047304730473 = 1;

        @SerializedName("data")
        @NotNull
        private JsonElement data;

        @SerializedName(AnalyticsAttribute.TYPE_ATTRIBUTE)
        @NotNull
        private String type;

        public Obj(@NotNull String str, @NotNull JsonElement jsonElement) {
            Intrinsics.checkNotNullParameter(str, AnalyticsAttribute.TYPE_ATTRIBUTE);
            Intrinsics.checkNotNullParameter(jsonElement, "data");
            this.type = str;
            this.data = jsonElement;
        }

        public static /* synthetic */ Obj copy$default(Obj obj, String str, JsonElement jsonElement, int i, Object obj2) {
            if ((i & 1) != 0) {
                str = obj.type;
            }
            if ((i & 2) != 0) {
                jsonElement = obj.data;
            }
            int iM12000473047304730473 = m12000473047304730473();
            if ((iM12000473047304730473 * (m119904730473047304730473() + iM12000473047304730473)) % m1201047304730473() != 0) {
                f795047304730473 = 71;
                f7930473047304730473 = m12000473047304730473();
            }
            int i2 = f795047304730473;
            if (((f796047304730473 + i2) * i2) % f7940473047304730473 != f7930473047304730473) {
                f795047304730473 = 40;
                f7930473047304730473 = m12000473047304730473();
            }
            return obj.copy(str, jsonElement);
        }

        /* JADX INFO: renamed from: ѳ047304730473ѳ04730473, reason: contains not printable characters */
        public static int m119904730473047304730473() {
            return 1;
        }

        /* JADX INFO: renamed from: ѳѳ04730473ѳ04730473, reason: contains not printable characters */
        public static int m12000473047304730473() {
            return 89;
        }

        /* JADX INFO: renamed from: ѳѳѳѳ047304730473, reason: contains not printable characters */
        public static int m1201047304730473() {
            return 2;
        }

        @NotNull
        public final String component1() {
            int i = f795047304730473;
            int i2 = f796047304730473;
            int i3 = f7940473047304730473;
            if (((i + i2) * i) % i3 != f7930473047304730473) {
                if ((i * (i2 + i)) % i3 != 0) {
                    f795047304730473 = 87;
                    f7930473047304730473 = 60;
                }
                f795047304730473 = 46;
                f7930473047304730473 = m12000473047304730473();
            }
            return this.type;
        }

        @NotNull
        public final JsonElement component2() {
            JsonElement jsonElement = this.data;
            int i = f795047304730473;
            if (((f796047304730473 + i) * i) % f7940473047304730473 != f7930473047304730473) {
                f795047304730473 = m12000473047304730473();
                f7930473047304730473 = m12000473047304730473();
            }
            int i2 = f795047304730473;
            if ((i2 * (m119904730473047304730473() + i2)) % f7940473047304730473 != 0) {
                f795047304730473 = m12000473047304730473();
                f7930473047304730473 = 72;
            }
            return jsonElement;
        }

        @NotNull
        public final Obj copy(@NotNull String type, @NotNull JsonElement data) {
            Intrinsics.checkNotNullParameter(type, AnalyticsAttribute.TYPE_ATTRIBUTE);
            Intrinsics.checkNotNullParameter(data, "data");
            int i = f795047304730473;
            if ((i * (f796047304730473 + i)) % f7940473047304730473 != 0) {
                f795047304730473 = m12000473047304730473();
                f7930473047304730473 = 27;
                int iM12000473047304730473 = m12000473047304730473();
                if ((iM12000473047304730473 * (f796047304730473 + iM12000473047304730473)) % f7940473047304730473 != 0) {
                    f795047304730473 = 63;
                    f7930473047304730473 = 67;
                }
            }
            return new Obj(type, data);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Obj)) {
                return false;
            }
            Obj obj = (Obj) other;
            return Intrinsics.areEqual(this.type, obj.type) && Intrinsics.areEqual(this.data, obj.data);
        }

        @NotNull
        public final JsonElement getData() {
            int i = f795047304730473;
            if ((i * (f796047304730473 + i)) % f7940473047304730473 != 0) {
                f795047304730473 = m12000473047304730473();
                f7930473047304730473 = m12000473047304730473();
                int iM12000473047304730473 = m12000473047304730473();
                if ((iM12000473047304730473 * (m119904730473047304730473() + iM12000473047304730473)) % f7940473047304730473 != 0) {
                    f795047304730473 = m12000473047304730473();
                    f7930473047304730473 = 59;
                }
            }
            return this.data;
        }

        @NotNull
        public final String getType() {
            int i = f795047304730473;
            if (((f796047304730473 + i) * i) % f7940473047304730473 != f7930473047304730473) {
                f795047304730473 = m12000473047304730473();
                f7930473047304730473 = m12000473047304730473();
            }
            return this.type;
        }

        public int hashCode() {
            return (this.type.hashCode() * 31) + this.data.hashCode();
        }

        public final void setData(@NotNull JsonElement jsonElement) {
            Intrinsics.checkNotNullParameter(jsonElement, "<set-?>");
            int i = f795047304730473;
            if (((f796047304730473 + i) * i) % f7940473047304730473 != f7930473047304730473) {
                f795047304730473 = m12000473047304730473();
                f7930473047304730473 = 82;
            }
            int i2 = f795047304730473;
            if (((f796047304730473 + i2) * i2) % f7940473047304730473 != f7930473047304730473) {
                f795047304730473 = 3;
                f7930473047304730473 = 52;
            }
            this.data = jsonElement;
        }

        public final void setType(@NotNull String str) {
            int iM12000473047304730473 = m12000473047304730473();
            if ((iM12000473047304730473 * (f796047304730473 + iM12000473047304730473)) % m1201047304730473() != 0) {
                f795047304730473 = 6;
                f7930473047304730473 = m12000473047304730473();
            }
            if (((f795047304730473 + m119904730473047304730473()) * f795047304730473) % m1201047304730473() != f7930473047304730473) {
                f795047304730473 = m12000473047304730473();
                f7930473047304730473 = m12000473047304730473();
            }
            Intrinsics.checkNotNullParameter(str, "<set-?>");
            this.type = str;
        }

        @NotNull
        public String toString() {
            int iM12000473047304730473 = m12000473047304730473();
            if ((iM12000473047304730473 * (f796047304730473 + iM12000473047304730473)) % f7940473047304730473 != 0) {
                f795047304730473 = m12000473047304730473();
                f7930473047304730473 = 53;
            }
            String str = this.type;
            int i = f795047304730473;
            if (((f796047304730473 + i) * i) % f7940473047304730473 != f7930473047304730473) {
                f795047304730473 = m12000473047304730473();
                f7930473047304730473 = m12000473047304730473();
            }
            return "Obj(type=" + str + ", data=" + this.data + ")";
        }
    }

    public Response(@NotNull String str, @NotNull List<Obj> list) {
        Intrinsics.checkNotNullParameter(str, "version");
        Intrinsics.checkNotNullParameter(list, "objs");
        this.version = str;
        this.objs = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ Response copy$default(Response response, String str, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            int i2 = f791047304730473;
            if ((i2 * (f792047304730473 + i2)) % f7900473047304730473 != 0) {
                f791047304730473 = 37;
                f7890473047304730473 = m11970473047304730473();
            }
            str = response.version;
        }
        if ((i & 2) != 0) {
            list = response.objs;
            int i3 = f791047304730473;
            if (((f792047304730473 + i3) * i3) % m1196047304730473() != m119804730473()) {
                f791047304730473 = m11970473047304730473();
                f7890473047304730473 = m11970473047304730473();
            }
        }
        return response.copy(str, list);
    }

    /* JADX INFO: renamed from: ѳ0473047304730473ѳ0473, reason: contains not printable characters */
    public static int m119504730473047304730473() {
        return 1;
    }

    /* JADX INFO: renamed from: ѳ0473ѳѳѳ04730473, reason: contains not printable characters */
    public static int m1196047304730473() {
        return 2;
    }

    /* JADX INFO: renamed from: ѳѳ047304730473ѳ0473, reason: contains not printable characters */
    public static int m11970473047304730473() {
        return 57;
    }

    /* JADX INFO: renamed from: ѳѳѳѳѳ04730473, reason: contains not printable characters */
    public static int m119804730473() {
        return 0;
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getVersion() {
        return this.version;
    }

    @NotNull
    public final List<Obj> component2() {
        List<Obj> list = this.objs;
        int i = f791047304730473;
        if ((i * (f792047304730473 + i)) % f7900473047304730473 != 0) {
            f791047304730473 = 36;
            f7890473047304730473 = 61;
        }
        int iM11970473047304730473 = m11970473047304730473();
        if ((iM11970473047304730473 * (f792047304730473 + iM11970473047304730473)) % f7900473047304730473 != 0) {
            f791047304730473 = m11970473047304730473();
            f7890473047304730473 = 61;
        }
        return list;
    }

    @NotNull
    public final Response copy(@NotNull String version, @NotNull List<Obj> objs) {
        Intrinsics.checkNotNullParameter(version, "version");
        Intrinsics.checkNotNullParameter(objs, "objs");
        Response response = new Response(version, objs);
        if (((f791047304730473 + m119504730473047304730473()) * f791047304730473) % f7900473047304730473 != f7890473047304730473) {
            f791047304730473 = 10;
            f7890473047304730473 = m11970473047304730473();
        }
        int i = f791047304730473;
        if (((f792047304730473 + i) * i) % f7900473047304730473 != f7890473047304730473) {
            f791047304730473 = m11970473047304730473();
            f7890473047304730473 = m11970473047304730473();
        }
        return response;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Response)) {
            return false;
        }
        Response response = (Response) other;
        return Intrinsics.areEqual(this.version, response.version) && Intrinsics.areEqual(this.objs, response.objs);
    }

    @NotNull
    public final List<Obj> getObjs() {
        return this.objs;
    }

    @NotNull
    public final String getVersion() {
        int i = f791047304730473;
        if (((f792047304730473 + i) * i) % f7900473047304730473 != f7890473047304730473) {
            f791047304730473 = 32;
            f7890473047304730473 = 17;
        }
        return this.version;
    }

    public int hashCode() {
        int iHashCode = this.version.hashCode() * 31;
        int iM119504730473047304730473 = f791047304730473 + m119504730473047304730473();
        int i = f791047304730473;
        int i2 = (iM119504730473047304730473 * i) % f7900473047304730473;
        if (((i + m119504730473047304730473()) * f791047304730473) % f7900473047304730473 != m119804730473()) {
            f791047304730473 = m11970473047304730473();
            f7890473047304730473 = 78;
        }
        if (i2 != f7890473047304730473) {
            f791047304730473 = 30;
            f7890473047304730473 = 1;
        }
        return iHashCode + this.objs.hashCode();
    }

    public final void setObjs(@NotNull List<Obj> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        int i = f791047304730473;
        if ((i * (f792047304730473 + i)) % f7900473047304730473 != 0) {
            f791047304730473 = 9;
            f7890473047304730473 = m11970473047304730473();
        }
        this.objs = list;
    }

    public final void setVersion(@NotNull String str) {
        int i = f791047304730473;
        if (((f792047304730473 + i) * i) % f7900473047304730473 != f7890473047304730473) {
            f791047304730473 = m11970473047304730473();
            f7890473047304730473 = m11970473047304730473();
        }
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.version = str;
    }

    @NotNull
    public String toString() {
        int i = f791047304730473;
        if (((f792047304730473 + i) * i) % f7900473047304730473 != f7890473047304730473) {
            f791047304730473 = m11970473047304730473();
            f7890473047304730473 = 63;
        }
        String str = this.version;
        int i2 = f791047304730473;
        if (((f792047304730473 + i2) * i2) % f7900473047304730473 != f7890473047304730473) {
            f791047304730473 = m11970473047304730473();
            f7890473047304730473 = 28;
        }
        return "Response(version=" + str + ", objs=" + this.objs + ")";
    }
}
