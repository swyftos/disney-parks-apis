package com.disney.wdpro.recommender.domain.genie_day.reminder.service;

import com.disney.wdpro.httpclient.f0;
import com.disney.wdpro.httpclient.j0;
import com.disney.wdpro.recommender.core.themer.RecommenderThemerConstants;
import com.disney.wdpro.recommender.services.RecommenderServiceApi;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes23.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J&\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\nH\u0096@¢\u0006\u0004\b\f\u0010\rR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000e"}, d2 = {"Lcom/disney/wdpro/recommender/domain/genie_day/reminder/service/RemoveReminderServiceImpl;", "Lcom/disney/wdpro/recommender/domain/genie_day/reminder/service/RemoveReminderService;", "api", "Lcom/disney/wdpro/recommender/services/RecommenderServiceApi;", "<init>", "(Lcom/disney/wdpro/recommender/services/RecommenderServiceApi;)V", "removeReminder", "Lkotlin/Result;", "", RecommenderThemerConstants.TYPE, "", "genieDateStr", "removeReminder-0E7RQCE", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "recommender-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class RemoveReminderServiceImpl implements RemoveReminderService {
    public static final int $stable = 8;

    @NotNull
    private final RecommenderServiceApi api;

    @Inject
    public RemoveReminderServiceImpl(@NotNull RecommenderServiceApi recommenderServiceApi) {
        Intrinsics.checkNotNullParameter(recommenderServiceApi, "api");
        this.api = recommenderServiceApi;
    }

    @Override // com.disney.wdpro.recommender.domain.genie_day.reminder.service.RemoveReminderService
    @Nullable
    /* JADX INFO: renamed from: removeReminder-0E7RQCE */
    public Object mo274removeReminder0E7RQCE(@NotNull String str, @NotNull String str2, @NotNull Continuation<? super Result<Unit>> continuation) throws Exception {
        Object obj;
        try {
            Result.Companion companion = Result.Companion;
            f0 f0VarRemoveReminder = this.api.removeReminder(str, str2);
            int iD = f0VarRemoveReminder.d();
            if (iD != 200 && iD != 202 && iD != 204) {
                throw new RemoveReminderException(String.valueOf(f0VarRemoveReminder.d()), "Remove Reminder Service Call Failed");
            }
            obj = Result.constructor-impl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.constructor-impl(ResultKt.createFailure(th));
        }
        j0 j0Var = Result.exceptionOrNull-impl(obj);
        if (j0Var == null) {
            return obj;
        }
        j0 j0Var2 = j0Var instanceof j0 ? j0Var : null;
        if (j0Var2 == null) {
            throw new Exception("Remove Reminder Service Call Failed");
        }
        String strValueOf = String.valueOf(j0Var2.getStatusCode());
        String message = j0Var2.getMessage();
        if (message == null) {
            message = "";
        }
        throw new RemoveReminderException(strValueOf, message);
    }
}
