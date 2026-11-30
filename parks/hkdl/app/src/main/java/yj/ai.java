package yj;

import android.net.Uri;
import com.baidu.platform.comapi.map.MapBundleKey;
import com.contentsquare.android.core.features.config.model.JsonConfig;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
@SourceDebugExtension({"SMAP\nSrUrlGenerator.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SrUrlGenerator.kt\ncom/contentsquare/android/internal/features/sessionreplay/processing/SrUrlGenerator\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,93:1\n1855#2,2:94\n*S KotlinDebug\n*F\n+ 1 SrUrlGenerator.kt\ncom/contentsquare/android/internal/features/sessionreplay/processing/SrUrlGenerator\n*L\n68#1:94,2\n*E\n"})
public final class ai {
    public final ah a;
    public final l b;
    public final cj.c c;
    public final List<v3> d;
    public final vi.b e;
    public final ej.d f;
    public String g;
    public int h;

    /* JADX WARN: Multi-variable type inference failed */
    public ai(ah ahVar, l lVar, cj.c cVar, List<? extends v3> list, vi.b bVar, ej.d dVar) {
        Intrinsics.checkNotNullParameter(ahVar, "configuration");
        Intrinsics.checkNotNullParameter(lVar, "endpointResolver");
        Intrinsics.checkNotNullParameter(cVar, "session");
        Intrinsics.checkNotNullParameter(list, "urlParameterProviders");
        Intrinsics.checkNotNullParameter(dVar, "buildInformation");
        this.a = ahVar;
        this.b = lVar;
        this.c = cVar;
        this.d = list;
        this.e = bVar;
        this.f = dVar;
        String strA = cVar.a();
        this.g = strA == null ? "" : strA;
        this.h = 1;
    }

    public final synchronized String a(q qVar) {
        String string;
        vi.b.C0257b c0257bB;
        try {
            Intrinsics.checkNotNullParameter(qVar, "sessionState");
            Map mapCreateMapBuilder = MapsKt.createMapBuilder();
            mapCreateMapBuilder.put("uu", this.g);
            mapCreateMapBuilder.put("rt", "5");
            mapCreateMapBuilder.put("v", this.f.i());
            mapCreateMapBuilder.put("av", this.f.d());
            mapCreateMapBuilder.put("ri", String.valueOf(this.h));
            mapCreateMapBuilder.put("hlm", String.valueOf(qVar.c == 1));
            JsonConfig.ProjectConfiguration projectConfigurationB = this.a.b.b();
            mapCreateMapBuilder.put(MapBundleKey.MapObjKey.OBJ_SS_ARROW_PANOID, String.valueOf(projectConfigurationB != null ? projectConfigurationB.getCsProjectId() : 0));
            mapCreateMapBuilder.put("sn", String.valueOf(qVar.a));
            mapCreateMapBuilder.put("pn", String.valueOf(qVar.b));
            vi.b bVar = this.e;
            if (bVar != null && (c0257bB = bVar.b()) != null) {
                mapCreateMapBuilder.put("happid", String.valueOf(c0257bB.getAppId()));
                mapCreateMapBuilder.put("hsid", String.valueOf(c0257bB.getSessionId()));
            }
            Iterator<T> it = this.d.iterator();
            while (it.hasNext()) {
                Pair<String, String> pairA = ((v3) it.next()).a();
                mapCreateMapBuilder.put((String) pairA.component1(), (String) pairA.component2());
            }
            Map mapBuild = MapsKt.build(mapCreateMapBuilder);
            this.h++;
            String strA = this.c.a();
            if (strA == null) {
                strA = "";
            }
            this.g = strA;
            if (qVar.c == 1) {
                this.h = 1;
            }
            Uri.Builder builderBuildUpon = Uri.parse(this.b.a).buildUpon();
            for (Map.Entry entry : mapBuild.entrySet()) {
                builderBuildUpon.appendQueryParameter((String) entry.getKey(), (String) entry.getValue());
            }
            string = builderBuildUpon.toString();
            Intrinsics.checkNotNullExpressionValue(string, "builder.toString()");
        } catch (Throwable th2) {
            throw th2;
        }
        return string;
    }
}
