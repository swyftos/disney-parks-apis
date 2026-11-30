package com.disney.wdpro.eservices_ui.resort.self_encode.presentation.base;

import com.disney.wdpro.commons.viewmodels.b;
import com.disney.wdpro.eservices_ui.resort.self_encode.di.SelfEncodeComponent;
import com.disney.wdpro.eservices_ui.resort.self_encode.di.SelfEncodeComponentProvider;
import com.disney.wdpro.eservices_ui.resort.self_encode.presentation.detail.SelfEncodeViewModel;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\b&\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0006\u0010\u0004R\"\u0010\b\u001a\u00020\u00078\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"Lcom/disney/wdpro/eservices_ui/resort/self_encode/presentation/base/SelfEncodeBaseFragment;", "Lcom/disney/wdpro/commons/viewmodels/b;", "Lcom/disney/wdpro/eservices_ui/resort/self_encode/presentation/detail/SelfEncodeViewModel;", "<init>", "()V", "", "injectThis", "Lcom/disney/wdpro/eservices_ui/resort/self_encode/di/SelfEncodeComponent;", "selfEncodeComponent", "Lcom/disney/wdpro/eservices_ui/resort/self_encode/di/SelfEncodeComponent;", "getSelfEncodeComponent", "()Lcom/disney/wdpro/eservices_ui/resort/self_encode/di/SelfEncodeComponent;", "setSelfEncodeComponent", "(Lcom/disney/wdpro/eservices_ui/resort/self_encode/di/SelfEncodeComponent;)V", "resort-ui_keyRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
public abstract class SelfEncodeBaseFragment extends b<SelfEncodeViewModel> {
    public SelfEncodeComponent selfEncodeComponent;

    @NotNull
    public final SelfEncodeComponent getSelfEncodeComponent() {
        SelfEncodeComponent selfEncodeComponent = this.selfEncodeComponent;
        if (selfEncodeComponent != null) {
            return selfEncodeComponent;
        }
        Intrinsics.throwUninitializedPropertyAccessException("selfEncodeComponent");
        return null;
    }

    public void injectThis() {
        Object applicationContext = requireContext().getApplicationContext();
        Intrinsics.checkNotNull(applicationContext, "null cannot be cast to non-null type com.disney.wdpro.eservices_ui.resort.self_encode.di.SelfEncodeComponentProvider");
        setSelfEncodeComponent(((SelfEncodeComponentProvider) applicationContext).getResortSelfEncodeComponent());
        getSelfEncodeComponent().inject(this);
    }

    public final void setSelfEncodeComponent(@NotNull SelfEncodeComponent selfEncodeComponent) {
        Intrinsics.checkNotNullParameter(selfEncodeComponent, "<set-?>");
        this.selfEncodeComponent = selfEncodeComponent;
    }
}
