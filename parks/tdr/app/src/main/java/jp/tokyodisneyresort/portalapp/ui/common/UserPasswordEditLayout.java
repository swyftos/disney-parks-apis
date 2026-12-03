package jp.tokyodisneyresort.portalapp.ui.common;

import Ka.l;
import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.EditText;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.f;
import jp.tokyodisneyresort.portalapp.R;
import jp.tokyodisneyresort.portalapp.ui.common.UserPasswordEditLayout;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p029k9.t;
import p032kotlin.Metadata;
import p032kotlin.jvm.internal.C1338k;
import p032kotlin.jvm.internal.C1346t;
import p079za.G;
import x7.R3;

/* JADX INFO: compiled from: UserPasswordEditLayout.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0006\u0018\u00002\u00020\u00012\u00020\u0002B'\b\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nR\u0014\u0010\u000e\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\rR.\u0010\u0018\u001a\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u00110\u000f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R$\u0010\u001f\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u00198B@BX\u0082\u000e¢\u0006\f\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001eR$\u0010%\u001a\u00020 2\u0006\u0010\u001a\u001a\u00020 8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b!\u0010\"\"\u0004\b#\u0010$¨\u0006&"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/common/UserPasswordEditLayout;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "Lk9/t;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyle", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "Lx7/R3;", "y", "Lx7/R3;", "binding", "Lkotlin/Function1;", "Landroid/widget/EditText;", "Lza/G;", "z", "LKa/l;", "getEditTextStateChanged", "()LKa/l;", "setEditTextStateChanged", "(LKa/l;)V", "editTextStateChanged", "", "value", "M", "()Z", "setVisiblePassword", "(Z)V", "isVisiblePassword", "", "getText", "()Ljava/lang/String;", "setText", "(Ljava/lang/String;)V", "text", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public final class UserPasswordEditLayout extends ConstraintLayout implements t {

    /* JADX INFO: renamed from: y, reason: from kotlin metadata */
    private final R3 binding;

    /* JADX INFO: renamed from: z, reason: from kotlin metadata */
    private l<? super EditText, G> editTextStateChanged;

    /* JADX INFO: compiled from: LambdaListeners.kt */
    @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class a implements View.OnClickListener {
        public a() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            UserPasswordEditLayout userPasswordEditLayout = UserPasswordEditLayout.this;
            userPasswordEditLayout.setVisiblePassword(!userPasswordEditLayout.M());
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public UserPasswordEditLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        C1346t.f(context, "context");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G I(UserPasswordEditLayout userPasswordEditLayout, EditText editText) {
        C1346t.f(editText, "editText");
        ConstraintLayout container = userPasswordEditLayout.binding.w;
        C1346t.e(container, "container");
        userPasswordEditLayout.N(container, editText);
        TextView userPasswordLabel = userPasswordEditLayout.binding.z;
        C1346t.e(userPasswordLabel, "userPasswordLabel");
        userPasswordEditLayout.O(userPasswordLabel, editText);
        TextView passwordVisibilityText = userPasswordEditLayout.binding.y;
        C1346t.e(passwordVisibilityText, "passwordVisibilityText");
        userPasswordEditLayout.O(passwordVisibilityText, editText);
        userPasswordEditLayout.editTextStateChanged.invoke(editText);
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G L(EditText it) {
        C1346t.f(it, "it");
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean M() {
        return (this.binding.x.getInputType() & 4095) == 145;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setVisiblePassword(boolean z) {
        this.binding.x.setInputType((z ? 144 : 128) | 1);
        this.binding.y.setText(z ? R.string.label_password_invisible : R.string.label_password_visible);
        this.binding.x.setSelection(getText().length());
    }

    public void N(View view, EditText editText) {
        t.a.o(this, view, editText);
    }

    public void O(TextView textView, EditText editText) {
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
        return this.binding.x.getText().toString();
    }

    public final void setEditTextStateChanged(l<? super EditText, G> lVar) {
        C1346t.f(lVar, "<set-?>");
        this.editTextStateChanged = lVar;
    }

    public final void setText(String value) {
        C1346t.f(value, "value");
        this.binding.x.setText(value);
    }

    public /* synthetic */ UserPasswordEditLayout(Context context, AttributeSet attributeSet, int i, int i2, C1338k c1338k) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public UserPasswordEditLayout(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        C1346t.f(context, "context");
        this.editTextStateChanged = new l() { // from class: L8.r0
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return UserPasswordEditLayout.L((EditText) obj);
            }
        };
        R3 r3E = f.e(LayoutInflater.from(context), R.layout.custom_user_password_edit_layout, this, true);
        this.binding = r3E;
        EditText editText = r3E.x;
        C1346t.e(editText, "editText");
        t.a.h(this, editText, attributeSet, new l() { // from class: L8.s0
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return UserPasswordEditLayout.I(this.a, (EditText) obj);
            }
        }, null, null, null, 28, null);
        TextView passwordVisibilityText = r3E.y;
        C1346t.e(passwordVisibilityText, "passwordVisibilityText");
        passwordVisibilityText.setOnClickListener(new a());
    }
}
