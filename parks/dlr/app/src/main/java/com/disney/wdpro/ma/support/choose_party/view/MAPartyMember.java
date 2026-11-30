package com.disney.wdpro.ma.support.choose_party.view;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.disney.wdpro.ma.support.assets.view.MAAssetView;
import com.disney.wdpro.ma.support.choose_party.R;
import com.disney.wdpro.ma.support.list_ui.adapter.config.MAImageConfig;
import com.disney.wdpro.ma.support.list_ui.adapter.config.MAImageConfigKt;
import com.disney.wdpro.ma.view_commons.MATextStyleConfig;
import com.disney.wdpro.ma.view_commons.MATextStyleConfigKt;
import com.disney.wdpro.opp.dine.common.OppStringUtils;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes15.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u000e\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0012J\u000e\u0010\u0013\u001a\u00020\u00102\u0006\u0010\u0014\u001a\u00020\u0015J\u000e\u0010\u0016\u001a\u00020\u00102\u0006\u0010\u0017\u001a\u00020\u0007J\u000e\u0010\u0018\u001a\u00020\u00102\u0006\u0010\u0014\u001a\u00020\u0019J\u0010\u0010\u001a\u001a\u00020\u00102\b\u0010\u0014\u001a\u0004\u0018\u00010\u0019R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001b"}, d2 = {"Lcom/disney/wdpro/ma/support/choose_party/view/MAPartyMember;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "defStyleAttr", OppStringUtils.EMPTY_STRING, "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "avatarAssetView", "Lcom/disney/wdpro/ma/support/assets/view/MAAssetView;", "displayedTextView", "Landroid/widget/TextView;", "messageTextView", "configureMAAssetView", OppStringUtils.EMPTY_STRING, "configuration", "Lcom/disney/wdpro/ma/support/assets/view/MAAssetView$MAAssetViewConfig;", "setImageConfig", "config", "Lcom/disney/wdpro/ma/support/list_ui/adapter/config/MAImageConfig;", "setImageLeftMargin", "margin", "setDisplayedTextConfig", "Lcom/disney/wdpro/ma/view_commons/MATextStyleConfig;", "setMessageTextConfig", "ma-choose-party_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class MAPartyMember extends ConstraintLayout {

    @NotNull
    private final MAAssetView avatarAssetView;

    @NotNull
    private final TextView displayedTextView;

    @NotNull
    private final TextView messageTextView;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public MAPartyMember(@NotNull Context context) {
        this(context, null, 0, 6, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public final void configureMAAssetView(@NotNull MAAssetView.MAAssetViewConfig configuration) {
        Intrinsics.checkNotNullParameter(configuration, "configuration");
        this.avatarAssetView.configure(configuration);
    }

    public final void setDisplayedTextConfig(@NotNull MATextStyleConfig config) {
        Intrinsics.checkNotNullParameter(config, "config");
        MATextStyleConfigKt.applyTextConfig(this.displayedTextView, config);
    }

    public final void setImageConfig(@NotNull MAImageConfig config) {
        Intrinsics.checkNotNullParameter(config, "config");
        MAImageConfigKt.applyImageConfig(this.avatarAssetView, config);
    }

    public final void setImageLeftMargin(int margin) {
        ViewGroup.LayoutParams layoutParams = this.avatarAssetView.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
        marginLayoutParams.leftMargin = margin;
        this.avatarAssetView.setLayoutParams(marginLayoutParams);
    }

    public final void setMessageTextConfig(@Nullable MATextStyleConfig config) {
        if (config == null || config.getTextWithAccessibility().getText().length() <= 0) {
            this.messageTextView.setVisibility(8);
        } else {
            this.messageTextView.setVisibility(0);
            MATextStyleConfigKt.applyTextConfig(this.messageTextView, config);
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public MAPartyMember(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    @JvmOverloads
    public MAPartyMember(@NotNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        LayoutInflater.from(context).inflate(R.layout.ma_party_member, (ViewGroup) this, true);
        MAAssetView mAAssetViewFindViewById = findViewById(R.id.ma_party_selection_avatar);
        Intrinsics.checkNotNullExpressionValue(mAAssetViewFindViewById, "findViewById(...)");
        this.avatarAssetView = mAAssetViewFindViewById;
        View viewFindViewById = findViewById(R.id.ma_party_member_displayed_text);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        this.displayedTextView = (TextView) viewFindViewById;
        View viewFindViewById2 = findViewById(R.id.ma_party_member_message_text);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
        this.messageTextView = (TextView) viewFindViewById2;
    }

    public /* synthetic */ MAPartyMember(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }
}
