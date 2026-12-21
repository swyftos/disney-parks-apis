package com.disney.ix.disneyme.core.domain;

import com.braze.models.FeatureFlag;
import com.couchbase.lite.internal.core.C4Constants;
import com.disney.ix.disneyme.core.models.dna.Dna;
import com.disney.ix.disneyme.core.models.item.AvatarManifestItem;
import com.disney.ix.disneyme.core.models.item.InventoryItem;
import com.disney.ix.disneyme.core.models.outfits.Outfits;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.flow.Flow;

/* JADX INFO: compiled from: IxDisneyMeService.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u0016\u0010\u0002\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u0003H§@¢\u0006\u0002\u0010\u0005J\u0016\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u0004H§@¢\u0006\u0002\u0010\tJ\u001a\u0010\n\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0\u000b0\u0003H§@¢\u0006\u0002\u0010\u0005J\u001a\u0010\r\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000e0\u000b0\u0003H§@¢\u0006\u0002\u0010\u0005J\u0014\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00100\u0003H§@¢\u0006\u0002\u0010\u0005J\u0016\u0010\u0011\u001a\u00020\u00072\u0006\u0010\u0012\u001a\u00020\u0010H§@¢\u0006\u0002\u0010\u0013J\u0016\u0010\u0014\u001a\u00020\u00072\u0006\u0010\u0012\u001a\u00020\u0010H§@¢\u0006\u0002\u0010\u0013J\u0016\u0010\u0015\u001a\u00020\u00072\u0006\u0010\u0016\u001a\u00020\u0017H§@¢\u0006\u0002\u0010\u0018¨\u0006\u0019"}, d2 = {"Lcom/disney/ix/disneyme/core/domain/IxDisneyMeService;", "", "watchDna", "Lkotlinx/coroutines/flow/Flow;", "Lcom/disney/ix/disneyme/core/models/dna/Dna;", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "updateDna", "", "dna", "(Lcom/disney/ix/disneyme/core/models/dna/Dna;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "watchInventory", "", "Lcom/disney/ix/disneyme/core/models/item/InventoryItem;", "watchManifest", "Lcom/disney/ix/disneyme/core/models/item/AvatarManifestItem;", "watchOutfits", "Lcom/disney/ix/disneyme/core/models/outfits/Outfits;", "addOutfit", "outfits", "(Lcom/disney/ix/disneyme/core/models/outfits/Outfits;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "removeOutfit", "markItemAsSeen", FeatureFlag.ID, "", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "ix-disneyme-core_release"}, k = 1, mv = {2, 0, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public interface IxDisneyMeService {
    Object addOutfit(Outfits outfits, Continuation<? super Unit> continuation);

    Object markItemAsSeen(String str, Continuation<? super Unit> continuation);

    Object removeOutfit(Outfits outfits, Continuation<? super Unit> continuation);

    Object updateDna(Dna dna, Continuation<? super Unit> continuation);

    Object watchDna(Continuation<? super Flow<Dna>> continuation);

    Object watchInventory(Continuation<? super Flow<? extends List<InventoryItem>>> continuation);

    Object watchManifest(Continuation<? super Flow<? extends List<AvatarManifestItem>>> continuation);

    Object watchOutfits(Continuation<? super Flow<Outfits>> continuation);
}
