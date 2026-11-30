package lv;

import com.disney.wdpro.commercecheckout.ui.mvp.presenters.CouchbaseResourceConstants;
import com.disney.wdpro.dash.dao.f0;
import com.disney.wdpro.hawkeye.domain.products.model.HawkeyeProduct;
import com.disney.wdpro.hawkeye.ui.hub.magicbands.k;
import com.disney.wdpro.ma.support.assets.MAAssetType;
import com.disney.wdpro.ma.support.core.common.TextWithAccessibility;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b`\u0018\u00002\u00020\u0001:\u0002\u0007\tJ\u001f\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H&¢\u0006\u0004\b\u0007\u0010\bø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\nÀ\u0006\u0001"}, d2 = {"Llv/a;", "", "Lhr/a;", "screenContent", "Llv/a$a;", "dataScreenFactoryModel", "Lcom/disney/wdpro/hawkeye/ui/hub/magicbands/k$a;", "a", "(Lhr/a;Llv/a$a;)Lcom/disney/wdpro/hawkeye/ui/hub/magicbands/k$a;", "b", "hawkeye-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface a {

    /* JADX INFO: renamed from: lv.a$a, reason: collision with other inner class name */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0002\u0002\u0003\u0082\u0001\u0002\u0004\u0005ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0006À\u0006\u0001"}, d2 = {"Llv/a$a;", "", "b", "a", "Llv/a$a$a;", "Llv/a$a$b;", "hawkeye-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public interface InterfaceC0133a {

        /* JADX INFO: renamed from: lv.a$a$a, reason: collision with other inner class name */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Llv/a$a$a;", "Llv/a$a;", "<init>", "()V", "hawkeye-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class C0134a implements InterfaceC0133a {
            public static final int $stable = 0;

            @NotNull
            public static final C0134a INSTANCE = new C0134a();

            private C0134a() {
            }
        }

        /* JADX INFO: renamed from: lv.a$a$b, reason: from toString */
        @Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0010\b\u0087\b\u0018\u00002\u00020\u0001B7\u0012\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0011\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u001a\u0010\u0015\u001a\u00020\u00072\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013HÖ\u0003¢\u0006\u0004\b\u0015\u0010\u0016R\u001f\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\b\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\n\u0010 \u001a\u0004\b!\u0010\"¨\u0006#"}, d2 = {"Llv/a$a$b;", "Llv/a$a;", "", "Lcom/disney/wdpro/hawkeye/domain/products/model/HawkeyeProduct;", "magicBandList", "Llv/i;", "magicBandsCtaListener", "", "isReassignFlowAllowed", "Llv/h;", "learnMoreCtaListener", "<init>", "(Ljava/util/List;Llv/i;ZLlv/h;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "Ljava/util/List;", "b", "()Ljava/util/List;", "Llv/i;", "c", "()Llv/i;", "Z", "d", "()Z", "Llv/h;", "a", "()Llv/h;", "hawkeye-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class ProductListModel implements InterfaceC0133a {
            public static final int $stable = 8;
            private final boolean isReassignFlowAllowed;

            @NotNull
            private final LearnMoreCtaListener learnMoreCtaListener;

            @Nullable
            private final List<HawkeyeProduct> magicBandList;

            @Nullable
            private final MagicBandsStateCtaListener magicBandsCtaListener;

            public ProductListModel(@Nullable List<HawkeyeProduct> list, @Nullable MagicBandsStateCtaListener magicBandsStateCtaListener, boolean z, @NotNull LearnMoreCtaListener learnMoreCtaListener) {
                Intrinsics.checkNotNullParameter(learnMoreCtaListener, "learnMoreCtaListener");
                this.magicBandList = list;
                this.magicBandsCtaListener = magicBandsStateCtaListener;
                this.isReassignFlowAllowed = z;
                this.learnMoreCtaListener = learnMoreCtaListener;
            }

            @NotNull
            /* JADX INFO: renamed from: a, reason: from getter */
            public final LearnMoreCtaListener getLearnMoreCtaListener() {
                return this.learnMoreCtaListener;
            }

            @Nullable
            public final List<HawkeyeProduct> b() {
                return this.magicBandList;
            }

            @Nullable
            /* JADX INFO: renamed from: c, reason: from getter */
            public final MagicBandsStateCtaListener getMagicBandsCtaListener() {
                return this.magicBandsCtaListener;
            }

            /* JADX INFO: renamed from: d, reason: from getter */
            public final boolean getIsReassignFlowAllowed() {
                return this.isReassignFlowAllowed;
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof ProductListModel)) {
                    return false;
                }
                ProductListModel productListModel = (ProductListModel) other;
                return Intrinsics.areEqual(this.magicBandList, productListModel.magicBandList) && Intrinsics.areEqual(this.magicBandsCtaListener, productListModel.magicBandsCtaListener) && this.isReassignFlowAllowed == productListModel.isReassignFlowAllowed && Intrinsics.areEqual(this.learnMoreCtaListener, productListModel.learnMoreCtaListener);
            }

            public int hashCode() {
                List<HawkeyeProduct> list = this.magicBandList;
                int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
                MagicBandsStateCtaListener magicBandsStateCtaListener = this.magicBandsCtaListener;
                return ((((iHashCode + (magicBandsStateCtaListener != null ? magicBandsStateCtaListener.hashCode() : 0)) * 31) + Boolean.hashCode(this.isReassignFlowAllowed)) * 31) + this.learnMoreCtaListener.hashCode();
            }

            @NotNull
            public String toString() {
                return "ProductListModel(magicBandList=" + this.magicBandList + ", magicBandsCtaListener=" + this.magicBandsCtaListener + ", isReassignFlowAllowed=" + this.isReassignFlowAllowed + ", learnMoreCtaListener=" + this.learnMoreCtaListener + ")";
            }
        }
    }

    /* JADX INFO: renamed from: lv.a$b, reason: from toString */
    @Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0011\b\u0087\b\u0018\u00002\u00020\u0001:\u0003#& BP\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012%\b\u0002\u0010\f\u001a\u001f\u0012\u0013\u0012\u00110\u0002¢\u0006\f\b\t\u0012\b\b\n\u0012\u0004\b\b(\u0003\u0012\u0004\u0012\u00020\u000b\u0018\u00010\b\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\r¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0011\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0014\u001a\u00020\u0013HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u001a\u0010\u0018\u001a\u00020\u00172\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0018\u0010\u0019R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u001a\u001a\u0004\b\u001b\u0010\u0012R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u001f\u001a\u0004\b \u0010!R4\u0010\f\u001a\u001f\u0012\u0013\u0012\u00110\u0002¢\u0006\f\b\t\u0012\b\b\n\u0012\u0004\b\b(\u0003\u0012\u0004\u0012\u00020\u000b\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b\f\u0010\"\u001a\u0004\b#\u0010$R\u0019\u0010\u000e\u001a\u0004\u0018\u00010\r8\u0006¢\u0006\f\n\u0004\b\u000e\u0010%\u001a\u0004\b&\u0010'¨\u0006("}, d2 = {"Llv/a$b;", "", "", "xbandId", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "mbpDescription", "Llv/a$b$b;", "mbpAssetConfig", "Lkotlin/Function1;", "Lkotlin/ParameterName;", f0.NAME_PROPERTY, "", "goToDetailsListener", "Llv/a$b$a;", "cta", "<init>", "(Ljava/lang/String;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Llv/a$b$b;Lkotlin/jvm/functions/Function1;Llv/a$b$a;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "e", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "d", "()Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "Llv/a$b$b;", "c", "()Llv/a$b$b;", "Lkotlin/jvm/functions/Function1;", "b", "()Lkotlin/jvm/functions/Function1;", "Llv/a$b$a;", "a", "()Llv/a$b$a;", "hawkeye-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class HawkeyeProductUiModel {
        public static final int $stable = 8;

        @Nullable
        private final CtaMagicBandPlus cta;

        @Nullable
        private final Function1<String, Unit> goToDetailsListener;

        @NotNull
        private final MbpAssetConfig mbpAssetConfig;

        @NotNull
        private final TextWithAccessibility mbpDescription;

        @NotNull
        private final String xbandId;

        /* JADX INFO: renamed from: lv.a$b$a, reason: collision with other inner class name and from toString */
        @Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\f\b\u0087\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u000e\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u001f\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\b\u0010\u001b\u001a\u0004\b\u001c\u0010\u001d¨\u0006\u001e"}, d2 = {"Llv/a$b$a;", "", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "ctaText", "Lcom/disney/wdpro/ma/support/assets/MAAssetType;", CouchbaseResourceConstants.PRICING_MODAL_ICON, "Lkotlin/Function0;", "", "ctaListener", "<init>", "(Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/support/assets/MAAssetType;Lkotlin/jvm/functions/Function0;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "b", "()Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "Lcom/disney/wdpro/ma/support/assets/MAAssetType;", "c", "()Lcom/disney/wdpro/ma/support/assets/MAAssetType;", "Lkotlin/jvm/functions/Function0;", "a", "()Lkotlin/jvm/functions/Function0;", "hawkeye-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class CtaMagicBandPlus {
            public static final int $stable = 8;

            @Nullable
            private final Function0<Unit> ctaListener;

            @NotNull
            private final TextWithAccessibility ctaText;

            @NotNull
            private final MAAssetType icon;

            public CtaMagicBandPlus(@NotNull TextWithAccessibility textWithAccessibility, @NotNull MAAssetType mAAssetType, @Nullable Function0<Unit> function0) {
                Intrinsics.checkNotNullParameter(textWithAccessibility, "ctaText");
                Intrinsics.checkNotNullParameter(mAAssetType, CouchbaseResourceConstants.PRICING_MODAL_ICON);
                this.ctaText = textWithAccessibility;
                this.icon = mAAssetType;
                this.ctaListener = function0;
            }

            @Nullable
            public final Function0<Unit> a() {
                return this.ctaListener;
            }

            @NotNull
            /* JADX INFO: renamed from: b, reason: from getter */
            public final TextWithAccessibility getCtaText() {
                return this.ctaText;
            }

            @NotNull
            /* JADX INFO: renamed from: c, reason: from getter */
            public final MAAssetType getIcon() {
                return this.icon;
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof CtaMagicBandPlus)) {
                    return false;
                }
                CtaMagicBandPlus ctaMagicBandPlus = (CtaMagicBandPlus) other;
                return Intrinsics.areEqual(this.ctaText, ctaMagicBandPlus.ctaText) && Intrinsics.areEqual(this.icon, ctaMagicBandPlus.icon) && Intrinsics.areEqual(this.ctaListener, ctaMagicBandPlus.ctaListener);
            }

            public int hashCode() {
                int iHashCode = ((this.ctaText.hashCode() * 31) + this.icon.hashCode()) * 31;
                Function0<Unit> function0 = this.ctaListener;
                return iHashCode + (function0 == null ? 0 : function0.hashCode());
            }

            @NotNull
            public String toString() {
                return "CtaMagicBandPlus(ctaText=" + this.ctaText + ", icon=" + this.icon + ", ctaListener=" + this.ctaListener + ")";
            }
        }

        /* JADX INFO: renamed from: lv.a$b$b, reason: collision with other inner class name and from toString */
        @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, d2 = {"Llv/a$b$b;", "", "Llv/a$b$c;", "alpha", "Lcom/disney/wdpro/ma/support/assets/MAAssetType;", "magicBandPlusAsset", "<init>", "(Llv/a$b$c;Lcom/disney/wdpro/ma/support/assets/MAAssetType;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Llv/a$b$c;", "a", "()Llv/a$b$c;", "Lcom/disney/wdpro/ma/support/assets/MAAssetType;", "b", "()Lcom/disney/wdpro/ma/support/assets/MAAssetType;", "hawkeye-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class MbpAssetConfig {
            public static final int $stable = 8;

            @NotNull
            private final c alpha;

            @NotNull
            private final MAAssetType magicBandPlusAsset;

            public MbpAssetConfig(@NotNull c cVar, @NotNull MAAssetType mAAssetType) {
                Intrinsics.checkNotNullParameter(cVar, "alpha");
                Intrinsics.checkNotNullParameter(mAAssetType, "magicBandPlusAsset");
                this.alpha = cVar;
                this.magicBandPlusAsset = mAAssetType;
            }

            @NotNull
            /* JADX INFO: renamed from: a, reason: from getter */
            public final c getAlpha() {
                return this.alpha;
            }

            @NotNull
            /* JADX INFO: renamed from: b, reason: from getter */
            public final MAAssetType getMagicBandPlusAsset() {
                return this.magicBandPlusAsset;
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof MbpAssetConfig)) {
                    return false;
                }
                MbpAssetConfig mbpAssetConfig = (MbpAssetConfig) other;
                return this.alpha == mbpAssetConfig.alpha && Intrinsics.areEqual(this.magicBandPlusAsset, mbpAssetConfig.magicBandPlusAsset);
            }

            public int hashCode() {
                return (this.alpha.hashCode() * 31) + this.magicBandPlusAsset.hashCode();
            }

            @NotNull
            public String toString() {
                return "MbpAssetConfig(alpha=" + this.alpha + ", magicBandPlusAsset=" + this.magicBandPlusAsset + ")";
            }
        }

        /* JADX INFO: renamed from: lv.a$b$c */
        @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u0007\n\u0002\b\t\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0006\u001a\u0004\b\u0007\u0010\bj\u0002\b\tj\u0002\b\n¨\u0006\u000b"}, d2 = {"Llv/a$b$c;", "", "", "value", "<init>", "(Ljava/lang/String;IF)V", "F", "getValue", "()F", "ALPHA_100", "ALPHA_50", "hawkeye-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public enum c {
            ALPHA_100(1.0f),
            ALPHA_50(0.5f);

            private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());
            private final float value;

            c(float f) {
                this.value = f;
            }

            @NotNull
            public static EnumEntries<c> getEntries() {
                return $ENTRIES;
            }

            public final float getValue() {
                return this.value;
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        public HawkeyeProductUiModel(@NotNull String str, @NotNull TextWithAccessibility textWithAccessibility, @NotNull MbpAssetConfig mbpAssetConfig, @Nullable Function1<? super String, Unit> function1, @Nullable CtaMagicBandPlus ctaMagicBandPlus) {
            Intrinsics.checkNotNullParameter(str, "xbandId");
            Intrinsics.checkNotNullParameter(textWithAccessibility, "mbpDescription");
            Intrinsics.checkNotNullParameter(mbpAssetConfig, "mbpAssetConfig");
            this.xbandId = str;
            this.mbpDescription = textWithAccessibility;
            this.mbpAssetConfig = mbpAssetConfig;
            this.goToDetailsListener = function1;
            this.cta = ctaMagicBandPlus;
        }

        @Nullable
        /* JADX INFO: renamed from: a, reason: from getter */
        public final CtaMagicBandPlus getCta() {
            return this.cta;
        }

        @Nullable
        public final Function1<String, Unit> b() {
            return this.goToDetailsListener;
        }

        @NotNull
        /* JADX INFO: renamed from: c, reason: from getter */
        public final MbpAssetConfig getMbpAssetConfig() {
            return this.mbpAssetConfig;
        }

        @NotNull
        /* JADX INFO: renamed from: d, reason: from getter */
        public final TextWithAccessibility getMbpDescription() {
            return this.mbpDescription;
        }

        @NotNull
        /* JADX INFO: renamed from: e, reason: from getter */
        public final String getXbandId() {
            return this.xbandId;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof HawkeyeProductUiModel)) {
                return false;
            }
            HawkeyeProductUiModel hawkeyeProductUiModel = (HawkeyeProductUiModel) other;
            return Intrinsics.areEqual(this.xbandId, hawkeyeProductUiModel.xbandId) && Intrinsics.areEqual(this.mbpDescription, hawkeyeProductUiModel.mbpDescription) && Intrinsics.areEqual(this.mbpAssetConfig, hawkeyeProductUiModel.mbpAssetConfig) && Intrinsics.areEqual(this.goToDetailsListener, hawkeyeProductUiModel.goToDetailsListener) && Intrinsics.areEqual(this.cta, hawkeyeProductUiModel.cta);
        }

        public int hashCode() {
            int iHashCode = ((((this.xbandId.hashCode() * 31) + this.mbpDescription.hashCode()) * 31) + this.mbpAssetConfig.hashCode()) * 31;
            Function1<String, Unit> function1 = this.goToDetailsListener;
            int iHashCode2 = (iHashCode + (function1 == null ? 0 : function1.hashCode())) * 31;
            CtaMagicBandPlus ctaMagicBandPlus = this.cta;
            return iHashCode2 + (ctaMagicBandPlus != null ? ctaMagicBandPlus.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "HawkeyeProductUiModel(xbandId=" + this.xbandId + ", mbpDescription=" + this.mbpDescription + ", mbpAssetConfig=" + this.mbpAssetConfig + ", goToDetailsListener=" + this.goToDetailsListener + ", cta=" + this.cta + ")";
        }
    }

    @NotNull
    k.a a(@NotNull hr.a screenContent, @NotNull InterfaceC0133a dataScreenFactoryModel);
}
