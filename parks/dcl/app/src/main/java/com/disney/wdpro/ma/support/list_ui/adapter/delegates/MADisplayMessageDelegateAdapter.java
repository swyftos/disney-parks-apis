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
import com.couchbase.lite.internal.core.C4Constants;
import com.disney.wdpro.commons.adapter.DelegateAdapter;
import com.disney.wdpro.ma.accessibility.MAViewAccessibilityExtensions;
import com.disney.wdpro.ma.accessibility.model.MAAccessibleViewType;
import com.disney.wdpro.ma.accessibility.model.MAAccessibleViewTypeKt;
import com.disney.wdpro.ma.support.core.common.ViewMargins;
import com.disney.wdpro.ma.support.core.extensions.ResourcesExtensionsKt;
import com.disney.wdpro.ma.support.core.extensions.StringExtensionsKt;
import com.disney.wdpro.ma.support.core.extensions.ViewExtensionsKt;
import com.disney.wdpro.ma.support.list_ui.R$id;
import com.disney.wdpro.ma.support.list_ui.R$layout;
import com.disney.wdpro.ma.support.list_ui.R$style;
import com.disney.wdpro.ma.support.list_ui.adapter.model.MADiffUtilAdapterItem;
import com.disney.wdpro.ma.view_commons.dimension.MADimensionSpec;
import com.disney.wdpro.ma.view_commons.dimension.MADimensionToPixelTransformer;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jivesoftware.smack.packet.Message;

