package com.go.disney.disneycruise.unity.api.onboard.avatar.ext;

import com.disney.ix.disneyme.core.models.dna.Attributes;
import com.disney.ix.disneyme.core.models.dna.DnaItemDefinition;
import com.disney.ix.disneyme.core.models.dna.Equipment;
import com.disney.ix.sdk.api.avatar.model.definitions.ItemDefinition;
import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: ApiMapper.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000 \n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u001a\u0010\u0010\u0004\u001a\u00060\u0003j\u0002`\u0005*\u00020\u0006H\u0000\u001a\u0010\u0010\u0004\u001a\u00060\u0001j\u0002`\u0007*\u00020\bH\u0000*\f\b\u0000\u0010\u0000\"\u00020\u00012\u00020\u0001*\f\b\u0000\u0010\u0002\"\u00020\u00032\u00020\u0003¨\u0006\t"}, d2 = {"DisneyMeIxSDKAttributes", "Lcom/disney/ix/disneyme/core/models/dna/Attributes;", "DisneyMeIxSDKEquipment", "Lcom/disney/ix/disneyme/core/models/dna/Equipment;", "toApi", "Lcom/go/disney/disneycruise/unity/api/onboard/avatar/ext/DisneyMeIxSDKEquipment;", "Lcom/disney/ix/sdk/api/avatar/model/definitions/Equipment;", "Lcom/go/disney/disneycruise/unity/api/onboard/avatar/ext/DisneyMeIxSDKAttributes;", "Lcom/disney/ix/sdk/api/avatar/model/definitions/Attributes;", "onboard_release"}, k = 2, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
@SourceDebugExtension({"SMAP\nApiMapper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ApiMapper.kt\ncom/go/disney/disneycruise/unity/api/onboard/avatar/ext/ApiMapperKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,39:1\n1#2:40\n*E\n"})
public final class ApiMapperKt {
    public static final Equipment toApi(com.disney.ix.sdk.api.avatar.model.definitions.Equipment equipment) {
        Intrinsics.checkNotNullParameter(equipment, "<this>");
        ItemDefinition back = equipment.getBack();
        DnaItemDefinition dnaItemDefinition = back != null ? new DnaItemDefinition(back.getId()) : null;
        DnaItemDefinition dnaItemDefinition2 = new DnaItemDefinition(equipment.getBottom().getId());
        ItemDefinition eyeWear = equipment.getEyeWear();
        DnaItemDefinition dnaItemDefinition3 = eyeWear != null ? new DnaItemDefinition(eyeWear.getId()) : null;
        ItemDefinition hat = equipment.getHat();
        DnaItemDefinition dnaItemDefinition4 = hat != null ? new DnaItemDefinition(hat.getId()) : null;
        ItemDefinition leftHandItem = equipment.getLeftHandItem();
        DnaItemDefinition dnaItemDefinition5 = leftHandItem != null ? new DnaItemDefinition(leftHandItem.getId()) : null;
        ItemDefinition rightHandItem = equipment.getRightHandItem();
        return new Equipment(new DnaItemDefinition(equipment.getTop().getId()), dnaItemDefinition, dnaItemDefinition2, dnaItemDefinition3, rightHandItem != null ? new DnaItemDefinition(rightHandItem.getId()) : null, dnaItemDefinition5, dnaItemDefinition4, new DnaItemDefinition(equipment.getShoes().getId()), (DnaItemDefinition) null, 256, (DefaultConstructorMarker) null);
    }

    public static final Attributes toApi(com.disney.ix.sdk.api.avatar.model.definitions.Attributes attributes) {
        Intrinsics.checkNotNullParameter(attributes, "<this>");
        DnaItemDefinition dnaItemDefinition = new DnaItemDefinition(attributes.getEyeColor().getId());
        DnaItemDefinition dnaItemDefinition2 = new DnaItemDefinition(attributes.getEyeStyle().getId());
        ItemDefinition eyebrowColor = attributes.getEyebrowColor();
        DnaItemDefinition dnaItemDefinition3 = eyebrowColor != null ? new DnaItemDefinition(eyebrowColor.getId()) : null;
        ItemDefinition eyebrowStyle = attributes.getEyebrowStyle();
        DnaItemDefinition dnaItemDefinition4 = eyebrowStyle != null ? new DnaItemDefinition(eyebrowStyle.getId()) : null;
        ItemDefinition faceStyle = attributes.getFaceStyle();
        DnaItemDefinition dnaItemDefinition5 = faceStyle != null ? new DnaItemDefinition(faceStyle.getId()) : null;
        ItemDefinition facialHairColor = attributes.getFacialHairColor();
        DnaItemDefinition dnaItemDefinition6 = facialHairColor != null ? new DnaItemDefinition(facialHairColor.getId()) : null;
        ItemDefinition facialHairStyle = attributes.getFacialHairStyle();
        DnaItemDefinition dnaItemDefinition7 = facialHairStyle != null ? new DnaItemDefinition(facialHairStyle.getId()) : null;
        DnaItemDefinition dnaItemDefinition8 = new DnaItemDefinition(attributes.getHairColor().getId());
        DnaItemDefinition dnaItemDefinition9 = new DnaItemDefinition(attributes.getHairStyle().getId());
        ItemDefinition lipColor = attributes.getLipColor();
        return new Attributes(dnaItemDefinition, dnaItemDefinition2, dnaItemDefinition3, dnaItemDefinition4, dnaItemDefinition5, dnaItemDefinition6, dnaItemDefinition7, dnaItemDefinition8, dnaItemDefinition9, lipColor != null ? new DnaItemDefinition(lipColor.getId()) : null, new DnaItemDefinition(attributes.getMouth().getId()), new DnaItemDefinition(attributes.getNose().getId()), new DnaItemDefinition(attributes.getSkinColor().getId()));
    }
}
