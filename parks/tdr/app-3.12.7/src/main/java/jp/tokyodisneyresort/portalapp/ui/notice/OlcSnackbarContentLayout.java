package jp.tokyodisneyresort.portalapp.ui.notice;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.ImageButton;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.google.android.material.snackbar.a;
import jp.tokyodisneyresort.portalapp.R$id;
import jp.tokyodisneyresort.portalapp.utils.C4382l;
import p144kotlin.Metadata;
import p144kotlin.jvm.internal.C4440k;
import p144kotlin.jvm.internal.C4448t;
import p311xa.s1;
import p337za.k;

/* JADX INFO: compiled from: OlcSnackbarContentLayout.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u00020\u00012\u00020\u0002B'\b\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u001f\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000b\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u001f\u0010\u0010\u001a\u00020\r2\u0006\u0010\u000b\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u0010\u0010\u000fR\u001b\u0010\u0015\u001a\u00020\u00118FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u0010\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u001b\u0010\u0017\u001a\u00020\u00118FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u000e\u0010\u0012\u001a\u0004\b\u0016\u0010\u0014R\u001b\u0010\u001c\u001a\u00020\u00188FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u0019\u0010\u0012\u001a\u0004\b\u001a\u0010\u001bR\u001b\u0010\u001f\u001a\u00020\u00118FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u001d\u0010\u0012\u001a\u0004\b\u001e\u0010\u0014¨\u0006 "}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/notice/OlcSnackbarContentLayout;", "Landroid/widget/RelativeLayout;", "Lcom/google/android/material/snackbar/a;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "delay", "duration", "Lza/G;", "b", "(II)V", "a", "Landroid/widget/TextView;", "Lza/k;", "getTitleView", "()Landroid/widget/TextView;", "titleView", "getMessageView", "messageView", "Landroid/widget/ImageButton;", "c", "getCloseButton", "()Landroid/widget/ImageButton;", "closeButton", "d", "getActionView", "actionView", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class OlcSnackbarContentLayout extends RelativeLayout implements a {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final k titleView;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final k messageView;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final k closeButton;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final k actionView;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public OlcSnackbarContentLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        C4448t.f(context, "context");
    }

    @Override // com.google.android.material.snackbar.a
    public void a(int delay, int duration) {
        s1.C(getMessageView(), delay, duration);
        s1.C(getCloseButton(), delay, duration);
    }

    @Override // com.google.android.material.snackbar.a
    public void b(int delay, int duration) {
        s1.D(getMessageView(), delay, duration);
        s1.D(getCloseButton(), delay, duration);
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

    public /* synthetic */ OlcSnackbarContentLayout(Context context, AttributeSet attributeSet, int i10, int i11, C4440k c4440k) {
        this(context, (i11 & 2) != 0 ? null : attributeSet, (i11 & 4) != 0 ? 0 : i10);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OlcSnackbarContentLayout(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        C4448t.f(context, "context");
        this.titleView = C4382l.e(this, R$id.text_title);
        this.messageView = C4382l.e(this, R$id.text_message);
        this.closeButton = C4382l.e(this, R$id.button_close);
        this.actionView = C4382l.e(this, R$id.text_action);
    }
}
