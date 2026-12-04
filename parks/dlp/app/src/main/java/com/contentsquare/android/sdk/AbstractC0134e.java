package com.contentsquare.android.sdk;

import android.os.SystemClock;
import androidx.annotation.IntRange;
import com.contentsquare.android.core.features.logging.Logger;
import com.contentsquare.android.core.system.ConnectionType;
import com.contentsquare.android.core.system.DeviceInfo;
import java.util.UUID;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.contentsquare.android.sdk.e, reason: case insensitive filesystem */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\dlp-dex\classes2.dex */
public abstract class AbstractC0134e {

    @NotNull
    public static final Logger l = new Logger(null, 1, null);

    @NotNull
    public final String a;
    public final int b;

    @NotNull
    public final String c;

    @IntRange(from = 0, to = 2147483647L)
    public final int d;

    @NotNull
    public final ConnectionType e;

    @NotNull
    public final String f;

    @NotNull
    public final DeviceInfo.Orientation g;

    @NotNull
    public final JSONObject h;

    @IntRange(from = 0, to = 2147483647L)
    public final int i;
    public final long j;
    public final long k;

    /* JADX INFO: renamed from: com.contentsquare.android.sdk.e$a */
    public static abstract class a<T extends AbstractC0134e> {
        public final int a;

        @IntRange(from = 0, to = 2147483647L)
        public int c;

        @IntRange(from = 0, to = 2147483647L)
        public int h;

        @NotNull
        public String b = "";

        @NotNull
        public ConnectionType d = ConnectionType.CONNECTIVITY_ERROR;

        @NotNull
        public String e = "";

        @NotNull
        public DeviceInfo.Orientation f = DeviceInfo.Orientation.PORTRAIT;

        @NotNull
        public JSONObject g = new JSONObject();
        public long i = System.currentTimeMillis();
        public final long j = SystemClock.uptimeMillis();

        public a(int i) {
            this.a = i;
        }

        @NotNull
        public abstract T a();
    }

    public AbstractC0134e(@NotNull a<?> aVar) {
        Intrinsics.checkNotNullParameter(aVar, "builder");
        String string = UUID.randomUUID().toString();
        Intrinsics.checkNotNullExpressionValue(string, "randomUUID().toString()");
        this.a = string;
        this.b = aVar.a;
        this.c = aVar.b;
        this.d = aVar.c;
        this.e = aVar.d;
        this.f = aVar.e;
        this.g = aVar.f;
        this.h = aVar.g;
        this.i = aVar.h;
        this.j = aVar.i;
        this.k = aVar.j;
    }

    public abstract void a();
}
