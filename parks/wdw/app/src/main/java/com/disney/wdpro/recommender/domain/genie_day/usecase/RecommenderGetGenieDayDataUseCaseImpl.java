package com.disney.wdpro.recommender.domain.genie_day.usecase;

import com.disney.wdpro.analytics.o;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.disney.wdpro.ma.support.authentication.LoginExtensionsKt;
import com.disney.wdpro.recommender.core.RecommenderConstants;
import com.disney.wdpro.recommender.core.extensions.ThrowableExtensionsKt;
import com.disney.wdpro.recommender.domain.genie_day.RecommenderGenieDay;
import com.disney.wdpro.recommender.domain.genie_day.RecommenderGenieDayRepository;
import com.disney.wdpro.recommender.domain.genie_day.RecommenderMyDayDataParams;
import com.disney.wdpro.recommender.domain.guest.RecommenderGuestAffiliationRepository;
import com.disney.wdpro.recommender.domain.location.RecommenderLocationRegionRepository;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes25.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\b\u0007\u0018\u00002\u00020\u0001B1\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ&\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00130\u00122\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u0010H\u0096B¢\u0006\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0017R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0018R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u0019R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u001aR\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u001b¨\u0006\u001c"}, d2 = {"Lcom/disney/wdpro/recommender/domain/genie_day/usecase/RecommenderGetGenieDayDataUseCaseImpl;", "Lcom/disney/wdpro/recommender/domain/genie_day/usecase/RecommenderGetGenieDayDataUseCase;", "Lcom/disney/wdpro/recommender/domain/genie_day/RecommenderGenieDayRepository;", "genieDayRepository", "Lcom/disney/wdpro/recommender/domain/guest/RecommenderGuestAffiliationRepository;", "guestAffiliationRepository", "Lcom/disney/wdpro/recommender/domain/location/RecommenderLocationRegionRepository;", "locationRegionRepository", "Lcom/disney/wdpro/analytics/o;", "crashHelper", "Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;", "authenticationManager", "<init>", "(Lcom/disney/wdpro/recommender/domain/genie_day/RecommenderGenieDayRepository;Lcom/disney/wdpro/recommender/domain/guest/RecommenderGuestAffiliationRepository;Lcom/disney/wdpro/recommender/domain/location/RecommenderLocationRegionRepository;Lcom/disney/wdpro/analytics/o;Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;)V", "", "useCache", "", RecommenderConstants.SELECTED_DATE, "Lkotlin/Result;", "Lcom/disney/wdpro/recommender/domain/genie_day/RecommenderGenieDay;", "invoke-0E7RQCE", "(ZLjava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "invoke", "Lcom/disney/wdpro/recommender/domain/genie_day/RecommenderGenieDayRepository;", "Lcom/disney/wdpro/recommender/domain/guest/RecommenderGuestAffiliationRepository;", "Lcom/disney/wdpro/recommender/domain/location/RecommenderLocationRegionRepository;", "Lcom/disney/wdpro/analytics/o;", "Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;", "recommender-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class RecommenderGetGenieDayDataUseCaseImpl implements RecommenderGetGenieDayDataUseCase {
    public static final int $stable = 8;

    @NotNull
    private final AuthenticationManager authenticationManager;

    @NotNull
    private final o crashHelper;

    @NotNull
    private final RecommenderGenieDayRepository genieDayRepository;

    @NotNull
    private final RecommenderGuestAffiliationRepository guestAffiliationRepository;

    @NotNull
    private final RecommenderLocationRegionRepository locationRegionRepository;

    @Inject
    public RecommenderGetGenieDayDataUseCaseImpl(@NotNull RecommenderGenieDayRepository recommenderGenieDayRepository, @NotNull RecommenderGuestAffiliationRepository recommenderGuestAffiliationRepository, @NotNull RecommenderLocationRegionRepository recommenderLocationRegionRepository, @NotNull o oVar, @NotNull AuthenticationManager authenticationManager) {
        Intrinsics.checkNotNullParameter(recommenderGenieDayRepository, "genieDayRepository");
        Intrinsics.checkNotNullParameter(recommenderGuestAffiliationRepository, "guestAffiliationRepository");
        Intrinsics.checkNotNullParameter(recommenderLocationRegionRepository, "locationRegionRepository");
        Intrinsics.checkNotNullParameter(oVar, "crashHelper");
        Intrinsics.checkNotNullParameter(authenticationManager, "authenticationManager");
        this.genieDayRepository = recommenderGenieDayRepository;
        this.guestAffiliationRepository = recommenderGuestAffiliationRepository;
        this.locationRegionRepository = recommenderLocationRegionRepository;
        this.crashHelper = oVar;
        this.authenticationManager = authenticationManager;
    }

    /* JADX WARN: Code duplicated, block: B:35:0x00cc A[Catch: all -> 0x011a, TryCatch #0 {all -> 0x011a, blocks: (B:14:0x003b, B:46:0x0110, B:19:0x005e, B:33:0x00c6, B:35:0x00cc, B:36:0x00d5, B:39:0x00dc, B:43:0x00e8, B:22:0x0075, B:29:0x00a5, B:25:0x0085), top: B:51:0x0023 }] */
    /* JADX WARN: Code duplicated, block: B:38:0x00db  */
    /* JADX WARN: Code duplicated, block: B:41:0x00e4  */
    /* JADX WARN: Code duplicated, block: B:42:0x00e7  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x010d, code lost:
    
        if (r9 == r1) goto L45;
     */
    @Override // com.disney.wdpro.recommender.domain.genie_day.usecase.RecommenderGetGenieDayDataUseCase
    @Nullable
    /* JADX INFO: renamed from: invoke-0E7RQCE */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object mo278invoke0E7RQCE(boolean z, @NotNull String str, @NotNull Continuation<? super Result<RecommenderGenieDay>> continuation) {
        RecommenderGetGenieDayDataUseCaseImpl$invoke$1 recommenderGetGenieDayDataUseCaseImpl$invoke$1;
        int i;
        String str2;
        Object obj;
        List list;
        Object obj2;
        String str3;
        String str4;
        boolean z2;
        int i2;
        Throwable th;
        String str5;
        Object objMo260get0E7RQCE;
        if (continuation instanceof RecommenderGetGenieDayDataUseCaseImpl$invoke$1) {
            recommenderGetGenieDayDataUseCaseImpl$invoke$1 = (RecommenderGetGenieDayDataUseCaseImpl$invoke$1) continuation;
            int i3 = recommenderGetGenieDayDataUseCaseImpl$invoke$1.label;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                recommenderGetGenieDayDataUseCaseImpl$invoke$1.label = i3 - Integer.MIN_VALUE;
            } else {
                recommenderGetGenieDayDataUseCaseImpl$invoke$1 = new RecommenderGetGenieDayDataUseCaseImpl$invoke$1(this, continuation);
            }
        } else {
            recommenderGetGenieDayDataUseCaseImpl$invoke$1 = new RecommenderGetGenieDayDataUseCaseImpl$invoke$1(this, continuation);
        }
        Object obj3 = recommenderGetGenieDayDataUseCaseImpl$invoke$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i4 = recommenderGetGenieDayDataUseCaseImpl$invoke$1.label;
        try {
            if (i4 == 0) {
                ResultKt.throwOnFailure(obj3);
                Result.Companion companion = Result.Companion;
                String loggedInUserSwid = LoginExtensionsKt.getLoggedInUserSwid(this.authenticationManager);
                RecommenderGuestAffiliationRepository recommenderGuestAffiliationRepository = this.guestAffiliationRepository;
                recommenderGetGenieDayDataUseCaseImpl$invoke$1.L$0 = str;
                recommenderGetGenieDayDataUseCaseImpl$invoke$1.L$1 = loggedInUserSwid;
                recommenderGetGenieDayDataUseCaseImpl$invoke$1.Z$0 = z;
                i = 0;
                recommenderGetGenieDayDataUseCaseImpl$invoke$1.I$0 = 0;
                recommenderGetGenieDayDataUseCaseImpl$invoke$1.label = 1;
                Object objMo282getAllgIAlus = recommenderGuestAffiliationRepository.mo282getAllgIAlus(loggedInUserSwid, recommenderGetGenieDayDataUseCaseImpl$invoke$1);
                if (objMo282getAllgIAlus != coroutine_suspended) {
                    str2 = loggedInUserSwid;
                    obj = objMo282getAllgIAlus;
                }
                return coroutine_suspended;
            }
            if (i4 == 1) {
                int i5 = recommenderGetGenieDayDataUseCaseImpl$invoke$1.I$0;
                boolean z3 = recommenderGetGenieDayDataUseCaseImpl$invoke$1.Z$0;
                str2 = (String) recommenderGetGenieDayDataUseCaseImpl$invoke$1.L$1;
                String str6 = (String) recommenderGetGenieDayDataUseCaseImpl$invoke$1.L$0;
                ResultKt.throwOnFailure(obj3);
                obj = ((Result) obj3).unbox-impl();
                i = i5;
                z = z3;
                str = str6;
            } else if (i4 == 2) {
                i2 = recommenderGetGenieDayDataUseCaseImpl$invoke$1.I$0;
                z2 = recommenderGetGenieDayDataUseCaseImpl$invoke$1.Z$0;
                list = (List) recommenderGetGenieDayDataUseCaseImpl$invoke$1.L$2;
                str3 = (String) recommenderGetGenieDayDataUseCaseImpl$invoke$1.L$1;
                str4 = (String) recommenderGetGenieDayDataUseCaseImpl$invoke$1.L$0;
                ResultKt.throwOnFailure(obj3);
                obj2 = ((Result) obj3).unbox-impl();
                th = Result.exceptionOrNull-impl(obj2);
                if (th != null) {
                    this.crashHelper.recordHandledException(ThrowableExtensionsKt.asException(th));
                }
                if (Result.isFailure-impl(obj2)) {
                    obj2 = null;
                }
                List list2 = (List) obj2;
                RecommenderGenieDayRepository recommenderGenieDayRepository = this.genieDayRepository;
                if (str3 == null) {
                    str5 = "";
                } else {
                    str5 = str3;
                }
                RecommenderMyDayDataParams recommenderMyDayDataParams = new RecommenderMyDayDataParams(str5, str4, list, list2);
                recommenderGetGenieDayDataUseCaseImpl$invoke$1.L$0 = SpillingKt.nullOutSpilledVariable(str4);
                recommenderGetGenieDayDataUseCaseImpl$invoke$1.L$1 = SpillingKt.nullOutSpilledVariable(str3);
                recommenderGetGenieDayDataUseCaseImpl$invoke$1.L$2 = SpillingKt.nullOutSpilledVariable(list2);
                recommenderGetGenieDayDataUseCaseImpl$invoke$1.L$3 = SpillingKt.nullOutSpilledVariable(list);
                recommenderGetGenieDayDataUseCaseImpl$invoke$1.Z$0 = z2;
                recommenderGetGenieDayDataUseCaseImpl$invoke$1.I$0 = i2;
                recommenderGetGenieDayDataUseCaseImpl$invoke$1.label = 3;
                objMo260get0E7RQCE = recommenderGenieDayRepository.mo260get0E7RQCE(recommenderMyDayDataParams, z2, recommenderGetGenieDayDataUseCaseImpl$invoke$1);
            } else {
                if (i4 != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj3);
                objMo260get0E7RQCE = ((Result) obj3).unbox-impl();
            }
            ResultKt.throwOnFailure(objMo260get0E7RQCE);
            return Result.constructor-impl((RecommenderGenieDay) objMo260get0E7RQCE);
            ResultKt.throwOnFailure(obj);
            List list3 = (List) obj;
            RecommenderLocationRegionRepository recommenderLocationRegionRepository = this.locationRegionRepository;
            recommenderGetGenieDayDataUseCaseImpl$invoke$1.L$0 = str;
            recommenderGetGenieDayDataUseCaseImpl$invoke$1.L$1 = str2;
            recommenderGetGenieDayDataUseCaseImpl$invoke$1.L$2 = list3;
            recommenderGetGenieDayDataUseCaseImpl$invoke$1.Z$0 = z;
            recommenderGetGenieDayDataUseCaseImpl$invoke$1.I$0 = i;
            recommenderGetGenieDayDataUseCaseImpl$invoke$1.label = 2;
            Object objMo298getAllIoAF18A = recommenderLocationRegionRepository.mo298getAllIoAF18A(recommenderGetGenieDayDataUseCaseImpl$invoke$1);
            if (objMo298getAllIoAF18A != coroutine_suspended) {
                String str7 = str2;
                list = list3;
                obj2 = objMo298getAllIoAF18A;
                str3 = str7;
                str4 = str;
                z2 = z;
                i2 = i;
                th = Result.exceptionOrNull-impl(obj2);
                if (th != null) {
                    this.crashHelper.recordHandledException(ThrowableExtensionsKt.asException(th));
                }
                if (Result.isFailure-impl(obj2)) {
                    obj2 = null;
                }
                List list4 = (List) obj2;
                RecommenderGenieDayRepository recommenderGenieDayRepository2 = this.genieDayRepository;
                if (str3 == null) {
                    str5 = "";
                } else {
                    str5 = str3;
                }
                RecommenderMyDayDataParams recommenderMyDayDataParams2 = new RecommenderMyDayDataParams(str5, str4, list, list4);
                recommenderGetGenieDayDataUseCaseImpl$invoke$1.L$0 = SpillingKt.nullOutSpilledVariable(str4);
                recommenderGetGenieDayDataUseCaseImpl$invoke$1.L$1 = SpillingKt.nullOutSpilledVariable(str3);
                recommenderGetGenieDayDataUseCaseImpl$invoke$1.L$2 = SpillingKt.nullOutSpilledVariable(list4);
                recommenderGetGenieDayDataUseCaseImpl$invoke$1.L$3 = SpillingKt.nullOutSpilledVariable(list);
                recommenderGetGenieDayDataUseCaseImpl$invoke$1.Z$0 = z2;
                recommenderGetGenieDayDataUseCaseImpl$invoke$1.I$0 = i2;
                recommenderGetGenieDayDataUseCaseImpl$invoke$1.label = 3;
                objMo260get0E7RQCE = recommenderGenieDayRepository2.mo260get0E7RQCE(recommenderMyDayDataParams2, z2, recommenderGetGenieDayDataUseCaseImpl$invoke$1);
            }
            return coroutine_suspended;
        } catch (Throwable th2) {
            Result.Companion companion2 = Result.Companion;
            return Result.constructor-impl(ResultKt.createFailure(th2));
        }
    }
}
