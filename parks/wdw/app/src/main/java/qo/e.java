package qo;

import com.disney.wdpro.eservices_ui.olci.utils.OlciAnalyticsUtils;
import gp.x;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.Regex;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\u0018\u0000 \u00022\u00020\u0001:\u0001\u0003¨\u0006\u0004"}, d2 = {"Lqo/e;", "", "Companion", "a", "facility-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class e {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: qo.e$a, reason: from kotlin metadata */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010$\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J+\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060\b2\u0006\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Lqo/e$a;", "", "<init>", "()V", "Lgp/x;", "finderItem", "", "viewType", "", "a", "(Lgp/x;Ljava/lang/String;)Ljava/util/Map;", "facility-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nFinderAnalyticsConstants.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FinderAnalyticsConstants.kt\ncom/disney/wdpro/facilityui/analytics/FinderAnalyticsConstants$FinderItemAnalytics$Companion\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 ArraysJVM.kt\nkotlin/collections/ArraysKt__ArraysJVMKt\n*L\n1#1,119:1\n742#2,9:120\n37#3,2:129\n*S KotlinDebug\n*F\n+ 1 FinderAnalyticsConstants.kt\ncom/disney/wdpro/facilityui/analytics/FinderAnalyticsConstants$FinderItemAnalytics$Companion\n*L\n111#1:120,9\n111#1:129,2\n*E\n"})
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static /* synthetic */ Map b(Companion companion, x xVar, String str, int i, Object obj) {
            if ((i & 2) != 0) {
                str = "Map";
            }
            return companion.a(xVar, str);
        }

        @NotNull
        public final Map<String, String> a(@NotNull x finderItem, @NotNull String viewType) {
            List listEmptyList;
            Intrinsics.checkNotNullParameter(finderItem, "finderItem");
            Intrinsics.checkNotNullParameter(viewType, "viewType");
            Pair pair = TuplesKt.to(OlciAnalyticsUtils.LINK_CATEGORY_KEY, "Finder");
            Pair pair2 = TuplesKt.to(OlciAnalyticsUtils.PAGE_DETAIL_NAME_KEY, finderItem.getName());
            String id = finderItem.getId();
            Intrinsics.checkNotNullExpressionValue(id, "getId(...)");
            List listSplit = new Regex(";").split(id, 0);
            if (listSplit.isEmpty()) {
                listEmptyList = CollectionsKt.emptyList();
            } else {
                ListIterator listIterator = listSplit.listIterator(listSplit.size());
                while (listIterator.hasPrevious()) {
                    if (((String) listIterator.previous()).length() != 0) {
                        listEmptyList = CollectionsKt.take(listSplit, listIterator.nextIndex() + 1);
                    }
                }
                listEmptyList = CollectionsKt.emptyList();
            }
            return MapsKt.mapOf(new Pair[]{pair, pair2, TuplesKt.to(OlciAnalyticsUtils.ONE_SOURCE_ID_KEY, ((String[]) listEmptyList.toArray(new String[0]))[0]), TuplesKt.to("entity.type", finderItem.getFacilityType().analyticsName()), TuplesKt.to("view.type", viewType)});
        }

        private Companion() {
        }
    }
}
