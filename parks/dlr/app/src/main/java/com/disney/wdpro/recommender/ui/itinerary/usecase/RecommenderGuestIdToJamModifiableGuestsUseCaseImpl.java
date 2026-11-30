package com.disney.wdpro.recommender.ui.itinerary.usecase;

import com.disney.wdpro.ma.orion.domain.R;
import com.disney.wdpro.ma.orion.ui.purchased_entitlement_modal.config.JamModifiableGuests;
import com.disney.wdpro.ma.support.assets.MAAssetType;
import com.disney.wdpro.ma.support.core.graphics.MAColorType;
import com.disney.wdpro.ma.support.images.MAImageAssetType;
import com.disney.wdpro.ma.support.images.MAImageCropStrategy;
import com.disney.wdpro.ma.support.images.drawable.spec.factory.MADrawableSpec;
import com.disney.wdpro.recommender.domain.usecases.RecommenderFilterGuestsFromGuestIdsUseCase;
import com.disney.wdpro.recommender.services.model.GuestName;
import com.disney.wdpro.recommender.services.model.V3LinkedGuest;
import com.disney.wdpro.sag.bag.adapter.MyBagItemDelegateAdapter;
import com.disney.wdpro.sag.util.ScanAndGoConstantsKt;
import java.util.ArrayList;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J+\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\n0\u00072\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\f0\u0007H\u0096\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\r"}, d2 = {"Lcom/disney/wdpro/recommender/ui/itinerary/usecase/RecommenderGuestIdToJamModifiableGuestsUseCaseImpl;", "Lcom/disney/wdpro/recommender/ui/itinerary/usecase/RecommenderGuestIdToJamModifiableGuestsUseCase;", "filterGuestsFromGuestIdsUseCase", "Lcom/disney/wdpro/recommender/domain/usecases/RecommenderFilterGuestsFromGuestIdsUseCase;", "<init>", "(Lcom/disney/wdpro/recommender/domain/usecases/RecommenderFilterGuestsFromGuestIdsUseCase;)V", "invoke", "", "Lcom/disney/wdpro/ma/orion/ui/purchased_entitlement_modal/config/JamModifiableGuests;", "guestsId", "", "guests", "Lcom/disney/wdpro/recommender/services/model/V3LinkedGuest;", "recommender-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nRecommenderGuestIdToJamModifiableGuestsUseCase.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RecommenderGuestIdToJamModifiableGuestsUseCase.kt\ncom/disney/wdpro/recommender/ui/itinerary/usecase/RecommenderGuestIdToJamModifiableGuestsUseCaseImpl\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,57:1\n1563#2:58\n1634#2,3:59\n*S KotlinDebug\n*F\n+ 1 RecommenderGuestIdToJamModifiableGuestsUseCase.kt\ncom/disney/wdpro/recommender/ui/itinerary/usecase/RecommenderGuestIdToJamModifiableGuestsUseCaseImpl\n*L\n25#1:58\n25#1:59,3\n*E\n"})
public final class RecommenderGuestIdToJamModifiableGuestsUseCaseImpl implements RecommenderGuestIdToJamModifiableGuestsUseCase {
    public static final int $stable = 0;

    @NotNull
    private final RecommenderFilterGuestsFromGuestIdsUseCase filterGuestsFromGuestIdsUseCase;

    @Inject
    public RecommenderGuestIdToJamModifiableGuestsUseCaseImpl(@NotNull RecommenderFilterGuestsFromGuestIdsUseCase recommenderFilterGuestsFromGuestIdsUseCase) {
        Intrinsics.checkNotNullParameter(recommenderFilterGuestsFromGuestIdsUseCase, "filterGuestsFromGuestIdsUseCase");
        this.filterGuestsFromGuestIdsUseCase = recommenderFilterGuestsFromGuestIdsUseCase;
    }

    @Override // com.disney.wdpro.recommender.ui.itinerary.usecase.RecommenderGuestIdToJamModifiableGuestsUseCase
    @NotNull
    public List<JamModifiableGuests> invoke(@NotNull List<String> guestsId, @NotNull List<V3LinkedGuest> guests) {
        MAAssetType.MAImageAsset mAImageAsset;
        String firstName;
        String lastName;
        Intrinsics.checkNotNullParameter(guestsId, "guestsId");
        Intrinsics.checkNotNullParameter(guests, "guests");
        List<V3LinkedGuest> listInvoke = this.filterGuestsFromGuestIdsUseCase.invoke(guestsId, guests);
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(listInvoke, 10));
        for (V3LinkedGuest v3LinkedGuest : listInvoke) {
            GuestName guestName = v3LinkedGuest.getGuestName();
            String avatarImageUrl = v3LinkedGuest.getAvatarImageUrl();
            String str = "";
            if (avatarImageUrl == null || avatarImageUrl.length() == 0) {
                mAImageAsset = new MAAssetType.MAImageAsset(new MAImageAssetType.MAPeptasiaIcon("\ue0c2", 42.0f, new MAColorType.MAResourceColor(R.color.hyperion_color_slate_900)), MAImageCropStrategy.NONE);
            } else {
                String avatarImageUrl2 = v3LinkedGuest.getAvatarImageUrl();
                if (avatarImageUrl2 == null) {
                    avatarImageUrl2 = "";
                }
                mAImageAsset = new MAAssetType.MAImageAsset(new MAImageAssetType.MAImageUrl(avatarImageUrl2, Integer.valueOf(com.disney.wdpro.recommender.R.drawable.mdx_default_avatar), (Float) null, (MADrawableSpec) null, 12, (DefaultConstructorMarker) null), MAImageCropStrategy.CENTER_CIRCULAR);
            }
            String strTakeLast = StringsKt.takeLast(v3LinkedGuest.getGuestId(), 4);
            String firstName2 = guestName != null ? guestName.getFirstName() : null;
            String lastName2 = guestName != null ? guestName.getLastName() : null;
            if (guestName == null || (firstName = guestName.getFirstName()) == null) {
                firstName = "";
            }
            if (guestName != null && (lastName = guestName.getLastName()) != null) {
                str = lastName;
            }
            arrayList.add(new JamModifiableGuests(firstName2, lastName2, firstName + " " + str + " " + strTakeLast, mAImageAsset));
        }
        return arrayList;
    }
}
