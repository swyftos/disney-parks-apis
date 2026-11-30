package com.disney.wdpro.ma.orion.cms.dynamicdata.purchased_show_party_modal;

import com.disney.wdpro.analytics.o;
import com.disney.wdpro.ma.orion.cms.dynamicdata.purchased_show_party_modal.helper.PamShowPartyDocumentProvider;
import com.disney.wdpro.ma.orion.cms.dynamicdata.v2.raw_content.pre_arrival_common.ProductTitle;
import com.disney.wdpro.ma.orion.cms.dynamicdata.v2.raw_content.premier_common.ProductTitleRaw;
import com.disney.wdpro.ma.support.core.mappers.ModelMapper;
import com.disney.wdpro.ma.support.core.result.Result;
import com.disney.wdpro.ma.support.couchbase.MAScreenContentSuspendRepository;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u0013B-\b\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00020\u0005\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ \u0010\u000e\u001a\u0012\u0012\u0004\u0012\u00020\u00020\fj\b\u0012\u0004\u0012\u00020\u0002`\rH\u0096@¢\u0006\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\u0010R \u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u0011R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0012¨\u0006\u0014"}, d2 = {"Lcom/disney/wdpro/ma/orion/cms/dynamicdata/purchased_show_party_modal/PamPurchasedPartyModalScreenContentRepositoryImpl;", "Lcom/disney/wdpro/ma/support/couchbase/MAScreenContentSuspendRepository;", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/purchased_show_party_modal/PamPurchasedPartyModalScreenContent;", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/purchased_show_party_modal/helper/PamShowPartyDocumentProvider;", "pamShowPartyDocumentProvider", "Lcom/disney/wdpro/ma/support/core/mappers/ModelMapper;", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/purchased_show_party_modal/PamPurchasedPartyModalScreenContentRepositoryImpl$PamPurchasedPartyDocument;", "screenContentMapper", "Lcom/disney/wdpro/analytics/o;", "crashHelper", "<init>", "(Lcom/disney/wdpro/ma/orion/cms/dynamicdata/purchased_show_party_modal/helper/PamShowPartyDocumentProvider;Lcom/disney/wdpro/ma/support/core/mappers/ModelMapper;Lcom/disney/wdpro/analytics/o;)V", "Lcom/disney/wdpro/ma/support/core/result/Result;", "Lcom/disney/wdpro/ma/support/core/result/MAResult;", "getScreenContent", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/purchased_show_party_modal/helper/PamShowPartyDocumentProvider;", "Lcom/disney/wdpro/ma/support/core/mappers/ModelMapper;", "Lcom/disney/wdpro/analytics/o;", "PamPurchasedPartyDocument", "orion-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nPamPurchasedPartyModalScreenContentRepositoryImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PamPurchasedPartyModalScreenContentRepositoryImpl.kt\ncom/disney/wdpro/ma/orion/cms/dynamicdata/purchased_show_party_modal/PamPurchasedPartyModalScreenContentRepositoryImpl\n+ 2 MAResultExtensions.kt\ncom/disney/wdpro/ma/support/core/result/MAResultExtensionsKt\n+ 3 Result.kt\ncom/disney/wdpro/ma/support/core/result/ResultKt\n*L\n1#1,37:1\n27#2,2:38\n29#2,3:44\n138#3,4:40\n*S KotlinDebug\n*F\n+ 1 PamPurchasedPartyModalScreenContentRepositoryImpl.kt\ncom/disney/wdpro/ma/orion/cms/dynamicdata/purchased_show_party_modal/PamPurchasedPartyModalScreenContentRepositoryImpl\n*L\n27#1:38,2\n27#1:44,3\n31#1:40,4\n*E\n"})
public final class PamPurchasedPartyModalScreenContentRepositoryImpl implements MAScreenContentSuspendRepository<PamPurchasedPartyModalScreenContent> {

    @NotNull
    private final o crashHelper;

    @NotNull
    private final PamShowPartyDocumentProvider pamShowPartyDocumentProvider;

    @NotNull
    private final ModelMapper<PamPurchasedPartyDocument, PamPurchasedPartyModalScreenContent> screenContentMapper;

    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u000b\u0010\f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0005HÆ\u0003J!\u0010\u000e\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0016"}, d2 = {"Lcom/disney/wdpro/ma/orion/cms/dynamicdata/purchased_show_party_modal/PamPurchasedPartyModalScreenContentRepositoryImpl$PamPurchasedPartyDocument;", "", "productTitleRaw", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/raw_content/premier_common/ProductTitleRaw;", "productTitle", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/raw_content/pre_arrival_common/ProductTitle;", "<init>", "(Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/raw_content/premier_common/ProductTitleRaw;Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/raw_content/pre_arrival_common/ProductTitle;)V", "getProductTitleRaw", "()Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/raw_content/premier_common/ProductTitleRaw;", "getProductTitle", "()Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/raw_content/pre_arrival_common/ProductTitle;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "orion-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class PamPurchasedPartyDocument {

        @Nullable
        private final ProductTitle productTitle;

        @Nullable
        private final ProductTitleRaw productTitleRaw;

        public PamPurchasedPartyDocument(@Nullable ProductTitleRaw productTitleRaw, @Nullable ProductTitle productTitle) {
            this.productTitleRaw = productTitleRaw;
            this.productTitle = productTitle;
        }

        public static /* synthetic */ PamPurchasedPartyDocument copy$default(PamPurchasedPartyDocument pamPurchasedPartyDocument, ProductTitleRaw productTitleRaw, ProductTitle productTitle, int i, Object obj) {
            if ((i & 1) != 0) {
                productTitleRaw = pamPurchasedPartyDocument.productTitleRaw;
            }
            if ((i & 2) != 0) {
                productTitle = pamPurchasedPartyDocument.productTitle;
            }
            return pamPurchasedPartyDocument.copy(productTitleRaw, productTitle);
        }

        @Nullable
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final ProductTitleRaw getProductTitleRaw() {
            return this.productTitleRaw;
        }

        @Nullable
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final ProductTitle getProductTitle() {
            return this.productTitle;
        }

        @NotNull
        public final PamPurchasedPartyDocument copy(@Nullable ProductTitleRaw productTitleRaw, @Nullable ProductTitle productTitle) {
            return new PamPurchasedPartyDocument(productTitleRaw, productTitle);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof PamPurchasedPartyDocument)) {
                return false;
            }
            PamPurchasedPartyDocument pamPurchasedPartyDocument = (PamPurchasedPartyDocument) other;
            return Intrinsics.areEqual(this.productTitleRaw, pamPurchasedPartyDocument.productTitleRaw) && Intrinsics.areEqual(this.productTitle, pamPurchasedPartyDocument.productTitle);
        }

        @Nullable
        public final ProductTitle getProductTitle() {
            return this.productTitle;
        }

        @Nullable
        public final ProductTitleRaw getProductTitleRaw() {
            return this.productTitleRaw;
        }

        public int hashCode() {
            ProductTitleRaw productTitleRaw = this.productTitleRaw;
            int iHashCode = (productTitleRaw == null ? 0 : productTitleRaw.hashCode()) * 31;
            ProductTitle productTitle = this.productTitle;
            return iHashCode + (productTitle != null ? productTitle.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "PamPurchasedPartyDocument(productTitleRaw=" + this.productTitleRaw + ", productTitle=" + this.productTitle + ")";
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.ma.orion.cms.dynamicdata.purchased_show_party_modal.PamPurchasedPartyModalScreenContentRepositoryImpl$getScreenContent$1, reason: invalid class name */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.ma.orion.cms.dynamicdata.purchased_show_party_modal.PamPurchasedPartyModalScreenContentRepositoryImpl", f = "PamPurchasedPartyModalScreenContentRepositoryImpl.kt", i = {0, 0, 0, 1, 1, 1, 1}, l = {28, 29}, m = "getScreenContent", n = {"crashHelper$iv", "$i$f$runCatchingWith", "$i$a$-runCatchingWith-PamPurchasedPartyModalScreenContentRepositoryImpl$getScreenContent$2", "crashHelper$iv", "premierTitleData", "$i$f$runCatchingWith", "$i$a$-runCatchingWith-PamPurchasedPartyModalScreenContentRepositoryImpl$getScreenContent$2"}, s = {"L$0", "I$0", "I$1", "L$0", "L$1", "I$0", "I$1"}, v = 1)
    static final class AnonymousClass1 extends ContinuationImpl {
        int I$0;
        int I$1;
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return PamPurchasedPartyModalScreenContentRepositoryImpl.this.getScreenContent(this);
        }
    }

    @Inject
    public PamPurchasedPartyModalScreenContentRepositoryImpl(@NotNull PamShowPartyDocumentProvider pamShowPartyDocumentProvider, @NotNull ModelMapper<PamPurchasedPartyDocument, PamPurchasedPartyModalScreenContent> modelMapper, @NotNull o oVar) {
        Intrinsics.checkNotNullParameter(pamShowPartyDocumentProvider, "pamShowPartyDocumentProvider");
        Intrinsics.checkNotNullParameter(modelMapper, "screenContentMapper");
        Intrinsics.checkNotNullParameter(oVar, "crashHelper");
        this.pamShowPartyDocumentProvider = pamShowPartyDocumentProvider;
        this.screenContentMapper = modelMapper;
        this.crashHelper = oVar;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Nullable
    public Object getScreenContent(@NotNull Continuation<? super Result<PamPurchasedPartyModalScreenContent>> continuation) {
        AnonymousClass1 anonymousClass1;
        o oVar;
        int i;
        o oVar2;
        int i2;
        ProductTitleRaw productTitleRaw;
        if (continuation instanceof AnonymousClass1) {
            anonymousClass1 = (AnonymousClass1) continuation;
            int i3 = anonymousClass1.label;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                anonymousClass1.label = i3 - Integer.MIN_VALUE;
            } else {
                anonymousClass1 = new AnonymousClass1(continuation);
            }
        } else {
            anonymousClass1 = new AnonymousClass1(continuation);
        }
        Object obj = anonymousClass1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i4 = anonymousClass1.label;
        if (i4 == 0) {
            ResultKt.throwOnFailure(obj);
            o oVar3 = this.crashHelper;
            try {
                PamShowPartyDocumentProvider pamShowPartyDocumentProvider = this.pamShowPartyDocumentProvider;
                anonymousClass1.L$0 = oVar3;
                anonymousClass1.I$0 = 0;
                anonymousClass1.I$1 = 0;
                anonymousClass1.label = 1;
                Object premierTitleData = pamShowPartyDocumentProvider.getPremierTitleData(anonymousClass1);
                if (premierTitleData != coroutine_suspended) {
                    i = 0;
                    oVar2 = oVar3;
                    obj = premierTitleData;
                    i2 = 0;
                }
                return coroutine_suspended;
            } catch (Exception e) {
                e = e;
                oVar = oVar3;
                oVar.recordHandledException(e);
                return new Result.Failure(e);
            }
        }
        if (i4 != 1) {
            if (i4 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            productTitleRaw = (ProductTitleRaw) anonymousClass1.L$1;
            oVar = (o) anonymousClass1.L$0;
            try {
                ResultKt.throwOnFailure(obj);
                try {
                    return new Result.Success((PamPurchasedPartyModalScreenContent) this.screenContentMapper.map(new PamPurchasedPartyDocument(productTitleRaw, (ProductTitle) obj)));
                } catch (Exception e2) {
                    return new Result.Failure(e2);
                }
            } catch (Exception e3) {
                e = e3;
                oVar.recordHandledException(e);
                return new Result.Failure(e);
            }
        }
        i2 = anonymousClass1.I$1;
        i = anonymousClass1.I$0;
        oVar2 = (o) anonymousClass1.L$0;
        try {
            ResultKt.throwOnFailure(obj);
        } catch (Exception e4) {
            e = e4;
            oVar = oVar2;
            oVar.recordHandledException(e);
            return new Result.Failure(e);
        }
        ProductTitleRaw productTitleRaw2 = (ProductTitleRaw) obj;
        PamShowPartyDocumentProvider pamShowPartyDocumentProvider2 = this.pamShowPartyDocumentProvider;
        anonymousClass1.L$0 = oVar2;
        anonymousClass1.L$1 = productTitleRaw2;
        anonymousClass1.I$0 = i;
        anonymousClass1.I$1 = i2;
        anonymousClass1.label = 2;
        Object productTitleRawData = pamShowPartyDocumentProvider2.getProductTitleRawData(anonymousClass1);
        if (productTitleRawData != coroutine_suspended) {
            productTitleRaw = productTitleRaw2;
            obj = productTitleRawData;
            oVar = oVar2;
            return new Result.Success((PamPurchasedPartyModalScreenContent) this.screenContentMapper.map(new PamPurchasedPartyDocument(productTitleRaw, (ProductTitle) obj)));
        }
        return coroutine_suspended;
    }
}
