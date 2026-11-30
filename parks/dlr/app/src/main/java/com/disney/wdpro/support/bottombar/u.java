package com.disney.wdpro.support.bottombar;

import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes26.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\nJ\u001d\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\f\u0010\rR\u0014\u0010\u000f\u001a\u00020\u000e8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u000b0\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, d2 = {"Lcom/disney/wdpro/support/bottombar/u;", "", "<init>", "()V", "Landroid/view/ViewGroup;", "contentContainer", "Landroid/widget/FrameLayout;", "tabContainer", "", "b", "(Landroid/view/ViewGroup;Landroid/widget/FrameLayout;)V", "Lcom/disney/wdpro/support/bottombar/t;", "a", "(Landroid/view/ViewGroup;Landroid/widget/FrameLayout;)Lcom/disney/wdpro/support/bottombar/t;", "", "TAG", "Ljava/lang/String;", "", "strategies", "Ljava/util/List;", "disney-support-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nLayoutStrategyFactory.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LayoutStrategyFactory.kt\ncom/disney/wdpro/support/bottombar/LayoutStrategyFactory\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,146:1\n295#2,2:147\n1869#2,2:150\n1#3:149\n*S KotlinDebug\n*F\n+ 1 LayoutStrategyFactory.kt\ncom/disney/wdpro/support/bottombar/LayoutStrategyFactory\n*L\n88#1:147,2\n132#1:150,2\n*E\n"})
public final class u {

    @NotNull
    private static final String TAG = "LayoutStrategyFactory";

    @NotNull
    public static final u INSTANCE = new u();

    @NotNull
    private static final List<t> strategies = CollectionsKt.listOf(new t[]{new j0(), new v(), new n(), new s()});
    public static final int $stable = 8;

    private u() {
    }

    private final void b(ViewGroup contentContainer, FrameLayout tabContainer) {
        StringBuilder sb = new StringBuilder();
        sb.append("No LayoutConfigurationStrategy found for layout structure:");
        sb.append('\n');
        sb.append("  contentContainer:");
        sb.append('\n');
        sb.append("    - type: " + contentContainer.getClass().getSimpleName());
        sb.append('\n');
        sb.append("    - id: " + contentContainer.getId());
        sb.append('\n');
        ViewParent parent = contentContainer.getParent();
        sb.append("    - parent: " + (parent != null ? parent.getClass().getSimpleName() : "null"));
        sb.append('\n');
        if (contentContainer.getParent() != null) {
            Object parent2 = contentContainer.getParent();
            sb.append("    - parent id: " + (parent2 instanceof View ? Integer.valueOf(((View) parent2).getId()) : "N/A"));
            sb.append('\n');
        }
        sb.append("  tabContainer:");
        sb.append('\n');
        sb.append("    - type: " + tabContainer.getClass().getSimpleName());
        sb.append('\n');
        sb.append("    - id: " + tabContainer.getId());
        sb.append('\n');
        ViewParent parent3 = tabContainer.getParent();
        sb.append("    - parent: " + (parent3 != null ? parent3.getClass().getSimpleName() : "null"));
        sb.append('\n');
        if (tabContainer.getParent() != null) {
            Object parent4 = tabContainer.getParent();
            sb.append("    - parent id: " + (parent4 instanceof View ? Integer.valueOf(((View) parent4).getId()) : "N/A"));
            sb.append('\n');
        }
        sb.append("  Relationship:");
        sb.append('\n');
        sb.append("    - Same parent? " + (contentContainer.getParent() == tabContainer.getParent()));
        sb.append('\n');
        sb.append('\n');
        sb.append("Available strategies and their canHandle results:");
        sb.append('\n');
        for (t tVar : strategies) {
            try {
                boolean zB = tVar.b(contentContainer, tabContainer);
                sb.append("    - " + tVar.getStrategyName() + ": " + zB);
                sb.append('\n');
            } catch (Exception e) {
                sb.append("    - " + tVar.getStrategyName() + ": threw " + e.getClass().getSimpleName() + " - " + e.getMessage());
                sb.append('\n');
            }
        }
    }

    @NotNull
    public final t a(@NotNull ViewGroup contentContainer, @NotNull FrameLayout tabContainer) {
        Object next;
        Intrinsics.checkNotNullParameter(contentContainer, "contentContainer");
        Intrinsics.checkNotNullParameter(tabContainer, "tabContainer");
        Iterator<T> it = strategies.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!((t) next).b(contentContainer, tabContainer));
        t tVar = (t) next;
        if (tVar == null) {
            b(contentContainer, tabContainer);
            return new s();
        }
        String strategyName = tVar.getStrategyName();
        StringBuilder sb = new StringBuilder();
        sb.append("Selected strategy: ");
        sb.append(strategyName);
        return tVar;
    }
}
