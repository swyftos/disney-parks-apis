package com.disney.wdpro.commercecheckout.ui.fragments.modules.photopass;

import android.view.View;
import android.widget.TextView;
import com.disney.wdpro.commerce_hybrid_ui.dine.activities.DineHybridActivity;
import com.disney.wdpro.commercecheckout.CheckoutCouchbaseConstants;
import com.disney.wdpro.commercecheckout.R;
import com.disney.wdpro.support.extensions.a;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes35.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0007\bf\u0018\u00002\u00020\u0001J\n\u0010\u0002\u001a\u0004\u0018\u00010\u0003H&J\n\u0010\u0004\u001a\u0004\u0018\u00010\u0005H&J4\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\t2\u0006\u0010\n\u001a\u00020\t2\b\u0010\u000b\u001a\u0004\u0018\u00010\t2\u0006\u0010\f\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\tH\u0016J\u0010\u0010\u000e\u001a\u00020\u00072\u0006\u0010\u000f\u001a\u00020\tH\u0016J\u0010\u0010\u0010\u001a\u00020\u00072\u0006\u0010\u0011\u001a\u00020\u0012H\u0016J\u0018\u0010\u0013\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u0014\u001a\u00020\u0003H\u0016J\u001a\u0010\u0015\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\t2\u0006\u0010\u0014\u001a\u00020\u0003H\u0016J\u0018\u0010\u0016\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\t2\u0006\u0010\u0014\u001a\u00020\u0003H\u0016J\u0018\u0010\u0017\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\t2\u0006\u0010\u0014\u001a\u00020\u0003H\u0016J\u001a\u0010\u0018\u001a\u00020\u00072\b\u0010\u000b\u001a\u0004\u0018\u00010\t2\u0006\u0010\u0014\u001a\u00020\u0003H\u0016¨\u0006\u0019À\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/commercecheckout/ui/fragments/modules/photopass/PhotoPassSummaryModuleView;", "", "getContainerView", "Landroid/view/View;", "getDateView", "Landroid/widget/TextView;", "setSummaryInformation", "", "tagline", "", CheckoutCouchbaseConstants.TITLE, CheckoutCouchbaseConstants.DESCRIPTION, "totalLabel", "totalPrice", "setDate", DineHybridActivity.BUNDLE_DATE, "makeDateViewVisible", "show", "", "setTitle", "view", "setTagline", "setTotalLabel", "setTotalPrice", "setDescription", "commerce-checkout-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface PhotoPassSummaryModuleView {

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class DefaultImpls {
        @Deprecated
        public static void makeDateViewVisible(@NotNull PhotoPassSummaryModuleView photoPassSummaryModuleView, boolean z) {
            PhotoPassSummaryModuleView.super.makeDateViewVisible(z);
        }

        @Deprecated
        public static void setDate(@NotNull PhotoPassSummaryModuleView photoPassSummaryModuleView, @NotNull String str) {
            Intrinsics.checkNotNullParameter(str, DineHybridActivity.BUNDLE_DATE);
            PhotoPassSummaryModuleView.super.setDate(str);
        }

        @Deprecated
        public static void setDescription(@NotNull PhotoPassSummaryModuleView photoPassSummaryModuleView, @Nullable String str, @NotNull View view) {
            Intrinsics.checkNotNullParameter(view, "view");
            PhotoPassSummaryModuleView.super.setDescription(str, view);
        }

        @Deprecated
        public static void setSummaryInformation(@NotNull PhotoPassSummaryModuleView photoPassSummaryModuleView, @Nullable String str, @NotNull String str2, @Nullable String str3, @NotNull String str4, @NotNull String str5) {
            Intrinsics.checkNotNullParameter(str2, CheckoutCouchbaseConstants.TITLE);
            Intrinsics.checkNotNullParameter(str4, "totalLabel");
            Intrinsics.checkNotNullParameter(str5, "totalPrice");
            PhotoPassSummaryModuleView.super.setSummaryInformation(str, str2, str3, str4, str5);
        }

        @Deprecated
        public static void setTagline(@NotNull PhotoPassSummaryModuleView photoPassSummaryModuleView, @Nullable String str, @NotNull View view) {
            Intrinsics.checkNotNullParameter(view, "view");
            PhotoPassSummaryModuleView.super.setTagline(str, view);
        }

        @Deprecated
        public static void setTitle(@NotNull PhotoPassSummaryModuleView photoPassSummaryModuleView, @NotNull String str, @NotNull View view) {
            Intrinsics.checkNotNullParameter(str, CheckoutCouchbaseConstants.TITLE);
            Intrinsics.checkNotNullParameter(view, "view");
            PhotoPassSummaryModuleView.super.setTitle(str, view);
        }

        @Deprecated
        public static void setTotalLabel(@NotNull PhotoPassSummaryModuleView photoPassSummaryModuleView, @NotNull String str, @NotNull View view) {
            Intrinsics.checkNotNullParameter(str, "totalLabel");
            Intrinsics.checkNotNullParameter(view, "view");
            PhotoPassSummaryModuleView.super.setTotalLabel(str, view);
        }

        @Deprecated
        public static void setTotalPrice(@NotNull PhotoPassSummaryModuleView photoPassSummaryModuleView, @NotNull String str, @NotNull View view) {
            Intrinsics.checkNotNullParameter(str, "totalPrice");
            Intrinsics.checkNotNullParameter(view, "view");
            PhotoPassSummaryModuleView.super.setTotalPrice(str, view);
        }
    }

    @Nullable
    View getContainerView();

    @Nullable
    TextView getDateView();

    default void makeDateViewVisible(boolean show) {
        TextView dateView = getDateView();
        if (dateView != null) {
            dateView.setVisibility(show ? 0 : 8);
        }
    }

    default void setDate(@NotNull String date) {
        Intrinsics.checkNotNullParameter(date, DineHybridActivity.BUNDLE_DATE);
        TextView dateView = getDateView();
        if (dateView != null) {
            dateView.setText(date);
        }
    }

    default void setDescription(@Nullable String description, @NotNull View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        TextView textView = (TextView) view.findViewById(R.id.summary_description);
        if (textView != null) {
            a.g(textView, description, 0, 2, (Object) null);
        }
    }

    default void setSummaryInformation(@Nullable String tagline, @NotNull String title, @Nullable String description, @NotNull String totalLabel, @NotNull String totalPrice) {
        Intrinsics.checkNotNullParameter(title, CheckoutCouchbaseConstants.TITLE);
        Intrinsics.checkNotNullParameter(totalLabel, "totalLabel");
        Intrinsics.checkNotNullParameter(totalPrice, "totalPrice");
        View containerView = getContainerView();
        if (containerView != null) {
            setTagline(tagline, containerView);
            setTitle(title, containerView);
            setDescription(description, containerView);
            setTotalLabel(totalLabel, containerView);
            setTotalPrice(totalPrice, containerView);
        }
    }

    default void setTagline(@Nullable String tagline, @NotNull View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        TextView textView = (TextView) view.findViewById(R.id.tagline);
        if (textView != null) {
            a.g(textView, tagline, 0, 2, (Object) null);
        }
    }

    default void setTitle(@NotNull String title, @NotNull View view) {
        Intrinsics.checkNotNullParameter(title, CheckoutCouchbaseConstants.TITLE);
        Intrinsics.checkNotNullParameter(view, "view");
        TextView textView = (TextView) view.findViewById(R.id.summary_title);
        if (textView != null) {
            textView.setText(title);
        }
    }

    default void setTotalLabel(@NotNull String totalLabel, @NotNull View view) {
        Intrinsics.checkNotNullParameter(totalLabel, "totalLabel");
        Intrinsics.checkNotNullParameter(view, "view");
        TextView textView = (TextView) view.findViewById(R.id.ticket_price_title);
        if (textView != null) {
            a.g(textView, totalLabel, 0, 2, (Object) null);
        }
    }

    default void setTotalPrice(@NotNull String totalPrice, @NotNull View view) {
        Intrinsics.checkNotNullParameter(totalPrice, "totalPrice");
        Intrinsics.checkNotNullParameter(view, "view");
        TextView textView = (TextView) view.findViewById(R.id.ticket_total);
        if (textView != null) {
            textView.setText(totalPrice);
        }
    }
}
