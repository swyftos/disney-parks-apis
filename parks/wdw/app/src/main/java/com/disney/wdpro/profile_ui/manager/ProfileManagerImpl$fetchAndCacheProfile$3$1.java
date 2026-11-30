package com.disney.wdpro.profile_ui.manager;

import com.disney.wdpro.service.model.CompactProfile;
import java.io.IOException;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.p0;

/* JADX INFO: loaded from: classes23.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "Lcom/disney/wdpro/service/model/CompactProfile;", "<anonymous>", "(Lkotlinx/coroutines/p0;)Lcom/disney/wdpro/service/model/CompactProfile;"}, k = 3, mv = {2, 2, 0})
@DebugMetadata(c = "com.disney.wdpro.profile_ui.manager.ProfileManagerImpl$fetchAndCacheProfile$3$1", f = "ProfileManagerImpl.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
final class ProfileManagerImpl$fetchAndCacheProfile$3$1 extends SuspendLambda implements Function2<p0, Continuation<? super CompactProfile>, Object> {
    final /* synthetic */ String $swid;
    final /* synthetic */ ProfileManagerImpl $this_run;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    ProfileManagerImpl$fetchAndCacheProfile$3$1(ProfileManagerImpl profileManagerImpl, String str, Continuation<? super ProfileManagerImpl$fetchAndCacheProfile$3$1> continuation) {
        super(2, continuation);
        this.$this_run = profileManagerImpl;
        this.$swid = str;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ProfileManagerImpl$fetchAndCacheProfile$3$1(this.$this_run, this.$swid, continuation);
    }

    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        try {
            CompactProfile compactProfile = this.$this_run.userApiClient.getCompactProfile(this.$swid, (String[]) null);
            ProfileManagerImpl profileManagerImpl = this.$this_run;
            profileManagerImpl.userDataStorage.storeCompactProfile(compactProfile);
            profileManagerImpl.postAffiliationsAnalytic(compactProfile.getCompactAffiliationSummary());
            return compactProfile;
        } catch (IOException unused) {
            return null;
        }
    }

    public final Object invoke(p0 p0Var, Continuation<? super CompactProfile> continuation) {
        return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
    }
}
