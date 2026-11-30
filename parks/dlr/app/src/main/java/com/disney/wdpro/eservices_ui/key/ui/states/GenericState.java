package com.disney.wdpro.eservices_ui.key.ui.states;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\b\u0010\b\u001a\u00020\tH\u0016J\b\u0010\n\u001a\u00020\tH\u0016¨\u0006\u000b"}, d2 = {"Lcom/disney/wdpro/eservices_ui/key/ui/states/GenericState;", "Lcom/disney/wdpro/eservices_ui/key/ui/states/State;", "stateName", "", "innerColor", "outerColor", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getInnerColor", "", "getOuterColor", "resort-key_keyRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class GenericState extends State {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GenericState(@NotNull String str, @Nullable String str2, @Nullable String str3) {
        super(str, str2, str3);
        Intrinsics.checkNotNullParameter(str, "stateName");
    }

    @Override // com.disney.wdpro.eservices_ui.key.ui.states.State
    public int getInnerColor() {
        return parseColor(getInnerColor());
    }

    @Override // com.disney.wdpro.eservices_ui.key.ui.states.State
    public int getOuterColor() {
        return parseColor(getOuterColor());
    }
}
