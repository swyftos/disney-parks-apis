package com.disney.wdpro.recommender.domain.guest;

import com.disney.wdpro.profile_ui.manager.ProfileManager;
import com.disney.wdpro.recommender.core.di.coroutines.RecommenderIoCoroutineContext;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes23.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0007\u0018\u0000 \u00112\u00020\u0001:\u0001\u0011B\u001b\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J&\u0010\n\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\r0\f0\u000b2\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0096@¢\u0006\u0004\b\u000f\u0010\u0010R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\t¨\u0006\u0012"}, d2 = {"Lcom/disney/wdpro/recommender/domain/guest/RecommenderProfileGuestAffiliationRepository;", "Lcom/disney/wdpro/recommender/domain/guest/RecommenderGuestAffiliationRepository;", "profileManager", "Lcom/disney/wdpro/profile_ui/manager/ProfileManager;", "ioContext", "Lkotlin/coroutines/CoroutineContext;", "<init>", "(Lcom/disney/wdpro/profile_ui/manager/ProfileManager;Lkotlin/coroutines/CoroutineContext;)V", "getIoContext", "()Lkotlin/coroutines/CoroutineContext;", "getAll", "Lkotlin/Result;", "", "", "swid", "getAll-gIAlu-s", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Companion", "recommender-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class RecommenderProfileGuestAffiliationRepository implements RecommenderGuestAffiliationRepository {

    @NotNull
    private static final String DEFAULT_AFFILIATION_ID = "STD_GST";

    @NotNull
    private final CoroutineContext ioContext;

    @NotNull
    private final ProfileManager profileManager;
    public static final int $stable = 8;

    @NotNull
    private static final List<String> allowedAffiliations = CollectionsKt.listOf(new String[]{"DVC", "PASSHOLDER", "MAIN_ENTRANCE_PASS"});

    @Inject
    public RecommenderProfileGuestAffiliationRepository(@NotNull ProfileManager profileManager, @RecommenderIoCoroutineContext @NotNull CoroutineContext coroutineContext) {
        Intrinsics.checkNotNullParameter(profileManager, "profileManager");
        Intrinsics.checkNotNullParameter(coroutineContext, "ioContext");
        this.profileManager = profileManager;
        this.ioContext = coroutineContext;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // com.disney.wdpro.recommender.domain.guest.RecommenderGuestAffiliationRepository
    @Nullable
    /* JADX INFO: renamed from: getAll-gIAlu-s */
    public Object mo282getAllgIAlus(@Nullable String str, @NotNull Continuation<? super Result<? extends List<String>>> continuation) {
        RecommenderProfileGuestAffiliationRepository$getAll$1 recommenderProfileGuestAffiliationRepository$getAll$1;
        if (continuation instanceof RecommenderProfileGuestAffiliationRepository$getAll$1) {
            recommenderProfileGuestAffiliationRepository$getAll$1 = (RecommenderProfileGuestAffiliationRepository$getAll$1) continuation;
            int i = recommenderProfileGuestAffiliationRepository$getAll$1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                recommenderProfileGuestAffiliationRepository$getAll$1.label = i - Integer.MIN_VALUE;
            } else {
                recommenderProfileGuestAffiliationRepository$getAll$1 = new RecommenderProfileGuestAffiliationRepository$getAll$1(this, continuation);
            }
        } else {
            recommenderProfileGuestAffiliationRepository$getAll$1 = new RecommenderProfileGuestAffiliationRepository$getAll$1(this, continuation);
        }
        Object objG = recommenderProfileGuestAffiliationRepository$getAll$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = recommenderProfileGuestAffiliationRepository$getAll$1.label;
        try {
            if (i2 == 0) {
                ResultKt.throwOnFailure(objG);
                Result.Companion companion = Result.Companion;
                CoroutineContext coroutineContext = this.ioContext;
                RecommenderProfileGuestAffiliationRepository$getAll$2$1 recommenderProfileGuestAffiliationRepository$getAll$2$1 = new RecommenderProfileGuestAffiliationRepository$getAll$2$1(str, this, null);
                recommenderProfileGuestAffiliationRepository$getAll$1.L$0 = SpillingKt.nullOutSpilledVariable(str);
                recommenderProfileGuestAffiliationRepository$getAll$1.I$0 = 0;
                recommenderProfileGuestAffiliationRepository$getAll$1.label = 1;
                objG = i.g(coroutineContext, recommenderProfileGuestAffiliationRepository$getAll$2$1, recommenderProfileGuestAffiliationRepository$getAll$1);
                if (objG == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i2 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(objG);
            }
            return Result.constructor-impl((List) objG);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            return Result.constructor-impl(ResultKt.createFailure(th));
        }
    }

    @NotNull
    public final CoroutineContext getIoContext() {
        return this.ioContext;
    }
}
