package i70;

import android.content.Context;
import android.view.View;
import com.disney.wdpro.commons.utils.m;
import com.disney.wdpro.support.widget.ExpandableView;
import h70.l;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import y4.j;

/* JADX INFO: loaded from: dlr-dex\classes26.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\r\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u001f\u0010\u000e\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0010¨\u0006\u0011"}, d2 = {"Li70/a;", "Landroidx/core/view/a;", "Lcom/disney/wdpro/support/widget/ExpandableView;", "expandableView", "<init>", "(Lcom/disney/wdpro/support/widget/ExpandableView;)V", "", "a", "()Ljava/lang/CharSequence;", "Landroid/view/View;", "host", "Ly4/j;", "info", "", "onInitializeAccessibilityNodeInfo", "(Landroid/view/View;Ly4/j;)V", "Lcom/disney/wdpro/support/widget/ExpandableView;", "disney-support-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nExpandableViewCustomA11yActionDelegate.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ExpandableViewCustomA11yActionDelegate.kt\ncom/disney/wdpro/support/accessibility/delegate/ExpandableViewCustomA11yActionDelegate\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,39:1\n1#2:40\n*E\n"})
public final class a extends androidx.core.view.a {
    public static final int $stable = 8;

    @NotNull
    private final ExpandableView expandableView;

    public a(@NotNull ExpandableView expandableView) {
        Intrinsics.checkNotNullParameter(expandableView, "expandableView");
        this.expandableView = expandableView;
    }

    private final CharSequence a() {
        Context context = this.expandableView.getContext();
        if (this.expandableView.j()) {
            String string = context.getString(l.accessibility_expandable_custom_action_collapse);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            return m.a(string);
        }
        String string2 = context.getString(l.accessibility_expandable_custom_action_expand);
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        return m.a(string2);
    }

    public void onInitializeAccessibilityNodeInfo(@NotNull View host, @NotNull j info) {
        Intrinsics.checkNotNullParameter(host, "host");
        Intrinsics.checkNotNullParameter(info, "info");
        super.onInitializeAccessibilityNodeInfo(host, info);
        info.b(new j.a(16, a()));
    }
}
