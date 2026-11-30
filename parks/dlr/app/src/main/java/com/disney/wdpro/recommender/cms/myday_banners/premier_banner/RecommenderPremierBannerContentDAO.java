package com.disney.wdpro.recommender.cms.myday_banners.premier_banner;

import com.disney.wdpro.ma.support.core.mappers.ModelMapper;
import com.disney.wdpro.recommender.cms.database.dto.model.MyDayBannersData;
import com.disney.wdpro.recommender.cms.database.dto.model.PremierCommonData;
import com.disney.wdpro.recommender.cms.myday_banners.RecommenderMyDayBannersContentRepository;
import com.disney.wdpro.recommender.cms.myday_banners.RecommenderPremierCommonContentRepository;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes23.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\u0018\u00002\u00020\u0001B-\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ&\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00070\r2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0011H\u0096@¢\u0006\u0004\b\u0012\u0010\u0013R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0014"}, d2 = {"Lcom/disney/wdpro/recommender/cms/myday_banners/premier_banner/RecommenderPremierBannerContentDAO;", "Lcom/disney/wdpro/recommender/cms/myday_banners/premier_banner/RecommenderPremierBannerContentRepository;", "myDayBannersContentRepository", "Lcom/disney/wdpro/recommender/cms/myday_banners/RecommenderMyDayBannersContentRepository;", "mapper", "Lcom/disney/wdpro/ma/support/core/mappers/ModelMapper;", "Lcom/disney/wdpro/recommender/cms/myday_banners/premier_banner/RecommenderPremierBannerContentMapper$InputPremierPassBanner;", "Lcom/disney/wdpro/recommender/cms/myday_banners/premier_banner/RecommenderPremierBannerSectionContent;", "premierCommonContentRepository", "Lcom/disney/wdpro/recommender/cms/myday_banners/RecommenderPremierCommonContentRepository;", "<init>", "(Lcom/disney/wdpro/recommender/cms/myday_banners/RecommenderMyDayBannersContentRepository;Lcom/disney/wdpro/ma/support/core/mappers/ModelMapper;Lcom/disney/wdpro/recommender/cms/myday_banners/RecommenderPremierCommonContentRepository;)V", "getPremierBannerData", "Lkotlin/Result;", "productContentId", "", "isDayOf", "", "getPremierBannerData-0E7RQCE", "(Ljava/lang/String;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "recommender-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class RecommenderPremierBannerContentDAO implements RecommenderPremierBannerContentRepository {

    @NotNull
    private final ModelMapper<RecommenderPremierBannerContentMapper.InputPremierPassBanner, RecommenderPremierBannerSectionContent> mapper;

    @NotNull
    private final RecommenderMyDayBannersContentRepository myDayBannersContentRepository;

    @NotNull
    private final RecommenderPremierCommonContentRepository premierCommonContentRepository;

    @Inject
    public RecommenderPremierBannerContentDAO(@NotNull RecommenderMyDayBannersContentRepository recommenderMyDayBannersContentRepository, @NotNull ModelMapper<RecommenderPremierBannerContentMapper.InputPremierPassBanner, RecommenderPremierBannerSectionContent> modelMapper, @NotNull RecommenderPremierCommonContentRepository recommenderPremierCommonContentRepository) {
        Intrinsics.checkNotNullParameter(recommenderMyDayBannersContentRepository, "myDayBannersContentRepository");
        Intrinsics.checkNotNullParameter(modelMapper, "mapper");
        Intrinsics.checkNotNullParameter(recommenderPremierCommonContentRepository, "premierCommonContentRepository");
        this.myDayBannersContentRepository = recommenderMyDayBannersContentRepository;
        this.mapper = modelMapper;
        this.premierCommonContentRepository = recommenderPremierCommonContentRepository;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // com.disney.wdpro.recommender.cms.myday_banners.premier_banner.RecommenderPremierBannerContentRepository
    @Nullable
    /* JADX INFO: renamed from: getPremierBannerData-0E7RQCE, reason: not valid java name */
    public Object mo16getPremierBannerData0E7RQCE(@NotNull String str, boolean z, @NotNull Continuation<? super Result<RecommenderPremierBannerSectionContent>> continuation) {
        RecommenderPremierBannerContentDAO$getPremierBannerData$1 recommenderPremierBannerContentDAO$getPremierBannerData$1;
        int i;
        Object objMo7getMyDayBannersContentIoAF18A;
        RecommenderPremierBannerContentDAO recommenderPremierBannerContentDAO;
        boolean z2;
        String str2;
        MyDayBannersData myDayBannersData;
        Object obj;
        if (continuation instanceof RecommenderPremierBannerContentDAO$getPremierBannerData$1) {
            recommenderPremierBannerContentDAO$getPremierBannerData$1 = (RecommenderPremierBannerContentDAO$getPremierBannerData$1) continuation;
            int i2 = recommenderPremierBannerContentDAO$getPremierBannerData$1.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                recommenderPremierBannerContentDAO$getPremierBannerData$1.label = i2 - Integer.MIN_VALUE;
            } else {
                recommenderPremierBannerContentDAO$getPremierBannerData$1 = new RecommenderPremierBannerContentDAO$getPremierBannerData$1(this, continuation);
            }
        } else {
            recommenderPremierBannerContentDAO$getPremierBannerData$1 = new RecommenderPremierBannerContentDAO$getPremierBannerData$1(this, continuation);
        }
        Object obj2 = recommenderPremierBannerContentDAO$getPremierBannerData$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i3 = recommenderPremierBannerContentDAO$getPremierBannerData$1.label;
        try {
            if (i3 == 0) {
                ResultKt.throwOnFailure(obj2);
                Result.Companion companion = Result.Companion;
                RecommenderMyDayBannersContentRepository recommenderMyDayBannersContentRepository = this.myDayBannersContentRepository;
                recommenderPremierBannerContentDAO$getPremierBannerData$1.L$0 = str;
                recommenderPremierBannerContentDAO$getPremierBannerData$1.L$1 = this;
                recommenderPremierBannerContentDAO$getPremierBannerData$1.Z$0 = z;
                i = 0;
                recommenderPremierBannerContentDAO$getPremierBannerData$1.I$0 = 0;
                recommenderPremierBannerContentDAO$getPremierBannerData$1.label = 1;
                objMo7getMyDayBannersContentIoAF18A = recommenderMyDayBannersContentRepository.mo7getMyDayBannersContentIoAF18A(recommenderPremierBannerContentDAO$getPremierBannerData$1);
                if (objMo7getMyDayBannersContentIoAF18A == coroutine_suspended) {
                }
                return coroutine_suspended;
            }
            if (i3 == 1) {
                int i4 = recommenderPremierBannerContentDAO$getPremierBannerData$1.I$0;
                z = recommenderPremierBannerContentDAO$getPremierBannerData$1.Z$0;
                RecommenderPremierBannerContentDAO recommenderPremierBannerContentDAO2 = (RecommenderPremierBannerContentDAO) recommenderPremierBannerContentDAO$getPremierBannerData$1.L$1;
                String str3 = (String) recommenderPremierBannerContentDAO$getPremierBannerData$1.L$0;
                ResultKt.throwOnFailure(obj2);
                objMo7getMyDayBannersContentIoAF18A = ((Result) obj2).unbox-impl();
                i = i4;
                this = recommenderPremierBannerContentDAO2;
                str = str3;
            } else {
                if (i3 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                z2 = recommenderPremierBannerContentDAO$getPremierBannerData$1.Z$0;
                myDayBannersData = (MyDayBannersData) recommenderPremierBannerContentDAO$getPremierBannerData$1.L$2;
                recommenderPremierBannerContentDAO = (RecommenderPremierBannerContentDAO) recommenderPremierBannerContentDAO$getPremierBannerData$1.L$1;
                str2 = (String) recommenderPremierBannerContentDAO$getPremierBannerData$1.L$0;
                ResultKt.throwOnFailure(obj2);
                obj = ((Result) obj2).unbox-impl();
            }
            ResultKt.throwOnFailure(obj);
            return Result.constructor-impl((RecommenderPremierBannerSectionContent) recommenderPremierBannerContentDAO.mapper.map(new RecommenderPremierBannerContentMapper.InputPremierPassBanner(myDayBannersData, z2, str2, (PremierCommonData) obj)));
            ResultKt.throwOnFailure(objMo7getMyDayBannersContentIoAF18A);
            MyDayBannersData myDayBannersData2 = (MyDayBannersData) objMo7getMyDayBannersContentIoAF18A;
            RecommenderPremierCommonContentRepository recommenderPremierCommonContentRepository = this.premierCommonContentRepository;
            recommenderPremierBannerContentDAO$getPremierBannerData$1.L$0 = str;
            recommenderPremierBannerContentDAO$getPremierBannerData$1.L$1 = this;
            recommenderPremierBannerContentDAO$getPremierBannerData$1.L$2 = myDayBannersData2;
            recommenderPremierBannerContentDAO$getPremierBannerData$1.Z$0 = z;
            recommenderPremierBannerContentDAO$getPremierBannerData$1.I$0 = i;
            recommenderPremierBannerContentDAO$getPremierBannerData$1.label = 2;
            Object objMo11getPremierCommonContentIoAF18A = recommenderPremierCommonContentRepository.mo11getPremierCommonContentIoAF18A(recommenderPremierBannerContentDAO$getPremierBannerData$1);
            if (objMo11getPremierCommonContentIoAF18A != coroutine_suspended) {
                boolean z3 = z;
                recommenderPremierBannerContentDAO = this;
                z2 = z3;
                str2 = str;
                myDayBannersData = myDayBannersData2;
                obj = objMo11getPremierCommonContentIoAF18A;
                ResultKt.throwOnFailure(obj);
                return Result.constructor-impl((RecommenderPremierBannerSectionContent) recommenderPremierBannerContentDAO.mapper.map(new RecommenderPremierBannerContentMapper.InputPremierPassBanner(myDayBannersData, z2, str2, (PremierCommonData) obj)));
            }
            return coroutine_suspended;
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            return Result.constructor-impl(ResultKt.createFailure(th));
        }
    }
}
