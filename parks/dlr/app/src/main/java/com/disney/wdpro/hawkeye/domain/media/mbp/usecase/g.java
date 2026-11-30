package com.disney.wdpro.hawkeye.domain.media.mbp.usecase;

import com.disney.wdpro.hawkeye.domain.HawkeyeMbpBaseInfoWithPhysicalDevice;
import com.disney.wdpro.hawkeye.domain.guest.model.HawkeyeGuestProduct;
import com.disney.wdpro.ma.coroutines.MADispatchers;
import com.disney.wdpro.ma.support.core.extensions.MACoreCollectionExtensions;
import com.disney.wdpro.ma.support.core.result.Result;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import kotlinx.coroutines.p0;
import mt.HawkeyeDevice;
import org.apache.tika.utils.StringUtils;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes3.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\t\u0018\u0000 \u001e2\u00020\u00012\u00020\u0002:\u0001\u001fB\u001f\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ:\u0010\u0011\u001a\u001e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000f0\u000b0\u000ej\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000f0\u000b`\u00102\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000bH\u0082@¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0013\u001a\u00020\fH\u0002¢\u0006\u0004\b\u0015\u0010\u0016J4\u0010\u0019\u001a\u001e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000f0\u000b0\u000ej\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000f0\u000b`\u00102\u0006\u0010\u0018\u001a\u00020\u0017H\u0096B¢\u0006\u0004\b\u0019\u0010\u001aR\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\u001bR\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u001cR\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\u001d¨\u0006 "}, d2 = {"Lcom/disney/wdpro/hawkeye/domain/media/mbp/usecase/g;", "Lcom/disney/wdpro/hawkeye/domain/media/mbp/usecase/f;", "Lcom/disney/wdpro/ma/support/core/extensions/MACoreCollectionExtensions;", "Lcom/disney/wdpro/hawkeye/domain/media/a;", "getProducts", "Lcom/disney/wdpro/hawkeye/headless/api/c;", "headlessApi", "Lcom/disney/wdpro/ma/coroutines/MADispatchers;", "dispatchers", "<init>", "(Lcom/disney/wdpro/hawkeye/domain/media/a;Lcom/disney/wdpro/hawkeye/headless/api/c;Lcom/disney/wdpro/ma/coroutines/MADispatchers;)V", StringUtils.EMPTY, "Lcom/disney/wdpro/hawkeye/domain/guest/model/HawkeyeGuestProduct;", "products", "Lcom/disney/wdpro/ma/support/core/result/Result;", "Lcom/disney/wdpro/hawkeye/domain/HawkeyeMbpBaseInfoWithPhysicalDevice;", "Lcom/disney/wdpro/ma/support/core/result/MAResult;", "d", "(Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "product", "Lcom/disney/wdpro/hawkeye/domain/HawkeyeMbpBaseInfoWithPhysicalDevice$HawkeyeMagicBandPlusBaseInfo;", "c", "(Lcom/disney/wdpro/hawkeye/domain/guest/model/HawkeyeGuestProduct;)Lcom/disney/wdpro/hawkeye/domain/HawkeyeMbpBaseInfoWithPhysicalDevice$HawkeyeMagicBandPlusBaseInfo;", StringUtils.EMPTY, "guestId", "invoke", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/disney/wdpro/hawkeye/domain/media/a;", "Lcom/disney/wdpro/hawkeye/headless/api/c;", "Lcom/disney/wdpro/ma/coroutines/MADispatchers;", "Companion", "a", "hawkeye-domain_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class g implements f, MACoreCollectionExtensions {
    public static final int LAST_VID_4_DIGITS = 4;

    @NotNull
    private final MADispatchers dispatchers;

    @NotNull
    private final com.disney.wdpro.hawkeye.domain.media.a getProducts;

    @NotNull
    private final com.disney.wdpro.hawkeye.headless.api.c headlessApi;

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u001e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00020\u0001j\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u0002`\u0004*\u00020\u0000H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"Lkotlinx/coroutines/p0;", "Lcom/disney/wdpro/ma/support/core/result/Result$Success;", StringUtils.EMPTY, "Lcom/disney/wdpro/hawkeye/domain/HawkeyeMbpBaseInfoWithPhysicalDevice;", "Lcom/disney/wdpro/ma/support/core/result/MASuccess;", "<anonymous>", "(Lkotlinx/coroutines/p0;)Lcom/disney/wdpro/ma/support/core/result/Result$Success;"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.hawkeye.domain.media.mbp.usecase.HawkeyeGetMbpWithBondedDevicesUseCaseImpl$getMbpWithPhysicalDevices$2", f = "HawkeyeGetMbpWithBondedDevicesUseCase.kt", i = {}, l = {46}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    @SourceDebugExtension({"SMAP\nHawkeyeGetMbpWithBondedDevicesUseCase.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HawkeyeGetMbpWithBondedDevicesUseCase.kt\ncom/disney/wdpro/hawkeye/domain/media/mbp/usecase/HawkeyeGetMbpWithBondedDevicesUseCaseImpl$getMbpWithPhysicalDevices$2\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,117:1\n1563#2:118\n1634#2,2:119\n295#2,2:121\n1636#2:123\n1563#2:124\n1634#2,3:125\n*S KotlinDebug\n*F\n+ 1 HawkeyeGetMbpWithBondedDevicesUseCase.kt\ncom/disney/wdpro/hawkeye/domain/media/mbp/usecase/HawkeyeGetMbpWithBondedDevicesUseCaseImpl$getMbpWithPhysicalDevices$2\n*L\n49#1:118\n49#1:119,2\n52#1:121,2\n49#1:123\n64#1:124\n64#1:125,3\n*E\n"})
    static final class b extends SuspendLambda implements Function2<p0, Continuation<? super Result.Success<? extends List<? extends HawkeyeMbpBaseInfoWithPhysicalDevice>>>, Object> {
        final /* synthetic */ List<HawkeyeGuestProduct> $products;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(List<HawkeyeGuestProduct> list, Continuation<? super b> continuation) {
            super(2, continuation);
            this.$products = list;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return g.this.new b(this.$products, continuation);
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
        public final Object invokeSuspend(Object obj) throws NoWhenBranchMatchedException {
            Object next;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                com.disney.wdpro.hawkeye.headless.api.c cVar = g.this.headlessApi;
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
            Result.Success successA = ps.a.a((wt.a) obj);
            if (!(successA instanceof Result.Success)) {
                if (!(successA instanceof Result.Failure)) {
                    throw new NoWhenBranchMatchedException();
                }
                Objects.toString(((Result.Failure) successA).getException());
                List<HawkeyeGuestProduct> list = this.$products;
                g gVar = g.this;
                ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
                Iterator<T> it = list.iterator();
                while (it.hasNext()) {
                    arrayList.add(new HawkeyeMbpBaseInfoWithPhysicalDevice(gVar.c((HawkeyeGuestProduct) it.next()), null));
                }
                return new Result.Success(arrayList);
            }
            Result.Success success = successA;
            Objects.toString(success.getData());
            List<HawkeyeGuestProduct> list2 = this.$products;
            g gVar2 = g.this;
            ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
            for (HawkeyeGuestProduct hawkeyeGuestProduct : list2) {
                String strTakeLast = StringsKt.takeLast(hawkeyeGuestProduct.getId(), 4);
                Iterator it2 = ((Iterable) success.getData()).iterator();
                while (true) {
                    if (!it2.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it2.next();
                    String deviceName = ((HawkeyeDevice) next).getHardwareInfo().getDeviceName();
                    if (deviceName != null && StringsKt.contains(deviceName, strTakeLast, true)) {
                        break;
                    }
                }
                arrayList2.add(new HawkeyeMbpBaseInfoWithPhysicalDevice(gVar2.c(hawkeyeGuestProduct), (HawkeyeDevice) next));
            }
            return new Result.Success(arrayList2);
        }

        public final Object invoke(p0 p0Var, Continuation<? super Result.Success<? extends List<HawkeyeMbpBaseInfoWithPhysicalDevice>>> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.hawkeye.domain.media.mbp.usecase.HawkeyeGetMbpWithBondedDevicesUseCaseImpl", f = "HawkeyeGetMbpWithBondedDevicesUseCase.kt", i = {0, 1, 1}, l = {34, 36}, m = "invoke", n = {"guestId", "guestId", "productsResult"}, s = {"L$0", "L$0", "L$1"}, v = 1)
    static final class c extends ContinuationImpl {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        c(Continuation<? super c> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return g.this.invoke(null, this);
        }
    }

    public g(@NotNull com.disney.wdpro.hawkeye.domain.media.a aVar, @NotNull com.disney.wdpro.hawkeye.headless.api.c cVar, @NotNull MADispatchers mADispatchers) {
        Intrinsics.checkNotNullParameter(aVar, "getProducts");
        Intrinsics.checkNotNullParameter(cVar, "headlessApi");
        Intrinsics.checkNotNullParameter(mADispatchers, "dispatchers");
        this.getProducts = aVar;
        this.headlessApi = cVar;
        this.dispatchers = mADispatchers;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final HawkeyeMbpBaseInfoWithPhysicalDevice.HawkeyeMagicBandPlusBaseInfo c(HawkeyeGuestProduct product) {
        return new HawkeyeMbpBaseInfoWithPhysicalDevice.HawkeyeMagicBandPlusBaseInfo(product.getId(), product.getDisplayId(), product.getImage(), product.getName(), product.getStatus());
    }

    private final Object d(List<HawkeyeGuestProduct> list, Continuation<? super Result<? extends List<HawkeyeMbpBaseInfoWithPhysicalDevice>>> continuation) {
        return kotlinx.coroutines.i.g(this.dispatchers.getDefaultDispatcher(), new b(list, null), continuation);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // com.disney.wdpro.hawkeye.domain.media.mbp.usecase.f
    @Nullable
    public Object invoke(@NotNull String str, @NotNull Continuation<? super Result<? extends List<HawkeyeMbpBaseInfoWithPhysicalDevice>>> continuation) throws NoWhenBranchMatchedException {
        c cVar;
        if (continuation instanceof c) {
            cVar = (c) continuation;
            int i = cVar.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                cVar.label = i - Integer.MIN_VALUE;
            } else {
                cVar = new c(continuation);
            }
        } else {
            cVar = new c(continuation);
        }
        Object objA = cVar.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = cVar.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objA);
            com.disney.wdpro.hawkeye.domain.media.a aVar = this.getProducts;
            HawkeyeGuestProduct.b bVar = HawkeyeGuestProduct.b.MAGIC_BAND_PLUS;
            cVar.L$0 = SpillingKt.nullOutSpilledVariable(str);
            cVar.label = 1;
            objA = aVar.a(str, bVar, cVar);
            if (objA != coroutine_suspended) {
            }
        }
        if (i2 != 1) {
            if (i2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objA);
            return objA;
        }
        str = (String) cVar.L$0;
        ResultKt.throwOnFailure(objA);
        Result.Success success = (Result) objA;
        if (!(success instanceof Result.Success)) {
            if (success instanceof Result.Failure) {
                return new Result.Failure(new j());
            }
            throw new NoWhenBranchMatchedException();
        }
        List<HawkeyeGuestProduct> list = (List) success.getData();
        cVar.L$0 = SpillingKt.nullOutSpilledVariable(str);
        cVar.L$1 = SpillingKt.nullOutSpilledVariable(success);
        cVar.label = 2;
        Object objD = d(list, cVar);
        return objD == coroutine_suspended ? coroutine_suspended : objD;
    }
}
