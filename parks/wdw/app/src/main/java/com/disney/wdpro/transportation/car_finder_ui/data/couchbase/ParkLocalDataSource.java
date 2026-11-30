package com.disney.wdpro.transportation.car_finder_ui.data.couchbase;

import com.disney.wdpro.dash.couchbase.b0;
import com.disney.wdpro.dash.couchbase.i;
import com.disney.wdpro.dash.couchbase.w;
import com.disney.wdpro.dash.g;
import com.disney.wdpro.transportation.car_finder_ui.data.couchbase.base.BaseCouchDataSource;
import com.disney.wdpro.transportation.car_finder_ui.data.model.ParkDataModel;
import com.disney.wdpro.transportation.car_finder_ui.data.model.ParkingLotProperties;
import com.disney.wdpro.transportation.car_finder_ui.domain.model.LocationModel;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes29.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u0000 \u00112\u00020\u00012\u00020\u0002:\u0001\u0011B\u0019\b\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0012\u0010\n\u001a\u0004\u0018\u00010\tH\u0096@¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\r\u001a\u00020\fH\u0096@¢\u0006\u0004\b\u000f\u0010\u0010¨\u0006\u0012"}, d2 = {"Lcom/disney/wdpro/transportation/car_finder_ui/data/couchbase/ParkLocalDataSource;", "Lcom/disney/wdpro/transportation/car_finder_ui/data/couchbase/base/BaseCouchDataSource;", "Lcom/disney/wdpro/transportation/car_finder_ui/data/couchbase/ParkRepository;", "Lcom/disney/wdpro/dash/couchbase/w;", "database", "Lcom/disney/wdpro/dash/couchbase/i;", "channel", "<init>", "(Lcom/disney/wdpro/dash/couchbase/w;Lcom/disney/wdpro/dash/couchbase/i;)V", "Lcom/disney/wdpro/transportation/car_finder_ui/data/model/ParkingLotProperties;", "getParkingLotProperties", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "parkingId", "Lcom/disney/wdpro/transportation/car_finder_ui/data/model/ParkDataModel;", "getParkModel", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Companion", "car-locator-ui_release"}, k = 1, mv = {2, 2, LocationModel.PARK_INDEX}, xi = 48)
@SourceDebugExtension({"SMAP\nParkLocalDataSource.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ParkLocalDataSource.kt\ncom/disney/wdpro/transportation/car_finder_ui/data/couchbase/ParkLocalDataSource\n+ 2 BaseCouchDataSource.kt\ncom/disney/wdpro/transportation/car_finder_ui/data/couchbase/base/BaseCouchDataSource\n*L\n1#1,27:1\n12#2,8:28\n12#2,8:36\n*S KotlinDebug\n*F\n+ 1 ParkLocalDataSource.kt\ncom/disney/wdpro/transportation/car_finder_ui/data/couchbase/ParkLocalDataSource\n*L\n16#1:28,8\n20#1:36,8\n*E\n"})
public final class ParkLocalDataSource extends BaseCouchDataSource implements ParkRepository {

    @NotNull
    private static final String PARKING_LOT_PROPERTIES = "parkingLotProperties";

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @Inject
    public ParkLocalDataSource(@NotNull w wVar, @NotNull i iVar) {
        super(wVar, iVar);
        Intrinsics.checkNotNullParameter(wVar, "database");
        Intrinsics.checkNotNullParameter(iVar, "channel");
    }

    @Override // com.disney.wdpro.transportation.car_finder_ui.data.couchbase.ParkRepository
    @Nullable
    public Object getParkModel(@NotNull String str, @NotNull Continuation<? super ParkDataModel> continuation) {
        g document = getDatabase().getDocument(getDatabase().getDocumentMetaId(str, getChannel()), ParkDataModel.class, (b0) null);
        Intrinsics.checkNotNullExpressionValue(document, "getDocument(...)");
        return (ParkDataModel) CollectionsKt.firstOrNull(document);
    }

    @Override // com.disney.wdpro.transportation.car_finder_ui.data.couchbase.ParkRepository
    @Nullable
    public Object getParkingLotProperties(@NotNull Continuation<? super ParkingLotProperties> continuation) {
        g document = getDatabase().getDocument(getDatabase().getDocumentMetaId(PARKING_LOT_PROPERTIES, getChannel()), ParkingLotProperties.class, (b0) null);
        Intrinsics.checkNotNullExpressionValue(document, "getDocument(...)");
        return (ParkingLotProperties) CollectionsKt.firstOrNull(document);
    }
}
