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
import jp.tokyodisneyresort.portalapp.R$layout;
import jp.tokyodisneyresort.portalapp.R$string;
import jp.tokyodisneyresort.portalapp.ui.common.UserPasswordEditLayout;
import p128j9.t;
import p144kotlin.Metadata;
import p144kotlin.jvm.internal.C4440k;
import p144kotlin.jvm.internal.C4448t;
import p256t7.P3;
import p337za.G;

/* JADX INFO: compiled from: UserPasswordEditLayout.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0006\u0018\u00002\u00020\u00012\u00020\u0002B'\b\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nR\u0014\u0010\u000e\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\rR.\u0010\u0018\u001a\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u00110\u000f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R$\u0010\u001f\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u00198B@BX\u0082\u000e¢\u0006\f\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001eR$\u0010%\u001a\u00020 2\u0006\u0010\u001a\u001a\u00020 8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b!\u0010\"\"\u0004\b#\u0010$¨\u0006&"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/common/UserPasswordEditLayout;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "Lj9/t;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyle", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "Lt7/P3;", "y", "Lt7/P3;", "binding", "Lkotlin/Function1;", "Landroid/widget/EditText;", "Lza/G;", "z", "LKa/l;", "getEditTextStateChanged", "()LKa/l;", "setEditTextStateChanged", "(LKa/l;)V", "editTextStateChanged", "", "value", "N", "()Z", "setVisiblePassword", "(Z)V", "isVisiblePassword", "", "getText", "()Ljava/lang/String;", "setText", "(Ljava/lang/String;)V", "text", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class UserPasswordEditLayout extends ConstraintLayout implements t {

    /* JADX INFO: renamed from: y, reason: collision with root package name and from kotlin metadata */
    private final P3 binding;

    /* JADX INFO: renamed from: z, reason: collision with root package name and from kotlin metadata */
    private l<? super EditText, G> editTextStateChanged;

    /* JADX INFO: compiled from: LambdaListeners.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class a implements View.OnClickListener {
        public a() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            UserPasswordEditLayout userPasswordEditLayout = UserPasswordEditLayout.this;
            userPasswordEditLayout.setVisiblePassword(!userPasswordEditLayout.N());
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public UserPasswordEditLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        C4448t.f(context, "context");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G J(UserPasswordEditLayout userPasswordEditLayout, EditText editText) {
        C4448t.f(editText, "editText");
        ConstraintLayout container = userPasswordEditLayout.binding.f52636w;
        C4448t.e(container, "container");
        userPasswordEditLayout.O(container, editText);
        TextView userPasswordLabel = userPasswordEditLayout.binding.f52639z;
        C4448t.e(userPasswordLabel, "userPasswordLabel");
        userPasswordEditLayout.P(userPasswordLabel, editText);
        TextView passwordVisibilityText = userPasswordEditLayout.binding.f52638y;
        C4448t.e(passwordVisibilityText, "passwordVisibilityText");
        userPasswordEditLayout.P(passwordVisibilityText, editText);
        userPasswordEditLayout.editTextStateChanged.invoke(editText);
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G M(EditText it) {
        C4448t.f(it, "it");
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean N() {
        return (this.binding.f52637x.getInputType() & 4095) == 145;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setVisiblePassword(boolean z10) {
        this.binding.f52637x.setInputType((z10 ? 144 : 128) | 1);
        this.binding.f52638y.setText(z10 ? R$string.label_password_invisible : R$string.label_password_visible);
        this.binding.f52637x.setSelection(getText().length());
    }

    public void O(View view, EditText editText) {
        t.a.o(this, view, editText);
    }

    public void P(TextView textView, EditText editText) {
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
        return this.binding.f52637x.getText().toString();
    }

    public final void setEditTextStateChanged(l<? super EditText, G> lVar) {
        C4448t.f(lVar, "<set-?>");
        this.editTextStateChanged = lVar;
    }

    public final void setText(String value) {
        C4448t.f(value, "value");
        this.binding.f52637x.setText(value);
    }

    public /* synthetic */ UserPasswordEditLayout(Context context, AttributeSet attributeSet, int i10, int i11, C4440k c4440k) {
        this(context, (i11 & 2) != 0 ? null : attributeSet, (i11 & 4) != 0 ? 0 : i10);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UserPasswordEditLayout(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        C4448t.f(context, "context");
        this.editTextStateChanged = new l() { // from class: K8.s0
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return UserPasswordEditLayout.M((EditText) obj);
            }
        };
        P3 p10 = (P3) f.e(LayoutInflater.from(context), R$layout.custom_user_password_edit_layout, this, true);
        this.binding = p10;
        EditText editText = p10.f52637x;
        C4448t.e(editText, "editText");
        t.a.h(this, editText, attributeSet, new l() { // from class: K8.t0
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return UserPasswordEditLayout.J(this.f5033a, (EditText) obj);
            }
        }, null, null, null, 28, null);
        TextView passwordVisibilityText = p10.f52638y;
        C4448t.e(passwordVisibilityText, "passwordVisibilityText");
        passwordVisibilityText.setOnClickListener(new a());
    }
}
