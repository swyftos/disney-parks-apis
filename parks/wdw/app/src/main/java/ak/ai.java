package ak;

import android.net.Uri;
import com.contentsquare.android.core.features.config.model.JsonConfig;
import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes13.dex */
@SourceDebugExtension({"SMAP\nSrUrlGenerator.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SrUrlGenerator.kt\ncom/contentsquare/android/internal/features/sessionreplay/processing/SrUrlGenerator\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,93:1\n1855#2,2:94\n*S KotlinDebug\n*F\n+ 1 SrUrlGenerator.kt\ncom/contentsquare/android/internal/features/sessionreplay/processing/SrUrlGenerator\n*L\n68#1:94,2\n*E\n"})
public final class ai {

    @NotNull
    public final ah a;

    @NotNull
    public final l b;

    @NotNull
    public final ej.c c;

    @NotNull
    public final List<v3> d;

    @Nullable
    public final xi.b e;

    @NotNull
    public final gj.d f;

    @NotNull
    public String g;
    public int h;

    /* JADX WARN: Multi-variable type inference failed */
    public ai(@NotNull ah ahVar, @NotNull l lVar, @NotNull ej.c cVar, @NotNull List<? extends v3> list, @Nullable xi.b bVar, @NotNull gj.d dVar) {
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
        String userId = cVar.getUserId();
        this.g = userId == null ? ResidentOffersDataFactory.EMPTY_STRING : userId;
        this.h = 1;
    }

    @NotNull
    public final synchronized String a(@NotNull q qVar) {
        String string;
        xi.b.C0333b c0333bB;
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
            mapCreateMapBuilder.put("pid", String.valueOf(projectConfigurationB != null ? projectConfigurationB.getCsProjectId() : 0));
            mapCreateMapBuilder.put("sn", String.valueOf(qVar.a));
            mapCreateMapBuilder.put("pn", String.valueOf(qVar.b));
            xi.b bVar = this.e;
            if (bVar != null && (c0333bB = bVar.b()) != null) {
                mapCreateMapBuilder.put("happid", String.valueOf(c0333bB.getAppId()));
                mapCreateMapBuilder.put("hsid", String.valueOf(c0333bB.getSessionId()));
            }
            Iterator<T> it = this.d.iterator();
            while (it.hasNext()) {
                Pair<String, String> pairA = ((v3) it.next()).a();
                mapCreateMapBuilder.put((String) pairA.component1(), (String) pairA.component2());
            }
            Map mapBuild = MapsKt.build(mapCreateMapBuilder);
            this.h++;
            String userId = this.c.getUserId();
            if (userId == null) {
                userId = ResidentOffersDataFactory.EMPTY_STRING;
            }
            this.g = userId;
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
