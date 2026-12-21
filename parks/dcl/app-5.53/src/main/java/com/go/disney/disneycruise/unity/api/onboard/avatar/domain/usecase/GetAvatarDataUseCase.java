package com.go.disney.disneycruise.unity.api.onboard.avatar.domain.usecase;

import com.disney.ix.disneyme.core.models.dna.Dna;
import com.disney.ix.disneyme.core.models.dna.DnaItemDefinition;
import com.disney.ix.disneyme.core.models.item.Item;
import com.disney.ix.disneyme.core.models.outfits.Outfit;
import com.disney.ix.sdk.api.avatar.model.data.AvatarDna;
import com.disney.ix.sdk.api.avatar.model.data.AvatarInventoryItem;
import com.disney.ix.sdk.api.avatar.model.data.AvatarOutfit;
import com.disney.ix.sdk.api.avatar.model.definitions.Attributes;
import com.disney.ix.sdk.api.avatar.model.definitions.Equipment;
import com.disney.ix.sdk.api.avatar.model.definitions.ItemDefinition;
import com.disney.ix.sdk.api.avatar.model.response.AvatarGetDataResponse;
import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.go.disney.disneycruise.unity.api.onboard.avatar.remote.AvatarApiClient;
import java.time.ZoneId;
import java.time.ZonedDateTime;
import java.util.ArrayList;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.datetime.ConvertersKt;
import kotlinx.datetime.LocalDateTime;

