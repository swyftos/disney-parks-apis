package com.disney.wdpro.ma.orion.cms.dynamicdata.purchased_entitlement_modal;

import com.disney.wdpro.analytics.o;
import com.disney.wdpro.ma.orion.cms.dynamicdata.purchased_entitlement_modal.helper.PamDocumentProvider;
import com.disney.wdpro.ma.orion.cms.dynamicdata.v2.raw_content.bundle_banner.OrionCMSBundleBannerDocument;
import com.disney.wdpro.ma.orion.cms.dynamicdata.v2.raw_content.pre_arrival_common.ProductTitle;
import com.disney.wdpro.ma.orion.cms.dynamicdata.v2.raw_content.premier_common.ProductTitleRaw;
import com.disney.wdpro.ma.support.core.mappers.ModelMapper;
import com.disney.wdpro.ma.support.core.result.Result;
import com.disney.wdpro.ma.support.couchbase.MAScreenContentSuspendRepository;
import com.looksery.sdk.touch.Gestures;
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
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u0013B-\b\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00020\u0005\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ \u0010\u000e\u001a\u0012\u0012\u0004\u0012\u00020\u00020\fj\b\u0012\u0004\u0012\u00020\u0002`\rH\u0096@¢\u0006\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\u0010R \u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u0011R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0012¨\u0006\u0014"}, d2 = {"Lcom/disney/wdpro/ma/orion/cms/dynamicdata/purchased_entitlement_modal/PamPurchasedEntitlementModalScreenContentRepositoryImpl;", "Lcom/disney/wdpro/ma/support/couchbase/MAScreenContentSuspendRepository;", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/purchased_entitlement_modal/PamPurchasedEntitlementModalScreenContent;", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/purchased_entitlement_modal/helper/PamDocumentProvider;", "pamDocumentProvider", "Lcom/disney/wdpro/ma/support/core/mappers/ModelMapper;", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/purchased_entitlement_modal/PamPurchasedEntitlementModalScreenContentRepositoryImpl$PamPurchasedEntitlementDocument;", "screenContentMapper", "Lcom/disney/wdpro/analytics/o;", "crashHelper", "<init>", "(Lcom/disney/wdpro/ma/orion/cms/dynamicdata/purchased_entitlement_modal/helper/PamDocumentProvider;Lcom/disney/wdpro/ma/support/core/mappers/ModelMapper;Lcom/disney/wdpro/analytics/o;)V", "Lcom/disney/wdpro/ma/support/core/result/Result;", "Lcom/disney/wdpro/ma/support/core/result/MAResult;", "getScreenContent", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/purchased_entitlement_modal/helper/PamDocumentProvider;", "Lcom/disney/wdpro/ma/support/core/mappers/ModelMapper;", "Lcom/disney/wdpro/analytics/o;", "PamPurchasedEntitlementDocument", "orion-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nPamPurchasedEntitlementModalScreenContentRepositoryImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PamPurchasedEntitlementModalScreenContentRepositoryImpl.kt\ncom/disney/wdpro/ma/orion/cms/dynamicdata/purchased_entitlement_modal/PamPurchasedEntitlementModalScreenContentRepositoryImpl\n+ 2 MAResultExtensions.kt\ncom/disney/wdpro/ma/support/core/result/MAResultExtensionsKt\n+ 3 Result.kt\ncom/disney/wdpro/ma/support/core/result/ResultKt\n*L\n1#1,40:1\n27#2,2:41\n29#2,3:47\n138#3,4:43\n*S KotlinDebug\n*F\n+ 1 PamPurchasedEntitlementModalScreenContentRepositoryImpl.kt\ncom/disney/wdpro/ma/orion/cms/dynamicdata/purchased_entitlement_modal/PamPurchasedEntitlementModalScreenContentRepositoryImpl\n*L\n29#1:41,2\n29#1:47,3\n34#1:43,4\n*E\n"})
public final class PamPurchasedEntitlementModalScreenContentRepositoryImpl implements MAScreenContentSuspendRepository<PamPurchasedEntitlementModalScreenContent> {

    @NotNull
    private final o crashHelper;

    @NotNull
    private final PamDocumentProvider pamDocumentProvider;

    @NotNull
    private final ModelMapper<PamPurchasedEntitlementDocument, PamPurchasedEntitlementModalScreenContent> screenContentMapper;

    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B%\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\b\u0010\tJ\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0007HÆ\u0003J-\u0010\u0013\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÆ\u0001J\u0013\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001J\t\u0010\u0019\u001a\u00020\u001aHÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001b"}, d2 = {"Lcom/disney/wdpro/ma/orion/cms/dynamicdata/purchased_entitlement_modal/PamPurchasedEntitlementModalScreenContentRepositoryImpl$PamPurchasedEntitlementDocument;", "", "productTitleRaw", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/raw_content/premier_common/ProductTitleRaw;", "productTitle", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/raw_content/pre_arrival_common/ProductTitle;", "bundleBannerContent", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/raw_content/bundle_banner/OrionCMSBundleBannerDocument;", "<init>", "(Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/raw_content/premier_common/ProductTitleRaw;Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/raw_content/pre_arrival_common/ProductTitle;Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/raw_content/bundle_banner/OrionCMSBundleBannerDocument;)V", "getProductTitleRaw", "()Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/raw_content/premier_common/ProductTitleRaw;", "getProductTitle", "()Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/raw_content/pre_arrival_common/ProductTitle;", "getBundleBannerContent", "()Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/raw_content/bundle_banner/OrionCMSBundleBannerDocument;", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "", "orion-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class PamPurchasedEntitlementDocument {

        @Nullable
        private final OrionCMSBundleBannerDocument bundleBannerContent;

        @Nullable
        private final ProductTitle productTitle;

        @Nullable
        private final ProductTitleRaw productTitleRaw;

        public PamPurchasedEntitlementDocument(@Nullable ProductTitleRaw productTitleRaw, @Nullable ProductTitle productTitle, @Nullable OrionCMSBundleBannerDocument orionCMSBundleBannerDocument) {
            this.productTitleRaw = productTitleRaw;
            this.productTitle = productTitle;
            this.bundleBannerContent = orionCMSBundleBannerDocument;
        }

        public static /* synthetic */ PamPurchasedEntitlementDocument copy$default(PamPurchasedEntitlementDocument pamPurchasedEntitlementDocument, ProductTitleRaw productTitleRaw, ProductTitle productTitle, OrionCMSBundleBannerDocument orionCMSBundleBannerDocument, int i, Object obj) {
            if ((i & 1) != 0) {
                productTitleRaw = pamPurchasedEntitlementDocument.productTitleRaw;
            }
            if ((i & 2) != 0) {
                productTitle = pamPurchasedEntitlementDocument.productTitle;
            }
            if ((i & 4) != 0) {
                orionCMSBundleBannerDocument = pamPurchasedEntitlementDocument.bundleBannerContent;
            }
            return pamPurchasedEntitlementDocument.copy(productTitleRaw, productTitle, orionCMSBundleBannerDocument);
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

        @Nullable
        /* JADX INFO: renamed from: component3, reason: from getter */
        public final OrionCMSBundleBannerDocument getBundleBannerContent() {
            return this.bundleBannerContent;
        }

        @NotNull
        public final PamPurchasedEntitlementDocument copy(@Nullable ProductTitleRaw productTitleRaw, @Nullable ProductTitle productTitle, @Nullable OrionCMSBundleBannerDocument bundleBannerContent) {
            return new PamPurchasedEntitlementDocument(productTitleRaw, productTitle, bundleBannerContent);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof PamPurchasedEntitlementDocument)) {
                return false;
            }
            PamPurchasedEntitlementDocument pamPurchasedEntitlementDocument = (PamPurchasedEntitlementDocument) other;
            return Intrinsics.areEqual(this.productTitleRaw, pamPurchasedEntitlementDocument.productTitleRaw) && Intrinsics.areEqual(this.productTitle, pamPurchasedEntitlementDocument.productTitle) && Intrinsics.areEqual(this.bundleBannerContent, pamPurchasedEntitlementDocument.bundleBannerContent);
        }

        @Nullable
        public final OrionCMSBundleBannerDocument getBundleBannerContent() {
            return this.bundleBannerContent;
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
            int iHashCode2 = (iHashCode + (productTitle == null ? 0 : productTitle.hashCode())) * 31;
            OrionCMSBundleBannerDocument orionCMSBundleBannerDocument = this.bundleBannerContent;
            return iHashCode2 + (orionCMSBundleBannerDocument != null ? orionCMSBundleBannerDocument.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "PamPurchasedEntitlementDocument(productTitleRaw=" + this.productTitleRaw + ", productTitle=" + this.productTitle + ", bundleBannerContent=" + this.bundleBannerContent + ")";
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.ma.orion.cms.dynamicdata.purchased_entitlement_modal.PamPurchasedEntitlementModalScreenContentRepositoryImpl$getScreenContent$1, reason: invalid class name */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.ma.orion.cms.dynamicdata.purchased_entitlement_modal.PamPurchasedEntitlementModalScreenContentRepositoryImpl", f = "PamPurchasedEntitlementModalScreenContentRepositoryImpl.kt", i = {0, 0, 0, 1, 1, 1, 1, 2, 2, 2, 2, 2}, l = {30, 31, Gestures.TYPE_SWIPE}, m = "getScreenContent", n = {"crashHelper$iv", "$i$f$runCatchingWith", "$i$a$-runCatchingWith-PamPurchasedEntitlementModalScreenContentRepositoryImpl$getScreenContent$2", "crashHelper$iv", "premierTitleData", "$i$f$runCatchingWith", "$i$a$-runCatchingWith-PamPurchasedEntitlementModalScreenContentRepositoryImpl$getScreenContent$2", "crashHelper$iv", "premierTitleData", "productTitleRawData", "$i$f$runCatchingWith", "$i$a$-runCatchingWith-PamPurchasedEntitlementModalScreenContentRepositoryImpl$getScreenContent$2"}, s = {"L$0", "I$0", "I$1", "L$0", "L$1", "I$0", "I$1", "L$0", "L$1", "L$2", "I$0", "I$1"}, v = 1)
    static final class AnonymousClass1 extends ContinuationImpl {
        int I$0;
        int I$1;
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
            this.label |= Integer.MIN_VALUE;
            return PamPurchasedEntitlementModalScreenContentRepositoryImpl.this.getScreenContent(this);
        }
    }

    @Inject
    public PamPurchasedEntitlementModalScreenContentRepositoryImpl(@NotNull PamDocumentProvider pamDocumentProvider, @NotNull ModelMapper<PamPurchasedEntitlementDocument, PamPurchasedEntitlementModalScreenContent> modelMapper, @NotNull o oVar) {
        Intrinsics.checkNotNullParameter(pamDocumentProvider, "pamDocumentProvider");
        Intrinsics.checkNotNullParameter(modelMapper, "screenContentMapper");
        Intrinsics.checkNotNullParameter(oVar, "crashHelper");
        this.pamDocumentProvider = pamDocumentProvider;
        this.screenContentMapper = modelMapper;
        this.crashHelper = oVar;
    }

    /* JADX WARN: Code duplicated, block: B:40:0x00b6  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Nullable
    public Object getScreenContent(@NotNull Continuation<? super Result<PamPurchasedEntitlementModalScreenContent>> continuation) {
        AnonymousClass1 anonymousClass1;
        o oVar;
        int i;
        o oVar2;
        int i2;
        ProductTitleRaw productTitleRaw;
        int i3;
        ProductTitle productTitle;
        Object bundleBannerRawData;
        ProductTitle productTitle2;
        if (continuation instanceof AnonymousClass1) {
            anonymousClass1 = (AnonymousClass1) continuation;
            int i4 = anonymousClass1.label;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                anonymousClass1.label = i4 - Integer.MIN_VALUE;
            } else {
                anonymousClass1 = new AnonymousClass1(continuation);
            }
        } else {
            anonymousClass1 = new AnonymousClass1(continuation);
        }
        Object obj = anonymousClass1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i5 = anonymousClass1.label;
        try {
            if (i5 == 0) {
                ResultKt.throwOnFailure(obj);
                o oVar3 = this.crashHelper;
                try {
                    PamDocumentProvider pamDocumentProvider = this.pamDocumentProvider;
                    anonymousClass1.L$0 = oVar3;
                    anonymousClass1.I$0 = 0;
                    anonymousClass1.I$1 = 0;
                    anonymousClass1.label = 1;
                    Object premierTitleData = pamDocumentProvider.getPremierTitleData(anonymousClass1);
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
            if (i5 != 1) {
                if (i5 != 2) {
                    if (i5 != 3) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    productTitle2 = (ProductTitle) anonymousClass1.L$2;
                    productTitleRaw = (ProductTitleRaw) anonymousClass1.L$1;
                    oVar = (o) anonymousClass1.L$0;
                    try {
                        ResultKt.throwOnFailure(obj);
                        try {
                            return new Result.Success((PamPurchasedEntitlementModalScreenContent) this.screenContentMapper.map(new PamPurchasedEntitlementDocument(productTitleRaw, productTitle2, (OrionCMSBundleBannerDocument) obj)));
                        } catch (Exception e2) {
                            return new Result.Failure(e2);
                        }
                    } catch (Exception e3) {
                        e = e3;
                        oVar.recordHandledException(e);
                        return new Result.Failure(e);
                    }
                }
                int i6 = anonymousClass1.I$1;
                int i7 = anonymousClass1.I$0;
                ProductTitleRaw productTitleRaw2 = (ProductTitleRaw) anonymousClass1.L$1;
                oVar2 = (o) anonymousClass1.L$0;
                ResultKt.throwOnFailure(obj);
                i3 = i6;
                productTitleRaw = productTitleRaw2;
                i = i7;
                productTitle = (ProductTitle) obj;
                PamDocumentProvider pamDocumentProvider2 = this.pamDocumentProvider;
                anonymousClass1.L$0 = oVar2;
                anonymousClass1.L$1 = productTitleRaw;
                anonymousClass1.L$2 = productTitle;
                anonymousClass1.I$0 = i;
                anonymousClass1.I$1 = i3;
                anonymousClass1.label = 3;
                bundleBannerRawData = pamDocumentProvider2.getBundleBannerRawData(anonymousClass1);
                if (bundleBannerRawData != coroutine_suspended) {
                    productTitle2 = productTitle;
                    obj = bundleBannerRawData;
                    oVar = oVar2;
                    return new Result.Success((PamPurchasedEntitlementModalScreenContent) this.screenContentMapper.map(new PamPurchasedEntitlementDocument(productTitleRaw, productTitle2, (OrionCMSBundleBannerDocument) obj)));
                }
                return coroutine_suspended;
            }
            i2 = anonymousClass1.I$1;
            i = anonymousClass1.I$0;
            oVar2 = (o) anonymousClass1.L$0;
            ResultKt.throwOnFailure(obj);
            ProductTitleRaw productTitleRaw3 = (ProductTitleRaw) obj;
            PamDocumentProvider pamDocumentProvider3 = this.pamDocumentProvider;
            anonymousClass1.L$0 = oVar2;
            anonymousClass1.L$1 = productTitleRaw3;
            anonymousClass1.I$0 = i;
            anonymousClass1.I$1 = i2;
            anonymousClass1.label = 2;
            Object productTitleRawData = pamDocumentProvider3.getProductTitleRawData(anonymousClass1);
            if (productTitleRawData != coroutine_suspended) {
                int i8 = i2;
                productTitleRaw = productTitleRaw3;
                obj = productTitleRawData;
                i3 = i8;
                productTitle = (ProductTitle) obj;
                PamDocumentProvider pamDocumentProvider4 = this.pamDocumentProvider;
                anonymousClass1.L$0 = oVar2;
                anonymousClass1.L$1 = productTitleRaw;
                anonymousClass1.L$2 = productTitle;
                anonymousClass1.I$0 = i;
                anonymousClass1.I$1 = i3;
                anonymousClass1.label = 3;
                bundleBannerRawData = pamDocumentProvider4.getBundleBannerRawData(anonymousClass1);
                if (bundleBannerRawData != coroutine_suspended) {
                    productTitle2 = productTitle;
                    obj = bundleBannerRawData;
                    oVar = oVar2;
                    return new Result.Success((PamPurchasedEntitlementModalScreenContent) this.screenContentMapper.map(new PamPurchasedEntitlementDocument(productTitleRaw, productTitle2, (OrionCMSBundleBannerDocument) obj)));
                }
            }
            return coroutine_suspended;
        } catch (Exception e4) {
            e = e4;
            oVar = oVar2;
        }
    }
}
