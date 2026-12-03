package jp.tokyodisneyresort.portalapp.utils;

import U7.P0;
import U7.q1;
import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.google.android.material.snackbar.BaseTransientBottomBar;
import jp.tokyodisneyresort.portalapp.R;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p032kotlin.Metadata;
import p032kotlin.jvm.internal.C1338k;
import p032kotlin.jvm.internal.C1346t;

/* JADX INFO: compiled from: ShortMessage.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u0000 \n2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0002\u000b\fB!\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\t¨\u0006\r"}, d2 = {"Ljp/tokyodisneyresort/portalapp/utils/ShortMessage;", "Lcom/google/android/material/snackbar/BaseTransientBottomBar;", "Landroid/view/ViewGroup;", "parent", "Landroid/view/View;", "content", "Lcom/google/android/material/snackbar/a;", "contentViewCallback", "<init>", "(Landroid/view/ViewGroup;Landroid/view/View;Lcom/google/android/material/snackbar/a;)V", "w", "a", "ShortMessageContentLayout", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public final class ShortMessage extends BaseTransientBottomBar<ShortMessage> {

    /* JADX INFO: renamed from: w, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: compiled from: ShortMessage.kt */
    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u00012\u00020\u0002B'\b\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u001f\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000b\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u001f\u0010\u0010\u001a\u00020\r2\u0006\u0010\u000b\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u0010\u0010\u000fR\u001b\u0010\u0015\u001a\u00020\u00118FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u0010\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0016"}, d2 = {"Ljp/tokyodisneyresort/portalapp/utils/ShortMessage$ShortMessageContentLayout;", "Landroid/widget/RelativeLayout;", "Lcom/google/android/material/snackbar/a;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "delay", "duration", "Lza/G;", "b", "(II)V", "a", "Landroid/widget/TextView;", "Lza/k;", "getMessageView", "()Landroid/widget/TextView;", "messageView", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class ShortMessageContentLayout extends RelativeLayout implements com.google.android.material.snackbar.a {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        private final p079za.k messageView;

        /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
        public ShortMessageContentLayout(Context context, AttributeSet attributeSet) {
            this(context, attributeSet, 0, 4, null);
            C1346t.f(context, "context");
        }

        public void a(int delay, int duration) {
            q1.C(getMessageView(), delay, duration);
        }

        public void b(int delay, int duration) {
            q1.D(getMessageView(), delay, duration);
        }

        public final TextView getMessageView() {
            return (TextView) this.messageView.getValue();
        }

        public /* synthetic */ ShortMessageContentLayout(Context context, AttributeSet attributeSet, int i, int i2, C1338k c1338k) {
            this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ShortMessageContentLayout(Context context, AttributeSet attributeSet, int i) {
            super(context, attributeSet, i);
            C1346t.f(context, "context");
            this.messageView = C1287j.e(this, R.id.message);
        }
    }

    /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.utils.ShortMessage$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: ShortMessage.kt */
    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\r\n\u0002\b\b\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ1\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0005\u001a\u00020\u00042\b\b\u0001\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\t2\b\b\u0003\u0010\f\u001a\u00020\t¢\u0006\u0004\b\u000e\u0010\u000fJ/\u0010\u0012\u001a\u00020\r2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000b\u001a\u00020\t2\b\b\u0003\u0010\f\u001a\u00020\t¢\u0006\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0014\u001a\u00020\t8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0016\u001a\u00020\t8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0016\u0010\u0015R\u0014\u0010\u0017\u001a\u00020\t8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0017\u0010\u0015¨\u0006\u0018"}, d2 = {"Ljp/tokyodisneyresort/portalapp/utils/ShortMessage$a;", "", "<init>", "()V", "Landroid/view/View;", "view", "Landroid/view/ViewGroup;", "a", "(Landroid/view/View;)Landroid/view/ViewGroup;", "", "resId", "duration", "backgroundColor", "Ljp/tokyodisneyresort/portalapp/utils/ShortMessage;", "b", "(Landroid/view/View;III)Ljp/tokyodisneyresort/portalapp/utils/ShortMessage;", "", "message", "c", "(Landroid/view/View;Ljava/lang/CharSequence;II)Ljp/tokyodisneyresort/portalapp/utils/ShortMessage;", "LENGTH_INDEFINITE", "I", "LENGTH_SHORT", "LENGTH_LONG", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(C1338k c1338k) {
            this();
        }

        private final ViewGroup a(View view) {
            ViewGroup viewGroup = null;
            do {
                if (view instanceof FrameLayout) {
                    if (((FrameLayout) view).getId() == 16908290) {
                        return (ViewGroup) view;
                    }
                    viewGroup = (ViewGroup) view;
                }
                if (view != null) {
                    Object parent = view.getParent();
                    view = parent instanceof View ? (View) parent : null;
                }
            } while (view != null);
            return viewGroup;
        }

        public static /* synthetic */ ShortMessage d(Companion companion, View view, int i, int i2, int i3, int i4, Object obj) {
            if ((i4 & 8) != 0) {
                i3 = R.color.b4;
            }
            return companion.b(view, i, i2, i3);
        }

        public static /* synthetic */ ShortMessage e(Companion companion, View view, CharSequence charSequence, int i, int i2, int i3, Object obj) {
            if ((i3 & 8) != 0) {
                i2 = R.color.b4;
            }
            return companion.c(view, charSequence, i, i2);
        }

        public final ShortMessage b(View view, int resId, int duration, int backgroundColor) {
            C1346t.f(view, "view");
            CharSequence text = view.getResources().getText(resId);
            C1346t.e(text, "getText(...)");
            return c(view, text, duration, backgroundColor);
        }

        public final ShortMessage c(View view, CharSequence message, int duration, int backgroundColor) {
            C1346t.f(view, "view");
            C1346t.f(message, "message");
            ViewGroup viewGroupA = a(view);
            if (viewGroupA == null) {
                throw new IllegalArgumentException("No suitable parent found from the given view. Please provide a valid view.");
            }
            View viewInflate = LayoutInflater.from(viewGroupA.getContext()).inflate(R.layout.layout_short_messsage_content, viewGroupA, false);
            C1346t.d(viewInflate, "null cannot be cast to non-null type jp.tokyodisneyresort.portalapp.utils.ShortMessage.ShortMessageContentLayout");
            ShortMessageContentLayout shortMessageContentLayout = (ShortMessageContentLayout) viewInflate;
            shortMessageContentLayout.getMessageView().setText(message);
            ShortMessage shortMessage = new ShortMessage(viewGroupA, shortMessageContentLayout, shortMessageContentLayout, null);
            BaseTransientBottomBar.s sVar = ((BaseTransientBottomBar) shortMessage).c;
            C1346t.e(sVar, "access$getView$p$s-1677810677(...)");
            U7.M.l(shortMessageContentLayout, sVar);
            BaseTransientBottomBar.s sVar2 = ((BaseTransientBottomBar) shortMessage).c;
            Context context = viewGroupA.getContext();
            C1346t.e(context, "getContext(...)");
            sVar2.setBackgroundColor(P0.a(backgroundColor, context));
            shortMessage.M(duration);
            return shortMessage;
        }

        private Companion() {
        }
    }

    public /* synthetic */ ShortMessage(ViewGroup viewGroup, View view, com.google.android.material.snackbar.a aVar, C1338k c1338k) {
        this(viewGroup, view, aVar);
    }

    private ShortMessage(ViewGroup viewGroup, View view, com.google.android.material.snackbar.a aVar) {
        super(viewGroup, view, aVar);
    }
}
