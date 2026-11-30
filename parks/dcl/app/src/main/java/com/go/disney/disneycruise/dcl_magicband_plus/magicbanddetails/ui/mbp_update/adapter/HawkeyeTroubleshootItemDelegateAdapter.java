package com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.ui.mbp_update.adapter;

import android.text.SpannableString;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.core.widget.TextViewCompat;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.commons.adapter.DelegateAdapter;
import com.disney.wdpro.ma.support.core.extensions.ViewExtensionsKt;
import com.disney.wdpro.ma.support.list_ui.adapter.model.MADiffUtilAdapterItem;
import com.disney.wdpro.ma.view_commons.MATextStyleConfig;
import com.disney.wdpro.ma.view_commons.MATextStyleConfigKt;
import com.go.disney.disneycruise.dcl_magicband_plus.R$id;
import com.go.disney.disneycruise.dcl_magicband_plus.R$layout;
import com.inmobile.MMEConstants;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jivesoftware.smack.packet.Message;

/* JADX INFO: compiled from: HawkeyeTroubleshootItemDelegateAdapter.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\u0018\u0000 \u000f2\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0003\r\u000e\u000fB\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\bH\u0016J\u0018\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u0003H\u0016¨\u0006\u0010"}, d2 = {"Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/ui/mbp_update/adapter/HawkeyeTroubleshootItemDelegateAdapter;", "Lcom/disney/wdpro/commons/adapter/DelegateAdapter;", "Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/ui/mbp_update/adapter/HawkeyeTroubleshootItemDelegateAdapter$TroubleshootBulletViewHolder;", "Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/ui/mbp_update/adapter/HawkeyeTroubleshootItemDelegateAdapter$TextType;", "<init>", "()V", "onCreateViewHolder", Message.Thread.PARENT_ATTRIBUTE_NAME, "Landroid/view/ViewGroup;", "onBindViewHolder", "", "holder", "item", "TextType", "TroubleshootBulletViewHolder", "Companion", "dcl-magicband-plus_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class HawkeyeTroubleshootItemDelegateAdapter implements DelegateAdapter<TroubleshootBulletViewHolder, TextType> {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final int VIEW_TYPE = R$id.hawkeye_bullet_item_delegate_adapter_view_type;

    @Override // com.disney.wdpro.commons.adapter.DelegateAdapter
    public TroubleshootBulletViewHolder onCreateViewHolder(ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        return new TroubleshootBulletViewHolder(ViewExtensionsKt.inflate$default(parent, R$layout.hawkeye_item_troubleshooting_step, false, 2, null));
    }

    @Override // com.disney.wdpro.commons.adapter.DelegateAdapter
    public void onBindViewHolder(TroubleshootBulletViewHolder holder, TextType item) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(item, "item");
        holder.onBind(item);
    }

    /* JADX INFO: compiled from: HawkeyeTroubleshootItemDelegateAdapter.kt */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0002\u0007\bB\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0005\u0010\u0006\u0082\u0001\u0002\t\n¨\u0006\u000b"}, d2 = {"Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/ui/mbp_update/adapter/HawkeyeTroubleshootItemDelegateAdapter$TextType;", "Lcom/disney/wdpro/ma/support/list_ui/adapter/model/MADiffUtilAdapterItem;", "<init>", "()V", "", "getViewType", "()I", "SpannableText", "ConfigurableText", "Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/ui/mbp_update/adapter/HawkeyeTroubleshootItemDelegateAdapter$TextType$ConfigurableText;", "Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/ui/mbp_update/adapter/HawkeyeTroubleshootItemDelegateAdapter$TextType$SpannableText;", "dcl-magicband-plus_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static abstract class TextType implements MADiffUtilAdapterItem {
        public /* synthetic */ TextType(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private TextType() {
        }

        /* JADX INFO: compiled from: HawkeyeTroubleshootItemDelegateAdapter.kt */
        @Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010\u0000\n\u0002\b\r\b\u0086\b\u0018\u00002\u00020\u0001B3\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0001\u0010\u0007\u001a\u00020\u0006\u0012\u0010\b\u0002\u0010\n\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0012\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0012\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0015\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u001a\u0010\u0018\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0017HÖ\u0003¢\u0006\u0004\b\u0018\u0010\u0019R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u001d\u001a\u0004\b\u001e\u0010\u0014R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u001f\u001a\u0004\b \u0010\u0016R\"\u0010\n\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\n\u0010!\u001a\u0004\b\"\u0010#¨\u0006$"}, d2 = {"Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/ui/mbp_update/adapter/HawkeyeTroubleshootItemDelegateAdapter$TextType$SpannableText;", "Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/ui/mbp_update/adapter/HawkeyeTroubleshootItemDelegateAdapter$TextType;", "Landroid/text/SpannableString;", "text", "", "accessibilityText", "", "style", "Lkotlin/Function0;", "", "onClickAction", "<init>", "(Landroid/text/SpannableString;Ljava/lang/String;ILkotlin/jvm/functions/Function0;)V", "Lcom/disney/wdpro/ma/support/list_ui/adapter/model/MADiffUtilAdapterItem;", "other", "", "compareContentTo", "(Lcom/disney/wdpro/ma/support/list_ui/adapter/model/MADiffUtilAdapterItem;)Z", "isTheSameAs", "toString", "()Ljava/lang/String;", "hashCode", "()I", "", "equals", "(Ljava/lang/Object;)Z", "Landroid/text/SpannableString;", "getText", "()Landroid/text/SpannableString;", "Ljava/lang/String;", "getAccessibilityText", "I", "getStyle", "Lkotlin/jvm/functions/Function0;", "getOnClickAction", "()Lkotlin/jvm/functions/Function0;", "dcl-magicband-plus_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final /* data */ class SpannableText extends TextType {
            private final String accessibilityText;
            private final Function0<Unit> onClickAction;
            private final int style;
            private final SpannableString text;

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof SpannableText)) {
                    return false;
                }
                SpannableText spannableText = (SpannableText) other;
                return Intrinsics.areEqual(this.text, spannableText.text) && Intrinsics.areEqual(this.accessibilityText, spannableText.accessibilityText) && this.style == spannableText.style && Intrinsics.areEqual(this.onClickAction, spannableText.onClickAction);
            }

            public int hashCode() {
                int iHashCode = ((((this.text.hashCode() * 31) + this.accessibilityText.hashCode()) * 31) + Integer.hashCode(this.style)) * 31;
                Function0<Unit> function0 = this.onClickAction;
                return iHashCode + (function0 == null ? 0 : function0.hashCode());
            }

            public String toString() {
                SpannableString spannableString = this.text;
                return "SpannableText(text=" + ((Object) spannableString) + ", accessibilityText=" + this.accessibilityText + ", style=" + this.style + ", onClickAction=" + this.onClickAction + ")";
            }

            public /* synthetic */ SpannableText(SpannableString spannableString, String str, int i, Function0 function0, int i2, DefaultConstructorMarker defaultConstructorMarker) {
                this(spannableString, str, i, (i2 & 8) != 0 ? null : function0);
            }

            public final SpannableString getText() {
                return this.text;
            }

            public final String getAccessibilityText() {
                return this.accessibilityText;
            }

            public final int getStyle() {
                return this.style;
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public SpannableText(SpannableString text, String accessibilityText, int i, Function0<Unit> function0) {
                super(null);
                Intrinsics.checkNotNullParameter(text, "text");
                Intrinsics.checkNotNullParameter(accessibilityText, "accessibilityText");
                this.text = text;
                this.accessibilityText = accessibilityText;
                this.style = i;
                this.onClickAction = function0;
            }

            @Override // com.disney.wdpro.ma.support.list_ui.adapter.model.MADiffUtilAdapterItem
            public boolean compareContentTo(MADiffUtilAdapterItem other) {
                Intrinsics.checkNotNullParameter(other, "other");
                return Intrinsics.areEqual(this, other);
            }

            @Override // com.disney.wdpro.ma.support.list_ui.adapter.model.MADiffUtilAdapterItem
            public boolean isTheSameAs(MADiffUtilAdapterItem other) {
                Intrinsics.checkNotNullParameter(other, "other");
                return (other instanceof SpannableText) && Intrinsics.areEqual(this.text, ((SpannableText) other).text);
            }
        }

        /* JADX INFO: compiled from: HawkeyeTroubleshootItemDelegateAdapter.kt */
        @Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\t\b\u0086\b\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u000e\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\u000e\u0010\rJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u001a\u0010\u0016\u001a\u00020\u000b2\b\u0010\n\u001a\u0004\u0018\u00010\u0015HÖ\u0003¢\u0006\u0004\b\u0016\u0010\u0017R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\"\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u001b\u001a\u0004\b\u001c\u0010\u001d¨\u0006\u001e"}, d2 = {"Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/ui/mbp_update/adapter/HawkeyeTroubleshootItemDelegateAdapter$TextType$ConfigurableText;", "Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/ui/mbp_update/adapter/HawkeyeTroubleshootItemDelegateAdapter$TextType;", "Lcom/disney/wdpro/ma/view_commons/MATextStyleConfig;", "textConfig", "Lkotlin/Function0;", "", "onClickAction", "<init>", "(Lcom/disney/wdpro/ma/view_commons/MATextStyleConfig;Lkotlin/jvm/functions/Function0;)V", "Lcom/disney/wdpro/ma/support/list_ui/adapter/model/MADiffUtilAdapterItem;", "other", "", "compareContentTo", "(Lcom/disney/wdpro/ma/support/list_ui/adapter/model/MADiffUtilAdapterItem;)Z", "isTheSameAs", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "equals", "(Ljava/lang/Object;)Z", "Lcom/disney/wdpro/ma/view_commons/MATextStyleConfig;", "getTextConfig", "()Lcom/disney/wdpro/ma/view_commons/MATextStyleConfig;", "Lkotlin/jvm/functions/Function0;", "getOnClickAction", "()Lkotlin/jvm/functions/Function0;", "dcl-magicband-plus_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final /* data */ class ConfigurableText extends TextType {
            private final Function0<Unit> onClickAction;
            private final MATextStyleConfig textConfig;

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof ConfigurableText)) {
                    return false;
                }
                ConfigurableText configurableText = (ConfigurableText) other;
                return Intrinsics.areEqual(this.textConfig, configurableText.textConfig) && Intrinsics.areEqual(this.onClickAction, configurableText.onClickAction);
            }

            public int hashCode() {
                int iHashCode = this.textConfig.hashCode() * 31;
                Function0<Unit> function0 = this.onClickAction;
                return iHashCode + (function0 == null ? 0 : function0.hashCode());
            }

            public String toString() {
                return "ConfigurableText(textConfig=" + this.textConfig + ", onClickAction=" + this.onClickAction + ")";
            }

            public /* synthetic */ ConfigurableText(MATextStyleConfig mATextStyleConfig, Function0 function0, int i, DefaultConstructorMarker defaultConstructorMarker) {
                this(mATextStyleConfig, (i & 2) != 0 ? null : function0);
            }

            public final MATextStyleConfig getTextConfig() {
                return this.textConfig;
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public ConfigurableText(MATextStyleConfig textConfig, Function0<Unit> function0) {
                super(null);
                Intrinsics.checkNotNullParameter(textConfig, "textConfig");
                this.textConfig = textConfig;
                this.onClickAction = function0;
            }

            @Override // com.disney.wdpro.ma.support.list_ui.adapter.model.MADiffUtilAdapterItem
            public boolean compareContentTo(MADiffUtilAdapterItem other) {
                Intrinsics.checkNotNullParameter(other, "other");
                return Intrinsics.areEqual(this, other);
            }

            @Override // com.disney.wdpro.ma.support.list_ui.adapter.model.MADiffUtilAdapterItem
            public boolean isTheSameAs(MADiffUtilAdapterItem other) {
                Intrinsics.checkNotNullParameter(other, "other");
                return (other instanceof ConfigurableText) && Intrinsics.areEqual(this.textConfig.getTextWithAccessibility().getText(), ((ConfigurableText) other).textConfig.getTextWithAccessibility().getText());
            }
        }

        @Override // com.disney.wdpro.commons.adapter.RecyclerViewType
        public int getViewType() {
            return HawkeyeTroubleshootItemDelegateAdapter.INSTANCE.getVIEW_TYPE();
        }
    }

    /* JADX INFO: compiled from: HawkeyeTroubleshootItemDelegateAdapter.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000e\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bR\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\f"}, d2 = {"Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/ui/mbp_update/adapter/HawkeyeTroubleshootItemDelegateAdapter$TroubleshootBulletViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "itemView", "Landroid/view/View;", "<init>", "(Landroid/view/View;)V", "textView", "Landroid/widget/TextView;", "onBind", "", MMEConstants.ML_MODEL, "Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/ui/mbp_update/adapter/HawkeyeTroubleshootItemDelegateAdapter$TextType;", "dcl-magicband-plus_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class TroubleshootBulletViewHolder extends RecyclerView.ViewHolder {
        private final TextView textView;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public TroubleshootBulletViewHolder(View itemView) {
            super(itemView);
            Intrinsics.checkNotNullParameter(itemView, "itemView");
            this.textView = (TextView) itemView;
        }

        public final void onBind(TextType model) {
            Intrinsics.checkNotNullParameter(model, "model");
            if (model instanceof TextType.ConfigurableText) {
                MATextStyleConfigKt.applyTextConfig(this.textView, ((TextType.ConfigurableText) model).getTextConfig());
            } else {
                if (!(model instanceof TextType.SpannableText)) {
                    throw new NoWhenBranchMatchedException();
                }
                TextType.SpannableText spannableText = (TextType.SpannableText) model;
                TextViewCompat.setTextAppearance(this.textView, spannableText.getStyle());
                this.textView.setText(spannableText.getText());
                this.textView.setContentDescription(spannableText.getAccessibilityText());
            }
        }
    }

    /* JADX INFO: compiled from: HawkeyeTroubleshootItemDelegateAdapter.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/ui/mbp_update/adapter/HawkeyeTroubleshootItemDelegateAdapter$Companion;", "", "<init>", "()V", "VIEW_TYPE", "", "getVIEW_TYPE", "()I", "dcl-magicband-plus_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final int getVIEW_TYPE() {
            return HawkeyeTroubleshootItemDelegateAdapter.VIEW_TYPE;
        }
    }
}
