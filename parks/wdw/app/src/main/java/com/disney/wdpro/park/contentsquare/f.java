package com.disney.wdpro.park.contentsquare;

import com.disney.wdpro.facility.model.ExperienceInfo;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.disney.wdpro.park.settings.u;
import com.disney.wdpro.profile_ui.manager.ProfileManager;
import com.disney.wdpro.service.model.Profile;
import javax.inject.Inject;
import javax.inject.Provider;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes22.dex */
@Singleton
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0007\u0018\u00002\u00020\u0001B7\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fH\u0096@¢\u0006\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0012R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0013R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u0014R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0015R\u001a\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\u0016¨\u0006\u0017"}, d2 = {"Lcom/disney/wdpro/park/contentsquare/f;", "Lcom/disney/wdpro/park/contentsquare/h;", "Lcom/disney/wdpro/park/settings/u;", "secretConfig", "Loo/j;", "experienceRepository", "Lcom/disney/wdpro/commons/utils/a;", "appVersionUtils", "Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;", "authenticationManager", "Ljavax/inject/Provider;", "Lcom/disney/wdpro/profile_ui/manager/ProfileManager;", "profileManager", "<init>", "(Lcom/disney/wdpro/park/settings/u;Loo/j;Lcom/disney/wdpro/commons/utils/a;Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;Ljavax/inject/Provider;)V", "", "a", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/disney/wdpro/park/settings/u;", "Loo/j;", "Lcom/disney/wdpro/commons/utils/a;", "Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;", "Ljavax/inject/Provider;", "park-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class f implements h {
    public static final int $stable = 8;

    @NotNull
    private final com.disney.wdpro.commons.utils.a appVersionUtils;

    @NotNull
    private final AuthenticationManager authenticationManager;

    @NotNull
    private final oo.j experienceRepository;

    @NotNull
    private final Provider<ProfileManager> profileManager;

    @NotNull
    private final u secretConfig;

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.park.contentsquare.DefaultEnablementPolicy", f = "EnablementPolicy.kt", i = {0, 0}, l = {42}, m = "isEnabled", n = {"config", "toggled"}, s = {"L$0", "I$0"}, v = 1)
    static final class a extends ContinuationImpl {
        int I$0;
        Object L$0;
        int label;
        /* synthetic */ Object result;

        a(Continuation<? super a> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return f.this.a(this);
        }
    }

    @Inject
    public f(@NotNull u uVar, @NotNull oo.j jVar, @NotNull com.disney.wdpro.commons.utils.a aVar, @NotNull AuthenticationManager authenticationManager, @NotNull Provider<ProfileManager> provider) {
        Intrinsics.checkNotNullParameter(uVar, "secretConfig");
        Intrinsics.checkNotNullParameter(jVar, "experienceRepository");
        Intrinsics.checkNotNullParameter(aVar, "appVersionUtils");
        Intrinsics.checkNotNullParameter(authenticationManager, "authenticationManager");
        Intrinsics.checkNotNullParameter(provider, "profileManager");
        this.secretConfig = uVar;
        this.experienceRepository = jVar;
        this.appVersionUtils = aVar;
        this.authenticationManager = authenticationManager;
        this.profileManager = provider;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v1 */
    /* JADX WARN: Type inference failed for: r2v2, types: [int] */
    /* JADX WARN: Type inference failed for: r2v5 */
    @Override // com.disney.wdpro.park.contentsquare.h
    @Nullable
    public Object a(@NotNull Continuation<? super Boolean> continuation) {
        a aVar;
        ?? r2;
        boolean zB;
        if (continuation instanceof a) {
            aVar = (a) continuation;
            int i = aVar.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                aVar.label = i - Integer.MIN_VALUE;
            } else {
                aVar = new a(continuation);
            }
        } else {
            aVar = new a(continuation);
        }
        Object profileAsync = aVar.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = aVar.label;
        boolean zIsAdult = false;
        try {
            if (i2 == 0) {
                ResultKt.throwOnFailure(profileAsync);
                if (this.secretConfig.getContentSquareEnabled()) {
                    return Boxing.boxBoolean(true);
                }
                ExperienceInfo.Config configuration = this.experienceRepository.getConfiguration();
                if (configuration != null) {
                    zB = this.appVersionUtils.b(configuration.getGeneralSection().getMinAppVersionForContentSquare(), false);
                } else {
                    r2 = 0;
                }
                if (r2 == 0) {
                    r2 = zB;
                    return Boxing.boxBoolean(false);
                }
                if (!this.authenticationManager.isUserAuthenticated()) {
                    r2 = zB;
                    return Boxing.boxBoolean(true);
                }
                ProfileManager profileManager = (ProfileManager) this.profileManager.get();
                aVar.L$0 = SpillingKt.nullOutSpilledVariable(configuration);
                aVar.I$0 = r2;
                aVar.label = 1;
                profileAsync = profileManager.getProfileAsync(aVar);
                if (profileAsync == coroutine_suspended) {
                    r2 = zB;
                    return coroutine_suspended;
                }
            } else {
                if (i2 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(profileAsync);
            }
            r2 = zB;
            zIsAdult = ((Profile) profileAsync).isAdult();
        } catch (Exception unused) {
        }
        return Boxing.boxBoolean(zIsAdult);
    }
}
