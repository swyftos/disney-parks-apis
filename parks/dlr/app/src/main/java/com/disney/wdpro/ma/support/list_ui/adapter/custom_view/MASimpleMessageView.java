package com.disney.wdpro.ma.support.list_ui.adapter.custom_view;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.disney.wdpro.ma.support.list_ui.adapter.config.MATextStyleConfig;
import com.disney.wdpro.ma.support.list_ui.adapter.config.MATextStyleConfigKt;
import com.disney.wdpro.ma.support.list_ui.databinding.MaSimpleMessageViewBinding;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes18.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001:\u0001\u0010B'\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u000e\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000fR\u000e\u0010\n\u001a\u00020\u000bX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0011"}, d2 = {"Lcom/disney/wdpro/ma/support/list_ui/adapter/custom_view/MASimpleMessageView;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "defStyleAttr", "", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "binding", "Lcom/disney/wdpro/ma/support/list_ui/databinding/MaSimpleMessageViewBinding;", "setupView", "", "config", "Lcom/disney/wdpro/ma/support/list_ui/adapter/custom_view/MASimpleMessageView$Config;", "Config", "ma-list-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class MASimpleMessageView extends ConstraintLayout {

    @NotNull
    private MaSimpleMessageViewBinding binding;

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/disney/wdpro/ma/support/list_ui/adapter/custom_view/MASimpleMessageView$Config;", "", "messageConfig", "Lcom/disney/wdpro/ma/support/list_ui/adapter/config/MATextStyleConfig;", "<init>", "(Lcom/disney/wdpro/ma/support/list_ui/adapter/config/MATextStyleConfig;)V", "getMessageConfig", "()Lcom/disney/wdpro/ma/support/list_ui/adapter/config/MATextStyleConfig;", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "", "ma-list-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class Config {

        @NotNull
        private final MATextStyleConfig messageConfig;

        public Config(@NotNull MATextStyleConfig mATextStyleConfig) {
            Intrinsics.checkNotNullParameter(mATextStyleConfig, "messageConfig");
            this.messageConfig = mATextStyleConfig;
        }

        public static /* synthetic */ Config copy$default(Config config, MATextStyleConfig mATextStyleConfig, int i, Object obj) {
            if ((i & 1) != 0) {
                mATextStyleConfig = config.messageConfig;
            }
            return config.copy(mATextStyleConfig);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final MATextStyleConfig getMessageConfig() {
            return this.messageConfig;
        }

        @NotNull
        public final Config copy(@NotNull MATextStyleConfig messageConfig) {
            Intrinsics.checkNotNullParameter(messageConfig, "messageConfig");
            return new Config(messageConfig);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Config) && Intrinsics.areEqual(this.messageConfig, ((Config) other).messageConfig);
        }

        @NotNull
        public final MATextStyleConfig getMessageConfig() {
            return this.messageConfig;
        }

        public int hashCode() {
            return this.messageConfig.hashCode();
        }

        @NotNull
        public String toString() {
            return "Config(messageConfig=" + this.messageConfig + ")";
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public MASimpleMessageView(@NotNull Context context) {
        this(context, null, 0, 6, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public final void setupView(@NotNull Config config) {
        Intrinsics.checkNotNullParameter(config, "config");
        TextView textView = this.binding.maMessageTextView;
        Intrinsics.checkNotNullExpressionValue(textView, "maMessageTextView");
        MATextStyleConfigKt.applyTextConfig(textView, config.getMessageConfig());
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public MASimpleMessageView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    @JvmOverloads
    public MASimpleMessageView(@NotNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        MaSimpleMessageViewBinding maSimpleMessageViewBindingInflate = MaSimpleMessageViewBinding.inflate(LayoutInflater.from(context), this, true);
        Intrinsics.checkNotNullExpressionValue(maSimpleMessageViewBindingInflate, "inflate(...)");
        this.binding = maSimpleMessageViewBindingInflate;
    }

    public /* synthetic */ MASimpleMessageView(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }
}
