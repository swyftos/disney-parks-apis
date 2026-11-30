package ak;

import java.util.Date;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes13.dex */
public final class d8 {

    @Nullable
    public final String a;
    public final int b;

    @NotNull
    public final fj.e.b c;

    @NotNull
    public final String d;

    @NotNull
    public final String e;

    @Nullable
    public final String f;

    @Nullable
    public final String g;

    @NotNull
    public final String h;

    @NotNull
    public final JSONObject i;

    @NotNull
    public final JSONObject j;

    @NotNull
    public final JSONArray k;
    public final long l;

    public static final class a {

        @NotNull
        public final fj.e.b a;

        @NotNull
        public final String b;

        @NotNull
        public final String c;

        @Nullable
        public final String d;

        @Nullable
        public final String e;

        @NotNull
        public final String f;

        @NotNull
        public final JSONObject g;

        @NotNull
        public final JSONObject h;

        @NotNull
        public final JSONArray i;
        public final long j;

        @Nullable
        public String k;
        public int l;

        public a(@NotNull fj.e eVar) {
            Intrinsics.checkNotNullParameter(eVar, "deviceInfo");
            this.a = eVar.k();
            this.b = eVar.h();
            this.c = eVar.p();
            this.d = eVar.g();
            this.e = eVar.f();
            this.f = eVar.q();
            this.g = eVar.A();
            this.h = eVar.b(zi.c.a(pi.a.INSTANCE.a(), "heatmap"));
            this.i = new JSONArray();
            this.j = new Date().getTime();
        }
    }

    public d8(a aVar) {
        this.a = aVar.k;
        this.b = aVar.l;
        this.c = aVar.a;
        this.d = aVar.b;
        this.e = aVar.c;
        this.f = aVar.d;
        this.g = aVar.e;
        this.h = aVar.f;
        this.i = aVar.g;
        this.j = aVar.h;
        this.k = aVar.i;
        this.l = aVar.j;
    }
}
