package com.cisa;

import java.util.HashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes2.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010%\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010$\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00010\bJ\u0016\u0010\t\u001a\u00020\u00002\u0006\u0010\n\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\u0001R\u001a\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00010\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\f"}, d2 = {"Lcom/cisa/ConstantsBuilder;", "", "<init>", "()V", "constants", "", "", "build", "", "add", "jsConstantName", "value", "dlp-mobile_react-native-cisa_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class ConstantsBuilder {
    private final Map constants = new HashMap();

    @NotNull
    public final Map<String, Object> build() {
        return this.constants;
    }

    @NotNull
    public final ConstantsBuilder add(@NotNull String jsConstantName, @NotNull Object value) {
        Intrinsics.checkNotNullParameter(jsConstantName, "jsConstantName");
        Intrinsics.checkNotNullParameter(value, "value");
        this.constants.put(jsConstantName, BridgeUtilities.INSTANCE.toJSValue(value));
        return this;
    }
}
