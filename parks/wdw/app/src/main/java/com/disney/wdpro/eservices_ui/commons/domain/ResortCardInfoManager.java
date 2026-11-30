package com.disney.wdpro.eservices_ui.commons.domain;

import com.disney.wdpro.dinecheckin.analytics.EventConstantsKt;
import com.disney.wdpro.eservices_ui.commons.dto.ContentDetailEntity;
import com.disney.wdpro.eservices_ui.commons.dto.ContentDetailWithCtaLabels;
import com.disney.wdpro.eservices_ui.commons.dto.CtaLabelEntity;
import com.disney.wdpro.eservices_ui.commons.manager.ResortStaticContentRepository;
import com.disney.wdpro.eservices_ui.commons.utils.CommonNewRelicUtils;
import com.disney.wdpro.eservices_ui.commons.utils.Executor;
import com.disney.wdpro.eservices_ui.commons.utils.FacilityUtilsKt;
import com.disney.wdpro.eservices_ui.commons.utils.TimestampConverter;
import com.disney.wdpro.service.model.resort.ResortItem;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes36.dex */
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0017\u0018\u00002\u00020\u0001B!\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ$\u0010\n\u001a\u0004\u0018\u00010\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\r2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\rH\u0016JJ\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u001328\u0010\u0014\u001a4\u0012\u0013\u0012\u00110\r¢\u0006\f\b\u0016\u0012\b\b\u0017\u0012\u0004\b\b(\u000e\u0012\u0015\u0012\u0013\u0018\u00010\u000b¢\u0006\f\b\u0016\u0012\b\b\u0017\u0012\u0004\b\b(\u0018\u0012\u0004\u0012\u00020\u00110\u0015H\u0016Jm\u0010\u0019\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u00132\b\u0010\u001a\u001a\u0004\u0018\u00010\u000b2O\u0010\u001b\u001aK\u0012\u0015\u0012\u0013\u0018\u00010\r¢\u0006\f\b\u0016\u0012\b\b\u0017\u0012\u0004\b\b(\u001d\u0012\u0013\u0012\u00110\u001e¢\u0006\f\b\u0016\u0012\b\b\u0017\u0012\u0004\b\b(\u001f\u0012\u0015\u0012\u0013\u0018\u00010\u0013¢\u0006\f\b\u0016\u0012\b\b\u0017\u0012\u0004\b\b(\u0012\u0012\u0004\u0012\u00020\u00110\u001cH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0092\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0092\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0092\u0004¢\u0006\u0002\n\u0000¨\u0006 "}, d2 = {"Lcom/disney/wdpro/eservices_ui/commons/domain/ResortCardInfoManager;", "", "resortStaticContentRepository", "Lcom/disney/wdpro/eservices_ui/commons/manager/ResortStaticContentRepository;", "accessManager", "Lcom/disney/wdpro/eservices_ui/commons/domain/AccessManager;", "executor", "Lcom/disney/wdpro/eservices_ui/commons/utils/Executor;", "<init>", "(Lcom/disney/wdpro/eservices_ui/commons/manager/ResortStaticContentRepository;Lcom/disney/wdpro/eservices_ui/commons/domain/AccessManager;Lcom/disney/wdpro/eservices_ui/commons/utils/Executor;)V", "getResortCardInfo", "Lcom/disney/wdpro/eservices_ui/commons/domain/ResortCardInfo;", "facilityId", "", "state", "keyView", "getResortCardState", "", "resortItem", "Lcom/disney/wdpro/service/model/resort/ResortItem;", "checkState", "Lkotlin/Function2;", "Lkotlin/ParameterName;", "name", "card", "getResortCardStatus", "resortCardInfo", "checkStatus", "Lkotlin/Function3;", EventConstantsKt.CHECK_IN_STATUS, "", "daysPendingUntilOlci", "resort-commons_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public class ResortCardInfoManager {

    @NotNull
    private final AccessManager accessManager;

    @NotNull
    private final Executor executor;

    @NotNull
    private final ResortStaticContentRepository resortStaticContentRepository;

    /* JADX INFO: renamed from: com.disney.wdpro.eservices_ui.commons.domain.ResortCardInfoManager$getResortCardInfo$1, reason: invalid class name */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u0001H\n"}, d2 = {"<anonymous>", "Lcom/disney/wdpro/eservices_ui/commons/domain/ResortCardInfo;"}, k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.eservices_ui.commons.domain.ResortCardInfoManager$getResortCardInfo$1", f = "ResortCardInfoManager.kt", i = {0}, l = {22}, m = "invokeSuspend", n = {"facilityIdLong"}, s = {"J$0"}, v = 1)
    static final class AnonymousClass1 extends SuspendLambda implements Function1<Continuation<? super ResortCardInfo>, Object> {
        final /* synthetic */ String $facilityId;
        final /* synthetic */ String $keyView;
        final /* synthetic */ String $state;
        long J$0;
        int label;
        final /* synthetic */ ResortCardInfoManager this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(String str, ResortCardInfoManager resortCardInfoManager, String str2, String str3, Continuation<? super AnonymousClass1> continuation) {
            super(1, continuation);
            this.$facilityId = str;
            this.this$0 = resortCardInfoManager;
            this.$state = str2;
            this.$keyView = str3;
        }

        public final Continuation<Unit> create(Continuation<?> continuation) {
            return new AnonymousClass1(this.$facilityId, this.this$0, this.$state, this.$keyView, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object objFetchResortCard;
            Object next;
            String analyticsTrackAction;
            String deepLink;
            String text;
            String analyticsTrackAction2;
            String deepLink2;
            String text2;
            ContentDetailEntity contentDetail;
            String description;
            ContentDetailEntity contentDetail2;
            String title;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            Object obj2 = null;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                Long facilityIdLong = FacilityUtilsKt.getFacilityIdLong(this.$facilityId);
                if (facilityIdLong != null) {
                    long jLongValue = facilityIdLong.longValue();
                    ResortStaticContentRepository resortStaticContentRepository = this.this$0.resortStaticContentRepository;
                    String str = this.$state;
                    this.J$0 = jLongValue;
                    this.label = 1;
                    objFetchResortCard = resortStaticContentRepository.fetchResortCard(jLongValue, str, this);
                    if (objFetchResortCard == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                }
                return null;
            }
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            objFetchResortCard = obj;
            Pair pair = (Pair) objFetchResortCard;
            if (pair.getFirst() != null) {
                Object first = pair.getFirst();
                Intrinsics.checkNotNull(first);
                List<CtaLabelEntity> ctaLabels = ((ContentDetailWithCtaLabels) first).getCtaLabels();
                String str2 = this.$keyView;
                Iterator<T> it = ctaLabels.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it.next();
                    CtaLabelEntity ctaLabelEntity = (CtaLabelEntity) next;
                    if (StringsKt.equals(ctaLabelEntity.getPageName(), str2, true) && ctaLabelEntity.getPrimary()) {
                        break;
                    }
                }
                CtaLabelEntity ctaLabelEntity2 = (CtaLabelEntity) next;
                Object first2 = pair.getFirst();
                Intrinsics.checkNotNull(first2);
                List<CtaLabelEntity> ctaLabels2 = ((ContentDetailWithCtaLabels) first2).getCtaLabels();
                String str3 = this.$keyView;
                for (Object obj3 : ctaLabels2) {
                    CtaLabelEntity ctaLabelEntity3 = (CtaLabelEntity) obj3;
                    if (StringsKt.equals(ctaLabelEntity3.getPageName(), str3, true) && !ctaLabelEntity3.getPrimary()) {
                        obj2 = obj3;
                        break;
                    }
                }
                CtaLabelEntity ctaLabelEntity4 = (CtaLabelEntity) obj2;
                ContentDetailWithCtaLabels contentDetailWithCtaLabels = (ContentDetailWithCtaLabels) pair.getFirst();
                String str4 = (contentDetailWithCtaLabels == null || (contentDetail2 = contentDetailWithCtaLabels.getContentDetail()) == null || (title = contentDetail2.getTitle()) == null) ? "" : title;
                ContentDetailWithCtaLabels contentDetailWithCtaLabels2 = (ContentDetailWithCtaLabels) pair.getFirst();
                String str5 = (contentDetailWithCtaLabels2 == null || (contentDetail = contentDetailWithCtaLabels2.getContentDetail()) == null || (description = contentDetail.getDescription()) == null) ? "" : description;
                String str6 = (ctaLabelEntity2 == null || (text2 = ctaLabelEntity2.getText()) == null) ? "" : text2;
                String str7 = (ctaLabelEntity2 == null || (deepLink2 = ctaLabelEntity2.getDeepLink()) == null) ? "" : deepLink2;
                String str8 = (ctaLabelEntity2 == null || (analyticsTrackAction2 = ctaLabelEntity2.getAnalyticsTrackAction()) == null) ? "" : analyticsTrackAction2;
                String str9 = (ctaLabelEntity4 == null || (text = ctaLabelEntity4.getText()) == null) ? "" : text;
                String str10 = (ctaLabelEntity4 == null || (deepLink = ctaLabelEntity4.getDeepLink()) == null) ? "" : deepLink;
                String str11 = (ctaLabelEntity4 == null || (analyticsTrackAction = ctaLabelEntity4.getAnalyticsTrackAction()) == null) ? "" : analyticsTrackAction;
                String strDateToTimestamp = new TimestampConverter().dateToTimestamp((Date) pair.getSecond());
                return new ResortCardInfo(str4, str5, str6, str7, str8, str9, str10, str11, strDateToTimestamp == null ? "" : strDateToTimestamp);
            }
            return null;
        }

        public final Object invoke(Continuation<? super ResortCardInfo> continuation) {
            return create(continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.eservices_ui.commons.domain.ResortCardInfoManager$getResortCardState$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", ""}, k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.eservices_ui.commons.domain.ResortCardInfoManager$getResortCardState$1", f = "ResortCardInfoManager.kt", i = {0, 0}, l = {62}, m = "invokeSuspend", n = {"state", "resortCardInfo"}, s = {"L$0", "L$1"}, v = 1)
    static final class C00671 extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {
        final /* synthetic */ Function2<String, ResortCardInfo, Unit> $checkState;
        final /* synthetic */ ResortItem $resortItem;
        Object L$0;
        Object L$1;
        int label;

        /* JADX INFO: renamed from: com.disney.wdpro.eservices_ui.commons.domain.ResortCardInfoManager$getResortCardState$1$1, reason: invalid class name and collision with other inner class name */
        @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", ""}, k = 3, mv = {2, 2, 0}, xi = 48)
        @DebugMetadata(c = "com.disney.wdpro.eservices_ui.commons.domain.ResortCardInfoManager$getResortCardState$1$1", f = "ResortCardInfoManager.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
        static final class C00001 extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {
            final /* synthetic */ Function2<String, ResortCardInfo, Unit> $checkState;
            final /* synthetic */ ResortCardInfo $resortCardInfo;
            final /* synthetic */ String $state;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            C00001(Function2<? super String, ? super ResortCardInfo, Unit> function2, String str, ResortCardInfo resortCardInfo, Continuation<? super C00001> continuation) {
                super(1, continuation);
                this.$checkState = function2;
                this.$state = str;
                this.$resortCardInfo = resortCardInfo;
            }

            public final Continuation<Unit> create(Continuation<?> continuation) {
                return new C00001(this.$checkState, this.$state, this.$resortCardInfo, continuation);
            }

            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                this.$checkState.invoke(this.$state, this.$resortCardInfo);
                return Unit.INSTANCE;
            }

            public final Object invoke(Continuation<? super Unit> continuation) {
                return create(continuation).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        C00671(ResortItem resortItem, Function2<? super String, ? super ResortCardInfo, Unit> function2, Continuation<? super C00671> continuation) {
            super(1, continuation);
            this.$resortItem = resortItem;
            this.$checkState = function2;
        }

        public final Continuation<Unit> create(Continuation<?> continuation) {
            return ResortCardInfoManager.this.new C00671(this.$resortItem, this.$checkState, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                String resortCardState = ResortCardInfoManager.this.accessManager.getResortCardState(this.$resortItem);
                ResortCardInfo resortCardInfo = ResortCardInfoManager.this.getResortCardInfo(this.$resortItem.getFacilityId(), resortCardState, ResortCardManager.PAGE_MY_PLANS_CTA);
                if (resortCardInfo != null) {
                    ResortCardInfoManager.this.accessManager.trackOlciWidgetEvent(this.$resortItem, resortCardInfo.getLastUpdate());
                } else {
                    ResortCardInfoManager.this.accessManager.trackResortStaticContent(this.$resortItem, ResortCardManager.PAGE_MY_PLANS_CTA, resortCardState, CommonNewRelicUtils.RESORT_STATIC_CONTENT_ERROR_TYPE_DB2);
                }
                Executor executor = ResortCardInfoManager.this.executor;
                C00001 c00001 = new C00001(this.$checkState, resortCardState, resortCardInfo, null);
                this.L$0 = SpillingKt.nullOutSpilledVariable(resortCardState);
                this.L$1 = SpillingKt.nullOutSpilledVariable(resortCardInfo);
                this.label = 1;
                if (executor.launchInMainThread(c00001, this) == coroutine_suspended) {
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

    /* JADX INFO: renamed from: com.disney.wdpro.eservices_ui.commons.domain.ResortCardInfoManager$getResortCardStatus$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", ""}, k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.eservices_ui.commons.domain.ResortCardInfoManager$getResortCardStatus$1", f = "ResortCardInfoManager.kt", i = {0, 0, 0, 1}, l = {90, 94}, m = "invokeSuspend", n = {"hasOlciAccess", EventConstantsKt.CHECK_IN_STATUS, "daysPendingUntilOlci", "hasOlciAccess"}, s = {"L$0", "L$1", "I$0", "L$0"}, v = 1)
    static final class C00681 extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {
        final /* synthetic */ Function3<String, Integer, ResortItem, Unit> $checkStatus;
        final /* synthetic */ ResortCardInfo $resortCardInfo;
        final /* synthetic */ ResortItem $resortItem;
        int I$0;
        Object L$0;
        Object L$1;
        int label;

        /* JADX INFO: renamed from: com.disney.wdpro.eservices_ui.commons.domain.ResortCardInfoManager$getResortCardStatus$1$1, reason: invalid class name and collision with other inner class name */
        @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", ""}, k = 3, mv = {2, 2, 0}, xi = 48)
        @DebugMetadata(c = "com.disney.wdpro.eservices_ui.commons.domain.ResortCardInfoManager$getResortCardStatus$1$1", f = "ResortCardInfoManager.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
        static final class C00011 extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {
            final /* synthetic */ Function3<String, Integer, ResortItem, Unit> $checkStatus;
            final /* synthetic */ int $daysPendingUntilOlci;
            final /* synthetic */ ResortItem $resortItem;
            final /* synthetic */ String $status;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            C00011(Function3<? super String, ? super Integer, ? super ResortItem, Unit> function3, String str, int i, ResortItem resortItem, Continuation<? super C00011> continuation) {
                super(1, continuation);
                this.$checkStatus = function3;
                this.$status = str;
                this.$daysPendingUntilOlci = i;
                this.$resortItem = resortItem;
            }

            public final Continuation<Unit> create(Continuation<?> continuation) {
                return new C00011(this.$checkStatus, this.$status, this.$daysPendingUntilOlci, this.$resortItem, continuation);
            }

            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                this.$checkStatus.invoke(this.$status, Boxing.boxInt(this.$daysPendingUntilOlci), this.$resortItem);
                return Unit.INSTANCE;
            }

            public final Object invoke(Continuation<? super Unit> continuation) {
                return create(continuation).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* JADX INFO: renamed from: com.disney.wdpro.eservices_ui.commons.domain.ResortCardInfoManager$getResortCardStatus$1$2, reason: invalid class name */
        @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", ""}, k = 3, mv = {2, 2, 0}, xi = 48)
        @DebugMetadata(c = "com.disney.wdpro.eservices_ui.commons.domain.ResortCardInfoManager$getResortCardStatus$1$2", f = "ResortCardInfoManager.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
        static final class AnonymousClass2 extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {
            final /* synthetic */ Function3<String, Integer, ResortItem, Unit> $checkStatus;
            final /* synthetic */ ResortItem $resortItem;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            AnonymousClass2(Function3<? super String, ? super Integer, ? super ResortItem, Unit> function3, ResortItem resortItem, Continuation<? super AnonymousClass2> continuation) {
                super(1, continuation);
                this.$checkStatus = function3;
                this.$resortItem = resortItem;
            }

            public final Continuation<Unit> create(Continuation<?> continuation) {
                return new AnonymousClass2(this.$checkStatus, this.$resortItem, continuation);
            }

            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                this.$checkStatus.invoke(AccessManager.OLCI_STATUS_DEFAULT, Boxing.boxInt(0), this.$resortItem);
                return Unit.INSTANCE;
            }

            public final Object invoke(Continuation<? super Unit> continuation) {
                return create(continuation).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        C00681(ResortItem resortItem, ResortCardInfo resortCardInfo, Function3<? super String, ? super Integer, ? super ResortItem, Unit> function3, Continuation<? super C00681> continuation) {
            super(1, continuation);
            this.$resortItem = resortItem;
            this.$resortCardInfo = resortCardInfo;
            this.$checkStatus = function3;
        }

        public final Continuation<Unit> create(Continuation<?> continuation) {
            return ResortCardInfoManager.this.new C00681(this.$resortItem, this.$resortCardInfo, this.$checkStatus, continuation);
        }

        /* JADX WARN: Code restructure failed: missing block: B:26:0x00ca, code lost:
        
            if (r1.launchInMainThread(r4, r10) == r0) goto L30;
         */
        /* JADX WARN: Code restructure failed: missing block: B:29:0x00e9, code lost:
        
            if (r1.launchInMainThread(r3, r10) == r0) goto L30;
         */
        /* JADX WARN: Code restructure failed: missing block: B:30:0x00eb, code lost:
        
            return r0;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i != 0) {
                if (i == 1) {
                } else if (i != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            } else {
                ResultKt.throwOnFailure(obj);
                Boolean boolCurrentUserHasCTAOLCIAccess = ResortCardInfoManager.this.accessManager.currentUserHasCTAOLCIAccess(this.$resortItem);
                if (this.$resortItem == null || !Intrinsics.areEqual(boolCurrentUserHasCTAOLCIAccess, Boxing.boxBoolean(true))) {
                    Executor executor = ResortCardInfoManager.this.executor;
                    AnonymousClass2 anonymousClass2 = new AnonymousClass2(this.$checkStatus, this.$resortItem, null);
                    this.L$0 = SpillingKt.nullOutSpilledVariable(boolCurrentUserHasCTAOLCIAccess);
                    this.label = 2;
                } else {
                    String olciStatus = ResortCardInfoManager.this.accessManager.getOlciStatus(this.$resortItem);
                    if (this.$resortCardInfo == null && !Intrinsics.areEqual(olciStatus, AccessManager.OLCI_STATUS_PENDING) && !Intrinsics.areEqual(olciStatus, AccessManager.OLCI_STATUS_NOT_APPLICABLE)) {
                        String resortCardState = ResortCardInfoManager.this.accessManager.getResortCardState(this.$resortItem);
                        ResortCardInfo resortCardInfo = ResortCardInfoManager.this.getResortCardInfo(this.$resortItem.getFacilityId(), resortCardState, ResortCardManager.PAGE_MY_PLANS_CTA);
                        if (resortCardInfo != null) {
                            ResortCardInfoManager.this.accessManager.trackOlciWidgetEvent(this.$resortItem, resortCardInfo.getLastUpdate());
                        } else {
                            ResortCardInfoManager.this.accessManager.trackResortStaticContent(this.$resortItem, ResortCardManager.PAGE_MY_PLANS_CTA, resortCardState, CommonNewRelicUtils.RESORT_STATIC_CONTENT_ERROR_TYPE_DB2);
                        }
                    }
                    int daysPendingToOlci = ResortCardInfoManager.this.accessManager.getDaysPendingToOlci(this.$resortItem);
                    Executor executor2 = ResortCardInfoManager.this.executor;
                    C00011 c00011 = new C00011(this.$checkStatus, olciStatus, daysPendingToOlci, this.$resortItem, null);
                    this.L$0 = SpillingKt.nullOutSpilledVariable(boolCurrentUserHasCTAOLCIAccess);
                    this.L$1 = SpillingKt.nullOutSpilledVariable(olciStatus);
                    this.I$0 = daysPendingToOlci;
                    this.label = 1;
                }
            }
            return Unit.INSTANCE;
        }

        public final Object invoke(Continuation<? super Unit> continuation) {
            return create(continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Inject
    public ResortCardInfoManager(@NotNull ResortStaticContentRepository resortStaticContentRepository, @NotNull AccessManager accessManager, @NotNull Executor executor) {
        Intrinsics.checkNotNullParameter(resortStaticContentRepository, "resortStaticContentRepository");
        Intrinsics.checkNotNullParameter(accessManager, "accessManager");
        Intrinsics.checkNotNullParameter(executor, "executor");
        this.resortStaticContentRepository = resortStaticContentRepository;
        this.accessManager = accessManager;
        this.executor = executor;
    }

    @Nullable
    public ResortCardInfo getResortCardInfo(@Nullable String facilityId, @NotNull String state, @NotNull String keyView) {
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(keyView, "keyView");
        return (ResortCardInfo) this.executor.launchRunBlocking(new AnonymousClass1(facilityId, this, state, keyView, null));
    }

    public void getResortCardState(@NotNull ResortItem resortItem, @NotNull Function2<? super String, ? super ResortCardInfo, Unit> checkState) {
        Intrinsics.checkNotNullParameter(resortItem, "resortItem");
        Intrinsics.checkNotNullParameter(checkState, "checkState");
        this.executor.launchInNetWorkThreadWithScope(new C00671(resortItem, checkState, null));
    }

    public void getResortCardStatus(@Nullable ResortItem resortItem, @Nullable ResortCardInfo resortCardInfo, @NotNull Function3<? super String, ? super Integer, ? super ResortItem, Unit> checkStatus) {
        Intrinsics.checkNotNullParameter(checkStatus, "checkStatus");
        this.executor.launchInNetWorkThreadWithScope(new C00681(resortItem, resortCardInfo, checkStatus, null));
    }
}
