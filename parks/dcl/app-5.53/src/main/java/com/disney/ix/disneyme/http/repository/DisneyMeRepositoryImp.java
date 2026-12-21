package com.disney.ix.disneyme.http.repository;

import com.braze.models.FeatureFlag;
import com.couchbase.lite.internal.core.C4Constants;
import com.disney.ix.disneyme.core.domain.IxDisneyMeRepository;
import com.disney.ix.disneyme.core.domain.IxDisneyMeService;
import com.disney.ix.disneyme.core.models.dna.Dna;
import com.disney.ix.disneyme.core.models.item.AvatarManifestItem;
import com.disney.ix.disneyme.core.models.item.InventoryItem;
import com.disney.ix.disneyme.core.models.item.Item;
import com.disney.ix.disneyme.core.models.outfits.Outfits;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;

/* JADX INFO: compiled from: DisneyMeRepositoryImp.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0018\u0010\b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u0006H\u0096@¢\u0006\u0004\b\b\u0010\tJ\u0018\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\u0007H\u0096@¢\u0006\u0004\b\f\u0010\rJ\u001c\u0010\u0010\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000f0\u000e0\u0006H\u0096@¢\u0006\u0004\b\u0010\u0010\tJ\u0016\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\u0006H\u0096@¢\u0006\u0004\b\u0012\u0010\tJ\u0018\u0010\u0014\u001a\u00020\u000b2\u0006\u0010\u0013\u001a\u00020\u0011H\u0096@¢\u0006\u0004\b\u0014\u0010\u0015J\u0018\u0010\u0016\u001a\u00020\u000b2\u0006\u0010\u0013\u001a\u00020\u0011H\u0096@¢\u0006\u0004\b\u0016\u0010\u0015J\u0018\u0010\u0019\u001a\u00020\u000b2\u0006\u0010\u0018\u001a\u00020\u0017H\u0096@¢\u0006\u0004\b\u0019\u0010\u001aR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u001b¨\u0006\u001c"}, d2 = {"Lcom/disney/ix/disneyme/http/repository/DisneyMeRepositoryImp;", "Lcom/disney/ix/disneyme/core/domain/IxDisneyMeRepository;", "Lcom/disney/ix/disneyme/core/domain/IxDisneyMeService;", "service", "<init>", "(Lcom/disney/ix/disneyme/core/domain/IxDisneyMeService;)V", "Lkotlinx/coroutines/flow/Flow;", "Lcom/disney/ix/disneyme/core/models/dna/Dna;", "watchDna", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "dna", "", "updateDna", "(Lcom/disney/ix/disneyme/core/models/dna/Dna;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "Lcom/disney/ix/disneyme/core/models/item/Item;", "watchInventory", "Lcom/disney/ix/disneyme/core/models/outfits/Outfits;", "watchOutfits", "outfits", "addOutfit", "(Lcom/disney/ix/disneyme/core/models/outfits/Outfits;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "removeOutfit", "", FeatureFlag.ID, "markItemAsSeen", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/disney/ix/disneyme/core/domain/IxDisneyMeService;", "ix-disneyme-http_release"}, k = 1, mv = {2, 0, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final class DisneyMeRepositoryImp implements IxDisneyMeRepository {
    private final IxDisneyMeService service;

    public DisneyMeRepositoryImp(IxDisneyMeService ixDisneyMeService) {
        Intrinsics.checkNotNullParameter(ixDisneyMeService, "service");
        this.service = ixDisneyMeService;
    }

    @Override // com.disney.ix.disneyme.core.domain.IxDisneyMeRepository
    public Object watchDna(Continuation<? super Flow<Dna>> continuation) {
        return this.service.watchDna(continuation);
    }

    @Override // com.disney.ix.disneyme.core.domain.IxDisneyMeRepository
    public Object updateDna(Dna dna, Continuation<? super Unit> continuation) {
        Object objUpdateDna = this.service.updateDna(dna, continuation);
        return objUpdateDna == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objUpdateDna : Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: com.disney.ix.disneyme.http.repository.DisneyMeRepositoryImp$watchInventory$2, reason: invalid class name */
    /* JADX INFO: compiled from: DisneyMeRepositoryImp.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00030\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/flow/FlowCollector;", "", "Lcom/disney/ix/disneyme/core/models/item/Item;"}, k = 3, mv = {2, 0, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    @DebugMetadata(c = "com.disney.ix.disneyme.http.repository.DisneyMeRepositoryImp$watchInventory$2", f = "DisneyMeRepositoryImp.kt", i = {0, 1}, l = {39, 40, 58}, m = "invokeSuspend", n = {"$this$flow", "$this$flow"}, s = {"L$0", "L$0"})
    static final class AnonymousClass2 extends SuspendLambda implements Function2<FlowCollector<? super List<? extends Item>>, Continuation<? super Unit>, Object> {
        private /* synthetic */ Object L$0;
        Object L$1;
        int label;

        AnonymousClass2(Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass2 anonymousClass2 = DisneyMeRepositoryImp.this.new AnonymousClass2(continuation);
            anonymousClass2.L$0 = obj;
            return anonymousClass2;
        }

        public final Object invoke(FlowCollector<? super List<Item>> flowCollector, Continuation<? super Unit> continuation) {
            return create(flowCollector, continuation).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code restructure failed: missing block: B:21:0x0081, code lost:
        
            if (r8.collect(r1, r7) == r0) goto L22;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) {
            FlowCollector flowCollector;
            Flow flow;
            final FlowCollector flowCollector2;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                FlowCollector flowCollector3 = (FlowCollector) this.L$0;
                IxDisneyMeService ixDisneyMeService = DisneyMeRepositoryImp.this.service;
                this.L$0 = flowCollector3;
                this.label = 1;
                Object objWatchManifest = ixDisneyMeService.watchManifest(this);
                if (objWatchManifest != coroutine_suspended) {
                    flowCollector = flowCollector3;
                    obj = objWatchManifest;
                }
                return coroutine_suspended;
            }
            if (i == 1) {
                flowCollector = (FlowCollector) this.L$0;
                ResultKt.throwOnFailure(obj);
            } else if (i == 2) {
                flow = (Flow) this.L$1;
                flowCollector2 = (FlowCollector) this.L$0;
                ResultKt.throwOnFailure(obj);
                Flow flowZip = FlowKt.zip(flow, (Flow) obj, new AnonymousClass1(null));
                FlowCollector flowCollector4 = new FlowCollector() { // from class: com.disney.ix.disneyme.http.repository.DisneyMeRepositoryImp.watchInventory.2.2
                    public /* bridge */ /* synthetic */ Object emit(Object obj2, Continuation continuation) {
                        return emit((List<Item>) obj2, (Continuation<? super Unit>) continuation);
                    }

                    public final Object emit(List<Item> list, Continuation<? super Unit> continuation) {
                        Object objEmit = flowCollector2.emit(list, continuation);
                        return objEmit == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objEmit : Unit.INSTANCE;
                    }
                };
                this.L$0 = null;
                this.L$1 = null;
                this.label = 3;
            } else {
                if (i != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
            Flow flow2 = (Flow) obj;
            IxDisneyMeService ixDisneyMeService2 = DisneyMeRepositoryImp.this.service;
            this.L$0 = flowCollector;
            this.L$1 = flow2;
            this.label = 2;
            Object objWatchInventory = ixDisneyMeService2.watchInventory(this);
            if (objWatchInventory != coroutine_suspended) {
                FlowCollector flowCollector5 = flowCollector;
                flow = flow2;
                obj = objWatchInventory;
                flowCollector2 = flowCollector5;
                Flow flowZip2 = FlowKt.zip(flow, (Flow) obj, new AnonymousClass1(null));
                FlowCollector flowCollector6 = new FlowCollector() { // from class: com.disney.ix.disneyme.http.repository.DisneyMeRepositoryImp.watchInventory.2.2
                    public /* bridge */ /* synthetic */ Object emit(Object obj2, Continuation continuation) {
                        return emit((List<Item>) obj2, (Continuation<? super Unit>) continuation);
                    }

                    public final Object emit(List<Item> list, Continuation<? super Unit> continuation) {
                        Object objEmit = flowCollector2.emit(list, continuation);
                        return objEmit == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objEmit : Unit.INSTANCE;
                    }
                };
                this.L$0 = null;
                this.L$1 = null;
                this.label = 3;
            }
            return coroutine_suspended;
        }

        /* JADX INFO: renamed from: com.disney.ix.disneyme.http.repository.DisneyMeRepositoryImp$watchInventory$2$1, reason: invalid class name */
        /* JADX INFO: compiled from: DisneyMeRepositoryImp.kt */
        @Metadata(d1 = {"\u0000\u0016\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u00012\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00040\u00012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00060\u0001H\n"}, d2 = {"<anonymous>", "", "Lcom/disney/ix/disneyme/core/models/item/Item;", "manifest", "Lcom/disney/ix/disneyme/core/models/item/AvatarManifestItem;", "inventory", "Lcom/disney/ix/disneyme/core/models/item/InventoryItem;"}, k = 3, mv = {2, 0, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
        @DebugMetadata(c = "com.disney.ix.disneyme.http.repository.DisneyMeRepositoryImp$watchInventory$2$1", f = "DisneyMeRepositoryImp.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        @SourceDebugExtension({"SMAP\nDisneyMeRepositoryImp.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DisneyMeRepositoryImp.kt\ncom/disney/ix/disneyme/http/repository/DisneyMeRepositoryImp$watchInventory$2$1\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,88:1\n1863#2:89\n1863#2,2:90\n1864#2:92\n*S KotlinDebug\n*F\n+ 1 DisneyMeRepositoryImp.kt\ncom/disney/ix/disneyme/http/repository/DisneyMeRepositoryImp$watchInventory$2$1\n*L\n43#1:89\n45#1:90,2\n43#1:92\n*E\n"})
        static final class AnonymousClass1 extends SuspendLambda implements Function3<List<? extends AvatarManifestItem>, List<? extends InventoryItem>, Continuation<? super List<? extends Item>>, Object> {
            /* synthetic */ Object L$0;
            /* synthetic */ Object L$1;
            int label;

            AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
                super(3, continuation);
            }

            public final Object invoke(List<AvatarManifestItem> list, List<InventoryItem> list2, Continuation<? super List<Item>> continuation) {
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(continuation);
                anonymousClass1.L$0 = list;
                anonymousClass1.L$1 = list2;
                return anonymousClass1.invokeSuspend(Unit.INSTANCE);
            }

            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                List<AvatarManifestItem> list = (List) this.L$0;
                List<InventoryItem> list2 = (List) this.L$1;
                ArrayList arrayList = new ArrayList();
                for (AvatarManifestItem avatarManifestItem : list) {
                    if (!list2.isEmpty()) {
                        for (InventoryItem inventoryItem : list2) {
                            if (Intrinsics.areEqual(avatarManifestItem.getId(), inventoryItem.getId()) && !avatarManifestItem.getIsDefault()) {
                                arrayList.add(Item.INSTANCE.createFrom(avatarManifestItem, inventoryItem));
                            }
                        }
                    }
                    arrayList.add(Item.INSTANCE.createFrom(avatarManifestItem, null));
                }
                return CollectionsKt.toList(arrayList);
            }
        }
    }

    @Override // com.disney.ix.disneyme.core.domain.IxDisneyMeRepository
    public Object watchInventory(Continuation<? super Flow<? extends List<Item>>> continuation) {
        return FlowKt.flow(new AnonymousClass2(null));
    }

    @Override // com.disney.ix.disneyme.core.domain.IxDisneyMeRepository
    public Object watchOutfits(Continuation<? super Flow<Outfits>> continuation) {
        return this.service.watchOutfits(continuation);
    }

    @Override // com.disney.ix.disneyme.core.domain.IxDisneyMeRepository
    public Object addOutfit(Outfits outfits, Continuation<? super Unit> continuation) {
        Object objAddOutfit = this.service.addOutfit(outfits, continuation);
        return objAddOutfit == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objAddOutfit : Unit.INSTANCE;
    }

    @Override // com.disney.ix.disneyme.core.domain.IxDisneyMeRepository
    public Object removeOutfit(Outfits outfits, Continuation<? super Unit> continuation) {
        Object objRemoveOutfit = this.service.removeOutfit(outfits, continuation);
        return objRemoveOutfit == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objRemoveOutfit : Unit.INSTANCE;
    }

    @Override // com.disney.ix.disneyme.core.domain.IxDisneyMeRepository
    public Object markItemAsSeen(String str, Continuation<? super Unit> continuation) {
        Object objMarkItemAsSeen = this.service.markItemAsSeen(str, continuation);
        return objMarkItemAsSeen == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objMarkItemAsSeen : Unit.INSTANCE;
    }
}
