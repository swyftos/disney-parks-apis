package com.disney.wdpro.ma.orion.cms.dynamicdata;

import com.disney.wdpro.ma.support.couchbase.MagicAccessDocumentValidation;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001:\u0001#BK\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\u001a\u0010\u0005\u001a\u0016\u0012\u0004\u0012\u00020\u0003\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u0007\u0018\u00010\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u000b\u0010\fJ\b\u0010\u0014\u001a\u00020\u0015H\u0016J\u000b\u0010\u0016\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0017\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u001d\u0010\u0018\u001a\u0016\u0012\u0004\u0012\u00020\u0003\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u0007\u0018\u00010\u0006HÆ\u0003J\u000b\u0010\u0019\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001a\u001a\u0004\u0018\u00010\u0003HÆ\u0003JW\u0010\u001b\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\u001c\b\u0002\u0010\u0005\u001a\u0016\u0012\u0004\u0012\u00020\u0003\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u0007\u0018\u00010\u00062\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u001c\u001a\u00020\u001d2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001fHÖ\u0003J\t\u0010 \u001a\u00020!HÖ\u0001J\t\u0010\"\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000eR%\u0010\u0005\u001a\u0016\u0012\u0004\u0012\u00020\u0003\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u0007\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0013\u0010\t\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u000eR\u0013\u0010\n\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u000e¨\u0006$"}, d2 = {"Lcom/disney/wdpro/ma/orion/cms/dynamicdata/OneClickPurchaseTermsAndConditionsRaw;", "Lcom/disney/wdpro/ma/support/couchbase/MagicAccessDocumentValidation;", "screenTitle", "", "screenTitleAccessibility", "legalItems", "", "", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/OneClickPurchaseTermsAndConditionsRaw$LegalItemRaw;", "agreeCta", "agreeCtaAccessibility", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;Ljava/lang/String;Ljava/lang/String;)V", "getScreenTitle", "()Ljava/lang/String;", "getScreenTitleAccessibility", "getLegalItems", "()Ljava/util/Map;", "getAgreeCta", "getAgreeCtaAccessibility", "isValid", "Lcom/disney/wdpro/ma/support/couchbase/MagicAccessDocumentValidation$ValidationResult;", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "", "hashCode", "", "toString", "LegalItemRaw", "orion-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nOrionCMSDynamicData.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OrionCMSDynamicData.kt\ncom/disney/wdpro/ma/orion/cms/dynamicdata/OneClickPurchaseTermsAndConditionsRaw\n+ 2 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,1145:1\n188#2,2:1146\n190#2:1151\n1761#3,3:1148\n*S KotlinDebug\n*F\n+ 1 OrionCMSDynamicData.kt\ncom/disney/wdpro/ma/orion/cms/dynamicdata/OneClickPurchaseTermsAndConditionsRaw\n*L\n1086#1:1146,2\n1086#1:1151\n1087#1:1148,3\n*E\n"})
public final /* data */ class OneClickPurchaseTermsAndConditionsRaw implements MagicAccessDocumentValidation {

    @Nullable
    private final String agreeCta;

    @Nullable
    private final String agreeCtaAccessibility;

    @Nullable
    private final Map<String, List<LegalItemRaw>> legalItems;

    @Nullable
    private final String screenTitle;

    @Nullable
    private final String screenTitleAccessibility;

    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B/\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0007\u0010\bJ\b\u0010\u000e\u001a\u00020\u000fH\u0016J\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0003HÆ\u0003J9\u0010\u0014\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0018HÖ\u0003J\t\u0010\u0019\u001a\u00020\u001aHÖ\u0001J\t\u0010\u001b\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\nR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\n¨\u0006\u001c"}, d2 = {"Lcom/disney/wdpro/ma/orion/cms/dynamicdata/OneClickPurchaseTermsAndConditionsRaw$LegalItemRaw;", "Lcom/disney/wdpro/ma/support/couchbase/MagicAccessDocumentValidation;", "heading", "", "headingAccessibility", "paragraph", "paragraphAccessibility", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getHeading", "()Ljava/lang/String;", "getHeadingAccessibility", "getParagraph", "getParagraphAccessibility", "isValid", "Lcom/disney/wdpro/ma/support/couchbase/MagicAccessDocumentValidation$ValidationResult;", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "", "hashCode", "", "toString", "orion-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class LegalItemRaw implements MagicAccessDocumentValidation {

        @Nullable
        private final String heading;

        @Nullable
        private final String headingAccessibility;

        @Nullable
        private final String paragraph;

        @Nullable
        private final String paragraphAccessibility;

        public LegalItemRaw(@Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4) {
            this.heading = str;
            this.headingAccessibility = str2;
            this.paragraph = str3;
            this.paragraphAccessibility = str4;
        }

        public static /* synthetic */ LegalItemRaw copy$default(LegalItemRaw legalItemRaw, String str, String str2, String str3, String str4, int i, Object obj) {
            if ((i & 1) != 0) {
                str = legalItemRaw.heading;
            }
            if ((i & 2) != 0) {
                str2 = legalItemRaw.headingAccessibility;
            }
            if ((i & 4) != 0) {
                str3 = legalItemRaw.paragraph;
            }
            if ((i & 8) != 0) {
                str4 = legalItemRaw.paragraphAccessibility;
            }
            return legalItemRaw.copy(str, str2, str3, str4);
        }

        @Nullable
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getHeading() {
            return this.heading;
        }

        @Nullable
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getHeadingAccessibility() {
            return this.headingAccessibility;
        }

        @Nullable
        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getParagraph() {
            return this.paragraph;
        }

        @Nullable
        /* JADX INFO: renamed from: component4, reason: from getter */
        public final String getParagraphAccessibility() {
            return this.paragraphAccessibility;
        }

        @NotNull
        public final LegalItemRaw copy(@Nullable String heading, @Nullable String headingAccessibility, @Nullable String paragraph, @Nullable String paragraphAccessibility) {
            return new LegalItemRaw(heading, headingAccessibility, paragraph, paragraphAccessibility);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof LegalItemRaw)) {
                return false;
            }
            LegalItemRaw legalItemRaw = (LegalItemRaw) other;
            return Intrinsics.areEqual(this.heading, legalItemRaw.heading) && Intrinsics.areEqual(this.headingAccessibility, legalItemRaw.headingAccessibility) && Intrinsics.areEqual(this.paragraph, legalItemRaw.paragraph) && Intrinsics.areEqual(this.paragraphAccessibility, legalItemRaw.paragraphAccessibility);
        }

        @Nullable
        public final String getHeading() {
            return this.heading;
        }

        @Nullable
        public final String getHeadingAccessibility() {
            return this.headingAccessibility;
        }

        @Nullable
        public final String getParagraph() {
            return this.paragraph;
        }

        @Nullable
        public final String getParagraphAccessibility() {
            return this.paragraphAccessibility;
        }

        public int hashCode() {
            String str = this.heading;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            String str2 = this.headingAccessibility;
            int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
            String str3 = this.paragraph;
            int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
            String str4 = this.paragraphAccessibility;
            return iHashCode3 + (str4 != null ? str4.hashCode() : 0);
        }

        @NotNull
        public MagicAccessDocumentValidation.ValidationResult isValid() {
            String str;
            String str2 = this.heading;
            return ((str2 == null || str2.length() == 0) && ((str = this.paragraph) == null || str.length() == 0)) ? new MagicAccessDocumentValidation.ValidationResult.Failed(CollectionsKt.listOf(new String[]{"heading", "paragraph"})) : MagicAccessDocumentValidation.ValidationResult.Successful.INSTANCE;
        }

        @NotNull
        public String toString() {
            return "LegalItemRaw(heading=" + this.heading + ", headingAccessibility=" + this.headingAccessibility + ", paragraph=" + this.paragraph + ", paragraphAccessibility=" + this.paragraphAccessibility + ")";
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public OneClickPurchaseTermsAndConditionsRaw(@Nullable String str, @Nullable String str2, @Nullable Map<String, ? extends List<LegalItemRaw>> map, @Nullable String str3, @Nullable String str4) {
        this.screenTitle = str;
        this.screenTitleAccessibility = str2;
        this.legalItems = map;
        this.agreeCta = str3;
        this.agreeCtaAccessibility = str4;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ OneClickPurchaseTermsAndConditionsRaw copy$default(OneClickPurchaseTermsAndConditionsRaw oneClickPurchaseTermsAndConditionsRaw, String str, String str2, Map map, String str3, String str4, int i, Object obj) {
        if ((i & 1) != 0) {
            str = oneClickPurchaseTermsAndConditionsRaw.screenTitle;
        }
        if ((i & 2) != 0) {
            str2 = oneClickPurchaseTermsAndConditionsRaw.screenTitleAccessibility;
        }
        if ((i & 4) != 0) {
            map = oneClickPurchaseTermsAndConditionsRaw.legalItems;
        }
        if ((i & 8) != 0) {
            str3 = oneClickPurchaseTermsAndConditionsRaw.agreeCta;
        }
        if ((i & 16) != 0) {
            str4 = oneClickPurchaseTermsAndConditionsRaw.agreeCtaAccessibility;
        }
        String str5 = str4;
        Map map2 = map;
        return oneClickPurchaseTermsAndConditionsRaw.copy(str, str2, map2, str3, str5);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getScreenTitle() {
        return this.screenTitle;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getScreenTitleAccessibility() {
        return this.screenTitleAccessibility;
    }

    @Nullable
    public final Map<String, List<LegalItemRaw>> component3() {
        return this.legalItems;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getAgreeCta() {
        return this.agreeCta;
    }

    @Nullable
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getAgreeCtaAccessibility() {
        return this.agreeCtaAccessibility;
    }

    @NotNull
    public final OneClickPurchaseTermsAndConditionsRaw copy(@Nullable String screenTitle, @Nullable String screenTitleAccessibility, @Nullable Map<String, ? extends List<LegalItemRaw>> legalItems, @Nullable String agreeCta, @Nullable String agreeCtaAccessibility) {
        return new OneClickPurchaseTermsAndConditionsRaw(screenTitle, screenTitleAccessibility, legalItems, agreeCta, agreeCtaAccessibility);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof OneClickPurchaseTermsAndConditionsRaw)) {
            return false;
        }
        OneClickPurchaseTermsAndConditionsRaw oneClickPurchaseTermsAndConditionsRaw = (OneClickPurchaseTermsAndConditionsRaw) other;
        return Intrinsics.areEqual(this.screenTitle, oneClickPurchaseTermsAndConditionsRaw.screenTitle) && Intrinsics.areEqual(this.screenTitleAccessibility, oneClickPurchaseTermsAndConditionsRaw.screenTitleAccessibility) && Intrinsics.areEqual(this.legalItems, oneClickPurchaseTermsAndConditionsRaw.legalItems) && Intrinsics.areEqual(this.agreeCta, oneClickPurchaseTermsAndConditionsRaw.agreeCta) && Intrinsics.areEqual(this.agreeCtaAccessibility, oneClickPurchaseTermsAndConditionsRaw.agreeCtaAccessibility);
    }

    @Nullable
    public final String getAgreeCta() {
        return this.agreeCta;
    }

    @Nullable
    public final String getAgreeCtaAccessibility() {
        return this.agreeCtaAccessibility;
    }

    @Nullable
    public final Map<String, List<LegalItemRaw>> getLegalItems() {
        return this.legalItems;
    }

    @Nullable
    public final String getScreenTitle() {
        return this.screenTitle;
    }

    @Nullable
    public final String getScreenTitleAccessibility() {
        return this.screenTitleAccessibility;
    }

    public int hashCode() {
        String str = this.screenTitle;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.screenTitleAccessibility;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        Map<String, List<LegalItemRaw>> map = this.legalItems;
        int iHashCode3 = (iHashCode2 + (map == null ? 0 : map.hashCode())) * 31;
        String str3 = this.agreeCta;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.agreeCtaAccessibility;
        return iHashCode4 + (str4 != null ? str4.hashCode() : 0);
    }

    @NotNull
    public MagicAccessDocumentValidation.ValidationResult isValid() {
        String str = this.agreeCta;
        if (str == null || str.length() == 0) {
            return new MagicAccessDocumentValidation.ValidationResult.Failed("agreeCta");
        }
        Map<String, List<LegalItemRaw>> map = this.legalItems;
        boolean z = true;
        if (map != null) {
            if (!map.isEmpty()) {
                Iterator<Map.Entry<String, List<LegalItemRaw>>> it = map.entrySet().iterator();
                loop0: while (true) {
                    if (!it.hasNext()) {
                        z = false;
                        break;
                    }
                    Map.Entry<String, List<LegalItemRaw>> next = it.next();
                    if (next.getValue().isEmpty()) {
                        break;
                    }
                    List<LegalItemRaw> value = next.getValue();
                    if (!(value instanceof Collection) || !value.isEmpty()) {
                        Iterator<T> it2 = value.iterator();
                        while (it2.hasNext()) {
                            if (((LegalItemRaw) it2.next()).isValid() instanceof MagicAccessDocumentValidation.ValidationResult.Failed) {
                                break loop0;
                            }
                        }
                    }
                }
            } else {
                z = false;
                break;
            }
        }
        Map<String, List<LegalItemRaw>> map2 = this.legalItems;
        return (map2 == null || map2.isEmpty() || z) ? new MagicAccessDocumentValidation.ValidationResult.Failed("legalItems") : MagicAccessDocumentValidation.ValidationResult.Successful.INSTANCE;
    }

    @NotNull
    public String toString() {
        return "OneClickPurchaseTermsAndConditionsRaw(screenTitle=" + this.screenTitle + ", screenTitleAccessibility=" + this.screenTitleAccessibility + ", legalItems=" + this.legalItems + ", agreeCta=" + this.agreeCta + ", agreeCtaAccessibility=" + this.agreeCtaAccessibility + ")";
    }
}
