package com.disney.wdpro.mmdp.data.endpoints.mappers;

import com.disney.wdpro.ma.support.core.mappers.ModelMapper;
import com.disney.wdpro.mmdp.common.analytics.product.MmdpAnalyticsProductStringFunctionsKt;
import com.disney.wdpro.mmdp.data.model.guests.MmdpGuest;
import com.disney.wdpro.mmdp.data.model.passes.MmdpDigitalPassInformation;
import com.disney.wdpro.mmdp.services.models.get_passes.GuestAccountType;
import com.disney.wdpro.mmdp.services.models.get_passes.GuestInfo;
import com.disney.wdpro.mmdp.services.models.get_passes.PassInfo;
import com.disney.wdpro.mmdp.services.models.get_passes.ProvStatus;
import com.disney.wdpro.mmdp.services.models.get_passes.State;
import com.disney.wdpro.park.actionsheet.anim.ActionSheetAnimator;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0001B\t\b\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u0012\u0010\u0006\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u0007\u001a\u00020\u0002H\u0016¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/mmdp/data/endpoints/mappers/MmdpPassInfoToDigitalPassInformationMapper;", "Lcom/disney/wdpro/ma/support/core/mappers/ModelMapper;", "Lcom/disney/wdpro/mmdp/services/models/get_passes/PassInfo;", "Lcom/disney/wdpro/mmdp/data/model/passes/MmdpDigitalPassInformation;", "<init>", "()V", "map", "input", "mmdp-data_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nMmdpPassInfoToDigitalPassInformationMapper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MmdpPassInfoToDigitalPassInformationMapper.kt\ncom/disney/wdpro/mmdp/data/endpoints/mappers/MmdpPassInfoToDigitalPassInformationMapper\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,61:1\n1#2:62\n*E\n"})
public final class MmdpPassInfoToDigitalPassInformationMapper implements ModelMapper<PassInfo, MmdpDigitalPassInformation> {

    @Metadata(k = ActionSheetAnimator.MOVE_UP_TO_ITEM_PROPORTION, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        public static final /* synthetic */ int[] $EnumSwitchMapping$1;
        public static final /* synthetic */ int[] $EnumSwitchMapping$2;

        static {
            int[] iArr = new int[GuestAccountType.values().length];
            try {
                iArr[GuestAccountType.PRIMARY.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[GuestAccountType.MANAGED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
            int[] iArr2 = new int[ProvStatus.values().length];
            try {
                iArr2[ProvStatus.NEW.ordinal()] = 1;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr2[ProvStatus.PROVISIONED.ordinal()] = 2;
            } catch (NoSuchFieldError unused4) {
            }
            $EnumSwitchMapping$1 = iArr2;
            int[] iArr3 = new int[State.values().length];
            try {
                iArr3[State.ACTIVE.ordinal()] = 1;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr3[State.UNLINKED.ordinal()] = 2;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr3[State.SUSPENDED.ordinal()] = 3;
            } catch (NoSuchFieldError unused7) {
            }
            $EnumSwitchMapping$2 = iArr3;
        }
    }

    @Inject
    public MmdpPassInfoToDigitalPassInformationMapper() {
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public MmdpDigitalPassInformation map(PassInfo input) throws NoWhenBranchMatchedException {
        GuestInfo guest;
        String firstName;
        GuestInfo guest2;
        String lastName;
        List<String> listEmptyList;
        GuestAccountType accountType;
        ProvStatus provStatus;
        MmdpDigitalPassInformation.DigitalPassAccountType digitalPassAccountType;
        MmdpDigitalPassInformation.DigitalProvisionStatus digitalProvisionStatus;
        MmdpDigitalPassInformation.DigitalPassStatus digitalPassStatus;
        Intrinsics.checkNotNullParameter(input, "input");
        String passId = input.getPassId();
        if (passId != null && (guest = input.getGuest()) != null && (firstName = guest.getFirstName()) != null) {
            String str = firstName.length() > 0 ? firstName : null;
            if (str != null && (guest2 = input.getGuest()) != null && (lastName = guest2.getLastName()) != null) {
                String str2 = lastName.length() > 0 ? lastName : null;
                if (str2 != null) {
                    GuestInfo guest3 = input.getGuest();
                    if (guest3 == null || (listEmptyList = guest3.getAffiliations()) == null) {
                        listEmptyList = CollectionsKt.emptyList();
                    }
                    List<String> list = listEmptyList;
                    GuestInfo guest4 = input.getGuest();
                    if (guest4 == null || (accountType = guest4.getAccountType()) == null || (provStatus = input.getProvStatus()) == null) {
                        return null;
                    }
                    int i = WhenMappings.$EnumSwitchMapping$0[accountType.ordinal()];
                    if (i == 1) {
                        digitalPassAccountType = MmdpDigitalPassInformation.DigitalPassAccountType.PRIMARY;
                    } else {
                        if (i != 2) {
                            throw new NoWhenBranchMatchedException();
                        }
                        digitalPassAccountType = MmdpDigitalPassInformation.DigitalPassAccountType.MANAGED;
                    }
                    int i2 = WhenMappings.$EnumSwitchMapping$1[provStatus.ordinal()];
                    if (i2 == 1) {
                        digitalProvisionStatus = MmdpDigitalPassInformation.DigitalProvisionStatus.NEW;
                    } else {
                        if (i2 != 2) {
                            return null;
                        }
                        digitalProvisionStatus = MmdpDigitalPassInformation.DigitalProvisionStatus.PROVISIONED;
                    }
                    MmdpDigitalPassInformation.DigitalProvisionStatus digitalProvisionStatus2 = digitalProvisionStatus;
                    State state = input.getState();
                    int i3 = state == null ? -1 : WhenMappings.$EnumSwitchMapping$2[state.ordinal()];
                    if (i3 != -1) {
                        if (i3 == 1) {
                            digitalPassStatus = MmdpDigitalPassInformation.DigitalPassStatus.ACTIVE;
                        } else if (i3 == 2) {
                            digitalPassStatus = MmdpDigitalPassInformation.DigitalPassStatus.UNLINKED;
                        } else {
                            if (i3 != 3) {
                                throw new NoWhenBranchMatchedException();
                            }
                            digitalPassStatus = MmdpDigitalPassInformation.DigitalPassStatus.SUSPENDED;
                        }
                        return new MmdpDigitalPassInformation(new MmdpGuest(passId, str, str2, digitalPassAccountType, list), passId, digitalPassStatus, digitalProvisionStatus2, input.getThemeId());
                    }
                }
            }
        }
        return null;
    }
}
