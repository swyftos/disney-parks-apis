package com.disney.wdpro.mmdp.data.dynamic_data.cms;

import com.disney.wdpro.mmdp.common.analytics.product.MmdpAnalyticsProductStringFunctionsKt;
import com.disney.wdpro.mmdp.data.common.couchbase.MmdpDocumentValidation;
import com.google.gson.annotations.SerializedName;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes20.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001:\u0002\u0019\u001aB\u001b\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\b\u0010\f\u001a\u00020\rH\u0016J\u000b\u0010\u000e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u000f\u001a\u0004\u0018\u00010\u0005HÆ\u0003J!\u0010\u0010\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001R\u0018\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u001b"}, d2 = {"Lcom/disney/wdpro/mmdp/data/dynamic_data/cms/MmdpDocumentAllSetScreen;", "Lcom/disney/wdpro/mmdp/data/common/couchbase/MmdpDocumentValidation;", "mmdpCopy", "Lcom/disney/wdpro/mmdp/data/dynamic_data/cms/MmdpDocumentAllSetScreen$MmdpCopy;", "assets", "Lcom/disney/wdpro/mmdp/data/dynamic_data/cms/MmdpDocumentAllSetScreen$Assets;", "<init>", "(Lcom/disney/wdpro/mmdp/data/dynamic_data/cms/MmdpDocumentAllSetScreen$MmdpCopy;Lcom/disney/wdpro/mmdp/data/dynamic_data/cms/MmdpDocumentAllSetScreen$Assets;)V", "getMmdpCopy", "()Lcom/disney/wdpro/mmdp/data/dynamic_data/cms/MmdpDocumentAllSetScreen$MmdpCopy;", "getAssets", "()Lcom/disney/wdpro/mmdp/data/dynamic_data/cms/MmdpDocumentAllSetScreen$Assets;", "isValid", "Lcom/disney/wdpro/mmdp/data/common/couchbase/MmdpDocumentValidation$ValidationResult;", "component1", "component2", MmdpCMSDynamicDataKt.COPY_FIELD_NAME, "equals", "", "other", "", "hashCode", "", "toString", "", "MmdpCopy", "Assets", "mmdp-data_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
public final /* data */ class MmdpDocumentAllSetScreen implements MmdpDocumentValidation {

    @Nullable
    private final Assets assets;

    @SerializedName(MmdpCMSDynamicDataKt.COPY_FIELD_NAME)
    @Nullable
    private final MmdpCopy mmdpCopy;

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000b\u0010\b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0015\u0010\t\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/disney/wdpro/mmdp/data/dynamic_data/cms/MmdpDocumentAllSetScreen$Assets;", "", "topContent", "Lcom/disney/wdpro/mmdp/data/dynamic_data/cms/MmdpDocumentVideoOrLottieModel;", "<init>", "(Lcom/disney/wdpro/mmdp/data/dynamic_data/cms/MmdpDocumentVideoOrLottieModel;)V", "getTopContent", "()Lcom/disney/wdpro/mmdp/data/dynamic_data/cms/MmdpDocumentVideoOrLottieModel;", "component1", MmdpCMSDynamicDataKt.COPY_FIELD_NAME, "equals", "", "other", "hashCode", "", "toString", "", "mmdp-data_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class Assets {

        @Nullable
        private final MmdpDocumentVideoOrLottieModel topContent;

        public Assets(@Nullable MmdpDocumentVideoOrLottieModel mmdpDocumentVideoOrLottieModel) {
            this.topContent = mmdpDocumentVideoOrLottieModel;
        }

        public static /* synthetic */ Assets copy$default(Assets assets, MmdpDocumentVideoOrLottieModel mmdpDocumentVideoOrLottieModel, int i, Object obj) {
            if ((i & 1) != 0) {
                mmdpDocumentVideoOrLottieModel = assets.topContent;
            }
            return assets.copy(mmdpDocumentVideoOrLottieModel);
        }

        @Nullable
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final MmdpDocumentVideoOrLottieModel getTopContent() {
            return this.topContent;
        }

        @NotNull
        public final Assets copy(@Nullable MmdpDocumentVideoOrLottieModel topContent) {
            return new Assets(topContent);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Assets) && Intrinsics.areEqual(this.topContent, ((Assets) other).topContent);
        }

        @Nullable
        public final MmdpDocumentVideoOrLottieModel getTopContent() {
            return this.topContent;
        }

        public int hashCode() {
            MmdpDocumentVideoOrLottieModel mmdpDocumentVideoOrLottieModel = this.topContent;
            if (mmdpDocumentVideoOrLottieModel == null) {
                return 0;
            }
            return mmdpDocumentVideoOrLottieModel.hashCode();
        }

        @NotNull
        public String toString() {
            return "Assets(topContent=" + this.topContent + ")";
        }
    }

    @Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001Bg\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\u000e\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ\b\u0010\u001b\u001a\u00020\u001cH\u0016J\u000b\u0010\u001d\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010 \u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0011\u0010!\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\bHÆ\u0003J\u000b\u0010\"\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010#\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010$\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010%\u001a\u0004\u0018\u00010\u0003HÆ\u0003J{\u0010&\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010'\u001a\u00020(2\b\u0010)\u001a\u0004\u0018\u00010*HÖ\u0003J\t\u0010+\u001a\u00020,HÖ\u0001J\t\u0010-\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0011R\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0011R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0011R\u0019\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0013\u0010\n\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0011R\u0013\u0010\u000b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0011R\u0013\u0010\f\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0011R\u0013\u0010\r\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0011¨\u0006."}, d2 = {"Lcom/disney/wdpro/mmdp/data/dynamic_data/cms/MmdpDocumentAllSetScreen$MmdpCopy;", "Lcom/disney/wdpro/mmdp/data/common/couchbase/MmdpDocumentValidation;", "title", "", "titleAccessibility", "subtitle", "subtitleAccessibility", "listItems", "", "Lcom/disney/wdpro/mmdp/data/dynamic_data/cms/MmdpDocumentListItem;", "doneButtonTitle", "doneButtonTitleAccessibility", "addPassesButtonTitle", "addPassesButtonTitleAccessibility", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getTitle", "()Ljava/lang/String;", "getTitleAccessibility", "getSubtitle", "getSubtitleAccessibility", "getListItems", "()Ljava/util/List;", "getDoneButtonTitle", "getDoneButtonTitleAccessibility", "getAddPassesButtonTitle", "getAddPassesButtonTitleAccessibility", "isValid", "Lcom/disney/wdpro/mmdp/data/common/couchbase/MmdpDocumentValidation$ValidationResult;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", MmdpCMSDynamicDataKt.COPY_FIELD_NAME, "equals", "", "other", "", "hashCode", "", "toString", "mmdp-data_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nMmdpCMSDynamicData.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MmdpCMSDynamicData.kt\ncom/disney/wdpro/mmdp/data/dynamic_data/cms/MmdpDocumentAllSetScreen$MmdpCopy\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,492:1\n1761#2,3:493\n*S KotlinDebug\n*F\n+ 1 MmdpCMSDynamicData.kt\ncom/disney/wdpro/mmdp/data/dynamic_data/cms/MmdpDocumentAllSetScreen$MmdpCopy\n*L\n437#1:493,3\n*E\n"})
    public static final /* data */ class MmdpCopy implements MmdpDocumentValidation {

        @Nullable
        private final String addPassesButtonTitle;

        @Nullable
        private final String addPassesButtonTitleAccessibility;

        @Nullable
        private final String doneButtonTitle;

        @Nullable
        private final String doneButtonTitleAccessibility;

        @Nullable
        private final List<MmdpDocumentListItem> listItems;

        @Nullable
        private final String subtitle;

        @Nullable
        private final String subtitleAccessibility;

        @Nullable
        private final String title;

        @Nullable
        private final String titleAccessibility;

        public MmdpCopy(@Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4, @Nullable List<MmdpDocumentListItem> list, @Nullable String str5, @Nullable String str6, @Nullable String str7, @Nullable String str8) {
            this.title = str;
            this.titleAccessibility = str2;
            this.subtitle = str3;
            this.subtitleAccessibility = str4;
            this.listItems = list;
            this.doneButtonTitle = str5;
            this.doneButtonTitleAccessibility = str6;
            this.addPassesButtonTitle = str7;
            this.addPassesButtonTitleAccessibility = str8;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ MmdpCopy copy$default(MmdpCopy mmdpCopy, String str, String str2, String str3, String str4, List list, String str5, String str6, String str7, String str8, int i, Object obj) {
            if ((i & 1) != 0) {
                str = mmdpCopy.title;
            }
            if ((i & 2) != 0) {
                str2 = mmdpCopy.titleAccessibility;
            }
            if ((i & 4) != 0) {
                str3 = mmdpCopy.subtitle;
            }
            if ((i & 8) != 0) {
                str4 = mmdpCopy.subtitleAccessibility;
            }
            if ((i & 16) != 0) {
                list = mmdpCopy.listItems;
            }
            if ((i & 32) != 0) {
                str5 = mmdpCopy.doneButtonTitle;
            }
            if ((i & 64) != 0) {
                str6 = mmdpCopy.doneButtonTitleAccessibility;
            }
            if ((i & 128) != 0) {
                str7 = mmdpCopy.addPassesButtonTitle;
            }
            if ((i & 256) != 0) {
                str8 = mmdpCopy.addPassesButtonTitleAccessibility;
            }
            String str9 = str7;
            String str10 = str8;
            String str11 = str5;
            String str12 = str6;
            List list2 = list;
            String str13 = str3;
            return mmdpCopy.copy(str, str2, str13, str4, list2, str11, str12, str9, str10);
        }

        @Nullable
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getTitle() {
            return this.title;
        }

        @Nullable
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getTitleAccessibility() {
            return this.titleAccessibility;
        }

        @Nullable
        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getSubtitle() {
            return this.subtitle;
        }

        @Nullable
        /* JADX INFO: renamed from: component4, reason: from getter */
        public final String getSubtitleAccessibility() {
            return this.subtitleAccessibility;
        }

        @Nullable
        public final List<MmdpDocumentListItem> component5() {
            return this.listItems;
        }

        @Nullable
        /* JADX INFO: renamed from: component6, reason: from getter */
        public final String getDoneButtonTitle() {
            return this.doneButtonTitle;
        }

        @Nullable
        /* JADX INFO: renamed from: component7, reason: from getter */
        public final String getDoneButtonTitleAccessibility() {
            return this.doneButtonTitleAccessibility;
        }

        @Nullable
        /* JADX INFO: renamed from: component8, reason: from getter */
        public final String getAddPassesButtonTitle() {
            return this.addPassesButtonTitle;
        }

        @Nullable
        /* JADX INFO: renamed from: component9, reason: from getter */
        public final String getAddPassesButtonTitleAccessibility() {
            return this.addPassesButtonTitleAccessibility;
        }

        @NotNull
        public final MmdpCopy copy(@Nullable String title, @Nullable String titleAccessibility, @Nullable String subtitle, @Nullable String subtitleAccessibility, @Nullable List<MmdpDocumentListItem> listItems, @Nullable String doneButtonTitle, @Nullable String doneButtonTitleAccessibility, @Nullable String addPassesButtonTitle, @Nullable String addPassesButtonTitleAccessibility) {
            return new MmdpCopy(title, titleAccessibility, subtitle, subtitleAccessibility, listItems, doneButtonTitle, doneButtonTitleAccessibility, addPassesButtonTitle, addPassesButtonTitleAccessibility);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof MmdpCopy)) {
                return false;
            }
            MmdpCopy mmdpCopy = (MmdpCopy) other;
            return Intrinsics.areEqual(this.title, mmdpCopy.title) && Intrinsics.areEqual(this.titleAccessibility, mmdpCopy.titleAccessibility) && Intrinsics.areEqual(this.subtitle, mmdpCopy.subtitle) && Intrinsics.areEqual(this.subtitleAccessibility, mmdpCopy.subtitleAccessibility) && Intrinsics.areEqual(this.listItems, mmdpCopy.listItems) && Intrinsics.areEqual(this.doneButtonTitle, mmdpCopy.doneButtonTitle) && Intrinsics.areEqual(this.doneButtonTitleAccessibility, mmdpCopy.doneButtonTitleAccessibility) && Intrinsics.areEqual(this.addPassesButtonTitle, mmdpCopy.addPassesButtonTitle) && Intrinsics.areEqual(this.addPassesButtonTitleAccessibility, mmdpCopy.addPassesButtonTitleAccessibility);
        }

        @Nullable
        public final String getAddPassesButtonTitle() {
            return this.addPassesButtonTitle;
        }

        @Nullable
        public final String getAddPassesButtonTitleAccessibility() {
            return this.addPassesButtonTitleAccessibility;
        }

        @Nullable
        public final String getDoneButtonTitle() {
            return this.doneButtonTitle;
        }

        @Nullable
        public final String getDoneButtonTitleAccessibility() {
            return this.doneButtonTitleAccessibility;
        }

        @Nullable
        public final List<MmdpDocumentListItem> getListItems() {
            return this.listItems;
        }

        @Nullable
        public final String getSubtitle() {
            return this.subtitle;
        }

        @Nullable
        public final String getSubtitleAccessibility() {
            return this.subtitleAccessibility;
        }

        @Nullable
        public final String getTitle() {
            return this.title;
        }

        @Nullable
        public final String getTitleAccessibility() {
            return this.titleAccessibility;
        }

        public int hashCode() {
            String str = this.title;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            String str2 = this.titleAccessibility;
            int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
            String str3 = this.subtitle;
            int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
            String str4 = this.subtitleAccessibility;
            int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
            List<MmdpDocumentListItem> list = this.listItems;
            int iHashCode5 = (iHashCode4 + (list == null ? 0 : list.hashCode())) * 31;
            String str5 = this.doneButtonTitle;
            int iHashCode6 = (iHashCode5 + (str5 == null ? 0 : str5.hashCode())) * 31;
            String str6 = this.doneButtonTitleAccessibility;
            int iHashCode7 = (iHashCode6 + (str6 == null ? 0 : str6.hashCode())) * 31;
            String str7 = this.addPassesButtonTitle;
            int iHashCode8 = (iHashCode7 + (str7 == null ? 0 : str7.hashCode())) * 31;
            String str8 = this.addPassesButtonTitleAccessibility;
            return iHashCode8 + (str8 != null ? str8.hashCode() : 0);
        }

        @Override // com.disney.wdpro.mmdp.data.common.couchbase.MmdpDocumentValidation
        @NotNull
        public MmdpDocumentValidation.ValidationResult isValid() {
            List<MmdpDocumentListItem> list = this.listItems;
            if (list == null || list.isEmpty()) {
                return new MmdpDocumentValidation.ValidationResult.Failed("listItems");
            }
            List<MmdpDocumentListItem> list2 = this.listItems;
            if (!(list2 instanceof Collection) || !list2.isEmpty()) {
                Iterator<T> it = list2.iterator();
                while (it.hasNext()) {
                    if (((MmdpDocumentListItem) it.next()).isValid() instanceof MmdpDocumentValidation.ValidationResult.Failed) {
                        return new MmdpDocumentValidation.ValidationResult.Failed("listItems");
                    }
                }
            }
            String str = this.doneButtonTitle;
            if (str == null || str.length() == 0) {
                return new MmdpDocumentValidation.ValidationResult.Failed("doneButtonTitle");
            }
            String str2 = this.addPassesButtonTitle;
            return (str2 == null || str2.length() == 0) ? new MmdpDocumentValidation.ValidationResult.Failed("addPassesButtonTitle") : MmdpDocumentValidation.ValidationResult.Successful.INSTANCE;
        }

        @NotNull
        public String toString() {
            return "MmdpCopy(title=" + this.title + ", titleAccessibility=" + this.titleAccessibility + ", subtitle=" + this.subtitle + ", subtitleAccessibility=" + this.subtitleAccessibility + ", listItems=" + this.listItems + ", doneButtonTitle=" + this.doneButtonTitle + ", doneButtonTitleAccessibility=" + this.doneButtonTitleAccessibility + ", addPassesButtonTitle=" + this.addPassesButtonTitle + ", addPassesButtonTitleAccessibility=" + this.addPassesButtonTitleAccessibility + ")";
        }
    }

    public MmdpDocumentAllSetScreen(@Nullable MmdpCopy mmdpCopy, @Nullable Assets assets) {
        this.mmdpCopy = mmdpCopy;
        this.assets = assets;
    }

    public static /* synthetic */ MmdpDocumentAllSetScreen copy$default(MmdpDocumentAllSetScreen mmdpDocumentAllSetScreen, MmdpCopy mmdpCopy, Assets assets, int i, Object obj) {
        if ((i & 1) != 0) {
            mmdpCopy = mmdpDocumentAllSetScreen.mmdpCopy;
        }
        if ((i & 2) != 0) {
            assets = mmdpDocumentAllSetScreen.assets;
        }
        return mmdpDocumentAllSetScreen.copy(mmdpCopy, assets);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final MmdpCopy getMmdpCopy() {
        return this.mmdpCopy;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Assets getAssets() {
        return this.assets;
    }

    @NotNull
    public final MmdpDocumentAllSetScreen copy(@Nullable MmdpCopy mmdpCopy, @Nullable Assets assets) {
        return new MmdpDocumentAllSetScreen(mmdpCopy, assets);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MmdpDocumentAllSetScreen)) {
            return false;
        }
        MmdpDocumentAllSetScreen mmdpDocumentAllSetScreen = (MmdpDocumentAllSetScreen) other;
        return Intrinsics.areEqual(this.mmdpCopy, mmdpDocumentAllSetScreen.mmdpCopy) && Intrinsics.areEqual(this.assets, mmdpDocumentAllSetScreen.assets);
    }

    @Nullable
    public final Assets getAssets() {
        return this.assets;
    }

    @Nullable
    public final MmdpCopy getMmdpCopy() {
        return this.mmdpCopy;
    }

    public int hashCode() {
        MmdpCopy mmdpCopy = this.mmdpCopy;
        int iHashCode = (mmdpCopy == null ? 0 : mmdpCopy.hashCode()) * 31;
        Assets assets = this.assets;
        return iHashCode + (assets != null ? assets.hashCode() : 0);
    }

    @Override // com.disney.wdpro.mmdp.data.common.couchbase.MmdpDocumentValidation
    @NotNull
    public MmdpDocumentValidation.ValidationResult isValid() {
        MmdpDocumentValidation.ValidationResult validationResultIsValid;
        MmdpCopy mmdpCopy = this.mmdpCopy;
        return (mmdpCopy == null || (validationResultIsValid = mmdpCopy.isValid()) == null) ? new MmdpDocumentValidation.ValidationResult.Failed("mmdpCopy") : validationResultIsValid;
    }

    @NotNull
    public String toString() {
        return "MmdpDocumentAllSetScreen(mmdpCopy=" + this.mmdpCopy + ", assets=" + this.assets + ")";
    }
}
