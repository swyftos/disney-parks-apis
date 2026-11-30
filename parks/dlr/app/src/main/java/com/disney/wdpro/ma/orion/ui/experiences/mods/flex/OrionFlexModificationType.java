package com.disney.wdpro.ma.orion.ui.experiences.mods.flex;

import com.disney.wdpro.ma.orion.services.ea.models.CreateFlexModificationOfferRequestBody;
import com.disney.wdpro.ma.orion.services.ea.models.CreateModificationFlexBookingRequestBodyV2;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\u0006\u001a\u00020\u0007J\u0006\u0010\b\u001a\u00020\tj\u0002\b\u0004j\u0002\b\u0005¨\u0006\n"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/experiences/mods/flex/OrionFlexModificationType;", "", "<init>", "(Ljava/lang/String;I)V", "TIME", "EXPERIENCE", "toModificationType", "Lcom/disney/wdpro/ma/orion/services/ea/models/CreateFlexModificationOfferRequestBody$ModificationType;", "toBookingModificationType", "Lcom/disney/wdpro/ma/orion/services/ea/models/CreateModificationFlexBookingRequestBodyV2$ModificationType;", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public enum OrionFlexModificationType {
    TIME,
    EXPERIENCE;

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[OrionFlexModificationType.values().length];
            try {
                iArr[OrionFlexModificationType.TIME.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[OrionFlexModificationType.EXPERIENCE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    @NotNull
    public static EnumEntries<OrionFlexModificationType> getEntries() {
        return $ENTRIES;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @NotNull
    public final CreateModificationFlexBookingRequestBodyV2.ModificationType toBookingModificationType() throws NoWhenBranchMatchedException {
        int i = WhenMappings.$EnumSwitchMapping$0[ordinal()];
        if (i == 1) {
            return CreateModificationFlexBookingRequestBodyV2.ModificationType.TIME;
        }
        if (i == 2) {
            return CreateModificationFlexBookingRequestBodyV2.ModificationType.EXPERIENCE;
        }
        throw new NoWhenBranchMatchedException();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @NotNull
    public final CreateFlexModificationOfferRequestBody.ModificationType toModificationType() throws NoWhenBranchMatchedException {
        int i = WhenMappings.$EnumSwitchMapping$0[ordinal()];
        if (i == 1) {
            return CreateFlexModificationOfferRequestBody.ModificationType.TIME;
        }
        if (i == 2) {
            return CreateFlexModificationOfferRequestBody.ModificationType.EXPERIENCE;
        }
        throw new NoWhenBranchMatchedException();
    }
}
