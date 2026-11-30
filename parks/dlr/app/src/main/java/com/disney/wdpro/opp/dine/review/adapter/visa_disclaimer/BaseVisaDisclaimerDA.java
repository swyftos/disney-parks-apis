package com.disney.wdpro.opp.dine.review.adapter.visa_disclaimer;

import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.commons.adapter.c;
import com.disney.wdpro.commons.adapter.g;
import com.disney.wdpro.fnb.commons.adapter.b;
import com.disney.wdpro.fnb.commons.views.DisneyVisaDiscountDisclaimerView;
import com.disney.wdpro.opp.dine.R;
import com.disney.wdpro.opp.dine.mvvm.home.domain.location.FetchHomeLocationsUseCaseImpl;
import com.disney.wdpro.opp.dine.ui.util.ViewExtensionKt;
import com.google.common.base.y;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes14.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0005\b'\u0018\u00002\u0012\u0012\b\u0012\u00060\u0002R\u00020\u0000\u0012\u0004\u0012\u00020\u00030\u0001:\u0002\u0012\u0013B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H&¢\u0006\u0004\b\u0007\u0010\bJ\u001b\u0010\u000b\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\u000b\u0010\fJ#\u0010\u0010\u001a\u00020\u000f2\n\u0010\r\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u000e\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u0010\u0010\u0011¨\u0006\u0014"}, d2 = {"Lcom/disney/wdpro/opp/dine/review/adapter/visa_disclaimer/BaseVisaDisclaimerDA;", "Lcom/disney/wdpro/commons/adapter/c;", "Lcom/disney/wdpro/opp/dine/review/adapter/visa_disclaimer/BaseVisaDisclaimerDA$ViewHolder;", "Lcom/disney/wdpro/opp/dine/review/adapter/visa_disclaimer/BaseVisaDisclaimerDA$DisclaimerModel;", "<init>", "()V", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "getLayoutId", "()I", "Landroid/view/ViewGroup;", "parent", "onCreateViewHolder", "(Landroid/view/ViewGroup;)Lcom/disney/wdpro/opp/dine/review/adapter/visa_disclaimer/BaseVisaDisclaimerDA$ViewHolder;", "holder", "item", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "onBindViewHolder", "(Lcom/disney/wdpro/opp/dine/review/adapter/visa_disclaimer/BaseVisaDisclaimerDA$ViewHolder;Lcom/disney/wdpro/opp/dine/review/adapter/visa_disclaimer/BaseVisaDisclaimerDA$DisclaimerModel;)V", "ViewHolder", "DisclaimerModel", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public abstract class BaseVisaDisclaimerDA implements c<ViewHolder, DisclaimerModel> {
    public static final int $stable = 0;

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0015\b'\u0018\u00002\u00020\u0001:\u0001\u001cBC\u0012\b\b\u0003\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\t\u001a\u00020\b\u0012\b\b\u0002\u0010\n\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u000b\u001a\u00020\u0006¢\u0006\u0004\b\f\u0010\rR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\t\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u0017\u0010\n\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\n\u0010\u000e\u001a\u0004\b\u001a\u0010\u0010R\u0017\u0010\u000b\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u000b\u0010\u0014\u001a\u0004\b\u001b\u0010\u0016¨\u0006\u001d"}, d2 = {"Lcom/disney/wdpro/opp/dine/review/adapter/visa_disclaimer/BaseVisaDisclaimerDA$DisclaimerModel;", "Lcom/disney/wdpro/fnb/commons/adapter/b;", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "icon", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "message", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "withDivider", "Lcom/disney/wdpro/opp/dine/review/adapter/visa_disclaimer/BaseVisaDisclaimerDA$DisclaimerModel$IconSize;", "iconSize", "disclaimerTextSize", "withRevealingAnimation", "<init>", "(ILjava/lang/String;ZLcom/disney/wdpro/opp/dine/review/adapter/visa_disclaimer/BaseVisaDisclaimerDA$DisclaimerModel$IconSize;IZ)V", "I", "getIcon", "()I", "Ljava/lang/String;", "getMessage", "()Ljava/lang/String;", "Z", "getWithDivider", "()Z", "Lcom/disney/wdpro/opp/dine/review/adapter/visa_disclaimer/BaseVisaDisclaimerDA$DisclaimerModel$IconSize;", "getIconSize", "()Lcom/disney/wdpro/opp/dine/review/adapter/visa_disclaimer/BaseVisaDisclaimerDA$DisclaimerModel$IconSize;", "getDisclaimerTextSize", "getWithRevealingAnimation", "IconSize", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static abstract class DisclaimerModel extends b {
        public static final int $stable = b.$stable;
        private final int disclaimerTextSize;
        private final int icon;

        @NotNull
        private final IconSize iconSize;

        @NotNull
        private final String message;
        private final boolean withDivider;
        private final boolean withRevealingAnimation;

        @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0010\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0013"}, d2 = {"Lcom/disney/wdpro/opp/dine/review/adapter/visa_disclaimer/BaseVisaDisclaimerDA$DisclaimerModel$IconSize;", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "width", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "height", "<init>", "(II)V", "getWidth", "()I", "getHeight", "component1", "component2", "copy", "equals", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "other", "hashCode", "toString", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class IconSize {
            public static final int $stable = 0;
            private final int height;
            private final int width;

            /* JADX WARN: Illegal instructions before constructor call */
            public IconSize() {
                int i = 0;
                this(i, i, 3, null);
            }

            public static /* synthetic */ IconSize copy$default(IconSize iconSize, int i, int i2, int i3, Object obj) {
                if ((i3 & 1) != 0) {
                    i = iconSize.width;
                }
                if ((i3 & 2) != 0) {
                    i2 = iconSize.height;
                }
                return iconSize.copy(i, i2);
            }

            /* JADX INFO: renamed from: component1, reason: from getter */
            public final int getWidth() {
                return this.width;
            }

            /* JADX INFO: renamed from: component2, reason: from getter */
            public final int getHeight() {
                return this.height;
            }

            @NotNull
            public final IconSize copy(int width, int height) {
                return new IconSize(width, height);
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof IconSize)) {
                    return false;
                }
                IconSize iconSize = (IconSize) other;
                return this.width == iconSize.width && this.height == iconSize.height;
            }

            public final int getHeight() {
                return this.height;
            }

            public final int getWidth() {
                return this.width;
            }

            public int hashCode() {
                return (Integer.hashCode(this.width) * 31) + Integer.hashCode(this.height);
            }

            @NotNull
            public String toString() {
                return "IconSize(width=" + this.width + ", height=" + this.height + ")";
            }

            public IconSize(int i, int i2) {
                this.width = i;
                this.height = i2;
            }

            public /* synthetic */ IconSize(int i, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
                this((i3 & 1) != 0 ? -1 : i, (i3 & 2) != 0 ? -1 : i2);
            }
        }

        public DisclaimerModel() {
            this(0, null, false, null, 0, false, 63, null);
        }

        public final int getDisclaimerTextSize() {
            return this.disclaimerTextSize;
        }

        public final int getIcon() {
            return this.icon;
        }

        @NotNull
        public final IconSize getIconSize() {
            return this.iconSize;
        }

        @NotNull
        public final String getMessage() {
            return this.message;
        }

        public abstract /* synthetic */ int getViewType();

        public final boolean getWithDivider() {
            return this.withDivider;
        }

        public final boolean getWithRevealingAnimation() {
            return this.withRevealingAnimation;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public DisclaimerModel(int i, @NotNull String str, boolean z, @NotNull IconSize iconSize, int i2, boolean z2) {
            super(false, 1, (DefaultConstructorMarker) null);
            Intrinsics.checkNotNullParameter(str, "message");
            Intrinsics.checkNotNullParameter(iconSize, "iconSize");
            this.icon = i;
            this.message = str;
            this.withDivider = z;
            this.iconSize = iconSize;
            this.disclaimerTextSize = i2;
            this.withRevealingAnimation = z2;
        }

        /* JADX WARN: Illegal instructions before constructor call */
        public /* synthetic */ DisclaimerModel(int i, String str, boolean z, IconSize iconSize, int i2, boolean z2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
            int i4 = 0;
            this((i3 & 1) != 0 ? -1 : i, (i3 & 2) != 0 ? FetchHomeLocationsUseCaseImpl.EMPTY_STRING : str, (i3 & 4) != 0 ? false : z, (i3 & 8) != 0 ? new IconSize(i4, i4, 3, null) : iconSize, (i3 & 16) != 0 ? -1 : i2, (i3 & 32) != 0 ? false : z2);
        }
    }

    @Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0011\u001a\u00020\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R\u0016\u0010\u0014\u001a\u0004\u0018\u00010\u00138\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R\u0016\u0010\u0016\u001a\u0004\u0018\u00010\u00138\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0015¨\u0006\u0017"}, d2 = {"Lcom/disney/wdpro/opp/dine/review/adapter/visa_disclaimer/BaseVisaDisclaimerDA$ViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$g0;", "Landroid/view/View;", "itemView", "<init>", "(Lcom/disney/wdpro/opp/dine/review/adapter/visa_disclaimer/BaseVisaDisclaimerDA;Landroid/view/View;)V", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "value", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "validIntValue", "(I)Z", "Lcom/disney/wdpro/opp/dine/review/adapter/visa_disclaimer/BaseVisaDisclaimerDA$DisclaimerModel;", "model", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "bind", "(Lcom/disney/wdpro/opp/dine/review/adapter/visa_disclaimer/BaseVisaDisclaimerDA$DisclaimerModel;)V", "Lcom/disney/wdpro/fnb/commons/views/DisneyVisaDiscountDisclaimerView;", "disclaimer", "Lcom/disney/wdpro/fnb/commons/views/DisneyVisaDiscountDisclaimerView;", "Landroid/view/ViewGroup;", "container", "Landroid/view/ViewGroup;", "disclaimerContainer", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public final class ViewHolder extends RecyclerView.g0 {

        @Nullable
        private final ViewGroup container;

        @NotNull
        private final DisneyVisaDiscountDisclaimerView disclaimer;

        @Nullable
        private final ViewGroup disclaimerContainer;
        final /* synthetic */ BaseVisaDisclaimerDA this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ViewHolder(@NotNull BaseVisaDisclaimerDA baseVisaDisclaimerDA, View view) {
            super(view);
            Intrinsics.checkNotNullParameter(view, "itemView");
            this.this$0 = baseVisaDisclaimerDA;
            DisneyVisaDiscountDisclaimerView disneyVisaDiscountDisclaimerViewFindViewById = view.findViewById(R.id.opp_review_disclaimer_view);
            Intrinsics.checkNotNullExpressionValue(disneyVisaDiscountDisclaimerViewFindViewById, "findViewById(...)");
            this.disclaimer = disneyVisaDiscountDisclaimerViewFindViewById;
            this.container = (ViewGroup) view.findViewById(R.id.opp_review_banner_container);
            this.disclaimerContainer = (ViewGroup) view.findViewById(R.id.banner_layout_container);
        }

        private final boolean validIntValue(int value) {
            return value > 0;
        }

        public final void bind(@NotNull DisclaimerModel model) {
            Intrinsics.checkNotNullParameter(model, "model");
            DisneyVisaDiscountDisclaimerView disneyVisaDiscountDisclaimerView = this.disclaimer;
            if (!y.b(model.getMessage())) {
                disneyVisaDiscountDisclaimerView.setTextDisclaimer(model.getMessage());
            }
            if (validIntValue(model.getIcon())) {
                disneyVisaDiscountDisclaimerView.setIconDisclaimer(Integer.valueOf(model.getIcon()));
            }
            if (validIntValue(model.getIconSize().getWidth())) {
                disneyVisaDiscountDisclaimerView.setRequiredIconWidth(model.getIconSize().getWidth());
            }
            if (validIntValue(model.getIconSize().getHeight())) {
                disneyVisaDiscountDisclaimerView.setRequiredIconHeight(model.getIconSize().getHeight());
            }
            if (validIntValue(model.getDisclaimerTextSize())) {
                disneyVisaDiscountDisclaimerView.setRequiredTextSize(model.getDisclaimerTextSize());
            }
        }
    }

    public abstract int getLayoutId();

    public /* bridge */ /* synthetic */ void onBindViewHolder(RecyclerView.g0 g0Var, g gVar, List list) {
        super.onBindViewHolder(g0Var, gVar, list);
    }

    @NotNull
    public ViewHolder onCreateViewHolder(@NotNull ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        return new ViewHolder(this, ViewExtensionKt.inflate$default(parent, getLayoutId(), false, 2, (Object) null));
    }

    public void onBindViewHolder(@NotNull ViewHolder holder, @NotNull DisclaimerModel item) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(item, "item");
        holder.bind(item);
    }
}
