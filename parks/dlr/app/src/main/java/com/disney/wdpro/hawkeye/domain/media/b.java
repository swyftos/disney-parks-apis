package com.disney.wdpro.hawkeye.domain.media;

import com.disney.wdpro.hawkeye.domain.guest.model.HawkeyeGuestProduct;
import com.disney.wdpro.ma.coroutines.MADispatchers;
import com.disney.wdpro.ma.support.core.result.Result;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.i;
import kotlinx.coroutines.p0;
import org.apache.tika.utils.StringUtils;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import os.c;

/* JADX INFO: loaded from: dlr-dex\classes3.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ<\u0010\u0012\u001a\u001e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00100\u000f0\u000ej\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00100\u000f`\u00112\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\fH\u0096B¢\u0006\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0014R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0015R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u0016¨\u0006\u0017"}, d2 = {"Lcom/disney/wdpro/hawkeye/domain/media/b;", "Lcom/disney/wdpro/hawkeye/domain/media/a;", "Lcom/disney/wdpro/hawkeye/domain/guest_products/repository/a;", "productRepository", "Lcom/disney/wdpro/ma/coroutines/MADispatchers;", "maDispatchers", "Los/c;", "reporter", "<init>", "(Lcom/disney/wdpro/hawkeye/domain/guest_products/repository/a;Lcom/disney/wdpro/ma/coroutines/MADispatchers;Los/c;)V", StringUtils.EMPTY, "guestId", "Lcom/disney/wdpro/hawkeye/domain/guest/model/HawkeyeGuestProduct$b;", "mediaCategory", "Lcom/disney/wdpro/ma/support/core/result/Result;", StringUtils.EMPTY, "Lcom/disney/wdpro/hawkeye/domain/guest/model/HawkeyeGuestProduct;", "Lcom/disney/wdpro/ma/support/core/result/MAResult;", "a", "(Ljava/lang/String;Lcom/disney/wdpro/hawkeye/domain/guest/model/HawkeyeGuestProduct$b;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/disney/wdpro/hawkeye/domain/guest_products/repository/a;", "Lcom/disney/wdpro/ma/coroutines/MADispatchers;", "Los/c;", "hawkeye-domain_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class b implements com.disney.wdpro.hawkeye.domain.media.a {

    @NotNull
    private final MADispatchers maDispatchers;

    @NotNull
    private final com.disney.wdpro.hawkeye.domain.guest_products.repository.a productRepository;

    @NotNull
    private final c reporter;

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u001e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00020\u0001j\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u0002`\u0004*\u00020\u0000H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"Lkotlinx/coroutines/p0;", "Lcom/disney/wdpro/ma/support/core/result/Result;", StringUtils.EMPTY, "Lcom/disney/wdpro/hawkeye/domain/guest/model/HawkeyeGuestProduct;", "Lcom/disney/wdpro/ma/support/core/result/MAResult;", "<anonymous>", "(Lkotlinx/coroutines/p0;)Lcom/disney/wdpro/ma/support/core/result/Result;"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.hawkeye.domain.media.HawkeyeGetProductsUseCaseImpl$invoke$2", f = "HawkeyeGetProductsUseCaseImpl.kt", i = {0}, l = {27}, m = "invokeSuspend", n = {"mediaCategoryName"}, s = {"L$0"}, v = 1)
    @SourceDebugExtension({"SMAP\nHawkeyeGetProductsUseCaseImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HawkeyeGetProductsUseCaseImpl.kt\ncom/disney/wdpro/hawkeye/domain/media/HawkeyeGetProductsUseCaseImpl$invoke$2\n+ 2 Result.kt\ncom/disney/wdpro/ma/support/core/result/ResultKt\n*L\n1#1,34:1\n62#2,2:35\n71#2,2:37\n*S KotlinDebug\n*F\n+ 1 HawkeyeGetProductsUseCaseImpl.kt\ncom/disney/wdpro/hawkeye/domain/media/HawkeyeGetProductsUseCaseImpl$invoke$2\n*L\n30#1:35,2\n31#1:37,2\n*E\n"})
    static final class a extends SuspendLambda implements Function2<p0, Continuation<? super Result<? extends List<? extends HawkeyeGuestProduct>>>, Object> {
        final /* synthetic */ String $guestId;
        final /* synthetic */ HawkeyeGuestProduct.b $mediaCategory;
        Object L$0;
        int label;
        final /* synthetic */ b this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(HawkeyeGuestProduct.b bVar, b bVar2, String str, Continuation<? super a> continuation) {
            super(2, continuation);
            this.$mediaCategory = bVar;
            this.this$0 = bVar2;
            this.$guestId = str;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.$mediaCategory, this.this$0, this.$guestId, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            String str;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                String strName = this.$mediaCategory.name();
                this.this$0.reporter.i(this.$guestId, strName);
                com.disney.wdpro.hawkeye.domain.guest_products.repository.a aVar = this.this$0.productRepository;
                String str2 = this.$guestId;
                HawkeyeGuestProduct.b bVar = this.$mediaCategory;
                this.L$0 = strName;
                this.label = 1;
                Object objA = aVar.a(str2, bVar, this);
                if (objA == coroutine_suspended) {
                    return coroutine_suspended;
                }
                str = strName;
                obj = objA;
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                str = (String) this.L$0;
                ResultKt.throwOnFailure(obj);
            }
            Result.Success success = (Result) obj;
            b bVar2 = this.this$0;
            String str3 = this.$guestId;
            if (success instanceof Result.Success) {
                bVar2.reporter.d(str3, str);
            }
            b bVar3 = this.this$0;
            String str4 = this.$guestId;
            if (success instanceof Result.Failure) {
                Exception exception = ((Result.Failure) success).getException();
                c cVar = bVar3.reporter;
                String message = exception.getMessage();
                if (message == null) {
                    message = StringUtils.EMPTY;
                }
                cVar.g(str4, str, message);
            }
            return success;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Result<? extends List<HawkeyeGuestProduct>>> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    public b(@NotNull com.disney.wdpro.hawkeye.domain.guest_products.repository.a aVar, @NotNull MADispatchers mADispatchers, @NotNull c cVar) {
        Intrinsics.checkNotNullParameter(aVar, "productRepository");
        Intrinsics.checkNotNullParameter(mADispatchers, "maDispatchers");
        Intrinsics.checkNotNullParameter(cVar, "reporter");
        this.productRepository = aVar;
        this.maDispatchers = mADispatchers;
        this.reporter = cVar;
    }

    @Override // com.disney.wdpro.hawkeye.domain.media.a
    @Nullable
    public Object a(@NotNull String str, @NotNull HawkeyeGuestProduct.b bVar, @NotNull Continuation<? super Result<? extends List<HawkeyeGuestProduct>>> continuation) {
        return i.g(this.maDispatchers.getIoDispatcher(), new a(bVar, this, str, null), continuation);
    }
}
