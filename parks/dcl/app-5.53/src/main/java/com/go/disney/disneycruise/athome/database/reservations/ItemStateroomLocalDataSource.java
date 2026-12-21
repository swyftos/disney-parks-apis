package com.go.disney.disneycruise.athome.database.reservations;

import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.go.disney.disneycruise.athome.database.reservations.daos.ItemStateroomDao;
import com.go.disney.disneycruise.athome.database.reservations.entities.ItemStateroomEntity;
import com.go.disney.disneycruise.athome.model.reservation.ItemStateroom;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: ItemStateroomLocalDataSource.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0014\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007H\u0086@¢\u0006\u0002\u0010\tR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\n"}, d2 = {"Lcom/go/disney/disneycruise/athome/database/reservations/ItemStateroomLocalDataSource;", "", "itemStateroomDao", "Lcom/go/disney/disneycruise/athome/database/reservations/daos/ItemStateroomDao;", "<init>", "(Lcom/go/disney/disneycruise/athome/database/reservations/daos/ItemStateroomDao;)V", "getAllItemStaterooms", "", "Lcom/go/disney/disneycruise/athome/model/reservation/ItemStateroom;", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "dcl-athome_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
@SourceDebugExtension({"SMAP\nItemStateroomLocalDataSource.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ItemStateroomLocalDataSource.kt\ncom/go/disney/disneycruise/athome/database/reservations/ItemStateroomLocalDataSource\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,18:1\n1557#2:19\n1628#2,3:20\n*S KotlinDebug\n*F\n+ 1 ItemStateroomLocalDataSource.kt\ncom/go/disney/disneycruise/athome/database/reservations/ItemStateroomLocalDataSource\n*L\n16#1:19\n16#1:20,3\n*E\n"})
public final class ItemStateroomLocalDataSource {
    public static final int $stable = 8;
    private final ItemStateroomDao itemStateroomDao;

    /* JADX INFO: renamed from: com.go.disney.disneycruise.athome.database.reservations.ItemStateroomLocalDataSource$getAllItemStaterooms$1, reason: invalid class name */
    /* JADX INFO: compiled from: ItemStateroomLocalDataSource.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    @DebugMetadata(c = "com.go.disney.disneycruise.athome.database.reservations.ItemStateroomLocalDataSource", f = "ItemStateroomLocalDataSource.kt", i = {}, l = {16}, m = "getAllItemStaterooms", n = {}, s = {})
    static final class AnonymousClass1 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ItemStateroomLocalDataSource.this.getAllItemStaterooms(this);
        }
    }

    @Inject
    public ItemStateroomLocalDataSource(ItemStateroomDao itemStateroomDao) {
        Intrinsics.checkNotNullParameter(itemStateroomDao, "itemStateroomDao");
        this.itemStateroomDao = itemStateroomDao;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object getAllItemStaterooms(Continuation<? super List<? extends ItemStateroom>> continuation) {
        AnonymousClass1 anonymousClass1;
        if (continuation instanceof AnonymousClass1) {
            anonymousClass1 = (AnonymousClass1) continuation;
            int i = anonymousClass1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                anonymousClass1.label = i - Integer.MIN_VALUE;
            } else {
                anonymousClass1 = new AnonymousClass1(continuation);
            }
        } else {
            anonymousClass1 = new AnonymousClass1(continuation);
        }
        Object allItemStaterooms = anonymousClass1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = anonymousClass1.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(allItemStaterooms);
            ItemStateroomDao itemStateroomDao = this.itemStateroomDao;
            anonymousClass1.label = 1;
            allItemStaterooms = itemStateroomDao.getAllItemStaterooms(anonymousClass1);
            if (allItemStaterooms == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(allItemStaterooms);
        }
        Iterable iterable = (Iterable) allItemStaterooms;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(iterable, 10));
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            arrayList.add(((ItemStateroomEntity) it.next()).toItemStateroom());
        }
        return arrayList;
    }
}
