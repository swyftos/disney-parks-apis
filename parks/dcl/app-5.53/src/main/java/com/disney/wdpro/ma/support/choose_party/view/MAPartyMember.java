package com.disney.wdpro.ma.support.choose_party.view;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.disney.wdpro.ma.support.assets.view.MAAssetView;
import com.disney.wdpro.ma.support.choose_party.R$id;
import com.disney.wdpro.ma.support.choose_party.R$layout;
import com.disney.wdpro.ma.support.list_ui.adapter.config.MAImageConfig;
import com.disney.wdpro.ma.support.list_ui.adapter.config.MAImageConfigKt;
import com.disney.wdpro.ma.view_commons.MATextStyleConfig;
import com.disney.wdpro.ma.view_commons.MATextStyleConfigKt;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: MAPartyMember.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes4.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0015\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\r\u0010\u000eJ\u0015\u0010\u0010\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u0006¢\u0006\u0004\b\u0010\u0010\u0011J\u0015\u0010\u0013\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\u0012¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0015\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\u0012¢\u0006\u0004\b\u0015\u0010\u0014R\u0014\u0010\u0017\u001a\u00020\u00168\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u0014\u0010\u001a\u001a\u00020\u00198\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR\u0014\u0010\u001c\u001a\u00020\u00198\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u001b¨\u0006\u001d"}, d2 = {"Lcom/disney/wdpro/ma/support/choose_party/view/MAPartyMember;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "Lcom/disney/wdpro/ma/support/list_ui/adapter/config/MAImageConfig;", "config", "", "setImageConfig", "(Lcom/disney/wdpro/ma/support/list_ui/adapter/config/MAImageConfig;)V", "margin", "setImageLeftMargin", "(I)V", "Lcom/disney/wdpro/ma/view_commons/MATextStyleConfig;", "setDisplayedTextConfig", "(Lcom/disney/wdpro/ma/view_commons/MATextStyleConfig;)V", "setMessageTextConfig", "Lcom/disney/wdpro/ma/support/assets/view/MAAssetView;", "avatarAssetView", "Lcom/disney/wdpro/ma/support/assets/view/MAAssetView;", "Landroid/widget/TextView;", "displayedTextView", "Landroid/widget/TextView;", "messageTextView", "ma-choose-party_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class MAPartyMember extends ConstraintLayout {
    private final MAAssetView avatarAssetView;
    private final TextView displayedTextView;
    private final TextView messageTextView;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public MAPartyMember(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public /* synthetic */ MAPartyMember(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    @JvmOverloads
    public MAPartyMember(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        LayoutInflater.from(context).inflate(R$layout.ma_party_member, (ViewGroup) this, true);
        View viewFindViewById = findViewById(R$id.ma_party_selection_avatar);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(R.id.ma_party_selection_avatar)");
        this.avatarAssetView = (MAAssetView) viewFindViewById;
        View viewFindViewById2 = findViewById(R$id.ma_party_member_displayed_text);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(R.id.ma_party_member_displayed_text)");
        this.displayedTextView = (TextView) viewFindViewById2;
        View viewFindViewById3 = findViewById(R$id.ma_party_member_message_text);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(R.id.ma_party_member_message_text)");
        this.messageTextView = (TextView) viewFindViewById3;
    }

    public final void setImageConfig(MAImageConfig config) {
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

    public final void setDisplayedTextConfig(MATextStyleConfig config) {
        Intrinsics.checkNotNullParameter(config, "config");
        MATextStyleConfigKt.applyTextConfig(this.displayedTextView, config);
    }

    public final void setMessageTextConfig(MATextStyleConfig config) {
        if (config != null && config.getTextWithAccessibility().getText().length() > 0) {
            this.messageTextView.setVisibility(0);
            MATextStyleConfigKt.applyTextConfig(this.messageTextView, config);
        } else {
            this.messageTextView.setVisibility(8);
        }
    }
}
