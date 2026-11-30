package com.disney.wdpro.dinecheckin.devtools.checkinwul;

import android.content.Context;
import android.content.SharedPreferences;
import com.disney.wdpro.dinecheckin.devtools.secretsettings.SecretLocationOverrideResolver;
import com.disney.wdpro.eservices_ui.BuildConfig;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes36.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0005\b\u0007\u0018\u0000 \u00142\u00020\u0001:\u0001\u0014B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\b\u0010\t\u001a\u0004\u0018\u00010\nJ\b\u0010\u000b\u001a\u0004\u0018\u00010\nJ\b\u0010\f\u001a\u0004\u0018\u00010\nJ\u0012\u0010\r\u001a\u0004\u0018\u00010\n2\u0006\u0010\u000e\u001a\u00020\nH\u0002J\u001e\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\n2\u0006\u0010\u0012\u001a\u00020\n2\u0006\u0010\u0013\u001a\u00020\nR\u0016\u0010\u0006\u001a\n \b*\u0004\u0018\u00010\u00070\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0015"}, d2 = {"Lcom/disney/wdpro/dinecheckin/devtools/checkinwul/CheckInAndWulSettingsStore;", "", "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "prefs", "Landroid/content/SharedPreferences;", "kotlin.jvm.PlatformType", "readAnchor", "", "readOffsetMeters", "readBearingDegrees", "readTrimmedString", BuildConfig.FLAVOR, "write", "", "anchor", "offsetMeters", "bearingDegrees", "Companion", "dinecheckin_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nCheckInAndWulSettingsStore.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CheckInAndWulSettingsStore.kt\ncom/disney/wdpro/dinecheckin/devtools/checkinwul/CheckInAndWulSettingsStore\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,54:1\n1#2:55\n*E\n"})
public final class CheckInAndWulSettingsStore {

    @NotNull
    private static final String KEY_ANCHOR = "anchor_lat_lon";

    @NotNull
    private static final String KEY_BEARING_DEGREES = "bearing_degrees_clockwise_from_north";

    @NotNull
    private static final String KEY_OFFSET_METERS = "offset_meters";

    @NotNull
    private static final String PREFS_NAME = "dinecheckin_check_in_wul_debug";
    private final SharedPreferences prefs;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\t\u001a\u0004\u0018\u00010\u00052\u0006\u0010\n\u001a\u00020\u000bH\u0007R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\f"}, d2 = {"Lcom/disney/wdpro/dinecheckin/devtools/checkinwul/CheckInAndWulSettingsStore$Companion;", "", "<init>", "()V", "PREFS_NAME", "", "KEY_ANCHOR", "KEY_OFFSET_METERS", "KEY_BEARING_DEGREES", "readEffectiveLocationOverride", "context", "Landroid/content/Context;", "dinecheckin_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        @Nullable
        public final String readEffectiveLocationOverride(@NotNull Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            CheckInAndWulSettingsStore checkInAndWulSettingsStore = new CheckInAndWulSettingsStore(context);
            return SecretLocationOverrideResolver.INSTANCE.resolveEffectiveCoordinates(checkInAndWulSettingsStore.readAnchor(), checkInAndWulSettingsStore.readOffsetMeters(), checkInAndWulSettingsStore.readBearingDegrees());
        }

        private Companion() {
        }
    }

    public CheckInAndWulSettingsStore(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.prefs = context.getApplicationContext().getSharedPreferences(PREFS_NAME, 0);
    }

    @JvmStatic
    @Nullable
    public static final String readEffectiveLocationOverride(@NotNull Context context) {
        return INSTANCE.readEffectiveLocationOverride(context);
    }

    private final String readTrimmedString(String key) {
        String string;
        String string2 = this.prefs.getString(key, null);
        if (string2 == null || (string = StringsKt.trim(string2).toString()) == null || string.length() <= 0) {
            return null;
        }
        return string;
    }

    @Nullable
    public final String readAnchor() {
        return readTrimmedString(KEY_ANCHOR);
    }

    @Nullable
    public final String readBearingDegrees() {
        return readTrimmedString(KEY_BEARING_DEGREES);
    }

    @Nullable
    public final String readOffsetMeters() {
        return readTrimmedString(KEY_OFFSET_METERS);
    }

    public final void write(@NotNull String anchor, @NotNull String offsetMeters, @NotNull String bearingDegrees) {
        Intrinsics.checkNotNullParameter(anchor, "anchor");
        Intrinsics.checkNotNullParameter(offsetMeters, "offsetMeters");
        Intrinsics.checkNotNullParameter(bearingDegrees, "bearingDegrees");
        SharedPreferences.Editor editorEdit = this.prefs.edit();
        editorEdit.putString(KEY_ANCHOR, StringsKt.trim(anchor).toString());
        editorEdit.putString(KEY_OFFSET_METERS, StringsKt.trim(offsetMeters).toString());
        editorEdit.putString(KEY_BEARING_DEGREES, StringsKt.trim(bearingDegrees).toString());
        editorEdit.apply();
    }
}
