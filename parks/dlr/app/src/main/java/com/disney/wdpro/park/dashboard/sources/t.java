package com.disney.wdpro.park.dashboard.sources;

import com.disney.wdpro.support.dashboard.CardItem;
import com.disney.wdpro.support.dashboard.CardSource;
import com.disney.wdpro.support.dashboard.CardsWriter;
import com.disney.wdpro.support.dashboard.Constraints;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes21.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\b'\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0004¢\u0006\u0004\b\u0007\u0010\bJ)\u0010\u000e\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\t2\u0010\b\u0002\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u000bH\u0004¢\u0006\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0010¨\u0006\u0011"}, d2 = {"Lcom/disney/wdpro/park/dashboard/sources/t;", "Lcom/disney/wdpro/support/dashboard/CardSource;", "Lcom/disney/wdpro/park/dashboard/h;", "dashboardCache", "<init>", "(Lcom/disney/wdpro/park/dashboard/h;)V", "", "sourceGroupId", "()Ljava/lang/String;", "Lcom/disney/wdpro/support/dashboard/CardsWriter;", "writer", "", "dynamicIdsToKeep", "", "deleteCardItemsByGroupId", "(Lcom/disney/wdpro/support/dashboard/CardsWriter;Ljava/util/List;)V", "Lcom/disney/wdpro/park/dashboard/h;", "park-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nDynamicIdsSource.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DynamicIdsSource.kt\ncom/disney/wdpro/park/dashboard/sources/DynamicIdsSource\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,35:1\n827#2:36\n855#2,2:37\n1869#2,2:39\n*S KotlinDebug\n*F\n+ 1 DynamicIdsSource.kt\ncom/disney/wdpro/park/dashboard/sources/DynamicIdsSource\n*L\n26#1:36\n26#1:37,2\n28#1:39,2\n*E\n"})
public abstract class t implements CardSource {
    public static final int $stable = 8;

    @NotNull
    private final com.disney.wdpro.park.dashboard.h dashboardCache;

    public t(@NotNull com.disney.wdpro.park.dashboard.h hVar) {
        Intrinsics.checkNotNullParameter(hVar, "dashboardCache");
        this.dashboardCache = hVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void deleteCardItemsByGroupId$default(t tVar, CardsWriter cardsWriter, List list, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: deleteCardItemsByGroupId");
        }
        if ((i & 2) != 0) {
            list = null;
        }
        tVar.deleteCardItemsByGroupId(cardsWriter, list);
    }

    protected final void deleteCardItemsByGroupId(@NotNull CardsWriter writer, @Nullable List<String> dynamicIdsToKeep) {
        Intrinsics.checkNotNullParameter(writer, "writer");
        List<CardItem> listB = this.dashboardCache.b(sourceGroupId());
        if (listB != null) {
            ArrayList arrayList = new ArrayList();
            for (Object obj : listB) {
                if (!(dynamicIdsToKeep != null ? dynamicIdsToKeep.contains(((CardItem) obj).getDynamicModuleId()) : false)) {
                    arrayList.add(obj);
                }
            }
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                writer.delete(((CardItem) it.next()).getDynamicModuleId());
            }
        }
    }

    @NotNull
    public /* bridge */ String getMinAppVersion(@NotNull Constraints constraints) {
        return super.getMinAppVersion(constraints);
    }

    public /* bridge */ void onStopRefresh() {
        super.onStopRefresh();
    }

    @NotNull
    protected final String sourceGroupId() {
        String simpleName = getClass().getSimpleName();
        Intrinsics.checkNotNullExpressionValue(simpleName, "getSimpleName(...)");
        return simpleName;
    }
}
