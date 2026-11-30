package com.disney.wdpro.photopasslib.gallery.detail.ui;

import androidx.lifecycle.r1;
import com.disney.wdpro.photopasslib.gallery.ui.model.UIDisplayState;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.flow.StateFlow;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0003J\u0015\u0010\b\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\f\u001a\u00020\u00042\b\u0010\u000b\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\f\u0010\rJ\u0015\u0010\u0010\u001a\u00020\u00042\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0010\u0010\u0011R\u001a\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00130\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R\u001d\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00130\u00168\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001a¨\u0006\u001b"}, d2 = {"Lcom/disney/wdpro/photopasslib/gallery/detail/ui/DetailFragmentViewModel;", "Landroidx/lifecycle/r1;", "<init>", "()V", "", "toggleFooterVisibility", "", "isVisible", "setDetailsCtasVisible", "(Z)V", "Landroidx/work/s0$c;", "state", "setDownloadState", "(Landroidx/work/s0$c;)V", "", "progress", "setDownloadProgress", "(I)V", "Lzm0/d0;", "Lcom/disney/wdpro/photopasslib/gallery/ui/model/UIDisplayState;", "_uiDisplayState", "Lzm0/d0;", "Lkotlinx/coroutines/flow/StateFlow;", "uiDisplayState", "Lkotlinx/coroutines/flow/StateFlow;", "getUiDisplayState", "()Lkotlinx/coroutines/flow/StateFlow;", "photopass_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nDetailFragmentViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DetailFragmentViewModel.kt\ncom/disney/wdpro/photopasslib/gallery/detail/ui/DetailFragmentViewModel\n+ 2 StateFlow.kt\nkotlinx/coroutines/flow/StateFlowKt\n*L\n1#1,38:1\n230#2,5:39\n230#2,5:44\n230#2,5:49\n*S KotlinDebug\n*F\n+ 1 DetailFragmentViewModel.kt\ncom/disney/wdpro/photopasslib/gallery/detail/ui/DetailFragmentViewModel\n*L\n23#1:39,5\n27#1:44,5\n31#1:49,5\n*E\n"})
public final class DetailFragmentViewModel extends r1 {
    public static final int $stable = 8;

    @NotNull
    private final zm0.d0<UIDisplayState> _uiDisplayState;

    @NotNull
    private final StateFlow<UIDisplayState> uiDisplayState;

    @Inject
    public DetailFragmentViewModel() {
        zm0.d0<UIDisplayState> d0VarA = zm0.s0.a(new UIDisplayState(false, null, 0, 7, null));
        this._uiDisplayState = d0VarA;
        this.uiDisplayState = zm0.k.c(d0VarA);
    }

    @NotNull
    public final StateFlow<UIDisplayState> getUiDisplayState() {
        return this.uiDisplayState;
    }

    public final void setDetailsCtasVisible(boolean isVisible) {
        zm0.d0<UIDisplayState> d0Var = this._uiDisplayState;
        while (true) {
            Object value = d0Var.getValue();
            boolean z = isVisible;
            if (d0Var.b(value, UIDisplayState.copy$default((UIDisplayState) value, z, null, 0, 6, null))) {
                return;
            } else {
                isVisible = z;
            }
        }
    }

    public final void setDownloadProgress(int progress) {
        zm0.d0<UIDisplayState> d0Var = this._uiDisplayState;
        d0Var.setValue(UIDisplayState.copy$default((UIDisplayState) d0Var.getValue(), false, null, progress, 3, null));
    }

    public final void setDownloadState(@Nullable androidx.work.s0.c state) {
        zm0.d0<UIDisplayState> d0Var = this._uiDisplayState;
        while (true) {
            Object value = d0Var.getValue();
            androidx.work.s0.c cVar = state;
            if (d0Var.b(value, UIDisplayState.copy$default((UIDisplayState) value, false, cVar, 0, 5, null))) {
                return;
            } else {
                state = cVar;
            }
        }
    }

    public final void toggleFooterVisibility() {
        Object value;
        UIDisplayState uIDisplayState;
        zm0.d0<UIDisplayState> d0Var = this._uiDisplayState;
        do {
            value = d0Var.getValue();
            uIDisplayState = (UIDisplayState) value;
        } while (!d0Var.b(value, UIDisplayState.copy$default(uIDisplayState, !uIDisplayState.getDetailCtasVisible(), null, 0, 6, null)));
    }
}
