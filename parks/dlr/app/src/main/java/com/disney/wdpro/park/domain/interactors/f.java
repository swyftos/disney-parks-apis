package com.disney.wdpro.park.domain.interactors;

import com.disney.wdpro.facility.dto.PreferenceGuestResponseDTO;
import com.disney.wdpro.facility.dto.PreferenceSummaryResponseDTO;
import com.disney.wdpro.profile_ui.identity.IdentityClient;
import com.disney.wdpro.profile_ui.identity.model.IdentityException;
import com.disney.wdpro.profile_ui.identity.model.IdentityGuest;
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
import kotlinx.coroutines.g1;
import kotlinx.coroutines.i;
import kotlinx.coroutines.p0;
import kotlinx.coroutines.r0;
import org.jetbrains.annotations.NotNull;
import un.m;

/* JADX INFO: loaded from: dlr-dex\classes21.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\b\b\u0007\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0011R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0012R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u0013R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0014R\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0015¨\u0006\u0016"}, d2 = {"Lcom/disney/wdpro/park/domain/interactors/f;", "Lcom/disney/wdpro/park/domain/interactors/e;", "Lun/m;", "preferencesApiClient", "Lz70/b;", "mapFeatureToggle", "Lu30/d;", "preferencesEnvironment", "Lcom/disney/wdpro/profile_ui/identity/IdentityClient;", "identityClient", "Lkotlinx/coroutines/p0;", "coroutineScope", "<init>", "(Lun/m;Lz70/b;Lu30/d;Lcom/disney/wdpro/profile_ui/identity/IdentityClient;Lkotlinx/coroutines/p0;)V", "", "execute", "()V", "Lun/m;", "Lz70/b;", "Lu30/d;", "Lcom/disney/wdpro/profile_ui/identity/IdentityClient;", "Lkotlinx/coroutines/p0;", "park-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class f implements e {
    public static final int $stable = 8;

    @NotNull
    private final p0 coroutineScope;

    @NotNull
    private final IdentityClient identityClient;

    @NotNull
    private final z70.b mapFeatureToggle;

    @NotNull
    private final m preferencesApiClient;

    @NotNull
    private final u30.d preferencesEnvironment;

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.park.domain.interactors.ValidateGuestMapPermissionInteractorImpl$execute$1", f = "ValidateGuestMapPermissionInteractorImpl.kt", i = {}, l = {25}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class a extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        int label;

        a(Continuation<? super a> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return f.this.new a(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            Object obj2 = null;
            try {
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    IdentityClient identityClient = f.this.identityClient;
                    this.label = 1;
                    obj = IdentityClient.getGuest$default(identityClient, false, this, 1, (Object) null);
                    if (obj == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                if (((IdentityGuest) obj).toProfile().isUnderAge()) {
                    try {
                        List preferenceSummaryList = ((PreferenceGuestResponseDTO) f.this.preferencesApiClient.a().c()).getPreferenceGuestSelection().getPreferenceSummaryList();
                        f fVar = f.this;
                        for (Object obj3 : preferenceSummaryList) {
                            if (Intrinsics.areEqual(((PreferenceSummaryResponseDTO) obj3).getPreferenceId(), fVar.preferencesEnvironment.getGoogleMapPreferenceId())) {
                                obj2 = obj3;
                                break;
                            }
                        }
                        if (((PreferenceSummaryResponseDTO) obj2) == null) {
                            f.this.mapFeatureToggle.b(false);
                        }
                    } catch (Exception e) {
                        e.getCause();
                    }
                }
            } catch (IdentityException e2) {
                e2.getMessage();
            }
            return Unit.INSTANCE;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    public f(@NotNull m mVar, @NotNull z70.b bVar, @NotNull u30.d dVar, @NotNull IdentityClient identityClient, @NotNull p0 p0Var) {
        Intrinsics.checkNotNullParameter(mVar, "preferencesApiClient");
        Intrinsics.checkNotNullParameter(bVar, "mapFeatureToggle");
        Intrinsics.checkNotNullParameter(dVar, "preferencesEnvironment");
        Intrinsics.checkNotNullParameter(identityClient, "identityClient");
        Intrinsics.checkNotNullParameter(p0Var, "coroutineScope");
        this.preferencesApiClient = mVar;
        this.mapFeatureToggle = bVar;
        this.preferencesEnvironment = dVar;
        this.identityClient = identityClient;
        this.coroutineScope = p0Var;
    }

    @Override // com.disney.wdpro.park.domain.interactors.e
    public void execute() {
        i.d(this.coroutineScope, g1.b(), (r0) null, new a(null), 2, (Object) null);
    }
}
