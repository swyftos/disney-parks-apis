package at;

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
import com.disney.id.android.lightbox.LightboxActivity;
import com.disney.id.android.tracker.OneIDTrackerEvent;
import com.disney.wdpro.aligator.DeepLinkNavigationEntry;
import com.disney.wdpro.aligator.NavigationEntry;
import com.disney.wdpro.commons.config.LiveConfigurations;
import com.disney.wdpro.facility.model.FacilityFacet;
import com.disney.wdpro.facility.model.FinderConfigurationModel;
import com.disney.wdpro.facility.model.ResortConfigurationModel;
import com.disney.wdpro.support.font.DisneyTypefaceSpan;
import et.FacilityCtaData;
import ft.TipBoardDataItem;
import ft.TipBoardItem;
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
import ls.f2;
import ls.i2;
import ls.o2;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
@Metadata(d1 = {"\u0000\u0088\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000f\u0018\u0000 E2\u0012\u0012\b\u0012\u00060\u0002R\u00020\u0000\u0012\u0004\u0012\u00020\u00030\u0001:\u0002FGB)\b\u0007\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ\u001d\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\u00102\u0006\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0012\u0010\u0013JA\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u0015\u001a\u00020\u00142\b\u0010\u0017\u001a\u0004\u0018\u00010\u00162\u0006\u0010\u0018\u001a\u00020\u00162\u0006\u0010\u0019\u001a\u00020\u00032\u000e\b\u0002\u0010\u001b\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u001aH\u0002¢\u0006\u0004\b\u001d\u0010\u001eJc\u0010+\u001a\u00020\u001c2\u0006\u0010 \u001a\u00020\u001f2\u0006\u0010!\u001a\u00020\u00162\b\u0010\"\u001a\u0004\u0018\u00010\u00162\u0006\u0010#\u001a\u00020\u00162\n\b\u0002\u0010$\u001a\u0004\u0018\u00010\u00162\n\b\u0002\u0010%\u001a\u0004\u0018\u00010\u00162\u0006\u0010'\u001a\u00020&2\u0006\u0010(\u001a\u00020&2\b\b\u0002\u0010*\u001a\u00020)H\u0002¢\u0006\u0004\b+\u0010,J\u001f\u00100\u001a\u00020/2\u0006\u0010-\u001a\u00020\u00162\u0006\u0010.\u001a\u00020\u0016H\u0002¢\u0006\u0004\b0\u00101J\u001f\u00105\u001a\u00020\u001c2\u0006\u00102\u001a\u00020\u00162\u0006\u00104\u001a\u000203H\u0002¢\u0006\u0004\b5\u00106J\u0019\u00107\u001a\u00020)2\b\u0010\"\u001a\u0004\u0018\u00010\u0016H\u0002¢\u0006\u0004\b7\u00108J\u001b\u0010;\u001a\u00060\u0002R\u00020\u00002\u0006\u0010:\u001a\u000209H\u0016¢\u0006\u0004\b;\u0010<J#\u0010?\u001a\u00020\u001c2\n\u0010=\u001a\u00060\u0002R\u00020\u00002\u0006\u0010>\u001a\u00020\u0003H\u0016¢\u0006\u0004\b?\u0010@R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010AR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010BR\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010CR\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010D¨\u0006H"}, d2 = {"Lat/z0;", "Lcom/disney/wdpro/commons/adapter/c;", "Lat/z0$b;", "Lft/k0;", "Landroid/content/Context;", OneIDTrackerEvent.EVENT_PARAM_REPORTING_CONTEXT, "Lcom/disney/wdpro/commons/config/LiveConfigurations;", "liveConfigurations", "Lqm/j;", "analyticsHelper", "Lcom/disney/wdpro/facilityui/fragments/y0;", "facilityConfig", "<init>", "(Landroid/content/Context;Lcom/disney/wdpro/commons/config/LiveConfigurations;Lqm/j;Lcom/disney/wdpro/facilityui/fragments/y0;)V", "Lzs/n;", "finderDetailViewModel", "", "Lft/j0;", "j", "(Lzs/n;)Ljava/util/List;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "view", "", FacilityFacet.VirtualFacets.PLAY_APP_DEEP_LINK_FACET_GROUP, "ctaActionName", "recyclerViewType", "Lcom/disney/wdpro/aligator/NavigationEntry;", "navigationEntry", "", "n", "(Landroidx/constraintlayout/widget/ConstraintLayout;Ljava/lang/String;Ljava/lang/String;Lft/k0;Lcom/disney/wdpro/aligator/NavigationEntry;)V", "Landroid/view/View;", "containerView", "iconOrWaitTimeNumber", "minutesWaitText", ResortConfigurationModel.MB_DESC_KEY, "subtitle", "diningMiddle", "", "position", "count", "", "isButton", "p", "(Landroid/view/View;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;IIZ)V", "boldText", "regularText", "Landroid/text/Spannable;", "i", "(Ljava/lang/String;Ljava/lang/String;)Landroid/text/Spannable;", LightboxActivity.ACTION_NAME_EXTRA, "Lau/x;", "finderItem", "q", "(Ljava/lang/String;Lau/x;)V", "k", "(Ljava/lang/String;)Z", "Landroid/view/ViewGroup;", "parent", "m", "(Landroid/view/ViewGroup;)Lat/z0$b;", "holder", "item", "l", "(Lat/z0$b;Lft/k0;)V", "Landroid/content/Context;", "Lcom/disney/wdpro/commons/config/LiveConfigurations;", "Lqm/j;", "Lcom/disney/wdpro/facilityui/fragments/y0;", "Companion", "a", "b", "facility-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nFacilityTipBoardDelegateAdapter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FacilityTipBoardDelegateAdapter.kt\ncom/disney/wdpro/facilityui/fragments/detail/adapter/delegate/FacilityTipBoardDelegateAdapter\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,428:1\n1924#2,3:429\n1#3:432\n*S KotlinDebug\n*F\n+ 1 FacilityTipBoardDelegateAdapter.kt\ncom/disney/wdpro/facilityui/fragments/detail/adapter/delegate/FacilityTipBoardDelegateAdapter\n*L\n66#1:429,3\n*E\n"})
public final class z0 implements com.disney.wdpro.commons.adapter.c<b, TipBoardItem> {
    private final qm.j analyticsHelper;
    private final Context context;
    private final com.disney.wdpro.facilityui.fragments.y0 facilityConfig;
    private final LiveConfigurations liveConfigurations;

    @Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\t\b\u0086\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J/\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J7\u0010\u0012\u001a\u00020\u000e2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u0011\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\u0012\u0010\u0013J?\u0010\u0015\u001a\u00020\u000e2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u0011\u001a\u00020\b2\u0006\u0010\u0014\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u001f\u0010\u0019\u001a\u00020\u000e2\u0006\u0010\u0017\u001a\u00020\u00062\u0006\u0010\u0018\u001a\u00020\bH\u0002¢\u0006\u0004\b\u0019\u0010\u001aJA\u0010\"\u001a\u00020\u000e2\u0006\u0010\u0017\u001a\u00020\u00062\u0006\u0010\u0018\u001a\u00020\b2\u0006\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u001f\u001a\u00020\u001b2\b\u0010!\u001a\u0004\u0018\u00010 H\u0002¢\u0006\u0004\b\"\u0010#J\u001d\u0010&\u001a\u00020\u000e2\f\u0010%\u001a\b\u0012\u0004\u0012\u00020\b0$H\u0002¢\u0006\u0004\b&\u0010'J\u000f\u0010(\u001a\u00020\u000eH\u0002¢\u0006\u0004\b(\u0010)J+\u0010*\u001a\u00020\u000e2\f\u0010%\u001a\b\u0012\u0004\u0012\u00020\b0$2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b*\u0010+R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010,¨\u0006-"}, d2 = {"Lat/z0$b;", "Landroidx/recyclerview/widget/RecyclerView$f0;", "Lrs/a;", "itemBinding", "<init>", "(Lat/z0;Lrs/a;)V", "Lft/k0;", "item", "Lft/j0;", "firstItem", "Lzs/n;", "viewModel", "", "hideAllCTAs", "", "g", "(Lft/k0;Lft/j0;Lzs/n;Z)V", "secondItem", "f", "(Lft/k0;Lft/j0;Lft/j0;Lzs/n;Z)V", "thirdItem", "h", "(Lft/k0;Lft/j0;Lft/j0;Lft/j0;Lzs/n;Z)V", "tipBoardItem", "tipBoardDataItem", "k", "(Lft/k0;Lft/j0;)V", "Landroid/widget/TextView;", "titleOrIconTextView", "Landroidx/constraintlayout/widget/ConstraintLayout;", "itemConstraintLayout", "descriptionTextView", "Landroid/widget/LinearLayout;", "descriptionLinearLayout", "l", "(Lft/k0;Lft/j0;Landroid/widget/TextView;Landroidx/constraintlayout/widget/ConstraintLayout;Landroid/widget/TextView;Landroid/widget/LinearLayout;)V", "", "tipBoardItems", "m", "(Ljava/util/List;)V", "j", "()V", "i", "(Ljava/util/List;ZLft/k0;)V", "Lrs/a;", "facility-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public final class b extends RecyclerView.f0 {
        private final rs.a itemBinding;
        final /* synthetic */ z0 this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(z0 z0Var, rs.a aVar) {
            super(aVar.getRoot());
            Intrinsics.checkNotNullParameter(aVar, "itemBinding");
            this.this$0 = z0Var;
            this.itemBinding = aVar;
        }

        private final void f(TipBoardItem item, TipBoardDataItem firstItem, TipBoardDataItem secondItem, zs.n viewModel, boolean hideAllCTAs) {
            if (hideAllCTAs) {
                j();
                return;
            }
            this.itemBinding.parentConstraintLayout.setVisibility(0);
            this.itemBinding.itemsConstraintLayout.setVisibility(0);
            this.itemBinding.leftItemConstrainLayout.setVisibility(viewModel.p().contains(firstItem.getIdentifier()) ? 8 : 0);
            this.itemBinding.rightItemConstrainLayout.setVisibility(viewModel.p().contains(secondItem.getIdentifier()) ? 8 : 0);
            if (!viewModel.p().contains(firstItem.getIdentifier())) {
                z0 z0Var = this.this$0;
                ConstraintLayout constraintLayout = this.itemBinding.leftItemConstrainLayout;
                Intrinsics.checkNotNullExpressionValue(constraintLayout, "leftItemConstrainLayout");
                String iconOrWaitTimeNumber = firstItem.getIconOrWaitTimeNumber();
                String minutesWaitText = firstItem.getMinutesWaitText();
                String description = firstItem.getDescription();
                String subtitle = firstItem.getSubtitle();
                String diningMiddleDescription = firstItem.getDiningMiddleDescription();
                String deeplink = firstItem.getDeeplink();
                z0Var.p(constraintLayout, iconOrWaitTimeNumber, minutesWaitText, description, subtitle, diningMiddleDescription, 1, 2, !(deeplink == null || deeplink.length() == 0));
                k(item, firstItem);
            }
            if (viewModel.p().contains(secondItem.getIdentifier())) {
                return;
            }
            z0 z0Var2 = this.this$0;
            ConstraintLayout constraintLayout2 = this.itemBinding.rightItemConstrainLayout;
            Intrinsics.checkNotNullExpressionValue(constraintLayout2, "rightItemConstrainLayout");
            String iconOrWaitTimeNumber2 = secondItem.getIconOrWaitTimeNumber();
            String minutesWaitText2 = secondItem.getMinutesWaitText();
            String description2 = secondItem.getDescription();
            String subtitle2 = secondItem.getSubtitle();
            String diningMiddleDescription2 = secondItem.getDiningMiddleDescription();
            String deeplink2 = secondItem.getDeeplink();
            z0Var2.p(constraintLayout2, iconOrWaitTimeNumber2, minutesWaitText2, description2, subtitle2, diningMiddleDescription2, 2, 2, !(deeplink2 == null || deeplink2.length() == 0));
            TextView textView = this.itemBinding.rightTitleOrIconTextView;
            Intrinsics.checkNotNullExpressionValue(textView, "rightTitleOrIconTextView");
            ConstraintLayout constraintLayout3 = this.itemBinding.rightItemConstrainLayout;
            Intrinsics.checkNotNullExpressionValue(constraintLayout3, "rightItemConstrainLayout");
            TextView textView2 = this.itemBinding.rightDescriptionTextView;
            Intrinsics.checkNotNullExpressionValue(textView2, "rightDescriptionTextView");
            l(item, secondItem, textView, constraintLayout3, textView2, null);
        }

        private final void g(TipBoardItem item, TipBoardDataItem firstItem, zs.n viewModel, boolean hideAllCTAs) {
            if (hideAllCTAs || viewModel.p().contains(firstItem.getIdentifier())) {
                j();
                return;
            }
            this.itemBinding.parentConstraintLayout.setVisibility(0);
            this.itemBinding.itemsConstraintLayout.setVisibility(0);
            this.itemBinding.leftItemConstrainLayout.setVisibility(viewModel.p().contains(firstItem.getIdentifier()) ? 8 : 0);
            z0 z0Var = this.this$0;
            ConstraintLayout constraintLayout = this.itemBinding.leftItemConstrainLayout;
            Intrinsics.checkNotNullExpressionValue(constraintLayout, "leftItemConstrainLayout");
            String iconOrWaitTimeNumber = firstItem.getIconOrWaitTimeNumber();
            String minutesWaitText = firstItem.getMinutesWaitText();
            String description = firstItem.getDescription();
            String subtitle = firstItem.getSubtitle();
            String diningMiddleDescription = firstItem.getDiningMiddleDescription();
            String deeplink = firstItem.getDeeplink();
            z0Var.p(constraintLayout, iconOrWaitTimeNumber, minutesWaitText, description, subtitle, diningMiddleDescription, 1, 1, !(deeplink == null || deeplink.length() == 0));
            k(item, firstItem);
        }

        private final void h(TipBoardItem item, TipBoardDataItem firstItem, TipBoardDataItem secondItem, TipBoardDataItem thirdItem, zs.n viewModel, boolean hideAllCTAs) {
            if (hideAllCTAs || (viewModel.p().contains(firstItem.getIdentifier()) && viewModel.p().contains(secondItem.getIdentifier()) && viewModel.p().contains(thirdItem.getIdentifier()))) {
                j();
                return;
            }
            this.itemBinding.parentConstraintLayout.setVisibility(0);
            this.itemBinding.itemsConstraintLayout.setVisibility(0);
            this.itemBinding.leftItemConstrainLayout.setVisibility(viewModel.p().contains(firstItem.getIdentifier()) ? 8 : 0);
            this.itemBinding.middleItemConstrainLayout.setVisibility(viewModel.p().contains(secondItem.getIdentifier()) ? 8 : 0);
            this.itemBinding.rightItemConstrainLayout.setVisibility(viewModel.p().contains(thirdItem.getIdentifier()) ? 8 : 0);
            if (!viewModel.p().contains(firstItem.getIdentifier())) {
                z0 z0Var = this.this$0;
                ConstraintLayout constraintLayout = this.itemBinding.leftItemConstrainLayout;
                Intrinsics.checkNotNullExpressionValue(constraintLayout, "leftItemConstrainLayout");
                String iconOrWaitTimeNumber = firstItem.getIconOrWaitTimeNumber();
                String minutesWaitText = firstItem.getMinutesWaitText();
                String description = firstItem.getDescription();
                String subtitle = firstItem.getSubtitle();
                String diningMiddleDescription = firstItem.getDiningMiddleDescription();
                String deeplink = firstItem.getDeeplink();
                z0Var.p(constraintLayout, iconOrWaitTimeNumber, minutesWaitText, description, subtitle, diningMiddleDescription, 1, 3, !(deeplink == null || deeplink.length() == 0));
                k(item, firstItem);
            }
            if (!viewModel.p().contains(secondItem.getIdentifier())) {
                z0 z0Var2 = this.this$0;
                ConstraintLayout constraintLayout2 = this.itemBinding.middleItemConstrainLayout;
                Intrinsics.checkNotNullExpressionValue(constraintLayout2, "middleItemConstrainLayout");
                String iconOrWaitTimeNumber2 = secondItem.getIconOrWaitTimeNumber();
                String minutesWaitText2 = secondItem.getMinutesWaitText();
                String description2 = secondItem.getDescription();
                String subtitle2 = secondItem.getSubtitle();
                String diningMiddleDescription2 = secondItem.getDiningMiddleDescription();
                String deeplink2 = secondItem.getDeeplink();
                z0Var2.p(constraintLayout2, iconOrWaitTimeNumber2, minutesWaitText2, description2, subtitle2, diningMiddleDescription2, 2, 3, !(deeplink2 == null || deeplink2.length() == 0));
                TextView textView = this.itemBinding.middleTitleOrIconTextView;
                Intrinsics.checkNotNullExpressionValue(textView, "middleTitleOrIconTextView");
                ConstraintLayout constraintLayout3 = this.itemBinding.middleItemConstrainLayout;
                Intrinsics.checkNotNullExpressionValue(constraintLayout3, "middleItemConstrainLayout");
                TextView textView2 = this.itemBinding.middleDescriptionTextView;
                Intrinsics.checkNotNullExpressionValue(textView2, "middleDescriptionTextView");
                l(item, secondItem, textView, constraintLayout3, textView2, this.itemBinding.middleDescriptionLinearLayout);
            }
            if (viewModel.p().contains(thirdItem.getIdentifier())) {
                return;
            }
            z0 z0Var3 = this.this$0;
            ConstraintLayout constraintLayout4 = this.itemBinding.rightItemConstrainLayout;
            Intrinsics.checkNotNullExpressionValue(constraintLayout4, "rightItemConstrainLayout");
            String iconOrWaitTimeNumber3 = thirdItem.getIconOrWaitTimeNumber();
            String minutesWaitText3 = thirdItem.getMinutesWaitText();
            String description3 = thirdItem.getDescription();
            String subtitle3 = thirdItem.getSubtitle();
            String diningMiddleDescription3 = thirdItem.getDiningMiddleDescription();
            String deeplink3 = thirdItem.getDeeplink();
            z0Var3.p(constraintLayout4, iconOrWaitTimeNumber3, minutesWaitText3, description3, subtitle3, diningMiddleDescription3, 3, 3, !(deeplink3 == null || deeplink3.length() == 0));
            TextView textView3 = this.itemBinding.rightTitleOrIconTextView;
            Intrinsics.checkNotNullExpressionValue(textView3, "rightTitleOrIconTextView");
            ConstraintLayout constraintLayout5 = this.itemBinding.rightItemConstrainLayout;
            Intrinsics.checkNotNullExpressionValue(constraintLayout5, "rightItemConstrainLayout");
            TextView textView4 = this.itemBinding.rightDescriptionTextView;
            Intrinsics.checkNotNullExpressionValue(textView4, "rightDescriptionTextView");
            l(item, thirdItem, textView3, constraintLayout5, textView4, null);
        }

        private final void j() {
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

        private final void k(TipBoardItem tipBoardItem, TipBoardDataItem tipBoardDataItem) {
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
            l(tipBoardItem, tipBoardDataItem, textView3, constraintLayout, textView4, this.itemBinding.leftDescriptionLinearLayout);
        }

        private final void l(TipBoardItem tipBoardItem, TipBoardDataItem tipBoardDataItem, TextView titleOrIconTextView, ConstraintLayout itemConstraintLayout, TextView descriptionTextView, LinearLayout descriptionLinearLayout) {
            if (descriptionLinearLayout != null) {
                descriptionLinearLayout.setVisibility(0);
            }
            if (this.this$0.k(tipBoardDataItem.getMinutesWaitText())) {
                titleOrIconTextView.setVisibility(0);
                androidx.core.widget.i.l(titleOrIconTextView, o2.Peptasia);
                titleOrIconTextView.setTextColor(this.this$0.context.getResources().getColorStateList(f2.tip_board_cta_color_selector, null));
                Integer intOrNull = StringsKt.toIntOrNull(tipBoardDataItem.getIconOrWaitTimeNumber(), 16);
                titleOrIconTextView.setText(intOrNull != null ? String.valueOf((char) intOrNull.intValue()) : null);
                titleOrIconTextView.setTextSize(36.0f);
                itemConstraintLayout.setVisibility(0);
                z0 z0Var = this.this$0;
                String deeplink = tipBoardDataItem.getDeeplink();
                String analyticsActionName = tipBoardDataItem.getAnalyticsActionName();
                if (analyticsActionName == null) {
                    analyticsActionName = "";
                }
                z0Var.n(itemConstraintLayout, deeplink, analyticsActionName, tipBoardItem, tipBoardDataItem.h());
            } else {
                String minutesWaitText = tipBoardDataItem.getMinutesWaitText();
                if (minutesWaitText != null) {
                    z0 z0Var2 = this.this$0;
                    itemConstraintLayout.setVisibility(0);
                    itemConstraintLayout.setClickable(false);
                    titleOrIconTextView.setVisibility(0);
                    titleOrIconTextView.setTextColor(z0Var2.context.getResources().getColor(f2.hyperion_slate_900, null));
                    titleOrIconTextView.setText(z0Var2.i(tipBoardDataItem.getIconOrWaitTimeNumber() + " ", minutesWaitText));
                    titleOrIconTextView.setTextSize(16.0f);
                }
            }
            descriptionTextView.setVisibility(0);
            descriptionTextView.setText(tipBoardDataItem.getDescription());
        }

        private final void m(List<TipBoardDataItem> tipBoardItems) {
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

        public final void i(List<TipBoardDataItem> tipBoardItems, boolean hideAllCTAs, TipBoardItem item) {
            Intrinsics.checkNotNullParameter(tipBoardItems, "tipBoardItems");
            Intrinsics.checkNotNullParameter(item, "item");
            j();
            m(tipBoardItems);
            int size = tipBoardItems.size();
            if (size == 1) {
                g(item, tipBoardItems.get(0), item.getViewModel(), hideAllCTAs);
            } else if (size == 2) {
                f(item, tipBoardItems.get(0), tipBoardItems.get(1), item.getViewModel(), hideAllCTAs);
            } else {
                if (size != 3) {
                    return;
                }
                h(item, tipBoardItems.get(0), tipBoardItems.get(1), tipBoardItems.get(2), item.getViewModel(), hideAllCTAs);
            }
        }
    }

    @Inject
    public z0(Context context, LiveConfigurations liveConfigurations, qm.j jVar, com.disney.wdpro.facilityui.fragments.y0 y0Var) {
        Intrinsics.checkNotNullParameter(context, OneIDTrackerEvent.EVENT_PARAM_REPORTING_CONTEXT);
        Intrinsics.checkNotNullParameter(liveConfigurations, "liveConfigurations");
        Intrinsics.checkNotNullParameter(jVar, "analyticsHelper");
        Intrinsics.checkNotNullParameter(y0Var, "facilityConfig");
        this.context = context;
        this.liveConfigurations = liveConfigurations;
        this.analyticsHelper = jVar;
        this.facilityConfig = y0Var;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Spannable i(String boldText, String regularText) {
        SpannableString spannableString = new SpannableString(boldText + regularText);
        Typeface typefaceH = h4.h.h(this.context, i2.twdc_font_light);
        if (typefaceH == null) {
            typefaceH = Typeface.DEFAULT;
        }
        Typeface typefaceH2 = h4.h.h(this.context, i2.twdc_font_heavy);
        if (typefaceH2 == null) {
            typefaceH2 = Typeface.DEFAULT;
        }
        spannableString.setSpan(new DisneyTypefaceSpan("", typefaceH2), 0, boldText.length(), 33);
        spannableString.setSpan(new DisneyTypefaceSpan("", typefaceH), boldText.length(), boldText.length() + regularText.length(), 33);
        return spannableString;
    }

    private final List<TipBoardDataItem> j(zs.n finderDetailViewModel) {
        zs.m mVarM;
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
        if (!finderDetailViewModel.I().booleanValue() && (mVarM = finderDetailViewModel.m()) != null && (facilityCtaDataF = mVarM.f()) != null) {
            arrayList.add(new TipBoardDataItem(facilityCtaDataF.getTitle(), facilityCtaDataF.getIcon(), null, Boolean.valueOf(facilityCtaDataF.getTitleBold()), null, null, facilityCtaDataF.getSubtitle(), Boolean.valueOf(facilityCtaDataF.getSubtitleBold()), facilityCtaDataF.b(), facilityCtaDataF.getCtaAnalytics(), null, 1076, null));
        }
        if (this.facilityConfig.o()) {
            finderDetailViewModel.f();
            if (str != null && str.length() != 0 && str2 != null && str2.length() != 0 && str3 != null && str3.length() != 0 && zL) {
                arrayList.add(new TipBoardDataItem(str2, str, null, null, null, str3, null, null, null, str5, gu.c.VIRTUAL_QUEUE.getFormattedIdentifier(), 476, null));
            }
            if (str6 != null && str6.length() != 0 && str7 != null && str7.length() != 0 && str8 != null && str8.length() != 0 && (zF || zG)) {
                arrayList.add(new TipBoardDataItem(str7, str6, null, null, null, str8, null, null, null, str4, gu.c.EXPEDITED_ACCESS.getFormattedIdentifier(), 476, null));
            }
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean k(String minutesWaitText) {
        return minutesWaitText == null || minutesWaitText.length() == 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void n(ConstraintLayout view, final String deepLink, final String ctaActionName, final TipBoardItem recyclerViewType, final NavigationEntry<?> navigationEntry) {
        if ((deepLink == null || deepLink.length() == 0) && navigationEntry == null) {
            view.setClickable(false);
            return;
        }
        view.setClickable(true);
        final t80.c cVarA = t80.d.a(view);
        view.setOnClickListener(new View.OnClickListener() { // from class: at.y0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                z0.o(this.a, ctaActionName, recyclerViewType, deepLink, navigationEntry, cVarA, view2);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void o(z0 z0Var, String str, TipBoardItem tipBoardItem, String str2, NavigationEntry navigationEntry, t80.c cVar, View view) {
        String strReplace$default;
        au.x xVarN = tipBoardItem.getViewModel().n();
        Intrinsics.checkNotNullExpressionValue(xVarN, "getFinderItem(...)");
        z0Var.q(str, xVarN);
        String id = tipBoardItem.getViewModel().n().getId();
        if (str2 != null) {
            Intrinsics.checkNotNull(id);
            strReplace$default = StringsKt.replace$default(str2, "{facility_id}", id, false, 4, (Object) null);
        } else {
            strReplace$default = null;
        }
        if (navigationEntry == null) {
            Intrinsics.checkNotNull(strReplace$default);
            navigationEntry = new DeepLinkNavigationEntry.b(strReplace$default).build2();
        }
        cVar.c1(navigationEntry, tipBoardItem);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void p(View containerView, String iconOrWaitTimeNumber, String minutesWaitText, String description, String subtitle, String diningMiddle, int position, int count, boolean isButton) {
        String str = minutesWaitText;
        String str2 = (subtitle == null || StringsKt.isBlank(subtitle)) ? null : subtitle;
        if (isButton) {
            containerView.setContentDescription(CollectionsKt.joinToString$default(CollectionsKt.listOfNotNull(new String[]{str2, description, position + " of " + count, "button"}), " ", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 62, (Object) null));
            return;
        }
        ArrayList arrayList = new ArrayList();
        if (!k(str)) {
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

    private final void q(String actionName, au.x finderItem) {
        String type = finderItem.getType().getType();
        String name = finderItem.getName();
        String ancestorLand = finderItem.getAncestorLand();
        String id = finderItem.getId();
        Intrinsics.checkNotNullExpressionValue(id, "getId(...)");
        String str = (String) CollectionsKt.firstOrNull(StringsKt.split$default(id, new String[]{";"}, false, 0, 6, (Object) null));
        qm.j jVar = this.analyticsHelper;
        Map.Entry<String, String> entryK = com.google.common.collect.v0.k("link.category", "Finder");
        Map.Entry<String, String> entryK2 = com.google.common.collect.v0.k("entity.type", type);
        Map.Entry<String, String> entryK3 = com.google.common.collect.v0.k("view.type", "Detail");
        Map.Entry<String, String> entryK4 = com.google.common.collect.v0.k("page.detailName", name);
        Map.Entry<String, String> entryK5 = com.google.common.collect.v0.k("location", ancestorLand);
        if (str == null) {
            str = "";
        }
        jVar.e(actionName, entryK, entryK2, entryK3, entryK4, entryK5, com.google.common.collect.v0.k("oneSourceId", str));
    }

    @Override // com.disney.wdpro.commons.adapter.c
    /* JADX INFO: renamed from: l, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(b holder, TipBoardItem item) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(item, "item");
        zs.n viewModel = item.getViewModel();
        Set<String> setP = viewModel.p();
        int i = 0;
        boolean zContains = setP != null ? setP.contains(gu.c.ALL_CTAS) : false;
        List<TipBoardDataItem> listJ = j(viewModel);
        for (Object obj : listJ) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            TipBoardDataItem tipBoardDataItem = (TipBoardDataItem) obj;
            if (i != 0) {
                if (i != 1) {
                    if (i == 2 && viewModel.G()) {
                        tipBoardDataItem.l(gu.c.INSTANCE.b(gu.c.EXPEDITED_ACCESS_PLUS.getFormattedIdentifier()));
                    }
                } else if (viewModel.F()) {
                    tipBoardDataItem.l(gu.c.INSTANCE.b(gu.c.EXPEDITED_ACCESS.getFormattedIdentifier()));
                }
            } else if (viewModel.L()) {
                tipBoardDataItem.l(gu.c.INSTANCE.b(gu.c.VIRTUAL_QUEUE.getFormattedIdentifier()));
            }
            i = i2;
        }
        holder.i(listJ, zContains, item);
    }

    @Override // com.disney.wdpro.commons.adapter.c
    /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
    public b onCreateViewHolder(ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        rs.a aVarC = rs.a.c(LayoutInflater.from(parent.getContext()), parent, false);
        Intrinsics.checkNotNullExpressionValue(aVarC, "inflate(...)");
        return new b(this, aVarC);
    }
}
