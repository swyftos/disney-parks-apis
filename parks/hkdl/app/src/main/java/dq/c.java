package dq;

import android.view.View;
import androidx.lifecycle.r0;
import androidx.lifecycle.r1;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002B\t\b\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\b\u0010\tJ\u0019\u0010\f\u001a\u00020\u00072\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0016¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u000f\u001a\u00020\u00072\u0006\u0010\u000e\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u000f\u0010\tJ\u0019\u0010\u0012\u001a\u00020\u00072\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0016¢\u0006\u0004\b\u0012\u0010\u0013R\u001d\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\n0\u00148\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u001d\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\n0\u00148\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u0016\u001a\u0004\b\u001a\u0010\u0018R\u001d\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00148\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u0016\u001a\u0004\b\u001c\u0010\u0018R\u001d\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u001d0\u00148\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u0016\u001a\u0004\b\u001f\u0010\u0018R\u001d\u0010 \u001a\b\u0012\u0004\u0012\u00020\u00050\u00148\u0006¢\u0006\f\n\u0004\b \u0010\u0016\u001a\u0004\b!\u0010\u0018R\u001d\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u00100\u00148\u0006¢\u0006\f\n\u0004\b\"\u0010\u0016\u001a\u0004\b#\u0010\u0018¨\u0006$"}, d2 = {"Ldq/c;", "Landroidx/lifecycle/r1;", "Ldq/b;", "<init>", "()V", "", "visible", "", "i", "(Z)V", "", "title", "updateTitle", "(Ljava/lang/String;)V", "show", "showTitle", "Ldq/b$a;", "navigationAction", "w", "(Ldq/b$a;)V", "Landroidx/lifecycle/r0;", "headerTitleLiveData", "Landroidx/lifecycle/r0;", "G", "()Landroidx/lifecycle/r0;", "headerTitleContentDescriptionLiveData", "F", "showTitleLiveData", "I", "Landroid/view/View;", "rightViewTextLiveData", "H", "toggleHeaderVisibilityLiveData", "J", "headerNavigationIcon", "E", "dinecheckin_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nHeaderViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HeaderViewModel.kt\ncom/disney/wdpro/dinecheckin/dine/header/HeaderViewModel\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,55:1\n1#2:56\n*E\n"})
public final class c extends r1 implements b {
    private final r0<String> headerTitleLiveData = new r0<>();
    private final r0<String> headerTitleContentDescriptionLiveData = new r0<>();
    private final r0<Boolean> showTitleLiveData = new r0<>();
    private final r0<View> rightViewTextLiveData = new r0<>();
    private final r0<Boolean> toggleHeaderVisibilityLiveData = new r0<>();
    private final r0<b.HeaderNavigationAction> headerNavigationIcon = new r0<>();

    @Inject
    public c() {
    }

    public final r0<b.HeaderNavigationAction> E() {
        return this.headerNavigationIcon;
    }

    public final r0<String> F() {
        return this.headerTitleContentDescriptionLiveData;
    }

    public final r0<String> G() {
        return this.headerTitleLiveData;
    }

    public final r0<View> H() {
        return this.rightViewTextLiveData;
    }

    public final r0<Boolean> I() {
        return this.showTitleLiveData;
    }

    public final r0<Boolean> J() {
        return this.toggleHeaderVisibilityLiveData;
    }

    @Override // dq.b
    public void i(boolean visible) {
        this.toggleHeaderVisibilityLiveData.setValue(Boolean.valueOf(visible));
    }

    @Override // dq.b
    public void showTitle(boolean show) {
        this.showTitleLiveData.setValue(Boolean.valueOf(show));
    }

    @Override // dq.b
    public void updateTitle(String title) {
        this.headerTitleLiveData.setValue(title);
    }

    @Override // dq.b
    public void w(b.HeaderNavigationAction navigationAction) {
        this.headerNavigationIcon.setValue(navigationAction);
    }
}
