package com.disney.wdpro.ma.view_commons.helpers;

import com.disney.wdpro.ma.support.core.common.TextWithAccessibility;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes19.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H'J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0007H&J\u0012\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\nH&J\u0018\u0010\u000b\u001a\u00020\u00032\u000e\b\u0002\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00030\rH&J\u0018\u0010\u000e\u001a\u00020\u00032\u000e\u0010\u000f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\rH&J\b\u0010\u0010\u001a\u00020\u0003H&¨\u0006\u0011À\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/ma/view_commons/helpers/MAHeaderHelper;", "", "setTitle", "", "text", "", "content", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "setVisibility", "viewVisibility", "", "requestFocusOnHeader", "onFocusTask", "Lkotlin/Function0;", "setNavigationCloseIcon", "onNavigationClick", "removeNavigationCloseIcon", "ma-view-commons_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface MAHeaderHelper {

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class DefaultImpls {
    }

    /* JADX WARN: Multi-variable type inference failed */
    static /* synthetic */ void requestFocusOnHeader$default(MAHeaderHelper mAHeaderHelper, Function0 function0, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: requestFocusOnHeader");
        }
        if ((i & 1) != 0) {
            function0 = new Function0() { // from class: k20.a
                public final Object invoke() {
                    return Unit.INSTANCE;
                }
            };
        }
        mAHeaderHelper.requestFocusOnHeader(function0);
    }

    static /* synthetic */ void setVisibility$default(MAHeaderHelper mAHeaderHelper, int i, int i2, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: setVisibility");
        }
        if ((i2 & 1) != 0) {
            i = 0;
        }
        mAHeaderHelper.setVisibility(i);
    }

    void removeNavigationCloseIcon();

    void requestFocusOnHeader(@NotNull Function0<Unit> onFocusTask);

    void setNavigationCloseIcon(@NotNull Function0<Unit> onNavigationClick);

    void setTitle(@NotNull TextWithAccessibility content);

    @Deprecated(message = "Use instead `fun setTitle(content: TextWithAccessibility)` ")
    void setTitle(@NotNull String text);

    void setVisibility(int viewVisibility);
}
