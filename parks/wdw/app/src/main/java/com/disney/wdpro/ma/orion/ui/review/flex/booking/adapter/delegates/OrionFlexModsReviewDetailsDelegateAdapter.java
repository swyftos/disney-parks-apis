package com.disney.wdpro.ma.orion.ui.review.flex.booking.adapter.delegates;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;
import androidx.constraintlayout.utils.widget.ImageFilterView;
import androidx.constraintlayout.widget.Group;
import androidx.core.view.r0;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.commons.adapter.c;
import com.disney.wdpro.commons.adapter.g;
import com.disney.wdpro.ma.accessibility.model.MAAccessibleViewType;
import com.disney.wdpro.ma.accessibility.model.MAAccessibleViewTypeKt;
import com.disney.wdpro.ma.orion.ui.R;
import com.disney.wdpro.ma.orion.ui.databinding.MaFlexModsReviewExperienceDetailsViewBinding;
import com.disney.wdpro.ma.support.core.common.TextWithAccessibility;
import com.disney.wdpro.ma.support.list_ui.adapter.model.MADiffUtilAdapterItem;
import com.disney.wdpro.ma.view_commons.ViewExtensionsKt;
import com.disney.wdpro.opp.dine.data.services.util.ServicesConstants;
import com.squareup.picasso.Picasso;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import y4.j;

