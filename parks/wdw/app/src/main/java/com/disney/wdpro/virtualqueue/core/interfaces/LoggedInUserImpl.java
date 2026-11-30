package com.disney.wdpro.virtualqueue.core.interfaces;

import com.disney.wdpro.profile_ui.manager.ProfileManager;
import com.disney.wdpro.service.model.PersonName;
import com.disney.wdpro.service.model.Profile;
import com.disney.wdpro.virtualqueue.core.VirtualQueueConstants;
import com.google.android.gms.common.Scopes;
import com.google.common.base.p;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.g1;
import kotlinx.coroutines.i;
import kotlinx.coroutines.l0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes30.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\n\u001a\u00020\u000bH\u0096@¢\u0006\u0002\u0010\fJ\u0010\u0010\r\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\u000fH\u0002R\u001e\u0010\u0004\u001a\u00020\u00058\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\t¨\u0006\u0010"}, d2 = {"Lcom/disney/wdpro/virtualqueue/core/interfaces/LoggedInUserImpl;", "Lcom/disney/wdpro/virtualqueue/core/interfaces/LoggedInUser;", "<init>", "()V", "profileManager", "Lcom/disney/wdpro/profile_ui/manager/ProfileManager;", "getProfileManager", "()Lcom/disney/wdpro/profile_ui/manager/ProfileManager;", "setProfileManager", "(Lcom/disney/wdpro/profile_ui/manager/ProfileManager;)V", "getLoggedInUserName", "", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "formatUserName", Scopes.PROFILE, "Lcom/disney/wdpro/service/model/Profile;", "virtual-queue-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class LoggedInUserImpl implements LoggedInUser {
    public static final int $stable = 8;

    @Inject
    public ProfileManager profileManager;

    /* JADX INFO: renamed from: com.disney.wdpro.virtualqueue.core.interfaces.LoggedInUserImpl$getLoggedInUserName$1, reason: invalid class name */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.virtualqueue.core.interfaces.LoggedInUserImpl", f = "LoggedInUserImpl.kt", i = {0}, l = {16}, m = "getLoggedInUserName", n = {"$i$a$-runCatching-LoggedInUserImpl$getLoggedInUserName$2"}, s = {"I$0"}, v = 1)
    static final class AnonymousClass1 extends ContinuationImpl {
        int I$0;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return LoggedInUserImpl.this.getLoggedInUserName(this);
        }
    }

    @Inject
    public LoggedInUserImpl() {
    }

    private final String formatUserName(Profile profile) {
        String strValueOf;
        String strValueOf2;
        p suffix;
        p suffix2;
        p lastName;
        p lastName2;
        p firstName;
        p firstName2;
        PersonName name = profile.getName();
        String str = null;
        String strValueOf3 = "";
        if (name == null || (firstName = name.getFirstName()) == null || !firstName.d()) {
            strValueOf = "";
        } else {
            PersonName name2 = profile.getName();
            strValueOf = String.valueOf((name2 == null || (firstName2 = name2.getFirstName()) == null) ? null : (String) firstName2.c());
        }
        PersonName name3 = profile.getName();
        if (name3 == null || (lastName = name3.getLastName()) == null || !lastName.d()) {
            strValueOf2 = "";
        } else {
            PersonName name4 = profile.getName();
            strValueOf2 = String.valueOf((name4 == null || (lastName2 = name4.getLastName()) == null) ? null : (String) lastName2.c());
        }
        PersonName name5 = profile.getName();
        if (name5 != null && (suffix = name5.getSuffix()) != null && suffix.d()) {
            PersonName name6 = profile.getName();
            if (name6 != null && (suffix2 = name6.getSuffix()) != null) {
                str = (String) suffix2.c();
            }
            strValueOf3 = String.valueOf(str);
        }
        return strValueOf + VirtualQueueConstants.SPACE + strValueOf2 + VirtualQueueConstants.SPACE + strValueOf3;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // com.disney.wdpro.virtualqueue.core.interfaces.LoggedInUser
    @Nullable
    public Object getLoggedInUserName(@NotNull Continuation<? super String> continuation) {
        AnonymousClass1 anonymousClass1;
        Object obj;
        if (continuation instanceof AnonymousClass1) {
            anonymousClass1 = (AnonymousClass1) continuation;
            int i = anonymousClass1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                anonymousClass1.label = i - Integer.MIN_VALUE;
            } else {
                anonymousClass1 = new AnonymousClass1(continuation);
            }
        } else {
            anonymousClass1 = new AnonymousClass1(continuation);
        }
        Object objG = anonymousClass1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = anonymousClass1.label;
        try {
            if (i2 == 0) {
                ResultKt.throwOnFailure(objG);
                Result.Companion companion = Result.Companion;
                l0 l0VarB = g1.b();
                LoggedInUserImpl$getLoggedInUserName$2$1 loggedInUserImpl$getLoggedInUserName$2$1 = new LoggedInUserImpl$getLoggedInUserName$2$1(this, null);
                anonymousClass1.I$0 = 0;
                anonymousClass1.label = 1;
                objG = i.g(l0VarB, loggedInUserImpl$getLoggedInUserName$2$1, anonymousClass1);
                if (objG == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i2 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(objG);
            }
            obj = Result.constructor-impl((Profile) objG);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.constructor-impl(ResultKt.createFailure(th));
        }
        Throwable th2 = Result.exceptionOrNull-impl(obj);
        if (th2 == null) {
            return formatUserName((Profile) obj);
        }
        th2.getMessage();
        return "";
    }

    @NotNull
    public final ProfileManager getProfileManager() {
        ProfileManager profileManager = this.profileManager;
        if (profileManager != null) {
            return profileManager;
        }
        Intrinsics.throwUninitializedPropertyAccessException("profileManager");
        return null;
    }

    public final void setProfileManager(@NotNull ProfileManager profileManager) {
        Intrinsics.checkNotNullParameter(profileManager, "<set-?>");
        this.profileManager = profileManager;
    }
}
