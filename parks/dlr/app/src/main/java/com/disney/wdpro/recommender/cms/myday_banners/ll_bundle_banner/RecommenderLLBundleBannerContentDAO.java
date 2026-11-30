package com.disney.wdpro.recommender.cms.myday_banners.ll_bundle_banner;

import com.disney.wdpro.ma.support.core.common.TextWithAccessibility;
import com.disney.wdpro.ma.support.core.mappers.ModelMapper;
import com.disney.wdpro.ma.support.facility.MAFacilityRepository;
import com.disney.wdpro.recommender.cms.RecommenderCMSException;
import com.disney.wdpro.recommender.cms.database.dto.model.MyDayBannersData;
import com.disney.wdpro.recommender.cms.database.dto.model.PreArrivalCommonData;
import com.disney.wdpro.recommender.cms.myday_banners.RecommenderMyDayBannersContentRepository;
import com.disney.wdpro.recommender.cms.myday_banners.RecommenderPreArrivalCommonContentRepository;
import com.disney.wdpro.recommender.core.themer.RecommenderThemerConstants;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes23.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\u0018\u00002\u00020\u0001B5\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b¢\u0006\u0004\b\f\u0010\rJ@\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00070\u000f2\u0006\u0010\u0010\u001a\u00020\u00112\u000e\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u00112\u0006\u0010\u0015\u001a\u00020\u0016H\u0096@¢\u0006\u0004\b\u0017\u0010\u0018R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0019"}, d2 = {"Lcom/disney/wdpro/recommender/cms/myday_banners/ll_bundle_banner/RecommenderLLBundleBannerContentDAO;", "Lcom/disney/wdpro/recommender/cms/myday_banners/ll_bundle_banner/RecommenderLLBundleBannerContentRepository;", "maFacilityRepository", "Lcom/disney/wdpro/ma/support/facility/MAFacilityRepository;", "mapper", "Lcom/disney/wdpro/ma/support/core/mappers/ModelMapper;", "Lcom/disney/wdpro/recommender/cms/myday_banners/ll_bundle_banner/RecommenderLLBundleBannerContentMapper$InputLLBundleBanner;", "Lcom/disney/wdpro/recommender/cms/myday_banners/ll_bundle_banner/RecommenderLLBundleBannerSectionContent;", "myDayBannersContentRepository", "Lcom/disney/wdpro/recommender/cms/myday_banners/RecommenderMyDayBannersContentRepository;", "preArrivalCommonContentRepository", "Lcom/disney/wdpro/recommender/cms/myday_banners/RecommenderPreArrivalCommonContentRepository;", "<init>", "(Lcom/disney/wdpro/ma/support/facility/MAFacilityRepository;Lcom/disney/wdpro/ma/support/core/mappers/ModelMapper;Lcom/disney/wdpro/recommender/cms/myday_banners/RecommenderMyDayBannersContentRepository;Lcom/disney/wdpro/recommender/cms/myday_banners/RecommenderPreArrivalCommonContentRepository;)V", "getLLBundleBannerData", "Lkotlin/Result;", RecommenderThemerConstants.TYPE, "", "facilityId", "", "productContentId", "isDayOf", "", "getLLBundleBannerData-yxL6bBk", "(Ljava/lang/String;Ljava/util/List;Ljava/lang/String;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "recommender-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nRecommenderLLBundleBannerContentDAO.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RecommenderLLBundleBannerContentDAO.kt\ncom/disney/wdpro/recommender/cms/myday_banners/ll_bundle_banner/RecommenderLLBundleBannerContentDAO\n+ 2 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n+ 3 Result.kt\ncom/disney/wdpro/ma/support/core/result/ResultKt\n*L\n1#1,101:1\n216#2:102\n216#2,2:103\n217#2:105\n216#2:106\n216#2,2:107\n217#2:109\n216#2,2:110\n216#2:112\n216#2,2:113\n217#2:115\n62#3,2:116\n*S KotlinDebug\n*F\n+ 1 RecommenderLLBundleBannerContentDAO.kt\ncom/disney/wdpro/recommender/cms/myday_banners/ll_bundle_banner/RecommenderLLBundleBannerContentDAO\n*L\n40#1:102\n41#1:103,2\n40#1:105\n46#1:106\n47#1:107,2\n46#1:109\n52#1:110,2\n56#1:112\n57#1:113,2\n56#1:115\n66#1:116,2\n*E\n"})
public final class RecommenderLLBundleBannerContentDAO implements RecommenderLLBundleBannerContentRepository {

    @NotNull
    private final MAFacilityRepository maFacilityRepository;

    @NotNull
    private final ModelMapper<RecommenderLLBundleBannerContentMapper.InputLLBundleBanner, RecommenderLLBundleBannerSectionContent> mapper;

    @NotNull
    private final RecommenderMyDayBannersContentRepository myDayBannersContentRepository;

    @NotNull
    private final RecommenderPreArrivalCommonContentRepository preArrivalCommonContentRepository;

    @Inject
    public RecommenderLLBundleBannerContentDAO(@NotNull MAFacilityRepository mAFacilityRepository, @NotNull ModelMapper<RecommenderLLBundleBannerContentMapper.InputLLBundleBanner, RecommenderLLBundleBannerSectionContent> modelMapper, @NotNull RecommenderMyDayBannersContentRepository recommenderMyDayBannersContentRepository, @NotNull RecommenderPreArrivalCommonContentRepository recommenderPreArrivalCommonContentRepository) {
        Intrinsics.checkNotNullParameter(mAFacilityRepository, "maFacilityRepository");
        Intrinsics.checkNotNullParameter(modelMapper, "mapper");
        Intrinsics.checkNotNullParameter(recommenderMyDayBannersContentRepository, "myDayBannersContentRepository");
        Intrinsics.checkNotNullParameter(recommenderPreArrivalCommonContentRepository, "preArrivalCommonContentRepository");
        this.maFacilityRepository = mAFacilityRepository;
        this.mapper = modelMapper;
        this.myDayBannersContentRepository = recommenderMyDayBannersContentRepository;
        this.preArrivalCommonContentRepository = recommenderPreArrivalCommonContentRepository;
    }

