package com.disney.wdpro.park.domain.interactors;

import com.disney.wdpro.facility.dto.request.PreferenceRequestBody;
import com.disney.wdpro.facility.dto.request.PreferenceRequestSelection;
import com.disney.wdpro.profile_ui.identity.IdentityClient;
import com.disney.wdpro.profile_ui.identity.model.IdentityException;
import com.disney.wdpro.profile_ui.identity.model.IdentityGuest;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.g1;
import kotlinx.coroutines.i;
import kotlinx.coroutines.p0;
import kotlinx.coroutines.r0;
import org.jetbrains.annotations.NotNull;
import un.m;

/* JADX INFO: loaded from: dlr-dex\classes21.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0011R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0012R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u0013R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0014¨\u0006\u0015"}, d2 = {"Lcom/disney/wdpro/park/domain/interactors/d;", "Lcom/disney/wdpro/park/domain/interactors/c;", "Lun/m;", "preferencesApiClient", "Lu30/d;", "preferencesEnvironment", "Lcom/disney/wdpro/profile_ui/identity/IdentityClient;", "identityClient", "Lkotlinx/coroutines/p0;", "coroutineScope", "<init>", "(Lun/m;Lu30/d;Lcom/disney/wdpro/profile_ui/identity/IdentityClient;Lkotlinx/coroutines/p0;)V", "", "isChecked", "", "a", "(Z)V", "Lun/m;", "Lu30/d;", "Lcom/disney/wdpro/profile_ui/identity/IdentityClient;", "Lkotlinx/coroutines/p0;", "park-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class d implements c {
    public static final int $stable = 8;

    @NotNull
    private final p0 coroutineScope;

    @NotNull
    private final IdentityClient identityClient;

    @NotNull
    private final m preferencesApiClient;

    @NotNull
    private final u30.d preferencesEnvironment;

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.park.domain.interactors.UpdateGuestGoogleMapPreferenceInteractorImpl$execute$1", f = "UpdateGuestGoogleMapPreferenceInteractorImpl.kt", i = {}, l = {24}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class a extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        final /* synthetic */ boolean $isChecked;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(boolean z, Continuation<? super a> continuation) {
            super(2, continuation);
            this.$isChecked = z;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return d.this.new a(this.$isChecked, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            try {
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    IdentityClient identityClient = d.this.identityClient;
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
                        d.this.preferencesApiClient.c(new PreferenceRequestBody(CollectionsKt.listOf(new PreferenceRequestSelection(d.this.preferencesEnvironment.getGoogleMapPreferenceId(), (String) null, (String) null, (String) null, this.$isChecked, 14, (DefaultConstructorMarker) null))));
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

    public d(@NotNull m mVar, @NotNull u30.d dVar, @NotNull IdentityClient identityClient, @NotNull p0 p0Var) {
        Intrinsics.checkNotNullParameter(mVar, "preferencesApiClient");
        Intrinsics.checkNotNullParameter(dVar, "preferencesEnvironment");
        Intrinsics.checkNotNullParameter(identityClient, "identityClient");
        Intrinsics.checkNotNullParameter(p0Var, "coroutineScope");
        this.preferencesApiClient = mVar;
        this.preferencesEnvironment = dVar;
        this.identityClient = identityClient;
        this.coroutineScope = p0Var;
    }

    @Override // com.disney.wdpro.park.domain.interactors.c
    public void a(boolean isChecked) {
        i.d(this.coroutineScope, g1.b(), (r0) null, new a(isChecked, null), 2, (Object) null);
    }
}
