package com.disney.wdpro.eservices_ui.key.ui.states;

import android.graphics.Color;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u0003\b&\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\b\u0010\n\u001a\u00020\fH&J\b\u0010\u000b\u001a\u00020\fH&J\u0012\u0010\r\u001a\u00020\f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0003H\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\t¨\u0006\u000f"}, d2 = {"Lcom/disney/wdpro/eservices_ui/key/ui/states/State;", "", "stateName", "", "innerColor", "outerColor", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getStateName", "()Ljava/lang/String;", "getInnerColor", "getOuterColor", "", "parseColor", "color", "resort-key_keyRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
public abstract class State {

    @Nullable
    private final String innerColor;

    @Nullable
    private final String outerColor;

    @NotNull
    private final String stateName;

    public State(@NotNull String str, @Nullable String str2, @Nullable String str3) {
        Intrinsics.checkNotNullParameter(str, "stateName");
        this.stateName = str;
        this.innerColor = str2;
        this.outerColor = str3;
    }

    public abstract int getInnerColor();

    @Nullable
    public final String getInnerColor() {
        return this.innerColor;
    }

    public abstract int getOuterColor();

    @Nullable
    public final String getOuterColor() {
        return this.outerColor;
    }

    @NotNull
    public final String getStateName() {
        return this.stateName;
    }

    protected final int parseColor(@Nullable String color) {
        try {
            return Color.parseColor(color);
        } catch (IllegalStateException unused) {
            return 0;
        }
    }
}
