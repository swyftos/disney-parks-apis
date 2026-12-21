package jp.tokyodisneyresort.portalapp.ui.common;

import Ka.l;
import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.widget.EditText;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.f;
import jp.tokyodisneyresort.portalapp.R$layout;
import jp.tokyodisneyresort.portalapp.ui.common.UserIdEditLayout;
import p128j9.t;
import p144kotlin.Metadata;
import p144kotlin.jvm.internal.C4440k;
import p144kotlin.jvm.internal.C4448t;
import p256t7.N3;
import p337za.G;

/* JADX INFO: compiled from: UserIdEditLayout.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002B'\b\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\r\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\f\u0010\rR\u0014\u0010\u0011\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010R.\u0010\u001a\u001a\u000e\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u000b0\u00128\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019R$\u0010!\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u001b8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b\u001d\u0010\u001e\"\u0004\b\u001f\u0010 ¨\u0006\""}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/common/UserIdEditLayout;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "Lj9/t;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyle", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "Lza/G;", "L", "()V", "Lt7/N3;", "y", "Lt7/N3;", "binding", "Lkotlin/Function1;", "Landroid/widget/EditText;", "z", "LKa/l;", "getEditTextStateChanged", "()LKa/l;", "setEditTextStateChanged", "(LKa/l;)V", "editTextStateChanged", "", "value", "getText", "()Ljava/lang/String;", "setText", "(Ljava/lang/String;)V", "text", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class UserIdEditLayout extends ConstraintLayout implements t {

    /* JADX INFO: renamed from: y, reason: collision with root package name and from kotlin metadata */
    private final N3 binding;

    /* JADX INFO: renamed from: z, reason: collision with root package name and from kotlin metadata */
    private l<? super EditText, G> editTextStateChanged;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public UserIdEditLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        C4448t.f(context, "context");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G J(UserIdEditLayout userIdEditLayout, EditText editText) {
        C4448t.f(editText, "editText");
        TextView userIdLabel = userIdEditLayout.binding.f52500x;
        C4448t.e(userIdLabel, "userIdLabel");
        userIdEditLayout.M(userIdLabel, editText);
        userIdEditLayout.editTextStateChanged.invoke(editText);
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G K(EditText it) {
        C4448t.f(it, "it");
        return G.f62060a;
    }

    public final void L() {
        this.binding.f52499w.a0();
    }

    public void M(TextView textView, EditText editText) {
        t.a.q(this, textView, editText);
    }

    @Override // p128j9.t
    public void c(EditText editText, AttributeSet attributeSet, l<? super EditText, G> lVar, l<? super Boolean, G> lVar2, l<? super String, G> lVar3, l<? super Integer, G> lVar4) {
        t.a.g(this, editText, attributeSet, lVar, lVar2, lVar3, lVar4);
    }

    @Override // p128j9.t
    public void d(EditText editText, AttributeSet attributeSet) {
        t.a.p(this, editText, attributeSet);
    }

    public final l<EditText, G> getEditTextStateChanged() {
        return this.editTextStateChanged;
    }

    public final String getText() {
        return this.binding.f52499w.getText();
    }

    public final void setEditTextStateChanged(l<? super EditText, G> lVar) {
        C4448t.f(lVar, "<set-?>");
        this.editTextStateChanged = lVar;
    }

    public final void setText(String value) {
        C4448t.f(value, "value");
        this.binding.f52499w.setText(value);
    }

    public /* synthetic */ UserIdEditLayout(Context context, AttributeSet attributeSet, int i10, int i11, C4440k c4440k) {
        this(context, (i11 & 2) != 0 ? null : attributeSet, (i11 & 4) != 0 ? 0 : i10);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UserIdEditLayout(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        C4448t.f(context, "context");
        this.editTextStateChanged = new l() { // from class: K8.q0
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return UserIdEditLayout.K((EditText) obj);
            }
        };
        N3 n10 = (N3) f.e(LayoutInflater.from(context), R$layout.custom_user_id_edit_layout, this, true);
        this.binding = n10;
        n10.f52499w.setEditTextStateChanged(new l() { // from class: K8.r0
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return UserIdEditLayout.J(this.f5032a, (EditText) obj);
            }
        });
    }
}
