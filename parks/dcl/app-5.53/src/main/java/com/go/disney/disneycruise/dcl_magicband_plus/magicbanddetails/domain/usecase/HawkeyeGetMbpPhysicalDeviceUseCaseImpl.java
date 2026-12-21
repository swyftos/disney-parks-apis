package com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.domain.usecase;

import com.disney.wdpro.hawkeye.headless.api.HawkeyeHeadless;
import com.disney.wdpro.hawkeye.headless.api.model.HawkeyeDevice;
import com.disney.wdpro.hawkeye.headless.result.HawkeyeResult;
import com.disney.wdpro.ma.support.core.result.Result;
import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.domain.model.HawkeyeMediaType;
import com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.domain.model.management_settings.HawkeyeMbpPhysicalDevice;
import com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.domain.result.ResultExtKt;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: HawkeyeGetMbpWithBondedDevicesUseCase.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J&\u0010\u0006\u001a\u0012\u0012\u0004\u0012\u00020\b0\u0007j\b\u0012\u0004\u0012\u00020\b`\t2\u0006\u0010\n\u001a\u00020\u000bH\u0096B¢\u0006\u0002\u0010\fR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\r"}, d2 = {"Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/domain/usecase/HawkeyeGetMbpPhysicalDeviceUseCaseImpl;", "Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/domain/usecase/HawkeyeGetMbpPhysicalDeviceUseCase;", "headlessApi", "Lcom/disney/wdpro/hawkeye/headless/api/HawkeyeHeadless;", "<init>", "(Lcom/disney/wdpro/hawkeye/headless/api/HawkeyeHeadless;)V", "invoke", "Lcom/disney/wdpro/ma/support/core/result/Result;", "Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/domain/model/management_settings/HawkeyeMbpPhysicalDevice;", "Lcom/disney/wdpro/ma/support/core/result/MAResult;", "magicBandPlus", "Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/domain/model/HawkeyeMediaType$HawkeyeMagicBandPlus;", "(Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/domain/model/HawkeyeMediaType$HawkeyeMagicBandPlus;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "dcl-magicband-plus_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
@SourceDebugExtension({"SMAP\nHawkeyeGetMbpWithBondedDevicesUseCase.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HawkeyeGetMbpWithBondedDevicesUseCase.kt\ncom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/domain/usecase/HawkeyeGetMbpPhysicalDeviceUseCaseImpl\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,39:1\n295#2,2:40\n*S KotlinDebug\n*F\n+ 1 HawkeyeGetMbpWithBondedDevicesUseCase.kt\ncom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/domain/usecase/HawkeyeGetMbpPhysicalDeviceUseCaseImpl\n*L\n24#1:40,2\n*E\n"})
public final class HawkeyeGetMbpPhysicalDeviceUseCaseImpl implements HawkeyeGetMbpPhysicalDeviceUseCase {
    private final HawkeyeHeadless headlessApi;

    /* JADX INFO: renamed from: com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.domain.usecase.HawkeyeGetMbpPhysicalDeviceUseCaseImpl$invoke$1, reason: invalid class name */
    /* JADX INFO: compiled from: HawkeyeGetMbpWithBondedDevicesUseCase.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    @DebugMetadata(c = "com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.domain.usecase.HawkeyeGetMbpPhysicalDeviceUseCaseImpl", f = "HawkeyeGetMbpWithBondedDevicesUseCase.kt", i = {0}, l = {21}, m = "invoke", n = {"magicBandPlus"}, s = {"L$0"})
    static final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return HawkeyeGetMbpPhysicalDeviceUseCaseImpl.this.invoke(null, this);
        }
    }

    public HawkeyeGetMbpPhysicalDeviceUseCaseImpl(HawkeyeHeadless hawkeyeHeadless) {
        Intrinsics.checkNotNullParameter(hawkeyeHeadless, "headlessApi");
        this.headlessApi = hawkeyeHeadless;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.domain.usecase.HawkeyeGetMbpPhysicalDeviceUseCase
    public Object invoke(HawkeyeMediaType.HawkeyeMagicBandPlus hawkeyeMagicBandPlus, Continuation<? super Result<HawkeyeMbpPhysicalDevice>> continuation) throws NoWhenBranchMatchedException {
        AnonymousClass1 anonymousClass1;
        Object obj;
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
        Object previouslyBondedDevices = anonymousClass1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = anonymousClass1.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(previouslyBondedDevices);
            HawkeyeHeadless hawkeyeHeadless = this.headlessApi;
            anonymousClass1.L$0 = hawkeyeMagicBandPlus;
            anonymousClass1.label = 1;
            previouslyBondedDevices = hawkeyeHeadless.getPreviouslyBondedDevices(anonymousClass1);
            if (previouslyBondedDevices == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            hawkeyeMagicBandPlus = (HawkeyeMediaType.HawkeyeMagicBandPlus) anonymousClass1.L$0;
            ResultKt.throwOnFailure(previouslyBondedDevices);
        }
        Result.Success mAResult = ResultExtKt.toMAResult((HawkeyeResult) previouslyBondedDevices);
        if (!(mAResult instanceof Result.Success)) {
            if (mAResult instanceof Result.Failure) {
                return mAResult;
            }
            throw new NoWhenBranchMatchedException();
        }
        Iterator it = ((Iterable) mAResult.getData()).iterator();
        while (true) {
            obj = null;
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            String deviceName = ((HawkeyeDevice) next).getHardwareInfo().getDeviceName();
            if (Intrinsics.areEqual(deviceName != null ? StringsKt.takeLast(deviceName, 4) : null, StringsKt.takeLast(hawkeyeMagicBandPlus.getId(), 4))) {
                obj = next;
                break;
            }
        }
        HawkeyeDevice hawkeyeDevice = (HawkeyeDevice) obj;
        if (hawkeyeDevice != null) {
            return new Result.Success(new HawkeyeMbpPhysicalDevice(hawkeyeMagicBandPlus, hawkeyeDevice));
        }
        return new Result.Failure(new Exception(""));
    }
}
