package com.disney.id.android.lightbox;

import U3.C1869d;
import android.R;
import android.app.Dialog;
import android.content.DialogInterface;
import android.net.Uri;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.fragment.app.DialogInterfaceOnCancelListenerC2316o;
import com.disney.id.android.Y;
import java.util.Arrays;
import java.util.Locale;
import p144kotlin.Metadata;
import p144kotlin.jvm.internal.C4440k;
import p144kotlin.jvm.internal.C4448t;
import p144kotlin.jvm.internal.U;

/* JADX INFO: renamed from: com.disney.id.android.lightbox.c, reason: case insensitive filesystem */
/* JADX INFO: compiled from: BrowserPromptDialog.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
@Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0000\u0018\u0000 32\u00020\u0001:\u000245B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0019\u0010\u000b\u001a\u00020\u00062\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0016¢\u0006\u0004\b\u000b\u0010\fJ+\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u000e\u001a\u00020\r2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0016¢\u0006\u0004\b\u0012\u0010\u0013J!\u0010\u0015\u001a\u00020\u00062\u0006\u0010\u0014\u001a\u00020\u00112\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0017\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0017\u0010\u0003J\u0019\u0010\u0019\u001a\u00020\u00182\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0016¢\u0006\u0004\b\u0019\u0010\u001aR\"\u0010\"\u001a\u00020\u001b8\u0000@\u0000X\u0081.¢\u0006\u0012\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!R\"\u0010*\u001a\u00020#8\u0000@\u0000X\u0081.¢\u0006\u0012\n\u0004\b$\u0010%\u001a\u0004\b&\u0010'\"\u0004\b(\u0010)R\u0018\u0010.\u001a\u0004\u0018\u00010+8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b,\u0010-R\u0016\u00102\u001a\u00020/8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b0\u00101¨\u00066"}, d2 = {"Lcom/disney/id/android/lightbox/c;", "Landroidx/fragment/app/o;", "<init>", "()V", "Landroid/content/DialogInterface;", "dialog", "Lza/G;", "onCancel", "(Landroid/content/DialogInterface;)V", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "view", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "onDestroyView", "Landroid/app/Dialog;", "C", "(Landroid/os/Bundle;)Landroid/app/Dialog;", "LX3/a;", "q", "LX3/a;", "R", "()LX3/a;", "setLogger$OneID_release", "(LX3/a;)V", "logger", "Lcom/disney/id/android/Y;", "r", "Lcom/disney/id/android/Y;", "T", "()Lcom/disney/id/android/Y;", "setScalpController$OneID_release", "(Lcom/disney/id/android/Y;)V", "scalpController", "LV3/b;", "s", "LV3/b;", "binding", "Lcom/disney/id/android/lightbox/c$a;", "t", "Lcom/disney/id/android/lightbox/c$a;", "listener", "u", "a", "b", "OneID_release"}, k = 1, mv = {1, p314y0.e.DOUBLE_FIELD_NUMBER, 1}, xi = 48)
public final class C2546c extends DialogInterfaceOnCancelListenerC2316o {

    /* JADX INFO: renamed from: u, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private static final String f25887v = C2546c.class.getSimpleName();

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    @p139k7.a
    public X3.a logger;

    /* JADX INFO: renamed from: r, reason: collision with root package name and from kotlin metadata */
    @p139k7.a
    public Y scalpController;

    /* JADX INFO: renamed from: s, reason: collision with root package name and from kotlin metadata */
    private V3.b binding;

    /* JADX INFO: renamed from: t, reason: collision with root package name and from kotlin metadata */
    private a listener;

    /* JADX INFO: renamed from: com.disney.id.android.lightbox.c$a */
    /* JADX INFO: compiled from: BrowserPromptDialog.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b`\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0005\u001a\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0004¨\u0006\u0006"}, d2 = {"Lcom/disney/id/android/lightbox/c$a;", "", "Lza/G;", "a", "()V", "b", "OneID_release"}, k = 1, mv = {1, p314y0.e.DOUBLE_FIELD_NUMBER, 1}, xi = 48)
    public interface a {
        void a();

        void b();
    }

    /* JADX INFO: renamed from: com.disney.id.android.lightbox.c$b, reason: from kotlin metadata */
    /* JADX INFO: compiled from: BrowserPromptDialog.kt */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nR\"\u0010\r\u001a\n \f*\u0004\u0018\u00010\u000b0\u000b8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0011\u001a\u00020\u000b8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0011\u0010\u000e¨\u0006\u0012"}, d2 = {"Lcom/disney/id/android/lightbox/c$b;", "", "<init>", "()V", "Landroid/net/Uri;", "targetUri", "Lcom/disney/id/android/lightbox/c$a;", "listener", "Lcom/disney/id/android/lightbox/c;", "a", "(Landroid/net/Uri;Lcom/disney/id/android/lightbox/c$a;)Lcom/disney/id/android/lightbox/c;", "", "kotlin.jvm.PlatformType", "TAG", "Ljava/lang/String;", "b", "()Ljava/lang/String;", "URI_KEY", "OneID_release"}, k = 1, mv = {1, p314y0.e.DOUBLE_FIELD_NUMBER, 1}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(C4440k c4440k) {
            this();
        }

        public final C2546c a(Uri targetUri, a listener) {
            C4448t.f(targetUri, "targetUri");
            C4448t.f(listener, "listener");
            C2546c c2546c = new C2546c();
            X3.a aVarR = c2546c.R();
            String TAG = b();
            C4448t.e(TAG, "TAG");
            X3.a.C0149a.a(aVarR, TAG, "Getting dialog for URI // " + targetUri, null, 4, null);
            Bundle bundle = new Bundle();
            bundle.putParcelable("uri", targetUri);
            c2546c.setArguments(bundle);
            c2546c.listener = listener;
            return c2546c;
        }

        public final String b() {
            return C2546c.f25887v;
        }

        private Companion() {
        }
    }

    public C2546c() {
        C1869d.a().g(this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void V(C2546c this$0, View view) {
        C4448t.f(this$0, "this$0");
        a aVar = this$0.listener;
        if (aVar == null) {
            C4448t.w("listener");
            aVar = null;
        }
        aVar.a();
        this$0.w();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void W(C2546c this$0, View view) {
        C4448t.f(this$0, "this$0");
        a aVar = this$0.listener;
        if (aVar == null) {
            C4448t.w("listener");
            aVar = null;
        }
        aVar.b();
        this$0.w();
    }

    @Override // androidx.fragment.app.DialogInterfaceOnCancelListenerC2316o
    public Dialog C(Bundle savedInstanceState) {
        Dialog dialogC = super.C(savedInstanceState);
        C4448t.e(dialogC, "super.onCreateDialog(savedInstanceState)");
        Window window = dialogC.getWindow();
        if (window != null) {
            WindowManager.LayoutParams attributes = window.getAttributes();
            attributes.dimAmount = 0.45f;
            attributes.flags |= 2;
            window.setAttributes(attributes);
        }
        return dialogC;
    }

    public final X3.a R() {
        X3.a aVar = this.logger;
        if (aVar != null) {
            return aVar;
        }
        C4448t.w("logger");
        return null;
    }

    public final Y T() {
        Y y10 = this.scalpController;
        if (y10 != null) {
            return y10;
        }
        C4448t.w("scalpController");
        return null;
    }

    @Override // androidx.fragment.app.DialogInterfaceOnCancelListenerC2316o, android.content.DialogInterface.OnCancelListener
    public void onCancel(DialogInterface dialog) {
        C4448t.f(dialog, "dialog");
        a aVar = this.listener;
        if (aVar == null) {
            C4448t.w("listener");
            aVar = null;
        }
        aVar.b();
        w();
    }

    @Override // androidx.fragment.app.DialogInterfaceOnCancelListenerC2316o, androidx.fragment.app.Fragment
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        J(0, R.style.Theme.Material.Light.Dialog);
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        C4448t.f(inflater, "inflater");
        V3.b bVarC = V3.b.c(inflater, container, false);
        this.binding = bVarC;
        LinearLayout linearLayoutB = bVarC != null ? bVarC.b() : null;
        if (linearLayoutB != null) {
            return linearLayoutB;
        }
        throw new NullPointerException("Expression 'binding' must not be null");
    }

    @Override // androidx.fragment.app.DialogInterfaceOnCancelListenerC2316o, androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        this.binding = null;
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        Button button;
        Button button2;
        C4448t.f(view, "view");
        super.onViewCreated(view, savedInstanceState);
        V3.b bVar = this.binding;
        if (bVar != null && (button2 = bVar.f11924d) != null) {
            button2.setOnClickListener(new View.OnClickListener() { // from class: com.disney.id.android.lightbox.a
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    C2546c.V(this.f25884a, view2);
                }
            });
        }
        V3.b bVar2 = this.binding;
        if (bVar2 != null && (button = bVar2.f11923c) != null) {
            button.setOnClickListener(new View.OnClickListener() { // from class: com.disney.id.android.lightbox.b
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    C2546c.W(this.f25885a, view2);
                }
            });
        }
        Bundle arguments = getArguments();
        Uri uri = arguments != null ? (Uri) arguments.getParcelable("uri") : null;
        if (uri != null) {
            V3.b bVar3 = this.binding;
            TextView textView = bVar3 != null ? bVar3.f11926f : null;
            if (textView != null) {
                U u10 = U.f47262a;
                String str = String.format(Locale.US, "%s://%s", Arrays.copyOf(new Object[]{uri.getScheme(), uri.getHost()}, 2));
                C4448t.e(str, "format(locale, format, *args)");
                textView.setText(str);
            }
        }
        Dialog dialogZ = z();
        if (dialogZ != null) {
            dialogZ.setTitle(T().f("DIALOG_OPEN_IN_WEB_BROWSER"));
        }
        V3.b bVar4 = this.binding;
        Button button3 = bVar4 != null ? bVar4.f11924d : null;
        if (button3 != null) {
            button3.setText(T().f("DIALOG_OK"));
        }
        V3.b bVar5 = this.binding;
        Button button4 = bVar5 != null ? bVar5.f11923c : null;
        if (button4 == null) {
            return;
        }
        button4.setText(T().f("DIALOG_CANCEL"));
    }
}
