package com.disney.ix.disneyme.core.domain;

import com.braze.models.FeatureFlag;
import com.couchbase.lite.internal.core.C4Constants;
import com.disney.ix.disneyme.core.models.dna.Dna;
import com.disney.ix.disneyme.core.models.item.Item;
import com.disney.ix.disneyme.core.models.outfits.Outfits;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.flow.Flow;

/* JADX INFO: compiled from: IxDisneyMeRepository.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J\u0018\u0010\u0004\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0002H§@¢\u0006\u0004\b\u0004\u0010\u0005J\u0018\u0010\b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0003H§@¢\u0006\u0004\b\b\u0010\tJ\u001c\u0010\f\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0\n0\u0002H§@¢\u0006\u0004\b\f\u0010\u0005J\u0016\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\u0002H§@¢\u0006\u0004\b\u000e\u0010\u0005J\u0018\u0010\u0010\u001a\u00020\u00072\u0006\u0010\u000f\u001a\u00020\rH§@¢\u0006\u0004\b\u0010\u0010\u0011J\u0018\u0010\u0012\u001a\u00020\u00072\u0006\u0010\u000f\u001a\u00020\rH§@¢\u0006\u0004\b\u0012\u0010\u0011J\u0018\u0010\u0015\u001a\u00020\u00072\u0006\u0010\u0014\u001a\u00020\u0013H§@¢\u0006\u0004\b\u0015\u0010\u0016¨\u0006\u0017"}, d2 = {"Lcom/disney/ix/disneyme/core/domain/IxDisneyMeRepository;", "", "Lkotlinx/coroutines/flow/Flow;", "Lcom/disney/ix/disneyme/core/models/dna/Dna;", "watchDna", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "dna", "", "updateDna", "(Lcom/disney/ix/disneyme/core/models/dna/Dna;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "Lcom/disney/ix/disneyme/core/models/item/Item;", "watchInventory", "Lcom/disney/ix/disneyme/core/models/outfits/Outfits;", "watchOutfits", "outfits", "addOutfit", "(Lcom/disney/ix/disneyme/core/models/outfits/Outfits;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "removeOutfit", "", FeatureFlag.ID, "markItemAsSeen", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "ix-disneyme-core_release"}, k = 1, mv = {2, 0, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public interface IxDisneyMeRepository {
    Object addOutfit(Outfits outfits, Continuation<? super Unit> continuation);

    Object markItemAsSeen(String str, Continuation<? super Unit> continuation);

    Object removeOutfit(Outfits outfits, Continuation<? super Unit> continuation);

    Object updateDna(Dna dna, Continuation<? super Unit> continuation);

    Object watchDna(Continuation<? super Flow<Dna>> continuation);

    Object watchInventory(Continuation<? super Flow<? extends List<Item>>> continuation);

    Object watchOutfits(Continuation<? super Flow<Outfits>> continuation);
}
