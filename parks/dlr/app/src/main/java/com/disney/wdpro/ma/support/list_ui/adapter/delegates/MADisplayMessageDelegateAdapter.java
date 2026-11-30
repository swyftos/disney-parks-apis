package com.disney.wdpro.ma.support.list_ui.adapter.delegates;

import android.content.Context;
import android.content.res.Resources;
import android.text.SpannableString;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityManager;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.commons.adapter.g;
import com.disney.wdpro.ma.accessibility.MAViewAccessibilityExtensions;
import com.disney.wdpro.ma.accessibility.model.MAAccessibleViewType;
import com.disney.wdpro.ma.accessibility.model.MAAccessibleViewTypeKt;
import com.disney.wdpro.ma.support.core.common.ViewMargins;
import com.disney.wdpro.ma.support.core.extensions.ResourcesExtensionsKt;
import com.disney.wdpro.ma.support.core.extensions.StringExtensionsKt;
import com.disney.wdpro.ma.support.core.extensions.ViewExtensionsKt;
import com.disney.wdpro.ma.support.list_ui.R;
import com.disney.wdpro.ma.support.list_ui.adapter.model.MADiffUtilAdapterItem;
import com.disney.wdpro.ma.view_commons.dimension.MADimensionSpec;
import com.disney.wdpro.ma.view_commons.dimension.MADimensionToPixelTransformer;
import com.disney.wdpro.support.views.n;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes18.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\r\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000e\u0018\u0000 \u001d2\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u00012\u00020\u0004:\u0006\u001e\u001f !\"\u001dB\u0013\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0019\u0010\u000b\u001a\u0004\u0018\u00010\n2\u0006\u0010\t\u001a\u00020\u0003H\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0019\u0010\r\u001a\u0004\u0018\u00010\n2\u0006\u0010\t\u001a\u00020\u0003H\u0002¢\u0006\u0004\b\r\u0010\fJ!\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u000f\u001a\u00020\u000e2\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0017\u001a\u00020\u00022\u0006\u0010\u0016\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u001f\u0010\u001a\u001a\u00020\u00122\u0006\u0010\u0019\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u001a\u0010\u001bR\u0016\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u001c¨\u0006#"}, d2 = {"Lcom/disney/wdpro/ma/support/list_ui/adapter/delegates/MADisplayMessageDelegateAdapter;", "Lcom/disney/wdpro/commons/adapter/c;", "Lcom/disney/wdpro/ma/support/list_ui/adapter/delegates/MADisplayMessageDelegateAdapter$DisplayMessageViewHolder;", "Lcom/disney/wdpro/ma/support/list_ui/adapter/delegates/MADisplayMessageDelegateAdapter$DisplayMessageViewType;", "Lcom/disney/wdpro/ma/accessibility/MAViewAccessibilityExtensions;", "Lcom/disney/wdpro/ma/support/list_ui/adapter/delegates/MADisplayMessageDelegateAdapter$Listener;", "listener", "<init>", "(Lcom/disney/wdpro/ma/support/list_ui/adapter/delegates/MADisplayMessageDelegateAdapter$Listener;)V", "item", "", "getContentDescription", "(Lcom/disney/wdpro/ma/support/list_ui/adapter/delegates/MADisplayMessageDelegateAdapter$DisplayMessageViewType;)Ljava/lang/CharSequence;", "getMessageText", "Landroidx/constraintlayout/widget/ConstraintLayout;", "textViewContainer", "Lcom/disney/wdpro/ma/support/core/common/ViewMargins;", "padding", "", "setPadding", "(Landroidx/constraintlayout/widget/ConstraintLayout;Lcom/disney/wdpro/ma/support/core/common/ViewMargins;)V", "Landroid/view/ViewGroup;", "parent", "onCreateViewHolder", "(Landroid/view/ViewGroup;)Lcom/disney/wdpro/ma/support/list_ui/adapter/delegates/MADisplayMessageDelegateAdapter$DisplayMessageViewHolder;", "holder", "onBindViewHolder", "(Lcom/disney/wdpro/ma/support/list_ui/adapter/delegates/MADisplayMessageDelegateAdapter$DisplayMessageViewHolder;Lcom/disney/wdpro/ma/support/list_ui/adapter/delegates/MADisplayMessageDelegateAdapter$DisplayMessageViewType;)V", "Lcom/disney/wdpro/ma/support/list_ui/adapter/delegates/MADisplayMessageDelegateAdapter$Listener;", "Companion", "Listener", "MessageType", "DisplayMessageViewHolder", "ClickableConfig", "DisplayMessageViewType", "ma-list-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class MADisplayMessageDelegateAdapter implements com.disney.wdpro.commons.adapter.c<DisplayMessageViewHolder, DisplayMessageViewType>, MAViewAccessibilityExtensions {
    private static final float DEFAULT_TEXT_SIZE = 16.0f;
    private static final int NO_ADDED_LINE_SPACING = 0;

    @Nullable
    private final Listener listener;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    private static final int VIEW_TYPE = R.id.ma_display_text_view_type;

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\r\u001a\u00020\u0003HÖ\u0001J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0010"}, d2 = {"Lcom/disney/wdpro/ma/support/list_ui/adapter/delegates/MADisplayMessageDelegateAdapter$ClickableConfig;", "", "id", "", "<init>", "(I)V", "getId", "()I", "component1", "copy", "equals", "", "other", "hashCode", "toString", "", "ma-list-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class ClickableConfig {
        private final int id;

        public ClickableConfig(int i) {
            this.id = i;
        }

        public static /* synthetic */ ClickableConfig copy$default(ClickableConfig clickableConfig, int i, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                i = clickableConfig.id;
            }
            return clickableConfig.copy(i);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final int getId() {
            return this.id;
        }

        @NotNull
        public final ClickableConfig copy(int id) {
            return new ClickableConfig(id);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof ClickableConfig) && this.id == ((ClickableConfig) other).id;
        }

        public final int getId() {
            return this.id;
        }

        public int hashCode() {
            return Integer.hashCode(this.id);
        }

        @NotNull
        public String toString() {
            return "ClickableConfig(id=" + this.id + ")";
        }
    }

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u000e\u0010\b\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082T¢\u0006\u0002\n\u0000¨\u0006\u000b"}, d2 = {"Lcom/disney/wdpro/ma/support/list_ui/adapter/delegates/MADisplayMessageDelegateAdapter$Companion;", "", "<init>", "()V", "VIEW_TYPE", "", "getVIEW_TYPE", "()I", "NO_ADDED_LINE_SPACING", "DEFAULT_TEXT_SIZE", "", "ma-list-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final int getVIEW_TYPE() {
            return MADisplayMessageDelegateAdapter.VIEW_TYPE;
        }

        private Companion() {
        }
    }

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\t\u0010\nR\u0017\u0010\f\u001a\u00020\u000b8\u0006¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"Lcom/disney/wdpro/ma/support/list_ui/adapter/delegates/MADisplayMessageDelegateAdapter$DisplayMessageViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$g0;", "Landroid/view/View;", "itemView", "<init>", "(Landroid/view/View;)V", "Landroidx/constraintlayout/widget/ConstraintLayout;", "container", "Landroidx/constraintlayout/widget/ConstraintLayout;", "getContainer", "()Landroidx/constraintlayout/widget/ConstraintLayout;", "Landroid/widget/TextView;", "messageTextView", "Landroid/widget/TextView;", "getMessageTextView", "()Landroid/widget/TextView;", "ma-list-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class DisplayMessageViewHolder extends RecyclerView.g0 {

        @NotNull
        private final ConstraintLayout container;

        @NotNull
        private final TextView messageTextView;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public DisplayMessageViewHolder(@NotNull View view) {
            super(view);
            Intrinsics.checkNotNullParameter(view, "itemView");
            ConstraintLayout constraintLayoutFindViewById = view.findViewById(R.id.cl_text_container);
            Intrinsics.checkNotNullExpressionValue(constraintLayoutFindViewById, "findViewById(...)");
            this.container = constraintLayoutFindViewById;
            View viewFindViewById = view.findViewById(R.id.tv_text_to_display);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
            this.messageTextView = (TextView) viewFindViewById;
        }

        @NotNull
        public final ConstraintLayout getContainer() {
            return this.container;
        }

        @NotNull
        public final TextView getMessageTextView() {
            return this.messageTextView;
        }
    }

    @Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0018\n\u0002\u0010\u000b\n\u0002\b\u0011\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001B\u007f\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0003\u0010\u0006\u001a\u00020\u0007\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n\u0012\b\b\u0002\u0010\u000b\u001a\u00020\f\u0012\b\b\u0002\u0010\r\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u000f\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0011\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0013\u0012\b\b\u0002\u0010\u0014\u001a\u00020\u0015¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010-\u001a\u00020.2\u0006\u0010/\u001a\u00020\u0001H\u0016J\u0010\u00100\u001a\u00020.2\u0006\u0010/\u001a\u00020\u0001H\u0016J\b\u00101\u001a\u00020\u0007H\u0016J\t\u00102\u001a\u00020\u0003HÆ\u0003J\u0010\u00103\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\u001bJ\t\u00104\u001a\u00020\u0007HÆ\u0003J\t\u00105\u001a\u00020\u0007HÆ\u0003J\u000b\u00106\u001a\u0004\u0018\u00010\nHÆ\u0003J\t\u00107\u001a\u00020\fHÆ\u0003J\t\u00108\u001a\u00020\u0003HÆ\u0003J\u000b\u00109\u001a\u0004\u0018\u00010\u000fHÆ\u0003J\u000b\u0010:\u001a\u0004\u0018\u00010\u0011HÆ\u0003J\u000b\u0010;\u001a\u0004\u0018\u00010\u0013HÆ\u0003J\t\u0010<\u001a\u00020\u0015HÆ\u0003J\u0086\u0001\u0010=\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\b\u0003\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u00072\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n2\b\b\u0002\u0010\u000b\u001a\u00020\f2\b\b\u0002\u0010\r\u001a\u00020\u00032\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u000f2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00112\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00132\b\b\u0002\u0010\u0014\u001a\u00020\u0015HÆ\u0001¢\u0006\u0002\u0010>J\u0013\u0010?\u001a\u00020.2\b\u0010/\u001a\u0004\u0018\u00010@HÖ\u0003J\t\u0010A\u001a\u00020\u0007HÖ\u0001J\t\u0010B\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0015\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\n\n\u0002\u0010\u001c\u001a\u0004\b\u001a\u0010\u001bR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001eR\u0011\u0010\b\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u001eR\u0013\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\b\n\u0000\u001a\u0004\b \u0010!R\u0011\u0010\u000b\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010#R\u0011\u0010\r\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b$\u0010\u0019R\u0013\u0010\u000e\u001a\u0004\u0018\u00010\u000f¢\u0006\b\n\u0000\u001a\u0004\b%\u0010&R\u0013\u0010\u0010\u001a\u0004\u0018\u00010\u0011¢\u0006\b\n\u0000\u001a\u0004\b'\u0010(R\u0013\u0010\u0012\u001a\u0004\u0018\u00010\u0013¢\u0006\b\n\u0000\u001a\u0004\b)\u0010*R\u0011\u0010\u0014\u001a\u00020\u0015¢\u0006\b\n\u0000\u001a\u0004\b+\u0010,¨\u0006C"}, d2 = {"Lcom/disney/wdpro/ma/support/list_ui/adapter/delegates/MADisplayMessageDelegateAdapter$DisplayMessageViewType;", "Lcom/disney/wdpro/ma/support/list_ui/adapter/model/MADiffUtilAdapterItem;", "message", "", "textSize", "", "style", "", "textAlignment", "viewDimensions", "Lcom/disney/wdpro/ma/support/core/common/ViewMargins;", "stringType", "Lcom/disney/wdpro/ma/support/list_ui/adapter/delegates/MADisplayMessageDelegateAdapter$MessageType;", "contentDescription", "spannableMessage", "Landroid/text/SpannableString;", "clickableConfig", "Lcom/disney/wdpro/ma/support/list_ui/adapter/delegates/MADisplayMessageDelegateAdapter$ClickableConfig;", "addedLineSpacing", "Lcom/disney/wdpro/ma/view_commons/dimension/MADimensionSpec;", "accessibilityRole", "Lcom/disney/wdpro/ma/accessibility/model/MAAccessibleViewType;", "<init>", "(Ljava/lang/String;Ljava/lang/Float;IILcom/disney/wdpro/ma/support/core/common/ViewMargins;Lcom/disney/wdpro/ma/support/list_ui/adapter/delegates/MADisplayMessageDelegateAdapter$MessageType;Ljava/lang/String;Landroid/text/SpannableString;Lcom/disney/wdpro/ma/support/list_ui/adapter/delegates/MADisplayMessageDelegateAdapter$ClickableConfig;Lcom/disney/wdpro/ma/view_commons/dimension/MADimensionSpec;Lcom/disney/wdpro/ma/accessibility/model/MAAccessibleViewType;)V", "getMessage", "()Ljava/lang/String;", "getTextSize", "()Ljava/lang/Float;", "Ljava/lang/Float;", "getStyle", "()I", "getTextAlignment", "getViewDimensions", "()Lcom/disney/wdpro/ma/support/core/common/ViewMargins;", "getStringType", "()Lcom/disney/wdpro/ma/support/list_ui/adapter/delegates/MADisplayMessageDelegateAdapter$MessageType;", "getContentDescription", "getSpannableMessage", "()Landroid/text/SpannableString;", "getClickableConfig", "()Lcom/disney/wdpro/ma/support/list_ui/adapter/delegates/MADisplayMessageDelegateAdapter$ClickableConfig;", "getAddedLineSpacing", "()Lcom/disney/wdpro/ma/view_commons/dimension/MADimensionSpec;", "getAccessibilityRole", "()Lcom/disney/wdpro/ma/accessibility/model/MAAccessibleViewType;", "compareContentTo", "", "other", "isTheSameAs", "getViewType", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "copy", "(Ljava/lang/String;Ljava/lang/Float;IILcom/disney/wdpro/ma/support/core/common/ViewMargins;Lcom/disney/wdpro/ma/support/list_ui/adapter/delegates/MADisplayMessageDelegateAdapter$MessageType;Ljava/lang/String;Landroid/text/SpannableString;Lcom/disney/wdpro/ma/support/list_ui/adapter/delegates/MADisplayMessageDelegateAdapter$ClickableConfig;Lcom/disney/wdpro/ma/view_commons/dimension/MADimensionSpec;Lcom/disney/wdpro/ma/accessibility/model/MAAccessibleViewType;)Lcom/disney/wdpro/ma/support/list_ui/adapter/delegates/MADisplayMessageDelegateAdapter$DisplayMessageViewType;", "equals", "", "hashCode", "toString", "ma-list-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class DisplayMessageViewType implements MADiffUtilAdapterItem {

        @NotNull
        private final MAAccessibleViewType accessibilityRole;

        @Nullable
        private final MADimensionSpec addedLineSpacing;

        @Nullable
        private final ClickableConfig clickableConfig;

        @NotNull
        private final String contentDescription;

        @NotNull
        private final String message;

        @Nullable
        private final SpannableString spannableMessage;

        @NotNull
        private final MessageType stringType;
        private final int style;
        private final int textAlignment;

        @Nullable
        private final Float textSize;

        @Nullable
        private final ViewMargins viewDimensions;

        public DisplayMessageViewType() {
            this(null, null, 0, 0, null, null, null, null, null, null, null, 2047, null);
        }

        public static /* synthetic */ DisplayMessageViewType copy$default(DisplayMessageViewType displayMessageViewType, String str, Float f, int i, int i2, ViewMargins viewMargins, MessageType messageType, String str2, SpannableString spannableString, ClickableConfig clickableConfig, MADimensionSpec mADimensionSpec, MAAccessibleViewType mAAccessibleViewType, int i3, Object obj) {
            if ((i3 & 1) != 0) {
                str = displayMessageViewType.message;
            }
            if ((i3 & 2) != 0) {
                f = displayMessageViewType.textSize;
            }
            if ((i3 & 4) != 0) {
                i = displayMessageViewType.style;
            }
            if ((i3 & 8) != 0) {
                i2 = displayMessageViewType.textAlignment;
            }
            if ((i3 & 16) != 0) {
                viewMargins = displayMessageViewType.viewDimensions;
            }
            if ((i3 & 32) != 0) {
                messageType = displayMessageViewType.stringType;
            }
            if ((i3 & 64) != 0) {
                str2 = displayMessageViewType.contentDescription;
            }
            if ((i3 & 128) != 0) {
                spannableString = displayMessageViewType.spannableMessage;
            }
            if ((i3 & 256) != 0) {
                clickableConfig = displayMessageViewType.clickableConfig;
            }
            if ((i3 & 512) != 0) {
                mADimensionSpec = displayMessageViewType.addedLineSpacing;
            }
            if ((i3 & 1024) != 0) {
                mAAccessibleViewType = displayMessageViewType.accessibilityRole;
            }
            MADimensionSpec mADimensionSpec2 = mADimensionSpec;
            MAAccessibleViewType mAAccessibleViewType2 = mAAccessibleViewType;
            SpannableString spannableString2 = spannableString;
            ClickableConfig clickableConfig2 = clickableConfig;
            MessageType messageType2 = messageType;
            String str3 = str2;
            ViewMargins viewMargins2 = viewMargins;
            int i4 = i;
            return displayMessageViewType.copy(str, f, i4, i2, viewMargins2, messageType2, str3, spannableString2, clickableConfig2, mADimensionSpec2, mAAccessibleViewType2);
        }

        @Override // com.disney.wdpro.ma.support.list_ui.adapter.model.MADiffUtilAdapterItem
        public boolean compareContentTo(@NotNull MADiffUtilAdapterItem other) {
            Intrinsics.checkNotNullParameter(other, "other");
            return Intrinsics.areEqual(this, other);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getMessage() {
            return this.message;
        }

        @Nullable
        /* JADX INFO: renamed from: component10, reason: from getter */
        public final MADimensionSpec getAddedLineSpacing() {
            return this.addedLineSpacing;
        }

        @NotNull
        /* JADX INFO: renamed from: component11, reason: from getter */
        public final MAAccessibleViewType getAccessibilityRole() {
            return this.accessibilityRole;
        }

        @Nullable
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final Float getTextSize() {
            return this.textSize;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final int getStyle() {
            return this.style;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final int getTextAlignment() {
            return this.textAlignment;
        }

        @Nullable
        /* JADX INFO: renamed from: component5, reason: from getter */
        public final ViewMargins getViewDimensions() {
            return this.viewDimensions;
        }

        @NotNull
        /* JADX INFO: renamed from: component6, reason: from getter */
        public final MessageType getStringType() {
            return this.stringType;
        }

        @NotNull
        /* JADX INFO: renamed from: component7, reason: from getter */
        public final String getContentDescription() {
            return this.contentDescription;
        }

        @Nullable
        /* JADX INFO: renamed from: component8, reason: from getter */
        public final SpannableString getSpannableMessage() {
            return this.spannableMessage;
        }

        @Nullable
        /* JADX INFO: renamed from: component9, reason: from getter */
        public final ClickableConfig getClickableConfig() {
            return this.clickableConfig;
        }

        @NotNull
        public final DisplayMessageViewType copy(@NotNull String message, @Nullable Float textSize, int style, int textAlignment, @Nullable ViewMargins viewDimensions, @NotNull MessageType stringType, @NotNull String contentDescription, @Nullable SpannableString spannableMessage, @Nullable ClickableConfig clickableConfig, @Nullable MADimensionSpec addedLineSpacing, @NotNull MAAccessibleViewType accessibilityRole) {
            Intrinsics.checkNotNullParameter(message, "message");
            Intrinsics.checkNotNullParameter(stringType, "stringType");
            Intrinsics.checkNotNullParameter(contentDescription, "contentDescription");
            Intrinsics.checkNotNullParameter(accessibilityRole, "accessibilityRole");
            return new DisplayMessageViewType(message, textSize, style, textAlignment, viewDimensions, stringType, contentDescription, spannableMessage, clickableConfig, addedLineSpacing, accessibilityRole);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof DisplayMessageViewType)) {
                return false;
            }
            DisplayMessageViewType displayMessageViewType = (DisplayMessageViewType) other;
            return Intrinsics.areEqual(this.message, displayMessageViewType.message) && Intrinsics.areEqual(this.textSize, displayMessageViewType.textSize) && this.style == displayMessageViewType.style && this.textAlignment == displayMessageViewType.textAlignment && Intrinsics.areEqual(this.viewDimensions, displayMessageViewType.viewDimensions) && this.stringType == displayMessageViewType.stringType && Intrinsics.areEqual(this.contentDescription, displayMessageViewType.contentDescription) && Intrinsics.areEqual(this.spannableMessage, displayMessageViewType.spannableMessage) && Intrinsics.areEqual(this.clickableConfig, displayMessageViewType.clickableConfig) && Intrinsics.areEqual(this.addedLineSpacing, displayMessageViewType.addedLineSpacing) && Intrinsics.areEqual(this.accessibilityRole, displayMessageViewType.accessibilityRole);
        }

        @NotNull
        public final MAAccessibleViewType getAccessibilityRole() {
            return this.accessibilityRole;
        }

        @Nullable
        public final MADimensionSpec getAddedLineSpacing() {
            return this.addedLineSpacing;
        }

        @Nullable
        public final ClickableConfig getClickableConfig() {
            return this.clickableConfig;
        }

        @NotNull
        public final String getContentDescription() {
            return this.contentDescription;
        }

        @NotNull
        public final String getMessage() {
            return this.message;
        }

        @Nullable
        public final SpannableString getSpannableMessage() {
            return this.spannableMessage;
        }

        @NotNull
        public final MessageType getStringType() {
            return this.stringType;
        }

        public final int getStyle() {
            return this.style;
        }

        public final int getTextAlignment() {
            return this.textAlignment;
        }

        @Nullable
        public final Float getTextSize() {
            return this.textSize;
        }

        @Nullable
        public final ViewMargins getViewDimensions() {
            return this.viewDimensions;
        }

        @Override // com.disney.wdpro.ma.support.list_ui.adapter.model.MADiffUtilAdapterItem
        public int getViewType() {
            return MADisplayMessageDelegateAdapter.INSTANCE.getVIEW_TYPE();
        }

        public int hashCode() {
            int iHashCode = this.message.hashCode() * 31;
            Float f = this.textSize;
            int iHashCode2 = (((((iHashCode + (f == null ? 0 : f.hashCode())) * 31) + Integer.hashCode(this.style)) * 31) + Integer.hashCode(this.textAlignment)) * 31;
            ViewMargins viewMargins = this.viewDimensions;
            int iHashCode3 = (((((iHashCode2 + (viewMargins == null ? 0 : viewMargins.hashCode())) * 31) + this.stringType.hashCode()) * 31) + this.contentDescription.hashCode()) * 31;
            SpannableString spannableString = this.spannableMessage;
            int iHashCode4 = (iHashCode3 + (spannableString == null ? 0 : spannableString.hashCode())) * 31;
            ClickableConfig clickableConfig = this.clickableConfig;
            int iHashCode5 = (iHashCode4 + (clickableConfig == null ? 0 : clickableConfig.hashCode())) * 31;
            MADimensionSpec mADimensionSpec = this.addedLineSpacing;
            return ((iHashCode5 + (mADimensionSpec != null ? mADimensionSpec.hashCode() : 0)) * 31) + this.accessibilityRole.hashCode();
        }

        @Override // com.disney.wdpro.ma.support.list_ui.adapter.model.MADiffUtilAdapterItem
        public boolean isTheSameAs(@NotNull MADiffUtilAdapterItem other) {
            Intrinsics.checkNotNullParameter(other, "other");
            return (other instanceof DisplayMessageViewType) && Intrinsics.areEqual(this.message, ((DisplayMessageViewType) other).message);
        }

        @NotNull
        public String toString() {
            String str = this.message;
            Float f = this.textSize;
            int i = this.style;
            int i2 = this.textAlignment;
            ViewMargins viewMargins = this.viewDimensions;
            MessageType messageType = this.stringType;
            String str2 = this.contentDescription;
            SpannableString spannableString = this.spannableMessage;
            return "DisplayMessageViewType(message=" + str + ", textSize=" + f + ", style=" + i + ", textAlignment=" + i2 + ", viewDimensions=" + viewMargins + ", stringType=" + messageType + ", contentDescription=" + str2 + ", spannableMessage=" + ((Object) spannableString) + ", clickableConfig=" + this.clickableConfig + ", addedLineSpacing=" + this.addedLineSpacing + ", accessibilityRole=" + this.accessibilityRole + ")";
        }

        public DisplayMessageViewType(@NotNull String str, @Nullable Float f, int i, int i2, @Nullable ViewMargins viewMargins, @NotNull MessageType messageType, @NotNull String str2, @Nullable SpannableString spannableString, @Nullable ClickableConfig clickableConfig, @Nullable MADimensionSpec mADimensionSpec, @NotNull MAAccessibleViewType mAAccessibleViewType) {
            Intrinsics.checkNotNullParameter(str, "message");
            Intrinsics.checkNotNullParameter(messageType, "stringType");
            Intrinsics.checkNotNullParameter(str2, "contentDescription");
            Intrinsics.checkNotNullParameter(mAAccessibleViewType, "accessibilityRole");
            this.message = str;
            this.textSize = f;
            this.style = i;
            this.textAlignment = i2;
            this.viewDimensions = viewMargins;
            this.stringType = messageType;
            this.contentDescription = str2;
            this.spannableMessage = spannableString;
            this.clickableConfig = clickableConfig;
            this.addedLineSpacing = mADimensionSpec;
            this.accessibilityRole = mAAccessibleViewType;
        }

        public /* synthetic */ DisplayMessageViewType(String str, Float f, int i, int i2, ViewMargins viewMargins, MessageType messageType, String str2, SpannableString spannableString, ClickableConfig clickableConfig, MADimensionSpec mADimensionSpec, MAAccessibleViewType mAAccessibleViewType, int i3, DefaultConstructorMarker defaultConstructorMarker) {
            this((i3 & 1) != 0 ? "" : str, (i3 & 2) != 0 ? null : f, (i3 & 4) != 0 ? R.style.DefaultDisplayMessageStyle : i, (i3 & 8) != 0 ? 2 : i2, (i3 & 16) != 0 ? null : viewMargins, (i3 & 32) != 0 ? MessageType.PLAIN_STRING : messageType, (i3 & 64) != 0 ? "" : str2, (i3 & 128) != 0 ? null : spannableString, (i3 & 256) != 0 ? null : clickableConfig, (i3 & 512) != 0 ? null : mADimensionSpec, (i3 & 1024) != 0 ? MAAccessibleViewType.Standard.INSTANCE : mAAccessibleViewType);
        }
    }

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0000\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&¨\u0006\u0006À\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/ma/support/list_ui/adapter/delegates/MADisplayMessageDelegateAdapter$Listener;", "", "onMessageClicked", "", "id", "", "ma-list-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public interface Listener {
        void onMessageClicked(int id);
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lcom/disney/wdpro/ma/support/list_ui/adapter/delegates/MADisplayMessageDelegateAdapter$MessageType;", "", "<init>", "(Ljava/lang/String;I)V", "PLAIN_STRING", "HTML_STRING", "SPANNABLE_STRING", "ma-list-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public enum MessageType {
        PLAIN_STRING,
        HTML_STRING,
        SPANNABLE_STRING;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        @NotNull
        public static EnumEntries<MessageType> getEntries() {
            return $ENTRIES;
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[MessageType.values().length];
            try {
                iArr[MessageType.SPANNABLE_STRING.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[MessageType.PLAIN_STRING.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[MessageType.HTML_STRING.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public MADisplayMessageDelegateAdapter() {
        Listener listener = null;
        this(listener, 1, listener);
    }

    private final CharSequence getContentDescription(DisplayMessageViewType item) {
        if (item.getContentDescription().length() > 0) {
            return item.getContentDescription();
        }
        return WhenMappings.$EnumSwitchMapping$0[item.getStringType().ordinal()] == 1 ? item.getSpannableMessage() : item.getMessage();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private final CharSequence getMessageText(DisplayMessageViewType item) throws NoWhenBranchMatchedException {
        int i = WhenMappings.$EnumSwitchMapping$0[item.getStringType().ordinal()];
        if (i == 1) {
            return item.getSpannableMessage();
        }
        if (i == 2) {
            return item.getMessage();
        }
        if (i == 3) {
            return StringExtensionsKt.fromHtml(item.getMessage());
        }
        throw new NoWhenBranchMatchedException();
    }

    private final void setPadding(ConstraintLayout textViewContainer, ViewMargins padding) {
        if (padding != null) {
            Resources resources = textViewContainer.getResources();
            Intrinsics.checkNotNull(resources);
            textViewContainer.setPadding(ResourcesExtensionsKt.px(resources, padding.getLeftMargin()), ResourcesExtensionsKt.px(resources, padding.getTopMargin()), ResourcesExtensionsKt.px(resources, padding.getRightMargin()), ResourcesExtensionsKt.px(resources, padding.getBottomMargin()));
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

    public MADisplayMessageDelegateAdapter(@Nullable Listener listener) {
        this.listener = listener;
    }

    @NotNull
    public DisplayMessageViewHolder onCreateViewHolder(@NotNull ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        return new DisplayMessageViewHolder(ViewExtensionsKt.inflate$default(parent, R.layout.ma_item_display_text, false, 2, (Object) null));
    }

    /* JADX WARN: Code duplicated, block: B:11:0x006c  */
    public void onBindViewHolder(@NotNull DisplayMessageViewHolder holder, @NotNull DisplayMessageViewType item) {
        int px;
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(item, "item");
        ConstraintLayout container = holder.getContainer();
        TextView messageTextView = holder.getMessageTextView();
        MAAccessibleViewTypeKt.updateAccessibilityConfiguration(item.getAccessibilityRole(), container);
        container.setContentDescription(getContentDescription(item));
        setPadding(container, item.getViewDimensions());
        messageTextView.setText(getMessageText(item));
        messageTextView.setTextAlignment(item.getTextAlignment());
        Float textSize = item.getTextSize();
        messageTextView.setTextSize(textSize != null ? textSize.floatValue() : DEFAULT_TEXT_SIZE);
        messageTextView.setTextAppearance(item.getStyle());
        MADimensionSpec addedLineSpacing = item.getAddedLineSpacing();
        if (addedLineSpacing != null) {
            MADimensionToPixelTransformer mADimensionToPixelTransformer = new MADimensionToPixelTransformer();
            Context context = messageTextView.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            MADimensionSpec.MADimensionInPx mADimensionInPxTransform = mADimensionToPixelTransformer.transform(context, addedLineSpacing);
            if (mADimensionInPxTransform != null) {
                px = mADimensionInPxTransform.getPx();
            } else {
                px = 0;
            }
        } else {
            px = 0;
        }
        messageTextView.setLineSpacing(TypedValue.applyDimension(0, px, messageTextView.getResources().getDisplayMetrics()), 1.0f);
        messageTextView.setPadding(0, px, 0, 0);
        final ClickableConfig clickableConfig = item.getClickableConfig();
        if (clickableConfig != null && this.listener != null) {
            container.setOnClickListener(new n() { // from class: com.disney.wdpro.ma.support.list_ui.adapter.delegates.MADisplayMessageDelegateAdapter$onBindViewHolder$messageClickListener$1
                public void onDebouncedClick(View v) {
                    this.this$0.listener.onMessageClicked(clickableConfig.getId());
                }
            });
        } else {
            container.setOnClickListener(null);
            container.setClickable(false);
        }
    }

    public /* synthetic */ MADisplayMessageDelegateAdapter(Listener listener, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : listener);
    }
}
