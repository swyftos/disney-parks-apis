package com.disney.wdpro.ma.das.ui.booking.party_selection.adapter.view;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.disney.wdpro.ma.das.ui.R;
import com.disney.wdpro.ma.support.assets.view.MAAssetView;
import com.disney.wdpro.ma.support.choose_party.view.MAPartyMember;
import com.disney.wdpro.ma.support.hyperion.checkbox.MACheckBox;
import com.disney.wdpro.ma.support.hyperion.checkbox.MACheckBoxKt;
import com.disney.wdpro.ma.support.list_ui.adapter.config.MAImageConfig;
import com.disney.wdpro.ma.view_commons.MATextStyleConfig;
import com.disney.wdpro.ma.view_commons.MATextStyleConfigKt;
import com.disney.wdpro.ma.view_commons.state.MAToggledState;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.internal.url._UrlKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0000\b\u0007\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u000e\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u0015J\u000e\u0010\u0016\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u0017J\u000e\u0010\u0018\u001a\u00020\u00132\u0006\u0010\u0019\u001a\u00020\u001aJ\u000e\u0010\u001b\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u001cJ\u000e\u0010\u001d\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u0017J\u0010\u0010\u001e\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0017J\u0006\u0010\u001f\u001a\u00020\u0013J\u0010\u0010 \u001a\u00020\u00132\b\u0010!\u001a\u0004\u0018\u00010\"R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0011X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006#"}, d2 = {"Lcom/disney/wdpro/ma/das/ui/booking/party_selection/adapter/view/DasPrimaryPartyGuestView;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "defStyleAttr", _UrlKt.FRAGMENT_ENCODE_SET, "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "container", "Landroid/view/ViewGroup;", "titleText", "Landroid/widget/TextView;", "checkBox", "Lcom/disney/wdpro/ma/support/hyperion/checkbox/MACheckBox;", "partyMember", "Lcom/disney/wdpro/ma/support/choose_party/view/MAPartyMember;", "configureMAAssetView", _UrlKt.FRAGMENT_ENCODE_SET, "config", "Lcom/disney/wdpro/ma/support/assets/view/MAAssetView$MAAssetViewConfig;", "setTitleText", "Lcom/disney/wdpro/ma/view_commons/MATextStyleConfig;", "setCheckBoxToggledState", "state", "Lcom/disney/wdpro/ma/view_commons/state/MAToggledState;", "setPartyMemberImage", "Lcom/disney/wdpro/ma/support/list_ui/adapter/config/MAImageConfig;", "setPartyMemberText", "setPartyMemberMessage", "hideDisplayMessage", "setAccessibilityMessage", "text", _UrlKt.FRAGMENT_ENCODE_SET, "ma-das-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class DasPrimaryPartyGuestView extends ConstraintLayout {
    public static final int $stable = 8;

    @NotNull
    private final MACheckBox checkBox;

    @NotNull
    private final ViewGroup container;

    @NotNull
    private final MAPartyMember partyMember;

    @NotNull
    private final TextView titleText;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public DasPrimaryPartyGuestView(@NotNull Context context) {
        this(context, null, 0, 6, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public final void configureMAAssetView(@NotNull MAAssetView.MAAssetViewConfig config) {
        Intrinsics.checkNotNullParameter(config, "config");
        this.partyMember.configureMAAssetView(config);
    }

    public final void hideDisplayMessage() {
        this.partyMember.setMessageTextConfig((MATextStyleConfig) null);
    }

    public final void setAccessibilityMessage(@Nullable String text) {
        ViewGroup viewGroup = this.container;
        if (text == null) {
            text = _UrlKt.FRAGMENT_ENCODE_SET;
        }
        viewGroup.setContentDescription(text);
    }

    public final void setCheckBoxToggledState(@NotNull MAToggledState state) {
        Intrinsics.checkNotNullParameter(state, "state");
        MACheckBoxKt.setToggledState(this.checkBox, state);
    }

    public final void setPartyMemberImage(@NotNull MAImageConfig config) {
        Intrinsics.checkNotNullParameter(config, "config");
        this.partyMember.setImageConfig(config);
    }

    public final void setPartyMemberMessage(@Nullable MATextStyleConfig config) {
        this.partyMember.setMessageTextConfig(config);
    }

    public final void setPartyMemberText(@NotNull MATextStyleConfig config) {
        Intrinsics.checkNotNullParameter(config, "config");
        this.partyMember.setDisplayedTextConfig(config);
    }

    public final void setTitleText(@NotNull MATextStyleConfig config) {
        Intrinsics.checkNotNullParameter(config, "config");
        MATextStyleConfigKt.applyTextConfig(this.titleText, config);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public DasPrimaryPartyGuestView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    @JvmOverloads
    public DasPrimaryPartyGuestView(@NotNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        LayoutInflater.from(context).inflate(R.layout.das_party_primary_guest, (ViewGroup) this, true);
        View viewFindViewById = findViewById(R.id.dasPrimaryGuestContainer);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        this.container = (ViewGroup) viewFindViewById;
        View viewFindViewById2 = findViewById(R.id.dasTitleText);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
        this.titleText = (TextView) viewFindViewById2;
        MACheckBox mACheckBoxFindViewById = findViewById(R.id.dasCheckbox);
        Intrinsics.checkNotNullExpressionValue(mACheckBoxFindViewById, "findViewById(...)");
        this.checkBox = mACheckBoxFindViewById;
        MAPartyMember mAPartyMemberFindViewById = findViewById(R.id.dasPartyMember);
        Intrinsics.checkNotNullExpressionValue(mAPartyMemberFindViewById, "findViewById(...)");
        this.partyMember = mAPartyMemberFindViewById;
    }

    public /* synthetic */ DasPrimaryPartyGuestView(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }
}
