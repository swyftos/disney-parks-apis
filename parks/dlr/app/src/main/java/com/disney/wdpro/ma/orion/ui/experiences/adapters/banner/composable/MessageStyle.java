package com.disney.wdpro.ma.orion.ui.experiences.adapters.banner.composable;

import com.disney.wdpro.ma.jetpack.compose.ui.theme.hyperion.MAHyperionColors;
import com.disney.wdpro.ma.jetpack.compose.ui.theme.hyperion.MAHyperionTypography;
import j3.g3;
import j3.p2;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import n3.m;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0011\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u000e\b\u0087\b\u0018\u00002\u00020\u0001B[\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0004\u0012\b\b\u0002\u0010\b\u001a\u00020\u0004\u0012\b\b\u0002\u0010\t\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0011\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0013\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u0013\u0010\u0012J\u0010\u0010\u0014\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u0014\u0010\u0012J\u0010\u0010\u0015\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u0015\u0010\u0012J\u0010\u0010\u0016\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u0016\u0010\u0012J\u0012\u0010\u0017\u001a\u0004\u0018\u00010\nHÆ\u0003¢\u0006\u0004\b\u0017\u0010\u0018J\u0012\u0010\u0019\u001a\u0004\u0018\u00010\nHÆ\u0003¢\u0006\u0004\b\u0019\u0010\u0018Jd\u0010\u001a\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00042\b\b\u0002\u0010\b\u001a\u00020\u00042\b\b\u0002\u0010\t\u001a\u00020\u00042\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\nHÆ\u0001¢\u0006\u0004\b\u001a\u0010\u001bJ\u0010\u0010\u001d\u001a\u00020\u001cHÖ\u0001¢\u0006\u0004\b\u001d\u0010\u001eJ\u0010\u0010\u001f\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u001f\u0010 J\u001a\u0010#\u001a\u00020\"2\b\u0010!\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b#\u0010$R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010%\u001a\u0004\b&\u0010\u0010R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010'\u001a\u0004\b(\u0010\u0012R\u0017\u0010\u0006\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0006\u0010'\u001a\u0004\b)\u0010\u0012R\u0017\u0010\u0007\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0007\u0010'\u001a\u0004\b*\u0010\u0012R\u0017\u0010\b\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\b\u0010'\u001a\u0004\b+\u0010\u0012R\u0017\u0010\t\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\t\u0010'\u001a\u0004\b,\u0010\u0012R\u0019\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0006¢\u0006\f\n\u0004\b\u000b\u0010-\u001a\u0004\b.\u0010\u0018R\u0019\u0010\f\u001a\u0004\u0018\u00010\n8\u0006¢\u0006\f\n\u0004\b\f\u0010-\u001a\u0004\b/\u0010\u0018¨\u00060"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/experiences/adapters/banner/composable/MessageStyle;", "", "Lj3/g3;", "titleStyle", "Lj3/p2;", "subTitleStyle", "annotatedMessageStyle", "spanStyle", "spanStyle2", "spanSubTitleStyle", "", "titleLineHeight", "subTitleLineHeight", "<init>", "(Lj3/g3;Lj3/p2;Lj3/p2;Lj3/p2;Lj3/p2;Lj3/p2;Ljava/lang/Integer;Ljava/lang/Integer;)V", "component1", "()Lj3/g3;", "component2", "()Lj3/p2;", "component3", "component4", "component5", "component6", "component7", "()Ljava/lang/Integer;", "component8", "copy", "(Lj3/g3;Lj3/p2;Lj3/p2;Lj3/p2;Lj3/p2;Lj3/p2;Ljava/lang/Integer;Ljava/lang/Integer;)Lcom/disney/wdpro/ma/orion/ui/experiences/adapters/banner/composable/MessageStyle;", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lj3/g3;", "getTitleStyle", "Lj3/p2;", "getSubTitleStyle", "getAnnotatedMessageStyle", "getSpanStyle", "getSpanStyle2", "getSpanSubTitleStyle", "Ljava/lang/Integer;", "getTitleLineHeight", "getSubTitleLineHeight", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class MessageStyle {
    public static final int $stable = 0;

    @NotNull
    private final p2 annotatedMessageStyle;

    @NotNull
    private final p2 spanStyle;

    @NotNull
    private final p2 spanStyle2;

    @NotNull
    private final p2 spanSubTitleStyle;

    @Nullable
    private final Integer subTitleLineHeight;

    @NotNull
    private final p2 subTitleStyle;

    @Nullable
    private final Integer titleLineHeight;

    @NotNull
    private final g3 titleStyle;

    public MessageStyle() {
        this(null, null, null, null, null, null, null, null, 255, null);
    }

    public static /* synthetic */ MessageStyle copy$default(MessageStyle messageStyle, g3 g3Var, p2 p2Var, p2 p2Var2, p2 p2Var3, p2 p2Var4, p2 p2Var5, Integer num, Integer num2, int i, Object obj) {
        if ((i & 1) != 0) {
            g3Var = messageStyle.titleStyle;
        }
        if ((i & 2) != 0) {
            p2Var = messageStyle.subTitleStyle;
        }
        if ((i & 4) != 0) {
            p2Var2 = messageStyle.annotatedMessageStyle;
        }
        if ((i & 8) != 0) {
            p2Var3 = messageStyle.spanStyle;
        }
        if ((i & 16) != 0) {
            p2Var4 = messageStyle.spanStyle2;
        }
        if ((i & 32) != 0) {
            p2Var5 = messageStyle.spanSubTitleStyle;
        }
        if ((i & 64) != 0) {
            num = messageStyle.titleLineHeight;
        }
        if ((i & 128) != 0) {
            num2 = messageStyle.subTitleLineHeight;
        }
        Integer num3 = num;
        Integer num4 = num2;
        p2 p2Var6 = p2Var4;
        p2 p2Var7 = p2Var5;
        return messageStyle.copy(g3Var, p2Var, p2Var2, p2Var3, p2Var6, p2Var7, num3, num4);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final g3 getTitleStyle() {
        return this.titleStyle;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final p2 getSubTitleStyle() {
        return this.subTitleStyle;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final p2 getAnnotatedMessageStyle() {
        return this.annotatedMessageStyle;
    }

    @NotNull
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final p2 getSpanStyle() {
        return this.spanStyle;
    }

    @NotNull
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final p2 getSpanStyle2() {
        return this.spanStyle2;
    }

    @NotNull
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final p2 getSpanSubTitleStyle() {
        return this.spanSubTitleStyle;
    }

    @Nullable
    /* JADX INFO: renamed from: component7, reason: from getter */
    public final Integer getTitleLineHeight() {
        return this.titleLineHeight;
    }

    @Nullable
    /* JADX INFO: renamed from: component8, reason: from getter */
    public final Integer getSubTitleLineHeight() {
        return this.subTitleLineHeight;
    }

    @NotNull
    public final MessageStyle copy(@NotNull g3 titleStyle, @NotNull p2 subTitleStyle, @NotNull p2 annotatedMessageStyle, @NotNull p2 spanStyle, @NotNull p2 spanStyle2, @NotNull p2 spanSubTitleStyle, @Nullable Integer titleLineHeight, @Nullable Integer subTitleLineHeight) {
        Intrinsics.checkNotNullParameter(titleStyle, "titleStyle");
        Intrinsics.checkNotNullParameter(subTitleStyle, "subTitleStyle");
        Intrinsics.checkNotNullParameter(annotatedMessageStyle, "annotatedMessageStyle");
        Intrinsics.checkNotNullParameter(spanStyle, "spanStyle");
        Intrinsics.checkNotNullParameter(spanStyle2, "spanStyle2");
        Intrinsics.checkNotNullParameter(spanSubTitleStyle, "spanSubTitleStyle");
        return new MessageStyle(titleStyle, subTitleStyle, annotatedMessageStyle, spanStyle, spanStyle2, spanSubTitleStyle, titleLineHeight, subTitleLineHeight);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MessageStyle)) {
            return false;
        }
        MessageStyle messageStyle = (MessageStyle) other;
        return Intrinsics.areEqual(this.titleStyle, messageStyle.titleStyle) && Intrinsics.areEqual(this.subTitleStyle, messageStyle.subTitleStyle) && Intrinsics.areEqual(this.annotatedMessageStyle, messageStyle.annotatedMessageStyle) && Intrinsics.areEqual(this.spanStyle, messageStyle.spanStyle) && Intrinsics.areEqual(this.spanStyle2, messageStyle.spanStyle2) && Intrinsics.areEqual(this.spanSubTitleStyle, messageStyle.spanSubTitleStyle) && Intrinsics.areEqual(this.titleLineHeight, messageStyle.titleLineHeight) && Intrinsics.areEqual(this.subTitleLineHeight, messageStyle.subTitleLineHeight);
    }

    @NotNull
    public final p2 getAnnotatedMessageStyle() {
        return this.annotatedMessageStyle;
    }

    @NotNull
    public final p2 getSpanStyle() {
        return this.spanStyle;
    }

    @NotNull
    public final p2 getSpanStyle2() {
        return this.spanStyle2;
    }

    @NotNull
    public final p2 getSpanSubTitleStyle() {
        return this.spanSubTitleStyle;
    }

    @Nullable
    public final Integer getSubTitleLineHeight() {
        return this.subTitleLineHeight;
    }

    @NotNull
    public final p2 getSubTitleStyle() {
        return this.subTitleStyle;
    }

    @Nullable
    public final Integer getTitleLineHeight() {
        return this.titleLineHeight;
    }

    @NotNull
    public final g3 getTitleStyle() {
        return this.titleStyle;
    }

    public int hashCode() {
        int iHashCode = ((((((((((this.titleStyle.hashCode() * 31) + this.subTitleStyle.hashCode()) * 31) + this.annotatedMessageStyle.hashCode()) * 31) + this.spanStyle.hashCode()) * 31) + this.spanStyle2.hashCode()) * 31) + this.spanSubTitleStyle.hashCode()) * 31;
        Integer num = this.titleLineHeight;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.subTitleLineHeight;
        return iHashCode2 + (num2 != null ? num2.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "MessageStyle(titleStyle=" + this.titleStyle + ", subTitleStyle=" + this.subTitleStyle + ", annotatedMessageStyle=" + this.annotatedMessageStyle + ", spanStyle=" + this.spanStyle + ", spanStyle2=" + this.spanStyle2 + ", spanSubTitleStyle=" + this.spanSubTitleStyle + ", titleLineHeight=" + this.titleLineHeight + ", subTitleLineHeight=" + this.subTitleLineHeight + ")";
    }

    public MessageStyle(@NotNull g3 g3Var, @NotNull p2 p2Var, @NotNull p2 p2Var2, @NotNull p2 p2Var3, @NotNull p2 p2Var4, @NotNull p2 p2Var5, @Nullable Integer num, @Nullable Integer num2) {
        Intrinsics.checkNotNullParameter(g3Var, "titleStyle");
        Intrinsics.checkNotNullParameter(p2Var, "subTitleStyle");
        Intrinsics.checkNotNullParameter(p2Var2, "annotatedMessageStyle");
        Intrinsics.checkNotNullParameter(p2Var3, "spanStyle");
        Intrinsics.checkNotNullParameter(p2Var4, "spanStyle2");
        Intrinsics.checkNotNullParameter(p2Var5, "spanSubTitleStyle");
        this.titleStyle = g3Var;
        this.subTitleStyle = p2Var;
        this.annotatedMessageStyle = p2Var2;
        this.spanStyle = p2Var3;
        this.spanStyle2 = p2Var4;
        this.spanSubTitleStyle = p2Var5;
        this.titleLineHeight = num;
        this.subTitleLineHeight = num2;
    }

    public /* synthetic */ MessageStyle(g3 g3Var, p2 p2Var, p2 p2Var2, p2 p2Var3, p2 p2Var4, p2 p2Var5, Integer num, Integer num2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? MAHyperionTypography.Companion.getTextStyle-XO-JAsU$default(MAHyperionTypography.Companion, MAHyperionTypography.HyperionFontWeight.HEAVY_700, 16, MAHyperionColors.INSTANCE.getBlue().getColor700-0d7_KjU(), (m) null, 24, 8, (Object) null) : g3Var, (i & 2) != 0 ? MAHyperionTypography.Companion.getSpanStyle-9LQNqLg$default(MAHyperionTypography.Companion, MAHyperionTypography.HyperionFontWeight.ROMAN_400, 12, MAHyperionColors.INSTANCE.getBlue().getColor700-0d7_KjU(), (m) null, 8, (Object) null) : p2Var, (i & 4) != 0 ? MAHyperionTypography.Companion.getSpanStyle-9LQNqLg$default(MAHyperionTypography.Companion, MAHyperionTypography.HyperionFontWeight.ROMAN_400, 14, MAHyperionColors.INSTANCE.getSlate().getColor900-0d7_KjU(), (m) null, 8, (Object) null) : p2Var2, (i & 8) != 0 ? MAHyperionTypography.Companion.getSpanStyle-9LQNqLg$default(MAHyperionTypography.Companion, MAHyperionTypography.HyperionFontWeight.ROMAN_400, 14, MAHyperionColors.INSTANCE.getSlate().getColor900-0d7_KjU(), (m) null, 8, (Object) null) : p2Var3, (i & 16) != 0 ? MAHyperionTypography.Companion.getSpanStyle-9LQNqLg$default(MAHyperionTypography.Companion, MAHyperionTypography.HyperionFontWeight.ROMAN_400, 14, MAHyperionColors.INSTANCE.getSlate().getColor900-0d7_KjU(), (m) null, 8, (Object) null) : p2Var4, (i & 32) != 0 ? MAHyperionTypography.Companion.getSpanStyle-9LQNqLg$default(MAHyperionTypography.Companion, MAHyperionTypography.HyperionFontWeight.HEAVY_700, 12, MAHyperionColors.INSTANCE.getBlue().getColor900-0d7_KjU(), (m) null, 8, (Object) null) : p2Var5, (i & 64) != 0 ? null : num, (i & 128) != 0 ? null : num2);
    }
}
