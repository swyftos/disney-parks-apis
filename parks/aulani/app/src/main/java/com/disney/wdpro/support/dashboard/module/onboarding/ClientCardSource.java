package com.disney.wdpro.support.dashboard.module.onboarding;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: ClientCardSource.kt */
/* JADX INFO: loaded from: aulani-dex\classes5.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001:\u0001\u0007J\u0019\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H¦@ø\u0001\u0000¢\u0006\u0002\u0010\u0006\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/support/dashboard/module/onboarding/ClientCardSource;", "", "fetchStatus", "Lcom/disney/wdpro/support/dashboard/module/onboarding/ClientCardSource$EnrollmentStatus;", "onProperty", "", "(ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "EnrollmentStatus", "disney-support-lib_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public interface ClientCardSource {

    /* JADX INFO: compiled from: ClientCardSource.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/disney/wdpro/support/dashboard/module/onboarding/ClientCardSource$EnrollmentStatus;", "", "(Ljava/lang/String;I)V", "DISABLED", "COMPLETED", "INCOMPLETE", "disney-support-lib_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public enum EnrollmentStatus {
        DISABLED,
        COMPLETED,
        INCOMPLETE
    }

    Object fetchStatus(boolean z, Continuation<? super EnrollmentStatus> continuation);
}
