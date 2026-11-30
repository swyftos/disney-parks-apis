package com.disney.wdpro.hawkeye.domain.media.mbp.dlr.usecase;

import com.disney.wdpro.analytics.o;
import com.disney.wdpro.hawkeye.domain.HawkeyeMbpBaseInfoWithPhysicalDevice;
import com.disney.wdpro.hawkeye.domain.products.model.HawkeyeProduct;
import com.disney.wdpro.ma.coroutines.MADispatchers;
import com.disney.wdpro.ma.support.core.result.Result;
import java.util.ArrayList;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import kotlinx.coroutines.i;
import kotlinx.coroutines.p0;
import mt.HawkeyeDevice;
import org.apache.tika.utils.StringUtils;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes3.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B!\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ3\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\n2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\u000e\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\nH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0012\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u0014\u0010\u0015J:\u0010\u0018\u001a\u001e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000f0\n0\u0016j\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000f0\n`\u00172\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\nH\u0086B¢\u0006\u0004\b\u0018\u0010\u0019R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u001aR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u001bR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u001c¨\u0006\u001d"}, d2 = {"Lcom/disney/wdpro/hawkeye/domain/media/mbp/dlr/usecase/a;", StringUtils.EMPTY, "Lcom/disney/wdpro/hawkeye/headless/api/c;", "headlessApi", "Lcom/disney/wdpro/ma/coroutines/MADispatchers;", "dispatchers", "Lcom/disney/wdpro/analytics/o;", "crashHelper", "<init>", "(Lcom/disney/wdpro/hawkeye/headless/api/c;Lcom/disney/wdpro/ma/coroutines/MADispatchers;Lcom/disney/wdpro/analytics/o;)V", StringUtils.EMPTY, "Lcom/disney/wdpro/hawkeye/domain/products/model/HawkeyeProduct;", "mbpList", "Lmt/b;", "bluetoothDevices", "Lcom/disney/wdpro/hawkeye/domain/HawkeyeMbpBaseInfoWithPhysicalDevice;", "f", "(Ljava/util/List;Ljava/util/List;)Ljava/util/List;", "mbpProduct", "Lbs/c;", "d", "(Lcom/disney/wdpro/hawkeye/domain/products/model/HawkeyeProduct;)Lbs/c;", "Lcom/disney/wdpro/ma/support/core/result/Result;", "Lcom/disney/wdpro/ma/support/core/result/MAResult;", "e", "(Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/disney/wdpro/hawkeye/headless/api/c;", "Lcom/disney/wdpro/ma/coroutines/MADispatchers;", "Lcom/disney/wdpro/analytics/o;", "hawkeye-domain_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nHawkeyeGetMbpPhysicalDevicesUseCase.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HawkeyeGetMbpPhysicalDevicesUseCase.kt\ncom/disney/wdpro/hawkeye/domain/media/mbp/dlr/usecase/HawkeyeGetMbpPhysicalDevicesUseCase\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,82:1\n1563#2:83\n1634#2,2:84\n295#2,2:86\n1636#2:88\n*S KotlinDebug\n*F\n+ 1 HawkeyeGetMbpPhysicalDevicesUseCase.kt\ncom/disney/wdpro/hawkeye/domain/media/mbp/dlr/usecase/HawkeyeGetMbpPhysicalDevicesUseCase\n*L\n51#1:83\n51#1:84,2\n52#1:86,2\n51#1:88\n*E\n"})
public final class a {

    @NotNull
    private final o crashHelper;

    @NotNull
    private final MADispatchers dispatchers;

    @NotNull
    private final com.disney.wdpro.hawkeye.headless.api.c headlessApi;

    /* JADX INFO: renamed from: com.disney.wdpro.hawkeye.domain.media.mbp.dlr.usecase.a$a, reason: collision with other inner class name */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class C0024a {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[HawkeyeProduct.HawkeyeProductStatus.values().length];
            try {
                iArr[HawkeyeProduct.HawkeyeProductStatus.ACTIVE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[HawkeyeProduct.HawkeyeProductStatus.INACTIVE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[HawkeyeProduct.HawkeyeProductStatus.LOST_OR_STOLEN.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lkotlinx/coroutines/p0;", "Lcom/disney/wdpro/ma/support/core/result/Result;", StringUtils.EMPTY, "Lcom/disney/wdpro/hawkeye/domain/HawkeyeMbpBaseInfoWithPhysicalDevice;", "<anonymous>", "(Lkotlinx/coroutines/p0;)Lcom/disney/wdpro/ma/support/core/result/Result;"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.hawkeye.domain.media.mbp.dlr.usecase.HawkeyeGetMbpPhysicalDevicesUseCase$invoke$2", f = "HawkeyeGetMbpPhysicalDevicesUseCase.kt", i = {}, l = {33}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    @SourceDebugExtension({"SMAP\nHawkeyeGetMbpPhysicalDevicesUseCase.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HawkeyeGetMbpPhysicalDevicesUseCase.kt\ncom/disney/wdpro/hawkeye/domain/media/mbp/dlr/usecase/HawkeyeGetMbpPhysicalDevicesUseCase$invoke$2\n+ 2 Result.kt\ncom/disney/wdpro/ma/support/core/result/ResultKt\n*L\n1#1,82:1\n80#2,2:83\n*S KotlinDebug\n*F\n+ 1 HawkeyeGetMbpPhysicalDevicesUseCase.kt\ncom/disney/wdpro/hawkeye/domain/media/mbp/dlr/usecase/HawkeyeGetMbpPhysicalDevicesUseCase$invoke$2\n*L\n35#1:83,2\n*E\n"})
    static final class b extends SuspendLambda implements Function2<p0, Continuation<? super Result<? extends List<? extends HawkeyeMbpBaseInfoWithPhysicalDevice>>>, Object> {
        final /* synthetic */ List<HawkeyeProduct> $mbpList;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(List<HawkeyeProduct> list, Continuation<? super b> continuation) {
            super(2, continuation);
            this.$mbpList = list;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return a.this.new b(this.$mbpList, continuation);
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
        public final Object invokeSuspend(Object obj) throws NoWhenBranchMatchedException {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            try {
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    com.disney.wdpro.hawkeye.headless.api.c cVar = a.this.headlessApi;
                    this.label = 1;
                    obj = cVar.m(this);
                    if (obj == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                Result.Failure failureA = ps.a.a((wt.a) obj);
                a aVar = a.this;
                if (failureA instanceof Result.Failure) {
                    aVar.crashHelper.recordHandledException(failureA.getException());
                }
                return new Result.Success(a.this.f(this.$mbpList, (List) com.disney.wdpro.ma.support.core.result.ResultKt.getData(failureA)));
            } catch (Exception e) {
                return new Result.Failure(e);
            }
        }

        public final Object invoke(p0 p0Var, Continuation<? super Result<? extends List<HawkeyeMbpBaseInfoWithPhysicalDevice>>> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Inject
    public a(@NotNull com.disney.wdpro.hawkeye.headless.api.c cVar, @NotNull MADispatchers mADispatchers, @NotNull o oVar) {
        Intrinsics.checkNotNullParameter(cVar, "headlessApi");
        Intrinsics.checkNotNullParameter(mADispatchers, "dispatchers");
        Intrinsics.checkNotNullParameter(oVar, "crashHelper");
        this.headlessApi = cVar;
        this.dispatchers = mADispatchers;
        this.crashHelper = oVar;
    }

    private final bs.c d(HawkeyeProduct mbpProduct) {
        int i = C0024a.$EnumSwitchMapping$0[mbpProduct.getStatus().ordinal()];
        if (i == 1) {
            return bs.c.ACTIVATED;
        }
        if (i != 2) {
            return i != 3 ? bs.c.UNKNOWN : bs.c.LOST_STOLEN;
        }
        return bs.c.DEACTIVATED;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final List<HawkeyeMbpBaseInfoWithPhysicalDevice> f(List<HawkeyeProduct> mbpList, List<HawkeyeDevice> bluetoothDevices) {
        List<HawkeyeProduct> list = mbpList;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        for (HawkeyeProduct hawkeyeProduct : list) {
            HawkeyeDevice hawkeyeDevice = null;
            Object obj = null;
            if (bluetoothDevices != null) {
                for (Object obj2 : bluetoothDevices) {
                    String deviceName = ((HawkeyeDevice) obj2).getHardwareInfo().getDeviceName();
                    boolean zContains$default = false;
                    if (deviceName != null && deviceName.length() != 0) {
                        zContains$default = StringsKt.contains$default(hawkeyeProduct.getVid().getValue(), StringsKt.takeLast(deviceName, 4), false, 2, (Object) null);
                    }
                    if (zContains$default) {
                        obj = obj2;
                        break;
                    }
                }
                hawkeyeDevice = (HawkeyeDevice) obj;
            }
            arrayList.add(new HawkeyeMbpBaseInfoWithPhysicalDevice(new HawkeyeMbpBaseInfoWithPhysicalDevice.HawkeyeMagicBandPlusBaseInfo(hawkeyeProduct.getVid().getValue(), hawkeyeProduct.getVid().getDisplay(), hawkeyeProduct.getMagicBandPlusAsset().getMbpAsset(), hawkeyeProduct.getMagicBandPlusAsset().getDescription(), d(hawkeyeProduct)), hawkeyeDevice));
        }
        return arrayList;
    }

    @Nullable
    public final Object e(@NotNull List<HawkeyeProduct> list, @NotNull Continuation<? super Result<? extends List<HawkeyeMbpBaseInfoWithPhysicalDevice>>> continuation) {
        return i.g(this.dispatchers.getDefaultDispatcher(), new b(list, null), continuation);
    }
}
