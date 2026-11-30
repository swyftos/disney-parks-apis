package com.disney.wdpro.ma.support.core.extensions;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.disney.wdpro.opp.dine.common.OppStringUtils;
import com.disney.wdpro.opp.dine.ui.adapter.OPPAdapterConstants;
import com.disney.wdpro.support.views.n;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.ReplaceWith;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes15.dex */
@Metadata(d1 = {"\u0000(\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\u001a$\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\b\b\u0002\u0010\u0003\u001a\u00020\u00042\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00010\u0006H\u0007\u001a4\u0010\u0007\u001a\u00020\u0001*\u00020\u00022\b\b\u0002\u0010\b\u001a\u00020\u00042\b\b\u0002\u0010\t\u001a\u00020\u00042\b\b\u0002\u0010\n\u001a\u00020\u00042\b\b\u0002\u0010\u000b\u001a\u00020\u0004H\u0007\u001a\u001c\u0010\f\u001a\u00020\u0002*\u00020\r2\u0006\u0010\u000e\u001a\u00020\u00042\b\b\u0002\u0010\u000f\u001a\u00020\u0010¨\u0006\u0011"}, d2 = {"setOnDebouncedClickListener", OppStringUtils.EMPTY_STRING, "Landroid/view/View;", "debounceInterval", OppStringUtils.EMPTY_STRING, "task", "Lkotlin/Function0;", "setAdditionalPadding", "left", "top", "right", "bottom", "inflate", "Landroid/view/ViewGroup;", "layoutId", "attachToRoot", OppStringUtils.EMPTY_STRING, "ma-core_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
public final class ViewExtensionsKt {
    @NotNull
    public static final View inflate(@NotNull ViewGroup viewGroup, int i, boolean z) {
        Intrinsics.checkNotNullParameter(viewGroup, "<this>");
        View viewInflate = LayoutInflater.from(viewGroup.getContext()).inflate(i, viewGroup, z);
        Intrinsics.checkNotNullExpressionValue(viewInflate, "inflate(...)");
        return viewInflate;
    }

    public static /* synthetic */ View inflate$default(ViewGroup viewGroup, int i, boolean z, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            z = false;
        }
        return inflate(viewGroup, i, z);
    }

    @Deprecated(message = "Use the one located in the ma-view-commons module", replaceWith = @ReplaceWith(expression = "setAdditionalPadding", imports = {"import com.disney.wdpro.ma.view_commons.setAdditionalPadding"}))
    public static final void setAdditionalPadding(@NotNull View view, int i, int i2, int i3, int i4) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        view.setPadding(view.getPaddingLeft() + i, view.getPaddingTop() + i2, view.getPaddingRight() + i3, view.getPaddingBottom() + i4);
    }

    public static /* synthetic */ void setAdditionalPadding$default(View view, int i, int i2, int i3, int i4, int i5, Object obj) {
        if ((i5 & 1) != 0) {
            i = 0;
        }
        if ((i5 & 2) != 0) {
            i2 = 0;
        }
        if ((i5 & 4) != 0) {
            i3 = 0;
        }
        if ((i5 & 8) != 0) {
            i4 = 0;
        }
        setAdditionalPadding(view, i, i2, i3, i4);
    }

    @Deprecated(message = "Use the one located in the ma-view-commons module", replaceWith = @ReplaceWith(expression = "setOnDebouncedClickListener", imports = {"import com.disney.wdpro.ma.view_commons.setOnDebouncedClickListener"}))
    public static final void setOnDebouncedClickListener(@NotNull View view, int i, @NotNull final Function0<Unit> function0) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        Intrinsics.checkNotNullParameter(function0, "task");
        view.setOnClickListener(new n(i) { // from class: com.disney.wdpro.ma.support.core.extensions.ViewExtensionsKt.setOnDebouncedClickListener.1
            public void onDebouncedClick(View v) {
                function0.invoke();
            }
        });
    }

    public static /* synthetic */ void setOnDebouncedClickListener$default(View view, int i, Function0 function0, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = OPPAdapterConstants.MENU_CATEGORY_VIEW_TYPE;
        }
        setOnDebouncedClickListener(view, i, function0);
    }
}
