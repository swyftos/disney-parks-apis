package com.disney.wdpro.ma.orion.ui.experiences.banner.adapters;

import android.content.Context;
import android.util.AttributeSet;
import android.view.ViewGroup;
import androidx.compose.ui.platform.ComposeView;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.commons.adapter.g;
import com.disney.wdpro.ma.jetpack.compose.transition.recyclerview.MAComposeDelegateAdapter;
import com.disney.wdpro.ma.jetpack.compose.transition.recyclerview.MAComposeViewHolder;
import com.disney.wdpro.ma.orion.ui.R;
import com.disney.wdpro.ma.orion.ui.experiences.banner.adapters.composable.CtaHeadingStyle;
import com.disney.wdpro.ma.orion.ui.experiences.banner.adapters.composable.OrionTipBoardSmartBannerMessageComposableKt;
import com.disney.wdpro.ma.orion.ui.experiences.banner.common.OrionAnnotatedStringHelper;
import com.disney.wdpro.ma.support.core.common.TextWithAccessibility;
import com.disney.wdpro.ma.support.list_ui.adapter.model.MADiffUtilAdapterItem;
import com.disney.wdpro.ma.view_commons.configs.MAContainerConfig;
import com.disney.wdpro.ma.view_commons.extensions.MAViewGroupExtensions;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import n1.m;
import n1.w;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import v1.v;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\b\u0007\u0018\u0000 \u000f2\u0012\u0012\b\u0012\u00060\u0002R\u00020\u0000\u0012\u0004\u0012\u00020\u00030\u0001:\u0003\r\u000e\u000fB\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u0014\u0010\u0006\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u0007\u001a\u00020\bH\u0016J\u001c\u0010\t\u001a\u00020\n2\n\u0010\u000b\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\f\u001a\u00020\u0003H\u0016¨\u0006\u0010"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/experiences/banner/adapters/OrionTipBoardSmartBannerMessageDelegateAdapter;", "Lcom/disney/wdpro/ma/jetpack/compose/transition/recyclerview/MAComposeDelegateAdapter;", "Lcom/disney/wdpro/ma/orion/ui/experiences/banner/adapters/OrionTipBoardSmartBannerMessageDelegateAdapter$ViewHolder;", "Lcom/disney/wdpro/ma/orion/ui/experiences/banner/adapters/OrionTipBoardSmartBannerMessageDelegateAdapter$Model;", "<init>", "()V", "onCreateViewHolder", "parent", "Landroid/view/ViewGroup;", "onBindViewHolder", "", "holder", "item", "ViewHolder", "Model", "Companion", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class OrionTipBoardSmartBannerMessageDelegateAdapter implements MAComposeDelegateAdapter<ViewHolder, Model> {
    public static final int $stable = 0;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    private static final int VIEW_TYPE = R.id.orion_tipboard_genie_plus_banner_message_delegate_adapter;

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/experiences/banner/adapters/OrionTipBoardSmartBannerMessageDelegateAdapter$Companion;", "", "<init>", "()V", "VIEW_TYPE", "", "getVIEW_TYPE", "()I", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final int getVIEW_TYPE() {
            return OrionTipBoardSmartBannerMessageDelegateAdapter.VIEW_TYPE;
        }

        private Companion() {
        }
    }

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0004\u0018\u00002\u00020\u00012\u00020\u0002B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\u000e\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nR\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000b"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/experiences/banner/adapters/OrionTipBoardSmartBannerMessageDelegateAdapter$ViewHolder;", "Lcom/disney/wdpro/ma/jetpack/compose/transition/recyclerview/MAComposeViewHolder;", "Lcom/disney/wdpro/ma/view_commons/extensions/MAViewGroupExtensions;", "composeView", "Landroidx/compose/ui/platform/ComposeView;", "<init>", "(Lcom/disney/wdpro/ma/orion/ui/experiences/banner/adapters/OrionTipBoardSmartBannerMessageDelegateAdapter;Landroidx/compose/ui/platform/ComposeView;)V", "bind", "", "input", "Lcom/disney/wdpro/ma/orion/ui/experiences/banner/adapters/OrionTipBoardSmartBannerMessageDelegateAdapter$Model;", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public final class ViewHolder extends MAComposeViewHolder implements MAViewGroupExtensions {

        @NotNull
        private final ComposeView composeView;
        final /* synthetic */ OrionTipBoardSmartBannerMessageDelegateAdapter this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ViewHolder(@NotNull OrionTipBoardSmartBannerMessageDelegateAdapter orionTipBoardSmartBannerMessageDelegateAdapter, ComposeView composeView) {
            super(composeView);
            Intrinsics.checkNotNullParameter(composeView, "composeView");
            this.this$0 = orionTipBoardSmartBannerMessageDelegateAdapter;
            this.composeView = composeView;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit bind$lambda$0(Model model, m mVar, int i) {
            if (mVar.e((i & 3) != 2, i & 1)) {
                if (w.P()) {
                    w.Y(1987496490, i, -1, "com.disney.wdpro.ma.orion.ui.experiences.banner.adapters.OrionTipBoardSmartBannerMessageDelegateAdapter.ViewHolder.bind.<anonymous> (OrionTipBoardSmartBannerMessageDelegateAdapter.kt:28)");
                }
                OrionTipBoardSmartBannerMessageComposableKt.OrionTipBoardSmartBannerMessageComposable(null, model, mVar, 0, 1);
                if (w.P()) {
                    w.X();
                }
            } else {
                mVar.n();
            }
            return Unit.INSTANCE;
        }

        public /* bridge */ void applyContainerConfig(@NotNull ViewGroup viewGroup, @NotNull MAContainerConfig mAContainerConfig) {
            super.applyContainerConfig(viewGroup, mAContainerConfig);
        }

        public final void bind(@NotNull final Model input) {
            Intrinsics.checkNotNullParameter(input, "input");
            this.composeView.setContent(v.c(1987496490, true, new Function2() { // from class: com.disney.wdpro.ma.orion.ui.experiences.banner.adapters.c
                public final Object invoke(Object obj, Object obj2) {
                    return OrionTipBoardSmartBannerMessageDelegateAdapter.ViewHolder.bind$lambda$0(input, (m) obj, ((Integer) obj2).intValue());
                }
            }));
        }
    }

    public /* bridge */ /* synthetic */ void onBindViewHolder(RecyclerView.g0 g0Var, g gVar, List list) {
        onBindViewHolder((ViewHolder) g0Var, (Model) gVar, (List<? extends Object>) list);
    }

    public /* bridge */ void onViewRecycled(@NotNull ViewHolder viewHolder) {
        super.onViewRecycled(viewHolder);
    }

    @NotNull
    /* JADX INFO: renamed from: onCreateViewHolder, reason: collision with other method in class and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
    public ViewHolder m258onCreateViewHolder(@NotNull ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        Context context = parent.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        return new ViewHolder(this, new ComposeView(context, (AttributeSet) null, 0, 6, (DefaultConstructorMarker) null));
    }

    public /* bridge */ /* synthetic */ void onBindViewHolder(MAComposeViewHolder mAComposeViewHolder, g gVar, List list) {
        onBindViewHolder((ViewHolder) mAComposeViewHolder, (Model) gVar, (List<? extends Object>) list);
    }

    @Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0087\b\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u0001H\u0016J\u0010\u0010\u0017\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u0001H\u0016J\b\u0010\u0018\u001a\u00020\u0019H\u0016J\t\u0010\u001a\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u001b\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\t\u0010\u001c\u001a\u00020\u0007HÆ\u0003J\u000b\u0010\u001d\u001a\u0004\u0018\u00010\tHÆ\u0003J5\u0010\u001e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\tHÆ\u0001J\u0013\u0010\u001f\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010 HÖ\u0003J\t\u0010!\u001a\u00020\u0019HÖ\u0001J\t\u0010\"\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0013\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013¨\u0006#"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/experiences/banner/adapters/OrionTipBoardSmartBannerMessageDelegateAdapter$Model;", "Lcom/disney/wdpro/ma/support/list_ui/adapter/model/MADiffUtilAdapterItem;", "message", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "span", "", "ctaHeadingStyle", "Lcom/disney/wdpro/ma/orion/ui/experiences/banner/adapters/composable/CtaHeadingStyle;", "annotatedStringHelper", "Lcom/disney/wdpro/ma/orion/ui/experiences/banner/common/OrionAnnotatedStringHelper;", "<init>", "(Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Ljava/lang/String;Lcom/disney/wdpro/ma/orion/ui/experiences/banner/adapters/composable/CtaHeadingStyle;Lcom/disney/wdpro/ma/orion/ui/experiences/banner/common/OrionAnnotatedStringHelper;)V", "getMessage", "()Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "getSpan", "()Ljava/lang/String;", "getCtaHeadingStyle", "()Lcom/disney/wdpro/ma/orion/ui/experiences/banner/adapters/composable/CtaHeadingStyle;", "getAnnotatedStringHelper", "()Lcom/disney/wdpro/ma/orion/ui/experiences/banner/common/OrionAnnotatedStringHelper;", "compareContentTo", "", "other", "isTheSameAs", "getViewType", "", "component1", "component2", "component3", "component4", "copy", "equals", "", "hashCode", "toString", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class Model implements MADiffUtilAdapterItem {
        public static final int $stable = 8;

        @Nullable
        private final OrionAnnotatedStringHelper annotatedStringHelper;

        @NotNull
        private final CtaHeadingStyle ctaHeadingStyle;

        @NotNull
        private final TextWithAccessibility message;

        @Nullable
        private final String span;

        public Model(@NotNull TextWithAccessibility textWithAccessibility, @Nullable String str, @NotNull CtaHeadingStyle ctaHeadingStyle, @Nullable OrionAnnotatedStringHelper orionAnnotatedStringHelper) {
            Intrinsics.checkNotNullParameter(textWithAccessibility, "message");
            Intrinsics.checkNotNullParameter(ctaHeadingStyle, "ctaHeadingStyle");
            this.message = textWithAccessibility;
            this.span = str;
            this.ctaHeadingStyle = ctaHeadingStyle;
            this.annotatedStringHelper = orionAnnotatedStringHelper;
        }

        public static /* synthetic */ Model copy$default(Model model, TextWithAccessibility textWithAccessibility, String str, CtaHeadingStyle ctaHeadingStyle, OrionAnnotatedStringHelper orionAnnotatedStringHelper, int i, Object obj) {
            if ((i & 1) != 0) {
                textWithAccessibility = model.message;
            }
            if ((i & 2) != 0) {
                str = model.span;
            }
            if ((i & 4) != 0) {
                ctaHeadingStyle = model.ctaHeadingStyle;
            }
            if ((i & 8) != 0) {
                orionAnnotatedStringHelper = model.annotatedStringHelper;
            }
            return model.copy(textWithAccessibility, str, ctaHeadingStyle, orionAnnotatedStringHelper);
        }

        public boolean compareContentTo(@NotNull MADiffUtilAdapterItem other) {
            Intrinsics.checkNotNullParameter(other, "other");
            return Intrinsics.areEqual(this, other);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final TextWithAccessibility getMessage() {
            return this.message;
        }

        @Nullable
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getSpan() {
            return this.span;
        }

        @NotNull
        /* JADX INFO: renamed from: component3, reason: from getter */
        public final CtaHeadingStyle getCtaHeadingStyle() {
            return this.ctaHeadingStyle;
        }

        @Nullable
        /* JADX INFO: renamed from: component4, reason: from getter */
        public final OrionAnnotatedStringHelper getAnnotatedStringHelper() {
            return this.annotatedStringHelper;
        }

        @NotNull
        public final Model copy(@NotNull TextWithAccessibility message, @Nullable String span, @NotNull CtaHeadingStyle ctaHeadingStyle, @Nullable OrionAnnotatedStringHelper annotatedStringHelper) {
            Intrinsics.checkNotNullParameter(message, "message");
            Intrinsics.checkNotNullParameter(ctaHeadingStyle, "ctaHeadingStyle");
            return new Model(message, span, ctaHeadingStyle, annotatedStringHelper);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Model)) {
                return false;
            }
            Model model = (Model) other;
            return Intrinsics.areEqual(this.message, model.message) && Intrinsics.areEqual(this.span, model.span) && Intrinsics.areEqual(this.ctaHeadingStyle, model.ctaHeadingStyle) && Intrinsics.areEqual(this.annotatedStringHelper, model.annotatedStringHelper);
        }

        @Nullable
        public final OrionAnnotatedStringHelper getAnnotatedStringHelper() {
            return this.annotatedStringHelper;
        }

        @NotNull
        public final CtaHeadingStyle getCtaHeadingStyle() {
            return this.ctaHeadingStyle;
        }

        @NotNull
        public final TextWithAccessibility getMessage() {
            return this.message;
        }

        @Nullable
        public final String getSpan() {
            return this.span;
        }

        public int getViewType() {
            return OrionTipBoardSmartBannerMessageDelegateAdapter.INSTANCE.getVIEW_TYPE();
        }

        public int hashCode() {
            int iHashCode = this.message.hashCode() * 31;
            String str = this.span;
            int iHashCode2 = (((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.ctaHeadingStyle.hashCode()) * 31;
            OrionAnnotatedStringHelper orionAnnotatedStringHelper = this.annotatedStringHelper;
            return iHashCode2 + (orionAnnotatedStringHelper != null ? orionAnnotatedStringHelper.hashCode() : 0);
        }

        public boolean isTheSameAs(@NotNull MADiffUtilAdapterItem other) {
            Intrinsics.checkNotNullParameter(other, "other");
            return (other instanceof Model) && Intrinsics.areEqual(this.message, ((Model) other).message);
        }

        @NotNull
        public String toString() {
            return "Model(message=" + this.message + ", span=" + this.span + ", ctaHeadingStyle=" + this.ctaHeadingStyle + ", annotatedStringHelper=" + this.annotatedStringHelper + ")";
        }

        public /* synthetic */ Model(TextWithAccessibility textWithAccessibility, String str, CtaHeadingStyle ctaHeadingStyle, OrionAnnotatedStringHelper orionAnnotatedStringHelper, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(textWithAccessibility, (i & 2) != 0 ? null : str, ctaHeadingStyle, (i & 8) != 0 ? null : orionAnnotatedStringHelper);
        }
    }

    public /* bridge */ void onBindViewHolder(@NotNull ViewHolder viewHolder, @NotNull Model model, @Nullable List<? extends Object> list) {
        super.onBindViewHolder(viewHolder, model, list);
    }

    public void onBindViewHolder(@NotNull ViewHolder holder, @NotNull Model item) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(item, "item");
        holder.bind(item);
    }
}
