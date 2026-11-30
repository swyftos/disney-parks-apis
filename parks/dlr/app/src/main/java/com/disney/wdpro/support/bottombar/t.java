package com.disney.wdpro.support.bottombar;

import android.view.ViewGroup;
import android.widget.FrameLayout;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes26.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J\u001f\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H&¢\u0006\u0004\b\u0007\u0010\bJ\u001f\u0010\n\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H&¢\u0006\u0004\b\n\u0010\u000bJ\u001f\u0010\f\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H&¢\u0006\u0004\b\f\u0010\u000bR\u0014\u0010\u0010\u001a\u00020\r8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0011À\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/support/bottombar/t;", "", "Landroid/view/ViewGroup;", "contentContainer", "Landroid/widget/FrameLayout;", "tabContainer", "", "b", "(Landroid/view/ViewGroup;Landroid/widget/FrameLayout;)Z", "", "a", "(Landroid/view/ViewGroup;Landroid/widget/FrameLayout;)V", "d", "", "c", "()Ljava/lang/String;", "strategyName", "disney-support-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface t {
    void a(@NotNull ViewGroup contentContainer, @NotNull FrameLayout tabContainer);

    boolean b(@NotNull ViewGroup contentContainer, @NotNull FrameLayout tabContainer);

    @NotNull
    String c();

    void d(@NotNull ViewGroup contentContainer, @NotNull FrameLayout tabContainer);
}
