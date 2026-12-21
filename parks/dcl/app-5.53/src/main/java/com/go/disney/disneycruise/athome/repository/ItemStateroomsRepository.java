package com.go.disney.disneycruise.athome.repository;

import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.go.disney.disneycruise.athome.database.reservations.ItemStateroomLocalDataSource;
import com.go.disney.disneycruise.athome.model.reservation.ItemStateroom;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ItemStateroomsRepository.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0014\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007H\u0086@¢\u0006\u0002\u0010\tR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\n"}, d2 = {"Lcom/go/disney/disneycruise/athome/repository/ItemStateroomsRepository;", "", "itemStateroomLocalDataSource", "Lcom/go/disney/disneycruise/athome/database/reservations/ItemStateroomLocalDataSource;", "<init>", "(Lcom/go/disney/disneycruise/athome/database/reservations/ItemStateroomLocalDataSource;)V", "getAllStaterooms", "", "Lcom/go/disney/disneycruise/athome/model/reservation/ItemStateroom;", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "dcl-athome_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
public final class ItemStateroomsRepository {
    public static final int $stable = 8;
    private final ItemStateroomLocalDataSource itemStateroomLocalDataSource;

    @Inject
    public ItemStateroomsRepository(ItemStateroomLocalDataSource itemStateroomLocalDataSource) {
        Intrinsics.checkNotNullParameter(itemStateroomLocalDataSource, "itemStateroomLocalDataSource");
        this.itemStateroomLocalDataSource = itemStateroomLocalDataSource;
    }

    public final Object getAllStaterooms(Continuation<? super List<? extends ItemStateroom>> continuation) {
        return this.itemStateroomLocalDataSource.getAllItemStaterooms(continuation);
    }
}
