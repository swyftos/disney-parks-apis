package com.disney.wdpro.ma.orion.domain.repositories.guest.mapper;

import com.disney.wdpro.ma.orion.domain.repositories.guest.model.OrionGuests;
import com.disney.wdpro.ma.orion.domain.repositories.model.common.OrionUserEligibility;
import com.disney.wdpro.ma.orion.services.ea.models.response.GuestResponse;
import com.disney.wdpro.ma.orion.services.ea.models.response.UserConflict;
import com.disney.wdpro.ma.orion.services.ea.models.response.UserEligibilityResponse;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u001e\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0086B¢\u0006\u0002\u0010\fJ\\\u0010\r\u001a\u00020\u00072\u0006\u0010\u000e\u001a\u00020\u000f2\u0010\u0010\u0010\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0012\u0018\u00010\u00112\u0010\u0010\u0013\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0012\u0018\u00010\u00112\b\u0010\u0014\u001a\u0004\u0018\u00010\u00152\u0006\u0010\u0016\u001a\u00020\u00172\u000e\u0010\u0018\u001a\n\u0012\u0004\u0012\u00020\u0019\u0018\u00010\u0011H\u0082@¢\u0006\u0002\u0010\u001aR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001b"}, d2 = {"Lcom/disney/wdpro/ma/orion/domain/repositories/guest/mapper/GuestsResponseToOrionGuestsMapper;", "", "guestModelMapper", "Lcom/disney/wdpro/ma/orion/domain/repositories/guest/mapper/OrionGuestServiceModelToOrionGuestMapper;", "<init>", "(Lcom/disney/wdpro/ma/orion/domain/repositories/guest/mapper/OrionGuestServiceModelToOrionGuestMapper;)V", "invoke", "Lcom/disney/wdpro/ma/orion/domain/repositories/guest/model/OrionGuests;", "eligibilityResponse", "Lcom/disney/wdpro/ma/orion/services/ea/models/response/UserEligibilityResponse;", "response", "Lcom/disney/wdpro/ma/orion/services/ea/models/response/GuestResponse;", "(Lcom/disney/wdpro/ma/orion/services/ea/models/response/UserEligibilityResponse;Lcom/disney/wdpro/ma/orion/services/ea/models/response/GuestResponse;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "mapGuestsToOrionGuests", "primaryGuestId", "", "guests", "", "Lcom/disney/wdpro/ma/orion/services/ea/models/response/Guest;", "notEligibleGuests", "selectionLimit", "", "accountHolderEligibility", "Lcom/disney/wdpro/ma/orion/domain/repositories/model/common/OrionUserEligibility;", "segments", "Lcom/disney/wdpro/ma/orion/services/ea/models/response/Segment;", "(Ljava/lang/String;Ljava/util/List;Ljava/util/List;Ljava/lang/Integer;Lcom/disney/wdpro/ma/orion/domain/repositories/model/common/OrionUserEligibility;Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "orion-domain_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nGuestsResponseToOrionGuestsMapper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 GuestsResponseToOrionGuestsMapper.kt\ncom/disney/wdpro/ma/orion/domain/repositories/guest/mapper/GuestsResponseToOrionGuestsMapper\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,132:1\n774#2:133\n865#2,2:134\n1617#2,9:136\n1869#2:145\n1870#2:147\n1626#2:148\n774#2:149\n865#2,2:150\n1617#2,9:152\n1869#2:161\n1870#2:163\n1626#2:164\n774#2:165\n865#2,2:166\n1617#2,9:168\n1869#2:177\n1870#2:179\n1626#2:180\n774#2:181\n865#2,2:182\n1617#2,9:184\n1869#2:193\n1870#2:195\n1626#2:196\n1563#2:197\n1634#2,2:198\n1617#2,9:200\n1869#2:209\n1870#2:211\n1626#2:212\n1636#2:213\n1#3:146\n1#3:162\n1#3:178\n1#3:194\n1#3:210\n*S KotlinDebug\n*F\n+ 1 GuestsResponseToOrionGuestsMapper.kt\ncom/disney/wdpro/ma/orion/domain/repositories/guest/mapper/GuestsResponseToOrionGuestsMapper\n*L\n58#1:133\n58#1:134,2\n59#1:136,9\n59#1:145\n59#1:147\n59#1:148\n63#1:149\n63#1:150,2\n64#1:152,9\n64#1:161\n64#1:163\n64#1:164\n67#1:165\n67#1:166,2\n68#1:168,9\n68#1:177\n68#1:179\n68#1:180\n72#1:181\n72#1:182,2\n73#1:184,9\n73#1:193\n73#1:195\n73#1:196\n76#1:197\n76#1:198,2\n79#1:200,9\n79#1:209\n79#1:211\n79#1:212\n76#1:213\n59#1:146\n64#1:162\n68#1:178\n73#1:194\n79#1:210\n*E\n"})
public final class GuestsResponseToOrionGuestsMapper {

    @NotNull
    private final OrionGuestServiceModelToOrionGuestMapper guestModelMapper;

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[UserConflict.Type.values().length];
            try {
                iArr[UserConflict.Type.UNDERAGE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[UserConflict.Type.COUNTRY_RESTRICTED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.ma.orion.domain.repositories.guest.mapper.GuestsResponseToOrionGuestsMapper$mapGuestsToOrionGuests$1, reason: invalid class name */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.ma.orion.domain.repositories.guest.mapper.GuestsResponseToOrionGuestsMapper", f = "GuestsResponseToOrionGuestsMapper.kt", i = {0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4}, l = {60, 64, 68, 73, 80}, m = "mapGuestsToOrionGuests", n = {"primaryGuestId", "guests", "notEligibleGuests", "selectionLimit", "accountHolderEligibility", "segments", "$this$mapNotNull$iv", "$this$mapNotNullTo$iv$iv", "destination$iv$iv", "$this$forEach$iv$iv$iv", "element$iv$iv$iv", "element$iv$iv", "guest", "$i$f$mapNotNull", "$i$f$mapNotNullTo", "$i$f$forEach", "$i$a$-forEach-CollectionsKt___CollectionsKt$mapNotNullTo$1$iv$iv", "$i$a$-mapNotNull-GuestsResponseToOrionGuestsMapper$mapGuestsToOrionGuests$eligibleGuests$2", "primaryGuestId", "guests", "notEligibleGuests", "selectionLimit", "accountHolderEligibility", "segments", "eligibleGuests", "$this$mapNotNull$iv", "$this$mapNotNullTo$iv$iv", "destination$iv$iv", "$this$forEach$iv$iv$iv", "element$iv$iv$iv", "element$iv$iv", "guest", "$i$f$mapNotNull", "$i$f$mapNotNullTo", "$i$f$forEach", "$i$a$-forEach-CollectionsKt___CollectionsKt$mapNotNullTo$1$iv$iv", "$i$a$-mapNotNull-GuestsResponseToOrionGuestsMapper$mapGuestsToOrionGuests$needsGenieEligibleGuests$2", "primaryGuestId", "guests", "notEligibleGuests", "selectionLimit", "accountHolderEligibility", "segments", "eligibleGuests", "needsGenieEligibleGuests", "$this$mapNotNull$iv", "$this$mapNotNullTo$iv$iv", "destination$iv$iv", "$this$forEach$iv$iv$iv", "element$iv$iv$iv", "element$iv$iv", "guest", "$i$f$mapNotNull", "$i$f$mapNotNullTo", "$i$f$forEach", "$i$a$-forEach-CollectionsKt___CollectionsKt$mapNotNullTo$1$iv$iv", "$i$a$-mapNotNull-GuestsResponseToOrionGuestsMapper$mapGuestsToOrionGuests$needsGenieInEligibleGuests$2", "primaryGuestId", "guests", "notEligibleGuests", "selectionLimit", "accountHolderEligibility", "segments", "eligibleGuests", "needsGenieEligibleGuests", "needsGenieInEligibleGuests", "needsGenieGuests", "$this$mapNotNull$iv", "$this$mapNotNullTo$iv$iv", "destination$iv$iv", "$this$forEach$iv$iv$iv", "element$iv$iv$iv", "element$iv$iv", "guest", "$i$f$mapNotNull", "$i$f$mapNotNullTo", "$i$f$forEach", "$i$a$-forEach-CollectionsKt___CollectionsKt$mapNotNullTo$1$iv$iv", "$i$a$-mapNotNull-GuestsResponseToOrionGuestsMapper$mapGuestsToOrionGuests$ineligibleGuests$2", "primaryGuestId", "guests", "notEligibleGuests", "selectionLimit", "accountHolderEligibility", "segments", "eligibleGuests", "needsGenieEligibleGuests", "needsGenieInEligibleGuests", "needsGenieGuests", "ineligibleGuests", "$this$map$iv", "$this$mapTo$iv$iv", "destination$iv$iv", "item$iv$iv", "it", "$this$mapNotNull$iv", "$this$mapNotNullTo$iv$iv", "destination$iv$iv", "$this$forEach$iv$iv$iv", "element$iv$iv$iv", "element$iv$iv", "guest", "$i$f$map", "$i$f$mapTo", "$i$a$-map-GuestsResponseToOrionGuestsMapper$mapGuestsToOrionGuests$orionSegments$1", "$i$f$mapNotNull", "$i$f$mapNotNullTo", "$i$f$forEach", "$i$a$-forEach-CollectionsKt___CollectionsKt$mapNotNullTo$1$iv$iv", "$i$a$-mapNotNull-GuestsResponseToOrionGuestsMapper$mapGuestsToOrionGuests$orionSegments$1$1"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "L$9", "L$11", "L$12", "L$13", "I$0", "I$1", "I$2", "I$3", "I$4", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "L$9", "L$10", "L$12", "L$13", "L$14", "I$0", "I$1", "I$2", "I$3", "I$4", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "L$9", "L$10", "L$11", "L$13", "L$14", "L$15", "I$0", "I$1", "I$2", "I$3", "I$4", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "L$9", "L$10", "L$11", "L$12", "L$13", "L$15", "L$16", "L$17", "I$0", "I$1", "I$2", "I$3", "I$4", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "L$9", "L$10", "L$11", "L$12", "L$13", "L$15", "L$16", "L$17", "L$19", "L$20", "L$21", "L$23", "L$24", "L$25", "I$0", "I$1", "I$2", "I$3", "I$4", "I$5", "I$6", "I$7"}, v = 1)
    static final class AnonymousClass1 extends ContinuationImpl {
        int I$0;
        int I$1;
        int I$2;
        int I$3;
        int I$4;
        int I$5;
        int I$6;
        int I$7;
        Object L$0;
        Object L$1;
        Object L$10;
        Object L$11;
        Object L$12;
        Object L$13;
        Object L$14;
        Object L$15;
        Object L$16;
        Object L$17;
        Object L$18;
        Object L$19;
        Object L$2;
        Object L$20;
        Object L$21;
        Object L$22;
        Object L$23;
        Object L$24;
        Object L$25;
        Object L$26;
        Object L$3;
        Object L$4;
        Object L$5;
        Object L$6;
        Object L$7;
        Object L$8;
        Object L$9;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return GuestsResponseToOrionGuestsMapper.this.mapGuestsToOrionGuests(null, null, null, null, null, null, this);
        }
    }

    @Inject
    public GuestsResponseToOrionGuestsMapper(@NotNull OrionGuestServiceModelToOrionGuestMapper orionGuestServiceModelToOrionGuestMapper) {
        Intrinsics.checkNotNullParameter(orionGuestServiceModelToOrionGuestMapper, "guestModelMapper");
        this.guestModelMapper = orionGuestServiceModelToOrionGuestMapper;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:126:0x0608  */
    /* JADX WARN: Code duplicated, block: B:129:0x067a  */
    /* JADX WARN: Code duplicated, block: B:132:0x0691  */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:129:0x067a -> B:130:0x068d). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:149:0x071d -> B:150:0x074c). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:155:0x07fb -> B:156:0x0823). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:164:0x088d -> B:165:0x0890). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:40:0x0342 -> B:41:0x034e). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:69:0x0438 -> B:70:0x044b). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:98:0x053d -> B:99:0x0550). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object mapGuestsToOrionGuests(java.lang.String r34, java.util.List<com.disney.wdpro.ma.orion.services.ea.models.response.Guest> r35, java.util.List<com.disney.wdpro.ma.orion.services.ea.models.response.Guest> r36, java.lang.Integer r37, com.disney.wdpro.ma.orion.domain.repositories.model.common.OrionUserEligibility r38, java.util.List<com.disney.wdpro.ma.orion.services.ea.models.response.Segment> r39, kotlin.coroutines.Continuation<? super com.disney.wdpro.ma.orion.domain.repositories.guest.model.OrionGuests> r40) {
        /*
            Method dump skipped, instruction units count: 2276
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.disney.wdpro.ma.orion.domain.repositories.guest.mapper.GuestsResponseToOrionGuestsMapper.mapGuestsToOrionGuests(java.lang.String, java.util.List, java.util.List, java.lang.Integer, com.disney.wdpro.ma.orion.domain.repositories.model.common.OrionUserEligibility, java.util.List, kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Nullable
    public final Object invoke(@NotNull UserEligibilityResponse userEligibilityResponse, @NotNull GuestResponse guestResponse, @NotNull Continuation<? super OrionGuests> continuation) {
        OrionUserEligibility orionUserEligibility;
        UserConflict eligibility = userEligibilityResponse.getEligibility();
        UserConflict.Type type = eligibility != null ? eligibility.getType() : null;
        int i = type == null ? -1 : WhenMappings.$EnumSwitchMapping$0[type.ordinal()];
        if (i != 1) {
            orionUserEligibility = i != 2 ? new OrionUserEligibility(OrionUserEligibility.Type.ELIGIBLE) : new OrionUserEligibility(OrionUserEligibility.Type.OUT_OF_COUNTRY);
        } else {
            orionUserEligibility = new OrionUserEligibility(OrionUserEligibility.Type.UNDERAGE);
        }
        OrionUserEligibility orionUserEligibility2 = orionUserEligibility;
        String primaryGuestId = guestResponse.getPrimaryGuestId();
        if (primaryGuestId != null) {
            return mapGuestsToOrionGuests(primaryGuestId, guestResponse.getGuests(), guestResponse.getIneligibleGuests(), guestResponse.getSelectionLimit(), orionUserEligibility2, guestResponse.getSegments(), continuation);
        }
        throw new IllegalArgumentException("Required value was null.");
    }
}
