package com.disney.wdpro.recommender.domain.usecases;

import com.disney.wdpro.ma.support.assets.MAAssetType;
import com.disney.wdpro.ma.support.images.MAImageAssetType;
import com.disney.wdpro.ma.support.images.MAImageCropStrategy;
import com.disney.wdpro.ma.support.images.drawable.spec.factory.MADrawableSpec;
import com.disney.wdpro.recommender.R;
import com.disney.wdpro.recommender.services.model.V3LinkedGuest;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes23.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J-\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\u000e\u0010\t\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\u00072\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\f0\u0007H\u0086\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\r"}, d2 = {"Lcom/disney/wdpro/recommender/domain/usecases/RecommenderMapGuestsToAvatarListUseCase;", "", "filterGuestsFromGuestIdsUseCase", "Lcom/disney/wdpro/recommender/domain/usecases/RecommenderFilterGuestsFromGuestIdsUseCase;", "<init>", "(Lcom/disney/wdpro/recommender/domain/usecases/RecommenderFilterGuestsFromGuestIdsUseCase;)V", "invoke", "", "Lcom/disney/wdpro/ma/support/assets/MAAssetType$MAImageAsset;", "guestIds", "", "genieDayGuests", "Lcom/disney/wdpro/recommender/services/model/V3LinkedGuest;", "recommender-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nRecommenderMapGuestsToAvatarListUseCase.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RecommenderMapGuestsToAvatarListUseCase.kt\ncom/disney/wdpro/recommender/domain/usecases/RecommenderMapGuestsToAvatarListUseCase\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,31:1\n1563#2:32\n1634#2,3:33\n*S KotlinDebug\n*F\n+ 1 RecommenderMapGuestsToAvatarListUseCase.kt\ncom/disney/wdpro/recommender/domain/usecases/RecommenderMapGuestsToAvatarListUseCase\n*L\n19#1:32\n19#1:33,3\n*E\n"})
public final class RecommenderMapGuestsToAvatarListUseCase {
    public static final int $stable = 0;

    @NotNull
    private final RecommenderFilterGuestsFromGuestIdsUseCase filterGuestsFromGuestIdsUseCase;

    @Inject
    public RecommenderMapGuestsToAvatarListUseCase(@NotNull RecommenderFilterGuestsFromGuestIdsUseCase recommenderFilterGuestsFromGuestIdsUseCase) {
        Intrinsics.checkNotNullParameter(recommenderFilterGuestsFromGuestIdsUseCase, "filterGuestsFromGuestIdsUseCase");
        this.filterGuestsFromGuestIdsUseCase = recommenderFilterGuestsFromGuestIdsUseCase;
    }

    @NotNull
    public final List<MAAssetType.MAImageAsset> invoke(@Nullable List<String> guestIds, @NotNull List<V3LinkedGuest> genieDayGuests) {
        Intrinsics.checkNotNullParameter(genieDayGuests, "genieDayGuests");
        if (guestIds == null) {
            return CollectionsKt.emptyList();
        }
        List<V3LinkedGuest> listInvoke = this.filterGuestsFromGuestIdsUseCase.invoke(guestIds, genieDayGuests);
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(listInvoke, 10));
        Iterator<T> it = listInvoke.iterator();
        while (it.hasNext()) {
            String avatarImageUrl = ((V3LinkedGuest) it.next()).getAvatarImageUrl();
            if (avatarImageUrl == null) {
                avatarImageUrl = "";
            }
            arrayList.add(new MAAssetType.MAImageAsset(new MAImageAssetType.MAImageUrl(avatarImageUrl, Integer.valueOf(R.drawable.mdx_default_avatar), (Float) null, (MADrawableSpec) null, 12, (DefaultConstructorMarker) null), MAImageCropStrategy.CENTER_CIRCULAR));
        }
        return arrayList;
    }
}
