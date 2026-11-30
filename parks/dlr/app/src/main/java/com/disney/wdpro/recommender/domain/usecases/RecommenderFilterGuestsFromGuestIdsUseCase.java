package com.disney.wdpro.recommender.domain.usecases;

import com.disney.wdpro.recommender.services.model.V3LinkedGuest;
import java.util.ArrayList;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes23.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003J+\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\b0\u00052\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005H\u0086\u0002¨\u0006\n"}, d2 = {"Lcom/disney/wdpro/recommender/domain/usecases/RecommenderFilterGuestsFromGuestIdsUseCase;", "", "<init>", "()V", "invoke", "", "Lcom/disney/wdpro/recommender/services/model/V3LinkedGuest;", "guestIds", "", "guests", "recommender-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nRecommenderFilterGuestsFromGuestIdsUseCase.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RecommenderFilterGuestsFromGuestIdsUseCase.kt\ncom/disney/wdpro/recommender/domain/usecases/RecommenderFilterGuestsFromGuestIdsUseCase\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,13:1\n774#2:14\n865#2,2:15\n*S KotlinDebug\n*F\n+ 1 RecommenderFilterGuestsFromGuestIdsUseCase.kt\ncom/disney/wdpro/recommender/domain/usecases/RecommenderFilterGuestsFromGuestIdsUseCase\n*L\n10#1:14\n10#1:15,2\n*E\n"})
public final class RecommenderFilterGuestsFromGuestIdsUseCase {
    public static final int $stable = 0;

    @Inject
    public RecommenderFilterGuestsFromGuestIdsUseCase() {
    }

    @NotNull
    public final List<V3LinkedGuest> invoke(@NotNull List<String> guestIds, @NotNull List<V3LinkedGuest> guests) {
        Intrinsics.checkNotNullParameter(guestIds, "guestIds");
        Intrinsics.checkNotNullParameter(guests, "guests");
        ArrayList arrayList = new ArrayList();
        for (Object obj : guests) {
            if (guestIds.contains(((V3LinkedGuest) obj).getGuestId())) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }
}
