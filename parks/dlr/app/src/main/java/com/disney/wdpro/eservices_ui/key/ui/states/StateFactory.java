package com.disney.wdpro.eservices_ui.key.ui.states;

import com.disney.wdpro.eservices_ui.key.dto.theming.Theme;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t¨\u0006\n"}, d2 = {"Lcom/disney/wdpro/eservices_ui/key/ui/states/StateFactory;", "", "<init>", "()V", "createState", "Lcom/disney/wdpro/eservices_ui/key/ui/states/GenericState;", "name", "", "gradient", "Lcom/disney/wdpro/eservices_ui/key/dto/theming/Theme$Gradient;", "resort-key_keyRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class StateFactory {

    @NotNull
    public static final StateFactory INSTANCE = new StateFactory();

    private StateFactory() {
    }

    @NotNull
    public final GenericState createState(@NotNull String name, @NotNull Theme.Gradient gradient) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(gradient, "gradient");
        return new GenericState(name, gradient.getInnerColor(), gradient.getOuterColor());
    }
}
