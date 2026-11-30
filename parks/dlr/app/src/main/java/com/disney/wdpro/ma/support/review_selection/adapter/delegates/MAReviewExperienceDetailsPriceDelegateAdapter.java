package com.disney.wdpro.ma.support.review_selection.adapter.delegates;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityManager;
import android.widget.Button;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.view.r0;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.commons.adapter.c;
import com.disney.wdpro.commons.adapter.g;
import com.disney.wdpro.ma.accessibility.MAViewAccessibilityExtensions;
import com.disney.wdpro.ma.accessibility.model.MAAccessibleViewType;
import com.disney.wdpro.ma.accessibility.model.MAAccessibleViewTypeKt;
import com.disney.wdpro.ma.support.core.common.TextWithAccessibility;
import com.disney.wdpro.ma.support.list_ui.adapter.model.MADiffUtilAdapterItem;
import com.disney.wdpro.ma.support.review_selection.R;
import com.disney.wdpro.ma.support.review_selection.databinding.MaReviewSelectionExperienceDetailsPriceBinding;
import com.disney.wdpro.ma.view_commons.ViewExtensionsKt;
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

/* JADX INFO: loaded from: dlr-dex\classes18.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0007\u0018\u0000 \u00102\u0012\u0012\b\u0012\u00060\u0002R\u00020\u0000\u0012\u0004\u0012\u00020\u00030\u00012\u00020\u0004:\u0004\u0011\u0012\u0013\u0010B\t\b\u0007¢\u0006\u0004\b\u0005\u0010\u0006J\u001b\u0010\t\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ#\u0010\u000e\u001a\u00020\r2\n\u0010\u000b\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\f\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0014"}, d2 = {"Lcom/disney/wdpro/ma/support/review_selection/adapter/delegates/MAReviewExperienceDetailsPriceDelegateAdapter;", "Lcom/disney/wdpro/commons/adapter/c;", "Lcom/disney/wdpro/ma/support/review_selection/adapter/delegates/MAReviewExperienceDetailsPriceDelegateAdapter$ViewHolder;", "Lcom/disney/wdpro/ma/support/review_selection/adapter/delegates/MAReviewExperienceDetailsPriceDelegateAdapter$Model;", "Lcom/disney/wdpro/ma/accessibility/MAViewAccessibilityExtensions;", "<init>", "()V", "Landroid/view/ViewGroup;", "parent", "onCreateViewHolder", "(Landroid/view/ViewGroup;)Lcom/disney/wdpro/ma/support/review_selection/adapter/delegates/MAReviewExperienceDetailsPriceDelegateAdapter$ViewHolder;", "holder", "item", "", "onBindViewHolder", "(Lcom/disney/wdpro/ma/support/review_selection/adapter/delegates/MAReviewExperienceDetailsPriceDelegateAdapter$ViewHolder;Lcom/disney/wdpro/ma/support/review_selection/adapter/delegates/MAReviewExperienceDetailsPriceDelegateAdapter$Model;)V", "Companion", "ViewHolder", "ExperienceState", "Model", "ma-review-selection_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class MAReviewExperienceDetailsPriceDelegateAdapter implements c<ViewHolder, Model>, MAViewAccessibilityExtensions {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    private static final int VIEW_TYPE = R.id.ma_review_selection_experience_details_price_view_type;

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/ma/support/review_selection/adapter/delegates/MAReviewExperienceDetailsPriceDelegateAdapter$Companion;", "", "<init>", "()V", "VIEW_TYPE", "", "getVIEW_TYPE", "()I", "ma-review-selection_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final int getVIEW_TYPE() {
            return MAReviewExperienceDetailsPriceDelegateAdapter.VIEW_TYPE;
        }

        private Companion() {
        }
    }

    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0002\n\u000bB\u0019\b\u0004\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0014\u0010\u0004\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b\u0082\u0001\u0002\f\r¨\u0006\u000e"}, d2 = {"Lcom/disney/wdpro/ma/support/review_selection/adapter/delegates/MAReviewExperienceDetailsPriceDelegateAdapter$ExperienceState;", "", "experienceName", "", "parkName", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getExperienceName", "()Ljava/lang/String;", "getParkName", "Available", "NotAvailable", "Lcom/disney/wdpro/ma/support/review_selection/adapter/delegates/MAReviewExperienceDetailsPriceDelegateAdapter$ExperienceState$Available;", "Lcom/disney/wdpro/ma/support/review_selection/adapter/delegates/MAReviewExperienceDetailsPriceDelegateAdapter$ExperienceState$NotAvailable;", "ma-review-selection_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static abstract class ExperienceState {

        @NotNull
        private final String experienceName;

        @NotNull
        private final String parkName;

        public /* synthetic */ ExperienceState(String str, String str2, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, str2);
        }

        @NotNull
        public String getExperienceName() {
            return this.experienceName;
        }

        @NotNull
        public String getParkName() {
            return this.parkName;
        }

        private ExperienceState(String str, String str2) {
            this.experienceName = str;
            this.parkName = str2;
        }

        @Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B9\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\b\u0002\u0010\b\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0016\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u000b\u0010\u0017\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\t\u0010\u0018\u001a\u00020\tHÆ\u0003J?\u0010\u0019\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\b\u0002\u0010\b\u001a\u00020\tHÆ\u0001J\u0013\u0010\u001a\u001a\u00020\u001b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001dHÖ\u0003J\t\u0010\u001e\u001a\u00020\u001fHÖ\u0001J\t\u0010 \u001a\u00020\u0003HÖ\u0001R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0014\u0010\u0004\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0010R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013¨\u0006!"}, d2 = {"Lcom/disney/wdpro/ma/support/review_selection/adapter/delegates/MAReviewExperienceDetailsPriceDelegateAdapter$ExperienceState$NotAvailable;", "Lcom/disney/wdpro/ma/support/review_selection/adapter/delegates/MAReviewExperienceDetailsPriceDelegateAdapter$ExperienceState;", "experienceName", "", "parkName", "experienceHeight", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "productType", "productTypeAccessibilityRole", "Lcom/disney/wdpro/ma/accessibility/model/MAAccessibleViewType;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/accessibility/model/MAAccessibleViewType;)V", "getExperienceName", "()Ljava/lang/String;", "getParkName", "getExperienceHeight", "()Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "getProductType", "getProductTypeAccessibilityRole", "()Lcom/disney/wdpro/ma/accessibility/model/MAAccessibleViewType;", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "", "hashCode", "", "toString", "ma-review-selection_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class NotAvailable extends ExperienceState {

            @Nullable
            private final TextWithAccessibility experienceHeight;

            @NotNull
            private final String experienceName;

            @NotNull
            private final String parkName;

            @Nullable
            private final TextWithAccessibility productType;

            @NotNull
            private final MAAccessibleViewType productTypeAccessibilityRole;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public NotAvailable(@NotNull String str, @NotNull String str2, @Nullable TextWithAccessibility textWithAccessibility, @Nullable TextWithAccessibility textWithAccessibility2, @NotNull MAAccessibleViewType mAAccessibleViewType) {
                super(str, str2, null);
                Intrinsics.checkNotNullParameter(str, "experienceName");
                Intrinsics.checkNotNullParameter(str2, "parkName");
                Intrinsics.checkNotNullParameter(mAAccessibleViewType, "productTypeAccessibilityRole");
                this.experienceName = str;
                this.parkName = str2;
                this.experienceHeight = textWithAccessibility;
                this.productType = textWithAccessibility2;
                this.productTypeAccessibilityRole = mAAccessibleViewType;
            }

            public static /* synthetic */ NotAvailable copy$default(NotAvailable notAvailable, String str, String str2, TextWithAccessibility textWithAccessibility, TextWithAccessibility textWithAccessibility2, MAAccessibleViewType mAAccessibleViewType, int i, Object obj) {
                if ((i & 1) != 0) {
                    str = notAvailable.experienceName;
                }
                if ((i & 2) != 0) {
                    str2 = notAvailable.parkName;
                }
                if ((i & 4) != 0) {
                    textWithAccessibility = notAvailable.experienceHeight;
                }
                if ((i & 8) != 0) {
                    textWithAccessibility2 = notAvailable.productType;
                }
                if ((i & 16) != 0) {
                    mAAccessibleViewType = notAvailable.productTypeAccessibilityRole;
                }
                MAAccessibleViewType mAAccessibleViewType2 = mAAccessibleViewType;
                TextWithAccessibility textWithAccessibility3 = textWithAccessibility;
                return notAvailable.copy(str, str2, textWithAccessibility3, textWithAccessibility2, mAAccessibleViewType2);
            }

            @NotNull
            /* JADX INFO: renamed from: component1, reason: from getter */
            public final String getExperienceName() {
                return this.experienceName;
            }

            @NotNull
            /* JADX INFO: renamed from: component2, reason: from getter */
            public final String getParkName() {
                return this.parkName;
            }

            @Nullable
            /* JADX INFO: renamed from: component3, reason: from getter */
            public final TextWithAccessibility getExperienceHeight() {
                return this.experienceHeight;
            }

            @Nullable
            /* JADX INFO: renamed from: component4, reason: from getter */
            public final TextWithAccessibility getProductType() {
                return this.productType;
            }

            @NotNull
            /* JADX INFO: renamed from: component5, reason: from getter */
            public final MAAccessibleViewType getProductTypeAccessibilityRole() {
                return this.productTypeAccessibilityRole;
            }

            @NotNull
            public final NotAvailable copy(@NotNull String experienceName, @NotNull String parkName, @Nullable TextWithAccessibility experienceHeight, @Nullable TextWithAccessibility productType, @NotNull MAAccessibleViewType productTypeAccessibilityRole) {
                Intrinsics.checkNotNullParameter(experienceName, "experienceName");
                Intrinsics.checkNotNullParameter(parkName, "parkName");
                Intrinsics.checkNotNullParameter(productTypeAccessibilityRole, "productTypeAccessibilityRole");
                return new NotAvailable(experienceName, parkName, experienceHeight, productType, productTypeAccessibilityRole);
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof NotAvailable)) {
                    return false;
                }
                NotAvailable notAvailable = (NotAvailable) other;
                return Intrinsics.areEqual(this.experienceName, notAvailable.experienceName) && Intrinsics.areEqual(this.parkName, notAvailable.parkName) && Intrinsics.areEqual(this.experienceHeight, notAvailable.experienceHeight) && Intrinsics.areEqual(this.productType, notAvailable.productType) && Intrinsics.areEqual(this.productTypeAccessibilityRole, notAvailable.productTypeAccessibilityRole);
            }

            @Nullable
            public final TextWithAccessibility getExperienceHeight() {
                return this.experienceHeight;
            }

            @Override // com.disney.wdpro.ma.support.review_selection.adapter.delegates.MAReviewExperienceDetailsPriceDelegateAdapter.ExperienceState
            @NotNull
            public String getExperienceName() {
                return this.experienceName;
            }

            @Override // com.disney.wdpro.ma.support.review_selection.adapter.delegates.MAReviewExperienceDetailsPriceDelegateAdapter.ExperienceState
            @NotNull
            public String getParkName() {
                return this.parkName;
            }

            @Nullable
            public final TextWithAccessibility getProductType() {
                return this.productType;
            }

            @NotNull
            public final MAAccessibleViewType getProductTypeAccessibilityRole() {
                return this.productTypeAccessibilityRole;
            }

            public int hashCode() {
                int iHashCode = ((this.experienceName.hashCode() * 31) + this.parkName.hashCode()) * 31;
                TextWithAccessibility textWithAccessibility = this.experienceHeight;
                int iHashCode2 = (iHashCode + (textWithAccessibility == null ? 0 : textWithAccessibility.hashCode())) * 31;
                TextWithAccessibility textWithAccessibility2 = this.productType;
                return ((iHashCode2 + (textWithAccessibility2 != null ? textWithAccessibility2.hashCode() : 0)) * 31) + this.productTypeAccessibilityRole.hashCode();
            }

            @NotNull
            public String toString() {
                return "NotAvailable(experienceName=" + this.experienceName + ", parkName=" + this.parkName + ", experienceHeight=" + this.experienceHeight + ", productType=" + this.productType + ", productTypeAccessibilityRole=" + this.productTypeAccessibilityRole + ")";
            }

            public /* synthetic */ NotAvailable(String str, String str2, TextWithAccessibility textWithAccessibility, TextWithAccessibility textWithAccessibility2, MAAccessibleViewType mAAccessibleViewType, int i, DefaultConstructorMarker defaultConstructorMarker) {
                this(str, str2, (i & 4) != 0 ? null : textWithAccessibility, (i & 8) != 0 ? null : textWithAccessibility2, (i & 16) != 0 ? MAAccessibleViewType.Standard.INSTANCE : mAAccessibleViewType);
            }
        }

        @Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u001c\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001Bk\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\u000b\u001a\u00020\u0006\u0012\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u0010¢\u0006\u0004\b\u0011\u0010\u0012J\t\u0010!\u001a\u00020\u0003HÆ\u0003J\t\u0010\"\u001a\u00020\u0003HÆ\u0003J\u000b\u0010#\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\t\u0010$\u001a\u00020\u0006HÆ\u0003J\t\u0010%\u001a\u00020\u0003HÆ\u0003J\u000b\u0010&\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010'\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\t\u0010(\u001a\u00020\u0006HÆ\u0003J\u000f\u0010)\u001a\b\u0012\u0004\u0012\u00020\u000e0\rHÆ\u0003J\t\u0010*\u001a\u00020\u0010HÆ\u0003Jy\u0010+\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\b\u001a\u00020\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00062\b\b\u0002\u0010\u000b\u001a\u00020\u00062\u000e\b\u0002\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r2\b\b\u0002\u0010\u000f\u001a\u00020\u0010HÆ\u0001J\u0013\u0010,\u001a\u00020-2\b\u0010.\u001a\u0004\u0018\u00010/HÖ\u0003J\t\u00100\u001a\u000201HÖ\u0001J\t\u00102\u001a\u00020\u0003HÖ\u0001R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0004\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0014R\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0011\u0010\u0007\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0017R\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0014R\u0013\u0010\t\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0014R\u0013\u0010\n\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0017R\u0011\u0010\u000b\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0017R\u0017\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001eR\u0011\u0010\u000f\u001a\u00020\u0010¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010 ¨\u00063"}, d2 = {"Lcom/disney/wdpro/ma/support/review_selection/adapter/delegates/MAReviewExperienceDetailsPriceDelegateAdapter$ExperienceState$Available;", "Lcom/disney/wdpro/ma/support/review_selection/adapter/delegates/MAReviewExperienceDetailsPriceDelegateAdapter$ExperienceState;", "experienceName", "", "parkName", "experienceHeight", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "productType", "validOn", "perGuestPricing", "totalPrice", "linkText", "onSeeImportantDetailsClicked", "Lkotlin/Function0;", "", "productTypeAccessibilityRole", "Lcom/disney/wdpro/ma/accessibility/model/MAAccessibleViewType;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lkotlin/jvm/functions/Function0;Lcom/disney/wdpro/ma/accessibility/model/MAAccessibleViewType;)V", "getExperienceName", "()Ljava/lang/String;", "getParkName", "getExperienceHeight", "()Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "getProductType", "getValidOn", "getPerGuestPricing", "getTotalPrice", "getLinkText", "getOnSeeImportantDetailsClicked", "()Lkotlin/jvm/functions/Function0;", "getProductTypeAccessibilityRole", "()Lcom/disney/wdpro/ma/accessibility/model/MAAccessibleViewType;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "copy", "equals", "", "other", "", "hashCode", "", "toString", "ma-review-selection_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class Available extends ExperienceState {

            @Nullable
            private final TextWithAccessibility experienceHeight;

            @NotNull
            private final String experienceName;

            @NotNull
            private final TextWithAccessibility linkText;

            @NotNull
            private final Function0<Unit> onSeeImportantDetailsClicked;

            @NotNull
            private final String parkName;

            @Nullable
            private final String perGuestPricing;

            @NotNull
            private final TextWithAccessibility productType;

            @NotNull
            private final MAAccessibleViewType productTypeAccessibilityRole;

            @Nullable
            private final TextWithAccessibility totalPrice;

            @NotNull
            private final String validOn;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public Available(@NotNull String str, @NotNull String str2, @Nullable TextWithAccessibility textWithAccessibility, @NotNull TextWithAccessibility textWithAccessibility2, @NotNull String str3, @Nullable String str4, @Nullable TextWithAccessibility textWithAccessibility3, @NotNull TextWithAccessibility textWithAccessibility4, @NotNull Function0<Unit> function0, @NotNull MAAccessibleViewType mAAccessibleViewType) {
                super(str, str2, null);
                Intrinsics.checkNotNullParameter(str, "experienceName");
                Intrinsics.checkNotNullParameter(str2, "parkName");
                Intrinsics.checkNotNullParameter(textWithAccessibility2, "productType");
                Intrinsics.checkNotNullParameter(str3, "validOn");
                Intrinsics.checkNotNullParameter(textWithAccessibility4, "linkText");
                Intrinsics.checkNotNullParameter(function0, "onSeeImportantDetailsClicked");
                Intrinsics.checkNotNullParameter(mAAccessibleViewType, "productTypeAccessibilityRole");
                this.experienceName = str;
                this.parkName = str2;
                this.experienceHeight = textWithAccessibility;
                this.productType = textWithAccessibility2;
                this.validOn = str3;
                this.perGuestPricing = str4;
                this.totalPrice = textWithAccessibility3;
                this.linkText = textWithAccessibility4;
                this.onSeeImportantDetailsClicked = function0;
                this.productTypeAccessibilityRole = mAAccessibleViewType;
            }

            /* JADX WARN: Multi-variable type inference failed */
            public static /* synthetic */ Available copy$default(Available available, String str, String str2, TextWithAccessibility textWithAccessibility, TextWithAccessibility textWithAccessibility2, String str3, String str4, TextWithAccessibility textWithAccessibility3, TextWithAccessibility textWithAccessibility4, Function0 function0, MAAccessibleViewType mAAccessibleViewType, int i, Object obj) {
                if ((i & 1) != 0) {
                    str = available.experienceName;
                }
                if ((i & 2) != 0) {
                    str2 = available.parkName;
                }
                if ((i & 4) != 0) {
                    textWithAccessibility = available.experienceHeight;
                }
                if ((i & 8) != 0) {
                    textWithAccessibility2 = available.productType;
                }
                if ((i & 16) != 0) {
                    str3 = available.validOn;
                }
                if ((i & 32) != 0) {
                    str4 = available.perGuestPricing;
                }
                if ((i & 64) != 0) {
                    textWithAccessibility3 = available.totalPrice;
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
                return available.copy(str, str2, textWithAccessibility, textWithAccessibility2, str5, str6, textWithAccessibility5, textWithAccessibility6, function1, mAAccessibleViewType2);
            }

            @NotNull
            /* JADX INFO: renamed from: component1, reason: from getter */
            public final String getExperienceName() {
                return this.experienceName;
            }

            @NotNull
            /* JADX INFO: renamed from: component10, reason: from getter */
            public final MAAccessibleViewType getProductTypeAccessibilityRole() {
                return this.productTypeAccessibilityRole;
            }

            @NotNull
            /* JADX INFO: renamed from: component2, reason: from getter */
            public final String getParkName() {
                return this.parkName;
            }

            @Nullable
            /* JADX INFO: renamed from: component3, reason: from getter */
            public final TextWithAccessibility getExperienceHeight() {
                return this.experienceHeight;
            }

            @NotNull
            /* JADX INFO: renamed from: component4, reason: from getter */
            public final TextWithAccessibility getProductType() {
                return this.productType;
            }

            @NotNull
            /* JADX INFO: renamed from: component5, reason: from getter */
            public final String getValidOn() {
                return this.validOn;
            }

            @Nullable
            /* JADX INFO: renamed from: component6, reason: from getter */
            public final String getPerGuestPricing() {
                return this.perGuestPricing;
            }

            @Nullable
            /* JADX INFO: renamed from: component7, reason: from getter */
            public final TextWithAccessibility getTotalPrice() {
                return this.totalPrice;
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
            public final Available copy(@NotNull String experienceName, @NotNull String parkName, @Nullable TextWithAccessibility experienceHeight, @NotNull TextWithAccessibility productType, @NotNull String validOn, @Nullable String perGuestPricing, @Nullable TextWithAccessibility totalPrice, @NotNull TextWithAccessibility linkText, @NotNull Function0<Unit> onSeeImportantDetailsClicked, @NotNull MAAccessibleViewType productTypeAccessibilityRole) {
                Intrinsics.checkNotNullParameter(experienceName, "experienceName");
                Intrinsics.checkNotNullParameter(parkName, "parkName");
                Intrinsics.checkNotNullParameter(productType, "productType");
                Intrinsics.checkNotNullParameter(validOn, "validOn");
                Intrinsics.checkNotNullParameter(linkText, "linkText");
                Intrinsics.checkNotNullParameter(onSeeImportantDetailsClicked, "onSeeImportantDetailsClicked");
                Intrinsics.checkNotNullParameter(productTypeAccessibilityRole, "productTypeAccessibilityRole");
                return new Available(experienceName, parkName, experienceHeight, productType, validOn, perGuestPricing, totalPrice, linkText, onSeeImportantDetailsClicked, productTypeAccessibilityRole);
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof Available)) {
                    return false;
                }
                Available available = (Available) other;
                return Intrinsics.areEqual(this.experienceName, available.experienceName) && Intrinsics.areEqual(this.parkName, available.parkName) && Intrinsics.areEqual(this.experienceHeight, available.experienceHeight) && Intrinsics.areEqual(this.productType, available.productType) && Intrinsics.areEqual(this.validOn, available.validOn) && Intrinsics.areEqual(this.perGuestPricing, available.perGuestPricing) && Intrinsics.areEqual(this.totalPrice, available.totalPrice) && Intrinsics.areEqual(this.linkText, available.linkText) && Intrinsics.areEqual(this.onSeeImportantDetailsClicked, available.onSeeImportantDetailsClicked) && Intrinsics.areEqual(this.productTypeAccessibilityRole, available.productTypeAccessibilityRole);
            }

            @Nullable
            public final TextWithAccessibility getExperienceHeight() {
                return this.experienceHeight;
            }

            @Override // com.disney.wdpro.ma.support.review_selection.adapter.delegates.MAReviewExperienceDetailsPriceDelegateAdapter.ExperienceState
            @NotNull
            public String getExperienceName() {
                return this.experienceName;
            }

            @NotNull
            public final TextWithAccessibility getLinkText() {
                return this.linkText;
            }

            @NotNull
            public final Function0<Unit> getOnSeeImportantDetailsClicked() {
                return this.onSeeImportantDetailsClicked;
            }

            @Override // com.disney.wdpro.ma.support.review_selection.adapter.delegates.MAReviewExperienceDetailsPriceDelegateAdapter.ExperienceState
            @NotNull
            public String getParkName() {
                return this.parkName;
            }

            @Nullable
            public final String getPerGuestPricing() {
                return this.perGuestPricing;
            }

            @NotNull
            public final TextWithAccessibility getProductType() {
                return this.productType;
            }

            @NotNull
            public final MAAccessibleViewType getProductTypeAccessibilityRole() {
                return this.productTypeAccessibilityRole;
            }

            @Nullable
            public final TextWithAccessibility getTotalPrice() {
                return this.totalPrice;
            }

            @NotNull
            public final String getValidOn() {
                return this.validOn;
            }

            public int hashCode() {
                int iHashCode = ((this.experienceName.hashCode() * 31) + this.parkName.hashCode()) * 31;
                TextWithAccessibility textWithAccessibility = this.experienceHeight;
                int iHashCode2 = (((((iHashCode + (textWithAccessibility == null ? 0 : textWithAccessibility.hashCode())) * 31) + this.productType.hashCode()) * 31) + this.validOn.hashCode()) * 31;
                String str = this.perGuestPricing;
                int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
                TextWithAccessibility textWithAccessibility2 = this.totalPrice;
                return ((((((iHashCode3 + (textWithAccessibility2 != null ? textWithAccessibility2.hashCode() : 0)) * 31) + this.linkText.hashCode()) * 31) + this.onSeeImportantDetailsClicked.hashCode()) * 31) + this.productTypeAccessibilityRole.hashCode();
            }

            @NotNull
            public String toString() {
                return "Available(experienceName=" + this.experienceName + ", parkName=" + this.parkName + ", experienceHeight=" + this.experienceHeight + ", productType=" + this.productType + ", validOn=" + this.validOn + ", perGuestPricing=" + this.perGuestPricing + ", totalPrice=" + this.totalPrice + ", linkText=" + this.linkText + ", onSeeImportantDetailsClicked=" + this.onSeeImportantDetailsClicked + ", productTypeAccessibilityRole=" + this.productTypeAccessibilityRole + ")";
            }

            public /* synthetic */ Available(String str, String str2, TextWithAccessibility textWithAccessibility, TextWithAccessibility textWithAccessibility2, String str3, String str4, TextWithAccessibility textWithAccessibility3, TextWithAccessibility textWithAccessibility4, Function0 function0, MAAccessibleViewType mAAccessibleViewType, int i, DefaultConstructorMarker defaultConstructorMarker) {
                this(str, str2, (i & 4) != 0 ? null : textWithAccessibility, textWithAccessibility2, str3, (i & 32) != 0 ? null : str4, (i & 64) != 0 ? null : textWithAccessibility3, textWithAccessibility4, function0, (i & 512) != 0 ? MAAccessibleViewType.Standard.INSTANCE : mAAccessibleViewType);
            }
        }
    }

    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u0001H\u0016J\u0010\u0010\u000b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u0001H\u0016J\b\u0010\f\u001a\u00020\rH\u0016J\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\t2\b\u0010\n\u001a\u0004\u0018\u00010\u0011HÖ\u0003J\t\u0010\u0012\u001a\u00020\rHÖ\u0001J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0015"}, d2 = {"Lcom/disney/wdpro/ma/support/review_selection/adapter/delegates/MAReviewExperienceDetailsPriceDelegateAdapter$Model;", "Lcom/disney/wdpro/ma/support/list_ui/adapter/model/MADiffUtilAdapterItem;", "experienceState", "Lcom/disney/wdpro/ma/support/review_selection/adapter/delegates/MAReviewExperienceDetailsPriceDelegateAdapter$ExperienceState;", "<init>", "(Lcom/disney/wdpro/ma/support/review_selection/adapter/delegates/MAReviewExperienceDetailsPriceDelegateAdapter$ExperienceState;)V", "getExperienceState", "()Lcom/disney/wdpro/ma/support/review_selection/adapter/delegates/MAReviewExperienceDetailsPriceDelegateAdapter$ExperienceState;", "compareContentTo", "", "other", "isTheSameAs", "getViewType", "", "component1", "copy", "equals", "", "hashCode", "toString", "", "ma-review-selection_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class Model implements MADiffUtilAdapterItem {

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

        @Override // com.disney.wdpro.ma.support.list_ui.adapter.model.MADiffUtilAdapterItem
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

        @Override // com.disney.wdpro.ma.support.list_ui.adapter.model.MADiffUtilAdapterItem
        public int getViewType() {
            return MAReviewExperienceDetailsPriceDelegateAdapter.INSTANCE.getVIEW_TYPE();
        }

        public int hashCode() {
            return this.experienceState.hashCode();
        }

        @Override // com.disney.wdpro.ma.support.list_ui.adapter.model.MADiffUtilAdapterItem
        public boolean isTheSameAs(@NotNull MADiffUtilAdapterItem other) {
            Intrinsics.checkNotNullParameter(other, "other");
            return (other instanceof Model) && Intrinsics.areEqual(this.experienceState.getExperienceName(), ((Model) other).experienceState.getExperienceName());
        }

        @NotNull
        public String toString() {
            return "Model(experienceState=" + this.experienceState + ")";
        }
    }

    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nR\u0014\u0010\f\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\rR\u0014\u0010\u000e\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\rR\u0014\u0010\u000f\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\rR\u0014\u0010\u0010\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\rR\u0014\u0010\u0011\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\rR\u0014\u0010\u0012\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\rR\u0014\u0010\u0013\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\rR\u0014\u0010\u0014\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\rR\u0014\u0010\u0016\u001a\u00020\u00158\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, d2 = {"Lcom/disney/wdpro/ma/support/review_selection/adapter/delegates/MAReviewExperienceDetailsPriceDelegateAdapter$ViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$g0;", "Lcom/disney/wdpro/ma/support/review_selection/databinding/MaReviewSelectionExperienceDetailsPriceBinding;", "binding", "<init>", "(Lcom/disney/wdpro/ma/support/review_selection/adapter/delegates/MAReviewExperienceDetailsPriceDelegateAdapter;Lcom/disney/wdpro/ma/support/review_selection/databinding/MaReviewSelectionExperienceDetailsPriceBinding;)V", "Lcom/disney/wdpro/ma/support/review_selection/adapter/delegates/MAReviewExperienceDetailsPriceDelegateAdapter$Model;", "item", "", "bind", "(Lcom/disney/wdpro/ma/support/review_selection/adapter/delegates/MAReviewExperienceDetailsPriceDelegateAdapter$Model;)V", "Landroid/widget/TextView;", "productType", "Landroid/widget/TextView;", "experienceName", "height", "parkName", "validOn", "guestsPrice", "totalPrice", "seeImportantDetails", "Landroidx/constraintlayout/widget/ConstraintLayout;", "priceContainer", "Landroidx/constraintlayout/widget/ConstraintLayout;", "ma-review-selection_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public final class ViewHolder extends RecyclerView.g0 {

        @NotNull
        private final TextView experienceName;

        @NotNull
        private final TextView guestsPrice;

        @NotNull
        private final TextView height;

        @NotNull
        private final TextView parkName;

        @NotNull
        private final ConstraintLayout priceContainer;

        @NotNull
        private final TextView productType;

        @NotNull
        private final TextView seeImportantDetails;
        final /* synthetic */ MAReviewExperienceDetailsPriceDelegateAdapter this$0;

        @NotNull
        private final TextView totalPrice;

        @NotNull
        private final TextView validOn;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ViewHolder(@NotNull MAReviewExperienceDetailsPriceDelegateAdapter mAReviewExperienceDetailsPriceDelegateAdapter, MaReviewSelectionExperienceDetailsPriceBinding maReviewSelectionExperienceDetailsPriceBinding) {
            super(maReviewSelectionExperienceDetailsPriceBinding.getRoot());
            Intrinsics.checkNotNullParameter(maReviewSelectionExperienceDetailsPriceBinding, "binding");
            this.this$0 = mAReviewExperienceDetailsPriceDelegateAdapter;
            TextView textView = maReviewSelectionExperienceDetailsPriceBinding.tvExperienceProductType;
            Intrinsics.checkNotNullExpressionValue(textView, "tvExperienceProductType");
            this.productType = textView;
            TextView textView2 = maReviewSelectionExperienceDetailsPriceBinding.tvExperienceName;
            Intrinsics.checkNotNullExpressionValue(textView2, "tvExperienceName");
            this.experienceName = textView2;
            TextView textView3 = maReviewSelectionExperienceDetailsPriceBinding.tvHeight;
            Intrinsics.checkNotNullExpressionValue(textView3, "tvHeight");
            this.height = textView3;
            TextView textView4 = maReviewSelectionExperienceDetailsPriceBinding.tvParkName;
            Intrinsics.checkNotNullExpressionValue(textView4, "tvParkName");
            this.parkName = textView4;
            TextView textView5 = maReviewSelectionExperienceDetailsPriceBinding.tvValidOn;
            Intrinsics.checkNotNullExpressionValue(textView5, "tvValidOn");
            this.validOn = textView5;
            TextView textView6 = maReviewSelectionExperienceDetailsPriceBinding.tvGuestsPrice;
            Intrinsics.checkNotNullExpressionValue(textView6, "tvGuestsPrice");
            this.guestsPrice = textView6;
            TextView textView7 = maReviewSelectionExperienceDetailsPriceBinding.tvTotalPriceDollars;
            Intrinsics.checkNotNullExpressionValue(textView7, "tvTotalPriceDollars");
            this.totalPrice = textView7;
            TextView textView8 = maReviewSelectionExperienceDetailsPriceBinding.tvSeeImportantDetails;
            Intrinsics.checkNotNullExpressionValue(textView8, "tvSeeImportantDetails");
            this.seeImportantDetails = textView8;
            ConstraintLayout constraintLayout = maReviewSelectionExperienceDetailsPriceBinding.clPriceContainer;
            Intrinsics.checkNotNullExpressionValue(constraintLayout, "clPriceContainer");
            this.priceContainer = constraintLayout;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit bind$lambda$0(ExperienceState experienceState) {
            ((ExperienceState.Available) experienceState).getOnSeeImportantDetailsClicked().invoke();
            return Unit.INSTANCE;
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
                this.experienceName.setText(notAvailable.getExperienceName());
                this.parkName.setText(notAvailable.getParkName());
                MAAccessibleViewTypeKt.updateAccessibilityConfiguration(notAvailable.getProductTypeAccessibilityRole(), this.productType);
                if (notAvailable.getProductType() != null) {
                    this.productType.setText(notAvailable.getProductType().getText());
                    this.productType.setVisibility(0);
                } else {
                    this.productType.setVisibility(8);
                }
                if (notAvailable.getExperienceHeight() != null) {
                    this.height.setText(notAvailable.getExperienceHeight().getText());
                    this.height.setContentDescription(notAvailable.getExperienceHeight().getAccessibilityText());
                    this.height.setVisibility(0);
                } else {
                    this.height.setVisibility(8);
                }
                this.validOn.setVisibility(8);
                this.priceContainer.setVisibility(8);
                this.seeImportantDetails.setVisibility(8);
                return;
            }
            ExperienceState.Available available = (ExperienceState.Available) experienceState;
            MAAccessibleViewTypeKt.updateAccessibilityConfiguration(available.getProductTypeAccessibilityRole(), this.productType);
            this.productType.setText(available.getProductType().getText());
            this.experienceName.setText(available.getExperienceName());
            if (available.getExperienceHeight() != null) {
                this.height.setText(available.getExperienceHeight().getText());
                this.height.setContentDescription(available.getExperienceHeight().getAccessibilityText());
                this.height.setVisibility(0);
            } else {
                this.height.setVisibility(8);
            }
            this.parkName.setText(available.getParkName());
            this.validOn.setText(available.getValidOn());
            if (available.getPerGuestPricing() == null || available.getTotalPrice() == null) {
                this.priceContainer.setVisibility(8);
            } else {
                this.priceContainer.setVisibility(0);
                this.guestsPrice.setText(available.getPerGuestPricing());
                this.totalPrice.setText(available.getTotalPrice().getText());
                this.priceContainer.setContentDescription(available.getPerGuestPricing() + " " + available.getTotalPrice().getText());
            }
            r0.n0(this.seeImportantDetails, new androidx.core.view.a() { // from class: com.disney.wdpro.ma.support.review_selection.adapter.delegates.MAReviewExperienceDetailsPriceDelegateAdapter$ViewHolder$bind$1
                public void onInitializeAccessibilityNodeInfo(View host, j info) {
                    Intrinsics.checkNotNullParameter(host, "host");
                    Intrinsics.checkNotNullParameter(info, "info");
                    super.onInitializeAccessibilityNodeInfo(host, info);
                    info.q0(Button.class.getName());
                }
            });
            this.seeImportantDetails.setText(available.getLinkText().getText());
            ViewExtensionsKt.setOnDebouncedClickListener$default(this.seeImportantDetails, 0, new Function0() { // from class: com.disney.wdpro.ma.support.review_selection.adapter.delegates.a
                public final Object invoke() {
                    return MAReviewExperienceDetailsPriceDelegateAdapter.ViewHolder.bind$lambda$0(experienceState);
                }
            }, 1, (Object) null);
            this.productType.setVisibility(0);
            this.validOn.setVisibility(0);
            this.seeImportantDetails.setVisibility(0);
        }
    }

    @Inject
    public MAReviewExperienceDetailsPriceDelegateAdapter() {
    }

    public /* bridge */ void announceForAccessibilityIfScreenReaderOn(@NotNull View view, @NotNull String str) {
        super.announceForAccessibilityIfScreenReaderOn(view, str);
    }

    @NotNull
    public /* bridge */ AccessibilityManager getAccessibilityManager(@NotNull View view) {
        return super.getAccessibilityManager(view);
    }

    public /* bridge */ /* synthetic */ void onBindViewHolder(RecyclerView.g0 g0Var, g gVar, List list) {
        super.onBindViewHolder(g0Var, gVar, list);
    }

    public /* bridge */ void requestFocusOnLayout(@NotNull View view) {
        super.requestFocusOnLayout(view);
    }

    public /* bridge */ void setAccessibilityClassName(@NotNull View view, @NotNull Class<? extends View> cls) {
        super.setAccessibilityClassName(view, cls);
    }

    public /* bridge */ void setMAAccessibilityHeading(@NotNull View view, boolean z) {
        super.setMAAccessibilityHeading(view, z);
    }

    public /* bridge */ void setRoleDescription(@NotNull View view, @NotNull String str) {
        super.setRoleDescription(view, str);
    }

    @NotNull
    public ViewHolder onCreateViewHolder(@NotNull ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        MaReviewSelectionExperienceDetailsPriceBinding maReviewSelectionExperienceDetailsPriceBindingInflate = MaReviewSelectionExperienceDetailsPriceBinding.inflate(LayoutInflater.from(parent.getContext()), parent, false);
        Intrinsics.checkNotNullExpressionValue(maReviewSelectionExperienceDetailsPriceBindingInflate, "inflate(...)");
        return new ViewHolder(this, maReviewSelectionExperienceDetailsPriceBindingInflate);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public void onBindViewHolder(@NotNull ViewHolder holder, @NotNull Model item) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(item, "item");
        holder.bind(item);
    }
}
