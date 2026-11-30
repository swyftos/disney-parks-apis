package com.disney.wdpro.eservices_ui.olci.data.datasource.remote.content;

import com.disney.wdpro.eservices_ui.olci.data.dto.content.CheckInStaticContent;
import com.disney.wdpro.eservices_ui.olci.data.dto.content.CheckInStaticContentRes;
import com.disney.wdpro.eservices_ui.olci.data.dto.content.CheckInStaticContentResKt;
import com.disney.wdpro.eservices_ui.olci.data.repository.CheckInRepositoryImpl;
import com.disney.wdpro.eservices_ui.olci.data.service.CheckInStaticContentApiClient;
import com.disney.wdpro.eservices_ui.olci.ui.adapters.required.RequiredArrivalAdapter;
import com.disney.wdpro.httpclient.i0;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlinx.coroutines.w0;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001H\n"}, d2 = {"<anonymous>", "Lkotlin/Result;", "Lcom/disney/wdpro/eservices_ui/olci/data/dto/content/CheckInStaticContent;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.disney.wdpro.eservices_ui.olci.data.datasource.remote.content.StaticContentRemoteDataSourceImpl$fetchCheckInStaticContent$2", f = "StaticContentRemoteDataSourceImpl.kt", i = {0, 0, 1, 1}, l = {RequiredArrivalAdapter.END_TIME, RequiredArrivalAdapter.END_TIME}, m = "invokeSuspend", n = {"$this$invokeSuspend_u24lambda_u240", "$i$a$-runCatching-StaticContentRemoteDataSourceImpl$fetchCheckInStaticContent$2$1", "$this$invokeSuspend_u24lambda_u240", "$i$a$-runCatching-StaticContentRemoteDataSourceImpl$fetchCheckInStaticContent$2$1"}, s = {"L$0", "I$0", "L$0", "I$0"}, v = 1)
final class StaticContentRemoteDataSourceImpl$fetchCheckInStaticContent$2 extends SuspendLambda implements Function1<Continuation<? super Result<? extends CheckInStaticContent>>, Object> {
    final /* synthetic */ String $facilityId;
    int I$0;
    Object L$0;
    int label;
    final /* synthetic */ StaticContentRemoteDataSourceImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    StaticContentRemoteDataSourceImpl$fetchCheckInStaticContent$2(String str, StaticContentRemoteDataSourceImpl staticContentRemoteDataSourceImpl, Continuation<? super StaticContentRemoteDataSourceImpl$fetchCheckInStaticContent$2> continuation) {
        super(1, continuation);
        this.$facilityId = str;
        this.this$0 = staticContentRemoteDataSourceImpl;
    }

    public final Continuation<Unit> create(Continuation<?> continuation) {
        return new StaticContentRemoteDataSourceImpl$fetchCheckInStaticContent$2(this.$facilityId, this.this$0, continuation);
    }

    /* JADX WARN: Code restructure failed: missing block: B:23:0x006f, code lost:
    
        if (r8 == r1) goto L24;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        Object obj2;
        StaticContentRemoteDataSourceImpl staticContentRemoteDataSourceImpl;
        int i;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = this.label;
        try {
            if (i2 != 0) {
                if (i2 == 1) {
                    i = this.I$0;
                    staticContentRemoteDataSourceImpl = (StaticContentRemoteDataSourceImpl) this.L$0;
                    ResultKt.throwOnFailure(obj);
                } else {
                    if (i2 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                CheckInStaticContentRes checkInStaticContentRes = (CheckInStaticContentRes) obj;
                CheckInStaticContent checkInStaticContentMapToCheckInStaticContent = CheckInStaticContentResKt.mapToCheckInStaticContent(checkInStaticContentRes);
                if (checkInStaticContentMapToCheckInStaticContent.isNotSuccessfullyMapped()) {
                    throw new i0(CheckInRepositoryImpl.CODE_UNCLAIMED_GUESTS, "Mapping error", new IllegalArgumentException("Mapping error"));
                }
                checkInStaticContentMapToCheckInStaticContent.setArrivalTimeRange(CheckInStaticContentResKt.extractArrivalTimeRange(checkInStaticContentRes));
                obj2 = Result.constructor-impl(checkInStaticContentMapToCheckInStaticContent);
                return Result.box-impl(obj2);
            }
            ResultKt.throwOnFailure(obj);
            String str = this.$facilityId;
            if (str != null) {
                StaticContentRemoteDataSourceImpl staticContentRemoteDataSourceImpl2 = this.this$0;
                Result.Companion companion = Result.Companion;
                CheckInStaticContentApiClient checkInStaticContentApiClient = staticContentRemoteDataSourceImpl2.checkInStaticContentApiClient;
                this.L$0 = SpillingKt.nullOutSpilledVariable(staticContentRemoteDataSourceImpl2);
                this.I$0 = 0;
                this.label = 1;
                obj = checkInStaticContentApiClient.fetchCheckInStaticContent(str, this);
                if (obj != coroutine_suspended) {
                    staticContentRemoteDataSourceImpl = staticContentRemoteDataSourceImpl2;
                    i = 0;
                }
                return coroutine_suspended;
            }
            Result.Companion companion2 = Result.Companion;
            obj2 = Result.constructor-impl(ResultKt.createFailure(new IllegalArgumentException("FacilityId cannot be null or empty")));
            return Result.box-impl(obj2);
            this.L$0 = SpillingKt.nullOutSpilledVariable(staticContentRemoteDataSourceImpl);
            this.I$0 = i;
            this.label = 2;
            obj = ((w0) obj).await(this);
        } catch (Throwable th) {
            Result.Companion companion3 = Result.Companion;
            obj2 = Result.constructor-impl(ResultKt.createFailure(th));
        }
    }

    public final Object invoke(Continuation<? super Result<? extends CheckInStaticContent>> continuation) {
        return create(continuation).invokeSuspend(Unit.INSTANCE);
    }
}
