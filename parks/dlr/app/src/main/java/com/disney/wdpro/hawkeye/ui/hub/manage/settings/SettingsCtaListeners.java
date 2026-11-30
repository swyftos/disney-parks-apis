package com.disney.wdpro.hawkeye.ui.hub.manage.settings;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: com.disney.wdpro.hawkeye.ui.hub.manage.settings.a0, reason: from toString */
/* JADX INFO: loaded from: dlr-dex\classes32.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0087\b\u0018\u00002\u00020\u0001B[\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0014\u001a\u00020\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015R\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u001d\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0016\u001a\u0004\b\u0019\u0010\u0018R\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0016\u001a\u0004\b\u001a\u0010\u0018R\u001d\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u0016\u001a\u0004\b\u001b\u0010\u0018R\u001d\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\b\u0010\u0016\u001a\u0004\b\u001c\u0010\u0018R\u001d\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\t\u0010\u0016\u001a\u0004\b\u001d\u0010\u0018¨\u0006\u001e"}, d2 = {"Lcom/disney/wdpro/hawkeye/ui/hub/manage/settings/a0;", "", "Lkotlin/Function0;", "", "bandLightOnClick", "reduceBrightnessOnClick", "vibrationOnClick", "increaseMotionRecognitionOnClick", "parkExperiencesOnClick", "onCloseCtaClicked", "<init>", "(Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lkotlin/jvm/functions/Function0;", "a", "()Lkotlin/jvm/functions/Function0;", "e", "f", "b", "d", "c", "hawkeye-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class SettingsCtaListeners {
    public static final int $stable = 0;

    @NotNull
    private final Function0<Unit> bandLightOnClick;

    @NotNull
    private final Function0<Unit> increaseMotionRecognitionOnClick;

    @NotNull
    private final Function0<Unit> onCloseCtaClicked;

    @NotNull
    private final Function0<Unit> parkExperiencesOnClick;

    @NotNull
    private final Function0<Unit> reduceBrightnessOnClick;

    @NotNull
    private final Function0<Unit> vibrationOnClick;

    public SettingsCtaListeners(@NotNull Function0<Unit> function0, @NotNull Function0<Unit> function1, @NotNull Function0<Unit> function2, @NotNull Function0<Unit> function3, @NotNull Function0<Unit> function4, @NotNull Function0<Unit> function5) {
        Intrinsics.checkNotNullParameter(function0, "bandLightOnClick");
        Intrinsics.checkNotNullParameter(function1, "reduceBrightnessOnClick");
        Intrinsics.checkNotNullParameter(function2, "vibrationOnClick");
        Intrinsics.checkNotNullParameter(function3, "increaseMotionRecognitionOnClick");
        Intrinsics.checkNotNullParameter(function4, "parkExperiencesOnClick");
        Intrinsics.checkNotNullParameter(function5, "onCloseCtaClicked");
        this.bandLightOnClick = function0;
        this.reduceBrightnessOnClick = function1;
        this.vibrationOnClick = function2;
        this.increaseMotionRecognitionOnClick = function3;
        this.parkExperiencesOnClick = function4;
        this.onCloseCtaClicked = function5;
    }

    @NotNull
    public final Function0<Unit> a() {
        return this.bandLightOnClick;
    }

    @NotNull
    public final Function0<Unit> b() {
        return this.increaseMotionRecognitionOnClick;
    }

    @NotNull
    public final Function0<Unit> c() {
        return this.onCloseCtaClicked;
    }

    @NotNull
    public final Function0<Unit> d() {
        return this.parkExperiencesOnClick;
    }

    @NotNull
    public final Function0<Unit> e() {
        return this.reduceBrightnessOnClick;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SettingsCtaListeners)) {
            return false;
        }
        SettingsCtaListeners settingsCtaListeners = (SettingsCtaListeners) other;
        return Intrinsics.areEqual(this.bandLightOnClick, settingsCtaListeners.bandLightOnClick) && Intrinsics.areEqual(this.reduceBrightnessOnClick, settingsCtaListeners.reduceBrightnessOnClick) && Intrinsics.areEqual(this.vibrationOnClick, settingsCtaListeners.vibrationOnClick) && Intrinsics.areEqual(this.increaseMotionRecognitionOnClick, settingsCtaListeners.increaseMotionRecognitionOnClick) && Intrinsics.areEqual(this.parkExperiencesOnClick, settingsCtaListeners.parkExperiencesOnClick) && Intrinsics.areEqual(this.onCloseCtaClicked, settingsCtaListeners.onCloseCtaClicked);
    }

    @NotNull
    public final Function0<Unit> f() {
        return this.vibrationOnClick;
    }

    public int hashCode() {
        return (((((((((this.bandLightOnClick.hashCode() * 31) + this.reduceBrightnessOnClick.hashCode()) * 31) + this.vibrationOnClick.hashCode()) * 31) + this.increaseMotionRecognitionOnClick.hashCode()) * 31) + this.parkExperiencesOnClick.hashCode()) * 31) + this.onCloseCtaClicked.hashCode();
    }

    @NotNull
    public String toString() {
        return "SettingsCtaListeners(bandLightOnClick=" + this.bandLightOnClick + ", reduceBrightnessOnClick=" + this.reduceBrightnessOnClick + ", vibrationOnClick=" + this.vibrationOnClick + ", increaseMotionRecognitionOnClick=" + this.increaseMotionRecognitionOnClick + ", parkExperiencesOnClick=" + this.parkExperiencesOnClick + ", onCloseCtaClicked=" + this.onCloseCtaClicked + ")";
    }
}
