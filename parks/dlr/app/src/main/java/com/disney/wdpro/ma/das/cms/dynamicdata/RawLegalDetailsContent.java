package com.disney.wdpro.ma.das.cms.dynamicdata;

import com.disney.wdpro.itinerary_cache.analytics.ItineraryCacheAnalyticsUtils;
import com.disney.wdpro.ma.support.couchbase.MagicAccessDocumentValidation;
import java.util.Collection;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes4.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001:\u0001\u000fB!\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bJ\b\u0010\r\u001a\u00020\u000eH\u0016R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0019\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0010"}, d2 = {"Lcom/disney/wdpro/ma/das/cms/dynamicdata/RawLegalDetailsContent;", "Lcom/disney/wdpro/ma/support/couchbase/MagicAccessDocumentValidation;", "title", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "copy", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "Lcom/disney/wdpro/ma/das/cms/dynamicdata/RawLegalDetailsContent$RawLegalCopy;", "<init>", "(Ljava/lang/String;Ljava/util/List;)V", "getTitle", "()Ljava/lang/String;", "getCopy", "()Ljava/util/List;", "isValid", "Lcom/disney/wdpro/ma/support/couchbase/MagicAccessDocumentValidation$ValidationResult;", "RawLegalCopy", "ma-das-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nDasCMSDynamicData.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DasCMSDynamicData.kt\ncom/disney/wdpro/ma/das/cms/dynamicdata/RawLegalDetailsContent\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,484:1\n2746#2,3:485\n*S KotlinDebug\n*F\n+ 1 DasCMSDynamicData.kt\ncom/disney/wdpro/ma/das/cms/dynamicdata/RawLegalDetailsContent\n*L\n388#1:485,3\n*E\n"})
public final class RawLegalDetailsContent implements MagicAccessDocumentValidation {

    @Nullable
    private final List<RawLegalCopy> copy;

    @Nullable
    private final String title;

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000b\u0010\n\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u000b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J!\u0010\f\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0013"}, d2 = {"Lcom/disney/wdpro/ma/das/cms/dynamicdata/RawLegalDetailsContent$RawLegalCopy;", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "heading", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "paragraph", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getHeading", "()Ljava/lang/String;", "getParagraph", "component1", "component2", "copy", "equals", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "other", "hashCode", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "toString", "ma-das-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class RawLegalCopy {

        @Nullable
        private final String heading;

        @Nullable
        private final String paragraph;

        public RawLegalCopy(@Nullable String str, @Nullable String str2) {
            this.heading = str;
            this.paragraph = str2;
        }

        public static /* synthetic */ RawLegalCopy copy$default(RawLegalCopy rawLegalCopy, String str, String str2, int i, Object obj) {
            if ((i & 1) != 0) {
                str = rawLegalCopy.heading;
            }
            if ((i & 2) != 0) {
                str2 = rawLegalCopy.paragraph;
            }
            return rawLegalCopy.copy(str, str2);
        }

        @Nullable
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getHeading() {
            return this.heading;
        }

        @Nullable
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getParagraph() {
            return this.paragraph;
        }

        @NotNull
        public final RawLegalCopy copy(@Nullable String heading, @Nullable String paragraph) {
            return new RawLegalCopy(heading, paragraph);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof RawLegalCopy)) {
                return false;
            }
            RawLegalCopy rawLegalCopy = (RawLegalCopy) other;
            return Intrinsics.areEqual(this.heading, rawLegalCopy.heading) && Intrinsics.areEqual(this.paragraph, rawLegalCopy.paragraph);
        }

        @Nullable
        public final String getHeading() {
            return this.heading;
        }

        @Nullable
        public final String getParagraph() {
            return this.paragraph;
        }

        public int hashCode() {
            String str = this.heading;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            String str2 = this.paragraph;
            return iHashCode + (str2 != null ? str2.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "RawLegalCopy(heading=" + this.heading + ", paragraph=" + this.paragraph + ")";
        }
    }

    public RawLegalDetailsContent(@Nullable String str, @Nullable List<RawLegalCopy> list) {
        this.title = str;
        this.copy = list;
    }

    @Nullable
    public final List<RawLegalCopy> getCopy() {
        return this.copy;
    }

    @Nullable
    public final String getTitle() {
        return this.title;
    }

    @NotNull
    public MagicAccessDocumentValidation.ValidationResult isValid() {
        String paragraph;
        List<RawLegalCopy> list = this.copy;
        if (list != null && !list.isEmpty()) {
            List<RawLegalCopy> list2 = this.copy;
            if (!(list2 instanceof Collection) || !list2.isEmpty()) {
                for (RawLegalCopy rawLegalCopy : list2) {
                    String heading = rawLegalCopy.getHeading();
                    if (heading != null && heading.length() != 0 && (paragraph = rawLegalCopy.getParagraph()) != null && paragraph.length() != 0) {
                        return MagicAccessDocumentValidation.ValidationResult.Successful.INSTANCE;
                    }
                }
            }
        }
        return new MagicAccessDocumentValidation.ValidationResult.Failed("copy");
    }
}
