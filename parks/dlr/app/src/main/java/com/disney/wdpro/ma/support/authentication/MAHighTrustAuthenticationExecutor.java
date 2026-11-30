package com.disney.wdpro.ma.support.authentication;

import com.disney.wdpro.opp.dine.mvvm.home.domain.location.FetchHomeLocationsUseCaseImpl;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import kotlinx.coroutines.f2;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes14.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001JS\u0010\n\u001a\u00020\t2\u001c\u0010\u0005\u001a\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u00022\u001c\u0010\u0006\u001a\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u00022\u0006\u0010\b\u001a\u00020\u0007H&¢\u0006\u0004\b\n\u0010\u000b¨\u0006\fÀ\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/ma/support/authentication/MAHighTrustAuthenticationExecutor;", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "Lkotlin/Function1;", "Lkotlin/coroutines/Continuation;", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "onHighTrust", "onHighTrustError", "Lcom/disney/wdpro/ma/support/authentication/MALoginNavigator;", "loginNavigator", "Lkotlinx/coroutines/f2;", "executeInHighTrust", "(Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lcom/disney/wdpro/ma/support/authentication/MALoginNavigator;)Lkotlinx/coroutines/f2;", "ma-authentication_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface MAHighTrustAuthenticationExecutor {
    @NotNull
    f2 executeInHighTrust(@NotNull Function1<? super Continuation<? super Unit>, ? extends Object> onHighTrust, @NotNull Function1<? super Continuation<? super Unit>, ? extends Object> onHighTrustError, @NotNull MALoginNavigator loginNavigator);
}
