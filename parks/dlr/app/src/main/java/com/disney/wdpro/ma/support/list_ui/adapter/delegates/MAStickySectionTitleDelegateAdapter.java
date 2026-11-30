package com.disney.wdpro.ma.support.list_ui.adapter.delegates;

import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityManager;
import android.widget.Button;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.view.r0;
import androidx.core.widget.i;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.commons.adapter.g;
import com.disney.wdpro.ma.accessibility.MAViewAccessibilityExtensions;
import com.disney.wdpro.ma.accessibility.model.MAAccessibleViewType;
import com.disney.wdpro.ma.accessibility.model.MAAccessibleViewTypeKt;
import com.disney.wdpro.ma.support.core.extensions.ViewExtensionsKt;
import com.disney.wdpro.ma.support.list_ui.R;
import com.disney.wdpro.ma.support.list_ui.adapter.MAStickyViewType;
import com.disney.wdpro.ma.support.list_ui.adapter.accessibility.MAAccessibilityFocusableTitleViewType;
import com.disney.wdpro.ma.support.list_ui.adapter.config.MACtaConfig;
import com.disney.wdpro.ma.support.list_ui.adapter.config.MACtaConfigKt;
import com.disney.wdpro.ma.support.list_ui.adapter.model.MADiffUtilAdapterItem;
import java.util.List;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.ReplaceWith;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import y4.j;

