package com.disney.wdpro.recommender.ui.common;

import android.content.Context;
import android.graphics.Color;
import android.graphics.drawable.GradientDrawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.facility.model.DynamicAnalytics;
import com.disney.wdpro.ma.support.list_ui.adapter.model.MADiffUtilAdapterItem;
import com.disney.wdpro.recommender.R;
import com.disney.wdpro.recommender.cms.database.dto.model.ItineraryBannerData;
import com.disney.wdpro.recommender.core.di.RecommenderComponentProvider;
import com.disney.wdpro.recommender.core.themer.MerlinStringType;
import com.disney.wdpro.recommender.core.themer.RecommenderThemer;
import com.disney.wdpro.recommender.core.utils.RecommenderImageUtils;
import com.disney.wdpro.recommender.core.utils.RecommenderItineraryUtilsKt;
import com.disney.wdpro.recommender.databinding.CommonGetGeniePlusItemBinding;
import com.disney.wdpro.recommender.ui.utils.AccessibleRecyclerViewItem;
import com.disney.wdpro.recommender.ui.utils.AnimateRecyclerViewHolder;
import com.disney.wdpro.recommender.ui.utils.PicassoUtils;
import com.disney.wdpro.sag.bag.adapter.MyBagItemDelegateAdapter;
import com.disney.wdpro.sag.data.service.ScanAndGoApiPathConstants;
import com.disney.wdpro.sag.util.ScanAndGoConstantsKt;
import com.disney.wdpro.support.dashboard.Action;
import com.disney.wdpro.support.dashboard.ActionHandler;
import com.disney.wdpro.support.dashboard.ActionsView;
import com.disney.wdpro.support.dashboard.CTA;
import com.disney.wdpro.support.dashboard.Text;
import com.disney.wdpro.support.dashboard.TextStyle;
import com.disney.wdpro.support.flex.ColorUI;
import com.disney.wdpro.support.views.h0;
import java.util.List;
import java.util.Map;
import java.util.Set;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
@Metadata(d1 = {"\u0000r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010$\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0007\u0018\u0000 ?2\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u00012\u00020\u0004:\u0004@AB?B\u0017\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ9\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u000b\u001a\u00020\u00022\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u00102\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J'\u0010\u001b\u001a\u00020\u00142\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0019\u001a\u00020\u00102\u0006\u0010\u001a\u001a\u00020\fH\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ\u0017\u0010\u001f\u001a\u00020\u00022\u0006\u0010\u001e\u001a\u00020\u001dH\u0016¢\u0006\u0004\b\u001f\u0010 J\u001f\u0010\"\u001a\u00020\u00142\u0006\u0010\u000b\u001a\u00020\u00022\u0006\u0010!\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\"\u0010#J-\u0010'\u001a\u00020\u00142\u0006\u0010$\u001a\u00020\f2\u0014\u0010&\u001a\u0010\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u0010\u0018\u00010%H\u0016¢\u0006\u0004\b'\u0010(R\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010)R\"\u0010+\u001a\u00020*8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b+\u0010,\u001a\u0004\b-\u0010.\"\u0004\b/\u00100R\"\u00102\u001a\u0002018\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b2\u00103\u001a\u0004\b4\u00105\"\u0004\b6\u00107R\"\u00109\u001a\u0002088\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b9\u0010:\u001a\u0004\b;\u0010<\"\u0004\b=\u0010>¨\u0006C"}, d2 = {"Lcom/disney/wdpro/recommender/ui/common/GetGeniePlusItemAdapter;", "Lcom/disney/wdpro/commons/adapter/c;", "Lcom/disney/wdpro/recommender/ui/common/GetGeniePlusItemAdapter$ViewHolder;", "Lcom/disney/wdpro/recommender/ui/common/GetGeniePlusItemAdapter$GetGeniePlusItemViewType;", "Lcom/disney/wdpro/support/dashboard/ActionHandler;", "Landroid/content/Context;", "context", "Lcom/disney/wdpro/recommender/ui/common/GetGeniePlusItemAdapter$GetGeniePlusItemActions;", "actions", "<init>", "(Landroid/content/Context;Lcom/disney/wdpro/recommender/ui/common/GetGeniePlusItemAdapter$GetGeniePlusItemActions;)V", "holder", "Lcom/disney/wdpro/support/dashboard/Action;", "clickAction", "Lcom/disney/wdpro/recommender/cms/database/dto/model/ItineraryBannerData;", "bannerStateData", "", "geniePlusSalesStartTime", "", "geniePlusPrice", "", "setUpGeniePlusBannerContent", "(Lcom/disney/wdpro/recommender/ui/common/GetGeniePlusItemAdapter$ViewHolder;Lcom/disney/wdpro/support/dashboard/Action;Lcom/disney/wdpro/recommender/cms/database/dto/model/ItineraryBannerData;Ljava/lang/String;Ljava/lang/Float;)V", "Lcom/disney/wdpro/support/dashboard/ActionsView;", "actionsView", "buttonText", "buttonAction", "updateActionsButton", "(Lcom/disney/wdpro/support/dashboard/ActionsView;Ljava/lang/String;Lcom/disney/wdpro/support/dashboard/Action;)V", "Landroid/view/ViewGroup;", "parent", "onCreateViewHolder", "(Landroid/view/ViewGroup;)Lcom/disney/wdpro/recommender/ui/common/GetGeniePlusItemAdapter$ViewHolder;", ScanAndGoApiPathConstants.PATH_ITEM, "onBindViewHolder", "(Lcom/disney/wdpro/recommender/ui/common/GetGeniePlusItemAdapter$ViewHolder;Lcom/disney/wdpro/recommender/ui/common/GetGeniePlusItemAdapter$GetGeniePlusItemViewType;)V", "action", "", "analytics", "handleAction", "(Lcom/disney/wdpro/support/dashboard/Action;Ljava/util/Map;)V", "Lcom/disney/wdpro/recommender/ui/common/GetGeniePlusItemAdapter$GetGeniePlusItemActions;", "Lcom/disney/wdpro/recommender/core/themer/RecommenderThemer;", "recommenderThemer", "Lcom/disney/wdpro/recommender/core/themer/RecommenderThemer;", "getRecommenderThemer", "()Lcom/disney/wdpro/recommender/core/themer/RecommenderThemer;", "setRecommenderThemer", "(Lcom/disney/wdpro/recommender/core/themer/RecommenderThemer;)V", "Lcom/disney/wdpro/recommender/ui/utils/PicassoUtils;", "picassoUtils", "Lcom/disney/wdpro/recommender/ui/utils/PicassoUtils;", "getPicassoUtils", "()Lcom/disney/wdpro/recommender/ui/utils/PicassoUtils;", "setPicassoUtils", "(Lcom/disney/wdpro/recommender/ui/utils/PicassoUtils;)V", "Lcom/disney/wdpro/commons/utils/a;", "appVersionUtils", "Lcom/disney/wdpro/commons/utils/a;", "getAppVersionUtils", "()Lcom/disney/wdpro/commons/utils/a;", "setAppVersionUtils", "(Lcom/disney/wdpro/commons/utils/a;)V", "Companion", "GetGeniePlusItemActions", "GetGeniePlusItemViewType", "ViewHolder", "recommender-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
public final class GetGeniePlusItemAdapter implements com.disney.wdpro.commons.adapter.c<ViewHolder, GetGeniePlusItemViewType>, ActionHandler {
    public static final int VIEW_TYPE = 10084;

    @NotNull
    private final GetGeniePlusItemActions actions;

    @Inject
    public com.disney.wdpro.commons.utils.a appVersionUtils;

    @Inject
    public PicassoUtils picassoUtils;

    @Inject
    public RecommenderThemer recommenderThemer;
    public static final int $stable = 8;

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\bf\u0018\u00002\u00020\u0001J\u0014\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005H&¨\u0006\u0006À\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/recommender/ui/common/GetGeniePlusItemAdapter$GetGeniePlusItemActions;", "", "onGetGeniePlusItemClicked", "", "deeplink", "", "recommender-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
    public interface GetGeniePlusItemActions {

        @Metadata(k = 3, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
        public static final class DefaultImpls {
        }

        static /* synthetic */ void onGetGeniePlusItemClicked$default(GetGeniePlusItemActions getGeniePlusItemActions, String str, int i, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: onGetGeniePlusItemClicked");
            }
            if ((i & 1) != 0) {
                str = null;
            }
            getGeniePlusItemActions.onGetGeniePlusItemClicked(str);
        }

        void onGetGeniePlusItemClicked(@Nullable String deeplink);
    }

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/recommender/ui/common/GetGeniePlusItemAdapter$ViewHolder;", "Lcom/disney/wdpro/recommender/ui/utils/AnimateRecyclerViewHolder;", "binding", "Lcom/disney/wdpro/recommender/databinding/CommonGetGeniePlusItemBinding;", "<init>", "(Lcom/disney/wdpro/recommender/databinding/CommonGetGeniePlusItemBinding;)V", "getBinding", "()Lcom/disney/wdpro/recommender/databinding/CommonGetGeniePlusItemBinding;", "recommender-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
    public static final class ViewHolder extends AnimateRecyclerViewHolder {
        public static final int $stable = 8;

        @NotNull
        private final CommonGetGeniePlusItemBinding binding;

        /* JADX WARN: Illegal instructions before constructor call */
        public ViewHolder(@NotNull CommonGetGeniePlusItemBinding commonGetGeniePlusItemBinding) {
            Intrinsics.checkNotNullParameter(commonGetGeniePlusItemBinding, "binding");
            ConstraintLayout root = commonGetGeniePlusItemBinding.getRoot();
            Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
            super(root);
            this.binding = commonGetGeniePlusItemBinding;
        }

        @NotNull
        public final CommonGetGeniePlusItemBinding getBinding() {
            return this.binding;
        }
    }

    public GetGeniePlusItemAdapter(@NotNull Context context, @NotNull GetGeniePlusItemActions getGeniePlusItemActions) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(getGeniePlusItemActions, "actions");
        this.actions = getGeniePlusItemActions;
        RecommenderComponentProvider applicationContext = context.getApplicationContext();
        Intrinsics.checkNotNull(applicationContext, "null cannot be cast to non-null type com.disney.wdpro.recommender.core.di.RecommenderComponentProvider");
        applicationContext.getRecommenderComponent().inject(this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onBindViewHolder$lambda$0(GetGeniePlusItemAdapter getGeniePlusItemAdapter, GetGeniePlusItemViewType getGeniePlusItemViewType) {
        getGeniePlusItemAdapter.actions.onGetGeniePlusItemClicked(getGeniePlusItemViewType.getDeeplink());
        return Unit.INSTANCE;
    }

    private final void setUpGeniePlusBannerContent(ViewHolder holder, Action clickAction, ItineraryBannerData bannerStateData, String geniePlusSalesStartTime, Float geniePlusPrice) {
        Context context = holder.getBinding().getGeniePlusItemLogo.getContext();
        holder.getBinding().getRoot().setVisibility(0);
        ConstraintLayout constraintLayout = holder.getBinding().getGeniePlusItemContainer;
        Intrinsics.checkNotNullExpressionValue(constraintLayout, "getGeniePlusItemContainer");
        String backgroundGradientStartColor = bannerStateData.getBackgroundGradientStartColor();
        if (backgroundGradientStartColor.length() == 0) {
            backgroundGradientStartColor = "#D346FF";
        }
        String backgroundGradientEndColor = bannerStateData.getBackgroundGradientEndColor();
        if (backgroundGradientEndColor.length() == 0) {
            backgroundGradientEndColor = "#3B008E";
        }
        try {
            constraintLayout.setBackground(new GradientDrawable(GradientDrawable.Orientation.BOTTOM_TOP, new int[]{Color.parseColor(backgroundGradientStartColor), Color.parseColor(backgroundGradientEndColor)}));
        } catch (Exception unused) {
        }
        String imageUrl = RecommenderImageUtils.Companion.getImageUrl(bannerStateData.getImage(), context);
        if (imageUrl != null) {
            PicassoUtils picassoUtils = getPicassoUtils();
            ImageView imageView = holder.getBinding().getGeniePlusItemLogo;
            Intrinsics.checkNotNullExpressionValue(imageView, "getGeniePlusItemLogo");
            picassoUtils.loadImage(imageUrl, imageView, null);
        }
        if (bannerStateData.getDeeplink().length() > 0) {
            ((RecyclerView.g0) holder).itemView.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.recommender.ui.common.d
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    GetGeniePlusItemAdapter.setUpGeniePlusBannerContent$lambda$3(this.a, view);
                }
            });
        } else {
            ((RecyclerView.g0) holder).itemView.setOnClickListener(null);
        }
        String themedString = "";
        if (geniePlusPrice == null && Intrinsics.areEqual(bannerStateData.getState(), "SalesAvailable")) {
            holder.getBinding().getGeniePlusItemTitle.setVisibility(4);
        } else {
            String title = bannerStateData.getTitle();
            String stringRoundOrDecimal = geniePlusPrice != null ? RecommenderItineraryUtilsKt.toStringRoundOrDecimal(geniePlusPrice.floatValue()) : null;
            if (stringRoundOrDecimal == null) {
                stringRoundOrDecimal = "";
            }
            if (title.length() > 0) {
                themedString = getRecommenderThemer().getThemedString(title, MapsKt.mapOf(new Pair[]{TuplesKt.to("time", geniePlusSalesStartTime), TuplesKt.to("price", stringRoundOrDecimal)}));
                holder.getBinding().getGeniePlusItemTitle.setText(themedString);
                holder.getBinding().getGeniePlusItemTitle.setVisibility(0);
            }
        }
        if (bannerStateData.getCtaTitle().length() > 0) {
            ActionsView actionsView = holder.getBinding().getGeniePlusFooterAction;
            Intrinsics.checkNotNullExpressionValue(actionsView, "getGeniePlusFooterAction");
            updateActionsButton(actionsView, bannerStateData.getCtaTitle(), clickAction);
        } else {
            holder.getBinding().getGeniePlusFooterAction.setVisibility(8);
        }
        holder.getBinding().getRoot().setContentDescription(getRecommenderThemer().getString(MerlinStringType.CommonAccessibilityButton, MapsKt.mapOf(TuplesKt.to("text", themedString + ". " + bannerStateData.getCtaTitle()))));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setUpGeniePlusBannerContent$lambda$3(GetGeniePlusItemAdapter getGeniePlusItemAdapter, View view) {
        GetGeniePlusItemActions.onGetGeniePlusItemClicked$default(getGeniePlusItemAdapter.actions, null, 1, null);
    }

    private final void updateActionsButton(ActionsView actionsView, String buttonText, Action buttonAction) {
        actionsView.setVisibility(0);
        ActionsView.setActions$default(actionsView, (CTA) null, new CTA(new Text(buttonText, (String) null, (TextStyle) null, (String) null, (ColorUI) null, (ColorUI) null, 62, (DefaultConstructorMarker) null), buttonAction, (Map) null, (String) null, (String) null, false, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (DynamicAnalytics) null, (Set) null, 131068, (DefaultConstructorMarker) null), this, false, false, 24, (Object) null);
        actionsView.setSecondaryButtonColor(R.color.white);
        actionsView.applySecondaryButtonStyle(h0.underlined);
    }

    @NotNull
    public final com.disney.wdpro.commons.utils.a getAppVersionUtils() {
        com.disney.wdpro.commons.utils.a aVar = this.appVersionUtils;
        if (aVar != null) {
            return aVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("appVersionUtils");
        return null;
    }

    @NotNull
    public final PicassoUtils getPicassoUtils() {
        PicassoUtils picassoUtils = this.picassoUtils;
        if (picassoUtils != null) {
            return picassoUtils;
        }
        Intrinsics.throwUninitializedPropertyAccessException("picassoUtils");
        return null;
    }

    @NotNull
    public final RecommenderThemer getRecommenderThemer() {
        RecommenderThemer recommenderThemer = this.recommenderThemer;
        if (recommenderThemer != null) {
            return recommenderThemer;
        }
        Intrinsics.throwUninitializedPropertyAccessException("recommenderThemer");
        return null;
    }

    public /* bridge */ void handleAction(@NotNull Action action, @Nullable Map<String, String> map, @NotNull Set<String> set) {
        super.handleAction(action, map, set);
    }

    public /* bridge */ /* synthetic */ void onBindViewHolder(RecyclerView.g0 g0Var, com.disney.wdpro.commons.adapter.g gVar, List list) {
        super.onBindViewHolder(g0Var, gVar, list);
    }

    public final void setAppVersionUtils(@NotNull com.disney.wdpro.commons.utils.a aVar) {
        Intrinsics.checkNotNullParameter(aVar, "<set-?>");
        this.appVersionUtils = aVar;
    }

    public final void setPicassoUtils(@NotNull PicassoUtils picassoUtils) {
        Intrinsics.checkNotNullParameter(picassoUtils, "<set-?>");
        this.picassoUtils = picassoUtils;
    }

    public final void setRecommenderThemer(@NotNull RecommenderThemer recommenderThemer) {
        Intrinsics.checkNotNullParameter(recommenderThemer, "<set-?>");
        this.recommenderThemer = recommenderThemer;
    }

    public void handleAction(@NotNull Action action, @Nullable Map<String, String> analytics) {
        Function0 method;
        Intrinsics.checkNotNullParameter(action, "action");
        Action.MethodCall methodCall = action instanceof Action.MethodCall ? (Action.MethodCall) action : null;
        if (methodCall == null || (method = methodCall.getMethod()) == null) {
            return;
        }
        method.invoke();
    }

    @NotNull
    public ViewHolder onCreateViewHolder(@NotNull ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        CommonGetGeniePlusItemBinding commonGetGeniePlusItemBindingInflate = CommonGetGeniePlusItemBinding.inflate(LayoutInflater.from(parent.getContext()), parent, false);
        Intrinsics.checkNotNullExpressionValue(commonGetGeniePlusItemBindingInflate, "inflate(...)");
        return new ViewHolder(commonGetGeniePlusItemBindingInflate);
    }

    public void onBindViewHolder(@NotNull ViewHolder holder, @NotNull final GetGeniePlusItemViewType item) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(item, ScanAndGoApiPathConstants.PATH_ITEM);
        Action.MethodCall methodCall = new Action.MethodCall(new Function0() { // from class: com.disney.wdpro.recommender.ui.common.e
            public final Object invoke() {
                return GetGeniePlusItemAdapter.onBindViewHolder$lambda$0(this.a, item);
            }
        });
        ItineraryBannerData bannerStateType = item.getBannerStateType();
        String geniePlusSalesStartTime = item.getGeniePlusSalesStartTime();
        if (geniePlusSalesStartTime == null) {
            geniePlusSalesStartTime = "";
        }
        setUpGeniePlusBannerContent(holder, methodCall, bannerStateType, geniePlusSalesStartTime, item.getGeniePlusPrice());
    }

    @Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u000e\n\u0002\u0010\b\n\u0002\b\u000b\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0087\b\u0018\u00002\u00020\u00012\u00020\u0002B7\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\b\u0010\t\u001a\u0004\u0018\u00010\n\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\f\u0010\rJ\b\u0010\u0018\u001a\u00020\u0019H\u0016J\u0010\u0010\u001a\u001a\u00020\u00042\u0006\u0010\u001b\u001a\u00020\u0002H\u0016J\u0010\u0010\u001c\u001a\u00020\u00042\u0006\u0010\u001b\u001a\u00020\u0002H\u0016J\t\u0010\u001d\u001a\u00020\u0004HÆ\u0003J\t\u0010\u001e\u001a\u00020\u0006HÆ\u0003J\u000b\u0010\u001f\u001a\u0004\u0018\u00010\bHÆ\u0003J\u0010\u0010 \u001a\u0004\u0018\u00010\nHÆ\u0003¢\u0006\u0002\u0010\u0015J\u000b\u0010!\u001a\u0004\u0018\u00010\bHÆ\u0003JF\u0010\"\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00042\b\b\u0002\u0010\u0005\u001a\u00020\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\bHÆ\u0001¢\u0006\u0002\u0010#J\u0013\u0010$\u001a\u00020\u00042\b\u0010\u001b\u001a\u0004\u0018\u00010%HÖ\u0003J\t\u0010&\u001a\u00020\u0019HÖ\u0001J\t\u0010'\u001a\u00020\bHÖ\u0001R\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0015\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\n\n\u0002\u0010\u0016\u001a\u0004\b\u0014\u0010\u0015R\u0013\u0010\u000b\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0013¨\u0006("}, d2 = {"Lcom/disney/wdpro/recommender/ui/common/GetGeniePlusItemAdapter$GetGeniePlusItemViewType;", "Lcom/disney/wdpro/recommender/ui/utils/AccessibleRecyclerViewItem;", "Lcom/disney/wdpro/ma/support/list_ui/adapter/model/MADiffUtilAdapterItem;", "hasGeniePlus", "", "bannerStateType", "Lcom/disney/wdpro/recommender/cms/database/dto/model/ItineraryBannerData;", "geniePlusSalesStartTime", "", "geniePlusPrice", "", "deeplink", "<init>", "(ZLcom/disney/wdpro/recommender/cms/database/dto/model/ItineraryBannerData;Ljava/lang/String;Ljava/lang/Float;Ljava/lang/String;)V", "getHasGeniePlus", "()Z", "getBannerStateType", "()Lcom/disney/wdpro/recommender/cms/database/dto/model/ItineraryBannerData;", "getGeniePlusSalesStartTime", "()Ljava/lang/String;", "getGeniePlusPrice", "()Ljava/lang/Float;", "Ljava/lang/Float;", "getDeeplink", "getViewType", "", "compareContentTo", "other", "isTheSameAs", "component1", "component2", "component3", "component4", "component5", "copy", "(ZLcom/disney/wdpro/recommender/cms/database/dto/model/ItineraryBannerData;Ljava/lang/String;Ljava/lang/Float;Ljava/lang/String;)Lcom/disney/wdpro/recommender/ui/common/GetGeniePlusItemAdapter$GetGeniePlusItemViewType;", "equals", "", "hashCode", "toString", "recommender-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
    public static final /* data */ class GetGeniePlusItemViewType extends AccessibleRecyclerViewItem implements MADiffUtilAdapterItem {
        public static final int $stable = 8;

        @NotNull
        private final ItineraryBannerData bannerStateType;

        @Nullable
        private final String deeplink;

        @Nullable
        private final Float geniePlusPrice;

        @Nullable
        private final String geniePlusSalesStartTime;
        private final boolean hasGeniePlus;

        public GetGeniePlusItemViewType(boolean z, @NotNull ItineraryBannerData itineraryBannerData, @Nullable String str, @Nullable Float f, @Nullable String str2) {
            Intrinsics.checkNotNullParameter(itineraryBannerData, "bannerStateType");
            this.hasGeniePlus = z;
            this.bannerStateType = itineraryBannerData;
            this.geniePlusSalesStartTime = str;
            this.geniePlusPrice = f;
            this.deeplink = str2;
        }

        public static /* synthetic */ GetGeniePlusItemViewType copy$default(GetGeniePlusItemViewType getGeniePlusItemViewType, boolean z, ItineraryBannerData itineraryBannerData, String str, Float f, String str2, int i, Object obj) {
            if ((i & 1) != 0) {
                z = getGeniePlusItemViewType.hasGeniePlus;
            }
            if ((i & 2) != 0) {
                itineraryBannerData = getGeniePlusItemViewType.bannerStateType;
            }
            if ((i & 4) != 0) {
                str = getGeniePlusItemViewType.geniePlusSalesStartTime;
            }
            if ((i & 8) != 0) {
                f = getGeniePlusItemViewType.geniePlusPrice;
            }
            if ((i & 16) != 0) {
                str2 = getGeniePlusItemViewType.deeplink;
            }
            String str3 = str2;
            String str4 = str;
            return getGeniePlusItemViewType.copy(z, itineraryBannerData, str4, f, str3);
        }

        public boolean compareContentTo(@NotNull MADiffUtilAdapterItem other) {
            Intrinsics.checkNotNullParameter(other, "other");
            return (other instanceof GetGeniePlusItemViewType) && Intrinsics.areEqual(this, other);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final boolean getHasGeniePlus() {
            return this.hasGeniePlus;
        }

        @NotNull
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final ItineraryBannerData getBannerStateType() {
            return this.bannerStateType;
        }

        @Nullable
        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getGeniePlusSalesStartTime() {
            return this.geniePlusSalesStartTime;
        }

        @Nullable
        /* JADX INFO: renamed from: component4, reason: from getter */
        public final Float getGeniePlusPrice() {
            return this.geniePlusPrice;
        }

        @Nullable
        /* JADX INFO: renamed from: component5, reason: from getter */
        public final String getDeeplink() {
            return this.deeplink;
        }

        @NotNull
        public final GetGeniePlusItemViewType copy(boolean hasGeniePlus, @NotNull ItineraryBannerData bannerStateType, @Nullable String geniePlusSalesStartTime, @Nullable Float geniePlusPrice, @Nullable String deeplink) {
            Intrinsics.checkNotNullParameter(bannerStateType, "bannerStateType");
            return new GetGeniePlusItemViewType(hasGeniePlus, bannerStateType, geniePlusSalesStartTime, geniePlusPrice, deeplink);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof GetGeniePlusItemViewType)) {
                return false;
            }
            GetGeniePlusItemViewType getGeniePlusItemViewType = (GetGeniePlusItemViewType) other;
            return this.hasGeniePlus == getGeniePlusItemViewType.hasGeniePlus && Intrinsics.areEqual(this.bannerStateType, getGeniePlusItemViewType.bannerStateType) && Intrinsics.areEqual(this.geniePlusSalesStartTime, getGeniePlusItemViewType.geniePlusSalesStartTime) && Intrinsics.areEqual(this.geniePlusPrice, getGeniePlusItemViewType.geniePlusPrice) && Intrinsics.areEqual(this.deeplink, getGeniePlusItemViewType.deeplink);
        }

        @NotNull
        public final ItineraryBannerData getBannerStateType() {
            return this.bannerStateType;
        }

        @Nullable
        public final String getDeeplink() {
            return this.deeplink;
        }

        @Nullable
        public final Float getGeniePlusPrice() {
            return this.geniePlusPrice;
        }

        @Nullable
        public final String getGeniePlusSalesStartTime() {
            return this.geniePlusSalesStartTime;
        }

        public final boolean getHasGeniePlus() {
            return this.hasGeniePlus;
        }

        @Override // com.disney.wdpro.recommender.ui.utils.AccessibleRecyclerViewItem
        public int getViewType() {
            return GetGeniePlusItemAdapter.VIEW_TYPE;
        }

        public int hashCode() {
            int iHashCode = ((Boolean.hashCode(this.hasGeniePlus) * 31) + this.bannerStateType.hashCode()) * 31;
            String str = this.geniePlusSalesStartTime;
            int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
            Float f = this.geniePlusPrice;
            int iHashCode3 = (iHashCode2 + (f == null ? 0 : f.hashCode())) * 31;
            String str2 = this.deeplink;
            return iHashCode3 + (str2 != null ? str2.hashCode() : 0);
        }

        public boolean isTheSameAs(@NotNull MADiffUtilAdapterItem other) {
            Intrinsics.checkNotNullParameter(other, "other");
            return other instanceof GetGeniePlusItemViewType;
        }

        @NotNull
        public String toString() {
            return "GetGeniePlusItemViewType(hasGeniePlus=" + this.hasGeniePlus + ", bannerStateType=" + this.bannerStateType + ", geniePlusSalesStartTime=" + this.geniePlusSalesStartTime + ", geniePlusPrice=" + this.geniePlusPrice + ", deeplink=" + this.deeplink + ")";
        }

        public /* synthetic */ GetGeniePlusItemViewType(boolean z, ItineraryBannerData itineraryBannerData, String str, Float f, String str2, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(z, itineraryBannerData, str, f, (i & 16) != 0 ? null : str2);
        }
    }
}
