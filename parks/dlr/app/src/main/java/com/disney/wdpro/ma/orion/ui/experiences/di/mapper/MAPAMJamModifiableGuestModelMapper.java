package com.disney.wdpro.ma.orion.ui.experiences.di.mapper;

import com.disney.wdpro.ma.orion.domain.repositories.eligibility.OrionDefaultImageAssetHelper;
import com.disney.wdpro.ma.orion.domain.repositories.guest.model.OrionGuestModel;
import com.disney.wdpro.ma.orion.domain.repositories.tipboard.model.OrionParkEligibilityGuest;
import com.disney.wdpro.ma.orion.ui.purchased_entitlement_modal.config.JamModifiableGuests;
import com.disney.wdpro.ma.support.assets.MAAssetType;
import com.disney.wdpro.opp.dine.data.services.util.MooPath;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0018\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\tH\u0086B¢\u0006\u0002\u0010\nJ\u0018\u0010\u000b\u001a\u00020\u00072\b\u0010\f\u001a\u0004\u0018\u00010\tH\u0082@¢\u0006\u0002\u0010\nJ\u0018\u0010\r\u001a\u00020\u000e2\b\u0010\b\u001a\u0004\u0018\u00010\tH\u0082@¢\u0006\u0002\u0010\nR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u000f"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/experiences/di/mapper/MAPAMJamModifiableGuestModelMapper;", "", "assetHelper", "Lcom/disney/wdpro/ma/orion/domain/repositories/eligibility/OrionDefaultImageAssetHelper;", "<init>", "(Lcom/disney/wdpro/ma/orion/domain/repositories/eligibility/OrionDefaultImageAssetHelper;)V", "invoke", "Lcom/disney/wdpro/ma/orion/ui/purchased_entitlement_modal/config/JamModifiableGuests;", MooPath.PATH_GUEST, "Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/model/OrionParkEligibilityGuest;", "(Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/model/OrionParkEligibilityGuest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "map", "input", "getGuestAsset", "Lcom/disney/wdpro/ma/support/assets/MAAssetType;", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class MAPAMJamModifiableGuestModelMapper {
    public static final int $stable = 8;

    @NotNull
    private OrionDefaultImageAssetHelper assetHelper;

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[OrionParkEligibilityGuest.TicketType.values().length];
            try {
                iArr[OrionParkEligibilityGuest.TicketType.TICKET.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[OrionParkEligibilityGuest.TicketType.PASS.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[OrionParkEligibilityGuest.TicketType.SPECIAL_EVENT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[OrionParkEligibilityGuest.TicketType.OTHER.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.ma.orion.ui.experiences.di.mapper.MAPAMJamModifiableGuestModelMapper$map$1, reason: invalid class name */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.ma.orion.ui.experiences.di.mapper.MAPAMJamModifiableGuestModelMapper", f = "MAPAMJamModifiableGuestModelMapper.kt", i = {0}, l = {20}, m = "map", n = {"input"}, s = {"L$0"}, v = 1)
    static final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return MAPAMJamModifiableGuestModelMapper.this.map(null, this);
        }
    }

    @Inject
    public MAPAMJamModifiableGuestModelMapper(@NotNull OrionDefaultImageAssetHelper orionDefaultImageAssetHelper) {
        Intrinsics.checkNotNullParameter(orionDefaultImageAssetHelper, "assetHelper");
        this.assetHelper = orionDefaultImageAssetHelper;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final Object getGuestAsset(OrionParkEligibilityGuest orionParkEligibilityGuest, Continuation<? super MAAssetType> continuation) throws NoWhenBranchMatchedException {
        OrionGuestModel.AdmissionType admissionType;
        OrionParkEligibilityGuest.TicketType ticketType = orionParkEligibilityGuest != null ? orionParkEligibilityGuest.getTicketType() : null;
        int i = ticketType == null ? -1 : WhenMappings.$EnumSwitchMapping$0[ticketType.ordinal()];
        if (i == -1) {
            admissionType = null;
        } else if (i == 1) {
            admissionType = OrionGuestModel.AdmissionType.TICKET;
        } else if (i == 2) {
            admissionType = OrionGuestModel.AdmissionType.PASS;
        } else if (i == 3) {
            admissionType = OrionGuestModel.AdmissionType.SPECIAL_EVENT;
        } else {
            if (i != 4) {
                throw new NoWhenBranchMatchedException();
            }
            admissionType = OrionGuestModel.AdmissionType.TICKET;
        }
        return this.assetHelper.getGuestAssetType(admissionType, orionParkEligibilityGuest != null ? orionParkEligibilityGuest.getCharacterId() : null, (orionParkEligibilityGuest != null ? orionParkEligibilityGuest.getPassNumber() : null) != null, continuation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object map(OrionParkEligibilityGuest orionParkEligibilityGuest, Continuation<? super JamModifiableGuests> continuation) throws NoWhenBranchMatchedException {
        AnonymousClass1 anonymousClass1;
        String str;
        String str2;
        String str3;
        if (continuation instanceof AnonymousClass1) {
            anonymousClass1 = (AnonymousClass1) continuation;
            int i = anonymousClass1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                anonymousClass1.label = i - Integer.MIN_VALUE;
            } else {
                anonymousClass1 = new AnonymousClass1(continuation);
            }
        } else {
            anonymousClass1 = new AnonymousClass1(continuation);
        }
        Object obj = anonymousClass1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = anonymousClass1.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            String firstName = orionParkEligibilityGuest != null ? orionParkEligibilityGuest.getFirstName() : null;
            String lastName = orionParkEligibilityGuest != null ? orionParkEligibilityGuest.getLastName() : null;
            String displayName = orionParkEligibilityGuest != null ? orionParkEligibilityGuest.getDisplayName() : null;
            anonymousClass1.L$0 = SpillingKt.nullOutSpilledVariable(orionParkEligibilityGuest);
            anonymousClass1.L$1 = firstName;
            anonymousClass1.L$2 = lastName;
            anonymousClass1.L$3 = displayName;
            anonymousClass1.label = 1;
            Object guestAsset = getGuestAsset(orionParkEligibilityGuest, anonymousClass1);
            if (guestAsset == coroutine_suspended) {
                return coroutine_suspended;
            }
            String str4 = displayName;
            obj = guestAsset;
            str = str4;
            str2 = firstName;
            str3 = lastName;
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            str = (String) anonymousClass1.L$3;
            str3 = (String) anonymousClass1.L$2;
            str2 = (String) anonymousClass1.L$1;
            ResultKt.throwOnFailure(obj);
        }
        return new JamModifiableGuests(str2, str3, str, (MAAssetType) obj);
    }

    @Nullable
    public final Object invoke(@Nullable OrionParkEligibilityGuest orionParkEligibilityGuest, @NotNull Continuation<? super JamModifiableGuests> continuation) {
        return map(orionParkEligibilityGuest, continuation);
    }
}
