package jp.tokyodisneyresort.portalapp.ui.notice;

import U7.q1;
import android.content.Context;
import android.util.AttributeSet;
import android.widget.ImageButton;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.google.android.material.snackbar.a;
import jp.tokyodisneyresort.portalapp.R;
import jp.tokyodisneyresort.portalapp.utils.C1287j;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p032kotlin.Metadata;
import p032kotlin.jvm.internal.C1338k;
import p032kotlin.jvm.internal.C1346t;
import p079za.k;

/* JADX INFO: compiled from: OlcSnackbarContentLayout.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u00020\u00012\u00020\u0002B'\b\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u001f\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000b\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u001f\u0010\u0010\u001a\u00020\r2\u0006\u0010\u000b\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u0010\u0010\u000fR\u001b\u0010\u0015\u001a\u00020\u00118FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u0010\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u001b\u0010\u0017\u001a\u00020\u00118FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u000e\u0010\u0012\u001a\u0004\b\u0016\u0010\u0014R\u001b\u0010\u001c\u001a\u00020\u00188FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u0019\u0010\u0012\u001a\u0004\b\u001a\u0010\u001bR\u001b\u0010\u001f\u001a\u00020\u00118FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u001d\u0010\u0012\u001a\u0004\b\u001e\u0010\u0014¨\u0006 "}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/notice/OlcSnackbarContentLayout;", "Landroid/widget/RelativeLayout;", "Lcom/google/android/material/snackbar/a;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "delay", "duration", "Lza/G;", "b", "(II)V", "a", "Landroid/widget/TextView;", "Lza/k;", "getTitleView", "()Landroid/widget/TextView;", "titleView", "getMessageView", "messageView", "Landroid/widget/ImageButton;", "c", "getCloseButton", "()Landroid/widget/ImageButton;", "closeButton", "d", "getActionView", "actionView", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public final class OlcSnackbarContentLayout extends RelativeLayout implements a {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final k titleView;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final k messageView;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final k closeButton;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final k actionView;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public OlcSnackbarContentLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        C1346t.f(context, "context");
    }

    public void a(int delay, int duration) {
        q1.C(getMessageView(), delay, duration);
        q1.C(getCloseButton(), delay, duration);
    }

    public void b(int delay, int duration) {
        q1.D(getMessageView(), delay, duration);
        q1.D(getCloseButton(), delay, duration);
    }

    public final TextView getActionView() {
        return (TextView) this.actionView.getValue();
    }

    public final ImageButton getCloseButton() {
        return (ImageButton) this.closeButton.getValue();
    }

    public final TextView getMessageView() {
        return (TextView) this.messageView.getValue();
    }

    public final TextView getTitleView() {
        return (TextView) this.titleView.getValue();
    }

    public /* synthetic */ OlcSnackbarContentLayout(Context context, AttributeSet attributeSet, int i, int i2, C1338k c1338k) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OlcSnackbarContentLayout(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        C1346t.f(context, "context");
        this.titleView = C1287j.e(this, R.id.text_title);
        this.messageView = C1287j.e(this, R.id.text_message);
        this.closeButton = C1287j.e(this, R.id.button_close);
        this.actionView = C1287j.e(this, R.id.text_action);
    }
}