    /* JADX WARN: Code duplicated, block: B:106:0x0384  */
    /* JADX WARN: Code duplicated, block: B:108:0x038d  */
    /* JADX WARN: Code duplicated, block: B:111:0x03a3 A[Catch: all -> 0x03d8, TryCatch #0 {all -> 0x03d8, blocks: (B:14:0x0069, B:89:0x034e, B:91:0x0359, B:93:0x035f, B:95:0x0367, B:97:0x036d, B:101:0x0378, B:105:0x0380, B:109:0x0395, B:111:0x03a3, B:113:0x03ac, B:115:0x03b2, B:117:0x03ca, B:118:0x03d7, B:19:0x00be, B:79:0x02ce, B:81:0x02d6, B:85:0x0305, B:22:0x00eb, B:29:0x0122, B:31:0x012d, B:34:0x0136, B:37:0x013f, B:40:0x0148, B:42:0x014f, B:44:0x0162, B:45:0x016a, B:47:0x0170, B:48:0x0184, B:50:0x018a, B:53:0x01b2, B:54:0x01ba, B:56:0x01c0, B:57:0x01d4, B:59:0x01da, B:61:0x01fe, B:62:0x0206, B:64:0x020c, B:66:0x022a, B:67:0x0232, B:69:0x0238, B:70:0x024c, B:72:0x0252, B:73:0x0274, B:75:0x027b, B:25:0x00fe), top: B:122:0x0027 }] */
    /* JADX WARN: Code duplicated, block: B:113:0x03ac A[Catch: all -> 0x03d8, TryCatch #0 {all -> 0x03d8, blocks: (B:14:0x0069, B:89:0x034e, B:91:0x0359, B:93:0x035f, B:95:0x0367, B:97:0x036d, B:101:0x0378, B:105:0x0380, B:109:0x0395, B:111:0x03a3, B:113:0x03ac, B:115:0x03b2, B:117:0x03ca, B:118:0x03d7, B:19:0x00be, B:79:0x02ce, B:81:0x02d6, B:85:0x0305, B:22:0x00eb, B:29:0x0122, B:31:0x012d, B:34:0x0136, B:37:0x013f, B:40:0x0148, B:42:0x014f, B:44:0x0162, B:45:0x016a, B:47:0x0170, B:48:0x0184, B:50:0x018a, B:53:0x01b2, B:54:0x01ba, B:56:0x01c0, B:57:0x01d4, B:59:0x01da, B:61:0x01fe, B:62:0x0206, B:64:0x020c, B:66:0x022a, B:67:0x0232, B:69:0x0238, B:70:0x024c, B:72:0x0252, B:73:0x0274, B:75:0x027b, B:25:0x00fe), top: B:122:0x0027 }] */
    /* JADX WARN: Code duplicated, block: B:114:0x03b1  */
    /* JADX WARN: Code duplicated, block: B:117:0x03ca A[Catch: all -> 0x03d8, TryCatch #0 {all -> 0x03d8, blocks: (B:14:0x0069, B:89:0x034e, B:91:0x0359, B:93:0x035f, B:95:0x0367, B:97:0x036d, B:101:0x0378, B:105:0x0380, B:109:0x0395, B:111:0x03a3, B:113:0x03ac, B:115:0x03b2, B:117:0x03ca, B:118:0x03d7, B:19:0x00be, B:79:0x02ce, B:81:0x02d6, B:85:0x0305, B:22:0x00eb, B:29:0x0122, B:31:0x012d, B:34:0x0136, B:37:0x013f, B:40:0x0148, B:42:0x014f, B:44:0x0162, B:45:0x016a, B:47:0x0170, B:48:0x0184, B:50:0x018a, B:53:0x01b2, B:54:0x01ba, B:56:0x01c0, B:57:0x01d4, B:59:0x01da, B:61:0x01fe, B:62:0x0206, B:64:0x020c, B:66:0x022a, B:67:0x0232, B:69:0x0238, B:70:0x024c, B:72:0x0252, B:73:0x0274, B:75:0x027b, B:25:0x00fe), top: B:122:0x0027 }] */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Code duplicated, block: B:81:0x02d6 A[Catch: all -> 0x03d8, TryCatch #0 {all -> 0x03d8, blocks: (B:14:0x0069, B:89:0x034e, B:91:0x0359, B:93:0x035f, B:95:0x0367, B:97:0x036d, B:101:0x0378, B:105:0x0380, B:109:0x0395, B:111:0x03a3, B:113:0x03ac, B:115:0x03b2, B:117:0x03ca, B:118:0x03d7, B:19:0x00be, B:79:0x02ce, B:81:0x02d6, B:85:0x0305, B:22:0x00eb, B:29:0x0122, B:31:0x012d, B:34:0x0136, B:37:0x013f, B:40:0x0148, B:42:0x014f, B:44:0x0162, B:45:0x016a, B:47:0x0170, B:48:0x0184, B:50:0x018a, B:53:0x01b2, B:54:0x01ba, B:56:0x01c0, B:57:0x01d4, B:59:0x01da, B:61:0x01fe, B:62:0x0206, B:64:0x020c, B:66:0x022a, B:67:0x0232, B:69:0x0238, B:70:0x024c, B:72:0x0252, B:73:0x0274, B:75:0x027b, B:25:0x00fe), top: B:122:0x0027 }] */
    /* JADX WARN: Code duplicated, block: B:85:0x0305 A[Catch: all -> 0x03d8, TryCatch #0 {all -> 0x03d8, blocks: (B:14:0x0069, B:89:0x034e, B:91:0x0359, B:93:0x035f, B:95:0x0367, B:97:0x036d, B:101:0x0378, B:105:0x0380, B:109:0x0395, B:111:0x03a3, B:113:0x03ac, B:115:0x03b2, B:117:0x03ca, B:118:0x03d7, B:19:0x00be, B:79:0x02ce, B:81:0x02d6, B:85:0x0305, B:22:0x00eb, B:29:0x0122, B:31:0x012d, B:34:0x0136, B:37:0x013f, B:40:0x0148, B:42:0x014f, B:44:0x0162, B:45:0x016a, B:47:0x0170, B:48:0x0184, B:50:0x018a, B:53:0x01b2, B:54:0x01ba, B:56:0x01c0, B:57:0x01d4, B:59:0x01da, B:61:0x01fe, B:62:0x0206, B:64:0x020c, B:66:0x022a, B:67:0x0232, B:69:0x0238, B:70:0x024c, B:72:0x0252, B:73:0x0274, B:75:0x027b, B:25:0x00fe), top: B:122:0x0027 }] */
    /* JADX WARN: Code duplicated, block: B:88:0x0349  */
    /* JADX WARN: Code duplicated, block: B:91:0x0359 A[Catch: all -> 0x03d8, TryCatch #0 {all -> 0x03d8, blocks: (B:14:0x0069, B:89:0x034e, B:91:0x0359, B:93:0x035f, B:95:0x0367, B:97:0x036d, B:101:0x0378, B:105:0x0380, B:109:0x0395, B:111:0x03a3, B:113:0x03ac, B:115:0x03b2, B:117:0x03ca, B:118:0x03d7, B:19:0x00be, B:79:0x02ce, B:81:0x02d6, B:85:0x0305, B:22:0x00eb, B:29:0x0122, B:31:0x012d, B:34:0x0136, B:37:0x013f, B:40:0x0148, B:42:0x014f, B:44:0x0162, B:45:0x016a, B:47:0x0170, B:48:0x0184, B:50:0x018a, B:53:0x01b2, B:54:0x01ba, B:56:0x01c0, B:57:0x01d4, B:59:0x01da, B:61:0x01fe, B:62:0x0206, B:64:0x020c, B:66:0x022a, B:67:0x0232, B:69:0x0238, B:70:0x024c, B:72:0x0252, B:73:0x0274, B:75:0x027b, B:25:0x00fe), top: B:122:0x0027 }] */
    @Override // com.disney.wdpro.recommender.cms.myday_banners.ll_bundle_banner.RecommenderLLBundleBannerContentRepository
    @Nullable
    /* JADX INFO: renamed from: getLLBundleBannerData-yxL6bBk, reason: not valid java name */
    public Object mo13getLLBundleBannerDatayxL6bBk(@NotNull String str, @Nullable List<String> list, @Nullable String str2, boolean z, @NotNull Continuation<? super Result<RecommenderLLBundleBannerSectionContent>> continuation) {
        RecommenderLLBundleBannerContentDAO$getLLBundleBannerData$1 recommenderLLBundleBannerContentDAO$getLLBundleBannerData$1;
        String str3;
        List<String> list2;
        boolean z2;
        int i;
        Object objMo7getMyDayBannersContentIoAF18A;
        String str4;
        MyDayBannersData.MultiPass multiPass;
        Map linkedHashMap;
        Map linkedHashMap2;
        Ref.ObjectRef objectRef;
        Map<String, Map<String, MyDayBannersData.LLBundleBannerDetailsData>> map;
        Map map2;
        Map<String, Map<String, MyDayBannersData.LLBundleBannerDetailsData>> map3;
        Map<String, Map<String, MyDayBannersData.LLBundleBannerDetailsData>> map4;
        String str5;
        Map map5;
        RecommenderLLBundleBannerContentDAO recommenderLLBundleBannerContentDAO;
        boolean z3;
        MyDayBannersData.MultiPass multiPass2;
        int i2;
        MyDayBannersData myDayBannersData;
        String str6;
        Map<String, MyDayBannersData.LLBundleBannerDetailsData> map6;
        Map<String, Map<String, MyDayBannersData.LLBundleBannerDetailsData>> map7;
        Map map8;
        Map map9;
        MyDayBannersData myDayBannersData2;
        boolean z4;
        RecommenderLLBundleBannerContentDAO recommenderLLBundleBannerContentDAO2;
        String str7;
        boolean z5;
        MyDayBannersData myDayBannersData3;
        String str8;
        TextWithAccessibility textWithAccessibility;
        String str9;
        Object objMo9getPreArrivalCommonContentIoAF18A;
        Map map10;
        Ref.ObjectRef objectRef2;
        MyDayBannersData.MultiPass multiPass3;
        com.disney.wdpro.ma.support.core.result.Result.Success success;
        MyDayBannersData.LLBundleBannerDetailsData lLBundleBannerDetailsData;
        MyDayBannersData.LLBundleBannerDetailsData lLBundleBannerDetailsData2;
        MyDayBannersData.MultiPass multiPass4;
        MyDayBannersData.Heading heading;
        PreArrivalCommonData.ProductTitle productTitle;
        TextWithAccessibility textWithAccessibility2;
        Map<String, PreArrivalCommonData.Title> multiPass5;
        PreArrivalCommonData.Title title;
        PreArrivalCommonData.TextWithAccessibility title2;
        RecommenderLLBundleBannerContentDAO recommenderLLBundleBannerContentDAO3 = this;
        if (continuation instanceof RecommenderLLBundleBannerContentDAO$getLLBundleBannerData$1) {
            recommenderLLBundleBannerContentDAO$getLLBundleBannerData$1 = (RecommenderLLBundleBannerContentDAO$getLLBundleBannerData$1) continuation;
            int i3 = recommenderLLBundleBannerContentDAO$getLLBundleBannerData$1.label;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                recommenderLLBundleBannerContentDAO$getLLBundleBannerData$1.label = i3 - Integer.MIN_VALUE;
            } else {
                recommenderLLBundleBannerContentDAO$getLLBundleBannerData$1 = new RecommenderLLBundleBannerContentDAO$getLLBundleBannerData$1(recommenderLLBundleBannerContentDAO3, continuation);
            }
        } else {
            recommenderLLBundleBannerContentDAO$getLLBundleBannerData$1 = new RecommenderLLBundleBannerContentDAO$getLLBundleBannerData$1(recommenderLLBundleBannerContentDAO3, continuation);
        }
        Object obj = recommenderLLBundleBannerContentDAO$getLLBundleBannerData$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i4 = recommenderLLBundleBannerContentDAO$getLLBundleBannerData$1.label;
        try {
            if (i4 == 0) {
                ResultKt.throwOnFailure(obj);
                Result.Companion companion = Result.Companion;
                RecommenderMyDayBannersContentRepository recommenderMyDayBannersContentRepository = recommenderLLBundleBannerContentDAO3.myDayBannersContentRepository;
                str3 = str;
                recommenderLLBundleBannerContentDAO$getLLBundleBannerData$1.L$0 = str3;
                list2 = list;
                recommenderLLBundleBannerContentDAO$getLLBundleBannerData$1.L$1 = list2;
                recommenderLLBundleBannerContentDAO$getLLBundleBannerData$1.L$2 = str2;
                recommenderLLBundleBannerContentDAO$getLLBundleBannerData$1.L$3 = recommenderLLBundleBannerContentDAO3;
                z2 = z;
                recommenderLLBundleBannerContentDAO$getLLBundleBannerData$1.Z$0 = z2;
                i = 0;
                recommenderLLBundleBannerContentDAO$getLLBundleBannerData$1.I$0 = 0;
                recommenderLLBundleBannerContentDAO$getLLBundleBannerData$1.label = 1;
                objMo7getMyDayBannersContentIoAF18A = recommenderMyDayBannersContentRepository.mo7getMyDayBannersContentIoAF18A(recommenderLLBundleBannerContentDAO$getLLBundleBannerData$1);
                if (objMo7getMyDayBannersContentIoAF18A != coroutine_suspended) {
                    str4 = str2;
                }
                return coroutine_suspended;
            }
            if (i4 == 1) {
                int i5 = recommenderLLBundleBannerContentDAO$getLLBundleBannerData$1.I$0;
                boolean z6 = recommenderLLBundleBannerContentDAO$getLLBundleBannerData$1.Z$0;
                RecommenderLLBundleBannerContentDAO recommenderLLBundleBannerContentDAO4 = (RecommenderLLBundleBannerContentDAO) recommenderLLBundleBannerContentDAO$getLLBundleBannerData$1.L$3;
                str4 = (String) recommenderLLBundleBannerContentDAO$getLLBundleBannerData$1.L$2;
                List<String> list3 = (List) recommenderLLBundleBannerContentDAO$getLLBundleBannerData$1.L$1;
                String str10 = (String) recommenderLLBundleBannerContentDAO$getLLBundleBannerData$1.L$0;
                ResultKt.throwOnFailure(obj);
                objMo7getMyDayBannersContentIoAF18A = ((Result) obj).unbox-impl();
                z2 = z6;
                str3 = str10;
                i = i5;
                recommenderLLBundleBannerContentDAO3 = recommenderLLBundleBannerContentDAO4;
                list2 = list3;
            } else {
                if (i4 == 2) {
                    int i6 = recommenderLLBundleBannerContentDAO$getLLBundleBannerData$1.I$0;
                    z4 = recommenderLLBundleBannerContentDAO$getLLBundleBannerData$1.Z$0;
                    Ref.ObjectRef objectRef3 = (Ref.ObjectRef) recommenderLLBundleBannerContentDAO$getLLBundleBannerData$1.L$13;
                    Map map11 = (Map) recommenderLLBundleBannerContentDAO$getLLBundleBannerData$1.L$12;
                    Map map12 = (Map) recommenderLLBundleBannerContentDAO$getLLBundleBannerData$1.L$11;
                    Map map13 = (Map) recommenderLLBundleBannerContentDAO$getLLBundleBannerData$1.L$10;
                    Map<String, Map<String, MyDayBannersData.LLBundleBannerDetailsData>> map14 = (Map) recommenderLLBundleBannerContentDAO$getLLBundleBannerData$1.L$9;
                    Map<String, MyDayBannersData.LLBundleBannerDetailsData> map15 = (Map) recommenderLLBundleBannerContentDAO$getLLBundleBannerData$1.L$8;
                    Map<String, Map<String, MyDayBannersData.LLBundleBannerDetailsData>> map16 = (Map) recommenderLLBundleBannerContentDAO$getLLBundleBannerData$1.L$7;
                    Map<String, Map<String, MyDayBannersData.LLBundleBannerDetailsData>> map17 = (Map) recommenderLLBundleBannerContentDAO$getLLBundleBannerData$1.L$6;
                    MyDayBannersData myDayBannersData4 = (MyDayBannersData) recommenderLLBundleBannerContentDAO$getLLBundleBannerData$1.L$5;
                    MyDayBannersData.MultiPass multiPass6 = (MyDayBannersData.MultiPass) recommenderLLBundleBannerContentDAO$getLLBundleBannerData$1.L$4;
                    RecommenderLLBundleBannerContentDAO recommenderLLBundleBannerContentDAO5 = (RecommenderLLBundleBannerContentDAO) recommenderLLBundleBannerContentDAO$getLLBundleBannerData$1.L$3;
                    String str11 = (String) recommenderLLBundleBannerContentDAO$getLLBundleBannerData$1.L$2;
                    List<String> list4 = (List) recommenderLLBundleBannerContentDAO$getLLBundleBannerData$1.L$1;
                    str7 = (String) recommenderLLBundleBannerContentDAO$getLLBundleBannerData$1.L$0;
                    ResultKt.throwOnFailure(obj);
                    map6 = map15;
                    map7 = map16;
                    map3 = map17;
                    objectRef = objectRef3;
                    map8 = map13;
                    map4 = map14;
                    str4 = str11;
                    linkedHashMap2 = map11;
                    map9 = map12;
                    i = i6;
                    myDayBannersData2 = myDayBannersData4;
                    recommenderLLBundleBannerContentDAO2 = recommenderLLBundleBannerContentDAO5;
                    multiPass = multiPass6;
                    list2 = list4;
                    success = (com.disney.wdpro.ma.support.core.result.Result) obj;
                    String str12 = str7;
                    if (success instanceof com.disney.wdpro.ma.support.core.result.Result.Success) {
                        objectRef.element = (List) success.getData();
                    }
                    RecommenderLLBundleBannerContentDAO recommenderLLBundleBannerContentDAO6 = recommenderLLBundleBannerContentDAO2;
                    multiPass2 = multiPass;
                    i2 = i;
                    myDayBannersData = myDayBannersData2;
                    linkedHashMap = map9;
                    recommenderLLBundleBannerContentDAO = recommenderLLBundleBannerContentDAO6;
                    str6 = str12;
                    z3 = z4;
                    map2 = linkedHashMap2;
                    str5 = str4;
                    map5 = map8;
                    map = map7;
                    if (str5 != null) {
                        List<String> list5 = list2;
                        RecommenderPreArrivalCommonContentRepository recommenderPreArrivalCommonContentRepository = recommenderLLBundleBannerContentDAO.preArrivalCommonContentRepository;
                        recommenderLLBundleBannerContentDAO$getLLBundleBannerData$1.L$0 = str6;
                        str9 = str6;
                        recommenderLLBundleBannerContentDAO$getLLBundleBannerData$1.L$1 = SpillingKt.nullOutSpilledVariable(list5);
                        recommenderLLBundleBannerContentDAO$getLLBundleBannerData$1.L$2 = str5;
                        recommenderLLBundleBannerContentDAO$getLLBundleBannerData$1.L$3 = recommenderLLBundleBannerContentDAO;
                        recommenderLLBundleBannerContentDAO$getLLBundleBannerData$1.L$4 = multiPass2;
                        recommenderLLBundleBannerContentDAO$getLLBundleBannerData$1.L$5 = myDayBannersData;
                        recommenderLLBundleBannerContentDAO$getLLBundleBannerData$1.L$6 = SpillingKt.nullOutSpilledVariable(map3);
                        recommenderLLBundleBannerContentDAO$getLLBundleBannerData$1.L$7 = SpillingKt.nullOutSpilledVariable(map);
                        recommenderLLBundleBannerContentDAO$getLLBundleBannerData$1.L$8 = SpillingKt.nullOutSpilledVariable(map6);
                        recommenderLLBundleBannerContentDAO$getLLBundleBannerData$1.L$9 = SpillingKt.nullOutSpilledVariable(map4);
                        recommenderLLBundleBannerContentDAO$getLLBundleBannerData$1.L$10 = map5;
                        recommenderLLBundleBannerContentDAO$getLLBundleBannerData$1.L$11 = linkedHashMap;
                        recommenderLLBundleBannerContentDAO$getLLBundleBannerData$1.L$12 = map2;
                        recommenderLLBundleBannerContentDAO$getLLBundleBannerData$1.L$13 = objectRef;
                        recommenderLLBundleBannerContentDAO$getLLBundleBannerData$1.Z$0 = z3;
                        recommenderLLBundleBannerContentDAO$getLLBundleBannerData$1.I$0 = i2;
                        recommenderLLBundleBannerContentDAO$getLLBundleBannerData$1.label = 3;
                        objMo9getPreArrivalCommonContentIoAF18A = recommenderPreArrivalCommonContentRepository.mo9getPreArrivalCommonContentIoAF18A(recommenderLLBundleBannerContentDAO$getLLBundleBannerData$1);
                        if (objMo9getPreArrivalCommonContentIoAF18A != coroutine_suspended) {
                            map10 = linkedHashMap;
                            objectRef2 = objectRef;
                            str8 = str9;
                            multiPass3 = multiPass2;
                        }
                        return coroutine_suspended;
                    }
                    MyDayBannersData myDayBannersData5 = myDayBannersData;
                    z5 = z3;
                    myDayBannersData3 = myDayBannersData5;
                    str8 = str6;
                    textWithAccessibility = null;
                    lLBundleBannerDetailsData = (MyDayBannersData.LLBundleBannerDetailsData) map2.get(str8);
                    lLBundleBannerDetailsData2 = (MyDayBannersData.LLBundleBannerDetailsData) map5.get(str8);
                    if (lLBundleBannerDetailsData2 != null) {
                        throw new RecommenderCMSException(recommenderLLBundleBannerContentDAO.myDayBannersContentRepository.getDocumentID(), null, 2, null);
                    }
                    ModelMapper<RecommenderLLBundleBannerContentMapper.InputLLBundleBanner, RecommenderLLBundleBannerSectionContent> modelMapper = recommenderLLBundleBannerContentDAO.mapper;
                    multiPass4 = multiPass2;
                    Map map18 = linkedHashMap;
                    if (multiPass4 != null) {
                        heading = multiPass4.getHeading();
                    } else {
                        heading = null;
                    }
                    return Result.constructor-impl((RecommenderLLBundleBannerSectionContent) modelMapper.map(new RecommenderLLBundleBannerContentMapper.InputLLBundleBanner(str8, lLBundleBannerDetailsData2, heading, textWithAccessibility, null, myDayBannersData3.getCta(), map18, z5, lLBundleBannerDetailsData, (List) objectRef.element)));
                }
                if (i4 != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                z3 = recommenderLLBundleBannerContentDAO$getLLBundleBannerData$1.Z$0;
                objectRef2 = (Ref.ObjectRef) recommenderLLBundleBannerContentDAO$getLLBundleBannerData$1.L$13;
                map2 = (Map) recommenderLLBundleBannerContentDAO$getLLBundleBannerData$1.L$12;
                map10 = (Map) recommenderLLBundleBannerContentDAO$getLLBundleBannerData$1.L$11;
                map5 = (Map) recommenderLLBundleBannerContentDAO$getLLBundleBannerData$1.L$10;
                myDayBannersData = (MyDayBannersData) recommenderLLBundleBannerContentDAO$getLLBundleBannerData$1.L$5;
                multiPass3 = (MyDayBannersData.MultiPass) recommenderLLBundleBannerContentDAO$getLLBundleBannerData$1.L$4;
                recommenderLLBundleBannerContentDAO = (RecommenderLLBundleBannerContentDAO) recommenderLLBundleBannerContentDAO$getLLBundleBannerData$1.L$3;
                str5 = (String) recommenderLLBundleBannerContentDAO$getLLBundleBannerData$1.L$2;
                str8 = (String) recommenderLLBundleBannerContentDAO$getLLBundleBannerData$1.L$0;
                ResultKt.throwOnFailure(obj);
                objMo9getPreArrivalCommonContentIoAF18A = ((Result) obj).unbox-impl();
            }
            ResultKt.throwOnFailure(objMo9getPreArrivalCommonContentIoAF18A);
            productTitle = ((PreArrivalCommonData) objMo9getPreArrivalCommonContentIoAF18A).getProductTitle();
            if (productTitle != null || (multiPass5 = productTitle.getMultiPass()) == null || (title = multiPass5.get(str5)) == null || (title2 = title.getTitle()) == null) {
                textWithAccessibility2 = null;
            } else {
                String text = title2.getText();
                String str13 = "";
                if (text == null) {
                    text = "";
                }
                String accessibility = title2.getAccessibility();
                if (accessibility != null) {
                    str13 = accessibility;
                }
                textWithAccessibility2 = new TextWithAccessibility(text, str13);
            }
            MyDayBannersData myDayBannersData6 = myDayBannersData;
            z5 = z3;
            myDayBannersData3 = myDayBannersData6;
            objectRef = objectRef2;
            multiPass2 = multiPass3;
            linkedHashMap = map10;
            textWithAccessibility = textWithAccessibility2;
            lLBundleBannerDetailsData = (MyDayBannersData.LLBundleBannerDetailsData) map2.get(str8);
            lLBundleBannerDetailsData2 = (MyDayBannersData.LLBundleBannerDetailsData) map5.get(str8);
            if (lLBundleBannerDetailsData2 != null) {
                throw new RecommenderCMSException(recommenderLLBundleBannerContentDAO.myDayBannersContentRepository.getDocumentID(), null, 2, null);
            }
            ModelMapper<RecommenderLLBundleBannerContentMapper.InputLLBundleBanner, RecommenderLLBundleBannerSectionContent> modelMapper2 = recommenderLLBundleBannerContentDAO.mapper;
            multiPass4 = multiPass2;
            Map map19 = linkedHashMap;
            if (multiPass4 != null) {
                heading = multiPass4.getHeading();
            } else {
                heading = null;
            }
            return Result.constructor-impl((RecommenderLLBundleBannerSectionContent) modelMapper2.map(new RecommenderLLBundleBannerContentMapper.InputLLBundleBanner(str8, lLBundleBannerDetailsData2, heading, textWithAccessibility, null, myDayBannersData3.getCta(), map19, z5, lLBundleBannerDetailsData, (List) objectRef.element)));
            ResultKt.throwOnFailure(objMo7getMyDayBannersContentIoAF18A);
            MyDayBannersData myDayBannersData7 = (MyDayBannersData) objMo7getMyDayBannersContentIoAF18A;
            multiPass = myDayBannersData7.getMultiPass();
            Map<String, Map<String, MyDayBannersData.LLBundleBannerDetailsData>> banner = multiPass != null ? multiPass.getBanner() : null;
            Map<String, Map<String, MyDayBannersData.LLBundleBannerDetailsData>> halfStack = multiPass != null ? multiPass.getHalfStack() : null;
            Map<String, MyDayBannersData.LLBundleBannerDetailsData> cta = multiPass != null ? multiPass.getCta() : null;
            Map<String, Map<String, MyDayBannersData.LLBundleBannerDetailsData>> bannerHeader = multiPass != null ? multiPass.getBannerHeader() : null;
            LinkedHashMap linkedHashMap3 = new LinkedHashMap();
            linkedHashMap = new LinkedHashMap();
            Map<String, Map<String, MyDayBannersData.LLBundleBannerDetailsData>> map20 = bannerHeader;
            linkedHashMap2 = new LinkedHashMap();
            if (banner != null) {
                Iterator<Map.Entry<String, Map<String, MyDayBannersData.LLBundleBannerDetailsData>>> it = banner.entrySet().iterator();
                while (it.hasNext()) {
                    for (Map.Entry<String, MyDayBannersData.LLBundleBannerDetailsData> entry : it.next().getValue().entrySet()) {
                        linkedHashMap3.put(entry.getKey(), entry.getValue());
                        cta = cta;
                        halfStack = halfStack;
                    }
                }
            }
            Map<String, MyDayBannersData.LLBundleBannerDetailsData> map21 = cta;
            Map<String, Map<String, MyDayBannersData.LLBundleBannerDetailsData>> map22 = halfStack;
            if (map22 != null) {
                Iterator<Map.Entry<String, Map<String, MyDayBannersData.LLBundleBannerDetailsData>>> it2 = map22.entrySet().iterator();
                while (it2.hasNext()) {
                    for (Iterator<Map.Entry<String, MyDayBannersData.LLBundleBannerDetailsData>> it3 = it2.next().getValue().entrySet().iterator(); it3.hasNext(); it3 = it3) {
                        Map.Entry<String, MyDayBannersData.LLBundleBannerDetailsData> next = it3.next();
                        linkedHashMap.put(next.getKey(), next.getValue());
                        it2 = it2;
                    }
                }
            }
            if (map21 != null) {
                for (Iterator<Map.Entry<String, MyDayBannersData.LLBundleBannerDetailsData>> it4 = map21.entrySet().iterator(); it4.hasNext(); it4 = it4) {
                    Map.Entry<String, MyDayBannersData.LLBundleBannerDetailsData> next2 = it4.next();
                    linkedHashMap.put(next2.getKey(), next2.getValue());
                }
            }
            if (map20 != null) {
                Iterator<Map.Entry<String, Map<String, MyDayBannersData.LLBundleBannerDetailsData>>> it5 = map20.entrySet().iterator();
                while (it5.hasNext()) {
                    for (Iterator<Map.Entry<String, MyDayBannersData.LLBundleBannerDetailsData>> it6 = it5.next().getValue().entrySet().iterator(); it6.hasNext(); it6 = it6) {
                        Map.Entry<String, MyDayBannersData.LLBundleBannerDetailsData> next3 = it6.next();
                        linkedHashMap2.put(next3.getKey(), next3.getValue());
                        it5 = it5;
                    }
                }
            }
            objectRef = new Ref.ObjectRef();
            if (list2 == null) {
                String str14 = str3;
                map = map22;
                map2 = linkedHashMap2;
                map3 = banner;
                map4 = map20;
                str5 = str4;
                map5 = linkedHashMap3;
                recommenderLLBundleBannerContentDAO = recommenderLLBundleBannerContentDAO3;
                z3 = z2;
                multiPass2 = multiPass;
                i2 = i;
                myDayBannersData = myDayBannersData7;
                str6 = str14;
                map6 = map21;
                if (str5 != null) {
                    List<String> list6 = list2;
                    RecommenderPreArrivalCommonContentRepository recommenderPreArrivalCommonContentRepository2 = recommenderLLBundleBannerContentDAO.preArrivalCommonContentRepository;
                    recommenderLLBundleBannerContentDAO$getLLBundleBannerData$1.L$0 = str6;
                    str9 = str6;
                    recommenderLLBundleBannerContentDAO$getLLBundleBannerData$1.L$1 = SpillingKt.nullOutSpilledVariable(list6);
                    recommenderLLBundleBannerContentDAO$getLLBundleBannerData$1.L$2 = str5;
                    recommenderLLBundleBannerContentDAO$getLLBundleBannerData$1.L$3 = recommenderLLBundleBannerContentDAO;
                    recommenderLLBundleBannerContentDAO$getLLBundleBannerData$1.L$4 = multiPass2;
                    recommenderLLBundleBannerContentDAO$getLLBundleBannerData$1.L$5 = myDayBannersData;
                    recommenderLLBundleBannerContentDAO$getLLBundleBannerData$1.L$6 = SpillingKt.nullOutSpilledVariable(map3);
                    recommenderLLBundleBannerContentDAO$getLLBundleBannerData$1.L$7 = SpillingKt.nullOutSpilledVariable(map);
                    recommenderLLBundleBannerContentDAO$getLLBundleBannerData$1.L$8 = SpillingKt.nullOutSpilledVariable(map6);
                    recommenderLLBundleBannerContentDAO$getLLBundleBannerData$1.L$9 = SpillingKt.nullOutSpilledVariable(map4);
                    recommenderLLBundleBannerContentDAO$getLLBundleBannerData$1.L$10 = map5;
                    recommenderLLBundleBannerContentDAO$getLLBundleBannerData$1.L$11 = linkedHashMap;
                    recommenderLLBundleBannerContentDAO$getLLBundleBannerData$1.L$12 = map2;
                    recommenderLLBundleBannerContentDAO$getLLBundleBannerData$1.L$13 = objectRef;
                    recommenderLLBundleBannerContentDAO$getLLBundleBannerData$1.Z$0 = z3;
                    recommenderLLBundleBannerContentDAO$getLLBundleBannerData$1.I$0 = i2;
                    recommenderLLBundleBannerContentDAO$getLLBundleBannerData$1.label = 3;
                    objMo9getPreArrivalCommonContentIoAF18A = recommenderPreArrivalCommonContentRepository2.mo9getPreArrivalCommonContentIoAF18A(recommenderLLBundleBannerContentDAO$getLLBundleBannerData$1);
                    if (objMo9getPreArrivalCommonContentIoAF18A != coroutine_suspended) {
                        map10 = linkedHashMap;
                        objectRef2 = objectRef;
                        str8 = str9;
                        multiPass3 = multiPass2;
                        ResultKt.throwOnFailure(objMo9getPreArrivalCommonContentIoAF18A);
                        productTitle = ((PreArrivalCommonData) objMo9getPreArrivalCommonContentIoAF18A).getProductTitle();
                        if (productTitle != null) {
                            textWithAccessibility2 = null;
                        } else {
                            textWithAccessibility2 = null;
                        }
                        MyDayBannersData myDayBannersData8 = myDayBannersData;
                        z5 = z3;
                        myDayBannersData3 = myDayBannersData8;
                        objectRef = objectRef2;
                        multiPass2 = multiPass3;
                        linkedHashMap = map10;
                        textWithAccessibility = textWithAccessibility2;
                    }
                } else {
                    MyDayBannersData myDayBannersData9 = myDayBannersData;
                    z5 = z3;
                    myDayBannersData3 = myDayBannersData9;
                    str8 = str6;
                    textWithAccessibility = null;
                }
                lLBundleBannerDetailsData = (MyDayBannersData.LLBundleBannerDetailsData) map2.get(str8);
                lLBundleBannerDetailsData2 = (MyDayBannersData.LLBundleBannerDetailsData) map5.get(str8);
                if (lLBundleBannerDetailsData2 != null) {
                    throw new RecommenderCMSException(recommenderLLBundleBannerContentDAO.myDayBannersContentRepository.getDocumentID(), null, 2, null);
                }
                ModelMapper<RecommenderLLBundleBannerContentMapper.InputLLBundleBanner, RecommenderLLBundleBannerSectionContent> modelMapper3 = recommenderLLBundleBannerContentDAO.mapper;
                multiPass4 = multiPass2;
                Map map110 = linkedHashMap;
                if (multiPass4 != null) {
                    heading = multiPass4.getHeading();
                } else {
                    heading = null;
                }
                return Result.constructor-impl((RecommenderLLBundleBannerSectionContent) modelMapper3.map(new RecommenderLLBundleBannerContentMapper.InputLLBundleBanner(str8, lLBundleBannerDetailsData2, heading, textWithAccessibility, null, myDayBannersData3.getCta(), map110, z5, lLBundleBannerDetailsData, (List) objectRef.element)));
            }
            MAFacilityRepository mAFacilityRepository = recommenderLLBundleBannerContentDAO3.maFacilityRepository;
            recommenderLLBundleBannerContentDAO$getLLBundleBannerData$1.L$0 = str3;
            String str15 = str3;
            recommenderLLBundleBannerContentDAO$getLLBundleBannerData$1.L$1 = SpillingKt.nullOutSpilledVariable(list2);
            recommenderLLBundleBannerContentDAO$getLLBundleBannerData$1.L$2 = str4;
            recommenderLLBundleBannerContentDAO$getLLBundleBannerData$1.L$3 = recommenderLLBundleBannerContentDAO3;
            recommenderLLBundleBannerContentDAO$getLLBundleBannerData$1.L$4 = multiPass;
            recommenderLLBundleBannerContentDAO$getLLBundleBannerData$1.L$5 = myDayBannersData7;
            recommenderLLBundleBannerContentDAO$getLLBundleBannerData$1.L$6 = SpillingKt.nullOutSpilledVariable(banner);
            recommenderLLBundleBannerContentDAO$getLLBundleBannerData$1.L$7 = SpillingKt.nullOutSpilledVariable(map22);
            recommenderLLBundleBannerContentDAO$getLLBundleBannerData$1.L$8 = SpillingKt.nullOutSpilledVariable(map21);
            recommenderLLBundleBannerContentDAO$getLLBundleBannerData$1.L$9 = SpillingKt.nullOutSpilledVariable(map20);
            recommenderLLBundleBannerContentDAO$getLLBundleBannerData$1.L$10 = linkedHashMap3;
            recommenderLLBundleBannerContentDAO$getLLBundleBannerData$1.L$11 = linkedHashMap;
            recommenderLLBundleBannerContentDAO$getLLBundleBannerData$1.L$12 = linkedHashMap2;
            recommenderLLBundleBannerContentDAO$getLLBundleBannerData$1.L$13 = objectRef;
            recommenderLLBundleBannerContentDAO$getLLBundleBannerData$1.Z$0 = z2;
            recommenderLLBundleBannerContentDAO$getLLBundleBannerData$1.I$0 = i;
            recommenderLLBundleBannerContentDAO$getLLBundleBannerData$1.label = 2;
            Object objFindWithIdListSuspend = mAFacilityRepository.findWithIdListSuspend(list2, recommenderLLBundleBannerContentDAO$getLLBundleBannerData$1);
            if (objFindWithIdListSuspend != coroutine_suspended) {
                map7 = map22;
                map8 = linkedHashMap3;
                map3 = banner;
                map4 = map20;
                map9 = linkedHashMap;
                myDayBannersData2 = myDayBannersData7;
                obj = objFindWithIdListSuspend;
                z4 = z2;
                recommenderLLBundleBannerContentDAO2 = recommenderLLBundleBannerContentDAO3;
                str7 = str15;
                map6 = map21;
                success = (com.disney.wdpro.ma.support.core.result.Result) obj;
                String str16 = str7;
                if (success instanceof com.disney.wdpro.ma.support.core.result.Result.Success) {
                    objectRef.element = (List) success.getData();
                }
                RecommenderLLBundleBannerContentDAO recommenderLLBundleBannerContentDAO7 = recommenderLLBundleBannerContentDAO2;
                multiPass2 = multiPass;
                i2 = i;
                myDayBannersData = myDayBannersData2;
                linkedHashMap = map9;
                recommenderLLBundleBannerContentDAO = recommenderLLBundleBannerContentDAO7;
                str6 = str16;
                z3 = z4;
                map2 = linkedHashMap2;
                str5 = str4;
                map5 = map8;
                map = map7;
                if (str5 != null) {
                    List<String> list7 = list2;
                    RecommenderPreArrivalCommonContentRepository recommenderPreArrivalCommonContentRepository3 = recommenderLLBundleBannerContentDAO.preArrivalCommonContentRepository;
                    recommenderLLBundleBannerContentDAO$getLLBundleBannerData$1.L$0 = str6;
                    str9 = str6;
                    recommenderLLBundleBannerContentDAO$getLLBundleBannerData$1.L$1 = SpillingKt.nullOutSpilledVariable(list7);
                    recommenderLLBundleBannerContentDAO$getLLBundleBannerData$1.L$2 = str5;
                    recommenderLLBundleBannerContentDAO$getLLBundleBannerData$1.L$3 = recommenderLLBundleBannerContentDAO;
                    recommenderLLBundleBannerContentDAO$getLLBundleBannerData$1.L$4 = multiPass2;
                    recommenderLLBundleBannerContentDAO$getLLBundleBannerData$1.L$5 = myDayBannersData;
                    recommenderLLBundleBannerContentDAO$getLLBundleBannerData$1.L$6 = SpillingKt.nullOutSpilledVariable(map3);
                    recommenderLLBundleBannerContentDAO$getLLBundleBannerData$1.L$7 = SpillingKt.nullOutSpilledVariable(map);
                    recommenderLLBundleBannerContentDAO$getLLBundleBannerData$1.L$8 = SpillingKt.nullOutSpilledVariable(map6);
                    recommenderLLBundleBannerContentDAO$getLLBundleBannerData$1.L$9 = SpillingKt.nullOutSpilledVariable(map4);
                    recommenderLLBundleBannerContentDAO$getLLBundleBannerData$1.L$10 = map5;
                    recommenderLLBundleBannerContentDAO$getLLBundleBannerData$1.L$11 = linkedHashMap;
                    recommenderLLBundleBannerContentDAO$getLLBundleBannerData$1.L$12 = map2;
                    recommenderLLBundleBannerContentDAO$getLLBundleBannerData$1.L$13 = objectRef;
                    recommenderLLBundleBannerContentDAO$getLLBundleBannerData$1.Z$0 = z3;
                    recommenderLLBundleBannerContentDAO$getLLBundleBannerData$1.I$0 = i2;
                    recommenderLLBundleBannerContentDAO$getLLBundleBannerData$1.label = 3;
                    objMo9getPreArrivalCommonContentIoAF18A = recommenderPreArrivalCommonContentRepository3.mo9getPreArrivalCommonContentIoAF18A(recommenderLLBundleBannerContentDAO$getLLBundleBannerData$1);
                    if (objMo9getPreArrivalCommonContentIoAF18A != coroutine_suspended) {
                        map10 = linkedHashMap;
                        objectRef2 = objectRef;
                        str8 = str9;
                        multiPass3 = multiPass2;
                        ResultKt.throwOnFailure(objMo9getPreArrivalCommonContentIoAF18A);
                        productTitle = ((PreArrivalCommonData) objMo9getPreArrivalCommonContentIoAF18A).getProductTitle();
                        if (productTitle != null) {
                            textWithAccessibility2 = null;
                        } else {
                            textWithAccessibility2 = null;
                        }
                        MyDayBannersData myDayBannersData10 = myDayBannersData;
                        z5 = z3;
                        myDayBannersData3 = myDayBannersData10;
                        objectRef = objectRef2;
                        multiPass2 = multiPass3;
                        linkedHashMap = map10;
                        textWithAccessibility = textWithAccessibility2;
                    }
                } else {
                    MyDayBannersData myDayBannersData11 = myDayBannersData;
                    z5 = z3;
                    myDayBannersData3 = myDayBannersData11;
                    str8 = str6;
                    textWithAccessibility = null;
                }
                lLBundleBannerDetailsData = (MyDayBannersData.LLBundleBannerDetailsData) map2.get(str8);
                lLBundleBannerDetailsData2 = (MyDayBannersData.LLBundleBannerDetailsData) map5.get(str8);
                if (lLBundleBannerDetailsData2 != null) {
                    throw new RecommenderCMSException(recommenderLLBundleBannerContentDAO.myDayBannersContentRepository.getDocumentID(), null, 2, null);
                }
                ModelMapper<RecommenderLLBundleBannerContentMapper.InputLLBundleBanner, RecommenderLLBundleBannerSectionContent> modelMapper4 = recommenderLLBundleBannerContentDAO.mapper;
                multiPass4 = multiPass2;
                Map map111 = linkedHashMap;
                if (multiPass4 != null) {
                    heading = multiPass4.getHeading();
                } else {
                    heading = null;
                }
                return Result.constructor-impl((RecommenderLLBundleBannerSectionContent) modelMapper4.map(new RecommenderLLBundleBannerContentMapper.InputLLBundleBanner(str8, lLBundleBannerDetailsData2, heading, textWithAccessibility, null, myDayBannersData3.getCta(), map111, z5, lLBundleBannerDetailsData, (List) objectRef.element)));
            }
            return coroutine_suspended;
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            return Result.constructor-impl(ResultKt.createFailure(th));
        }
    }
}
