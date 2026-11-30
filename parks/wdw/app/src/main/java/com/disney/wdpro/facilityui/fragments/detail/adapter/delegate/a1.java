package com.disney.wdpro.facilityui.fragments.detail.adapter.delegate;

import android.content.Context;
import android.graphics.Typeface;
import android.text.Spannable;
import android.text.SpannableString;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.aligator.DeepLinkNavigationEntry;
import com.disney.wdpro.aligator.NavigationEntry;
import com.disney.wdpro.commons.config.LiveConfigurations;
import com.disney.wdpro.eservices_ui.olci.utils.OlciAnalyticsUtils;
import com.disney.wdpro.facility.model.FacilityFacet;
import com.disney.wdpro.facility.model.FinderConfigurationModel;
import com.disney.wdpro.facility.model.ResortConfigurationModel;
import com.disney.wdpro.facilityui.g2;
import com.disney.wdpro.facilityui.j2;
import com.disney.wdpro.facilityui.p2;
import com.disney.wdpro.support.font.DisneyTypefaceSpan;
import com.looksery.sdk.listener.AnalyticsListener;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Set;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import xo.FacilityCtaData;
import yo.TipBoardDataItem;
import yo.TipBoardItem;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0088\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000f\u0018\u0000 E2\u0012\u0012\b\u0012\u00060\u0002R\u00020\u0000\u0012\u0004\u0012\u00020\u00030\u0001:\u0002FGB)\b\u0007\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ\u001d\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\u00102\u0006\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0012\u0010\u0013JA\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u0015\u001a\u00020\u00142\b\u0010\u0017\u001a\u0004\u0018\u00010\u00162\u0006\u0010\u0018\u001a\u00020\u00162\u0006\u0010\u0019\u001a\u00020\u00032\u000e\b\u0002\u0010\u001b\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u001aH\u0002¢\u0006\u0004\b\u001d\u0010\u001eJc\u0010+\u001a\u00020\u001c2\u0006\u0010 \u001a\u00020\u001f2\u0006\u0010!\u001a\u00020\u00162\b\u0010\"\u001a\u0004\u0018\u00010\u00162\u0006\u0010#\u001a\u00020\u00162\n\b\u0002\u0010$\u001a\u0004\u0018\u00010\u00162\n\b\u0002\u0010%\u001a\u0004\u0018\u00010\u00162\u0006\u0010'\u001a\u00020&2\u0006\u0010(\u001a\u00020&2\b\b\u0002\u0010*\u001a\u00020)H\u0002¢\u0006\u0004\b+\u0010,J\u001f\u00100\u001a\u00020/2\u0006\u0010-\u001a\u00020\u00162\u0006\u0010.\u001a\u00020\u0016H\u0002¢\u0006\u0004\b0\u00101J\u001f\u00105\u001a\u00020\u001c2\u0006\u00102\u001a\u00020\u00162\u0006\u00104\u001a\u000203H\u0002¢\u0006\u0004\b5\u00106J\u0019\u00107\u001a\u00020)2\b\u0010\"\u001a\u0004\u0018\u00010\u0016H\u0002¢\u0006\u0004\b7\u00108J\u001b\u0010;\u001a\u00060\u0002R\u00020\u00002\u0006\u0010:\u001a\u000209H\u0016¢\u0006\u0004\b;\u0010<J#\u0010?\u001a\u00020\u001c2\n\u0010=\u001a\u00060\u0002R\u00020\u00002\u0006\u0010>\u001a\u00020\u0003H\u0016¢\u0006\u0004\b?\u0010@R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010AR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010BR\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010CR\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010D¨\u0006H"}, d2 = {"Lcom/disney/wdpro/facilityui/fragments/detail/adapter/delegate/a1;", "Lcom/disney/wdpro/commons/adapter/c;", "Lcom/disney/wdpro/facilityui/fragments/detail/adapter/delegate/a1$b;", "Lyo/k0;", "Landroid/content/Context;", "context", "Lcom/disney/wdpro/commons/config/LiveConfigurations;", "liveConfigurations", "Lcom/disney/wdpro/analytics/k;", "analyticsHelper", "Lcom/disney/wdpro/facilityui/fragments/y0;", "facilityConfig", "<init>", "(Landroid/content/Context;Lcom/disney/wdpro/commons/config/LiveConfigurations;Lcom/disney/wdpro/analytics/k;Lcom/disney/wdpro/facilityui/fragments/y0;)V", "Lcom/disney/wdpro/facilityui/fragments/detail/q;", "finderDetailViewModel", "", "Lyo/j0;", "h", "(Lcom/disney/wdpro/facilityui/fragments/detail/q;)Ljava/util/List;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "view", "", FacilityFacet.VirtualFacets.PLAY_APP_DEEP_LINK_FACET_GROUP, "ctaActionName", "recyclerViewType", "Lcom/disney/wdpro/aligator/NavigationEntry;", "navigationEntry", "", "m", "(Landroidx/constraintlayout/widget/ConstraintLayout;Ljava/lang/String;Ljava/lang/String;Lyo/k0;Lcom/disney/wdpro/aligator/NavigationEntry;)V", "Landroid/view/View;", "containerView", "iconOrWaitTimeNumber", "minutesWaitText", ResortConfigurationModel.MB_DESC_KEY, "subtitle", "diningMiddle", "", "position", AnalyticsListener.ANALYTICS_COUNT_KEY, "", "isButton", "o", "(Landroid/view/View;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;IIZ)V", "boldText", "regularText", "Landroid/text/Spannable;", "g", "(Ljava/lang/String;Ljava/lang/String;)Landroid/text/Spannable;", "actionName", "Lgp/x;", "finderItem", "p", "(Ljava/lang/String;Lgp/x;)V", "j", "(Ljava/lang/String;)Z", "Landroid/view/ViewGroup;", "parent", "l", "(Landroid/view/ViewGroup;)Lcom/disney/wdpro/facilityui/fragments/detail/adapter/delegate/a1$b;", "holder", "item", "k", "(Lcom/disney/wdpro/facilityui/fragments/detail/adapter/delegate/a1$b;Lyo/k0;)V", "Landroid/content/Context;", "Lcom/disney/wdpro/commons/config/LiveConfigurations;", "Lcom/disney/wdpro/analytics/k;", "Lcom/disney/wdpro/facilityui/fragments/y0;", "Companion", "a", "b", "facility-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nFacilityTipBoardDelegateAdapter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FacilityTipBoardDelegateAdapter.kt\ncom/disney/wdpro/facilityui/fragments/detail/adapter/delegate/FacilityTipBoardDelegateAdapter\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,428:1\n1924#2,3:429\n1#3:432\n*S KotlinDebug\n*F\n+ 1 FacilityTipBoardDelegateAdapter.kt\ncom/disney/wdpro/facilityui/fragments/detail/adapter/delegate/FacilityTipBoardDelegateAdapter\n*L\n66#1:429,3\n*E\n"})
public final class a1 implements com.disney.wdpro.commons.adapter.c<b, TipBoardItem> {

    @NotNull
    public static final String ANALYTICS_VIEW_TYPE_VALUE = "Detail";
    public static final int HEXADECIMAL_RADIX = 16;

    @NotNull
    public static final String QUERY_PARAM_FOR_FACILITY_ID = "{facility_id}";
    public static final float TEXT_SIZE_FOR_PEPTASIA = 36.0f;
    public static final float TEXT_SIZE_FOR_TITLE = 16.0f;

    @NotNull
    private final com.disney.wdpro.analytics.k analyticsHelper;

    @NotNull
    private final Context context;

    @NotNull
    private final com.disney.wdpro.facilityui.fragments.y0 facilityConfig;

    @NotNull
    private final LiveConfigurations liveConfigurations;

    @Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\t\b\u0086\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J/\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J7\u0010\u0012\u001a\u00020\u000e2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u0011\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\u0012\u0010\u0013J?\u0010\u0015\u001a\u00020\u000e2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u0011\u001a\u00020\b2\u0006\u0010\u0014\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u001f\u0010\u0019\u001a\u00020\u000e2\u0006\u0010\u0017\u001a\u00020\u00062\u0006\u0010\u0018\u001a\u00020\bH\u0002¢\u0006\u0004\b\u0019\u0010\u001aJA\u0010\"\u001a\u00020\u000e2\u0006\u0010\u0017\u001a\u00020\u00062\u0006\u0010\u0018\u001a\u00020\b2\u0006\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u001f\u001a\u00020\u001b2\b\u0010!\u001a\u0004\u0018\u00010 H\u0002¢\u0006\u0004\b\"\u0010#J\u001d\u0010&\u001a\u00020\u000e2\f\u0010%\u001a\b\u0012\u0004\u0012\u00020\b0$H\u0002¢\u0006\u0004\b&\u0010'J\u000f\u0010(\u001a\u00020\u000eH\u0002¢\u0006\u0004\b(\u0010)J+\u0010*\u001a\u00020\u000e2\f\u0010%\u001a\b\u0012\u0004\u0012\u00020\b0$2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b*\u0010+R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010,¨\u0006-"}, d2 = {"Lcom/disney/wdpro/facilityui/fragments/detail/adapter/delegate/a1$b;", "Landroidx/recyclerview/widget/RecyclerView$g0;", "Lro/a;", "itemBinding", "<init>", "(Lcom/disney/wdpro/facilityui/fragments/detail/adapter/delegate/a1;Lro/a;)V", "Lyo/k0;", "item", "Lyo/j0;", "firstItem", "Lcom/disney/wdpro/facilityui/fragments/detail/q;", "viewModel", "", "hideAllCTAs", "", "d", "(Lyo/k0;Lyo/j0;Lcom/disney/wdpro/facilityui/fragments/detail/q;Z)V", "secondItem", "c", "(Lyo/k0;Lyo/j0;Lyo/j0;Lcom/disney/wdpro/facilityui/fragments/detail/q;Z)V", "thirdItem", "e", "(Lyo/k0;Lyo/j0;Lyo/j0;Lyo/j0;Lcom/disney/wdpro/facilityui/fragments/detail/q;Z)V", "tipBoardItem", "tipBoardDataItem", "h", "(Lyo/k0;Lyo/j0;)V", "Landroid/widget/TextView;", "titleOrIconTextView", "Landroidx/constraintlayout/widget/ConstraintLayout;", "itemConstraintLayout", "descriptionTextView", "Landroid/widget/LinearLayout;", "descriptionLinearLayout", "i", "(Lyo/k0;Lyo/j0;Landroid/widget/TextView;Landroidx/constraintlayout/widget/ConstraintLayout;Landroid/widget/TextView;Landroid/widget/LinearLayout;)V", "", "tipBoardItems", "j", "(Ljava/util/List;)V", "g", "()V", "f", "(Ljava/util/List;ZLyo/k0;)V", "Lro/a;", "facility-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public final class b extends RecyclerView.g0 {

        @NotNull
        private final ro.a itemBinding;
        final /* synthetic */ a1 this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(@NotNull a1 a1Var, ro.a aVar) {
            super(aVar.getRoot());
            Intrinsics.checkNotNullParameter(aVar, "itemBinding");
            this.this$0 = a1Var;
            this.itemBinding = aVar;
        }

        private final void c(TipBoardItem item, TipBoardDataItem firstItem, TipBoardDataItem secondItem, com.disney.wdpro.facilityui.fragments.detail.q viewModel, boolean hideAllCTAs) {
            if (hideAllCTAs) {
                g();
                return;
            }
            this.itemBinding.parentConstraintLayout.setVisibility(0);
            this.itemBinding.itemsConstraintLayout.setVisibility(0);
            this.itemBinding.leftItemConstrainLayout.setVisibility(viewModel.p().contains(firstItem.getIdentifier()) ? 8 : 0);
            this.itemBinding.rightItemConstrainLayout.setVisibility(viewModel.p().contains(secondItem.getIdentifier()) ? 8 : 0);
            if (!viewModel.p().contains(firstItem.getIdentifier())) {
                a1 a1Var = this.this$0;
                ConstraintLayout constraintLayout = this.itemBinding.leftItemConstrainLayout;
                Intrinsics.checkNotNullExpressionValue(constraintLayout, "leftItemConstrainLayout");
                String iconOrWaitTimeNumber = firstItem.getIconOrWaitTimeNumber();
                String minutesWaitText = firstItem.getMinutesWaitText();
                String description = firstItem.getDescription();
                String subtitle = firstItem.getSubtitle();
                String diningMiddleDescription = firstItem.getDiningMiddleDescription();
                String deeplink = firstItem.getDeeplink();
                a1Var.o(constraintLayout, iconOrWaitTimeNumber, minutesWaitText, description, subtitle, diningMiddleDescription, 1, 2, !(deeplink == null || deeplink.length() == 0));
                h(item, firstItem);
            }
            if (viewModel.p().contains(secondItem.getIdentifier())) {
                return;
            }
            a1 a1Var2 = this.this$0;
            ConstraintLayout constraintLayout2 = this.itemBinding.rightItemConstrainLayout;
            Intrinsics.checkNotNullExpressionValue(constraintLayout2, "rightItemConstrainLayout");
            String iconOrWaitTimeNumber2 = secondItem.getIconOrWaitTimeNumber();
            String minutesWaitText2 = secondItem.getMinutesWaitText();
            String description2 = secondItem.getDescription();
            String subtitle2 = secondItem.getSubtitle();
            String diningMiddleDescription2 = secondItem.getDiningMiddleDescription();
            String deeplink2 = secondItem.getDeeplink();
            a1Var2.o(constraintLayout2, iconOrWaitTimeNumber2, minutesWaitText2, description2, subtitle2, diningMiddleDescription2, 2, 2, !(deeplink2 == null || deeplink2.length() == 0));
            TextView textView = this.itemBinding.rightTitleOrIconTextView;
            Intrinsics.checkNotNullExpressionValue(textView, "rightTitleOrIconTextView");
            ConstraintLayout constraintLayout3 = this.itemBinding.rightItemConstrainLayout;
            Intrinsics.checkNotNullExpressionValue(constraintLayout3, "rightItemConstrainLayout");
            TextView textView2 = this.itemBinding.rightDescriptionTextView;
            Intrinsics.checkNotNullExpressionValue(textView2, "rightDescriptionTextView");
            i(item, secondItem, textView, constraintLayout3, textView2, null);
        }

        private final void d(TipBoardItem item, TipBoardDataItem firstItem, com.disney.wdpro.facilityui.fragments.detail.q viewModel, boolean hideAllCTAs) {
            if (hideAllCTAs || viewModel.p().contains(firstItem.getIdentifier())) {
                g();
                return;
            }
            this.itemBinding.parentConstraintLayout.setVisibility(0);
            this.itemBinding.itemsConstraintLayout.setVisibility(0);
            this.itemBinding.leftItemConstrainLayout.setVisibility(viewModel.p().contains(firstItem.getIdentifier()) ? 8 : 0);
            a1 a1Var = this.this$0;
            ConstraintLayout constraintLayout = this.itemBinding.leftItemConstrainLayout;
            Intrinsics.checkNotNullExpressionValue(constraintLayout, "leftItemConstrainLayout");
            String iconOrWaitTimeNumber = firstItem.getIconOrWaitTimeNumber();
            String minutesWaitText = firstItem.getMinutesWaitText();
            String description = firstItem.getDescription();
            String subtitle = firstItem.getSubtitle();
            String diningMiddleDescription = firstItem.getDiningMiddleDescription();
            String deeplink = firstItem.getDeeplink();
            a1Var.o(constraintLayout, iconOrWaitTimeNumber, minutesWaitText, description, subtitle, diningMiddleDescription, 1, 1, !(deeplink == null || deeplink.length() == 0));
            h(item, firstItem);
        }

        private final void e(TipBoardItem item, TipBoardDataItem firstItem, TipBoardDataItem secondItem, TipBoardDataItem thirdItem, com.disney.wdpro.facilityui.fragments.detail.q viewModel, boolean hideAllCTAs) {
            if (hideAllCTAs || (viewModel.p().contains(firstItem.getIdentifier()) && viewModel.p().contains(secondItem.getIdentifier()) && viewModel.p().contains(thirdItem.getIdentifier()))) {
                g();
                return;
            }
            this.itemBinding.parentConstraintLayout.setVisibility(0);
            this.itemBinding.itemsConstraintLayout.setVisibility(0);
            this.itemBinding.leftItemConstrainLayout.setVisibility(viewModel.p().contains(firstItem.getIdentifier()) ? 8 : 0);
            this.itemBinding.middleItemConstrainLayout.setVisibility(viewModel.p().contains(secondItem.getIdentifier()) ? 8 : 0);
            this.itemBinding.rightItemConstrainLayout.setVisibility(viewModel.p().contains(thirdItem.getIdentifier()) ? 8 : 0);
            if (!viewModel.p().contains(firstItem.getIdentifier())) {
                a1 a1Var = this.this$0;
                ConstraintLayout constraintLayout = this.itemBinding.leftItemConstrainLayout;
                Intrinsics.checkNotNullExpressionValue(constraintLayout, "leftItemConstrainLayout");
                String iconOrWaitTimeNumber = firstItem.getIconOrWaitTimeNumber();
                String minutesWaitText = firstItem.getMinutesWaitText();
                String description = firstItem.getDescription();
                String subtitle = firstItem.getSubtitle();
                String diningMiddleDescription = firstItem.getDiningMiddleDescription();
                String deeplink = firstItem.getDeeplink();
                a1Var.o(constraintLayout, iconOrWaitTimeNumber, minutesWaitText, description, subtitle, diningMiddleDescription, 1, 3, !(deeplink == null || deeplink.length() == 0));
                h(item, firstItem);
            }
            if (!viewModel.p().contains(secondItem.getIdentifier())) {
                a1 a1Var2 = this.this$0;
                ConstraintLayout constraintLayout2 = this.itemBinding.middleItemConstrainLayout;
                Intrinsics.checkNotNullExpressionValue(constraintLayout2, "middleItemConstrainLayout");
                String iconOrWaitTimeNumber2 = secondItem.getIconOrWaitTimeNumber();
                String minutesWaitText2 = secondItem.getMinutesWaitText();
                String description2 = secondItem.getDescription();
                String subtitle2 = secondItem.getSubtitle();
                String diningMiddleDescription2 = secondItem.getDiningMiddleDescription();
                String deeplink2 = secondItem.getDeeplink();
                a1Var2.o(constraintLayout2, iconOrWaitTimeNumber2, minutesWaitText2, description2, subtitle2, diningMiddleDescription2, 2, 3, !(deeplink2 == null || deeplink2.length() == 0));
                TextView textView = this.itemBinding.middleTitleOrIconTextView;
                Intrinsics.checkNotNullExpressionValue(textView, "middleTitleOrIconTextView");
                ConstraintLayout constraintLayout3 = this.itemBinding.middleItemConstrainLayout;
                Intrinsics.checkNotNullExpressionValue(constraintLayout3, "middleItemConstrainLayout");
                TextView textView2 = this.itemBinding.middleDescriptionTextView;
                Intrinsics.checkNotNullExpressionValue(textView2, "middleDescriptionTextView");
                i(item, secondItem, textView, constraintLayout3, textView2, this.itemBinding.middleDescriptionLinearLayout);
            }
            if (viewModel.p().contains(thirdItem.getIdentifier())) {
                return;
            }
            a1 a1Var3 = this.this$0;
            ConstraintLayout constraintLayout4 = this.itemBinding.rightItemConstrainLayout;
            Intrinsics.checkNotNullExpressionValue(constraintLayout4, "rightItemConstrainLayout");
            String iconOrWaitTimeNumber3 = thirdItem.getIconOrWaitTimeNumber();
            String minutesWaitText3 = thirdItem.getMinutesWaitText();
            String description3 = thirdItem.getDescription();
            String subtitle3 = thirdItem.getSubtitle();
            String diningMiddleDescription3 = thirdItem.getDiningMiddleDescription();
            String deeplink3 = thirdItem.getDeeplink();
            a1Var3.o(constraintLayout4, iconOrWaitTimeNumber3, minutesWaitText3, description3, subtitle3, diningMiddleDescription3, 3, 3, !(deeplink3 == null || deeplink3.length() == 0));
            TextView textView3 = this.itemBinding.rightTitleOrIconTextView;
            Intrinsics.checkNotNullExpressionValue(textView3, "rightTitleOrIconTextView");
            ConstraintLayout constraintLayout5 = this.itemBinding.rightItemConstrainLayout;
            Intrinsics.checkNotNullExpressionValue(constraintLayout5, "rightItemConstrainLayout");
            TextView textView4 = this.itemBinding.rightDescriptionTextView;
            Intrinsics.checkNotNullExpressionValue(textView4, "rightDescriptionTextView");
            i(item, thirdItem, textView3, constraintLayout5, textView4, null);
        }

        private final void g() {
            this.itemBinding.parentConstraintLayout.setVisibility(8);
            this.itemBinding.itemsConstraintLayout.setVisibility(8);
            this.itemBinding.leftItemConstrainLayout.setVisibility(8);
            this.itemBinding.leftTitleOrIconTextView.setVisibility(8);
            this.itemBinding.leftDescriptionLinearLayout.setVisibility(8);
            this.itemBinding.leftDescriptionMiddleDining.setVisibility(8);
            this.itemBinding.leftSubtitleTextView.setVisibility(8);
            this.itemBinding.leftDescriptionTextView.setVisibility(8);
            this.itemBinding.middleItemConstrainLayout.setVisibility(8);
            this.itemBinding.middleTitleOrIconTextView.setVisibility(8);
            this.itemBinding.middleDescriptionLinearLayout.setVisibility(8);
            this.itemBinding.middleDescriptionMiddleDining.setVisibility(8);
            this.itemBinding.middleSubtitleTextView.setVisibility(8);
            this.itemBinding.middleDescriptionTextView.setVisibility(8);
            this.itemBinding.rightItemConstrainLayout.setVisibility(8);
            this.itemBinding.rightTitleOrIconTextView.setVisibility(8);
            this.itemBinding.rightDescriptionTextView.setVisibility(8);
            this.itemBinding.separatorsConstraintLayout.setVisibility(8);
            this.itemBinding.leftSeparatorView.setVisibility(8);
            this.itemBinding.rightSeparatorView.setVisibility(8);
        }

        private final void h(TipBoardItem tipBoardItem, TipBoardDataItem tipBoardDataItem) {
            this.itemBinding.leftDescriptionLinearLayout.setVisibility(0);
            Boolean isSubtitleBold = tipBoardDataItem.getIsSubtitleBold();
            if (isSubtitleBold != null) {
                boolean zBooleanValue = isSubtitleBold.booleanValue();
                TextView textView = this.itemBinding.leftSubtitleTextView;
                textView.setTypeface(textView.getTypeface(), zBooleanValue ? 1 : 0);
            }
            String subtitle = tipBoardDataItem.getSubtitle();
            if (subtitle != null && subtitle.length() != 0) {
                this.itemBinding.leftSubtitleTextView.setVisibility(0);
                this.itemBinding.leftSubtitleTextView.setText(tipBoardDataItem.getSubtitle());
            }
            Boolean isTextBold = tipBoardDataItem.getIsTextBold();
            if (isTextBold != null) {
                boolean zBooleanValue2 = isTextBold.booleanValue();
                TextView textView2 = this.itemBinding.leftDescriptionTextView;
                textView2.setTypeface(textView2.getTypeface(), zBooleanValue2 ? 1 : 0);
            }
            String diningMiddleDescription = tipBoardDataItem.getDiningMiddleDescription();
            if (diningMiddleDescription != null && diningMiddleDescription.length() != 0) {
                this.itemBinding.leftDescriptionMiddleDining.setVisibility(0);
                this.itemBinding.leftDescriptionMiddleDining.setText(tipBoardDataItem.getDiningMiddleDescription());
            }
            TextView textView3 = this.itemBinding.leftTitleOrIconTextView;
            Intrinsics.checkNotNullExpressionValue(textView3, "leftTitleOrIconTextView");
            ConstraintLayout constraintLayout = this.itemBinding.leftItemConstrainLayout;
            Intrinsics.checkNotNullExpressionValue(constraintLayout, "leftItemConstrainLayout");
            TextView textView4 = this.itemBinding.leftDescriptionTextView;
            Intrinsics.checkNotNullExpressionValue(textView4, "leftDescriptionTextView");
            i(tipBoardItem, tipBoardDataItem, textView3, constraintLayout, textView4, this.itemBinding.leftDescriptionLinearLayout);
        }

        private final void i(TipBoardItem tipBoardItem, TipBoardDataItem tipBoardDataItem, TextView titleOrIconTextView, ConstraintLayout itemConstraintLayout, TextView descriptionTextView, LinearLayout descriptionLinearLayout) {
            if (descriptionLinearLayout != null) {
                descriptionLinearLayout.setVisibility(0);
            }
            if (this.this$0.j(tipBoardDataItem.getMinutesWaitText())) {
                titleOrIconTextView.setVisibility(0);
                androidx.core.widget.i.n(titleOrIconTextView, p2.Peptasia);
                titleOrIconTextView.setTextColor(this.this$0.context.getResources().getColorStateList(g2.tip_board_cta_color_selector, null));
                Integer intOrNull = StringsKt.toIntOrNull(tipBoardDataItem.getIconOrWaitTimeNumber(), 16);
                titleOrIconTextView.setText(intOrNull != null ? String.valueOf((char) intOrNull.intValue()) : null);
                titleOrIconTextView.setTextSize(36.0f);
                itemConstraintLayout.setVisibility(0);
                a1 a1Var = this.this$0;
                String deeplink = tipBoardDataItem.getDeeplink();
                String analyticsActionName = tipBoardDataItem.getAnalyticsActionName();
                if (analyticsActionName == null) {
                    analyticsActionName = "";
                }
                a1Var.m(itemConstraintLayout, deeplink, analyticsActionName, tipBoardItem, tipBoardDataItem.h());
            } else {
                String minutesWaitText = tipBoardDataItem.getMinutesWaitText();
                if (minutesWaitText != null) {
                    a1 a1Var2 = this.this$0;
                    itemConstraintLayout.setVisibility(0);
                    itemConstraintLayout.setClickable(false);
                    titleOrIconTextView.setVisibility(0);
                    titleOrIconTextView.setTextColor(a1Var2.context.getResources().getColor(g2.hyperion_slate_900, null));
                    titleOrIconTextView.setText(a1Var2.g(tipBoardDataItem.getIconOrWaitTimeNumber() + " ", minutesWaitText));
                    titleOrIconTextView.setTextSize(16.0f);
                }
            }
            descriptionTextView.setVisibility(0);
            descriptionTextView.setText(tipBoardDataItem.getDescription());
        }

        private final void j(List<TipBoardDataItem> tipBoardItems) {
            int size = tipBoardItems.size();
            if (size == 2) {
                this.itemBinding.separatorsConstraintLayout.setVisibility(0);
                this.itemBinding.leftSeparatorView.setVisibility(0);
            } else {
                if (size != 3) {
                    return;
                }
                this.itemBinding.separatorsConstraintLayout.setVisibility(0);
                this.itemBinding.leftSeparatorView.setVisibility(0);
                this.itemBinding.rightSeparatorView.setVisibility(0);
            }
        }

        public final void f(@NotNull List<TipBoardDataItem> tipBoardItems, boolean hideAllCTAs, @NotNull TipBoardItem item) {
            Intrinsics.checkNotNullParameter(tipBoardItems, "tipBoardItems");
            Intrinsics.checkNotNullParameter(item, "item");
            g();
            j(tipBoardItems);
            int size = tipBoardItems.size();
            if (size == 1) {
                d(item, tipBoardItems.get(0), item.getViewModel(), hideAllCTAs);
            } else if (size == 2) {
                c(item, tipBoardItems.get(0), tipBoardItems.get(1), item.getViewModel(), hideAllCTAs);
            } else {
                if (size != 3) {
                    return;
                }
                e(item, tipBoardItems.get(0), tipBoardItems.get(1), tipBoardItems.get(2), item.getViewModel(), hideAllCTAs);
            }
        }
    }

    @Inject
    public a1(@NotNull Context context, @NotNull LiveConfigurations liveConfigurations, @NotNull com.disney.wdpro.analytics.k kVar, @NotNull com.disney.wdpro.facilityui.fragments.y0 y0Var) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(liveConfigurations, "liveConfigurations");
        Intrinsics.checkNotNullParameter(kVar, "analyticsHelper");
        Intrinsics.checkNotNullParameter(y0Var, "facilityConfig");
        this.context = context;
        this.liveConfigurations = liveConfigurations;
        this.analyticsHelper = kVar;
        this.facilityConfig = y0Var;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Spannable g(String boldText, String regularText) {
        SpannableString spannableString = new SpannableString(boldText + regularText);
        Typeface typefaceH = l4.h.h(this.context, j2.twdc_font_light);
        if (typefaceH == null) {
            typefaceH = Typeface.DEFAULT;
        }
        Typeface typefaceH2 = l4.h.h(this.context, j2.twdc_font_heavy);
        if (typefaceH2 == null) {
            typefaceH2 = Typeface.DEFAULT;
        }
        spannableString.setSpan(new DisneyTypefaceSpan("", typefaceH2), 0, boldText.length(), 33);
        spannableString.setSpan(new DisneyTypefaceSpan("", typefaceH), boldText.length(), boldText.length() + regularText.length(), 33);
        return spannableString;
    }

    private final List<TipBoardDataItem> h(com.disney.wdpro.facilityui.fragments.detail.q finderDetailViewModel) {
        com.disney.wdpro.facilityui.fragments.detail.p pVarM;
        FacilityCtaData facilityCtaDataF;
        FinderConfigurationModel.FinderStrings strings;
        ArrayList arrayList = new ArrayList();
        FinderConfigurationModel finderConfiguration = this.liveConfigurations.getFinderConfiguration();
        Map<String, String> detailStrings = (finderConfiguration == null || (strings = finderConfiguration.getStrings()) == null) ? null : strings.getDetailStrings();
        boolean zL = finderDetailViewModel.L();
        boolean zF = finderDetailViewModel.F();
        boolean zG = finderDetailViewModel.G();
        String str = detailStrings != null ? detailStrings.get(FinderConfigurationModel.VIRTUAL_QUEUE_CTA_ICON) : null;
        String str2 = detailStrings != null ? detailStrings.get(FinderConfigurationModel.VIRTUAL_QUEUE_CTA_TITLE) : null;
        String str3 = detailStrings != null ? detailStrings.get(FinderConfigurationModel.VIRTUAL_QUEUE_DEEP_LINK) : null;
        String str4 = detailStrings != null ? detailStrings.get(FinderConfigurationModel.EXPEDITED_ACCESS_ANALYTICS_ACTION_NAME) : null;
        String str5 = detailStrings != null ? detailStrings.get(FinderConfigurationModel.VIRTUAL_QUEUE_ANALYTICS_ACTION_NAME) : null;
        String str6 = detailStrings != null ? detailStrings.get(FinderConfigurationModel.EXPEDITED_ACCESS_CTA_ICON) : null;
        String str7 = detailStrings != null ? detailStrings.get(FinderConfigurationModel.EXPEDITED_ACCESS_CTA_TITLE) : null;
        String str8 = detailStrings != null ? detailStrings.get(FinderConfigurationModel.EXPEDITED_ACCESS_DEEP_LINK) : null;
        if (!finderDetailViewModel.I().booleanValue() && (pVarM = finderDetailViewModel.m()) != null && (facilityCtaDataF = pVarM.f()) != null) {
            arrayList.add(new TipBoardDataItem(facilityCtaDataF.getTitle(), facilityCtaDataF.getIcon(), null, Boolean.valueOf(facilityCtaDataF.getTitleBold()), null, null, facilityCtaDataF.getSubtitle(), Boolean.valueOf(facilityCtaDataF.getSubtitleBold()), facilityCtaDataF.b(), facilityCtaDataF.getCtaAnalytics(), null, 1076, null));
        }
        if (this.facilityConfig.g() && finderDetailViewModel.f() == null) {
            if (str != null && str.length() != 0 && str2 != null && str2.length() != 0 && str3 != null && str3.length() != 0 && zL) {
                arrayList.add(new TipBoardDataItem(str2, str, null, null, null, str3, null, null, null, str5, com.disney.wdpro.facilityui.util.c.VIRTUAL_QUEUE.getFormattedIdentifier(), 476, null));
            }
            if (str6 != null && str6.length() != 0 && str7 != null && str7.length() != 0 && str8 != null && str8.length() != 0 && (zF || zG)) {
                arrayList.add(new TipBoardDataItem(str7, str6, null, null, null, str8, null, null, null, str4, com.disney.wdpro.facilityui.util.c.EXPEDITED_ACCESS.getFormattedIdentifier(), 476, null));
            }
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean j(String minutesWaitText) {
        return minutesWaitText == null || minutesWaitText.length() == 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void m(ConstraintLayout view, final String deepLink, final String ctaActionName, final TipBoardItem recyclerViewType, final NavigationEntry<?> navigationEntry) {
        if ((deepLink == null || deepLink.length() == 0) && navigationEntry == null) {
            view.setClickable(false);
            return;
        }
        view.setClickable(true);
        final com.disney.wdpro.support.recyclerview.e eVarC = com.disney.wdpro.support.recyclerview.h.c(view);
        view.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.facilityui.fragments.detail.adapter.delegate.z0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                a1.n(this.a, ctaActionName, recyclerViewType, deepLink, navigationEntry, eVarC, view2);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void n(a1 a1Var, String str, TipBoardItem tipBoardItem, String str2, NavigationEntry navigationEntry, com.disney.wdpro.support.recyclerview.e eVar, View view) {
        String strReplace$default;
        gp.x xVarN = tipBoardItem.getViewModel().n();
        Intrinsics.checkNotNullExpressionValue(xVarN, "getFinderItem(...)");
        a1Var.p(str, xVarN);
        String id = tipBoardItem.getViewModel().n().getId();
        if (str2 != null) {
            Intrinsics.checkNotNull(id);
            strReplace$default = StringsKt.replace$default(str2, QUERY_PARAM_FOR_FACILITY_ID, id, false, 4, (Object) null);
        } else {
            strReplace$default = null;
        }
        if (navigationEntry == null) {
            Intrinsics.checkNotNull(strReplace$default);
            navigationEntry = new DeepLinkNavigationEntry.b(strReplace$default).k();
        }
        eVar.onItemClicked(navigationEntry, tipBoardItem);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void o(View containerView, String iconOrWaitTimeNumber, String minutesWaitText, String description, String subtitle, String diningMiddle, int position, int count, boolean isButton) {
        String str = minutesWaitText;
        String str2 = (subtitle == null || StringsKt.isBlank(subtitle)) ? null : subtitle;
        if (isButton) {
            containerView.setContentDescription(CollectionsKt.joinToString$default(CollectionsKt.listOfNotNull(new String[]{str2, description, position + " of " + count, "button"}), " ", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 62, (Object) null));
            return;
        }
        ArrayList arrayList = new ArrayList();
        if (!j(str)) {
            String str3 = !StringsKt.isBlank(iconOrWaitTimeNumber) ? iconOrWaitTimeNumber : null;
            if (str3 != null) {
                arrayList.add(str3);
            }
            if (str != null) {
                if (StringsKt.isBlank(str)) {
                    str = null;
                }
                if (str != null) {
                    arrayList.add(str);
                }
            }
        }
        if (diningMiddle != null) {
            String str4 = !StringsKt.isBlank(diningMiddle) ? diningMiddle : null;
            if (str4 != null) {
                arrayList.add(str4);
            }
        }
        String strJoinToString$default = CollectionsKt.joinToString$default(arrayList, " ", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 62, (Object) null);
        containerView.setContentDescription(CollectionsKt.joinToString$default(CollectionsKt.listOfNotNull(new String[]{StringsKt.isBlank(strJoinToString$default) ? null : strJoinToString$default, str2, description, position + " of " + count}), " ", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 62, (Object) null));
    }

    private final void p(String actionName, gp.x finderItem) {
        String type = finderItem.getType().getType();
        String name = finderItem.getName();
        String ancestorLand = finderItem.getAncestorLand();
        String id = finderItem.getId();
        Intrinsics.checkNotNullExpressionValue(id, "getId(...)");
        String str = (String) CollectionsKt.firstOrNull(StringsKt.split$default(id, new String[]{";"}, false, 0, 6, (Object) null));
        com.disney.wdpro.analytics.k kVar = this.analyticsHelper;
        Map.Entry entryM = com.google.common.collect.t1.m(OlciAnalyticsUtils.LINK_CATEGORY_KEY, "Finder");
        Map.Entry entryM2 = com.google.common.collect.t1.m("entity.type", type);
        Map.Entry entryM3 = com.google.common.collect.t1.m("view.type", ANALYTICS_VIEW_TYPE_VALUE);
        Map.Entry entryM4 = com.google.common.collect.t1.m("page.detailName", name);
        Map.Entry entryM5 = com.google.common.collect.t1.m("location", ancestorLand);
        if (str == null) {
            str = "";
        }
        kVar.e(actionName, new Map.Entry[]{entryM, entryM2, entryM3, entryM4, entryM5, com.google.common.collect.t1.m("oneSourceId", str)});
    }

    /* JADX INFO: renamed from: k, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(@NotNull b holder, @NotNull TipBoardItem item) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(item, "item");
        com.disney.wdpro.facilityui.fragments.detail.q viewModel = item.getViewModel();
        Set<String> setP = viewModel.p();
        int i = 0;
        boolean zContains = setP != null ? setP.contains(com.disney.wdpro.facilityui.util.c.ALL_CTAS) : false;
        List<TipBoardDataItem> listH = h(viewModel);
        for (Object obj : listH) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            TipBoardDataItem tipBoardDataItem = (TipBoardDataItem) obj;
            if (i != 0) {
                if (i != 1) {
                    if (i == 2 && viewModel.G()) {
                        tipBoardDataItem.l(com.disney.wdpro.facilityui.util.c.INSTANCE.b(com.disney.wdpro.facilityui.util.c.EXPEDITED_ACCESS_PLUS.getFormattedIdentifier()));
                    }
                } else if (viewModel.F()) {
                    tipBoardDataItem.l(com.disney.wdpro.facilityui.util.c.INSTANCE.b(com.disney.wdpro.facilityui.util.c.EXPEDITED_ACCESS.getFormattedIdentifier()));
                }
            } else if (viewModel.L()) {
                tipBoardDataItem.l(com.disney.wdpro.facilityui.util.c.INSTANCE.b(com.disney.wdpro.facilityui.util.c.VIRTUAL_QUEUE.getFormattedIdentifier()));
            }
            i = i2;
        }
        holder.f(listH, zContains, item);
    }

    @NotNull
    /* JADX INFO: renamed from: l, reason: merged with bridge method [inline-methods] */
    public b onCreateViewHolder(@NotNull ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        ro.a aVarC = ro.a.c(LayoutInflater.from(parent.getContext()), parent, false);
        Intrinsics.checkNotNullExpressionValue(aVarC, "inflate(...)");
        return new b(this, aVarC);
    }
}
