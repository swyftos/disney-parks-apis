package jp.tokyodisneyresort.portalapp.ui.common;

import Ka.l;
import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.widget.EditText;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.f;
import jp.tokyodisneyresort.portalapp.R;
import jp.tokyodisneyresort.portalapp.ui.common.UserIdEditLayout;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p029k9.t;
import p032kotlin.Metadata;
import p032kotlin.jvm.internal.C1338k;
import p032kotlin.jvm.internal.C1346t;
import p079za.G;
import x7.P3;

/* JADX INFO: compiled from: UserIdEditLayout.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002B'\b\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\r\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\f\u0010\rR\u0014\u0010\u0011\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010R.\u0010\u001a\u001a\u000e\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u000b0\u00128\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019R$\u0010!\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u001b8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b\u001d\u0010\u001e\"\u0004\b\u001f\u0010 ¨\u0006\""}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/common/UserIdEditLayout;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "Lk9/t;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyle", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "Lza/G;", "K", "()V", "Lx7/P3;", "y", "Lx7/P3;", "binding", "Lkotlin/Function1;", "Landroid/widget/EditText;", "z", "LKa/l;", "getEditTextStateChanged", "()LKa/l;", "setEditTextStateChanged", "(LKa/l;)V", "editTextStateChanged", "", "value", "getText", "()Ljava/lang/String;", "setText", "(Ljava/lang/String;)V", "text", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public final class UserIdEditLayout extends ConstraintLayout implements t {

    /* JADX INFO: renamed from: y, reason: from kotlin metadata */
    private final P3 binding;

    /* JADX INFO: renamed from: z, reason: from kotlin metadata */
    private l<? super EditText, G> editTextStateChanged;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public UserIdEditLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        C1346t.f(context, "context");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G I(UserIdEditLayout userIdEditLayout, EditText editText) {
        C1346t.f(editText, "editText");
        TextView userIdLabel = userIdEditLayout.binding.x;
        C1346t.e(userIdLabel, "userIdLabel");
        userIdEditLayout.L(userIdLabel, editText);
        userIdEditLayout.editTextStateChanged.invoke(editText);
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G J(EditText it) {
        C1346t.f(it, "it");
        return G.a;
    }

    public final void K() {
        this.binding.w.Y();
    }

    public void L(TextView textView, EditText editText) {
        t.a.q(this, textView, editText);
    }

    @Override // p029k9.t
    public void c(EditText editText, AttributeSet attributeSet, l<? super EditText, G> lVar, l<? super Boolean, G> lVar2, l<? super String, G> lVar3, l<? super Integer, G> lVar4) {
        t.a.g(this, editText, attributeSet, lVar, lVar2, lVar3, lVar4);
    }

    @Override // p029k9.t
    public void d(EditText editText, AttributeSet attributeSet) {
        t.a.p(this, editText, attributeSet);
    }

    public final l<EditText, G> getEditTextStateChanged() {
        return this.editTextStateChanged;
    }

    public final String getText() {
        return this.binding.w.getText();
    }

    public final void setEditTextStateChanged(l<? super EditText, G> lVar) {
        C1346t.f(lVar, "<set-?>");
        this.editTextStateChanged = lVar;
    }

    public final void setText(String value) {
        C1346t.f(value, "value");
        this.binding.w.setText(value);
    }

    public /* synthetic */ UserIdEditLayout(Context context, AttributeSet attributeSet, int i, int i2, C1338k c1338k) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public UserIdEditLayout(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        C1346t.f(context, "context");
        this.editTextStateChanged = new l() { // from class: L8.p0
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return UserIdEditLayout.J((EditText) obj);
            }
        };
        P3 p3E = f.e(LayoutInflater.from(context), R.layout.custom_user_id_edit_layout, this, true);
        this.binding = p3E;
        p3E.w.setEditTextStateChanged(new l() { // from class: L8.q0
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return UserIdEditLayout.I(this.a, (EditText) obj);
            }
        });
    }
}