/* JADX INFO: loaded from: classes14.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0007\b\u0007\u0018\u0000 \u000f2\u0012\u0012\b\u0012\u00060\u0002R\u00020\u0000\u0012\u0004\u0012\u00020\u00030\u0001:\u0004\u0010\u0011\u0012\u000fB\t\b\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u001b\u0010\b\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\b\u0010\tJ#\u0010\r\u001a\u00020\f2\n\u0010\n\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u000b\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u0013"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/review/flex/booking/adapter/delegates/OrionFlexModsReviewDetailsDelegateAdapter;", "Lcom/disney/wdpro/commons/adapter/c;", "Lcom/disney/wdpro/ma/orion/ui/review/flex/booking/adapter/delegates/OrionFlexModsReviewDetailsDelegateAdapter$ViewHolder;", "Lcom/disney/wdpro/ma/orion/ui/review/flex/booking/adapter/delegates/OrionFlexModsReviewDetailsDelegateAdapter$Model;", "<init>", "()V", "Landroid/view/ViewGroup;", "parent", "onCreateViewHolder", "(Landroid/view/ViewGroup;)Lcom/disney/wdpro/ma/orion/ui/review/flex/booking/adapter/delegates/OrionFlexModsReviewDetailsDelegateAdapter$ViewHolder;", "holder", "item", "", "onBindViewHolder", "(Lcom/disney/wdpro/ma/orion/ui/review/flex/booking/adapter/delegates/OrionFlexModsReviewDetailsDelegateAdapter$ViewHolder;Lcom/disney/wdpro/ma/orion/ui/review/flex/booking/adapter/delegates/OrionFlexModsReviewDetailsDelegateAdapter$Model;)V", "Companion", "ViewHolder", "ExperienceState", "Model", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class OrionFlexModsReviewDetailsDelegateAdapter implements c<ViewHolder, Model> {
    public static final int $stable = 0;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    private static final int VIEW_TYPE = R.id.ma_flex_mods_experience_details_view_type;

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/review/flex/booking/adapter/delegates/OrionFlexModsReviewDetailsDelegateAdapter$Companion;", "", "<init>", "()V", "VIEW_TYPE", "", "getVIEW_TYPE", "()I", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final int getVIEW_TYPE() {
            return OrionFlexModsReviewDetailsDelegateAdapter.VIEW_TYPE;
        }

        private Companion() {
        }
    }

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0002\u0012\u0013B3\b\u0004\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0005\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\t\u0010\nR\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0014\u0010\u0004\u001a\u00020\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0014\u0010\u0006\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\fR\u0014\u0010\u0007\u001a\u00020\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000eR\u0016\u0010\b\u001a\u0004\u0018\u00010\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000e\u0082\u0001\u0002\u0014\u0015¨\u0006\u0016"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/review/flex/booking/adapter/delegates/OrionFlexModsReviewDetailsDelegateAdapter$ExperienceState;", "", ServicesConstants.PRODUCT_TYPE, "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "experienceName", "", "experienceHeight", "parkName", "experienceUrl", "<init>", "(Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Ljava/lang/String;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Ljava/lang/String;Ljava/lang/String;)V", "getProductType", "()Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "getExperienceName", "()Ljava/lang/String;", "getExperienceHeight", "getParkName", "getExperienceUrl", "Available", "NotAvailable", "Lcom/disney/wdpro/ma/orion/ui/review/flex/booking/adapter/delegates/OrionFlexModsReviewDetailsDelegateAdapter$ExperienceState$Available;", "Lcom/disney/wdpro/ma/orion/ui/review/flex/booking/adapter/delegates/OrionFlexModsReviewDetailsDelegateAdapter$ExperienceState$NotAvailable;", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static abstract class ExperienceState {
        public static final int $stable = 8;

        @NotNull
        private final TextWithAccessibility experienceHeight;

        @NotNull
        private final String experienceName;

        @Nullable
        private final String experienceUrl;

        @NotNull
        private final String parkName;

        @NotNull
        private final TextWithAccessibility productType;

        public /* synthetic */ ExperienceState(TextWithAccessibility textWithAccessibility, String str, TextWithAccessibility textWithAccessibility2, String str2, String str3, DefaultConstructorMarker defaultConstructorMarker) {
            this(textWithAccessibility, str, textWithAccessibility2, str2, str3);
        }

        @NotNull
        public TextWithAccessibility getExperienceHeight() {
            return this.experienceHeight;
        }

        @NotNull
        public String getExperienceName() {
            return this.experienceName;
        }

        @Nullable
        public String getExperienceUrl() {
            return this.experienceUrl;
        }

        @NotNull
        public String getParkName() {
            return this.parkName;
        }

        @NotNull
        public TextWithAccessibility getProductType() {
            return this.productType;
        }

        private ExperienceState(TextWithAccessibility textWithAccessibility, String str, TextWithAccessibility textWithAccessibility2, String str2, String str3) {
            this.productType = textWithAccessibility;
            this.experienceName = str;
            this.experienceHeight = textWithAccessibility2;
            this.parkName = str2;
            this.experienceUrl = str3;
        }

        @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001BC\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\u0005\u0012\u0006\u0010\t\u001a\u00020\u0003\u0012\b\b\u0002\u0010\n\u001a\u00020\u000b¢\u0006\u0004\b\f\u0010\rJ\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0005HÆ\u0003J\u000b\u0010\u001a\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\t\u0010\u001b\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001c\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001d\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001e\u001a\u00020\u000bHÆ\u0003JQ\u0010\u001f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\u00052\b\b\u0002\u0010\t\u001a\u00020\u00032\b\b\u0002\u0010\n\u001a\u00020\u000bHÆ\u0001J\u0013\u0010 \u001a\u00020!2\b\u0010\"\u001a\u0004\u0018\u00010#HÖ\u0003J\t\u0010$\u001a\u00020%HÖ\u0001J\t\u0010&\u001a\u00020\u0005HÖ\u0001R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0004\u001a\u00020\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0016\u0010\u0006\u001a\u0004\u0018\u00010\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0011R\u0014\u0010\u0007\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u000fR\u0014\u0010\b\u001a\u00020\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0011R\u0011\u0010\t\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u000fR\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017¨\u0006'"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/review/flex/booking/adapter/delegates/OrionFlexModsReviewDetailsDelegateAdapter$ExperienceState$NotAvailable;", "Lcom/disney/wdpro/ma/orion/ui/review/flex/booking/adapter/delegates/OrionFlexModsReviewDetailsDelegateAdapter$ExperienceState;", ServicesConstants.PRODUCT_TYPE, "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "experienceName", "", "experienceUrl", "experienceHeight", "parkName", "information", "productTypeAccessibilityRole", "Lcom/disney/wdpro/ma/accessibility/model/MAAccessibleViewType;", "<init>", "(Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Ljava/lang/String;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/accessibility/model/MAAccessibleViewType;)V", "getProductType", "()Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "getExperienceName", "()Ljava/lang/String;", "getExperienceUrl", "getExperienceHeight", "getParkName", "getInformation", "getProductTypeAccessibilityRole", "()Lcom/disney/wdpro/ma/accessibility/model/MAAccessibleViewType;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", "", "other", "", "hashCode", "", "toString", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class NotAvailable extends ExperienceState {
            public static final int $stable = 8;

            @NotNull
            private final TextWithAccessibility experienceHeight;

            @NotNull
            private final String experienceName;

            @Nullable
            private final String experienceUrl;

            @NotNull
            private final TextWithAccessibility information;

            @NotNull
            private final String parkName;

            @NotNull
            private final TextWithAccessibility productType;

            @NotNull
            private final MAAccessibleViewType productTypeAccessibilityRole;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public NotAvailable(@NotNull TextWithAccessibility textWithAccessibility, @NotNull String str, @Nullable String str2, @NotNull TextWithAccessibility textWithAccessibility2, @NotNull String str3, @NotNull TextWithAccessibility textWithAccessibility3, @NotNull MAAccessibleViewType mAAccessibleViewType) {
                super(textWithAccessibility, str, textWithAccessibility2, str3, str2, null);
                Intrinsics.checkNotNullParameter(textWithAccessibility, ServicesConstants.PRODUCT_TYPE);
                Intrinsics.checkNotNullParameter(str, "experienceName");
                Intrinsics.checkNotNullParameter(textWithAccessibility2, "experienceHeight");
                Intrinsics.checkNotNullParameter(str3, "parkName");
                Intrinsics.checkNotNullParameter(textWithAccessibility3, "information");
                Intrinsics.checkNotNullParameter(mAAccessibleViewType, "productTypeAccessibilityRole");
                this.productType = textWithAccessibility;
                this.experienceName = str;
                this.experienceUrl = str2;
                this.experienceHeight = textWithAccessibility2;
                this.parkName = str3;
                this.information = textWithAccessibility3;
                this.productTypeAccessibilityRole = mAAccessibleViewType;
            }

            public static /* synthetic */ NotAvailable copy$default(NotAvailable notAvailable, TextWithAccessibility textWithAccessibility, String str, String str2, TextWithAccessibility textWithAccessibility2, String str3, TextWithAccessibility textWithAccessibility3, MAAccessibleViewType mAAccessibleViewType, int i, Object obj) {
                if ((i & 1) != 0) {
                    textWithAccessibility = notAvailable.productType;
                }
                if ((i & 2) != 0) {
                    str = notAvailable.experienceName;
                }
                if ((i & 4) != 0) {
                    str2 = notAvailable.experienceUrl;
                }
                if ((i & 8) != 0) {
                    textWithAccessibility2 = notAvailable.experienceHeight;
                }
                if ((i & 16) != 0) {
                    str3 = notAvailable.parkName;
                }
                if ((i & 32) != 0) {
                    textWithAccessibility3 = notAvailable.information;
                }
                if ((i & 64) != 0) {
                    mAAccessibleViewType = notAvailable.productTypeAccessibilityRole;
                }
                TextWithAccessibility textWithAccessibility4 = textWithAccessibility3;
                MAAccessibleViewType mAAccessibleViewType2 = mAAccessibleViewType;
                String str4 = str3;
                String str5 = str2;
                return notAvailable.copy(textWithAccessibility, str, str5, textWithAccessibility2, str4, textWithAccessibility4, mAAccessibleViewType2);
            }

            @NotNull
            /* JADX INFO: renamed from: component1, reason: from getter */
            public final TextWithAccessibility getProductType() {
                return this.productType;
            }

            @NotNull
            /* JADX INFO: renamed from: component2, reason: from getter */
            public final String getExperienceName() {
                return this.experienceName;
            }

            @Nullable
            /* JADX INFO: renamed from: component3, reason: from getter */
            public final String getExperienceUrl() {
                return this.experienceUrl;
            }

            @NotNull
            /* JADX INFO: renamed from: component4, reason: from getter */
            public final TextWithAccessibility getExperienceHeight() {
                return this.experienceHeight;
            }

            @NotNull
            /* JADX INFO: renamed from: component5, reason: from getter */
            public final String getParkName() {
                return this.parkName;
            }

            @NotNull
            /* JADX INFO: renamed from: component6, reason: from getter */
            public final TextWithAccessibility getInformation() {
                return this.information;
            }

            @NotNull
            /* JADX INFO: renamed from: component7, reason: from getter */
            public final MAAccessibleViewType getProductTypeAccessibilityRole() {
                return this.productTypeAccessibilityRole;
            }

            @NotNull
            public final NotAvailable copy(@NotNull TextWithAccessibility productType, @NotNull String experienceName, @Nullable String experienceUrl, @NotNull TextWithAccessibility experienceHeight, @NotNull String parkName, @NotNull TextWithAccessibility information, @NotNull MAAccessibleViewType productTypeAccessibilityRole) {
                Intrinsics.checkNotNullParameter(productType, ServicesConstants.PRODUCT_TYPE);
                Intrinsics.checkNotNullParameter(experienceName, "experienceName");
                Intrinsics.checkNotNullParameter(experienceHeight, "experienceHeight");
                Intrinsics.checkNotNullParameter(parkName, "parkName");
                Intrinsics.checkNotNullParameter(information, "information");
                Intrinsics.checkNotNullParameter(productTypeAccessibilityRole, "productTypeAccessibilityRole");
                return new NotAvailable(productType, experienceName, experienceUrl, experienceHeight, parkName, information, productTypeAccessibilityRole);
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof NotAvailable)) {
                    return false;
                }
                NotAvailable notAvailable = (NotAvailable) other;
                return Intrinsics.areEqual(this.productType, notAvailable.productType) && Intrinsics.areEqual(this.experienceName, notAvailable.experienceName) && Intrinsics.areEqual(this.experienceUrl, notAvailable.experienceUrl) && Intrinsics.areEqual(this.experienceHeight, notAvailable.experienceHeight) && Intrinsics.areEqual(this.parkName, notAvailable.parkName) && Intrinsics.areEqual(this.information, notAvailable.information) && Intrinsics.areEqual(this.productTypeAccessibilityRole, notAvailable.productTypeAccessibilityRole);
            }

            @Override // com.disney.wdpro.ma.orion.ui.review.flex.booking.adapter.delegates.OrionFlexModsReviewDetailsDelegateAdapter.ExperienceState
            @NotNull
            public TextWithAccessibility getExperienceHeight() {
                return this.experienceHeight;
            }

            @Override // com.disney.wdpro.ma.orion.ui.review.flex.booking.adapter.delegates.OrionFlexModsReviewDetailsDelegateAdapter.ExperienceState
            @NotNull
            public String getExperienceName() {
                return this.experienceName;
            }

            @Override // com.disney.wdpro.ma.orion.ui.review.flex.booking.adapter.delegates.OrionFlexModsReviewDetailsDelegateAdapter.ExperienceState
            @Nullable
            public String getExperienceUrl() {
                return this.experienceUrl;
            }

            @NotNull
            public final TextWithAccessibility getInformation() {
                return this.information;
            }

            @Override // com.disney.wdpro.ma.orion.ui.review.flex.booking.adapter.delegates.OrionFlexModsReviewDetailsDelegateAdapter.ExperienceState
            @NotNull
            public String getParkName() {
                return this.parkName;
            }

            @Override // com.disney.wdpro.ma.orion.ui.review.flex.booking.adapter.delegates.OrionFlexModsReviewDetailsDelegateAdapter.ExperienceState
            @NotNull
            public TextWithAccessibility getProductType() {
                return this.productType;
            }

            @NotNull
            public final MAAccessibleViewType getProductTypeAccessibilityRole() {
                return this.productTypeAccessibilityRole;
            }

            public int hashCode() {
                int iHashCode = ((this.productType.hashCode() * 31) + this.experienceName.hashCode()) * 31;
                String str = this.experienceUrl;
                return ((((((((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.experienceHeight.hashCode()) * 31) + this.parkName.hashCode()) * 31) + this.information.hashCode()) * 31) + this.productTypeAccessibilityRole.hashCode();
            }

            @NotNull
            public String toString() {
                return "NotAvailable(productType=" + this.productType + ", experienceName=" + this.experienceName + ", experienceUrl=" + this.experienceUrl + ", experienceHeight=" + this.experienceHeight + ", parkName=" + this.parkName + ", information=" + this.information + ", productTypeAccessibilityRole=" + this.productTypeAccessibilityRole + ")";
            }

            public /* synthetic */ NotAvailable(TextWithAccessibility textWithAccessibility, String str, String str2, TextWithAccessibility textWithAccessibility2, String str3, TextWithAccessibility textWithAccessibility3, MAAccessibleViewType mAAccessibleViewType, int i, DefaultConstructorMarker defaultConstructorMarker) {
                this(textWithAccessibility, str, str2, textWithAccessibility2, str3, textWithAccessibility3, (i & 64) != 0 ? MAAccessibleViewType.Standard.INSTANCE : mAAccessibleViewType);
            }
        }

        @Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u001c\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001Ba\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0005\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\t\u001a\u00020\u0005\u0012\u0006\u0010\n\u001a\u00020\u0003\u0012\u0006\u0010\u000b\u001a\u00020\u0003\u0012\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u0010¢\u0006\u0004\b\u0011\u0010\u0012J\t\u0010!\u001a\u00020\u0003HÆ\u0003J\t\u0010\"\u001a\u00020\u0005HÆ\u0003J\t\u0010#\u001a\u00020\u0003HÆ\u0003J\t\u0010$\u001a\u00020\u0005HÆ\u0003J\u000b\u0010%\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\t\u0010&\u001a\u00020\u0005HÆ\u0003J\t\u0010'\u001a\u00020\u0003HÆ\u0003J\t\u0010(\u001a\u00020\u0003HÆ\u0003J\u000f\u0010)\u001a\b\u0012\u0004\u0012\u00020\u000e0\rHÆ\u0003J\t\u0010*\u001a\u00020\u0010HÆ\u0003Ju\u0010+\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00052\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\t\u001a\u00020\u00052\b\b\u0002\u0010\n\u001a\u00020\u00032\b\b\u0002\u0010\u000b\u001a\u00020\u00032\u000e\b\u0002\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r2\b\b\u0002\u0010\u000f\u001a\u00020\u0010HÆ\u0001J\u0013\u0010,\u001a\u00020-2\b\u0010.\u001a\u0004\u0018\u00010/HÖ\u0003J\t\u00100\u001a\u000201HÖ\u0001J\t\u00102\u001a\u00020\u0005HÖ\u0001R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0004\u001a\u00020\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0014\u0010\u0006\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0014R\u0014\u0010\u0007\u001a\u00020\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0016R\u0016\u0010\b\u001a\u0004\u0018\u00010\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0016R\u0011\u0010\t\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0016R\u0011\u0010\n\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0014R\u0011\u0010\u000b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0014R\u0017\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001eR\u0011\u0010\u000f\u001a\u00020\u0010¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010 ¨\u00063"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/review/flex/booking/adapter/delegates/OrionFlexModsReviewDetailsDelegateAdapter$ExperienceState$Available;", "Lcom/disney/wdpro/ma/orion/ui/review/flex/booking/adapter/delegates/OrionFlexModsReviewDetailsDelegateAdapter$ExperienceState;", ServicesConstants.PRODUCT_TYPE, "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "experienceName", "", "experienceHeight", "parkName", "experienceUrl", "validOn", "information", "linkText", "onSeeImportantDetailsClicked", "Lkotlin/Function0;", "", "productTypeAccessibilityRole", "Lcom/disney/wdpro/ma/accessibility/model/MAAccessibleViewType;", "<init>", "(Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Ljava/lang/String;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lkotlin/jvm/functions/Function0;Lcom/disney/wdpro/ma/accessibility/model/MAAccessibleViewType;)V", "getProductType", "()Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "getExperienceName", "()Ljava/lang/String;", "getExperienceHeight", "getParkName", "getExperienceUrl", "getValidOn", "getInformation", "getLinkText", "getOnSeeImportantDetailsClicked", "()Lkotlin/jvm/functions/Function0;", "getProductTypeAccessibilityRole", "()Lcom/disney/wdpro/ma/accessibility/model/MAAccessibleViewType;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "copy", "equals", "", "other", "", "hashCode", "", "toString", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class Available extends ExperienceState {
            public static final int $stable = 8;

            @NotNull
            private final TextWithAccessibility experienceHeight;

            @NotNull
            private final String experienceName;

            @Nullable
            private final String experienceUrl;

            @NotNull
            private final TextWithAccessibility information;

            @NotNull
            private final TextWithAccessibility linkText;

            @NotNull
            private final Function0<Unit> onSeeImportantDetailsClicked;

            @NotNull
            private final String parkName;

            @NotNull
            private final TextWithAccessibility productType;

            @NotNull
            private final MAAccessibleViewType productTypeAccessibilityRole;

            @NotNull
            private final String validOn;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public Available(@NotNull TextWithAccessibility textWithAccessibility, @NotNull String str, @NotNull TextWithAccessibility textWithAccessibility2, @NotNull String str2, @Nullable String str3, @NotNull String str4, @NotNull TextWithAccessibility textWithAccessibility3, @NotNull TextWithAccessibility textWithAccessibility4, @NotNull Function0<Unit> function0, @NotNull MAAccessibleViewType mAAccessibleViewType) {
                super(textWithAccessibility, str, textWithAccessibility2, str2, str3, null);
                Intrinsics.checkNotNullParameter(textWithAccessibility, ServicesConstants.PRODUCT_TYPE);
                Intrinsics.checkNotNullParameter(str, "experienceName");
                Intrinsics.checkNotNullParameter(textWithAccessibility2, "experienceHeight");
                Intrinsics.checkNotNullParameter(str2, "parkName");
                Intrinsics.checkNotNullParameter(str4, "validOn");
                Intrinsics.checkNotNullParameter(textWithAccessibility3, "information");
                Intrinsics.checkNotNullParameter(textWithAccessibility4, "linkText");
                Intrinsics.checkNotNullParameter(function0, "onSeeImportantDetailsClicked");
                Intrinsics.checkNotNullParameter(mAAccessibleViewType, "productTypeAccessibilityRole");
                this.productType = textWithAccessibility;
                this.experienceName = str;
                this.experienceHeight = textWithAccessibility2;
                this.parkName = str2;
                this.experienceUrl = str3;
                this.validOn = str4;
                this.information = textWithAccessibility3;
                this.linkText = textWithAccessibility4;
                this.onSeeImportantDetailsClicked = function0;
                this.productTypeAccessibilityRole = mAAccessibleViewType;
            }

            /* JADX WARN: Multi-variable type inference failed */
            public static /* synthetic */ Available copy$default(Available available, TextWithAccessibility textWithAccessibility, String str, TextWithAccessibility textWithAccessibility2, String str2, String str3, String str4, TextWithAccessibility textWithAccessibility3, TextWithAccessibility textWithAccessibility4, Function0 function0, MAAccessibleViewType mAAccessibleViewType, int i, Object obj) {
                if ((i & 1) != 0) {
                    textWithAccessibility = available.productType;
                }
                if ((i & 2) != 0) {
                    str = available.experienceName;
                }
                if ((i & 4) != 0) {
                    textWithAccessibility2 = available.experienceHeight;
                }
                if ((i & 8) != 0) {
                    str2 = available.parkName;
                }
                if ((i & 16) != 0) {
                    str3 = available.experienceUrl;
                }
                if ((i & 32) != 0) {
                    str4 = available.validOn;
                }
                if ((i & 64) != 0) {
                    textWithAccessibility3 = available.information;
                }
                if ((i & 128) != 0) {
                    textWithAccessibility4 = available.linkText;
                }
                if ((i & 256) != 0) {
                    function0 = available.onSeeImportantDetailsClicked;
                }
                if ((i & 512) != 0) {
                    mAAccessibleViewType = available.productTypeAccessibilityRole;
                }
                Function0 function1 = function0;
                MAAccessibleViewType mAAccessibleViewType2 = mAAccessibleViewType;
                TextWithAccessibility textWithAccessibility5 = textWithAccessibility3;
                TextWithAccessibility textWithAccessibility6 = textWithAccessibility4;
                String str5 = str3;
                String str6 = str4;
                return available.copy(textWithAccessibility, str, textWithAccessibility2, str2, str5, str6, textWithAccessibility5, textWithAccessibility6, function1, mAAccessibleViewType2);
            }

            @NotNull
            /* JADX INFO: renamed from: component1, reason: from getter */
            public final TextWithAccessibility getProductType() {
                return this.productType;
            }

            @NotNull
            /* JADX INFO: renamed from: component10, reason: from getter */
            public final MAAccessibleViewType getProductTypeAccessibilityRole() {
                return this.productTypeAccessibilityRole;
            }

            @NotNull
            /* JADX INFO: renamed from: component2, reason: from getter */
            public final String getExperienceName() {
                return this.experienceName;
            }

            @NotNull
            /* JADX INFO: renamed from: component3, reason: from getter */
            public final TextWithAccessibility getExperienceHeight() {
                return this.experienceHeight;
            }

            @NotNull
            /* JADX INFO: renamed from: component4, reason: from getter */
            public final String getParkName() {
                return this.parkName;
            }

            @Nullable
            /* JADX INFO: renamed from: component5, reason: from getter */
            public final String getExperienceUrl() {
                return this.experienceUrl;
            }

            @NotNull
            /* JADX INFO: renamed from: component6, reason: from getter */
            public final String getValidOn() {
                return this.validOn;
            }

            @NotNull
            /* JADX INFO: renamed from: component7, reason: from getter */
            public final TextWithAccessibility getInformation() {
                return this.information;
            }

            @NotNull
            /* JADX INFO: renamed from: component8, reason: from getter */
            public final TextWithAccessibility getLinkText() {
                return this.linkText;
            }

            @NotNull
            public final Function0<Unit> component9() {
                return this.onSeeImportantDetailsClicked;
            }

            @NotNull
            public final Available copy(@NotNull TextWithAccessibility productType, @NotNull String experienceName, @NotNull TextWithAccessibility experienceHeight, @NotNull String parkName, @Nullable String experienceUrl, @NotNull String validOn, @NotNull TextWithAccessibility information, @NotNull TextWithAccessibility linkText, @NotNull Function0<Unit> onSeeImportantDetailsClicked, @NotNull MAAccessibleViewType productTypeAccessibilityRole) {
                Intrinsics.checkNotNullParameter(productType, ServicesConstants.PRODUCT_TYPE);
                Intrinsics.checkNotNullParameter(experienceName, "experienceName");
                Intrinsics.checkNotNullParameter(experienceHeight, "experienceHeight");
                Intrinsics.checkNotNullParameter(parkName, "parkName");
                Intrinsics.checkNotNullParameter(validOn, "validOn");
                Intrinsics.checkNotNullParameter(information, "information");
                Intrinsics.checkNotNullParameter(linkText, "linkText");
                Intrinsics.checkNotNullParameter(onSeeImportantDetailsClicked, "onSeeImportantDetailsClicked");
                Intrinsics.checkNotNullParameter(productTypeAccessibilityRole, "productTypeAccessibilityRole");
                return new Available(productType, experienceName, experienceHeight, parkName, experienceUrl, validOn, information, linkText, onSeeImportantDetailsClicked, productTypeAccessibilityRole);
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof Available)) {
                    return false;
                }
                Available available = (Available) other;
                return Intrinsics.areEqual(this.productType, available.productType) && Intrinsics.areEqual(this.experienceName, available.experienceName) && Intrinsics.areEqual(this.experienceHeight, available.experienceHeight) && Intrinsics.areEqual(this.parkName, available.parkName) && Intrinsics.areEqual(this.experienceUrl, available.experienceUrl) && Intrinsics.areEqual(this.validOn, available.validOn) && Intrinsics.areEqual(this.information, available.information) && Intrinsics.areEqual(this.linkText, available.linkText) && Intrinsics.areEqual(this.onSeeImportantDetailsClicked, available.onSeeImportantDetailsClicked) && Intrinsics.areEqual(this.productTypeAccessibilityRole, available.productTypeAccessibilityRole);
            }

            @Override // com.disney.wdpro.ma.orion.ui.review.flex.booking.adapter.delegates.OrionFlexModsReviewDetailsDelegateAdapter.ExperienceState
            @NotNull
            public TextWithAccessibility getExperienceHeight() {
                return this.experienceHeight;
            }

            @Override // com.disney.wdpro.ma.orion.ui.review.flex.booking.adapter.delegates.OrionFlexModsReviewDetailsDelegateAdapter.ExperienceState
            @NotNull
            public String getExperienceName() {
                return this.experienceName;
            }

            @Override // com.disney.wdpro.ma.orion.ui.review.flex.booking.adapter.delegates.OrionFlexModsReviewDetailsDelegateAdapter.ExperienceState
            @Nullable
            public String getExperienceUrl() {
                return this.experienceUrl;
            }

            @NotNull
            public final TextWithAccessibility getInformation() {
                return this.information;
            }

            @NotNull
            public final TextWithAccessibility getLinkText() {
                return this.linkText;
            }

            @NotNull
            public final Function0<Unit> getOnSeeImportantDetailsClicked() {
                return this.onSeeImportantDetailsClicked;
            }

            @Override // com.disney.wdpro.ma.orion.ui.review.flex.booking.adapter.delegates.OrionFlexModsReviewDetailsDelegateAdapter.ExperienceState
            @NotNull
            public String getParkName() {
                return this.parkName;
            }

            @Override // com.disney.wdpro.ma.orion.ui.review.flex.booking.adapter.delegates.OrionFlexModsReviewDetailsDelegateAdapter.ExperienceState
            @NotNull
            public TextWithAccessibility getProductType() {
                return this.productType;
            }

            @NotNull
            public final MAAccessibleViewType getProductTypeAccessibilityRole() {
                return this.productTypeAccessibilityRole;
            }

            @NotNull
            public final String getValidOn() {
                return this.validOn;
            }

            public int hashCode() {
                int iHashCode = ((((((this.productType.hashCode() * 31) + this.experienceName.hashCode()) * 31) + this.experienceHeight.hashCode()) * 31) + this.parkName.hashCode()) * 31;
                String str = this.experienceUrl;
                return ((((((((((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.validOn.hashCode()) * 31) + this.information.hashCode()) * 31) + this.linkText.hashCode()) * 31) + this.onSeeImportantDetailsClicked.hashCode()) * 31) + this.productTypeAccessibilityRole.hashCode();
            }

            @NotNull
            public String toString() {
                return "Available(productType=" + this.productType + ", experienceName=" + this.experienceName + ", experienceHeight=" + this.experienceHeight + ", parkName=" + this.parkName + ", experienceUrl=" + this.experienceUrl + ", validOn=" + this.validOn + ", information=" + this.information + ", linkText=" + this.linkText + ", onSeeImportantDetailsClicked=" + this.onSeeImportantDetailsClicked + ", productTypeAccessibilityRole=" + this.productTypeAccessibilityRole + ")";
            }

            public /* synthetic */ Available(TextWithAccessibility textWithAccessibility, String str, TextWithAccessibility textWithAccessibility2, String str2, String str3, String str4, TextWithAccessibility textWithAccessibility3, TextWithAccessibility textWithAccessibility4, Function0 function0, MAAccessibleViewType mAAccessibleViewType, int i, DefaultConstructorMarker defaultConstructorMarker) {
                this(textWithAccessibility, str, textWithAccessibility2, str2, str3, str4, textWithAccessibility3, textWithAccessibility4, function0, (i & 512) != 0 ? MAAccessibleViewType.Standard.INSTANCE : mAAccessibleViewType);
            }
        }
    }

    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u0001H\u0016J\u0010\u0010\u000b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u0001H\u0016J\b\u0010\f\u001a\u00020\rH\u0016J\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\t2\b\u0010\n\u001a\u0004\u0018\u00010\u0011HÖ\u0003J\t\u0010\u0012\u001a\u00020\rHÖ\u0001J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0015"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/review/flex/booking/adapter/delegates/OrionFlexModsReviewDetailsDelegateAdapter$Model;", "Lcom/disney/wdpro/ma/support/list_ui/adapter/model/MADiffUtilAdapterItem;", "experienceState", "Lcom/disney/wdpro/ma/orion/ui/review/flex/booking/adapter/delegates/OrionFlexModsReviewDetailsDelegateAdapter$ExperienceState;", "<init>", "(Lcom/disney/wdpro/ma/orion/ui/review/flex/booking/adapter/delegates/OrionFlexModsReviewDetailsDelegateAdapter$ExperienceState;)V", "getExperienceState", "()Lcom/disney/wdpro/ma/orion/ui/review/flex/booking/adapter/delegates/OrionFlexModsReviewDetailsDelegateAdapter$ExperienceState;", "compareContentTo", "", "other", "isTheSameAs", "getViewType", "", "component1", "copy", "equals", "", "hashCode", "toString", "", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class Model implements MADiffUtilAdapterItem {
        public static final int $stable = 8;

        @NotNull
        private final ExperienceState experienceState;

        public Model(@NotNull ExperienceState experienceState) {
            Intrinsics.checkNotNullParameter(experienceState, "experienceState");
            this.experienceState = experienceState;
        }

        public static /* synthetic */ Model copy$default(Model model, ExperienceState experienceState, int i, Object obj) {
            if ((i & 1) != 0) {
                experienceState = model.experienceState;
            }
            return model.copy(experienceState);
        }

        public boolean compareContentTo(@NotNull MADiffUtilAdapterItem other) {
            Intrinsics.checkNotNullParameter(other, "other");
            return (other instanceof Model) && Intrinsics.areEqual(this.experienceState, ((Model) other).experienceState);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final ExperienceState getExperienceState() {
            return this.experienceState;
        }

        @NotNull
        public final Model copy(@NotNull ExperienceState experienceState) {
            Intrinsics.checkNotNullParameter(experienceState, "experienceState");
            return new Model(experienceState);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Model) && Intrinsics.areEqual(this.experienceState, ((Model) other).experienceState);
        }

        @NotNull
        public final ExperienceState getExperienceState() {
            return this.experienceState;
        }

        public int getViewType() {
            return OrionFlexModsReviewDetailsDelegateAdapter.INSTANCE.getVIEW_TYPE();
        }

        public int hashCode() {
            return this.experienceState.hashCode();
        }

        public boolean isTheSameAs(@NotNull MADiffUtilAdapterItem other) {
            Intrinsics.checkNotNullParameter(other, "other");
            if (!(other instanceof Model)) {
                return false;
            }
            Model model = (Model) other;
            return Intrinsics.areEqual(this.experienceState.getProductType(), model.experienceState.getProductType()) && Intrinsics.areEqual(this.experienceState.getExperienceName(), model.experienceState.getExperienceName());
        }

        @NotNull
        public String toString() {
            return "Model(experienceState=" + this.experienceState + ")";
        }
    }

    @Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0019\u0010\t\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0002¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\u000b\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u000b\u0010\nJ\u000f\u0010\u000b\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0015\u0010\u000f\u001a\u00020\b2\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0015\u001a\u00020\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u0014\u0010\u0017\u001a\u00020\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0016R\u0014\u0010\u0018\u001a\u00020\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0016R\u0014\u0010\u0019\u001a\u00020\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u0016R\u0014\u0010\u001a\u001a\u00020\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u0016R\u0014\u0010\u001b\u001a\u00020\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u0016R\u0014\u0010\u001c\u001a\u00020\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u0016R\u0014\u0010\u001e\u001a\u00020\u001d8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR\u0014\u0010!\u001a\u00020 8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010\"R\u0014\u0010#\u001a\u00020\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010\u0016¨\u0006$"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/review/flex/booking/adapter/delegates/OrionFlexModsReviewDetailsDelegateAdapter$ViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$g0;", "Lcom/disney/wdpro/ma/orion/ui/databinding/MaFlexModsReviewExperienceDetailsViewBinding;", "binding", "<init>", "(Lcom/disney/wdpro/ma/orion/ui/review/flex/booking/adapter/delegates/OrionFlexModsReviewDetailsDelegateAdapter;Lcom/disney/wdpro/ma/orion/ui/databinding/MaFlexModsReviewExperienceDetailsViewBinding;)V", "", "url", "", "setNullableImage", "(Ljava/lang/String;)V", "setImage", "()V", "Lcom/disney/wdpro/ma/orion/ui/review/flex/booking/adapter/delegates/OrionFlexModsReviewDetailsDelegateAdapter$Model;", "item", "bind", "(Lcom/disney/wdpro/ma/orion/ui/review/flex/booking/adapter/delegates/OrionFlexModsReviewDetailsDelegateAdapter$Model;)V", "Lcom/disney/wdpro/ma/orion/ui/databinding/MaFlexModsReviewExperienceDetailsViewBinding;", "getBinding", "()Lcom/disney/wdpro/ma/orion/ui/databinding/MaFlexModsReviewExperienceDetailsViewBinding;", "Landroid/widget/TextView;", ServicesConstants.PRODUCT_TYPE, "Landroid/widget/TextView;", "experienceName", "height", "parkName", "validOn", "information", "seeImportantDetails", "Landroidx/constraintlayout/widget/Group;", "unavailableGroup", "Landroidx/constraintlayout/widget/Group;", "Landroidx/constraintlayout/utils/widget/ImageFilterView;", "ivMainImage", "Landroidx/constraintlayout/utils/widget/ImageFilterView;", "experienceInfo", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public final class ViewHolder extends RecyclerView.g0 {

        @NotNull
        private final MaFlexModsReviewExperienceDetailsViewBinding binding;

        @NotNull
        private final TextView experienceInfo;

        @NotNull
        private final TextView experienceName;

        @NotNull
        private final TextView height;

        @NotNull
        private final TextView information;

        @NotNull
        private final ImageFilterView ivMainImage;

        @NotNull
        private final TextView parkName;

        @NotNull
        private final TextView productType;

        @NotNull
        private final TextView seeImportantDetails;
        final /* synthetic */ OrionFlexModsReviewDetailsDelegateAdapter this$0;

        @NotNull
        private final Group unavailableGroup;

        @NotNull
        private final TextView validOn;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ViewHolder(@NotNull OrionFlexModsReviewDetailsDelegateAdapter orionFlexModsReviewDetailsDelegateAdapter, MaFlexModsReviewExperienceDetailsViewBinding maFlexModsReviewExperienceDetailsViewBinding) {
            super(maFlexModsReviewExperienceDetailsViewBinding.getRoot());
            Intrinsics.checkNotNullParameter(maFlexModsReviewExperienceDetailsViewBinding, "binding");
            this.this$0 = orionFlexModsReviewDetailsDelegateAdapter;
            this.binding = maFlexModsReviewExperienceDetailsViewBinding;
            TextView textView = maFlexModsReviewExperienceDetailsViewBinding.productTypeExperience;
            Intrinsics.checkNotNullExpressionValue(textView, "productTypeExperience");
            this.productType = textView;
            TextView textView2 = maFlexModsReviewExperienceDetailsViewBinding.experienceName;
            Intrinsics.checkNotNullExpressionValue(textView2, "experienceName");
            this.experienceName = textView2;
            TextView textView3 = maFlexModsReviewExperienceDetailsViewBinding.heightRequirementExperience;
            Intrinsics.checkNotNullExpressionValue(textView3, "heightRequirementExperience");
            this.height = textView3;
            TextView textView4 = maFlexModsReviewExperienceDetailsViewBinding.parkNameExperience;
            Intrinsics.checkNotNullExpressionValue(textView4, "parkNameExperience");
            this.parkName = textView4;
            TextView textView5 = maFlexModsReviewExperienceDetailsViewBinding.validOnExperience;
            Intrinsics.checkNotNullExpressionValue(textView5, "validOnExperience");
            this.validOn = textView5;
            TextView textView6 = maFlexModsReviewExperienceDetailsViewBinding.experienceInfo;
            Intrinsics.checkNotNullExpressionValue(textView6, "experienceInfo");
            this.information = textView6;
            TextView textView7 = maFlexModsReviewExperienceDetailsViewBinding.importantDetailsExperience;
            Intrinsics.checkNotNullExpressionValue(textView7, "importantDetailsExperience");
            this.seeImportantDetails = textView7;
            Group group = maFlexModsReviewExperienceDetailsViewBinding.unavailableGroupExperience;
            Intrinsics.checkNotNullExpressionValue(group, "unavailableGroupExperience");
            this.unavailableGroup = group;
            ImageFilterView imageFilterView = maFlexModsReviewExperienceDetailsViewBinding.ivMainExperienceImage;
            Intrinsics.checkNotNullExpressionValue(imageFilterView, "ivMainExperienceImage");
            this.ivMainImage = imageFilterView;
            TextView textView8 = maFlexModsReviewExperienceDetailsViewBinding.experienceInfo;
            Intrinsics.checkNotNullExpressionValue(textView8, "experienceInfo");
            this.experienceInfo = textView8;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit bind$lambda$0(ExperienceState experienceState) {
            ((ExperienceState.Available) experienceState).getOnSeeImportantDetailsClicked().invoke();
            return Unit.INSTANCE;
        }

        private final void setImage(String url) {
            Picasso.get().load(url).placeholder(R.drawable.ic_avatar_default_square).into(this.ivMainImage);
        }

        private final void setNullableImage(String url) {
            if (url == null || url.length() <= 0) {
                setImage();
            } else {
                setImage(url);
            }
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
        public final void bind(@NotNull Model item) throws NoWhenBranchMatchedException {
            Intrinsics.checkNotNullParameter(item, "item");
            final ExperienceState experienceState = item.getExperienceState();
            if (!(experienceState instanceof ExperienceState.Available)) {
                if (!(experienceState instanceof ExperienceState.NotAvailable)) {
                    throw new NoWhenBranchMatchedException();
                }
                ExperienceState.NotAvailable notAvailable = (ExperienceState.NotAvailable) experienceState;
                MAAccessibleViewTypeKt.updateAccessibilityConfiguration(notAvailable.getProductTypeAccessibilityRole(), this.productType);
                this.productType.setText(notAvailable.getProductType().getText());
                this.productType.setContentDescription(notAvailable.getProductType().getAccessibilityText());
                this.experienceName.setText(notAvailable.getExperienceName());
                this.height.setText(notAvailable.getExperienceHeight().getText());
                this.height.setContentDescription(notAvailable.getExperienceHeight().getAccessibilityText());
                this.parkName.setText(notAvailable.getParkName());
                this.information.setText(notAvailable.getInformation().getText());
                this.information.setContentDescription(notAvailable.getInformation().getAccessibilityText());
                this.experienceInfo.setVisibility(0);
                this.unavailableGroup.setVisibility(8);
                setNullableImage(notAvailable.getExperienceUrl());
                return;
            }
            ExperienceState.Available available = (ExperienceState.Available) experienceState;
            MAAccessibleViewTypeKt.updateAccessibilityConfiguration(available.getProductTypeAccessibilityRole(), this.productType);
            this.unavailableGroup.setVisibility(0);
            this.productType.setText(available.getProductType().getText());
            this.productType.setContentDescription(available.getProductType().getAccessibilityText());
            this.experienceName.setText(available.getExperienceName());
            setNullableImage(available.getExperienceUrl());
            this.height.setText(available.getExperienceHeight().getText());
            this.height.setContentDescription(available.getExperienceHeight().getAccessibilityText());
            this.parkName.setText(available.getParkName());
            this.experienceInfo.setVisibility(0);
            this.validOn.setText(available.getValidOn());
            this.information.setText(available.getInformation().getText());
            this.information.setContentDescription(available.getInformation().getAccessibilityText());
            r0.n0(this.seeImportantDetails, new androidx.core.view.a() { // from class: com.disney.wdpro.ma.orion.ui.review.flex.booking.adapter.delegates.OrionFlexModsReviewDetailsDelegateAdapter$ViewHolder$bind$1
                public void onInitializeAccessibilityNodeInfo(View host, j info) {
                    Intrinsics.checkNotNullParameter(host, "host");
                    Intrinsics.checkNotNullParameter(info, "info");
                    super.onInitializeAccessibilityNodeInfo(host, info);
                    info.q0(Button.class.getName());
                }
            });
            this.seeImportantDetails.setText(available.getLinkText().getText());
            ViewExtensionsKt.setOnDebouncedClickListener$default(this.seeImportantDetails, 0, new Function0() { // from class: com.disney.wdpro.ma.orion.ui.review.flex.booking.adapter.delegates.b
                public final Object invoke() {
                    return OrionFlexModsReviewDetailsDelegateAdapter.ViewHolder.bind$lambda$0(experienceState);
                }
            }, 1, (Object) null);
        }

        @NotNull
        public final MaFlexModsReviewExperienceDetailsViewBinding getBinding() {
            return this.binding;
        }

        private final void setImage() {
            Picasso.get().load(R.drawable.ic_avatar_default_square).into(this.ivMainImage);
        }
    }

    @Inject
    public OrionFlexModsReviewDetailsDelegateAdapter() {
    }

    public /* bridge */ /* synthetic */ void onBindViewHolder(RecyclerView.g0 g0Var, g gVar, List list) {
        super.onBindViewHolder(g0Var, gVar, list);
    }

    @NotNull
    public ViewHolder onCreateViewHolder(@NotNull ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        MaFlexModsReviewExperienceDetailsViewBinding maFlexModsReviewExperienceDetailsViewBindingInflate = MaFlexModsReviewExperienceDetailsViewBinding.inflate(LayoutInflater.from(parent.getContext()), parent, false);
        Intrinsics.checkNotNullExpressionValue(maFlexModsReviewExperienceDetailsViewBindingInflate, "inflate(...)");
        return new ViewHolder(this, maFlexModsReviewExperienceDetailsViewBindingInflate);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public void onBindViewHolder(@NotNull ViewHolder holder, @NotNull Model item) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(item, "item");
        holder.bind(item);
    }
}
