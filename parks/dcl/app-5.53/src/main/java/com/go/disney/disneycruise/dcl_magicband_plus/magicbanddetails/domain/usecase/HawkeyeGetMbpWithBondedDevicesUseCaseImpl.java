package com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.domain.usecase;

import com.disney.wdpro.hawkeye.headless.api.HawkeyeHeadless;
import com.disney.wdpro.ma.support.core.result.Result;
import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.go.disney.disneycruise.athome.utils.AnalyticsConstants;
import com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.domain.media.mbp.usecase.HawkeyeGetMbpWithBondedDevicesUseCase;
import com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.domain.model.HawkeyeMbpBaseInfoWithPhysicalDevice;
import com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.domain.model.HawkeyeMediaType;
import com.go.disney.disneycruise.onboard.data.magicband.model.Guests;
import com.go.disney.disneycruise.onboard.data.magicband.model.Products;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: HawkeyeGetMbpWithBondedDevicesUseCaseImpl.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0000\u0018\u0000 \u00192\u00020\u0001:\u0001\u0019B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005JJ\u0010\u0006\u001a\u001e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\b0\u0007j\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\b`\n2\u0006\u0010\u000b\u001a\u00020\f2\u0016\u0010\r\u001a\u0012\u0012\u0004\u0012\u00020\u000f0\u000ej\b\u0012\u0004\u0012\u00020\u000f`\u0010H\u0096B¢\u0006\u0002\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\f2\u0006\u0010\u0013\u001a\u00020\fH\u0002J4\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\t0\b2\u0006\u0010\u000b\u001a\u00020\f2\u0016\u0010\r\u001a\u0012\u0012\u0004\u0012\u00020\u000f0\u000ej\b\u0012\u0004\u0012\u00020\u000f`\u0010H\u0082@¢\u0006\u0002\u0010\u0011J\u0010\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u0018H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001a"}, d2 = {"Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/domain/usecase/HawkeyeGetMbpWithBondedDevicesUseCaseImpl;", "Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/domain/media/mbp/usecase/HawkeyeGetMbpWithBondedDevicesUseCase;", "headless", "Lcom/disney/wdpro/hawkeye/headless/api/HawkeyeHeadless;", "<init>", "(Lcom/disney/wdpro/hawkeye/headless/api/HawkeyeHeadless;)V", "invoke", "Lcom/disney/wdpro/ma/support/core/result/Result;", "", "Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/domain/model/HawkeyeMbpBaseInfoWithPhysicalDevice;", "Lcom/disney/wdpro/ma/support/core/result/MAResult;", "guestId", "", "guestList", "Ljava/util/ArrayList;", "Lcom/go/disney/disneycruise/onboard/data/magicband/model/Guests;", "Lkotlin/collections/ArrayList;", "(Ljava/lang/String;Ljava/util/ArrayList;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getFormattedBandId", AnalyticsConstants.EVENT_ID, "getMagicBandPlusList", "getBandActivationStatus", "Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/domain/model/HawkeyeMediaType$HawkeyeMediaTypeStatus;", "product", "Lcom/go/disney/disneycruise/onboard/data/magicband/model/Products;", "Companion", "dcl-magicband-plus_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
@SourceDebugExtension({"SMAP\nHawkeyeGetMbpWithBondedDevicesUseCaseImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HawkeyeGetMbpWithBondedDevicesUseCaseImpl.kt\ncom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/domain/usecase/HawkeyeGetMbpWithBondedDevicesUseCaseImpl\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,97:1\n230#2,2:98\n1863#2:100\n295#2,2:101\n1864#2:103\n*S KotlinDebug\n*F\n+ 1 HawkeyeGetMbpWithBondedDevicesUseCaseImpl.kt\ncom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/domain/usecase/HawkeyeGetMbpWithBondedDevicesUseCaseImpl\n*L\n46#1:98,2\n46#1:100\n53#1:101,2\n46#1:103\n*E\n"})
public final class HawkeyeGetMbpWithBondedDevicesUseCaseImpl implements HawkeyeGetMbpWithBondedDevicesUseCase {
    private final HawkeyeHeadless headless;

    /* JADX INFO: renamed from: com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.domain.usecase.HawkeyeGetMbpWithBondedDevicesUseCaseImpl$getMagicBandPlusList$1, reason: invalid class name */
    /* JADX INFO: compiled from: HawkeyeGetMbpWithBondedDevicesUseCaseImpl.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    @DebugMetadata(c = "com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.domain.usecase.HawkeyeGetMbpWithBondedDevicesUseCaseImpl", f = "HawkeyeGetMbpWithBondedDevicesUseCaseImpl.kt", i = {0, 0, 0, 0, 0}, l = {DelegateType.PORT_ARRIVAL_CARD}, m = "getMagicBandPlusList", n = {"this", "mbpListForGuest", "product", "externalNumber", "vidLast4Digits"}, s = {"L$0", "L$1", "L$3", "L$4", "L$5"})
    static final class AnonymousClass1 extends ContinuationImpl {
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

        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return HawkeyeGetMbpWithBondedDevicesUseCaseImpl.this.getMagicBandPlusList(null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.domain.usecase.HawkeyeGetMbpWithBondedDevicesUseCaseImpl$invoke$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: HawkeyeGetMbpWithBondedDevicesUseCaseImpl.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    @DebugMetadata(c = "com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.domain.usecase.HawkeyeGetMbpWithBondedDevicesUseCaseImpl", f = "HawkeyeGetMbpWithBondedDevicesUseCaseImpl.kt", i = {}, l = {DelegateType.MY_PLAN_DAY_ITEM}, m = "invoke", n = {}, s = {})
    static final class C05411 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        C05411(Continuation<? super C05411> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return HawkeyeGetMbpWithBondedDevicesUseCaseImpl.this.invoke(null, null, this);
        }
    }

    public HawkeyeGetMbpWithBondedDevicesUseCaseImpl(HawkeyeHeadless hawkeyeHeadless) {
        Intrinsics.checkNotNullParameter(hawkeyeHeadless, "headless");
        this.headless = hawkeyeHeadless;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.domain.media.mbp.usecase.HawkeyeGetMbpWithBondedDevicesUseCase
    public Object invoke(String str, ArrayList<Guests> arrayList, Continuation<? super Result<? extends List<HawkeyeMbpBaseInfoWithPhysicalDevice>>> continuation) {
        C05411 c05411;
        if (continuation instanceof C05411) {
            c05411 = (C05411) continuation;
            int i = c05411.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c05411.label = i - Integer.MIN_VALUE;
            } else {
                c05411 = new C05411(continuation);
            }
        } else {
            c05411 = new C05411(continuation);
        }
        Object magicBandPlusList = c05411.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c05411.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(magicBandPlusList);
            c05411.label = 1;
            magicBandPlusList = getMagicBandPlusList(str, arrayList, c05411);
            if (magicBandPlusList == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(magicBandPlusList);
        }
        return new Result.Success(magicBandPlusList);
    }

    private final String getFormattedBandId(String id) {
        int length = id.length();
        String str = "";
        for (int i = 0; i < length; i++) {
            str = str + id.charAt(i);
            if (i == 3 || i == 7) {
                str = str + "-";
            }
        }
        return str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:23:0x0089  */
    /* JADX WARN: Code duplicated, block: B:25:0x00b3 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:26:0x00b4  */
    /* JADX WARN: Code duplicated, block: B:29:0x00c8  */
    /* JADX WARN: Code duplicated, block: B:32:0x00d4  */
    /* JADX WARN: Code duplicated, block: B:39:0x00f1  */
    /* JADX WARN: Code duplicated, block: B:42:0x010c  */
    /* JADX WARN: Code duplicated, block: B:44:0x0112  */
    /* JADX WARN: Code duplicated, block: B:48:0x012c  */
    /* JADX WARN: Code duplicated, block: B:53:0x00e5 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:54:0x00ec A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:57:0x00ce A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:26:0x00b4 -> B:12:0x004a). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object getMagicBandPlusList(java.lang.String r24, java.util.ArrayList<com.go.disney.disneycruise.onboard.data.magicband.model.Guests> r25, kotlin.coroutines.Continuation<? super java.util.List<com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.domain.model.HawkeyeMbpBaseInfoWithPhysicalDevice>> r26) {
        /*
            Method dump skipped, instruction units count: 334
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.domain.usecase.HawkeyeGetMbpWithBondedDevicesUseCaseImpl.getMagicBandPlusList(java.lang.String, java.util.ArrayList, kotlin.coroutines.Continuation):java.lang.Object");
    }

    private final HawkeyeMediaType.HawkeyeMediaTypeStatus getBandActivationStatus(Products product) {
        if (StringsKt.equals$default(product.getProductState(), "ACTIVE", false, 2, (Object) null)) {
            return HawkeyeMediaType.HawkeyeMediaTypeStatus.ACTIVATED;
        }
        if (StringsKt.equals$default(product.getProductState(), "INACTIVE_ONBOARD", false, 2, (Object) null)) {
            return HawkeyeMediaType.HawkeyeMediaTypeStatus.NOT_ACTIVE_ONBOARD;
        }
        if (StringsKt.equals$default(product.getProductState(), "INACTIVE", false, 2, (Object) null)) {
            return HawkeyeMediaType.HawkeyeMediaTypeStatus.DEACTIVATED;
        }
        if (StringsKt.equals$default(product.getProductState(), "LOST_STOLEN", false, 2, (Object) null)) {
            return HawkeyeMediaType.HawkeyeMediaTypeStatus.LOST;
        }
        return HawkeyeMediaType.HawkeyeMediaTypeStatus.UNKNOWN;
    }
}
