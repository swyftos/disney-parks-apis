package com.disney.wdpro.eservices_ui.olci.data.datasource.remote.profile;

import com.disney.wdpro.service.model.Profile;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001H\n"}, d2 = {"<anonymous>", "Lkotlin/Result;", "Lcom/disney/wdpro/service/model/Profile;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.disney.wdpro.eservices_ui.olci.data.datasource.remote.profile.ProfileRemoteDataSourceImpl$fetchProfile$2", f = "ProfileRemoteDataSourceImpl.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
@SourceDebugExtension({"SMAP\nProfileRemoteDataSourceImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ProfileRemoteDataSourceImpl.kt\ncom/disney/wdpro/eservices_ui/olci/data/datasource/remote/profile/ProfileRemoteDataSourceImpl$fetchProfile$2\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,18:1\n1#2:19\n*E\n"})
final class ProfileRemoteDataSourceImpl$fetchProfile$2 extends SuspendLambda implements Function1<Continuation<? super Result<? extends Profile>>, Object> {
    int label;
    final /* synthetic */ ProfileRemoteDataSourceImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    ProfileRemoteDataSourceImpl$fetchProfile$2(ProfileRemoteDataSourceImpl profileRemoteDataSourceImpl, Continuation<? super ProfileRemoteDataSourceImpl$fetchProfile$2> continuation) {
        super(1, continuation);
        this.this$0 = profileRemoteDataSourceImpl;
    }

    public final Continuation<Unit> create(Continuation<?> continuation) {
        return new ProfileRemoteDataSourceImpl$fetchProfile$2(this.this$0, continuation);
    }

    public final Object invokeSuspend(Object obj) {
        Object obj2;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        ProfileRemoteDataSourceImpl profileRemoteDataSourceImpl = this.this$0;
        try {
            Result.Companion companion = Result.Companion;
            obj2 = Result.constructor-impl(profileRemoteDataSourceImpl.userApiClient.getProfile(profileRemoteDataSourceImpl.authenticatorManager.getUserSwid()));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj2 = Result.constructor-impl(ResultKt.createFailure(th));
        }
        return Result.box-impl(obj2);
    }

    public final Object invoke(Continuation<? super Result<Profile>> continuation) {
        return create(continuation).invokeSuspend(Unit.INSTANCE);
    }
}
