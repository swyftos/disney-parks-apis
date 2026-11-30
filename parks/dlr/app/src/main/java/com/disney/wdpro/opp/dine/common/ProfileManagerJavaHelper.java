package com.disney.wdpro.opp.dine.common;

import com.disney.wdpro.profile_ui.manager.ProfileManager;
import com.disney.wdpro.service.model.Profile;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.i;
import kotlinx.coroutines.p0;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes15.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0007J\u0010\u0010\b\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0007¨\u0006\t"}, d2 = {"Lcom/disney/wdpro/opp/dine/util/ProfileManagerJavaHelper;", OppStringUtils.EMPTY_STRING, "<init>", "()V", "getProfileBlocking", "Lcom/disney/wdpro/service/model/Profile;", "profileManager", "Lcom/disney/wdpro/profile_ui/manager/ProfileManager;", "getAggregatedProfileBlocking", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class ProfileManagerJavaHelper {
    public static final int $stable = 0;

    @NotNull
    public static final ProfileManagerJavaHelper INSTANCE = new ProfileManagerJavaHelper();

    /* JADX INFO: renamed from: com.disney.wdpro.opp.dine.util.ProfileManagerJavaHelper$getAggregatedProfileBlocking$1, reason: invalid class name */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "Lcom/disney/wdpro/service/model/Profile;", "<anonymous>", "(Lkotlinx/coroutines/p0;)Lcom/disney/wdpro/service/model/Profile;"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.opp.dine.util.ProfileManagerJavaHelper$getAggregatedProfileBlocking$1", f = "ProfileManagerJavaHelper.kt", i = {}, l = {37}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class AnonymousClass1 extends SuspendLambda implements Function2<p0, Continuation<? super Profile>, Object> {
        final /* synthetic */ ProfileManager $profileManager;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(ProfileManager profileManager, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$profileManager = profileManager;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.$profileManager, continuation);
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
            ProfileManager profileManager = this.$profileManager;
            this.label = 1;
            Object aggregatedProfileAsync = profileManager.getAggregatedProfileAsync(this);
            return aggregatedProfileAsync == coroutine_suspended ? coroutine_suspended : aggregatedProfileAsync;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Profile> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.opp.dine.util.ProfileManagerJavaHelper$getProfileBlocking$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "Lcom/disney/wdpro/service/model/Profile;", "<anonymous>", "(Lkotlinx/coroutines/p0;)Lcom/disney/wdpro/service/model/Profile;"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.opp.dine.util.ProfileManagerJavaHelper$getProfileBlocking$1", f = "ProfileManagerJavaHelper.kt", i = {}, l = {24}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class C00061 extends SuspendLambda implements Function2<p0, Continuation<? super Profile>, Object> {
        final /* synthetic */ ProfileManager $profileManager;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C00061(ProfileManager profileManager, Continuation<? super C00061> continuation) {
            super(2, continuation);
            this.$profileManager = profileManager;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C00061(this.$profileManager, continuation);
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
            ProfileManager profileManager = this.$profileManager;
            this.label = 1;
            Object profileAsync = profileManager.getProfileAsync(this);
            return profileAsync == coroutine_suspended ? coroutine_suspended : profileAsync;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Profile> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    private ProfileManagerJavaHelper() {
    }

    @JvmStatic
    @NotNull
    public static final Profile getAggregatedProfileBlocking(@NotNull ProfileManager profileManager) {
        Intrinsics.checkNotNullParameter(profileManager, "profileManager");
        return (Profile) i.f((CoroutineContext) null, new AnonymousClass1(profileManager, null), 1, (Object) null);
    }

    @JvmStatic
    @NotNull
    public static final Profile getProfileBlocking(@NotNull ProfileManager profileManager) {
        Intrinsics.checkNotNullParameter(profileManager, "profileManager");
        return (Profile) i.f((CoroutineContext) null, new C00061(profileManager, null), 1, (Object) null);
    }
}
