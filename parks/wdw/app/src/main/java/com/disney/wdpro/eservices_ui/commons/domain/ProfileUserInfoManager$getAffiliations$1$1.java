package com.disney.wdpro.eservices_ui.commons.domain;

import com.disney.wdpro.dinecheckin.analytics.WalkUpAnalyticsHelper;
import com.disney.wdpro.profile_ui.manager.ProfileManager;
import com.disney.wdpro.service.model.Affiliations;
import java.util.EnumSet;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.g1;
import kotlinx.coroutines.i;
import kotlinx.coroutines.l0;
import kotlinx.coroutines.p0;

/* JADX INFO: loaded from: classes36.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lkotlinx/coroutines/p0;", "Ljava/util/EnumSet;", "Lcom/disney/wdpro/service/model/Affiliations$Affiliation$AffiliationType;", "<anonymous>", "(Lkotlinx/coroutines/p0;)Ljava/util/EnumSet;"}, k = 3, mv = {2, 2, 0})
@DebugMetadata(c = "com.disney.wdpro.eservices_ui.commons.domain.ProfileUserInfoManager$getAffiliations$1$1", f = "ProfileUserInfoManager.kt", i = {0, 0}, l = {193}, m = "invokeSuspend", n = {"$this$invokeSuspend_u24lambda_u240", "$i$a$-with-ProfileUserInfoManager$getAffiliations$1$1$1"}, s = {"L$1", "I$0"}, v = 1)
final class ProfileUserInfoManager$getAffiliations$1$1 extends SuspendLambda implements Function2<p0, Continuation<? super EnumSet<Affiliations.Affiliation.AffiliationType>>, Object> {
    final /* synthetic */ String $it;
    int I$0;
    Object L$0;
    Object L$1;
    int label;
    final /* synthetic */ ProfileUserInfoManager this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    ProfileUserInfoManager$getAffiliations$1$1(ProfileUserInfoManager profileUserInfoManager, String str, Continuation<? super ProfileUserInfoManager$getAffiliations$1$1> continuation) {
        super(2, continuation);
        this.this$0 = profileUserInfoManager;
        this.$it = str;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ProfileUserInfoManager$getAffiliations$1$1(this.this$0, this.$it, continuation);
    }

    public final Object invokeSuspend(Object obj) {
        Exception exc;
        ProfileUserInfoManager profileUserInfoManager;
        ProfileUserInfoManager profileUserInfoManager2;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            Object obj2 = this.this$0.profileManager.get();
            ProfileUserInfoManager profileUserInfoManager3 = this.this$0;
            String str = this.$it;
            ProfileManager profileManager = (ProfileManager) obj2;
            try {
                l0 l0VarB = g1.b();
                ProfileUserInfoManager$getAffiliations$1$1$1$affiliations$1 profileUserInfoManager$getAffiliations$1$1$1$affiliations$1 = new ProfileUserInfoManager$getAffiliations$1$1$1$affiliations$1(profileManager, str, null);
                this.L$0 = profileUserInfoManager3;
                this.L$1 = SpillingKt.nullOutSpilledVariable(profileManager);
                this.I$0 = 0;
                this.label = 1;
                obj = i.g(l0VarB, profileUserInfoManager$getAffiliations$1$1$1$affiliations$1, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
                profileUserInfoManager2 = profileUserInfoManager3;
            } catch (Exception e) {
                exc = e;
                profileUserInfoManager = profileUserInfoManager3;
                ProfileUserInfoManager.trackProfileError$default(profileUserInfoManager, WalkUpAnalyticsHelper.WALK_UP_AFFILIATIONS, exc.getMessage(), null, 4, null);
                return null;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            profileUserInfoManager2 = (ProfileUserInfoManager) this.L$0;
            try {
                ResultKt.throwOnFailure(obj);
            } catch (Exception e2) {
                exc = e2;
                profileUserInfoManager = profileUserInfoManager2;
                ProfileUserInfoManager.trackProfileError$default(profileUserInfoManager, WalkUpAnalyticsHelper.WALK_UP_AFFILIATIONS, exc.getMessage(), null, 4, null);
                return null;
            }
        }
        return (EnumSet) obj;
    }

    public final Object invoke(p0 p0Var, Continuation<? super EnumSet<Affiliations.Affiliation.AffiliationType>> continuation) {
        return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
    }
}
