package com.amplitude.android;

import com.contentsquare.android.api.Currencies;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.JvmField;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes2.dex */
@Deprecated(message = "Use AutocaptureOption instead")
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0010#\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010!\n\u0002\b\t\b\u0017\u0018\u0000 \"2\u00020\u0001:\u0001\"B \b\u0010\u0012\u0017\u0010\u0002\u001a\u0013\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0002\b\u0005¢\u0006\u0002\u0010\u0006B/\b\u0007\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b\u0012\b\b\u0002\u0010\t\u001a\u00020\b\u0012\b\b\u0002\u0010\n\u001a\u00020\b\u0012\b\b\u0002\u0010\u000b\u001a\u00020\b¢\u0006\u0002\u0010\fJ&\u0010\u001f\u001a\u00020\u00042\u0017\u0010\u0002\u001a\u0013\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0002\b\u0005H\u0000¢\u0006\u0002\b J\b\u0010!\u001a\u00020\u0004H\u0002R$\u0010\t\u001a\u00020\b2\u0006\u0010\r\u001a\u00020\b@FX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R\u001a\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00140\u00138@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u0015\u0010\u0016R$\u0010\n\u001a\u00020\b2\u0006\u0010\r\u001a\u00020\b@FX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u000f\"\u0004\b\u0018\u0010\u0011R%\u0010\u0019\u001a\u0019\u0012\u0015\u0012\u0013\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0002\b\u00050\u001aX\u0082\u0004¢\u0006\u0002\n\u0000R$\u0010\u000b\u001a\u00020\b2\u0006\u0010\r\u001a\u00020\b@FX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001b\u0010\u000f\"\u0004\b\u001c\u0010\u0011R$\u0010\u0007\u001a\u00020\b2\u0006\u0010\r\u001a\u00020\b@FX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001d\u0010\u000f\"\u0004\b\u001e\u0010\u0011¨\u0006#"}, d2 = {"Lcom/amplitude/android/DefaultTrackingOptions;", "", "listener", "Lkotlin/Function1;", "", "Lkotlin/ExtensionFunctionType;", "(Lkotlin/jvm/functions/Function1;)V", "sessions", "", "appLifecycles", "deepLinks", "screenViews", "(ZZZZ)V", "value", "getAppLifecycles", "()Z", "setAppLifecycles", "(Z)V", "autocaptureOptions", "", "Lcom/amplitude/android/AutocaptureOption;", "getAutocaptureOptions$android_release", "()Ljava/util/Set;", "getDeepLinks", "setDeepLinks", "propertyChangeListeners", "", "getScreenViews", "setScreenViews", "getSessions", "setSessions", "addPropertyChangeListener", "addPropertyChangeListener$android_release", "notifyChanged", "Companion", "android_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public class DefaultTrackingOptions {
    private boolean appLifecycles;
    private boolean deepLinks;
    private final List propertyChangeListeners;
    private boolean screenViews;
    private boolean sessions;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @JvmField
    @NotNull
    public static final DefaultTrackingOptions ALL = new DefaultTrackingOptions(true, true, true, true);

    @JvmField
    @NotNull
    public static final DefaultTrackingOptions NONE = new DefaultTrackingOptions(false, false, false, false);

    @JvmOverloads
    public DefaultTrackingOptions() {
        this(false, false, false, false, 15, null);
    }

    @JvmOverloads
    public DefaultTrackingOptions(boolean z) {
        this(z, false, false, false, 14, null);
    }

    @JvmOverloads
    public DefaultTrackingOptions(boolean z, boolean z2) {
        this(z, z2, false, false, 12, null);
    }

    @JvmOverloads
    public DefaultTrackingOptions(boolean z, boolean z2, boolean z3) {
        this(z, z2, z3, false, 8, null);
    }

    @JvmOverloads
    public DefaultTrackingOptions(boolean z, boolean z2, boolean z3, boolean z4) {
        this.sessions = z;
        this.appLifecycles = z2;
        this.deepLinks = z3;
        this.screenViews = z4;
        this.propertyChangeListeners = new ArrayList();
    }

    public /* synthetic */ DefaultTrackingOptions(boolean z, boolean z2, boolean z3, boolean z4, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? true : z, (i & 2) != 0 ? false : z2, (i & 4) != 0 ? false : z3, (i & 8) != 0 ? false : z4);
    }

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u0016\u0010\u0003\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\b\n\u0000\u0012\u0004\b\u0005\u0010\u0002R\u0016\u0010\u0006\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\b\n\u0000\u0012\u0004\b\u0007\u0010\u0002¨\u0006\b"}, d2 = {"Lcom/amplitude/android/DefaultTrackingOptions$Companion;", "", "()V", Currencies.AlphabeticCode.ALL_STR, "Lcom/amplitude/android/DefaultTrackingOptions;", "getALL$annotations", "NONE", "getNONE$annotations", "android_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @Deprecated(message = "Use AutocaptureOption instead.")
        public static /* synthetic */ void getALL$annotations() {
        }

        @Deprecated(message = "Use AutocaptureOption instead.")
        public static /* synthetic */ void getNONE$annotations() {
        }

        private Companion() {
        }
    }

    public final boolean getSessions() {
        return this.sessions;
    }

    public final void setSessions(boolean z) {
        this.sessions = z;
        notifyChanged();
    }

    public final boolean getAppLifecycles() {
        return this.appLifecycles;
    }

    public final void setAppLifecycles(boolean z) {
        this.appLifecycles = z;
        notifyChanged();
    }

    public final boolean getDeepLinks() {
        return this.deepLinks;
    }

    public final void setDeepLinks(boolean z) {
        this.deepLinks = z;
        notifyChanged();
    }

    public final boolean getScreenViews() {
        return this.screenViews;
    }

    public final void setScreenViews(boolean z) {
        this.screenViews = z;
        notifyChanged();
    }

    @NotNull
    public final Set<AutocaptureOption> getAutocaptureOptions$android_release() {
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        if (this.sessions) {
            linkedHashSet.add(AutocaptureOption.SESSIONS);
        }
        if (this.appLifecycles) {
            linkedHashSet.add(AutocaptureOption.APP_LIFECYCLES);
        }
        if (this.deepLinks) {
            linkedHashSet.add(AutocaptureOption.DEEP_LINKS);
        }
        if (this.screenViews) {
            linkedHashSet.add(AutocaptureOption.SCREEN_VIEWS);
        }
        return linkedHashSet;
    }

    private final void notifyChanged() {
        Iterator it = this.propertyChangeListeners.iterator();
        while (it.hasNext()) {
            ((Function1) it.next()).invoke(this);
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public DefaultTrackingOptions(@NotNull Function1<? super DefaultTrackingOptions, Unit> function1) {
        this(false, false, false, false, 15, null);
        Intrinsics.checkNotNullParameter(function1, "listener");
        this.propertyChangeListeners.add(function1);
    }

    public final void addPropertyChangeListener$android_release(@NotNull Function1<? super DefaultTrackingOptions, Unit> listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.propertyChangeListeners.add(listener);
    }
}
