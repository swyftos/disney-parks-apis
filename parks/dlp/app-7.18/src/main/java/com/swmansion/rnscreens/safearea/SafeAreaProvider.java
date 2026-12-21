package com.swmansion.rnscreens.safearea;

import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes4.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0010\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\b\u0010\u0007\u001a\u00020\bH&¨\u0006\t"}, d2 = {"Lcom/swmansion/rnscreens/safearea/SafeAreaProvider;", "", "setOnInterfaceInsetsChangeListener", "", "listener", "Lcom/swmansion/rnscreens/safearea/SafeAreaView;", "removeOnInterfaceInsetsChangeListener", "getInterfaceInsets", "Lcom/swmansion/rnscreens/safearea/EdgeInsets;", "react-native-screens_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public interface SafeAreaProvider {
    @NotNull
    EdgeInsets getInterfaceInsets();

    void removeOnInterfaceInsetsChangeListener(@NotNull SafeAreaView listener);

    void setOnInterfaceInsetsChangeListener(@NotNull SafeAreaView listener);
}
