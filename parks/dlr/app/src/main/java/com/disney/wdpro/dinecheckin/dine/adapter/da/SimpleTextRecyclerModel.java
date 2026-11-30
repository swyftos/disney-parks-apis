package com.disney.wdpro.dinecheckin.dine.adapter.da;

import com.disney.wdpro.commons.adapter.g;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0014\b\u0007\u0018\u00002\u00020\u0001B1\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\b\u0002\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\f\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\f\u0010\rR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\"\u0010\t\u001a\u00020\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\t\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001b¨\u0006\u001c"}, d2 = {"Lcom/disney/wdpro/dinecheckin/dine/adapter/da/SimpleTextRecyclerModel;", "Lcom/disney/wdpro/commons/adapter/g;", "", "text", "", "color", "", "textSize", "", "focusOnAccessibility", "<init>", "(Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Float;Z)V", "getViewType", "()I", "Ljava/lang/String;", "getText", "()Ljava/lang/String;", "Ljava/lang/Integer;", "getColor", "()Ljava/lang/Integer;", "Ljava/lang/Float;", "getTextSize", "()Ljava/lang/Float;", "Z", "getFocusOnAccessibility", "()Z", "setFocusOnAccessibility", "(Z)V", "dinecheckin_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class SimpleTextRecyclerModel implements g {
    public static final int $stable = 8;

    @Nullable
    private final Integer color;
    private boolean focusOnAccessibility;

    @NotNull
    private final String text;

    @Nullable
    private final Float textSize;

    public SimpleTextRecyclerModel(@NotNull String str, @Nullable Integer num, @Nullable Float f, boolean z) {
        Intrinsics.checkNotNullParameter(str, "text");
        this.text = str;
        this.color = num;
        this.textSize = f;
        this.focusOnAccessibility = z;
    }

    @Nullable
    public final Integer getColor() {
        return this.color;
    }

    public final boolean getFocusOnAccessibility() {
        return this.focusOnAccessibility;
    }

    @NotNull
    public final String getText() {
        return this.text;
    }

    @Nullable
    public final Float getTextSize() {
        return this.textSize;
    }

    public int getViewType() {
        return 2006;
    }

    public final void setFocusOnAccessibility(boolean z) {
        this.focusOnAccessibility = z;
    }

    public /* synthetic */ SimpleTextRecyclerModel(String str, Integer num, Float f, boolean z, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i & 2) != 0 ? null : num, (i & 4) != 0 ? null : f, (i & 8) != 0 ? false : z);
    }
}
