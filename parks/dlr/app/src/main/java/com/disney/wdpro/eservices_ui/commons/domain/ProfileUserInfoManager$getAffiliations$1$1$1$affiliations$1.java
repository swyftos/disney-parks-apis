package com.disney.wdpro.eservices_ui.commons.domain;

import com.disney.wdpro.profile_ui.manager.ProfileManager;
import com.disney.wdpro.service.model.Affiliations;
import java.util.EnumSet;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.p0;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u0016\u0012\u0004\u0012\u00020\u0002 \u0003*\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u00010\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lkotlinx/coroutines/p0;", "Ljava/util/EnumSet;", "Lcom/disney/wdpro/service/model/Affiliations$Affiliation$AffiliationType;", "kotlin.jvm.PlatformType", "<anonymous>", "(Lkotlinx/coroutines/p0;)Ljava/util/EnumSet;"}, k = 3, mv = {2, 2, 0})
@DebugMetadata(c = "com.disney.wdpro.eservices_ui.commons.domain.ProfileUserInfoManager$getAffiliations$1$1$1$affiliations$1", f = "ProfileUserInfoManager.kt", i = {}, l = {194}, m = "invokeSuspend", n = {}, s = {}, v = 1)
final class ProfileUserInfoManager$getAffiliations$1$1$1$affiliations$1 extends SuspendLambda implements Function2<p0, Continuation<? super EnumSet<Affiliations.Affiliation.AffiliationType>>, Object> {
    final /* synthetic */ String $it;
    final /* synthetic */ ProfileManager $this_with;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    ProfileUserInfoManager$getAffiliations$1$1$1$affiliations$1(ProfileManager profileManager, String str, Continuation<? super ProfileUserInfoManager$getAffiliations$1$1$1$affiliations$1> continuation) {
        super(2, continuation);
        this.$this_with = profileManager;
        this.$it = str;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ProfileUserInfoManager$getAffiliations$1$1$1$affiliations$1(this.$this_with, this.$it, continuation);
    }

    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i != 0) {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            return obj;
        }
        ResultKt.throwOnFailure(obj);
        hm0.f affiliationsAsync = this.$this_with.getAffiliationsAsync(this.$it);
        this.label = 1;
        Object objB = dn0.b.b(affiliationsAsync, this);
        return objB == coroutine_suspended ? coroutine_suspended : objB;
    }

    public final Object invoke(p0 p0Var, Continuation<? super EnumSet<Affiliations.Affiliation.AffiliationType>> continuation) {
        return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
    }
}
