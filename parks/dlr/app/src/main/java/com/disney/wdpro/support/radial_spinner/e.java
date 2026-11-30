package com.disney.wdpro.support.radial_spinner;

import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes26.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\u001a\u000f\u0010\u0001\u001a\u00020\u0000H\u0000¢\u0006\u0004\b\u0001\u0010\u0002\"\u0014\u0010\u0004\u001a\u00020\u00038\u0000X\u0080T¢\u0006\u0006\n\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"", "a", "()V", "", "VISTA_RADIAL_LOADER_CONFIGURE_WHILE_ANIMATING_MESSAGE", "Ljava/lang/String;", "disney-support-lib_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
public final class e {

    @NotNull
    public static final String VISTA_RADIAL_LOADER_CONFIGURE_WHILE_ANIMATING_MESSAGE = "Attempt to configure while animating: ignored";

    public static final void a() {
        new IllegalStateException(VISTA_RADIAL_LOADER_CONFIGURE_WHILE_ANIMATING_MESSAGE);
    }
}
