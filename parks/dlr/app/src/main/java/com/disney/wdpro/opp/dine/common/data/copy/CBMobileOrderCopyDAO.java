package com.disney.wdpro.opp.dine.common.data.copy;

import com.couchbase.lite.DataSource;
import com.couchbase.lite.Expression;
import com.couchbase.lite.Meta;
import com.couchbase.lite.QueryBuilder;
import com.couchbase.lite.SelectResult;
import com.couchbase.lite.Where;
import com.disney.wdpro.dash.couchbase.b0;
import com.disney.wdpro.dash.couchbase.g;
import com.disney.wdpro.dash.couchbase.i;
import com.disney.wdpro.dash.couchbase.w;
import com.disney.wdpro.opp.dine.common.data.config.MobileOrderMenuDisclaimers;
import com.disney.wdpro.opp.dine.common.data.gallery.LocationMediaGallery;
import com.disney.wdpro.opp.dine.common.data.gallery.MobileOrderMediaGallery;
import com.disney.wdpro.opp.dine.data.services.util.MooPath;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u0000 \u00162\u00020\u0001:\u0001\u0016B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0011\u0010\t\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\t\u0010\nJ\u0011\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0016¢\u0006\u0004\b\f\u0010\rJ\u001d\u0010\u0012\u001a\u00020\u00112\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000eH\u0016¢\u0006\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0014R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0015¨\u0006\u0017"}, d2 = {"Lcom/disney/wdpro/opp/dine/common/data/copy/CBMobileOrderCopyDAO;", "Lcom/disney/wdpro/opp/dine/common/data/copy/MobileOrderCopyRepository;", "Lcom/disney/wdpro/dash/couchbase/w;", "database", "Lcom/disney/wdpro/dash/couchbase/i;", "channel", "<init>", "(Lcom/disney/wdpro/dash/couchbase/w;Lcom/disney/wdpro/dash/couchbase/i;)V", "Lcom/disney/wdpro/opp/dine/common/data/copy/MobileOrderCopy;", "getRemoteCopy", "()Lcom/disney/wdpro/opp/dine/common/data/copy/MobileOrderCopy;", "Lcom/disney/wdpro/opp/dine/common/data/config/MobileOrderMenuDisclaimers;", "getDisclaimersConfiguration", "()Lcom/disney/wdpro/opp/dine/common/data/config/MobileOrderMenuDisclaimers;", "", "", MooPath.PATH_LOCATIONS, "Lcom/disney/wdpro/opp/dine/common/data/gallery/MobileOrderMediaGallery;", "getMediaGalleryData", "(Ljava/util/List;)Lcom/disney/wdpro/opp/dine/common/data/gallery/MobileOrderMediaGallery;", "Lcom/disney/wdpro/dash/couchbase/w;", "Lcom/disney/wdpro/dash/couchbase/i;", "Companion", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nCBMobileOrderCopyDAO.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CBMobileOrderCopyDAO.kt\ncom/disney/wdpro/opp/dine/common/data/copy/CBMobileOrderCopyDAO\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,76:1\n1563#2:77\n1634#2,3:78\n1193#2,2:81\n1267#2,4:83\n*S KotlinDebug\n*F\n+ 1 CBMobileOrderCopyDAO.kt\ncom/disney/wdpro/opp/dine/common/data/copy/CBMobileOrderCopyDAO\n*L\n43#1:77\n43#1:78,3\n63#1:81,2\n63#1:83,4\n*E\n"})
public final class CBMobileOrderCopyDAO implements MobileOrderCopyRepository {

    @NotNull
    private static final String COPY_DOC_ID = "mobile-order-copy";

    @NotNull
    private static final String COPY_RESULT_PROPERTY = "screens";

    @NotNull
    private static final String DISCLAIMERS_DOC_ID = "mobile-order-disclaimers";

    @NotNull
    private static final String DISCLAIMERS_RESULT_PROPERTY = "disabledDisclaimers";

    @NotNull
    private static final String MEDIA_GALLERY_COPY_DOC_ID = "mobile-order-gallery";

    @NotNull
    private static final String MEDIA_GALLERY_PROPERTY = "gallery";

    @NotNull
    private final i channel;

    @NotNull
    private final w database;
    public static final int $stable = 8;

    public CBMobileOrderCopyDAO(@NotNull w wVar, @NotNull i iVar) {
        Intrinsics.checkNotNullParameter(wVar, "database");
        Intrinsics.checkNotNullParameter(iVar, "channel");
        this.database = wVar;
        this.channel = iVar;
    }

    @Override // com.disney.wdpro.opp.dine.common.data.copy.MobileOrderCopyRepository
    @Nullable
    public MobileOrderMenuDisclaimers getDisclaimersConfiguration() {
        Where where = QueryBuilder.select(new SelectResult[]{SelectResult.property(DISCLAIMERS_RESULT_PROPERTY)}).from(DataSource.database(this.database.H())).where(Meta.id.equalTo(Expression.string(this.database.getDocumentMetaId(DISCLAIMERS_DOC_ID, this.channel))));
        Intrinsics.checkNotNullExpressionValue(where, "where(...)");
        return (MobileOrderMenuDisclaimers) CollectionsKt.lastOrNull(new g(where, MobileOrderMenuDisclaimers.class, (b0) null, (Long) null, 12, (DefaultConstructorMarker) null));
    }

    @Override // com.disney.wdpro.opp.dine.common.data.copy.MobileOrderCopyRepository
    @NotNull
    public MobileOrderMediaGallery getMediaGalleryData(@NotNull List<String> locations) {
        Intrinsics.checkNotNullParameter(locations, MooPath.PATH_LOCATIONS);
        List<String> list = locations;
        ArrayList<Pair> arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        for (String str : list) {
            Where where = QueryBuilder.select(new SelectResult[]{SelectResult.property(MEDIA_GALLERY_PROPERTY)}).from(DataSource.database(this.database.H())).where(Meta.id.equalTo(Expression.string(this.database.getDocumentMetaId("mobile-order-gallery_" + str, this.channel))));
            Intrinsics.checkNotNullExpressionValue(where, "where(...)");
            LocationMediaGallery locationMediaGallery = (LocationMediaGallery) CollectionsKt.lastOrNull(new g(where, LocationMediaGallery.class, (b0) null, (Long) null, 12, (DefaultConstructorMarker) null));
            if (locationMediaGallery == null) {
                locationMediaGallery = new LocationMediaGallery(CollectionsKt.emptyList());
            }
            arrayList.add(TuplesKt.to(str, locationMediaGallery));
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault(arrayList, 10)), 16));
        for (Pair pair : arrayList) {
            Pair pair2 = TuplesKt.to(pair.getFirst(), pair.getSecond());
            linkedHashMap.put(pair2.getFirst(), pair2.getSecond());
        }
        return new MobileOrderMediaGallery(linkedHashMap);
    }

    @Override // com.disney.wdpro.opp.dine.common.data.copy.MobileOrderCopyRepository
    @Nullable
    public MobileOrderCopy getRemoteCopy() {
        Where where = QueryBuilder.select(new SelectResult[]{SelectResult.property(COPY_RESULT_PROPERTY)}).from(DataSource.database(this.database.H())).where(Meta.id.equalTo(Expression.string(this.database.getDocumentMetaId(COPY_DOC_ID, this.channel))));
        Intrinsics.checkNotNullExpressionValue(where, "where(...)");
        return (MobileOrderCopy) CollectionsKt.lastOrNull(new g(where, MobileOrderCopy.class, (b0) null, (Long) null, 12, (DefaultConstructorMarker) null));
    }
}
