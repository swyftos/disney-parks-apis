package com.disney.wdpro.photopasslib.common.ui;

import androidx.compose.ui.graphics.i0;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import x3.h;
import x3.v;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0014\b\u0007\u0018\u00002\u00020\u0001BM\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0001\u0010\t\u001a\u00020\b\u0012\b\b\u0002\u0010\n\u001a\u00020\u0004\u0012\b\b\u0002\u0010\f\u001a\u00020\u000b\u0012\b\b\u0002\u0010\r\u001a\u00020\u000b¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u0013\u001a\u0004\b\u0016\u0010\u0015R\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\t\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u0017\u0010\n\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\n\u0010\u0013\u001a\u0004\b\u001a\u0010\u0015R\u0017\u0010\f\u001a\u00020\u000b8\u0006¢\u0006\f\n\u0004\b\f\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR\u0017\u0010\r\u001a\u00020\u000b8\u0006¢\u0006\f\n\u0004\b\r\u0010\u001b\u001a\u0004\b\u001e\u0010\u001d¨\u0006\u001f"}, d2 = {"Lcom/disney/wdpro/photopasslib/common/ui/TextWithIconProperties;", "", "", "text", "Landroidx/compose/ui/graphics/i0;", "textColor", "Lx3/v;", "textSize", "", "icon", "iconColor", "Lx3/h;", "iconSize", "spaceInBetween", "<init>", "(Ljava/lang/String;JJIJFFLkotlin/jvm/internal/DefaultConstructorMarker;)V", "Ljava/lang/String;", "getText", "()Ljava/lang/String;", "J", "getTextColor-0d7_KjU", "()J", "getTextSize-XSAIIZE", "I", "getIcon", "()I", "getIconColor-0d7_KjU", "F", "getIconSize-D9Ej5fM", "()F", "getSpaceInBetween-D9Ej5fM", "photopass_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nTextWithIcon.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TextWithIcon.kt\ncom/disney/wdpro/photopasslib/common/ui/TextWithIconProperties\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n*L\n1#1,48:1\n113#2:49\n113#2:50\n*S KotlinDebug\n*F\n+ 1 TextWithIcon.kt\ncom/disney/wdpro/photopasslib/common/ui/TextWithIconProperties\n*L\n45#1:49\n46#1:50\n*E\n"})
public final class TextWithIconProperties {
    public static final int $stable = 0;
    private final int icon;
    private final long iconColor;
    private final float iconSize;
    private final float spaceInBetween;

    @NotNull
    private final String text;
    private final long textColor;
    private final long textSize;

    public /* synthetic */ TextWithIconProperties(String str, long j, long j2, int i, long j3, float f, float f2, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, j, j2, i, j3, f, f2);
    }

    public final int getIcon() {
        return this.icon;
    }

    /* JADX INFO: renamed from: getIconColor-0d7_KjU, reason: not valid java name and from getter */
    public final long getIconColor() {
        return this.iconColor;
    }

    /* JADX INFO: renamed from: getIconSize-D9Ej5fM, reason: not valid java name and from getter */
    public final float getIconSize() {
        return this.iconSize;
    }

    /* JADX INFO: renamed from: getSpaceInBetween-D9Ej5fM, reason: not valid java name and from getter */
    public final float getSpaceInBetween() {
        return this.spaceInBetween;
    }

    @NotNull
    public final String getText() {
        return this.text;
    }

    /* JADX INFO: renamed from: getTextColor-0d7_KjU, reason: not valid java name and from getter */
    public final long getTextColor() {
        return this.textColor;
    }

    /* JADX INFO: renamed from: getTextSize-XSAIIZE, reason: not valid java name and from getter */
    public final long getTextSize() {
        return this.textSize;
    }

    private TextWithIconProperties(String str, long j, long j2, int i, long j3, float f, float f2) {
        Intrinsics.checkNotNullParameter(str, "text");
        this.text = str;
        this.textColor = j;
        this.textSize = j2;
        this.icon = i;
        this.iconColor = j3;
        this.iconSize = f;
        this.spaceInBetween = f2;
    }

    public /* synthetic */ TextWithIconProperties(String str, long j, long j2, int i, long j3, float f, float f2, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? "" : str, (i2 & 2) != 0 ? i0.b.j() : j, (i2 & 4) != 0 ? v.b.a() : j2, i, (i2 & 16) != 0 ? i0.b.j() : j3, (i2 & 32) != 0 ? h.h(16) : f, (i2 & 64) != 0 ? h.h(0) : f2, null);
    }
}