/* JADX INFO: compiled from: MADisplayMessageDelegateAdapter.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\r\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\r\u0018\u0000 \u001c2\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u00012\u00020\u0004:\u0006\u001d\u001c\u001e\u001f !B\u0013\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0019\u0010\u000b\u001a\u0004\u0018\u00010\n2\u0006\u0010\t\u001a\u00020\u0003H\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0019\u0010\r\u001a\u0004\u0018\u00010\n2\u0006\u0010\t\u001a\u00020\u0003H\u0002¢\u0006\u0004\b\r\u0010\fJ!\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u000f\u001a\u00020\u000e2\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0017\u001a\u00020\u00022\u0006\u0010\u0016\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u001f\u0010\u001a\u001a\u00020\u00122\u0006\u0010\u0019\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u001a\u0010\u001b¨\u0006\""}, d2 = {"Lcom/disney/wdpro/ma/support/list_ui/adapter/delegates/MADisplayMessageDelegateAdapter;", "Lcom/disney/wdpro/commons/adapter/DelegateAdapter;", "Lcom/disney/wdpro/ma/support/list_ui/adapter/delegates/MADisplayMessageDelegateAdapter$DisplayMessageViewHolder;", "Lcom/disney/wdpro/ma/support/list_ui/adapter/delegates/MADisplayMessageDelegateAdapter$DisplayMessageViewType;", "Lcom/disney/wdpro/ma/accessibility/MAViewAccessibilityExtensions;", "Lcom/disney/wdpro/ma/support/list_ui/adapter/delegates/MADisplayMessageDelegateAdapter$Listener;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "<init>", "(Lcom/disney/wdpro/ma/support/list_ui/adapter/delegates/MADisplayMessageDelegateAdapter$Listener;)V", "item", "", "getContentDescription", "(Lcom/disney/wdpro/ma/support/list_ui/adapter/delegates/MADisplayMessageDelegateAdapter$DisplayMessageViewType;)Ljava/lang/CharSequence;", "getMessageText", "Landroidx/constraintlayout/widget/ConstraintLayout;", "textViewContainer", "Lcom/disney/wdpro/ma/support/core/common/ViewMargins;", "padding", "", "setPadding", "(Landroidx/constraintlayout/widget/ConstraintLayout;Lcom/disney/wdpro/ma/support/core/common/ViewMargins;)V", "Landroid/view/ViewGroup;", Message.Thread.PARENT_ATTRIBUTE_NAME, "onCreateViewHolder", "(Landroid/view/ViewGroup;)Lcom/disney/wdpro/ma/support/list_ui/adapter/delegates/MADisplayMessageDelegateAdapter$DisplayMessageViewHolder;", "holder", "onBindViewHolder", "(Lcom/disney/wdpro/ma/support/list_ui/adapter/delegates/MADisplayMessageDelegateAdapter$DisplayMessageViewHolder;Lcom/disney/wdpro/ma/support/list_ui/adapter/delegates/MADisplayMessageDelegateAdapter$DisplayMessageViewType;)V", "Companion", "ClickableConfig", "DisplayMessageViewHolder", "DisplayMessageViewType", C4Constants.LogDomain.LISTENER, "MessageType", "ma-list-ui_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class MADisplayMessageDelegateAdapter implements DelegateAdapter<DisplayMessageViewHolder, DisplayMessageViewType>, MAViewAccessibilityExtensions {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final int VIEW_TYPE = R$id.ma_display_text_view_type;

    /* JADX INFO: compiled from: MADisplayMessageDelegateAdapter.kt */
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/disney/wdpro/ma/support/list_ui/adapter/delegates/MADisplayMessageDelegateAdapter$ClickableConfig;", "", "ma-list-ui_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final /* data */ class ClickableConfig {
    }

    /* JADX INFO: compiled from: MADisplayMessageDelegateAdapter.kt */
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\bf\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/disney/wdpro/ma/support/list_ui/adapter/delegates/MADisplayMessageDelegateAdapter$Listener;", "", "ma-list-ui_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public interface Listener {
    }

    /* JADX INFO: compiled from: MADisplayMessageDelegateAdapter.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/disney/wdpro/ma/support/list_ui/adapter/delegates/MADisplayMessageDelegateAdapter$MessageType;", "", "(Ljava/lang/String;I)V", "PLAIN_STRING", "HTML_STRING", "SPANNABLE_STRING", "ma-list-ui_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public enum MessageType {
        PLAIN_STRING,
        HTML_STRING,
        SPANNABLE_STRING
    }

    /* JADX INFO: compiled from: MADisplayMessageDelegateAdapter.kt */
    @Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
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

    /* JADX WARN: Multi-variable type inference failed */
    public MADisplayMessageDelegateAdapter() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    public MADisplayMessageDelegateAdapter(Listener listener) {
    }

    public /* synthetic */ MADisplayMessageDelegateAdapter(Listener listener, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : listener);
    }

    @Override // com.disney.wdpro.ma.accessibility.MAViewAccessibilityExtensions
    public AccessibilityManager getAccessibilityManager(View view) {
        return MAViewAccessibilityExtensions.DefaultImpls.getAccessibilityManager(this, view);
    }

    @Override // com.disney.wdpro.commons.adapter.DelegateAdapter
    public DisplayMessageViewHolder onCreateViewHolder(ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        return new DisplayMessageViewHolder(ViewExtensionsKt.inflate$default(parent, R$layout.ma_item_display_text, false, 2, null));
    }

    /* JADX WARN: Code duplicated, block: B:11:0x006c  */
    @Override // com.disney.wdpro.commons.adapter.DelegateAdapter
    public void onBindViewHolder(DisplayMessageViewHolder holder, DisplayMessageViewType item) {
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
        messageTextView.setTextSize(textSize != null ? textSize.floatValue() : 16.0f);
        messageTextView.setTextAppearance(item.getStyle());
        MADimensionSpec addedLineSpacing = item.getAddedLineSpacing();
        if (addedLineSpacing != null) {
            MADimensionToPixelTransformer mADimensionToPixelTransformer = new MADimensionToPixelTransformer();
            Context context = messageTextView.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "messageTextView.context");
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
        item.getClickableConfig();
        container.setOnClickListener(null);
        container.setClickable(false);
    }

    private final CharSequence getContentDescription(DisplayMessageViewType item) {
        if (item.getContentDescription().length() > 0) {
            return item.getContentDescription();
        }
        if (WhenMappings.$EnumSwitchMapping$0[item.getStringType().ordinal()] == 1) {
            return item.getSpannableMessage();
        }
        return item.getMessage();
    }

    private final CharSequence getMessageText(DisplayMessageViewType item) {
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
            Intrinsics.checkNotNullExpressionValue(resources, "resources");
            textViewContainer.setPadding(ResourcesExtensionsKt.px(resources, padding.getLeftMargin()), ResourcesExtensionsKt.px(resources, padding.getTopMargin()), ResourcesExtensionsKt.px(resources, padding.getRightMargin()), ResourcesExtensionsKt.px(resources, padding.getBottomMargin()));
        }
    }

    /* JADX INFO: compiled from: MADisplayMessageDelegateAdapter.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"Lcom/disney/wdpro/ma/support/list_ui/adapter/delegates/MADisplayMessageDelegateAdapter$DisplayMessageViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "itemView", "Landroid/view/View;", "(Landroid/view/View;)V", "container", "Landroidx/constraintlayout/widget/ConstraintLayout;", "getContainer", "()Landroidx/constraintlayout/widget/ConstraintLayout;", "messageTextView", "Landroid/widget/TextView;", "getMessageTextView", "()Landroid/widget/TextView;", "ma-list-ui_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class DisplayMessageViewHolder extends RecyclerView.ViewHolder {
        private final ConstraintLayout container;
        private final TextView messageTextView;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public DisplayMessageViewHolder(View itemView) {
            super(itemView);
            Intrinsics.checkNotNullParameter(itemView, "itemView");
            View viewFindViewById = itemView.findViewById(R$id.cl_text_container);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById, "itemView.findViewById(R.id.cl_text_container)");
            this.container = (ConstraintLayout) viewFindViewById;
            View viewFindViewById2 = itemView.findViewById(R$id.tv_text_to_display);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "itemView.findViewById(R.id.tv_text_to_display)");
            this.messageTextView = (TextView) viewFindViewById2;
        }

        public final ConstraintLayout getContainer() {
            return this.container;
        }

        public final TextView getMessageTextView() {
            return this.messageTextView;
        }
    }

    /* JADX INFO: compiled from: MADisplayMessageDelegateAdapter.kt */
    @Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0010\u0000\n\u0002\b\u001e\b\u0086\b\u0018\u00002\u00020\u0001B\u007f\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0003\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\b\u001a\u00020\u0006\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t\u0012\b\b\u0002\u0010\f\u001a\u00020\u000b\u0012\b\b\u0002\u0010\r\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u000e\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0010\u0012\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0012\u0012\b\b\u0002\u0010\u0015\u001a\u00020\u0014¢\u0006\u0004\b\u0016\u0010\u0017J\u0017\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u0018\u001a\u00020\u0001H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u0017\u0010\u001c\u001a\u00020\u00192\u0006\u0010\u0018\u001a\u00020\u0001H\u0016¢\u0006\u0004\b\u001c\u0010\u001bJ\u000f\u0010\u001d\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ\u0010\u0010\u001f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u001f\u0010 J\u0010\u0010!\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b!\u0010\u001eJ\u001a\u0010#\u001a\u00020\u00192\b\u0010\u0018\u001a\u0004\u0018\u00010\"HÖ\u0003¢\u0006\u0004\b#\u0010$R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010%\u001a\u0004\b&\u0010 R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010'\u001a\u0004\b(\u0010)R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010*\u001a\u0004\b+\u0010\u001eR\u0017\u0010\b\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\b\u0010*\u001a\u0004\b,\u0010\u001eR\u0019\u0010\n\u001a\u0004\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\b\n\u0010-\u001a\u0004\b.\u0010/R\u0017\u0010\f\u001a\u00020\u000b8\u0006¢\u0006\f\n\u0004\b\f\u00100\u001a\u0004\b1\u00102R\u0017\u0010\r\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\r\u0010%\u001a\u0004\b3\u0010 R\u0019\u0010\u000f\u001a\u0004\u0018\u00010\u000e8\u0006¢\u0006\f\n\u0004\b\u000f\u00104\u001a\u0004\b5\u00106R\u0019\u0010\u0013\u001a\u0004\u0018\u00010\u00128\u0006¢\u0006\f\n\u0004\b\u0013\u00107\u001a\u0004\b8\u00109R\u0017\u0010\u0015\u001a\u00020\u00148\u0006¢\u0006\f\n\u0004\b\u0015\u0010:\u001a\u0004\b;\u0010<R\u0019\u0010\u0011\u001a\u0004\u0018\u00010\u00108\u0006¢\u0006\f\n\u0004\b\u0011\u0010=\u001a\u0004\b>\u0010?¨\u0006@"}, d2 = {"Lcom/disney/wdpro/ma/support/list_ui/adapter/delegates/MADisplayMessageDelegateAdapter$DisplayMessageViewType;", "Lcom/disney/wdpro/ma/support/list_ui/adapter/model/MADiffUtilAdapterItem;", "", "message", "", "textSize", "", "style", OTUXParamsKeys.OT_UX_TEXT_ALIGNMENT, "Lcom/disney/wdpro/ma/support/core/common/ViewMargins;", "viewDimensions", "Lcom/disney/wdpro/ma/support/list_ui/adapter/delegates/MADisplayMessageDelegateAdapter$MessageType;", "stringType", "contentDescription", "Landroid/text/SpannableString;", "spannableMessage", "Lcom/disney/wdpro/ma/support/list_ui/adapter/delegates/MADisplayMessageDelegateAdapter$ClickableConfig;", "clickableConfig", "Lcom/disney/wdpro/ma/view_commons/dimension/MADimensionSpec;", "addedLineSpacing", "Lcom/disney/wdpro/ma/accessibility/model/MAAccessibleViewType;", "accessibilityRole", "<init>", "(Ljava/lang/String;Ljava/lang/Float;IILcom/disney/wdpro/ma/support/core/common/ViewMargins;Lcom/disney/wdpro/ma/support/list_ui/adapter/delegates/MADisplayMessageDelegateAdapter$MessageType;Ljava/lang/String;Landroid/text/SpannableString;Lcom/disney/wdpro/ma/support/list_ui/adapter/delegates/MADisplayMessageDelegateAdapter$ClickableConfig;Lcom/disney/wdpro/ma/view_commons/dimension/MADimensionSpec;Lcom/disney/wdpro/ma/accessibility/model/MAAccessibleViewType;)V", "other", "", "compareContentTo", "(Lcom/disney/wdpro/ma/support/list_ui/adapter/model/MADiffUtilAdapterItem;)Z", "isTheSameAs", "getViewType", "()I", "toString", "()Ljava/lang/String;", "hashCode", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getMessage", "Ljava/lang/Float;", "getTextSize", "()Ljava/lang/Float;", "I", "getStyle", "getTextAlignment", "Lcom/disney/wdpro/ma/support/core/common/ViewMargins;", "getViewDimensions", "()Lcom/disney/wdpro/ma/support/core/common/ViewMargins;", "Lcom/disney/wdpro/ma/support/list_ui/adapter/delegates/MADisplayMessageDelegateAdapter$MessageType;", "getStringType", "()Lcom/disney/wdpro/ma/support/list_ui/adapter/delegates/MADisplayMessageDelegateAdapter$MessageType;", "getContentDescription", "Landroid/text/SpannableString;", "getSpannableMessage", "()Landroid/text/SpannableString;", "Lcom/disney/wdpro/ma/view_commons/dimension/MADimensionSpec;", "getAddedLineSpacing", "()Lcom/disney/wdpro/ma/view_commons/dimension/MADimensionSpec;", "Lcom/disney/wdpro/ma/accessibility/model/MAAccessibleViewType;", "getAccessibilityRole", "()Lcom/disney/wdpro/ma/accessibility/model/MAAccessibleViewType;", "Lcom/disney/wdpro/ma/support/list_ui/adapter/delegates/MADisplayMessageDelegateAdapter$ClickableConfig;", "getClickableConfig", "()Lcom/disney/wdpro/ma/support/list_ui/adapter/delegates/MADisplayMessageDelegateAdapter$ClickableConfig;", "ma-list-ui_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final /* data */ class DisplayMessageViewType implements MADiffUtilAdapterItem {
        private final MAAccessibleViewType accessibilityRole;
        private final MADimensionSpec addedLineSpacing;
        private final String contentDescription;
        private final String message;
        private final SpannableString spannableMessage;
        private final MessageType stringType;
        private final int style;
        private final int textAlignment;
        private final Float textSize;
        private final ViewMargins viewDimensions;

        public DisplayMessageViewType() {
            this(null, null, 0, 0, null, null, null, null, null, null, null, 2047, null);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof DisplayMessageViewType)) {
                return false;
            }
            DisplayMessageViewType displayMessageViewType = (DisplayMessageViewType) other;
            return Intrinsics.areEqual(this.message, displayMessageViewType.message) && Intrinsics.areEqual((Object) this.textSize, (Object) displayMessageViewType.textSize) && this.style == displayMessageViewType.style && this.textAlignment == displayMessageViewType.textAlignment && Intrinsics.areEqual(this.viewDimensions, displayMessageViewType.viewDimensions) && this.stringType == displayMessageViewType.stringType && Intrinsics.areEqual(this.contentDescription, displayMessageViewType.contentDescription) && Intrinsics.areEqual(this.spannableMessage, displayMessageViewType.spannableMessage) && Intrinsics.areEqual((Object) null, (Object) null) && Intrinsics.areEqual(this.addedLineSpacing, displayMessageViewType.addedLineSpacing) && Intrinsics.areEqual(this.accessibilityRole, displayMessageViewType.accessibilityRole);
        }

        public final ClickableConfig getClickableConfig() {
            return null;
        }

        public int hashCode() {
            int iHashCode = this.message.hashCode() * 31;
            Float f = this.textSize;
            int iHashCode2 = (((((iHashCode + (f == null ? 0 : f.hashCode())) * 31) + Integer.hashCode(this.style)) * 31) + Integer.hashCode(this.textAlignment)) * 31;
            ViewMargins viewMargins = this.viewDimensions;
            int iHashCode3 = (((((iHashCode2 + (viewMargins == null ? 0 : viewMargins.hashCode())) * 31) + this.stringType.hashCode()) * 31) + this.contentDescription.hashCode()) * 31;
            SpannableString spannableString = this.spannableMessage;
            int iHashCode4 = (iHashCode3 + (spannableString == null ? 0 : spannableString.hashCode())) * 961;
            MADimensionSpec mADimensionSpec = this.addedLineSpacing;
            return ((iHashCode4 + (mADimensionSpec != null ? mADimensionSpec.hashCode() : 0)) * 31) + this.accessibilityRole.hashCode();
        }

        public String toString() {
            String str = this.message;
            Float f = this.textSize;
            int i = this.style;
            int i2 = this.textAlignment;
            ViewMargins viewMargins = this.viewDimensions;
            MessageType messageType = this.stringType;
            String str2 = this.contentDescription;
            SpannableString spannableString = this.spannableMessage;
            return "DisplayMessageViewType(message=" + str + ", textSize=" + f + ", style=" + i + ", textAlignment=" + i2 + ", viewDimensions=" + viewMargins + ", stringType=" + messageType + ", contentDescription=" + str2 + ", spannableMessage=" + ((Object) spannableString) + ", clickableConfig=" + ((Object) null) + ", addedLineSpacing=" + this.addedLineSpacing + ", accessibilityRole=" + this.accessibilityRole + ")";
        }

        public DisplayMessageViewType(String message, Float f, int i, int i2, ViewMargins viewMargins, MessageType stringType, String contentDescription, SpannableString spannableString, ClickableConfig clickableConfig, MADimensionSpec mADimensionSpec, MAAccessibleViewType accessibilityRole) {
            Intrinsics.checkNotNullParameter(message, "message");
            Intrinsics.checkNotNullParameter(stringType, "stringType");
            Intrinsics.checkNotNullParameter(contentDescription, "contentDescription");
            Intrinsics.checkNotNullParameter(accessibilityRole, "accessibilityRole");
            this.message = message;
            this.textSize = f;
            this.style = i;
            this.textAlignment = i2;
            this.viewDimensions = viewMargins;
            this.stringType = stringType;
            this.contentDescription = contentDescription;
            this.spannableMessage = spannableString;
            this.addedLineSpacing = mADimensionSpec;
            this.accessibilityRole = accessibilityRole;
        }

        public /* synthetic */ DisplayMessageViewType(String str, Float f, int i, int i2, ViewMargins viewMargins, MessageType messageType, String str2, SpannableString spannableString, ClickableConfig clickableConfig, MADimensionSpec mADimensionSpec, MAAccessibleViewType mAAccessibleViewType, int i3, DefaultConstructorMarker defaultConstructorMarker) {
            this((i3 & 1) != 0 ? "" : str, (i3 & 2) != 0 ? null : f, (i3 & 4) != 0 ? R$style.DefaultDisplayMessageStyle : i, (i3 & 8) != 0 ? 2 : i2, (i3 & 16) != 0 ? null : viewMargins, (i3 & 32) != 0 ? MessageType.PLAIN_STRING : messageType, (i3 & 64) != 0 ? "" : str2, (i3 & 128) != 0 ? null : spannableString, (i3 & 256) != 0 ? null : clickableConfig, (i3 & 512) != 0 ? null : mADimensionSpec, (i3 & 1024) != 0 ? MAAccessibleViewType.Standard.INSTANCE : mAAccessibleViewType);
        }

        public final String getMessage() {
            return this.message;
        }

        public final Float getTextSize() {
            return this.textSize;
        }

        public final int getStyle() {
            return this.style;
        }

        public final int getTextAlignment() {
            return this.textAlignment;
        }

        public final ViewMargins getViewDimensions() {
            return this.viewDimensions;
        }

        public final MessageType getStringType() {
            return this.stringType;
        }

        public final String getContentDescription() {
            return this.contentDescription;
        }

        public final SpannableString getSpannableMessage() {
            return this.spannableMessage;
        }

        public final MADimensionSpec getAddedLineSpacing() {
            return this.addedLineSpacing;
        }

        public final MAAccessibleViewType getAccessibilityRole() {
            return this.accessibilityRole;
        }

        @Override // com.disney.wdpro.ma.support.list_ui.adapter.model.MADiffUtilAdapterItem
        public boolean compareContentTo(MADiffUtilAdapterItem other) {
            Intrinsics.checkNotNullParameter(other, "other");
            return Intrinsics.areEqual(this, other);
        }

        @Override // com.disney.wdpro.ma.support.list_ui.adapter.model.MADiffUtilAdapterItem
        public boolean isTheSameAs(MADiffUtilAdapterItem other) {
            Intrinsics.checkNotNullParameter(other, "other");
            return (other instanceof DisplayMessageViewType) && Intrinsics.areEqual(this.message, ((DisplayMessageViewType) other).message);
        }

        @Override // com.disney.wdpro.commons.adapter.RecyclerViewType
        public int getViewType() {
            return MADisplayMessageDelegateAdapter.INSTANCE.getVIEW_TYPE();
        }
    }

    /* JADX INFO: compiled from: MADisplayMessageDelegateAdapter.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082T¢\u0006\u0002\n\u0000R\u0011\u0010\u0007\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Lcom/disney/wdpro/ma/support/list_ui/adapter/delegates/MADisplayMessageDelegateAdapter$Companion;", "", "()V", "DEFAULT_TEXT_SIZE", "", "NO_ADDED_LINE_SPACING", "", "VIEW_TYPE", "getVIEW_TYPE", "()I", "ma-list-ui_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final int getVIEW_TYPE() {
            return MADisplayMessageDelegateAdapter.VIEW_TYPE;
        }
    }
}
