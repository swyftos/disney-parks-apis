package qw;

import com.disney.wdpro.commercecheckout.ui.mvp.presenters.CouchbaseResourceConstants;
import com.disney.wdpro.dash.dao.f0;
import com.disney.wdpro.dash.dao.p;
import com.disney.wdpro.ma.support.assets.MAAssetType;
import com.disney.wdpro.ma.support.core.common.TextWithAccessibility;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p000kotlin.uuid.Uuid;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0002\u0004\u0005B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0002\u0006\u0007¨\u0006\b"}, d2 = {"Lqw/b;", "", "<init>", "()V", "a", "b", "Lqw/b$a;", "Lqw/b$b;", "hawkeye-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public abstract class b {
    public static final int $stable = 0;

    public /* synthetic */ b(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    private b() {
    }

    /* JADX INFO: renamed from: qw.b$b, reason: collision with other inner class name and from toString */
    @Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0010\b\u0087\b\u0018\u00002\u00020\u0001B?\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\t\u001a\u00020\u0007\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0011\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u001a\u0010\u0016\u001a\u00020\u00152\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013HÖ\u0003¢\u0006\u0004\b\u0016\u0010\u0017R\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0018\u001a\u0004\b\u001b\u0010\u001aR\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\b\u0010\u001f\u001a\u0004\b \u0010\u000fR\u0017\u0010\t\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\t\u0010\u001f\u001a\u0004\b!\u0010\u000fR\u0019\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0006¢\u0006\f\n\u0004\b\u000b\u0010\"\u001a\u0004\b#\u0010$¨\u0006%"}, d2 = {"Lqw/b$b;", "Lqw/b;", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", f0.NAME_PROPERTY, "description", "Lcom/disney/wdpro/ma/support/assets/MAAssetType;", CouchbaseResourceConstants.PRICING_MODAL_ICON, "", "endText", "endGroupAccessibility", "Lqw/e;", p.SECONDARY_CTA, "<init>", "(Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/support/assets/MAAssetType;Ljava/lang/String;Ljava/lang/String;Lqw/e;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "e", "()Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "a", "Lcom/disney/wdpro/ma/support/assets/MAAssetType;", "d", "()Lcom/disney/wdpro/ma/support/assets/MAAssetType;", "Ljava/lang/String;", "c", "b", "Lqw/e;", "f", "()Lqw/e;", "hawkeye-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class RowWithEndTextAndIcon extends b {
        public static final int $stable = 8;

        @Nullable
        private final TextWithAccessibility description;

        @NotNull
        private final String endGroupAccessibility;

        @NotNull
        private final String endText;

        @NotNull
        private final MAAssetType icon;

        @NotNull
        private final TextWithAccessibility name;

        @Nullable
        private final HawkeyeMbpRowSecondaryCta secondaryCta;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public RowWithEndTextAndIcon(@NotNull TextWithAccessibility textWithAccessibility, @Nullable TextWithAccessibility textWithAccessibility2, @NotNull MAAssetType mAAssetType, @NotNull String str, @NotNull String str2, @Nullable HawkeyeMbpRowSecondaryCta hawkeyeMbpRowSecondaryCta) {
            super(null);
            Intrinsics.checkNotNullParameter(textWithAccessibility, f0.NAME_PROPERTY);
            Intrinsics.checkNotNullParameter(mAAssetType, CouchbaseResourceConstants.PRICING_MODAL_ICON);
            Intrinsics.checkNotNullParameter(str, "endText");
            Intrinsics.checkNotNullParameter(str2, "endGroupAccessibility");
            this.name = textWithAccessibility;
            this.description = textWithAccessibility2;
            this.icon = mAAssetType;
            this.endText = str;
            this.endGroupAccessibility = str2;
            this.secondaryCta = hawkeyeMbpRowSecondaryCta;
        }

        @Nullable
        /* JADX INFO: renamed from: a, reason: from getter */
        public TextWithAccessibility getDescription() {
            return this.description;
        }

        @NotNull
        /* JADX INFO: renamed from: b, reason: from getter */
        public final String getEndGroupAccessibility() {
            return this.endGroupAccessibility;
        }

        @NotNull
        /* JADX INFO: renamed from: c, reason: from getter */
        public final String getEndText() {
            return this.endText;
        }

        @NotNull
        /* JADX INFO: renamed from: d, reason: from getter */
        public final MAAssetType getIcon() {
            return this.icon;
        }

        @NotNull
        /* JADX INFO: renamed from: e, reason: from getter */
        public TextWithAccessibility getName() {
            return this.name;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof RowWithEndTextAndIcon)) {
                return false;
            }
            RowWithEndTextAndIcon rowWithEndTextAndIcon = (RowWithEndTextAndIcon) other;
            return Intrinsics.areEqual(this.name, rowWithEndTextAndIcon.name) && Intrinsics.areEqual(this.description, rowWithEndTextAndIcon.description) && Intrinsics.areEqual(this.icon, rowWithEndTextAndIcon.icon) && Intrinsics.areEqual(this.endText, rowWithEndTextAndIcon.endText) && Intrinsics.areEqual(this.endGroupAccessibility, rowWithEndTextAndIcon.endGroupAccessibility) && Intrinsics.areEqual(this.secondaryCta, rowWithEndTextAndIcon.secondaryCta);
        }

        @Nullable
        /* JADX INFO: renamed from: f, reason: from getter */
        public final HawkeyeMbpRowSecondaryCta getSecondaryCta() {
            return this.secondaryCta;
        }

        public int hashCode() {
            int iHashCode = this.name.hashCode() * 31;
            TextWithAccessibility textWithAccessibility = this.description;
            int iHashCode2 = (((((((iHashCode + (textWithAccessibility == null ? 0 : textWithAccessibility.hashCode())) * 31) + this.icon.hashCode()) * 31) + this.endText.hashCode()) * 31) + this.endGroupAccessibility.hashCode()) * 31;
            HawkeyeMbpRowSecondaryCta hawkeyeMbpRowSecondaryCta = this.secondaryCta;
            return iHashCode2 + (hawkeyeMbpRowSecondaryCta != null ? hawkeyeMbpRowSecondaryCta.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "RowWithEndTextAndIcon(name=" + this.name + ", description=" + this.description + ", icon=" + this.icon + ", endText=" + this.endText + ", endGroupAccessibility=" + this.endGroupAccessibility + ", secondaryCta=" + this.secondaryCta + ")";
        }

        public /* synthetic */ RowWithEndTextAndIcon(TextWithAccessibility textWithAccessibility, TextWithAccessibility textWithAccessibility2, MAAssetType mAAssetType, String str, String str2, HawkeyeMbpRowSecondaryCta hawkeyeMbpRowSecondaryCta, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(textWithAccessibility, (i & 2) != 0 ? null : textWithAccessibility2, mAAssetType, str, str2, (i & 32) != 0 ? null : hawkeyeMbpRowSecondaryCta);
        }
    }

    /* JADX INFO: renamed from: qw.b$a, reason: from toString */
    @Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0016\b\u0087\b\u0018\u00002\u00020\u0001B[\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0002\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b\u0012\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\r\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0016\u001a\u00020\u0015HÖ\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u001a\u0010\u001a\u001a\u00020\u00052\b\u0010\u0019\u001a\u0004\u0018\u00010\u0018HÖ\u0003¢\u0006\u0004\b\u001a\u0010\u001bR\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u001c\u001a\u0004\b\u001f\u0010\u001eR\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0006\u0010 \u001a\u0004\b!\u0010\"R\u0017\u0010\u0007\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u001c\u001a\u0004\b#\u0010\u001eR\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b\t\u0010$\u001a\u0004\b%\u0010&R\u001d\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n8\u0006¢\u0006\f\n\u0004\b\f\u0010'\u001a\u0004\b(\u0010)R\u0019\u0010\u000e\u001a\u0004\u0018\u00010\r8\u0006¢\u0006\f\n\u0004\b\u000e\u0010*\u001a\u0004\b+\u0010,R\u0019\u0010\u000f\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u001c\u001a\u0004\b-\u0010\u001e¨\u0006."}, d2 = {"Lqw/b$a;", "Lqw/b;", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", f0.NAME_PROPERTY, "description", "", "isBtnEnabled", "buttonText", "Lcom/disney/wdpro/ma/support/assets/MAAssetType;", "descriptionIcon", "Lkotlin/Function0;", "", "action", "Lqw/e;", p.SECONDARY_CTA, "supportingText", "<init>", "(Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;ZLcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/support/assets/MAAssetType;Lkotlin/jvm/functions/Function0;Lqw/e;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "e", "()Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "c", "Z", "h", "()Z", "b", "Lcom/disney/wdpro/ma/support/assets/MAAssetType;", "d", "()Lcom/disney/wdpro/ma/support/assets/MAAssetType;", "Lkotlin/jvm/functions/Function0;", "a", "()Lkotlin/jvm/functions/Function0;", "Lqw/e;", "f", "()Lqw/e;", "g", "hawkeye-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class RowWithButton extends b {
        public static final int $stable = 8;

        @NotNull
        private final Function0<Unit> action;

        @NotNull
        private final TextWithAccessibility buttonText;

        @Nullable
        private final TextWithAccessibility description;

        @Nullable
        private final MAAssetType descriptionIcon;
        private final boolean isBtnEnabled;

        @NotNull
        private final TextWithAccessibility name;

        @Nullable
        private final HawkeyeMbpRowSecondaryCta secondaryCta;

        @Nullable
        private final TextWithAccessibility supportingText;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public RowWithButton(@NotNull TextWithAccessibility textWithAccessibility, @Nullable TextWithAccessibility textWithAccessibility2, boolean z, @NotNull TextWithAccessibility textWithAccessibility3, @Nullable MAAssetType mAAssetType, @NotNull Function0<Unit> function0, @Nullable HawkeyeMbpRowSecondaryCta hawkeyeMbpRowSecondaryCta, @Nullable TextWithAccessibility textWithAccessibility4) {
            super(null);
            Intrinsics.checkNotNullParameter(textWithAccessibility, f0.NAME_PROPERTY);
            Intrinsics.checkNotNullParameter(textWithAccessibility3, "buttonText");
            Intrinsics.checkNotNullParameter(function0, "action");
            this.name = textWithAccessibility;
            this.description = textWithAccessibility2;
            this.isBtnEnabled = z;
            this.buttonText = textWithAccessibility3;
            this.descriptionIcon = mAAssetType;
            this.action = function0;
            this.secondaryCta = hawkeyeMbpRowSecondaryCta;
            this.supportingText = textWithAccessibility4;
        }

        @NotNull
        public final Function0<Unit> a() {
            return this.action;
        }

        @NotNull
        /* JADX INFO: renamed from: b, reason: from getter */
        public final TextWithAccessibility getButtonText() {
            return this.buttonText;
        }

        @Nullable
        /* JADX INFO: renamed from: c, reason: from getter */
        public TextWithAccessibility getDescription() {
            return this.description;
        }

        @Nullable
        /* JADX INFO: renamed from: d, reason: from getter */
        public final MAAssetType getDescriptionIcon() {
            return this.descriptionIcon;
        }

        @NotNull
        /* JADX INFO: renamed from: e, reason: from getter */
        public TextWithAccessibility getName() {
            return this.name;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof RowWithButton)) {
                return false;
            }
            RowWithButton rowWithButton = (RowWithButton) other;
            return Intrinsics.areEqual(this.name, rowWithButton.name) && Intrinsics.areEqual(this.description, rowWithButton.description) && this.isBtnEnabled == rowWithButton.isBtnEnabled && Intrinsics.areEqual(this.buttonText, rowWithButton.buttonText) && Intrinsics.areEqual(this.descriptionIcon, rowWithButton.descriptionIcon) && Intrinsics.areEqual(this.action, rowWithButton.action) && Intrinsics.areEqual(this.secondaryCta, rowWithButton.secondaryCta) && Intrinsics.areEqual(this.supportingText, rowWithButton.supportingText);
        }

        @Nullable
        /* JADX INFO: renamed from: f, reason: from getter */
        public final HawkeyeMbpRowSecondaryCta getSecondaryCta() {
            return this.secondaryCta;
        }

        @Nullable
        /* JADX INFO: renamed from: g, reason: from getter */
        public final TextWithAccessibility getSupportingText() {
            return this.supportingText;
        }

        /* JADX INFO: renamed from: h, reason: from getter */
        public final boolean getIsBtnEnabled() {
            return this.isBtnEnabled;
        }

        public int hashCode() {
            int iHashCode = this.name.hashCode() * 31;
            TextWithAccessibility textWithAccessibility = this.description;
            int iHashCode2 = (((((iHashCode + (textWithAccessibility == null ? 0 : textWithAccessibility.hashCode())) * 31) + Boolean.hashCode(this.isBtnEnabled)) * 31) + this.buttonText.hashCode()) * 31;
            MAAssetType mAAssetType = this.descriptionIcon;
            int iHashCode3 = (((iHashCode2 + (mAAssetType == null ? 0 : mAAssetType.hashCode())) * 31) + this.action.hashCode()) * 31;
            HawkeyeMbpRowSecondaryCta hawkeyeMbpRowSecondaryCta = this.secondaryCta;
            int iHashCode4 = (iHashCode3 + (hawkeyeMbpRowSecondaryCta == null ? 0 : hawkeyeMbpRowSecondaryCta.hashCode())) * 31;
            TextWithAccessibility textWithAccessibility2 = this.supportingText;
            return iHashCode4 + (textWithAccessibility2 != null ? textWithAccessibility2.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "RowWithButton(name=" + this.name + ", description=" + this.description + ", isBtnEnabled=" + this.isBtnEnabled + ", buttonText=" + this.buttonText + ", descriptionIcon=" + this.descriptionIcon + ", action=" + this.action + ", secondaryCta=" + this.secondaryCta + ", supportingText=" + this.supportingText + ")";
        }

        public /* synthetic */ RowWithButton(TextWithAccessibility textWithAccessibility, TextWithAccessibility textWithAccessibility2, boolean z, TextWithAccessibility textWithAccessibility3, MAAssetType mAAssetType, Function0 function0, HawkeyeMbpRowSecondaryCta hawkeyeMbpRowSecondaryCta, TextWithAccessibility textWithAccessibility4, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(textWithAccessibility, textWithAccessibility2, z, textWithAccessibility3, (i & 16) != 0 ? null : mAAssetType, function0, (i & 64) != 0 ? null : hawkeyeMbpRowSecondaryCta, (i & Uuid.SIZE_BITS) != 0 ? null : textWithAccessibility4);
        }
    }
}
