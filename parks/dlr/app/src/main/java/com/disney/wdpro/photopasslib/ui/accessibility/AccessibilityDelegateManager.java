package com.disney.wdpro.photopasslib.ui.accessibility;

import android.view.View;
import com.google.common.base.y;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import y4.j;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u000b\n\u0002\u0010%\n\u0002\b\n\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\t\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\t\u0010\bJ\u0017\u0010\n\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\n\u0010\bJ\u0017\u0010\u000b\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u000b\u0010\bJ\u0017\u0010\f\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\f\u0010\bJ\u0017\u0010\r\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\r\u0010\bJ\u0017\u0010\u000e\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u000e\u0010\bJ\u001f\u0010\u0011\u001a\u00020\u00062\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u001d\u0010\u0017\u001a\u00020\u00062\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u0015¢\u0006\u0004\b\u0017\u0010\u0018J\u001d\u0010\u0019\u001a\u00020\u00062\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u0015¢\u0006\u0004\b\u0019\u0010\u0018J\u0015\u0010\u001c\u001a\u00020\u00062\u0006\u0010\u001b\u001a\u00020\u001a¢\u0006\u0004\b\u001c\u0010\u001dJ\u0015\u0010\u001f\u001a\u00020\u00062\u0006\u0010\u001e\u001a\u00020\u001a¢\u0006\u0004\b\u001f\u0010\u001dJ\u0017\u0010!\u001a\u00020\u00062\b\u0010 \u001a\u0004\u0018\u00010\u001a¢\u0006\u0004\b!\u0010\"J\u0017\u0010$\u001a\u00020\u00062\b\u0010#\u001a\u0004\u0018\u00010\u0015¢\u0006\u0004\b$\u0010%R \u0010'\u001a\u000e\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u00150&8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b'\u0010(R \u0010)\u001a\u000e\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u00150&8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b)\u0010(R$\u0010*\u001a\u0004\u0018\u00010\u00158\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b*\u0010+\u001a\u0004\b,\u0010-\"\u0004\b.\u0010%R\u0018\u0010\u001b\u001a\u0004\u0018\u00010\u001a8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001b\u0010/R\u0018\u0010\u001e\u001a\u0004\u0018\u00010\u001a8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001e\u0010/R\u0018\u0010 \u001a\u0004\u0018\u00010\u001a8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b \u0010/R\u0018\u0010#\u001a\u0004\u0018\u00010\u00158\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b#\u0010+¨\u00060"}, d2 = {"Lcom/disney/wdpro/photopasslib/ui/accessibility/AccessibilityDelegateManager;", "Landroidx/core/view/a;", "<init>", "()V", "Ly4/j;", "info", "", "configureActionsAdded", "(Ly4/j;)V", "configureActionsRemoved", "configureTextForAccessibilityInitialization", "configureNodeIsEnable", "configureNodeIsCheckable", "configureNodeIsClickable", "configureClassName", "Landroid/view/View;", "host", "onInitializeAccessibilityNodeInfo", "(Landroid/view/View;Ly4/j;)V", "", "actionID", "", "label", "addAction", "(ILjava/lang/String;)V", "removeAction", "", "isEnable", "setIsEnable", "(Z)V", "isCheckable", "setIsCheckable", "clickable", "setClickable", "(Ljava/lang/Boolean;)V", "className", "setClassName", "(Ljava/lang/String;)V", "", "addedActions", "Ljava/util/Map;", "removedActions", "onInitializeNodeInfoText", "Ljava/lang/String;", "getOnInitializeNodeInfoText", "()Ljava/lang/String;", "setOnInitializeNodeInfoText", "Ljava/lang/Boolean;", "photopass_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class AccessibilityDelegateManager extends androidx.core.view.a {
    public static final int $stable = 8;

    @Nullable
    private String className;

    @Nullable
    private Boolean clickable;

    @Nullable
    private Boolean isCheckable;

    @Nullable
    private Boolean isEnable;

    @Nullable
    private String onInitializeNodeInfoText;

    @NotNull
    private final Map<Integer, String> addedActions = new HashMap();

    @NotNull
    private final Map<Integer, String> removedActions = new HashMap();

    private final void configureActionsAdded(j info) {
        Iterator<Integer> it = this.addedActions.keySet().iterator();
        while (it.hasNext()) {
            int iIntValue = it.next().intValue();
            info.b(new j.a(iIntValue, this.addedActions.get(Integer.valueOf(iIntValue))));
        }
    }

    private final void configureActionsRemoved(j info) {
        Iterator<Integer> it = this.removedActions.keySet().iterator();
        while (it.hasNext()) {
            int iIntValue = it.next().intValue();
            info.h0(new j.a(iIntValue, this.removedActions.get(Integer.valueOf(iIntValue))));
        }
    }

    private final void configureClassName(j info) {
        String str = this.className;
        if (str != null) {
            info.q0(str);
        }
    }

    private final void configureNodeIsCheckable(j info) {
        Boolean bool = this.isCheckable;
        if (bool != null) {
            Intrinsics.checkNotNull(bool);
            info.o0(bool.booleanValue());
        }
    }

    private final void configureNodeIsClickable(j info) {
        Boolean bool = this.clickable;
        if (bool != null) {
            Intrinsics.checkNotNull(bool);
            info.r0(bool.booleanValue());
        }
    }

    private final void configureNodeIsEnable(j info) {
        Boolean bool = this.isEnable;
        if (bool != null) {
            Intrinsics.checkNotNull(bool);
            info.z0(bool.booleanValue());
        }
    }

    private final void configureTextForAccessibilityInitialization(j info) {
        if (y.b(this.onInitializeNodeInfoText)) {
            return;
        }
        info.a1(this.onInitializeNodeInfoText);
    }

    public final void addAction(int actionID, @NotNull String label) {
        Intrinsics.checkNotNullParameter(label, "label");
        this.addedActions.put(Integer.valueOf(actionID), label);
        this.removedActions.remove(Integer.valueOf(actionID));
    }

    @Nullable
    public final String getOnInitializeNodeInfoText() {
        return this.onInitializeNodeInfoText;
    }

    public void onInitializeAccessibilityNodeInfo(@NotNull View host, @NotNull j info) {
        Intrinsics.checkNotNullParameter(host, "host");
        Intrinsics.checkNotNullParameter(info, "info");
        super.onInitializeAccessibilityNodeInfo(host, info);
        configureActionsAdded(info);
        configureActionsRemoved(info);
        configureTextForAccessibilityInitialization(info);
        configureNodeIsEnable(info);
        configureNodeIsCheckable(info);
        configureNodeIsClickable(info);
        configureClassName(info);
    }

    public final void removeAction(int actionID, @NotNull String label) {
        Intrinsics.checkNotNullParameter(label, "label");
        this.removedActions.put(Integer.valueOf(actionID), label);
        this.addedActions.remove(Integer.valueOf(actionID));
    }

    public final void setClassName(@Nullable String className) {
        this.className = className;
    }

    public final void setClickable(@Nullable Boolean clickable) {
        this.clickable = clickable;
    }

    public final void setIsCheckable(boolean isCheckable) {
        this.isCheckable = Boolean.valueOf(isCheckable);
    }

    public final void setIsEnable(boolean isEnable) {
        this.isEnable = Boolean.valueOf(isEnable);
    }

    public final void setOnInitializeNodeInfoText(@Nullable String str) {
        this.onInitializeNodeInfoText = str;
    }
}
