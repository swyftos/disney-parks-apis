package K8;

import android.app.Dialog;
import android.content.DialogInterface;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.ImageButton;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.fragment.app.DialogInterfaceOnCancelListenerC2316o;
import androidx.fragment.app.FragmentManager;
import com.github.mmin18.widget.RealtimeBlurView;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import jp.tokyodisneyresort.portalapp.R$layout;
import p144kotlin.Metadata;
import p144kotlin.collections.C4416j;
import p144kotlin.collections.C4423q;
import p144kotlin.jvm.internal.C4440k;
import p144kotlin.jvm.internal.C4448t;
import p256t7.X3;
import p256t7.Z3;
import p311xa.f1;

/* JADX INFO: compiled from: OlcRealTimeBlurDialogFragment.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
@Metadata(d1 = {"\u0000t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0010\u0018\u0000 =2\u00020\u0001:\u0003>?@B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0006J?\u0010\u0013\u001a\u00020\u00122\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J%\u0010\u0019\u001a\u000e\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\u00180\u00162\b\u0010\u0015\u001a\u0004\u0018\u00010\u0010H\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u0019\u0010\u001d\u001a\u00020\u001c2\b\u0010\u001b\u001a\u0004\u0018\u00010\u0010H\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ\u0017\u0010!\u001a\u00020\u00122\u0006\u0010 \u001a\u00020\u001fH\u0016¢\u0006\u0004\b!\u0010\"J\u000f\u0010#\u001a\u00020\u0012H\u0016¢\u0006\u0004\b#\u0010\u0003J\u001d\u0010'\u001a\u00020\u00122\u0006\u0010%\u001a\u00020$2\u0006\u0010&\u001a\u00020\u0017¢\u0006\u0004\b'\u0010(R.\u00100\u001a\u000e\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\u00120)8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b*\u0010+\u001a\u0004\b,\u0010-\"\u0004\b.\u0010/R(\u00108\u001a\b\u0012\u0004\u0012\u00020\u0012018\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b2\u00103\u001a\u0004\b4\u00105\"\u0004\b6\u00107R(\u0010<\u001a\b\u0012\u0004\u0012\u00020\u0012018\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b9\u00103\u001a\u0004\b:\u00105\"\u0004\b;\u00107¨\u0006A"}, d2 = {"LK8/Z;", "Landroidx/fragment/app/o;", "<init>", "()V", "Landroid/view/View;", "W", "()Landroid/view/View;", "Lcom/github/mmin18/widget/RealtimeBlurView;", "container", "Landroid/widget/ImageButton;", "closeButton", "Landroid/widget/TextView;", "titleText", "descriptionText", "Landroid/widget/LinearLayout;", "buttonsLayout", "Landroid/os/Bundle;", "arguments", "Lza/G;", "T", "(Lcom/github/mmin18/widget/RealtimeBlurView;Landroid/widget/ImageButton;Landroid/widget/TextView;Landroid/widget/TextView;Landroid/widget/LinearLayout;Landroid/os/Bundle;)V", "bundle", "", "", "LK8/Z$b;", "e0", "(Landroid/os/Bundle;)Ljava/util/Map;", "savedInstanceState", "Landroid/app/Dialog;", "C", "(Landroid/os/Bundle;)Landroid/app/Dialog;", "Landroid/content/DialogInterface;", "dialog", "onCancel", "(Landroid/content/DialogInterface;)V", "onDetach", "Landroidx/fragment/app/FragmentManager;", "fragmentManager", "tag", "h0", "(Landroidx/fragment/app/FragmentManager;Ljava/lang/String;)V", "Lkotlin/Function1;", "q", "LKa/l;", "Z", "()LKa/l;", "p", "(LKa/l;)V", "onClickListener", "Lkotlin/Function0;", "r", "LKa/a;", "Y", "()LKa/a;", "f0", "(LKa/a;)V", "onCancelListener", "s", "getOnCloseListener", "g0", "onCloseListener", "t", "b", "a", "c", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class Z extends DialogInterfaceOnCancelListenerC2316o {

    /* JADX INFO: renamed from: t, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private static p128j9.u f4933u;

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    private Ka.l<? super String, p337za.G> onClickListener = new Ka.l() { // from class: K8.V
        @Override // Ka.l
        public final Object invoke(Object obj) {
            return Z.c0((String) obj);
        }
    };

    /* JADX INFO: renamed from: r, reason: collision with root package name and from kotlin metadata */
    private Ka.a<p337za.G> onCancelListener = new Ka.a() { // from class: K8.W
        @Override // Ka.a
        public final Object invoke() {
            return Z.b0();
        }
    };

    /* JADX INFO: renamed from: s, reason: collision with root package name and from kotlin metadata */
    private Ka.a<p337za.G> onCloseListener = new Ka.a() { // from class: K8.X
        @Override // Ka.a
        public final Object invoke() {
            return Z.d0();
        }
    };

    /* JADX INFO: compiled from: OlcRealTimeBlurDialogFragment.kt */
    @Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\f\n\u0002\u0010%\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\r\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\f\u0010\rR\"\u0010\u0013\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\t\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R\"\u0010\u0016\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\f\u0010\u000e\u001a\u0004\b\u0014\u0010\u0010\"\u0004\b\u0015\u0010\u0012R\"\u0010\u001e\u001a\u00020\u00178\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001dR\"\u0010\"\u001a\u00020\u001f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#\"\u0004\b\u0018\u0010$R\"\u0010&\u001a\u00020\u001f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b%\u0010!\u001a\u0004\b&\u0010#\"\u0004\b \u0010$R\"\u0010'\u001a\u00020\u001f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0015\u0010!\u001a\u0004\b'\u0010#\"\u0004\b(\u0010$R\"\u0010)\u001a\u00020\u001f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001c\u0010!\u001a\u0004\b)\u0010#\"\u0004\b*\u0010$R\"\u0010+\u001a\u00020\u001f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b(\u0010!\u001a\u0004\b+\u0010#\"\u0004\b%\u0010$R\"\u0010.\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00060,8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0011\u0010-¨\u0006/"}, d2 = {"LK8/Z$a;", "", "<init>", "()V", "", "label", "LK8/Z$b;", "buttonType", "Lza/G;", "a", "(Ljava/lang/String;LK8/Z$b;)V", "LK8/Z;", "b", "()LK8/Z;", "Ljava/lang/String;", "getTitle", "()Ljava/lang/String;", "i", "(Ljava/lang/String;)V", "title", "getDescription", "f", "description", "", "c", "I", "getDescriptionGravity", "()I", "g", "(I)V", "descriptionGravity", "", "d", "Z", "isCancelable", "()Z", "(Z)V", "e", "isCancelableBackground", "isScrollableDescription", "h", "isTouchOutSide", "j", "isClickableBackKey", "", "Ljava/util/Map;", "buttons", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class a {

        /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
        private boolean isScrollableDescription;

        /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
        private boolean isTouchOutSide;

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
        private String title = "";

        /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
        private String description = "";

        /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
        private int descriptionGravity = 1;

        /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
        private boolean isCancelable = true;

        /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
        private boolean isCancelableBackground = true;

        /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
        private boolean isClickableBackKey = true;

        /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
        private Map<String, b> buttons = new LinkedHashMap();

        public final void a(String label, b buttonType) {
            C4448t.f(label, "label");
            C4448t.f(buttonType, "buttonType");
            this.buttons.put(label, buttonType);
        }

        public final Z b() {
            return Z.INSTANCE.c(this.title, this.description, this.isCancelable, p144kotlin.collections.M.s(this.buttons), this.isCancelableBackground, this.isScrollableDescription, this.descriptionGravity, this.isTouchOutSide, this.isClickableBackKey);
        }

        public final void c(boolean z10) {
            this.isCancelable = z10;
        }

        public final void d(boolean z10) {
            this.isCancelableBackground = z10;
        }

        public final void e(boolean z10) {
            this.isClickableBackKey = z10;
        }

        public final void f(String str) {
            C4448t.f(str, "<set-?>");
            this.description = str;
        }

        public final void g(int i10) {
            this.descriptionGravity = i10;
        }

        public final void h(boolean z10) {
            this.isScrollableDescription = z10;
        }

        public final void i(String str) {
            C4448t.f(str, "<set-?>");
            this.title = str;
        }

        public final void j(boolean z10) {
            this.isTouchOutSide = z10;
        }
    }

    /* JADX INFO: compiled from: OlcRealTimeBlurDialogFragment.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\b\n\u0002\b\n\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0013\b\u0002\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tj\u0002\b\bj\u0002\b\nj\u0002\b\u000b¨\u0006\f"}, d2 = {"LK8/Z$b;", "", "", "resId", "<init>", "(Ljava/lang/String;II)V", "a", "I", "b", "()I", "c", "d", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public enum b {
        PRIMARY(R$layout.view_button_primary),
        SECONDARY(R$layout.view_button_secondary),
        TERTIARY(R$layout.view_button_tertiary);


        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private static final /* synthetic */ Ea.a f4950f = Ea.b.a(a());

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
        private final int resId;

        b(int i10) {
            this.resId = i10;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final int getResId() {
            return this.resId;
        }
    }

    /* JADX INFO: renamed from: K8.Z$c, reason: from kotlin metadata */
    /* JADX INFO: compiled from: OlcRealTimeBlurDialogFragment.kt */
    @Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0014\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003Jo\u0010\u0013\u001a\u00020\u00122\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u00042\b\b\u0002\u0010\b\u001a\u00020\u00072\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\n0\t2\b\b\u0002\u0010\f\u001a\u00020\u00072\b\b\u0002\u0010\r\u001a\u00020\u00072\u0006\u0010\u000f\u001a\u00020\u000e2\b\b\u0002\u0010\u0010\u001a\u00020\u00072\b\b\u0002\u0010\u0011\u001a\u00020\u0007¢\u0006\u0004\b\u0013\u0010\u0014J!\u0010\u0019\u001a\u00020\u00122\u0012\u0010\u0018\u001a\u000e\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\u00170\u0015¢\u0006\u0004\b\u0019\u0010\u001aJ\u0015\u0010\u001c\u001a\u00020\u00122\u0006\u0010\u001b\u001a\u00020\u0004¢\u0006\u0004\b\u001c\u0010\u001dJ\u0015\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u001f\u001a\u00020\u001e¢\u0006\u0004\b\u0018\u0010 R$\u0010!\u001a\u0004\u0018\u00010\u001e8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010$\"\u0004\b%\u0010 R\u0014\u0010&\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b&\u0010'R\u0014\u0010(\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b(\u0010'R\u0014\u0010)\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b)\u0010'R\u0014\u0010*\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b*\u0010'R\u0014\u0010+\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b+\u0010'R\u0014\u0010,\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b,\u0010'R\u0014\u0010-\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b-\u0010'R\u0014\u0010.\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b.\u0010'R\u0014\u0010/\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b/\u0010'R\u0014\u00100\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b0\u0010'R\u0014\u00101\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b1\u0010'¨\u00062"}, d2 = {"LK8/Z$c;", "", "<init>", "()V", "", "title", "description", "", "isCancelable", "", "LK8/Z$b;", "buttons", "isCancelableBackground", "isScrollableDescription", "", "descriptionGracity", "isTouchOutSide", "isClickableBackKey", "LK8/Z;", "c", "(Ljava/lang/String;Ljava/lang/String;ZLjava/util/Map;ZZIZZ)LK8/Z;", "Lkotlin/Function1;", "LK8/Z$a;", "Lza/G;", "f", "b", "(LKa/l;)LK8/Z;", "message", "d", "(Ljava/lang/String;)LK8/Z;", "Lj9/u;", "listener", "(Lj9/u;)V", "onTouchListener", "Lj9/u;", "getOnTouchListener", "()Lj9/u;", "g", "TAG", "Ljava/lang/String;", "KEY_TITLE", "KEY_DESCRIPTION", "KEY_BUTTON_LABELS", "KEY_BUTTON_TYPES", "KEY_CANCELABLE_FLAG", "KEY_CANCELABLE_BACKGROUND_FLAG", "KEY_DESCRIPTION_GRAVITY", "KEY_SCROLLABLE_DESCRIPTION_FLAG", "KEY_OUTSIDE_CLICK_FLAG", "KEY_BACK_KEY_CLICK_FLAG", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(C4440k c4440k) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final p337za.G e(String str, a build) {
            C4448t.f(build, "$this$build");
            build.f(str);
            build.c(true);
            return p337za.G.f62060a;
        }

        public final Z b(Ka.l<? super a, p337za.G> f10) {
            C4448t.f(f10, "f");
            a aVar = new a();
            f10.invoke(aVar);
            return aVar.b();
        }

        public final Z c(String title, String description, boolean isCancelable, Map<String, ? extends b> buttons, boolean isCancelableBackground, boolean isScrollableDescription, int descriptionGracity, boolean isTouchOutSide, boolean isClickableBackKey) {
            C4448t.f(title, "title");
            C4448t.f(description, "description");
            C4448t.f(buttons, "buttons");
            Bundle bundle = new Bundle();
            bundle.putString("key_title", title);
            bundle.putString("key_description", description);
            bundle.putStringArray("key_button_labels", (String[]) buttons.keySet().toArray(new String[0]));
            Collection<? extends b> collectionValues = buttons.values();
            ArrayList arrayList = new ArrayList(C4423q.v(collectionValues, 10));
            Iterator<T> it = collectionValues.iterator();
            while (it.hasNext()) {
                arrayList.add(((b) it.next()).name());
            }
            bundle.putStringArray("key_button_types", (String[]) arrayList.toArray(new String[0]));
            bundle.putBoolean("key_cancelable_flag", isCancelable);
            bundle.putBoolean("key_cancelable_background_flag", isCancelableBackground);
            bundle.putBoolean("key_scrollable_description_flag", isScrollableDescription);
            bundle.putInt("key_description_gravity", descriptionGracity);
            bundle.putBoolean("key_outside_click_flag", isTouchOutSide);
            bundle.putBoolean("key_back_key_click_flag", isClickableBackKey);
            Z z10 = new Z();
            z10.setArguments(bundle);
            return z10;
        }

        public final Z d(final String message) {
            C4448t.f(message, "message");
            return b(new Ka.l() { // from class: K8.a0
                @Override // Ka.l
                public final Object invoke(Object obj) {
                    return Z.Companion.e(message, (Z.a) obj);
                }
            });
        }

        public final void f(p128j9.u listener) {
            C4448t.f(listener, "listener");
            g(listener);
        }

        public final void g(p128j9.u uVar) {
            Z.f4933u = uVar;
        }

        private Companion() {
        }
    }

    /* JADX INFO: compiled from: LambdaListeners.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class d implements View.OnClickListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ boolean f4952a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Z f4953b;

        public d(boolean z10, Z z11) {
            this.f4952a = z10;
            this.f4953b = z11;
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            if (this.f4952a) {
                this.f4953b.w();
            }
        }
    }

    /* JADX INFO: compiled from: LambdaListeners.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class e implements View.OnClickListener {
        public e() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            Z.this.Y().invoke();
            Z.this.w();
        }
    }

    /* JADX INFO: compiled from: LambdaListeners.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class f implements View.OnClickListener {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ String f4956b;

        public f(String str) {
            this.f4956b = str;
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            Z.this.Z().invoke(this.f4956b);
            Z.this.w();
        }
    }

    private final void T(RealtimeBlurView container, ImageButton closeButton, TextView titleText, TextView descriptionText, LinearLayout buttonsLayout, Bundle arguments) {
        container.setOnClickListener(new d(arguments.getBoolean("key_cancelable_background_flag"), this));
        if (arguments.getBoolean("key_outside_click_flag")) {
            container.setOnClickListener(new View.OnClickListener() { // from class: K8.Y
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    Z.V(this.f4931a, view);
                }
            });
        }
        if (arguments.getBoolean("key_cancelable_flag")) {
            closeButton.setOnClickListener(new e());
        } else {
            closeButton.setVisibility(8);
        }
        if (!arguments.getBoolean("key_back_key_click_flag")) {
            closeButton.setVisibility(8);
            H(false);
        }
        f1.j(titleText, arguments.getString("key_title"));
        f1.j(descriptionText, arguments.getString("key_description"));
        descriptionText.setGravity(arguments.getInt("key_description_gravity"));
        for (Map.Entry<String, b> entry : e0(arguments).entrySet()) {
            String key = entry.getKey();
            View viewInflate = getLayoutInflater().inflate(entry.getValue().getResId(), (ViewGroup) buttonsLayout, false);
            C4448t.d(viewInflate, "null cannot be cast to non-null type android.widget.TextView");
            TextView textView = (TextView) viewInflate;
            textView.setText(key);
            textView.setOnClickListener(new f(key));
            buttonsLayout.addView(textView);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void V(Z z10, View view) {
        p128j9.u uVar = f4933u;
        if (uVar != null) {
            uVar.l();
        }
        z10.w();
    }

    private final View W() {
        Bundle arguments = getArguments();
        if (arguments == null) {
            arguments = new Bundle();
        }
        Bundle bundle = arguments;
        if (bundle.getBoolean("key_scrollable_description_flag")) {
            Z3 z3D = Z3.D(getLayoutInflater());
            C4448t.e(z3D, "inflate(...)");
            RealtimeBlurView container = z3D.f53105z;
            C4448t.e(container, "container");
            ImageButton closeButton = z3D.f53104y;
            C4448t.e(closeButton, "closeButton");
            TextView title = z3D.f53101D;
            C4448t.e(title, "title");
            TextView description = z3D.f53098A;
            C4448t.e(description, "description");
            LinearLayout buttonsLayout = z3D.f53103x;
            C4448t.e(buttonsLayout, "buttonsLayout");
            T(container, closeButton, title, description, buttonsLayout, bundle);
            View viewO = z3D.o();
            C4448t.c(viewO);
            return viewO;
        }
        X3 x3D = X3.D(getLayoutInflater());
        C4448t.e(x3D, "inflate(...)");
        RealtimeBlurView container2 = x3D.f53027z;
        C4448t.e(container2, "container");
        ImageButton closeButton2 = x3D.f53026y;
        C4448t.e(closeButton2, "closeButton");
        TextView title2 = x3D.f53023C;
        C4448t.e(title2, "title");
        TextView description2 = x3D.f53021A;
        C4448t.e(description2, "description");
        LinearLayout buttonsLayout2 = x3D.f53025x;
        C4448t.e(buttonsLayout2, "buttonsLayout");
        T(container2, closeButton2, title2, description2, buttonsLayout2, bundle);
        View viewO2 = x3D.o();
        C4448t.c(viewO2);
        return viewO2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p337za.G b0() {
        return p337za.G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p337za.G c0(String it) {
        C4448t.f(it, "it");
        return p337za.G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p337za.G d0() {
        return p337za.G.f62060a;
    }

    private final Map<String, b> e0(Bundle bundle) {
        if (bundle != null) {
            String[] stringArray = bundle.getStringArray("key_button_labels");
            if (stringArray == null) {
                stringArray = new String[0];
            }
            String[] stringArray2 = bundle.getStringArray("key_button_types");
            if (stringArray2 == null) {
                stringArray2 = new String[0];
            }
            List<p337za.q> listB0 = C4416j.B0(stringArray, stringArray2);
            ArrayList arrayList = new ArrayList(C4423q.v(listB0, 10));
            for (p337za.q qVar : listB0) {
                String str = (String) qVar.a();
                String str2 = (String) qVar.b();
                C4448t.c(str2);
                arrayList.add(new p337za.q(str, b.valueOf(str2)));
            }
            Map<String, b> mapQ = p144kotlin.collections.M.q(arrayList);
            if (mapQ != null) {
                return mapQ;
            }
        }
        return p144kotlin.collections.M.h();
    }

    @Override // androidx.fragment.app.DialogInterfaceOnCancelListenerC2316o
    public Dialog C(Bundle savedInstanceState) {
        Dialog dialog = new Dialog(requireContext());
        dialog.setContentView(W());
        Window window = dialog.getWindow();
        if (window != null) {
            window.setLayout(-1, -1);
            window.setBackgroundDrawable(new ColorDrawable(0));
            p159m0.e0.b(window, false);
        }
        return dialog;
    }

    public final Ka.a<p337za.G> Y() {
        return this.onCancelListener;
    }

    public final Ka.l<String, p337za.G> Z() {
        return this.onClickListener;
    }

    public final void f0(Ka.a<p337za.G> aVar) {
        C4448t.f(aVar, "<set-?>");
        this.onCancelListener = aVar;
    }

    public final void g0(Ka.a<p337za.G> aVar) {
        C4448t.f(aVar, "<set-?>");
        this.onCloseListener = aVar;
    }

    public final void h0(FragmentManager fragmentManager, String tag) {
        C4448t.f(fragmentManager, "fragmentManager");
        C4448t.f(tag, "tag");
        if (fragmentManager.O0()) {
            return;
        }
        L(fragmentManager, tag);
    }

    @Override // androidx.fragment.app.DialogInterfaceOnCancelListenerC2316o, android.content.DialogInterface.OnCancelListener
    public void onCancel(DialogInterface dialog) {
        C4448t.f(dialog, "dialog");
        this.onCancelListener.invoke();
        super.onCancel(dialog);
    }

    @Override // androidx.fragment.app.DialogInterfaceOnCancelListenerC2316o, androidx.fragment.app.Fragment
    public void onDetach() {
        this.onCloseListener.invoke();
        super.onDetach();
    }

    public final void p(Ka.l<? super String, p337za.G> lVar) {
        C4448t.f(lVar, "<set-?>");
        this.onClickListener = lVar;
    }
}
