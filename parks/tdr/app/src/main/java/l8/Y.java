package L8;

import U7.d1;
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
import androidx.fragment.app.FragmentManager;
import com.github.mmin18.widget.RealtimeBlurView;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import jp.tokyodisneyresort.portalapp.R;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p032kotlin.Metadata;
import p032kotlin.collections.C1314j;
import p032kotlin.collections.C1321q;
import p032kotlin.jvm.internal.C1338k;
import p032kotlin.jvm.internal.C1346t;
import x7.Z3;
import x7.b4;

/* JADX INFO: compiled from: OlcRealTimeBlurDialogFragment.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u0000t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0010\u0018\u0000 =2\u00020\u0001:\u0003>?@B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0006J?\u0010\u0013\u001a\u00020\u00122\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J%\u0010\u0019\u001a\u000e\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\u00180\u00162\b\u0010\u0015\u001a\u0004\u0018\u00010\u0010H\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u0019\u0010\u001d\u001a\u00020\u001c2\b\u0010\u001b\u001a\u0004\u0018\u00010\u0010H\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ\u0017\u0010!\u001a\u00020\u00122\u0006\u0010 \u001a\u00020\u001fH\u0016¢\u0006\u0004\b!\u0010\"J\u000f\u0010#\u001a\u00020\u0012H\u0016¢\u0006\u0004\b#\u0010\u0003J\u001d\u0010'\u001a\u00020\u00122\u0006\u0010%\u001a\u00020$2\u0006\u0010&\u001a\u00020\u0017¢\u0006\u0004\b'\u0010(R.\u00100\u001a\u000e\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\u00120)8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b*\u0010+\u001a\u0004\b,\u0010-\"\u0004\b.\u0010/R(\u00108\u001a\b\u0012\u0004\u0012\u00020\u0012018\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b2\u00103\u001a\u0004\b4\u00105\"\u0004\b6\u00107R(\u0010<\u001a\b\u0012\u0004\u0012\u00020\u0012018\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b9\u00103\u001a\u0004\b:\u00105\"\u0004\b;\u00107¨\u0006A"}, d2 = {"LL8/Y;", "Landroidx/fragment/app/o;", "<init>", "()V", "Landroid/view/View;", "Y", "()Landroid/view/View;", "Lcom/github/mmin18/widget/RealtimeBlurView;", "container", "Landroid/widget/ImageButton;", "closeButton", "Landroid/widget/TextView;", "titleText", "descriptionText", "Landroid/widget/LinearLayout;", "buttonsLayout", "Landroid/os/Bundle;", "arguments", "Lza/G;", "V", "(Lcom/github/mmin18/widget/RealtimeBlurView;Landroid/widget/ImageButton;Landroid/widget/TextView;Landroid/widget/TextView;Landroid/widget/LinearLayout;Landroid/os/Bundle;)V", "bundle", "", "", "LL8/Y$b;", "e0", "(Landroid/os/Bundle;)Ljava/util/Map;", "savedInstanceState", "Landroid/app/Dialog;", "C", "(Landroid/os/Bundle;)Landroid/app/Dialog;", "Landroid/content/DialogInterface;", "dialog", "onCancel", "(Landroid/content/DialogInterface;)V", "onDetach", "Landroidx/fragment/app/FragmentManager;", "fragmentManager", "tag", "h0", "(Landroidx/fragment/app/FragmentManager;Ljava/lang/String;)V", "Lkotlin/Function1;", "q", "LKa/l;", "a0", "()LKa/l;", "o", "(LKa/l;)V", "onClickListener", "Lkotlin/Function0;", "r", "LKa/a;", "Z", "()LKa/a;", "f0", "(LKa/a;)V", "onCancelListener", "s", "getOnCloseListener", "g0", "onCloseListener", "t", "b", "a", "c", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public final class Y extends androidx.fragment.app.o {

    /* JADX INFO: renamed from: t, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static p029k9.u u;

    /* JADX INFO: renamed from: q, reason: from kotlin metadata */
    private Ka.l<? super String, p079za.G> onClickListener = new Ka.l() { // from class: L8.U
        @Override // Ka.l
        public final Object invoke(Object obj) {
            return Y.c0((String) obj);
        }
    };

    /* JADX INFO: renamed from: r, reason: from kotlin metadata */
    private Ka.a<p079za.G> onCancelListener = new Ka.a() { // from class: L8.V
        @Override // Ka.a
        public final Object invoke() {
            return Y.b0();
        }
    };

    /* JADX INFO: renamed from: s, reason: from kotlin metadata */
    private Ka.a<p079za.G> onCloseListener = new Ka.a() { // from class: L8.W
        @Override // Ka.a
        public final Object invoke() {
            return Y.d0();
        }
    };

    /* JADX INFO: compiled from: OlcRealTimeBlurDialogFragment.kt */
    @Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\f\n\u0002\u0010%\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\r\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\f\u0010\rR\"\u0010\u0013\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\t\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R\"\u0010\u0016\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\f\u0010\u000e\u001a\u0004\b\u0014\u0010\u0010\"\u0004\b\u0015\u0010\u0012R\"\u0010\u001e\u001a\u00020\u00178\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001dR\"\u0010\"\u001a\u00020\u001f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#\"\u0004\b\u0018\u0010$R\"\u0010&\u001a\u00020\u001f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b%\u0010!\u001a\u0004\b&\u0010#\"\u0004\b \u0010$R\"\u0010'\u001a\u00020\u001f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0015\u0010!\u001a\u0004\b'\u0010#\"\u0004\b(\u0010$R\"\u0010)\u001a\u00020\u001f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001c\u0010!\u001a\u0004\b)\u0010#\"\u0004\b*\u0010$R\"\u0010+\u001a\u00020\u001f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b(\u0010!\u001a\u0004\b+\u0010#\"\u0004\b%\u0010$R\"\u0010.\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00060,8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0011\u0010-¨\u0006/"}, d2 = {"LL8/Y$a;", "", "<init>", "()V", "", "label", "LL8/Y$b;", "buttonType", "Lza/G;", "a", "(Ljava/lang/String;LL8/Y$b;)V", "LL8/Y;", "b", "()LL8/Y;", "Ljava/lang/String;", "getTitle", "()Ljava/lang/String;", "i", "(Ljava/lang/String;)V", "title", "getDescription", "f", "description", "", "c", "I", "getDescriptionGravity", "()I", "g", "(I)V", "descriptionGravity", "", "d", "Z", "isCancelable", "()Z", "(Z)V", "e", "isCancelableBackground", "isScrollableDescription", "h", "isTouchOutSide", "j", "isClickableBackKey", "", "Ljava/util/Map;", "buttons", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class a {

        /* JADX INFO: renamed from: f, reason: from kotlin metadata */
        private boolean isScrollableDescription;

        /* JADX INFO: renamed from: g, reason: from kotlin metadata */
        private boolean isTouchOutSide;

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        private String title = "";

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        private String description = "";

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        private int descriptionGravity = 1;

        /* JADX INFO: renamed from: d, reason: from kotlin metadata */
        private boolean isCancelable = true;

        /* JADX INFO: renamed from: e, reason: from kotlin metadata */
        private boolean isCancelableBackground = true;

        /* JADX INFO: renamed from: h, reason: from kotlin metadata */
        private boolean isClickableBackKey = true;

        /* JADX INFO: renamed from: i, reason: from kotlin metadata */
        private Map<String, b> buttons = new LinkedHashMap();

        public final void a(String label, b buttonType) {
            C1346t.f(label, "label");
            C1346t.f(buttonType, "buttonType");
            this.buttons.put(label, buttonType);
        }

        public final Y b() {
            return Y.INSTANCE.c(this.title, this.description, this.isCancelable, p032kotlin.collections.M.s(this.buttons), this.isCancelableBackground, this.isScrollableDescription, this.descriptionGravity, this.isTouchOutSide, this.isClickableBackKey);
        }

        public final void c(boolean z) {
            this.isCancelable = z;
        }

        public final void d(boolean z) {
            this.isCancelableBackground = z;
        }

        public final void e(boolean z) {
            this.isClickableBackKey = z;
        }

        public final void f(String str) {
            C1346t.f(str, "<set-?>");
            this.description = str;
        }

        public final void g(int i) {
            this.descriptionGravity = i;
        }

        public final void h(boolean z) {
            this.isScrollableDescription = z;
        }

        public final void i(String str) {
            C1346t.f(str, "<set-?>");
            this.title = str;
        }

        public final void j(boolean z) {
            this.isTouchOutSide = z;
        }
    }

    /* JADX INFO: compiled from: OlcRealTimeBlurDialogFragment.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\b\n\u0002\b\n\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0013\b\u0002\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tj\u0002\b\bj\u0002\b\nj\u0002\b\u000b¨\u0006\f"}, d2 = {"LL8/Y$b;", "", "", "resId", "<init>", "(Ljava/lang/String;II)V", "a", "I", "b", "()I", "c", "d", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public enum b {
        PRIMARY(R.layout.view_button_primary),
        SECONDARY(R.layout.view_button_secondary),
        TERTIARY(R.layout.view_button_tertiary);

        private static final /* synthetic */ Ea.a f = Ea.b.a(a());

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        private final int resId;

        b(int i) {
            this.resId = i;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final int getResId() {
            return this.resId;
        }
    }

    /* JADX INFO: renamed from: L8.Y$c, reason: from kotlin metadata */
    /* JADX INFO: compiled from: OlcRealTimeBlurDialogFragment.kt */
    @Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0014\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003Jo\u0010\u0013\u001a\u00020\u00122\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u00042\b\b\u0002\u0010\b\u001a\u00020\u00072\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\n0\t2\b\b\u0002\u0010\f\u001a\u00020\u00072\b\b\u0002\u0010\r\u001a\u00020\u00072\u0006\u0010\u000f\u001a\u00020\u000e2\b\b\u0002\u0010\u0010\u001a\u00020\u00072\b\b\u0002\u0010\u0011\u001a\u00020\u0007¢\u0006\u0004\b\u0013\u0010\u0014J!\u0010\u0019\u001a\u00020\u00122\u0012\u0010\u0018\u001a\u000e\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\u00170\u0015¢\u0006\u0004\b\u0019\u0010\u001aJ\u0015\u0010\u001c\u001a\u00020\u00122\u0006\u0010\u001b\u001a\u00020\u0004¢\u0006\u0004\b\u001c\u0010\u001dJ\u0015\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u001f\u001a\u00020\u001e¢\u0006\u0004\b\u0018\u0010 R$\u0010!\u001a\u0004\u0018\u00010\u001e8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010$\"\u0004\b%\u0010 R\u0014\u0010&\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b&\u0010'R\u0014\u0010(\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b(\u0010'R\u0014\u0010)\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b)\u0010'R\u0014\u0010*\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b*\u0010'R\u0014\u0010+\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b+\u0010'R\u0014\u0010,\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b,\u0010'R\u0014\u0010-\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b-\u0010'R\u0014\u0010.\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b.\u0010'R\u0014\u0010/\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b/\u0010'R\u0014\u00100\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b0\u0010'R\u0014\u00101\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b1\u0010'¨\u00062"}, d2 = {"LL8/Y$c;", "", "<init>", "()V", "", "title", "description", "", "isCancelable", "", "LL8/Y$b;", "buttons", "isCancelableBackground", "isScrollableDescription", "", "descriptionGracity", "isTouchOutSide", "isClickableBackKey", "LL8/Y;", "c", "(Ljava/lang/String;Ljava/lang/String;ZLjava/util/Map;ZZIZZ)LL8/Y;", "Lkotlin/Function1;", "LL8/Y$a;", "Lza/G;", "f", "b", "(LKa/l;)LL8/Y;", "message", "d", "(Ljava/lang/String;)LL8/Y;", "Lk9/u;", "listener", "(Lk9/u;)V", "onTouchListener", "Lk9/u;", "getOnTouchListener", "()Lk9/u;", "g", "TAG", "Ljava/lang/String;", "KEY_TITLE", "KEY_DESCRIPTION", "KEY_BUTTON_LABELS", "KEY_BUTTON_TYPES", "KEY_CANCELABLE_FLAG", "KEY_CANCELABLE_BACKGROUND_FLAG", "KEY_DESCRIPTION_GRAVITY", "KEY_SCROLLABLE_DESCRIPTION_FLAG", "KEY_OUTSIDE_CLICK_FLAG", "KEY_BACK_KEY_CLICK_FLAG", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(C1338k c1338k) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final p079za.G e(String str, a build) {
            C1346t.f(build, "$this$build");
            build.f(str);
            build.c(true);
            return p079za.G.a;
        }

        public final Y b(Ka.l<? super a, p079za.G> f) {
            C1346t.f(f, "f");
            a aVar = new a();
            f.invoke(aVar);
            return aVar.b();
        }

        public final Y c(String title, String description, boolean isCancelable, Map<String, ? extends b> buttons, boolean isCancelableBackground, boolean isScrollableDescription, int descriptionGracity, boolean isTouchOutSide, boolean isClickableBackKey) {
            C1346t.f(title, "title");
            C1346t.f(description, "description");
            C1346t.f(buttons, "buttons");
            Bundle bundle = new Bundle();
            bundle.putString("key_title", title);
            bundle.putString("key_description", description);
            bundle.putStringArray("key_button_labels", (String[]) buttons.keySet().toArray(new String[0]));
            Collection<? extends b> collectionValues = buttons.values();
            ArrayList arrayList = new ArrayList(C1321q.v(collectionValues, 10));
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
            Y y = new Y();
            y.setArguments(bundle);
            return y;
        }

        public final Y d(final String message) {
            C1346t.f(message, "message");
            return b(new Ka.l() { // from class: L8.Z
                @Override // Ka.l
                public final Object invoke(Object obj) {
                    return Y.Companion.e(message, (Y.a) obj);
                }
            });
        }

        public final void f(p029k9.u listener) {
            C1346t.f(listener, "listener");
            g(listener);
        }

        public final void g(p029k9.u uVar) {
            Y.u = uVar;
        }

        private Companion() {
        }
    }

    /* JADX INFO: compiled from: LambdaListeners.kt */
    @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class d implements View.OnClickListener {
        final /* synthetic */ boolean a;
        final /* synthetic */ Y b;

        public d(boolean z, Y y) {
            this.a = z;
            this.b = y;
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            if (this.a) {
                this.b.w();
            }
        }
    }

    /* JADX INFO: compiled from: LambdaListeners.kt */
    @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class e implements View.OnClickListener {
        public e() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            Y.this.Z().invoke();
            Y.this.w();
        }
    }

    /* JADX INFO: compiled from: LambdaListeners.kt */
    @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class f implements View.OnClickListener {
        final /* synthetic */ String b;

        public f(String str) {
            this.b = str;
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            Y.this.a0().invoke(this.b);
            Y.this.w();
        }
    }

    private final void V(RealtimeBlurView container, ImageButton closeButton, TextView titleText, TextView descriptionText, LinearLayout buttonsLayout, Bundle arguments) {
        container.setOnClickListener(new d(arguments.getBoolean("key_cancelable_background_flag"), this));
        if (arguments.getBoolean("key_outside_click_flag")) {
            container.setOnClickListener(new View.OnClickListener() { // from class: L8.X
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    Y.X(this.a, view);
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
            J(false);
        }
        d1.j(titleText, arguments.getString("key_title"));
        d1.j(descriptionText, arguments.getString("key_description"));
        descriptionText.setGravity(arguments.getInt("key_description_gravity"));
        for (Map.Entry<String, b> entry : e0(arguments).entrySet()) {
            String key = entry.getKey();
            View viewInflate = getLayoutInflater().inflate(entry.getValue().getResId(), (ViewGroup) buttonsLayout, false);
            C1346t.d(viewInflate, "null cannot be cast to non-null type android.widget.TextView");
            TextView textView = (TextView) viewInflate;
            textView.setText(key);
            textView.setOnClickListener(new f(key));
            buttonsLayout.addView(textView);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void X(Y y, View view) {
        p029k9.u uVar = u;
        if (uVar != null) {
            uVar.k();
        }
        y.w();
    }

    private final View Y() {
        Bundle arguments = getArguments();
        if (arguments == null) {
            arguments = new Bundle();
        }
        Bundle bundle = arguments;
        if (bundle.getBoolean("key_scrollable_description_flag")) {
            b4 b4VarD = b4.D(getLayoutInflater());
            C1346t.e(b4VarD, "inflate(...)");
            RealtimeBlurView container = b4VarD.z;
            C1346t.e(container, "container");
            ImageButton closeButton = b4VarD.y;
            C1346t.e(closeButton, "closeButton");
            TextView title = b4VarD.D;
            C1346t.e(title, "title");
            TextView description = b4VarD.A;
            C1346t.e(description, "description");
            LinearLayout buttonsLayout = b4VarD.x;
            C1346t.e(buttonsLayout, "buttonsLayout");
            V(container, closeButton, title, description, buttonsLayout, bundle);
            View viewO = b4VarD.o();
            C1346t.c(viewO);
            return viewO;
        }
        Z3 z3D = Z3.D(getLayoutInflater());
        C1346t.e(z3D, "inflate(...)");
        RealtimeBlurView container2 = z3D.z;
        C1346t.e(container2, "container");
        ImageButton closeButton2 = z3D.y;
        C1346t.e(closeButton2, "closeButton");
        TextView title2 = z3D.C;
        C1346t.e(title2, "title");
        TextView description2 = z3D.A;
        C1346t.e(description2, "description");
        LinearLayout buttonsLayout2 = z3D.x;
        C1346t.e(buttonsLayout2, "buttonsLayout");
        V(container2, closeButton2, title2, description2, buttonsLayout2, bundle);
        View viewO2 = z3D.o();
        C1346t.c(viewO2);
        return viewO2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p079za.G b0() {
        return p079za.G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p079za.G c0(String it) {
        C1346t.f(it, "it");
        return p079za.G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p079za.G d0() {
        return p079za.G.a;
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
            List<p079za.q> listB0 = C1314j.B0(stringArray, stringArray2);
            ArrayList arrayList = new ArrayList(C1321q.v(listB0, 10));
            for (p079za.q qVar : listB0) {
                String str = (String) qVar.a();
                String str2 = (String) qVar.b();
                C1346t.c(str2);
                arrayList.add(new p079za.q(str, b.valueOf(str2)));
            }
            Map<String, b> mapQ = p032kotlin.collections.M.q(arrayList);
            if (mapQ != null) {
                return mapQ;
            }
        }
        return p032kotlin.collections.M.h();
    }

    public Dialog C(Bundle savedInstanceState) {
        Dialog dialog = new Dialog(requireContext());
        dialog.setContentView(Y());
        Window window = dialog.getWindow();
        if (window != null) {
            window.setLayout(-1, -1);
            window.setBackgroundDrawable(new ColorDrawable(0));
            n0.e0.b(window, false);
        }
        return dialog;
    }

    public final Ka.a<p079za.G> Z() {
        return this.onCancelListener;
    }

    public final Ka.l<String, p079za.G> a0() {
        return this.onClickListener;
    }

    public final void f0(Ka.a<p079za.G> aVar) {
        C1346t.f(aVar, "<set-?>");
        this.onCancelListener = aVar;
    }

    public final void g0(Ka.a<p079za.G> aVar) {
        C1346t.f(aVar, "<set-?>");
        this.onCloseListener = aVar;
    }

    public final void h0(FragmentManager fragmentManager, String tag) {
        C1346t.f(fragmentManager, "fragmentManager");
        C1346t.f(tag, "tag");
        if (fragmentManager.O0()) {
            return;
        }
        N(fragmentManager, tag);
    }

    public final void o(Ka.l<? super String, p079za.G> lVar) {
        C1346t.f(lVar, "<set-?>");
        this.onClickListener = lVar;
    }

    public void onCancel(DialogInterface dialog) {
        C1346t.f(dialog, "dialog");
        this.onCancelListener.invoke();
        super.onCancel(dialog);
    }

    public void onDetach() {
        this.onCloseListener.invoke();
        super.onDetach();
    }
}