/* JADX INFO: loaded from: dlr-dex\classes18.dex */
@Deprecated(message = "Replaced with MAStickyHeaderDelegateAdapter", replaceWith = @ReplaceWith(expression = "com.disney.wdpro.ma.support.list_ui.adapter.delegates.MAStickyHeaderDelegateAdapter", imports = {}))
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0006\b\u0007\u0018\u0000 \u00102\u0012\u0012\b\u0012\u00060\u0002R\u00020\u0000\u0012\u0004\u0012\u00020\u00030\u00012\u00020\u0004:\u0003\u0011\u0012\u0010B\u0007¢\u0006\u0004\b\u0005\u0010\u0006J\u001b\u0010\t\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ#\u0010\u000e\u001a\u00020\r2\n\u0010\u000b\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\f\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0013"}, d2 = {"Lcom/disney/wdpro/ma/support/list_ui/adapter/delegates/MAStickySectionTitleDelegateAdapter;", "Lcom/disney/wdpro/commons/adapter/c;", "Lcom/disney/wdpro/ma/support/list_ui/adapter/delegates/MAStickySectionTitleDelegateAdapter$MAStickySectionTitleViewHolder;", "Lcom/disney/wdpro/ma/support/list_ui/adapter/delegates/MAStickySectionTitleDelegateAdapter$MAStickySectionTitleViewType;", "Lcom/disney/wdpro/ma/accessibility/MAViewAccessibilityExtensions;", "<init>", "()V", "Landroid/view/ViewGroup;", "parent", "onCreateViewHolder", "(Landroid/view/ViewGroup;)Lcom/disney/wdpro/ma/support/list_ui/adapter/delegates/MAStickySectionTitleDelegateAdapter$MAStickySectionTitleViewHolder;", "holder", "item", "", "onBindViewHolder", "(Lcom/disney/wdpro/ma/support/list_ui/adapter/delegates/MAStickySectionTitleDelegateAdapter$MAStickySectionTitleViewHolder;Lcom/disney/wdpro/ma/support/list_ui/adapter/delegates/MAStickySectionTitleDelegateAdapter$MAStickySectionTitleViewType;)V", "Companion", "MAStickySectionTitleViewHolder", "MAStickySectionTitleViewType", "ma-list-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class MAStickySectionTitleDelegateAdapter implements com.disney.wdpro.commons.adapter.c<MAStickySectionTitleViewHolder, MAStickySectionTitleViewType>, MAViewAccessibilityExtensions {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    private static final int VIEW_TYPE = R.id.ma_sticky_section_title_view_type;

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/ma/support/list_ui/adapter/delegates/MAStickySectionTitleDelegateAdapter$Companion;", "", "<init>", "()V", "VIEW_TYPE", "", "getVIEW_TYPE", "()I", "ma-list-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final int getVIEW_TYPE() {
            return MAStickySectionTitleDelegateAdapter.VIEW_TYPE;
        }

        private Companion() {
        }
    }

    @Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nR\u0014\u0010\f\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\rR\u0014\u0010\u000f\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0011\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0013\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0010R\u0014\u0010\u0015\u001a\u00020\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u0014\u0010\u0017\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0012¨\u0006\u0018"}, d2 = {"Lcom/disney/wdpro/ma/support/list_ui/adapter/delegates/MAStickySectionTitleDelegateAdapter$MAStickySectionTitleViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$g0;", "Landroid/view/View;", "itemView", "<init>", "(Lcom/disney/wdpro/ma/support/list_ui/adapter/delegates/MAStickySectionTitleDelegateAdapter;Landroid/view/View;)V", "Lcom/disney/wdpro/ma/support/list_ui/adapter/delegates/MAStickySectionTitleDelegateAdapter$MAStickySectionTitleViewType;", "item", "", "bind", "(Lcom/disney/wdpro/ma/support/list_ui/adapter/delegates/MAStickySectionTitleDelegateAdapter$MAStickySectionTitleViewType;)V", "Landroidx/constraintlayout/widget/ConstraintLayout;", "container", "Landroidx/constraintlayout/widget/ConstraintLayout;", "Landroid/widget/TextView;", "sectionTitle", "Landroid/widget/TextView;", "sectionTitleAccessibilityView", "Landroid/view/View;", "ctaTextView", "Landroid/view/ViewGroup;", "ctaContainer", "Landroid/view/ViewGroup;", "bottomSeparator", "ma-list-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public final class MAStickySectionTitleViewHolder extends RecyclerView.g0 {

        @NotNull
        private final View bottomSeparator;

        @NotNull
        private final ConstraintLayout container;

        @NotNull
        private final ViewGroup ctaContainer;

        @NotNull
        private final TextView ctaTextView;

        @NotNull
        private final TextView sectionTitle;

        @NotNull
        private final View sectionTitleAccessibilityView;
        final /* synthetic */ MAStickySectionTitleDelegateAdapter this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public MAStickySectionTitleViewHolder(@NotNull MAStickySectionTitleDelegateAdapter mAStickySectionTitleDelegateAdapter, View view) {
            super(view);
            Intrinsics.checkNotNullParameter(view, "itemView");
            this.this$0 = mAStickySectionTitleDelegateAdapter;
            ConstraintLayout constraintLayoutFindViewById = view.findViewById(R.id.ma_section_title_container);
            Intrinsics.checkNotNullExpressionValue(constraintLayoutFindViewById, "findViewById(...)");
            this.container = constraintLayoutFindViewById;
            View viewFindViewById = view.findViewById(R.id.ma_sticky_section_title_text);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
            this.sectionTitle = (TextView) viewFindViewById;
            View viewFindViewById2 = view.findViewById(R.id.stickyTitleTextAccessibilityView);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
            this.sectionTitleAccessibilityView = viewFindViewById2;
            View viewFindViewById3 = view.findViewById(R.id.ma_cta_text);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
            this.ctaTextView = (TextView) viewFindViewById3;
            View viewFindViewById4 = view.findViewById(R.id.ctaContainer);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById4, "findViewById(...)");
            this.ctaContainer = (ViewGroup) viewFindViewById4;
            View viewFindViewById5 = view.findViewById(R.id.ma_sticky_section_title_separator_bottom);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById5, "findViewById(...)");
            this.bottomSeparator = viewFindViewById5;
        }

        public final void bind(@NotNull MAStickySectionTitleViewType item) {
            Intrinsics.checkNotNullParameter(item, "item");
            MAAccessibleViewTypeKt.updateAccessibilityConfiguration(item.getAccessibilityRole(), this.container);
            this.sectionTitleAccessibilityView.setContentDescription(item.getContentDescription());
            this.sectionTitleAccessibilityView.setImportantForAccessibility(item.getImportantForAccessibility());
            this.sectionTitleAccessibilityView.setFocusable(item.getImportantForAccessibility() == 1);
            ConstraintLayout constraintLayout = this.container;
            Drawable background = item.getBackground();
            if (background == null) {
                background = new ColorDrawable(-1);
            }
            constraintLayout.setBackground(background);
            i.n(this.sectionTitle, item.getStyle());
            this.sectionTitle.setText(item.getTitleText());
            this.sectionTitle.setTextSize(item.getTextSize());
            this.sectionTitle.setTextAlignment(item.getTextAlignment());
            this.sectionTitle.setImportantForAccessibility(2);
            this.bottomSeparator.setVisibility(item.getShowBottomSeparator() ? 0 : 4);
            if (item.getCtaConfig() != null) {
                r0.n0(this.ctaContainer, new androidx.core.view.a() { // from class: com.disney.wdpro.ma.support.list_ui.adapter.delegates.MAStickySectionTitleDelegateAdapter$MAStickySectionTitleViewHolder$bind$1
                    public void onInitializeAccessibilityNodeInfo(View host, j info) {
                        Intrinsics.checkNotNullParameter(host, "host");
                        Intrinsics.checkNotNullParameter(info, "info");
                        super.onInitializeAccessibilityNodeInfo(host, info);
                        info.q0(Button.class.getName());
                    }
                });
                this.ctaContainer.setVisibility(0);
            } else {
                this.ctaContainer.setVisibility(8);
            }
            MACtaConfigKt.applyCTAConfig(this.ctaTextView, item.getCtaConfig(), this.ctaContainer);
        }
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
    public MAStickySectionTitleViewHolder onCreateViewHolder(@NotNull ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        return new MAStickySectionTitleViewHolder(this, ViewExtensionsKt.inflate$default(parent, R.layout.ma_sticky_section_title, false, 2, (Object) null));
    }

    public void onBindViewHolder(@NotNull MAStickySectionTitleViewHolder holder, @NotNull MAStickySectionTitleViewType item) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(item, "item");
        holder.bind(item);
    }

    @Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b(\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003B\u0089\u0001\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\b\b\u0001\u0010\b\u001a\u00020\t\u0012\b\b\u0002\u0010\n\u001a\u00020\u000b\u0012\b\b\u0002\u0010\f\u001a\u00020\u000b\u0012\b\b\u0002\u0010\r\u001a\u00020\t\u0012\b\b\u0002\u0010\u000e\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u000f\u001a\u00020\t\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u000b\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0012\u0012\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0014\u0012\b\b\u0002\u0010\u0015\u001a\u00020\t\u0012\b\b\u0002\u0010\u0016\u001a\u00020\u0017¢\u0006\u0004\b\u0018\u0010\u0019J\b\u0010-\u001a\u00020\tH\u0016J\u0010\u0010.\u001a\u00020\u000b2\u0006\u0010/\u001a\u00020\u0001H\u0016J\u0010\u00100\u001a\u00020\u000b2\u0006\u0010/\u001a\u00020\u0001H\u0016J\t\u00101\u001a\u00020\u0005HÆ\u0003J\t\u00102\u001a\u00020\u0007HÆ\u0003J\t\u00103\u001a\u00020\tHÆ\u0003J\t\u00104\u001a\u00020\u000bHÆ\u0003J\t\u00105\u001a\u00020\u000bHÆ\u0003J\t\u00106\u001a\u00020\tHÆ\u0003J\t\u00107\u001a\u00020\u0005HÆ\u0003J\t\u00108\u001a\u00020\tHÆ\u0003J\t\u00109\u001a\u00020\u000bHÆ\u0003J\u000b\u0010:\u001a\u0004\u0018\u00010\u0012HÆ\u0003J\u000b\u0010;\u001a\u0004\u0018\u00010\u0014HÆ\u0003J\t\u0010<\u001a\u00020\tHÆ\u0003J\t\u0010=\u001a\u00020\u0017HÆ\u0003J\u008f\u0001\u0010>\u001a\u00020\u00002\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0003\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u000b2\b\b\u0002\u0010\f\u001a\u00020\u000b2\b\b\u0002\u0010\r\u001a\u00020\t2\b\b\u0002\u0010\u000e\u001a\u00020\u00052\b\b\u0002\u0010\u000f\u001a\u00020\t2\b\b\u0002\u0010\u0010\u001a\u00020\u000b2\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00122\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00142\b\b\u0002\u0010\u0015\u001a\u00020\t2\b\b\u0002\u0010\u0016\u001a\u00020\u0017HÆ\u0001J\u0013\u0010?\u001a\u00020\u000b2\b\u0010/\u001a\u0004\u0018\u00010@HÖ\u0003J\t\u0010A\u001a\u00020\tHÖ\u0001J\t\u0010B\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001dR\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001fR\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010 R\u0011\u0010\f\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b!\u0010 R\u0011\u0010\r\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010\u001fR\u0011\u0010\u000e\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b#\u0010\u001bR\u0011\u0010\u000f\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b$\u0010\u001fR\u0011\u0010\u0010\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b%\u0010 R\u0013\u0010\u0011\u001a\u0004\u0018\u00010\u0012¢\u0006\b\n\u0000\u001a\u0004\b&\u0010'R\u0013\u0010\u0013\u001a\u0004\u0018\u00010\u0014¢\u0006\b\n\u0000\u001a\u0004\b(\u0010)R\u0014\u0010\u0015\u001a\u00020\tX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b*\u0010\u001fR\u0011\u0010\u0016\u001a\u00020\u0017¢\u0006\b\n\u0000\u001a\u0004\b+\u0010,¨\u0006C"}, d2 = {"Lcom/disney/wdpro/ma/support/list_ui/adapter/delegates/MAStickySectionTitleDelegateAdapter$MAStickySectionTitleViewType;", "Lcom/disney/wdpro/ma/support/list_ui/adapter/model/MADiffUtilAdapterItem;", "Lcom/disney/wdpro/ma/support/list_ui/adapter/MAStickyViewType;", "Lcom/disney/wdpro/ma/support/list_ui/adapter/accessibility/MAAccessibilityFocusableTitleViewType;", "titleText", "", "textSize", "", "style", "", "isSticky", "", "shouldPush", "textAlignment", "contentDescription", "importantForAccessibility", "showBottomSeparator", "background", "Landroid/graphics/drawable/Drawable;", "ctaConfig", "Lcom/disney/wdpro/ma/support/list_ui/adapter/config/MACtaConfig;", "accessibilityFocusId", "accessibilityRole", "Lcom/disney/wdpro/ma/accessibility/model/MAAccessibleViewType;", "<init>", "(Ljava/lang/String;FIZZILjava/lang/String;IZLandroid/graphics/drawable/Drawable;Lcom/disney/wdpro/ma/support/list_ui/adapter/config/MACtaConfig;ILcom/disney/wdpro/ma/accessibility/model/MAAccessibleViewType;)V", "getTitleText", "()Ljava/lang/String;", "getTextSize", "()F", "getStyle", "()I", "()Z", "getShouldPush", "getTextAlignment", "getContentDescription", "getImportantForAccessibility", "getShowBottomSeparator", "getBackground", "()Landroid/graphics/drawable/Drawable;", "getCtaConfig", "()Lcom/disney/wdpro/ma/support/list_ui/adapter/config/MACtaConfig;", "getAccessibilityFocusId", "getAccessibilityRole", "()Lcom/disney/wdpro/ma/accessibility/model/MAAccessibleViewType;", "getViewType", "compareContentTo", "other", "isTheSameAs", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "copy", "equals", "", "hashCode", "toString", "ma-list-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class MAStickySectionTitleViewType implements MADiffUtilAdapterItem, MAStickyViewType, MAAccessibilityFocusableTitleViewType {
        private final int accessibilityFocusId;

        @NotNull
        private final MAAccessibleViewType accessibilityRole;

        @Nullable
        private final Drawable background;

        @NotNull
        private final String contentDescription;

        @Nullable
        private final MACtaConfig ctaConfig;
        private final int importantForAccessibility;
        private final boolean isSticky;
        private final boolean shouldPush;
        private final boolean showBottomSeparator;
        private final int style;
        private final int textAlignment;
        private final float textSize;

        @NotNull
        private final String titleText;

        public MAStickySectionTitleViewType(@NotNull String str, float f, int i, boolean z, boolean z2, int i2, @NotNull String str2, int i3, boolean z3, @Nullable Drawable drawable, @Nullable MACtaConfig mACtaConfig, int i4, @NotNull MAAccessibleViewType mAAccessibleViewType) {
            Intrinsics.checkNotNullParameter(str, "titleText");
            Intrinsics.checkNotNullParameter(str2, "contentDescription");
            Intrinsics.checkNotNullParameter(mAAccessibleViewType, "accessibilityRole");
            this.titleText = str;
            this.textSize = f;
            this.style = i;
            this.isSticky = z;
            this.shouldPush = z2;
            this.textAlignment = i2;
            this.contentDescription = str2;
            this.importantForAccessibility = i3;
            this.showBottomSeparator = z3;
            this.background = drawable;
            this.ctaConfig = mACtaConfig;
            this.accessibilityFocusId = i4;
            this.accessibilityRole = mAAccessibleViewType;
        }

        public static /* synthetic */ MAStickySectionTitleViewType copy$default(MAStickySectionTitleViewType mAStickySectionTitleViewType, String str, float f, int i, boolean z, boolean z2, int i2, String str2, int i3, boolean z3, Drawable drawable, MACtaConfig mACtaConfig, int i4, MAAccessibleViewType mAAccessibleViewType, int i5, Object obj) {
            if ((i5 & 1) != 0) {
                str = mAStickySectionTitleViewType.titleText;
            }
            return mAStickySectionTitleViewType.copy(str, (i5 & 2) != 0 ? mAStickySectionTitleViewType.textSize : f, (i5 & 4) != 0 ? mAStickySectionTitleViewType.style : i, (i5 & 8) != 0 ? mAStickySectionTitleViewType.isSticky : z, (i5 & 16) != 0 ? mAStickySectionTitleViewType.shouldPush : z2, (i5 & 32) != 0 ? mAStickySectionTitleViewType.textAlignment : i2, (i5 & 64) != 0 ? mAStickySectionTitleViewType.contentDescription : str2, (i5 & 128) != 0 ? mAStickySectionTitleViewType.importantForAccessibility : i3, (i5 & 256) != 0 ? mAStickySectionTitleViewType.showBottomSeparator : z3, (i5 & 512) != 0 ? mAStickySectionTitleViewType.background : drawable, (i5 & 1024) != 0 ? mAStickySectionTitleViewType.ctaConfig : mACtaConfig, (i5 & 2048) != 0 ? mAStickySectionTitleViewType.accessibilityFocusId : i4, (i5 & 4096) != 0 ? mAStickySectionTitleViewType.accessibilityRole : mAAccessibleViewType);
        }

        @Override // com.disney.wdpro.ma.support.list_ui.adapter.model.MADiffUtilAdapterItem
        public boolean compareContentTo(@NotNull MADiffUtilAdapterItem other) {
            Intrinsics.checkNotNullParameter(other, "other");
            return (other instanceof MAStickySectionTitleViewType) && Intrinsics.areEqual(other, this);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getTitleText() {
            return this.titleText;
        }

        @Nullable
        /* JADX INFO: renamed from: component10, reason: from getter */
        public final Drawable getBackground() {
            return this.background;
        }

        @Nullable
        /* JADX INFO: renamed from: component11, reason: from getter */
        public final MACtaConfig getCtaConfig() {
            return this.ctaConfig;
        }

        /* JADX INFO: renamed from: component12, reason: from getter */
        public final int getAccessibilityFocusId() {
            return this.accessibilityFocusId;
        }

        @NotNull
        /* JADX INFO: renamed from: component13, reason: from getter */
        public final MAAccessibleViewType getAccessibilityRole() {
            return this.accessibilityRole;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final float getTextSize() {
            return this.textSize;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final int getStyle() {
            return this.style;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final boolean getIsSticky() {
            return this.isSticky;
        }

        /* JADX INFO: renamed from: component5, reason: from getter */
        public final boolean getShouldPush() {
            return this.shouldPush;
        }

        /* JADX INFO: renamed from: component6, reason: from getter */
        public final int getTextAlignment() {
            return this.textAlignment;
        }

        @NotNull
        /* JADX INFO: renamed from: component7, reason: from getter */
        public final String getContentDescription() {
            return this.contentDescription;
        }

        /* JADX INFO: renamed from: component8, reason: from getter */
        public final int getImportantForAccessibility() {
            return this.importantForAccessibility;
        }

        /* JADX INFO: renamed from: component9, reason: from getter */
        public final boolean getShowBottomSeparator() {
            return this.showBottomSeparator;
        }

        @NotNull
        public final MAStickySectionTitleViewType copy(@NotNull String titleText, float textSize, int style, boolean isSticky, boolean shouldPush, int textAlignment, @NotNull String contentDescription, int importantForAccessibility, boolean showBottomSeparator, @Nullable Drawable background, @Nullable MACtaConfig ctaConfig, int accessibilityFocusId, @NotNull MAAccessibleViewType accessibilityRole) {
            Intrinsics.checkNotNullParameter(titleText, "titleText");
            Intrinsics.checkNotNullParameter(contentDescription, "contentDescription");
            Intrinsics.checkNotNullParameter(accessibilityRole, "accessibilityRole");
            return new MAStickySectionTitleViewType(titleText, textSize, style, isSticky, shouldPush, textAlignment, contentDescription, importantForAccessibility, showBottomSeparator, background, ctaConfig, accessibilityFocusId, accessibilityRole);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof MAStickySectionTitleViewType)) {
                return false;
            }
            MAStickySectionTitleViewType mAStickySectionTitleViewType = (MAStickySectionTitleViewType) other;
            return Intrinsics.areEqual(this.titleText, mAStickySectionTitleViewType.titleText) && Float.compare(this.textSize, mAStickySectionTitleViewType.textSize) == 0 && this.style == mAStickySectionTitleViewType.style && this.isSticky == mAStickySectionTitleViewType.isSticky && this.shouldPush == mAStickySectionTitleViewType.shouldPush && this.textAlignment == mAStickySectionTitleViewType.textAlignment && Intrinsics.areEqual(this.contentDescription, mAStickySectionTitleViewType.contentDescription) && this.importantForAccessibility == mAStickySectionTitleViewType.importantForAccessibility && this.showBottomSeparator == mAStickySectionTitleViewType.showBottomSeparator && Intrinsics.areEqual(this.background, mAStickySectionTitleViewType.background) && Intrinsics.areEqual(this.ctaConfig, mAStickySectionTitleViewType.ctaConfig) && this.accessibilityFocusId == mAStickySectionTitleViewType.accessibilityFocusId && Intrinsics.areEqual(this.accessibilityRole, mAStickySectionTitleViewType.accessibilityRole);
        }

        @Override // com.disney.wdpro.ma.support.list_ui.adapter.accessibility.MAAccessibilityFocusableTitleViewType
        public int getAccessibilityFocusId() {
            return this.accessibilityFocusId;
        }

        @NotNull
        public final MAAccessibleViewType getAccessibilityRole() {
            return this.accessibilityRole;
        }

        @Nullable
        public final Drawable getBackground() {
            return this.background;
        }

        @NotNull
        public final String getContentDescription() {
            return this.contentDescription;
        }

        @Nullable
        public final MACtaConfig getCtaConfig() {
            return this.ctaConfig;
        }

        public final int getImportantForAccessibility() {
            return this.importantForAccessibility;
        }

        public final boolean getShouldPush() {
            return this.shouldPush;
        }

        public final boolean getShowBottomSeparator() {
            return this.showBottomSeparator;
        }

        public final int getStyle() {
            return this.style;
        }

        public final int getTextAlignment() {
            return this.textAlignment;
        }

        public final float getTextSize() {
            return this.textSize;
        }

        @NotNull
        public final String getTitleText() {
            return this.titleText;
        }

        @Override // com.disney.wdpro.ma.support.list_ui.adapter.model.MADiffUtilAdapterItem
        public int getViewType() {
            return MAStickySectionTitleDelegateAdapter.INSTANCE.getVIEW_TYPE();
        }

        public int hashCode() {
            int iHashCode = ((((((((((((((((this.titleText.hashCode() * 31) + Float.hashCode(this.textSize)) * 31) + Integer.hashCode(this.style)) * 31) + Boolean.hashCode(this.isSticky)) * 31) + Boolean.hashCode(this.shouldPush)) * 31) + Integer.hashCode(this.textAlignment)) * 31) + this.contentDescription.hashCode()) * 31) + Integer.hashCode(this.importantForAccessibility)) * 31) + Boolean.hashCode(this.showBottomSeparator)) * 31;
            Drawable drawable = this.background;
            int iHashCode2 = (iHashCode + (drawable == null ? 0 : drawable.hashCode())) * 31;
            MACtaConfig mACtaConfig = this.ctaConfig;
            return ((((iHashCode2 + (mACtaConfig != null ? mACtaConfig.hashCode() : 0)) * 31) + Integer.hashCode(this.accessibilityFocusId)) * 31) + this.accessibilityRole.hashCode();
        }

        public final boolean isSticky() {
            return this.isSticky;
        }

        @Override // com.disney.wdpro.ma.support.list_ui.adapter.model.MADiffUtilAdapterItem
        public boolean isTheSameAs(@NotNull MADiffUtilAdapterItem other) {
            Intrinsics.checkNotNullParameter(other, "other");
            return other instanceof MAStickySectionTitleViewType;
        }

        @NotNull
        public String toString() {
            return "MAStickySectionTitleViewType(titleText=" + this.titleText + ", textSize=" + this.textSize + ", style=" + this.style + ", isSticky=" + this.isSticky + ", shouldPush=" + this.shouldPush + ", textAlignment=" + this.textAlignment + ", contentDescription=" + this.contentDescription + ", importantForAccessibility=" + this.importantForAccessibility + ", showBottomSeparator=" + this.showBottomSeparator + ", background=" + this.background + ", ctaConfig=" + this.ctaConfig + ", accessibilityFocusId=" + this.accessibilityFocusId + ", accessibilityRole=" + this.accessibilityRole + ")";
        }

        public /* synthetic */ MAStickySectionTitleViewType(String str, float f, int i, boolean z, boolean z2, int i2, String str2, int i3, boolean z3, Drawable drawable, MACtaConfig mACtaConfig, int i4, MAAccessibleViewType mAAccessibleViewType, int i5, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, f, i, (i5 & 8) != 0 ? true : z, (i5 & 16) != 0 ? false : z2, (i5 & 32) != 0 ? 2 : i2, (i5 & 64) != 0 ? str : str2, (i5 & 128) != 0 ? 1 : i3, (i5 & 256) != 0 ? false : z3, (i5 & 512) != 0 ? null : drawable, (i5 & 1024) != 0 ? null : mACtaConfig, (i5 & 2048) != 0 ? -1 : i4, (i5 & 4096) != 0 ? MAAccessibleViewType.Standard.INSTANCE : mAAccessibleViewType);
        }
    }
}
