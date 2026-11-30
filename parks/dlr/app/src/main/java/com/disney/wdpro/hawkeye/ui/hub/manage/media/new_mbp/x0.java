package com.disney.wdpro.hawkeye.ui.hub.manage.media.new_mbp;

import com.disney.wdpro.ma.support.assets.MAAssetType;
import com.disney.wdpro.ma.support.banner.MABannerConfig;
import com.disney.wdpro.ma.support.core.common.TextWithAccessibility;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b1\u0018\u00002\u00020\u0001:\u0006\u0004\u0005\u0006\u0007\b\tB\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0006\n\u000b\f\r\u000e\u000f¨\u0006\u0010"}, d2 = {"Lcom/disney/wdpro/hawkeye/ui/hub/manage/media/new_mbp/x0;", "", "<init>", "()V", "c", "e", "d", "a", "f", "b", "Lcom/disney/wdpro/hawkeye/ui/hub/manage/media/new_mbp/x0$a;", "Lcom/disney/wdpro/hawkeye/ui/hub/manage/media/new_mbp/x0$b;", "Lcom/disney/wdpro/hawkeye/ui/hub/manage/media/new_mbp/x0$c;", "Lcom/disney/wdpro/hawkeye/ui/hub/manage/media/new_mbp/x0$d;", "Lcom/disney/wdpro/hawkeye/ui/hub/manage/media/new_mbp/x0$e;", "Lcom/disney/wdpro/hawkeye/ui/hub/manage/media/new_mbp/x0$f;", "hawkeye-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public abstract class x0 {
    public static final int $stable = 0;

    /* JADX INFO: renamed from: com.disney.wdpro.hawkeye.ui.hub.manage.media.new_mbp.x0$a, reason: from toString */
    @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\r\b\u0087\b\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\t\u001a\u00020\u0004¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0014\u001a\u00020\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0016\u001a\u0004\b\u001c\u0010\u0018R\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\b\u0010\u001d\u001a\u0004\b\u001e\u0010\rR\u0017\u0010\t\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\t\u0010\u0019\u001a\u0004\b\u001f\u0010\u001b¨\u0006 "}, d2 = {"Lcom/disney/wdpro/hawkeye/ui/hub/manage/media/new_mbp/x0$a;", "Lcom/disney/wdpro/hawkeye/ui/hub/manage/media/new_mbp/x0;", "Lcom/disney/wdpro/ma/support/assets/MAAssetType;", "linkMoreIcon", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "linkMoreText", "emptyAsset", "", "emptyAssetAccessibilityText", "emptyMessage", "<init>", "(Lcom/disney/wdpro/ma/support/assets/MAAssetType;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/support/assets/MAAssetType;Ljava/lang/String;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lcom/disney/wdpro/ma/support/assets/MAAssetType;", "d", "()Lcom/disney/wdpro/ma/support/assets/MAAssetType;", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "e", "()Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "a", "Ljava/lang/String;", "b", "c", "hawkeye-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class EmptyState extends x0 {
        public static final int $stable = 8;

        @NotNull
        private final MAAssetType emptyAsset;

        @NotNull
        private final String emptyAssetAccessibilityText;

        @NotNull
        private final TextWithAccessibility emptyMessage;

        @NotNull
        private final MAAssetType linkMoreIcon;

        @NotNull
        private final TextWithAccessibility linkMoreText;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public EmptyState(@NotNull MAAssetType mAAssetType, @NotNull TextWithAccessibility textWithAccessibility, @NotNull MAAssetType mAAssetType2, @NotNull String str, @NotNull TextWithAccessibility textWithAccessibility2) {
            super(null);
            Intrinsics.checkNotNullParameter(mAAssetType, "linkMoreIcon");
            Intrinsics.checkNotNullParameter(textWithAccessibility, "linkMoreText");
            Intrinsics.checkNotNullParameter(mAAssetType2, "emptyAsset");
            Intrinsics.checkNotNullParameter(str, "emptyAssetAccessibilityText");
            Intrinsics.checkNotNullParameter(textWithAccessibility2, "emptyMessage");
            this.linkMoreIcon = mAAssetType;
            this.linkMoreText = textWithAccessibility;
            this.emptyAsset = mAAssetType2;
            this.emptyAssetAccessibilityText = str;
            this.emptyMessage = textWithAccessibility2;
        }

        @NotNull
        /* JADX INFO: renamed from: a, reason: from getter */
        public final MAAssetType getEmptyAsset() {
            return this.emptyAsset;
        }

        @NotNull
        /* JADX INFO: renamed from: b, reason: from getter */
        public final String getEmptyAssetAccessibilityText() {
            return this.emptyAssetAccessibilityText;
        }

        @NotNull
        /* JADX INFO: renamed from: c, reason: from getter */
        public final TextWithAccessibility getEmptyMessage() {
            return this.emptyMessage;
        }

        @NotNull
        /* JADX INFO: renamed from: d, reason: from getter */
        public final MAAssetType getLinkMoreIcon() {
            return this.linkMoreIcon;
        }

        @NotNull
        /* JADX INFO: renamed from: e, reason: from getter */
        public final TextWithAccessibility getLinkMoreText() {
            return this.linkMoreText;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof EmptyState)) {
                return false;
            }
            EmptyState emptyState = (EmptyState) other;
            return Intrinsics.areEqual(this.linkMoreIcon, emptyState.linkMoreIcon) && Intrinsics.areEqual(this.linkMoreText, emptyState.linkMoreText) && Intrinsics.areEqual(this.emptyAsset, emptyState.emptyAsset) && Intrinsics.areEqual(this.emptyAssetAccessibilityText, emptyState.emptyAssetAccessibilityText) && Intrinsics.areEqual(this.emptyMessage, emptyState.emptyMessage);
        }

        public int hashCode() {
            return (((((((this.linkMoreIcon.hashCode() * 31) + this.linkMoreText.hashCode()) * 31) + this.emptyAsset.hashCode()) * 31) + this.emptyAssetAccessibilityText.hashCode()) * 31) + this.emptyMessage.hashCode();
        }

        @NotNull
        public String toString() {
            return "EmptyState(linkMoreIcon=" + this.linkMoreIcon + ", linkMoreText=" + this.linkMoreText + ", emptyAsset=" + this.emptyAsset + ", emptyAssetAccessibilityText=" + this.emptyAssetAccessibilityText + ", emptyMessage=" + this.emptyMessage + ")";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/wdpro/hawkeye/ui/hub/manage/media/new_mbp/x0$b;", "Lcom/disney/wdpro/hawkeye/ui/hub/manage/media/new_mbp/x0;", "<init>", "()V", "hawkeye-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class b extends x0 {
        public static final int $stable = 0;

        @NotNull
        public static final b INSTANCE = new b();

        private b() {
            super(null);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.hawkeye.ui.hub.manage.media.new_mbp.x0$c, reason: from toString */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, d2 = {"Lcom/disney/wdpro/hawkeye/ui/hub/manage/media/new_mbp/x0$c;", "Lcom/disney/wdpro/hawkeye/ui/hub/manage/media/new_mbp/x0;", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "loaderCopy", "<init>", "(Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "a", "()Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "hawkeye-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class Loading extends x0 {
        public static final int $stable = 8;

        @NotNull
        private final TextWithAccessibility loaderCopy;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Loading(@NotNull TextWithAccessibility textWithAccessibility) {
            super(null);
            Intrinsics.checkNotNullParameter(textWithAccessibility, "loaderCopy");
            this.loaderCopy = textWithAccessibility;
        }

        @NotNull
        /* JADX INFO: renamed from: a, reason: from getter */
        public final TextWithAccessibility getLoaderCopy() {
            return this.loaderCopy;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Loading) && Intrinsics.areEqual(this.loaderCopy, ((Loading) other).loaderCopy);
        }

        public int hashCode() {
            return this.loaderCopy.hashCode();
        }

        @NotNull
        public String toString() {
            return "Loading(loaderCopy=" + this.loaderCopy + ")";
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.hawkeye.ui.hub.manage.media.new_mbp.x0$d, reason: from toString */
    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087\b\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\rHÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"Lcom/disney/wdpro/hawkeye/ui/hub/manage/media/new_mbp/x0$d;", "Lcom/disney/wdpro/hawkeye/ui/hub/manage/media/new_mbp/x0;", "", "Lcom/disney/wdpro/hawkeye/ui/hub/manage/media/new_mbp/adapter/a$a;", "mbpImageModels", "<init>", "(Ljava/util/List;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/util/List;", "a", "()Ljava/util/List;", "hawkeye-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class MBPStatusUpdated extends x0 {
        public static final int $stable = 8;

        @NotNull
        private final List<com.disney.wdpro.hawkeye.ui.hub.manage.media.new_mbp.adapter.a.MagicBandPlusImageModel> mbpImageModels;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public MBPStatusUpdated(@NotNull List<com.disney.wdpro.hawkeye.ui.hub.manage.media.new_mbp.adapter.a.MagicBandPlusImageModel> list) {
            super(null);
            Intrinsics.checkNotNullParameter(list, "mbpImageModels");
            this.mbpImageModels = list;
        }

        @NotNull
        public final List<com.disney.wdpro.hawkeye.ui.hub.manage.media.new_mbp.adapter.a.MagicBandPlusImageModel> a() {
            return this.mbpImageModels;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof MBPStatusUpdated) && Intrinsics.areEqual(this.mbpImageModels, ((MBPStatusUpdated) other).mbpImageModels);
        }

        public int hashCode() {
            return this.mbpImageModels.hashCode();
        }

        @NotNull
        public String toString() {
            return "MBPStatusUpdated(mbpImageModels=" + this.mbpImageModels + ")";
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.hawkeye.ui.hub.manage.media.new_mbp.x0$e, reason: from toString */
    @Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0011\b\u0087\b\u0018\u00002\u00020\u0001BR\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012!\u0010\t\u001a\u001d\u0012\u0013\u0012\u00110\u0002¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\u0007\u0012\u0004\u0012\u00020\b0\u0004\u0012\u0006\u0010\n\u001a\u00020\b\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0015\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u001a\u0010\u001a\u001a\u00020\u00192\b\u0010\u0018\u001a\u0004\u0018\u00010\u0017HÖ\u0003¢\u0006\u0004\b\u001a\u0010\u001bR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u001c\u001a\u0004\b\u001d\u0010\u0016R2\u0010\t\u001a\u001d\u0012\u0013\u0012\u00110\u0002¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\u0007\u0012\u0004\u0012\u00020\b0\u00048\u0006¢\u0006\f\n\u0004\b\t\u0010\u001e\u001a\u0004\b\u001f\u0010 R\u0017\u0010\n\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\n\u0010!\u001a\u0004\b\"\u0010#R\u0017\u0010\f\u001a\u00020\u000b8\u0006¢\u0006\f\n\u0004\b\f\u0010$\u001a\u0004\b%\u0010&R\u001d\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r8\u0006¢\u0006\f\n\u0004\b\u000f\u0010'\u001a\u0004\b(\u0010)¨\u0006*"}, d2 = {"Lcom/disney/wdpro/hawkeye/ui/hub/manage/media/new_mbp/x0$e;", "Lcom/disney/wdpro/hawkeye/ui/hub/manage/media/new_mbp/x0;", "", "defaultPosition", "Lkotlin/Function1;", "Lkotlin/ParameterName;", com.disney.wdpro.dash.dao.f0.NAME_PROPERTY, "currentPosition", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "bandCount", "linkMoreText", "Lcom/disney/wdpro/ma/support/assets/MAAssetType;", "linkMoreIcon", "", "Lcom/disney/wdpro/hawkeye/ui/hub/manage/media/new_mbp/adapter/a$a;", "mbpImageModels", "<init>", "(ILkotlin/jvm/functions/Function1;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/support/assets/MAAssetType;Ljava/util/List;)V", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "I", "b", "Lkotlin/jvm/functions/Function1;", "a", "()Lkotlin/jvm/functions/Function1;", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "d", "()Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "Lcom/disney/wdpro/ma/support/assets/MAAssetType;", "c", "()Lcom/disney/wdpro/ma/support/assets/MAAssetType;", "Ljava/util/List;", "e", "()Ljava/util/List;", "hawkeye-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class MagicBandsLoaded extends x0 {
        public static final int $stable = 8;

        @NotNull
        private final Function1<Integer, TextWithAccessibility> bandCount;
        private final int defaultPosition;

        @NotNull
        private final MAAssetType linkMoreIcon;

        @NotNull
        private final TextWithAccessibility linkMoreText;

        @NotNull
        private final List<com.disney.wdpro.hawkeye.ui.hub.manage.media.new_mbp.adapter.a.MagicBandPlusImageModel> mbpImageModels;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public MagicBandsLoaded(int i, @NotNull Function1<? super Integer, TextWithAccessibility> function1, @NotNull TextWithAccessibility textWithAccessibility, @NotNull MAAssetType mAAssetType, @NotNull List<com.disney.wdpro.hawkeye.ui.hub.manage.media.new_mbp.adapter.a.MagicBandPlusImageModel> list) {
            super(null);
            Intrinsics.checkNotNullParameter(function1, "bandCount");
            Intrinsics.checkNotNullParameter(textWithAccessibility, "linkMoreText");
            Intrinsics.checkNotNullParameter(mAAssetType, "linkMoreIcon");
            Intrinsics.checkNotNullParameter(list, "mbpImageModels");
            this.defaultPosition = i;
            this.bandCount = function1;
            this.linkMoreText = textWithAccessibility;
            this.linkMoreIcon = mAAssetType;
            this.mbpImageModels = list;
        }

        @NotNull
        public final Function1<Integer, TextWithAccessibility> a() {
            return this.bandCount;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final int getDefaultPosition() {
            return this.defaultPosition;
        }

        @NotNull
        /* JADX INFO: renamed from: c, reason: from getter */
        public final MAAssetType getLinkMoreIcon() {
            return this.linkMoreIcon;
        }

        @NotNull
        /* JADX INFO: renamed from: d, reason: from getter */
        public final TextWithAccessibility getLinkMoreText() {
            return this.linkMoreText;
        }

        @NotNull
        public final List<com.disney.wdpro.hawkeye.ui.hub.manage.media.new_mbp.adapter.a.MagicBandPlusImageModel> e() {
            return this.mbpImageModels;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof MagicBandsLoaded)) {
                return false;
            }
            MagicBandsLoaded magicBandsLoaded = (MagicBandsLoaded) other;
            return this.defaultPosition == magicBandsLoaded.defaultPosition && Intrinsics.areEqual(this.bandCount, magicBandsLoaded.bandCount) && Intrinsics.areEqual(this.linkMoreText, magicBandsLoaded.linkMoreText) && Intrinsics.areEqual(this.linkMoreIcon, magicBandsLoaded.linkMoreIcon) && Intrinsics.areEqual(this.mbpImageModels, magicBandsLoaded.mbpImageModels);
        }

        public int hashCode() {
            return (((((((Integer.hashCode(this.defaultPosition) * 31) + this.bandCount.hashCode()) * 31) + this.linkMoreText.hashCode()) * 31) + this.linkMoreIcon.hashCode()) * 31) + this.mbpImageModels.hashCode();
        }

        @NotNull
        public String toString() {
            return "MagicBandsLoaded(defaultPosition=" + this.defaultPosition + ", bandCount=" + this.bandCount + ", linkMoreText=" + this.linkMoreText + ", linkMoreIcon=" + this.linkMoreIcon + ", mbpImageModels=" + this.mbpImageModels + ")";
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.hawkeye.ui.hub.manage.media.new_mbp.x0$f, reason: from toString */
    @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\t\b\u0087\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eHÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018¨\u0006\u0019"}, d2 = {"Lcom/disney/wdpro/hawkeye/ui/hub/manage/media/new_mbp/x0$f;", "Lcom/disney/wdpro/hawkeye/ui/hub/manage/media/new_mbp/x0;", "Lwq/e;", "emptyScreenError", "Lcom/disney/wdpro/ma/support/banner/MABannerConfig;", "bannerConfig", "<init>", "(Lwq/e;Lcom/disney/wdpro/ma/support/banner/MABannerConfig;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lwq/e;", "b", "()Lwq/e;", "Lcom/disney/wdpro/ma/support/banner/MABannerConfig;", "a", "()Lcom/disney/wdpro/ma/support/banner/MABannerConfig;", "hawkeye-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class ProductFetchError extends x0 {
        public static final int $stable = 8;

        @Nullable
        private final MABannerConfig bannerConfig;

        @NotNull
        private final wq.e emptyScreenError;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ProductFetchError(@NotNull wq.e eVar, @Nullable MABannerConfig mABannerConfig) {
            super(null);
            Intrinsics.checkNotNullParameter(eVar, "emptyScreenError");
            this.emptyScreenError = eVar;
            this.bannerConfig = mABannerConfig;
        }

        @Nullable
        /* JADX INFO: renamed from: a, reason: from getter */
        public final MABannerConfig getBannerConfig() {
            return this.bannerConfig;
        }

        @NotNull
        /* JADX INFO: renamed from: b, reason: from getter */
        public final wq.e getEmptyScreenError() {
            return this.emptyScreenError;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ProductFetchError)) {
                return false;
            }
            ProductFetchError productFetchError = (ProductFetchError) other;
            return Intrinsics.areEqual(this.emptyScreenError, productFetchError.emptyScreenError) && Intrinsics.areEqual(this.bannerConfig, productFetchError.bannerConfig);
        }

        public int hashCode() {
            int iHashCode = this.emptyScreenError.hashCode() * 31;
            MABannerConfig mABannerConfig = this.bannerConfig;
            return iHashCode + (mABannerConfig == null ? 0 : mABannerConfig.hashCode());
        }

        @NotNull
        public String toString() {
            return "ProductFetchError(emptyScreenError=" + this.emptyScreenError + ", bannerConfig=" + this.bannerConfig + ")";
        }
    }

    public /* synthetic */ x0(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    private x0() {
    }
}
