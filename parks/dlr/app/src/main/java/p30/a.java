package p30;

import com.disney.wdpro.park.checklist.dao.ItemRefDto;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes21.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\t\b\u0017\u0018\u0000 $2\u00020\u0001:\u0001\u001dBI\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0004\u0012\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\u0004\u0012\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000b¢\u0006\u0004\b\u000e\u0010\u000fJ\u0015\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0010¢\u0006\u0004\b\u0011\u0010\u0012J\u0015\u0010\u0013\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0010¢\u0006\u0004\b\u0013\u0010\u0012J\u0015\u0010\u0014\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\u0010¢\u0006\u0004\b\u0014\u0010\u0012J\u0015\u0010\u0015\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u0010¢\u0006\u0004\b\u0015\u0010\u0012J\r\u0010\u0017\u001a\u00020\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u0015\u0010\u001a\u001a\u00020\u00162\u0006\u0010\u0019\u001a\u00020\f¢\u0006\u0004\b\u001a\u0010\u001bJ\r\u0010\u001d\u001a\u00020\u001c¢\u0006\u0004\b\u001d\u0010\u001eR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u001f\u001a\u0004\b \u0010!R\u001a\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\"R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\"R\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\"R\u001a\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010#¨\u0006%"}, d2 = {"Lp30/a;", "", "", a.SAMPLE_ID_KEY, "Lcom/disney/wdpro/dash/dao/j;", "Lp30/k;", "itemsDao", "Lp30/s;", "uiDao", "Lp30/i;", "exploreListDao", "Lcom/disney/wdpro/park/dashsecure/d;", "Lp30/f;", "completedItemsDao", "<init>", "(Ljava/lang/String;Lcom/disney/wdpro/dash/dao/j;Lcom/disney/wdpro/dash/dao/j;Lcom/disney/wdpro/dash/dao/j;Lcom/disney/wdpro/park/dashsecure/d;)V", "Lcom/disney/wdpro/dash/g;", "d", "()Lcom/disney/wdpro/dash/g;", "f", "c", "b", "", "g", "()Z", "value", "h", "(Lp30/f;)Z", "", "a", "()V", "Ljava/lang/String;", "e", "()Ljava/lang/String;", "Lcom/disney/wdpro/dash/dao/j;", "Lcom/disney/wdpro/park/dashsecure/d;", "Companion", "park-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public class a {

    @NotNull
    public static final String COMPLETED_ITEMS_KEY = "groupItems";

    @NotNull
    public static final String DASH_META_KEY = "dashMeta";

    @NotNull
    public static final String DOC_ID_KEY = "docId";

    @NotNull
    public static final String DOC_TYPE_KEY = "docType";

    @NotNull
    public static final String DOC_TYPE_VALUE = "checklist";

    @NotNull
    public static final String SAMPLE_ID_KEY = "sampleId";

    @NotNull
    private final com.disney.wdpro.park.dashsecure.d<CompletedItemsDto> completedItemsDao;

    @NotNull
    private final com.disney.wdpro.dash.dao.j<ExploreListDto> exploreListDao;

    @NotNull
    private final com.disney.wdpro.dash.dao.j<ItemsDto> itemsDao;

    @NotNull
    private final String sampleId;

    @NotNull
    private final com.disney.wdpro.dash.dao.j<UiDto> uiDao;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    /* JADX INFO: renamed from: p30.a$a, reason: collision with other inner class name and from kotlin metadata */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010$\n\u0002\b\n\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J/\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00010\t2\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\n\u0010\u000bR\u0014\u0010\f\u001a\u00020\u00078\u0006X\u0086T¢\u0006\u0006\n\u0004\b\f\u0010\rR\u0014\u0010\u000e\u001a\u00020\u00078\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u000e\u0010\rR\u0014\u0010\u000f\u001a\u00020\u00078\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u000f\u0010\rR\u0014\u0010\u0010\u001a\u00020\u00078\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0010\u0010\rR\u0014\u0010\u0011\u001a\u00020\u00078\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0011\u0010\rR\u0014\u0010\u0012\u001a\u00020\u00078\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0012\u0010\r¨\u0006\u0013"}, d2 = {"Lp30/a$a;", "", "<init>", "()V", "", "Lcom/disney/wdpro/park/checklist/dao/ItemRefDto;", a.COMPLETED_ITEMS_KEY, "", a.SAMPLE_ID_KEY, "", "a", "(Ljava/util/List;Ljava/lang/String;)Ljava/util/Map;", "COMPLETED_ITEMS_KEY", "Ljava/lang/String;", "SAMPLE_ID_KEY", "DASH_META_KEY", "DOC_ID_KEY", "DOC_TYPE_KEY", "DOC_TYPE_VALUE", "park-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final Map<String, Object> a(@NotNull List<ItemRefDto> groupItems, @NotNull String sampleId) {
            Intrinsics.checkNotNullParameter(groupItems, a.COMPLETED_ITEMS_KEY);
            Intrinsics.checkNotNullParameter(sampleId, a.SAMPLE_ID_KEY);
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put(a.SAMPLE_ID_KEY, sampleId);
            linkedHashMap.put(a.DASH_META_KEY, MapsKt.mapOf(new Pair[]{TuplesKt.to(a.DOC_ID_KEY, sampleId), TuplesKt.to(a.DOC_TYPE_KEY, a.DOC_TYPE_VALUE)}));
            linkedHashMap.put(a.COMPLETED_ITEMS_KEY, groupItems);
            return linkedHashMap;
        }

        private Companion() {
        }
    }

    @Inject
    public a(@NotNull String str, @NotNull com.disney.wdpro.dash.dao.j<ItemsDto> jVar, @NotNull com.disney.wdpro.dash.dao.j<UiDto> jVar2, @NotNull com.disney.wdpro.dash.dao.j<ExploreListDto> jVar3, @NotNull com.disney.wdpro.park.dashsecure.d<CompletedItemsDto> dVar) {
        Intrinsics.checkNotNullParameter(str, SAMPLE_ID_KEY);
        Intrinsics.checkNotNullParameter(jVar, "itemsDao");
        Intrinsics.checkNotNullParameter(jVar2, "uiDao");
        Intrinsics.checkNotNullParameter(jVar3, "exploreListDao");
        Intrinsics.checkNotNullParameter(dVar, "completedItemsDao");
        this.sampleId = str;
        this.itemsDao = jVar;
        this.uiDao = jVar2;
        this.exploreListDao = jVar3;
        this.completedItemsDao = dVar;
    }

    public final void a() {
        this.completedItemsDao.f(INSTANCE.a(new ArrayList<>(), this.sampleId));
    }

    @Nullable
    public final com.disney.wdpro.dash.g<CompletedItemsDto> b() {
        return this.completedItemsDao.c();
    }

    @Nullable
    public final com.disney.wdpro.dash.g<ExploreListDto> c() {
        return this.exploreListDao.b();
    }

    @Nullable
    public final com.disney.wdpro.dash.g<ItemsDto> d() {
        return this.itemsDao.b();
    }

    @NotNull
    /* JADX INFO: renamed from: e, reason: from getter */
    public final String getSampleId() {
        return this.sampleId;
    }

    @Nullable
    public final com.disney.wdpro.dash.g<UiDto> f() {
        return this.uiDao.b();
    }

    public final boolean g() {
        return this.completedItemsDao.g();
    }

    public final boolean h(@NotNull CompletedItemsDto value) {
        Intrinsics.checkNotNullParameter(value, "value");
        return this.completedItemsDao.h(INSTANCE.a(value.a(), this.sampleId));
    }
}
