package com.disney.wdpro.eservices_ui.commons.manager.impl;

import androidx.room.g0;
import com.disney.wdpro.eservices_ui.commons.business.ResortCardsApiClient;
import com.disney.wdpro.eservices_ui.commons.config.ContentDetailDao;
import com.disney.wdpro.eservices_ui.commons.config.CtaLabelDao;
import com.disney.wdpro.eservices_ui.commons.config.DatabaseInfoDao;
import com.disney.wdpro.eservices_ui.commons.config.ResortCardDao;
import com.disney.wdpro.eservices_ui.commons.config.ResortDatabase;
import com.disney.wdpro.eservices_ui.commons.data.dto.ResortConfigurationModel;
import com.disney.wdpro.eservices_ui.commons.domain.AccessManager;
import com.disney.wdpro.eservices_ui.commons.dto.ContentDetail;
import com.disney.wdpro.eservices_ui.commons.dto.ContentDetailEntity;
import com.disney.wdpro.eservices_ui.commons.dto.ContentDetailWithCtaLabels;
import com.disney.wdpro.eservices_ui.commons.dto.CtaLabel;
import com.disney.wdpro.eservices_ui.commons.dto.CtaLabelEntity;
import com.disney.wdpro.eservices_ui.commons.dto.DatabaseInfoEntity;
import com.disney.wdpro.eservices_ui.commons.dto.ResortCard;
import com.disney.wdpro.eservices_ui.commons.dto.ResortCardEntity;
import com.disney.wdpro.eservices_ui.commons.dto.ResortCardWithContentDetailAndCtaLabels;
import com.disney.wdpro.eservices_ui.commons.dto.ResortCards;
import com.disney.wdpro.eservices_ui.commons.manager.ResortStaticContentRepository;
import com.disney.wdpro.eservices_ui.commons.utils.CommonNewRelicUtils;
import com.disney.wdpro.eservices_ui.commons.utils.Executor;
import com.disney.wdpro.eservices_ui.commons.utils.ResortConfigurationHelper;
import com.disney.wdpro.eservices_ui.key.domain.BluetoothController;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import kotlinx.coroutines.w0;
import okhttp3.internal.http.HttpStatusCodesKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
@Metadata(d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\u0018\u0000 #2\u00020\u0001:\u0001#B1\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b¢\u0006\u0004\b\f\u0010\rJ.\u0010\u000e\u001a\u0012\u0012\u0006\u0012\u0004\u0018\u00010\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u00110\u000f2\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u0015H\u0096@¢\u0006\u0002\u0010\u0016J\u0018\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u001aH\u0096@¢\u0006\u0002\u0010\u001bJ\u0010\u0010\u001c\u001a\u0004\u0018\u00010\u001dH\u0082@¢\u0006\u0002\u0010\u001eJ\u0010\u0010\u001f\u001a\u0004\u0018\u00010\u001aH\u0082@¢\u0006\u0002\u0010\u001eJ\u0012\u0010 \u001a\u00020!2\b\u0010\u0019\u001a\u0004\u0018\u00010\u001aH\u0002J\b\u0010\"\u001a\u00020\u0013H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006$"}, d2 = {"Lcom/disney/wdpro/eservices_ui/commons/manager/impl/ResortStaticContentRepositoryImpl;", "Lcom/disney/wdpro/eservices_ui/commons/manager/ResortStaticContentRepository;", "resortDatabase", "Lcom/disney/wdpro/eservices_ui/commons/config/ResortDatabase;", "resortCardsApiClient", "Lcom/disney/wdpro/eservices_ui/commons/business/ResortCardsApiClient;", "accessManager", "Lcom/disney/wdpro/eservices_ui/commons/domain/AccessManager;", "resortConfigurationHelper", "Lcom/disney/wdpro/eservices_ui/commons/utils/ResortConfigurationHelper;", "executor", "Lcom/disney/wdpro/eservices_ui/commons/utils/Executor;", "<init>", "(Lcom/disney/wdpro/eservices_ui/commons/config/ResortDatabase;Lcom/disney/wdpro/eservices_ui/commons/business/ResortCardsApiClient;Lcom/disney/wdpro/eservices_ui/commons/domain/AccessManager;Lcom/disney/wdpro/eservices_ui/commons/utils/ResortConfigurationHelper;Lcom/disney/wdpro/eservices_ui/commons/utils/Executor;)V", "fetchResortCard", "Lkotlin/Pair;", "Lcom/disney/wdpro/eservices_ui/commons/dto/ContentDetailWithCtaLabels;", "Ljava/util/Date;", "facilityId", "", "state", "", "(JLjava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "updateResortCard", "", "databaseInfo", "Lcom/disney/wdpro/eservices_ui/commons/dto/DatabaseInfoEntity;", "(Lcom/disney/wdpro/eservices_ui/commons/dto/DatabaseInfoEntity;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getResortCards", "Lcom/disney/wdpro/eservices_ui/commons/dto/ResortCards;", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getDatabaseInfo", "isContentUpdateNeeded", "", "getResortStaticContentSyncPeriodMin", "Companion", "resort-commons_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class ResortStaticContentRepositoryImpl implements ResortStaticContentRepository {
    public static final int MINUTES = 60;
    private static final long RESORT_STATIC_CONTENT_SYNC_PERIOD_MIN_DEFAULT = 86400000;
    public static final int RESORT_STATIC_CONTENT_SYNC_PERIOD_MIN_IN_MINUTES = 1440;
    public static final int SECONDS_IN_MILLISECONDS = 1000;

    @NotNull
    private final AccessManager accessManager;

    @NotNull
    private final Executor executor;

    @NotNull
    private final ResortCardsApiClient resortCardsApiClient;

    @NotNull
    private final ResortConfigurationHelper resortConfigurationHelper;

    @NotNull
    private final ResortDatabase resortDatabase;

    /* JADX INFO: renamed from: com.disney.wdpro.eservices_ui.commons.manager.impl.ResortStaticContentRepositoryImpl$fetchResortCard$1, reason: invalid class name */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.eservices_ui.commons.manager.impl.ResortStaticContentRepositoryImpl", f = "ResortStaticContentRepositoryImpl.kt", i = {0, 0, 0, 1, 1, 1, 1}, l = {38, 43}, m = "fetchResortCard", n = {"state", "resortCardDao", "facilityId", "state", "resortCardDao", "databaseInfo", "facilityId"}, s = {"L$0", "L$1", "J$0", "L$0", "L$1", "L$2", "J$0"}, v = 1)
    static final class AnonymousClass1 extends ContinuationImpl {
        long J$0;
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= BluetoothController.ERROR;
            return ResortStaticContentRepositoryImpl.this.fetchResortCard(0L, null, this);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.eservices_ui.commons.manager.impl.ResortStaticContentRepositoryImpl$fetchResortCard$2, reason: invalid class name */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", ""}, k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.eservices_ui.commons.manager.impl.ResortStaticContentRepositoryImpl$fetchResortCard$2", f = "ResortStaticContentRepositoryImpl.kt", i = {}, l = {40}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class AnonymousClass2 extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {
        final /* synthetic */ DatabaseInfoEntity $databaseInfo;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass2(DatabaseInfoEntity databaseInfoEntity, Continuation<? super AnonymousClass2> continuation) {
            super(1, continuation);
            this.$databaseInfo = databaseInfoEntity;
        }

        public final Continuation<Unit> create(Continuation<?> continuation) {
            return ResortStaticContentRepositoryImpl.this.new AnonymousClass2(this.$databaseInfo, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                ResortStaticContentRepositoryImpl resortStaticContentRepositoryImpl = ResortStaticContentRepositoryImpl.this;
                DatabaseInfoEntity databaseInfoEntity = this.$databaseInfo;
                this.label = 1;
                if (resortStaticContentRepositoryImpl.updateResortCard(databaseInfoEntity, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }

        public final Object invoke(Continuation<? super Unit> continuation) {
            return create(continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.eservices_ui.commons.manager.impl.ResortStaticContentRepositoryImpl$getResortCards$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.eservices_ui.commons.manager.impl.ResortStaticContentRepositoryImpl", f = "ResortStaticContentRepositoryImpl.kt", i = {}, l = {128}, m = "getResortCards", n = {}, s = {}, v = 1)
    static final class C00171 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        C00171(Continuation<? super C00171> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= BluetoothController.ERROR;
            return ResortStaticContentRepositoryImpl.this.getResortCards(this);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.eservices_ui.commons.manager.impl.ResortStaticContentRepositoryImpl$updateResortCard$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.eservices_ui.commons.manager.impl.ResortStaticContentRepositoryImpl", f = "ResortStaticContentRepositoryImpl.kt", i = {0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 1}, l = {59, 62}, m = "updateResortCard", n = {"databaseInfo", "resortCardDao", "contentDetailDao", "ctaLabelDao", "databaseInfoDao", "databaseInfo", "resortCardDao", "contentDetailDao", "ctaLabelDao", "databaseInfoDao", "resortCardCopies"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5"}, v = 1)
    static final class C00181 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        int label;
        /* synthetic */ Object result;

        C00181(Continuation<? super C00181> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= BluetoothController.ERROR;
            return ResortStaticContentRepositoryImpl.this.updateResortCard(null, this);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.eservices_ui.commons.manager.impl.ResortStaticContentRepositoryImpl$updateResortCard$2, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\t\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", ""}, k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.eservices_ui.commons.manager.impl.ResortStaticContentRepositoryImpl$updateResortCard$2", f = "ResortStaticContentRepositoryImpl.kt", i = {1, 1, 1, 2, 2, 2, 3, 3, 3, 3, 3, 3, 4, 4, 4, 4, 4, 4, 4, 4, 5, 5, 5, 5, 5, 5}, l = {63, 69, 84, HttpStatusCodesKt.HTTP_EARLY_HINTS, 106, 107}, m = "invokeSuspend", n = {"resortCards", "it", "$i$a$-let-ResortStaticContentRepositoryImpl$updateResortCard$2$resortCardEntities$2", "resortCards", "resortCardEntities", "contentDetailEntities", "resortCards", "resortCardEntities", "contentDetailEntities", "contentDetailIds", "ctaLabelEntities", "contentIndex", "resortCards", "resortCardEntities", "contentDetailEntities", "contentDetailIds", "ctaLabelEntities", "contentIndex", "it", "$i$a$-let-ResortStaticContentRepositoryImpl$updateResortCard$2$3", "resortCards", "resortCardEntities", "contentDetailEntities", "contentDetailIds", "ctaLabelEntities", "contentIndex"}, s = {"L$0", "L$1", "I$0", "L$0", "L$1", "L$2", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "I$0", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5"}, v = 1)
    @SourceDebugExtension({"SMAP\nResortStaticContentRepositoryImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ResortStaticContentRepositoryImpl.kt\ncom/disney/wdpro/eservices_ui/commons/manager/impl/ResortStaticContentRepositoryImpl$updateResortCard$2\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,160:1\n1803#2,3:161\n1878#2,2:164\n1803#2,3:166\n1880#2:169\n1869#2:170\n1878#2,2:171\n1803#2,3:173\n1880#2:176\n1870#2:177\n*S KotlinDebug\n*F\n+ 1 ResortStaticContentRepositoryImpl.kt\ncom/disney/wdpro/eservices_ui/commons/manager/impl/ResortStaticContentRepositoryImpl$updateResortCard$2\n*L\n66#1:161,3\n72#1:164,2\n74#1:166,3\n72#1:169\n87#1:170\n88#1:171,2\n90#1:173,3\n88#1:176\n87#1:177\n*E\n"})
    static final class C00192 extends SuspendLambda implements Function1<Continuation<? super Long>, Object> {
        final /* synthetic */ ContentDetailDao $contentDetailDao;
        final /* synthetic */ CtaLabelDao $ctaLabelDao;
        final /* synthetic */ DatabaseInfoEntity $databaseInfo;
        final /* synthetic */ DatabaseInfoDao $databaseInfoDao;
        final /* synthetic */ ResortCards $resortCardCopies;
        final /* synthetic */ ResortCardDao $resortCardDao;
        int I$0;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        Object L$6;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C00192(ResortCardDao resortCardDao, ResortCards resortCards, ContentDetailDao contentDetailDao, CtaLabelDao ctaLabelDao, DatabaseInfoEntity databaseInfoEntity, DatabaseInfoDao databaseInfoDao, Continuation<? super C00192> continuation) {
            super(1, continuation);
            this.$resortCardDao = resortCardDao;
            this.$resortCardCopies = resortCards;
            this.$contentDetailDao = contentDetailDao;
            this.$ctaLabelDao = ctaLabelDao;
            this.$databaseInfo = databaseInfoEntity;
            this.$databaseInfoDao = databaseInfoDao;
        }

        public final Continuation<Unit> create(Continuation<?> continuation) {
            return new C00192(this.$resortCardDao, this.$resortCardCopies, this.$contentDetailDao, this.$ctaLabelDao, this.$databaseInfo, this.$databaseInfoDao, continuation);
        }

        /* JADX WARN: Code duplicated, block: B:19:0x00c1 A[LOOP:5: B:17:0x00bb->B:19:0x00c1, LOOP_END] */
        /* JADX WARN: Code duplicated, block: B:23:0x00f1 A[PHI: r2 r5
  0x00f1: PHI (r2v5 java.util.List<com.disney.wdpro.eservices_ui.commons.dto.ResortCard>) = 
  (r2v4 java.util.List<com.disney.wdpro.eservices_ui.commons.dto.ResortCard>)
  (r2v10 java.util.List<com.disney.wdpro.eservices_ui.commons.dto.ResortCard>)
 binds: [B:21:0x00ed, B:11:0x0089] A[DONT_GENERATE, DONT_INLINE]
  0x00f1: PHI (r5v5 java.lang.Object) = (r5v4 java.lang.Object), (r5v7 java.lang.Object) binds: [B:21:0x00ed, B:11:0x0089] A[DONT_GENERATE, DONT_INLINE]] */
        /* JADX WARN: Code duplicated, block: B:26:0x0106  */
        /* JADX WARN: Code duplicated, block: B:28:0x010e  */
        /* JADX WARN: Code duplicated, block: B:32:0x0127 A[LOOP:4: B:30:0x0121->B:32:0x0127, LOOP_END] */
        /* JADX WARN: Code duplicated, block: B:37:0x0176  */
        /* JADX WARN: Code duplicated, block: B:41:0x0194  */
        /* JADX WARN: Code duplicated, block: B:44:0x01ab  */
        /* JADX WARN: Code duplicated, block: B:46:0x01b3  */
        /* JADX WARN: Code duplicated, block: B:50:0x01cc A[LOOP:2: B:48:0x01c6->B:50:0x01cc, LOOP_END] */
        /* JADX WARN: Code duplicated, block: B:56:0x0258  */
        /* JADX WARN: Code duplicated, block: B:59:0x0263  */
        /* JADX WARN: Code duplicated, block: B:63:0x02b1  */
        /* JADX WARN: Code restructure failed: missing block: B:60:0x02a7, code lost:
        
            if (r0 == r1) goto L65;
         */
        /* JADX WARN: Code restructure failed: missing block: B:64:0x02ef, code lost:
        
            if (r0 == r1) goto L65;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) throws Exception {
            List<ResortCard> resortCards;
            List<ResortCardEntity> listEmptyList;
            Iterator<T> it;
            Object objInsertResortCards;
            List list;
            ArrayList arrayList;
            int i;
            Object objInsertContentDetails;
            List<ResortCard> list2;
            ArrayList arrayList2;
            List listEmptyList2;
            List list3;
            List list4;
            ArrayList arrayList3;
            Ref.IntRef intRef;
            CtaLabelDao ctaLabelDao;
            ArrayList arrayList4;
            Ref.IntRef intRef2;
            int i2;
            List listEmptyList3;
            DatabaseInfoEntity databaseInfoEntity;
            Object objInsertDatabaseInfo;
            Object objInsertDatabaseInfo2;
            long jLongValue;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i3 = 0;
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure(obj);
                    ResortCardDao resortCardDao = this.$resortCardDao;
                    this.label = 1;
                    if (resortCardDao.deleteResortCards(this) != coroutine_suspended) {
                        resortCards = this.$resortCardCopies.getResortCards();
                        listEmptyList = CollectionsKt.emptyList();
                        it = resortCards.iterator();
                        while (it.hasNext()) {
                            listEmptyList = CollectionsKt.plus(listEmptyList, new ResortCardEntity(null, ((ResortCard) it.next()).getFacilityId(), 1, null));
                        }
                        ResortCardDao resortCardDao2 = this.$resortCardDao;
                        this.L$0 = resortCards;
                        this.L$1 = SpillingKt.nullOutSpilledVariable(listEmptyList);
                        this.I$0 = 0;
                        this.label = 2;
                        objInsertResortCards = resortCardDao2.insertResortCards(listEmptyList, this);
                        if (objInsertResortCards != coroutine_suspended) {
                            list = (List) objInsertResortCards;
                            arrayList = new ArrayList();
                            i = 0;
                            for (Object obj2 : resortCards) {
                                int i4 = i + 1;
                                if (i < 0) {
                                    CollectionsKt.throwIndexOverflow();
                                }
                                List<ContentDetail> contentDetails = ((ResortCard) obj2).getContentDetails();
                                listEmptyList2 = CollectionsKt.emptyList();
                                for (ContentDetail contentDetail : contentDetails) {
                                    listEmptyList2 = CollectionsKt.plus(listEmptyList2, new ContentDetailEntity(null, contentDetail.getTitle(), contentDetail.getState(), contentDetail.getDescription(), ((Number) list.get(i)).longValue(), 1, null));
                                }
                                arrayList.addAll(listEmptyList2);
                                i = i4;
                            }
                            ContentDetailDao contentDetailDao = this.$contentDetailDao;
                            this.L$0 = resortCards;
                            this.L$1 = SpillingKt.nullOutSpilledVariable(list);
                            this.L$2 = SpillingKt.nullOutSpilledVariable(arrayList);
                            this.label = 3;
                            objInsertContentDetails = contentDetailDao.insertContentDetails(arrayList, this);
                            if (objInsertContentDetails != coroutine_suspended) {
                                list2 = resortCards;
                                arrayList2 = arrayList;
                                list3 = list;
                                list4 = (List) objInsertContentDetails;
                                arrayList3 = new ArrayList();
                                intRef = new Ref.IntRef();
                                for (ResortCard resortCard : list2) {
                                    i2 = i3;
                                    for (Object obj3 : resortCard.getContentDetails()) {
                                        int i5 = i2 + 1;
                                        if (i2 < 0) {
                                            CollectionsKt.throwIndexOverflow();
                                        }
                                        List<CtaLabel> ctaLabels = ((ContentDetail) obj3).getCtaLabels();
                                        listEmptyList3 = CollectionsKt.emptyList();
                                        for (CtaLabel ctaLabel : ctaLabels) {
                                            listEmptyList3 = CollectionsKt.plus(listEmptyList3, new CtaLabelEntity(null, ctaLabel.getPageName(), ctaLabel.getText(), ctaLabel.getPrimary(), ctaLabel.getDeepLink(), ctaLabel.getAnalyticsTrackAction(), ((Number) list4.get(intRef.element + i2)).longValue(), 1, null));
                                        }
                                        arrayList3.addAll(listEmptyList3);
                                        i2 = i5;
                                    }
                                    intRef.element += resortCard.getContentDetails().size();
                                    i3 = 0;
                                }
                                ctaLabelDao = this.$ctaLabelDao;
                                this.L$0 = SpillingKt.nullOutSpilledVariable(list2);
                                this.L$1 = SpillingKt.nullOutSpilledVariable(list3);
                                this.L$2 = SpillingKt.nullOutSpilledVariable(arrayList2);
                                this.L$3 = SpillingKt.nullOutSpilledVariable(list4);
                                this.L$4 = SpillingKt.nullOutSpilledVariable(arrayList3);
                                this.L$5 = SpillingKt.nullOutSpilledVariable(intRef);
                                this.label = 4;
                                if (ctaLabelDao.insertCtaLabels(arrayList3, this) != coroutine_suspended) {
                                    arrayList4 = arrayList2;
                                    intRef2 = intRef;
                                    databaseInfoEntity = this.$databaseInfo;
                                    if (databaseInfoEntity == null) {
                                        DatabaseInfoDao databaseInfoDao = this.$databaseInfoDao;
                                        Date time = Calendar.getInstance().getTime();
                                        Intrinsics.checkNotNullExpressionValue(time, "getTime(...)");
                                        databaseInfoEntity.setLastUpdate(time);
                                        this.L$0 = SpillingKt.nullOutSpilledVariable(list2);
                                        this.L$1 = SpillingKt.nullOutSpilledVariable(list3);
                                        this.L$2 = SpillingKt.nullOutSpilledVariable(arrayList4);
                                        this.L$3 = SpillingKt.nullOutSpilledVariable(list4);
                                        this.L$4 = SpillingKt.nullOutSpilledVariable(arrayList3);
                                        this.L$5 = SpillingKt.nullOutSpilledVariable(intRef2);
                                        this.L$6 = SpillingKt.nullOutSpilledVariable(databaseInfoEntity);
                                        this.I$0 = 0;
                                        this.label = 5;
                                        objInsertDatabaseInfo2 = databaseInfoDao.insertDatabaseInfo(databaseInfoEntity, this);
                                    } else {
                                        DatabaseInfoDao databaseInfoDao2 = this.$databaseInfoDao;
                                        Date time2 = Calendar.getInstance().getTime();
                                        Intrinsics.checkNotNullExpressionValue(time2, "getTime(...)");
                                        DatabaseInfoEntity databaseInfoEntity2 = new DatabaseInfoEntity(1, time2);
                                        this.L$0 = SpillingKt.nullOutSpilledVariable(list2);
                                        this.L$1 = SpillingKt.nullOutSpilledVariable(list3);
                                        this.L$2 = SpillingKt.nullOutSpilledVariable(arrayList4);
                                        this.L$3 = SpillingKt.nullOutSpilledVariable(list4);
                                        this.L$4 = SpillingKt.nullOutSpilledVariable(arrayList3);
                                        this.L$5 = SpillingKt.nullOutSpilledVariable(intRef2);
                                        this.label = 6;
                                        objInsertDatabaseInfo = databaseInfoDao2.insertDatabaseInfo(databaseInfoEntity2, this);
                                    }
                                }
                            }
                        }
                        break;
                    }
                    return coroutine_suspended;
                case 1:
                    ResultKt.throwOnFailure(obj);
                    resortCards = this.$resortCardCopies.getResortCards();
                    listEmptyList = CollectionsKt.emptyList();
                    it = resortCards.iterator();
                    while (it.hasNext()) {
                        listEmptyList = CollectionsKt.plus(listEmptyList, new ResortCardEntity(null, ((ResortCard) it.next()).getFacilityId(), 1, null));
                    }
                    ResortCardDao resortCardDao3 = this.$resortCardDao;
                    this.L$0 = resortCards;
                    this.L$1 = SpillingKt.nullOutSpilledVariable(listEmptyList);
                    this.I$0 = 0;
                    this.label = 2;
                    objInsertResortCards = resortCardDao3.insertResortCards(listEmptyList, this);
                    if (objInsertResortCards != coroutine_suspended) {
                        list = (List) objInsertResortCards;
                        arrayList = new ArrayList();
                        i = 0;
                        while (r7.hasNext()) {
                            int i6 = i + 1;
                            if (i < 0) {
                                CollectionsKt.throwIndexOverflow();
                            }
                            List<ContentDetail> contentDetails2 = ((ResortCard) obj2).getContentDetails();
                            listEmptyList2 = CollectionsKt.emptyList();
                            while (r9.hasNext()) {
                                listEmptyList2 = CollectionsKt.plus(listEmptyList2, new ContentDetailEntity(null, contentDetail.getTitle(), contentDetail.getState(), contentDetail.getDescription(), ((Number) list.get(i)).longValue(), 1, null));
                            }
                            arrayList.addAll(listEmptyList2);
                            i = i6;
                        }
                        ContentDetailDao contentDetailDao2 = this.$contentDetailDao;
                        this.L$0 = resortCards;
                        this.L$1 = SpillingKt.nullOutSpilledVariable(list);
                        this.L$2 = SpillingKt.nullOutSpilledVariable(arrayList);
                        this.label = 3;
                        objInsertContentDetails = contentDetailDao2.insertContentDetails(arrayList, this);
                        if (objInsertContentDetails != coroutine_suspended) {
                            list2 = resortCards;
                            arrayList2 = arrayList;
                            list3 = list;
                            list4 = (List) objInsertContentDetails;
                            arrayList3 = new ArrayList();
                            intRef = new Ref.IntRef();
                            while (r10.hasNext()) {
                                i2 = i3;
                                while (r12.hasNext()) {
                                    int i7 = i2 + 1;
                                    if (i2 < 0) {
                                        CollectionsKt.throwIndexOverflow();
                                    }
                                    List<CtaLabel> ctaLabels2 = ((ContentDetail) obj3).getCtaLabels();
                                    listEmptyList3 = CollectionsKt.emptyList();
                                    while (r14.hasNext()) {
                                        listEmptyList3 = CollectionsKt.plus(listEmptyList3, new CtaLabelEntity(null, ctaLabel.getPageName(), ctaLabel.getText(), ctaLabel.getPrimary(), ctaLabel.getDeepLink(), ctaLabel.getAnalyticsTrackAction(), ((Number) list4.get(intRef.element + i2)).longValue(), 1, null));
                                    }
                                    arrayList3.addAll(listEmptyList3);
                                    i2 = i7;
                                }
                                intRef.element += resortCard.getContentDetails().size();
                                i3 = 0;
                            }
                            ctaLabelDao = this.$ctaLabelDao;
                            this.L$0 = SpillingKt.nullOutSpilledVariable(list2);
                            this.L$1 = SpillingKt.nullOutSpilledVariable(list3);
                            this.L$2 = SpillingKt.nullOutSpilledVariable(arrayList2);
                            this.L$3 = SpillingKt.nullOutSpilledVariable(list4);
                            this.L$4 = SpillingKt.nullOutSpilledVariable(arrayList3);
                            this.L$5 = SpillingKt.nullOutSpilledVariable(intRef);
                            this.label = 4;
                            if (ctaLabelDao.insertCtaLabels(arrayList3, this) != coroutine_suspended) {
                                arrayList4 = arrayList2;
                                intRef2 = intRef;
                                databaseInfoEntity = this.$databaseInfo;
                                if (databaseInfoEntity == null) {
                                    DatabaseInfoDao databaseInfoDao3 = this.$databaseInfoDao;
                                    Date time3 = Calendar.getInstance().getTime();
                                    Intrinsics.checkNotNullExpressionValue(time3, "getTime(...)");
                                    databaseInfoEntity.setLastUpdate(time3);
                                    this.L$0 = SpillingKt.nullOutSpilledVariable(list2);
                                    this.L$1 = SpillingKt.nullOutSpilledVariable(list3);
                                    this.L$2 = SpillingKt.nullOutSpilledVariable(arrayList4);
                                    this.L$3 = SpillingKt.nullOutSpilledVariable(list4);
                                    this.L$4 = SpillingKt.nullOutSpilledVariable(arrayList3);
                                    this.L$5 = SpillingKt.nullOutSpilledVariable(intRef2);
                                    this.L$6 = SpillingKt.nullOutSpilledVariable(databaseInfoEntity);
                                    this.I$0 = 0;
                                    this.label = 5;
                                    objInsertDatabaseInfo2 = databaseInfoDao3.insertDatabaseInfo(databaseInfoEntity, this);
                                } else {
                                    DatabaseInfoDao databaseInfoDao4 = this.$databaseInfoDao;
                                    Date time4 = Calendar.getInstance().getTime();
                                    Intrinsics.checkNotNullExpressionValue(time4, "getTime(...)");
                                    DatabaseInfoEntity databaseInfoEntity3 = new DatabaseInfoEntity(1, time4);
                                    this.L$0 = SpillingKt.nullOutSpilledVariable(list2);
                                    this.L$1 = SpillingKt.nullOutSpilledVariable(list3);
                                    this.L$2 = SpillingKt.nullOutSpilledVariable(arrayList4);
                                    this.L$3 = SpillingKt.nullOutSpilledVariable(list4);
                                    this.L$4 = SpillingKt.nullOutSpilledVariable(arrayList3);
                                    this.L$5 = SpillingKt.nullOutSpilledVariable(intRef2);
                                    this.label = 6;
                                    objInsertDatabaseInfo = databaseInfoDao4.insertDatabaseInfo(databaseInfoEntity3, this);
                                }
                            }
                        }
                        break;
                    }
                    return coroutine_suspended;
                case 2:
                    resortCards = (List) this.L$0;
                    ResultKt.throwOnFailure(obj);
                    objInsertResortCards = obj;
                    list = (List) objInsertResortCards;
                    arrayList = new ArrayList();
                    i = 0;
                    while (r7.hasNext()) {
                        int i8 = i + 1;
                        if (i < 0) {
                            CollectionsKt.throwIndexOverflow();
                        }
                        List<ContentDetail> contentDetails3 = ((ResortCard) obj2).getContentDetails();
                        listEmptyList2 = CollectionsKt.emptyList();
                        while (r9.hasNext()) {
                            listEmptyList2 = CollectionsKt.plus(listEmptyList2, new ContentDetailEntity(null, contentDetail.getTitle(), contentDetail.getState(), contentDetail.getDescription(), ((Number) list.get(i)).longValue(), 1, null));
                        }
                        arrayList.addAll(listEmptyList2);
                        i = i8;
                    }
                    ContentDetailDao contentDetailDao3 = this.$contentDetailDao;
                    this.L$0 = resortCards;
                    this.L$1 = SpillingKt.nullOutSpilledVariable(list);
                    this.L$2 = SpillingKt.nullOutSpilledVariable(arrayList);
                    this.label = 3;
                    objInsertContentDetails = contentDetailDao3.insertContentDetails(arrayList, this);
                    if (objInsertContentDetails != coroutine_suspended) {
                        list2 = resortCards;
                        arrayList2 = arrayList;
                        list3 = list;
                        list4 = (List) objInsertContentDetails;
                        arrayList3 = new ArrayList();
                        intRef = new Ref.IntRef();
                        while (r10.hasNext()) {
                            i2 = i3;
                            while (r12.hasNext()) {
                                int i9 = i2 + 1;
                                if (i2 < 0) {
                                    CollectionsKt.throwIndexOverflow();
                                }
                                List<CtaLabel> ctaLabels3 = ((ContentDetail) obj3).getCtaLabels();
                                listEmptyList3 = CollectionsKt.emptyList();
                                while (r14.hasNext()) {
                                    listEmptyList3 = CollectionsKt.plus(listEmptyList3, new CtaLabelEntity(null, ctaLabel.getPageName(), ctaLabel.getText(), ctaLabel.getPrimary(), ctaLabel.getDeepLink(), ctaLabel.getAnalyticsTrackAction(), ((Number) list4.get(intRef.element + i2)).longValue(), 1, null));
                                }
                                arrayList3.addAll(listEmptyList3);
                                i2 = i9;
                            }
                            intRef.element += resortCard.getContentDetails().size();
                            i3 = 0;
                        }
                        ctaLabelDao = this.$ctaLabelDao;
                        this.L$0 = SpillingKt.nullOutSpilledVariable(list2);
                        this.L$1 = SpillingKt.nullOutSpilledVariable(list3);
                        this.L$2 = SpillingKt.nullOutSpilledVariable(arrayList2);
                        this.L$3 = SpillingKt.nullOutSpilledVariable(list4);
                        this.L$4 = SpillingKt.nullOutSpilledVariable(arrayList3);
                        this.L$5 = SpillingKt.nullOutSpilledVariable(intRef);
                        this.label = 4;
                        if (ctaLabelDao.insertCtaLabels(arrayList3, this) != coroutine_suspended) {
                            arrayList4 = arrayList2;
                            intRef2 = intRef;
                            databaseInfoEntity = this.$databaseInfo;
                            if (databaseInfoEntity == null) {
                                DatabaseInfoDao databaseInfoDao5 = this.$databaseInfoDao;
                                Date time5 = Calendar.getInstance().getTime();
                                Intrinsics.checkNotNullExpressionValue(time5, "getTime(...)");
                                databaseInfoEntity.setLastUpdate(time5);
                                this.L$0 = SpillingKt.nullOutSpilledVariable(list2);
                                this.L$1 = SpillingKt.nullOutSpilledVariable(list3);
                                this.L$2 = SpillingKt.nullOutSpilledVariable(arrayList4);
                                this.L$3 = SpillingKt.nullOutSpilledVariable(list4);
                                this.L$4 = SpillingKt.nullOutSpilledVariable(arrayList3);
                                this.L$5 = SpillingKt.nullOutSpilledVariable(intRef2);
                                this.L$6 = SpillingKt.nullOutSpilledVariable(databaseInfoEntity);
                                this.I$0 = 0;
                                this.label = 5;
                                objInsertDatabaseInfo2 = databaseInfoDao5.insertDatabaseInfo(databaseInfoEntity, this);
                            } else {
                                DatabaseInfoDao databaseInfoDao6 = this.$databaseInfoDao;
                                Date time6 = Calendar.getInstance().getTime();
                                Intrinsics.checkNotNullExpressionValue(time6, "getTime(...)");
                                DatabaseInfoEntity databaseInfoEntity4 = new DatabaseInfoEntity(1, time6);
                                this.L$0 = SpillingKt.nullOutSpilledVariable(list2);
                                this.L$1 = SpillingKt.nullOutSpilledVariable(list3);
                                this.L$2 = SpillingKt.nullOutSpilledVariable(arrayList4);
                                this.L$3 = SpillingKt.nullOutSpilledVariable(list4);
                                this.L$4 = SpillingKt.nullOutSpilledVariable(arrayList3);
                                this.L$5 = SpillingKt.nullOutSpilledVariable(intRef2);
                                this.label = 6;
                                objInsertDatabaseInfo = databaseInfoDao6.insertDatabaseInfo(databaseInfoEntity4, this);
                            }
                        }
                        break;
                    }
                    return coroutine_suspended;
                case 3:
                    arrayList2 = (ArrayList) this.L$2;
                    list = (List) this.L$1;
                    List<ResortCard> list5 = (List) this.L$0;
                    ResultKt.throwOnFailure(obj);
                    objInsertContentDetails = obj;
                    list2 = list5;
                    list3 = list;
                    list4 = (List) objInsertContentDetails;
                    arrayList3 = new ArrayList();
                    intRef = new Ref.IntRef();
                    while (r10.hasNext()) {
                        i2 = i3;
                        while (r12.hasNext()) {
                            int i10 = i2 + 1;
                            if (i2 < 0) {
                                CollectionsKt.throwIndexOverflow();
                            }
                            List<CtaLabel> ctaLabels4 = ((ContentDetail) obj3).getCtaLabels();
                            listEmptyList3 = CollectionsKt.emptyList();
                            while (r14.hasNext()) {
                                listEmptyList3 = CollectionsKt.plus(listEmptyList3, new CtaLabelEntity(null, ctaLabel.getPageName(), ctaLabel.getText(), ctaLabel.getPrimary(), ctaLabel.getDeepLink(), ctaLabel.getAnalyticsTrackAction(), ((Number) list4.get(intRef.element + i2)).longValue(), 1, null));
                            }
                            arrayList3.addAll(listEmptyList3);
                            i2 = i10;
                        }
                        intRef.element += resortCard.getContentDetails().size();
                        i3 = 0;
                    }
                    ctaLabelDao = this.$ctaLabelDao;
                    this.L$0 = SpillingKt.nullOutSpilledVariable(list2);
                    this.L$1 = SpillingKt.nullOutSpilledVariable(list3);
                    this.L$2 = SpillingKt.nullOutSpilledVariable(arrayList2);
                    this.L$3 = SpillingKt.nullOutSpilledVariable(list4);
                    this.L$4 = SpillingKt.nullOutSpilledVariable(arrayList3);
                    this.L$5 = SpillingKt.nullOutSpilledVariable(intRef);
                    this.label = 4;
                    if (ctaLabelDao.insertCtaLabels(arrayList3, this) != coroutine_suspended) {
                        arrayList4 = arrayList2;
                        intRef2 = intRef;
                        databaseInfoEntity = this.$databaseInfo;
                        if (databaseInfoEntity == null) {
                            DatabaseInfoDao databaseInfoDao7 = this.$databaseInfoDao;
                            Date time7 = Calendar.getInstance().getTime();
                            Intrinsics.checkNotNullExpressionValue(time7, "getTime(...)");
                            databaseInfoEntity.setLastUpdate(time7);
                            this.L$0 = SpillingKt.nullOutSpilledVariable(list2);
                            this.L$1 = SpillingKt.nullOutSpilledVariable(list3);
                            this.L$2 = SpillingKt.nullOutSpilledVariable(arrayList4);
                            this.L$3 = SpillingKt.nullOutSpilledVariable(list4);
                            this.L$4 = SpillingKt.nullOutSpilledVariable(arrayList3);
                            this.L$5 = SpillingKt.nullOutSpilledVariable(intRef2);
                            this.L$6 = SpillingKt.nullOutSpilledVariable(databaseInfoEntity);
                            this.I$0 = 0;
                            this.label = 5;
                            objInsertDatabaseInfo2 = databaseInfoDao7.insertDatabaseInfo(databaseInfoEntity, this);
                        } else {
                            DatabaseInfoDao databaseInfoDao8 = this.$databaseInfoDao;
                            Date time8 = Calendar.getInstance().getTime();
                            Intrinsics.checkNotNullExpressionValue(time8, "getTime(...)");
                            DatabaseInfoEntity databaseInfoEntity5 = new DatabaseInfoEntity(1, time8);
                            this.L$0 = SpillingKt.nullOutSpilledVariable(list2);
                            this.L$1 = SpillingKt.nullOutSpilledVariable(list3);
                            this.L$2 = SpillingKt.nullOutSpilledVariable(arrayList4);
                            this.L$3 = SpillingKt.nullOutSpilledVariable(list4);
                            this.L$4 = SpillingKt.nullOutSpilledVariable(arrayList3);
                            this.L$5 = SpillingKt.nullOutSpilledVariable(intRef2);
                            this.label = 6;
                            objInsertDatabaseInfo = databaseInfoDao8.insertDatabaseInfo(databaseInfoEntity5, this);
                        }
                        break;
                    }
                    return coroutine_suspended;
                case 4:
                    intRef2 = (Ref.IntRef) this.L$5;
                    arrayList3 = (ArrayList) this.L$4;
                    list4 = (List) this.L$3;
                    arrayList4 = (ArrayList) this.L$2;
                    list3 = (List) this.L$1;
                    list2 = (List) this.L$0;
                    ResultKt.throwOnFailure(obj);
                    databaseInfoEntity = this.$databaseInfo;
                    if (databaseInfoEntity == null) {
                        DatabaseInfoDao databaseInfoDao9 = this.$databaseInfoDao;
                        Date time9 = Calendar.getInstance().getTime();
                        Intrinsics.checkNotNullExpressionValue(time9, "getTime(...)");
                        DatabaseInfoEntity databaseInfoEntity6 = new DatabaseInfoEntity(1, time9);
                        this.L$0 = SpillingKt.nullOutSpilledVariable(list2);
                        this.L$1 = SpillingKt.nullOutSpilledVariable(list3);
                        this.L$2 = SpillingKt.nullOutSpilledVariable(arrayList4);
                        this.L$3 = SpillingKt.nullOutSpilledVariable(list4);
                        this.L$4 = SpillingKt.nullOutSpilledVariable(arrayList3);
                        this.L$5 = SpillingKt.nullOutSpilledVariable(intRef2);
                        this.label = 6;
                        objInsertDatabaseInfo = databaseInfoDao9.insertDatabaseInfo(databaseInfoEntity6, this);
                        break;
                    } else {
                        DatabaseInfoDao databaseInfoDao10 = this.$databaseInfoDao;
                        Date time10 = Calendar.getInstance().getTime();
                        Intrinsics.checkNotNullExpressionValue(time10, "getTime(...)");
                        databaseInfoEntity.setLastUpdate(time10);
                        this.L$0 = SpillingKt.nullOutSpilledVariable(list2);
                        this.L$1 = SpillingKt.nullOutSpilledVariable(list3);
                        this.L$2 = SpillingKt.nullOutSpilledVariable(arrayList4);
                        this.L$3 = SpillingKt.nullOutSpilledVariable(list4);
                        this.L$4 = SpillingKt.nullOutSpilledVariable(arrayList3);
                        this.L$5 = SpillingKt.nullOutSpilledVariable(intRef2);
                        this.L$6 = SpillingKt.nullOutSpilledVariable(databaseInfoEntity);
                        this.I$0 = 0;
                        this.label = 5;
                        objInsertDatabaseInfo2 = databaseInfoDao10.insertDatabaseInfo(databaseInfoEntity, this);
                        break;
                    }
                    return coroutine_suspended;
                case 5:
                    ResultKt.throwOnFailure(obj);
                    objInsertDatabaseInfo2 = obj;
                    jLongValue = ((Number) objInsertDatabaseInfo2).longValue();
                    return Boxing.boxLong(jLongValue);
                case 6:
                    ResultKt.throwOnFailure(obj);
                    objInsertDatabaseInfo = obj;
                    jLongValue = ((Number) objInsertDatabaseInfo).longValue();
                    return Boxing.boxLong(jLongValue);
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }

        public final Object invoke(Continuation<? super Long> continuation) {
            return create(continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Inject
    public ResortStaticContentRepositoryImpl(@NotNull ResortDatabase resortDatabase, @NotNull ResortCardsApiClient resortCardsApiClient, @NotNull AccessManager accessManager, @NotNull ResortConfigurationHelper resortConfigurationHelper, @NotNull Executor executor) {
        Intrinsics.checkNotNullParameter(resortDatabase, "resortDatabase");
        Intrinsics.checkNotNullParameter(resortCardsApiClient, "resortCardsApiClient");
        Intrinsics.checkNotNullParameter(accessManager, "accessManager");
        Intrinsics.checkNotNullParameter(resortConfigurationHelper, "resortConfigurationHelper");
        Intrinsics.checkNotNullParameter(executor, "executor");
        this.resortDatabase = resortDatabase;
        this.resortCardsApiClient = resortCardsApiClient;
        this.accessManager = accessManager;
        this.resortConfigurationHelper = resortConfigurationHelper;
        this.executor = executor;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object getDatabaseInfo(Continuation<? super DatabaseInfoEntity> continuation) {
        return this.resortDatabase.databaseInfoDao().getDatabaseInfo(continuation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object getResortCards(Continuation<? super ResortCards> continuation) {
        C00171 c00171;
        if (continuation instanceof C00171) {
            c00171 = (C00171) continuation;
            int i = c00171.label;
            if ((i & BluetoothController.ERROR) != 0) {
                c00171.label = i - BluetoothController.ERROR;
            } else {
                c00171 = new C00171(continuation);
            }
        } else {
            c00171 = new C00171(continuation);
        }
        Object objAwait = c00171.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c00171.label;
        try {
            if (i2 == 0) {
                ResultKt.throwOnFailure(objAwait);
                w0<ResortCards> w0VarFetchResortCards = this.resortCardsApiClient.fetchResortCards();
                c00171.label = 1;
                objAwait = w0VarFetchResortCards.await(c00171);
                if (objAwait == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i2 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(objAwait);
            }
            return (ResortCards) objAwait;
        } catch (IOException e) {
            Intrinsics.checkNotNull(e, "null cannot be cast to non-null type com.disney.wdpro.httpclient.UnSuccessStatusException");
            int statusCode = e.getStatusCode();
            this.accessManager.trackResortStaticContent(null, null, null, CommonNewRelicUtils.RESORT_STATIC_CONTENT_ERROR_TYPE_SW + statusCode);
            return null;
        }
    }

    private final long getResortStaticContentSyncPeriodMin() {
        String resortStaticContentSyncPeriodMin;
        ResortConfigurationModel.ResortUIToggles resortUIToggles = this.resortConfigurationHelper.getResortUIToggles();
        return (resortUIToggles == null || (resortStaticContentSyncPeriodMin = resortUIToggles.getResortStaticContentSyncPeriodMin()) == null) ? RESORT_STATIC_CONTENT_SYNC_PERIOD_MIN_DEFAULT : Long.parseLong(resortStaticContentSyncPeriodMin) * ((long) 60) * ((long) SECONDS_IN_MILLISECONDS);
    }

    private final boolean isContentUpdateNeeded(DatabaseInfoEntity databaseInfo) {
        return databaseInfo == null || Calendar.getInstance().getTimeInMillis() - databaseInfo.getLastUpdate().getTime() > getResortStaticContentSyncPeriodMin();
    }

    /* JADX WARN: Code duplicated, block: B:42:0x00c4  */
    /* JADX WARN: Code duplicated, block: B:44:0x00c7  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // com.disney.wdpro.eservices_ui.commons.manager.ResortStaticContentRepository
    @Nullable
    public Object fetchResortCard(long j, @NotNull String str, @NotNull Continuation<? super Pair<ContentDetailWithCtaLabels, ? extends Date>> continuation) {
        AnonymousClass1 anonymousClass1;
        String str2;
        ResortCardDao resortCardDao;
        DatabaseInfoEntity databaseInfoEntity;
        DatabaseInfoEntity databaseInfoEntity2;
        String str3;
        ResortCardWithContentDetailAndCtaLabels resortCardWithContentDetailAndCtaLabels;
        ContentDetailWithCtaLabels contentDetailWithCtaLabels;
        List<ContentDetailWithCtaLabels> contentDetails;
        Object next;
        if (continuation instanceof AnonymousClass1) {
            anonymousClass1 = (AnonymousClass1) continuation;
            int i = anonymousClass1.label;
            if ((i & BluetoothController.ERROR) != 0) {
                anonymousClass1.label = i - BluetoothController.ERROR;
            } else {
                anonymousClass1 = new AnonymousClass1(continuation);
            }
        } else {
            anonymousClass1 = new AnonymousClass1(continuation);
        }
        Object obj = anonymousClass1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = anonymousClass1.label;
        try {
            if (i2 == 0) {
                ResultKt.throwOnFailure(obj);
                ResortCardDao resortCardDao2 = this.resortDatabase.resortCardDao();
                anonymousClass1.L$0 = str;
                anonymousClass1.L$1 = resortCardDao2;
                anonymousClass1.J$0 = j;
                anonymousClass1.label = 1;
                Object databaseInfo = getDatabaseInfo(anonymousClass1);
                if (databaseInfo != coroutine_suspended) {
                    str2 = str;
                    resortCardDao = resortCardDao2;
                    obj = databaseInfo;
                }
                return coroutine_suspended;
            }
            if (i2 != 1) {
                if (i2 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                databaseInfoEntity2 = (DatabaseInfoEntity) anonymousClass1.L$2;
                str3 = (String) anonymousClass1.L$0;
                try {
                    ResultKt.throwOnFailure(obj);
                    resortCardWithContentDetailAndCtaLabels = (ResortCardWithContentDetailAndCtaLabels) obj;
                } catch (Exception unused) {
                    resortCardWithContentDetailAndCtaLabels = null;
                }
                if (resortCardWithContentDetailAndCtaLabels != null || (contentDetails = resortCardWithContentDetailAndCtaLabels.getContentDetails()) == null) {
                    contentDetailWithCtaLabels = null;
                } else {
                    Iterator<T> it = contentDetails.iterator();
                    do {
                        if (!it.hasNext()) {
                            next = null;
                            break;
                        }
                        next = it.next();
                    } while (!StringsKt.equals(((ContentDetailWithCtaLabels) next).getContentDetail().getState(), str3, true));
                    contentDetailWithCtaLabels = (ContentDetailWithCtaLabels) next;
                }
                return new Pair(contentDetailWithCtaLabels, databaseInfoEntity2 != null ? databaseInfoEntity2.getLastUpdate() : null);
            }
            j = anonymousClass1.J$0;
            resortCardDao = (ResortCardDao) anonymousClass1.L$1;
            str2 = (String) anonymousClass1.L$0;
            ResultKt.throwOnFailure(obj);
            anonymousClass1.L$0 = str2;
            anonymousClass1.L$1 = SpillingKt.nullOutSpilledVariable(resortCardDao);
            anonymousClass1.L$2 = databaseInfoEntity;
            anonymousClass1.J$0 = j;
            anonymousClass1.label = 2;
            Object resortCardByFacility = resortCardDao.getResortCardByFacility(j, anonymousClass1);
            if (resortCardByFacility != coroutine_suspended) {
                obj = resortCardByFacility;
                databaseInfoEntity2 = databaseInfoEntity;
                str3 = str2;
                resortCardWithContentDetailAndCtaLabels = (ResortCardWithContentDetailAndCtaLabels) obj;
                if (resortCardWithContentDetailAndCtaLabels != null) {
                    contentDetailWithCtaLabels = null;
                } else {
                    contentDetailWithCtaLabels = null;
                }
                return new Pair(contentDetailWithCtaLabels, databaseInfoEntity2 != null ? databaseInfoEntity2.getLastUpdate() : null);
            }
            return coroutine_suspended;
        } catch (Exception unused2) {
            databaseInfoEntity2 = databaseInfoEntity;
            str3 = str2;
            resortCardWithContentDetailAndCtaLabels = null;
        }
        databaseInfoEntity = (DatabaseInfoEntity) obj;
        this.executor.launchInNetWorkThreadWithScope(new AnonymousClass2(databaseInfoEntity, null));
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x00df, code lost:
    
        if (r0 == r3) goto L29;
     */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.disney.wdpro.eservices_ui.commons.manager.ResortStaticContentRepository
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object updateResortCard(@Nullable DatabaseInfoEntity databaseInfoEntity, @NotNull Continuation<? super Unit> continuation) {
        C00181 c00181;
        ResortCardDao resortCardDao;
        ContentDetailDao contentDetailDao;
        DatabaseInfoDao databaseInfoDao;
        DatabaseInfoEntity databaseInfoEntity2;
        CtaLabelDao ctaLabelDao;
        Object objE;
        ResortStaticContentRepositoryImpl resortStaticContentRepositoryImpl = this;
        if (continuation instanceof C00181) {
            c00181 = (C00181) continuation;
            int i = c00181.label;
            if ((i & BluetoothController.ERROR) != 0) {
                c00181.label = i - BluetoothController.ERROR;
            } else {
                c00181 = resortStaticContentRepositoryImpl.new C00181(continuation);
            }
        } else {
            c00181 = resortStaticContentRepositoryImpl.new C00181(continuation);
        }
        Object obj = c00181.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c00181.label;
        try {
            if (i2 != 0) {
                if (i2 == 1) {
                    databaseInfoDao = (DatabaseInfoDao) c00181.L$4;
                    CtaLabelDao ctaLabelDao2 = (CtaLabelDao) c00181.L$3;
                    contentDetailDao = (ContentDetailDao) c00181.L$2;
                    resortCardDao = (ResortCardDao) c00181.L$1;
                    databaseInfoEntity2 = (DatabaseInfoEntity) c00181.L$0;
                    ResultKt.throwOnFailure(obj);
                    ctaLabelDao = ctaLabelDao2;
                } else {
                    if (i2 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                    resortStaticContentRepositoryImpl = resortStaticContentRepositoryImpl;
                }
                resortStaticContentRepositoryImpl = objE;
                return Unit.INSTANCE;
            }
            ResultKt.throwOnFailure(obj);
            if (isContentUpdateNeeded(databaseInfoEntity)) {
                resortCardDao = resortStaticContentRepositoryImpl.resortDatabase.resortCardDao();
                contentDetailDao = resortStaticContentRepositoryImpl.resortDatabase.contentDetailDao();
                CtaLabelDao ctaLabelDao3 = resortStaticContentRepositoryImpl.resortDatabase.ctaLabelDao();
                databaseInfoDao = resortStaticContentRepositoryImpl.resortDatabase.databaseInfoDao();
                databaseInfoEntity2 = databaseInfoEntity;
                c00181.L$0 = databaseInfoEntity2;
                c00181.L$1 = resortCardDao;
                c00181.L$2 = contentDetailDao;
                c00181.L$3 = ctaLabelDao3;
                c00181.L$4 = databaseInfoDao;
                c00181.label = 1;
                Object resortCards = resortStaticContentRepositoryImpl.getResortCards(c00181);
                if (resortCards != coroutine_suspended) {
                    ctaLabelDao = ctaLabelDao3;
                    obj = resortCards;
                }
                resortStaticContentRepositoryImpl = objE;
                return coroutine_suspended;
            }
            return Unit.INSTANCE;
            DatabaseInfoDao databaseInfoDao2 = databaseInfoDao;
            ContentDetailDao contentDetailDao2 = contentDetailDao;
            ResortCardDao resortCardDao2 = resortCardDao;
            DatabaseInfoEntity databaseInfoEntity3 = databaseInfoEntity2;
            ResortCards resortCards2 = (ResortCards) obj;
            if (resortCards2 != null) {
                ResortDatabase resortDatabase = resortStaticContentRepositoryImpl.resortDatabase;
                C00192 c00192 = new C00192(resortCardDao2, resortCards2, contentDetailDao2, ctaLabelDao, databaseInfoEntity3, databaseInfoDao2, null);
                c00181.L$0 = SpillingKt.nullOutSpilledVariable(databaseInfoEntity3);
                c00181.L$1 = SpillingKt.nullOutSpilledVariable(resortCardDao2);
                c00181.L$2 = SpillingKt.nullOutSpilledVariable(contentDetailDao2);
                c00181.L$3 = SpillingKt.nullOutSpilledVariable(ctaLabelDao);
                c00181.L$4 = SpillingKt.nullOutSpilledVariable(databaseInfoDao2);
                c00181.L$5 = SpillingKt.nullOutSpilledVariable(resortCards2);
                c00181.label = 2;
                objE = g0.e(resortDatabase, c00192, c00181);
            }
        } catch (Exception unused) {
            resortStaticContentRepositoryImpl.accessManager.trackResortStaticContent(null, null, null, CommonNewRelicUtils.RESORT_STATIC_CONTENT_ERROR_TYPE_DB1);
        }
        return Unit.INSTANCE;
    }
}
