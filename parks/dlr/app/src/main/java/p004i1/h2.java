package p004i1;

import androidx.camera.core.impl.ImageFormatConstants;
import androidx.compose.ui.graphics.i0;
import androidx.compose.ui.graphics.k0;
import androidx.core.app.NotificationCompat;
import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.JvmName;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.SourceDebugExtension;
import m1.l;
import m1.n;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p008n1.h0;
import p008n1.m;
import p008n1.w;
import p008n1.w2;
import x3.h;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\b0\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0006\u001aí\u0003\u00102\u001a\u0002012\b\b\u0002\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00002\b\b\u0002\u0010\u0004\u001a\u00020\u00002\b\b\u0002\u0010\u0005\u001a\u00020\u00002\b\b\u0002\u0010\u0006\u001a\u00020\u00002\b\b\u0002\u0010\u0007\u001a\u00020\u00002\b\b\u0002\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\n\u001a\u00020\u00002\b\b\u0002\u0010\u000b\u001a\u00020\u00002\b\b\u0002\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\r\u001a\u00020\u00002\b\b\u0002\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0010\u001a\u00020\u00002\b\b\u0002\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0015\u001a\u00020\u00002\b\b\u0002\u0010\u0016\u001a\u00020\u00002\b\b\u0002\u0010\u0017\u001a\u00020\u00002\b\b\u0002\u0010\u0018\u001a\u00020\u00002\b\b\u0002\u0010\u0019\u001a\u00020\u00002\b\b\u0002\u0010\u001a\u001a\u00020\u00002\b\b\u0002\u0010\u001b\u001a\u00020\u00002\b\b\u0002\u0010\u001c\u001a\u00020\u00002\b\b\u0002\u0010\u001d\u001a\u00020\u00002\b\b\u0002\u0010\u001e\u001a\u00020\u00002\b\b\u0002\u0010\u001f\u001a\u00020\u00002\b\b\u0002\u0010 \u001a\u00020\u00002\b\b\u0002\u0010!\u001a\u00020\u00002\b\b\u0002\u0010\"\u001a\u00020\u00002\b\b\u0002\u0010#\u001a\u00020\u00002\b\b\u0002\u0010$\u001a\u00020\u00002\b\b\u0002\u0010%\u001a\u00020\u00002\b\b\u0002\u0010&\u001a\u00020\u00002\b\b\u0002\u0010'\u001a\u00020\u00002\b\b\u0002\u0010(\u001a\u00020\u00002\b\b\u0002\u0010)\u001a\u00020\u00002\b\b\u0002\u0010*\u001a\u00020\u00002\b\b\u0002\u0010+\u001a\u00020\u00002\b\b\u0002\u0010,\u001a\u00020\u00002\b\b\u0002\u0010-\u001a\u00020\u00002\b\b\u0002\u0010.\u001a\u00020\u00002\b\b\u0002\u0010/\u001a\u00020\u00002\b\b\u0002\u00100\u001a\u00020\u0000¢\u0006\u0004\b2\u00103\u001aí\u0003\u00104\u001a\u0002012\b\b\u0002\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00002\b\b\u0002\u0010\u0004\u001a\u00020\u00002\b\b\u0002\u0010\u0005\u001a\u00020\u00002\b\b\u0002\u0010\u0006\u001a\u00020\u00002\b\b\u0002\u0010\u0007\u001a\u00020\u00002\b\b\u0002\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\n\u001a\u00020\u00002\b\b\u0002\u0010\u000b\u001a\u00020\u00002\b\b\u0002\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\r\u001a\u00020\u00002\b\b\u0002\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0010\u001a\u00020\u00002\b\b\u0002\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0015\u001a\u00020\u00002\b\b\u0002\u0010\u0016\u001a\u00020\u00002\b\b\u0002\u0010\u0017\u001a\u00020\u00002\b\b\u0002\u0010\u0018\u001a\u00020\u00002\b\b\u0002\u0010\u0019\u001a\u00020\u00002\b\b\u0002\u0010\u001a\u001a\u00020\u00002\b\b\u0002\u0010\u001b\u001a\u00020\u00002\b\b\u0002\u0010\u001c\u001a\u00020\u00002\b\b\u0002\u0010\u001d\u001a\u00020\u00002\b\b\u0002\u0010\u001e\u001a\u00020\u00002\b\b\u0002\u0010\u001f\u001a\u00020\u00002\b\b\u0002\u0010 \u001a\u00020\u00002\b\b\u0002\u0010!\u001a\u00020\u00002\b\b\u0002\u0010\"\u001a\u00020\u00002\b\b\u0002\u0010#\u001a\u00020\u00002\b\b\u0002\u0010$\u001a\u00020\u00002\b\b\u0002\u0010%\u001a\u00020\u00002\b\b\u0002\u0010&\u001a\u00020\u00002\b\b\u0002\u0010'\u001a\u00020\u00002\b\b\u0002\u0010(\u001a\u00020\u00002\b\b\u0002\u0010)\u001a\u00020\u00002\b\b\u0002\u0010*\u001a\u00020\u00002\b\b\u0002\u0010+\u001a\u00020\u00002\b\b\u0002\u0010,\u001a\u00020\u00002\b\b\u0002\u0010-\u001a\u00020\u00002\b\b\u0002\u0010.\u001a\u00020\u00002\b\b\u0002\u0010/\u001a\u00020\u00002\b\b\u0002\u00100\u001a\u00020\u0000¢\u0006\u0004\b4\u00103\u001a\u001b\u00106\u001a\u00020\u0000*\u0002012\u0006\u00105\u001a\u00020\u0000H\u0007¢\u0006\u0004\b6\u00107\u001a\u0017\u00108\u001a\u00020\u00002\u0006\u00105\u001a\u00020\u0000H\u0007¢\u0006\u0004\b8\u00109\u001a\u001b\u0010<\u001a\u00020\u0000*\u0002012\u0006\u0010;\u001a\u00020:H\u0007¢\u0006\u0004\b<\u0010=\u001a÷\u0002\u0010>\u001a\u0002012\b\b\u0002\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00002\b\b\u0002\u0010\u0004\u001a\u00020\u00002\b\b\u0002\u0010\u0005\u001a\u00020\u00002\b\b\u0002\u0010\u0006\u001a\u00020\u00002\b\b\u0002\u0010\u0007\u001a\u00020\u00002\b\b\u0002\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\n\u001a\u00020\u00002\b\b\u0002\u0010\u000b\u001a\u00020\u00002\b\b\u0002\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\r\u001a\u00020\u00002\b\b\u0002\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0010\u001a\u00020\u00002\b\b\u0002\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0015\u001a\u00020\u00002\b\b\u0002\u0010\u0016\u001a\u00020\u00002\b\b\u0002\u0010\u0017\u001a\u00020\u00002\b\b\u0002\u0010\u0018\u001a\u00020\u00002\b\b\u0002\u0010\u0019\u001a\u00020\u00002\b\b\u0002\u0010\u001a\u001a\u00020\u00002\b\b\u0002\u0010\u001b\u001a\u00020\u00002\b\b\u0002\u0010\u001c\u001a\u00020\u00002\b\b\u0002\u0010\u001d\u001a\u00020\u00002\b\b\u0002\u0010\u001e\u001a\u00020\u00002\b\b\u0002\u0010\u001f\u001a\u00020\u00002\b\b\u0002\u0010 \u001a\u00020\u00002\b\b\u0002\u0010!\u001a\u00020\u00002\b\b\u0002\u0010\"\u001a\u00020\u00002\b\b\u0002\u0010#\u001a\u00020\u00002\b\b\u0002\u0010$\u001a\u00020\u0000H\u0007¢\u0006\u0004\b>\u0010?\u001a÷\u0002\u0010@\u001a\u0002012\b\b\u0002\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00002\b\b\u0002\u0010\u0004\u001a\u00020\u00002\b\b\u0002\u0010\u0005\u001a\u00020\u00002\b\b\u0002\u0010\u0006\u001a\u00020\u00002\b\b\u0002\u0010\u0007\u001a\u00020\u00002\b\b\u0002\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\n\u001a\u00020\u00002\b\b\u0002\u0010\u000b\u001a\u00020\u00002\b\b\u0002\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\r\u001a\u00020\u00002\b\b\u0002\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0010\u001a\u00020\u00002\b\b\u0002\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0015\u001a\u00020\u00002\b\b\u0002\u0010\u0016\u001a\u00020\u00002\b\b\u0002\u0010\u0017\u001a\u00020\u00002\b\b\u0002\u0010\u0018\u001a\u00020\u00002\b\b\u0002\u0010\u0019\u001a\u00020\u00002\b\b\u0002\u0010\u001a\u001a\u00020\u00002\b\b\u0002\u0010\u001b\u001a\u00020\u00002\b\b\u0002\u0010\u001c\u001a\u00020\u00002\b\b\u0002\u0010\u001d\u001a\u00020\u00002\b\b\u0002\u0010\u001e\u001a\u00020\u00002\b\b\u0002\u0010\u001f\u001a\u00020\u00002\b\b\u0002\u0010 \u001a\u00020\u00002\b\b\u0002\u0010!\u001a\u00020\u00002\b\b\u0002\u0010\"\u001a\u00020\u00002\b\b\u0002\u0010#\u001a\u00020\u00002\b\b\u0002\u0010$\u001a\u00020\u0000H\u0007¢\u0006\u0004\b@\u0010?\u001a\u001b\u0010C\u001a\u00020\u0000*\u0002012\u0006\u0010B\u001a\u00020AH\u0001¢\u0006\u0004\bC\u0010D\u001a#\u0010E\u001a\u00020\u0000*\u0002012\u0006\u00105\u001a\u00020\u00002\u0006\u0010;\u001a\u00020:H\u0001¢\u0006\u0004\bE\u0010F\" \u0010L\u001a\b\u0012\u0004\u0012\u0002010G8\u0000X\u0080\u0004¢\u0006\f\n\u0004\bH\u0010I\u001a\u0004\bJ\u0010K\"\u001d\u0010P\u001a\b\u0012\u0004\u0012\u00020M0G8\u0006¢\u0006\f\n\u0004\bN\u0010I\u001a\u0004\bO\u0010K\"\u0018\u0010B\u001a\u00020\u0000*\u00020A8AX\u0080\u0004¢\u0006\u0006\u001a\u0004\bQ\u0010R¨\u0006S"}, d2 = {"Landroidx/compose/ui/graphics/i0;", "primary", "onPrimary", "primaryContainer", "onPrimaryContainer", "inversePrimary", "secondary", "onSecondary", "secondaryContainer", "onSecondaryContainer", "tertiary", "onTertiary", "tertiaryContainer", "onTertiaryContainer", "background", "onBackground", "surface", "onSurface", "surfaceVariant", "onSurfaceVariant", "surfaceTint", "inverseSurface", "inverseOnSurface", "error", "onError", "errorContainer", "onErrorContainer", "outline", "outlineVariant", "scrim", "surfaceBright", "surfaceContainer", "surfaceContainerHigh", "surfaceContainerHighest", "surfaceContainerLow", "surfaceContainerLowest", "surfaceDim", "primaryFixed", "primaryFixedDim", "onPrimaryFixed", "onPrimaryFixedVariant", "secondaryFixed", "secondaryFixedDim", "onSecondaryFixed", "onSecondaryFixedVariant", "tertiaryFixed", "tertiaryFixedDim", "onTertiaryFixed", "onTertiaryFixedVariant", "Li1/e2;", "q", "(JJJJJJJJJJJJJJJJJJJJJJJJJJJJJJJJJJJJJJJJJJJJJJJJ)Li1/e2;", "j", "backgroundColor", "f", "(Li1/e2;J)J", "g", "(JLn1/m;I)J", "Lx3/h;", "elevation", "s", "(Li1/e2;F)J", "o", "(JJJJJJJJJJJJJJJJJJJJJJJJJJJJJJJJJJJJ)Li1/e2;", "h", "Lm1/n;", "value", "l", "(Li1/e2;Lm1/n;)J", "e", "(Li1/e2;JFLn1/m;I)J", "Ln1/w2;", "a", "Ln1/w2;", "m", "()Ln1/w2;", "LocalColorScheme", "", "b", "getLocalTonalElevationEnabled", "LocalTonalElevationEnabled", "n", "(Lm1/n;Ln1/m;I)J", "material3"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nColorScheme.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ColorScheme.kt\nandroidx/compose/material3/ColorSchemeKt\n+ 2 Color.kt\nandroidx/compose/ui/graphics/ColorKt\n+ 3 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 4 Dp.kt\nandroidx/compose/ui/unit/DpKt\n*L\n1#1,1557:1\n646#2:1558\n635#2:1559\n75#3:1560\n75#3:1562\n113#4:1561\n*S KotlinDebug\n*F\n+ 1 ColorScheme.kt\nandroidx/compose/material3/ColorSchemeKt\n*L\n1113#1:1558\n1113#1:1559\n1114#1:1560\n1541#1:1562\n1126#1:1561\n*E\n"})
public final class h2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    private static final w2<ColorScheme> f13553a = h0.j(new Function0() { // from class: i1.f2
        public final Object invoke() {
            return h2.c();
        }
    });

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    private static final w2<Boolean> f13554b = h0.j(new Function0() { // from class: i1.g2
        public final Object invoke() {
            return Boolean.valueOf(h2.d());
        }
    });

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f13555a;

        static {
            int[] iArr = new int[n.values().length];
            try {
                iArr[n.Background.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[n.Error.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[n.ErrorContainer.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[n.InverseOnSurface.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[n.InversePrimary.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[n.InverseSurface.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[n.OnBackground.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr[n.OnError.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr[n.OnErrorContainer.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                iArr[n.OnPrimary.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                iArr[n.OnPrimaryContainer.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                iArr[n.OnSecondary.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                iArr[n.OnSecondaryContainer.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                iArr[n.OnSurface.ordinal()] = 14;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                iArr[n.OnSurfaceVariant.ordinal()] = 15;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                iArr[n.SurfaceTint.ordinal()] = 16;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                iArr[n.OnTertiary.ordinal()] = 17;
            } catch (NoSuchFieldError unused17) {
            }
            try {
                iArr[n.OnTertiaryContainer.ordinal()] = 18;
            } catch (NoSuchFieldError unused18) {
            }
            try {
                iArr[n.Outline.ordinal()] = 19;
            } catch (NoSuchFieldError unused19) {
            }
            try {
                iArr[n.OutlineVariant.ordinal()] = 20;
            } catch (NoSuchFieldError unused20) {
            }
            try {
                iArr[n.Primary.ordinal()] = 21;
            } catch (NoSuchFieldError unused21) {
            }
            try {
                iArr[n.PrimaryContainer.ordinal()] = 22;
            } catch (NoSuchFieldError unused22) {
            }
            try {
                iArr[n.Scrim.ordinal()] = 23;
            } catch (NoSuchFieldError unused23) {
            }
            try {
                iArr[n.Secondary.ordinal()] = 24;
            } catch (NoSuchFieldError unused24) {
            }
            try {
                iArr[n.SecondaryContainer.ordinal()] = 25;
            } catch (NoSuchFieldError unused25) {
            }
            try {
                iArr[n.Surface.ordinal()] = 26;
            } catch (NoSuchFieldError unused26) {
            }
            try {
                iArr[n.SurfaceVariant.ordinal()] = 27;
            } catch (NoSuchFieldError unused27) {
            }
            try {
                iArr[n.SurfaceBright.ordinal()] = 28;
            } catch (NoSuchFieldError unused28) {
            }
            try {
                iArr[n.SurfaceContainer.ordinal()] = 29;
            } catch (NoSuchFieldError unused29) {
            }
            try {
                iArr[n.SurfaceContainerHigh.ordinal()] = 30;
            } catch (NoSuchFieldError unused30) {
            }
            try {
                iArr[n.SurfaceContainerHighest.ordinal()] = 31;
            } catch (NoSuchFieldError unused31) {
            }
            try {
                iArr[n.SurfaceContainerLow.ordinal()] = 32;
            } catch (NoSuchFieldError unused32) {
            }
            try {
                iArr[n.SurfaceContainerLowest.ordinal()] = 33;
            } catch (NoSuchFieldError unused33) {
            }
            try {
                iArr[n.SurfaceDim.ordinal()] = 34;
            } catch (NoSuchFieldError unused34) {
            }
            try {
                iArr[n.Tertiary.ordinal()] = 35;
            } catch (NoSuchFieldError unused35) {
            }
            try {
                iArr[n.TertiaryContainer.ordinal()] = 36;
            } catch (NoSuchFieldError unused36) {
            }
            try {
                iArr[n.PrimaryFixed.ordinal()] = 37;
            } catch (NoSuchFieldError unused37) {
            }
            try {
                iArr[n.PrimaryFixedDim.ordinal()] = 38;
            } catch (NoSuchFieldError unused38) {
            }
            try {
                iArr[n.OnPrimaryFixed.ordinal()] = 39;
            } catch (NoSuchFieldError unused39) {
            }
            try {
                iArr[n.OnPrimaryFixedVariant.ordinal()] = 40;
            } catch (NoSuchFieldError unused40) {
            }
            try {
                iArr[n.SecondaryFixed.ordinal()] = 41;
            } catch (NoSuchFieldError unused41) {
            }
            try {
                iArr[n.SecondaryFixedDim.ordinal()] = 42;
            } catch (NoSuchFieldError unused42) {
            }
            try {
                iArr[n.OnSecondaryFixed.ordinal()] = 43;
            } catch (NoSuchFieldError unused43) {
            }
            try {
                iArr[n.OnSecondaryFixedVariant.ordinal()] = 44;
            } catch (NoSuchFieldError unused44) {
            }
            try {
                iArr[n.TertiaryFixed.ordinal()] = 45;
            } catch (NoSuchFieldError unused45) {
            }
            try {
                iArr[n.TertiaryFixedDim.ordinal()] = 46;
            } catch (NoSuchFieldError unused46) {
            }
            try {
                iArr[n.OnTertiaryFixed.ordinal()] = 47;
            } catch (NoSuchFieldError unused47) {
            }
            try {
                iArr[n.OnTertiaryFixedVariant.ordinal()] = 48;
            } catch (NoSuchFieldError unused48) {
            }
            f13555a = iArr;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ColorScheme c() {
        return r(0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, -1, 65535, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean d() {
        return true;
    }

    public static final long e(@NotNull ColorScheme colorScheme, long j6, float f6, @Nullable m mVar, int i6) {
        if (w.P()) {
            w.Y(-1610977682, i6, -1, "androidx.compose.material3.applyTonalElevation (ColorScheme.kt:1539)");
        }
        boolean zBooleanValue = ((Boolean) mVar.l(f13554b)).booleanValue();
        if (i0.s(j6, colorScheme.getSurface()) && zBooleanValue) {
            j6 = s(colorScheme, f6);
        }
        if (w.P()) {
            w.X();
        }
        return j6;
    }

    public static final long f(@NotNull ColorScheme colorScheme, long j6) {
        if (i0.s(j6, colorScheme.getPrimary())) {
            return colorScheme.getOnPrimary();
        }
        if (i0.s(j6, colorScheme.getSecondary())) {
            return colorScheme.getOnSecondary();
        }
        if (i0.s(j6, colorScheme.getTertiary())) {
            return colorScheme.getOnTertiary();
        }
        if (i0.s(j6, colorScheme.getBackground())) {
            return colorScheme.getOnBackground();
        }
        if (i0.s(j6, colorScheme.getError())) {
            return colorScheme.getOnError();
        }
        if (i0.s(j6, colorScheme.getPrimaryContainer())) {
            return colorScheme.getOnPrimaryFixed();
        }
        if (i0.s(j6, colorScheme.getSecondaryContainer())) {
            return colorScheme.getOnSecondaryContainer();
        }
        if (i0.s(j6, colorScheme.getTertiaryContainer())) {
            return colorScheme.getOnTertiaryContainer();
        }
        if (i0.s(j6, colorScheme.getErrorContainer())) {
            return colorScheme.getOnErrorContainer();
        }
        if (i0.s(j6, colorScheme.getInverseSurface())) {
            return colorScheme.getInverseOnSurface();
        }
        if (i0.s(j6, colorScheme.getSurface())) {
            return colorScheme.getOnSurface();
        }
        if (i0.s(j6, colorScheme.getSurfaceVariant())) {
            return colorScheme.getOnSurfaceVariant();
        }
        if (!i0.s(j6, colorScheme.getSurfaceBright()) && !i0.s(j6, colorScheme.getSurfaceContainer()) && !i0.s(j6, colorScheme.getSurfaceContainerHigh()) && !i0.s(j6, colorScheme.getSurfaceContainerHighest()) && !i0.s(j6, colorScheme.getSurfaceContainerLow()) && !i0.s(j6, colorScheme.getSurfaceContainerLowest()) && !i0.s(j6, colorScheme.getSurfaceDim())) {
            if (!i0.s(j6, colorScheme.getPrimaryFixed()) && !i0.s(j6, colorScheme.getPrimaryFixedDim())) {
                if (!i0.s(j6, colorScheme.getSecondaryFixed()) && !i0.s(j6, colorScheme.getSecondaryFixedDim())) {
                    if (!i0.s(j6, colorScheme.getTertiaryFixed()) && !i0.s(j6, colorScheme.getTertiaryFixedDim())) {
                        return i0.INSTANCE.j();
                    }
                    return colorScheme.getOnTertiaryFixed();
                }
                return colorScheme.getOnSecondaryFixed();
            }
            return colorScheme.getOnPrimaryFixed();
        }
        return colorScheme.getOnSurface();
    }

    public static final long g(long j6, @Nullable m mVar, int i6) {
        if (w.P()) {
            w.Y(509589638, i6, -1, "androidx.compose.material3.contentColorFor (ColorScheme.kt:1112)");
        }
        mVar.s(89374938);
        long jF = f(z7.f15925a.a(mVar, 6), j6);
        if (jF == 16) {
            jF = ((i0) mVar.l(r2.a())).getValue();
        }
        mVar.q();
        if (w.P()) {
            w.X();
        }
        return jF;
    }

    @Deprecated(level = DeprecationLevel.HIDDEN, message = "Maintained for binary compatibility. Use overload with additional surface roles instead")
    public static final /* synthetic */ ColorScheme h(long j6, long j7, long j8, long j9, long j10, long j11, long j12, long j13, long j14, long j15, long j16, long j17, long j18, long j19, long j20, long j21, long j22, long j23, long j24, long j25, long j26, long j27, long j28, long j29, long j30, long j31, long j32, long j33, long j34, long j35, long j36, long j37, long j38, long j39, long j40, long j41) {
        return k(j6, j7, j8, j9, j10, j11, j12, j13, j14, j15, j16, j17, j18, j19, j20, j21, j22, j23, j24, j25, j26, j27, j28, j29, j30, j31, j32, j33, j34, j35, j36, j37, j38, j39, j40, j41, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0, 65520, null);
    }

    public static /* synthetic */ ColorScheme i(long j6, long j7, long j8, long j9, long j10, long j11, long j12, long j13, long j14, long j15, long j16, long j17, long j18, long j19, long j20, long j21, long j22, long j23, long j24, long j25, long j26, long j27, long j28, long j29, long j30, long j31, long j32, long j33, long j34, long j35, long j36, long j37, long j38, long j39, long j40, long j41, int i6, int i7, Object obj) {
        long jZ = (i6 & 1) != 0 ? l.f18491a.z() : j6;
        long j42 = (i6 & 2) != 0 ? l.f18491a.j() : j7;
        long jA = (i6 & 4) != 0 ? l.f18491a.A() : j8;
        long jK = (i6 & 8) != 0 ? l.f18491a.k() : j9;
        long jE = (i6 & 16) != 0 ? l.f18491a.e() : j10;
        long jE2 = (i6 & 32) != 0 ? l.f18491a.E() : j11;
        long jN = (i6 & 64) != 0 ? l.f18491a.n() : j12;
        long jF = (i6 & 128) != 0 ? l.f18491a.F() : j13;
        long j43 = jZ;
        long jO = (i6 & 256) != 0 ? l.f18491a.o() : j14;
        long jR = (i6 & 512) != 0 ? l.f18491a.R() : j15;
        long jT = (i6 & 1024) != 0 ? l.f18491a.t() : j16;
        long jS = (i6 & 2048) != 0 ? l.f18491a.S() : j17;
        long jU = (i6 & NotificationCompat.FLAG_BUBBLE) != 0 ? l.f18491a.u() : j18;
        long jA2 = (i6 & 8192) != 0 ? l.f18491a.a() : j19;
        long jG = (i6 & 16384) != 0 ? l.f18491a.g() : j20;
        long jI = (i6 & 32768) != 0 ? l.f18491a.I() : j21;
        long jR2 = (i6 & 65536) != 0 ? l.f18491a.r() : j22;
        long jQ = (i6 & 131072) != 0 ? l.f18491a.Q() : j23;
        long jS2 = (i6 & 262144) != 0 ? l.f18491a.s() : j24;
        long j44 = (i6 & 524288) != 0 ? j43 : j25;
        long jF2 = (i6 & 1048576) != 0 ? l.f18491a.f() : j26;
        long jD = (i6 & 2097152) != 0 ? l.f18491a.d() : j27;
        long jB = (i6 & 4194304) != 0 ? l.f18491a.b() : j28;
        long jH = (i6 & 8388608) != 0 ? l.f18491a.h() : j29;
        long jC = (i6 & 16777216) != 0 ? l.f18491a.c() : j30;
        long jI2 = (i6 & 33554432) != 0 ? l.f18491a.i() : j31;
        long jX = (i6 & 67108864) != 0 ? l.f18491a.x() : j32;
        long jY = (i6 & 134217728) != 0 ? l.f18491a.y() : j33;
        long jD2 = (i6 & 268435456) != 0 ? l.f18491a.D() : j34;
        long J = (i6 & 536870912) != 0 ? l.f18491a.J() : j35;
        long jK2 = (i6 & 1073741824) != 0 ? l.f18491a.K() : j36;
        long jL = (i6 & androidx.customview.widget.a.INVALID_ID) != 0 ? l.f18491a.L() : j37;
        long jM = (i7 & 1) != 0 ? l.f18491a.M() : j38;
        long jN2 = (i7 & 2) != 0 ? l.f18491a.N() : j39;
        long jO2 = (i7 & 4) != 0 ? l.f18491a.O() : j40;
        if ((i7 & 8) != 0) {
            j41 = l.f18491a.P();
        }
        return h(j43, j42, jA, jK, jE, jE2, jN, jF, jO, jR, jT, jS, jU, jA2, jG, jI, jR2, jQ, jS2, j44, jF2, jD, jB, jH, jC, jI2, jX, jY, jD2, J, jK2, jL, jM, jN2, jO2, j41);
    }

    @NotNull
    public static final ColorScheme j(long j6, long j7, long j8, long j9, long j10, long j11, long j12, long j13, long j14, long j15, long j16, long j17, long j18, long j19, long j20, long j21, long j22, long j23, long j24, long j25, long j26, long j27, long j28, long j29, long j30, long j31, long j32, long j33, long j34, long j35, long j36, long j37, long j38, long j39, long j40, long j41, long j42, long j43, long j44, long j45, long j46, long j47, long j48, long j49, long j50, long j51, long j52, long j53) {
        return new ColorScheme(j6, j7, j8, j9, j10, j11, j12, j13, j14, j15, j16, j17, j18, j19, j20, j21, j22, j23, j24, j25, j26, j27, j28, j29, j30, j31, j32, j33, j34, j35, j41, j36, j37, j38, j39, j40, j42, j43, j44, j45, j46, j47, j48, j49, j50, j51, j52, j53, null);
    }

    public static /* synthetic */ ColorScheme k(long j6, long j7, long j8, long j9, long j10, long j11, long j12, long j13, long j14, long j15, long j16, long j17, long j18, long j19, long j20, long j21, long j22, long j23, long j24, long j25, long j26, long j27, long j28, long j29, long j30, long j31, long j32, long j33, long j34, long j35, long j36, long j37, long j38, long j39, long j40, long j41, long j42, long j43, long j44, long j45, long j46, long j47, long j48, long j49, long j50, long j51, long j52, long j53, int i6, int i7, Object obj) {
        long jZ = (i6 & 1) != 0 ? l.f18491a.z() : j6;
        long j54 = (i6 & 2) != 0 ? l.f18491a.j() : j7;
        long jA = (i6 & 4) != 0 ? l.f18491a.A() : j8;
        long jK = (i6 & 8) != 0 ? l.f18491a.k() : j9;
        long jE = (i6 & 16) != 0 ? l.f18491a.e() : j10;
        long jE2 = (i6 & 32) != 0 ? l.f18491a.E() : j11;
        long jN = (i6 & 64) != 0 ? l.f18491a.n() : j12;
        long j55 = jZ;
        long jF = (i6 & 128) != 0 ? l.f18491a.F() : j13;
        long jO = (i6 & 256) != 0 ? l.f18491a.o() : j14;
        long jR = (i6 & 512) != 0 ? l.f18491a.R() : j15;
        long jT = (i6 & 1024) != 0 ? l.f18491a.t() : j16;
        long jS = (i6 & 2048) != 0 ? l.f18491a.S() : j17;
        long jU = (i6 & NotificationCompat.FLAG_BUBBLE) != 0 ? l.f18491a.u() : j18;
        long jA2 = (i6 & 8192) != 0 ? l.f18491a.a() : j19;
        long jG = (i6 & 16384) != 0 ? l.f18491a.g() : j20;
        long jI = (i6 & 32768) != 0 ? l.f18491a.I() : j21;
        long jR2 = (i6 & 65536) != 0 ? l.f18491a.r() : j22;
        long jQ = (i6 & 131072) != 0 ? l.f18491a.Q() : j23;
        long jS2 = (i6 & 262144) != 0 ? l.f18491a.s() : j24;
        long j56 = (i6 & 524288) != 0 ? j55 : j25;
        long jF2 = (i6 & 1048576) != 0 ? l.f18491a.f() : j26;
        long jD = (i6 & 2097152) != 0 ? l.f18491a.d() : j27;
        long jB = (i6 & 4194304) != 0 ? l.f18491a.b() : j28;
        long jH = (i6 & 8388608) != 0 ? l.f18491a.h() : j29;
        long jC = (i6 & 16777216) != 0 ? l.f18491a.c() : j30;
        long jI2 = (i6 & 33554432) != 0 ? l.f18491a.i() : j31;
        long jX = (i6 & 67108864) != 0 ? l.f18491a.x() : j32;
        long jY = (i6 & 134217728) != 0 ? l.f18491a.y() : j33;
        long jD2 = (i6 & 268435456) != 0 ? l.f18491a.D() : j34;
        long J = (i6 & 536870912) != 0 ? l.f18491a.J() : j35;
        long jK2 = (i6 & 1073741824) != 0 ? l.f18491a.K() : j36;
        long jL = (i6 & androidx.customview.widget.a.INVALID_ID) != 0 ? l.f18491a.L() : j37;
        long jM = (i7 & 1) != 0 ? l.f18491a.M() : j38;
        long jN2 = (i7 & 2) != 0 ? l.f18491a.N() : j39;
        long jO2 = (i7 & 4) != 0 ? l.f18491a.O() : j40;
        long jP = (i7 & 8) != 0 ? l.f18491a.P() : j41;
        long jB2 = (i7 & 16) != 0 ? l.f18491a.B() : j42;
        long jC2 = (i7 & 32) != 0 ? l.f18491a.C() : j43;
        long jL2 = (i7 & 64) != 0 ? l.f18491a.l() : j44;
        long jM2 = (i7 & 128) != 0 ? l.f18491a.m() : j45;
        long jG2 = (i7 & 256) != 0 ? l.f18491a.G() : j46;
        long jH2 = (i7 & 512) != 0 ? l.f18491a.H() : j47;
        long jP2 = (i7 & 1024) != 0 ? l.f18491a.p() : j48;
        long jQ2 = (i7 & 2048) != 0 ? l.f18491a.q() : j49;
        long jT2 = (i7 & NotificationCompat.FLAG_BUBBLE) != 0 ? l.f18491a.T() : j50;
        long jU2 = (i7 & 8192) != 0 ? l.f18491a.U() : j51;
        long jV = (i7 & 16384) != 0 ? l.f18491a.v() : j52;
        if ((i7 & 32768) != 0) {
            j53 = l.f18491a.w();
        }
        return j(j55, j54, jA, jK, jE, jE2, jN, jF, jO, jR, jT, jS, jU, jA2, jG, jI, jR2, jQ, jS2, j56, jF2, jD, jB, jH, jC, jI2, jX, jY, jD2, J, jK2, jL, jM, jN2, jO2, jP, jB2, jC2, jL2, jM2, jG2, jH2, jP2, jQ2, jT2, jU2, jV, j53);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final long l(@NotNull ColorScheme colorScheme, @NotNull n nVar) throws NoWhenBranchMatchedException {
        switch (a.f13555a[nVar.ordinal()]) {
            case 1:
                return colorScheme.getBackground();
            case 2:
                return colorScheme.getError();
            case 3:
                return colorScheme.getErrorContainer();
            case 4:
                return colorScheme.getInverseOnSurface();
            case 5:
                return colorScheme.getInversePrimary();
            case 6:
                return colorScheme.getInverseSurface();
            case 7:
                return colorScheme.getOnBackground();
            case 8:
                return colorScheme.getOnError();
            case NotificationCompat.Action.SEMANTIC_ACTION_THUMBS_DOWN /* 9 */:
                return colorScheme.getOnErrorContainer();
            case 10:
                return colorScheme.getOnPrimary();
            case 11:
                return colorScheme.getOnPrimaryFixed();
            case 12:
                return colorScheme.getOnSecondary();
            case 13:
                return colorScheme.getOnSecondaryContainer();
            case 14:
                return colorScheme.getOnSurface();
            case 15:
                return colorScheme.getOnSurfaceVariant();
            case 16:
                return colorScheme.getSurfaceTint();
            case 17:
                return colorScheme.getOnTertiary();
            case 18:
                return colorScheme.getOnTertiaryContainer();
            case 19:
                return colorScheme.getOutline();
            case 20:
                return colorScheme.getOutlineVariant();
            case 21:
                return colorScheme.getPrimary();
            case 22:
                return colorScheme.getPrimaryContainer();
            case 23:
                return colorScheme.getScrim();
            case 24:
                return colorScheme.getSecondary();
            case NotificationCompat.MessagingStyle.MAXIMUM_RETAINED_MESSAGES /* 25 */:
                return colorScheme.getSecondaryContainer();
            case 26:
                return colorScheme.getSurface();
            case 27:
                return colorScheme.getSurfaceVariant();
            case 28:
                return colorScheme.getSurfaceBright();
            case 29:
                return colorScheme.getSurfaceContainer();
            case 30:
                return colorScheme.getSurfaceContainerHigh();
            case 31:
                return colorScheme.getSurfaceContainerHighest();
            case 32:
                return colorScheme.getSurfaceContainerLow();
            case ImageFormatConstants.INTERNAL_DEFINED_IMAGE_FORMAT_JPEG /* 33 */:
                return colorScheme.getSurfaceContainerLowest();
            case ImageFormatConstants.INTERNAL_DEFINED_IMAGE_FORMAT_PRIVATE /* 34 */:
                return colorScheme.getSurfaceDim();
            case 35:
                return colorScheme.getTertiary();
            case 36:
                return colorScheme.getTertiaryContainer();
            case 37:
                return colorScheme.getPrimaryFixed();
            case 38:
                return colorScheme.getPrimaryFixedDim();
            case 39:
                return colorScheme.getOnPrimaryFixed();
            case 40:
                return colorScheme.getOnPrimaryFixedVariant();
            case 41:
                return colorScheme.getSecondaryFixed();
            case 42:
                return colorScheme.getSecondaryFixedDim();
            case 43:
                return colorScheme.getOnSecondaryFixed();
            case 44:
                return colorScheme.getOnSecondaryFixedVariant();
            case 45:
                return colorScheme.getTertiaryFixed();
            case 46:
                return colorScheme.getTertiaryFixedDim();
            case 47:
                return colorScheme.getOnTertiaryFixed();
            case 48:
                return colorScheme.getOnTertiaryFixedVariant();
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    @NotNull
    public static final w2<ColorScheme> m() {
        return f13553a;
    }

    @JvmName(name = "getValue")
    public static final long n(@NotNull n nVar, @Nullable m mVar, int i6) {
        if (w.P()) {
            w.Y(-810780884, i6, -1, "androidx.compose.material3.<get-value> (ColorScheme.kt:1524)");
        }
        long jL = l(z7.f15925a.a(mVar, 6), nVar);
        if (w.P()) {
            w.X();
        }
        return jL;
    }

    @Deprecated(level = DeprecationLevel.HIDDEN, message = "Maintained for binary compatibility. Use overload with additional Fixed roles instead")
    public static final /* synthetic */ ColorScheme o(long j6, long j7, long j8, long j9, long j10, long j11, long j12, long j13, long j14, long j15, long j16, long j17, long j18, long j19, long j20, long j21, long j22, long j23, long j24, long j25, long j26, long j27, long j28, long j29, long j30, long j31, long j32, long j33, long j34, long j35, long j36, long j37, long j38, long j39, long j40, long j41) {
        return r(j6, j7, j8, j9, j10, j11, j12, j13, j14, j15, j16, j17, j18, j19, j20, j21, j22, j23, j24, j25, j26, j27, j28, j29, j30, j31, j32, j33, j34, j35, j36, j37, j38, j39, j40, j41, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0, 65520, null);
    }

    public static /* synthetic */ ColorScheme p(long j6, long j7, long j8, long j9, long j10, long j11, long j12, long j13, long j14, long j15, long j16, long j17, long j18, long j19, long j20, long j21, long j22, long j23, long j24, long j25, long j26, long j27, long j28, long j29, long j30, long j31, long j32, long j33, long j34, long j35, long j36, long j37, long j38, long j39, long j40, long j41, int i6, int i7, Object obj) {
        long jZ = (i6 & 1) != 0 ? m1.m.f18531a.z() : j6;
        long j42 = (i6 & 2) != 0 ? m1.m.f18531a.j() : j7;
        long jA = (i6 & 4) != 0 ? m1.m.f18531a.A() : j8;
        long jK = (i6 & 8) != 0 ? m1.m.f18531a.k() : j9;
        long jE = (i6 & 16) != 0 ? m1.m.f18531a.e() : j10;
        long jE2 = (i6 & 32) != 0 ? m1.m.f18531a.E() : j11;
        long jN = (i6 & 64) != 0 ? m1.m.f18531a.n() : j12;
        long jF = (i6 & 128) != 0 ? m1.m.f18531a.F() : j13;
        long j43 = jZ;
        long jO = (i6 & 256) != 0 ? m1.m.f18531a.o() : j14;
        long jR = (i6 & 512) != 0 ? m1.m.f18531a.R() : j15;
        long jT = (i6 & 1024) != 0 ? m1.m.f18531a.t() : j16;
        long jS = (i6 & 2048) != 0 ? m1.m.f18531a.S() : j17;
        long jU = (i6 & NotificationCompat.FLAG_BUBBLE) != 0 ? m1.m.f18531a.u() : j18;
        long jA2 = (i6 & 8192) != 0 ? m1.m.f18531a.a() : j19;
        long jG = (i6 & 16384) != 0 ? m1.m.f18531a.g() : j20;
        long jI = (i6 & 32768) != 0 ? m1.m.f18531a.I() : j21;
        long jR2 = (i6 & 65536) != 0 ? m1.m.f18531a.r() : j22;
        long jQ = (i6 & 131072) != 0 ? m1.m.f18531a.Q() : j23;
        long jS2 = (i6 & 262144) != 0 ? m1.m.f18531a.s() : j24;
        long j44 = (i6 & 524288) != 0 ? j43 : j25;
        long jF2 = (i6 & 1048576) != 0 ? m1.m.f18531a.f() : j26;
        long jD = (i6 & 2097152) != 0 ? m1.m.f18531a.d() : j27;
        long jB = (i6 & 4194304) != 0 ? m1.m.f18531a.b() : j28;
        long jH = (i6 & 8388608) != 0 ? m1.m.f18531a.h() : j29;
        long jC = (i6 & 16777216) != 0 ? m1.m.f18531a.c() : j30;
        long jI2 = (i6 & 33554432) != 0 ? m1.m.f18531a.i() : j31;
        long jX = (i6 & 67108864) != 0 ? m1.m.f18531a.x() : j32;
        long jY = (i6 & 134217728) != 0 ? m1.m.f18531a.y() : j33;
        long jD2 = (i6 & 268435456) != 0 ? m1.m.f18531a.D() : j34;
        long J = (i6 & 536870912) != 0 ? m1.m.f18531a.J() : j35;
        long jK2 = (i6 & 1073741824) != 0 ? m1.m.f18531a.K() : j36;
        long jL = (i6 & androidx.customview.widget.a.INVALID_ID) != 0 ? m1.m.f18531a.L() : j37;
        long jM = (i7 & 1) != 0 ? m1.m.f18531a.M() : j38;
        long jN2 = (i7 & 2) != 0 ? m1.m.f18531a.N() : j39;
        long jO2 = (i7 & 4) != 0 ? m1.m.f18531a.O() : j40;
        if ((i7 & 8) != 0) {
            j41 = m1.m.f18531a.P();
        }
        return o(j43, j42, jA, jK, jE, jE2, jN, jF, jO, jR, jT, jS, jU, jA2, jG, jI, jR2, jQ, jS2, j44, jF2, jD, jB, jH, jC, jI2, jX, jY, jD2, J, jK2, jL, jM, jN2, jO2, j41);
    }

    @NotNull
    public static final ColorScheme q(long j6, long j7, long j8, long j9, long j10, long j11, long j12, long j13, long j14, long j15, long j16, long j17, long j18, long j19, long j20, long j21, long j22, long j23, long j24, long j25, long j26, long j27, long j28, long j29, long j30, long j31, long j32, long j33, long j34, long j35, long j36, long j37, long j38, long j39, long j40, long j41, long j42, long j43, long j44, long j45, long j46, long j47, long j48, long j49, long j50, long j51, long j52, long j53) {
        return new ColorScheme(j6, j7, j8, j9, j10, j11, j12, j13, j14, j15, j16, j17, j18, j19, j20, j21, j22, j23, j24, j25, j26, j27, j28, j29, j30, j31, j32, j33, j34, j35, j41, j36, j37, j38, j39, j40, j42, j43, j44, j45, j46, j47, j48, j49, j50, j51, j52, j53, null);
    }

    public static /* synthetic */ ColorScheme r(long j6, long j7, long j8, long j9, long j10, long j11, long j12, long j13, long j14, long j15, long j16, long j17, long j18, long j19, long j20, long j21, long j22, long j23, long j24, long j25, long j26, long j27, long j28, long j29, long j30, long j31, long j32, long j33, long j34, long j35, long j36, long j37, long j38, long j39, long j40, long j41, long j42, long j43, long j44, long j45, long j46, long j47, long j48, long j49, long j50, long j51, long j52, long j53, int i6, int i7, Object obj) {
        long jZ = (i6 & 1) != 0 ? m1.m.f18531a.z() : j6;
        long j54 = (i6 & 2) != 0 ? m1.m.f18531a.j() : j7;
        long jA = (i6 & 4) != 0 ? m1.m.f18531a.A() : j8;
        long jK = (i6 & 8) != 0 ? m1.m.f18531a.k() : j9;
        long jE = (i6 & 16) != 0 ? m1.m.f18531a.e() : j10;
        long jE2 = (i6 & 32) != 0 ? m1.m.f18531a.E() : j11;
        long jN = (i6 & 64) != 0 ? m1.m.f18531a.n() : j12;
        long j55 = jZ;
        long jF = (i6 & 128) != 0 ? m1.m.f18531a.F() : j13;
        long jO = (i6 & 256) != 0 ? m1.m.f18531a.o() : j14;
        long jR = (i6 & 512) != 0 ? m1.m.f18531a.R() : j15;
        long jT = (i6 & 1024) != 0 ? m1.m.f18531a.t() : j16;
        long jS = (i6 & 2048) != 0 ? m1.m.f18531a.S() : j17;
        long jU = (i6 & NotificationCompat.FLAG_BUBBLE) != 0 ? m1.m.f18531a.u() : j18;
        long jA2 = (i6 & 8192) != 0 ? m1.m.f18531a.a() : j19;
        long jG = (i6 & 16384) != 0 ? m1.m.f18531a.g() : j20;
        long jI = (i6 & 32768) != 0 ? m1.m.f18531a.I() : j21;
        long jR2 = (i6 & 65536) != 0 ? m1.m.f18531a.r() : j22;
        long jQ = (i6 & 131072) != 0 ? m1.m.f18531a.Q() : j23;
        long jS2 = (i6 & 262144) != 0 ? m1.m.f18531a.s() : j24;
        long j56 = (i6 & 524288) != 0 ? j55 : j25;
        long jF2 = (i6 & 1048576) != 0 ? m1.m.f18531a.f() : j26;
        long jD = (i6 & 2097152) != 0 ? m1.m.f18531a.d() : j27;
        long jB = (i6 & 4194304) != 0 ? m1.m.f18531a.b() : j28;
        long jH = (i6 & 8388608) != 0 ? m1.m.f18531a.h() : j29;
        long jC = (i6 & 16777216) != 0 ? m1.m.f18531a.c() : j30;
        long jI2 = (i6 & 33554432) != 0 ? m1.m.f18531a.i() : j31;
        long jX = (i6 & 67108864) != 0 ? m1.m.f18531a.x() : j32;
        long jY = (i6 & 134217728) != 0 ? m1.m.f18531a.y() : j33;
        long jD2 = (i6 & 268435456) != 0 ? m1.m.f18531a.D() : j34;
        long J = (i6 & 536870912) != 0 ? m1.m.f18531a.J() : j35;
        long jK2 = (i6 & 1073741824) != 0 ? m1.m.f18531a.K() : j36;
        long jL = (i6 & androidx.customview.widget.a.INVALID_ID) != 0 ? m1.m.f18531a.L() : j37;
        long jM = (i7 & 1) != 0 ? m1.m.f18531a.M() : j38;
        long jN2 = (i7 & 2) != 0 ? m1.m.f18531a.N() : j39;
        long jO2 = (i7 & 4) != 0 ? m1.m.f18531a.O() : j40;
        long jP = (i7 & 8) != 0 ? m1.m.f18531a.P() : j41;
        long jB2 = (i7 & 16) != 0 ? m1.m.f18531a.B() : j42;
        long jC2 = (i7 & 32) != 0 ? m1.m.f18531a.C() : j43;
        long jL2 = (i7 & 64) != 0 ? m1.m.f18531a.l() : j44;
        long jM2 = (i7 & 128) != 0 ? m1.m.f18531a.m() : j45;
        long jG2 = (i7 & 256) != 0 ? m1.m.f18531a.G() : j46;
        long jH2 = (i7 & 512) != 0 ? m1.m.f18531a.H() : j47;
        long jP2 = (i7 & 1024) != 0 ? m1.m.f18531a.p() : j48;
        long jQ2 = (i7 & 2048) != 0 ? m1.m.f18531a.q() : j49;
        long jT2 = (i7 & NotificationCompat.FLAG_BUBBLE) != 0 ? m1.m.f18531a.T() : j50;
        long jU2 = (i7 & 8192) != 0 ? m1.m.f18531a.U() : j51;
        long jV = (i7 & 16384) != 0 ? m1.m.f18531a.v() : j52;
        if ((i7 & 32768) != 0) {
            j53 = m1.m.f18531a.w();
        }
        return q(j55, j54, jA, jK, jE, jE2, jN, jF, jO, jR, jT, jS, jU, jA2, jG, jI, jR2, jQ, jS2, j56, jF2, jD, jB, jH, jC, jI2, jX, jY, jD2, J, jK2, jL, jM, jN2, jO2, jP, jB2, jC2, jL2, jM2, jG2, jH2, jP2, jQ2, jT2, jU2, jV, j53);
    }

    public static final long s(@NotNull ColorScheme colorScheme, float f6) {
        if (h.j(f6, h.h(0))) {
            return colorScheme.getSurface();
        }
        return k0.g(i0.q(colorScheme.getSurfaceTint(), ((((float) Math.log(f6 + 1)) * 4.5f) + 2.0f) / 100.0f, 0.0f, 0.0f, 0.0f, 14, null), colorScheme.getSurface());
    }
}
