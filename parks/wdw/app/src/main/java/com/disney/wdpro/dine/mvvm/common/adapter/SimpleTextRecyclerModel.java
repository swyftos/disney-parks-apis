package com.disney.wdpro.dine.mvvm.common.adapter;

import com.disney.wdpro.aligator.d;
import com.disney.wdpro.apcommerce.util.RecyclerViewConstants;
import com.disney.wdpro.commons.adapter.g;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes33.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b#\u0018\u00002\u00020\u0001Bw\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\b\u0002\u0010\t\u001a\u00020\b\u0012\b\b\u0002\u0010\u000b\u001a\u00020\n\u0012\n\b\u0003\u0010\f\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0003\u0010\r\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0003\u0010\u000e\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0003\u0010\u000f\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0003\u0010\u0010\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR\"\u0010\t\u001a\u00020\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\t\u0010\u001e\u001a\u0004\b\u001f\u0010 \"\u0004\b!\u0010\"R\"\u0010\u000b\u001a\u00020\n8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000b\u0010#\u001a\u0004\b$\u0010%\"\u0004\b&\u0010'R\u0019\u0010\f\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\f\u0010\u0018\u001a\u0004\b(\u0010\u001aR\u0019\u0010\r\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\r\u0010\u0018\u001a\u0004\b)\u0010\u001aR\u0019\u0010\u000e\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u0018\u001a\u0004\b*\u0010\u001aR\u0019\u0010\u000f\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0018\u001a\u0004\b+\u0010\u001aR\u0019\u0010\u0010\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0018\u001a\u0004\b,\u0010\u001a¨\u0006-"}, d2 = {"Lcom/disney/wdpro/dine/mvvm/common/adapter/SimpleTextRecyclerModel;", "Lcom/disney/wdpro/commons/adapter/g;", "", "text", "", "color", "", "textSize", "", "focusOnAccessibility", "Lcom/disney/wdpro/aligator/d;", "screenType", "marginTop", "marginBottom", "marginRight", "marginLeft", "textStyle", "<init>", "(Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Float;ZLcom/disney/wdpro/aligator/d;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;)V", "getViewType", "()I", "Ljava/lang/String;", "getText", "()Ljava/lang/String;", "Ljava/lang/Integer;", "getColor", "()Ljava/lang/Integer;", "Ljava/lang/Float;", "getTextSize", "()Ljava/lang/Float;", "Z", "getFocusOnAccessibility", "()Z", "setFocusOnAccessibility", "(Z)V", "Lcom/disney/wdpro/aligator/d;", "getScreenType", "()Lcom/disney/wdpro/aligator/d;", "setScreenType", "(Lcom/disney/wdpro/aligator/d;)V", "getMarginTop", "getMarginBottom", "getMarginRight", "getMarginLeft", "getTextStyle", "dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class SimpleTextRecyclerModel implements g {

    @Nullable
    private final Integer color;
    private boolean focusOnAccessibility;

    @Nullable
    private final Integer marginBottom;

    @Nullable
    private final Integer marginLeft;

    @Nullable
    private final Integer marginRight;

    @Nullable
    private final Integer marginTop;

    @NotNull
    private d screenType;

    @NotNull
    private final String text;

    @Nullable
    private final Float textSize;

    @Nullable
    private final Integer textStyle;

    public SimpleTextRecyclerModel(@NotNull String str, @Nullable Integer num, @Nullable Float f, boolean z, @NotNull d dVar, @Nullable Integer num2, @Nullable Integer num3, @Nullable Integer num4, @Nullable Integer num5, @Nullable Integer num6) {
        Intrinsics.checkNotNullParameter(str, "text");
        Intrinsics.checkNotNullParameter(dVar, "screenType");
        this.text = str;
        this.color = num;
        this.textSize = f;
        this.focusOnAccessibility = z;
        this.screenType = dVar;
        this.marginTop = num2;
        this.marginBottom = num3;
        this.marginRight = num4;
        this.marginLeft = num5;
        this.textStyle = num6;
    }

    @Nullable
    public final Integer getColor() {
        return this.color;
    }

    public final boolean getFocusOnAccessibility() {
        return this.focusOnAccessibility;
    }

    @Nullable
    public final Integer getMarginBottom() {
        return this.marginBottom;
    }

    @Nullable
    public final Integer getMarginLeft() {
        return this.marginLeft;
    }

    @Nullable
    public final Integer getMarginRight() {
        return this.marginRight;
    }

    @Nullable
    public final Integer getMarginTop() {
        return this.marginTop;
    }

    @NotNull
    public final d getScreenType() {
        return this.screenType;
    }

    @NotNull
    public final String getText() {
        return this.text;
    }

    @Nullable
    public final Float getTextSize() {
        return this.textSize;
    }

    @Nullable
    public final Integer getTextStyle() {
        return this.textStyle;
    }

    public int getViewType() {
        return 109;
    }

    public final void setFocusOnAccessibility(boolean z) {
        this.focusOnAccessibility = z;
    }

    public final void setScreenType(@NotNull d dVar) {
        Intrinsics.checkNotNullParameter(dVar, "<set-?>");
        this.screenType = dVar;
    }

    public /* synthetic */ SimpleTextRecyclerModel(String str, Integer num, Float f, boolean z, d dVar, Integer num2, Integer num3, Integer num4, Integer num5, Integer num6, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i & 2) != 0 ? null : num, (i & 4) != 0 ? null : f, (i & 8) != 0 ? false : z, (i & 16) != 0 ? d.STACK : dVar, (i & 32) != 0 ? null : num2, (i & 64) != 0 ? null : num3, (i & RecyclerViewConstants.SELECT_ALL_CHECKBOX_ITEM) != 0 ? null : num4, (i & 256) != 0 ? null : num5, (i & 512) != 0 ? null : num6);
    }
}