/* JADX INFO: compiled from: GetAvatarDataUseCase.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000e\u0010\u0006\u001a\u00020\u0007H\u0086B¢\u0006\u0002\u0010\bJ\u0014\u0010\t\u001a\u00060\nj\u0002`\u000b2\u0006\u0010\f\u001a\u00020\rH\u0002J\u0014\u0010\u000e\u001a\u00060\u000fj\u0002`\u00102\u0006\u0010\u0011\u001a\u00020\u0012H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0013"}, d2 = {"Lcom/go/disney/disneycruise/unity/api/onboard/avatar/domain/usecase/GetAvatarDataUseCase;", "", "client", "Lcom/go/disney/disneycruise/unity/api/onboard/avatar/remote/AvatarApiClient;", "<init>", "(Lcom/go/disney/disneycruise/unity/api/onboard/avatar/remote/AvatarApiClient;)V", "invoke", "Lcom/disney/ix/sdk/api/avatar/model/response/AvatarGetDataResponse;", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "dnaAttributes", "Lcom/disney/ix/sdk/api/avatar/model/definitions/Attributes;", "Lcom/go/disney/disneycruise/unity/api/onboard/avatar/domain/usecase/IxSDKAttributes;", "attributes", "Lcom/disney/ix/disneyme/core/models/dna/Attributes;", "dnaEquipment", "Lcom/disney/ix/sdk/api/avatar/model/definitions/Equipment;", "Lcom/go/disney/disneycruise/unity/api/onboard/avatar/domain/usecase/IxSDKEquipment;", "equipment", "Lcom/disney/ix/disneyme/core/models/dna/Equipment;", "onboard_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
@SourceDebugExtension({"SMAP\nGetAvatarDataUseCase.kt\nKotlin\n*S Kotlin\n*F\n+ 1 GetAvatarDataUseCase.kt\ncom/go/disney/disneycruise/unity/api/onboard/avatar/domain/usecase/GetAvatarDataUseCase\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,100:1\n1#2:101\n*E\n"})
public final class GetAvatarDataUseCase {
    private final AvatarApiClient client;

    @Inject
    public GetAvatarDataUseCase(AvatarApiClient avatarApiClient) {
        Intrinsics.checkNotNullParameter(avatarApiClient, "client");
        this.client = avatarApiClient;
    }

    /* JADX INFO: renamed from: com.go.disney.disneycruise.unity.api.onboard.avatar.domain.usecase.GetAvatarDataUseCase$invoke$2, reason: invalid class name */
    /* JADX INFO: compiled from: GetAvatarDataUseCase.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Lcom/disney/ix/sdk/api/avatar/model/response/AvatarGetDataResponse;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    @DebugMetadata(c = "com.go.disney.disneycruise.unity.api.onboard.avatar.domain.usecase.GetAvatarDataUseCase$invoke$2", f = "GetAvatarDataUseCase.kt", i = {0, 1, 2, 2}, l = {DelegateType.HEADER_OPTIONS, DelegateType.MAGIC_BAND_PURCHASED, 50}, m = "invokeSuspend", n = {"$this$coroutineScope", "avatarDna", "avatarDna", "inventory"}, s = {"L$0", "L$0", "L$0", "L$1"})
    @SourceDebugExtension({"SMAP\nGetAvatarDataUseCase.kt\nKotlin\n*S Kotlin\n*F\n+ 1 GetAvatarDataUseCase.kt\ncom/go/disney/disneycruise/unity/api/onboard/avatar/domain/usecase/GetAvatarDataUseCase$invoke$2\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,100:1\n1557#2:101\n1628#2,3:102\n1557#2:105\n1628#2,3:106\n*S KotlinDebug\n*F\n+ 1 GetAvatarDataUseCase.kt\ncom/go/disney/disneycruise/unity/api/onboard/avatar/domain/usecase/GetAvatarDataUseCase$invoke$2\n*L\n40#1:101\n40#1:102,3\n51#1:105\n51#1:106,3\n*E\n"})
    static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super AvatarGetDataResponse>, Object> {
        private /* synthetic */ Object L$0;
        Object L$1;
        int label;

        AnonymousClass2(Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass2 anonymousClass2 = GetAvatarDataUseCase.this.new AnonymousClass2(continuation);
            anonymousClass2.L$0 = obj;
            return anonymousClass2;
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super AvatarGetDataResponse> continuation) {
            return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code duplicated, block: B:26:0x00bf  */
        /* JADX WARN: Code duplicated, block: B:28:0x00cb  */
        /* JADX WARN: Code duplicated, block: B:33:0x0115  */
        /* JADX WARN: Code duplicated, block: B:37:0x0132 A[LOOP:0: B:35:0x012c->B:37:0x0132, LOOP_END] */
        /* JADX WARN: Code duplicated, block: B:43:0x00d7 A[SYNTHETIC] */
        public final Object invokeSuspend(Object obj) {
            Object objM1686getAvatarDNAIoAF18A;
            AvatarDna avatarDna;
            Object objM1687getAvatarInventoryIoAF18A;
            AvatarDna avatarDna2;
            ArrayList arrayList;
            Object objM1688getOutfitsIoAF18A;
            List list;
            LocalDateTime awardedAt;
            GetAvatarDataUseCase getAvatarDataUseCase;
            ArrayList arrayList2;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
                AvatarApiClient avatarApiClient = GetAvatarDataUseCase.this.client;
                this.L$0 = coroutineScope;
                this.label = 1;
                objM1686getAvatarDNAIoAF18A = avatarApiClient.m1686getAvatarDNAIoAF18A(this);
                if (objM1686getAvatarDNAIoAF18A != coroutine_suspended) {
                }
                return coroutine_suspended;
            }
            if (i == 1) {
                ResultKt.throwOnFailure(obj);
                objM1686getAvatarDNAIoAF18A = ((Result) obj).unbox-impl();
            } else {
                if (i == 2) {
                    avatarDna2 = (AvatarDna) this.L$0;
                    ResultKt.throwOnFailure(obj);
                    objM1687getAvatarInventoryIoAF18A = ((Result) obj).unbox-impl();
                    ResultKt.throwOnFailure(objM1687getAvatarInventoryIoAF18A);
                    List<Item> list2 = (List) objM1687getAvatarInventoryIoAF18A;
                    arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
                    for (Item item : list2) {
                        awardedAt = item.getAwardedAt();
                        if (awardedAt != null) {
                            ZonedDateTime.of(ConvertersKt.toJavaLocalDateTime(awardedAt), ZoneId.systemDefault());
                        }
                        arrayList.add(new AvatarInventoryItem(item.getAssetName(), item.getDescription(), item.getId(), item.getIndex(), item.getName(), item.getType(), item.getAltText(), item.getSeen(), (ZonedDateTime) null));
                    }
                    AvatarApiClient avatarApiClient2 = GetAvatarDataUseCase.this.client;
                    this.L$0 = avatarDna2;
                    this.L$1 = arrayList;
                    this.label = 3;
                    objM1688getOutfitsIoAF18A = avatarApiClient2.m1688getOutfitsIoAF18A(this);
                    if (objM1688getOutfitsIoAF18A != coroutine_suspended) {
                        list = arrayList;
                    }
                    return coroutine_suspended;
                }
                if (i != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                list = (List) this.L$1;
                avatarDna2 = (AvatarDna) this.L$0;
                ResultKt.throwOnFailure(obj);
                objM1688getOutfitsIoAF18A = ((Result) obj).unbox-impl();
            }
            ResultKt.throwOnFailure(objM1688getOutfitsIoAF18A);
            getAvatarDataUseCase = GetAvatarDataUseCase.this;
            List<Outfit> list3 = (List) objM1688getOutfitsIoAF18A;
            arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list3, 10));
            for (Outfit outfit : list3) {
                arrayList2.add(new AvatarOutfit(outfit.getOutfitId(), getAvatarDataUseCase.dnaEquipment(outfit.getEquipment())));
            }
            return new AvatarGetDataResponse(avatarDna2, list, arrayList2);
            ResultKt.throwOnFailure(objM1686getAvatarDNAIoAF18A);
            Dna dna = (Dna) objM1686getAvatarDNAIoAF18A;
            if (dna != null) {
                GetAvatarDataUseCase getAvatarDataUseCase2 = GetAvatarDataUseCase.this;
                avatarDna = new AvatarDna(getAvatarDataUseCase2.dnaAttributes(dna.getDna().getAttributes()), getAvatarDataUseCase2.dnaEquipment(dna.getDna().getEquipment()));
            } else {
                avatarDna = null;
            }
            AvatarApiClient avatarApiClient3 = GetAvatarDataUseCase.this.client;
            this.L$0 = avatarDna;
            this.label = 2;
            objM1687getAvatarInventoryIoAF18A = avatarApiClient3.m1687getAvatarInventoryIoAF18A(this);
            if (objM1687getAvatarInventoryIoAF18A != coroutine_suspended) {
                avatarDna2 = avatarDna;
                ResultKt.throwOnFailure(objM1687getAvatarInventoryIoAF18A);
                List<Item> list4 = (List) objM1687getAvatarInventoryIoAF18A;
                arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list4, 10));
                while (r5.hasNext()) {
                    awardedAt = item.getAwardedAt();
                    if (awardedAt != null) {
                        ZonedDateTime.of(ConvertersKt.toJavaLocalDateTime(awardedAt), ZoneId.systemDefault());
                    }
                    arrayList.add(new AvatarInventoryItem(item.getAssetName(), item.getDescription(), item.getId(), item.getIndex(), item.getName(), item.getType(), item.getAltText(), item.getSeen(), (ZonedDateTime) null));
                }
                AvatarApiClient avatarApiClient4 = GetAvatarDataUseCase.this.client;
                this.L$0 = avatarDna2;
                this.L$1 = arrayList;
                this.label = 3;
                objM1688getOutfitsIoAF18A = avatarApiClient4.m1688getOutfitsIoAF18A(this);
                if (objM1688getOutfitsIoAF18A != coroutine_suspended) {
                    list = arrayList;
                    ResultKt.throwOnFailure(objM1688getOutfitsIoAF18A);
                    getAvatarDataUseCase = GetAvatarDataUseCase.this;
                    List<Outfit> list5 = (List) objM1688getOutfitsIoAF18A;
                    arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list5, 10));
                    while (r3.hasNext()) {
                        arrayList2.add(new AvatarOutfit(outfit.getOutfitId(), getAvatarDataUseCase.dnaEquipment(outfit.getEquipment())));
                    }
                    return new AvatarGetDataResponse(avatarDna2, list, arrayList2);
                }
            }
            return coroutine_suspended;
        }
    }

    public final Object invoke(Continuation<? super AvatarGetDataResponse> continuation) {
        return CoroutineScopeKt.coroutineScope(new AnonymousClass2(null), continuation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Attributes dnaAttributes(com.disney.ix.disneyme.core.models.dna.Attributes attributes) {
        ItemDefinition itemDefinition = new ItemDefinition(attributes.getEyeColor().getId());
        ItemDefinition itemDefinition2 = new ItemDefinition(attributes.getEyeStyle().getId());
        DnaItemDefinition eyebrowColor = attributes.getEyebrowColor();
        ItemDefinition itemDefinition3 = eyebrowColor != null ? new ItemDefinition(eyebrowColor.getId()) : null;
        DnaItemDefinition eyebrowStyle = attributes.getEyebrowStyle();
        ItemDefinition itemDefinition4 = eyebrowStyle != null ? new ItemDefinition(eyebrowStyle.getId()) : null;
        DnaItemDefinition faceStyle = attributes.getFaceStyle();
        ItemDefinition itemDefinition5 = faceStyle != null ? new ItemDefinition(faceStyle.getId()) : null;
        DnaItemDefinition facialHairColor = attributes.getFacialHairColor();
        ItemDefinition itemDefinition6 = facialHairColor != null ? new ItemDefinition(facialHairColor.getId()) : null;
        DnaItemDefinition facialHairStyle = attributes.getFacialHairStyle();
        ItemDefinition itemDefinition7 = facialHairStyle != null ? new ItemDefinition(facialHairStyle.getId()) : null;
        ItemDefinition itemDefinition8 = new ItemDefinition(attributes.getHairColor().getId());
        ItemDefinition itemDefinition9 = new ItemDefinition(attributes.getHairStyle().getId());
        DnaItemDefinition lipColor = attributes.getLipColor();
        return new Attributes(itemDefinition, itemDefinition2, itemDefinition3, itemDefinition4, itemDefinition5, itemDefinition6, itemDefinition7, itemDefinition8, itemDefinition9, lipColor != null ? new ItemDefinition(lipColor.getId()) : null, new ItemDefinition(attributes.getMouth().getId()), new ItemDefinition(attributes.getNose().getId()), new ItemDefinition(attributes.getSkinColor().getId()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Equipment dnaEquipment(com.disney.ix.disneyme.core.models.dna.Equipment equipment) {
        DnaItemDefinition back = equipment.getBack();
        ItemDefinition itemDefinition = back != null ? new ItemDefinition(back.getId()) : null;
        ItemDefinition itemDefinition2 = new ItemDefinition(equipment.getBottom().getId());
        DnaItemDefinition eyeWear = equipment.getEyeWear();
        ItemDefinition itemDefinition3 = eyeWear != null ? new ItemDefinition(eyeWear.getId()) : null;
        DnaItemDefinition hat = equipment.getHat();
        ItemDefinition itemDefinition4 = hat != null ? new ItemDefinition(hat.getId()) : null;
        DnaItemDefinition leftHandItem = equipment.getLeftHandItem();
        ItemDefinition itemDefinition5 = leftHandItem != null ? new ItemDefinition(leftHandItem.getId()) : null;
        DnaItemDefinition rightHandItem = equipment.getRightHandItem();
        return new Equipment(itemDefinition, itemDefinition2, itemDefinition3, itemDefinition4, itemDefinition5, rightHandItem != null ? new ItemDefinition(rightHandItem.getId()) : null, new ItemDefinition(equipment.getShoes().getId()), new ItemDefinition(equipment.getTop().getId()), (ItemDefinition) null, 256, (DefaultConstructorMarker) null);
    }
}
