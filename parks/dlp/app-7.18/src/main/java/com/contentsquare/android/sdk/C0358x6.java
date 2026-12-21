package com.contentsquare.android.sdk;

import android.net.Uri;
import com.contentsquare.android.core.communication.HeapInterface;
import com.contentsquare.android.core.features.config.model.JsonConfig;
import com.contentsquare.android.core.system.DeviceInfo;
import com.contentsquare.android.core.utils.BuildInformation;
import com.contentsquare.android.core.utils.ConstantsKt;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: com.contentsquare.android.sdk.x6, reason: case insensitive filesystem */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes2.dex */
@SourceDebugExtension({"SMAP\nSrUrlGenerator.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SrUrlGenerator.kt\ncom/contentsquare/android/internal/features/sessionreplay/processing/SrUrlGenerator\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,93:1\n1855#2,2:94\n*S KotlinDebug\n*F\n+ 1 SrUrlGenerator.kt\ncom/contentsquare/android/internal/features/sessionreplay/processing/SrUrlGenerator\n*L\n68#1:94,2\n*E\n"})
public final class C0358x6 {

    @NotNull
    public final D5 a;

    @NotNull
    public final C0246m1 b;

    @NotNull
    public final L7 c;

    @NotNull
    public final List<J7> d;

    @Nullable
    public final HeapInterface e;

    @NotNull
    public final BuildInformation f;

    @NotNull
    public String g;
    public int h;

    /* JADX WARN: Multi-variable type inference failed */
    public C0358x6(@NotNull D5 d5, @NotNull C0246m1 c0246m1, @NotNull L7 l7, @NotNull List<? extends J7> list, @Nullable HeapInterface heapInterface, @NotNull BuildInformation buildInformation) {
        Intrinsics.checkNotNullParameter(d5, "configuration");
        Intrinsics.checkNotNullParameter(c0246m1, "endpointResolver");
        Intrinsics.checkNotNullParameter(l7, "userId");
        Intrinsics.checkNotNullParameter(list, "urlParameterProviders");
        Intrinsics.checkNotNullParameter(buildInformation, "buildInformation");
        this.a = d5;
        this.b = c0246m1;
        this.c = l7;
        this.d = list;
        this.e = heapInterface;
        this.f = buildInformation;
        this.g = l7.a();
        this.h = 1;
    }

    @NotNull
    public final synchronized String a(@NotNull N5 n5) {
        String string;
        HeapInterface.HeapMetadata heapMetadata;
        try {
            Intrinsics.checkNotNullParameter(n5, "sessionState");
            Map mapCreateMapBuilder = MapsKt.createMapBuilder();
            mapCreateMapBuilder.put("uu", this.g);
            mapCreateMapBuilder.put("rt", "5");
            mapCreateMapBuilder.put("v", this.f.getSdkVersion());
            mapCreateMapBuilder.put(DeviceInfo.LABEL_APP_VERSION, this.f.getApplicationVersion());
            mapCreateMapBuilder.put("ri", String.valueOf(this.h));
            mapCreateMapBuilder.put(ConstantsKt.QUERY_PARAM_HAS_LAST_MESSAGE, String.valueOf(n5.c == 1));
            JsonConfig.ProjectConfiguration projectConfig = this.a.b.getProjectConfig();
            mapCreateMapBuilder.put("pid", String.valueOf(projectConfig != null ? projectConfig.getCsProjectId() : 0));
            mapCreateMapBuilder.put("sn", String.valueOf(n5.a));
            mapCreateMapBuilder.put("pn", String.valueOf(n5.b));
            HeapInterface heapInterface = this.e;
            if (heapInterface != null && (heapMetadata = heapInterface.getHeapMetadata()) != null) {
                mapCreateMapBuilder.put(HeapInterface.HEAP_APP_ID, String.valueOf(heapMetadata.getAppId()));
                mapCreateMapBuilder.put(HeapInterface.HEAP_SESSION_ID, String.valueOf(heapMetadata.getSessionId()));
            }
            Iterator<T> it = this.d.iterator();
            while (it.hasNext()) {
                Pair<String, String> pairA = ((J7) it.next()).a();
                mapCreateMapBuilder.put((String) pairA.component1(), (String) pairA.component2());
            }
            Map mapBuild = MapsKt.build(mapCreateMapBuilder);
            this.h++;
            this.g = this.c.a();
            if (n5.c == 1) {
                this.h = 1;
            }
            Uri.Builder builderBuildUpon = Uri.parse(this.b.a).buildUpon();
            for (Map.Entry entry : mapBuild.entrySet()) {
                builderBuildUpon.appendQueryParameter((String) entry.getKey(), (String) entry.getValue());
            }
            string = builderBuildUpon.toString();
            Intrinsics.checkNotNullExpressionValue(string, "builder.toString()");
        } catch (Throwable th) {
            throw th;
        }
        return string;
    }
}
