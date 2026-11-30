package com.disney.wdpro.ma.orion.domain.repositories.pam.payment.v2;

import com.disney.wdpro.ma.orion.domain.repositories.guest.mapper.OrionGuestServiceModelToOrionGuestMapper;
import com.disney.wdpro.ma.orion.services.ea.models.response.OrderWithItems;
import com.disney.wdpro.ma.orion.services.ea.models.response.OrderWithItemsResponse;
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
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0018\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\tH\u0086@¢\u0006\u0002\u0010\nJ\u0016\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u000bH\u0086@¢\u0006\u0002\u0010\fR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\r"}, d2 = {"Lcom/disney/wdpro/ma/orion/domain/repositories/pam/payment/v2/OrionOrderWithItemInformationFromOrderWithItemResponseMapper;", "", "guestMapper", "Lcom/disney/wdpro/ma/orion/domain/repositories/guest/mapper/OrionGuestServiceModelToOrionGuestMapper;", "<init>", "(Lcom/disney/wdpro/ma/orion/domain/repositories/guest/mapper/OrionGuestServiceModelToOrionGuestMapper;)V", "map", "Lcom/disney/wdpro/ma/orion/domain/repositories/pam/payment/v2/OrionOrderWithItemsInformation;", "input", "Lcom/disney/wdpro/ma/orion/services/ea/models/response/OrderWithItems;", "(Lcom/disney/wdpro/ma/orion/services/ea/models/response/OrderWithItems;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/disney/wdpro/ma/orion/services/ea/models/response/OrderWithItemsResponse;", "(Lcom/disney/wdpro/ma/orion/services/ea/models/response/OrderWithItemsResponse;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "orion-domain_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nOrionOrderWithItemInformationFromOrderWithItemResponseMapper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OrionOrderWithItemInformationFromOrderWithItemResponseMapper.kt\ncom/disney/wdpro/ma/orion/domain/repositories/pam/payment/v2/OrionOrderWithItemInformationFromOrderWithItemResponseMapper\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,46:1\n1563#2:47\n1634#2,2:48\n1617#2,9:50\n1869#2:59\n1870#2:61\n1626#2:62\n1636#2:63\n1#3:60\n*S KotlinDebug\n*F\n+ 1 OrionOrderWithItemInformationFromOrderWithItemResponseMapper.kt\ncom/disney/wdpro/ma/orion/domain/repositories/pam/payment/v2/OrionOrderWithItemInformationFromOrderWithItemResponseMapper\n*L\n25#1:47\n25#1:48,2\n37#1:50,9\n37#1:59\n37#1:61\n37#1:62\n25#1:63\n37#1:60\n*E\n"})
public final class OrionOrderWithItemInformationFromOrderWithItemResponseMapper {

    @NotNull
    private final OrionGuestServiceModelToOrionGuestMapper guestMapper;

    /* JADX INFO: renamed from: com.disney.wdpro.ma.orion.domain.repositories.pam.payment.v2.OrionOrderWithItemInformationFromOrderWithItemResponseMapper$map$2, reason: invalid class name */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.ma.orion.domain.repositories.pam.payment.v2.OrionOrderWithItemInformationFromOrderWithItemResponseMapper", f = "OrionOrderWithItemInformationFromOrderWithItemResponseMapper.kt", i = {0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0}, l = {38}, m = "map", n = {"input", "it", "$this$map$iv", "$this$mapTo$iv$iv", "destination$iv$iv", "item$iv$iv", "orderItem", "$this$mapNotNull$iv", "$this$mapNotNullTo$iv$iv", "destination$iv$iv", "$this$forEach$iv$iv$iv", "element$iv$iv$iv", "element$iv$iv", "guest", "$i$a$-let-OrionOrderWithItemInformationFromOrderWithItemResponseMapper$map$3", "$i$f$map", "$i$f$mapTo", "$i$a$-map-OrionOrderWithItemInformationFromOrderWithItemResponseMapper$map$3$1", "$i$f$mapNotNull", "$i$f$mapNotNullTo", "$i$f$forEach", "$i$a$-forEach-CollectionsKt___CollectionsKt$mapNotNullTo$1$iv$iv", "$i$a$-mapNotNull-OrionOrderWithItemInformationFromOrderWithItemResponseMapper$map$3$1$1"}, s = {"L$0", "L$1", "L$2", "L$7", "L$8", "L$10", "L$11", "L$13", "L$19", "L$20", "L$21", "L$23", "L$24", "L$25", "I$0", "I$1", "I$2", "I$3", "I$4", "I$5", "I$6", "I$7", "I$8"}, v = 1)
    static final class AnonymousClass2 extends ContinuationImpl {
        float F$0;
        float F$1;
        float F$2;
        int I$0;
        int I$1;
        int I$2;
        int I$3;
        int I$4;
        int I$5;
        int I$6;
        int I$7;
        int I$8;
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
        Object L$3;
        Object L$4;
        Object L$5;
        Object L$6;
        Object L$7;
        Object L$8;
        Object L$9;
        int label;
        /* synthetic */ Object result;

        AnonymousClass2(Continuation<? super AnonymousClass2> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return OrionOrderWithItemInformationFromOrderWithItemResponseMapper.this.map((OrderWithItemsResponse) null, (Continuation<? super OrionOrderWithItemsInformation>) this);
        }
    }

    @Inject
    public OrionOrderWithItemInformationFromOrderWithItemResponseMapper(@NotNull OrionGuestServiceModelToOrionGuestMapper orionGuestServiceModelToOrionGuestMapper) {
        Intrinsics.checkNotNullParameter(orionGuestServiceModelToOrionGuestMapper, "guestMapper");
        this.guestMapper = orionGuestServiceModelToOrionGuestMapper;
    }

    @Nullable
    public final Object map(@Nullable OrderWithItems orderWithItems, @NotNull Continuation<? super OrionOrderWithItemsInformation> continuation) {
        return map(new OrderWithItemsResponse(orderWithItems), continuation);
    }

    /* JADX WARN: Code duplicated, block: B:56:0x0234  */
    /* JADX WARN: Code duplicated, block: B:58:0x02f0 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:59:0x02f1  */
    /* JADX WARN: Code duplicated, block: B:62:0x030c  */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:53:0x01f9 -> B:54:0x022e). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:59:0x02f1 -> B:60:0x0308). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:66:0x0355 -> B:65:0x034c). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @org.jetbrains.annotations.Nullable
    public final java.lang.Object map(@org.jetbrains.annotations.NotNull com.disney.wdpro.ma.orion.services.ea.models.response.OrderWithItemsResponse r48, @org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation<? super com.disney.wdpro.ma.orion.domain.repositories.pam.payment.v2.OrionOrderWithItemsInformation> r49) {
        /*
            Method dump skipped, instruction units count: 975
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.disney.wdpro.ma.orion.domain.repositories.pam.payment.v2.OrionOrderWithItemInformationFromOrderWithItemResponseMapper.map(com.disney.wdpro.ma.orion.services.ea.models.response.OrderWithItemsResponse, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
