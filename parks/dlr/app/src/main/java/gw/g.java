package gw;

import com.disney.wdpro.dash.dao.f0;
import com.disney.wdpro.ma.support.assets.MAAssetType;
import com.disney.wdpro.ma.support.core.common.TextWithAccessibility;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b1\u0018\u00002\u00020\u0001:\u0005\u0004\u0005\u0006\u0007\bB\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0005\t\n\u000b\f\r¨\u0006\u000e"}, d2 = {"Lgw/g;", "", "<init>", "()V", "d", "e", "b", "c", "a", "Lgw/g$a;", "Lgw/g$b;", "Lgw/g$c;", "Lgw/g$d;", "Lgw/g$e;", "hawkeye-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public abstract class g {
    public static final int $stable = 0;

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lgw/g$a;", "Lgw/g;", "<init>", "()V", "hawkeye-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class a extends g {
        public static final int $stable = 0;

        @NotNull
        public static final a INSTANCE = new a();

        private a() {
            super(null);
        }
    }

    /* JADX INFO: renamed from: gw.g$b, reason: from toString */
    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fHÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0017\u001a\u0004\b\u0018\u0010\u000bR\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u0019\u001a\u0004\b\u001a\u0010\u001b¨\u0006\u001c"}, d2 = {"Lgw/g$b;", "Lgw/g;", "Lcom/disney/wdpro/ma/support/assets/MAAssetType;", "emptyAsset", "", "emptyAssetAccessibilityText", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "emptyMessage", "<init>", "(Lcom/disney/wdpro/ma/support/assets/MAAssetType;Ljava/lang/String;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lcom/disney/wdpro/ma/support/assets/MAAssetType;", "a", "()Lcom/disney/wdpro/ma/support/assets/MAAssetType;", "Ljava/lang/String;", "b", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "c", "()Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "hawkeye-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class EmptyState extends g {
        public static final int $stable = 8;

        @NotNull
        private final MAAssetType emptyAsset;

        @NotNull
        private final String emptyAssetAccessibilityText;

        @NotNull
        private final TextWithAccessibility emptyMessage;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public EmptyState(@NotNull MAAssetType mAAssetType, @NotNull String str, @NotNull TextWithAccessibility textWithAccessibility) {
            super(null);
            Intrinsics.checkNotNullParameter(mAAssetType, "emptyAsset");
            Intrinsics.checkNotNullParameter(str, "emptyAssetAccessibilityText");
            Intrinsics.checkNotNullParameter(textWithAccessibility, "emptyMessage");
            this.emptyAsset = mAAssetType;
            this.emptyAssetAccessibilityText = str;
            this.emptyMessage = textWithAccessibility;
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

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof EmptyState)) {
                return false;
            }
            EmptyState emptyState = (EmptyState) other;
            return Intrinsics.areEqual(this.emptyAsset, emptyState.emptyAsset) && Intrinsics.areEqual(this.emptyAssetAccessibilityText, emptyState.emptyAssetAccessibilityText) && Intrinsics.areEqual(this.emptyMessage, emptyState.emptyMessage);
        }

        public int hashCode() {
            return (((this.emptyAsset.hashCode() * 31) + this.emptyAssetAccessibilityText.hashCode()) * 31) + this.emptyMessage.hashCode();
        }

        @NotNull
        public String toString() {
            return "EmptyState(emptyAsset=" + this.emptyAsset + ", emptyAssetAccessibilityText=" + this.emptyAssetAccessibilityText + ", emptyMessage=" + this.emptyMessage + ")";
        }
    }

    /* JADX INFO: renamed from: gw.g$c, reason: from toString */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, d2 = {"Lgw/g$c;", "Lgw/g;", "Lwq/e;", "textWithIcon", "<init>", "(Lwq/e;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lwq/e;", "a", "()Lwq/e;", "hawkeye-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class FullScreenError extends g {
        public static final int $stable = 8;

        @NotNull
        private final wq.e textWithIcon;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public FullScreenError(@NotNull wq.e eVar) {
            super(null);
            Intrinsics.checkNotNullParameter(eVar, "textWithIcon");
            this.textWithIcon = eVar;
        }

        @NotNull
        /* JADX INFO: renamed from: a, reason: from getter */
        public final wq.e getTextWithIcon() {
            return this.textWithIcon;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof FullScreenError) && Intrinsics.areEqual(this.textWithIcon, ((FullScreenError) other).textWithIcon);
        }

        public int hashCode() {
            return this.textWithIcon.hashCode();
        }

        @NotNull
        public String toString() {
            return "FullScreenError(textWithIcon=" + this.textWithIcon + ")";
        }
    }

    /* JADX INFO: renamed from: gw.g$d, reason: from toString */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, d2 = {"Lgw/g$d;", "Lgw/g;", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "loaderCopy", "<init>", "(Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "a", "()Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "hawkeye-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class Loading extends g {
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

    /* JADX INFO: renamed from: gw.g$e, reason: from toString */
    @Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0087\b\u0018\u00002\u00020\u0001BW\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u00126\u0010\n\u001a2\u0012\u0013\u0012\u00110\u0002¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\u0007\u0012\u0013\u0012\u00110\u0002¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\b\u0012\u0004\u0012\u00020\t0\u0004\u0012\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000b¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0011\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0013\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u001a\u0010\u0018\u001a\u00020\u00172\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015HÖ\u0003¢\u0006\u0004\b\u0018\u0010\u0019R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u001a\u001a\u0004\b\u001b\u0010\u0014RG\u0010\n\u001a2\u0012\u0013\u0012\u00110\u0002¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\u0007\u0012\u0013\u0012\u00110\u0002¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\b\u0012\u0004\u0012\u00020\t0\u00048\u0006¢\u0006\f\n\u0004\b\n\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR\u001d\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000b8\u0006¢\u0006\f\n\u0004\b\r\u0010\u001f\u001a\u0004\b \u0010!¨\u0006\""}, d2 = {"Lgw/g$e;", "Lgw/g;", "", "defaultPosition", "Lkotlin/Function2;", "Lkotlin/ParameterName;", f0.NAME_PROPERTY, "currentPosition", "totalItems", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "bandCount", "", "Lgw/j;", "mbpImageModels", "<init>", "(ILkotlin/jvm/functions/Function2;Ljava/util/List;)V", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "I", "b", "Lkotlin/jvm/functions/Function2;", "a", "()Lkotlin/jvm/functions/Function2;", "Ljava/util/List;", "c", "()Ljava/util/List;", "hawkeye-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class MagicBandsLoaded extends g {
        public static final int $stable = 8;

        @NotNull
        private final Function2<Integer, Integer, TextWithAccessibility> bandCount;
        private final int defaultPosition;

        @NotNull
        private final List<MagicBandPlusImageModel> mbpImageModels;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public MagicBandsLoaded(int i, @NotNull Function2<? super Integer, ? super Integer, TextWithAccessibility> function2, @NotNull List<MagicBandPlusImageModel> list) {
            super(null);
            Intrinsics.checkNotNullParameter(function2, "bandCount");
            Intrinsics.checkNotNullParameter(list, "mbpImageModels");
            this.defaultPosition = i;
            this.bandCount = function2;
            this.mbpImageModels = list;
        }

        @NotNull
        public final Function2<Integer, Integer, TextWithAccessibility> a() {
            return this.bandCount;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final int getDefaultPosition() {
            return this.defaultPosition;
        }

        @NotNull
        public final List<MagicBandPlusImageModel> c() {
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
            return this.defaultPosition == magicBandsLoaded.defaultPosition && Intrinsics.areEqual(this.bandCount, magicBandsLoaded.bandCount) && Intrinsics.areEqual(this.mbpImageModels, magicBandsLoaded.mbpImageModels);
        }

        public int hashCode() {
            return (((Integer.hashCode(this.defaultPosition) * 31) + this.bandCount.hashCode()) * 31) + this.mbpImageModels.hashCode();
        }

        @NotNull
        public String toString() {
            return "MagicBandsLoaded(defaultPosition=" + this.defaultPosition + ", bandCount=" + this.bandCount + ", mbpImageModels=" + this.mbpImageModels + ")";
        }
    }

    public /* synthetic */ g(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    private g() {
    }
}
