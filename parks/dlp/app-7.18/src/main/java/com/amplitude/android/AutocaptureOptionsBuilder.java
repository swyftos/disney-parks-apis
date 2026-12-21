package com.amplitude.android;

import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes2.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010#\n\u0002\b\u0005\n\u0002\u0010\"\n\u0000\n\u0002\u0010\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00040\u0013J\r\u0010\u0014\u001a\u00020\u0015*\u00020\u0004H\u0086\u0002R\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006R\u0011\u0010\u0007\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0006R\u001c\u0010\t\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\n\u0010\u0002\u001a\u0004\b\u000b\u0010\u0006R\u0014\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00040\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\u000e\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0006R\u0011\u0010\u0010\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0006¨\u0006\u0016"}, d2 = {"Lcom/amplitude/android/AutocaptureOptionsBuilder;", "", "()V", "appLifecycles", "Lcom/amplitude/android/AutocaptureOption;", "getAppLifecycles", "()Lcom/amplitude/android/AutocaptureOption;", "deepLinks", "getDeepLinks", "elementInteractions", "getElementInteractions$annotations", "getElementInteractions", "options", "", "screenViews", "getScreenViews", "sessions", "getSessions", "build", "", "unaryPlus", "", "android_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class AutocaptureOptionsBuilder {
    private final Set options = new LinkedHashSet();
    private final AutocaptureOption sessions = AutocaptureOption.SESSIONS;
    private final AutocaptureOption appLifecycles = AutocaptureOption.APP_LIFECYCLES;
    private final AutocaptureOption deepLinks = AutocaptureOption.DEEP_LINKS;
    private final AutocaptureOption screenViews = AutocaptureOption.SCREEN_VIEWS;
    private final AutocaptureOption elementInteractions = AutocaptureOption.ELEMENT_INTERACTIONS;

    @ExperimentalAmplitudeFeature
    public static /* synthetic */ void getElementInteractions$annotations() {
    }

    public final void unaryPlus(@NotNull AutocaptureOption autocaptureOption) {
        Intrinsics.checkNotNullParameter(autocaptureOption, "<this>");
        this.options.add(autocaptureOption);
    }

    @NotNull
    public final AutocaptureOption getSessions() {
        return this.sessions;
    }

    @NotNull
    public final AutocaptureOption getAppLifecycles() {
        return this.appLifecycles;
    }

    @NotNull
    public final AutocaptureOption getDeepLinks() {
        return this.deepLinks;
    }

    @NotNull
    public final AutocaptureOption getScreenViews() {
        return this.screenViews;
    }

    @NotNull
    public final AutocaptureOption getElementInteractions() {
        return this.elementInteractions;
    }

    @NotNull
    public final Set<AutocaptureOption> build() {
        return CollectionsKt.toSet(this.options);
    }
}
