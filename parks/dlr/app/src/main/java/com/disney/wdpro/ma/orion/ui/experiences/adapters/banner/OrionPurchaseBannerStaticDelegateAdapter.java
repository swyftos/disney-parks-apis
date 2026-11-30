package com.disney.wdpro.ma.orion.ui.experiences.adapters.banner;

import android.content.Context;
import android.util.AttributeSet;
import android.view.ViewGroup;
import androidx.compose.ui.platform.ComposeView;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.commons.adapter.g;
import com.disney.wdpro.ma.jetpack.compose.transition.recyclerview.MAComposeDelegateAdapter;
import com.disney.wdpro.ma.jetpack.compose.transition.recyclerview.MAComposeViewHolder;
import com.disney.wdpro.ma.orion.ui.experiences.adapters.banner.composable.MessageStyle;
import com.disney.wdpro.ma.orion.ui.experiences.adapters.banner.composable.OrionPurchaseBannerStaticComposableKt;
import com.disney.wdpro.ma.orion.ui.experiences.banner.common.OrionAnnotatedStringHelper;
import com.disney.wdpro.ma.support.assets.MAAssetType;
import com.disney.wdpro.ma.support.list_ui.adapter.model.MADiffUtilAdapterItem;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import n1.m;
import n1.w;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import v1.v;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\b\u0007\u0018\u0000 \u00132\u0012\u0012\b\u0012\u00060\u0002R\u00020\u0000\u0012\u0004\u0012\u00020\u00030\u0001:\u0003\u0011\u0012\u0013B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0014\u0010\n\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u000b\u001a\u00020\fH\u0016J\u001c\u0010\r\u001a\u00020\u000e2\n\u0010\u000f\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u0010\u001a\u00020\u0003H\u0016R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\t¨\u0006\u0014"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/experiences/adapters/banner/OrionPurchaseBannerStaticDelegateAdapter;", "Lcom/disney/wdpro/ma/jetpack/compose/transition/recyclerview/MAComposeDelegateAdapter;", "Lcom/disney/wdpro/ma/orion/ui/experiences/adapters/banner/OrionPurchaseBannerStaticDelegateAdapter$ViewHolder;", "Lcom/disney/wdpro/ma/orion/ui/experiences/adapters/banner/OrionPurchaseBannerStaticDelegateAdapter$Model;", "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "getContext", "()Landroid/content/Context;", "onCreateViewHolder", "parent", "Landroid/view/ViewGroup;", "onBindViewHolder", "", "holder", "item", "ViewHolder", "Model", "Companion", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class OrionPurchaseBannerStaticDelegateAdapter implements MAComposeDelegateAdapter<ViewHolder, Model> {
    public static final int VIEW_TYPE = 814;

    @NotNull
    private final Context context;
    public static final int $stable = 8;

    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000e\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\n"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/experiences/adapters/banner/OrionPurchaseBannerStaticDelegateAdapter$ViewHolder;", "Lcom/disney/wdpro/ma/jetpack/compose/transition/recyclerview/MAComposeViewHolder;", "composeView", "Landroidx/compose/ui/platform/ComposeView;", "<init>", "(Lcom/disney/wdpro/ma/orion/ui/experiences/adapters/banner/OrionPurchaseBannerStaticDelegateAdapter;Landroidx/compose/ui/platform/ComposeView;)V", "bind", "", "model", "Lcom/disney/wdpro/ma/orion/ui/experiences/adapters/banner/OrionPurchaseBannerStaticDelegateAdapter$Model;", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public final class ViewHolder extends MAComposeViewHolder {

        @NotNull
        private final ComposeView composeView;
        final /* synthetic */ OrionPurchaseBannerStaticDelegateAdapter this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ViewHolder(@NotNull OrionPurchaseBannerStaticDelegateAdapter orionPurchaseBannerStaticDelegateAdapter, ComposeView composeView) {
            super(composeView);
            Intrinsics.checkNotNullParameter(composeView, "composeView");
            this.this$0 = orionPurchaseBannerStaticDelegateAdapter;
            this.composeView = composeView;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit bind$lambda$0(Model model, m mVar, int i) {
            if (mVar.e((i & 3) != 2, i & 1)) {
                if (w.P()) {
                    w.Y(-117886246, i, -1, "com.disney.wdpro.ma.orion.ui.experiences.adapters.banner.OrionPurchaseBannerStaticDelegateAdapter.ViewHolder.bind.<anonymous> (OrionPurchaseBannerStaticDelegateAdapter.kt:33)");
                }
                OrionPurchaseBannerStaticComposableKt.OrionPurchaseBannerStaticComposable(null, model, mVar, 0, 1);
                if (w.P()) {
                    w.X();
                }
            } else {
                mVar.n();
            }
            return Unit.INSTANCE;
        }

        public final void bind(@NotNull final Model model) {
            Intrinsics.checkNotNullParameter(model, "model");
            this.composeView.setContent(v.c(-117886246, true, new Function2() { // from class: com.disney.wdpro.ma.orion.ui.experiences.adapters.banner.a
                public final Object invoke(Object obj, Object obj2) {
                    return OrionPurchaseBannerStaticDelegateAdapter.ViewHolder.bind$lambda$0(model, (m) obj, ((Integer) obj2).intValue());
                }
            }));
        }
    }

    public OrionPurchaseBannerStaticDelegateAdapter(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.context = context;
    }

    @NotNull
    public final Context getContext() {
        return this.context;
    }

    public /* bridge */ /* synthetic */ void onBindViewHolder(RecyclerView.g0 g0Var, g gVar, List list) {
        onBindViewHolder((ViewHolder) g0Var, (Model) gVar, (List<? extends Object>) list);
    }

    public /* bridge */ void onViewRecycled(@NotNull ViewHolder viewHolder) {
        super.onViewRecycled(viewHolder);
    }

    @NotNull
    /* JADX INFO: renamed from: onCreateViewHolder, reason: collision with other method in class and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
    public ViewHolder m250onCreateViewHolder(@NotNull ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        Context context = parent.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        return new ViewHolder(this, new ComposeView(context, (AttributeSet) null, 0, 6, (DefaultConstructorMarker) null));
    }

    public /* bridge */ /* synthetic */ void onBindViewHolder(MAComposeViewHolder mAComposeViewHolder, g gVar, List list) {
        onBindViewHolder((ViewHolder) mAComposeViewHolder, (Model) gVar, (List<? extends Object>) list);
    }

    public /* bridge */ void onBindViewHolder(@NotNull ViewHolder viewHolder, @NotNull Model model, @Nullable List<? extends Object> list) {
        super.onBindViewHolder(viewHolder, model, list);
    }

    public void onBindViewHolder(@NotNull ViewHolder holder, @NotNull Model item) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(item, "item");
        holder.bind(item);
    }

    @Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0018\n\u0002\u0010\b\n\u0002\b\u000e\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0087\b\u0018\u00002\u00020\u0001B\u0087\u0001\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\u0006\u0010\t\u001a\u00020\n\u0012\u0006\u0010\u000b\u001a\u00020\f\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\f\u0012\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f\u0012\b\b\u0002\u0010\u0011\u001a\u00020\u0012\u0012\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0014¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010)\u001a\u00020\u00122\u0006\u0010*\u001a\u00020\u0001H\u0016J\u0010\u0010+\u001a\u00020\u00122\u0006\u0010*\u001a\u00020\u0001H\u0016J\b\u0010,\u001a\u00020-H\u0016J\t\u0010.\u001a\u00020\u0003HÆ\u0003J\u000b\u0010/\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00100\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00101\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00102\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u00103\u001a\u00020\u0003HÆ\u0003J\t\u00104\u001a\u00020\nHÆ\u0003J\t\u00105\u001a\u00020\fHÆ\u0003J\u000b\u00106\u001a\u0004\u0018\u00010\fHÆ\u0003J\u000f\u00107\u001a\b\u0012\u0004\u0012\u00020\u00100\u000fHÆ\u0003J\t\u00108\u001a\u00020\u0012HÆ\u0003J\u000b\u00109\u001a\u0004\u0018\u00010\u0014HÆ\u0003J\u0093\u0001\u0010:\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\n2\b\b\u0002\u0010\u000b\u001a\u00020\f2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\f2\u000e\b\u0002\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f2\b\b\u0002\u0010\u0011\u001a\u00020\u00122\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0014HÆ\u0001J\u0013\u0010;\u001a\u00020\u00122\b\u0010*\u001a\u0004\u0018\u00010<HÖ\u0003J\t\u0010=\u001a\u00020-HÖ\u0001J\t\u0010>\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0018R\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0018R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0018R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0018R\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u0018R\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001fR\u0011\u0010\u000b\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b \u0010!R\u0013\u0010\r\u001a\u0004\u0018\u00010\f¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010!R\u0017\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f¢\u0006\b\n\u0000\u001a\u0004\b#\u0010$R\u0011\u0010\u0011\u001a\u00020\u0012¢\u0006\b\n\u0000\u001a\u0004\b%\u0010&R\u0013\u0010\u0013\u001a\u0004\u0018\u00010\u0014¢\u0006\b\n\u0000\u001a\u0004\b'\u0010(¨\u0006?"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/experiences/adapters/banner/OrionPurchaseBannerStaticDelegateAdapter$Model;", "Lcom/disney/wdpro/ma/support/list_ui/adapter/model/MADiffUtilAdapterItem;", "title", "", "subTitle", "spanString", "span2String", "spanSubTitleString", "contentDescription", "messageStyle", "Lcom/disney/wdpro/ma/orion/ui/experiences/adapters/banner/composable/MessageStyle;", "genieAsset", "Lcom/disney/wdpro/ma/support/assets/MAAssetType;", "nextAsset", "geniePlusBannerSelection", "Lkotlin/Function0;", "", "clickable", "", "annotatedStringHelper", "Lcom/disney/wdpro/ma/orion/ui/experiences/banner/common/OrionAnnotatedStringHelper;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/ma/orion/ui/experiences/adapters/banner/composable/MessageStyle;Lcom/disney/wdpro/ma/support/assets/MAAssetType;Lcom/disney/wdpro/ma/support/assets/MAAssetType;Lkotlin/jvm/functions/Function0;ZLcom/disney/wdpro/ma/orion/ui/experiences/banner/common/OrionAnnotatedStringHelper;)V", "getTitle", "()Ljava/lang/String;", "getSubTitle", "getSpanString", "getSpan2String", "getSpanSubTitleString", "getContentDescription", "getMessageStyle", "()Lcom/disney/wdpro/ma/orion/ui/experiences/adapters/banner/composable/MessageStyle;", "getGenieAsset", "()Lcom/disney/wdpro/ma/support/assets/MAAssetType;", "getNextAsset", "getGeniePlusBannerSelection", "()Lkotlin/jvm/functions/Function0;", "getClickable", "()Z", "getAnnotatedStringHelper", "()Lcom/disney/wdpro/ma/orion/ui/experiences/banner/common/OrionAnnotatedStringHelper;", "compareContentTo", "other", "isTheSameAs", "getViewType", "", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "copy", "equals", "", "hashCode", "toString", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class Model implements MADiffUtilAdapterItem {
        public static final int $stable = 8;

        @Nullable
        private final OrionAnnotatedStringHelper annotatedStringHelper;
        private final boolean clickable;

        @NotNull
        private final String contentDescription;

        @NotNull
        private final MAAssetType genieAsset;

        @NotNull
        private final Function0<Unit> geniePlusBannerSelection;

        @NotNull
        private final MessageStyle messageStyle;

        @Nullable
        private final MAAssetType nextAsset;

        @Nullable
        private final String span2String;

        @Nullable
        private final String spanString;

        @Nullable
        private final String spanSubTitleString;

        @Nullable
        private final String subTitle;

        @NotNull
        private final String title;

        public Model(@NotNull String str, @Nullable String str2, @Nullable String str3, @Nullable String str4, @Nullable String str5, @NotNull String str6, @NotNull MessageStyle messageStyle, @NotNull MAAssetType mAAssetType, @Nullable MAAssetType mAAssetType2, @NotNull Function0<Unit> function0, boolean z, @Nullable OrionAnnotatedStringHelper orionAnnotatedStringHelper) {
            Intrinsics.checkNotNullParameter(str, "title");
            Intrinsics.checkNotNullParameter(str6, "contentDescription");
            Intrinsics.checkNotNullParameter(messageStyle, "messageStyle");
            Intrinsics.checkNotNullParameter(mAAssetType, "genieAsset");
            Intrinsics.checkNotNullParameter(function0, "geniePlusBannerSelection");
            this.title = str;
            this.subTitle = str2;
            this.spanString = str3;
            this.span2String = str4;
            this.spanSubTitleString = str5;
            this.contentDescription = str6;
            this.messageStyle = messageStyle;
            this.genieAsset = mAAssetType;
            this.nextAsset = mAAssetType2;
            this.geniePlusBannerSelection = function0;
            this.clickable = z;
            this.annotatedStringHelper = orionAnnotatedStringHelper;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ Model copy$default(Model model, String str, String str2, String str3, String str4, String str5, String str6, MessageStyle messageStyle, MAAssetType mAAssetType, MAAssetType mAAssetType2, Function0 function0, boolean z, OrionAnnotatedStringHelper orionAnnotatedStringHelper, int i, Object obj) {
            if ((i & 1) != 0) {
                str = model.title;
            }
            if ((i & 2) != 0) {
                str2 = model.subTitle;
            }
            if ((i & 4) != 0) {
                str3 = model.spanString;
            }
            if ((i & 8) != 0) {
                str4 = model.span2String;
            }
            if ((i & 16) != 0) {
                str5 = model.spanSubTitleString;
            }
            if ((i & 32) != 0) {
                str6 = model.contentDescription;
            }
            if ((i & 64) != 0) {
                messageStyle = model.messageStyle;
            }
            if ((i & 128) != 0) {
                mAAssetType = model.genieAsset;
            }
            if ((i & 256) != 0) {
                mAAssetType2 = model.nextAsset;
            }
            if ((i & 512) != 0) {
                function0 = model.geniePlusBannerSelection;
            }
            if ((i & 1024) != 0) {
                z = model.clickable;
            }
            if ((i & 2048) != 0) {
                orionAnnotatedStringHelper = model.annotatedStringHelper;
            }
            boolean z2 = z;
            OrionAnnotatedStringHelper orionAnnotatedStringHelper2 = orionAnnotatedStringHelper;
            MAAssetType mAAssetType3 = mAAssetType2;
            Function0 function1 = function0;
            MessageStyle messageStyle2 = messageStyle;
            MAAssetType mAAssetType4 = mAAssetType;
            String str7 = str5;
            String str8 = str6;
            return model.copy(str, str2, str3, str4, str7, str8, messageStyle2, mAAssetType4, mAAssetType3, function1, z2, orionAnnotatedStringHelper2);
        }

        public boolean compareContentTo(@NotNull MADiffUtilAdapterItem other) {
            Intrinsics.checkNotNullParameter(other, "other");
            return (other instanceof Model) && Intrinsics.areEqual(((Model) other).title, this.title);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getTitle() {
            return this.title;
        }

        @NotNull
        public final Function0<Unit> component10() {
            return this.geniePlusBannerSelection;
        }

        /* JADX INFO: renamed from: component11, reason: from getter */
        public final boolean getClickable() {
            return this.clickable;
        }

        @Nullable
        /* JADX INFO: renamed from: component12, reason: from getter */
        public final OrionAnnotatedStringHelper getAnnotatedStringHelper() {
            return this.annotatedStringHelper;
        }

        @Nullable
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getSubTitle() {
            return this.subTitle;
        }

        @Nullable
        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getSpanString() {
            return this.spanString;
        }

        @Nullable
        /* JADX INFO: renamed from: component4, reason: from getter */
        public final String getSpan2String() {
            return this.span2String;
        }

        @Nullable
        /* JADX INFO: renamed from: component5, reason: from getter */
        public final String getSpanSubTitleString() {
            return this.spanSubTitleString;
        }

        @NotNull
        /* JADX INFO: renamed from: component6, reason: from getter */
        public final String getContentDescription() {
            return this.contentDescription;
        }

        @NotNull
        /* JADX INFO: renamed from: component7, reason: from getter */
        public final MessageStyle getMessageStyle() {
            return this.messageStyle;
        }

        @NotNull
        /* JADX INFO: renamed from: component8, reason: from getter */
        public final MAAssetType getGenieAsset() {
            return this.genieAsset;
        }

        @Nullable
        /* JADX INFO: renamed from: component9, reason: from getter */
        public final MAAssetType getNextAsset() {
            return this.nextAsset;
        }

        @NotNull
        public final Model copy(@NotNull String title, @Nullable String subTitle, @Nullable String spanString, @Nullable String span2String, @Nullable String spanSubTitleString, @NotNull String contentDescription, @NotNull MessageStyle messageStyle, @NotNull MAAssetType genieAsset, @Nullable MAAssetType nextAsset, @NotNull Function0<Unit> geniePlusBannerSelection, boolean clickable, @Nullable OrionAnnotatedStringHelper annotatedStringHelper) {
            Intrinsics.checkNotNullParameter(title, "title");
            Intrinsics.checkNotNullParameter(contentDescription, "contentDescription");
            Intrinsics.checkNotNullParameter(messageStyle, "messageStyle");
            Intrinsics.checkNotNullParameter(genieAsset, "genieAsset");
            Intrinsics.checkNotNullParameter(geniePlusBannerSelection, "geniePlusBannerSelection");
            return new Model(title, subTitle, spanString, span2String, spanSubTitleString, contentDescription, messageStyle, genieAsset, nextAsset, geniePlusBannerSelection, clickable, annotatedStringHelper);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Model)) {
                return false;
            }
            Model model = (Model) other;
            return Intrinsics.areEqual(this.title, model.title) && Intrinsics.areEqual(this.subTitle, model.subTitle) && Intrinsics.areEqual(this.spanString, model.spanString) && Intrinsics.areEqual(this.span2String, model.span2String) && Intrinsics.areEqual(this.spanSubTitleString, model.spanSubTitleString) && Intrinsics.areEqual(this.contentDescription, model.contentDescription) && Intrinsics.areEqual(this.messageStyle, model.messageStyle) && Intrinsics.areEqual(this.genieAsset, model.genieAsset) && Intrinsics.areEqual(this.nextAsset, model.nextAsset) && Intrinsics.areEqual(this.geniePlusBannerSelection, model.geniePlusBannerSelection) && this.clickable == model.clickable && Intrinsics.areEqual(this.annotatedStringHelper, model.annotatedStringHelper);
        }

        @Nullable
        public final OrionAnnotatedStringHelper getAnnotatedStringHelper() {
            return this.annotatedStringHelper;
        }

        public final boolean getClickable() {
            return this.clickable;
        }

        @NotNull
        public final String getContentDescription() {
            return this.contentDescription;
        }

        @NotNull
        public final MAAssetType getGenieAsset() {
            return this.genieAsset;
        }

        @NotNull
        public final Function0<Unit> getGeniePlusBannerSelection() {
            return this.geniePlusBannerSelection;
        }

        @NotNull
        public final MessageStyle getMessageStyle() {
            return this.messageStyle;
        }

        @Nullable
        public final MAAssetType getNextAsset() {
            return this.nextAsset;
        }

        @Nullable
        public final String getSpan2String() {
            return this.span2String;
        }

        @Nullable
        public final String getSpanString() {
            return this.spanString;
        }

        @Nullable
        public final String getSpanSubTitleString() {
            return this.spanSubTitleString;
        }

        @Nullable
        public final String getSubTitle() {
            return this.subTitle;
        }

        @NotNull
        public final String getTitle() {
            return this.title;
        }

        public int getViewType() {
            return 814;
        }

        public int hashCode() {
            int iHashCode = this.title.hashCode() * 31;
            String str = this.subTitle;
            int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
            String str2 = this.spanString;
            int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
            String str3 = this.span2String;
            int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
            String str4 = this.spanSubTitleString;
            int iHashCode5 = (((((((iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31) + this.contentDescription.hashCode()) * 31) + this.messageStyle.hashCode()) * 31) + this.genieAsset.hashCode()) * 31;
            MAAssetType mAAssetType = this.nextAsset;
            int iHashCode6 = (((((iHashCode5 + (mAAssetType == null ? 0 : mAAssetType.hashCode())) * 31) + this.geniePlusBannerSelection.hashCode()) * 31) + Boolean.hashCode(this.clickable)) * 31;
            OrionAnnotatedStringHelper orionAnnotatedStringHelper = this.annotatedStringHelper;
            return iHashCode6 + (orionAnnotatedStringHelper != null ? orionAnnotatedStringHelper.hashCode() : 0);
        }

        public boolean isTheSameAs(@NotNull MADiffUtilAdapterItem other) {
            Intrinsics.checkNotNullParameter(other, "other");
            return (other instanceof Model) && Intrinsics.areEqual(((Model) other).title, this.title);
        }

        @NotNull
        public String toString() {
            return "Model(title=" + this.title + ", subTitle=" + this.subTitle + ", spanString=" + this.spanString + ", span2String=" + this.span2String + ", spanSubTitleString=" + this.spanSubTitleString + ", contentDescription=" + this.contentDescription + ", messageStyle=" + this.messageStyle + ", genieAsset=" + this.genieAsset + ", nextAsset=" + this.nextAsset + ", geniePlusBannerSelection=" + this.geniePlusBannerSelection + ", clickable=" + this.clickable + ", annotatedStringHelper=" + this.annotatedStringHelper + ")";
        }

        public /* synthetic */ Model(String str, String str2, String str3, String str4, String str5, String str6, MessageStyle messageStyle, MAAssetType mAAssetType, MAAssetType mAAssetType2, Function0 function0, boolean z, OrionAnnotatedStringHelper orionAnnotatedStringHelper, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, (i & 2) != 0 ? null : str2, (i & 4) != 0 ? null : str3, (i & 8) != 0 ? null : str4, (i & 16) != 0 ? null : str5, str6, messageStyle, mAAssetType, (i & 256) != 0 ? null : mAAssetType2, function0, (i & 1024) != 0 ? false : z, (i & 2048) != 0 ? null : orionAnnotatedStringHelper);
        }
    }
}
