package sp;

import android.view.View;
import android.view.ViewGroup;
import android.widget.TextSwitcher;
import android.widget.TextView;
import androidx.core.view.r0;
import com.disney.wdpro.family_and_friends_ui.util.AnalyticsConstants;
import com.disney.wdpro.fnb.commons.f;
import com.disney.wdpro.support.widget.SnowballHeader;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\bJ\u0019\u0010\u000b\u001a\u00020\u00062\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0002¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"Lsp/a;", "", "<init>", "()V", "Lcom/disney/wdpro/support/widget/SnowballHeader;", "header", "", "c", "(Lcom/disney/wdpro/support/widget/SnowballHeader;)V", "Landroid/view/View;", AnalyticsConstants.SCREEN_VARIANT_CHILD, "b", "(Landroid/view/View;)V", "android-fnb-commons_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class a {
    public static final int $stable = 0;

    @NotNull
    public static final a INSTANCE = new a();

    /* JADX INFO: renamed from: sp.a$a, reason: collision with other inner class name */
    @Metadata(d1 = {"\u0000\u0019\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J#\u0010\u0006\u001a\u00020\u00052\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0006\u0010\u0007J#\u0010\b\u001a\u00020\u00052\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\b\u0010\u0007¨\u0006\t"}, d2 = {"sp/a$a", "Landroid/view/ViewGroup$OnHierarchyChangeListener;", "Landroid/view/View;", "parent", AnalyticsConstants.SCREEN_VARIANT_CHILD, "", "onChildViewAdded", "(Landroid/view/View;Landroid/view/View;)V", "onChildViewRemoved", "android-fnb-commons_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class ViewGroupOnHierarchyChangeListenerC0027a implements ViewGroup.OnHierarchyChangeListener {
        ViewGroupOnHierarchyChangeListenerC0027a() {
        }

        @Override // android.view.ViewGroup.OnHierarchyChangeListener
        public void onChildViewAdded(View parent, View child) {
            a.INSTANCE.b(child);
        }

        @Override // android.view.ViewGroup.OnHierarchyChangeListener
        public void onChildViewRemoved(View parent, View child) {
        }
    }

    private a() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void b(View child) {
        if (child instanceof TextView) {
            TextView textView = (TextView) child;
            textView.setFocusable(true);
            textView.setImportantForAccessibility(1);
            r0.o0(child, true);
        }
    }

    @JvmStatic
    public static final void c(@Nullable SnowballHeader header) {
        if (header == null) {
            return;
        }
        Object tag = header.getTag(f.tag_snowball_title_accessibility_patch);
        Boolean bool = Boolean.TRUE;
        if (Intrinsics.areEqual(tag, bool)) {
            return;
        }
        header.setTag(f.tag_snowball_title_accessibility_patch, bool);
        header.setImportantForAccessibility(1);
        TextSwitcher headerViewTitle = header.getHeaderViewTitle();
        if (headerViewTitle == null) {
            return;
        }
        headerViewTitle.setOnHierarchyChangeListener(new ViewGroupOnHierarchyChangeListenerC0027a());
        int childCount = headerViewTitle.getChildCount();
        for (int i = 0; i < childCount; i++) {
            INSTANCE.b(headerViewTitle.getChildAt(i));
        }
    }
}
