package com.disney.wdpro.ma.orion.compose.ui.experiences.modify;

import androidx.compose.foundation.layout.p2;
import androidx.compose.foundation.layout.s2;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\t\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006R\u0014\u0010\u0007\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u0006R\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\fR\u0017\u0010\r\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\r\u0010\u0006\u001a\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0010\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0006\u001a\u0004\b\u0011\u0010\u000fR\u0014\u0010\u0013\u001a\u00020\u00128\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"Lcom/disney/wdpro/ma/orion/compose/ui/experiences/modify/OrionActionItemComposableDefaults;", "", "<init>", "()V", "Lx3/h;", "ActionItemHorizontalPadding", "F", "ActionItemVerticalPadding", "Landroidx/compose/foundation/layout/s2;", "ContentPadding", "Landroidx/compose/foundation/layout/s2;", "getContentPadding", "()Landroidx/compose/foundation/layout/s2;", "ActionItemCornerRadius", "getActionItemCornerRadius-D9Ej5fM", "()F", "ActionItemStrokeWidth", "getActionItemStrokeWidth-D9Ej5fM", "", "debounceDelay", "J", "orion-compose-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nOrionActionItemComposable.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OrionActionItemComposable.kt\ncom/disney/wdpro/ma/orion/compose/ui/experiences/modify/OrionActionItemComposableDefaults\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n*L\n1#1,214:1\n113#2:215\n113#2:216\n113#2:217\n113#2:218\n*S KotlinDebug\n*F\n+ 1 OrionActionItemComposable.kt\ncom/disney/wdpro/ma/orion/compose/ui/experiences/modify/OrionActionItemComposableDefaults\n*L\n199#1:215\n200#1:216\n209#1:217\n210#1:218\n*E\n"})
public final class OrionActionItemComposableDefaults {
    public static final int $stable = 0;
    private static final float ActionItemCornerRadius;
    private static final float ActionItemHorizontalPadding;
    private static final float ActionItemStrokeWidth;
    private static final float ActionItemVerticalPadding;

    @NotNull
    private static final s2 ContentPadding;

    @NotNull
    public static final OrionActionItemComposableDefaults INSTANCE = new OrionActionItemComposableDefaults();
    public static final long debounceDelay = 1000;

    static {
        float fH = x3.h.h(16);
        ActionItemHorizontalPadding = fH;
        float fH2 = x3.h.h(10);
        ActionItemVerticalPadding = fH2;
        ContentPadding = p2.h(fH, fH2, fH, fH2);
        ActionItemCornerRadius = x3.h.h(6);
        ActionItemStrokeWidth = x3.h.h(2);
    }

    private OrionActionItemComposableDefaults() {
    }

    /* JADX INFO: renamed from: getActionItemCornerRadius-D9Ej5fM, reason: not valid java name */
    public final float m281getActionItemCornerRadiusD9Ej5fM() {
        return ActionItemCornerRadius;
    }

    /* JADX INFO: renamed from: getActionItemStrokeWidth-D9Ej5fM, reason: not valid java name */
    public final float m282getActionItemStrokeWidthD9Ej5fM() {
        return ActionItemStrokeWidth;
    }

    @NotNull
    public final s2 getContentPadding() {
        return ContentPadding;
    }
}
