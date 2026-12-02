package com.disney.id.android.lightbox;

import V3.C0717d;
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
import androidx.fragment.app.DialogInterfaceOnCancelListenerC0843o;
import com.disney.id.android.Y;
import java.util.Arrays;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.jvm.internal.U;

/* JADX INFO: renamed from: com.disney.id.android.lightbox.c, reason: case insensitive filesystem */
/* JADX INFO: compiled from: BrowserPromptDialog.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
@Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0000\u0018\u0000 32\u00020\u0001:\u000245B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0019\u0010\u000b\u001a\u00020\u00062\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0016¢\u0006\u0004\b\u000b\u0010\fJ+\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u000e\u001a\u00020\r2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0016¢\u0006\u0004\b\u0012\u0010\u0013J!\u0010\u0015\u001a\u00020\u00062\u0006\u0010\u0014\u001a\u00020\u00112\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0017\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0017\u0010\u0003J\u0019\u0010\u0019\u001a\u00020\u00182\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0016¢\u0006\u0004\b\u0019\u0010\u001aR\"\u0010\"\u001a\u00020\u001b8\u0000@\u0000X\u0081.¢\u0006\u0012\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!R\"\u0010*\u001a\u00020#8\u0000@\u0000X\u0081.¢\u0006\u0012\n\u0004\b$\u0010%\u001a\u0004\b&\u0010'\"\u0004\b(\u0010)R\u0018\u0010.\u001a\u0004\u0018\u00010+8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b,\u0010-R\u0016\u00102\u001a\u00020/8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b0\u00101¨\u00066"}, d2 = {"Lcom/disney/id/android/lightbox/c;", "Landroidx/fragment/app/o;", "<init>", "()V", "Landroid/content/DialogInterface;", "dialog", "Lza/G;", "onCancel", "(Landroid/content/DialogInterface;)V", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "view", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "onDestroyView", "Landroid/app/Dialog;", "C", "(Landroid/os/Bundle;)Landroid/app/Dialog;", "LY3/a;", "q", "LY3/a;", "S", "()LY3/a;", "setLogger$OneID_release", "(LY3/a;)V", "logger", "Lcom/disney/id/android/Y;", "r", "Lcom/disney/id/android/Y;", "V", "()Lcom/disney/id/android/Y;", "setScalpController$OneID_release", "(Lcom/disney/id/android/Y;)V", "scalpController", "LW3/b;", "s", "LW3/b;", "binding", "Lcom/disney/id/android/lightbox/c$a;", "t", "Lcom/disney/id/android/lightbox/c$a;", "listener", "u", "a", "b", "OneID_release"}, k = 1, mv = {1, p123z0.e.DOUBLE_FIELD_NUMBER, 1}, xi = 48)
public final class C1130c extends DialogInterfaceOnCancelListenerC0843o {

    /* JADX INFO: renamed from: u, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private static final String f16409v = C1130c.class.getSimpleName();

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    @o7.a
    public Y3.a logger;

    /* JADX INFO: renamed from: r, reason: collision with root package name and from kotlin metadata */
    @o7.a
    public Y scalpController;

    /* JADX INFO: renamed from: s, reason: collision with root package name and from kotlin metadata */
    private W3.b binding;

    /* JADX INFO: renamed from: t, reason: collision with root package name and from kotlin metadata */
    private a listener;

    /* JADX INFO: renamed from: com.disney.id.android.lightbox.c$a */
    /* JADX INFO: compiled from: BrowserPromptDialog.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b`\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0005\u001a\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0004¨\u0006\u0006"}, d2 = {"Lcom/disney/id/android/lightbox/c$a;", "", "Lza/G;", "a", "()V", "b", "OneID_release"}, k = 1, mv = {1, p123z0.e.DOUBLE_FIELD_NUMBER, 1}, xi = 48)
    public interface a {
        void a();

        void b();
    }

    /* JADX INFO: renamed from: com.disney.id.android.lightbox.c$b, reason: from kotlin metadata */
    /* JADX INFO: compiled from: BrowserPromptDialog.kt */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nR\"\u0010\r\u001a\n \f*\u0004\u0018\u00010\u000b0\u000b8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0011\u001a\u00020\u000b8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0011\u0010\u000e¨\u0006\u0012"}, d2 = {"Lcom/disney/id/android/lightbox/c$b;", "", "<init>", "()V", "Landroid/net/Uri;", "targetUri", "Lcom/disney/id/android/lightbox/c$a;", "listener", "Lcom/disney/id/android/lightbox/c;", "a", "(Landroid/net/Uri;Lcom/disney/id/android/lightbox/c$a;)Lcom/disney/id/android/lightbox/c;", "", "kotlin.jvm.PlatformType", "TAG", "Ljava/lang/String;", "b", "()Ljava/lang/String;", "URI_KEY", "OneID_release"}, k = 1, mv = {1, p123z0.e.DOUBLE_FIELD_NUMBER, 1}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(kotlin.jvm.internal.k kVar) {
            this();
        }

        public final C1130c a(Uri targetUri, a listener) {
            kotlin.jvm.internal.t.f(targetUri, "targetUri");
            kotlin.jvm.internal.t.f(listener, "listener");
            C1130c c1130c = new C1130c();
            Y3.a aVarS = c1130c.S();
            String strB = b();
            kotlin.jvm.internal.t.e(strB, "TAG");
            Y3.a.C0062a.a(aVarS, strB, "Getting dialog for URI // " + targetUri, null, 4, null);
            Bundle bundle = new Bundle();
            bundle.putParcelable("uri", targetUri);
            c1130c.setArguments(bundle);
            c1130c.listener = listener;
            return c1130c;
        }

        public final String b() {
            return C1130c.f16409v;
        }

        private Companion() {
        }
    }

    public C1130c() {
        C0717d.a().k(this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void X(C1130c c1130c, View view) {
        kotlin.jvm.internal.t.f(c1130c, "this$0");
        a aVar = c1130c.listener;
        if (aVar == null) {
            kotlin.jvm.internal.t.w("listener");
            aVar = null;
        }
        aVar.a();
        c1130c.w();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Y(C1130c c1130c, View view) {
        kotlin.jvm.internal.t.f(c1130c, "this$0");
        a aVar = c1130c.listener;
        if (aVar == null) {
            kotlin.jvm.internal.t.w("listener");
            aVar = null;
        }
        aVar.b();
        c1130c.w();
    }

    @Override // androidx.fragment.app.DialogInterfaceOnCancelListenerC0843o
    public Dialog C(Bundle savedInstanceState) {
        Dialog dialogC = super.C(savedInstanceState);
        kotlin.jvm.internal.t.e(dialogC, "super.onCreateDialog(savedInstanceState)");
        Window window = dialogC.getWindow();
        if (window != null) {
            WindowManager.LayoutParams attributes = window.getAttributes();
            attributes.dimAmount = 0.45f;
            attributes.flags |= 2;
            window.setAttributes(attributes);
        }
        return dialogC;
    }

    public final Y3.a S() {
        Y3.a aVar = this.logger;
        if (aVar != null) {
            return aVar;
        }
        kotlin.jvm.internal.t.w("logger");
        return null;
    }

    public final Y V() {
        Y y4 = this.scalpController;
        if (y4 != null) {
            return y4;
        }
        kotlin.jvm.internal.t.w("scalpController");
        return null;
    }

    @Override // androidx.fragment.app.DialogInterfaceOnCancelListenerC0843o, android.content.DialogInterface.OnCancelListener
    public void onCancel(DialogInterface dialog) {
        kotlin.jvm.internal.t.f(dialog, "dialog");
        a aVar = this.listener;
        if (aVar == null) {
            kotlin.jvm.internal.t.w("listener");
            aVar = null;
        }
        aVar.b();
        w();
    }

    @Override // androidx.fragment.app.DialogInterfaceOnCancelListenerC0843o, androidx.fragment.app.Fragment
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        L(0, R.style.Theme.Material.Light.Dialog);
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        kotlin.jvm.internal.t.f(inflater, "inflater");
        W3.b bVarC = W3.b.c(inflater, container, false);
        this.binding = bVarC;
        LinearLayout linearLayoutB = bVarC != null ? bVarC.b() : null;
        if (linearLayoutB != null) {
            return linearLayoutB;
        }
        throw new NullPointerException("Expression 'binding' must not be null");
    }

    @Override // androidx.fragment.app.DialogInterfaceOnCancelListenerC0843o, androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        this.binding = null;
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        Button button;
        Button button2;
        kotlin.jvm.internal.t.f(view, "view");
        super.onViewCreated(view, savedInstanceState);
        W3.b bVar = this.binding;
        if (bVar != null && (button2 = bVar.f4731d) != null) {
            button2.setOnClickListener(new View.OnClickListener() { // from class: com.disney.id.android.lightbox.a
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    C1130c.X(this.f16406a, view2);
                }
            });
        }
        W3.b bVar2 = this.binding;
        if (bVar2 != null && (button = bVar2.f4730c) != null) {
            button.setOnClickListener(new View.OnClickListener() { // from class: com.disney.id.android.lightbox.b
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    C1130c.Y(this.f16407a, view2);
                }
            });
        }
        Bundle arguments = getArguments();
        Uri uri = arguments != null ? (Uri) arguments.getParcelable("uri") : null;
        if (uri != null) {
            W3.b bVar3 = this.binding;
            TextView textView = bVar3 != null ? bVar3.f4733f : null;
            if (textView != null) {
                U u4 = U.a;
                String str = String.format(Locale.US, "%s://%s", Arrays.copyOf(new Object[]{uri.getScheme(), uri.getHost()}, 2));
                kotlin.jvm.internal.t.e(str, "format(locale, format, *args)");
                textView.setText(str);
            }
        }
        Dialog dialogA = A();
        if (dialogA != null) {
            dialogA.setTitle(V().f("DIALOG_OPEN_IN_WEB_BROWSER"));
        }
        W3.b bVar4 = this.binding;
        Button button3 = bVar4 != null ? bVar4.f4731d : null;
        if (button3 != null) {
            button3.setText(V().f("DIALOG_OK"));
        }
        W3.b bVar5 = this.binding;
        Button button4 = bVar5 != null ? bVar5.f4730c : null;
        if (button4 == null) {
            return;
        }
        button4.setText(V().f("DIALOG_CANCEL"));
    }
}
