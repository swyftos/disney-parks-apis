package com.disney.wdpro.ma.orion.ui.common.snowball;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0012\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\bH&J\u0018\u0010\t\u001a\u00020\u00032\u000e\b\u0002\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00030\u000bH&¨\u0006\fÀ\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/common/snowball/OrionHeaderHelper;", "", "setTitle", "", "text", "", "setVisibility", "viewVisibility", "", "requestFocusOnHeader", "onFocusTask", "Lkotlin/Function0;", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface OrionHeaderHelper {

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class DefaultImpls {
    }

    /* JADX WARN: Multi-variable type inference failed */
    static /* synthetic */ void requestFocusOnHeader$default(OrionHeaderHelper orionHeaderHelper, Function0 function0, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: requestFocusOnHeader");
        }
        if ((i & 1) != 0) {
            function0 = new Function0() { // from class: v00.b
                public final Object invoke() {
                    return Unit.INSTANCE;
                }
            };
        }
        orionHeaderHelper.requestFocusOnHeader(function0);
    }

    static /* synthetic */ void setVisibility$default(OrionHeaderHelper orionHeaderHelper, int i, int i2, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: setVisibility");
        }
        if ((i2 & 1) != 0) {
            i = 0;
        }
        orionHeaderHelper.setVisibility(i);
    }

    void requestFocusOnHeader(@NotNull Function0<Unit> onFocusTask);

    void setTitle(@NotNull String text);

    void setVisibility(int viewVisibility);
}
