package com.disney.wdpro.ma.orion.domain.repositories.guest.mapper;

import com.disney.wdpro.ma.orion.domain.repositories.eligibility.OrionImageAssetHelper;
import com.disney.wdpro.ma.orion.domain.repositories.guest.model.OrionGuestModel;
import com.disney.wdpro.ma.orion.domain.repositories.model.common.OrionConflictConstantsKt;
import com.disney.wdpro.ma.orion.services.ea.models.response.Guest;
import com.disney.wdpro.ma.support.assets.MAAssetType;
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

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u001a\u0010\u0006\u001a\u0004\u0018\u00010\u00072\b\u0010\b\u001a\u0004\u0018\u00010\tH\u0086B¢\u0006\u0002\u0010\nJ\u001a\u0010\u000b\u001a\u0004\u0018\u00010\u00072\b\u0010\b\u001a\u0004\u0018\u00010\tH\u0082@¢\u0006\u0002\u0010\nR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\f"}, d2 = {"Lcom/disney/wdpro/ma/orion/domain/repositories/guest/mapper/OrionGuestServiceModelToOrionGuestMapper;", "", "imageAssetHelper", "Lcom/disney/wdpro/ma/orion/domain/repositories/eligibility/OrionImageAssetHelper;", "<init>", "(Lcom/disney/wdpro/ma/orion/domain/repositories/eligibility/OrionImageAssetHelper;)V", "invoke", "Lcom/disney/wdpro/ma/orion/domain/repositories/guest/model/OrionGuestModel;", "guest", "Lcom/disney/wdpro/ma/orion/services/ea/models/response/Guest;", "(Lcom/disney/wdpro/ma/orion/services/ea/models/response/Guest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "map", "orion-domain_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class OrionGuestServiceModelToOrionGuestMapper {

    @NotNull
    private final OrionImageAssetHelper imageAssetHelper;

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[Guest.TicketType.values().length];
            try {
                iArr[Guest.TicketType.TICKET.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[Guest.TicketType.PASS.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[Guest.TicketType.SPECIAL_EVENT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[Guest.TicketType.OTHER.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.ma.orion.domain.repositories.guest.mapper.OrionGuestServiceModelToOrionGuestMapper$map$1, reason: invalid class name */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.ma.orion.domain.repositories.guest.mapper.OrionGuestServiceModelToOrionGuestMapper", f = "GuestsResponseToOrionGuestsMapper.kt", i = {0, 0, 0, 0, 0, 0}, l = {121}, m = "map", n = {"guest", "guestId", "displayName", "eligibilityState", "admissionType", "isCastIssuedPass"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "I$0"}, v = 1)
    static final class AnonymousClass1 extends ContinuationImpl {
        int I$0;
        int I$1;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return OrionGuestServiceModelToOrionGuestMapper.this.map(null, this);
        }
    }

    @Inject
    public OrionGuestServiceModelToOrionGuestMapper(@NotNull OrionImageAssetHelper orionImageAssetHelper) {
        Intrinsics.checkNotNullParameter(orionImageAssetHelper, "imageAssetHelper");
        this.imageAssetHelper = orionImageAssetHelper;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r13v1, types: [com.disney.wdpro.ma.orion.domain.repositories.eligibility.OrionImageAssetHelper] */
    /* JADX WARN: Type inference failed for: r13v3 */
    /* JADX WARN: Type inference failed for: r13v5 */
    /* JADX WARN: Type inference failed for: r13v8 */
    /* JADX WARN: Type inference failed for: r14v3 */
    /* JADX WARN: Type inference failed for: r14v4 */
    /* JADX WARN: Type inference failed for: r14v7 */
    /* JADX WARN: Type inference failed for: r5v1 */
    /* JADX WARN: Type inference failed for: r5v2, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r5v3 */
    /* JADX WARN: Type inference failed for: r8v16 */
    /* JADX WARN: Type inference failed for: r8v7 */
    /* JADX WARN: Type inference failed for: r8v8, types: [int] */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public final Object map(Guest guest, Continuation<? super OrionGuestModel> continuation) throws NoWhenBranchMatchedException {
        AnonymousClass1 anonymousClass1;
        String id;
        String displayName;
        OrionGuestModel.GuestEligibilityState notEligible;
        OrionGuestModel.AdmissionType admissionType;
        ?? r14;
        OrionGuestModel.GuestEligibilityState guestEligibilityState;
        String str;
        ?? r13;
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
            OrionGuestModel.AdmissionType admissionType2 = null;
            if (guest == null || (id = guest.getId()) == null || (displayName = guest.getDisplayName()) == null) {
                return null;
            }
            ?? r5 = guest.getPassNumber() != null ? 1 : 0;
            String ineligibleReason = guest.getIneligibleReason();
            if (Intrinsics.areEqual(ineligibleReason, OrionConflictConstantsKt.ELIGIBLE) || ineligibleReason == null) {
                notEligible = OrionGuestModel.GuestEligibilityState.Eligible.INSTANCE;
            } else {
                String ineligibleReason2 = guest.getIneligibleReason();
                if (ineligibleReason2 == null) {
                    ineligibleReason2 = OrionConflictConstantsKt.UNKNOWN;
                }
                notEligible = new OrionGuestModel.GuestEligibilityState.NotEligible(ineligibleReason2, guest.getDisplayEligibleAfter());
            }
            Guest.TicketType ticketType = guest.getTicketType();
            int i3 = ticketType == null ? -1 : WhenMappings.$EnumSwitchMapping$0[ticketType.ordinal()];
            if (i3 != -1) {
                if (i3 == 1) {
                    admissionType2 = OrionGuestModel.AdmissionType.TICKET;
                } else if (i3 == 2) {
                    admissionType2 = OrionGuestModel.AdmissionType.PASS;
                } else if (i3 == 3) {
                    admissionType2 = OrionGuestModel.AdmissionType.SPECIAL_EVENT;
                } else {
                    if (i3 != 4) {
                        throw new NoWhenBranchMatchedException();
                    }
                    admissionType2 = OrionGuestModel.AdmissionType.TICKET;
                }
            }
            Boolean primary = guest.getPrimary();
            ?? BooleanValue = primary != null ? primary.booleanValue() : 0;
            ?? r15 = this.imageAssetHelper;
            String characterId = guest.getCharacterId();
            anonymousClass1.L$0 = SpillingKt.nullOutSpilledVariable(guest);
            anonymousClass1.L$1 = SpillingKt.nullOutSpilledVariable(id);
            anonymousClass1.L$2 = displayName;
            anonymousClass1.L$3 = notEligible;
            anonymousClass1.L$4 = admissionType2;
            anonymousClass1.L$5 = id;
            anonymousClass1.I$0 = r5;
            anonymousClass1.I$1 = BooleanValue;
            anonymousClass1.label = 1;
            Object guestAssetType = r15.getGuestAssetType(admissionType2, characterId, r5, anonymousClass1);
            if (guestAssetType == coroutine_suspended) {
                return coroutine_suspended;
            }
            admissionType = admissionType2;
            r14 = r5;
            guestEligibilityState = notEligible;
            obj = guestAssetType;
            str = id;
            r13 = BooleanValue;
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            int i4 = anonymousClass1.I$1;
            int i5 = anonymousClass1.I$0;
            String str2 = (String) anonymousClass1.L$5;
            OrionGuestModel.AdmissionType admissionType3 = (OrionGuestModel.AdmissionType) anonymousClass1.L$4;
            OrionGuestModel.GuestEligibilityState guestEligibilityState2 = (OrionGuestModel.GuestEligibilityState) anonymousClass1.L$3;
            displayName = (String) anonymousClass1.L$2;
            ResultKt.throwOnFailure(obj);
            str = str2;
            admissionType = admissionType3;
            guestEligibilityState = guestEligibilityState2;
            r13 = i4;
            r14 = i5;
        }
        return new OrionGuestModel(r13 != 0, str, (MAAssetType) obj, displayName, r14 != 0, admissionType, guestEligibilityState);
    }

    @Nullable
    public final Object invoke(@Nullable Guest guest, @NotNull Continuation<? super OrionGuestModel> continuation) {
        return map(guest, continuation);
    }
}
